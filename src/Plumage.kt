package com.tchellosimis.entretempo

import kotlin.math.*

/** All flight paths are scored at the tip of the beak. A handoff, sip or catch
 * therefore stays registered while the shoulders, primaries and feet move. */
object Plumage : Book {
    // Primaries from full extension to the bottom of the power stroke.
    private val feathers = listOf(
        "ii/iLi/iLLi/iMLLi/iMMLLi/iDMLLLi/.iDMLLLi/.iMMLMMLi/..iDMMLMMi/..iDDMMMMi/...iDDMMDi/....iDDDi/.....iii",
        "ii/iLii/iLLLii/.iMLLLii/.iMMLLLLi/..iDMMLLLi/..iMDMMLMMi/...iDDMMDMi/....iiDDDi/......iii",
        "iii/iLLiiii/.iMLLLLiiii/..iDMMLLLLLi/...iDMDMMLLi/....iiDDMMi/......iiii",
        ".......iiii/..iiiiiLLLLi/iiMMMMMLLLMi/iDDMDMMDMMi/.iiiiiiiii",
        "........iii/......iiLLLi/....iiMLLLMi/..iiDMLLMMi/.iDMDMMDMi/iDDDDMiii/iiiiii",
        "......iii/.....iLLLi/....iMLLLi/...iMMLMMi/..iDMLMMi/.iMDMMDi/.iDDMDi/iDMiii/iDi/ii",
        "....iii/...iLLLi/..iMLLLi/.iMMLMMi/.iDMLMMi/iMMLMDi/iDMMMDi/iDMDMi/iDDDi/.iDi/.ii"
    )
    private class Suit(val reach: Int, val head: String, val back: String, val tail: String,
                       val fold: String, dye: String, val hz: Double, val eye: Int, val lid: Char) {
        val offset = head.split('/').maxOf { it.length }.let { (it-1)/2 }
        val wing = feathers.map { it.replace('L',dye[0]).replace('M',dye[1]).replace('D',dye[2]) }
    }
    private val vi = Suit(11,
        "..iiiiiii/.innnyynni/iwwwwwwwwi/innnnnwiiii/innnniiinsi/.iwwwwwwiii/..icwwwi/...iyyi",
        "....iiiii/..iijjjyffi/.ijhjjyyyyyi/ijjjjyyyyyyyi/ikjjjyyyyyyoi/.ikkkooyyyoi/..iikkooooi/....iiiiii",
        "iiiiiiii/ikhhjjji/.ikkkkki/..iiiii", ".....iiii/...iihhjji/..ijjjjhjji/.ikkkhhjji/ikkkjjkii/iiiiiii", "hjk", 3.1,5,'n')
    private val joao = Suit(11,
        "..iiiii/.ijhhhhi/ijjjhhhhi/ijhhfwfji/ijjhiiihiii/.ijhhfwi.ii/..ihffwi/...ihfi",
        "...iiiiii/..ijhhhfwi/.ijjjhhffwi/ijjjjjhfffwi/ikjjjjhhffwi/.ikjjjjhhhi/..iikkjjji/....iiiii",
        "iiiiiiiii/ijhhjjjji/ijjjjkki/.ikkkii/..iii", "....iiii/...ihhhhi/..ijjjhhji/.ijkjjjji/ikkhjjki/iiiiiii", "hjk", 3.6,5,'h')
    private val flor = Suit(13,
        "..iiii/.iggtgi/ittgwii/immniiiiiiiii/.itpppi/..invpi/...ini",
        "...iiii/..ittgpi/.ittggvpi/imttgtpi/.imtmmi/..iiii",
        "iii......ii/.inii..iiti/..iinniibi/..iibbnii/.iniiiii/ii", "....iii/..iittti/.ibbbbi/innnii/iii", "ltn", 4.3,8,'t')
    private val quero = Suit(11,
        "i/.ii/..iiiii/..icccsi/.iscwwcii/.iscrirwi/.iscrrwiiri/..inwwi..ii/...ini/...ini",
        "....iiiiii/..iisccsini/.isscsnninni/issmttninnni/ismtmnnnwwwi/.innnnwwwwi/..iissccci/....iiiii",
        "iiiiiii/inwwnni/.innii/..ii", "....iiii/..iisccsi/.istttmmi/immtmmni/inwwwni/innnii/iiii", "wtm", 2.5,5,'r')
    private val peri = Suit(10,
        "..iiiii/.iggyygi/igggyyygi/itggwiigi/itgiiigyoi/.itgggiyhi/..ittgi.i/...igi",
        "...iiiiii/..itgggyyi/.itggggyygi/imttggggggi/immttggggti/.immttgtti/..iimmtti/....iiii",
        "........iii/.....iiiggi/..iiittgti/iittmmiii/iiiii", ".....iii/...iigggi/..ittgygti/.immtygti/ibbtmmii/innnii/iiii", "gtm", 3.9,5,'g')
    private val martim = Suit(14,
        "i..ii/itiibiii/.ibbttbbi/iinbbblni/.inwnwiiiiiiii/..iwnniiissssi/...iwwwiiii/...iroi",
        "...iiiiii/..ibbtbwwi/.ibbbnorroi/innbnroooowi/innnnwwwwwi/.iinnwwcci/...iisssi/.....iii",
        "iiiiii/ibbtti/innni/.iii", "....iiii/..iibbtti/.inblbbni/inbnblni/innlnni/iniiii/ii", "lbn", 3.8,7,'b')
    private val tuco = Suit(18,
        "...iiiiii/...innnnnii..iiiiii/..innnwwiyiiiyyyyyii/.innnblniyffffyyyooi/.innnbiniyyyyyoooani/.inwwwwiyoooooraanni/..iwwwwiiiiiiiiiiii/...iwwwi/....iwwi",
        "....iiiiiii/..iinnnnnwwi/.innnnnnwwwi/innnnnnnwwwii/innnnnnrrrni/.iannnnnnni/..iirrnnii/....iiii",
        "iiiiiiiiii/innnnsnnni/inwwnnnni/innnnnii/iiiiii", "......iiii/....iissnni/..iinnnnnni/.innnnnnni/innnsnnii/iinniii/iiii", "csn", 2.0,13,'b')
    private val sabia = Suit(11,
        "...iiii/..ijhhji/.ijjjjjji/ikjjywyji/ikjjyiiyiyi/.ikhfhwii/...ikfwi/....ihi",
        "...iiiiii/..ijjjkhfi/.ijjjjoohhi/ikjjjroohooi/ikkjrrooooi/.ikjrroooi/..iiaarri/....iiii",
        "iiiiiiiii/ikhjjjjji/ikkjjkki/iiiiiii", "....iiii/..iijhjji/.ijjjjjji/ikjkhjji/ikkkjji/iiiiii", "hjk", 3.3,5,'j')

    private val bases = intArrayOf(2,2,2,3,6,9,11)
    private val spans = intArrayOf(3,4,5,5,5,4,3)
    private fun Stage.bird(s: Suit, x: Double, y: Double, d: Int = 1, lead: Boolean = true,
                           feet: Boolean = false, stride: Double = 0.0, clip: Int = 233,
                           glide: Boolean = false, call: Boolean = false, tilt: Double = 0.0,
                           perched: Boolean = false) {
        val long = s === quero
        val bend = if (feet) ((y - (if (long) 134 else 139))/8).coerceIn(0.0,1.0) else tilt
        val wave = sin(sec*s.hz*2*PI + if (lead) .0 else 1.9)
        val k = if (glide) 2 else (3+6*asin(wave)/PI).roundToInt()
        val cx = (x - d*(s.reach + 2*bend)).roundToInt()
        val cy = (y - (if (long) 9 else 6)*bend + if (feet) 0.0 else -.65*wave).roundToInt()
        if (lead) focus(cx+2*d,cy+2)
        if (feet) {
            val floor = 149
            shadow(cx,floor,if (long) 17 else 13)
            for (side in -1..1 step 2) {
                val hip=cx+side*2
                val toe=hip+d*side*stride*(if (long) 4 else 2)
                val foot=floor-max(0.0,side*2*stride)
                val knee=hip-2*d+side*stride
                line(hip,cy+5,knee,(cy+floor+5)/2,'i'); line(knee,(cy+floor+5)/2,toe,foot,'i')
                if (long) line(knee+1,(cy+floor+5)/2,toe+1,foot-1,'r')
                line(toe,foot,toe+2*d,foot,'i')
            }
        } else {
            if (long) {
                // The lapwing draws its long legs aft; the toes open first on landing.
                val tuck=((134.0-cy)/11).coerceIn(.0,1.0)
                for (side in -1..1 step 2) {
                    val hip=cx+side*2
                    val knee=hip-d*(2+tuck*3)
                    val toe=hip-d*(9*tuck)
                    val h=min(149.0,cy+15-8*tuck)
                    line(hip,cy+4,knee,h-3,'i'); line(knee,h-3,toe,h,'a')
                    line(toe,h,toe+d*2,h,'i')
                }
                if(tuck<.8) shadow(cx,149,(16*(1-tuck)).toInt())
            }
            if (!glide && k<=2) sprite(cx+d*(4-spans[k]),cy+bases[k]-2,s.wing[k],d,clip)
        }
        val flick = if (feet) sin(sec*5)-bend else .7*wave
        sprite(cx-d*(if(s===peri) 9 else 7),cy+4+flick,s.tail,d,clip)
        sprite(cx,cy+7,s.back,d,clip)
        if (bend>.25 && cy+5<=clip) {
            // The extended neck joins the breast even at the very bottom of a peck.
            val neck=if (long) 'n' else if(s===peri) 'g' else 'w'
            val ex=cx+5*d; val ey=cy+4
            val tx=ex+3*d*bend; val ty=ey+(if(long) 5 else 2)*bend
            if(ty<=clip) {
                line(ex,ey+1,tx,ty+1,'i'); line(ex,ey,tx,ty,neck)
                line(ex,ey-1,tx,ty-1,neck)
            }
        }
        val hy = (y+3-bend).roundToInt()
        sprite(x-s.offset*d,hy,s.head,d,clip)
        val ex=x-s.eye*d; val ey=hy-3
        if (ey<=clip) {
            if ((sec+(if (lead) .0 else .9))%2.83<.10) {
                line(ex,ey-1,ex-d,ey-1,s.lid); line(ex,ey,ex-d,ey,'i')
            } else {
                dot(ex,ey-1,'w'); dot(ex,ey,'i'); dot(ex-d,ey,'i')
            }
        }
        if (call) {
            if(s===tuco) {
                line(x-11*d,y+2,x-3*d,y+4,'i'); line(x-10*d,y+1,x-3*d,y+3,'o')
                line(x-10*d,y+1,x-7*d,y+1,'r')
            } else {
                line(x-3*d,y+1,x-d,y+3,'i'); dot(x-2*d,y+1,'r')
            }
        }
        if (feet || perched) sprite(cx-3*d,cy+5,s.fold,d,clip)
        else sprite(cx-d*spans[k],cy+bases[k],s.wing[k],d,clip)
    }

