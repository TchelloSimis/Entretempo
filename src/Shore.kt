package com.tchellosimis.entretempo

import android.graphics.*
import android.view.View
import kotlin.math.*

// Native-pixel displacement, not two rounds of quantization on the 240-cell grid.
private fun shoreShift(width: Int, progress: Float, layer: Int): Int {
    val travel = (if (layer == 0) -18f else 4.5f) * progress.coerceIn(0f, 1f)
    return (travel * width / 240f).roundToInt()
}

// The two ridgelines, reed silhouettes and Bayer thresholds do not depend on the sky.
private fun shoreMask(layer: Int): ByteArray {
    val grid = intArrayOf(0, 8, 2, 10, 12, 4, 14, 6, 3, 11, 1, 9, 15, 7, 13, 5)
    val map = ByteArray(288 * 24)
    for (x in 0..287) {
        val u = x - 24
        val y =
            if (layer == 0)
                (11 + 3 * sin(u * .051) + 2 * cos(.084 * u) + sin(u * .32)).roundToInt()
            else
                (16 + 2 * cos(u * .057) + 2 * sin(u * .034) -
                        5 * exp(-abs(u - 19) / 19.0) -
                        4 * exp(-abs(u - 226) / 15.0))
                    .roundToInt()
        for (j in y..23) {
            val d = grid[(x and 3) + 4 * (j and 3)]
            map[j * 288 + x] =
                if (layer == 0) {
                    if (d < (j - y) * 2) 1 else 2
                } else if (d < (4 - j + y) * 3) 3 else 4
        }
        if (layer == 1 && (u in 4..32 || u in 196..236) && (x * 71) % 11 < 4) {
            val h = 1 + ((x * 19) % 7)
            val dir = if (u < 120) 1 else -1
            for (i in 1..h) map[(y - i) * 288 + x + dir * i / 4] = 4
        }
    }
    return map
}

/** Parallax through two opaque banks. Redraw the pixel masks only for a new sky tone. */
class Shore(private val host: Lago) : View(host) {
    private val banks = Array(2) { Bitmap.createBitmap(288, 24, Bitmap.Config.ARGB_8888) }
    private val masks = Array(2, ::shoreMask)
    private val pixels = IntArray(288 * 24)
    private val colors = IntArray(5)
    private val brush = Paint().apply { isFilterBitmap = false }
    private val dst = RectF()
    private var progress = 0f
    private var last = 0

    init {
        importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO
    }

    fun move(t: Float) {
        val next = if (host.still()) 0f else t.coerceIn(0f, 1f)
        if (next == progress) return
        for (i in banks.indices) {
            if (shoreShift(width, progress, i) != shoreShift(width, next, i)) {
                invalidate()
                break
            }
        }
        progress = next
    }

    fun tint(ink: Int) {
        if (ink == last) return
        last = ink
        val col = host.colors
        setBackgroundColor(ink)
        colors[1] = blend(ink, col.accent, if (col.dark) .22 else .40)
        colors[2] = blend(ink, col.paper, if (col.dark) .53 else .37)
        colors[3] = blend(col.paper, col.accent, if (col.dark) .26 else .28)
        colors[4] = col.paper
        for (layer in banks.indices) {
            val map = masks[layer]
            for (i in pixels.indices) pixels[i] = colors[map[i].toInt()]
            banks[layer].setPixels(pixels, 0, 288, 0, 0, 288, 24)
        }
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        val margin = width / 10f
        val t = if (host.still()) 0f else progress
        canvas.save()
        canvas.clipRect(0, 0, width, height)
        for (i in banks.indices) {
            val dx = shoreShift(width, t, i)
            dst.set(dx - margin, 0f, width + margin + dx, height.toFloat())
            canvas.drawBitmap(banks[i], null, dst, brush)
        }
        canvas.restore()
    }
}
