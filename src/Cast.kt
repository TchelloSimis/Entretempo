package com.tchellosimis.entretempo

import kotlin.math.*

/** One deterministic timeline per lake. Sprite runs are shared; poses are not. */
class Cast(seed: Int) : Actors {
    // The standalone actor layer is also used in the reference suite. Lago installs
    // a program once, after loading the local history and before the first frame.
    var program: Director? = null
        private set
    fun host(director: Director) { check(tick < 0); program = director }
    private var saucerWaiting = false
    private val occupied get() = program?.reserved == true || saucerWaiting

    private var parcelWater = 187
    private fun launchSaucer() {
        saucerWaiting = false
        shipAt = t
        val heading = when {
            x < 55 -> 1
            x > 184 -> -1
            tick < flipAt -> -dir
            else -> dir
        }
        if (heading != dir && tick >= flipAt) { turning = t; flipAt = tick+18 }
        else if (heading == dir && tick < flipAt) flipAt = -1
        flight.start(x, heading)
        // Predict the duck's waterline on the impact tick. Its subsequent
        // bob must not move the falling book, its reflection or its rings.
        val distance = drift + abs(flight.dock-x)
        val contact = t + floor(Flight.SPLASH/dt)*dt
        parcelWater = rnd(187+3*sin(phase+distance*.036)+sin(contact*2.07+phase)*.65)
        hold = t+Flight.END
    }
    private val frogCue: (Double, Double) -> Unit = { px, py -> visit("frog",px,py,true) }
    private fun directFestival(d: Director, p: Palette) {
        val hadShow=d.active
        val waitingForThird = floor(view.hour)==21.0 && taps.isNotEmpty() && t-taps.first()<4
        val clear=walker==null && event==null && bug==null && t-shipAt>=Flight.END && t>=hold && sleep<.1 && !waitingForThird
        if (floor(view.hour)!=21.0) saucerWaiting=false
        if (saucerWaiting && clear && !hadShow) launchSaucer()
        d.watch(t,view,night,clear && t-shipAt>=Flight.END && !saucerWaiting,frogCue)
        if (!hadShow && d.active) d.stageVisit(view,p,night,x)
        if (hadShow && !d.active) {
            nextFly=max(nextFly,t+2.0)
            if(d.yieldToClassic(t)) encore=t+.32
        }
        if(d.active && t>hold && t-bath>2.5) {
            when (d.reaction(t)) {
                1 -> answer()
                2 -> flap()
                3 -> nodAt=t
            }
        }
    }
    private class Run(val key: Char, val x: Int, val y: Int, val width: Int)

    private companion object {
        const val dt = 1.0 / 30
        val sides = intArrayOf(-1, 1)
        fun rnd(v: Double) = floor(v + .5).toInt()
        fun clamp(v: Double) = v.coerceIn(0.0, 1.0)
        fun ease(v: Double): Double {
            val q = clamp(v)
            return q*q*(3-2*q)
        }
        fun lerp(a: Double, b: Double, q: Double) = a+(b-a)*q
        fun arc(t: Double, a: Double, b: Double, c: Double, d: Double) =
            ease((t-a)/(b-a)) - ease((t-c)/(d-c))

        fun cut(x: Int, y: Int, rows: String): Array<Run> {
            val runs = ArrayList<Run>()
            rows.split('/').forEachIndexed { row, line ->
                var l = 0
                while (l < line.length) {
                    var r = l+1
                    while (r < line.length && line[r] == line[l]) r++
                    if (line[l] != '.') runs.add(Run(line[l], x+l, y+row, r-l))
                    l = r
                }
            }
            return runs.toTypedArray()
        }

        val hull = cut(-12,-9,
            "ii...........iiiiii/.iwiii..iiiiicwwwwwi/.icwwwiiwwwwwwwwwwwi/..icwwwwwwwwwwwwwwwwi/...iswwwwwwwwwwwwwwwi/...isccwwwwwwwwwwwwwi/....isccccwwwwwwwwwci/.....issccccccccccsi/......iisssssssssii/........iiiiiiiii")
        val breast = cut(-8,-9,
            ".....iiiiii/...iiwwwwwwii/..iwwwwwwwwwwi/.icwwwwwwwwwwci/iswwwwwwwwwwwwsi/isccwwwwwwwwccsi/.iscwwwwwwwwcsi/.issccccccccssi/..iissssssssii/....iiiiiiii")
        val wing = arrayOf(
            cut(-9,-7,".....ccccc/...cwwwwwwc/.ccwwwwwwwwc/.sccwwwwwccs/..sssscccss/.....ssss"),
            cut(-10,-9,"iii/icci/.iwwiiiiii/.icwwwwwwwi/..icwwwwwwwi/..iscccwwwwc/...iissccccs/......issss"),
            cut(-10,-13,"ii/iwi/iwwii/iwcwwii/iwwcwwwii/.icwwwwwwi/.iwwcwwwwwi/..icwwwwwwwi/...icccwwwwc/....isscccs/......isss"),
            cut(-9,-17,".ii/.iwi/.iwwi/iiwwii/iwcwwii/iwwcwwwi/.icwcwwi/.iwwcwwwi/..icwwwwwi/..icwcwwwi/...icwwwwwi/....icwwwwc/.....isccs/.......ss")
        )
        val collar = cut(-4,0,"irrrryrri/.arrryrri/..iaaari")
        val ribbon = arrayOf(cut(-7,0,"...iiaai/.iirrrr/iarrrai/..iai"),cut(-8,-1,"ii/irriii/.irrrrrai/.iaaaai"),cut(-8,-3,"i/irii/iarrii/.irrrrri/..iaaaai"))
        val head = cut(-5,-10,
            "...ii/....iwiii/..iiwwwwwii/.iwwwwwwwwwi/.iwwwwwwwwwi/icwwwwwwwwwi/icwwwwwwwwwi/iswwwwwwwwwi/.icwwwhhwwi/..isccwwwci/...iscwwwc")
        val quarter = cut(-5,-10,
            "...ii/....iwiii/..iiwwwwwii/.iwwwwwwwwwi/.iwwwwwwwwwi/icwwwwwwwwwi/icwwwwwwwwwi/icwwwwwwwwwi/.icwhhwwwwi/..isccwwwci/...iscwwwc")
        val face = cut(-6,-10,
            ".....ii/......iwi/...iiiwwwii/..iwwwwwwwwi/.iwwwwwwwwwwi/.iwwwwwwwwwwi/.icwwwwwwwwwi/.icwwwwwwwwwi/.ichhwwwwwhhi/..isccwwwwci/...isccwwcs")
        val bill = cut(5,-4,"iyyyii/yyoyyyi/iooooi/.iiii")
        val quack = cut(5,-5,".iiii/iyyyyoi/iiiiii/iaai/iiooi/..ii")
        val nose = cut(-3,-3,".iyyyi/iyyyyoi/.ioooi/..iii")
        val shout = cut(-3,-4,"..iii/.iyyyyi/iyyyyyoi/.iaaai/.ioooi/..iii")
        val dive = cut(-10,-10,
            "iii/iwciii/.iwwwciii/.iwwwwwwwii/..icwwwwwwwii/..icccwwwwwwwii/...isccwwwwwwwwi/....issccwwwwwwwi/.....iissccwwwwwci/.......iissccwwrai/.........iiissraai")
        val upend = cut(-6,-14,
            "..ii/..iwi/..icwi/..iwwwii/.icwwwwi/.icwwwwwi/.icwcwwwii/icwwccwwwwi/iscwwcwwwwi/iscwwcwwwwi/isccwwwwwci/.iscwwwwwci/.isccwwwwsi/..isccwrri/..iissraai")
        val leg = cut(-1,0,"ioi/ioi/ioi/iyoi/ioooi/.iiii")
        val web = cut(-6,-4,"ii/iyi/iyoii/.ioooii/..iiiooi/.....iii")
        val oar = cut(-1,0,"ioi/.ioiii/.iyyyoi/..iooi/...ii")
        val ship = cut(-18,-14,
            "...............iiiiiii/.............iigggggggii/............igvttttttttgi/...........igvtuuuuuuuutgi/..........igvtuunnnnnnnutgi/..........igvuunnnnnnnnnuti/.........igtuunnnnnnnnnnuuti/.........igtunnnnnnnnnnnnuui/.........iunnnnnnnnnnnnnnnui/........iiuuuuuuuuuuuuuuuuuii/......iigggggggggggggggggggggii/....iiccwwwwwwwwwwwwwwwwwwwwwccii/..iiccwwwccccccccccccccccccccccssii/.iissssssssssssssssssssssssssssssssi/igggggggggggggggggggggggggggggggggggi/iuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuui/.innnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnni/..iunnnnnnnnnnnnnnnnnnnnnnnnnnnnnui/...iiuuuuuuuuuuuuuuuuuuuuuuuuuuuii/.....iibbbbbbbbbbbbbbbbbbbbbbbii/.......iiiiiiigggggggggiiiiiii/..............iiiiiiiii")
        val reader = cut(-5,-13,
            ".....f/.....g/...ggggg/..ggggggg/.tinngnnit/.tinngnnit/..tgggggt/...ttgtt/..tgtgtgt")
        val folded = cut(-4,-6,".iiiiiii/irrrrrrai/irryrrrai/irryrrrai/irrrrrrai/iawwwwfai/.iiiiiii")
        val opening = cut(-4,-5,"vv.....vv/rvv...vvr/rvvv.vvvr/rfffvfffr/rvvvfvvvr/.rrrvrrr/...rrr")
        val book = cut(-6,-5,
            ".vvv.....vvv/rvvvff.ffvvvr/rvuvvfvfvvuvr/rfffffvfffffr/rvvvvvcvvvvvr/.rrrvvcvvrrr/....rrarr")
        val canopy = cut(-10,-23,
            "..........i/........irri/.....iirryrrrii/...iirrrryrrrrrii/..irrrrrryrrrrrrri/.irrrrraayrrraaarri/irrrraaaarraaaaarari/iaaiiaaaiiaaaiiaaaai")
        val coat = cut(-3,-15,
            ".iiiii/ijjjjji/ijjhhhi/.ijhhii/..ihhi/.iyyrii/.iyyyoi/iyyyyoi/iyyyyoi/ioooooi/iiiiiii")
        val shirt = cut(-3,-15,
            ".iiiii/ijjjjji/ijjhhhi/.ijhhii/..ihhi/.irrrri/.iwwwwi/.ibbbbi/.iwwwwi/.ibbbbi/.iiiiii")
        val dog = cut(-5,-7,
            ".......iiii/......iyyyyi/......ikyyiyi/.iiiiikkyywwi/iyyyyyiryiii/iykyyyywi/.kkkkkki")
        val ears = cut(-5,-8,
            ".......ii/......iki/......ikk/......ikk")
        val adult = cut(-13,-14,"................ii..ii/...............ijjiijji/....iiiiiiiiiiijhhkkji/..iihhhhhhhhhhhkkhhhkkii/.ihhhhkhhkhhhkkkhhiiihhhii/ihhkhhhhhhhkhkkkkkiikkkkkji/ihhhhhkhkhhhkkkhhkkkkkkkjji/ikhkhhhhhhkkkkkkkkkkkjjjjii/ikkkkkkkkkkkkkkkkkkkjjjiii/ijkkkkkkkkkkkkkkkkkkkiii/.ijjjkkkkkkkkkkkkkjji/..ijjjjjjjjjjjjjjjji/...iijjjiiiiiiijjii")
        val cub = cut(-7,-9,"........ii.ii/..iiiiiiihijji/.ihhhhhhhhhkki/ihhhhhkhhhihhkii/ihhkhhhhkkhkkjji/ikkkkhkkkkjjiii/.ijjjkkjjjji/..ijjjjjjji")
        val frog = cut(-7,-9,"..iiii...iiii/.iiyyi...iyyi/.iyiiviiiiyii/.ittitttttiti/..itttvttttti/.iuttiiiiiiui/iutttttllttti/iuttuvvvvutui/.iiuuuiiuuii")
        val carp = cut(-8,-5,"........oo/......iroooi/i...iiowoyyyii/oiiiroowwywiyyi/ooirowwowwywwwoi/oiiirooooooowwi/i...iiiowwwiii/.......iroi")
        val heron = cut(-9,-14,"...........iiii/..........iwyiwiiiiii/.........iswwwiyyyyyyyy/..........iwwiiii/..........iswi/...........iswi/............iwi/.....iiiiiiiswi/...iiwwwwwwwwwi/.iissccwwwwwssi/iiisssssccssii/...iiiiiiiii")
        val bloom = cut(-3,-3,"..rr.../.rryr../rryyrrr/.rrrr../..rr...")
        val owlet = cut(-7,-14,"ii...........ii/ijii.......iiji/.ijjiiiiiiijji/.ijhhjjjjjhhji/.ihwwwjjjwwwhi/.iwyiywhwyiywi/.iwyiywhwyiywi/.ijwwwjyjwwwji/..ijjhhoyhjji/..ijhcccccjji/..ijschchcsji/..ijjcccccjji/...ijjsssjji/....iiiiiii")
    }

    private lateinit var frame: IntArray
    private val colors = IntArray(128)
    private val reflected = IntArray(128)
    private var palette: Palette? = null
    private var dark = false