    private val Stage.fork get() = if (invited && t>.45) variant else variant%2
    private fun Stage.beat(a:Double,b:Double,c:Double,d:Double)=phase(a,b)-phase(c,d)
    private fun Stage.hops(a:Double,b:Double,n:Int)=abs(sin(PI*n*linear(a,b)))
    private fun Stage.bob()=sin(sec*3.4)*1.5
    private fun phaseAt(t:Double,a:Double,b:Double):Double {
        val u=((t-a)/(b-a)).coerceIn(.0,1.0)
        return u*u*(3-2*u)
    }
    private fun mix(x:Double,y:Double,q:Double)=x+(y-x)*q
    private fun Stage.partner(s:Suit, x:Double, y:Double, at:Double=.60, leave:Double=.70) {
        val u=phase(.455,at); val v=phase(leave,1.0)
        bird(s,mix(267.0,x,u)-(x+41)*v,mix(100.0,y,u)+(105-y)*v-12*arc(leave,1.0),-1,false)
    }
    private fun Stage.walk(s:Suit,x:Double, speed:Double=1.0, peck:Double=0.0, d:Int=1, lead:Boolean=true) {
        val step=sin(x*.39)*speed
        bird(s,x,(if(s===quero)134.0 else 139.0)+peck*(if(s===quero)12 else 8)-abs(step),d,lead,true,step)
    }
    private val chick = "..i.ii/..ihhhi/.ifffhi/.ihfiiyi/ihjhffii/ijjjhfi/.ikkki"
    private fun Stage.young(x:Double,y:Double,d:Int=1,run:Boolean=false,fly:Boolean=false) {
        val step=sin(x*.7)
        if (run) shadow(x,149,8)
        val h=y-abs(if(run) step else 0.0)
        if (!fly) {
            line(x-1,h-3,x-1+step,h,'i'); line(x+1,h-3,x+1-step,h,'i')
        }
        sprite(x,h-1,chick,d)
        if (fly) sprite(x-3*d,h-3,if(sin(sec*23)>0) "ii/ihiii/ijhhhi/.ikkki" else "..ii/.ihhi/ihjji/iii",d)
    }
    private val nut=".iii/ihfyi/ijyoi/.iki/.i"
    private val fruit="....imii/..iimgmi/.irriii/irfrrri/irrraai/.iaaai/..iii"
    private val mud="..iii/.ihhji/ijhjjji/ikkjki/.iiii"
    private val leaf="........iii/.....iiiggi/...iiggygmi/.iiggfgmmi/iggfgmmii/immmiii/iii"
    private val plume=".........iii/......iiivwi/....iivwwli/..iilwwwli/.ivwwwlii/iwwliii/iii"
    private val drop="..i/.ili/ilwli/itlli/.ibi/..i"
    private val fish="....ii/i..iyoii/iyiyyyfyi/iooooowii/i..irrii/....ii"
    private val bloom="..iii...iii/.irfri.irfri/irrrraiarrrri/.iaaryyyraai/..irryfyrrri/.ifrryyarffi/.irrai.iarrri/..iii...iiii"
    private val pad="....iiiii/..iiggmmgii/iiggmgittggii/immttggggmmmi/.iiimmmmiiii/....iiii"
    private fun Stage.bug(x:Double,y:Double,d:Int=1,bee:Boolean=false) {
        val up=sin(sec*26)>0
        sprite(x-d,y,if (up) "iii.ii/ilwiwi/.icii/..ii" else "iiiii/ilwwci/.iiii",d,161)
        sprite(x,y+2,if(bee) ".iiiii/iyiyiyi/.iiiii" else "..iii/itggmi/.immi",d,161)
        if(y<=161) line(x+2*d,y,x+3*d,y-2,'i')
    }
    private fun Stage.floatAway(x: Double, at: Double, thing: String, height: Double=160.0) {
        val xx=move(x,261.0,at,1.0)
        sprite(xx,height+bob(),thing); reflect(xx,height+1,10)
    }
    private fun Stage.sink(x:Double,start:Double,at:Double,thing:String,water:Double=161.0) {
        sprite(x,move(start,water+13,at,at+.16),thing,1,water.toInt())
        splash(x,water,(t-at-.09)/.16)
    }

    private fun Stage.besouro() {
        val escape = fork%2==1
        val x=move(-22.0,126.0,.0,.46)+158*phase(.56,1.0)
        val y=move(108.0,124.0,.0,.46)-14*arc(.06,.46)-22*phase(.59,.96)+
            when(fork){1->21*arc(.46,.76); 3->-20*arc(.46,.80); else->0.0}
        bird(vi,x,y,call=!escape && t in .42.. .52)
        if (t<.46) bug(move(260.0,126.0,.0,.46),move(94.0,124.0,.0,.46)+9*arc(.12,.35),-1)
        else when(fork) {
            0 -> if(t<.54) bug(x-6*phase(.48,.54),y,-1)
            1 -> {
                val q=phase(.46,.64)
                if(q<1) bug(126+34*q,124+41*q)
                splash(160,162,(t-.61)/.18)
            }
            2 -> {
                // The receiver brakes nose to nose, then ducks under the passing bird.
                val u=phase(.46,.61); val v=phase(.63,.99)
                val meet=126+158*phaseAt(.61,.56,1.0)
                val xx=mix(269.0,meet,u)-(meet+40)*v
                val yy=124+20*(1-u)+22*phase(.61,.71)-34*phase(.74,.99)
                bird(vi,xx,yy,-1,false)
                bug(if(t<.61)x else xx,if(t<.61)y else yy,-1)
            }
            3 -> bug(move(126.0,-18.0,.46,.92),124-36*arc(.46,.81))
        }
    }

    private val kite="......i/.....iyi/....iyyyi/...iyyyyri/..iyyyyrroi/.iyyyyrrrooi/iyyyyrrrroooi/.illlbbbbbbi/..ilbbbbnni/...ilbbnni/....ibnni/.....ini/......i"
    private fun Stage.pipa() {
        val x=move(-14.0,122.0,.0,.46)+move(.0,159.0,if(fork==2).63 else .46,1.0)
        val y=move(130.0,118.0,.0,.46)-17*arc(.0,.46)-when(fork){
            3 -> 17*arc(.47,.93); 2 -> 24*phase(.62,.84); else -> 10*arc(.46,.92) }
        val hand=phase(.64,.97)
        val px=move(266.0,123.0,.46,.62)-164*hand
        val py=move(98.0,118.0,.46,.62)+22*arc(.64,.97)
        val broken=fork==1 && t>=.50
        val relay=fork==2 && t>=.63
        val chase=1-phase(.04,.34)
        val end=if (relay) px else if (broken) 125.0+14*phase(.5,.76) else x+34*arc(.0,.34)
        val ey=if(relay) py else if(broken) 115.0+58*phase(.5,.76) else y-13*chase
        val loop=phase(.46,.64)
        val kx=end-31+when(fork){2->62*loop; 3->52*phase(.46,.75); else->.0}
        val ky=ey-14+3*sin(sec*3)-if(fork==3) 5*arc(.46,.70) else 0.0
        val clip=161
        var ax=kx; var ay=ky
        for (i in 1..10) {
            val q=i/10.0
            val bx=mix(kx,end,q)+4*sin(PI*q)*sin(sec*3)
            val by=mix(ky,ey,q)+sin(PI*q)*(5+3*sin(q*7+sec*3))
            if(by<=clip && ay<=clip && !(broken && t>.77)) {
                line(ax,ay,bx,by,'f')
                if(i==3||i==7) sprite(bx,by+1,"r...r/irfri/r...r")
            }
            ax=bx; ay=by
        }
        sprite(kx,ky+if(broken)40*phase(.72,.84) else 0.0,kite,1,clip)
        if(broken) splash(kx,161,(t-.73)/.17)
        if(fork==2) bird(vi,px,py,-1,false)
        bird(vi,x,y,glide=fork==3 && t>.60)
    }

