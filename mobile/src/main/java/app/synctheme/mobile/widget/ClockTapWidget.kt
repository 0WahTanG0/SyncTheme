package app.synctheme.mobile.widget

import android.app.Activity
import android.app.KeyguardManager
import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.RemoteViews
import app.synctheme.R
import app.synctheme.mobile.data.ThemeRepository
import app.synctheme.mobile.render.DayNight
import app.synctheme.mobile.wallpaper.ClockWallpaper

/**
 * An optional transparent, real launcher widget for devices that never send
 * COMMAND_TAP. The launcher owns its hit testing, just like ordinary widgets.
 * No global touch interception, accessibility service or additional permission.
 */
class ClockTapWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { id -> manager.updateAppWidget(id, views(context, id)) }
    }

    companion object {
        internal fun views(context: Context, id: Int): RemoteViews {
            val click = PendingIntent.getActivity(
                context, id,
                Intent(context, ClockTapActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
            )
            return RemoteViews(context.packageName, R.layout.widget_clock_tap).apply {
                setOnClickPendingIntent(R.id.clock_tap_area, click)
            }
        }

        fun requestPin(context: Context): Boolean = runCatching {
            val manager = AppWidgetManager.getInstance(context)
            manager.isRequestPinAppWidgetSupported &&
                manager.requestPinAppWidget(ComponentName(context, ClockTapWidget::class.java), null, null)
        }.getOrDefault(false)
    }
}

/** Resolve the *current* applied theme on click, never a stale saved target. */
class ClockTapActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            runCatching {
                val locked = getSystemService(KeyguardManager::class.java)?.isKeyguardLocked != false
                val active = ClockWallpaper.isActive(this)
                val wall = DayNight.of(this, ThemeRepository.get(this).applied.value).wallClock
                target(this, wall, active, locked)?.let { startActivity(it) }
            }
        } finally {
            finish()
        }
    }

    companion object {
        internal fun target(
            context: Context, wall: app.synctheme.core.WallClock?, wallpaperActive: Boolean, locked: Boolean,
        ): Intent? = if (wallpaperActive && !locked && wall?.tapToOpen == true) {
            AppCatalog.wallClockIntent(context, wall.openApp)
        } else null
    }
}
