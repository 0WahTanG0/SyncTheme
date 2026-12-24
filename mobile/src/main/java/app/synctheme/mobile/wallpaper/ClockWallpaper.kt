package app.synctheme.mobile.wallpaper

import android.app.KeyguardManager
import android.app.WallpaperColors
import android.app.WallpaperManager
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Rect
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.os.PowerManager
import app.synctheme.core.DigitFont
import app.synctheme.mobile.render.PulseTimeline
import android.service.wallpaper.WallpaperService
import android.util.Log
import android.view.MotionEvent
import android.view.SurfaceHolder
import androidx.core.content.ContextCompat
import app.synctheme.core.Theme
import app.synctheme.mobile.data.ThemeRepository
import app.synctheme.mobile.render.DayNight
import app.synctheme.mobile.render.SubjectMask
import app.synctheme.mobile.render.ThemeRenderer
import app.synctheme.mobile.render.WallClockSpot
import app.synctheme.mobile.widget.AppCatalog
import app.synctheme.mobile.widget.FolderActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Живые обои SyncTheme: включены ли они и как их поставить. */
object ClockWallpaper {
    fun isActive(context: Context): Boolean =
        WallpaperManager.getInstance(context).wallpaperInfo?.packageName == context.packageName

    /** Стоят ли живые обои SyncTheme и на экране блокировки (свои у блокировки или общие с рабочим столом). */
    fun isActiveOnLock(context: Context): Boolean = runCatching {
        val manager = WallpaperManager.getInstance(context)
        val shared = manager.getWallpaperId(WallpaperManager.FLAG_LOCK) < 0 && isActive(context)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            shared || manager.getWallpaperInfo(WallpaperManager.FLAG_LOCK)?.packageName == context.packageName
        } else shared
    }.getOrDefault(false)

    /** Системный экран «Установить живые обои» с нашими обоями. */
    fun setIntent(context: Context): Intent =
        Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER)
            .putExtra(WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT, ComponentName(context, ClockWallpaperService::class.java))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
}

/**
 * Фон, слой глубины и место часов для текущей темы и размера — их не нужно считать каждую минуту.
 * width × height — размер, для которого всё посчитано.
 */
private class Layers(val key: Any, val background: Bitmap, val foreground: Bitmap?, val spot: WallClockSpot, val width: Int, val height: Int)

/**
 * Обои с часами: фон темы, время шрифтом цифр и — с эффектом глубины — главный объект фото поверх цифр.
 * Перерисовываются раз в минуту, пока видны, и сразу при смене темы. Нажатие на часы открывает
 * выбранное приложение. Касания рабочего стола система дублирует обоям (у окна лаунчера
 * FLAG_SHOW_WALLPAPER), поэтому обои сами узнают короткое нажатие на часы; «нажатие» от лаунчера
 * (COMMAND_TAP, его шлют не все лаунчеры — One UI Home нет) тоже принимается. Запускать
 * приложения видимым живым обоям Android разрешает.
 *
 * Надёжность: кадр рисуется всякий раз, когда система просит (onSurfaceRedrawNeeded, включение
 * экрана, разблокировка); маска объекта, если её ещё нет, считается прямо здесь; при ошибке
 * обои остаются с фоном и часами, а не пустыми.
 */
class ClockWallpaperService : WallpaperService() {
    private val engines = mutableSetOf<ClockEngine>()
    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    override fun onCreateEngine(): Engine = ClockEngine()

