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
        shipAt = t; side = if (x<120) -1 else 1; hold = t+10.2
    }
    private val frogCue: (Double, Double) -> Unit = { px, py -> visit("frog",px,py,true) }
    private fun directFestival(d: Director) {
        val hadShow=d.active
        val waitingForThird = floor(view.hour)==21.0 && taps.isNotEmpty() && t-taps.first()<4
        val clear=walker==null && event==null && bug==null && t-shipAt>=10.2 && t>=hold && sleep<.1 && !waitingForThird
        if (floor(view.hour)!=21.0) saucerWaiting=false
        if (saucerWaiting && clear && !hadShow) launchSaucer()
        d.watch(t,view,night,clear && t-shipAt>=10.2 && !saucerWaiting,frogCue)
        if(hadShow && !d.active) {
            nextFly=max(nextFly,t+2.0)
            if(d.yieldToClassic(t)) encore=t+.32
        }
        if(d.active && t>hold && t-bath>2.5) {
            when(d.reaction()){1->answer();2->flap()}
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
        val folded = cut(-3,-4,".irri/.rvfri/.rvfri/.rvfri/.irri")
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
        val skiff = cut(-10,-10,"..........i/.........iwi/........iwwci/.......iwwwcsi/......iwwwwcssi/.....iwwwwwcsssi/iiiiiiwwwwwcsssiiiiii/.icccciwwwcsssswwwsi/..isssccicsswwwwwsi/...isssssssssssssi")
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
    }
    private val pose = Pose()
    private fun duck() = with(pose) {
        val base = y-lift+rnd(pressed+max(0.0,.8*sin(3*t)))
        ripples(x.toDouble(),y.toDouble(),dir,speed/6,t-splash)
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
                val nx = rnd(5*(1-look)-6*rest+4*depth-tilt)
                val ny = base-7+rnd(4*rest+14*depth-2*tilt+sin(t*2.7)*.55)
                val lean = depth>.34
                if (flap>1 && !front) put(wing[flap],4,base-1)
                put(if (lean) dive else if (front) breast else hull,0,base)
                if (!lean) for (j in ny until base-6) {
                    span('i',nx-4,j,9); span('c',nx-3,j,7); span('w',nx-2,j,5)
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
                    else put(if (call) quack else bill,nx,ny-rnd(tilt),f)
                }
                if (!lean && !front) put(wing[flap],0,base+rnd(depth*3))
                if (!lean && depth<.26 && rest<.5) {
                    if (!front && flap<2) put(ribbon[rnd(1+sin(t*3.7))],nx-3,base-8)
                    put(collar,nx,base-7+rnd(depth*10))
                }
                if (front) for (f in sides) {
                    span('s',7*f,base-4); span('c',7*f,base-5)
                }
            }
        }
        dot('m',x-9,y,19); dot('l',x+dir*9-2,y,5); dot('l',x-dir*8-2,y+1,4)
    }

    private fun saucer(u: Double) {
        val enter = ease(u/2.35)
        val leave = clamp((u-8.3)/1.9)
        val x = rnd(lerp(if (side>0) -21.0 else 261.0,pose.x+5.0*dir,enter)+side*leave*leave*270)
        val y = rnd(lerp(99.0,pose.y-61.0,enter)-28*leave+2*sin(u*3))
        val beam = arc(u,2.15,2.83,6.6,7.2)
        if (beam>0) {
            val h = rnd((pose.y-y-7)*beam)
            for (j in 0 until h) {
                val w = 4+floor(j*.21).toInt()
                bar(0x2960eaca,x-w,y+j+7,2*w+1)
                if (j%4!=3) { dot('t',x-w,y+j+7); dot('t',x+w,y+j+7) }
                if ((j+floor(u*22).toInt())%19==0) {
                    dot('g',x-w+1,y+j+7,3); dot('g',x+w-3,y+j+7,3)
                } else if (j%2==0) {
                    for (i in -w+2 until w-1) if ((i+j)%4==0) bar(0x5570ffe5,x+i,y+j+7)
                }
            }
            if (beam>.98) for (j in 0..5) {
                val w = rnd(17-2*j+sin(u*7+j)*2)
                dot(if (j%2!=0) 't' else 'g',x-w,pose.y+2*j,w-3)
                dot(if (j%2!=0) 'g' else 't',x+4,pose.y+2*j,w-2)
            }
        }
        stamp(ship,x,y); stamp(reader,x+rnd(sin(u*2)),y)
        for (j in -2..2) dot(if ((floor(u*6).toInt()+j)%5==0) 'v' else if (j%2!=0) 'f' else 'r',x+6*j-1,y+2,3)
        if (u>4.18) {
            val q = ease((u-4.18)/2.2)
            val bx = rnd(lerp(pose.x+dir*15.0,x.toDouble(),q))
            val by = rnd(lerp(pose.y-29.0,y.toDouble(),q))
            stamp(if (q<.012) folded else if (q<.07) opening else book,bx,by)
            if (q>.98) {
                line('v',bx,by-1,bx+rnd(4*sin(u*8)),by-6)
                dot('g',bx-6,by-1,2); dot('g',bx+5,by-1,2)
            }
        }
    }

    private class Walker(val dir: Int, val wet: Boolean) {
        var x = 120-131.0*dir; var owner = 120-151.0*dir
        var distance = 0.0; var pace = 0.0; var hop = 0.0
        var stopped = false; var greeted = false; var curious = false; var barked = false
        var since = -10.0; var v = 13.0
    }
    private fun walk(w: Walker) {
        val d = w.dir
        val x = rnd(w.x)
        val owner = rnd(w.owner)
        val step = sin(w.pace*PI/5)
        val stride = rnd(2*step)
        val y = if (abs(step)>.8) 149 else 150
        val wag = rnd(1.5*sin(t*(if (w.stopped) 17 else 10)))
        val bounce = rnd(w.hop)
        val cy = 150-bounce
        val run = if (w.stopped) 0 else rnd(sin(w.distance*1.2))
        val hand = owner+d*4
        val slack = if (abs(x-owner)<16) 4 else 1
        val n = abs(x-hand)
        for (i in 0 until n) {
            val f = i.toDouble()/n
            dot('s',hand+d*i,rnd(143+3*f+4*f*(1-f)*slack))
        }
        for (s in sides) {
            val lx = owner+(stride+1)*s
            val fy = if (s*step>0 && abs(step)<.65) 149 else 150
            line('i',owner+s,y-5,lx,fy-1)
            dot('i',lx+(if (d<0) -1 else 0),fy,2); dot('c',lx,fy-1)
        }
        if (w.wet) {
            line('c',owner+d*3,y-17,owner+d*3,y-7)
            stamp(canopy,owner+d*2,y,d)
        }
        stamp(if (w.wet) coat else shirt,owner,y,d)
        line(if (w.wet) 'o' else 'r',owner+d,y-8,hand,y-7)
        dot('h',hand,y-7)
        for (s in sides) {
            dot('i',x+3*s+run,cy,2); dot('k',x+3*s,cy-1); dot('i',x+2*s-run,cy-1)
        }
        line('y',x-4*d,cy-3,x-7*d,cy-5+wag)
        stamp(dog,x,cy,d); stamp(ears,x,cy-(if (bounce!=0) 1 else 0),d)
        dot('r',x+2*d,cy-3); dot('r',x+2*d,cy-2)
        if (bounce>1) { dot('w',x+9*d,cy-7,2); dot('w',x+8*d,cy-9) }
    }

    private class Bug(val start: Double, val t0: Double, val glow: Boolean, val duration: Double) {
        var x = start; var y = 148.0; var perched = false
        var departure = -1.0; var exit = 0.0; var sx = 0.0; var sy = 0.0
    }
    private fun visitor(b: Bug) {
        val x = rnd(b.x)
        val y = rnd(b.y)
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
    private fun splashAt(x: Double, y: Double, u: Double) {
        rings(x,y,u/1.35)
        if (u<0 || u>.56) return
        for (i in -3..3) {
            val h = sin(PI*u/.56)*(5+abs(i)*2)
            dot('v',x+i*(1+5*u),y-h); dot('l',x+i*(1+5*u),y-h+1)
        }
    }

    private class Event(val kind: String, val start: Double, val dir: Int, val ax: Double, val ay: Double,
                        val kids: Int, val bird: Boolean, var stop: Double) {
        var x = Double.NaN // Boat becomes touchable after its first painted frame.
        var pause: Double? = null
        var call: Double? = null
        var fold: Double? = null
        var origin: Double? = null
        var scared = false; var startled = false; var answered = false
        fun distance(u: Double, kid: Int = 0): Double {
            val phase = age(u)-kid*1.63
            val dist = phase*16-23-5*arc(phase,6.0,7.0,8.0,9.0)
            return if (dir>0) dist else 239-dist
        }
        fun age(u: Double) = u-(pause?.let { clamp((u-it)/2.2)*2.2 } ?: 0.0)
    }

    private fun bankScene(e: Event) {
        val u = t-e.start
        val d = e.dir
        val ax = e.ax
        val ay = e.ay
        fun step(a: Double, b: Double) = ease((u-a)/(b-a))
        when (e.kind) {
            "carp" -> {
                val late = if (e.startled) .18 else 0.0
                for (j in 0..1) {
                    val q = (u-.42-j*(1.42+late))/1.06
                    if (q<-.38 || q>2.4) continue
                    val side = if (j==1) -d else d
                    val x0 = if (j==1) ax+d*36 else ax
                    val xx = x0+side*36*clamp(q)
                    val water = ay+j*5
                    val h = sin(clamp(q)*PI)*(if (e.startled) 30 else 22)
                    if (q<0) rings(x0,water,1+q/.38)
                    if (q>=0 && q<=1) {
                        val pen = Surface(xx,water,side)
                        val slope = cos(q*PI)
                        for (r in carp) for (i in r.x until r.x+r.width) {
                            pen.span(if (j==1 && r.key=='o') 'y' else r.key,i,water+7-h+r.y-i*slope*.56)
                        }
                    }
                    splashAt(x0,water,q*1.06-.05); splashAt(x0+side*36,water,q*1.06-.96)
                }
                if (e.bird && u>1.2) {
                    val xx = lerp(if (d>0) -24.0 else 264.0,ax-18*d,step(1.2,4.55))+d*290*step(6.4,10.7)
                    val strike = arc(u,4.84,5.27,5.42,6.04)
                    val y = 104+52*step(2.2,4.55)-70*step(6.4,10.7)+5*sin(3*u)*(1-step(2.0,4.45))
                    val pen = Surface(xx,158.0,d)
                    pen.put(heron,0,y+strike*4)
                    for (i in 0..1) line('i',xx+i*3*d,y-2,xx+i*4*d-4*d,y+1)
                    if (u<4.52 || u>6.4) {
                        val scale = 1-step(3.7,4.52)+step(6.4,7.1)
                        for (i in 0..12) {
                            val f = rnd(scale*(sin(10*u)*i*.95-i*.5))
                            pen.span('s',-i,y-8+f,4); pen.span('w',-i,y-9+f,4); pen.span('c',-i,y-7+f,3)
                        }
                    }
                    if (u>4.55 && u<6.5) rings(xx,158.0,(u-4.55)/1.95)
                    if (u>5.2) Surface(xx+12*d,159.0,d).put(bloom,0,lerp(163.0,y-9+sin(u*4),step(5.2,5.78)))
                }
            }
            "capy" -> for (j in 0..e.kids) {
                val phase = e.age(u)-j*1.63
                val xx = e.distance(u,j)
                val walk = sin(phase*(if (j!=0) 12 else 8))
                val bounce = if (j!=0) arc(phase,7.0,7.45,7.55,7.9)*6 else 0.0
                val y = 150-rnd(bounce+abs(walk)*1.1)
                for (a in sides) {
                    val x0 = xx+a*(if (j!=0) 4 else 8)
                    for (l in sides) line(if (l==1) 'j' else 'i',x0,y-4.0,
                        x0+l*walk*(if (j!=0) 2 else 3),y+min(0.0,l*walk*a*2))
                }
                stamp(if (j!=0) cub else adult,rnd(xx),y,d)
                if (j==0) e.pause?.let {
                    val z = u-it
                    if (z>=0 && z<2.2) dot('i',rnd(xx+6*d),y-10,3)
                    val fly = ease(z/.87)
                    val leave = ease((z-2.2)/2.9)
                    val bx = lerp(if (d>0) -9.0 else 249.0,xx+6*d,fly)+d*265*leave
                    val by = lerp(95.0,y-16.0,fly)-52*leave+sin(z*8)*4*(1-fly+leave)
                    val h = rnd(1+abs(cos(18*z))*3)
                    dot('i',bx-2,by,5); dot('r',bx-2,by-1,4); dot('o',bx+1,by-h,2)
                    dot('o',bx-3,by-h,2); dot('y',bx,by-2)
                }
            }
            "frog" -> {
                val xx = ax+d*(17*step(.45,1.16)+16*step(4.1,4.78))
                val jump = sin(PI*clamp((u-.45)/.71))+sin(PI*clamp((u-4.1)/.68))
                val yy = ay+10-11*step(.08,.5)-21*jump+12*step(4.68,5.02)
                with(Surface(xx,ay,d)) {
                    if (jump>.1) { span('u',-10,yy+1,7); span('t',-13,yy+3,6) }
                    put(frog,0,yy)
                }
                var fly = xx+d*(23+4*sin(4*u))
                var fy = ay-17+3*sin(7*u)
                if (u<2.2) {
                    fly = lerp(if (d>0) -8.0 else 248.0,fly,step(0.0,2.2))
                    fy -= 22*(1-step(0.0,2.2))
                }
                val hunt = if (e.scared) 1.8 else 2.56
                if (u>=hunt && u<hunt+.31) {
                    val z = sin(PI*(u-hunt)/.31)
                    if (u>hunt+.155) { fly = lerp(xx+5*d,fly,z); fy = lerp(yy-4,fy,z) }
                    line('r',xx+5*d,yy-4,lerp(xx+5*d,fly,z),lerp(yy-4,fy,z))
                }
                if (u<hunt+.31) {
                    dot('i',fly-1,fy,4); dot('f',fly,fy,2); dot('w',fly+1,fy-1-rnd(abs(sin(u*17))),2)
                }
                splashAt(ax,ay,u-.45); splashAt(ax+d*17,ay,u-1.15); splashAt(ax+d*33,ay,u-4.73)
            }
            "owl" -> {
                val first = if (d>0) -19.0 else 259.0
                val perch = if (d>0) 61.0 else 179.0
                val land = step(1.25,4.45)
                val depart = step(7.5,12.5)
                val wake = e.call?.let { arc(u-it,0.0,.46,1.25,1.75) } ?: 0.0
                val xx = lerp(first,perch,land)+d*220*depart
                val yy = lerp(91.0,145.0,land)-49*depart+sin(5*u)*3*(1-land+depart)-4*wake
                val open = 1-step(3.87,4.45)+step(7.5,8.04)+wake
                for (n in 2 downTo 0) {
                    val v = u-n*.45
                    val spin = (u+n*2.1)*(1.75+n*.27)
                    val cx = lerp(first,perch+d*20,ease(v/4.3))+d*240*ease((v-6.68)/4.81)+13*sin(spin)
                    val cy = 120+19*cos(spin)+18*wake
                    dot('i',cx-1,cy-1,3); dot('i',cx-1,cy+1,3); dot('f',cx-1,cy,3); dot('w',cx,cy-1)
                    if (sin(spin*3)>.36) { dot('y',cx+3,cy); dot('y',cx-3,cy); dot('y',cx,cy+3); dot('y',cx,cy-3) }
                }
                if (u<1.25) return
                for (s in sides) for (i in 0..10) {
                    val l = xx+s*(5+rnd(open*i))
                    val y = yy-8+rnd(i*(sin(11*u)*.88-.22)*open)+rnd((1-open)*i*.78)
                    val w = rnd(6-i*.44)
                    line('i',l,y-1,l,y+w)
                    if (i<10) {
                        line('j',l,y,l,y+w-1); dot('h',l,y)
                        if (i%3==0) dot('s',l,y+w-2)
                    }
                }
                stamp(owlet,rnd(xx),rnd(yy),d)
                if (sin(u*3)>.95 && wake==0.0) { dot('i',xx-5,yy-8,4); dot('i',xx+1,yy-8,4) }
                if (wake>.41) { dot('o',xx-1,yy-5,3); dot('i',xx,yy-5) }
                if (u>4.45 && u<7.55) { dot('o',xx-4,yy,3); dot('o',xx+1,yy,3) }
            }
            "boat" -> {
                val lane = if (d>0) -18.0 else 258.0
                val xx = e.origin ?: (lerp(lane,ax,step(0.0,5.2))+d*270*step(7.1,14.0))
                val yy = ay+sin(t*3)
                val v = e.fold?.let { u-it } ?: -1.0
                if (v<0) {
                    Surface(xx,ay+2,d).put(skiff,0,yy)
                    ripples(xx,ay+2,d,.7,9.0)
                    e.x = xx
                } else {
                    val bx = xx+d*280*ease((v-.5)/4.5)
                    val by = yy-69*ease(v/3.8)
                    val s = ease(v/.66)
                    for (r in skiff) for (i in r.x until r.x+r.width) {
                        val reach = abs(i)
                        val lift = sin(10*v)*s*reach*.76
                        dot(r.key,bx+d*(i+rnd(s*(r.y+5)*.66)),by+r.y*(1-.57*s)-lift-rnd(s*reach*.55))
                    }
                    if (v<1.6) rings(xx,ay,v/1.6)
                }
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
    private var splash = -10.0
    private var shipAt = -20.0
    private var side = 1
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
        if (tick<0 || view.still || t-shipAt<10.2 || event!=null || walker!=null || occupied) return false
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
        event = Event(kind,t,d,ax,py.coerceIn(163.0,201.0),kids,bird,t+duration)
        lastKind = kind
        flee()
        return true
    }

    fun explore(px: Double, py: Double): Boolean {
        if (tick<0 || view.still || t-shipAt<10.2) return false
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
            val u = t-e.start
            when (e.kind) {
                "owl" -> if (abs(px-(if (e.dir>0) 61 else 179))<24 && abs(py-137)<19 && u>=4.38 && u<7.43) {
                    if (e.call==null) { e.call = u; answer() }
                    return true
                }
                "boat" -> if (abs(px-e.x)<23 && abs(py-e.ay)<20 && e.fold==null && u<10) {
                    e.origin = e.x; e.fold = u; e.stop = t+5.3; flap()
                    return true
                }
                "capy" -> if (abs(px-e.x)<42 && abs(py-142)<17 && e.pause==null && u<16.25) {
                    e.pause = u; e.stop += 2.3; answer()
                    return true
                }
                "carp" -> if (u<.4) e.startled = true
                "frog" -> if (u<1.6) e.scared = true
            }
            return py>=154 || px<45 || px>195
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
                if (t-shipAt>10.2 && t>hold) {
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
        if (program?.active==true && !view.still && py>=201.0 && py<222.0) return false
        if (tick<0 || px<0 || px>239 || py<70 || py>213 || pose.x !in -7..246) return false
        val dx = (px-pose.x)/17
        val dy = (py-pose.y+pose.lift+7)/13
        if (!(dx*dx+dy*dy<=1)) return false
        if (view.still || t-shipAt<10.2) return true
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
        if (wet>.16 || night!=b.glow || t-turning<.9 || t-shipAt<10.2) flee()
        if (b.departure>=0) {
            val u = clamp((t-b.departure)/(1.6+abs(b.exit-b.sx)/45))
            b.x = lerp(b.sx,b.exit,u*u*.45+.55*u)+7*sin(PI*u*4)
            b.y = b.sy-35*ease(u*3)-14*u+5*sin(PI*u*6)
            if (u==1.0) bug = null
            return
        }
        val e = t-b.t0
        val u = e-b.duration
        if (u<0) {
            val q = 1-(1-clamp(e/b.duration)).pow(1.65)
            b.x = lerp(b.start,x+dir*21,q)+7*sin(e*3)*(1-q)
            b.y = lerp(148.0,pose.y-24.0,q)+10*sin(e*3.2)*(1-q)
        } else {
            val q = ease(u/1.45)
            b.x = x+dir*(21-9*q)+3*sin(u*5)*(1-q)
            b.y = pose.y-24+q*9+4*sin(u*6)*(1-q)
            b.perched = u>1.35
            if (u>(if (b.glow) 4.1 else 3.15)) {
                if (!b.glow) flap() else answer()
                flee()
            }
        }
    }

    private fun advanceWalker() {
        val w = walker ?: run {
            if (occupied || program!=null && bug!=null || event!=null || t-shipAt<10.2 || (t<nextWalk && (wet<.17 || t<rainWait))) return
            Walker(if (x>120) -1 else 1,wet>.12).also { walker = it }
        }
        val d = w.dir
        if (!w.greeted && (abs(w.x-x)<19 || w.curious) && abs(x-120)<96) {
            w.greeted = true; w.since = t; w.stopped = true
        }
        val u = t-w.since
        if (w.stopped && u>2.85) w.stopped = false
        if (w.stopped && u>.76 && !w.barked) {
            w.barked = true
            if (t-shipAt>10.2 && t-bath>2.4 && t-quackAt>1.7) {
                wake = t; flee()
                if (wet>.25) flap() else answer()
            }
        }
        w.hop = 3*arc(u,.27,.45,.46,.66)+2*arc(u,.75,.9,.91,1.09)
        val target = if (w.stopped) 0 else if (u<4) 22 else if (w.wet) 16 else 12
        w.v += (target-w.v)*.22
        w.distance += dt*w.v; w.x += d*dt*w.v
        val step = min(max(0.0,(w.x-w.owner)*d-(if (w.stopped) 10 else 15)),dt*(if (w.wet) 17 else 14))
        w.pace += step; w.owner += d*step
        if ((w.owner-120)*d>134) {
            walker = null
            nextWalk = t+(if (night) 65 else 40)+random()*43
            rainWait = t+30+random()*23
        }
    }

    // The insect aims at the previous pose. Advance it before moving the duck.
    private fun update() {
        t = ++tick * dt
        wet += (view.rain-wet)*.07
        if (t>nextBlink+.15) nextBlink = t+2+random()*5
        val shipTime = t-shipAt
        program?.let { directFestival(it) }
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
        val watching = guest!=null && guest.active && abs(guest.targetX-x)<42 &&
            abs(guest.targetY-186)<88 && guest.progress in 0.26..0.76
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
        if (shipTime<2.1) x += (x.coerceIn(28.0,212.0)-x)*.075
        drift += speed*dt
        val q = t-quackAt
        val f = t-beat
        val b = t-bath
        val diving = arc(b,0.0,.67,1.46,2.08)
        val asking = arc(q,0.0,.34,1.02,1.48)
        val nearShip = arc(shipTime,.55,1.9,7.4,8.1)
        val facing = if (shipTime>7.7) max(asking,arc(shipTime,8.0,8.4,9.2,9.8)) else 0.0
        val wanted = if (turn>1.25 && b>2.3 && f>1.3 && !near) facing else 0.0
        look += (wanted-look).coerceIn(-.14,.14)
        tilt += (max(if (near || watching) 1.0 else 0.0,nearShip)-tilt).coerceIn(-.12,.12)
        val flight = arc(shipTime,2.92,4.0,6.45,7.08)
        pose.lift = rnd(flight*(15+1.2*cos(shipTime*5)))
        if (shipTime>=7.08 && shipTime-dt<7.08) splash = t
        val flapping = arc(f,.13,.42,.98,1.42)
        val flapHeight = flapping*(.77+.32*cos(15*(f-.42)))
        val bounce = arc(f,0.0,.13,.14,.29)+arc(b,1.94,2.12,2.16,2.35)+arc(shipTime,7.04,7.17,7.2,7.43)
        pose.x = rnd(x)
        pose.y = rnd(187+3*sin(phase+drift*.036)+sin(t*2.07+phase)*.65)
        pose.look = max(look,arc(turn,0.0,.43,.78,1.2))
        pose.rest = ease(sleep); pose.depth = diving
        pose.flap = rnd(3*flapHeight); pose.pressed = rnd(2*bounce-flapping)
        pose.blink = t>=nextBlink || bounce>.48 || sleep>.48 || diving>.18
        pose.call = (q>.45 && q<.78) || (f>.22 && f<.74) || (shipTime>3.91 && shipTime<4.67)
    }

    override fun draw(pixels: IntArray, v: Scene, p: Palette, night: Boolean) {
        if (tick<0 || view.date!=v.date || floor(view.hour)!=floor(v.hour)) taps.clear()
        view = v
        this.night = night
        if (tick<0) update()
        if (!v.still) elapsed += (v.time-last).coerceIn(0.0,120.0)
        last = v.time
        val goal = floor(elapsed/dt+1e-7).toLong()
        while (tick<goal) update()
        paints(p,night)
        frame = pixels
        shift.fill(Int.MIN_VALUE)
        walker?.let { walk(it) }
        event?.let { bankScene(it) }
        if (t-shipAt<10.2) saucer(t-shipAt)
        // Draw the near shallows over the duck, the far shore behind it.
        val guest=program
        val foreground=guest!=null && guest.active && guest.targetY>196.0
        if (foreground) duck()
        guest?.draw(pixels,v,p,night,t,pose.x.toDouble(),pose.y.toDouble())
        if (!foreground) duck()
        bug?.let { visitor(it) }
    }
}