    private val sun="..ooo/.oyyyo/oywfyyo/oyffyyo/oyyyyyo/.oyyyo/..ooo"
    private fun Stage.light(x:Double,y:Double,r:Double) {
        if (r>0 && y<158) for(i in 0..7) {
            val a=i*PI/4+sec*.8
            line(x+3*cos(a),y+3*sin(a),x+(3+r)*cos(a),y+(3+r)*sin(a),'y')
        }
        sprite(x,y+3,sun,1,160)
    }
    private fun Stage.sol() {
        val x=move(-22.0,85.0,.0,.29)+44*phase(.29,.49)+155*phase(.61,1.0)
        val y=move(97.0,155.0,.05,.29)-39*phase(.29,.49)-11*arc(.63,.99)
        bird(vi,x,y,tilt=.9*arc(.17,.41))
        ripple(85,160,(t-.13)/.16); splash(85,160,(t-.28)/.17)
        val r=5*phase(.33,.48)
        if (t<.49) light(max(85.0,x),if(t<.29)move(170.0,155.0,.14,.29) else y,r)
        else when(fork){
            0 -> light(move(129.0,265.0,.49,.96),116-32*phase(.49,.77),r)
            1 -> {
                val h=phase(.49,.67); val u=linear(.67,.92)
                if (h<1) light(129+26*h,116+52*h,r*(1-h))
                splash(155,160,(t-.61)/.16)
                sprite(155+58*u,169-35*sin(u*PI),fish,1,160)
                splash(213,160,(t-.89)/.10)
            }
            2 -> {
                partner(vi,136.0,116.0,.61,.66)
                light(x,y,r)
                if(t>=.61) light(129+7*phase(.61,.65)-177*phase(.66,1.0),116-11*phase(.66,1.0)-12*arc(.66,1.0),r)
            }
            3 -> {
                val u=phase(.49,.91); val a=129+145*u; val b=116-20*arc(.49,.91)
                val rise=(3+3*sin(sec*22)).roundToInt()
                for(d in -1..1 step 2) sprite(a+6*d,b+3-rise,if(rise<3) "..iiii/iiwwwi/.icci/.ii" else "...ii/..iwi/.iwwi/iwwci/icci/iii",d)
                light(a,b,r*(1-phase(.49,.59)))
            }
        }
    }

    private val oven = "......iiiiii/....iihhffhhii/...ihhhhhhhhjjii/..ihhjhhjjhhhhji/.ihhjkkkjjjhjhjji/.ihjkiiikjhhjjjji/ihhjkiiikjjhhhjji/ijhjkiiikjjjjhjji/ijjjkiiikjhjjjjki/ikjjjkkkjjjjjkkki/.ikkjjjjjjkkkkii/..iiiiiiiiiiii"
    private val log = "...ii...................ii/...iji.................iji/.iiiihiiiiiiiiiiiiiiiiihiii/ijjhjjhhhjjjjhjjhhjjhhhjjhji/ikhhjjkkkjjhhjjkkjjjjjjkjjki/.ikkkjjjjkkkjjjkkjjjjkkkki/..iiiiiiiiiiiiiiiiiiiiiii"
    private fun Stage.sprout(x: Double,y:Double,q:Double) {
        if(q<=0) return
        val top=y-11*q
        line(x,y,x,top,'m'); line(x+1,y,x+1,top,'g')
        if(q>.2) for(d in -1..1 step 2) {
            val h=top+if(d<0)3 else 1
            line(x,h,x+6*q*d,h-4*q,'m'); line(x,h-1,x+6*q*d,h-4*q-1,'g')
            line(x,h-1,x+4*q*d,h-5*q,'g')
        }
    }
    private fun Stage.casa() {
        val a=move(275.0,150.0,.0,.48)-181*phase(.67,1.0); val b=157+bob()*.6
        reflect(a,b+2,27); sprite(a,b+3,log); sprite(a,b-2,oven)
        line(a-2,b-13,a,b-10,'k'); line(a,b-10,a-2,b-8,'k')
        val door=fork==1 || fork==3
        val dx=if(door) -7.0 else -1.0; val dy=if(door) -4.0 else -13.0
        val x=mix(-24.0,a+dx,phase(.0,.50))+move(.0,142.0,.61,1.0)
        val y=mix(98.0,b+dy,phase(.12,.50))-13*arc(.51,.71)-47*phase(.60,.96)
        bird(joao,if(t<.61)x else 150+dx+142*phase(.61,1.0),y,tilt=arc(.37,.63))
        if(t<.50) sprite(x,y+2,mud)
        else if(fork==3) {
            val q=phase(.50,.62)
            sprite(143-20*q,155-10*arc(.50,.62)+16*q,mud,1,161)
            splash(123,161,(t-.56)/.16)
            val u=linear(.54,.78)
            sprite(101+45*u,169-28*sin(PI*u),fish,1,161)
            splash(146,161,(t-.75)/.15)
        } else {
            sprite(a+dx,b+dy+2,mud)
            if(fork==2) sprout(a+dx,b+dy-2,phase(.52,.68))
        }
    }
    private fun Stage.straw(x:Double,y:Double,u:Double,v:Double,bow:Double) {
        var a=x; var b=y
        for(i in 1..12) {
            val p=i/12.0; val xx=mix(x,u,p); val yy=mix(y,v,p)+sin(p*PI)*bow
            line(a,b+1,xx,yy+1,'k'); line(a,b,xx,yy,'f')
            if(i==4||i==8) line(xx,yy,xx+3,yy-3,'h')
            a=xx; b=yy
        }
    }
    private fun Stage.palha() {
        val tug=sin(sec*5)*6*beat(.25,.30,.43,.49)
        val a=move(-45.0,103.0,.0,.26)+tug; val b=move(265.0,137.0,.0,.26)+tug
        val h=move(99.0,120.0,.0,.26)+3*arc(.29,.44)
        val go=phase(.50,1.0)
        val pair=fork==2
        val x=a+181*go; val y=h-26*arc(.49,.99)
        val xx=b+(if(pair) 192 else -180)*go
        val yy=h+(if(pair) -19 else 18)*arc(.50,1.0)
        bird(joao,x,y)
        bird(joao,xx,yy,-1,false)
        if(t<.50 || pair) straw(x,y,x+34,if(t<.26) y+6*sin(sec*3)*(1-phase(.0,.26)) else yy,7*arc(.05,.39)+4*arc(.5,.93))
        else when(fork){
            0 -> {straw(x,y,x+17,y-17*phase(.50,.63),1.0); straw(xx-17,yy+14*phase(.50,.63),xx,yy,-1.0)}
            1 -> straw(xx-34,yy+7*arc(.50,.93),xx,yy,5*arc(.5,.93))
            3 -> {
                val c=120+148*phase(.68,1.0); val cy=120+40*phase(.5,.68)
                straw(c-17,cy,c+17,cy,2*arc(.50,.68)); ripple(120,160,(t-.68)/.18)
                bug(move(262.0,c,.49,.69),move(115.0,157.0,.52,.69),-1)
            }
        }
    }
    private val snail = "..............i..i/.............iwi.iwi/..............i..i/..............iggi/..............itgi/...iiiiiiiiiiitgi/.iitgggggggggtti/immttttttttttmi/.iiiiiiiiiiiii"
    // Cached rotations keep the snail's door on the same side of the rolling shell.
    private val tumble = List(16) { frame ->
        val rows=oven.split('/')
        val a=frame*PI/8; val c=cos(a); val s=sin(a)
        (-9..9).joinToString("/") { y ->
            buildString {
                for (x in -9..9) {
                    val v=(5.5-x*s+y*c).roundToInt(); val u=(8+x*c+y*s).roundToInt()
                    append(rows.getOrNull(v)?.getOrNull(u) ?: '.')
                }
            }
        }
    }
    private fun Stage.caracol() {
        val u=phase(.51,.77)
        val x=move(-20.0,132.0,.0,.52)+141*phase(.55,1.0)
        val y=149.0-if(fork==2) 37*u else 0.0
        val roll=if(fork==3) phase(.50,.61) else .0
        if(y>144) shadow(x,149,20)
        sprite(x+2-3*roll,y+10*roll,snail,1,149)
        val h=y-4+4*roll-abs(sin(x*.16))*roll*3
        if(roll<1) sprite(x,h,oven) else {
            val n=((x-132)*.34).roundToInt().coerceAtLeast(0)%16
            sprite(x,h+3,tumble[n],1,149)
        }
        if(fork==2 && t>.50) for (d in -1..1 step 2) sprite(x+10*d,h-4,joao.wing[(2+2*sin(sec*15)).roundToInt()],-d)
        if (fork==1 && t>.50) {
            val q=phase(.50,.65)
            young(x-3-15*phase(.51,.67),h-4-16*q+2*sin(sec*9),-1,fly=true)
        }
        val ride=if(fork==0)beat(.50,.62,.75,.87) else .0
        val a=x-29+38*phase(.49,.62)+20*phase(.80,1.0)
        val b=mix(118+7*sin(sec*2)-20*phase(.56,.79),h-21,ride)-if(fork==2) 8*arc(.50,.94) else .0
        if(ride>.93) { line(a-12,b+6,a-12,h-12,'i'); line(a-9,b+6,a-9,h-12,'i') }
        bird(joao,a,b,glide=ride>.2,perched=ride>.93)
    }

