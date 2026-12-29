package com.tchellosimis.entretempo

import kotlin.math.*
import kotlin.random.Random

/** Cast owns the clock. An encounter cannot preempt an actor already on stage. */
class Director(
    seed: Int,
    books: List<Book>,
    saved: String = "",
    private val store: (String) -> Unit = {},
) {
    class Entry(val book: Book, val index: Int, val group: Int) {
        val tale = book.tales[index]
        val key = "$group.$index"
        var count = 0
        var last = 0
        var seen = 0
        var parity = 0
    }

    val entries = books.flatMapIndexed { group, b -> b.tales.indices.map { Entry(b, it, group) } }
    private val rng = Random(seed)
    private val stage = Stage().apply { coverage = java.util.BitSet(240 * 234) }
    private val secrets = entries.filter { it.tale.secret }.groupBy { it.group }
    private val chapters = entries.filter { it.tale.habitat == "chapter" }
    private val routes = linkedMapOf<String, Entry>()
    private var serial = 0
    private var recent: Entry? = null
    private var started = 0.0
    private var due = 1.7 + rng.nextDouble() * 1.4
    private var pending: Entry? = null
    private var beat = ""
    private var beatTime = 0.0
    private var choiceX = 0.0
    private var choiceY = 0.0
    private var queueMark = -100.0
    private var queueX = 0
    private var queueY = 0
    private var requested = false
    private var legacyUntil = 0.0
    private var run = 0
    private var reacted = false
    private var chapterPlayed = false
    private var running: Entry? = null
    private var presented = false
    val current
        get() = running

    val active
        get() = running != null

    val reserved
        get() = active || pending != null || beat.isNotEmpty() || requested

    var branch = 0
        private set

    val targetX
        get() = if (presented) stage.targetX else Double.NaN

    val targetY
        get() = if (presented) stage.targetY else Double.NaN

    val progress
        get() = if (presented) stage.t else .0

    val patterns: Map<String, Entry>
        get() = routes

    val hasCue
        get() = pending != null

    fun returnVisit() {
        chapterPlayed = running?.tale?.habitat == "chapter"
        run = if (active) 1 else 0
        beat = ""
        requested = false
    }

    init {
        // Two different banks select the ensemble, the returning echoes select the scene.
        val prefixes = listOf("01", "12", "20", "10", "21", "02")
        val endings = listOf("00", "01", "02", "10", "12", "21", "22")
        secrets.values.forEachIndexed { i, rows ->
            rows.forEachIndexed { j, entry -> routes[prefixes[i] + endings[j]] = entry }
        }
        val byKey = entries.associateBy { it.key }
        if (saved.startsWith("1|") && saved.length < 16384) {
            saved.substring(2).split(';').forEach { row ->
                val parts = row.split(':')
                if (parts.size != 5) return@forEach
                val entry = byKey[parts[0]] ?: return@forEach
                val n = parts[1].toIntOrNull()?.takeIf { it in 1..10000000 } ?: return@forEach
                val whenSeen =
                    parts[2].toIntOrNull()?.takeIf { it in n..10000000 } ?: return@forEach
                val end = parts[3].toIntOrNull()?.takeIf { it in 1..15 } ?: return@forEach
                val path = parts[4].toIntOrNull()?.takeIf { it in 0..1 } ?: return@forEach
                // One row per title. An impossible or duplicate row must not
                // replace a valid completion or desynchronise recent/serial.
                if (entry.count != 0 || end.countOneBits() > n || end and (5 shl path) == 0)
                    return@forEach
                entry.count = n
                entry.last = whenSeen
                entry.seen = end
                entry.parity = path
                if (entry.last > serial) {
                    serial = entry.last
                    recent = entry
                }
            }
        }
    }

    fun save(): String =
        entries
            .asSequence()
            .filter { it.count != 0 }
            .joinToString(";", "1|") { "${it.key}:${it.count}:${it.last}:${it.seen}:${it.parity}" }

    fun hint(): String {
        val code = routes.minByOrNull { it.value.last }?.key ?: return ""
        return code.map { listOf("esquerda", "meio", "direita")[it - '0'] }.joinToString(", ")
    }

    fun fits(e: Entry, v: Scene, night: Boolean): Boolean =
        when (val h = e.tale.habitat) {
            "any" -> true
            "day" -> !night
            "night" -> night
            "dry" -> v.rain < .12
            "rain" -> v.rain >= .12
            "dawn" -> abs(v.hour - v.rise) < 1.35
            "dusk" -> abs(v.hour - v.set) < 1.35
            "spring" -> v.season == 4
            "summer" -> v.season == 1
            "autumn" -> v.season == 2
            "winter" -> v.season == 3
            "chapter" -> false
            else -> h.length == 5 && v.date.endsWith(h)
        }

    private fun select(v: Scene, night: Boolean): Entry? {
        // A visit advances the serial by at most one chapter, only after its exit.
        if (
            !chapterPlayed &&
                chapters.isNotEmpty() &&
                serial > 0 &&
                // Keep the first reading close together. Once the garden has
                // bloomed, let other families have their turn before a rerun.
                (chapters.any { it.count == 0 } || serial - chapters.maxOf { it.last } >= 12) &&
                (recent?.tale?.habitat != "chapter") &&
                (run == 1 || run == 0 && serial % 3 == 1)
        )
            return chapters.minBy { it.last }
        val previous = entries.filter { it.last > 0 && serial - it.last < 3 }
        var best: Entry? = null
        var score = Double.NEGATIVE_INFINITY
        for (e in entries) {
            if (e.tale.secret || !fits(e, v, night)) continue
            val habitat = e.tale.habitat
            val rare =
                when (habitat) {
                    "dawn",
                    "dusk",
                    "rain" -> 6.0
                    "any",
                    "day",
                    "night",
                    "dry" -> 0.0
                    else ->
                        if (habitat.getOrNull(2) == '-' && (e.last == 0 || serial - e.last > 24))
                            48.0
                        else 2.0
                }
            val age = serial - e.last
            val novelty = if (e.last == 0) 32.0 else min(21.0, age * .25) - max(0, 14 - age) * 4.0
            val value =
                novelty + rare + rng.nextDouble() * 16 -
                    (if (e.group == recent?.group) 32 else if (previous.any { it.group == e.group }) 5 else 0) -
                    (if (previous.any { it.tale.lead == e.tale.lead }) 52 else 0) -
                    (if (e.group == 5 && !night) 6 else 0)
            if (value > score) {
                score = value
                best = e
            }
        }
        return best
    }

    private fun begin(e: Entry, now: Double) {
        running = e
        presented = false
        stage.coverage?.clear()
        lane = 0
        foreground = false
        answerAt.fill(1.0)
        started = now
        reacted = false
        requested = false
        pending = null
        // Alternate, but offer a less explored path again when the other one
        // is complete. Never force a touch or change a story already on stage.
        val a = (e.seen and 5).countOneBits()
        val b = (e.seen and 10).countOneBits()
        branch = when {
            e.last == 0 -> rng.nextInt(2)
            a < b && e.count % 3 == 0 -> 0
            b < a && e.count % 3 == 0 -> 1
            else -> 1 - e.parity
        }
        mirror = rng.nextBoolean()
        run++
    }

    private var mirror = false

    // One tap is still a frog. A short four-beat phrase is allowed to finish under a visitor.
    fun water(x: Double, y: Double, now: Double): Boolean {
        if (y !in 201.0..<222.0 || x !in 0.0..240.0 || !now.isFinite()) return false
        if (pending != null) return true
        if (now - beatTime > .84) beat = ""
        beat += min(2, (x / 80).toInt()).toString()
        beatTime = now
        choiceX = x
        choiceY = y
        if (beat.length == 4) {
            val e = routes[beat]
            if (e != null) {
                pending = e
                queueMark = now
                queueX = x.roundToInt().coerceIn(0,239)
                queueY = y.roundToInt().coerceAtMost(221)
            }
            beat = ""
        }
        return true
    }

    // Touch geometry follows the last *presented* frame. A generous finger
    // radius isn't permission to summon an actor behind a tree or offstage.
    internal var scenery: Lake? = null

    fun visibleTarget(x: Double, y: Double): Boolean {
        if (!active || !presented || x !in 0.0..<240.0 || y !in 70.0..<222.0) return false
        val dx = (x-targetX)/22
        val dy = (y-targetY)/21
        return dx*dx+dy*dy < 1.0 && scenery?.behindLeaves(x,y) != true &&
            scenery?.behindLeaves(targetX,targetY) != true && stage.coveredAtFocus(scenery)
    }

    fun touch(x: Double, y: Double, now: Double): Boolean {
        if (beat.isNotEmpty() && water(x, y, now)) return true
        if (visibleTarget(x, y)) {
            if (branch < 2 && stage.t < .45) {
                branch += 2
                reacted = false
            }
            if (y >= 201) water(x, y, now)
            return true
        }
        if (water(x, y, now)) return true
        if (!active && x in 40.0..200.0 && y in 137.0..153.0 && scenery?.behindLeaves(x,y) != true) {
            requested = true
            return true
        }
        return active && (y in 137.0..221.99 || y in 102.0..154.0 && (x < 38 || x > 202))
    }

    fun watch(
        now: Double,
        v: Scene,
        night: Boolean,
        clear: Boolean,
        frog: (Double, Double) -> Unit,
    ) {
        val e = running
        if (e != null && now - started >= e.tale.seconds) {
            e.count++
            e.last = ++serial
            e.parity = branch % 2
            e.seen = e.seen or (1 shl branch)
            recent = e
            if (e.tale.habitat == "chapter") chapterPlayed = true
            running = null
            presented = false
            store(save())
            due = now + 3.8 + rng.nextDouble() * 5.5
            if (run % 3 == 0) legacyUntil = now + .8
            // Cast rehearses on the inactive -> active edge. Keep the cue
            // reserved, but expose the exit for one simulation tick first.
            return
        }
        if (beat.isNotEmpty() && now - beatTime > .84) {
            val single = beat.length == 1
            beat = ""
            if (single && clear && !active && pending == null && !requested) {
                frog(choiceX, choiceY)
                return
            }
        }
        if (active || !clear || beat.isNotEmpty()) return
        val next = pending
        if (next != null) {
            begin(next, now)
            return
        }
        if (requested || now >= due) {
            val chosen = select(v, night)
            if (chosen != null) begin(chosen, now)
            else {
                requested = false
                due = now + 5
            }
        }
    }

    fun yieldToClassic(now: Double): Boolean = now < legacyUntil && !reserved

    // An empty target is a sight-line rehearsal, never a stored film. Check
    // both possible endings before either is chosen. That keeps the duck from
    // giving away a response to a tap or flipping depth halfway across a guest.
    private val rehearsal = IntArray(0)
    private var lane = 0
    private var foreground = false
    private val answerAt = DoubleArray(2)
    private var attendFrom = 1.0
    private var attendUntil = .0
    internal val inFront get() = active && foreground

    private fun crossing(q: Double): Double {
        val z = min(q/.29,(1-q)/.24).coerceIn(.0,1.0)
        return z*z*(3-2*z)
    }

    internal fun stageVisit(v: Scene, p: Palette, night: Boolean, duckX: Double) {
        val e = running ?: return
        val ink = stage.coverage ?: return
        var usual = 0.0
        var far = 240.0
        var near = 240.0
        var plane = 0
        // The bird cruises until about .26, then coasts to a stop. Allow
        // room for either heading, the bill, and a little residual drift.
        val reach = 28 + 1.75*e.tale.seconds
        attendFrom = 1.0
        attendUntil = .0
        for (i in 0..10) {
            val q = (16+i*7)/100.0
            val time = q*e.tale.seconds
            val shift = crossing(q)
            for (path in branch%2..(if (q<.45) branch%2 else branch%2+2) step 2) {
                stage.begin(rehearsal,v,p,night,time,e.tale.seconds,path,mirror,duckX)
                e.book.play(stage,e.index)
                val x = stage.targetX
                val y = stage.targetY
                if (y>96 && stage.coveredAtFocus(null)) {
                    if (abs(x-duckX)<48) {
                        attendFrom = min(attendFrom,q-.04)
                        attendUntil = max(attendUntil,q+.05)
                    }
                    if (q >= (if (path>=2) .51 else .60) && q<=.76 && abs(x-duckX)<96)
                        answerAt[path/2] = min(answerAt[path/2],q)
                }
                // Score the painted silhouette, not just the eye of a tall
                // swimmer. Include cargo and companions but not their wakes.
                // Account for the actual lane ramp on entry and departure.
                var k = ink.nextSetBit(146*240)
                while (k>=0 && k<212*240) {
                    val u = k%240
                    val row = k/240
                    val dx = abs(u-duckX)
                    if (dx<reach) {
                        val lead = abs(u-x)<=8 && abs(row-y)<=8
                        val weight = (if (lead) 3 else 1)*min(1.0,(reach-dx)/15)
                        val dy = row-178.0
                        usual += weight*max(0.0,15-abs(dy))
                        far += weight*max(0.0,15-abs(dy+17*shift))
                        near += weight*max(0.0,15-abs(dy-18*shift))
                        if (lead) plane += if (row>=187) 1 else -1
                    }
                    k = ink.nextSetBit(k+1)
                }
            }
        }
        lane = when {
            usual <= min(far,near) -> 0
            far < near -> -17
            else -> 18
        }
        foreground = lane<0 || lane==0 && plane>0
        ink.clear()
    }

    // Never feed last displayed pose back into a fixed-step simulation: the
    // previous display might be 1/15 or 1/120 of a second old.
    internal fun attends(q: Double) = active && q in .26.. .76 &&
        (lane != 0 || q in attendFrom..attendUntil)

    internal fun fraction(now: Double) = running?.let { (now-started)/it.tale.seconds } ?: .0
    internal fun lane(now: Double): Double {
        if (lane==0 || !active) return 0.0
        return lane*crossing(fraction(now))
    }

    internal fun reaction(now: Double): Int {
        val e = running ?: return 0
        val q = fraction(now)
        if (reacted || q < answerAt[branch/2] || q>.76) return 0
        reacted = true
        val gesture = (e.index+e.group*2+e.count+branch%2)%4
        if (lane != 0) return if (gesture==0) 1 else 3
        return when {
            branch>=2 && gesture==1 -> 2
            gesture==2 -> 1
            gesture==3 -> 3
            else -> 0
        }
    }

    fun draw(
        pixels: IntArray,
        v: Scene,
        p: Palette,
        night: Boolean,
        now: Double,
        x: Double,
        y: Double,
    ) {
        val e = running
        if (e != null) {
            stage.begin(pixels, v, p, night, now - started, e.tale.seconds, branch, mirror, x, y)
            e.book.play(stage, e.index)
            stage.captureFocus()
            presented = pixels.isNotEmpty()
        }
        // Three gold drops acknowledge the fourth beat, not a subsequent
        // tap. Near water: 160 px/s². Each return dents its own landing site.
        val age = now-queueMark
        if (age !in .0..1.15 || pixels.isEmpty()) return
        for (i in -1..1) {
            val u = age-.025*abs(i)
            val speed = if (i==0) 76 else 61+2*i
            val flight = speed/80.0
            if (u<0 || u>=flight+.18) continue
            val drift = (queueX.coerceIn(19,220)-queueX)+i*17
            val xx = queueX+(drift*min(1.0,u/flight)).roundToInt()
            if (u<flight) {
                val yy = queueY-(u*(speed-80*u)).roundToInt()
                val k = yy*240+xx
                pixels[k] = p.gold
                pixels[k-240] = p.cream
                if (xx<239) pixels[k+1] = p.gold
            } else {
                val radius = 1+((u-flight)*14).roundToInt()
                val k = queueY*240+xx
                if (xx>=radius) pixels[k-radius] = p.light
                if (xx+radius<240) pixels[k+radius] = p.light
            }
        }
    }
}
