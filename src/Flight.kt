package com.tchellosimis.entretempo

import kotlin.math.*

/** A night delivery. Coordinates along the course are relative to the bird,
 * positive towards the approaching ship. Sampled, not integrated: the hull,
 * the lost book and the tractor beam agree even after a skipped frame. */
internal class Flight {
    companion object {
        const val RELEASE = 1.40
        const val SPLASH = 2.22
        const val PICKUP = 2.74
        const val PASS = 4.42
        const val READ = 5.92
        const val LAND = 7.08
        const val END = 10.2
    }

    var dock = 120.0
        private set
    var facing = 1
        private set
    private var approach = 0.0
    private var origin = 0.0

    fun start(x: Double, direction: Int) {
        origin = x
        dock = x.coerceIn(55.0, 184.0)
        facing = direction
        approach = if (direction == 1) 264.0 - dock else dock + 25.0
    }

    private fun unit(q: Double) = q.coerceIn(0.0, 1.0)
    private fun ramp(q: Double) = unit(q).let { it * it * (3 - 2 * it) }
    private fun glide(t: Double, a: Double, b: Double) = ramp((t - a) / (b - a))
    private fun pulse(t: Double, a: Double, b: Double, c: Double, d: Double) =
        glide(t, a, b) - glide(t, c, d)

    // Endpoint velocities, in pixels per second, matter at every hand-off.
    private fun segment(t: Double, a: Double, b: Double, x: Double, y: Double, v: Double, w: Double): Double {
        val q = unit((t - a) / (b - a))
        val r = 1 - q
        return x + (y - x) * ramp(q) + (b - a) * q * r * (r * v - q * w)
    }

    fun swim(t: Double) = origin + (dock - origin) * glide(t, 0.0, 2.05)

    // Brake past the mooring; the return impulse centres the emitter. The hull
    // sinks under load, rises as the duck comes down, then winds up to leave.
    fun x(t: Double): Double {
        val along = when {
            t < RELEASE -> segment(t, 0.0, RELEASE, approach, 39.0, -(approach - 39) / 1.25, -32.0)
            t < 2.73 -> segment(t, RELEASE, 2.73, 39.0, 1.0, -32.0, 0.0)
            t < 3.42 -> segment(t, 2.73, 3.42, 1.0, 5.0, 0.0, 0.0)
            else -> 5.0 + 1.45 * sin(2.45 * (t - 3.42)) * pulse(t, 3.42, 4.1, 7.55, 8.26) +
                6 * glide(t, 7.99, 8.72) - 220 * unit((t - 8.72) / (END - 8.72)).pow(2)
        }
        return dock + facing * along
    }

    // The pilot dives before braking. Both velocities at the latch belong
    // to the load too; only the empty ship brakes out of the dive.
    fun y(t: Double): Double = when {
        t < RELEASE -> segment(t, 0.0, RELEASE, 95.0, 123.0, 4.0, 20.0)
        t < 1.90 -> segment(t, RELEASE, 1.90, 123.0, 128.0, 20.0, 0.0)
        t < 2.73 -> segment(t, 1.90, 2.73, 128.0, 118.0, 0.0, 0.0)
        else -> 118 + 3.4 * pulse(t, 3.02, 3.42, 3.42, 4.33) +
            1.8 * sin((t - 2.73) * 3.35) * pulse(t, 2.73, 3.22, 7.3, 8.0) -
            4 * pulse(t, 6.09, 6.8, 7.1, 7.65) + 4 * pulse(t, 7.57, 7.87, 7.87, 8.16) +
            3 * glide(t, 8.04, 8.65) - 28 * unit((t - 8.52) / (END - 8.52)).pow(2)
    }

    fun bank(t: Double) = facing * (
        -.12 + .26 * glide(t, .68, 1.55) - .17 * glide(t, 1.76, 2.69) +
        .03 * glide(t, 2.79, 3.38) - .11 * glide(t, 8.36, 9.07))
    fun beam(t: Double) = pulse(t, 2.46, 2.88, LAND + .14, 7.56)
    fun reach(t: Double) = pulse(t, SPLASH + .06, PICKUP, PICKUP + .05, 3.16)
    fun lift(t: Double): Double {
        val u = t - 3.00
        val pull = 18.0 * glide(u, 0.0, 1.13) + 1.85 * pulse(u, .66, 1.13, 1.13, 1.6)
        val hover = 1.25 * sin((u - 1.13) * 4.4) * pulse(t, 4.13, 4.58, 5.82, 6.16)
        if (t < 6.17) return pull + hover
        // Still moving at contact. The compression and the outward rings start
        // on landing, rather than easing to a stop above the surface.
        return segment(t, 6.17, LAND, 18.0, 0.0, 0.0, -26.0)
    }

    // The beam delivers it to outstretched hands. The last .35 s are
    // the pilot drawing it up to eye level, not more free flight.
    fun take(t: Double) = segment(t, PASS, READ - .35, .0, 1.0, .0, .42)
    fun drawIn(t: Double) = glide(t, PASS, READ - .35)
    fun gather(t: Double) = pulse(t, 3.86, PASS, 4.87, READ - .35)
    fun dropX(t: Double): Double {
        val offset = when {
            t < RELEASE -> return x(t)
            t < SPLASH -> segment(t, RELEASE, SPLASH, 39.0, 20.0, -32.0, -16.0)
            else -> segment(t, SPLASH, PICKUP, 20.0, 19.0, -5.0, 0.0)
        }
        return dock + facing * offset
    }

    fun dropY(t: Double, water: Double): Double {
        if (t < RELEASE) return y(t) + 9
        val sec = SPLASH - RELEASE
        // About 115 px/s² at y=187; the exact plane is fixed at launch.
        val gravity = 2 * (water - 132 - 20 * sec) / (sec * sec)
        if (t < SPLASH) {
            val age = t - RELEASE
            return 132 + age * (20 + .5 * gravity * age)
        }
        // Keep the entry speed, bury the bottom two rows, then let the
        // displaced water lift the spine without a second airborne bounce.
        val q = unit((t - SPLASH) / .18)
        val r = 1 - q
        return water + (20 + gravity * sec) * .18 * q * r * r * r
    }
}