    private val cup=".ii...ii/irri.iarri/ifryyyrrri/.iarorarri/..iiaaii/....ii"
    private fun Stage.stem(x: Double,y: Double, size: Double, flower: String = bloom) {
        if(size<=0) return
        val yy=161-size
        // The pad breaks the surface before the stem, and sinks last.
        sprite(x,yy+2+5*(1-phaseAt(size,.0,.28)),pad,1,161)
        if(y>=161) {
            sprite(x,y+4,flower,1,161)
            return
        }
        val dx=min(5.0,(161-y)*.4)*sin(sec*2+x*.1)
        val ax=x+dx; val ay=(yy+y)/2
        line(x,yy,ax,ay,'m'); line(ax,ay,x,y,'m')
        line(x+1,yy,ax+1,ay,'g'); line(ax+1,ay,x+1,y,'g')
        if (y<149) sprite(ax+3,ay+1,leaf,1,(ay-6+7*phaseAt(149-y,.0,11.0)).toInt())
        sprite(x,y+4,flower,1,161)
    }
    private fun Stage.nectar() {
        val base=move(260.0,128.0,.0,.32)+145*phase(.73,1.0)
        val h=119+bob()
        val second=fork==1
        stem(base,h,1.0,cup)
        val alt=move(262.0,174.0,.46,.61)+96*phase(.74,1.0)
        if(second) stem(alt,100.0,1.0)
        val perch=fork==3
        val x=move(-25.0,105.0,.0,.33)+when(fork) {
            0,2 -> 21*phase(.48,.62); 1 -> 66*phase(.46,.67); else -> 6*phase(.45,.55)
        }+179*phase(.71,1.0)-8*arc(.34,.46)
        val y=mix(99.0,h-2,phase(.07,.33))-if(second) (h-101)*phase(.46,.61)+12*arc(.46,.65) else
            6*arc(.34,.46)+23*phase(.70,.91)
        bird(flor,x,y)
        val u=phase(.46,.59); val v=phase(.67,.95)
        val bx=mix(256.0,128.0,phase(.0,.32))+when(fork){
            0->137*phase(.46,.73); 1->145*phase(.73,1.0); 2->5*u+140*v; else->-17*u-132*v }
        val by=mix(90.0,h-4,phase(.0,.32))-when(fork){
            0->25*arc(.46,.74); 1->.0; 2->9*arc(.46,.59)+17*arc(.67,.95); else->14*arc(.46,.59)+30*arc(.67,.95) }
        bug(bx,by,if(perch && t>.46)-1 else 1,true)
    }
    private fun Stage.orvalho() {
        val refill=fork==3
        val px=move(261.0,120.0,.0,.29)+149*phase(.60,1.0)
        val py=move(91.0,99.0,.0,.29)+42*phase(.30,.56)+bob()
        val x=move(-25.0,120.0,.0,.41)+164*phase(.64,1.0)-if(fork==0)29*arc(.50,.74) else .0
        val y=move(104.0,122.0,.0,.41)+when(fork){
            0 -> -27*phase(.50,.72); 3 -> (py-7-122)*phase(.46,.58)-34*phase(.61,.87); else -> -23*phase(.60,.80)}
        sprite(px+16*arc(.29,.41),py,cup,if(t<.32)1 else -1)
        bird(flor,x,y)
        when {
            t<.29 -> sprite(px,py-5,drop)
            t<.41 -> sprite(120,move(94.0,124.0,.29,.41),drop)
            t<.49 -> sprite(x,y+2,drop)
            fork==0 -> if (t<.56) sprite(x-11*phase(.49,.56),y+2,drop)
            fork==1 -> sink(120.0,124.0,.49,drop)
            fork==2 -> {
                val a=move(264.0,121.0,.49,.62)-160*phase(.64,1.0)
                val b=move(96.0,122.0,.49,.62)+20*arc(.64,.95)
                bird(flor,a,b,-1,false); sprite(a-143*(1-phase(.49,.62)),if(t<.62)y+2 else b+2,drop)
            }
            else -> sprite(px,if(t<.58)y+2 else py-5,drop)
        }
    }
    private fun Stage.calice() {
        val lift=fork==1
        val x=move(-19.0,88.0,.0,.32)+when(fork){
            0,2 -> 32*phase(.46,.57)+32*phase(.59,.70)
            1 -> 11*phase(.50,.60)
            else -> 56*phase(.47,.67)
        }+184*phase(.72,1.0)
        val y=move(98.0,158.0,.05,.32)-38*phase(.32,.46)-when(fork){
            0,2 -> 10*phase(.46,.57)+10*phase(.59,.70)+7*(arc(.46,.57)+arc(.59,.70))
            1 -> 23*phase(.50,.64)
            else -> 21*phase(.46,.68)
        }-8*arc(.72,.98)
        splash(88,160,(t-.31)/.15)
        for (i in 0..2) {
            if(lift && i!=0) continue
            val a=.325+.13*i
            val u=phase(a,a+.135); val v=phase(.74+.035*i,.89+.035*i)
            if(u==0.0) continue
            val h=mix(168.0,124.0-10*i,u-v)-if(lift) 14*phase(.50,.64)*(1-v) else .0
            val xx=88.0+32*i
            val go=if(fork==3) phase(.61+.045*i,.95+.02*i) else 0.0
            stem(xx,h,u-v,if(go>0) pad else bloom)
            if(lift) for(d in -1..1 step 2) {
                val w=phase(.48,.59)*(1-v)
                if(w>0) sprite(xx+d*9*w,h+5-4*w,cup,d,160)
            }
            if(go>0) sprite(xx+(272-xx)*go,124.0-10*i+4-18*arc(.61+.045*i,.95+.02*i),bloom)
            if(fork==2 && t>a+.135) {
                val j=phase(a+.135,a+.38)
                val bx=xx+(266-xx)*j; val by=124.0-10*i-20*arc(a+.135,a+.38)
                for (d in -1..1 step 2) sprite(bx+2*d,by,if(sin(sec*18)>0) "..ii/.ivpi/ivvpi/ippi/.ii" else "ii/ipi/ivi/ii",d)
            }
        }
        bird(flor,x,y,tilt=arc(.22,.42))
    }

