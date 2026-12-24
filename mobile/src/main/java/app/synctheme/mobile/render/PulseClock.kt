package app.synctheme.mobile.render

import android.graphics.Canvas
import android.graphics.Paint
import kotlin.math.floor

/** Approved Pulse motion: fixed capsules, axial extraction, isolated dot tracks, axial growth. */
internal object PulseClock {
    const val DURATION_MS = 820L
    private const val STEP = 0.148f
    private const val DIGIT = 1.021f
    private const val COLON = 0.230f
    private const val RADIUS = 0.38f

    private class Plan(val stable: IntArray, val old: IntArray, val next: IntArray, val ticks: List<IntArray>)
    private fun decode(s: String) = IntArray(s.length) { s[it] - 'B' }
    private val glyphs = PulseData.glyphs.map(::decode)
    private val plans = PulseData.transitions.map { data ->
        if (data.isEmpty()) null else data.split('|').let {
            Plan(decode(it[0]), decode(it[1]), decode(it[2]), it.drop(3).map(::decode))
        }
    }

    private fun ease(x: Float): Float = x * x * (3f - 2f * x)
    private fun lerp(a: Int, b: Int, t: Float) = a + (b - a) * t
    private fun ix(c: Char) = if (c == ':') 10 else c.digitToInt()
    private fun width(text: String) = text.sumOf { (if (it == ':') COLON else DIGIT).toDouble() }.toFloat()

    /** Canvas dimensions match pulse.ttf exactly at rest; only changed digits use motion tables. */
    fun draw(canvas: Canvas, text: String, previous: String?, progress: Float, cx: Float, cy: Float,
             size: Float, paint: Paint, thickness: Float = 1f) {
        val step = size * STEP
        val radius = step * RADIUS * thickness.coerceIn(0.42f, 1f)
        val top = cy - 3f * step
        var left = cx - width(text) * size / 2f
        val t = progress.coerceIn(0f, 1f)
        for ((i, c) in text.withIndex()) {
            val current = ix(c)
            val advance = size * if (c == ':') COLON else DIGIT
            val x0 = left + advance / 2f - 2f * step
            fun cap(x: Float, y0: Float, y1: Float) {
                val xPx = x0 + x * step
                canvas.drawRoundRect(xPx - radius, top + y0 * step - radius,
                    xPx + radius, top + y1 * step + radius, radius, radius, paint)
            }
            fun drawStatic(shapes: IntArray) {
                for (j in shapes.indices step 3) cap(shapes[j].toFloat(), shapes[j+1].toFloat(), shapes[j+2].toFloat())
            }
            val old = previous?.getOrNull(i)
            val p = if (old != null && old in '0'..'9' && c in '0'..'9' && old != c && t < 1f)
                plans[ix(old) * 10 + current] else null
            if (p == null) drawStatic(glyphs[current])
            else {
                drawStatic(p.stable)
                when {
                    t < 0.24f -> {
                        val f = ease(t / 0.24f)
                        val dots = p.ticks.first()
                        for (j in dots.indices step 2) {
                            val k = j / 2 * 3
                            cap(p.old[k].toFloat(), lerp(p.old[k+1], dots[j+1], f), lerp(p.old[k+2], dots[j+1], f))
                        }
                    }
                    t < 0.76f -> {
                        val pos = ((t - 0.24f) / 0.52f) * (p.ticks.size - 1)
                        val k = floor(pos).toInt().coerceIn(0, p.ticks.lastIndex)
                        val a = p.ticks[k]
                        val b = p.ticks[(k+1).coerceAtMost(p.ticks.lastIndex)]
                        val f = ease(pos - k)
                        for (j in a.indices step 2) {
                            val y = lerp(a[j+1], b[j+1], f)
                            cap(lerp(a[j], b[j], f), y, y)
                        }
                    }
                    else -> {
                        val f = ease((t-0.76f) / 0.24f)
                        val dots = p.ticks.last()
                        for (j in dots.indices step 2) {
                            val k = j / 2 * 3
                            cap(p.next[k].toFloat(), lerp(dots[j+1], p.next[k+1], f), lerp(dots[j+1], p.next[k+2], f))
                        }
                    }
                }
            }
            left += advance
        }
    }
}

/** Per wallpaper engine. No catch-up motion after screen-off, resume or manual clock changes. */
internal class PulseTimeline {
    data class Frame(val previousMillis: Long? = null, val progress: Float = 1f) {
        val animating get() = previousMillis != null && progress < 1f
    }
    private var minute: Long? = null
    private var started = 0L
    private var previous: Long? = null

    fun reset() { minute = null; previous = null }

    fun frame(wallMillis: Long, uptime: Long, enabled: Boolean): Frame {
        if (!enabled) { reset(); return Frame() }
        val next = Math.floorDiv(wallMillis, 60_000L)
        val old = minute
        if (next != old) {
            previous = if (old != null && next == old + 1) old * 60_000L else null
            started = uptime
            minute = next
        }
        val from = previous ?: return Frame()
        val progress = ((uptime - started).toFloat() / PulseClock.DURATION_MS).coerceIn(0f, 1f)
        if (progress >= 1f) { previous = null; return Frame() }
        return Frame(from, progress)
    }
}
