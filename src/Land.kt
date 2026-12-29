package com.tchellosimis.entretempo

import android.animation.*
import android.graphics.*
import android.os.Build
import android.view.*
import android.view.accessibility.AccessibilityNodeInfo
import kotlin.math.*

private class WheelArt {
    fun bits() =
        listOf(
            "3e 7f 63 63 63 63 63 63 63 7f 3e",
            "0c 1c 3c 6c 0c 0c 0c 0c 0c 3f 3f",
            "3e 7f 63 03 07 0e 1c 38 70 7f 7f",
            "3e 7f 63 03 0e 0e 03 03 63 7f 3e",
            "06 0e 1e 36 66 66 7f 7f 06 06 06",
            "7f 7f 60 60 7e 7f 03 03 03 7f 7e",
            "1e 3e 70 60 7e 7f 63 63 63 7f 3e",
            "7f 7f 03 06 0c 0c 18 18 30 30 30",
            "3e 7f 63 63 3e 7f 63 63 63 7f 3e",
            "3e 7f 63 63 63 7f 3f 03 07 3e 3c",
            "3e 7f 63 63 63 7f 3e",
            "00 00 00 00 00 3e 3e 00 00 00 00",
        )
        .map { s ->
            val grid = s.split(' ').map { it.toInt(16) }
            val h = grid.size * 3
            val bits =
                IntArray(21 * h) { i ->
                    val y = i / 21
                    val x = i % 21
                    when {
                        (grid[y / 3] and (64 shr (x / 3))) == 0 -> 0
                        y > h * .58 && (x + y) % 2 == 0 && (y > h * .8 || x % 2 == 1) ->
                            rgb(0xb3c6d2)
                        else -> snow
                    }
                }
            bits
        }
}

private val faces = WheelArt().bits().map {
    Bitmap.createBitmap(it, 21, it.size / 21, Bitmap.Config.ARGB_8888)
}

/** All columns run from the lesser signed reading to its successor, even below zero. */
private class DegreeTape {
    private fun glyph(n: Int, power: Int): Int {
        val magnitude = abs(n)
        return when {
            power == 1 || magnitude >= power -> magnitude / power % 10
            n < 0 && magnitude >= power / 10 -> 11 // the sign travels in its own cell
            else -> -1
        }
    }

    fun duration(from: Double, to: Int, dragging: Boolean): Long {
        val distance = abs(to - from)
        return if (dragging) min(170L, 95L + (10 * distance).toLong())
        else min(760L, 190L + (34 * distance).toLong())
    }

    // Immediate response on retarget; zero terminal speed without a long deceleration tail.
    fun position(from: Double, to: Int, fraction: Float): Double {
        val t = fraction.toDouble()
        return if (t >= 1) to.toDouble() else from + (to - from) * t * (1 + t * (1 - t))
    }

    fun unit(w: Int, h: Int, places: Int): Float {
        val normal = min(h / 33f, w / 83f) // three 24-cell columns and the fixed degree
        return if (places == 3) normal else min(normal, (w - 11 * normal) / (24 * places))
    }

    inline fun layout(
        value: Double, w: Int, h: Int, places: Int,
        draw: (Int, Float, Float, Float) -> Unit,
    ) {
        val degree = unit(w, h, 3)
        val u = unit(w, h, places)
        val top = (h - u * 33) / 2
        var x = w - degree * 11
        draw(10, x, (h - degree * 33) / 2, degree * .5f)
        val low = floor(value).toInt()
        val part = (value - low).toFloat()
        val pitch = 36.3f * u
        var power = 1
        repeat(places) {
            x -= u * 24
            val a = glyph(low, power)
            val b = glyph(low + 1, power)
            if (a == 11 && b < 0 && low < -1) {
                // The reading stays negative. Slide the one sign sideways only
                // as the leading 1 clears its centre line (−10 → −9, −100 → −99).
                val q = ((part - .45f) / .55f).coerceIn(0f, 1f)
                draw(11, x + 24 * u * q * q * (3 - 2 * q), top, u)
            } else if (a == b || part == 0f) {
                if (a >= 0) draw(a, x, top, u)
            } else {
                if (a >= 0) draw(a, x, top - part * pitch, u)
                if (b in 0..9) draw(b, x, top + (1 - part) * pitch, u)
            }
            power *= 10
        }
    }
}

