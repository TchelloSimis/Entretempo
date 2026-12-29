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
    private fun dot(k: Char, x: Int, y: Int, w: Int = 1) = bar(colors[k.code],x,y,w)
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
        dot('m',x-11,y,22)
        for (k in 0..1) {
            val q = (t*.65+k*.5)%1
            val dx = rnd((10+q*(4+speed*10))*dir)
            val w = rnd((3+speed*4)*sin(PI*q))
            val h = rnd(1+q*3)
            if (w>0) {
                dot('l',x-dx-w/2,y-h,w)
                dot('m',x-dx-w/2-dir*2,y+h,w)
            }
        }
        if (impact>=0 && impact<1.25) {
            val u = impact/1.25
            val w = rnd(1+9*sin(PI*u))
            for (s in sides) {
                val a = x+s*(7+15*u)
                dot('l',a-w/2,y+rnd(u*4),w)
                dot('m',a-w/2,y-rnd(u*4),w)
                for (k in 0..1) {
                    val r = impact*2.2-k*.22
                    if (r>=0 && r<1) dot('w',x+s*(7+r*(if (k==1) 6 else 10)),
                        y-4*r*(1-r)*(if (k==1) 5 else 9),if (r<.32) 2 else 1)
                }
            }
        }
    }

    private class Pose {
        var x = 0; var y = 0; var lift = 0; var pressed = 0; var flap = 0
        var depth = 0.0; var rest = 0.0; var look = 0.0
        var blink = false; var call = false
        var tipX = 0; var tipY = 0; var reach = 0.0
    }
    private val pose = Pose()
    private fun duck() = with(pose) {
        val base = y-lift+rnd(pressed+max(0.0,.8*sin(3*t)))
        val lit = lift>0 || elapsed-shipAt in 3.0..Flight.LAND
        val white = colors['w'.code]
        val shadow = colors['c'.code]
        if (lit) { colors['w'.code] = colors['v'.code]; colors['c'.code] = colors['g'.code] }
        if (lift < 2) ripples(x.toDouble(),y.toDouble(),dir,speed/6,t-splash)
        with(Surface(x.toDouble(),y.toDouble(),dir)) {
            if (depth>.76) {
                val kick = sin(t*16)>0
                put(web,-3,base-(if (kick) 6 else 9))
                put(web,-1,base-(if (kick) 10 else 6))
                put(upend,1,base+rnd(4*(1-depth)))
            } else {
                if (lift>0) {
                    val kick = sin(t*12)>0
                    put(if (kick) leg else oar,-3,base-1)
                    put(if (kick) oar else leg,3,base-1)
                }
                val front = look>.76
                val turning = look>.24
                val tucked = rest>.63
                val nx = rnd(5*(1-look)-6*rest+4*depth-tilt+2*reach)
                val ny = base-7+rnd(4*rest+14*depth-2*tilt+sin(t*2.7)*.55+6*reach)
                tipX = x+dir*(nx+9)
                tipY = ny-rnd(tilt)-3+rnd(4*reach)
                val lean = depth>.34
                if (flap>1 && !front) put(wing[flap],4,base-1)
                put(if (lean) dive else if (front) breast else hull,0,base)
                if (!lean) for (j in ny until base-6) {
                    span('i',nx-4,j,9); span('c',nx-3,j,7); span('w',nx-2,j,5)
                }
                if (reach>.12) {
                    put(wing[flap],0,base)
                    put(collar,nx-2,base-7)
                }
                if (front) {
                    put(face,nx,ny)
                    for (s in sides) {
                        span('i',nx+4*s,ny-4,if (blink) 2 else 1)
                        if (!blink) span('i',nx+4*s,ny-5)
                    }
                    put(if (call) shout else nose,nx,ny)
                } else {
                    val f = if (tucked) -1 else 1
                    put(if (turning) quarter else head,nx,ny,f)
                    val ex = nx+3*f
                    val ey = ny-4
                    if (blink || tucked) span('i',ex-1,ey,2)
                    else { span('i',ex,ey-1); span('i',ex,ey) }
                    if (turning && !blink) span('i',nx+5,ey)
                    if (turning) put(if (call) shout else nose,nx+4,ny)
                    else if (reach>0) {
                        for (r in if (call) quack else bill) for (i in r.x until r.x+r.width)
                            span(r.key,nx+i,ny+r.y-rnd(tilt)+rnd((i-4)*reach*.8))
                    } else put(if (call) quack else bill,nx,ny-rnd(tilt),f)
                }
                if (!lean && !front && reach<=.12) put(wing[flap],0,base+rnd(depth*3))
                if (!lean && depth<.26 && rest<.5 && reach<=.12) {
                    if (!front && flap<2) put(ribbon[rnd(1+sin(t*3.7))],nx-3,base-8)
                    put(collar,nx,base-7+rnd(depth*10))
                }
                if (front) for (f in sides) {
                    span('s',7*f,base-4); span('c',7*f,base-5)
                }
            }
        }
        if (lit) { colors['w'.code] = white; colors['c'.code] = shadow }
        if (lift < 2) { dot('m',x-9,y,19); dot('l',x+dir*9-2,y,5); dot('l',x-dir*8-2,y+1,4) }
    }

    // The projector is bolted to the keel. The water lights up only after
    // the cone reaches it. A correction across the last few pixels of drift
    // keeps the pool underneath the load, not underneath the pilot's head.
    private fun saucer(u: Double) {
        val x = rnd(flight.x(u))
        val y = rnd(flight.y(u))
        val bank = flight.bank(u)
        val water = pose.y
        val beam = flight.beam(u)
        val aperture = y+8
        val gather = flight.gather(u)
        val dockX = pose.x + flight.facing*rnd(2 + gather*4)
        if (beam > 0) {
            val height = max(1, water - aperture)
            val h = rnd(height*beam)
            for (j in 0 until h) {
                val q = j.toDouble()/height
                val centre = rnd(lerp(x.toDouble(), dockX.toDouble(), q))
                val w = 4 + rnd(15*q + 5*gather*sin(q*PI))
                val yy = j+aperture
                bar(0x2768f7db,centre-w,yy,2*w+1)
                if (j%3!=0) { dot('t',centre-w,yy); dot('t',centre+w,yy) }
                val band = (j+floor(u*23).toInt())%21
                if (band==0 || band==1) {
                    dot(if(band==0) 'g' else 't',centre-w+1,yy,3)
                    dot(if(band==0) 'g' else 't',centre+w-3,yy,3)
                } else if (j%2==0) {
                    for (i in -w+2 until w-1) if ((i+j)%4==0) bar(0x556fffe5,centre+i,yy)
                }
            }
            if (h>=height-1) for (j in 0..5) {
                val w = rnd(18-2*j+sin(u*7+j)*2)
                dot(if (j%2!=0) 't' else 'g',dockX-w,water+2*j,w-3)
                dot(if (j%2!=0) 'g' else 't',dockX+4,water+2*j,w-2)
            }
        }
        // Pixel shear of the hull, cabin and position lights about one axle.
        for (r in ship) for (i in r.x until r.x+r.width) dot(r.key,x+i,y+r.y+rnd(bank*i))
        val port = x+flight.facing*rnd(-2*arc(u,1.03,1.6,2.89,3.46))
        val nod = rnd(2*arc(u,7.51,7.78,7.84,8.12))
        stamp(reader,port,y+nod)
        dot('v',x-8,y-8+rnd(-8*bank),2)
        dot('v',x-7,y-9+rnd(-7*bank),2)
        dot('g',x+8,y-7+rnd(8*bank),1)
        for (j in -2..2) {
            val lit = (floor(u*5).toInt()+j+2)%5==0
            val light = if (lit || u in 7.67..7.91) 'v' else if (j%2!=0) 'f' else 'r'
            dot(light, x+6*j-1, y+2+rnd(bank*6*j), 3)
        }
        val thrust = arc(u,.70,1.46,1.57,2.74)+ease((u-8.18)/.77)
        for (d in sides) {
            val cx = x+11*d
            val base = y+4+rnd(bank*11*d)
            dot('u',cx-2,base,5); dot('g',cx-1,base,3)
            val plume = rnd((3.6+.65*sin(u*24))*thrust)
            for (i in 1..plume) dot(if (i==1) 'v' else 't',cx-1+i/2*flight.facing,base+i, if (i<3) 3 else 1)
        }
        // A red parcel slips out of the carrier. One impact, at a fixed spot.
        val age = u-Flight.SPLASH
        if (age in 0.0..1.35) {
            val sx = flight.dropX(Flight.SPLASH)
            rings(sx, water.toDouble(), age/1.35)
            for (i in -2..2) {
                val z = age/(.33+.06*abs(i))
                if (z<1) dot('w',sx+i*(1+4*z),water-4*z*(1-z)*(4+abs(i)),if (z<.15) 2 else 1)
            }
        }
        val rising = u-3.09
        for (i in -2..2) {
            val fall = rising-.13*(i+2)
            if (fall in .0.. .36) {
                val yy = rnd(water-flight.lift(u-fall)*(1-(fall/.36).pow(2)))
                if (yy < water) { dot('l',pose.x+3*i,yy); dot('w',pose.x+3*i,yy-1) }
            }
        }
    }

    // Draw the prop over the bill. It opens only in the updraft, not at the
    // moment the package falls. The last page still turns as the pilot nods.
    private fun parcel(u: Double) {
        val side = flight.facing
        val pickup = ease((u-Flight.PICKUP)/.08)
        val release = ease((u-Flight.PASS)/.32)
        val q = flight.take(u)
        val aim = flight.drawIn(u)
        val lipX = pose.tipX + side*5
        val lipY = pose.tipY + 2
        val sx = lerp(flight.dropX(u),lipX.toDouble(),pickup)
        val sy = lerp(flight.dropY(u,pose.y.toDouble()),lipY.toDouble(),pickup)
        val held = flight.y(u)-1 + 2*arc(u,7.51,7.78,7.84,8.12)
        val bx = rnd(lerp(sx,flight.x(u),aim))
        val by = rnd(lerp(sy,held,q) - release*3*sin(PI*q))
        val flap = ease((u-4.8)/.49)
        val sprite = if (flap < .18) folded else if (flap < .79) opening else book
        val pitch = if (u in Flight.RELEASE..Flight.SPLASH)
            side*.47*sin(PI*(u-Flight.RELEASE)/(Flight.SPLASH-Flight.RELEASE)) else .0
        for (r in sprite) for (i in r.x until r.x+r.width) dot(r.key,bx+i,by+r.y+rnd(pitch*i))
        if (q>=.97) {
            val turn = ease((u-6.22)/.56) + ease((u-7.01)/.59)
            val edge = rnd(5*cos(PI*turn))
            val tip = by-5-rnd(3*abs(sin(PI*turn)))
            if (abs(edge)<5) {
                line('w',bx,by-3,bx+edge,tip)
                line('f',bx,by-2,bx+edge,tip+1)
            }
            dot('g',bx-6,by-1,2); dot('g',bx+5,by-1,2)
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

    private fun walk(w: Walker) {
        val d = w.dir
        val x = rnd(w.x)
        val owner = rnd(w.owner)
        val speed = ease(w.ownerSpeed/9)
        val pace = (w.pace/10) % 1
        val stride = sin(2*PI*pace)
        val u = t-w.since
        val bend = arc(u,.35,.82,1.83,2.73)
        val y = 150-rnd(speed*.87*abs(stride))+rnd(bend)
        val cy = 150-rnd(w.hop)
        val arm = owner+d*(4+rnd(bend))
        val handY = y-7+rnd(1.7*bend)
        val collarX = x+2*d
        val collarY = cy-3
        val span = abs(collarX-arm)
        val sag = (17.0-span).coerceIn(.0,7.0)*.50+.29*sin(2*PI*pace)*speed
        // Ground contact stays on the planks. The tautening lead pulls the
        // hand, and only the dog's end follows a jump.
        bar(0x63131a2a,owner-4,150,9)
        val cast = 6-rnd(.70*w.hop)
        bar(0x76131a2a,x-cast,150,cast*2+1)
        for (i in 0..span) {
            val f = i.toDouble()/max(1,span)
            dot('c',arm+d*i,rnd(lerp(handY.toDouble(),collarY.toDouble(),f)+4*f*(1-f)*sag))
        }
        for (s in 0..1) {
            val phase = (pace+s*.5)%1
            val swing = stepY(phase)
            val side = if (s==0) -1 else 1
            val foot = rnd(w.owner+d*stepX(phase,10.0))
            val sole = 150-rnd(2*swing*speed)
            val hip = owner+side
            val knee = (hip+foot)/2+d*rnd(swing*speed+.49)
            line('i',hip,y-5,knee,sole-3)
            line('i',knee,sole-3,foot,sole-1)
            dot('i',foot+(if (d<0) -1 else 0),sole,2); dot(if (s==0) 's' else 'c',foot,sole-1)
        }
        val torso = owner+d*rnd(bend)
        if (w.wet) {
            val post = torso+3*d
            line('c',post,y-17,post,handY)
            stamp(canopy,torso+d*2,y,d)
        }
        val armColor = if (w.wet) 'o' else 'r'
        val free = torso-d*rnd(3.5 + 1.5*stride*speed)
        line(armColor,torso-d,y-9,free,y-6); dot('h',free,y-5)
        stamp(if (w.wet) coat else shirt,torso,y,d)
        line(armColor,torso+d,y-8,arm,handY)
        dot('h',arm,handY)
        val activity = ease(w.v/8)
        val up = ease(w.hop/2.1)
        val crouch = arc(u,.08,.26,.29,.39)+arc(u,.66,.73,.77,.85)+arc(u,1.13,1.19,1.23,1.34)
        val shoulder = cy+rnd(crouch)
        for (pair in sides) for (s in sides) {
            val phase = (w.distance/5.5 + if (s==pair) .5 else .0)%1
            val knee = x+pair*d*3
            val paw = rnd(w.x+d*(pair*3+stepX(phase,5.5)*(1-up)-pair*up))
            val sole = cy-rnd(stepY(phase)*activity+up)
            line(if (s<0) 'i' else 'k',knee,shoulder-2,paw,sole-1)
            dot(if (s<0) 'i' else 'k',paw,sole)
        }
        val wag = rnd(1.5*sin(t*(if (w.stopped) 17 else 10)))
        line('y',x-4*d,shoulder-3,x-7*d,shoulder-5+wag)
        stamp(dog,x,shoulder,d)
        stamp(ears,x,shoulder-rnd(arc(u,.28,.5,.68,.76)+arc(u,.8,.98,1.16,1.26)),d)
        line('r',collarX,shoulder-4,collarX,collarY+1)
        if (w.stopped && (u in .47.. .73 || u in .95..1.17 || u in 1.61..2.38)) {
            dot('i',x+6*d,shoulder-2)
            dot('r',x+5*d,shoulder-1)
        }
    }

    private class Bug(val start: Double, val t0: Double, val glow: Boolean, val duration: Double) {
        var x = start; var y = 148.0; var perched = false
        var departure = -1.0; var exit = 0.0; var sx = 0.0; var sy = 0.0
    }
    private fun visitor(b: Bug) {
        val settle = if (b.departure >= 0) .0 else ease((t-b.t0-b.duration-.85)/.53)
        val x = rnd(lerp(b.x,pose.tipX.toDouble(),settle))
        val y = rnd(lerp(b.y,pose.tipY-3.0,settle))
        if (b.glow) {
            val r = 2+rnd(1.2*(1+cos(t*5)))
            for (j in -r..r) {
                val w = rnd(sqrt((r*r-j*j).toDouble()))
                bar(0x37fff27a,x-w,y+j,2*w+1)
            }
            dot('f',x-1,y,3); dot('v',x,y-1); dot('v',x,y)
        } else {
            val flap = if (b.perched) sin(t*4) else sin(t*28)
            for (s in sides) {
                val dx = s*(if (flap>.4) 1 else 2)
                dot('i',x+dx,y-2); dot('i',x+dx+s,y-2)
                dot('r',x+dx,y-1); dot('y',x+s,y)
                if (flap<.4) { dot('o',x+dx+s,y-1); dot('i',x+dx+s,y) }
                if (flap<-.25) { dot('o',x+dx,y); dot('i',x+dx,y+1) }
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
            val z = u-(if (j==0) .42 else reply)
            val q = z/1.06
            if (z>-.39 && z<.1) {
                // A bow wave before the nose breaks the surface.
                val w = rnd(5*leapArc((z+.39)/.49))
                val x = from+side*rnd(z*18)
                dot('m',x-w,water,2*w); dot('l',x-w+1,water-1,w)
            }
            if (q in 0.0..1.0) {
                val x = rnd(from+(to-from)*q)
                val y = water+8-rnd((if (e.startled) 37-j*4 else 28-j*3)*leapArc(q))
                val tilt = (2*q-1)*.86
                val flick = sin(4*PI*q)*leapArc(q)
                with(Surface(x.toDouble(),water.toDouble(),side)) {
                    for (r in carp) for (i in r.x until r.x+r.width) {
                        val tail = max(0,-i-3)
                        val bend = rnd(i*tilt+tail*.43*flick+i*i*.023*leapArc(q))
                        span(if (j==1 && r.key=='o') 'y' else r.key,i,y+r.y+bend)
                    }
                }
            }
            bankWash(from+side*5,water,z-.04,-side,5)
            bankWash(to+side*3,water,z-.99,side,if (e.startled) 10 else 7)
        }
        if (e.bird) fishing(e,u,near,shoal,u-reply-.99)
    }

    private fun fishing(e: Event, u: Double, target: Int, bank: Int, spray: Double) {
        if (u<1.18) return
        val d = e.dir
        val water = 165
        val perch = target-21*d
        val a = clamp((u-1.18)/3.27)
        val b = clamp((u-6.55)/4.12)
        val first = if (d>0) -27 else 266
        val last = 239-first
        val x = rnd(first+(perch-first)*a*(1.65-.65*a)+(last-perch)*b*(.43+.57*b))
        val spread = 1-ease((u-4.25)/.52)+ease((u-6.11)/.48)
        // After a high splash the heron needs a second push to get clear.
        val kick = if (e.startled) 7.36 else 6.55
        val hop = if (e.startled) leapArc((u-6.55)/.81) else 0.0
        val climb = clamp((u-kick)/(10.67-kick))
        val fly = 1-ease((u-3.62)/.83)+ease((u-kick)/.76)+.56*hop
        val flap = (u-4.35)*9.7
        val brace = arc(u,4.43,4.57,4.61,4.87)+arc(u,6.17,6.44,6.46,6.67)
        val stab = arc(u,5.02,5.32,5.44,5.91)
        val coil = arc(u,4.76,5.02,5.03,5.24)
        val y = water-11+rnd(-51*(1-a*a)-57*climb*(2-climb)-10*hop+fly*(2*sin(flap-.9)+4*sin(12*climb))+2*brace+2*stab)
        val foot = if (u in 4.45..6.55) water else min(water,y+11)
        val neck = rnd(4+4*fly+10*stab-2*coil)
        val eye = y+rnd(-11+6*fly+15*stab-2*coil)
        val tipX = neck+9-rnd(2*stab)
        val tipY = eye+1+rnd(4*stab)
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
            for (i in 2..tipX-neck) {
                val by = eye+rnd((tipY-eye)*i.toDouble()/(tipX-neck))
                span('i',neck+i,by-1); span(if(i<6) 'y' else 'o',neck+i,by)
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
        bankWash(perch,water,u-4.45,d,3); bankWash(perch,water,u-6.55,-d,4)
        if (e.startled) {
            val step = (kick-6.55)/4.12
            bankWash(rnd(perch+(last-perch)*step*(.43+.57*step)),water,u-kick,-d,6)
        }
        // The returning fish dislodges a flower. It drifts into range;
        // from contact on, the bill tip itself carries the stem.
        if (spray>=0) {
            val hit = u>=5.32
            val drift = clamp(spray/(5.32-(u-spray)))
            val fx = if (hit) x+d*tipX else target-d*rnd(4*(1-drift)*(1-drift))
            val fy = if (hit) tipY else rnd(lerp(bank+4.0,water.toDouble(),ease(drift))-
                5*ease(spray/.17)*(1-ease((drift-.13)/.87))-(if (e.startled) 12 else 5)*leapArc(spray/.62))
            val surface = if (hit) water else rnd(lerp(bank.toDouble(),water.toDouble(),ease(drift)))
            with(Surface(fx.toDouble(),surface.toDouble(),d)) {
                span('i',1,fy,4); span('t',1,fy-1,3)
                span('a',3,fy-6,3); span('a',1,fy-5,6); span('a',0,fy-3,9)
                span('a',2,fy-1,5); put(bloom,4,fy-2)
            }
            bankWash(target-d,water,u-5.32,-d,2)
        }
    }

    private fun family(e: Event, u: Double) {
        val d = e.dir
        val at = e.pause
        val z = if (at==null) -1.0 else u-at
        for (j in e.kids downTo 0) {
            val kid = j!=0
            val x = e.distance(u,j)
            val cx = rnd(x)
            val run = if (d>0) x else 239-x
            val step = if (kid) 7 else 11
            val q = run/step
            val leap = if (kid) (u-e.launch(j))/.54 else -1.0
            val air = leapArc(leap)
            val squat = arc(leap,-.42,-.12,-.08,.06)+arc(leap,.93,1.07,1.12,1.39)
            val wait = arc(z,0.0,.4,2.2,2.6)
            val bob = (1-wait)*(1-air)*(.5-.58*cos(q*4*PI))
            val y = 149-rnd(bob+(6+j)*air-squat-.65*wait)
            val watch = arc(z,.46+.12*j,.95+.12*j,2.32+.15*j,2.93+.15*j)
            val head = rnd(-2*watch+if (kid) (2*leap-1)*air*1.6 else .62*sin(q*2*PI)*(1-wait))
            val hip = if (kid) 4 else 7
            val shadow = hip+3-rnd(air*3)
            dot('i',cx-shadow,150,2*shadow+1)
            // Two staggered pairs. Plant in world space for > half a cycle;
            // only an unweighted paw may move to the next print.
            for (leg in sides) for (s in sides) {
                val gait = q+(if (leg==1) .5 else 0.0)+(if (s==1) .38 else 0.0)
                val f = gait-floor(gait)
                val swing = clamp((f-.57)/.43)
                val stride = step*(.285-f+ease(swing))
                val fx = rnd(x+d*(s*hip+stride*(1-air)+s*air*3))
                val foot = 150-rnd((if (kid) 1.55 else 2.0)*leapArc(swing)*(1-wait)*(1-air)+(6+j)*air)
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
            } else {
                dot('i',cx+12*d,y-9+head); dot('h',cx+10*d,y-7+head)
                if (z in .91..1.21 || z in 2.16..2.36) {
                    dot('k',cx+d*6-1,y-10+head,3); dot('i',cx+6*d-1,y-9+head,3)
                }
                if (at!=null && z>=0) noseButterfly(cx+11*d,y-11+head,d,z)
            }
        }
    }

    private fun noseButterfly(nose: Int, top: Int, d: Int, z: Double) {
        val a = clamp(z/1.02)
        val b = clamp((z-2.17)/3.74)
        val flutter = 1-ease((z-.76)/.26)+ease((z-2.05)/.3)
        val from = if (d>0) -8 else 247
        val x = rnd(nose+(from-nose)*(1-a)*(1-a)+d*241*b*(.41+.59*b))
        val y = rnd(top-32*(1-a)-48*b*(2-b)+flutter*(5*sin(11*z)-4*leapArc(a)))
        val wing = rnd(2+(.45+1.13*flutter)*sin(20*z-15*clamp((z-1)/1.17)*1.17))
        for (s in sides) {
            val tx = x+s*(4-wing/2)
            line('i',x,y-1,tx,y-wing-1); line('r',x+s,y-1,tx,y-wing-2)
            dot('o',tx-1,y-wing-2,3); dot('y',tx,y-wing-3); dot('r',x+2*s,y-1)
        }
        line('i',x,y,x,y-3); dot('f',x,y-3)
    }

    private fun hunt(e: Event, u: Double) {
        val d = e.dir
        val water = rnd(e.ay)
        val start = rnd(e.ax)
        val snap = if (e.scared) 1.8 else 2.56
        val z = u-snap
        val away = if (e.scared) 3.42 else 4.1
        val first = (u-.45)/.71
        val back = (u-away)/.68
        val skip = if (e.scared) (u-4.47)/.49 else -1.0
        val flight = maxOf(leapArc(first),leapArc(back),leapArc(skip))
        val press = arc(u,.3,.42,.44,.51)+arc(u,1.13,1.25,1.32,1.62)+
            arc(back,-.39,-.12,-.04,.09)+arc(skip,-.6,-.27,-.12,.08)
        val reach = arc(z,-.13,.09,.21,.43)
        val gulp = arc(z,.29,.4,.51,.72)
        val kick = arc(first,-.04,.18,.41,.83)+arc(back,-.04,.15,.57,.91)+arc(skip,-.04,.22,.49,.91)
        val exit = if (e.scared) 4.96 else 4.78
        val x = start+d*rnd(17*clamp(first)+19*clamp(back)+13*clamp(skip)+2*reach)
        val y = water+rnd(11*(1-ease(u/.33))+2*press+12*ease((u-exit+.03)/.28)-
            19*leapArc(first)-15*leapArc(back)-8*leapArc(skip)-2*reach+gulp+.7*sin(6*u)*(1-flight))
        val pen = Surface(x.toDouble(),water.toDouble(),d)
        with(pen) {
            // Fold the legs back under the belly before the next splash.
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
                span('u',ankle-2,foot+1,3); span('g',ankle-3,foot+1)
                if (kick>.46) span('t',ankle-2,foot+2,2)
            }
            if (flight>.05) {
                val front = 5+rnd(4*flight)
                for (i in 4..front) {
                    span('i',i,y-1); span('t',i,y-2)
                }
                span('g',front,y-3,2)
            }
            put(frog,0,y)
            val chin = rnd(2*gulp)
            span('i',-1,y-1+chin,5); span('g',0,y-2+chin,3)
            if (gulp>.33 || z in -.15..-.07) {
                for (i in -5..2 step 7) {
                    span('t',i,y-7,3); span('i',i,y-8,3)
                }
            }
        }
        if (z<.36) {
            val seek = min(u,snap+.13)
            val a = clamp(seek/1.71)
            val mx = x+4*d
            val my = y-4
            val edge = if (d>0) -8 else 247
            val target = start+d*(35+4*sin(5*seek))
            var fx = rnd(target+(edge-target)*(1-a)*(1-a))
            var fy = rnd(water-25-13*(1-a)+4*sin(6*seek))
            if (z>=0) {
                // One tip. Freeze the insect at interception and carry it back
                // on that very pixel, never interpolate its position twice.
                val length = if (z<.13) leapArc(z/.26) else 1-ease((z-.13)/.23)
                val tx = rnd(mx+(fx-mx)*length)
                val ty = rnd(my+(fy-my)*length)
                line('a',mx,my+1,tx,ty+1); line('r',mx,my,tx,ty)
                if (z>=.13) { fx=tx; fy=ty }
            }
            dot('i',fx-2,fy,5); dot('f',fx,fy,2)
            if (z<.13) {
                val high = rnd(abs(sin(u*23))*2)
                line('s',fx,fy-1,fx-1,fy-1-high); line('s',fx,fy-1,fx+1,fy-1-high)
                dot('w',fx-2,fy-1-high,2); dot('v',fx+1,fy-1-high,2)
            }
        }
        bankWash(start,water,u-.44,-d,4)
        bankWash(start+17*d,water,u-1.16,d,6)
        bankWash(start+17*d,water,u-away,-d,4)
        bankWash(start+36*d,water,u-away-.68,d,6)
        if (e.scared) {
            bankWash(start+36*d,water,u-4.47,-d,3)
            bankWash(start+49*d,water,u-4.96,d,4)
        }
    }

    private fun owling(e: Event, u: Double) {
        val d = e.dir
        val perch = if (d>0) 61 else 179
        val from = if (d>0) -24 else 263
        val land = clamp((u-1.25)/3.15)
        val depart = clamp((u-7.51)/4.99)
        val call = e.call?.let { u-it } ?: -1.0
        val hoot = arc(call,0.0,.32,.61,.95)
        val air = 1-ease((u-3.8)/.6)+ease((u-7.51)/.7)
        val load = arc(u,4.4,4.53,4.58,4.83)+arc(u,7.2,7.43,7.49,7.56)
        val beat = (u-7.45)*10.7
        val x = rnd(from+(perch-from)*land*(1.44-.44*land)+d*208*depart*(.47+.53*depart))
        val y = 149+rnd(-53*(1-land*land)-55*depart*(2-depart)+
            air*(2*sin(beat-.88)+4*sin(13*depart))+load-hoot)
        if (u>=1.25) {
            // Talons grip the actual kerb at 150. The breast can squash or
            // stretch over them but the call doesn't levitate the feet.
            val ground = u in 4.4..7.51
            val foot = if (ground) 150 else min(y+1,150)
            val shade = rnd(8*clamp((y-133)/15.0))
            if (shade>0) dot('i',x-shade,150,shade*2+1)
            val open = max(1-ease((u-4.31)/.48)+ease((u-7.13)/.38),.61*hoot)
            val flap = (.26+.84*cos(beat))*air+(1-air)*(.66+.19*hoot)
            for (s in sides) {
                val ankle = x+s*3
                line('j',ankle,y-3,ankle,foot)
                dot('o',ankle-1,foot,3); dot('y',ankle,foot-1)
                val reach = 2+rnd(open*10)
                for (i in 0..reach) {
                    val q = i.toDouble()/reach
                    val k = x+s*(5+i)
                    val top = y-9+rnd(5*q*(1-open)-i*flap*open-leapArc(q)*2)
                    val depth = rnd(1+(1-q)*5+leapArc(q)*open*2)+if (i%3==1) 1 else 0
                    line('i',k,top-1,k,top+depth)
                    line('j',k,top,k,top+depth-1); dot('k',k,top)
                    if (i%3==1) dot('s',k,top+depth-1)
                }
            }
            stamp(owlet,x,y,d)
            for (s in sides) {
                val eye = x+s*3
                if ((u in 4.47..4.65 || u in 5.94..6.18 || u in 7.25..7.4) && hoot<.1) {
                    dot('c',eye-2,y-9,5); dot('i',eye-2,y-8,5)
                } else {
                    val look = if (ground && call<0) d else 0
                    dot('y',eye-1,y-9,3); dot('y',eye-1,y-8,3)
                    dot('i',eye+look,y-9); dot('i',eye+look,y-8)
                }
            }
            if (hoot>.32) { dot('o',x-1,y-5,3); dot('i',x,y-5); dot('y',x,y-4) }
        }
        // A call brings the closest light between the ear tufts. That one
        // gets a ride out; the other two lead the owl across the lake.
        for (n in 2 downTo 0) {
            val v = u-.35*n
            val approach = clamp(v/4.12)
            val leave = clamp((v-6.52)/4.93)
            val spin = (u+n*1.93)*(1.78+.15*n)
            val follow = if (n==0) ease((call-.23)/.79) else 0.0
            val cx = rnd(lerp(from+(perch+d*(24+11*sin(spin))-from)*approach*(1.6-.6*approach)+
                d*189*leave*(.76+.24*leave),x.toDouble(),follow))
            val cy = rnd(lerp(116+14*cos(spin)+8*hoot-15*leave,y-13.0,follow)-9*leapArc((call-.23)/.79)*(if (n==0) 1 else 0))
            val lit = sin(3*spin)>.15 || follow>.6
            dot('i',cx-1,cy-1,3); dot('i',cx-1,cy+1,3); dot('y',cx-1,cy,3)
            dot(if (lit) 'v' else 'f',cx,cy); dot('f',cx,cy-1)
            if (lit) { dot('f',cx-2,cy); dot('f',cx+2,cy) }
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
        val fold = ease((v-.09)/.66)
        val flex = arc(v,0.0,.16,.18,.4)+arc(v,.56,.76,.77,.94)
        val launch = .82
        val leap = clamp((v-launch)/4.38)
        val start = e.origin ?: (inlet+d*drift(u))
        val run = min(v,launch)
        val brake = run*run/(2*launch)
        val push = if (at==null) 0.0 else drift(at+run-brake)-drift(at)+brake*42/4.38
        val exit = 239-inlet
        val cast = start+d*push
        val x = cast+d*42*leap+(exit-cast-d*42)*leap*leap*(2-leap)
        if (at==null) e.x = x
        val up = ease((v-launch)/.73)
        val beat = (v-.58)*8.7
        val bob = sin(present*3.1)+.42*sin(present*4.7)
        val y = water+rnd(.37+.62*bob+flex-62*leap*(2-leap)+up*(5*sin(14*leap)+1.4*sin(beat-.9)))
        val rock = .11*sin(present*2.7)-.19*up*cos(14*leap)-.15*leapArc((v-.62)/.53)
        val pen = Surface(rnd(x).toDouble(),water.toDouble(),d)
        // The sail doubles back into two swept fins; the stern splits into
        // a tail. Draw solid columns across each crease even at full span.
        with(pen) {
            val fin = fold*(.45+.55*cos(beat))
            val heel = rnd(6+2*fold)
            val peak = rnd(-6*fold)
            val height = rnd(7-2*fold+6*fin)
            val split = rnd(5*fold)
            for (s in sides) for (i in 0..split) if (split>0) {
                val k = -7-i
                val tip = y-2+rnd(rock*k)+s*(i+1)
                for (j in 0..i+1) span(when(j) { 0 -> 'i'; 1 -> 'c'; else -> 's' },k,tip-s*j)
            }
            for (i in -10..10) {
                val edge = abs(i)
                val base = y+rnd(rock*i)
                val rim = base-4-rnd(fold*(1.8-.30*max(0,edge-4)))
                val keel = base-max(0,edge-7)-rnd(fold*.5)
                if (rim>keel) continue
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
            for (i in -heel..5) {
                val a = if (i<peak) (i+heel).toDouble()/(peak+heel) else (5-i).toDouble()/(5-peak)
                val foot = y-3+rnd(rock*i)
                val top = foot-rnd(a*height)
                for (j in top..foot) {
                    val crease = peak+(1-peak)*(j-top).toDouble()/max(1,foot-top)
                    span(when {
                        j==top -> 'i'
                        i<crease-1 -> 'w'
                        i<crease -> 'c'
                        else -> 's'
                    },i,j)
                }
            }
            if (fold>.15) {
                val n = rnd(6*fold)
                for (i in 0..n) {
                    val dx = 1-i
                    val bottom = y-2+rnd(dx*rock+i*(.44-.82*fin))
                    val depth = rnd((1-i.toDouble()/n)*3)
                    for (j in 0..depth) span(if (j==depth) 'i' else if (i<3) 'w' else 'c',dx,bottom+j)
                }
                val eye = y-3+rnd(6*rock)
                span('w',5,eye,3); span('i',6,eye); span('o',7,eye)
                span('r',4,eye+1,2)
            }
        }
        if (v<launch) dot('m',rnd(x)-7,water+1,15)
        // Send the last waves on their way when the stern leaves the water.
        for (j in 0..2) {
            val age = (u*1.26+j/3.0)%1
            val born = v-age*.75
            if (born>=launch) continue
            val drag = max(0.0,born).let { it*it/(2*launch) }
            val tail = inlet+d*(drift(u-age*.75-drag)+drag*42/4.38-7)
            val w = rnd(5*leapArc(age))
            dot('l',rnd(tail)-w/2,water-rnd(age*2),w)
            dot('m',rnd(tail)-w/2,water+rnd(age*3),w)
        }
        bankWash(rnd(cast)-6*d,water,v-launch,-d,5)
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
                "capy" -> if (abs(px-e.x)<42 && abs(py-142)<17 && e.pause==null && u<16.25) {
                    e.pause = u; e.stop += 2.3; answer()
                    return true
                }
                // Only a splash near this launch can change it. Previously even a
                // sky tap that returned false (and selected an hour) startled it.
                "carp", "frog" -> if (py >= 154 && py < 222 &&
                    abs(px-e.ax) <= 30 && abs(py-e.ay) <= 21) {
                    if (e.kind=="carp" && u<.4) e.startled = true
                    if (e.kind=="frog" && u<1.6) e.scared = true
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
    private fun flap() { beat = t; hold = max(hold,t+1.55); splash = t+.42 }
    private fun answer() { quackAt = t; hold = max(hold,t+1.6) }
    private fun dip() { beat = -10.0; quackAt = -10.0; bath = t; hold = max(hold,t+2.85); splash = t+1.98 }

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
            val u = clamp((t-b.departure)/(1.6+abs(b.exit-b.sx)/45))
            val side = if (b.exit<0) -1 else 1
            b.x = lerp(b.sx,b.exit,u*u*.32+.68*u)+side*4.5*sin(PI*u*4)
            b.y = b.sy-31*(1-(1-clamp(u*2.9)).pow(2))-14*u+4*sin(PI*u*6)*ease(u*4)
            if (u==1.0) bug = null
            return
        }
        val e = t-b.t0
        val u = e-b.duration
        if (u<0) {
            val q = 1-(1-clamp(e/b.duration)).pow(1.65)
            b.x = lerp(b.start,x+dir*21,q)+dir*7*sin(e*3)*(1-q)
            b.y = lerp(148.0,pose.y-24.0,q)+10*sin(e*3.2)*(1-q)
        } else {
            val q = ease(u/1.45)
            b.x = x+dir*(21-8*q+3*sin(u*5)*(1-q))
            b.y = pose.y-24+q*8+4*sin(u*6)*(1-q)
            b.perched = u>1.35
            if (u>(if (b.glow) 4.1 else 3.15)) {
                if (!b.glow) flap() else answer()
                flee()
            }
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
        fun bound(a: Double, b: Double): Double {
            val q = clamp((u-a)/(b-a))
            return 4*q*(1-q)
        }
        w.hop = 3.6*bound(.29,.72) + 2.3*bound(.81,1.15)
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
        if (shipTime in .0..2.1 && abs(flight.swim(0.0)-flight.dock) > .1) {
            val next = flight.swim(shipTime)
            speed = abs(next-flight.swim(shipTime-dt))/dt
            x = next
        }
        drift += speed*dt
        val q = t-quackAt
        val f = t-beat
        val b = t-bath
        val diving = arc(b,0.0,.67,1.46,2.08)
        val asking = arc(q,0.0,.34,1.02,1.48)
        val nearShip = arc(shipTime,.55,1.9,7.4,8.1)
        val facing = if (shipTime>7.7) max(asking,arc(shipTime,8.0,8.4,9.2,9.8)) else 0.0
        val toShore = if (excursion>0) arc(visiting,.025,.12,.18,.29) else 0.0
        val wanted = if (turn>1.25 && b>2.3 && f>1.3 && !near) max(facing,toShore) else 0.0
        look += (wanted-look).coerceIn(-.14,.14)
        tilt += (max(if (near || watching) 1.0 else 0.0,nearShip)-tilt).coerceIn(-.12,.12)
        pose.reach = flight.reach(shipTime)+.34*arc(t-nodAt,.0,.22,.27,.53)
        pose.lift = rnd(flight.lift(shipTime))
        if (shipTime>=Flight.LAND && shipTime-dt<Flight.LAND) splash = t
        val flapping = arc(f,.13,.42,.98,1.42)
        val flapHeight = flapping*(.77+.32*cos(15*(f-.42)))
        val bounce = arc(f,0.0,.13,.14,.29)+arc(b,1.94,2.12,2.16,2.35)+arc(shipTime,Flight.LAND,7.21,7.22,7.58)
        pose.x = rnd(x)
        pose.y = rnd(187+excursion+3*sin(phase+drift*.036)+sin(t*2.07+phase)*.65)
        pose.look = max(look,arc(turn,0.0,.43,.78,1.2))
        pose.rest = ease(sleep); pose.depth = diving
        pose.flap = rnd(3*flapHeight); pose.pressed = rnd(2*bounce-flapping)
        pose.blink = t>=nextBlink || bounce>.48 || sleep>.48 || diving>.18
        pose.call = (q>.45 && q<.78) || (f>.22 && f<.74) || (shipTime>2.54 && shipTime<2.8) || (shipTime>4.39 && shipTime<4.84)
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
