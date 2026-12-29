package com.tchellosimis.entretempo

import android.animation.*
import android.app.*
import android.content.*
import android.content.res.*
import android.graphics.*
import android.graphics.drawable.*
import android.os.*
import android.view.*
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.*
import java.time.*
import kotlin.math.*

// Scrub assigns touches to 24 equal slots. Widen inside the slot, never move its centre.
private fun hourHalf(cell: Float, distance: Float, pressed: Boolean): Float {
    val weight = (1f - distance).coerceIn(0f, 1f)
    return cell * (.31f + weight * (if (pressed) .17f else .13f))
}

class Hours(a: Lago) : Scrub(a) {
    private val pen = Paint(Paint.ANTI_ALIAS_FLAG).apply { isFilterBitmap = false }
    private val labels = Array(24) { "${it}h" }
    private val ticks = intArrayOf(0, 6, 12, 18, 23)
    private val centers = FloatArray(24)
    private val step = a.dp(2).toFloat()
    private val dot = max(1f, step * .5f)
    // Two densities of the same local screen. Never re-rasterize dots while scrubbing.
    private fun screen(dense: Boolean): BitmapShader {
        val ink = 0x520d1927
        val tile = Bitmap.createBitmap(
            intArrayOf(ink, 0, 0, 0, 0, if (dense) ink else 0, 0, 0),
            2, 4, Bitmap.Config.ARGB_8888,
        )
        return BitmapShader(tile, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT).apply {
            setLocalMatrix(Matrix().apply { setScale(dot, dot) })
        }
    }
    private val mid = screen(false)
    private val foot = screen(true)
    private val pattern =
        Bitmap.createBitmap(
            intArrayOf(0x770d1927, 0, 0, 0, 0, 0, 0, 0, 0x770d1927),
            3,
            3,
            Bitmap.Config.ARGB_8888,
        )

    private val digits = BitmapShader(pattern, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT)

    init {
        isFocusable = true
        importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_YES
    }