    private fun paints(p: Palette, night: Boolean) {
        if (p == palette && dark == night) return
        palette = p
        dark = night
        fun mix(a: Int, b: Int, q: Double): Int {
            fun ch(n: Int) = rnd(lerp((a ushr n and 255).toDouble(), (b ushr n and 255).toDouble(), q))
            return -0x1000000 or (ch(16) shl 16) or (ch(8) shl 8) or ch(0)
        }
        fun tint(c: Int) = mix(c, p.shade, if (night) .26 else .04)
        fun set(key: Char, c: Int) {
            colors[key.code] = c or -0x1000000
            reflected[key.code] = mix(c, p.water, if (night) .61 else .52)
        }
        set('i',mix(p.ink,0x150e20,.36)); set('b',p.shade); set('d',p.mid)
        set('w',tint(0xfffcdf)); set('c',tint(0xefdbc2)); set('s',tint(0xb4b4b8))
        set('r',tint(0xf34a36)); set('a',tint(0x932939)); set('o',tint(0xef8129)); set('y',tint(0xffcf54))
        set('h',tint(0xf5a479)); set('k',tint(0xb96345)); set('j',tint(0x78403a))
        set('l',mix(p.cream,p.water,.34)); set('m',mix(p.ink,p.water,.56))
        set('g',0x9bffe5); set('f',0xffec84); set('t',0x50c3b5); set('u',0x326073)
        set('v',0xeffff1); set('n',0x182035)
    }

    private fun bar(color: Int, x: Int, y: Int, w: Int = 1) {
        val l = max(0,x)
        val r = min(240,x+w)
        if (l >= r || y !in 70..213) return
        val a = color ushr 24
        for (i in y*240+l until y*240+r) {
            frame[i] = if (a == 255) color else {
                val bg = frame[i]
                fun blend(n: Int) = (((color ushr n and 255)*a + (bg ushr n and 255)*(255-a)+127)/255) shl n
                -0x1000000 or blend(16) or blend(8) or blend(0)
            }
        }
    }
    // Capture only actor ink from the presented pose, not the mirrored bars in
    // the water. A trailing cub and a frog in midair can leave the launch area.
    private var recording = false
    private val animal = java.util.BitSet(240 * 214)
    private fun animalAt(px: Double, py: Double): Boolean {
        if (px !in 0.0..239.0 || py !in 70.0..213.0) return false
        val lake = program?.scenery
        if (lake?.behindLeaves(px,py) == true) return false
        val x = rnd(px); val y = rnd(py)
        for (j in max(70,y-4)..min(213,y+4)) for (i in max(0,x-4)..min(239,x+4)) {
            if (animal[j*240+i] && lake?.behindLeaves(i.toDouble(),j.toDouble()) != true) return true
        }
        return false
    }
    private fun dot(k: Char, x: Int, y: Int, w: Int = 1) {
        if (recording && y in 70..213 && x < 240 && x+w > 0 && w > 0)
            animal.set(y*240+max(0,x), y*240+min(240,x+w))
        bar(colors[k.code],x,y,w)
    }
    private fun dot(k: Char, x: Double, y: Double, w: Int = 1) = dot(k,rnd(x),rnd(y),w)
    private fun line(k: Char, x: Double, y: Double, endX: Double, endY: Double) {
        val n = maxOf(1.0,abs(endX-x),abs(endY-y))
        for (i in 0..n.toInt()) dot(k,lerp(x,endX,i/n),lerp(y,endY,i/n))
    }
    private fun line(k: Char, x: Int, y: Int, endX: Int, endY: Int) =
        line(k,x.toDouble(),y.toDouble(),endX.toDouble(),endY.toDouble())
    private fun stamp(sprite: Array<Run>, x: Int, y: Int, dir: Int = 1) {
        for (r in sprite) dot(r.key,x+dir*r.x-(if (dir<0) r.width-1 else 0),y+r.y,r.width)
    }

    // A reflected run is displaced *after* horizontal mirroring. Gaps break up the image.
    private val shift = IntArray(20)
    private inner class Surface(val cx: Double, val water: Double, val dir: Int) {
        fun span(k: Char, x: Int, y: Double, w: Int = 1) {
            val row = rnd(y)
            if (row > water) return
            val l = cx+dir*x-(if (dir<0) w-1 else 0)
            dot(k,rnd(l),row,w)
            val d = water-row+1
            if (d == 4.0 || d == 10.0 || d == 15.0 || d > 19) return
            val i = d.toInt()
            val dx = if (d != i.toDouble()) rnd((.5+d*.105)*sin(t*3+d*1.35)+sin(d*.5-t*2)) else {
                if (shift[i] == Int.MIN_VALUE) shift[i] = rnd((.5+d*.105)*sin(t*3+d*1.35)+sin(d*.5-t*2))
                shift[i]
            }
            bar(reflected[k.code],rnd(l+dx),rnd(water+d),w)
        }
        fun span(k: Char, x: Int, y: Int, w: Int = 1) = span(k,x,y.toDouble(),w)
        fun put(sprite: Array<Run>, x: Int, y: Double, flip: Int = 1) {
            for (r in sprite) span(r.key,x+flip*r.x-(if (flip<0) r.width-1 else 0),y+r.y,r.width)
        }
        fun put(sprite: Array<Run>, x: Int, y: Int, flip: Int = 1) = put(sprite,x,y.toDouble(),flip)
    }

    private fun ripples(x: Double, y: Double, dir: Int, speed: Double, impact: Double) {
        // A paddle stroke leaves a narrow V. No travelling wake when moored,
        // turned to camera, upside down, or carried clear of the water.
        val drive = min(1.0,speed)*(1-pose.look)*(1-pose.depth)
        if (drive>.06 && pose.lift==0) for (k in 0..1) {
            val q = (drift*.145+k*.5)%1
            val dx = (9+q*(4+drive*10))*dir
            val w = rnd(6*drive*sin(PI*q))
            val h = rnd(1+q*3)
            if (w>0) {
                dot('l',x-dx-w/2,y-h,w)
                dot('m',x-dx-w/2-dir*2,y+h,w)
            }
        }
        // These rings stay where the bill or breast touched, even if a
        // visitor sends us to a different channel while they are spreading.
        val billAge = present-pose.sipAt
        if (billAge>=0 && billAge<.76) {
            val q = billAge/.76
            val w = rnd(4*(1-q))
            for (s in sides) dot('l',pose.sipX+s*rnd(1+9*q)-w/2,pose.sipY+rnd(2*q),w)
        }
        if (impact<0 || impact>=1.2) return
        val u = impact/1.2
        val w = rnd(8*sin(PI*u))
        for (s in sides) {
            val a = pose.waterX+s*rnd(7+16*u)
            dot('l',a-w/2,pose.waterY+rnd(u*4),w)
            dot('m',a-w/2,pose.waterY-rnd(u*4),w)
            for (k in 0..1) {
                val age = impact-k*.055
                val v = pose.jet-k*13
                val h = age*(v-112.5*age)
                if (age>=0 && h>.25) dot('w',pose.waterX+s*rnd(7+age*(20+6*k)),
                    pose.waterY-rnd(h),if (age<.09) 2 else 1)
            }
        }
    }

    // Near shore: about twice the scale of the path. One downstroke,
    // 60 px/s up, 225 px/s² down; the second spread brakes the pitch.
    private val duckPush = 8*dt
    private val duckLand = 24*dt
    private fun duckHop(age: Double): Double {
        val u = clamp((age-duckPush)/(duckLand-duckPush))
        return 32*u*(1-u)
    }

    private fun duckSettle(age: Double, velocity: Double): Double {
        if (age<0 || age>.84) return .0
        return velocity/9.5*sin(9.5*age)*exp(-4.3*age)
    }

    private class Pose {
        var x = 0; var y = 0; var lift = 0; var pressed = 0; var flap = 0
        var depth = 0.0; var rest = 0.0; var look = 0.0
        var blink = false; var call = false
        var tipX = 0; var tipY = 0; var reach = 0.0
        var neck = .0; var pitch = .0; var delighted = false
        var sipAt = -10.0; var sipX = 0; var sipY = 0
        var waterX = 0; var waterY = 0; var jet = .0
    }
    private val pose = Pose()
    private fun Pose.duckNeckX() = rnd(5*(1-look)-6*rest+3*sin(PI*depth)-tilt+2*reach)
    private val duckRoll = cut(-8,-12,
        "ii/iwi/icwii/.iwwwii/.icwwwwii/..icwwwwwii/..iccwwwwwii/..isccwwwwwii/...iscwwwwwwi/...isccwwwwwci/....issccwwwci/.....iisscwrai/.......iissrai")

    private fun Surface.duckTail(base: Int, depth: Double) {
        val out = ease((depth-.47)/.45)
        if (out>0) {
            val pedal = sin((present-bath-.6)*13)*out
            for (side in sides) {
                val foot = base+4-rnd(12*out+side*2*pedal)
                put(web,side*rnd(1+out),foot,-side)
            }
        }
        when {
            depth<.6 -> put(dive,rnd(5*(depth-.4)),base-rnd(4*(depth-.35)))
            depth<.8 -> put(duckRoll,rnd(6*(depth-.6)),base-rnd(5*(depth-.6)))
            else -> put(upend,1,base+rnd(4*(1-depth)))
        }
    }

    // Tip the tail and folded wing up together before exposing the feet.
    private fun Surface.duckPitch(sprite: Array<Run>, base: Int, depth: Double) {
        for (r in sprite) for (i in r.x until r.x+r.width)
            span(r.key,i,base+r.y+rnd(i*depth*.59))
    }

    private fun Surface.duckEye(x: Int, y: Int, closed: Boolean, smile: Boolean) {
        if (smile) {
            span('i',x-1,y); span('i',x,y-1); span('i',x+1,y)
        } else if (closed) span('i',x-1,y,2)
        else { span('i',x,y-1); span('i',x,y) }
    }

    private fun duck() = with(pose) {
        val ship = present-shipAt
        val f = present-beat
        // Flight overwrites lift at presentation time. Finish a hop already
        // in progress when the third tap summons the ship, without tinting it.
        if (f>=0 && f<1.5) lift = rnd(duckHop(f))
        val lit = ship in 3.0..Flight.LAND
        val base = y-lift+pressed
        val white = colors['w'.code]
        val shadow = colors['c'.code]
        if (lit) { colors['w'.code] = colors['v'.code]; colors['c'.code] = colors['g'.code] }
        ripples(x.toDouble(),y.toDouble(),dir,speed/6,present-splash)
        val front = look>.76
        val turning = look>.24
        val lean = depth>.35
        val tucked = rest>.5
        val nx = duckNeckX()
        val ny = base-7+rnd(4*rest+20*depth-2*tilt+neck+6*reach)
        val bend = max(reach,max(pitch,min(1.0,3*depth)))
        tipX = x+dir*(nx+9)
        tipY = ny-rnd(tilt)-3+rnd(4*bend)
        with(Surface(x.toDouble(),y.toDouble(),dir)) {
            if (lift>0) {
                if (lit) {
                    val kick = sin(10*(ship-3))
                    val toes = rnd(4*ease((lift-1)/7.0))
                    put(leg,-3,base-5+toes+rnd(kick))
                    put(oar,3,base-4+toes-rnd(kick))
                } else {
                    // Feet trail folded against the belly, not hanging
                    // below the collision point on the way back down.
                    put(oar,-4,base-4,-1)
                    put(oar,1,base-4,-1)
                }
            }
            if (lean) duckTail(base,depth) else {
                if (flap>1 && !front) put(wing[flap],4,base-1)
                if (front && flap>0) for (s in sides) put(wing[flap],3*s,base,-s)
                if (depth>.06 && !front) duckPitch(hull,base,depth)
                else put(if (front) breast else hull,0,base)
                for (j in ny until base-6) {
                    span('i',nx-4,j,9); span('c',nx-3,j,7); span('w',nx-2,j,5)
                }
                if (reach>.12) {
                    put(wing[flap],0,base)
                    put(collar,nx-2,base-7)
                }
            }
            // Continue to clip the head independently as the tail rotates.
            if (ny-10<=y) {
                if (front) {
                    put(face,nx,ny)
                    for (s in sides) duckEye(nx+3*s,ny-5,blink,delighted)
                    put(if (call) shout else nose,nx,ny)
                } else {
                    val side = if (tucked) -1 else 1
                    put(if (turning) quarter else head,nx,ny,side)
                    val ey = ny-4+rnd(pitch)
                    duckEye(nx+3*side,ey,blink || tucked,delighted)
                    if (turning && !blink) span('i',nx+5*side,ey)
                    if (turning) put(if (call) shout else nose,nx+4*side,ny,side)
                    else if (bend>0) {
                        for (r in if (call) quack else bill) for (i in r.x until r.x+r.width)
                            span(r.key,nx+i,ny+r.y-rnd(tilt)+rnd((i-4)*bend*.8))
                    } else put(if (call) quack else bill,nx,ny-rnd(tilt),side)
                }
            }
            if (!lean && !front && reach<=.12) {
                if (depth>.06) duckPitch(wing[0],base,depth) else put(wing[flap],0,base)
            }
            if (!lean && depth<.29 && rest<.5 && reach<=.12) {
                if (!front && flap<2) put(ribbon[rnd(1+sin(t*3.7))],nx-3,base-8+rnd(depth*8))
                put(collar,nx,base-7+rnd(depth*10))
            }
            if (front && !lean) for (s in sides) {
                span('s',7*s,base-4); span('c',7*s,base-5)
            }
        }
        if (lit) { colors['w'.code] = white; colors['c'.code] = shadow }
        if (lift==0 && !(ship>3 && ship<Flight.LAND)) {
            val radius = rnd(9-4*depth-2*look)+min(1,max(0,pressed))
            dot('m',x-radius,y,2*radius+1)
            dot('l',x+dir*radius-2,y,4)
            dot('l',x-dir*radius-1,y+1,3)
        }
    }

