package com.tchellosimis.entretempo

import kotlin.math.*

private val tone = Tone(0xffb8d5ff.toInt(), 0xff305a92.toInt(), 0xffaacdde.toInt(),
    0xff263e60.toInt(), 0xffdae6fa.toInt())
private val day = Scene(0.0, 15.0, "2026-12-23", 1, 0.0, false, 5.35, 18.85, .23, tone)
private val canvas = IntArray(240 * 234)
private val palette = Lake().paint(canvas, day, null)
private const val mark = -65281 // magenta, never a colour in the lake

// A tall, opaque stand-in walking the entire path. Compare with a second,
// undisturbed lake to catch ghost silhouettes and stale masks across palettes.
private fun canopy() {
    val lake = Lake()
    val clean = Lake()
    val plain = IntArray(canvas.size)
    val actor = object : Actors {
        override fun draw(pixels: IntArray, v: Scene, p: Palette, night: Boolean) {
            pixels.fill(mark, 70 * 240, 180 * 240)
        }
    }
    for (season in 1..4) for (hour in listOf(7.0, 12.0, 22.0)) for (t in listOf(.0, 1.2, 2.8)) {
        val v = day.copy(season = season, hour = hour, time = t)
        lake.paint(canvas, v, actor)
        clean.paint(plain, v, null)
        fun painted(x: Int, y: Int) = canvas[240 * y + x] == mark
        for (side in 0..1) {
            fun x(i: Int) = if (side == 0) i else 239 - i
            for (y in 134..150) {
                check(!painted(x(3), y)) { "feet or body over tree at ${x(3)},$y" }
                check(painted(x(54), y)) { "walkway hidden at ${x(54)},$y" }
            }
            val rim = (106..150).map { y -> (0..53).lastOrNull { !painted(x(it), y) } }
            check(rim.toSet().size >= 7) { "rectangular stage door" }
        }
        for (i in 70 * 240 until 154 * 240) check(canvas[i] == mark || canvas[i] == plain[i])
        for (y in 154..179) for (x in 0..239) check(painted(x, y)) { "water occluded $x,$y" }
        for (x in 54..185) for (y in 70..153) check(painted(x, y))
    }
}

private class Probe(private val x: Double, private val y: Double) : Book {
    override val tales = listOf(Tale("Entrada", "Sabiá", "Pousa.", listOf("a", "b", "c", "d")))
    override fun play(f: Stage, index: Int) {
        f.focus(x, y)
        f.rect(x-4, y-4, 9, 9, 'r')
    }
}

private fun probe(x: Double, y: Double): Pair<Cast, Director> {
    val actor = Cast(15)
    val d = Director(42, listOf(Probe(x, y)))
    actor.host(d)
    actor.draw(canvas, day, palette, false)
    check(actor.explore(117.0, 146.0))
    actor.draw(canvas, day.copy(time=.1), palette, false)
    check(d.active)
    return actor to d
}

private fun betweenFrames() {
    val (a, d) = probe(120.0, 137.0)
    val initial = d.progress
    val period = 1.0 / 60
    for (i in 1..74) {
        a.draw(canvas, day.copy(time=.1 + i*period), palette, false)
        check(abs((d.progress-initial)*13 - i*period) < 1e-7) { "book lost a frame at $i" }
    }
    val t = d.progress
    a.draw(canvas, day.copy(time=32.0, still=true), palette, false)
    check(d.progress == t && d.save() == "1|")
}

private fun frontHit() {
    val (actor, d) = probe(92.0, 182.0)
    check(actor.tap(92.0,182.0) || actor.explore(92.0,182.0))
    check(d.branch >= 2) { "duck swallowed a tap on the centre of a visitor" }
    check(d.save() == "1|")
}

private fun hiddenHit() {
    val (actor, d) = probe(-9.0, 139.0)
    actor.explore(6.0,139.0)
    check(d.branch < 2) { "invited a fully offstage guest" }
}