    override fun onInitializeAccessibilityNodeInfo(info: AccessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(info)
        info.className = "android.widget.SeekBar"
        info.isScrollable = true
        info.rangeInfo =
            AccessibilityNodeInfo.RangeInfo(
                AccessibilityNodeInfo.RangeInfo.RANGE_TYPE_INT,
                0f,
                23f,
                a.hour.toFloat(),
            )
        info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS)
        if (a.hour > 0)
            info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD)
        if (a.hour < 23)
            info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD)
    }

    override fun performAccessibilityAction(action: Int, args: Bundle?): Boolean {
        val n =
            when (action) {
                AccessibilityNodeInfo.ACTION_SCROLL_FORWARD -> a.hour + 1
                AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD -> a.hour - 1
                AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS.id ->
                    args
                        ?.getFloat(AccessibilityNodeInfo.ACTION_ARGUMENT_PROGRESS_VALUE)
                        ?.takeIf { it.isFinite() }
                        ?.roundToInt() ?: return false
                else -> return super.performAccessibilityAction(action, args)
            }
        a.pick(n.coerceIn(0, 23).toDouble(), false)
        return true
    }

    override fun onKeyDown(code: Int, event: KeyEvent): Boolean {
        val n =
            when (code) {
                KeyEvent.KEYCODE_DPAD_LEFT -> a.hour - 1
                KeyEvent.KEYCODE_DPAD_RIGHT -> a.hour + 1
                KeyEvent.KEYCODE_MOVE_HOME -> 0
                KeyEvent.KEYCODE_MOVE_END -> 23
                else -> return super.onKeyDown(code, event)
            }
        a.pick(n.coerceIn(0, 23).toDouble(), false)
        return true
    }

    override fun onDraw(c: Canvas) {
        val day = a.day
        val col = a.colors
        val pos = a.position.toFloat()
        val cell = width / 24f
        val baseline = height - a.sp(24)
        val area = baseline - a.dp(6)
        val past = blend(col.tone.side, col.tone.deep, .49)
        val future = blend(col.tone.side, col.tone.deep, .25)
        val cap =
            when (a.mode) {
                0 -> day.high
                1 -> 100.0
                else -> max(11.0, day.peak ?: 0.0)
            }
        val low = if (a.mode == 0) day.low else 0.0
        for (i in 0..23) {
            val obs = day.hours[i]
            val v =
                when (a.mode) {
                    0 -> obs.t
                    1 -> obs.prob
                    else -> obs.uv
                }
            val f = if (cap == low) .5f else (((v ?: low) - low) / (cap - low)).toFloat()
            val h =
                when {
                    v == null -> a.dp(7).toFloat()
                    a.mode == 0 -> area * (.17f + .83f * f)
                    v == 0.0 -> a.dp(3).toFloat()
                    else -> area * (.07f + .93f * f)
                }
            val half = hourHalf(cell, abs(i - pos), a.dragging)
            val center = cell * (i + .5f)
            centers[i] = center
            val guard = a.mode == 2 && (v ?: 0.0) >= 3
            pen.color =
                when {
                    i == a.hour -> col.key
                    v == null -> col.hint
                    guard -> rgb(0xffb573)
                    i < a.hour -> past
                    else -> future
                }
            if (v == null) {
                pen.strokeWidth = max(1f, dot)
                c.drawLine(center - half, baseline, center + half, baseline - h, pen)
                pen.strokeWidth = 0f
                continue
            }
            val radius = min(min(h / 2, half), a.dp(4).toFloat())
            c.save()
            c.translate(center, baseline)
            c.drawRoundRect(-half, -h, half, 0f, radius, radius, pen)
            // Anchor to the foot and axis, not to the advancing left edge. Each layer
            // has exactly the same rounded silhouette, including the UV underline.
            c.save()
            c.clipRect(-half, -h * .82f, half, -h * .44f)
            pen.shader = mid
            c.drawRoundRect(-half, -h, half, 0f, radius, radius, pen)
            c.restore()
            c.clipRect(-half, -h * .44f, half, 0f)
            pen.shader = foot
            c.drawRoundRect(-half, -h, half, 0f, radius, radius, pen)
            pen.shader = null
            if (i == a.hour && guard) {
                c.clipRect(-half, -step, half, 0f)
                pen.color = rgb(0xffb573)
                c.drawRoundRect(-half, -h, half, 0f, radius, radius, pen)
            }
            c.restore()
        }
        pen.color = col.key
        c.drawCircle(centers[a.hour], baseline + a.dp(3), a.dp(2).toFloat(), pen)
        val originalFlags = pen.flags
        pen.isAntiAlias = false
        pen.isSubpixelText = false
        pen.hinting = Paint.HINTING_OFF
        pen.typeface = a.axisFace(true)
        pen.textSize = a.gridSize(16f)
        pen.fontFeatureSettings = "'tnum' 1"
        val py = height - pen.descent() - a.dp(1)
        fun tx(i: Int): Float {
            val w = pen.measureText(labels[i])
            return (centers[i] - w / 2).coerceIn(0f, max(0f, width - w))
        }
        val focus = round(tx(a.hour))
        val end = focus + pen.measureText(labels[a.hour])
        val mark = labels[a.hour]
        c.drawText(mark, focus, py, pen)
        // Fine reticle only near the base of the selected digits, never through their centre.
        pen.shader = digits
        c.save()
        c.translate(focus, py)
        c.clipRect(0f, -pen.textSize * .22f, end - focus, 0f)
        c.drawText(mark, 0f, 0f, pen)
        c.restore()
        pen.shader = null
        pen.typeface = a.axisFace(false)
        pen.textSize = a.gridSize(11.5f)
        pen.color = col.hint
        var last = -step * 3
        for (i in ticks) {
            val x = tx(i)
            val w = pen.measureText(labels[i])
            if (
                abs(i - a.hour) > 2 &&
                    x > last + step &&
                    (x + w + step * 3 < focus || x > end + step * 3)
            ) {
                c.drawText(labels[i], x, py, pen)
                last = x + w
            }
        }
        pen.flags = originalFlags
    }
}

// A single static raster per row. Clock animation belongs to the glyph, not to data.
private class WeekRaster {
    private val pixels = IntArray(120 * 36)

    private fun box(x: Int, y: Int, w: Int, h: Int, color: Int) {
        for (j in y until y + h) pixels.fill(color, 120 * j + x, 120 * j + x + w)
    }