    // The projector is bolted to the keel. The water lights up only after
    // the cone reaches it. A correction across the last few pixels of drift
    // keeps the pool underneath the load, not underneath the pilot's head.
    private fun saucer(u: Double) {
        val x = rnd(flight.x(u))
        val y = rnd(flight.y(u))
        val bank = flight.bank(u)
        val beam = flight.beam(u)
        val aperture = y+8
        val gather = flight.gather(u)
        val dockX = pose.x + flight.facing*rnd(2 + gather*4)
        if (beam > 0) {
            val height = max(1,pose.y-aperture)
            val h = if (beam == 1.0) height else (height*beam).toInt()
            // The moving ribs reverse when the pilot lowers the duck.
            val flow = floor((u-2*max(.0,u-6.17))*23).toInt()
            for (j in 0 until h) {
                val q = j.toDouble()/height
                val centre = rnd(lerp(x.toDouble(),dockX.toDouble(),q))
                val w = 4 + rnd(13*q+6*gather*sin(q*PI))
                val yy = j+aperture
                bar(0x2468f7db,centre-w,yy,2*w+1)
                if (j%3!=0) { dot('t',centre-w,yy); dot('t',centre+w,yy) }
                val band = (j+flow)%21
                if (band==0 || band==1) {
                    dot(if (band==0) 'g' else 't',centre-w+1,yy,3)
                    dot(if (band==0) 'g' else 't',centre+w-3,yy,3)
                } else if (j%2==0) {
                    for (i in -w+2 until w-1) if ((i+j)%4==0) bar(0x556fffe5,centre+i,yy)
                }
            }
            // Start at the rim; only then does the light spread into the lake.
            if (h==height) {
                val pool = arc(u,2.88,3.13,Flight.LAND,Flight.LAND+.14)
                for (j in 0..4) {
                    val rim = 17-j*2+rnd(1.6*sin(u*5+j))
                    val width = rnd((rim-3)*pool-j*.6)
                    if (width>0) for (s in sides) {
                        val left = dockX+s*rim-(if (s>0) width-1 else 0)
                        dot(if (j%3==0) 't' else 'u',left,pose.y+2*j,width)
                        if (j<2) dot('g',dockX+s*rim,pose.y+2*j)
                    }
                }
                if (pose.lift>2) {
                    val w = 10-pose.lift/4
                    dot('m',pose.x-w,pose.y,2*w+1)
                }
            }
        }
        // Pixel shear of the hull, cabin and position lights about one axle.
        for (r in ship) for (i in r.x until r.x+r.width) dot(r.key,x+i,y+r.y+rnd(bank*i))
        val port = x+flight.facing*rnd(2*arc(u,1.48,2.20,2.80,3.56))
        val nod = deliveryNod(u)
        stamp(reader,port,y+nod)
        for (s in sides) {
            if (nod==2) dot('g',port+2*s-(if (s<0) 1 else 0),y+nod-9,2)
            else if (u>1.42) dot('v',port+2*s+flight.facing*rnd(arc(u,1.42,1.89,2.72,3.35)),y+nod-8)
        }
        dot('v',x-8,y-8+rnd(-8*bank),2)
        dot('v',x-7,y-9+rnd(-7*bank),2)
        dot('g',x+8,y-7+rnd(8*bank))
        for (j in -2..2) {
            val lit = (floor(u*5).toInt()+j+2)%5==0
            val light = if (lit) 'v' else if (j%2!=0) 'f' else 'r'
            dot(light,x+6*j-1,y+2+rnd(bank*6*j),3)
        }
        val thrust = arc(u,.86,1.48,1.88,2.74)+ease((u-8.18)/.77)
        for (d in sides) {
            val cx = x+11*d
            val base = y+4+rnd(bank*11*d)
            dot('u',cx-2,base,5); dot('g',cx-1,base,3)
            val plume = rnd((4.3+.45*sin(u*20))*thrust)
            val jet = if (u<3) -flight.facing else flight.facing
            for (i in 1..plume) dot(if (i==1) 'v' else 't',cx-1+i/2*jet,base+i,if (i<3) 3 else 1)
        }
        // The two catches separate and retract as the load slips free.
        if (u<1.73) for (s in sides) {
            val px = x+s*(5+rnd(2*ease((u-1.27)/.19)))
            val py = y+9-rnd(5*ease((u-Flight.RELEASE)/.33))
            line('i',px,y+4,px,py); dot('t',px,py-1); dot('g',px-s,py)
        }
        deliveryWake(u)
    }

    private fun deliveryNod(u: Double) = rnd(2*arc(u,7.51,7.78,7.84,8.12))

    private fun deliveryWake(u: Double) {
        val age = u-Flight.SPLASH
        if (age in .0..1.35) {
            val sx = flight.dropX(Flight.SPLASH)
            rings(sx,parcelWater.toDouble(),age/1.35)
            // The leading edge throws more water in the direction of travel.
            for (s in sides) for (i in 0..1) {
                val speed = 33.0-9*i-3*s
                val rise = age*(speed-57.5*age)
                val px = sx+flight.facing*s*(3+i+age*(15-4*s+6*i))
                if (rise>0) dot('w',px,parcelWater-rise,if (age<.12) 2 else 1)
            }
        }
        if (u !in 3.35..4.96) return
        // Drops peel off the rising hull with its upward speed. Different
        // release heights mean different return times even with the same g.
        for (s in sides) {
            val at = if (s<0) 3.41 else 3.69
            val sec = u-at
            if (sec<0) continue
            val h = flight.lift(at)
            val speed = (flight.lift(at+.01)-flight.lift(at-.01))*50
            val hit = (speed+sqrt(speed*speed+230*h))/115
            val px = pose.x+s*(7+5*min(sec,hit))
            if (sec<hit) {
                val py = pose.y-h-sec*(speed-57.5*sec)
                dot('l',px,py); dot('w',px,py-1)
            } else if (sec-hit<.28) {
                val w = rnd(8*(sec-hit))
                dot('l',px-w,pose.y.toDouble(),1+2*w)
            }
        }
    }

    // The beam reaches the red cover before the bill opens. Its two fine
    // rays terminate at the upper corners, then shorten into the projector.
    private fun parcelRays(u: Double, x: Int, y: Int, bx: Int, by: Int) {
        val length = by-6-(y+8)
        if (u<=4.05 || u>=Flight.READ || length<=0) return
        val end = rnd(length*ease((u-4.05)/.30))
        for (s in sides) for (i in 0..end) {
            val px = rnd(lerp(x+2.0*s,bx+3.0*s,i.toDouble()/length))
            if (i%4!=0) dot(if (i==end) 'v' else 'g',px,y+8+i)
        }
    }

    // Mirror only the rows above water, in phase with Surface. The lip of
    // the lake occludes the wet spine and the splash stays at the entry point.
    private fun coverPixel(k: Char, x: Int, y: Int) {
        if (y>parcelWater) return
        dot(k,x,y)
        val d = parcelWater-y+1
        if (d>19 || d==4 || d==10 || d==15) return
        if (shift[d]==Int.MIN_VALUE) shift[d]=rnd((.5+d*.105)*sin(t*3+d*1.35)+sin(d*.5-t*2))
        bar(reflected[k.code],x+shift[d],parcelWater+d)
    }

    private fun parcel(u: Double) {
        val side = flight.facing
        val pickup = ease((u-Flight.PICKUP)/.08)
        val detach = ease((u-Flight.PASS)/.22)
        val lipX = pose.tipX + side*4
        val lipY = pose.tipY + 2
        val sx = lerp(flight.dropX(u),lipX.toDouble(),pickup)
        val sy = lerp(flight.dropY(u,parcelWater.toDouble()),lipY.toDouble(),pickup)
        // After the bill releases it, do not tow the book with later kicks.
        val startX = lerp(sx,flight.dock+side*17,detach)
        val startY = lerp(sy,parcelWater-31.0,detach)
        val x = rnd(flight.x(u))
        val y = rnd(flight.y(u))
        val grasp = Flight.READ-.35
        val raise = clamp((u-grasp)/.35)
        val close = ease((u-8.14)/.48)
        val nod = deliveryNod(u)
        val held = y+4-5*(raise+raise*raise*(1-raise))+nod+2*close
        val bx = rnd(lerp(startX,flight.x(u),flight.drawIn(u)))
        val by = rnd(lerp(startY,held,flight.take(u)))
        parcelRays(u,x,y,bx,by)

        // Both arms leave the sill before the book arrives. The thumbs
        // remain on the near side, while the forearms pass behind the book.
        val reach = ease((u-grasp+.60)/.60)
        val span = 3+rnd(3*reach-2*close)
        val palm = if (u<grasp) y-5+rnd(7*reach) else by-2
        if (reach>0) for (s in sides) {
            val shoulder = x+s*3
            val wrist = x+s*span
            line('i',shoulder+s,y+nod-5,wrist+s,palm)
            line('t',shoulder,y+nod-5,wrist,palm)
        }
        val open = ease((u-4.91)/.52)-close
        val sprite = if (open<.18) folded else if (open<.79) opening else book
        val pitch = when {
            u<Flight.RELEASE -> flight.bank(u)*side
            u<Flight.SPLASH -> {
                val q = (u-Flight.RELEASE)/(Flight.SPLASH-Flight.RELEASE)
                .14*(1-q)+.41*sin(PI*q)
            }
            u>8.36 -> flight.bank(u)*side
            else -> .0
        }
        for (r in sprite) for (i in r.x until r.x+r.width) {
            val px = bx+side*i
            val py = by+r.y+rnd(pitch*i)
            if (u<Flight.PASS) coverPixel(r.key,px,py) else dot(r.key,px,py)
        }
        if (u in Flight.SPLASH..Flight.PICKUP) {
            dot('l',bx-4,parcelWater,4); dot('m',bx,parcelWater,5)
        } else if (u>Flight.PICKUP && u<=Flight.PASS) {
            dot('y',pose.tipX,pose.tipY); dot('o',pose.tipX,pose.tipY+1)
        }
        // One leaf turns; the small yellow duck on the new page makes
        // the reader look up and bow to the original before packing up.
        if (u>=Flight.READ && open>=.79) {
            val turn = ease((u-6.16)/.72)
            if (turn>.38) {
                dot('y',bx+side*3,by-4); dot('o',bx+side*4,by-4)
                dot('y',bx+side*3-1,by-3,3)
            }
            if (turn>0 && turn<1) {
                val edge = bx+side*rnd(5*cos(PI*turn))
                val tip = by-4-rnd(2*sin(PI*turn))
                line('u',bx,by-2,edge,tip+1)
                line('w',bx,by-3,edge,tip)
            }
        }
        if (reach>0) for (s in sides) {
            val thumb = x+s*span
            dot('i',thumb-1,palm+1,3)
            dot('g',thumb-(if (s>0) 1 else 0),palm,2)
            dot('t',thumb,palm-1)
        }
    }

    private class Walker(val dir: Int, val wet: Boolean) {
        var x = 120-131.0*dir; var owner = 120-151.0*dir
        var distance = 0.0; var pace = 0.0; var hop = 0.0
        var stopped = false; var greeted = false; var curious = false; var barked = false
        var since = -10.0; var v = if (wet) 16.0 else 12.0; var ownerSpeed = v
    }
    // One plant occupies half a cycle. During it dx/ddistance is -1, so
    // adding the moving hip keeps the planted shoe at one world coordinate.
    // Across the swing the heel rolls out, passes the other foot and lands.
    private fun stepX(phase: Double, cycle: Double): Double =
        cycle * (.25 - phase + ease(2*phase-1))
    private fun stepY(phase: Double): Double {
        val q = max(0.0, phase*2-1)
        return 4*q*(1-q)
    }

    // 15 px from crown to sole for 1.70 m on this path. The dog's feet
    // leave after braking, return at speed, then the elbows take the load.
    private fun greetingHeight(u: Double): Double {
        val flight = if (u < 1.0) (u-11*dt)*(27*dt-u) else (u-31*dt)*(43*dt-u)
        return (9.81*15/1.70)*.5*max(0.0,flight)
    }

