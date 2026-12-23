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

class Hours(a: Lago) : Scrub(a) {
    private val pen = Paint(Paint.ANTI_ALIAS_FLAG)
    private val shape = Path()
    private val centers = FloatArray(24)
    private val step = a.dp(2).toFloat()
    private val dot = max(1f, step * .5f)
    private val pattern =
        Bitmap.createBitmap(
            intArrayOf(0x770d1927, 0, 0, 0, 0, 0, 0, 0, 0x770d1927),
            3,
            3,
            Bitmap.Config.ARGB_8888,
        )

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
        val expand = if (a.dragging) 1.12f else .82f
        val cell = width / (24 + expand)
        val baseline = height - a.sp(24)
        val area = baseline - a.dp(6)
        var left = 0f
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
            val extent = cell * (1 + max(0f, 1 - abs(i - pos)) * expand)
            val x = left + .16f * cell
            val r = left + extent - .16f * cell
            val top = baseline - h
            centers[i] = left + extent / 2
            left += extent
            val guard = a.mode == 2 && (v ?: 0.0) >= 3
            pen.color =
                when {
                    v == null -> col.hint
                    i == a.hour -> col.key
                    guard -> rgb(0xffb573)
                    else -> blend(col.tone.side, col.tone.deep, if (i < a.hour) .49 else .25)
                }
            val radius = min(min(h / 2, (r - x) / 2), a.dp(4).toFloat())
            if (v == null) {
                c.drawLine(x, baseline, r, top, pen)
                continue
            }
            shape.rewind()
            shape.addRoundRect(x, top, r, baseline, radius, radius, Path.Direction.CW)
            c.drawPath(shape, pen)
            c.save()
            c.clipPath(shape)
            pen.color = a.ink
            pen.alpha = if (i == a.hour) 96 else 86
            var y = baseline - dot
            var row = 0
            while (y > top + h * .18f) {
                var j = x + if (row % 2 == 0) 0f else dot
                while (j < r) {
                    if (y > top + h * .56f || row % 2 == 0) c.drawRect(j, y, j + dot, y + dot, pen)
                    j += step
                }
                row++
                y -= step
            }
            c.restore()
            if (i == a.hour && guard) {
                pen.color = rgb(0xffb573)
                c.drawRoundRect(x, baseline - step, r, baseline, dot, dot, pen)
            }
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
            val w = pen.measureText("${i}h")
            return (centers[i] - w / 2).coerceIn(0f, max(0f, width - w))
        }
        val focus = tx(a.hour)
        val end = focus + pen.measureText("${a.hour}h")
        val mark = "${a.hour}h"
        c.drawText(mark, focus, py, pen)
        // Fine reticle only near the base of the selected digits, never through their centre.
        pen.shader = BitmapShader(pattern, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT)
        c.save()
        c.clipRect(focus, py - pen.textSize * .22f, end, py)
        c.drawText(mark, focus, py, pen)
        c.restore()
        pen.shader = null
        pen.typeface = a.axisFace(false)
        pen.textSize = a.gridSize(11.5f)
        pen.color = col.hint
        var last = -step * 3
        for (i in intArrayOf(0, 6, 12, 18, 23)) {
            val x = tx(i)
            val w = pen.measureText("${i}h")
            if (
                abs(i - a.hour) > 2 &&
                    x > last + step &&
                    (x + w + step * 3 < focus || x > end + step * 3)
            ) {
                c.drawText("${i}h", x, py, pen)
                last = x + w
            }
        }
        pen.flags = originalFlags
    }
}

class Spark(val a: Lago, val d: Day) : View(a) {
    private val pen = Paint().apply { isFilterBitmap = false }
    private val image = Bitmap.createBitmap(120, 36, Bitmap.Config.ARGB_8888)
    private val rect = Rect()

    init {
        val c = Canvas(image)
        val co = a.colors
        val ink = co.accent
        val base = co.secondary
        val bg = co.paper
        val hot = co.hot
        fun box(x: Int, y: Int, w: Int, h: Int, color: Int) {
            pen.color = color
            c.drawRect(x.toFloat(), y.toFloat(), (x + w).toFloat(), (y + h).toFloat(), pen)
        }
        val days = a.days
        if (a.mode == 0) {
            val lo = days.minOf { it.low }
            val hi = days.maxOf { it.high }
            fun scale(v: Double) = (4 + 111 * (v - lo) / max(1.0, hi - lo)).roundToInt()
            val l = scale(d.low)
            val r = scale(d.high)
            for (x in 2..119 step 4) box(x, 18, 2, 1, base)
            for (x in l..r) {
                val tip = x == l || x == r
                box(x, if (tip) 16 else 13, 1, if (tip) 5 else 11, ink)
                if (x % 2 == 0)
                    for (y in 15..21 step 2) if (x - l < (r - l) * (y - 13) / 8.0)
                        box(x, y, 1, 1, bg)
            }
        } else {
            val uv = a.mode == 2
            val start = if (uv) a.uvStart else 0
            val end = if (uv) a.uvEnd else 23
            val step = 116.0 / (end - start)
            val cap =
                if (uv) max(11.0, days.maxOf { it.peak ?: 0.0 })
                else max(.5, days.maxOf { it.maxRain ?: 0.0 })
            if (uv) for (x in 0..119 step 4) box(x, 32 - (87 / cap).roundToInt(), 2, 1, base)
            for (i in start..end) {
                val h = d.hours[i]
                val n = (if (uv) h.uv else h.mm) ?: continue
                val x = ((i - start) * step).roundToInt()
                if (!uv) {
                    val len = if (n == 0.0) 1 else max(3, (29 * n / cap).roundToInt())
                    box(x, 32 - len, 3, len, if (n > 0) ink else base)
                    for (y in 31 downTo (33 - len / 2) step 2) box(x + 1, y, 1, 1, bg)
                    continue
                }
                val n2 = d.hours[min(i + 1, end)].uv
                if (n >= 3)
                    box(
                        x,
                        34,
                        if ((n2 ?: 0.0) >= 3 && i < end) ceil(step).toInt() + 1 else 2,
                        2,
                        hot,
                    )
                val stop =
                    if (n2 == null || i == end) x + 1 else ((i - start + 1) * step).roundToInt()
                for (j in x until stop) {
                    val u = n + ((n2 ?: n) - n) * (j - x) / step
                    val y = 31 - (29 * u / cap).roundToInt()
                    val k = if (u >= 3) hot else ink
                    box(j, y, 1, 2, k)
                    for (z in y + 2..31) if ((z + j) % 2 == 0 && (z % 2 == 0 || z - y < 8))
                        box(j, z, 1, 1, k)
                }
            }
            if (uv && (d.peak ?: 0.0) > 0) {
                val x = ((d.peakHour - start) * step).roundToInt()
                val y = 31 - (29 * d.peak!! / cap).roundToInt()
                val hue = if (d.peak >= 3) hot else ink
                box(x - 3, y - 2, 7, 5, bg)
                box(x - 2, y - 3, 5, 7, bg)
                box(x - 2, y - 1, 5, 3, hue)
                box(x - 1, y - 2, 3, 5, hue)
            }
        }
    }