    private val ball="..iiiii/.iwwyrri/iwyyrrari/iyyrraawi/iyrraawwi/irraawwyi/iiaawwyyi/.iwwyyoi/..iiiii"
    private fun Stage.bola() {
        val x=move(-22.0,120.0,.0,.46)+166*phase(.54,1.0)
        val c=move(-50.0,79.0,.0,.46)+190*phase(.56,1.0)
        val jump=if (fork%2==1) arc(.46,.64) else 0.0
        val hop=if(fork==1) arc(.57,.73) else .0
        if(jump>0) bird(quero,x,134-25*jump) else walk(quero,x,1-beat(.36,.46,.54,.63),if(fork%2==0)arc(.46,.55) else .0)
        young(c,149-19*hop,run=hop==.0,fly=hop>0)
        val a=move(264.0,125.0,.0,.50)
        val b=148-8*hops(.01,.40,3)
        val xx=when(fork) {
            0 -> a+135*phase(.50,.93)
            1 -> a-147*phase(.50,.90)
            2 -> a+34*phase(.50,.73)
            else -> a-36*phase(.50,.61)+180*phase(.61,.94)
        }
        val yy=b+when(fork){
            0-> -27*arc(.50,.70)-10*arc(.70,.84)
            1-> .0
            2-> 30*phase(.55,.77)-12*arc(.50,.68)
            else-> -37*arc(.61,.88)
        }
        sprite(xx,yy,ball,if(sin(xx*.25)>0)1 else -1,161)
        if(fork==2 && t>.54) splash(151,161,(t-.64)/.20)
        else if(yy>144)shadow(xx,149,7)
    }
    private val crab="..i..i/.iwi.iwi/.iiiiiii/irrooorri/.iaaaaai/..iiiii"
    private val shell="..iii/.irfri/ifhfhfi/.ihjhi/..iii"
    private fun Stage.pinca() {
        val pinch=fork==1
        val jump=if(fork==2)arc(.49,.69) else .0
        val pull=if(pinch)arc(.53,.71) else .0
        val x=move(-26.0,119.0,.0,.42)-18*pull+164*phase(.65,1.0)
        val down=beat(.4,.5,.61,.69)
        if(jump>0) bird(quero,x,134+12*down-34*jump,tilt=down*(1-jump)) else walk(quero,x,1-beat(.35,.42,.69,.77),down-.9*pull)
        val a=move(159.0,127.0,.18,.44)-18*pull+when(fork){
            0 -> 20*phase(.50,.70); 1 -> 29*phase(.70,.88); 2 -> -149*phase(.51,.91); else->133*phase(.51,.91)}
        val b=move(181.0,149.0,.16,.33)-12*pull+when(fork){
            0 -> 30*phase(.50,.69); 1-> 29*phase(.71,.86); else -> .0}
        sprite(a,b-1,crab,1,162)
        for(d in -1..1 step 2) {
            val dy=if(d<0 && pinch && t in .51.. .69) .0 else 2*sin(sec*7+d)
            if(b<162) {
                line(a+3*d,b-3,a+6*d,b-5+dy,'a')
                sprite(a+7*d,b-3+dy,"i.i/rir/irri/.ii",d,162)
                for (k in 0..1) line(a+3*d,b-3+k,a+(6-k)*d,b+sin(sec*15+k+d),'i')
            }
        }
        ripple(159,162,(t-.20)/.18)
        if(fork==0 || pinch) splash(a,161,(t-(if(pinch).77 else .56))/.18)
        if(fork%2==1) {
            val u=if(pinch) phase(.49,.58) else .0
            sprite(if(t<.49)a-8 else x,if(t<.49)b else 149-12*(1-down)+40*u,shell,1,161)
        }
    }
    private fun Stage.escola() {
        val turn=if(fork==1)beat(.46,.59,.60,.69) else .0
        val x=move(-19.0,145.0,.0,.44)+140*phase(.64,1.0)-19*turn
        val jump=arc(.225,.405)
        if(jump>0) bird(quero,x,134-24*jump) else walk(quero,x-(if(turn>.5)22+4*turn else .0),1-beat(.39,.44,.7,.79),turn,if(turn>.5)-1 else 1)
        val c=move(-56.0,78.0,.0,.42)+193*phase(.49,1.0)
        val h=when(fork){0 -> 24*arc(.49,.69); 2 -> 31*arc(.59,.95); else -> .0}
        young(c,149-h+if(fork==3)2*arc(.51,.72) else .0,run=h==0.0,fly=fork==0 && h>0)
        val q=phase(.48,.63)
        val a=move(260.0,104.0,.0,.33)+when(fork){
            0,3-> -124*phase(.56,.93); 1-> 164*phase(.59,.94); else->(c-104)*q}
        val b=148-9*hops(.0,.32,3)+when(fork){
            1-> -18*arc(.59,.82); 2-> -h+3*q; 3-> -20*arc(.51,.72); else-> .0}
        sprite(a,b,leaf,if(sin(a*.18)>.0)1 else -1)
    }

    private fun Stage.painco() {
        val x=move(-22.0,117.0,.0,.39)+167*phase(.66,1.0)
        val y=move(264.0,124.0,.0,.42)-168*phase(.66,1.0)
        val a=arc(.40,.575); val b=arc(.42,.62)
        val go=phase(.66,1.0)
        val bx=if(fork==2) 124+147*go+(if(t>.73)20 else 0) else y
        if(t>.66) {
            bird(peri,x,139-41*go-13*arc(.66,1.0))
            bird(peri,bx,139-20*go,if(fork==2 && t>.73)1 else -1,false)
        } else {
            walk(peri,x,1-phase(.30,.39),a)
            walk(peri,y,1-phase(.33,.42),b,-1,false)
        }
        if(t<.49) sprite(move(261.0,119.0,.0,.38),148-6*hops(.0,.38,5),nut)
        else when(fork) {
            0 -> if(t<.62) sprite(move(119.0,130.0,.49,.62),141+7*b,nut)
            1 -> for(d in -1..1 step 2) {
                val q=phase(.49,.61)
                if(q<1) sprite(120+9*d*q,148-7*q,".i/iyi/ii",d)
            }
            2 -> sprite(x,141+8*a-41*go-13*arc(.66,1.0),nut)
            3 -> {
                val q=linear(.49,.72)
                if(q<1) sprite(119+46*q,148+9*q-13*arc(.49,.72),nut)
                val u=linear(.66,.84)
                sprite(176-32*u,169-15*sin(u*PI),fish,-1,161)
                splash(146,161,(t-.80)/.17)
            }
        }
    }
    private val boat="....................ii/iii...............iigi/.igiiiiiiiiiiiiiiggi/..iggyyygggggggggti/...imttttgtttttmmi/.....iimmmmmmmii/.......iiiiiii"
    private fun Stage.canoa() {
        val a=move(-25.0,127.0,.0,.43)+147*phase(.59,1.0)
        val b=159+bob()*.55
        val lift=if(fork==2) 39*phase(.58,.84) else .0
        val wash=if(fork==3) beat(.49,.59,.68,.79) else .0
        val sink=if(fork==0) phase(.47,.67) else .0
        val x=mix(-62.0,a+13,phase(.0,.35))+19*wash
        val y=mix(96.0,b-12,phase(.10,.35))-lift-when(fork){
            0->38*phase(.51,.76); 1->29*phase(.75,.98); 2->-8*phase(.46,.58); else->-9*wash+45*phase(.71,.98)}
        val h=b-lift+17*sink
        if(h>152 && h<166) reflect(a,161,(22*min(1.0,min((h-152)/6,(166-h)/6))).toInt())
        sprite(a,h,boat,1,161)
        val resting=t in .35.. .49 || fork==1 && t in .49.. .75
        bird(peri,x,y,clip=161,glide=resting,perched=resting,tilt=if(fork==2)beat(.46,.58,.64,.75) else .0)
        ripple(127,160,(t-.36)/.17)
        when(fork) {
            0 -> splash(a,160,(t-.52)/.17)
            1 -> {
                val q=phase(.46,.65)
                bird(peri,mix(266.0,a-17,q),mix(103.0,b-12,q)-32*phase(.78,.99),-1,false,glide=t in .65.. .77,perched=t in .65.. .77)
            }
            3 -> {splash(x-9,161,(t-.55)/.16); splash(x-9,161,(t-.69)/.16)}
        }
    }
    private fun Stage.laco() {
        val reach=phase(.27,.49); val go=phase(.69,1.0)
        val a=move(-24.0,118.0,.0,.27)-21*reach+188*go
        val b=move(265.0,122.0,.0,.27)+21*reach+162*go
        val y=112+4*sin(sec*2)
        bird(peri,a,y); bird(peri,b,y,-1,false)
        if(t<.27) return
        val q=phase(.46,.65)
        val loop=fork==0 || fork==3
        val paths=if(loop && q>0)2 else 1
        for(j in 0 until paths) {
            var xx=a; var yy=y
            for (i in 1..40) {
                val u=i/40.0; val s=sin(u*PI)
                val bottom=if (fork==0) 24*(1-abs(2*u-1)) else 17*s
                val top=if (fork==0) -15*abs(sin(2*PI*u))-5*s else -17*s
                val v=mix(7*s,when {j==1->top; fork==2->-23*s; fork==1->23*s; else->bottom},q)
                val x=mix(a,b,u); val h=y+v
                line(xx,yy+1,x,h+1,'m'); line(xx,yy,x,h,'g')
                if(fork==2 && i%8==0 && i<40 && q>.4 && q>(i-8)/40.0) sprite(x,h+3,cup)
                xx=x; yy=h
            }
        }
        if(fork==1 && t>.53) {
            val x=(a+b)/2; val h=y+mix(7.0,23.0,q)
            sprite(x,h+3-6*phase(.53,.64),chick,1,h.toInt())
            sprite(x,h+3,"i.........i/ihjjhjhhjhi/.ijhhjjhji/..iikkkii")
        }
        if(fork==3 && t>.46) {
            val u=phase(.46,.68); val v=phase(.68,.90)
            young(264-144*u-142*v,y+4-20*(1-u)+18*v,-1,fly=true)
        }
    }

