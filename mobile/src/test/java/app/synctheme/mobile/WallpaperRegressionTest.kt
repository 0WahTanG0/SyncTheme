package app.synctheme.mobile

import android.app.Application
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import androidx.test.core.app.ApplicationProvider
import app.synctheme.core.Background
import app.synctheme.core.BackgroundType
import app.synctheme.core.DigitFont
import app.synctheme.core.Presets
import app.synctheme.core.WallClock
import app.synctheme.mobile.data.ThemeRepository
import app.synctheme.mobile.render.PulseClock
import app.synctheme.mobile.render.SubjectMask
import app.synctheme.mobile.render.ThemeRenderer
import java.util.Calendar
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** Render a real bitmap, not only the transition schedule: a photo and both font paths must coexist. */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(application = Application::class, sdk = [35], qualifiers = "w411dp-h891dp-xhdpi")
class WallpaperRegressionTest {
    private val context: Context = ApplicationProvider.getApplicationContext()
    private val w = 480
    private val h = 900
    private val time = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 10)
        set(Calendar.MINUTE, 8)
        set(Calendar.SECOND, 0)
    }.timeInMillis

    private fun pixels(bitmap: Bitmap): IntArray = IntArray(bitmap.width * bitmap.height).also {
        bitmap.getPixels(it, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
    }

    @Test fun photoAndClockRenderWithAndWithoutDepth() = runBlocking {
        val name = "wallpaper_regression.jpg"
        val src = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        src.eraseColor(0xFF245F9A.toInt())
        Canvas(src).drawRect(300f, 160f, 480f, 700f, Paint().apply { color = 0xFFDC7320.toInt() })
        ThemeRepository.get(context).photoFile(name).outputStream().use { src.compress(Bitmap.CompressFormat.JPEG, 98, it) }
        src.recycle()
        val mask = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        Canvas(mask).drawRect(300f, 160f, 480f, 700f, Paint().apply { color = Color.WHITE })
        SubjectMask.save(context, name, mask)
        mask.recycle()
        for (font in listOf(DigitFont.NEON, DigitFont.PULSE)) for (depth in listOf(false, true)) {
            val theme = Presets.all[0].copy(
                background = Background(BackgroundType.PHOTO, listOf(0xFF245F9A.toInt()), photoFile = name),
                dim = 0f, textColor = Color.WHITE, accentColor = Color.WHITE,
                digitFont = font, wallClock = WallClock(depth = depth, showDate = false, onLock = true),
            )
            val bg = ThemeRenderer.background(context, theme, w, h)
            assertNotEquals(Color.BLACK, bg.getPixel(20, 20))
            val spot = ThemeRenderer.wallClockSpot(context, theme, w, h)
            assertTrue("Clock has a layout", spot.lines.isNotEmpty())
            val before = pixels(bg)
            val canvas = Canvas(bg)
            ThemeRenderer.drawWallClock(context, canvas, theme, spot, time,
                previousMillis = time - 60_000L, progress = 0.5f)
            if (depth) {
                val fg = ThemeRenderer.foreground(context, theme.background, theme.dim, w, h)
                assertNotNull(fg)
                canvas.drawBitmap(fg!!, 0f, 0f, null)
                fg.recycle()
            }
            val after = pixels(bg)
            assertEquals("Photo remains visible", before[20*w+20], after[20*w+20])
            assertTrue("Clock paints white digits", after.any { Color.red(it) > 230 && Color.green(it) > 230 && Color.blue(it) > 230 })
            bg.recycle()
        }
    }

    @Test fun approvedMotionTablesActuallyDrawEveryDigitPair() {
        val bmp = Bitmap.createBitmap(180, 180, Bitmap.Config.ARGB_8888)
        val c = Canvas(bmp)
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
        for (from in '0'..'9') for (to in '0'..'9') for (progress in listOf(0f, .12f, .5f, .88f, 1f)) {
            bmp.eraseColor(Color.TRANSPARENT)
            PulseClock.draw(c, to.toString(), from.toString(), progress, 90f, 90f, 100f, p)
            assertTrue("$from → $to at $progress", pixels(bmp).any { Color.alpha(it) > 0 })
        }
        bmp.recycle()
    }
}
