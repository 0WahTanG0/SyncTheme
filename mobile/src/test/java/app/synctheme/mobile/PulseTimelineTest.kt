package app.synctheme.mobile

import app.synctheme.mobile.render.PulseTimeline
import app.synctheme.mobile.render.PulseClock
import org.junit.Assert.*
import org.junit.Test

class PulseTimelineTest {
    @Test fun startsOnlyOnNewMinuteAndStopsAfter820ms() {
        val t = PulseTimeline()
        assertFalse(t.frame(59_980, 1000, true).animating)
        val start = t.frame(60_020, 1040, true)
        assertTrue(start.animating)
        assertEquals(0L, start.previousMillis)
        assertEquals(0f, start.progress, 0.0001f)
        assertEquals(0.5f, t.frame(60_430, 1450, true).progress, 0.0001f)
        assertFalse(t.frame(60_840, 1040 + PulseClock.DURATION_MS, true).animating)
        assertFalse(t.frame(61_000, 2020, true).animating)
    }

    @Test fun hiddenAndTimeJumpsDoNotAnimateOnResume() {
        val t = PulseTimeline()
        t.frame(0, 1000, true)
        assertTrue(t.frame(60_000, 1010, true).animating)
        assertFalse(t.frame(60_100, 1110, false).animating)
        assertFalse(t.frame(120_000, 2000, true).animating)
        assertFalse(t.frame(600_000, 3000, true).animating)
        assertFalse(t.frame(0, 4000, true).animating)
    }

    @Test fun midnightUsesPreviousMinute() {
        val t = PulseTimeline()
        t.frame(86_399_999, 1000, true)
        assertEquals(86_340_000L, t.frame(86_400_000, 1001, true).previousMillis)
    }
}