class Wheels(val a: Lago) : View(a) {
    var rolling = 0.0
    var goal = Int.MIN_VALUE
    var anim: ValueAnimator? = null
    val pen = Paint().apply { isFilterBitmap = false }
    val dest = RectF()
    private val tape = DegreeTape()
    private var places = 3
    private var startValue = 0.0
    private val driver = ValueAnimator.ofFloat(0f, 1f).apply {
        interpolator = android.view.animation.LinearInterpolator()
        addUpdateListener {
            if (anim !== it) return@addUpdateListener
            if (it.animatedFraction < 1f && (!a.active || a.still())) settle()
            else {
                rolling = tape.position(startValue, goal, it.animatedFraction)
                invalidate()
            }
        }
        addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) { anim = null }
        })
    }

    private fun settle() {
        anim?.cancel()
        if (goal != Int.MIN_VALUE && rolling != goal.toDouble()) {
            rolling = goal.toDouble()
            invalidate()
        }
    }

    fun roll(n: Int, instant: Boolean) {
        // Reserve the extra place before a carry, not halfway through a swipe.
        // Only Fahrenheit can require it within Weather's accepted range.
        if (instant) {
            val four = a.pref(2) == 1 && a.days.any { (it.low * 1.8 + 32).roundToInt() <= -100 }
            places = if (four) 4 else 3
        }
        if (n <= -100) places = 4
        if (instant || a.still() || !a.active || !isAttachedToWindow || !isShown ||
            windowVisibility != VISIBLE || a.sheet?.isShowing == true) {
            goal = n
            settle()
            invalidate()
            return
        }
        if (goal == n && (anim != null || rolling == n.toDouble())) return
        anim?.cancel()
        goal = n
        if (rolling == n.toDouble()) return
        startValue = rolling
        driver.duration = tape.duration(startValue, n, a.dragging)
        anim = driver
        driver.start()
    }

    override fun onVisibilityAggregated(isVisible: Boolean) {
        super.onVisibilityAggregated(isVisible)
        if (!isVisible) settle()
    }

    override fun onWindowFocusChanged(hasWindowFocus: Boolean) {
        super.onWindowFocusChanged(hasWindowFocus)
        if (!hasWindowFocus) settle()
    }

    override fun onDetachedFromWindow() {
        settle()
        super.onDetachedFromWindow()
    }

    override fun onDraw(c: Canvas) {
        val u = tape.unit(width, height, places)
        val y0 = (height - u * 33f) / 2
        c.save()
        tape.layout(rolling, width, height, places) { i, x, y, scale ->
            val m = faces[i]
            dest.set(x, y, x + m.width * scale, y + m.height * scale)
            c.drawBitmap(m, null, dest, pen)
            if (i == 10) c.clipRect(0f, y0, width.toFloat(), y0 + 33 * u)
        }
        c.restore()
    }
}

/** One local owner, even though the chart and the lake share the pressed style. */
private class HourStroke(private val slop: Int) {
    var pointer = -1
        private set
    var horizontal = false
        private set
    var old = 0
        private set
    var wasNow = false
        private set
    private var sx = 0f
    private var sy = 0f

    fun begin(id: Int, x: Float, y: Float, hour: Int, here: Boolean) {
        pointer = id
        sx = x
        sy = y
        old = hour
        wasNow = here
        horizontal = false
    }

    fun sample(x: Float, y: Float): Boolean {
        if (pointer < 0 || !x.isFinite() || !y.isFinite()) return false
        if (!horizontal) {
            val dx = abs(x - sx)
            val dy = abs(y - sy)
            if (max(dx, dy) > slop) {
                if (dy >= dx) return false
                horizontal = true
            }
        }
        return true
    }

    fun hourAt(x: Float, width: Int) = (x * 24.0 / width - .5).coerceIn(0.0, 23.0)

    fun release(): Boolean {
        val moved = horizontal
        horizontal = false
        pointer = -1
        return moved
    }
}

/** The photo-free scene and chart own horizontal drags only. */
abstract class Scrub(val a: Lago) : View(a) {
    private val stroke = HourStroke(ViewConfiguration.get(a).scaledTouchSlop)

    val tracking get() = stroke.pointer >= 0

    open fun encounter(x: Double, y: Double) = false

    private fun finish(cancel: Boolean): Boolean {
        if (stroke.pointer < 0) return false
        val moved = stroke.release()
        if (moved && a.dragging) {
            a.dragging = false
            // Restore the destination (not a fractional frame of an interrupted journey).
            if (cancel) a.pick(stroke.old.toDouble(), true, stroke.wasNow)
        }
        if (!a.dragging) parent?.requestDisallowInterceptTouchEvent(false)
        return moved
    }

    override fun onCancelPendingInputEvents() {
        super.onCancelPendingInputEvents()
        finish(true)
    }

    override fun onWindowFocusChanged(hasWindowFocus: Boolean) {
        super.onWindowFocusChanged(hasWindowFocus)
        if (!hasWindowFocus) finish(true)
    }

    override fun onVisibilityAggregated(isVisible: Boolean) {
        super.onVisibilityAggregated(isVisible)
        if (!isVisible) finish(true)
    }