private fun bookAtRelease() {
    // The red cover should already be aboard, not born half-way up the beam.
    val a = Cast(15)
    val night = day.copy(hour=21.0)
    val p = Lake().paint(canvas, night, null)
    a.draw(canvas, night, p, true)
    repeat(3) { check(a.tap(91.0,184.0)) }
    var visible = 0
    for (i in 1..66) {
        canvas.fill(0)
        a.draw(canvas, night.copy(time=i/30.0), p, true)
        if (i in 46..63) {
            val red = (140*240 until 167*240).count {
                val rgb = canvas[it]
                (rgb ushr 16 and 255) > 145 && (rgb ushr 8 and 255) < 105 && (rgb and 255) < 125
            }
            if (red >= 8) visible++
        }
    }
    check(visible >= 4) { "no red cover falling from the ship: $visible/18" }
}

private fun launchEnvelope() {
    val f = Flight()
    for (x in listOf(-6.0, 26.0, 59.0, 128.0, 182.0, 202.0, 245.0)) for (d in listOf(-1, 1)) {
        f.start(x,d)
        val u = Flight.RELEASE
        check(f.x(0.0) !in -19.0..258.0 && f.x(Flight.END) !in -19.0..258.0)
        check(abs(f.swim(0.0)-x) < 1e-8 && f.swim(Flight.SPLASH) in 55.0..184.0)
        check(f.dropX(u)==f.x(u) && f.dropY(u,187.0)==f.y(u)+9)
        check(f.dropY(Flight.SPLASH,187.0)==187.0 && f.reach(Flight.PICKUP)>.99)
        check(abs(f.dropX(Flight.PICKUP)-f.dock) < 20)
        val h = .0001
        val inbound = (f.x(u)-f.x(u-h))/h
        val outbound = (f.dropX(u+h)-f.dropX(u))/h
        check(abs(inbound-outbound)<.1) { "lost inertia at the hatch" }
        for (i in 1..1224) {
            val t = i/120.0
            val previous = t-1.0/120
            check(abs(f.x(t)-f.x(previous))<2.6 && abs(f.y(t)-f.y(previous))<.6)
            check(f.lift(t) in .0..20.0 && (f.lift(t)==.0 || f.beam(t)==1.0))
            if (t in u..Flight.SPLASH) check(f.dropY(t,187.0)>f.dropY(previous,187.0))
        }
        check(f.lift(Flight.LAND)==0.0 && f.lift(Flight.LAND-.02)>.4)
    }
}

private fun sceneryIsPure() {
    val lake = Lake()
    val clean = IntArray(canvas.size)
    val visitor = object: Actors {
        override fun draw(pixels: IntArray, v: Scene, p: Palette, night: Boolean) {
            pixels.fill(mark,70*240,218*240)
        }
    }
    for (i in 0..64) {
        val key = i/8
        val v = day.copy(time=i*.06, hour=(key*7%24).toDouble(), cloud=(key%5)*.24,
            rain=(key%4)*.26, season=1+key%4)
        lake.paint(canvas,v,visitor)
        val now = v.copy(time=v.time+.014)
        lake.paint(canvas,now,null)
        clean.fill(mark)
        Lake().paint(clean,now,null)
        check(canvas.contentEquals(clean)) { "prior visitor, stale light or tree: $i" }
    }
}

private fun maskedHit() {
    val lake = Lake()
    val a = Cast(15)
    val d = Director(42,listOf(Probe(5.0,140.0)))
    a.host(d)
    lake.paint(canvas,day,a)
    check(a.explore(120.0,146.0))
    lake.paint(canvas,day.copy(time=.15),a)
    check(d.active && lake.behindLeaves(d.targetX,d.targetY))
    a.explore(d.targetX,d.targetY)
    check(d.branch<2)
}

