package com.tchellosimis.entretempo

import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO
import kotlin.math.*

/** Inspector for the uncomposited action, not a detector of narrative quality.
 * Compare silhouette support, not RGB: a blink or a moving highlight isn't a cut.
 * Ignore the stage doors. Emergence, a turn or an intentional metamorphosis may
 * also score high: keep the time of each peak for a visual check in the lake. */
private const val W = 240
private const val H = 234
private val tone = Tone(0xffb8d5ff.toInt(), 0xff305a92.toInt(), 0xffaacdde.toInt(),
    0xff263e60.toInt(), 0xffdae6fa.toInt())
private val day = Scene(0.0, 15.0, "2026-12-23", 1, 0.0, false, 5.35, 18.85, .23, tone)

private class Mask {
    val pixels = IntArray(W * H)
    private val indices = IntArray(W * H)
    private var size = 0
    val empty get() = size == 0

    fun clear() {
        for (j in 0 until size) pixels[indices[j]] = 0
        size = 0
    }

    fun capture() {
        for (i in (70 * W) until pixels.size) if (pixels[i] != 0) indices[size++] = i
    }

    // Never compare across wrapped scanlines, even for art at the rim.
    fun farFrom(previous: Mask): Int {
        var distant = 0
        val map = previous.pixels
        point@ for (j in 0 until size) {
            val i = indices[j]
            if (map[i] != 0 || i % W !in 5..234 || i / W !in 75..225) continue
            for (dy in -4..4) {
                val row = i + dy * W
                for (x in row - 4..row + 4) if (map[x] != 0) continue@point
            }
            distant++
        }
        return distant
    }
}

private fun inspect(book: Book, index: Int, branch: Int, fps: Int) {
    val tale = book.tales[index]
    val s = day.copy(hour = if (tale.habitat == "night") 22.0 else 15.0)
    val palette = Lake().paint(IntArray(W * H), s, null)
    var previous = Mask()
    var frame = Mask()
    val f = Stage()
    val n = (fps * tale.seconds).roundToInt()
    var dx = Double.NaN
    var dy = Double.NaN
    var largest = 0.0
    var stepAt = 0
    var peak = 0
    var peakAt = 0
    var total = 0
    var missing = 0
    var still = 0
    var blank = 0
    var longestStill = 0
    var longestGap = 0
    for (i in 0..n) {
        val time = tale.seconds * i / n
        frame.clear()
        book.play(f.begin(frame.pixels, s.copy(time = time), palette, s.hour == 22.0,
            time, tale.seconds, branch), index)
        frame.capture()
        if (i > 0) {
            // A long identical run can be a deliberate held pose. Inspect it
            // before changing the motion. An empty layer is a separate signal.
            if (f.t in .18.. .84) {
                still = if (!frame.empty && frame.pixels.contentEquals(previous.pixels)) still+1 else 0
                blank = if (frame.empty) blank+1 else 0
                longestStill = max(still,longestStill)
                longestGap = max(blank,longestGap)
            }
            val difference = frame.farFrom(previous) + previous.farFrom(frame)
            if (difference > peak) { peak = difference; peakAt = i }
            total += difference
            val step = hypot(f.targetX - dx, f.targetY - dy)
            if (step > largest && (dx in 0.0..239.0 || f.targetX in 0.0..239.0)) {
                largest = step
                stepAt = i
            }
        }
        dx = f.targetX
        dy = f.targetY
        if (f.t in .22.. .44 && (dx !in 0.0..239.0 || dy !in 70.0..221.0)) missing++
        val spare = previous
        previous = frame
        frame = spare
    }
    println(listOf(book.javaClass.simpleName, index, branch, n + 1, peak, peakAt.toDouble() / n,
        total, largest, stepAt.toDouble() / n, missing, longestStill, longestGap, tale.title).joinToString("\t"))
}

/** Rows in the visual order A, A+, B, B+. The lake, rain and reeds use production paint. */
private fun sheet(b: Book, index: Int, file: File, times: List<Double>, hour: Double?) {
    val tale = b.tales[index]
    val s = day.copy(hour = hour ?: if (tale.habitat == "night") 22.0 else 15.0,
        rain = if (tale.habitat == "rain") .46 else .0)
    val lake = Lake()
    val pixels = IntArray(W * H)
    val f = Stage()
    val out = BufferedImage((W + 2) * times.size, (H - 68) * 4, BufferedImage.TYPE_INT_RGB)
    for ((row, path) in listOf(0, 2, 1, 3).withIndex()) {
        val cast = object : Actors {
            override fun draw(pixels: IntArray, v: Scene, p: Palette, night: Boolean) {
                b.play(f.begin(pixels, v, p, night, v.time, tale.seconds, path), index)
            }
        }
        for ((column, q) in times.withIndex()) {
            lake.paint(pixels, s.copy(time = q * tale.seconds), cast)
            out.setRGB((W + 2) * column, (H - 68) * row, W, H - 70, pixels, 70 * W, W)
        }
    }
    ImageIO.write(out, "PNG", file)
}

fun main(args: Array<String>) {
    val mode = args.first()
    require(mode == "sheet" || mode == "scan")
    val books = lakeBooks().filter { args[1] == "all" || it.javaClass.simpleName == args[1] }
    check(books.isNotEmpty())
    if (mode == "scan") println("book\tindex\tpath\tframes\tpeak\tpeakAt\ttotal\tfocusStep\tstepAt\tmissing\tstill\tblank\ttitle")
    for (b in books) for (i in b.tales.indices) {
        if (mode == "scan") {
            val fps = args.getOrNull(2)?.toInt() ?: 30
            require(fps in 1..120)
            for (path in 0..3) inspect(b, i, path, fps)
        } else if (args[2] == "all" || i in args[2].split(',').map(String::toInt)) {
            val times = args.getOrNull(4)?.split(',')?.map(String::toDouble)
                ?: listOf(.23, .38, .45, .50, .56, .63, .71, .80, .90)
            val dir = File(args[3]).apply { mkdirs() }
            sheet(b, i, File(dir, "${b.javaClass.simpleName}-$i.png"), times, args.getOrNull(5)?.toDouble())
        }
    }
}