    // Folded kingfisher pitches around the bill. Bake the eight intermediate
    // raster poses once, including their registration, never rotate a live frame.
    private class Plunge(val dx: Int,val dy: Int,val cells: String)
    private val dives = List(9) { frame ->
        val body=("........i.ii/.......itiibii/......iibblbbbi/"+
            "iii.iiibnnbwnii/ibbiiibtlbwnnwiiiiiiii/innnibbbnbwnniiisssssi/"+
            ".iibbnblnnoowwiiiiii/..innlnnnrooowi/....innnwwwcwi/.....iiisccii/........iii").split('/')
        val angle=frame*PI/18
        val c=cos(angle); val s=sin(angle)
        val dx=(-10*c-2*s).roundToInt(); val dy=(2*c-10*s).roundToInt()
        val cells=(-13..13).joinToString("/") { y ->
            buildString {
                for(x in -13..13) {
                    val i=(21+(x+dx)*c+(y+dy)*s).roundToInt()
                    val j=(5+(y+dy)*c-(x+dx)*s).roundToInt()
                    append(body.getOrNull(j)?.getOrNull(i) ?: '.')
                }
            }
        }
        Plunge(dx,dy,cells)
    }
    private fun Stage.flecha() {
        val a=move(-25.0,104.0,.0,.30)+14*phase(.30,.41)+23*phase(.41,.49)
        val b=move(121.0,95.0,.0,.30)+88*phase(.30,.41)-65*phase(.41,.53)
        val leap=linear(.12,.32)
        sprite(79+42*leap,169-33*sin(PI*leap),fish,1,161)
        splash(116,161,(t-.30)/.12)
        val again=fork==3
        val x=a+if(again) 29*phase(.54,.67)+125*phase(.71,1.0) else 146*phase(.65,1.0)
        val y=b+if(again) 65*arc(.54,.76)-18*phase(.76,1.0) else -19*phase(.66,.92)
        val fold=beat(.27,.34,.41,.47)+if(again) beat(.54,.60,.65,.71) else .0
        if(fold>.05) {
            val pose=dives[(8*fold).roundToInt()]
            focus(x+pose.dx,y+pose.dy)
            sprite(x+pose.dx,y+pose.dy+13,pose.cells,1,161)
        } else bird(martim,x,y,clip=161,glide=t in .25.. .32)
        splash(113,161,(t-.36)/.15); splash(130,161,(t-.455)/.16)
        if(t<.45) return
        when(fork) {
            0 -> sprite(x,y+3,fish,-1,161)
            1 -> {
                val q=linear(.46,.71); sprite(127-59*q,169-47*sin(q*PI),fish,-1,161)
                splash(74,161,(t-.69)/.17)
            }
            2 -> {
                val u=phase(.46,.62); val v=phase(.64,1.0)
                val xx=267-125*u-183*v; val yy=118-21*(1-u)+20*arc(.64,.95)
                bird(martim,xx,yy,-1,false)
                sprite(if(t<.62)x else xx,if(t<.62)y+3 else yy+3,fish,-1,161)
            }
            3 -> {
                splash(160,161,(t-.59)/.14); splash(170,161,(t-.70)/.14)
                if(t>.65) sprite(x+2,y+2,leaf,1,161)
            }
        }
    }
    private fun Stage.resgate() {
        val x=move(-25.0,96.0,.0,.34)+42*phase(.34,.58)+146*phase(.62,1.0)
        val y=move(104.0,157.0,.09,.34)-43*phase(.34,.58)-10*arc(.62,.98)+if(fork==0)34*arc(.5,.79) else .0
        bird(martim,x,y,clip=161,tilt=arc(.21,.45))
        ripple(96,160,(t-.09)/.14); ripple(96,160,(t-.22)/.14); splash(96,160,(t-.34)/.16)
        if(t<.12) return
        var a=if(t<.34)96.0 else x
        var b=if(t<.34)move(166.0,155.0,.12,.17)+bob() else y-2
        when(fork) {
            0 -> {
                val q=phase(.46,.66)
                val xx=mix(266.0,146.0,q)+130*phase(.72,1.0)
                val h=156+bob()
                sprite(xx,h+2,pad); reflect(xx,h+2,14)
                if(t>.62) {a=mix(a,xx,phase(.62,.66)); b=mix(b,h-2,phase(.62,.66))}
            }
            1 -> {a+=48*phase(.49,.75); b-=20*arc(.49,.83)}
            2 -> {
                val q=phase(.46,.61); val v=phase(.61,.91)
                val bx=266-123*q-176*v; val by=90+22*q-16*arc(.61,.91)
                bug(bx,by,-1,true)
                if(t>.61){a=bx-5;b=by+5}
            }
            3 -> {a-=9*phase(.46,.60);b-=5*phase(.46,.60)+12*arc(.46,.60)}
        }
        bug(a,b,if(fork==2 && t>.61)-1 else 1,true)
    }
    private val mirror = "......innni/....nntttttn/..nnnbbbtlltn/innnbbbbtllltni/.iinnbnntlltbnnnsssssi/....iiiinnbtnnnnbbbbi/.........ntblbbi/........nbtbbbn/.......ibiinnn/.......i"
    private fun Stage.reflexo() {
        val x=move(-22.0,119.0,.0,.39)+166*phase(.54,1.0)
        val touch=phase(.33,.46)
        val y=move(96.0,158.0,.0,.39)-46*phase(.43,.58)+when(fork){
            1->71*arc(.59,.83);3->28*arc(.56,.94);else->-18*phase(.62,.86)}
        bird(martim,x,y,clip=161,tilt=arc(.30,.46))
        if(t<.46) {
            val h=174-4*touch
            // The inverted crown rises into the glints, then breaks the surface.
            sprite(x-11+sin(sec*4),h,mirror,1,(155+16*phase(.16,.35)).toInt())
            if(t>.16) reflect(x-10,161,(20*phase(.16,.32)).toInt())
        } else {
            val xx=120-(if(fork==3) .0 else 19*(1-phase(.46,.56)))+when(fork){
                0-> -165*phase(.55,.96); 1-> 46*phase(.51,.72); 2-> 37*phase(.52,.75); else -> 157*phase(.58,1.0)}
            val yy=169-35*phase(.46,.59)+when(fork){
                1 -> 53*phase(.59,.72); 2->46*phase(.60,.69);3->-42*phase(.55,.78);else->-15*phase(.57,.81)}
            bird(martim,xx,yy,if(fork==3)1 else -1,false,clip=161)
            if(fork==1) { splash(158,161,(t-.66)/.16);splash(216,161,(t-.80)/.16) }
            if(fork==2) for(i in -1..1){
                val u=linear(.66+.02*i,.86+.03*i)
                sprite(144+9*i+(40+i*34)*u,169-(25+i*10)*sin(PI*u),fish,1,161)
            }
        }
        splash(119,161,(t-.405)/.17)
    }

