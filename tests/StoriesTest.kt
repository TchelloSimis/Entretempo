package com.tchellosimis.entretempo

import java.io.File
import kotlin.math.*

private val light =
    Tone(
        0xffb8d5ff.toInt(),
        0xff305a92.toInt(),
        0xffaacdde.toInt(),
        0xff263e60.toInt(),
        0xffdae6fa.toInt(),
    )
private val day = Scene(0.0, 12.0, "2026-12-23", 1, 0.0, false, 5.35, 18.85, .23, light)
private val px = IntArray(240 * 234)
private val palette = Lake().paint(px, day, null)
private val nightPalette = Lake().paint(px, day.copy(hour = 22.0), null)
private val blank = IntArray(px.size)

/** Distinct visible action, not a count of names, mirrored images, or frame samples. */
private fun atlas(books: List<Book>, strict: Boolean, output: File?) {
    val raster = Stage()
    val errors = mutableListOf<String>()
    val seen = mutableSetOf<List<Int>>()
    val titles = mutableSetOf<String>()
    val leads = mutableSetOf<String>()
    var frames = 0
    val log = output?.printWriter()
    books.forEach { b ->
        val group = b.javaClass.simpleName
        for ((j, k) in b.tales.withIndex()) {
            val id = "$group:$j ${k.title}"
            val reason = mutableListOf<String>()
            fun verify(ok: Boolean, msg: String) {
                if (!ok && msg !in reason) reason.add(msg)
            }
            verify(k.title.isNotBlank() && titles.add(k.title), "title")
            verify(k.lead.isNotBlank() && k.plot.isNotBlank(), "credits")
            verify(k.branches.size == 4 && k.branches.toSet().size == 4, "descriptions")
            verify(k.seconds in 9.0..24.0, "duration")
            leads.add(k.lead)
            val n = (k.seconds * 8).roundToInt()
            val hashes = Array(4) { ArrayList<Int>() }
            val samples = IntArray(4)
            val diffs = IntArray(4)
            for (i in 0..n) {
                val q = i.toDouble() / n
                val dark = k.habitat == "night"
                val s = day.copy(time = q * k.seconds, hour = if (dark) 22.0 else 12.0)
                for (branch in 0..3) {
                    blank.copyInto(px)
                    val z =
                        raster.begin(
                            px,
                            s,
                            if (dark) nightPalette else palette,
                            dark,
                            s.time,
                            k.seconds,
                            branch,
                        )
                    b.play(z, j)
                    frames++
                    val hash = px.contentHashCode()
                    hashes[branch].add(hash)
                    if (i == 0 || i == n) {
                        verify(px.all { it == 0 }, "edge $i")
                    }
                    if (branch > 1 && hash != hashes[branch - 2].last()) {
                        verify(q >= .45, "early fork $branch")
                        diffs[branch]++
                    }
                    if (
                        q in 0.03..0.447 &&
                            z.targetX in 0.0..239.0 &&
                            z.targetY in 70.0..221.0 &&
                            px.any { it != 0 }
                    )
                        samples[branch]++
                }
            }
            for (a in 0..3) {
                verify(samples[a] >= 3, "touch $a")
                verify(seen.add(hashes[a]), "duplicate $a")
                verify(hashes[a].toSet().size >= 24, "motion $a")
                for (bx in 0 until a) verify(
                    hashes[a].indices.count { hashes[a][it] != hashes[bx][it] } >= 3,
                    "short $a/$bx",
                )
            }
            // Independently exercise both orientations and a wet, dark palette.
            for (i in 0..16) {
                val s = day.copy(time = k.seconds * i / 16.0, hour = 23.0, rain = .8)
                val p1 = IntArray(px.size)
                val p2 = IntArray(px.size)
                b.play(
                    raster.begin(p1, s, nightPalette, true, s.time, k.seconds, i % 4, false, 152.0),
                    j,
                )
                b.play(
                    raster.begin(p2, s, nightPalette, true, s.time, k.seconds, i % 4, true, 87.0),
                    j,
                )
                verify(p1.indices.all { p1[it] == p2[it / 240 * 240 + 239 - it % 240] }, "mirror")
                verify((0 until 70 * 240).all { p1[it] == 0 }, "header")
                frames += 2
            }
            log?.println(
                listOf(
                        group,
                        j,
                        k.title,
                        k.lead,
                        k.plot,
                        k.habitat,
                        k.secret,
                        k.seconds,
                        samples.min(),
                        diffs[2],
                        diffs[3],
                        reason.joinToString(),
                        *k.branches.toTypedArray(),
                    )
                    .joinToString("\t")
            )
            if (reason.isNotEmpty()) errors.add("$id: $reason")
        }
    }
    log?.close()
    println(
        "Atlas: ${titles.size} titles, ${leads.size} lead labels, ${seen.size} unique full sequences, $frames renders, ${errors.size} flagged"
    )
    errors.forEach(::println)
    if (strict) check(errors.isEmpty())
}