    fun draw(
        d: Day, days: List<Day>, mode: Int, start: Int, end: Int,
        ink: Int, base: Int, bg: Int, hot: Int,
    ): IntArray {
        if (mode == 0) {
            val lo = days.minOf { it.low }
            val hi = days.maxOf { it.high }
            fun scale(v: Double) = (4 + 111 * (v - lo) / max(1.0, hi - lo)).roundToInt()
            val l = scale(d.low)
            val r = scale(d.high)
            for (x in 2..119 step 4) box(x, 18, 2, 1, base)
            if (l == r) {
                // A point, not a manufactured interval; survive downsampling.
                box(l - 1, 15, 3, 7, ink)
                box(l, 14, 1, 9, ink)
            } else for (x in l..r) {
                val edge = min(x - l, r - x)
                val cut = when (edge) { 0 -> 3; 1 -> 1; else -> 0 }
                box(x, 13 + cut, 1, 11 - 2 * cut, ink)
                if (edge < 2) continue
                for (y in 17..22) if ((x - l + y) % 2 == 0 && (y >= 20 || y % 2 == 0))
                    box(x, y, 1, 1, bg)
            }
        } else if (mode == 1) {
            val cap = max(.5, days.maxOf { it.maxRain ?: 0.0 })
            for (i in 0..23) {
                val n = d.hours[i].mm ?: continue
                val x = (i * 116.0 / 23).roundToInt()
                val len = if (n == 0.0) 1 else max(3, (29 * (n / cap)).roundToInt())
                box(x, 32 - len, 3, len, if (n > 0) ink else base)
                if (n > 0) for (y in 31 downTo 32 - len / 2 step 2) box(x + 1, y, 1, 1, bg)
            }
        } else {
            // Keep the entire peak marker on the canvas. Use the actual rounded
            // sample positions for both bands and slopes; never bridge a missing hour.
            val cap = max(11.0, days.maxOf { it.peak ?: 0.0 })
            fun x(i: Int) = 3 + (113.0 * (i - start) / (end - start)).roundToInt()
            fun y(v: Double) = 30 - (27 * (v / cap)).roundToInt()
            for (j in 0..119 step 4) box(j, y(3.0) + 1, 2, 1, base)
            for (i in start..end) {
                val n = d.hours[i].uv ?: continue
                val next = if (i < end) d.hours[i + 1].uv else null
                val left = x(i)
                val width = if (next != null) x(i + 1) - left else 1
                if (n >= 3) box(left, 34, if (next != null && next >= 3) width else 2, 2, hot)
                val delta = (next ?: n) - n
                for (j in 0 until width) {
                    val u = n + delta * (j.toDouble() / width)
                    val top = y(u)
                    val color = if (u >= 3) hot else ink
                    for (z in top + 2..31) if ((z + left + j) % 2 == 0 && (z % 2 == 0 || z - top < 8))
                        box(left + j, z, 1, 1, color)
                    // Sample steep spans vertically as well as horizontally.
                    val v = if (j + 1 == width) next ?: n else n + delta * ((j + 1.0) / width)
                    val count = max(1, abs(y(v) - top))
                    for (s in 0 until count) {
                        val point = u + (v - u) * (s.toDouble() / count)
                        box(left + j, y(point), 1, 2, if (point >= 3) hot else ink)
                    }
                }
            }
            val peak = d.peak
            if (peak != null && peak > 0 && d.peakHour in start..end) {
                val px = x(d.peakHour)
                val py = y(peak)
                val hue = if (peak >= 3) hot else ink
                box(px - 3, py - 2, 7, 5, bg)
                box(px - 2, py - 3, 5, 7, bg)
                box(px - 2, py - 1, 5, 3, hue)
                box(px - 1, py - 2, 3, 5, hue)
            }
        }
        return pixels
    }
}

class Spark(val a: Lago, val d: Day) : View(a) {
    private val pen = Paint().apply { isFilterBitmap = false }
    private val image: Bitmap
    private val rect = Rect()

    init {
        val co = a.colors
        val uv = a.mode == 2
        val pixels = WeekRaster().draw(
            d, a.days, a.mode, if (uv) a.uvStart else 0, if (uv) a.uvEnd else 23,
            co.accent, co.secondary, co.paper, co.hot,
        )
        image = Bitmap.createBitmap(pixels, 120, 36, Bitmap.Config.ARGB_8888)
    }

    override fun onDraw(c: Canvas) {
        rect.set(0, 0, width, height)
        c.drawBitmap(image, null, rect, pen)
    }
}

private class WeatherStamp(dark: Boolean, private val kind: String) {
    private val pixels = IntArray(32 * 32)
    private val ink = rgb(if (dark) 0xb3ced8 else 0x245369)
    private val shade = rgb(if (dark) 0x5a8295 else 0x6590a2)
    private val fill = rgb(if (dark) 0xe1ece5 else 0xcfdee1)
    private val sun = rgb(if (dark) 0xffdb8f else 0xc45d20)
    private val gold = rgb(if (dark) 0xf19858 else 0xffa84d)

