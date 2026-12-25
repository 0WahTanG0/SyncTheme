package app.synctheme.mobile

import android.app.Application
import android.content.Context
import android.widget.FrameLayout
import androidx.test.core.app.ApplicationProvider
import app.synctheme.R
import app.synctheme.core.WallClock
import app.synctheme.mobile.widget.ClockTapActivity
import app.synctheme.mobile.widget.ClockTapWidget
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class, sdk = [35])
class ClockTapWidgetTest {
    private val context: Context = ApplicationProvider.getApplicationContext()

    @Test fun resolvesCurrentClockBindingOnlyWhenAllowed() {
        val notes = WallClock(openApp = "com.example.notes/.Main")
        val calendar = notes.copy(openApp = "com.example.calendar/.Main")
        assertEquals("com.example.notes", ClockTapActivity.target(context, notes, true, false)?.component?.packageName)
        assertEquals("com.example.calendar", ClockTapActivity.target(context, calendar, true, false)?.component?.packageName)
        assertNull(ClockTapActivity.target(context, notes, false, false))
        assertNull(ClockTapActivity.target(context, notes, true, true))
        assertNull(ClockTapActivity.target(context, notes.copy(tapToOpen = false), true, false))
        assertNull(ClockTapActivity.target(context, null, true, false))
    }

    @Test fun transparentWidgetAttachesLauncherOwnedClickListener() {
        val view = ClockTapWidget.views(context, 42).apply(context, FrameLayout(context))
        assertEquals(R.id.clock_tap_area, view.id)
        assertTrue(view.hasOnClickListeners())
    }
}