    private fun Stage.pitanga() {
        val x=move(-25.0,134.0,.0,.46)+157*phase(.66,1.0)
        val y=move(122.0,118.0,.0,.46)-12*arc(.06,.30)-6*arc(.29,.36)-16*phase(.67,.91)
        val again=fork==3
        val catch=if(again) .84 else .53
        bird(tuco,x,y,call=t in catch-.06..catch+.04)
        val a=x
        val b=y-31*arc(.335,.53)
        when {
            t<.46 -> sprite(a,b+3,fruit)
            fork==1 -> {
                val xx=move(270.0,154.0,.46,.58)-205*phase(.60,1.0)
                val yy=move(89.0,120.0,.46,.58)+19*arc(.60,.93)
                bird(tuco,xx,yy,-1,false)
                sprite(if(t<.58)a+20*phase(.46,.58) else xx,if(t<.58)b+3 else yy+3,fruit)
            }
            fork==2 -> {
                val xx=a.coerceAtMost(134.0)+24*phase(.46,.65)
                if(t<.65) sprite(xx,b+3+39*phase(.5,.65),fruit) else floatAway(158.0,.65,fruit)
                splash(158,160,(t-.63)/.17)
            }
            t<catch+.065 -> sprite(a-12*phase(catch,catch+.065),b+3-(if(again)22*arc(.53,.70)+14*arc(.70,.84) else .0),fruit)
        }
    }
    private fun Stage.abrigo() {
        val x=move(-24.0,126.0,.0,.46)+162*phase(.57,1.0)
        val lift=if(fork==1)phase(.63,.86) else .0
        val nod=if(fork==3)beat(.46,.55,.64,.74) else .0
        val y=139-38*lift+4*nod
        if(lift>0) bird(tuco,x,y) else walk(tuco,x,1-beat(.41,.46,.57,.64),nod*.5)
        val hop=if(fork==1)phase(.46,.61) else .0
        val fast=if(fork==2)phase(.54,.79) else .0
        val a=x-4+18*(1-phase(.0,.37))+10*arc(.46,.61)*hop+52*fast
        val h=149-14*hop-38*lift-34*fast-10*arc(.46,.61)*hop
        young(a,h,run=hop==.0 && fast==.0,fly=fast>0 || hop>0 && hop<1)
        if(fork==2) for(d in -1..1 step 2) {
            val q=linear(.48,.59)
            if(q>0 && q<1) sprite(122+13*d*q,145-11*sin(q*PI)+5*q,"l/w")
        }
        if(fork==3 && t>.46 && t<.67) {
            val q=phase(.55,.67)
            if(t<.55) sprite(123,move(63.0,139.0,.46,.55),drop)
            else for(d in -1..1 step 2) sprite(123+18*d*q,139+12*q-10*arc(.55,.67),".l/lw",1,149)
        }
    }
    private val moon="........ii/.......ifi/ii....ifyi/ifiiiiwyyi/iyffffyyoi/.iyyyyooi/..iiiiii"
    private val full="...iiii/...iwwfi/..iwwfffii/.iwffyfyfi/iwffyyyfyi/ifffyfyyoi/iyffyyyyoi/.iyyyyyoi/..iiooii/....ii"
    private fun Stage.lua() {
        val x=move(-26.0,123.0,.0,.46)+165*phase(.65,1.0)
        val y=move(133.0,108.0,.0,.46)-12*arc(.19,.46)+15*arc(.54,.89)
        bird(tuco,x,y)
        val a=move(262.0,126.0,.0,.46)
        val b=move(87.0,110.0,.0,.46)+10*arc(.13,.40)
        if(t<.46) sprite(a,b,moon)
        else when(fork){
            0 -> sprite(x+3-9*phase(.46,.57),y+2-4*phase(.46,.57)-10*arc(.46,.57),moon)
            1 -> {
                val xx=126+139*phase(.50,.93); val yy=110-22*phase(.49,.77)
                sprite(xx,yy,moon)
                val q=phase(.46,.63)
                sprite(xx,yy,full,1,(yy-10+10*q).toInt())
            }
            2 -> {
                val xx=move(126.0,151.0,.46,.65)+118*phase(.70,1.0)
                val yy=move(110.0,160.0,.46,.65)+bob()*phase(.50,.65)
                val u=phase(.46,.70)
                young(mix(263.0,xx,u),mix(104.0,yy-3,u),-1,fly=u<1)
                sprite(xx,yy,moon); ripple(151,160,(t-.64)/.14)
            }
            3 -> for(d in -1..1 step 2) {
                val q=phase(.46,.89)
                val xx=126+d*151*q; val yy=110+d*19*arc(.46,.89)
                sprite(xx,yy,moon,d)
                if(t>.49) sprite(xx-3*d,yy-3,tuco.wing[(2+2*sin(sec*14)).roundToInt()],d)
            }
        }
    }

    private fun Stage.minhoca() {
        val pull=phase(.32,.50)
        val x=move(-26.0,115.0,.0,.29)-8*pull+174*phase(.66,1.0)
        val y=move(139.0,147.0,.235,.32)-21*pull-22*phase(.68,1.0)
        if(t<.39) walk(sabia,x,1-phase(.22,.29),phase(.235,.32)-21*pull/8)
        else bird(sabia,x,y)
        if(t<.20) return
        val loose=phase(.50,.63)
        val a=when(fork){
            0 -> mix(x,115.0,loose)
            2 -> mix(x,109.0,loose)-145*phase(.66,1.0)
            3 -> mix(x,139.0,phase(.50,.71))
            else -> x
        }
        val b=when(fork){
            0 -> mix(y,156.0,loose)
            2 -> mix(y,143.0,loose)
            3 -> 126+49*phase(.50,.71)-18*arc(.50,.71)+(y-126)*(1-loose)
            else -> y
        }
        val end=if(fork==0)0.0 else loose
        val xx=mix(115.0,a+8,end); val yy=mix(151.0,b+6,end)
        for(i in 0..12) {
            val q=i/12.0
            val h=mix(b,yy,q)+10*(1-phase(.20,.31))
            val z=mix(a,xx,q)+sin(PI*q)*sin(8*q+sec*7)*1.6
            if(h<if(t<.49 || fork==0)149 else 161) {
                rect(z-1,h,3,2,'a'); dot(z,h,'r')
            }
        }
        if(fork==2) young(move(260.0,113.0,.46,.63)-145*phase(.66,1.0),149.0,-1,true)
        if(fork==3) splash(139,161,(t-.67)/.14)
    }
    private val nest="i...ii....ii....i/ihijhhijhiihhjihi/.ijhfjhhhjhhjhji/.ikhjhjhfjhjhjki/..ikjjjhhjjjkki/...iikkjjjkkii/......iiiii"
    // The twig is hinged beyond the right edge, not a moving platform in open sky.
    private fun Stage.ninho() {
        val sway=beat(.0,.33,.68,1.0)
        val x=258-73*sway+3*sin(sec*2); val y=127+12*arc(.0,.33)+12*arc(.68,1.0)+bob()
        val end=x+12
        for(i in 0..4) line(x-10,y+i,end+64,y-9+i,if(i==0||i==4)'i' else if(i==1)'h' else 'k')
        line(end,y,end+8,y-13,'k'); sprite(end+10,y-10,leaf)
        sprite(end+24,y+1,leaf,-1)
        val a=move(-24.0,163.0,.0,.40)+119*phase(.69,1.0)
        val b=move(94.0,115.0,.0,.40)+12*arc(.44,.69)-22*phase(.70,.95)
        bird(sabia,a,b)
        val q=if(fork==1)arc(.46,.65) else phase(.46,.66)
        val xx=when(fork){
            0 -> mix(x,a-37,q); 1 -> x-18*q; 2 -> mix(x,a-12,q); else -> mix(x,a+13,q)}
        val yy=when(fork){
            0->mix(y-2,b+13,q); 1->y-2; 2->mix(y-2,b-2,q); else->mix(y-2,b-10,q)}-22*arc(.46,.66)
        young(xx,yy,if(t<.57 || fork==1)-1 else 1,fly=q>0 && (q<1 || fork!=2))
        sprite(x,y+1,nest)
        if(fork==3) sprite(move(263.0,188.0,.46,.59)+89*phase(.60,.96),move(86.0,105.0,.46,.60)+36*phase(.60,.96),plume)
    }
    private fun Stage.semente() {
        val x=move(-24.0,114.0,.0,.28)+42*phase(.29,.61)+130*phase(.75,1.0)
        val y=move(98.0,120.0,.0,.28)-27*phase(.30,.57)+17*arc(.58,.88)
        bird(sabia,x,y)
        if(t<.41) sprite(min(114.0,x),if(t<.28)y+3 else 123+45*phase(.28,.41),nut,1,161)
        splash(114,161,(t-.38)/.15)
        val up=phase(.40,.63); val down=phase(.73,.96)
        val top=174-60*up+77*down
        if(t>.40 && (top<184 || fork==3)) {
            if(top<=161) for(i in -2..2)line(114+i,161,114+i,top,when(i){-2,2->'k'; 1 -> 'h';else->'j'})
            for (d in -1..1 step 2) {
                for(i in 0..2) {
                    val root=top+(i*8-5)*up
                    val tip=114+(6+i*6)*up*d
                    if(root<=161) {
                        val joint=min(161.0,root+8*up)
                        line(114,joint,tip,root,'k'); line(114,joint-1,tip,root-1,'h')
                    }
                    val q=if(fork==3) phase(.66+i*.04,.90+i*.04) else .0
                    val a=tip+149*q*d
                    val b=if(fork==3) root-77*down else root
                    sprite(a,b-21*arc(.66+i*.04,.90+i*.04)*(if(fork==3)1 else 0),leaf,d,161)
                    if (fork==0 && t>.57+.04*i) sprite(a,b+5,fruit,d,161)
                }
            }
            if(fork==1 && t>.56) {
                sprite(114,top+2,nest,1,(top-6+8*phase(.56,.62)).toInt().coerceAtMost(161))
                for(d in -1..1 step 2) sprite(114+8*d,top+3,cup,d,161)
            }
        }
        if(fork==1 && t>.57) {
            val u=phase(.72,.98)
            young(114+160*u,top-77*down+2-6*phase(.63,.72)-15*arc(.72,.98),fly=t>.72)
        }
        if(fork==2 && t>.53) {
            val q=phase(.67,.98); val a=114+156*q; val b=top-77*down-16*arc(.67,.98)
            if(t>.67) for(d in -1..1 step 2) sprite(a+5*d,b-3,peri.wing[(3+3*sin(sec*16)).roundToInt()],-d)
            sprite(a,b,fruit)
        }
        if(t>.40) ripple(114,161,(t-.76)/.20)
    }