    private fun walk(w: Walker) {
        val d = w.dir
        val now = present
        val u = now-w.since
        // Only project the remainder of a tick. Neither paws nor shoes advance
        // a second odometer when the display rate changes.
        val travel = w.pace+(now-t)*w.ownerSpeed
        val run = w.distance+(now-t)*w.v
        val owner = 120+d*(rnd(travel)-151)
        val x = 120+d*(rnd(run)-131)
        val gap = (w.x-w.owner)*d
        val pace = travel/12 % 1
        val speed = ease(w.ownerSpeed/9)
        val stride = cos(2*PI*pace)*speed
        val glance = arc(u,.02,.28,2.46,2.82)
        val lean = arc(u,.28,.74,2.07,2.72)
        val cue = arc(u,1.48,1.85,2.0,2.42)
        val pull = ease((gap-17)/2.8)
        val y = 150-rnd(.8*speed*abs(sin(2*PI*pace)))+rnd(lean)
        val torso = owner+d*rnd(lean+pull)
        val arm = torso+d*(4+rnd(lean+pull))
        val handY = y-7+rnd(lean-1.65*cue-pull)
        val jump = if (now==t) w.hop else greetingHeight(u)
        val cy = 150-rnd(jump)
        val load = arc(u,.13,.27,.31,11*dt)+arc(u,27*dt,.965,.99,31*dt)+
            arc(u,43*dt,1.52,1.57,1.74)
        val trot = ease(w.v/8)
        val cycle = run/6 % 1
        val back = cy-1+rnd(load-.62*trot*abs(sin(2*PI*cycle)))
        val collarX = x+d
        val collarY = back-5
        bar(0x63131a2a,owner-4,150,9)
        val cast = 6-rnd(.8*jump)
        bar(0x76131a2a,x-cast,150,cast*2+1)
        for (s in 0..1) {
            val phase = (pace+s*.5)%1
            val swing = stepY(phase)*speed
            val foot = 120+d*(rnd(travel+stepX(phase,12.0))-151)
            val sole = 150-rnd(2*swing)
            val hip = owner+d*(2*s-1)
            val knee = hip+d*rnd((foot-hip)*d*.5+1.6*swing+lean)
            line('i',hip,y-5,knee,sole-3)
            line('i',knee,sole-3,foot,sole-1)
            dot('i',min(foot,foot+d),sole,2)
            dot(if (s==0) 's' else 'c',foot,sole-1)
        }
        // Keep the grip on the shaft as the canopy tips towards the dog.
        if (w.wet) {
            val post = torso+d*(2+rnd(lean))
            line('c',post,y-19,arm,handY)
            stamp(canopy,post,y-2,d)
            dot('i',arm,handY+1)
        }
        val sleeve = if (w.wet) 'o' else 'r'
        val free = torso-d*rnd(3.5+1.7*stride+lean)
        line(sleeve,torso-d,y-9,free,y-6)
        dot('h',free,y-5)
        val faceX = torso+d*rnd(glance)
        val faceY = y+rnd(lean)
        for (r in if (w.wet) coat else shirt) {
            val head = r.y <= -11
            val dx = if (head) faceX else if (r.y == -5) owner else torso
            dot(r.key,dx+d*r.x-(if (d<0) r.width-1 else 0),(if (head) faceY else y)+r.y,r.width)
        }
        dot('i',faceX+d,faceY-13+rnd(glance))
        line(sleeve,torso+d,y-9,torso+3*d,y-7)
        line(sleeve,torso+3*d,y-7,arm,handY)
        if (cue>.5) dot('h',arm,handY+1)

        // The far side of the lead ducks behind the tail and saddle. Take
        // in slack at the cue; a tight line must never bow above the grip.
        val span = (collarX-arm)*d
        val chord = hypot(span.toDouble(),(collarY-handY).toDouble())
        val sag = min((15.5-3*lean-1.6*cue-chord).coerceAtLeast(.0)*.50,149.0-max(handY,collarY))
        var lastY = handY
        for (i in 1..span) {
            val f = i.toDouble()/span
            val row = rnd(lerp(handY.toDouble(),collarY.toDouble(),f)+4*f*(1-f)*sag)
            line('c',arm+d*(i-1),lastY,arm+d*i,row)
            lastY = row
        }
        dot('h',arm,handY)

        // Diagonal trot, then a play bow. Only the near forepaw offers a
        // reply. In the air gather all four; extend them before contact.
        val tuck = ease(jump/1.9)
        val offer = arc(u,1.68,1.92,if (w.curious) 2.5 else 2.24,2.65)
        for (s in sides) for (pair in sides) {
            val phase = (cycle + if (s==pair) .5 else .0)%1
            val ask = if (s==1 && pair==1) offer else .0
            val reach = lerp(stepX(phase,6.0)*(1-tuck)-pair*tuck,4.0,ask)
            // A six-pixel trot plants at half-integers; always break ties
            // towards the nose, even after hundreds of simulation steps.
            val paw = 120+d*(rnd(run+reach+1e-7)-131+pair*3)
            val sole = cy-rnd(stepY(phase)*trot+tuck+ask)
            val knee = x+pair*d*3
            val leg = if (s<0) 'i' else 'k'
            line(leg,knee,back-2,paw,sole-1)
            dot(leg,paw,sole)
            if (ask>.6) dot('w',min(paw,paw+d),sole,2)
        }
        val listen = arc(u,1.5,1.77,2.25,2.57)
        val bark = arc(u,.39,.51,.69,.81)+arc(u,1.06,1.15,1.29,1.4)
        val wag = rnd(lerp(1.2*sin(2*PI*cycle),2.0*sin(16*u),arc(u,.0,.23,2.79,3.36)))
        line('i',x-4*d,back-3,x-7*d,back-6+wag)
        line('y',x-4*d,back-2,x-7*d,back-5+wag)
        dot('w',x-7*d,back-5+wag)
        val front = listen>.5 || (w.curious && u in .0.. .28)
        val noseX = if (front) x-d else x
        val noseY = back+rnd(glance*.65*(1-bark)-bark-1.55*offer)
        // Split the original runs at the neck. The rump stays over the
        // planted feet when the muzzle points up or turns towards the lake.
        for (r in dog) {
            val head = r.y < -4 || r.y == -4 && r.x>0 || r.y == -3 && r.x>=3
            val dx = if (head) noseX else x
            dot(r.key,dx+d*r.x-(if (d<0) r.width-1 else 0),(if (head) noseY else back)+r.y,r.width)
        }
        if (front) {
            dot('i',noseX+3*d,noseY-5)
            dot('w',noseX+4*d,noseY-4)
            dot('i',noseX+5*d,noseY-4)
            dot('k',noseX+6*d,noseY-6)
        }
        val flop = arc(u,.31,.45,.57,.73)+arc(u,.99,1.12,1.21,1.36)
        val perk = arc(u,.03,.17,.26,.36)+arc(u,.65,.78,.89,.99)+arc(u,1.28,1.35,1.43,1.54)
        stamp(ears,noseX-d*(if (front) 1 else rnd(flop)),noseY+rnd(flop-perk),d)
        if (bark>.48 || listen>.48) {
            dot('i',noseX+6*d,noseY-3)
            dot('r',noseX+5*d,noseY-2)
            if (listen>.65) dot('r',noseX+5*d,noseY-1)
        }

        line('r',collarX,collarY,collarX+d,back-2)
        dot('y',collarX,collarY)
    }

    private class Bug(val start: Double, val t0: Double, val glow: Boolean, val duration: Double) {
        var x = start; var y = 148.0; var perched = false
        var departure = -1.0; var exit = 0.0; var sx = 0.0; var sy = 0.0
    }
    // The lateral course also selects the exit and how long that lane is
    // reserved when interrupted mid-flight. Keep it on the simulation clock.
    private fun visitorX(b: Bug, age: Double): Double {
        val u = age-b.duration
        if (u < 0) {
            val q = 1-(1-clamp(age/b.duration)).pow(1.65)
            return lerp(b.start,x+dir*21,q)+dir*7*sin(age*3)*(1-q)
        }
        val q = ease(u/1.45)
        return x+dir*(21-8*q+3*sin(u*5)*(1-q))
    }
    private fun visitorY(b: Bug, age: Double): Double {
        val u = age-b.duration
        val height = if (b.glow) 21.0 else 24.0
        if (u < 0) {
            val left = (1-clamp(age/b.duration)).pow(1.65)
            val sweep = if (b.glow) 5*sin(2.4*age) else 9*sin(3.2*age)
            return lerp(pose.y-height,148+sweep,left)
        }
        val q = ease(u/1.35)
        val dip = if (b.glow) -2*sin(PI*q) else 3*sin(2*PI*q)
        return pose.y-lerp(height,16.0,q)+dip
    }
    private fun visitorExit(b: Bug, age: Double) = clamp(age/(1.6+abs(b.exit-b.sx)/45))
    private fun visitorOutX(b: Bug, q: Double): Double {
        val bank = if (b.glow) .045*sin(2*PI*q) else .024*sin(4*PI*q)
        return lerp(b.sx,b.exit,q*(.68+.32*q)+bank*sin(PI*q))
    }
    private fun visitorOutY(b: Bug, age: Double, q: Double): Double {
        val push = clamp(age/(if (b.glow) 1.18 else .95))
        val lift = (if (b.glow) 21 else 26)*push*(2-push)
        val glide = if (b.glow) 3*sin(4*PI*q) else 5*sin(6*PI*q)
        return b.sy-lift-15*q+glide*ease(push)
    }

    private fun visitor(b: Bug) {
        val age = present-b.t0
        val u = age-b.duration
        val leaving = b.departure>=0
        val away = if (leaving) present-b.departure else .0
        val q = if (leaving) visitorExit(b,away) else .0
        val cx = if (present==t) b.x else if (leaving) visitorOutX(b,q) else visitorX(b,age)
        val cy = if (present==t) b.y else if (leaving) visitorOutY(b,away,q) else visitorY(b,age)
        // tipX/Y are established by duck() for THIS presentation. They must
        // never feed the fixed-step simulation or depend on a previous draw.
        val perch = if (b.perched) 1.0 else ease((u-away-.96)/.39)
        val grip = perch*(1-ease(away/.09))
        val x = rnd(cx+grip*(pose.tipX-(if (leaving) b.sx else cx)))
        // The top contour of the closed bill is tipY-1, not tipY.
        val y = rnd(cy+grip*(pose.tipY-3-(if (leaving) b.sy else cy)))
        if (b.glow) {
            val pulse = cos(5*age)
            val r = 2+rnd(1.2*(1+pulse))
            // Keep the bill's edge intact under the pool of light.
            for (j in -r..(if (grip>.5) 1 else r)) {
                val w = rnd(sqrt((r*r-j*j).toDouble()))
                bar(0x37fff27a,x-w,y+j,2*w+1)
            }
            val spread = if (grip>.8 || sin(32*age)>.3) 1 else 2
            for (s in sides) dot('g',x+s*spread,y-1)
            dot('i',x,y-1)
            dot('f',x-1,y,3); dot('v',x,y)
            dot('i',x,y+1)
        } else {
            // One slow opening on the beak, then cock the wings for takeoff.
            val rest = 1-1.55*arc(u,1.57,1.98,2.12,2.65)-1.8*ease((u-2.87)/.28)
            val flap = lerp(lerp(sin(age*26),rest,perch),-cos(27*away),ease(away/.08))
            for (s in sides) {
                dot('y',x+s,y)
                dot('r',x+s,y-1)
                when {
                    flap>.56 -> {
                        dot('i',x+s,y-3); dot('o',x+s,y-2)
                        dot('i',x+2*s,y-2); dot('i',x+2*s,y-1)
                    }
                    flap>-.48 -> {
                        dot('i',x+2*s,y-3); dot('i',x+3*s,y-2)
                        dot('o',x+2*s,y-2); dot('r',x+2*s,y-1)
                        dot('i',x+3*s,y-1); dot('i',x+2*s,y)
                    }
                    else -> {
                        dot('i',x+2*s,y-2); dot('i',x+3*s,y-1)
                        dot('o',x+2*s,y-1); dot('r',x+2*s,y)
                        dot('i',x+3*s,y); dot('i',x+2*s,y+1)
                    }
                }
            }
            dot('i',x,y-1); dot('i',x,y); dot('i',x,y+1)
        }
    }

    private fun rings(x: Double, y: Double, q: Double) {
        if (q<0 || q>1) return
        for (i in 0..3) {
            val w = rnd((1-q)*(6-i)+1)
            if (w>1) dot(if (i%2!=0) 'l' else 'm',x+(if (i<2) -1 else 1)*(3+15*q)-w/2.0,
                y+(if (i%2!=0) 1 else -1)*q*3,w)
        }
    }
    private class Event(val kind: String, val start: Double, val dir: Int, val ax: Double, val ay: Double,
                        val kids: Int, val bird: Boolean, var stop: Double, val room: Double) {
        // Keep depth stable through a hop. The frog on the near bank must
        // cross the duck's silhouette, not get erased by its reflection.
        val inFront = kind == "frog" && ay >= 190
        fun lane(now: Double): Double {
            if (room == 0.0) return .0
            val q = min((now-start)/1.78, (stop-now)/1.47).coerceIn(.0,1.0)
            return room*q*q*(3-2*q)
        }
        var x = Double.NaN // Boat becomes touchable after its first painted frame.
        var pause: Double? = null
        var call: Double? = null
        var fold: Double? = null
        var origin: Double? = null
        var scared = false; var startled = false; var answered = false
        // Integrate a short brake and push-off. The hold still costs 2.2 s,
        // but the family takes another half stride to settle on its feet.
        fun age(u: Double): Double {
            val at = pause ?: return u
            fun ramp(z: Double) = when {
                z <= 0 -> 0.0
                z < .4 -> z*z/.8
                else -> z-.2
            }
            return u-ramp(u-at)+ramp(u-at-2.2)
        }

        // Leap time runs in the air even if a tap stops the procession.
        // A cub still on the ground saves its bound for the departing butterfly.
        fun launch(kid: Int): Double {
            val leap = 7.64+kid*1.74
            val at = pause ?: return leap
            return if (at<leap-.24) max(leap+2.2,at+2.59+.18*kid) else leap
        }

        fun distance(u: Double, kid: Int = 0): Double {
            val a = age(u)
            var dist = (a-kid*1.74)*16-23
            if (kid>0) {
                val leap = launch(kid)
                // Fall behind, then catch up with a push from the hind feet.
                dist -= 5*ease((a-5.74-kid*1.74)/1.9)*(1-ease((u-leap+.08)/.72))
                pause?.let { dist += kid*1.4*arc(u-it,0.0,.55,2.2,2.87) }
            }
            return if (dir>0) dist else 239-dist
        }
    }

    private val present: Double get() = if (elapsed-t < 1e-8) t else elapsed

    private fun bankScene(e: Event) {
        val u = present-e.start
        when (e.kind) {
            "carp" -> shoal(e,u)
            "capy" -> family(e,u)
            "frog" -> hunt(e,u)
            "owl" -> owling(e,u)
            "boat" -> origami(e,u)
        }
    }

    private fun leapArc(q: Double) = 4*clamp(q)*(1-clamp(q))