    override fun onDraw(c: Canvas) {
        rect.set(0, 0, width, height)
        c.drawBitmap(image, null, rect, pen)
    }
}

class Stamp(val a: Lago, val kind: String, val phase: Int) : View(a) {
    private val pen = Paint().apply { isFilterBitmap = false }
    private val img = Bitmap.createBitmap(32, 32, Bitmap.Config.ARGB_8888)
    private val canvas = Canvas(img)
    private val dest = Rect()
    private val dark = a.colors.dark
    private val ink = rgb(if (dark) 0xb3ced8 else 0x245369)
    private val shade = rgb(if (dark) 0x5a8295 else 0x709aaa)
    private val fill = rgb(if (dark) 0xe1ece5 else 0xcfdee1)
    private val sun = rgb(if (dark) 0xffdb8f else 0xdb772c)

    private fun box(x: Int, y: Int, w: Int, h: Int, k: Int) {
        pen.color = k
        canvas.drawRect(x.toFloat(), y.toFloat(), (x + w).toFloat(), (y + h).toFloat(), pen)
    }

    private fun blob(x: Int, y: Int, r: Int, k: Int) {
        for (i in -r..r) {
            val w = sqrt((r * r - i * i).toDouble()).roundToInt()
            box(x - w, y + i, w * 2 + 1, 1, k)
        }
    }

    private fun frame(step: Int) {
        img.eraseColor(0)
        if (kind == "unknown") return
        val wet = kind == "rain" || kind == "storm" || kind == "snow"
        val clear = kind == "clear"
        if (clear || kind == "partly") {
            val x = if (clear) 16 else 20
            val y = if (clear) 16 else 11
            val r = if (clear) 7 else 5
            blob(x, y, r, sun)
            for (i in -r..r) for (j in 1..r) if (i * i + j * j < r * r && (i + j) % 2 == 0)
                box(x + i, y + j, 1, 1, rgb(if (dark) 0xf19858 else 0xffa84d))
            for (i in 0..7) {
                val theta = i * PI / 4
                val n = r + 3 + if (i == step % 8) 1 else 0
                for (j in 0..2) box(
                    (x + (n + j) * cos(theta)).roundToInt(),
                    (y + (n + j) * sin(theta)).roundToInt(),
                    2,
                    2,
                    sun,
                )
            }
        }
        if (clear) return
        val dy = if (wet) -3 else if (kind == "partly") 2 else 0
        if (kind == "cloud") {
            blob(20 + step / 4, 11, 6, shade)
            blob(25, 14, 4, shade)
        }
        for (x in 2..29) {
            var start = 19
            fun edge(cx: Int, y: Int, r: Int) {
                val dist = x - cx
                if (abs(dist) <= r)
                    start = min(start, y - sqrt((r * r - dist * dist).toDouble()).roundToInt())
            }
            edge(8, 17, 6)
            edge(14, 14, 8)
            edge(23, 17, 6)
            val end = if (x < 5 || x > 26) 19 else 21
            box(x, start + dy, 1, end - start + 1, ink)
            if (x in 4..27)
                for (j in start + 2 until end - 1) box(
                    x,
                    j + dy,
                    1,
                    1,
                    if (j >= 16 && ((x + j) % 2 != 0 || j >= 19)) shade else fill,
                )
        }
        if (kind == "fog") {
            box(2 + step / 4, 24, 19, 1, ink)
            box(8 - step / 4, 27, 18, 1, shade)
        }
        if (wet)
            for (j in 0..2) {
                val q = (j * 2 + step) % 7
                for (y in q..q + 3) if (y < 9)
                    box(
                        9 + j * 7 - y / 2,
                        20 + y,
                        2,
                        1,
                        if (kind == "storm" && j == 1) sun else ink,
                    )
            }
    }

    override fun onDraw(c: Canvas) {
        val play = a.active && !a.still() && a.sheet == null
        frame(
            if (play) min(8, ((SystemClock.uptimeMillis() / 220 + phase * 3) % 26).toInt()) % 8
            else 0
        )
        dest.set(0, 0, width, height)
        c.drawBitmap(img, null, dest, pen)
        if (play) postInvalidateDelayed(220)
    }
}