    override val tales: List<Tale> = listOf(
        Tale("O besouro de casaca", "Bem-te-vi", "O bem-te-vi abre o bico quando um besouro cruza seu caminho.",
            listOf("O bem-te-vi o engole em pleno voo",
                   "O besouro se esconde na água",
                   "Um segundo bico recebe o almoço",
                   "O besouro passa por cima da cabeça e foge"), "day", seconds = 11.0),
        Tale("Rabiola solta", "Bem-te-vi", "O bem-te-vi alcança a rabiola de uma pipa à deriva.",
            listOf("Reboca a pipa pelo lago",
                   "A linha rompe e a pipa cai na água",
                   "Um amigo assume o reboque",
                   "A pipa ganha vento e puxa a ave para o alto"), "dry", seconds = 14.0),
        Tale("O sol de bolso", "Bem-te-vi", "O bem-te-vi pesca uma bolinha de luz que abre raios no bico.",
            listOf("Solta o sol por cima das árvores",
                   "O sol mergulha e volta como peixe dourado",
                   "Dois pássaros dividem o sol em dois",
                   "Os raios viram asas e a luz voa sozinha"), secret = true, seconds = 14.0),
        Tale("Casa à deriva", "João-de-barro", "O joão-de-barro alcança a casa que boia num tronco e tenta remendá-la.",
            listOf("Veda a rachadura no teto",
                   "Reforça a soleira da porta",
                   "A semente no barro brota no telhado",
                   "A bolota escapa e um peixe salta atrás dela"), "rain", seconds = 15.0),
        Tale("Dois donos de um capim", "João-de-barro", "Um casal de joões-de-barro puxa as pontas da mesma palha.",
            listOf("A palha se parte e cada um leva metade",
                   "O primeiro cede a palha ao outro",
                   "Os dois transportam a palha juntos",
                   "Um besouro ganha uma jangada"), seconds = 12.0),
        Tale("Casa com pernas", "João-de-barro", "O joão-de-barro segue uma casinha de barro nas costas de um caracol.",
            listOf("A ave pega carona no teto",
                   "Um filhote sai da porta e acompanha o adulto",
                   "A casa abre asas e leva o caracol",
                   "O caracol se recolhe e a casa vai rolando"), secret = true, seconds = 16.0),
        Tale("Vez da abelha", "Beija-flor", "Uma abelha já está na flor quando chega o beija-flor.",
            listOf("Espera a abelha sair para beber",
                   "Procura a flor vizinha",
                   "Os dois bebem em lados opostos",
                   "Oferece a ponta do bico como poleiro"), "spring", seconds = 13.0),
        Tale("Uma gota só", "Beija-flor", "O vento vira uma pétala e o beija-flor apara a gota que cai.",
            listOf("Engole a gota e sobe de ré",
                   "Devolve a gota ao lago",
                   "Passa a gota a outro beija-flor",
                   "Enche de novo a concha da pétala"), "dawn", seconds = 11.0),
        Tale("O jardim submerso", "Beija-flor", "Ao tocar o lago, o beija-flor acorda um jardim que dormia debaixo d’água.",
            listOf("Três flores se abrem em sequência",
                   "Um cálice gigante ergue o pássaro",
                   "Cada flor solta uma borboleta",
                   "As flores voam atrás do jardineiro"), secret = true, seconds = 15.0),
        Tale("A bola e o pequenino", "Quero-quero", "Uma bola perdida vem rolando na direção do filhote de quero-quero.",
            listOf("Uma bicada manda a bola de volta",
                   "Os dois saltam sobre a bola",
                   "O adulto desvia a bola para a água",
                   "O filhote chuta a bola depois que o adulto pula"), seconds = 12.0),
        Tale("A pinça", "Quero-quero", "O quero-quero investiga duas pinças que saem do lago.",
            listOf("O caranguejo mergulha de volta no lago",
                   "Uma pinça pega na ponta do bico",
                   "A ave salta e o caranguejo atravessa",
                   "O caranguejo larga uma concha que a ave recolhe"), "summer", seconds = 12.0),
        Tale("Aula de salto", "Quero-quero", "O filhote hesita quando o quero-quero salta sobre uma folha que rola.",
            listOf("O pequeno imita o salto",
                   "O adulto volta para tirar a folha",
                   "O pequeno pega carona na ventania",
                   "O filhote se abaixa e deixa a folha passar por cima"), seconds = 13.0),
        Tale("O último grão", "Periquito", "Dois periquitos chegam ao mesmo grão de painço que veio rolando.",
            listOf("Um empurra o grão para o outro comer",
                   "Os bicos partem o grão ao meio",
                   "O primeiro leva o grão e o outro vai atrás",
                   "O grão escapa e um peixinho o apanha"), seconds = 12.0),
        Tale("Canoa de folha", "Periquito", "Uma folha à deriva vira pouso para um periquito cansado.",
            listOf("A folha afunda e o periquito levanta voo",
                   "Uma segunda ave embarca na popa",
                   "O periquito ergue a folha pelo talo",
                   "A onda derruba o passageiro num banho de asa"), seconds = 13.0),
        Tale("O laço verde", "Periquito", "Entre os bicos de dois periquitos cresce um cipó impossível.",
            listOf("O cipó desenha um coração",
                   "Nasce uma rede com um filhote",
                   "O arco se cobre de flores",
                   "Um passarinho atravessa a argola no ar"), secret = true, seconds = 15.0),
        Tale("A flecha azul", "Martim-pescador", "Depois de ver um peixe saltar, o martim-pescador fecha as asas e mergulha.",
            listOf("Sai com o peixe atravessado no bico",
                   "O peixe salta de novo atrás dele",
                   "Entrega a pesca ao companheiro",
                   "Um segundo mergulho rende uma folha"), "day", seconds = 13.0),
        Tale("Passageira molhada", "Martim-pescador", "O martim-pescador encontra uma abelha batendo as asas na água.",
            listOf("Leva a passageira até uma folha",
                   "A abelha seca as asas e ultrapassa a ave",
                   "Outra abelha vem buscá-la",
                   "A abelha se aninha no topete azul"), seconds = 12.0),
        Tale("O outro lado do lago", "Martim-pescador", "O martim-pescador toca o próprio reflexo e dele sai uma segunda ave.",
            listOf("O reflexo voa em sentido contrário",
                   "Os dois mergulham e só um volta",
                   "O reflexo se desfaz em peixinhos",
                   "O duplo e a ave trocam de altura em voo"), secret = true, seconds = 15.0),
        Tale("Pitanga no ar", "Tucano", "O tucano joga a pitanga para cima e abre o bico para pegá-la.",
            listOf("Engole a fruta na volta",
                   "Outro tucano ganha a pitanga",
                   "A pitanga cai no lago e boia",
                   "O tucano rebate a pitanga duas vezes antes de comer"), seconds = 11.0),
        Tale("Debaixo do bico", "Tucano", "Um passarinho se abriga da chuva debaixo do bico do tucano.",
            listOf("Atravessam o caminho bem juntinhos",
                   "O pequeno sobe no bico e pega carona",
                   "O pequeno sacode a água e dispara na frente",
                   "O tucano baixa a cabeça para proteger o pequeno de uma gota"), "rain", seconds = 13.0),
        Tale("Lua de gomo", "Tucano", "O tucano encontra uma lua crescente do tamanho exato do seu bico.",
            listOf("A lua encaixa no bico e vai embora com ele",
                   "O tucano sopra a lua até ela ficar cheia",
                   "A lua vira uma canoa com passageiro",
                   "O tucano parte a lua em dois gomos que voam"), secret = true, seconds = 15.0),
        Tale("Quem puxa quem", "Sabiá", "O sabiá puxa uma minhoca que se estica sem sair do chão.",
            listOf("A minhoca escapa para a toca",
                   "O sabiá consegue arrancar a minhoca",
                   "Um filhote vem buscar a comida",
                   "A minhoca se solta e cai no lago"), seconds = 12.0),
        Tale("Ninho no balanço", "Sabiá", "O sabiá acompanha o primeiro salto de um filhote num ninho que balança.",
            listOf("O pequeno se arrisca e segue o adulto",
                   "Um salto curto termina de volta no ninho",
                   "O filhote pousa nas costas do sabiá",
                   "Uma pena solta dá coragem ao filhote para voar"), "spring", seconds = 15.0),
        Tale("Da boca ao pomar", "Sabiá", "O caroço que o sabiá deixa cair germina no meio do lago.",
            listOf("A árvore dá pitangas e afunda carregada",
                   "Um ninho florido traz um filhote à tona",
                   "Um fruto abre asas e segue o sabiá",
                   "A copa vira uma revoada de folhas"), secret = true, seconds = 16.0)
    )

    override fun play(f: Stage, index: Int) {
        with(f) {
            when(index) {
                0 -> besouro()
                1 -> pipa()
                2 -> sol()
                3 -> casa()
                4 -> palha()
                5 -> caracol()
                6 -> nectar()
                7 -> orvalho()
                8 -> calice()
                9 -> bola()
                10 -> pinca()
                11 -> escola()
                12 -> painco()
                13 -> canoa()
                14 -> laco()
                15 -> flecha()
                16 -> resgate()
                17 -> reflexo()
                18 -> pitanga()
                19 -> abrigo()
                20 -> lua()
                21 -> minhoca()
                22 -> ninho()
                23 -> semente()
            }
        }
    }
}