    // Contact belongs to the water, not the travelling sprite. Split the
    // crown in the direction of travel; small drops fall back first.
    private fun bankWash(px: Int, water: Int, z: Double, d: Int, power: Int) {
        if (z<0 || z>=1.0) return
        rings(px.toDouble(),water.toDouble(),z)
        for (s in sides) for (j in 0..1) {
            val q = (z-.044*j)/(.24+.023*power+.053*j)
            if (q !in 0.0..1.0) continue
            val x = px+s*rnd(2+(4+j*4)*q)+d*rnd(q*power*.39)
            val y = water-rnd((power+j*2+s*d)*leapArc(q))
            dot('l',x,y+1); dot('v',x,y,if (q<.35) 2 else 1)
        }
    }

    private fun shoal(e: Event, u: Double) {
        val d = e.dir
        val start = rnd(e.ax)
        val far = start+d*(if (e.startled) 61 else 49)
        val near = (start+d*16).coerceIn(67,172)
        val shoal = if (e.bird) rnd(lerp(169.0,e.ay,.32)) else rnd(e.ay)+4
        val reply = if (e.startled) 1.98 else 1.81
        for (j in 0..1) {
            val side = if (j==0) d else -d
            val from = if (j==0) start else far
            val to = if (j==0) far else near
            val water = if (j==0) rnd(e.ay) else shoal
            // z=0 is the spine crossing the surface. The nose leads it, and
            // the tail must finish the dive even after the spine has gone.
            val z = u-(if (j==0) .48 else reply)
            val flight = if (e.startled) 1.13-.09*j else .97-.08*j
            val speed = (to-from)/flight
            val x = from+rnd(speed*z)
            if (z>-.45 && z<.04) {
                val w = rnd(5*leapArc((z+.45)/.49))
                val bow = x+side*6
                dot('m',bow-w,water,2*w); dot('l',bow-w+1,water-1,w)
            }
            if (z in -.14..flight+.14) {
                val q = z/flight
                val y = water-rnd(90*z*(flight-z))
                val tilt = .84*(2*clamp((q-.10)/.80)-1)
                val arch = leapArc((q-.12)/.76)
                val flick = sin(4*PI*q)*arch
                with(Surface(x.toDouble(),water.toDouble(),side)) {
                    for (r in carp) for (i in r.x until r.x+r.width) {
                        val tail = max(0,-i-3)
                        val bend = rnd(i*tilt+tail*.43*flick+i*i*.023*arch)
                        span(if (j==1 && r.key=='o') 'y' else r.key,i,y+r.y+bend)
                    }
                }
            }
            // Both lower pixels of the pitched snout sit 5 px below the spine.
            // Solve for the descending crossing; the crest belongs to that x.
            val contact = .5*(flight+sqrt(flight*flight-20.0/90))
            val hit = from+rnd(speed*contact)+side*6
            pescaWash(from,water,z,-side,4)
            pescaWash(hit,water,z-contact,side,if (e.startled) 9 else 6)
            if (j==1 && e.bird) fishing(e,u,hit+2*d,water,z-contact)
        }
    }

    private fun pescaWash(x: Int, water: Int, z: Double, d: Int, power: Int) {
        if (z<0 || z>=1) return
        rings(x.toDouble(),water.toDouble(),z)
        for (s in sides) {
            val time = sqrt((power+s*d)/22.5)
            if (z>=time) continue
            val dx = s*(1+rnd((5+s*d)*z/time))
            val y = water-rnd(90*z*(time-z))
            dot('l',x+dx,y+1); dot('v',x+dx,y,if (z<.12) 2 else 1)
            if (power>=6 && z<.36) dot('l',x+2*dx,water-rnd(90*z*(.36-z)))
        }
    }

    private fun fishing(e: Event, u: Double, target: Int, bank: Int, spray: Double) {
        if (u<1.18) return
        val d = e.dir
        val water = 165
        val perch = target-21*d
        val a = clamp((u-1.18)/3.27)
        val first = if (d>0) -27 else 266
        val last = 239-first
        // Brake over the shallows. On the high-splash route plant the toes
        // again one stride ahead and load the knees before the second stroke.
        val step = if (e.startled) 14*d else 0
        val kick = if (e.startled) 7.56 else 6.55
        val climb = clamp((u-kick)/(10.67-kick))
        val stride = clamp((u-6.55)/.80)
        val hop = if (e.startled) leapArc(stride) else 0.0
        val x = first+rnd((perch-first)*a*(2-a)+step*stride+(last-perch-step)*climb*(.56+.44*climb))
        val spread = 1-ease((u-4.25)/.52)+ease((u-6.11)/.40)
        val cruise = 1-ease((u-3.62)/.83)+ease((u-kick)/.76)
        val fly = cruise+.48*hop
        val flap = PI+9.7*(u-6.55)+if (e.startled)
            (2*PI-9.7*(kick-6.55))*clamp((u-6.55)/(kick-6.55)) else 0.0
        val brace = arc(u,4.45,4.56,4.60,4.86)+arc(u,6.17,6.40,6.43,6.55)+
            if (e.startled) arc(u,7.35,7.44,7.47,7.56) else 0.0
        val stab = arc(u,5.06,5.32,5.43,5.91)
        val coil = arc(u,4.77,5.04,5.06,5.25)
        val aim = arc(u,4.10,4.77,5.04,5.24)
        val admire = arc(u,5.78,5.99,6.11,6.43)
        val y = water-11+rnd(-51*(1-a*a)-57*climb*(2-climb)-10*hop+
            cruise*(2*sin(flap-.9)+3*sin(12*climb))+2*brace+2*stab)
        val foot = min(water,y+11)
        val neck = rnd(4+4*fly+10*stab-2*coil+2*aim-admire)
        val eye = y+rnd(-11+6*fly+15*stab-2*coil+aim-2*admire)
        val tipX = neck+9-rnd(2*stab)
        val tipY = min(if (u<5.32) water-1 else water,eye+1+rnd(4*stab+3*aim-admire))
        pescaWash(perch-d,water,u-4.45,d,3)
        pescaWash(perch-d,water,u-6.55,-d,4)
        if (e.startled) {
            pescaWash(perch+step-d,water,u-7.35,d,3)
            pescaWash(perch+step-d,water,u-kick,-d,5)
        }
        rings(target.toDouble(),water.toDouble(),u-5.32)
        val pen = Surface(x.toDouble(),water.toDouble(),d)
        with(pen) {
            for (s in sides) {
                val ankle = -1+s*2-rnd(fly*14)
                val fy = foot-rnd(fly*(10+s))
                val knee = -3+s-rnd(fly*5)
                val ky = (fy+y)/2
                for (i in 0..7) {
                    val q = i/7.0
                    span('i',rnd(lerp(s.toDouble(),knee.toDouble(),q)),rnd(y+(ky-y)*q))
                    span('i',rnd(knee+(ankle-knee)*q),rnd(ky+(fy-ky)*q))
                }
                span('o',ankle-1,fy,3)
            }
            // The folded S straightens on the strike. Keep the lower neck
            // behind the breast and the bill attached to the same head pin.
            for (rim in 1 downTo 0) for (i in 0..16) {
                val q = i/16.0
                val nx = rnd(3+(neck-3)*q+sin(2*PI*q)*(1-stab)*(1.8-fly))
                val ny = rnd(y+(eye-y)*q)
                if (rim==1) {
                    span('i',nx-2,ny,5); span('i',nx-1,ny-2,3); span('i',nx-1,ny+2,3)
                    span('i',nx-2,ny-1,5); span('i',nx-2,ny+1,5)
                } else {
                    span('s',nx-1,ny+1,3); span('w',nx-1,ny,3); span('w',nx,ny-1,2)
                }
            }
            for (r in heron) if (r.y>=-7) span(r.key,r.x,y+r.y+5,r.width)
            span('i',neck-3,eye-2,5); span('i',neck-4,eye-1,8); span('w',neck-3,eye-1,6)
            span('w',neck-2,eye,5); span('y',neck,eye); span('i',neck+1,eye)
            span('c',neck-2,eye+1,5); span('i',neck-1,eye+2,4)
            if (u in 5.32..5.42) span('i',neck,eye,2)
            val gape = arc(u,4.97,5.16,5.23,5.32)
            for (i in 2..tipX-neck) {
                val q = i.toDouble()/(tipX-neck)
                val by = eye+rnd((tipY-eye)*q)
                span('i',neck+i,by-1); span(if(i<6) 'y' else 'o',neck+i,by)
                val gap = rnd(2*q*gape)
                if (gap>0) span('o',neck+i,by+gap)
            }
            val lift = spread*(.31+.67*sin(flap))
            for (i in 0..15) {
                val q = i/15.0
                val k = rnd(1-i*(.6+.4*spread))
                val top = y-3-rnd(i*lift+leapArc(q)*(1+3*spread)-q*q*spread*2*cos(flap))
                val h = rnd(1+(1-q)*(3+4*spread)+leapArc(q)*3*spread)+if (i%3==1) 1 else 0
                span('i',k,top-1); span('i',k,top+h+1)
                for (j in 0..h) span(when {
                    j==h -> 's'
                    j>=h-2 || (i%3==0 && j>=h-4) -> 'c'
                    else -> 'w'
                },k,top+j)
            }
        }
        if (spray<0) return
        // The centre of the bloom breaks the water just where the carp dove.
        // Float the stem to the waiting bill, then keep its first pixel pinned.
        val hit = u>=5.32
        val drift = clamp(spray/(5.32-(u-spray)))
        val surface = rnd(lerp(bank.toDouble(),water.toDouble(),ease(drift)))
        val flight = if (e.startled) .69 else .46
        val rise = spray-.16
        val dip = rise-flight
        val lift = if (dip<0) 75*rise*(flight-rise) else -1.4*leapArc(dip/.26)+.75*leapArc((dip-.26)/.38)
        val fx = if (hit) x+d*tipX else target-d*rnd(6*(1-drift)*(1-drift))
        val fy = if (hit) tipY else surface-rnd(lift)
        val nod = rnd(arc(u,5.49,5.71,5.78,5.96)-admire+.72*fly*sin(flap-.85))
        with(Surface(fx.toDouble(),surface.toDouble(),d)) {
            span('i',1,fy,4); span('t',1,fy-1,3)
            val cy = fy-2+nod
            span('a',3,cy-4,3); span('a',1,cy-3,6); span('a',0,cy-1,9)
            span('a',2,cy+1,5); put(bloom,4,cy)
        }
    }

    private fun family(e: Event, u: Double) {
        val d = e.dir
        val at = e.pause
        // A touch can arrive before the leading muzzle clears the edge. Keep
        // walking to the opening, spending the same stop there, not offscreen.
        val entry = if (at==null) 0.0 else max(0.0,4.10-at)
        val z = if (at==null) -1.0 else u-at-entry
        val wait = arc(z,0.0,.4,2.2,2.6)
        val rider = when {
            at==null || at<12.5 -> 0
            at<14.5 -> 1
            else -> e.kids
        }
        for (j in e.kids downTo 0) {
            val kid = j!=0
            val step = if (kid) 7 else 11
            val launch = if (kid) e.launch(j) else 0.0
            val duration = .60+.04*j
            val leap = if (kid) (u-launch)/duration else -1.0
            val air = leapArc(leap)
            val bound = arc(leap,-.34,.0,1.0,1.38)
            val squat = arc(leap,-.34,-.13,-.08,.0)+arc(leap,1.0,1.10,1.15,1.39)
            val ground = if (entry>0 && z<2.9) e.distance(u-entry,j)+d*16*entry else e.distance(u,j)
            var run = if (d>0) ground else 239-ground
            if (leap>=0) {
                // The push repays the last 4.83 px of the trailing stride.
                // A mid-air tap cannot brake a cub: plant, then wait for mum.
                val origin = e.distance(launch,j)
                val brake = if (at==null) .0 else arc(launch-at,.0,.4,2.2,2.6)
                val coast = (if (d>0) origin else 239-origin)+clamp(leap)*(16*duration*(1-brake)+4.83)
                run = if (leap<1) coast else max(coast,run)
            }
            val x = if (d>0) run else 239-run
            val cx = rnd(x)
            val q = run/step
            val bob = (1-bound)*((1-wait)*(.5-.58*cos(q*4*PI))-.65*wait)
            val y = 149-rnd(bob+(6+j)*air-squat)
            val watch = arc(z,.46+.12*j,.95+.12*j,2.32+.15*j,2.93+.15*j)
            val sniff = if (j==rider) arc(z,1.19,1.37,1.50,1.71)-arc(z,1.88,2.10,2.17,2.39) else .0
            val head = rnd(-2*watch+sniff+if (kid) (2*leap-1)*air*2.4+squat else .62*sin(q*2*PI)*(1-wait))
            val hip = if (kid) 4 else 7
            val shadow = hip+2-rnd(air*3)
            dot('i',cx-shadow,150,2*shadow+1)
            recording = true
            // Two staggered pairs. Plant in world space for > half a cycle;
            // only an unweighted paw may move to the next print.
            for (leg in sides) for (s in sides) {
                val gait = q+(if (leg==1) .5 else 0.0)+(if (s==1) .38 else 0.0)
                val f = gait-floor(gait)
                val swing = clamp((f-.57)/.43)
                val stride = step*(.285-f+ease(swing))
                val reach = s*air*2.4+(2*clamp(leap)-1)*air*3
                val fx = rnd(x+d*(s*hip+stride*(1-air)+reach))
                val foot = 150-rnd((if (kid) 1.55 else 2.0)*leapArc(swing)*(1-wait)*(1-bound)+
                    (6+j)*air+air*max(0.0,-s*(2*leap-1))*2)
                val root = cx+d*s*hip
                val knee = (root+fx)/2-d*s
                val k = if (leg>0) 'j' else 'i'
                line(k,root,y-4,knee,foot-2); line(k,knee,foot-2,fx,foot)
                line(k,knee+d,foot-2,fx+d,foot-1)
                dot('i',fx+min(0,d),foot,2)
                if (leg>0) dot('k',fx,foot-1)
            }
            // Hinge the muzzle at the shoulder, not at the feet.
            for (r in if (kid) cub else adult) for (i in r.x until r.x+r.width) {
                val lift = rnd(head*clamp((i+1)/5.0))
                dot(r.key,cx+d*i,y+r.y+lift)
            }
            if (kid) {
                dot('i',cx+3*d,y-6+head); dot('j',cx+7*d,y-5+head)
                if (squat>.8 || (j==rider && sniff>.7)) dot('i',cx+4*d,y-6+head)
            } else {
                dot('i',cx+12*d,y-9+head); dot('h',cx+10*d,y-7+head)
                if (sniff>.64 || z in 2.16..2.31) {
                    dot('k',cx+d*6-1,y-10+head,3); dot('i',cx+6*d-1,y-9+head,3)
                }
            }
            recording = false
            // Pass the landing to the next cub before the previous muzzle
            // disappears behind the real boughs, not just the viewport edge.
            if (j==rider && at!=null && z in .0..5.8) {
                val stop = rnd(e.distance(at+.6,j)+d*16*entry)
                noseButterfly(stop+d*(if (kid) 7 else 11),y+head-(if (kid) 7 else 11),d,z)
            }
        }
    }