    /**
     * Телефон перешёл на светлое или тёмное оформление: у темы «Как в системе» обои перерисовываются сразу,
     * а заодно — обои картинкой на экране блокировки и виджеты-картинки.
     */
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        engines.forEach { it.prepare() }
        serviceScope.launch(Dispatchers.Default) { DayNight.refresh(this@ClockWallpaperService) }
    }

    override fun onDestroy() {
        serviceScope.cancel()
        super.onDestroy()
    }

    private inner class ClockEngine : Engine() {
        private val handler = Handler(Looper.getMainLooper())
        private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
        private val repo = ThemeRepository.get(this@ClockWallpaperService)
        private val keyguard = getSystemService(KeyguardManager::class.java)
        private var width = 0
        private var height = 0
        private var visible = false
        private var layers: Layers? = null
        private var preparing: Job? = null
        private var preparingKey: Any? = null
        private val tap by lazy { TapDetector(TAP_MOVE_DP * resources.displayMetrics.density) }
        private var lastLaunch = 0L
        private var touchesEnabled = false
        /** Нажатие по часам ждёт [TapGuard.delayMs]: не раскроется ли что-то поверх них. */
        private var pendingLaunch: Runnable? = null
        private val guard = TapGuard()
        /** До этого момента часы нарисованы «нажатыми» — отклик на нажатие. */
        private var pressedUntil = 0L
        /** Какие цвета системе сообщили последними (см. [SystemColors]). */
        private var colorsKey: List<Int>? = null
        private val pulse = PulseTimeline()
        private val pulseFrame = Runnable { if (visible) draw() }
        private val power = getSystemService(PowerManager::class.java)
        private fun stopMotion() {
            handler.removeCallbacks(pulseFrame)
            pulse.reset()
        }

        private val tick = object : Runnable {
            override fun run() {
                draw()
                scheduleTick()
            }
        }

        /** Экран включили, разблокировали или сменили время — сразу новый кадр. */
        private val events = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                stopMotion()
                draw()
                scheduleTick()
            }
        }

        private val lockListener by lazy { KeyguardManager.KeyguardLockedStateListener { draw() } }

        /** Система открыла список последних приложений или нажали «Домой» — касания по часам в «последних» не считаются. */
        private val systemDialogs = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                when (intent.getStringExtra("reason")) {
                    "recentapps" -> {
                        guard.onRecents(SystemClock.uptimeMillis())
                        cancelLaunch()
                    }
                    "homekey" -> guard.onHome()
                }
            }
        }

        override fun onCreate(surfaceHolder: SurfaceHolder) {
            super.onCreate(surfaceHolder)
            // Касания включаются, только когда нажатие на часы что-то открывает (см. prepare).
            setTouchEventsEnabled(false)
            setOffsetNotificationsEnabled(false)
            val filter = IntentFilter().apply {
                addAction(Intent.ACTION_SCREEN_ON)
                // Перерисовка и при выключении: к включению экрана кадр уже правильный, а не прежний.
                addAction(Intent.ACTION_SCREEN_OFF)
                addAction(Intent.ACTION_USER_PRESENT)
                addAction(Intent.ACTION_TIME_CHANGED)
                addAction(Intent.ACTION_TIMEZONE_CHANGED)
            }
            // Без флага новые Android отказывают и роняют обои; с флагом системные рассылки приходят как раньше.
            ContextCompat.registerReceiver(this@ClockWallpaperService, events, filter, ContextCompat.RECEIVER_NOT_EXPORTED)
            // Список последних приложений — подсказка, а не необходимость: если система её не шлёт, обои работают без неё.
            @Suppress("DEPRECATION")
            runCatching {
                ContextCompat.registerReceiver(
                    this@ClockWallpaperService, systemDialogs, IntentFilter(Intent.ACTION_CLOSE_SYSTEM_DIALOGS), ContextCompat.RECEIVER_NOT_EXPORTED,
                )
            }.onFailure { Log.w(TAG, "Recents hint unavailable", it) }
            // Телефон заблокировался или разблокировался (в том числе с задержкой после выключения экрана).
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                runCatching { keyguard?.addKeyguardLockedStateListener(mainExecutor, lockListener) }
            }
            scope.launch { repo.applied.collect { prepare() } }
            // Объект выделили вручную — новая маска для того же фото.
            scope.launch { SubjectMask.version.collect { prepare() } }
            engines += this
        }

        override fun onTouchEvent(event: MotionEvent) {
            tap.onEvent(event.actionMasked, event.x, event.y, event.eventTime)?.let { onTap(it.x, it.y) }
        }

        override fun onCommand(action: String?, x: Int, y: Int, z: Int, extras: Bundle?, resultRequested: Boolean): Bundle? {
            if (action == WallpaperManager.COMMAND_TAP) onTap(x.toFloat(), y.toFloat())
            return super.onCommand(action, x, y, z, extras, resultRequested)
        }

        /**
         * Лаунчер раскрыл что-то поверх обоев (папку, меню, список приложений) — нажатие было не по часам.
         * Пока оно раскрыто, касания по часам не считаются вовсе.
         */
        override fun onZoomChanged(zoom: Float) {
            super.onZoomChanged(zoom)
            guard.onZoom(zoom, SystemClock.uptimeMillis())
            if (zoom > 0f) cancelLaunch()
        }

        private fun cancelLaunch() {
            pendingLaunch?.let(handler::removeCallbacks)
            pendingLaunch = null
        }

        /**
         * Касание рабочего стола: если на часах (с запасом под палец) — открываем приложение. Касания обоям
         * система передаёт и тогда, когда палец попал в папку, значок или меню лаунчера над часами. Поэтому:
         * принимаем и COMMAND_TAP, и сырое касание, не отключая один источник навсегда.
         * Решает [TapGuard]: приложение открывается с задержкой и не открывается, если поверх обоев
         * что-то раскрыто (папка лаунчера или SyncTheme, список приложений, «последние») или за время
         * ожидания раскрылось либо открылось приложение (обои скрылись).
         */
        private fun onTap(x: Float, y: Float) {
            val l = layers ?: return
            val theme = current()
            val wall = theme.wallClock ?: return
            if (!wall.tapToOpen || isPreview || lockOnly || keyguard?.isKeyguardLocked == true) return
            // Место часов посчитано для размера слоёв, касание — в точках поверхности.
            val sx = x * l.width / width.coerceAtLeast(1)
            val sy = y * l.height / height.coerceAtLeast(1)
            if (!ThemeRenderer.wallClockHit(theme, l.spot, sx, sy, TAP_SLOP_DP * resources.displayMetrics.density)) return
            // Одно нажатие может прийти дважды: касанием и командой лаунчера.
            val now = SystemClock.uptimeMillis()
            if (now - lastLaunch < 800 || FolderActivity.open || !guard.accepts(now)) return
            // COMMAND_TAP and raw UP can report the same physical press. Keep the existing guarded launch.
            if (pendingLaunch != null) return
            val intent = AppCatalog.wallClockIntent(this@ClockWallpaperService, wall.openApp) ?: return
            cancelLaunch()
            val launch = Runnable {
                pendingLaunch = null
                val at = SystemClock.uptimeMillis()
                if (!visible || isPreview || lockOnly || keyguard?.isKeyguardLocked == true ||
                    current().wallClock?.tapToOpen != true || FolderActivity.open ||
                    FolderActivity.openedAt >= now - TapGuard.BEFORE_MS || !guard.confirms(now, at)) return@Runnable
                lastLaunch = SystemClock.uptimeMillis()
                pressedUntil = lastLaunch + PRESS_MS
                draw()
                handler.postDelayed({ draw() }, PRESS_MS + 10)
                runCatching { startActivity(intent) }.onFailure { Log.w(TAG, "Tap launch failed", it) }
            }
            pendingLaunch = launch
            handler.postDelayed(launch, guard.delayMs)
        }

        override fun onSurfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
            super.onSurfaceChanged(holder, format, width, height)
            this.width = width
            this.height = height
            prepare()
        }

        override fun onSurfaceRedrawNeeded(holder: SurfaceHolder) {
            super.onSurfaceRedrawNeeded(holder)
            draw()
        }

        override fun onVisibilityChanged(visible: Boolean) {
            this.visible = visible
            if (visible) {
                prepare()
                scheduleTick()
            } else {
                handler.removeCallbacks(tick)
                stopMotion()
                // Обои закрыло приложение (например, из папки над часами) — часы ничего не открывают.
                guard.onHidden(SystemClock.uptimeMillis())
                cancelLaunch()
            }
        }

        override fun onSurfaceDestroyed(holder: SurfaceHolder) {
            handler.removeCallbacks(tick)
            stopMotion()
            super.onSurfaceDestroyed(holder)
        }

        override fun onDestroy() {
            engines -= this
            handler.removeCallbacks(tick)
            stopMotion()
            runCatching { unregisterReceiver(events) }
            runCatching { unregisterReceiver(systemDialogs) }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                runCatching { keyguard?.removeKeyguardLockedStateListener(lockListener) }
            }
            scope.cancel()
            layers?.let {
                it.background.recycle()
                it.foreground?.recycle()
            }
            layers = null
            super.onDestroy()
        }

        private fun scheduleTick() {
            handler.removeCallbacks(tick)
            // Без часов (обои SyncTheme оставлены ради цветов телефона) перерисовывать каждую минуту нечего.
            if (!visible || current().wallClock == null) return
            val now = System.currentTimeMillis()
            handler.postDelayed(tick, 60_000 - now % 60_000 + 20)
        }

        /** Только экран блокировки (Android 14+ сообщает, где стоят обои). */
        private val lockOnly: Boolean
            get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE &&
                wallpaperFlags == WallpaperManager.FLAG_LOCK

        /** Применённая тема в версии для нынешнего оформления телефона (светлая или тёмная). */
        private fun current(): Theme = DayNight.of(this@ClockWallpaperService, repo.applied.value)

        /** Цвета для палитры телефона — по акценту темы (Android 12+ красит в них шторку, клавиатуру, значки). */
        override fun onComputeColors(): WallpaperColors = SystemColors.of(current())

        /** Готовит фон и слой глубины; пока готовит, на экране остаётся предыдущий кадр. */
        fun prepare() {
            val theme = current()
            // Новая тема с другим акцентом — система перекрашивает палитру телефона.
            val colors = SystemColors.key(theme)
            if (colors != colorsKey) {
                val first = colorsKey == null
                colorsKey = colors
                if (!first) runCatching { notifyColorsChanged() }
            }
            // Часы могли появиться или пропасть — перерисовка раз в минуту только с ними.
            scheduleTick()
            if (width == 0 || height == 0) return
            val lock = lockOnly
            val touches = !lock && theme.wallClock?.tapToOpen == true
            if (touches != touchesEnabled) {
                touchesEnabled = touches
                setTouchEventsEnabled(touches)
            }
            val key = listOf(theme, width, height, lock, SubjectMask.version.value)
            if (layers?.key == key) return draw()
            if (preparingKey == key && preparing?.isActive == true) return
            preparing?.cancel()
            preparingKey = key
            preparing = scope.launch {
                val ctx = this@ClockWallpaperService
                val w = width
                val h = height
                val prepared = withContext(Dispatchers.Default) {
                    runCatching {
                        val background = if (lock) ThemeRenderer.lockBackground(ctx, theme, w, h)
                        else ThemeRenderer.background(ctx, theme, w, h)
                        // Только экран блокировки — часы и объект по его фону.
                        val clockTheme = if (lock) lockTheme(theme) else theme
                        val foreground = if (!lock || theme.wallClock?.onLock == true) foreground(ctx, clockTheme, w, h) else null
                        // Место часов — после маски объекта: с глубиной часы встают напротив него.
                        Layers(key, background, foreground, ThemeRenderer.wallClockSpot(ctx, clockTheme, w, h), w, h)
                    }.onFailure { Log.e(TAG, "Wallpaper layers failed", it) }.getOrNull()
                } ?: return@launch
                layers?.let {
                    it.background.recycle()
                    it.foreground?.recycle()
                }
                layers = prepared
                stopMotion()
                draw()
            }
        }

        /** Слой глубины; если маски для фото ещё нет (фото сменили), считаем её здесь же. */
        private suspend fun foreground(ctx: Context, theme: Theme, w: Int, h: Int): Bitmap? {
            if (theme.wallClock?.depth != true) return null
            val photo = theme.background.photoFile ?: return null
            if (!SubjectMask.exists(ctx, photo)) {
                runCatching { SubjectMask.ensure(ctx, photo) }.onFailure { Log.w(TAG, "No subject mask", it) }
            }
            return ThemeRenderer.foreground(ctx, theme.background, theme.dim, w, h)
        }

        private fun draw() {
            handler.removeCallbacks(pulseFrame)
            val l = layers ?: return
            val holder = surfaceHolder
            val canvas: Canvas = runCatching { holder.lockHardwareCanvas() }.getOrNull()
                ?: runCatching { holder.lockCanvas() }.getOrNull() ?: return
            try {
                val dst = Rect(0, 0, canvas.width, canvas.height)
                canvas.drawBitmap(l.background, null, dst, null)
                // На экране блокировки — свои часы, только если их туда попросили; иначе там часы самого телефона.
                val stored = current()
                val locked = lockOnly || keyguard?.isKeyguardLocked == true
                if (!locked || stored.wallClock?.onLock == true) {
                    val theme = if (lockOnly) lockTheme(stored) else stored
                    val now = System.currentTimeMillis()
                    // Часы считались для размера слоёв; если холст другого размера — масштабируем.
                    canvas.save()
                    canvas.scale(canvas.width / l.width.toFloat(), canvas.height / l.height.toFloat())
                    val up = SystemClock.uptimeMillis()
                    val pressed = up < pressedUntil
                    val frame = pulse.frame(now, up, visible && power?.isInteractive != false &&
                        theme.wallClock != null && ThemeRenderer.wallClockFont(theme) == DigitFont.PULSE)
                    ThemeRenderer.drawWallClock(this@ClockWallpaperService, canvas, theme, l.spot, now,
                        alpha = if (pressed) 150 else 255, previousMillis = frame.previousMillis, progress = frame.progress)
                    if (frame.animating) handler.postDelayed(pulseFrame, 25L)
                    canvas.restore()
                    // Объект с фото целиком закрывает часы и подписи — они за ним.
                    l.foreground?.let { fg -> canvas.drawBitmap(fg, null, dst, null) }
                } else stopMotion()
            } finally {
                holder.unlockCanvasAndPost(canvas)
            }
        }
    }

    /** Фон и затемнение экрана блокировки — по ним место часов и объект, когда обои стоят только там. */
    private fun lockTheme(theme: Theme): Theme = theme.copy(background = theme.lockScreenBackground(), dim = theme.lockScreenDim())

    private companion object {
        const val TAG = "ClockWallpaper"
        const val TAP_SLOP_DP = 20
        /** Насколько палец может сдвинуться, чтобы это ещё было нажатие. */
        const val TAP_MOVE_DP = 12
        const val PRESS_MS = 160L
    }
}