    override fun onDetachedFromWindow() {
        finish(true)
        super.onDetachedFromWindow()
    }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        val action = e.actionMasked
        if (action == MotionEvent.ACTION_DOWN) {
            finish(true)
            if (!isEnabled || !a.active || a.sheet != null || a.dragging ||
                width <= 0 || height <= 0 || !e.x.isFinite() || !e.y.isFinite()) return false
            stroke.begin(e.getPointerId(0), e.x, e.y, a.hour, a.here)
            parent?.requestDisallowInterceptTouchEvent(true)
            return true
        }
        if (stroke.pointer < 0) return true
        val index = e.findPointerIndex(stroke.pointer)
        if (action == MotionEvent.ACTION_CANCEL || e.flags and MotionEvent.FLAG_CANCELED != 0 ||
            action == MotionEvent.ACTION_POINTER_DOWN || action == MotionEvent.ACTION_POINTER_UP ||
            index < 0 || e.pointerCount != 1 || width <= 0 || height <= 0 ||
            !isEnabled || !a.active || a.sheet != null || (!stroke.horizontal && a.dragging)) {
            finish(true)
            return true
        }
        if (action != MotionEvent.ACTION_MOVE && action != MotionEvent.ACTION_UP) return true
        // Inspect coalesced samples for intent, but send only the freshest position to Lago.
        for (i in 0 until e.historySize) {
            if (!stroke.sample(e.getHistoricalX(index, i), e.getHistoricalY(index, i))) {
                finish(true)
                return true
            }
        }
        val x = e.getX(index)
        val y = e.getY(index)
        if (!stroke.sample(x, y)) {
            finish(true)
            return true
        }
        val h = stroke.hourAt(x, width)
        if (action == MotionEvent.ACTION_MOVE) {
            if (stroke.horizontal) {
                a.dragging = true
                a.pick(h, true)
            }
        } else {
            val moved = finish(false)
            if (!moved) {
                if (x < 0 || x >= width || y < 0 || y >= height) return true
                if (encounter(x * 240.0 / width, y * 234.0 / height)) {
                    if (isClickable) super.performClick() // already dispatched at the real coordinates
                    return true
                }
            }
            a.pick(h.roundToInt().toDouble(), false)
            if (!moved && !isClickable) performClick()
        }
        return true
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }
}

/** Timestamp the presentation, not the variable amount of work before onDraw. */
private class LakeClock {
    private var pending = Long.MIN_VALUE
    private var last = Long.MIN_VALUE
    private var watched = 0L

    fun pulse(nanos: Long) { pending = nanos }

    fun pause() {
        pending = Long.MIN_VALUE
        last = Long.MIN_VALUE
    }

    fun present(): Double {
        val now = pending
        pending = Long.MIN_VALUE
        val previous = last
        if (now <= previous) return 0.0
        last = now
        if (previous == Long.MIN_VALUE) return 0.0
        val delta = now - previous
        // A long stall is a cut, not time watched. Never repay a missed interval
        // with a burst of simulation ticks. Ordinary vsync deltas remain unscaled.
        if (delta >= 250_000_000L) return 0.0
        val before = watched
        watched += min(66_666_667L, delta)
        // Subtract absolute samples so a common instant is identical at 30/60/120 Hz.
        return watched * 1e-9 - before * 1e-9
    }
}

class LakeView(a: Lago) : Scrub(a) {
    val pixels = IntArray(240 * 234)
    private val bitmap = Bitmap.createBitmap(240, 234, Bitmap.Config.ARGB_8888)
    private val pen = Paint().apply { isFilterBitmap = false }
    private val bounds = Rect()
    private val visible = Rect()
    private var dirty = true
    private var sky = 0
    private var ink = 0
    private var paused: Boolean? = null
    private val clock = LakeClock()
    private val choreographer = Choreographer.getInstance()
    private var posted = false
    private val frame = Choreographer.FrameCallback { nanos ->
        posted = false
        clock.pulse(nanos)
        invalidate() // never advance Cast until this frame actually gets drawn
    }
    // Keep the path and water in view: a sliver of reeds is not a visit.
    private fun stageVisible() = getLocalVisibleRect(visible) &&
        visible.top <= height * 100 / 234 && visible.bottom >= height * 186 / 234

    private val scrollChange = ViewTreeObserver.OnScrollChangedListener {
        // In compact layouts the title is above the lake, outside its FrameLayout.
        if (!stageVisible()) suspendClock()
        else if (!posted && a.active && a.sheet == null && !a.still()) invalidate()
    }
    private var removeScaleListener: (() -> Unit)? = null

    fun update() {
        dirty = true
        invalidate()
    }