    private fun box(x: Int, y: Int, w: Int, h: Int, color: Int) {
        for (j in y until y + h) pixels.fill(color, 32 * j + x, 32 * j + x + w)
    }

    private fun solar(t: Int, clear: Boolean) {
        val cx = if (clear) 15 else 20
        val cy = if (clear) 15 else 10
        val r = if (clear) 7 else 5
        for (y in -r..r) for (x in -r..r) {
            val d = x * x + y * y
            if (d <= r * r + 2) {
                val lit = d < (r - 1) * (r - 1) && (y > 1 || (y >= -1 && (x + y) % 2 == 0))
                box(cx + x, cy + y, 1, 1, if (lit) gold else sun)
            }
        }
        // Grow the tips in succession. Bases stay fixed; the disc never blinks.
        for (i in 0..7) {
            val dx = when (i) { 0, 4 -> 0; in 1..3 -> 1; else -> -1 }
            val dy = when (i) { 2, 6 -> 0; in 3..5 -> 1; else -> -1 }
            val diagonal = dx != 0 && dy != 0
            val base = if (diagonal) r else r + 3
            val pulse = abs(t - (3 + i * 3 / 2))
            val tip = if (!clear || pulse > 2) 0 else if (pulse == 0 && !diagonal) 2 else 1
            val length = if (diagonal || !clear) 2 else 3
            for (j in base until base + length + tip) box(cx + j * dx, cy + j * dy, 2, 2, sun)
        }
    }

    private fun farBank(dx: Int) {
        for (x in -7..7) {
            val h = sqrt((49 - x * x).toDouble()).roundToInt()
            val top = 10 - h
            box(20 + dx + x, top, 1, 2 * h + 1, shade)
            for (y in top + 2..8) if ((x + y) % 2 == 0) box(20 + dx + x, y, 1, 1, ink)
        }
    }

    private fun cloud(dx: Int, dy: Int) {
        // Both banks carry their own screen. The nearer one occludes the far one.
        for (x in 2..29) {
            var top = 19
            fun edge(cx: Int, y: Int, r: Int) {
                val dist = x - cx
                if (abs(dist) <= r)
                    top = min(top, y - sqrt((r * r - dist * dist).toDouble()).roundToInt())
            }
            edge(8, 17, 6)
            edge(14, 14, 8)
            edge(23, 17, 6)
            val end = if (x < 5 || x > 26) 19 else 21
            val xx = x + dx
            box(xx, top + dy, 1, end - top + 1, ink)
            if (x in 4..27) for (j in top + 2 until end - 1) {
                val shadow = j >= 16 && ((x + j) % 2 != 0 || j >= 19)
                box(xx, j + dy, 1, 1, if (shadow) shade else fill)
            }
        }
    }

    private fun shower(t: Int) {
        for (lane in 0..2) {
            val x = 9 + lane * 8
            if (kind == "snow") {
                // Wind and drag: one soft lateral turn on the way down.
                val q = (t + lane * 5 + 2) % 16
                val cx = x - lane + when (q) { in 2..4, in 8..10 -> 1; in 5..7 -> 2; in 13..15 -> -1; else -> 0 }
                val cy = 19 + q * 3 / 4
                if (q in 1..13) {
                    box(cx - 1, cy - 2, 2, 5, ink)
                    box(cx - 2, cy - 1, 4, 2, ink)
                    box(cx, cy - 1, 1, 1, shade)
                } else box(cx - 1, cy, 2, 1, ink)
            } else if (kind == "storm" && lane == 1) {
                // Extend a single fork, never flash or recolour the entire cloud.
                val extra = when (t) { 5, 9 -> 1; in 6..8 -> 2; else -> 0 }
                for (i in 0..4) box(16 - i / 2, 19 + i, 4, 1, sun)
                box(13, 24, 7, 2, sun)
                for (i in 0..2 + extra) box(16 - i, 26 + i, if (i >= 3) 2 else 3, 1, sun)
            } else {
                // 3, 0, 5 at rest: at least one drop in open air on every beat.
                val q = (t + 11 - 3 * lane) % 8
                // Form under the bank; stretch with speed, flatten and split on contact.
                if (q == 6) box(x - 5, 30, 4, 1, ink)
                else if (q == 7) {
                    box(x - 6, 30, 1, 1, shade)
                    box(x - 1, 30, 1, 1, shade)
                } else {
                    val head = 19 + (5 * q * q + 4 * q + 8) / 16
                    for (y in max(19, head - 1 - q / 2)..head) box(x - (y - 19) / 3, y, 2, 1, ink)
                }
            }
        }
    }