private fun companionIsNotTheTarget() {
    val fake = object: Book {
        override val tales = listOf(Tale("Oculto", "Peixe", "Nada.", listOf("a", "b", "c", "d")))
        override fun play(f: Stage,index: Int) {
            f.focus(120,150)
            f.rect(161,146,8,6,'w')
            if (f.sec>=1) f.rect(117,148,8,6,'r')
        }
    }
    val actor = Cast(15)
    val d = Director(42,listOf(fake))
    actor.host(d)
    actor.draw(canvas,day,palette,false)
    check(actor.explore(120.0,146.0))
    actor.draw(canvas,day.copy(time=.25),palette,false)
    actor.explore(d.targetX,d.targetY)
    check(d.branch<2) { "tapped a hidden lead because another sprite was visible" }
    actor.draw(canvas,day.copy(time=1.25),palette,false)
    actor.explore(d.targetX,d.targetY)
    check(d.branch>=2)
}

private fun holeInTheCanopy() {
    val lake = Lake()
    lake.paint(canvas, day, null)
    // The nominal centre may be clear while every pixel is still behind
    // leaves. A hit on the gap must not count as touching a visitor.
    val cx = (5..53).first { !lake.behindLeaves(it.toDouble(), 134.0) &&
            lake.behindLeaves((it-4).toDouble(), 134.0) }
    val book = object: Book {
        override val tales = listOf(Tale("Saída", "Ave", "Parte.", listOf("a", "b", "c", "d")))
        override fun play(f: Stage, index: Int) {
            f.focus(0,0)
            val mirrored = f.targetX > 0
            fun local(x: Int) = if (mirrored) 239-x else x
            f.focus(local(cx),134)
            for (x in cx-7..cx) for (y in 131..137) {
                if (lake.behindLeaves(x.toDouble(),y.toDouble())) f.dot(local(x),y,'r')
            }
        }
    }
    val a = Cast(15)
    val d = Director(42,listOf(book))
    a.host(d)
    lake.paint(canvas,day,a)
    check(a.explore(120.0,146.0))
    lake.paint(canvas,day.copy(time=.4),a)
    check(d.active && !lake.behindLeaves(d.targetX,d.targetY))
    a.explore(d.targetX,d.targetY)
    check(d.branch<2) { "accepted invisible pixels next to the tree" }
}

// At the near edge the frog passes *in front* of the duck. Compare the
// ink of the same leap with the bird swimming in the other half of the lake.
private fun frogInFront() {
    val other = (1..100).first { seed ->
        val a = Cast(seed)
        a.draw(canvas,day,palette,false)
        a.tap(156.0,180.0)
    }
    fun leap(seed: Int): IntArray {
        val a = Cast(seed)
        val result = IntArray(canvas.size)
        a.draw(result,day,palette,false)
        check(a.explore(72.0,199.0))
        result.fill(0)
        a.draw(result,day.copy(time=4.44),palette,false)
        return result
    }
    val far = leap(other)
    val near = leap(15)
    var body = 0
    for (j in 174..189) for (i in 85..113) {
        val k = j*240+i
        if (far[k]!=0) {
            body++
            check(near[k]==far[k]) { "duck painted over near frog at $i,$j" }
        }
    }
    check(body>45) { "no frog in reference: $body" }
}

// A tap meant to select an hour must not also startle the animal. Exercise
// the real tap/explore order, including a remote splash and a positive control.
private fun localRipples() {
    fun visit(x: Double, y: Double, tapX: Double?, tapY: Double): List<Int> {
        val actor = Cast(15)
        val frames = ArrayList<Int>()
        for (i in 0..42) {
            canvas.fill(0)
            actor.draw(canvas,day.copy(time=i/15.0),palette,false)
            if (i==0) check(actor.explore(x,y))
            if (i==3 && tapX!=null) {
                val used = actor.tap(tapX,tapY) || actor.explore(tapX,tapY)
                check(used == (tapY>=154.0))
            }
            frames.add(canvas.contentHashCode())
        }
        return frames
    }
    for ((x,y) in listOf(157.0 to 183.0, 52.0 to 199.0)) {
        val calm = visit(x,y,null,y)
        check(visit(x,y,132.0,82.0) == calm) { "sky tap changed the visitor at $x" }
        check(visit(x,y,234.0,168.0) == calm) { "remote tap changed the visitor at $x" }
        check(visit(x,y,x,y) != calm) { "local splash went unnoticed at $x" }
    }
}

