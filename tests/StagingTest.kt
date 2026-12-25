package com.tchellosimis.entretempo

import kotlin.math.*

/** The atlas checks frames on transparency. This second pass asks whether each
 * intervention is discoverable after the real two-sided canopy is applied, and
 * checks the touch target as well as the drawing right up to the branch point. */
private const val W = 240
private val tone = Tone(0xffb8d5ff.toInt(), 0xff305a92.toInt(), 0xffaacdde.toInt(),
    0xff263e60.toInt(), 0xffdae6fa.toInt())
private val day = Scene(0.0, 15.0, "2026-12-23", 1, 0.0, false, 5.35, 18.85, .23, tone)
private val scene = IntArray(W*234)
private val left = IntArray(scene.size)
private val right = IntArray(scene.size)

private fun markVisible(f: Stage, pixels: IntArray, lake: Lake): Boolean {
    val x = f.targetX
    val y = f.targetY
    if (x !in 0.0..239.0 || y !in 70.0..221.0 || lake.behindLeaves(x,y)) return false
    var area = 0
    val cx = x.roundToInt()
    val cy = y.roundToInt()
    for (j in max(70,cy-10)..min(221,cy+10)) for (i in max(0,cx-10)..min(239,cx+10))
        if (pixels[j*W+i] != 0 && !lake.behindLeaves(i.toDouble(),j.toDouble()) && ++area >= 6)
            return true
    return false
}

private fun signature(f: Stage) = Pair(f.targetX, f.targetY)

// Pin one title at a time; otherwise rare weather or the secret queue rather
// than the foreground and tap routing would determine which scene was tried.
// Scheduling, unlocks and the real saved keys are checked by StoriesTest.
private class OnStage(val book: Book, val which: Int) : Book {
    override val tales = listOf(book.tales[which].copy(habitat="any",secret=false))
    override fun play(f: Stage, index: Int) = book.play(f, which)
}

private fun playThrough(lake: Lake, v: Scene, show: OnStage, seed: Int, invite: Boolean): Int {
    val name = show.tales.first().title
    val seconds = show.tales.first().seconds
    var saved = ""
    val d = Director(seed,listOf(show)) { saved = it }
    val a = Cast(seed)
    a.host(d)
    lake.paint(scene,v,a)
    check(a.explore(120.0,146.0))
    // Find a real visible target, not the centre of the nominal sprite box.
    for (key in 0..10) {
        lake.paint(scene,v.copy(time=seconds*(.24+key*.02)),a)
        check(d.active && d.progress < .45) { "$name missing at ${d.progress}" }
        if (!invite || d.visibleTarget(d.targetX,d.targetY)) {
            if (invite) check(a.tap(d.targetX,d.targetY) || a.explore(d.targetX,d.targetY))
            break
        }
    }
    check((d.branch>=2)==invite) { "$name inaccessible for seed $seed" }
    val path = d.branch
    lake.paint(scene,v.copy(time=seconds*.75),a)
    check(d.active && saved=="" && d.branch==path)
    lake.paint(scene,v.copy(time=seconds+.15),a)
    check(!d.active && saved.isNotBlank()) { "$name did not finish" }
    val recovered = Director(seed,listOf(show),saved).entries.single()
    check(recovered.seen==1 shl path && recovered.count==1)
    return path
}

fun main() {
    val lake = Lake()
    val a = Stage()
    val b = Stage()
    val books = lakeBooks()
    val pairs = mutableSetOf<String>()
    var worst = 100
    var frames = 0
    var endings = 0
    for (book in books) for ((j,tale) in book.tales.withIndex()) {
        val dark = tale.habitat == "night"
        val s = day.copy(hour = if (dark) 22.0 else 15.0, rain = if (tale.habitat == "rain") .56 else .0)
        val show = OnStage(book,j)
        val paths = mutableSetOf<Int>()
        for (seed in listOf(15,13)) for (invite in listOf(false,true))
            paths.add(playThrough(lake,s,show,seed,invite))
        check(paths == setOf(0,1,2,3)) { "${tale.title}: $paths" }
        endings += paths.size
        val palette = lake.paint(scene,s,null)
        for (mirror in listOf(false,true)) for (path in 0..1) {
            val id = "${book.javaClass.simpleName} $j ${tale.title} $path $mirror"
            var visible = 0
            for (key in 0..13) {
                val q = when(key) { 0 -> .015; 13 -> .449999; else -> .20+key*.02 }
                val v = s.copy(time = tale.seconds*q)
                left.fill(0); right.fill(0)
                book.play(a.begin(left,v,palette,dark,v.time,tale.seconds,path,mirror),j)
                book.play(b.begin(right,v,palette,dark,v.time,tale.seconds,path+2,mirror),j)
                frames += 2
                check(left.contentEquals(right) && signature(a)==signature(b)) { "$id early fork at $q" }
                if (key in 1..12 && markVisible(a,left,lake)) visible++
            }
            check(visible >= 6) { "$id only $visible visible samples" }
            worst = min(worst,visible)
            check(pairs.add(id))
        }
    }
    check(pairs.size == 600 && endings == 600)
    println("Cast + Director: $endings paths played to completion and restored")
    println("Staging: ${pairs.size} paired openings (two orientations), $frames poses; min $worst/12 visible targets")
}