    private fun noseButterfly(nose: Int, top: Int, d: Int, z: Double) {
        val from = if (nose<120) -8 else 247
        val beyond = nose !in 44..195
        val flutter = if (beyond) 1.0 else 1-ease((z-.76)/.28)+ease((z-2.03)/.27)
        val x: Int
        val y: Int
        if (beyond) {
            // Even the only cub has passed behind the hedge. Come back out
            // over the tracks in a low pass rather than perch on empty air.
            val q = z/4.7
            if (q>=1) return
            x = from-d*rnd(255*q+12*sin(2*PI*q))
            y = rnd(121+12*leapArc(z/3.2)-20*ease((z-2.3)/2.4)+5*sin(11*z))
        } else {
            val a = clamp(z/1.04)
            val b = clamp((z-2.12)/3.68)
            val approach = a*(1.15+a*(.7-.85*a))
            val out = if ((nose-120)*d>50) -d else d
            x = rnd(lerp(from.toDouble(),nose.toDouble(),approach)+out*250*b*(.46+.54*b))
            val perch = lerp(top.toDouble(),136.0,ease(b*7))
            y = rnd(lerp(105.0,perch,ease(a))-48*b*(2-b)+
                (5*sin(11*z)-5)*leapArc(a)+4*sin(10*b*PI)*ease(b*7))
        }
        // The wings fold to a changing profile even while the feet are on
        // the nose. The sniff lifts both feet and both wings as one piece.
        val phase = if (beyond) 20*z else 20*z-15*clamp((z-1.04)/1.08)*1.08
        val fold = .5+.5*sin(phase)
        val height = rnd(2+3*fold-flutter*(1-fold))
        val reach = rnd(5-3*fold)
        for (s in sides) {
            val tx = x+s*reach
            line('i',x,y,tx,y-height); line('r',x+s,y-1,tx,y-height-1)
            dot('i',tx-1,y-height-2,3); dot('o',tx-1,y-height-1,3)
            dot('y',tx,y-height-1); dot('r',x+2*s,y-1)
        }
        line('i',x,y,x,y-3); dot('f',x,y-3)
    }

    private fun hunt(e: Event, u: Double) {
        val d = e.dir
        val water = rnd(e.ay)
        val start = rnd(e.ax)
        val snap = if (e.scared) 1.8 else 2.56
        val z = u-snap
        val away = if (e.scared) 3.38 else 4.02
        val first = (u-.36)/.8
        val back = (u-away)/.84
        val skip = if (e.scared) (u-4.54)/.6 else -1.0
        val diveAt = if (e.scared) 5.14 else away+.84
        val arrive = clamp((u-diveAt)*(if (e.scared) 36.0 else 50.4)/24.0)
        // A crouch releases with vy = -60*T. First contact reverses the
        // force, not velocity: the belly continues into the water, then floats.
        fun crouch(time: Double, duration: Double): Double {
            val q = clamp(1+time*60*duration/4)
            return 2*ease((time+.19)/.11)*(1-q*q)
        }
        fun yieldAt(age: Double, duration: Double, settle: Double): Double {
            val k = 1-clamp(age/settle)
            return max(0.0,age)*60*duration*k*k
        }
        val press = crouch(u-.36,.8)+crouch(u-away,.84)+yieldAt(u-1.16,.8,.4)+
            if (e.scared) crouch(u-4.54,.6)+yieldAt(u-away-.84,.84,.24) else 0.0
        val reach = arc(z,-.16,.09,.24,.48)
        val gulp = arc(z,.36,.49,.56,.82)
        val kick = arc(first,.0,.15,.34,.72)+arc(back,.0,.15,.39,.76)+arc(skip,.0,.13,.31,.75)
        val catchWater = arc(first,.55,.88,1.0,1.19)+arc(back,.55,.88,1.0,1.19)+arc(skip,.55,.88,1.0,1.19)
        val x = start+d*rnd(17*clamp(first)+19*clamp(back)+13*clamp(skip)+2*reach)
        val lift = 15*(.8*.8*leapArc(first)+.84*.84*leapArc(back)+.6*.6*leapArc(skip))
        val y = water+rnd(11*(1-ease(u/.23))+press+12*arrive*(2-arrive)-lift-2*reach-gulp)
        val seek = min(u,snap+.13)
        val a = clamp(seek/1.75)
        val edge = if (d>0) -8 else 247
        val target = start+d*(35+4*sin(5*seek))
        var fx = d*(rnd(target+(edge-target)*(1-a)*(1-a))-x)
        // In the near lane a high interception reads as catching the duck's
        // tail. Bring the fly down into the clear strip below its silhouette.
        val buzz = sin(6*seek)
        val low = if (e.room<0) ease((seek-.79)/.71) else 0.0
        var fy = rnd(lerp(water-23-14*(1-a)+4*buzz,max(179,water-17)+2*buzz,low))
        rings(start.toDouble(),water.toDouble(),(u-.08)/.62)
        shallowsKick(start-7*d,water,u-.36,-d,3)
        shallowsKick(start+24*d,water,u-1.16,d,5)
        shallowsKick(start+10*d,water,u-away,-d,3)
        shallowsKick(start+43*d,water,u-away-.84,d,5)
        if (e.scared) {
            shallowsKick(start+29*d,water,u-4.54,-d,2)
            shallowsKick(start+56*d,water,u-diveAt,d,3)
        }
        if (u>diveAt && y>water+9) return
        recording = true
        with(Surface(x.toDouble(),water.toDouble(),d)) {
            for (s in sides) {
                val ankle = -5-rnd((5+s)*kick)
                val foot = y+rnd((3+2*s)*kick)
                val knee = -4-rnd(3*kick)
                val bend = y-3+rnd(kick*s)
                for (i in ankle..knee) {
                    val k = foot+rnd((i-ankle).toDouble()/(knee-ankle)*(bend-foot))
                    span('i',i,k+1); span('u',i,k); span('t',i,k-1)
                }
                span('i',knee-1,bend-2,4); span('t',knee-1,bend-1,5)
                span('u',knee,bend,4); span('t',ankle-2,foot,3)
                if (kick>.46) { span('u',ankle-2,foot+1,3); span('g',ankle-3,foot+1) }
            }
            // Hands lead into the landing. Their outer toe is seven pixels ahead.
            val front = 5+rnd(2*catchWater+kick)
            for (i in 4..front) {
                val hand = y-2+rnd((i-4)*(2*catchWater-kick)/max(1,front-4))
                span('i',i,hand); span('t',i,hand-1)
            }
            span('g',front-1,y-2+rnd(2*catchWater-kick),2)
            put(frog,0,y)
            val chin = rnd(2*gulp)
            span('i',-1,y-1+chin,5); span('g',0,y-2+chin,3)
            val blink = gulp>.38 || z in -.15..-.08 || u in 1.18..1.29 || arrive>.05
            for (s in sides) {
                val eye = if (s<0) -4 else 3
                span(if (blink) 't' else 'y',eye-1,y-8,3)
                span(if (blink) 'i' else 'g',eye-1,y-7,3)
                if (!blink) {
                    val gaze = if (z>.35) 0 else (fx-eye).coerceIn(-1,1)
                    span('i',eye+gaze,y-8); span('i',eye+gaze,y-7)
                }
            }
            recording = false
            if (z<.39) {
                // Freeze the target once; carry the insect back on the actual tip.
                if (z>=0) {
                    val length = if (z<.13) leapArc(z/.26) else 1-ease((z-.13)/.26)
                    val tx = 4+rnd((fx-4)*length)
                    val ty = y-4+rnd((fy-y+4)*length)
                    val steps = maxOf(1,abs(tx-4),abs(ty-y+4))
                    for (i in 0..steps) {
                        val dx = 4+rnd((tx-4)*i.toDouble()/steps)
                        val dy = y-4+rnd((ty-y+4)*i.toDouble()/steps)
                        if (abs(ty-y+4)>abs(tx-4)) span('a',dx+1,dy) else span('a',dx,dy+1)
                        span('r',dx,dy)
                    }
                    if (z>=.13) { fx=tx; fy=ty }
                }
                val size = 2-rnd(2*ease((z-.31)/.08))
                if (size>0) span('i',fx-1,fy+1,3)
                span('i',fx-size,fy,2*size+1)
                if (size>0) span('f',fx,fy,size)
                if (z<.13) {
                    val high = rnd(abs(sin(u*23))*2)
                    for (i in 0..high) span('s',fx,fy-1-i)
                    span('w',fx-2,fy-1-high,2); span('v',fx+1,fy-1-high,2)
                }
            }
        }
    }

    // The same projected gravity as the frog, including the small drops.
    // Keep the disturbance at the toe (or paper tail), not under the traveller.
    private fun shallowsKick(px: Int, water: Int, z: Double, d: Int, height: Int) {
        if (z<0 || z>=1) return
        rings(px.toDouble(),water.toDouble(),z)
        for (s in sides) {
            val h = height+s*d*.75
            val q = z/sqrt(h/15.0)
            if (q>=1) continue
            val k = px+s*rnd(1+7*q)+d*rnd(3*q)
            val y = water-rnd(h*leapArc(q))
            if (q<.4) dot('l',k,y+1)
            dot('v',k,y,if (q<.23) 2 else 1)
        }
    }

    private fun owling(e: Event, u: Double) {
        val d = e.dir
        val perch = if (d>0) 61 else 179
        val from = if (d>0) -24 else 263
        val land = clamp((u-1.25)/3.15)
        val depart = clamp((u-7.51)/4.99)
        val call = e.call?.let { u-it } ?: -1.0
        val hoot = arc(call,0.0,.29,.56,.92)
        val follow = ease((call-.23)/.79)
        val nod = arc(call,1.02,1.11,1.15,1.36)
        val air = 1-ease((u-3.52)/.84)+ease((u-7.51)/.48)
        val brake = arc(u,3.51,4.17,4.37,4.73)
        val beat = (u-7.51)*10.7
        // Flare with the primaries spread. No sideways skid; the last 8 px/s
        // downwards load the legs, not the shadow. The first stroke clears the kerb.
        val x = rnd(from+(perch-from)*land*(2-land)+d*208*depart*depart*(2-depart))
        val weight = arc(u,4.4,4.54,4.57,4.82)+arc(u,7.18,7.39,7.43,7.51)
        val y = 149+rnd(51*(land*land*(2.5-1.5*land)-1)-48*depart*(2-depart)-
            5*depart*(1-depart)*4+air*(1.45*cos(beat-.48)+2.6*sin(12*depart))+1.25*weight)
        val ground = u in 4.4..7.51
        val headX = x+d*rnd(arc(u,4.67,5.04,6.72,7.19)*(1-follow))
        val headY = y+rnd(nod-2*hoot)
        if (u>=1.25) {
            val grip = arc(u,3.89,4.35,7.51,7.79)
            val foot = if (ground) 150 else min(y-1+rnd(2*grip),150)
            val shade = rnd(8*clamp((y-131)/17.0))
            if (shade>0) dot('i',x-shade,150,shade*2+1)
            val open = max(1-ease((u-4.38)/.46)+ease((u-7.07)/.44),.54*hoot)
            val flap = .64*brake+.83*ease((u-7.07)/.44)*(1-air)
            for (s in sides) {
                val ankle = x+s*(2+rnd(grip))
                line('j',ankle,y-3,ankle,foot)
                dot('o',ankle-1,foot,3); dot('y',ankle,foot-1)
                val reach = 2+rnd(open*10)
                for (i in 0..reach) {
                    val q = i.toDouble()/reach
                    val k = x+s*(5+i)
                    val stroke = flap+air*(.22+.76*cos(beat-.52*q))
                    val top = y-9+rnd(5*q*(1-open)-i*stroke*open-leapArc(q)*2)
                    val depth = rnd(1+(1-q)*5+leapArc(q)*open*2)+if (i%3==1) 1 else 0
                    line('i',k,top-1,k,top+depth)
                    line('j',k,top,k,top+depth-1); dot('k',k,top)
                    if (i%3==1) dot('s',k,top+depth-1)
                }
            }
            // Slide the facial disc over the shoulders, leaving both feet planted.
            for (r in owlet) if (r.y>=-5) dot(r.key,x+d*r.x-(if (d<0) r.width-1 else 0),y+r.y,r.width)
            if (headY<y) for (k in headY-5 until y-5) {
                dot('i',x-5,k,11); dot('j',x-4,k,9); dot('c',x-2,k,5)
            }
            for (r in owlet) if (r.y< -5) dot(r.key,headX+d*r.x-(if (d<0) r.width-1 else 0),headY+r.y,r.width)
            val blink = u in 4.46..4.62 || nod>.55 || (u in 7.25..7.38 && call<0)
            val gaze = if (call<.46) d else if (call<1.44 || ground) 0 else d
            for (s in sides) {
                val eye = headX+s*3
                if (blink) {
                    dot('c',eye-2,headY-9,5); dot('i',eye-2,headY-8,5)
                } else {
                    dot('y',eye-1,headY-9,3); dot('y',eye-1,headY-8,3)
                    dot('i',eye+gaze,headY-9)
                    if (follow<.35 || call>1.44) dot('i',eye+gaze,headY-8)
                }
            }
            if (hoot>.24) {
                dot('o',headX-1,headY-6,3); dot('i',headX-1,headY-5,3)
                dot('y',headX,headY-4+rnd(hoot))
            }
        }
        // Three distinct lanes of light. The low scout waits for the owl;
        // on a call it arcs onto the crown, then shares the nod and take-off.
        for (n in 2 downTo 0) {
            val v = u-.32*n
            val approach = clamp(v/3.95)
            val leave = clamp((v-7.12)/4.47)
            val spin = (u+n*1.93)*(1.78+.15*n)
            val ride = if (n==0) follow else 0.0
            val ahead = 16+11*n+5*sin(spin)
            val lead = from+(perch+d*ahead-from)*approach*(1.6-.6*approach)+d*186*leave*(.76+.24*leave)
            val high = 126-12*n+4*cos(spin)+3*hoot-9*leave
            val cx = rnd(lerp(lead,headX.toDouble(),ride))
            val cy = rnd(lerp(high,headY-14.0,ride)-8*leapArc(ride))
            val lit = sin(3*spin)>.15 || ride>.6
            dot('i',cx-1,cy-1,3); dot('i',cx-1,cy+1,3); dot('y',cx-1,cy,3)
            dot(if (lit) 'v' else 'f',cx,cy); dot('f',cx,cy-1)
            if (ride==1.0) dot('o',cx,cy+1)
            if (lit && ride<.9) { dot('f',cx-2,cy); dot('f',cx+2,cy) }
        }
    }