private fun mixedCadences() {
    val pass = object: Book {
        override val tales = listOf(Tale("Trajeto", "Visitante", "Passa.", listOf("a", "b", "c", "d")))
        override fun play(f: Stage, index: Int) {
            val x = 260*f.t - 10
            f.focus(x,138)
            f.rect(x-4,134,9,12,'r')
        }
    }
    fun sample(rate: Int): List<Int> {
        val actor = Cast(15)
        actor.host(Director(42,listOf(pass)))
        actor.draw(canvas,day,palette,false)
        check(actor.explore(120.0,146.0))
        val hashes = ArrayList<Int>()
        for (i in 1..rate*14) {
            canvas.fill(0)
            actor.draw(canvas,day.copy(time=i.toDouble()/rate),palette,false)
            if (i%(rate/15)==0) hashes.add(canvas.contentHashCode())
        }
        return hashes
    }
    val ref = sample(30)
    for (rate in listOf(15,60,90,120)) {
        val observed = sample(rate)
        check(ref==observed) { "drift at $rate Hz: ${ref.indices.first { ref[it]!=observed[it] }}" }
    }
}

// With the clock stopped, a tiny scrub across a horizon must not repaint the
// whole bank or move the ambient water light from one edge to the other.
private fun twilight() {
    val lake = Lake()
    val left = IntArray(240 * 234)
    val right = left.copyOf()
    for (season in 1..4) for (hour in listOf(day.rise, day.set)) {
        val v = day.copy(time = 4.25, season = season)
        lake.paint(left, v.copy(hour = hour - 1e-7), null)
        lake.paint(right, v.copy(hour = hour + 1e-7), null)
        val bank = (0 until 154 * 240).count { it % 240 < 50 && left[it] != right[it] }
        val water = (154 * 240 until left.size).count { left[it] != right[it] }
        check(bank < 20 && water < 50) { "horizon $hour, season $season: bank=$bank water=$water" }
    }
}

private fun visibleAnimals() {
    fun meet(seed: Int, x: Double, y: Double, time: Double): Cast {
        val a = Cast(seed)
        a.draw(canvas, day, palette, false)
        check(a.explore(x,y))
        canvas.fill(0)
        a.draw(canvas, day.copy(time=time), palette, false)
        return a
    }
    val frogs = meet(15,35.0,155.0,.9)
    check(canvas[147*240+49]!=0)
    check(!frogs.explore(49.0,112.0))
    val frog = frogs.explore(49.0,147.0)
    for (dir in listOf(1,-1)) {
        val x = if (dir==1) 161 else 78
        val family = (1..100).asSequence().map { meet(it, if (dir==1) 12.0 else 227.0,144.0,15.0) }
            .first { canvas[145*240+x]!=0 }
        check(family.explore(x.toDouble(),145.0)) { "visible trailing cub ignored; frog=$frog" }
    }
    check(frog) { "airborne frog ignored" }
}

fun main() {
    val cases = listOf(::canopy, ::betweenFrames, ::frontHit, ::hiddenHit, ::maskedHit,
        ::bookAtRelease, ::launchEnvelope, ::sceneryIsPure, ::mixedCadences, ::companionIsNotTheTarget,
        ::holeInTheCanopy, ::frogInFront, ::localRipples, ::twilight, ::visibleAnimals)
    val problems = cases.mapNotNull { test ->
        try { test(); null } catch (e: IllegalStateException) { "${test.name}: ${e.message}" }
    }
    check(problems.isEmpty()) { problems.joinToString("\n") }
    println("Motion: ${cases.size} checks OK (foreground, sampling, touch & flight)")
}