private fun secrets(books: List<Book>) {
    val phrases = Director(7, books).patterns
    check(phrases.size == books.sumOf { it.tales.count(Tale::secret) })
    var calls = 0
    for ((code, entry) in phrases) {
        val d = Director(7, books)
        val actor = Cast(15)
        actor.host(d)
        actor.draw(px, day, palette, false)
        for ((i, c) in code.withIndex()) {
            actor.draw(px, day.copy(time = .15 + .29 * i), palette, false)
            check(actor.explore(40.0 + 80 * (c - '0'), 211.0))
        }
        actor.draw(px, day.copy(time = 1.2), palette, false)
        check(d.current?.key == entry.key && d.current?.tale?.secret == true)
        var intervened = false
        for (i in 1..42) {
            actor.draw(px, day.copy(time = 1.2 + entry.tale.seconds * i / 40), palette, false)
            if (
                !intervened &&
                    d.progress in 0.08..0.42 &&
                    d.targetX in 4.0..235.0 &&
                    d.targetY in 70.0..221.0
            ) {
                val x = d.targetX
                val y = d.targetY
                if (!actor.tap(x, y)) actor.explore(x, y)
                intervened = d.branch >= 2
            }
        }
        check(intervened) { "no invitation: $code ${entry.tale.title}" }
        check(d.current == null && d.entries.single { it.key == entry.key }.seen in listOf(4, 8))
        check(Director(10, books, d.save()).save() == d.save())
        calls++
    }
    println(
        "$calls distinct phrases → correct secrets, visible hit targets, branches and completion saves"
    )
}

private fun visits(books: List<Book>) {
    val d = Director(5, books, "1|0.2:0:bad:1:2;9.404:4:9:2:1")
    check(d.save() == "1|")
    val actor = Cast(15)
    actor.host(d)
    actor.draw(px, day, palette, false)
    check(actor.explore(109.0, 146.0))
    actor.draw(px, day.copy(time = .1), palette, false)
    val first = d.current!!
    val q = d.progress
    val image = px.copyOf()
    actor.draw(px, day.copy(time = 45.0, still = true), palette, false)
    check(d.current == first && d.progress == q && px.contentEquals(image))
    check(!actor.explore(173.0, 212.0))
    check(d.save() == "1|")
    val seen = mutableListOf<String>()
    var previous: Director.Entry? = null
    for (i in 1..3600) {
        val s =
            day.copy(
                time = 45 + i * .2,
                hour = if (i % 800 < 450) 12.0 else 21.0,
                rain = if (i % 230 < 60) .8 else .0,
            )
        actor.draw(px, s, palette, s.hour > 18)
        check(actor.scene() == null || !d.active)
        if (i % 190 == 0 && !d.active) actor.explore(120.0, 146.0)
        if (d.active && previous !== d.current) seen.add(d.current!!.key)
        previous = d.current
    }
    check(seen.size >= 10 && seen.toSet().size >= 10)
    check(Director(0, books, d.save()).save() == d.save())
    println(
        "12 min virtual visits: ${seen.size} shows, ${seen.toSet().size} distinct, pause & restore OK"
    )
    val chapter = books.last().tales.indices.filter { books.last().tales[it].habitat == "chapter" }
    var memory = "1|"
    val played = mutableListOf<Int>()
    repeat(3) {
        val serial = Director(it, books, memory) { memory = it }
        var time = 0.0
        repeat(5) {
            serial.watch(time + 10, day, false, true) { _, _ -> }
            val c = serial.current!!
            if (c.tale.habitat == "chapter") played.add(c.index)
            time += 11 + c.tale.seconds
            serial.watch(time, day, false, false) { _, _ -> }
        }
    }
    check(played == chapter) { "serial $played vs $chapter" }
    println("Three visits, ordered chapters: $played")
}