    private fun origami(e: Event, u: Double) {
        val d = e.dir
        val water = rnd(e.ay)
        val inlet = if (d>0) -26 else 265
        val reach = (e.ax-inlet)*d
        // Match the same current on either side of the duck's answer. The
        // keel passes through the cue at 9 px/s, never moors in open water.
        fun drift(a: Double): Double {
            val q = a/5.2
            val r = (a-5.2)/8.8
            return if (a<5.2) 9*a+(reach-9*5.2)*q*(2-q)
                else reach+9*(a-5.2)+(304-reach-9*8.8)*r*r
        }
        val at = e.fold
        val v = if (at==null) -1.0 else u-at
        val fold = ease((v-.08)/.58)
        val launch = .82
        val flight = 4.38
        // Both the hull and each released wave use this same braking integral.
        fun wetX(now: Double): Double {
            if (at==null || now<at) return inlet+d*drift(now)
            val run = min(now-at,launch)
            val brake = run*run/(2*launch)
            val origin = e.origin ?: (inlet+d*drift(at))
            return origin+d*(drift(now-brake)-drift(at)+brake*42/flight)
        }
        val leap = clamp((v-launch)/flight)
        val cast = wetX(if (at==null) u else min(u,at+launch))
        val x = cast+d*42*leap+(239-inlet-cast-d*42)*leap*leap*(2-leap)
        if (at==null) e.x = x
        // Compress to +2, then push off over 7 px. At release the last tail
        // corner (-12,+5) just touches the water. Match its 43.75 px/s upward
        // velocity, then trade the impulse for lift from the beating paper fins.
        val drive = clamp((v-.5)/.32)
        val up = ease((v-launch)/.64)
        val beat = (v-launch)*8.7
        val bob = sin(present*3.1)+.42*sin(present*4.7)
        val wet = lerp(.52+.44*bob,2.0,ease((v-.02)/.48))-7*drive*drive
        val glide = 55*leap*(2-leap)+(43.75*flight-110)*leap*(1-leap).pow(5)
        val y = water+rnd(wet-glide+up*(3.6*sin(11*leap)+1.25*sin(beat-.9)))
        val rock = lerp(.11*sin(present*2.7),-1.0/6,ease((v-.1)/.57))+
            up*(1.0/6-.15*cos(11*leap))
        // The last patch of contact narrows and runs aft as the bow lifts.
        if (v<launch) {
            val aft = rnd(12*drive*drive)
            val w = 15-rnd(14*drive*drive)
            dot('m',rnd(x)-d*aft-w/2,water+1,w)
        }
        for (j in 0..2) {
            val age = (u/.81+j/3.0)%1
            val born = u-.81*age
            if (born<0 || (at!=null && born>=at+launch)) continue
            val drag = if (at==null) .0 else clamp((born-at-.5)/.32)
            val tail = rnd(wetX(born)-d*(7+5*drag*drag))
            val w = rnd(5*leapArc(age))
            dot('l',tail-w/2,water-rnd(age*2),w)
            dot('m',tail-w/2,water+rnd(age*3),w)
        }
        if (v>=launch) shallowsKick(rnd(cast)-12*d,water,v-launch,-d,4)
        with(Surface(rnd(x).toDouble(),water.toDouble(),d)) {
            val fin = fold*(1-cos(beat))*.5
            val heel = rnd(6+2*fold)
            val peak = rnd(-5*fold)
            val height = rnd(7-3*fold+7*fin)
            val split = rnd(5*fold)
            // The stern unfolds into two distinct lobes, still joined at the root.
            if (split>0) for (s in sides) for (i in 0..split) {
                val k = -7-i
                val tip = y-3+rnd(rock*k+up*.35*i*sin(beat-.34*i))+s*(i+1)
                val depth = min(i+1,4)
                for (j in 0..depth) span(when {
                    j==0 || (j==depth && i>=3) -> 'i'
                    j==1 -> 'c'
                    else -> 's'
                },k,tip-s*j)
            }
            for (i in -10..10) {
                val edge = abs(i)
                val base = y+rnd(rock*i)
                val rim = base-4-rnd(fold*(1.8-.30*max(0,edge-4)))
                val keel = base-max(0,edge-7)-rnd(fold*.85)
                for (j in rim..keel) {
                    val k = when {
                        j==rim || j==keel -> 'i'
                        j==keel-1 -> 's'
                        i>=5 && i+2*(j-rim)>8 && j==rim+1 -> 'r'
                        i+j-rim>2 -> 'w'
                        else -> 'c'
                    }
                    span(k,i,j)
                }
            }
            // One diagonal, from the sail tip to the corner of the same sheet.
            for (i in -heel..5) {
                val a = if (i<peak) (i+heel).toDouble()/(peak+heel) else (5-i).toDouble()/(5-peak)
                val foot = y-3+rnd(rock*i)
                val top = foot-rnd(a*height)
                for (j in top..foot) {
                    val crease = 1+(peak-1)*(foot-j).toDouble()/height
                    span(when {
                        j==top -> 'i'
                        i<crease-1 -> 'w'
                        i<crease -> 'c'
                        else -> 's'
                    },i,j)
                }
            }
            val n = rnd(7*fold)
            if (n>0) for (i in 0..n) {
                val dx = 1-i
                val bottom = y-3+rnd(dx*rock+i*(.43-1.42*fin))
                val depth = rnd((1-i.toDouble()/n)*3)
                for (j in 0..depth) span(if (j==depth) 'i' else if (i<3) 'w' else 'c',dx,bottom+j)
            }
            if (fold>.44) {
                val eye = y-3+rnd(6*rock)
                span('w',5,eye,3); span('i',6,eye); span('o',7,eye)
                span('r',4,eye+1,2)
            }
        }
    }

    // Int overflow supplies imul's low 32 bits; the fraction uses those bits unsigned.
    private var state = seed
    private fun random(): Double {
        state = 1664525*state + 1_013_904_223
        return (state.toLong() and 0xffffffffL)/4294967296.0
    }
    private val phase = random()*PI*2
    private var dir = if (random()<.5) -1 else 1
    private var x = 120-dir*(27+random()*28)
    private var speed = 3.8
    private var boundary = 27+random()*21
    private var turns = 0
    private var turning = -10.0
    private var flipAt = -1L
    private var drift = 0.0
    private var t = 0.0
    private var tick = -1L
    private var last = 0.0
    private var elapsed = 0.0
    private lateinit var view: Scene
    private var night = false
    private var bug: Bug? = null
    private var walker: Walker? = null
    private var nextFly = 2.8+random()*4
    private var nextWalk = 16+random()*14
    private var nextRest = 11+random()*7
    private var nextBlink = 1+random()*4
    private var hold = 0.0
    private var wake = -10.0
    private var sleep = 0.0
    private var bath = -10.0
    private var beat = -10.0
    private var quackAt = -10.0
    private var nodAt = -10.0
    private var splash = -10.0
    private var shipAt = -20.0
    private val flight = Flight()
    private val taps = ArrayList<Double>(3)
    private var wet = 0.0
    private var look = 0.0
    private var tilt = 0.0
    private var rainWait = 1+random()*2
    private var event: Event? = null
    private var encore = 7+phase*.72
    private var lastKind = ""

    fun scene(): String? = event?.kind

    private fun visit(kind: String, px: Double, py: Double, user: Boolean = false): Boolean {
        if (tick<0 || view.still || t-shipAt<Flight.END || event!=null || walker!=null || occupied) return false
        if (!user && (bug!=null || t<hold)) return false
        val d = if (px<120) 1 else -1
        val ax = if (kind=="boat") (x+dir*30).coerceIn(52.0,188.0) else px.coerceIn(15.0,224.0)
        val kids = 1+(random()*2).toInt()
        val bird = kind=="carp" && !night && wet<.2
        val duration = when (kind) {
            "boat" -> 14.0
            "carp" -> if (bird) 10.8 else 4.1
            "frog" -> 6.2
            "capy" -> 22.0
            "owl" -> 12.6
            else -> error(kind)
        }
        val water = py.coerceIn(163.0,201.0)
        // Leave a channel for a leap or a passing hull. Choose it before
        // either the natural or the startled course has been committed.
        val room = when {
            kind == "frog" && abs(ax+d*25-x)<72 -> if (water>=190) -15.0 else 16.0
            kind == "carp" && abs(ax+d*30-x)<85 -> 17.0
            kind == "boat" && water>=165 -> 11.0
            else -> .0
        }
        event = Event(kind,t,d,ax,water,kids,bird,t+duration,room)
        lastKind = kind
        flee()
        return true
    }

    fun explore(px: Double, py: Double): Boolean {
        if (tick<0 || view.still || t-shipAt<Flight.END) return false
        val d=program
        if (d!=null && (event==null || py>=201)) {
            val before=d.branch
            if (d.touch(px,py,t)) {
                if (d.active && before<2 && d.branch>=2 && t-bath>2.1) answer()
                return true
            }
        }
        val e = event
        if (e!=null) {
            val u = present-e.start
            when (e.kind) {
                "owl" -> if (abs(px-(if (e.dir>0) 61 else 179))<24 && abs(py-137)<19 && u>=4.38 && u<7.43) {
                    if (e.call==null) { e.call = u; answer() }
                    return true
                }
                "boat" -> if (abs(px-e.x)<23 && abs(py-e.ay)<20 && e.fold==null && u<10) {
                    e.origin = e.x; e.fold = u; e.stop = present+5.3; flap()
                    return true
                }
                "capy" -> if (animalAt(px,py)) {
                    if (e.pause==null && u<16.25) { e.pause = u; e.stop += 2.3; answer() }
                    return true
                }
                "carp", "frog" -> {
                    val hit = e.kind=="frog" && animalAt(px,py)
                    val splash = py >= 154 && py < 222 && abs(px-e.ax) <= 30 && abs(py-e.ay) <= 21
                    if (splash && e.kind=="carp" && u<.4) e.startled = true
                    if ((hit || splash) && e.kind=="frog" && u<1.6) e.scared = true
                    if (hit) return true
                }
            }
            return (py>=154 && py<222) || (py>=102 && py<154 && (px<45 || px>195))
        }
        if ((px<38 || px>202) && py>=102 && py<155)
            return visit(if (night && py<136) "owl" else "capy",px,py,true)
        if (py>=154 && py<222)
            return visit(if (py>=195 || px<36 || px>204) "frog" else if (py<171) "boat" else "carp",px,py,true)
        return false
    }