    fun frame(t: Int): IntArray {
        pixels.fill(0)
        if (kind == "unknown") return pixels
        if (kind == "clear" || kind == "partly") solar(t, kind == "clear")
        if (kind == "clear") return pixels
        val wet = kind == "rain" || kind == "storm" || kind == "snow"
        val wind = when (t) { in 2..4, in 11..13 -> 1; in 5..10 -> 2; else -> 0 }
        if (kind == "cloud") farBank(wind)
        if (wet) shower(t)
        val partly = kind == "partly"
        cloud(if (partly) wind - 1 else 0, if (wet) -3 else if (partly) 4 else 0)
        if (kind == "fog") {
            val trail = when (t) { in 4..6, in 13..15 -> 1; in 7..12 -> 2; else -> 0 }
            box(2 + wind, 24, 19, 2, ink)
            box(9 + trail, 28, 18, 2, shade)
        }
        return pixels
    }
}

// Local visible time. One wake-up for the whole rest, not a redraw at every step.
private class StampBeat(phase: Int) {
    private val cycle = 48 * 120L
    private var stored = (-phase * 7L * 120L).mod(cycle)
    private var since = -1L

    fun start(now: Long) {
        if (since < 0) since = now
    }

    fun freeze(now: Long) {
        stored = time(now)
        since = -1L
    }

    private fun time(now: Long) = if (since < 0) stored else (stored + now - since) % cycle

    fun pose(now: Long): Int = (time(now) / 120).toInt().let { if (it < 16) it else 0 }

    fun delay(now: Long): Long {
        val t = time(now)
        return if (t >= 16 * 120) cycle + 120 - t else 120 - t % 120
    }
}

class Stamp(val a: Lago, val kind: String, val phase: Int) : View(a) {
    private val pen = Paint().apply { isFilterBitmap = false }
    private val img = Bitmap.createBitmap(32, 32, Bitmap.Config.ARGB_8888)
    private val art = WeatherStamp(a.colors.dark, kind)
    private val dest = Rect()
    private val visible = Rect()
    private val beat = StampBeat(phase)
    private var current = -1
    private var queued = false
    private val wake = Runnable {
        queued = false
        sync()
    }
    private val scroll = ViewTreeObserver.OnScrollChangedListener { sync() }
    private val layout = ViewTreeObserver.OnGlobalLayoutListener { sync() }

    private fun stop() {
        beat.freeze(SystemClock.uptimeMillis())
        if (queued) removeCallbacks(wake)
        queued = false
    }

    private fun sync() {
        if (kind == "unknown" || !isAttachedToWindow || !isShown || windowVisibility != VISIBLE ||
            !hasWindowFocus() || !a.active || a.sheet != null || !getGlobalVisibleRect(visible) || a.still()
        ) {
            stop()
            return
        }
        if (queued) return
        val now = SystemClock.uptimeMillis()
        beat.start(now)
        if (current != beat.pose(now)) invalidate()
        queued = postDelayed(wake, beat.delay(now))
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        viewTreeObserver.addOnScrollChangedListener(scroll)
        viewTreeObserver.addOnGlobalLayoutListener(layout)
        sync()
    }

    override fun onDetachedFromWindow() {
        stop()
        viewTreeObserver.removeOnScrollChangedListener(scroll)
        viewTreeObserver.removeOnGlobalLayoutListener(layout)
        super.onDetachedFromWindow()
    }

    override fun onWindowFocusChanged(hasWindowFocus: Boolean) {
        super.onWindowFocusChanged(hasWindowFocus)
        if (hasWindowFocus) sync() else stop()
    }

    override fun onVisibilityAggregated(isVisible: Boolean) {
        super.onVisibilityAggregated(isVisible)
        if (isVisible) sync() else stop()
    }

    override fun onDraw(c: Canvas) {
        sync()
        val pose = if (a.still()) 0 else beat.pose(SystemClock.uptimeMillis())
        if (pose != current) {
            img.setPixels(art.frame(pose), 0, 32, 0, 0, 32, 32)
            current = pose
        }
        dest.set(0, 0, width, height)
        c.drawBitmap(img, null, dest, pen)
    }
}
