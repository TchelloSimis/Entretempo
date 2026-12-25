package com.tchellosimis.entretempo

import kotlin.math.*

/** All flight paths are scored at the tip of the beak. A handoff, sip or catch
 * therefore stays registered while the shoulders, primaries and feet move. */
object Plumage : Book {
    // Primaries from full extension to the bottom of the power stroke.
    // The two faces of the stroke pivot on the same shoulder. The small
    // gaps between long primaries close before the wrist folds on recovery.
    private val feathers = listOf(
        "ii/iLi/iLLi/iMLLi/iMMLLi/iDMLLLi/.iDMLLLi/.iMMLMMLi/..iDMMLMMi/..iDDMMMMi/...iDDMMDi/....iDDDi/.....iii",
        "ii/iLii/iLLLi/iMLLLii/.iMMLLLi/.iDMLLLLi/..iMMLMMLi/..iDMMLMMi/...iDDMMMMi/....iDDMDi/.....iDDi/......ii",
        "ii/iLii/iLLLii/.iMLLLii/.iMMLLLLi/..iDMMLLLi/..iMDMMLMMi/...iDDMMDMi/....iiDDDi/......iii",
        "ii/iLiii/iLLLiii/.iMLLLLii/.iDMLLLLii/..iMMLLMMLi/...iDDMMDMi/....iiDDDi/......iii",
        "iii/iLLiiii/.iMLLLLiiii/..iDMMLLLLLi/...iDMDMMLLi/....iiDDMMi/......iiii",
        "iiiii/iiLLLiiiiii/.iMMLLLLLLLi/..iDMDMMLLMi/...iiDDMMMi/.....iiiii",
        ".......iiii/..iiiiiLLLLi/iiMMMMMLLLMi/iDDMDMMDMMi/.iiiiiiiii",
        ".......iiii/.....iiLLLLi/..iiiMMLLLMi/iiDMDMMDMMi/iDDDMiiiii/iiiii",
        "........iii/......iiLLLi/....iiMLLLMi/..iiDMLLMMi/.iDMDMMDMi/iDDDDMiii/iiiiii",
        ".......iii/.....iiLLLi/....iMLLLMi/...iMMLMMi/..iDMMMMDi/.iDMDMiii/iDDDDi/iiiii",
        "......iii/.....iLLLi/....iMLLLi/...iMMLMMi/..iDMLMMi/.iMDMMDi/.iDDMDi/iDMiii/iDi/ii",
        ".....iii/....iLLLi/...iMLLLi/..iMMLMMi/.iDMLMMi/.iMDMMDi/iDDMDi/iDMii/iDi/iDi/ii",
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

    private val bases = intArrayOf(2,2,2,2,2,3,4,5,6,7,9,10,11)
    private val spans = intArrayOf(3,3,4,4,5,5,5,5,5,5,4,4,3)
    private val Stage.fork get() = if (invited && t>.45) variant else variant%2
    private fun Stage.beat(a:Double,b:Double,c:Double,d:Double)=phase(a,b)-phase(c,d)
    private fun Stage.bob()=sin(sec*3.4)*1.5
    private fun phaseAt(t:Double,a:Double,b:Double):Double {
        val u=((t-a)/(b-a)).coerceIn(.0,1.0)
        return u*u*(3-2*u)
    }
    private fun mix(x:Double,y:Double,q:Double)=x+(y-x)*q

    // Velocities in pixels per episode, NOT per segment. A key is usually
    // a fly-through, not a stop; use zero only at a foothold, crest or stall.
    private fun Stage.leg(a:Double,b:Double,x:Double,y:Double,vx:Double,vy:Double):Double {
        val u=linear(a,b)
        return mix(x,y,u*u*(3-2*u))+(b-a)*u*(1-u)*((1-u)*vx-u*vy)
    }
    private fun Stage.arrive(a:Double,b:Double,x:Double,y:Double)=leg(a,b,x,y,1.25*(y-x)/(b-a),.0)
    private fun Stage.away(a:Double,b:Double,x:Double,y:Double)=leg(a,b,x,y,.0,1.25*(y-x)/(b-a))
    private fun Stage.pass(x:Double,at:Double,y:Double,speed:Double,end:Double):Double =
        if(t<=at) leg(.0,at,x,y,(y-x)/at,speed) else leg(at,1.0,y,end,speed,(end-y)/(1-at))
    private fun Stage.throwArc(a:Double,b:Double):Double {
        val u=linear(a,b)
        return 4*u*(1-u)
    }
    private fun Stage.fall(a:Double,b:Double):Double {
        val u=linear(a,b)
        return u*u
    }

    // World-space phase: the stance toe stays at its last footprint for
    // half the cycle. In the other half it swings over the planted foot.
    private fun Stage.foot(center:Double,y:Int,floor:Int,d:Int,side:Int,stride:Double,
                           pace:Double,long:Boolean,deploy:Double=1.0) {
        val hip=center+(if(stride<10)side else 2*side)
        val f=center*d/stride+side*.25
        val u=f-kotlin.math.floor(f)
        val lift=if(u<.5) .0 else sin(2*PI*(u-.5))
        val step=stride*(.25-u+phaseAt(u,.5,1.0))*pace
        val toe=(hip+d*(step*deploy-(1-deploy)*(if(long) 9 else 5))).roundToInt()
        val sole=(floor-lift*pace*(if(long) 3 else 2)).roundToInt()
        val kx=(hip+(toe-hip)*.4-d*if(long) 2.5 else 1.2).roundToInt()
        val ky=(y+sole)/2
        line(hip,y,kx,ky,'i'); line(kx,ky,toe,sole,'i')
        if(long) line(kx+1,ky,toe+1,sole-1,'r')
        line(toe,sole,toe+2*d,sole,'i')
        if(stride>10 && deploy>.85)dot(toe+d,sole,if(long)'r' else 'h')
    }

    // x,y is the bill, even at full stretch. The bird can unfold its legs
    // before landing, absorb the impact, then fold its wings independently.
    private fun Stage.bird(s: Suit, x: Double, y: Double, d:Int=1, lead:Boolean=true,
                           tilt:Double=.0, floor:Double?=null, pace:Double=.0,
                           fold:Double=.0, glide:Double=.0, call:Boolean=false, clip:Int=233) {
        val long=s===quero
        val bend=tilt.coerceIn(.0,1.0)
        val clock=sec*s.hz*2*PI+(if(lead) .0 else 1.9)
        val beat=clock+.25*sin(sec*3)
        // Even angular spacing at mid-stroke prevents a fast wing from
        // skipping straight across the breast. The hummingbird never coasts.
        val stroke=sin(beat)
        val wave=.15*stroke+1.70*asin(stroke)/PI
        val coast=if(s===flor)glide else max(glide,.83*phaseAt(cos(clock*.29),.41,.98))
        val spread=(1-fold)*(1-.88*coast)*(if(s===flor).84 else 1.0)
        val k=(6+5.95*wave*spread-1.5*coast).roundToInt().coerceIn(0,12)
        val bx=x.roundToInt(); val by=y.roundToInt()
        val cx=bx-d*s.reach
        val cy=(y-(if(long) 9 else 6)*bend-.55*spread*sin(beat-.85)).roundToInt()
        if(lead) focus(x-d*(s.reach-2),y+2-(if(long) 9 else 6)*bend)
        val distance=(floor ?: 150.0)-cy
        val deploy=1-phaseAt(distance,if(long) 16.0 else 11.0,if(long) 28.0 else 20.0)
        if(floor==150.0 && deploy>0) shadow(cx,150,(deploy*if(long)17 else 13).roundToInt())
        if(long || (floor!=null && deploy>0)) {
            val sole=min(floor ?: 150.0,cy+if(long) 17-10*(1-deploy) else 12-6*(1-deploy))
            if(sole<=clip) for(side in -1..1 step 2) {
                foot(x-d*s.reach,cy+5,sole.roundToInt(),d,side,if(long) 18.0 else 13.0,pace,long,deploy)
            }
        }
        // Far wing never blinks out at the horizontal. It foreshortens
        // behind the breast; wrist and trailing edge lag the power stroke.
        if(fold<.92) sprite(cx+d*(3-spans[k]),cy+bases[k]-1,s.wing[k],d,clip)
        val flick=(sin(sec*5)*fold-1.7*bend+.85*spread*sin(beat-.9)).roundToInt()
        sprite(cx-d*(if(s===peri) 9 else 7),cy+4+flick,s.tail,d,clip)
        sprite(cx,cy+7,s.back,d,clip)
        val hy=by+if(s===tuco) 4 else 3
        if(bend>.2 && by<=clip) {
            val neck=when(s){quero->'n';peri->'g';joao->'h';else->'w'}
            for(i in -2..1) line(cx+4*d,cy+3+i,cx+6*d,min(by+i,clip),if(i==1 || i==-2)'i' else neck)
        }
        sprite(bx-s.offset*d,hy,s.head,d,clip)
        val ex=bx-s.eye*d; val ey=by-if(long) 1 else 0
        if(ey<=clip) {
            if((sec+(if(lead) .0 else .9))%2.83<.10) {
                line(ex,ey-1,ex-d,ey-1,s.lid); line(ex,ey,ex-d,ey,'i')
            } else {
                dot(ex,ey-1,'w'); dot(ex,ey,'i'); dot(ex-d,ey,'i')
            }
        }
        if(call && by+4<=clip) {
            if(s===tuco) {
                line(bx-11*d,by+2,bx-3*d,by+4,'i'); line(bx-10*d,by+1,bx-3*d,by+3,'o')
                line(bx-10*d,by+1,bx-7*d,by+1,'r')
            } else {
                line(bx-3*d,by+1,bx-d,by+3,'i'); dot(bx-2*d,by+1,'r')
            }
        }
        if(fold>=.92) sprite(cx-3*d,cy+5,s.fold,d,clip)
        else sprite(cx-d*spans[k],cy+bases[k],s.wing[k],d,clip)
    }
    private fun Stage.walk(s:Suit,x:Double,speed:Double=1.0,peck:Double=.0,d:Int=1,lead:Boolean=true) {
        val long=s===quero
        val step=abs(sin(2*PI*x/(if(long)18 else 13)))*speed
        bird(s,x,(if(long)134.0 else 139.0)+peck*(if(long)12 else 8)-step,d,lead,
            tilt=peck,floor=150.0,pace=speed,fold=1.0)
    }
    private val chick = "..i.ii/..ihhhi/.ifffhi/.ihfiiyi/ihjhffii/ijjjhfi/.ikkki"
    private val pinion=listOf("ii/ihiii/ijhhhi/.ikkki","iii/ihhhii/.ijjki/..iii","..iii/.ihhji/ihjji/ikii/ii")
    private fun Stage.young(x:Double,y:Double,d:Int=1,run:Boolean=false,fly:Boolean=false,pace:Double=1.0) {
        val h=y.roundToInt()
        if(run) shadow(x,150,8)
        if(!fly) for(side in -1..1 step 2) foot(x,h-3,h,d,side,8.0,if(run) pace else .0,false)
        sprite(x,h-1,chick,d)
        if(fly) {
            val k=(1+sin(sec*21)).roundToInt()
            sprite(x-3*d,h-5+2*k,pinion[k],d)
        }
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
    private fun Stage.bug(x:Double,y:Double,d:Int=1,bee:Boolean=false,rest:Boolean=false) {
        val up=!rest && sin(sec*26)>0
        sprite(x-d,y,if(up) "iii.ii/ilwiwi/.icii/..ii" else "iiiii/ilwwci/.iiii",d,161)
        sprite(x,y+2,if(bee) ".iiiii/iyiyiyi/.iiiii" else "..iii/itggmi/.immi",d,161)
        if(y<=161) line(x+2*d,y,x+3*d,y-2,'i')
    }

    private fun Stage.besouro() {
        val x=if(fork==2 && t>=.46) leg(.46,.625,112.0,146.0,172.0,116.0)+
            leg(.625,1.0,.0,136.0,116.0,426.0) else pass(-23.0,.46,112.0,172.0,282.0)
        val y=leg(.0,.46,112.0,122.0,-115.0,78.0)+when(fork) {
            2->leg(.46,.625,.0,-8.0,78.0,-112.0)+leg(.625,1.0,.0,-11.0,-112.0,62.0)
            1->23*throwArc(.46,.77)-18*phase(.72,.97)
            3->10*throwArc(.46,.62)-23*phase(.59,.92)
            else-> -20*phase(.46,.84)+4*arc(.73,1.0)
        }
        bird(vi,x,y,call=t in .418.. .49,glide=beat(.18,.24,.34,.40))
        if(t<.46) {
            bug(leg(.0,.46,257.0,112.0,-294.0,-155.0),94+28*linear(.0,.46)+6*sin(sec*4)*arc(.0,.46),-1)
            return
        }
        when(fork) {
            0 -> if(t<.535) bug(x-6*phase(.48,.535),y,-1,rest=true)
            1 -> {
                val z=linear(.46,.655)
                bug(112+36*z,122+47*z*z,1)
                splash(145,161,(t-.635)/.16)
            }
            2 -> {
                // Both birds are moving when the bills meet. The receiver
                // banks below the giver rather than passing through its face.
                val xx=if(t<.625) arrive(.46,.625,267.0,146.0) else away(.625,.98,146.0,-34.0)
                val yy=if(t<.625) arrive(.46,.625,139.0,114.0) else 114+26*throwArc(.625,.93)
                bug(if(t<.625) x else xx,if(t<.625) y else yy,-1,rest=true)
                bird(vi,xx,yy,-1,false)
            }
            else -> bug(112-143*linear(.46,.96),122-30*throwArc(.46,.87)-12*phase(.8,.96),-1)
        }
    }

    private val kite="......i/.....iyi/....iyyyi/...iyyyyri/..iyyyyrroi/.iyyyyrrrooi/iyyyyrrrroooi/.illlbbbbbbi/..ilbbbbnni/...ilbbnni/....ibnni/.....ini/......i"
    private fun Stage.pipa() {
        val relay=fork==2
        val tow=if(relay) leg(.46,.64,.0,28.0,190.0,80.0)+leg(.64,1.0,.0,136.0,80.0,430.0)
            else leg(.46,1.0,.0,169.0,190.0,365.0)
        val x=leg(.0,.46,-26.0,112.0,372.0,190.0)+tow
        val y=leg(.0,.46,132.0,122.0,-158.0,86.0)+when(fork) {
            3-> -21*phase(.53,.82)+7*arc(.8,1.0)
            2-> -5*phase(.46,.64)-19*phase(.64,.77)
            else->3*arc(.46,.62)-13*phase(.56,.94)
        }
        val px=arrive(.46,.64,267.0,140.0)+away(.64,1.0,.0,-182.0)
        val py=arrive(.46,.64,136.0,117.0)+23*throwArc(.64,.96)
        val broken=fork==1 && t>=.46
        val turn=when(fork){2->phase(.46,.66); 3->phase(.46,.71);else->.0}
        val angle=2.58-2.05*turn+.12*sin(sec*2.4)
        val end=when {relay && t>=.64->px;broken->112+47*linear(.46,.81);else->x+24*(1-phase(.22,.46))}
        val ey=when {relay && t>=.64->py;broken->122+95*fall(.46,.81);else->y-15*(1-phase(.17,.46))}
        val kx=end+32*cos(angle); val ky=ey-32*sin(angle)
        var ax=kx; var ay=ky
        for(i in 1..12) {
            val q=i/12.0
            val bx=mix(kx,end,q)+sin(PI*q)*sin(sec*3+q*3)*3
            val by=mix(ky,ey,q)+sin(PI*q)*(4+2*sin(q*7+sec*3))
            if(ay<=161) {
                line(ax,ay,bx,min(161.0,by),'f')
                if(i==4||i==9) sprite(bx,by+1,"r...r/irfri/r...r",1,161)
            }
            ax=bx; ay=by
        }
        sprite(kx,ky,kite,1,161)
        if(broken) {ripple(142,161,(t-.686)/.14); splash(120,161,(t-.73)/.17)}
        if(relay) bird(vi,px,py,-1,false)
        bird(vi,x,y,glide=if(fork==3) beat(.54,.63,.82,.94) else .0)
    }

    private val sun="..ooo/.oyyyo/oywfyyo/oyffyyo/oyyyyyo/.oyyyo/..ooo"
    private fun Stage.light(x:Double,y:Double,r:Double) {
        if (r>0 && y<158) for(i in 0..7) {
            val a=i*PI/4+sec*.8
            line(x+3*cos(a),y+3*sin(a),x+(3+r)*cos(a),y+(3+r)*sin(a),'y')
        }
        sprite(x,y+3,sun,1,160)
    }
    private val rays=pinion.map { it.replace('h','w').replace('j','c').replace('k','y') }
    private fun Stage.sol() {
        val x=leg(.0,.31,-26.0,85.0,357.0,235.0)+leg(.31,.50,.0,39.0,235.0,178.0)+
            leg(.50,1.0,.0,157.0,178.0,352.0)
        val y=leg(.0,.31,99.0,157.0,-56.0,.0)-41*phase(.31,.50)+when(fork){
            1->14*throwArc(.50,.80)
            2-> -13*phase(.61,.79)
            else->12*arc(.50,.99)
        }
        bird(vi,x,y,tilt=.96*arc(.20,.405),clip=161)
        ripple(85,160,(t-.13)/.16); splash(85,160,(t-.31)/.17)
        val r=5*phase(.33,.48)
        val xx=arrive(.455,.62,268.0,151.0)+away(.62,.99,.0,-191.0)
        val yy=arrive(.455,.62,134.0,116.0)+21*throwArc(.62,.92)
        if(fork==2)bird(vi,xx,yy,-1,false)
        if(t<.50) light(if(t<.31)85.0 else x,if(t<.31)move(170.0,157.0,.14,.31) else y,r)
        else when(fork){
            0 -> light(124+142*linear(.50,.95),116-32*phase(.50,.88),r)
            1 -> {
                val h=linear(.50,.68); val u=linear(.665,.92)
                light(124+33*h,116+55*h*h,r*(1-h))
                splash(154,160,(t-.662)/.16)
                sprite(154+57*u,169-33*throwArc(.665,.92),fish,1,160)
                splash(207,160,(t-.90)/.098)
            }
            2 -> {
                light(x,y,r-2*arc(.60,.77))
                if(t>=.62) light(xx,yy,r-2*arc(.60,.77))
            }
            3 -> {
                val a=124+145*linear(.50,.91); val b=116-18*throwArc(.50,.91)
                for(d in -1..1 step 2) {
                    val k=(1+sin(sec*22)).roundToInt()
                    sprite(a+5*d,b-1+2*k,rays[k],-d)
                }
                light(a,b,r*(1-phase(.50,.59)))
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
        val door=fork%2==1
        val land=beat(.37,.445,.58,.645)
        val a=pass(278.0,.50,147.0,-164.0,-31.0)
        val b=157+bob()*.55+1.5*land
        reflect(a-3,b+2,35)
        sprite(a-6,b+3,log);sprite(a,b+3,log);sprite(a,b-2,oven)
        if(t<.5 || door) {
            line(a-2,b-13,a,b-10,'k'); line(a,b-10,a-2,b-8,'k')
        }
        val dx=if(door) -5.0 else -1.0; val dy=if(door) -5.0 else -13.0
        val dip=beat(.445,.50,.535,.58)
        val x=arrive(.0,.445,-24.0,154.0+dx)+(a-154)*phase(.29,.445)+away(.58,1.0,.0,322.0)
        val y=mix(104-10*arc(.0,.445),b-12,phase(.14,.445))+(dy+12)*dip-43*phase(.58,.80)
        bird(joao,x,y,tilt=if(door)dip else .0,floor=b-2,fold=land,clip=161)
        ripple(156,161,(t-.445)/.14)
        if(t<.50) sprite(x,y+2,mud)
        else if(fork==3) {
            val u=linear(.50,.65)
            sprite(142-24*u,154+19*u-13*throwArc(.50,.65),mud,1,161)
            splash(122,161,(t-.623)/.15)
            val v=linear(.598,.823)
            sprite(110+53*v,169-28*throwArc(.598,.823),fish,1,161)
            splash(158,161,(t-.807)/.15)
        } else {
            sprite(a+dx,b+dy+2,mud)
            if(fork==2) sprout(a+dx,b+dy-2,phase(.53,.70))
        }
    }
    private fun Stage.straw(x:Double,y:Double,u:Double,v:Double,bow:Double) {
        var a=x; var b=y
        for(i in 1..12) {
            val p=i/12.0; val xx=mix(x,u,p); val yy=mix(y,v,p)+sin(p*PI)*bow
            if(b<161 || yy<161) {
                line(a,min(161.0,b+1),xx,min(161.0,yy+1),'k')
                line(a,min(161.0,b),xx,min(161.0,yy),'f')
            }
            if((i==4||i==8) && yy<162)line(xx,yy,xx+3,yy-3,'h')
            a=xx; b=yy
        }
    }
    private fun Stage.palha() {
        // Alternating pulls load the straw before it parts. The recoil
        // carries the birds on different sides of the break.
        val load=beat(.28,.33,.45,.50)
        val tug=load*(6*sin(sec*4)+2*sin(sec*8))
        val a=arrive(.0,.29,-46.0,103.0)+tug
        val b=arrive(.0,.29,265.0,137.0)+tug
        val h=arrive(.0,.29,98.0,120.0)+3*arc(.29,.50)
        val pair=fork==2
        if(pair && t>=.50) {
            val bend=phase(.50,.655)
            val rise=phase(.659,.805)
            val left=103+6*bend; val right=137-6*bend
            val low=120+27*bend
            val plant=19*fall(.69,.82)
            if(plant<15) straw(left,low+plant,right,low+plant,13*bend*(1-plant/19))
            if(t>=.655) {
                ripple(120,161,(t-.655)/.15)
                sprout(120.0,160.0,phase(.655,.735)*(1-phase(.775,.895)))
            }
            bird(joao,left+away(.659,1.0,.0,176.0),low-50*rise,tilt=bend*(1-rise),clip=161)
            bird(joao,right-away(.659,1.0,.0,164.0),low-23*rise,-1,false,tilt=bend*(1-rise),clip=161)
            return
        }
        val spring=11*throwArc(.50,.64)
        val x=a+away(.50,1.0,.0,184.0)-spring; val y=h-25*throwArc(.50,1.0)
        val xx=b+spring-away(.50,1.0,.0,180.0)
        val yy=h+21*throwArc(.50,1.0)
        bird(joao,x,y); bird(joao,xx,yy,-1,false)
        if(t<.50) {
            straw(x,y,x+34,if(t<.29)y+6*sin(sec*3)*(1-phase(.12,.29)) else yy,
                6*arc(.0,.31)+2*load+4*arc(.50,.93))
        } else when(fork){
            0 -> {
                val q=phase(.50,.61); val whip=sin(14*sec)*arc(.50,.72)
                straw(x,y,x+17-6*q,y-12*q+3*whip,1.0)
                straw(xx-17+5*q,yy+12*q-3*whip,xx,yy,-1.0)
            }
            1 -> straw(xx-34,yy+7*arc(.50,.93),xx,yy,5*arc(.50,.93))
            3 -> {
                val c=120+leg(.50,.69,.0,13.0,.0,96.0)+leg(.69,1.0,.0,144.0,96.0,478.0)
                val cy=120+40*fall(.50,.69)+bob()*.45*phase(.69,.74)
                straw(c-17,cy,c+17,cy,2*arc(.50,.69)); ripple(133,160,(t-.69)/.18)
                if(t>.5) bug(mix(262.0,c,phase(.50,.71)),mix(111.0,cy-2,phase(.55,.71)),-1,rest=t>.71)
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
    private val tread=tumble.map { it.split('/').indexOfLast { row->row.any { c->c!='.' } }-9 }
    private fun Stage.caracol() {
        val lift=if(fork==2)phase(.54,.74) else .0
        val roll=if(fork==3) phase(.50,.60) else .0
        val x=pass(-27.0,.60,139.0,183.0,286.0)
        val y=150-37*lift+lift*bob()
        if(y>140) shadow(x,150,20)
        sprite(x+2-4*roll,y+10*roll,snail,1,150)
        val h=y-4+4*roll
        if(roll<1) sprite(x,h,oven) else {
            val n=((x-139)*.36).roundToInt().coerceAtLeast(0)%16
            sprite(x,159-tread[n],tumble[n],1,150)
        }
        if(fork==2 && t>.50) {
            val spread=phase(.50,.56)
            val k=(6+5*spread*sin(sec*15)).roundToInt()
            for(d in -1..1 step 2) sprite(x+(2+7*spread)*d,h-8+bases[k],joao.wing[k],-d)
        }
        if(fork==1 && t>.48) {
            val q=phase(.526,.68)
            val yy=h-3-22*q+2*q*sin(sec*7)
            if(t<.526) {
                // First the yellow beak appears in the dark doorway.
                val peek=phase(.48,.526)
                sprite(x-3,h+4-8*peek,chick,1,(h-4).roundToInt())
            } else young(x-3-14*q,yy,fly=true)
            if(q<.3) sprite(x-3,h-2,"ijjjji/.ikkki/..iii")
        }
        val ride=if(fork==0)beat(.46,.60,.74,.83) else .0
        // Fly up to the oven, inspect it, then pass over the roof. In reverse
        // the taller tree hid the bird until too late to invite it.
        val a=x-23+14*beat(.08,.235,.311,.484)+34*phase(.38,.60)+27*phase(.74,.99)
        val b=mix(117+6*sin(sec*2)-17*phase(.58,.82),h-21,ride)-if(fork==2) 10*arc(.50,.94) else .0
        bird(joao,a,b,floor=h-11,fold=ride)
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
        val base=arrive(.0,.34,260.0,128.0)+away(.68,1.0,.0,143.0)
        val h=119+bob()+3*beat(.54,.615,.655,.73)
        val second=fork==1
        stem(base,h,1.0,cup)
        val alt=arrive(.46,.61,263.0,171.0)+away(.72,1.0,.0,94.0)
        if(second) stem(alt,101.0,1.0)
        val perch=fork==3
        val x=arrive(.0,.33,-25.0,107.0)+(when(fork){
            0,2->19;1->62;else->6
        })*phase(.46,.62)+away(.70,1.0,.0,174.0)-8*arc(.33,.46)
        val y=mix(98.0,h-1,phase(.11,.33))-6*arc(.33,.46)-when(fork){
            1->(h-101)*phase(.46,.62)+18*throwArc(.46,.62)
            3->7*phase(.46,.59)+6*arc(.65,.85)
            else->8*arc(.465,.60)
        }-21*phase(.67,.90)
        bird(flor,x,y)
        val bx=when(fork){
            0-> base+away(.46,.75,.0,143.0)
            1-> base
            2-> base+5*phase(.46,.59)+away(.68,.93,.0,146.0)
            else-> mix(base,x,phase(.46,.59))-away(.67,1.0,.0,329.0)
        }
        val by=mix(90.0,h-4,phase(.0,.34))-when(fork){
            0->25*throwArc(.46,.75);1->.0;2->9*arc(.46,.59)+17*arc(.68,.95)
            else->(h-y-2)*phase(.46,.59)+14*arc(.46,.59)+24*arc(.67,.89)
        }
        bug(bx,by,if(perch && t>.46)-1 else 1,true,rest=t in .34.. .46 || (perch && t in .59.. .67))
    }

    // The petal is still on its stem. Curl the rim down and let the drop
    // accelerate away from the low lip; the nectar stays on the bill until release.
    private val tipCup=".ii/irii/ifyri/.iryrii/..iarrrii/...iiaari/.....iii"
    private fun Stage.orvalho() {
        val px=arrive(.0,.29,265.0,124.0)+away(.66,1.0,.0,149.0)
        val py=arrive(.0,.29,95.0,102.0)+39*phase(.30,.56)+bob()*.45*phase(.34,.56)
        val curl=beat(.23,.29,.37,.48)
        val stemX=px+12*curl
        stem(stemX,py,1.0,if(curl>.55)tipCup else cup)
        val x=arrive(.0,.41,-24.0,120.0)+away(.64,1.0,.0,176.0)+when(fork){
            0-> -28*throwArc(.50,.74);3->4*phase(.49,.59);else->.0
        }
        val y=arrive(.0,.41,104.0,122.0)+when(fork){
            0-> -25*phase(.50,.72)
            3-> (py-3-122)*phase(.49,.59)-34*phase(.61,.87)
            else->-23*phase(.60,.80)
        }
        bird(flor,x,y)
        when {
            t<.29 -> sprite(stemX-4*curl,py-2+6*curl,drop)
            t<.41 -> sprite(132-12*linear(.29,.41),106+18*fall(.29,.41),drop)
            t<.49 -> sprite(x,y+2,drop)
            fork==0 -> if(t<.575) sprite(x-9*phase(.49,.575),y+2,drop)
            fork==1 -> {
                sprite(120,124+47*fall(.49,.65),drop,1,161)
                splash(120,161,(t-.632)/.14)
            }
            fork==2 -> {
                val a=arrive(.49,.61,264.0,120.0)+away(.61,.94,.0,-164.0)
                val b=arrive(.49,.61,99.0,122.0)+20*throwArc(.61,.95)
                bird(flor,a,b,-1,false)
                if(t<.61) sprite(x,y+2,drop) else sprite(a,b+2,drop)
            }
            else -> if(t<.59) sprite(x,y+2,drop) else sprite(px,py-1,drop)
        }
    }

    private fun Stage.calice() {
        val lift=fork==1
        val x=arrive(.0,.32,-19.0,88.0)+when(fork){
            0,2 -> 32*phase(.46,.57)+32*phase(.59,.70)
            1 -> 12*phase(.50,.60)
            else -> 56*phase(.47,.67)
        }+away(.71,1.0,.0,184.0)
        val y=leg(.0,.32,98.0,158.0,-42.0,.0)-38*phase(.32,.46)-when(fork){
            0,2 -> 10*phase(.46,.57)+10*phase(.59,.70)+7*(arc(.46,.57)+arc(.59,.70))
            1 -> 8*phase(.49,.60)+15*phase(.60,.71)
            else -> 21*phase(.46,.68)
        }-10*arc(.72,.98)
        splash(88,160,(t-.32)/.15)
        for (i in 0..2) {
            if(lift && i!=0) continue
            val a=.325+.13*i
            val u=phase(a,a+.135); val v=phase(.76+.03*i,.90+.03*i)
            if(u==0.0) continue
            val h=mix(168.0,124.0-10*i,u-v)-if(lift) 15*phase(.60,.71)*(1-v) else .0
            val xx=88.0+32*i
            val launch=.73+.012*(2-i)
            val go=if(fork==3) linear(launch,.963+.014*i) else .0
            val open=phase(a+.055,a+.135)
            stem(xx,h,u-v,when {go>0->pad;open<.6->cup;else->bloom})
            if(lift) for(d in -1..1 step 2) {
                val w=phase(.48,.59)*(1-v)
                if(w>0) sprite(xx+d*9*w,h+5-4*w,cup,d,160)
            }
            if(fork==3 && t>launch-.04) {
                val bx=xx+(269-xx)*go
                val by=if(t<launch)h+4 else 128.0-10*i-18*throwArc(launch,.963+.014*i)
                val openWing=phase(launch-.04,launch+.02)
                for(d in -1..1 step 2) {
                    sprite(bx+d*7*openWing,by-2+2*openWing*sin(sec*12),leaf,-d)
                }
                sprite(bx,by,bloom)
            }
            if(fork==2 && t>a+.135) {
                val j=away(a+.135,a+.38,.0,1.0)
                val bx=xx+(266-xx)*j; val by=124.0-10*i-20*arc(a+.135,a+.38)
                for (d in -1..1 step 2) sprite(bx+2*d,by,if(sin(sec*18)>0) "..ii/.ivpi/ivvpi/ippi/.ii" else "ii/ipi/ivi/ii",d)
            }
        }
        bird(flor,x,y,tilt=arc(.22,.42),floor=if(lift && t>.54)124-15*phase(.60,.71)-3 else null,
            fold=if(lift)beat(.54,.60,.70,.75) else .0,clip=161)
    }

    private val ball="..iiiii/.iwwyrri/iwyyrrari/iyyrraawi/iyrraawwi/irraawwyi/iiaawwyyi/.iwwyyoi/..iiiii"
    // Roll the stripe around the hub instead of flipping the whole ball.
    private val rolls=List(16){ k->
        val rows=ball.split('/')
        val a=k*PI/8; val c=cos(a); val s=sin(a)
        (-4..4).joinToString("/"){ y->buildString {
            for(x in -4..4) {
                val v=rows[y+4].getOrNull(x+4) ?: '.'
                val i=4+(x*c+y*s).roundToInt(); val j=4+(y*c-x*s).roundToInt()
                val color=rows.getOrNull(j)?.getOrNull(i)
                append(if(v=='.' || v=='i' || color==null || color=='.' || color=='i')v else color)
            }
        }}
    }
    private fun Stage.jump(x:Double,lift:Double,speed:Double,peck:Double=.0) {
        if(lift<=0) walk(quero,x,speed,peck)
        else bird(quero,x,134-lift,floor=150.0,pace=speed,fold=1-phaseAt(lift,.0,9.0))
    }
    private fun Stage.bola() {
        val skip=fork%2==1
        val hop=if(skip) 26*throwArc(.46,.625) else .0
        val x=arrive(.0,.50, -22.0,120.0)+away(.57,1.0,.0,162.0)
        val c=arrive(.0,.50,-50.0,83.0)+away(.64,1.0,.0,189.0)
        val little=if(fork==1) 18*throwArc(.55,.71) else .0
        jump(x,hop,1-beat(.40,.50,.57,.64),if(skip).0 else beat(.45,.50,.505,.56))
        young(c,150-little,run=little==.0,fly=little>0,pace=1-beat(.40,.50,.64,.73))
        val xx=when {
            t<.50 -> leg(.0,.50,264.0,124.0,-310.0,-288.0)
            fork==0 -> leg(.50,.95,124.0,261.0,359.0,218.0)
            fork==1 -> 124-150*linear(.50,1.0)
            fork==2 -> 124+44*linear(.5,.706)
            t<.62 -> 124-34*linear(.50,.62)
            else -> 90+182*linear(.62,.97)
        }
        val yy=150-when {
            t<.50 -> 10*throwArc(.01,.19)+6*throwArc(.19,.32)+3*throwArc(.32,.41)
            fork==0 -> 29*throwArc(.50,.705)+13*throwArc(.705,.84)+5*throwArc(.84,.93)
            fork==1 -> .0
            fork==2 -> 6*throwArc(.50,.706)-29*fall(.50,.706)
            else -> 35*throwArc(.62,.858)+10*throwArc(.858,.98)
        }
        if(fork==3 && t in .589.. .657) line(c+1,148,c+3+3*arc(.589,.657),148-2*arc(.589,.657),'i')
        if(yy<=150) shadow(xx,150,(8-(150-yy)*.14).roundToInt())
        sprite(xx,yy,rolls[(xx*.63).roundToInt() and 15],1,161)
        if(fork==2) splash(157,161,(t-.654)/.18)
    }
    private val crab="..i..i/.iwi.iwi/.iiiiiii/irrooorri/.iaaaaai/..iiiii"
    private val shell="..iii/.irfri/ifhfhfi/.ihjhi/..iii"
    private fun Stage.pinca() {
        val pull=if(fork==1)beat(.515,.59,.605,.68) else .0
        val lift=if(fork==2) 31*throwArc(.55,.745) else .0
        val x=arrive(.0,.425,-26.0,119.0)-12*pull+away(.68,1.0,.0,163.0)
        val down=if(fork==2)beat(.39,.50,.505,.55) else beat(.39,.50,.65,.71)-pull*.88
        jump(x,lift,1-beat(.35,.425,.68,.76),down)
        val a=arrive(.18,.48,159.0,126.0)-12*pull+when(fork){
            0->23*linear(.515,.69);1->24*linear(.68,.854);2-> -155*linear(.56,.95);else->145*linear(.515,.95)
        }
        val b=arrive(.16,.34,181.0,150.0)-12*.88*pull+when(fork){
            0->28*fall(.515,.69)-6*throwArc(.515,.69)
            1->29*fall(.68,.854);else->.0
        }
        if(b in 149.0..150.0) shadow(a,150,12)
        sprite(a,b-1,crab,1,161)
        for(d in -1..1 step 2) {
            val lock=if(d<0)beat(.39,.49,.66,.73) else .0
            val dy=2*sin(sec*7+d)*(1-lock)
            if(b<166) {
                line(a+3*d,min(161.0,b-3),a+6*d,min(161.0,b-5+dy),'a')
                sprite(a+7*d,b-3+dy,if(fork==1 && d<0 && t in .51.. .68)"iri/rrri/.ii" else "i.i/rir/irri/.ii",d,161)
                if(b<161) for(k in 0..1) line(a+3*d,b-3+k,a+(6-k)*d,min(161.0,b-abs(sin(sec*15+k+d))),'i')
            }
        }
        ripple(159,161,(t-.20)/.18)
        if(fork==0) splash(145,161,(t-.65)/.15)
        if(fork==1) splash(142,161,(t-.79)/.16)
        if(fork%2==1) {
            val sx=if(t<.505)a-7 else if(fork==1)119+15*linear(.505,.66) else x
            val sy=if(t<.505)b-1 else if(fork==1)149+25*fall(.505,.66) else 137+12*down
            sprite(sx,sy,shell,1,161)
            if(fork==1) ripple(130,161,(t-.613)/.13)
        }
    }
    private fun Stage.escola() {
        val returnForLeaf=fork==1
        // Back up to the leaf and lift it with a trailing foot. No head
        // flip and no excursion of the target to the opposite side.
        val x=arrive(.0,.45,-19.0,147.0)+away(.615,1.0,.0,142.0)-
            if(returnForLeaf)28*phase(.46,.59) else .0
        val up=24*throwArc(.217,.389)+(if(returnForLeaf)23*throwArc(.59,.82) else .0)
        val speed=1-beat(.39,.45,.615,.70)+if(returnForLeaf)beat(.46,.48,.56,.59) else .0
        jump(x,up,speed)
        val c=arrive(.0,.434,-56.0,78.0)+away(.50,1.0,.0,196.0)
        val h=when(fork){0->24*throwArc(.507,.66);2->31*throwArc(.59,.91);else->.0}
        val crouch=if(fork==3)arc(.51,.67) else .0
        val ride=if(fork==2)4*beat(.55,.593,.91,.95) else .0
        if(crouch>.4) {
            shadow(c,150,8); sprite(c,150,"..iii/.ihfhii/ihjhhfyi/ijjjhfi/.ikkkki")
        } else young(c,150-h-ride,run=h+ride==.0,fly=fork==0 && h>0,pace=1-beat(.36,.434,.50,.56))
        val a=arrive(.0,.36,260.0,104.0)+when(fork){
            0,3-> -127*linear(.545,.95)
            1->(x-119)*phase(.59,.605)+24*phase(.72,.87)
            else->(c-104)*phase(.50,.59)
        }
        val b=150-10*throwArc(.0,.17)-6*throwArc(.17,.30)+when(fork){
            1-> -up*phase(.589,.60)-5*arc(.64,.82)
            2-> -h
            3-> -20*throwArc(.515,.697)
            else-> .0
        }
        if(fork==1 && t in .59.. .735) line(x-13,141-up,a,b-3,'i')
        sprite(a,b,leaf,if(fork%2==1)1 else -1)
    }

    private fun Stage.painco() {
        val x=arrive(.0,.405,-22.0,117.0)
        val y=arrive(.0,.425,264.0,122.0)
        val a=beat(.41,.49,.512,.602)
        val b=beat(.43,.50,.548,.632)
        val go=away(.65,1.0,.0,169.0)
        val lift=phase(.65,.825)
        val ax=x+go; val ay=139+8*a-42*lift-5*arc(.8,1.0)
        val follow=fork==2
        val bx=if(follow)122+away(.704,1.0,.0,153.0) else y-away(.685,1.0,.0,162.0)
        val by=139+8*b-23*phase(.685,.89)
        if(t<=.63) {
            walk(peri,x,1-phase(.30,.405),a)
            walk(peri,y,1-phase(.33,.425),b,-1,false)
        } else {
            bird(peri,ax,ay,floor=150.0,fold=1-phase(.63,.68))
            if(follow && t in .663.. .715) {
                val q=phase(.663,.715); val cx=132+2*q
                shadow(cx,150,13); line(cx-2,146,cx-2,150,'i');line(cx+2,146,cx+2,150,'i')
                sprite(cx,by+7,peri.back);sprite(cx-5,by+5,peri.fold);sprite(cx,by+3,"..iiiii/.iggyygi/iggyyyggi/itwwgwwti/igiiiyiig/itgyoygti/.ittotti/..iitii")
            } else bird(peri,bx+(if(follow && t>.715)22 else 0),by,if(follow && t>.715)1 else -1,false,floor=150.0,fold=1-phase(.667,.719))
        }
        when {
            t<.49 -> sprite(arrive(.0,.38,261.0,119.0),150-8*throwArc(.04,.18)-5*throwArc(.18,.28)-2*throwArc(.28,.365),nut)
            fork==0 -> if(t<.635) sprite(119+3*phase(.49,.535)+5*phase(.565,.635),141+8*b,nut)
            fork==1 -> for(d in -1..1 step 2) {
                val q=phase(.49,.62)
                if(q<1) sprite(119+7*d*q,149-8*(1-if(d<0)a else b),".i/iyi/ii",d)
            }
            fork==2 -> sprite(ax,ay+2,nut)
            else -> {
                val u=linear(.49,.68); val v=linear(.619,.855)
                if(t<.68) sprite(119+41*u,149+6*u-16*throwArc(.49,.68),nut)
                sprite(180-57*v,169-19*throwArc(.619,.855),fish,-1,161)
                splash(130,161,(t-.826)/.17)
            }
        }
    }
    private val boat="....................ii/iii...............iigi/.igiiiiiiiiiiiiiiggi/..iggyyygggggggggti/...imttttgtttttmmi/.....iimmmmmmmii/.......iiiiiii"
    private fun Stage.canoa() {
        // The hull is the reference frame, including compression under
        // each passenger. At takeoff the stem stays IN the hooked bill.
        val a=pass(-28.0,.49,119.0,166.0,278.0)
        val land=beat(.315,.38,.49,.575)
        val wait=if(fork==1)beat(.46,.49,.74,.80) else .0
        val rest=(land+wait).coerceAtMost(1.0)
        val lift=if(fork==2)39*phase(.585,.84) else .0
        val wash=if(fork==3)beat(.49,.594,.68,.79) else .0
        val sink=if(fork==0)19*fall(.475,.665) else .0
        val b=158+bob()*.50+2*rest+1.2*arc(.38,.45)
        val h=b-lift+sink
        val hook=if(fork==2)phase(.48,.575) else .0
        val x=a+12+3*wait-2*hook+23*wash-49*(1-phase(.0,.38))
        val y=mix(94.0,b-14,phase(.11,.38))-lift+when(fork){
            0->2*arc(.48,.565)-43*phase(.518,.78)
            1-> -34*phase(.75,.976)
            2->9*hook
            else->11*wash-43*phase(.71,.98)
        }
        if(h>152 && h<166) reflect(a,161,(22*min(1.0,min((h-152)/6,(166-h)/6))).toInt())
        sprite(a,h,boat,1,161)
        bird(peri,x,y,clip=161,fold=rest,tilt=hook*.96,floor=if(hook<.64)h-3 else null)
        ripple(a,160,(t-.38)/.15)
        when(fork){
            0 -> splash(a,160,(t-.563)/.17)
            1 -> {
                val q=phase(.46,.66)
                val xx=a+1-187*(1-q)
                val yy=mix(107.0,h-15,q)-29*phase(.804,.99)
                bird(peri,xx,yy,1,false,clip=161,fold=beat(.61,.66,.79,.84),floor=h-4)
                ripple(a-7,160,(t-.66)/.12)
            }
            3 -> {splash(x-9,161,(t-.568)/.16); splash(x-9,161,(t-.692)/.16)}
        }
    }
    private fun Stage.laco() {
        val reach=phase(.27,.49)
        val a=arrive(.0,.27,-24.0,118.0)-21*reach
        val b=arrive(.0,.27,265.0,122.0)+21*reach
        val y=112+3*sin(sec*2)
        val rise=17*throwArc(.715,.978)
        bird(peri,a+away(.715,1.0,.0,186.0),y-rise)
        bird(peri,b-away(.715,1.0,.0,184.0),y+rise,-1,false)
        splash(120,161,(t-.84)/.145)
        if(t<.27) return
        val q=phase(.46,.65)
        val loop=fork==0 || fork==3
        val paths=if(loop && q>0)2 else 1
        val h0=mix(y,192.0,fall(.715,.893))
        val sag=if(fork==1)6*arc(.578,.72) else .0
        for(j in 0 until paths) {
            var xx=a; var yy=h0
            for (i in 1..40) {
                val u=i/40.0; val s=sin(u*PI)
                val bottom=if(fork==0)24*(1-abs(2*u-1)) else (17+sag)*s
                val top=if(fork==0) -15*abs(sin(2*PI*u))-5*s else -17*s
                val v=mix(7*s,when {j==1->top;fork==2-> -23*s;fork==1->(23+sag)*s;else->bottom},q)
                val x=mix(a,b,u); val h=h0+v
                if(h<=161 || yy<=161) {
                    line(xx,min(161.0,yy+1),x,min(161.0,h+1),'m');line(xx,min(161.0,yy),x,min(161.0,h),'g')
                }
                if(fork==2 && i%8==0 && i<40 && q>(i-5)/40.0) {
                    val growth=phaseAt(q,(i-5)/40.0,(i+1)/40.0)
                    sprite(x,h+3,cup,1,min(161,(h-3+6*growth).roundToInt()))
                }
                xx=x; yy=h
            }
        }
        if(fork==1) {
            val seat=h0+mix(7.0,23.0+sag,q)
            val feet=mix(seat,96.0,phase(.708,.796))
            val board=phase(.46,.60)
            young(265-145*board-away(.708,.89,.0,160.0),mix(93.0,feet,board),-1,fly=t<.60 || t>.708)
            val growth=phase(.47,.58)
            sprite(120,seat+3,"i.........i/ihjjhjhhjhi/.ijhhjjhji/..iikkkii",1,min(161,(seat-1+4*growth).roundToInt()))
        }
        if(fork==3) young(leg(.46,.668,264.0,120.0,-665.0,-488.0)-152*linear(.668,.98),
            y-17*(1-phase(.46,.66))+26*throwArc(.67,.975),-1,fly=true)
    }

    // Folded kingfisher pitches around the bill. Bake the signed intermediate
    // raster poses once, including their registration, never rotate a live frame.
    private class Plunge(val dx: Int,val dy: Int,val cells: String)
    private val dives = List(17) { frame ->
        val body=("........i.ii/.......itiibii/......iibblbbbi/"+
            "iii.iiibnnbwnii/ibbiiibtlbwnnwiiiiiiii/innnibbbnbwnniiisssssi/"+
            ".iibbnblnnoowwiiiiii/..innlnnnrooowi/....innnwwwcwi/.....iiisccii/........iii").split('/')
        val angle=(frame-8)*PI/18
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
        val again=fork==3
        val x=leg(.0,.305,-24.0,100.0,491.0,195.0)+leg(.305,.458,.0,26.0,195.0,240.0)+
            leg(.458,.62,.0,35.0,240.0,127.0)+leg(.62,1.0,.0,122.0,127.0,385.0)
        val y=when {
            t<.305 -> leg(.0,.305,119.0,96.0,-136.0,58.0)
            t<.405 -> leg(.305,.405,96.0,193.0,58.0,1150.0)
            t<.525 -> leg(.405,.525,193.0,121.0,-866.0,-94.0)
            again && t<.63 -> leg(.525,.63,121.0,193.0,-94.0,1020.0)
            again -> leg(.63,.755,193.0,118.0,-910.0,-89.0)-14*phase(.76,1.0)
            else -> leg(.525,.62,121.0,115.0,-94.0,-70.0)-16*phase(.62,.89)
        }
        val leap=linear(.12,.32)
        sprite(79+42*leap,169-33*throwArc(.12,.32),fish,1,161)
        splash(118,161,(t-.308)/.12)
        val pitch=phase(.268,.361)-2*phase(.376,.445)+phase(.445,.518)+
            if(again)phase(.536,.604)-2*phase(.604,.672)+phase(.672,.735) else .0
        val folded=t in .265.. .521 || again && t in .529.. .74
        if(folded) {
            val pose=dives[8+(8*pitch).roundToInt().coerceIn(-8,8)]
            val angle=pitch*PI/18*8
            // Underwater the shoulders describe a U. Rotate the bill
            // around that moving pivot, rather than reversing at depth.
            val offset=2*cos(angle)-12*sin(angle)
            val shoulder=when {
                t in .376.. .445 -> leg(.376,.416,145.32,181.0,1285.0,.0)+
                    leg(.416,.445,.0,-9.06,.0,-769.0)
                again && t in .604.. .672 -> leg(.604,.642,155.0,181.0,993.0,.0)+
                    leg(.642,.672,.0,-11.56,.0,-769.0)
                else -> y+offset
            }
            focus(x-12*cos(angle)-2*sin(angle),shoulder)
            sprite(x+pose.dx,shoulder-offset+pose.dy+13,pose.cells,1,161)
        } else bird(martim,x,y,clip=161,fold=if(again)beat(.23,.265,.74,.78) else beat(.23,.265,.521,.562))
        splash(112,161,(t-.38)/.126); splash(123,161,(t-.447)/.139)
        if(t<.45) return
        when(fork) {
            0 -> sprite(x,y+3,fish,-1,161)
            1 -> {
                val q=linear(.46,.71); sprite(127-59*q,169-43*throwArc(.46,.71),fish,-1,161)
                splash(72,161,(t-.70)/.17)
            }
            2 -> {
                val xx=arrive(.46,.62,267.0,161.0)+away(.62,1.0,.0,-201.0)
                val yy=arrive(.46,.62,98.0,115.0)+24*throwArc(.62,.936)
                bird(martim,xx,yy,-1,false)
                sprite(if(t<.62)x else xx,if(t<.62)y+3 else yy+3,fish,-1,161)
            }
            3 -> {
                splash(158,161,(t-.599)/.12); splash(172,161,(t-.669)/.14)
                if(t>.65) sprite(x+2,y+2,leaf,1,161)
            }
        }
    }
    private fun Stage.resgate() {
        val x=leg(.0,.34,-25.0,96.0,395.0,217.0)+leg(.34,.61,.0,46.0,217.0,154.0)+
            leg(.61,1.0,.0,142.0,154.0,452.0)
        val y=leg(.0,.34,104.0,157.0,-70.0,.0)-43*phase(.34,.551)-11*arc(.62,.98)+
            if(fork==0)41*beat(.495,.642,.66,.82) else .0
        bird(martim,x,y,clip=161,tilt=arc(.21,.45)+if(fork==0)beat(.53,.642,.66,.82) else .0)
        ripple(96,160,(t-.115)/.14); ripple(96,160,(t-.22)/.14); splash(96,160,(t-.34)/.16)
        if(t<.12)return
        var a=if(t<.34)96.0 else x
        var b=if(t<.34)move(166.0,155.0,.12,.17)+bob()*arc(.17,.34) else y-2
        when(fork) {
            0 -> {
                val xx=arrive(.46,.65,266.0,149.0)+away(.65,1.0,.0,112.0)
                val h=156+bob()*.5
                sprite(xx,h+2,pad); reflect(xx,h+2,14)
                if(t>.63){a=mix(a,xx,phase(.63,.652)); b=mix(b,h-2,phase(.63,.652))}
            }
            1 -> {a+=50*phase(.49,.75); b-=21*throwArc(.49,.83)}
            2 -> {
                val bx=arrive(.46,.61,266.0,147.0)+away(.61,.93,.0,-177.0)
                val by=arrive(.46,.61,91.0,108.0)-14*arc(.61,.91)
                bug(bx,by,-1,true)
                if(t>.61){a=bx-5; b=by+4}
            }
            3 -> {a-=10*phase(.46,.60);b-=4*phase(.46,.60)+12*arc(.46,.60)}
        }
        bug(a,b,if(fork==2 && t>.61)-1 else 1,true,rest=t>.34 && (fork!=1 || t<.49) && (fork!=3 || t>.60))
    }
    private val mirror = "......innni/....nntttttn/..nnnbbbtlltn/innnbbbbtllltni/.iinnbnntlltbnnnsssssi/....iiiinnbtnnnnbbbbi/.........ntblbbi/........nbtbbbn/.......ibiinnn/.......i"
    // A kingfisher skims the mirrored stripe off the lake like a length
    // of wet silk. It is the WATER that comes away, not another bird.
    private val silver="i.......ii/iwi...iillii/ilwiillwwwlli/iblwwwwlliwli/illbbllbbbbni/ii..innnnii/i......ii"
    private fun Stage.reflexo() {
        val x=leg(.0,.365,-25.0,92.0,403.0,237.0)+leg(.365,.595,.0,56.0,237.0,197.0)+
            leg(.595,1.0,.0,132.0,197.0,373.0)
        val y=leg(.0,.365,101.0,160.0,-57.0,.0)-49*phase(.365,.595)-when(fork){
            1->13*throwArc(.60,.94)
            2->10*arc(.595,.674)+5*arc(.674,.79)
            3->17*arc(.595,.94)
            else->6*arc(.595,.94)
        }
        val bend=beat(.25,.36,.39,.495)
        bird(martim,x,y,tilt=bend,glide=beat(.17,.27,.39,.48),clip=161)
        if(t<.425) {
            val depth=(160-y)*.53
            sprite(x-11,171+depth,mirror,1,(180-20*phase(.341,.425)).roundToInt())
            reflect(x-10,163,(22*(1-phase(.355,.425))).roundToInt())
        }
        if(t<.365)return
        splash(92,161,(t-.365)/.14)
        // The strip recoils to the left as the free end hits the water.
        // Keep the airborne fish clear of the white roof on the far bank.
        val curl=if(fork==3)phase(.595,.76) else .0
        val start=92+17*phase(.365,.595)-21*curl
        val tipX=when(fork){
            0->x-(x-109)*fall(.595,.76)
            1->mix(x,148.0,phase(.595,.694))
            2->mix(x,148.0,phase(.595,.69))
            else->mix(x,161.0,curl)
        }
        val tipY=when(fork){
            0->y+(161-y)*fall(.595,.76)
            1->mix(y,112.0,phase(.595,.694))
            2->mix(y,108.0,phase(.595,.69))
            else->mix(y,161.0,fall(.595,.76))
        }
        val peel=if(fork==1 || fork==2)phase(.595,.715) else .0
        val dropBack=if(fork==3)60*fall(.804,.924) else .0
        var lastX=start; var lastY=161.0
        if(t<.595 || (fork==3 && t<.924) || (fork==0 && t<.76) || ((fork==1 || fork==2) && t<.715)) for(i in 0..36) {
            val q=i/36.0
            val p=peel+(1-peel)*q
            val xx=mix(start,tipX,p)+sin(PI*p)*(3*sin(sec*3-6*p)+5*curl)*phase(.365,.46)
            val yy=mix(161.0,tipY,p)-31*curl*sin(PI*p)+dropBack
            if(i>0 && (yy<=161 || lastY<=161)) {
                for(j in -1..2) {
                    val col=when(j){-1->'n';0->'b';1->'l';else->if((i+3)%9<4)'w' else 't'}
                    line(lastX+j,min(161.0,lastY),xx+j,min(161.0,yy),col)
                }
            }
            lastX=xx;lastY=yy
        }
        if(t<.715) ripple(start,161,(t-.37)/.345)
        when(fork){
            0 -> {
                splash(109,161,(t-.76)/.17)
                val u=linear(.76,.986)
                val xx=109-130*u
                if(t>=.76) {
                    sprite(xx,162,"......iii/....iillli/...ilwwi/.iillbi/illbbni/ibbnni",1,161)
                    reflect(xx,161,15)
                }
            }
            1 -> if(t>.674) {
                val q=linear(.674,.925); val xx=148-87*q; val yy=114+61*q-36*throwArc(.674,.925)
                sprite(xx,yy,silver,-1,min(161,(yy-7+7*phase(.674,.72)).roundToInt()))
                splash(69,161,(t-.905)/.09)
            }
            2 -> for(i in 0..5) {
                val at=.604+.02*i
                if(t>=at) {
                    val u=linear(at,at+.165)
                    val xx=148+(i-2.5)*19*u
                    val yy=107+67*u*u-9*throwArc(at,at+.165)
                    sprite(xx,yy,drop,1,161)
                    ripple(148+(i-2.5)*17,161,(t-at-.151)/.128)
                }
            }
            else -> {
                splash(161,161,(t-.76)/.17)
                for(i in 0..2) {
                    val a=.693+.042*i;val u=linear(a,a+.174)
                    sprite(88+68*u,169-(24+4*i)*throwArc(a,a+.174),fish,1,161)
                }
            }
        }
    }

    private fun Stage.pitanga() {
        val again=fork==3
        val catch=if(again).825 else .545
        // The berry keeps its horizontal velocity while the toucan ducks
        // or accelerates underneath. Successive tosses lose height and time.
        val x=leg(.0,.32,-26.0,86.0,410.0,200.0)+45*linear(.32,.545)+
            leg(.545,1.0,.0,151.0,200.0,435.0)-if(fork==1 || fork==2)12*throwArc(.46,.61) else .0
        val y=leg(.0,.32,122.0,118.0,-128.0,-65.0)-4*arc(.32,.545)-15*phase(.68,.94)+when(fork){
            1-> -17*throwArc(.455,.69)
            2-> -11*throwArc(.46,.65)
            else->if(again)3*arc(.545,.686)+2*arc(.686,.825) else .0
        }
        bird(tuco,x,y,call=t in catch-.055..catch+.04 || again && t in .518.. .57)
        if(t<.32){sprite(x,y+3,fruit);return}
        val a=86+45*linear(.32,.545)
        val b=121-32*throwArc(.32,.545)
        when {
            t<.46 -> sprite(a,b,fruit)
            fork==1 -> {
                val xx=leg(.46,.566,267.0,135.2,-1400.0,-300.0)-176*linear(.566,.98)
                val yy=arrive(.46,.566,94.0,131.0)+12*arc(.566,.931)
                bird(tuco,xx,yy,-1,false,call=t in .528.. .595)
                if(t<.566) sprite(a+4.2*linear(.545,.566),b+13*linear(.545,.566),fruit) else sprite(xx,yy+3,fruit)
            }
            fork==2 -> {
                val xx=a+14*linear(.545,.615)+away(.615,.985,.0,123.0)
                val yy=b+39*linear(.545,.615)+bob()*.5*phase(.615,.69)
                sprite(xx,yy,fruit,1,161)
                if(t>.615)reflect(xx,161,10)
                splash(145,160,(t-.615)/.174)
            }
            t<.545 -> sprite(a,b,fruit)
            t<catch+.066 -> sprite(x-11*phase(catch,catch+.065),y+3-
                if(again)24*throwArc(.545,.686)+15*throwArc(.686,.825) else .0,fruit)
        }
    }
    private fun Stage.abrigo() {
        val x=arrive(.0,.455,-36.0,126.0)+away(.56,1.0,.0,163.0)
        val lift=if(fork==1)phase(.63,.866) else .0
        val nod=if(fork==3)beat(.456,.543,.635,.74) else .0
        val pace=1-beat(.39,.455,.56,.64)
        val y=139-39*lift+2*nod-abs(sin(2*PI*x/13))*pace*(1-phase(.61,.65))
        bird(tuco,x,y,floor=150.0,pace=pace,tilt=nod*.25,fold=if(fork==1)1-phase(.614,.669) else 1.0)
        val hop=if(fork==1)phase(.46,.61) else .0
        val fast=if(fork==2)phase(.54,.79) else .0
        val a=x-5+19*(1-phase(.0,.37))+11*throwArc(.46,.61)*hop+51*fast
        val h=mix(150.0,y-3,hop)-34*fast-12*throwArc(.46,.61)*hop
        young(a,h,run=hop==.0 && fast==.0,fly=fast>0 || hop>0 && hop<1,pace=pace)
        if(fork==2) for(d in -1..1 step 2) {
            val q=linear(.48,.59)
            if(q>0 && q<1)sprite(121+13*d*q,145-11*throwArc(.48,.59)+5*q,"l/w")
        }
        if(fork==3 && t>.46 && t<.67) {
            val q=linear(.55,.67)
            if(t<.55)sprite(122,64+75*fall(.46,.55),drop)
            else for(d in -1..1 step 2)sprite(122+18*d*q,139+13*q-10*throwArc(.55,.67),".l/lw",1,150)
        }
    }
    private val moon="........ii/.......ifi/ii....ifyi/ifiiiiwyyi/iyffffyyoi/.iyyyyooi/..iiiiii"
    private val full="...iiii/...iwwfi/..iwwfffii/.iwffyfyfi/iwffyyyfyi/ifffyfyyoi/iyffyyyyoi/.iyyyyyoi/..iiooii/....ii"
    private fun Stage.lua() {
        val x=pass(-26.0,.46,113.0,152.0,286.0)
        val y=leg(.0,.46,131.0,108.0,-105.0,44.0)+when(fork){
            1->21*throwArc(.46,.89)
            2-> -9*throwArc(.46,.79)
            else->15*throwArc(.46,.90)
        }
        bird(tuco,x,y,call=fork==1 && t in .46.. .59)
        if(t<.46) sprite(arrive(.0,.46,262.0,116.0),leg(.0,.46,86.0,110.0,98.0,18.0),moon)
        else when(fork){
            0 -> sprite(x+3-9*phase(.46,.57),y+2-4*phase(.46,.57)-10*throwArc(.46,.57),moon)
            1 -> {
                val xx=116+away(.46,.933,.0,148.0);val yy=110-19*phase(.46,.76)
                val q=phase(.46,.63)
                if(q<1)sprite(xx,yy,moon)
                sprite(xx,yy,full,1,(yy-10+10*q).toInt())
            }
            2 -> {
                val xx=116+leg(.46,.655,.0,35.0,89.0,184.0)+leg(.655,1.0,.0,120.0,184.0,403.0)
                val yy=110+50*fall(.46,.655)+bob()*.5*phase(.655,.70)
                val u=phase(.46,.70)
                young(mix(263.0,xx,u),mix(96.0,yy-3,u),-1,fly=u<1)
                sprite(xx,yy,moon); ripple(151,160,(t-.655)/.14)
                if(t>=.655)reflect(xx,161,12)
            }
            3 -> for(d in -1..1 step 2) {
                val q=linear(.46,.91)
                val xx=116+d*151*q; val yy=110-d*20*throwArc(.46,.91)
                sprite(xx,yy,moon,d)
                if(t>.475) {
                    val k=(6+5*phase(.475,.545)*sin(sec*14)).roundToInt()
                    sprite(xx-d*spans[k],yy-5+bases[k],tuco.wing[k],d)
                }
            }
        }
    }

    private fun Stage.minhoca() {
        val pull=phase(.32,.50)
        val x=arrive(.0,.29,-26.0,115.0)-8*pull+away(.50,1.0,.0,171.0)
        val y=139+8*phase(.235,.32)-21*pull-26*phase(.55,.85)
        if(t<.32) walk(sabia,x,1-phase(.22,.29),phase(.235,.32))
        else bird(sabia,x,y,tilt=1-phase(.32,.411),floor=150.0,fold=1-phase(.37,.423))
        if(t<.20)return
        val loose=phase(.50,.63)
        val cx=if(t<.622)arrive(.46,.622,264.0,126.0) else away(.622,.958,126.0,-33.0)
        val cy=if(t<.622)arrive(.46,.622,150.0,126.0) else 126+24*phase(.622,.74)
        val a=when {
            t<.32->115.0
            fork==0->mix(x,115.0,loose)
            fork==2 && t>=.622->cx-3
            fork==3 && t>.50->107+39*linear(.50,.71)
            else->x
        }
        val b=when {
            t<.32->152-5*phase(.20,.31)
            fork==0 && t>.50->126+31*fall(.50,.63)
            fork==2 && t>=.622->cy-4
            fork==3 && t>.50->126+47*linear(.50,.71)-18*throwArc(.50,.71)
            else->y
        }
        val end=if(fork==0).0 else loose
        val xx=mix(115.0,a+8-(if(fork==2)16*phase(.622,.69) else .0),end)
        val yy=mix(152.0,b+6,end)
        for(i in 0..15) {
            val q=i/15.0
            val h=mix(b,yy,q)
            val z=mix(a,xx,q)+sin(PI*q)*sin(8*q+sec*7)*1.6
            if(h<if(t<.49 || fork==0)150 else 161) {
                rect(z-1,h,3,2,'a');dot(z,h,'r')
            }
        }
        if(fork==2)young(cx,cy,-1,run=cy>=150,fly=cy<150)
        if(fork==3)splash(142,161,(t-.688)/.14)
    }
    private val nest="i...ii....ii....i/ihijhhijhiihhjihi/.ijhfjhhhjhhjhji/.ikhjhjhfjhjhjki/..ikjjjhhjjjkki/...iikkjjjkkii/......iiiii"
    // The twig is hinged beyond the right edge, not a moving platform in open sky.
    private fun Stage.ninho() {
        // The branch has a fixed hinge just beyond the frame. The nest
        // rocks back up after the chick takes its weight off the twig.
        val swing=beat(.0,.325,.696,1.0)
        val angle=1.62-1.48*swing+.055*sin(sec*2)
        val x=254-71*cos(angle)
        val y=118+47*sin(angle)+5*beat(.415,.46,.465,.551)+
            if(fork==1)5*arc(.65,.727) else .0
        val end=x+12
        for(i in 0..4)line(x-10,y+i,255,114+i,if(i==0||i==4)'i' else if(i==1)'h' else 'k')
        line(end,y,end+8,y-13,'k');sprite(end+10,y-10,leaf);sprite(end+24,y+1,leaf,-1)
        val a=leg(.0,.418,-24.0,145.0,432.0,166.0)+leg(.418,.695,.0,25.0,166.0,142.0)+
            leg(.695,1.0,.0,126.0,142.0,403.0)
        val b=leg(.0,.42,99.0,119.0,-50.0,35.0)+15*arc(.42,.69)-20*phase(.70,.95)
        bird(sabia,a,b)
        val delay=if(fork==3).555 else .46
        val q=if(fork==1)throwArc(.46,.65) else phase(delay,.678)
        val xx=when(fork){
            0->mix(x,a-39,q);1->x-18*q;2->mix(x,a-13,q);else->mix(x,a+13,q)
        }
        val yy=when(fork){
            0->mix(y-2,b+10,q);1->y-2;2->mix(y-2,b+1,q);else->mix(y-2,b-10,q)
        }-if(fork==1)22*q else 21*throwArc(delay,.678)
        young(xx,yy,if(t<.585 || fork==1)-1 else 1,fly=q>0 && (q<1 || fork!=2))
        sprite(x,y+1,nest)
        if(fork==3) {
            val u=linear(.46,.738)
            val px=leg(.46,.555,258.0,183.0,-845.0,-322.0)
            val meet=phase(.512,.555)
            sprite(mix(px+7*sin(5*PI*u),xx-3,meet),mix(84+91*u,yy-5,meet),plume,-1)
        }
    }
    private fun Stage.semente() {
        val x=leg(.0,.285,-24.0,96.0,594.0,180.0)+leg(.285,.643,.0,52.0,180.0,91.0)+
            leg(.643,1.0,.0,142.0,91.0,463.0)
        val y=leg(.0,.285,98.0,120.0,-66.0,53.0)-24*phase(.30,.57)+14*arc(.58,.88)
        bird(sabia,x,y)
        if(t<.42)sprite(if(t<.285)x else 96+18*linear(.285,.41),if(t<.285)y+3 else 123+44*fall(.285,.41),nut,1,161)
        splash(113,161,(t-.402)/.15)
        val up=phase(.408,.633);val down=phase(.735,.96)
        val top=174-60*up+77*down
        if(t>.408) {
            if(top<=161)for(i in -2..2)line(114+i,161,114+i,top,when(i){-2,2->'k';1->'h';else->'j'})
            for(d in -1..1 step 2) for(i in 0..2) {
                val root=top+(i*8-5)*up
                val tip=114+(6+i*6)*up*d
                if(root<=161) {
                    val joint=min(161.0,root+8*up)
                    line(114,joint,tip,root,'k');line(114,joint-1,tip,root-1,'h')
                }
                val at=.66+i*.04
                val q=if(fork==3)linear(at,at+.24) else .0
                val a=tip+149*q*d
                val b=if(fork==3)root-77*down-19*throwArc(at,at+.24) else root
                sprite(a,b,leaf,d,161)
                if(fork==0) {
                    val ripen=phase(.565+.035*i,.616+.035*i)
                    if(ripen>0)sprite(a,b+5,fruit,d,min(161,(b-2+7*ripen).roundToInt()))
                }
            }
            if(fork==1 && t>.56) {
                val open=phase(.56,.62)
                if(t>.595) {
                    val u=away(.716,.98,.0,1.0)
                    val h=top-77*down+4-7*phase(.609,.716)-16*throwArc(.716,.98)
                    young(114+160*u,h,fly=t>.716)
                }
                sprite(114,top+2,nest,1,min(161,(top-6+8*open).roundToInt()))
                for(d in -1..1 step 2)sprite(114+8*d*open,top+3,cup,d,161)
            }
            if(fork==2 && t>.56) {
                val q=away(.665,.98,.0,1.0);val a=114+156*q;val b=top-77*down-17*throwArc(.665,.98)
                if(t>.64)for(d in -1..1 step 2) {
                    val open=phase(.64,.693)
                    val k=(6+5*open*sin(sec*16)).roundToInt()
                    sprite(a+d*spans[k]*open,b-4+bases[k],peri.wing[k],-d)
                }
                sprite(a,b,fruit,1,min(161,(b-7+7*phase(.56,.63)).roundToInt()))
            }
            ripple(114,161,(t-.765)/.20)
        }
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
                   "Os dois vergam a palha e plantam um broto na água",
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
                   "O adulto volta de ré e levanta a folha com o pé",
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
                   "Um filhote pousa na rede e a faz balançar",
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
        Tale("A fita do lago", "Martim-pescador", "Ao raspar o bico no reflexo, o martim-pescador puxa uma fita de água azul.",
            listOf("A fita estala e uma onda corre de volta",
                   "A ponta da fita ganha escamas e salta como peixe de prata",
                   "O bico sacode a fita numa chuva de gotas",
                   "A fita vira uma ponte por onde saltam três peixes"), secret = true, seconds = 15.0),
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
                   "O filhote ganha um penacho e voa na frente"), "spring", seconds = 15.0),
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