    // A covered lake can stop receiving draw calls before it sees the pause.
    fun suspendClock() {
        if (posted) choreographer.removeFrameCallback(frame)
        posted = false
        clock.pause()
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        viewTreeObserver.addOnScrollChangedListener(scrollChange)
        if (Build.VERSION.SDK_INT >= 33) {
            // A stationary View has no next frame on which to notice scale 0 → 1.
            val listener = ValueAnimator.DurationScaleChangeListener { postInvalidateOnAnimation() }
            ValueAnimator.registerDurationScaleChangeListener(listener)
            removeScaleListener = { ValueAnimator.unregisterDurationScaleChangeListener(listener) }
        }
    }

    override fun onVisibilityAggregated(isVisible: Boolean) {
        super.onVisibilityAggregated(isVisible)
        if (isVisible) update() else suspendClock()
    }

    override fun onWindowFocusChanged(hasWindowFocus: Boolean) {
        super.onWindowFocusChanged(hasWindowFocus)
        if (hasWindowFocus) update() else suspendClock()
    }

    override fun onDetachedFromWindow() {
        suspendClock()
        viewTreeObserver.removeOnScrollChangedListener(scrollChange)
        removeScaleListener?.invoke()
        removeScaleListener = null
        super.onDetachedFromWindow()
    }

    override fun onMeasure(w: Int, h: Int) {
        val n = MeasureSpec.getSize(w)
        setMeasuredDimension(n, (n * .975).roundToInt())
    }

    override fun onInitializeAccessibilityNodeInfo(info: AccessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(info)
        if (isClickable) info.addAction(AccessibilityNodeInfo.AccessibilityAction(
            AccessibilityNodeInfo.ACTION_CLICK, "Tocar no visitante ou na água"
        ))
    }

    // Keyboard and accessibility activation have no pointer. Respect the presented
    // target and the same occlusion/fork rules; never synthesize the secret strip.
    override fun performClick(): Boolean {
        if (!isClickable || !isEnabled || !a.active || a.sheet != null || a.still() ||
            a.dragging || !hasWindowFocus() || !stageVisible()) return false
        val d = a.cast.program
        var x = 120.0
        var y = 182.0
        if (d != null && d.branch < 2 && d.progress < .45 && d.targetY < 201 &&
            d.visibleTarget(d.targetX, d.targetY)) {
            x = d.targetX
            y = d.targetY
        }
        if (!visible.contains((x * width / 240).toInt(), (y * height / 234).toInt())) return false
        return encounter(x, y) && super.performClick()
    }

    override fun encounter(x: Double, y: Double): Boolean {
        val water = y >= 154 && y < 222
        var hit = false
        if (!a.still()) {
            hit = a.cast.tap(x, y) || a.cast.explore(x, y)
            if (water) a.lake.touch(x, y, a.elapsed)
            if (hit || water) update()
        }
        return hit || water || (x < 38 || x > 202) && y >= 102 && y < 155
    }

    override fun onDraw(c: Canvas) {
        val still = a.still()
        if (paused != still) {
            paused = still
            dirty = true
            isClickable = !still
            isFocusable = !still
            contentDescription = if (still) null else "Lago do Ibirapuera"
            importantForAccessibility = if (still) IMPORTANT_FOR_ACCESSIBILITY_NO
                else IMPORTANT_FOR_ACCESSIBILITY_YES
        }
        val move = !still && a.active && a.sheet == null && hasWindowFocus() &&
            isShown && windowVisibility == VISIBLE && stageVisible()
        if (!move) suspendClock()
        val dt = clock.present()
        if (dt > 0) a.elapsed += dt
        if (dirty || dt > 0) {
            val day = a.day
            val pos = a.position
            val h = pos.toInt()
            val f = pos - h
            val m = day.hours[h]
            val n = day.hours[min(h + 1, 23)]
            val season = a.pref(4).takeIf { it > 0 } ?: 1 + day.date.monthValue % 12 / 3
            val scene =
                Scene(
                    a.elapsed,
                    pos,
                    day.dateText,
                    season,
                    m.rain * (1 - f) + n.rain * f,
                    still,
                    day.rise,
                    day.set,
                    ((m.cloud ?: 40.0) * (1 - f) + (n.cloud ?: 40.0) * f) / 100,
                    a.colors.tone,
                )
            val p = a.lake.paint(pixels, scene, a.cast)
            if (p.ink != ink || p.top != sky) {
                ink = p.ink
                sky = p.top
                a.shade(ink, sky)
            }
            bitmap.setPixels(pixels, 0, 240, 0, 0, 240, 234)
            dirty = false
        }
        bounds.set(0, 0, width, height)
        c.drawBitmap(bitmap, null, bounds, pen)
        if (move && !posted) {
            posted = true
            choreographer.postFrameCallback(frame)
        }
    }
}