    private fun direct() {
        val e = event
        if (e!=null) {
            val u = t-e.start
            if (e.kind=="capy") e.x = e.distance(u)
            val ready = when (e.kind) {
                "owl" -> u>4.5
                "carp" -> u>1.39
                "frog" -> u>1.18
                "boat" -> u>5.22
                else -> abs(e.x-x)<10
            }
            if (!e.answered && ready) {
                e.answered = true
                if (t-shipAt>Flight.END && t>hold) {
                    if (e.kind=="carp") flap() else answer()
                }
            }
            if (t>=e.stop) {
                event = null
                encore = t+12+random()*14
                nextFly = max(nextFly,t+6); nextWalk = max(nextWalk,t+8); rainWait = max(rainWait,t+7)
            }
        } else if ((program?.yieldToClassic(t) != false) && t>encore && bug==null && walker==null && t-shipAt>12 && t>hold) {
            val choices = when {
                wet>.17 -> listOf("frog","boat")
                night -> listOf("owl","frog","capy","boat")
                else -> listOf("capy","carp","boat","frog")
            }.filter { it != lastKind }
            val kind = choices[(random()*choices.size).toInt()]
            visit(kind,if (x<120) 192.0 else 48.0,if (kind=="frog") 199.0 else if (kind=="boat") 172.0 else 179.0)
        }
    }

    private fun flee() {
        val b = bug ?: return
        if (b.departure>=0) return
        b.departure = t; b.sx = b.x; b.sy = b.y; b.perched = false
        b.exit = if (b.x<120) -9.0 else 249.0
        nextFly = t+24+random()*33
    }
    private fun flap() { beat = t; hold = max(hold,t+1.55) }
    private fun answer() { quackAt = t; hold = max(hold,t+1.6) }
    private fun dip() {
        if (t-beat<duckPush || t-beat>=duckLand) beat = -10.0
        quackAt = -10.0; bath = t; hold = max(hold,t+2.85)
    }

    fun tap(px: Double, py: Double): Boolean {
        val guest = program
        if (guest != null && guest.active && !view.still) {
            if (py>=201.0 && py<222.0) return false
            if (guest.progress < .45 && guest.branch < 2 && guest.visibleTarget(px,py) &&
                abs(px-guest.targetX) <= 9 && abs(py-guest.targetY) <= 9) return false
        }
        if (tick<0 || px<0 || px>239 || py<70 || py>213 || pose.x !in -7..246) return false
        val dx = (px-pose.x)/17
        val dy = (py-pose.y+pose.lift+7)/13
        if (!(dx*dx+dy*dy<=1)) return false
        if (view.still || t-shipAt<Flight.END) return true
        flee()
        wake = t; nextRest = t+10+random()*13
        taps.removeAll { t-it>=4 }; taps.add(t)
        if (taps.size==3 && floor(view.hour)==21.0 && (program!=null || event==null)) {
            if (program!=null && (occupied || event!=null || walker!=null || bug!=null)) {
                saucerWaiting=true
                answer()
            } else launchSaucer()
        } else if (t-bath>2.1) {
            when (taps.size) { 1 -> answer(); 2 -> flap(); else -> dip() }
        }
        if (taps.size>=3) taps.clear()
        walker?.let { if (!it.greeted && abs(x-it.x)<56) it.curious = true }
        return true
    }

    private fun insect() {
        val b = bug ?: run {
            if (occupied || program!=null && walker!=null || event!=null || t<nextFly || wet>.11 || t<hold || t-turning<1.1 || abs(x-120)>65 || sleep>0) return
            val start = if (dir==1) 248.0 else -8.0
            Bug(start,t,night,abs(x-start)/36+1.3).also { bug = it }
        }
        if (wet>.16 || night!=b.glow || t-turning<.9 || t-shipAt<Flight.END) flee()
        if (b.departure>=0) {
            val away = t-b.departure
            val q = visitorExit(b,away)
            b.x = visitorOutX(b,q)
            b.y = visitorOutY(b,away,q)
            if (q==1.0) bug = null
            return
        }
        val age = t-b.t0
        val u = age-b.duration
        b.x = visitorX(b,age)
        b.y = visitorY(b,age)
        b.perched = u>=1.35
        if (u>(if (b.glow) 4.1 else 3.15)) {
            if (!b.glow) flap() else answer()
            flee()
        }
    }

    private fun advanceWalker() {
        val w = walker ?: run {
            if (occupied || program!=null && bug!=null || event!=null || t-shipAt<Flight.END || (t<nextWalk && (wet<.17 || t<rainWait))) return
            Walker(if (x>120) -1 else 1,wet>.12).also { walker = it }
        }
        val d = w.dir
        if (!w.greeted && (abs(w.x-x)<19 || w.curious) && abs(x-120)<96 &&
            w.x in 51.0..188.0 && w.owner in 41.0..198.0) {
            w.greeted = true; w.since = t; w.stopped = true
        }
        val u = t-w.since
        if (w.stopped && u>2.85) w.stopped = false
        if (w.stopped && u>.76 && !w.barked) {
            w.barked = true
            if (t-shipAt>Flight.END && t-bath>2.4 && t-quackAt>1.7) {
                wake = t; flee()
                if (wet>.25) flap() else answer()
            }
        }
        w.hop = greetingHeight(u)
        val cruise = if (w.wet) 16.0 else 12.0
        val rush = if (w.greeted) 6*arc(u,2.85,3.32,3.64,4.68) else .0
        val target = if (w.stopped) 0.0 else cruise+rush
        w.v += (target-w.v).coerceIn(-dt*42,dt*32)
        val gap = (w.x-w.owner)*d
        val desired = (w.v+(gap-(if (w.stopped) 14 else 17))*2.4).coerceIn(0.0,22.0)
        w.ownerSpeed += (desired-w.ownerSpeed).coerceIn(-dt*32,dt*30)
        val step = dt*w.ownerSpeed
        val advance = min(dt*w.v, max(0.0,21+step-gap))
        w.distance += advance; w.x += d*advance
        w.pace += step; w.owner += d*step
        if ((w.owner-120)*d>134) {
            walker = null
            nextWalk = t+(if (night) 65 else 40)+random()*43
            rainWait = t+30+random()*23
        }
    }

    // The insect aims at the previous pose. Advance it before moving the duck.
    private fun update(p: Palette) {
        t = ++tick * dt
        wet += (view.rain-wet)*.07
        if (t>nextBlink+.15) nextBlink = t+2+random()*5
        val shipTime = t-shipAt
        program?.let { directFestival(it,p) }
        direct(); advanceWalker(); insect()
        val near = bug?.let { it.departure<0 && t-it.t0>it.duration-1.3 } == true
        if (!occupied && event==null && t>nextRest && bug==null && t>hold && abs(x-120)<76 && t-turning>1.2) {
            nextRest = t+16+random()*14
            if (wet>.16) flap()
            else if (night || (view.season==3 && random()<.65)) {
                hold = t+4+random()*4; wake = hold-.6
            } else dip()
        }
        sleep = clamp(sleep+(if (t<wake) dt*1.4 else -dt*2.7))
        val guest = program
        val excursion = event?.lane(t) ?: guest?.lane(t) ?: .0
        val visiting = guest?.fraction(t) ?: .0
        val watching = guest?.attends(visiting) == true
        val sailing = t>=hold && !near && !watching && t-turning>1.2
        val edge = 120-dir*(x-120)
        if (sailing && edge<boundary) {
            turning = t; flipAt = tick+18; turns++
            boundary = if (turns>1 && random()<.3) -16.0 else 26+random()*22
        }
        val turn = t-turning
        if (tick==flipAt) dir *= -1
        val cruise = (if (night) 3.3 else 4.8)+1.4*sin(phase+t*2.3)+wet
        val target = if (sailing && turn>1.2) lerp(cruise,8.0,ease((abs(x-120)-95)/20)) else 0.0
        speed += (target-speed)*(if (target==0.0) .108 else .055)
        x += dir*speed*dt
        // A queued launch can happen in directFestival, after shipTime was
        // sampled. Stop residual paddling even for a central, zero-length swim.
        val docking = t-shipAt
        if (docking in .0..2.1) {
            val next = flight.swim(docking)
            speed = abs(next-flight.swim(docking-dt))/dt
            x = next
        }
        drift += speed*dt
        val q = t-quackAt
        val f = t-beat
        val b = t-bath
        // A third tap mid-flight prepares the plunge on the way down. Only
        // shorten the time spent inverted, never cut the airborne path short.
        val delay = if (beat<=bath) max(.0,beat+duckLand-bath) else .0
        val entry = b-delay
        val diving = arc(b,.10+delay,.70+delay,1.46,2.10)
        val asking = arc(q,0.0,.34,1.02,1.48)
        val nearShip = arc(shipTime,.55,1.9,7.4,8.1)
        val facing = if (shipTime>7.7) max(asking,arc(shipTime,8.0,8.4,9.2,9.8)) else 0.0
        val toShore = if (excursion>0) arc(visiting,.025,.12,.18,.29) else 0.0
        val wanted = if (turn>1.25 && b>2.3 && f>1.3 && !near) max(facing,toShore) else 0.0
        look += (wanted-look).coerceIn(-.14,.14)
        val attending = if ((near || watching) && b>2.1) 1.0 else 0.0
        tilt += (max(attending,nearShip)-tilt).coerceIn(-.12,.12)
        pose.x = rnd(x)
        pose.y = rnd(187+excursion+3*sin(phase+drift*.036)+sin(t*2.07+phase)*.65)
        pose.rest = ease(sleep)
        val tuck = arc(pose.rest,.08,.41,.55,.94)
        pose.look = max(tuck,max(look,arc(turn,0.0,.43,.78,1.2)))*(1-ease(diving/.25))
        pose.depth = diving
        pose.reach = flight.reach(shipTime)
        pose.lift = rnd(flight.lift(shipTime))
        val landing = f-duckLand
        val returned = shipTime-Flight.LAND
        val breast = b-2.1
        if (abs(entry-.30)<dt*.5) {
            pose.sipAt = t; pose.sipX = pose.x+dir*(pose.duckNeckX()+9); pose.sipY = pose.y
        }
        // Anchor in simulation, never on the first displayed frame after a hit.
        if (abs(landing)<dt*.5 || abs(breast)<dt*.5 || (returned<=0 && returned> -dt)) {
            splash = if (returned<=0 && returned> -dt) shipAt+Flight.LAND else t
            pose.waterX = pose.x; pose.waterY = pose.y
            pose.jet = when {
                abs(landing)<dt*.5 -> 60.0
                abs(breast)<dt*.5 -> 40.0
                else -> 47.0
            }
        }
        val preload = arc(f,.0,.16,.17,duckPush)
        val wings = arc(f,.03,.21,.22,.39)+arc(f,.4,.63,.77,1.12)
        pose.flap = rnd(3*wings*(1-ease(diving/.28)))
        val quiet = 1-maxOf(arc(f,.0,.11,1.2,1.55),arc(b,.0,.1,2.41,2.8),arc(shipTime,1.6,2.1,7.5,7.9))
        val bob = quiet*(.55+.28*min(1.0,speed/5))*sin(phase+t*2.3-.85)
        // Keep the original beak anchor through pick-up and transfer. The
        // head otherwise steadies against the hull; the throat leads a call.
        val cargo = arc(shipTime,1.6,2.1,4.86,5.2)
        val inhale = if (f>1.3 && b>2.3) arc(q,.08,.29,.31,.46) else .0
        val voice = if (f>1.3 && b>2.3) arc(q,.32,.47,.63,.88) else .0
        val nod = arc(t-nodAt,.0,.22,.27,.53)
        val rebound = arc(b,1.82,2.04,2.05,2.3)
        // Buoyancy rolls the breast over the surface, then it slaps back
        // down at 30 px/s, the initial speed of the damped response below.
        val breach = if (breast>-.18 && breast<0) 30*breast*(1+breast/.18) else .0
        val sink = duckSettle(landing,60.0)+duckSettle(returned,26.0)+duckSettle(breast,30.0)+breach
        pose.pressed = rnd(bob+2*preload+sink+inhale+max(.0,.8*sin(3*t))*cargo)
        pose.pitch = max(.72*nod,.35*arc(entry,.0,.12,.13,.27))
        pose.neck = -.78*bob+.55*sin(t*2.7)*cargo + 3*nod + inhale-2*voice +
            preload-arc(f,.15,.34,.54,.78)-arc(entry,.0,.10,.11,.23)-2*rebound
        pose.delighted = q>.53 && q<.72 && voice>.35
        pose.blink = t>=nextBlink || preload>.6 || sink>1.1 || sleep>.45 || diving>.2 ||
            (b>2.08 && b<2.25) || nod>.66 || (landing>-.05 && landing<.10)
        pose.call = voice>.55 || (f>.22 && f<.68) || (shipTime>2.54 && shipTime<2.8) || (shipTime>4.39 && shipTime<4.84)
    }

    override fun draw(pixels: IntArray, v: Scene, p: Palette, night: Boolean) {
        if (tick<0 || view.date!=v.date || floor(view.hour)!=floor(v.hour)) taps.clear()
        view = v
        this.night = night
        if (tick<0) update(p)
        if (!v.still) elapsed += (v.time-last).coerceIn(0.0,120.0)
        last = v.time
        val goal = floor(elapsed/dt+1e-7).toLong()
        while (tick<goal) update(p)
        paints(p,night)
        frame = pixels
        shift.fill(Int.MIN_VALUE)
        walker?.let { walk(it) }
        animal.clear()
        val bank = event
        if (bank != null && !bank.inFront) bankScene(bank)
        val flightAge = present-shipAt
        if (flightAge < Flight.END) {
            pose.reach = flight.reach(flightAge)
            pose.lift = rnd(flight.lift(flightAge))
            saucer(flightAge)
        }
        // Draw the near shallows over the duck, the far shore behind it.
        val guest=program
        val foreground = guest?.inFront == true
        if (foreground) duck()
        guest?.draw(pixels,v,p,night,elapsed,pose.x.toDouble(),pose.y.toDouble())
        if (!foreground) duck()
        if (bank != null && bank.inFront) bankScene(bank)
        if (flightAge < Flight.END) parcel(flightAge)
        bug?.let { visitor(it) }
    }
}