private fun continuity(books: List<Book>) {
    val night = day.copy(hour = 21.0)
    val d = Director(42, books)
    val a = Cast(15)
    a.host(d)
    a.draw(px, night, nightPalette, true)
    repeat(3) { check(a.tap(91.0, 184.0)) }
    a.draw(px, night.copy(time = 4.0), nightPalette, true)
    check(a.tap(91.0, 166.0) && !a.explore(120.0, 146.0) && !d.active)
    val occasions = mapOf("01-25" to "2027-01-25", "06-24" to "2027-06-24", "01-01" to "2027-01-01")
    for ((h, date) in occasions) {
        val cal = Director(17, books)
        cal.watch(4.0, day.copy(date = date), false, true) { _, _ -> }
        check(cal.current?.tale?.habitat == h)
    }
    val conditions = mutableSetOf<String>()
    for (season in 1..4) for (h in listOf(5.4, 9.0, 18.6, 23.0)) for (rain in listOf(.0, .4)) {
        val s = day.copy(hour = h, rain = rain, season = season)
        val dark = h < s.rise || h > s.set
        val director = Director(28, books)
        var time = 0.0
        repeat(130) {
            time += 12.0
            director.watch(time, s, dark, true) { _, _ -> }
            val e = director.current!!
            check(!e.tale.secret && (e.tale.habitat == "chapter" || director.fits(e, s, dark)))
            conditions.add(e.key)
            time += e.tale.seconds + .01
            director.watch(time, s, dark, false) { _, _ -> }
        }
    }
    val ordinary =
        d.entries.filter {
            !it.tale.secret && it.tale.habitat !in occasions && it.tale.habitat != "chapter"
        }
    check(ordinary.all { it.key in conditions }) {
        ordinary.filterNot { it.key in conditions }.map { it.tale.title }
    }
    println(
        "${ordinary.size} regular encounters scheduled across seasons, rain and hours; calendar and 21h duck OK"
    )
}

// Rehydrate local state on every encounter: a visit counter in memory alone
// cannot keep a frequent short-session user from seeing the same face again.
private fun departures(books: List<Book>) {
    var worst = 0
    var close = 0
    var total = 0
    for (seed in 1..10) {
        var saved = ""
        val recent = ArrayList<Director.Entry>()
        repeat(60) { i ->
            val d = Director(100*seed+i, books, saved)
            d.watch(5.0,day,false,true) { _, _ -> }
            val e = d.current!!
            if (e.tale.habitat != "chapter") {
                check(recent.takeLast(6).none { it.key == e.key })
                if (recent.takeLast(3).any { it.tale.lead == e.tale.lead }) close++
                total++
            }
            recent.add(e)
            d.watch(6.0+e.tale.seconds,day,false,false) { _, _ -> }
            check(e.count>=1)
            saved = d.save()
        }
        worst = max(worst,recent.zipWithNext().count { (x,y) -> x.group==y.group })
    }
    println("Short visits: $close/$total regular leads repeated within three, worst $worst consecutive book pairs")
    check(close==0 && worst==0)
}

fun main(args: Array<String>) {
    val books = lakeBooks()
    val strict = args.firstOrNull() != "audit"
    atlas(books, strict, args.getOrNull(1)?.let(::File))
    if (strict) {
        secrets(books)
        visits(books)
        continuity(books)
        departures(books)
    }
}
