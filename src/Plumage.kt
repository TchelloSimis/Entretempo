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

    // Seconds since release. Linear drag: dv/ds = 115 - v/tau, positive down.
    private fun plumeDrop(s:Double,tau:Double,v:Double=.0):Double {
        val terminal=115*tau
        return terminal*s+(v-terminal)*tau*(1-exp(-s/tau))
    }
    private fun Stage.casaca(x:Double,y:Double,d:Int,open:Boolean) {
        if(open) sprite(x-d,y-1,if(sin(sec*27)>.0) "ii..ii/ililwi/.iwwi/..ii" else "iii.iii/ilwiwli/.iiiii",d,161)
        sprite(x,y+2,"..iiii/.ilwtti/itggmii/immmyi/.iiii",d,161)
        if(y<=161) line(x+2*d,y-1,x+3*d,y-3,'i')
    }
    private fun Stage.besouro() {
        val route=fork
        val relay=route==2
        val dive=route==1
        val swallow=if(route==0) beat(.495,.531,.54,.59) else .0
        val x=leg(.0,.46,-23.0,112.0,300.0,172.0)+when {
            relay -> leg(.46,.635,.0,32.0,172.0,.0)+away(.66,1.0,.0,137.0)
            dive -> leg(.46,.63,.0,35.0,172.0,68.0)+leg(.63,1.0,.0,134.0,68.0,415.0)
            else -> leg(.46,1.0,.0,170.0,172.0,368.0)
        }
        val y=leg(.0,.46,112.0,122.0,-115.0,77.0)+when(route) {
            0 -> leg(.46,.54,.0,-7.0,77.0,.0)+5*beat(.54,.59,.61,.69)-14*phase(.61,.85)
            1 -> leg(.46,.627,.0,28.0,77.0,.0)-42*phase(.64,.88)+4*phase(.88,1.0)
            2 -> leg(.46,.635,.0,-6.0,77.0,.0)-19*phase(.64,.74)+6*phase(.76,.97)
            else -> leg(.46,.505,.0,5.0,77.0,.0)-27*phase(.51,.68)+10*phase(.71,.96)
        }
        val bend=when(route) {
            1 -> .87*beat(.498,.606,.653,.747)
            3 -> .65*beat(.46,.50,.505,.554)
            else -> .33*swallow
        }
        if(dive && t>=.46) {
            // The beetle folds its wings and slips under the bill, not through it.
            val s=(t-.46)*11
            if(s<1.56) casaca(115+27*s,122+plumeDrop(s,.30,7.0),1,false)
            ripple(150,161,(s-1.309)/1.08)
            if(y>143) reflect(x-9,161,((y-142)*1.7).roundToInt())
        }
        val call=t in .412.. .47 || (relay && t in .606.. .651) || (route==3 && t in .542.. .587)
        bird(vi,x,y,tilt=bend,call=call,glide=beat(.18,.24,.34,.40)+if(dive) beat(.51,.55,.582,.61) else .0)
        when {
            t<.46 -> casaca(leg(.0,.46,257.0,115.0,-294.0,-161.0),
                leg(.0,.46,94.0,122.0,45.0,77.0)+6*sin(sec*4)*arc(.0,.46),-1,true)
            route==0 -> {
                // The last glint tucks under the bill; the throat takes its weight.
                val gulp=phase(.478,.516)
                if(gulp<.56) casaca(x+3-5*gulp,y+gulp,-1,false)
                else if(gulp<1) sprite(x+3-5*gulp,y+2,".ii/igi/.i")
                if(swallow>.28) sprite(x-5,y+3+3*swallow,"iyyi/.ioi/..i")
            }
            relay -> {
                val xx=arrive(.46,.635,259.0,150.0)+away(.655,1.0,.0,-183.0)
                val yy=arrive(.46,.635,138.0,116.0)+21*phase(.635,.74)-19*phase(.76,.97)
                bird(vi,xx,yy,-1,false,call=t in .59.. .637)
                casaca(if(t<.635)x+3 else xx-3,if(t<.635)y else yy,-1,false)
            }
            route==3 -> casaca(leg(.46,1.0,115.0,-24.0,-161.0,-272.0),
                leg(.46,.548,122.0,91.0,-520.0,.0)+19*phase(.56,.83)+3*arc(.73,.95),-1,true)
        }
    }

    private val kite="......i/.....iyi/....iyyyi/...iyyyyri/..iyyyyrroi/.iyyyyrrrooi/iyyyyrrrroooi/.illlbbbbbbi/..ilbbbbnni/...ilbbnni/....ibnni/.....ini/......i"
    private fun Stage.pipa() {
        val route=fork
        val relay=route==2
        val broken=route==1 && t>=.51
        val pulled=route==3
        // A brief check in flight pulls the last loop taut. Only then can it part.
        val x=leg(.0,.46,-31.0,112.0,380.0,190.0)+leg(.46,.51,.0,7.0,190.0,96.0)+when(route) {
            1 -> leg(.51,.639,.0,50.0,96.0,364.0)+leg(.639,1.0,.0,112.0,364.0,329.0)
            2 -> leg(.51,.64,.0,23.0,96.0,.0)+away(.665,1.0,.0,137.0)
            3 -> leg(.51,.64,.0,30.0,96.0,415.0)+leg(.64,1.0,.0,135.0,415.0,332.0)
            else -> leg(.51,1.0,.0,162.0,96.0,353.0)
        }
        val y=leg(.0,.46,132.0,122.0,-158.0,86.0)+leg(.46,.51,.0,2.0,86.0,.0)+when(route) {
            0 -> 6*beat(.51,.59,.61,.79)-10*phase(.66,.92)
            1 -> -6*phase(.51,.57)+17*phase(.575,.703)-29*phase(.717,.95)
            2 -> -5*phase(.51,.64)-22*phase(.643,.745)+8*phase(.76,.97)
            else -> 3*phase(.51,.57)-24*phase(.57,.73)+8*phase(.75,.895)
        }
        val px=arrive(.458,.64,262.0,146.0)+away(.667,1.0,.0,-185.0)
        val py=arrive(.458,.64,139.0,119.0)+21*phase(.64,.731)-17*phase(.74,.97)
        val passed=relay && t>=.64
        val turn=when(route) {2 -> phase(.53,.715); 3 -> phase(.486,.66); else -> .0}
        val loose=1-phase(.31,.506)
        val s=max(.0,(t-.51)*14)
        val end=when {passed->px-2; broken->121+10*s; else->x+2+26*(1-phase(.23,.46))}
        val ey=when {passed->py; broken->124+plumeDrop(s,.21); else->y-12*(1-phase(.18,.46))}
        // 32 px bridle; the bows hang on the same curve as the knot. Wet paper
        // drifts broadside. A furl dies out before the bottom point touches water.
        val angle=2.29353-1.73*turn+.15*sin(sec*2.5)*loose+
            if(broken) .21*sin(s*6)*beat(.51,.54,.634,.705) else .10*sin(s*3)*phase(.51,.56)
        val span=32-4*loose
        val kx=end+span*cos(angle); val ky=ey-span*sin(angle)
        if(ky<175) {
            var ax=kx; var ay=ky
            val slack=1+6*loose+if(broken) 5*phase(.51,.59) else .0
            for(i in 1..12) {
                val q=i/12.0
                val bow=sin(PI*q)*slack
                val bx=mix(kx,end,q)+bow*.47*sin(sec*3+q*3)
                val by=mix(ky,ey,q)+bow*(.74+.26*sin(q*7+sec*3))
                if(ay<=161) {
                    line(ax,min(161.0,ay+1),bx,min(161.0,by+1),'n')
                    line(ax,ay,bx,min(161.0,by),'f')
                    if(i==4 || i==9) sprite(bx,by+1,"ri.ir/irfri/ai.ia",1,161)
                }
                ax=bx; ay=by
            }
            sprite(kx,ky,kite,1,161)
        }
        if(broken) {
            ripple(138,161,(s-1.742)/1.1)
            splash(127,161,(s-2.736)/1.36)
            // A frayed red knot stays with the bird.
            line(x,y,x+3,y+3+sin(sec*6),'f'); sprite(x+3,y+5+sin(sec*6),"iri/rai")
        }
        if(relay) bird(vi,px,py,-1,false,call=t in .61.. .642)
        val pull=if(pulled) beat(.571,.632,.777,.875) else .0
        val check=if(broken) beat(.57,.676,.722,.794) else .0
        bird(vi,x,y,tilt=.71*check+.28*beat(.425,.46,.473,.517),glide=pull,
            call=t in .426.. .462 || (relay && t in .626.. .665))
        if(!broken) sprite(end,ey+1,".r/iri/.a")
    }

    private val sun="..aaa/.oyyyo/oywfyyo/oyffyyo/oyyyyyo/.oyyyo/..aaa"
    private fun Stage.light(x:Double,y:Double,r:Double) {
        if(r>0 && y<158) for(i in 0..7) {
            val a=i*PI/4+sec*.8
            val dx=cos(a); val dy=sin(a)
            line(x+3*dx,y+3*dy,x+(3+r)*dx,y+(3+r)*dy,'y')
            if(r>2) dot(x+(3+r)*dx,y+(3+r)*dy,'o')
        }
        sprite(x,y+3,sun,1,160)
    }
    private val rays=pinion.map { it.replace('h','w').replace('j','c').replace('k','y') }

    // The upper edge of the six-row fish breaks the surface at s=0 and
    // disappears at s=flight. Its belly crosses later on exit, sooner on entry.
    private fun Stage.plumeLeap(s:Double,flight:Double,x:Double,dx:Double,water:Int,gold:Boolean) {
        if(s<0) return
        if(s<=flight) {
            val q=s/flight
            val xx=x+dx*q; val bottom=water+5-57.5*s*(flight-s)
            val d=if(dx<0) -1 else 1
            if(gold && bottom<water-3) {
                val length=5*sin(PI*q)
                for(i in -1..1) line(xx+2*i,bottom-5,xx+4*i,bottom-5-length,'y')
            }
            sprite(xx,bottom,fish,d,water)
            if(bottom<water) line(xx-3*d,bottom-3,xx-6*d,bottom-3+2*sin(PI*4*q),'o')
        }
        // First contact on the way down is the belly, not the last pixel.
        val entry=(flight+sqrt(flight*flight-20/57.5))*.5
        splash(x+dx*entry/flight,water,(s-entry)/1.34)
    }
    private fun Stage.sol() {
        val route=fork
        val x=leg(.0,.31,-26.0,82.0,364.0,230.0)+leg(.31,.535,.0,48.0,230.0,205.0)+
            if(route==2) leg(.535,.64,.0,18.0,205.0,.0)+away(.656,1.0,.0,132.0)
            else leg(.535,1.0,.0,151.0,205.0,370.0)
        val y=leg(.0,.31,101.0,157.0,-68.0,.0)-45*phase(.31,.485)+4*phase(.485,.535)+when(route) {
            0 -> -6*phase(.535,.587)+17*phase(.595,.75)-8*phase(.77,.96)
            1 -> 21*phase(.539,.632)-7*phase(.633,.676)-22*phase(.69,.88)
            2 -> -20*phase(.64,.742)+7*phase(.76,.98)
            else -> 19*phase(.535,.69)-26*phase(.70,.897)
        }
        // A glint wells up from below. It is already at the surface when the
        // bill arrives; opening the rays follows the pull, not the dive.
        val glint=move(164.0,157.0,.16,.278)
        ripple(85,160,(t-.19)/.119)
        val glimmer=(10*beat(.22,.277,.327,.40)).roundToInt()
        if(glimmer>1) reflect(if(t<.31)85.0 else x+3,160,glimmer)
        val r=5*phase(.333,.48)
        if(t<.535 && route!=2) light(if(t<.31)85.0 else x+3,if(t<.31)glint else y,r)
        else when(route) {
            0 -> light(leg(.535,1.0,133.0,278.0,347.0,320.0),
                leg(.535,.792,116.0,84.0,-172.0,.0)+3*arc(.792,1.0),r)
            1 -> {
                val s=(t-.535)*14
                if(s<.92) light(133+18*s,116+57.5*s*s,r*(1-phase(.537,.59)))
                splash(148,160,(s-.84442)/1.27)
                plumeLeap(s-1.06,1.40,148.0,-48.0,160,true)
            }
            2 -> {
                val xx=arrive(.46,.64,262.0,154.0)+away(.65,1.0,.0,-191.0)
                val yy=arrive(.46,.64,136.0,116.0)+22*phase(.64,.741)-21*phase(.76,.972)
                if(t<.64) light(x+3,y,r-4*phase(.59,.64))
                else {
                    val split=phase(.64,.725)
                    light(x+3,y,1+3*split); light(xx-3,yy,1+3*split)
                }
                bird(vi,xx,yy,-1,false,call=t in .607.. .641)
            }
            else -> {
                val open=phase(.535,.592)
                val a=leg(.535,1.0,133.0,277.0,205.0,335.0)
                val b=116+4*phase(.535,.583)-25*phase(.583,.714)+11*phase(.75,.948)
                val k=(1+open*sin(sec*22)).roundToInt()
                for(d in -1..1 step 2) sprite(a+(1+4*open)*d,b-1+2*k,rays[k],-d)
                light(a,b,r*(1-open))
            }
        }
        val look=if(route==1) .74*beat(.55,.604,.642,.698) else .0
        bird(vi,x,y,tilt=.96*arc(.211,.409)+look,clip=160,
            call=t in .262.. .311 || (route!=2 && t in .52.. .557))
        splash(85,160,(t-.31)/.089)
    }

    private val oven = "......iiiiii/....iihhffhhii/...ihhhhhhhhjjii/..ihhjhhjjhhhhji/.ihhjkkkjjjhjhjji/.ihjkiiikjhhjjjji/ihhjkiiikjjhhhjji/ijhjkiiikjjjjhjji/ijjjkiiikjhjjjjki/ikjjjkkkjjjjjkkki/.ikkjjjjjjkkkkii/..iiiiiiiiiiii"
    private val log = "...ii...................ii/...iji.................iji/.iiiihiiiiiiiiiiiiiiiiihiii/ijjhjjhhhjjjjhjjhhjjhhhjjhji/ikhhjjkkkjjhhjjkkjjjjjjkjjki/.ikkkjjjjkkkjjjkkjjjjkkkki/..iiiiiiiiiiiiiiiiiiiiiii"
    private fun Stage.sprout(x: Double,y:Double,q:Double) {
        if(q<=0) return
        val top=y-12*q
        line(x,y,x,top,'m'); line(x+1,y,x+1,top,'g')
        for(d in -1..1 step 2) {
            val f=phaseAt(q,if(d<0) .19 else .41,if(d<0) .82 else 1.0)
            val h=top+if(d<0) 4 else 1
            if(f>0) {
                line(x,h,x+6*f*d,h-4*f,'i'); line(x,h-1,x+6*f*d,h-4*f-1,'g')
                line(x,h-1,x+4*f*d,h-5*f,'m'); line(x+d,h-2,x+4*f*d,h-4*f,'y')
            }
        }
    }
    private val clay="..iii/.ihfhi/ihhooji/ijhhji/.iiii"
    private fun Stage.casa() {
        val door=fork%2==1
        val slip=fork==3
        val a=pass(278.0,.50,147.0,-164.0,-31.0)
        val weight=beat(.425,.446,.582,.628)
        val squash=beat(.425,.445,.445,.473)
        val b=157+weight+1.3*squash+.75*sin((t-.5)*49)-.8*arc(.604,.67)
        val dip=beat(.463,.50,.508,.541)+if(slip) .0 else .84*beat(.541,.558,.56,.578)
        val seat=if(door)7.0 else 1.5
        val x=mix(arrive(.0,.425,-24.0,157.0),a-6,phase(.31,.425))+away(.58,1.0,.0,320.0)
        val y=mix(104-9*arc(.0,.425),b-13,phase(.145,.425))+1.4*squash+seat*dip-
            40*phase(.58,.723)+if(slip) -6*beat(.50,.549,.585,.66)+12*beat(.616,.68,.705,.81) else .0
        // The two ends of the timber support a single deck. The same local
        // coordinates carry both the landing feet and the patch downstream.
        reflect(a-5,b+2,39)
        sprite(a-10,b+3,log,1,161); sprite(a,b+3,log,1,161); sprite(a,b-2,oven)
        ripple(144,161,(t-.425)/.098)
        if(!door && t<.5) {
            line(a-4,b-13,a-2,b-11,'i'); line(a-2,b-11,a-4,b-8,'i')
            dot(a-3,b-12,'f')
        } else if(door) line(a-6,b-4,a-1,b-4,'k')
        if(t>=.50 && !slip) {
            val press=phase(.50,.556)
            val h=if(door)b-6 else b-13
            if(press<.55) sprite(a-3,h+2,clay)
            else sprite(a-3,h+2,if(door)".iiiiiii/ihffhhhji/.ikkkkki" else "..iiiii/.ihffhhji/ihhhhjjki/.ijjjki")
            if(fork==2) {
                dot(a-3,h-1,'y'); sprout(a-3,h-1,phase(.60,.74))
            }
        }
        val look=if(slip) .79*beat(.59,.64,.672,.746) else .0
        bird(joao,x,y,tilt=(if(door)dip else .0)+look,floor=b-1,
            fold=beat(.393,.442,.565,.617),clip=161,call=slip && t in .501.. .537)
        if(t<.50) sprite(x+3,y+(if(door) 2.0 else .5),clay)
        else if(slip) {
            // The wet lump skids off the front of the sill. Its lower edge
            // starts at y=154 with a flick of -32 px/s, then falls 7 px.
            val s=(t-.50)*15
            if(s<.84) sprite(144+32*s,154-32*s+57.5*s*s,clay,1,161)
            splash(167,161,(s-.72454)/1.15)
            plumeLeap(s-.94,1.35,167.0,32.0,161,false)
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
            if((i==4 || i==8) && yy<162) {
                line(xx,yy,xx+3,yy-3,'h'); dot(xx+2,yy-3,'y')
            }
            a=xx; b=yy
        }
    }
    private fun Stage.palha() {
        // Passing tension from one jaw to the other raises the taut end,
        // straightens the middle and makes the losing bird lean forward.
        val load=beat(.29,.332,.449,.50)
        val tug=load*(6*sin(sec*4)+2*sin(sec*8))
        val a=arrive(.0,.29,-46.0,103.0)+tug
        val b=arrive(.0,.29,265.0,137.0)+tug
        val h=arrive(.0,.29,98.0,120.0)+3*arc(.29,.50)
        if(t<.50) {
            val left=h+.6*tug; val right=h-.6*tug
            val ask=beat(.418,.461,.472,.50)
            straw(a,left,a+34,right+6*sin(sec*3)*(1-phase(.12,.29)),
                6*arc(.0,.29)+1+2*load-.29*abs(tug)+3*ask)
            bird(joao,a,left,tilt=max(.0,tug)*.08+.32*ask)
            bird(joao,b,right,-1,false,tilt=max(.0,-tug)*.08,call=t in .25.. .291)
            return
        }
        if(fork==2) {
            val bend=phase(.50,.655)
            val rise=phase(.674,.79)
            val left=103+6*bend; val right=137-6*bend
            val low=120+27*bend
            // The bend plants first. Only once released do the tips settle
            // to form a cradle that carries the seedling away on the current.
            val settle=phase(.68,.757)
            val c=120+away(.693,1.0,.0,149.0)
            val tip=low+12*settle
            val half=17-6*bend+5*settle
            val glint=(22*phase(.62,.669)).roundToInt()
            if(glint>1) reflect(c,161,glint)
            ripple(120,161,(t-.655)/.121)
            straw(c-half,tip,c+half,tip,1+12*(bend-settle))
            sprout(c,160.0,phase(.674,.789))
            bird(joao,left+away(.693,1.0,.0,162.0),low-50*rise,tilt=bend*(1-rise),clip=161)
            bird(joao,right-away(.693,1.0,.0,161.0),low-22*rise,-1,false,tilt=bend*(1-rise),clip=161)
            return
        }
        val split=fork==0
        val concede=fork==1
        val kick=if(split) 10*throwArc(.50,.627) else .0
        val x=103+away(.50,1.0,.0,179.0)-kick
        val xx=137-away(.50,1.0,.0,183.0)+kick
        val y=when {
            split -> 120-22*throwArc(.50,.996)
            concede -> 120+4*beat(.5,.54,.548,.583)-24*beat(.546,.68,.76,.965)
            else -> 120-18*beat(.50,.63,.75,.96)
        }
        val yy=when {
            split -> 120+17*throwArc(.50,.993)
            concede -> 120+16*beat(.50,.623,.722,.95)
            else -> 120+8*beat(.543,.618,.70,.96)
        }
        when {
            split -> {
                val q=phase(.50,.581); val whip=sin(15*sec)*arc(.50,.707)
                straw(x,y,x+17-6*q,y-12*q+3*whip,1.0)
                straw(xx-17+5*q,yy+12*q-3*whip,xx,yy,1.0)
            }
            concede -> {
                val pull=phase(.50,.585)
                straw(xx-34+3*pull,yy+9*pull+2*arc(.55,.83),xx,yy,1+3*pull)
            }
            else -> {
                // Free fall with drag, then flotation. The raft sinks a pixel
                // under the passenger before buoyancy restores the waterline.
                val s=(t-.50)*12
                val hit=1.427864
                val c=120+leg(.50,.619,.0,12.0,.0,156.0)+13*max(.0,s-hit)+away(.702,1.0,.0,82.0)
                val ride=beat(.711,.727,.73,.759)
                val cy=120+plumeDrop(min(s,hit),.30)+arc(.619,.659)+ride
                val width=(29*phase(.59,.635)).roundToInt()
                if(width>1) reflect(c,161,width)
                ripple(132,161,(s-hit)/1.29)
                straw(c-17,cy,c+17,cy,1.0)
                if(t>=.552) {
                    val land=phase(.552,.711)
                    val bx=mix(258.0,c,land)
                    val by=mix(140+4*sin(sec*6),cy-2,phase(.59,.711))
                    casaca(bx,by,-1,t<.718)
                }
            }
        }
        bird(joao,x,y,tilt=if(concede) .55*beat(.50,.539,.546,.589) else .0,
            call=!split && t<.534)
        bird(joao,xx,yy,-1,false,call=!split && !concede && t<.534)
    }
    // The snail draws its eyes and foot *into* the oven, never below the path.
    private fun Stage.plumeSnail(x:Double,y:Double,hide:Double,air:Double) {
        val foot=1-hide
        val wave=sin(x*PI/5)*foot*(1-air)
        val tail=x-10*foot+wave
        val chin=x+(12-air)*foot
        line(tail,y,chin-2*foot,y,'i')
        line(tail,y-1,chin,y-1,'m')
        line(tail+foot,y-2,chin,y-2,'g')
        line(tail+2*foot,y-3,chin,y-3,'i')
        for(i in -2..1) dot(x+(i*4+wave)*foot,y-1,'t')
        val head=y-4-3*foot+wave*.6
        line(x+6*foot,y-3,chin,head+2,'m')
        line(x+6*foot,y-4,chin,head+1,'g')
        sprite(chin,head+4,".iii/iggyi/itggi/ittmi/imi")
        for(d in -1..1 step 2) {
            val tip=chin+d*2*foot+foot*(1+.65*wave)
            val top=head-(3+air+d*.5)*foot
            line(chin+d,head+1,tip,top,'m')
            if(foot>.28) sprite(tip,top+1,".i/iwi/.i")
        }
    }
    // Cached rotations keep the snail's door on the same side of the rolling shell.
    private val tumble = List(32) { frame ->
        val rows=oven.split('/')
        val a=frame*PI/16; val c=cos(a); val s=sin(a)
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
    private val plumeRadius=tread.average()+.5
    private fun Stage.caracol() {
        val route=fork
        val x=pass(-27.0,.60,139.0,183.0,286.0)
        val lift=if(route==2) phase(.567,.768) else .0
        val roll=if(route==3) phase(.493,.589) else .0
        val ride=if(route==0) beat(.465,.571,.743,.807) else .0
        val seat=if(route==0) beat(.571,.586,.589,.617) else .0
        val y=150-lift*(30+1.35*sin(sec*15-.9))
        val h=y-4+4*roll+seat
        val shade=(20*(1-phaseAt(150-y,.0,21.0))).roundToInt()
        if(shade>1) shadow(x,150,shade)
        if(route==2 && t>.48) {
            val open=phase(.48,.563)
            val stroke=sin(sec*15)
            val k=(6+5*open*(.3*stroke+1.4*asin(stroke)/PI)).roundToInt()
            // The roots grow out from behind the shell; the door stays in front.
            for(d in -1..1 step 2) sprite(x+(2+8*open)*d,h-8+bases[k],joao.wing[k],-d,150)
        }
        if(roll<1) plumeSnail(x,y,roll,lift)
        if(roll<1 || x<=139) sprite(x,h,oven) else {
            val n=((x-139)*tumble.size/(2*PI*plumeRadius)).roundToInt()%tumble.size
            sprite(x,159-tread[n],tumble[n],1,150)
        }
        if(route==1 && t>.474) {
            // A bill in the dark, then a head behind the sill, then wings.
            val peek=phase(.474,.535)
            val fly=phase(.535,.697)
            val cx=x-3-13*fly
            val cy=h+4-7*peek-26*fly+2*fly*sin(sec*7)
            if(peek<.51) { dot(x-3,h-6,'w'); dot(x-2,h-5,'y') }
            if(t<.535) sprite(cx,cy-1,chick,1,(h-4).roundToInt())
            else young(cx,cy,fly=true)
        }
        val inspect=beat(.158,.304,.344,.456)
        val approach=phase(.378,.571)
        val lead=when(route) {
            0 -> 28*phase(.763,.968)
            2 -> 24*phase(.516,.716)
            else -> 17*phase(.526,.713)+13*phase(.752,.983)
        }
        val a=x-23+14*beat(.078,.236,.342,.494)+34*approach+lead
        val high=when(route) {
            1 -> 13*phase(.488,.672)
            2 -> 25*phase(.476,.673)
            3 -> 10*phase(.572,.665)+8*phase(.734,.865)
            else -> 19*phase(.718,.819)
        }
        val hover=115+4*sin(sec*2)-high
        val b=mix(mix(hover,137.0,inspect),h-23+2*seat,ride)
        val glance=if(route==3) .81*beat(.506,.606,.663,.728) else .0
        bird(joao,a,b,tilt=.78*inspect+glance,floor=if(ride>0) h-11 else null,
            fold=if(route==0) beat(.543,.588,.728,.781) else .0,
            call=t in .302.. .338 || (route==1 && t in .55.. .578))
    }

    private val cup=".ii...ii/irri.iarri/ifryyyrrri/.iarorarri/..iiaaii/....ii"
    // 20 px de altura na pista / 1,70 m. Tempos dos voos livres em segundos.
    private const val SHORE_HALF_G = 57.6
    private fun shoreLift(age:Double, duration:Double) =
        if(age<=0 || age>=duration) .0 else SHORE_HALF_G*age*(duration-age)

    // A raiz não corre com a ave. O talo cede na ponta, a folha nasce no nó
    // e a coroa passa atrás da linha d’água tanto na subida quanto na volta.
    private fun Stage.springStem(root:Double, x:Double, y:Double, show:Double, flower:String) {
        if(show<=0) return
        val surface=phaseAt(show,.0,.35)
        val mirror=(9*phaseAt(show,.10,.46)).roundToInt()
        if(mirror>0) reflect(root,161,mirror)
        sprite(root,162+6*(1-surface),pad,1,161)
        if(y<160) {
            val w=phaseAt(160-y,.0,23.0)
            val ax=mix(root,x,.34)+2*w*sin(sec*1.8+root)
            val ay=mix(160.0,y,.48)
            line(root,160,ax,ay,'i'); line(ax,ay,x,y,'i')
            line(root+1,160,ax+1,ay,'g'); line(ax+1,ay,x+1,y,'g')
            if(w>.35) sprite(ax+3,ay+1,if(w<.88)"..iii/igmi/imi" else leaf,1,161)
        }
        sprite(x,y+4,flower,1,161)
    }

    private fun Stage.nectar() {
        val other=fork==1
        val share=fork==2
        val perch=fork==3
        val sip=when(fork) {
            0 -> beat(.518,.597,.654,.709)
            1 -> beat(.580,.655,.714,.757)
            2 -> beat(.490,.570,.655,.709)
            else -> .0
        }
        val drink=if(other) .0 else sip
        val stay=beat(.19,.258,.462,.50)
        val grow=beat(.015,.220,.756,.917)
        val root=128.0
        val cx=root+2*sin(sec*1.8)*grow-2*drink
        val h=mix(167.0,117.0,grow)+2*stay+3*drink+(if(other) 2*beat(.46,.50,.682,.716) else .0)
        springStem(root,cx,h,grow,cup)
        ripple(root,161,(t-.058)/.092)
        val next=if(other) beat(.46,.595,.79,.96) else .0
        val nx=174.0-2*sip
        val ny=167-60*next+3*sip
        if(other) {
            springStem(174.0,nx,ny,next,if(next<.8) cup else bloom)
            ripple(174,161,(t-.488)/.095)
        }
        // Recuo ao ver a ocupante. Só avança de novo depois da decisão.
        val choose=if(other) phase(.46,.64) else .0
        val offer=if(perch) beat(.465,.565,.70,.79) else .0
        val hover=arrive(.0,.327,-24.0,112.0)-10*beat(.315,.39,.475,.556)
        val reach=hover+49*choose+5*offer
        val high=arrive(.0,.320,97.0,113.0)-5*arc(.33,.46)+bob()-13*offer-
            if(other) 13*choose+14*throwArc(.46,.64) else 8*arc(.465,.562)
        val x=mix(reach,(if(other) nx else cx)-2,sip)+away(.713,1.0,.0,159.0)
        val y=mix(high,(if(other) ny else h)+1,sip)-20*phase(.727,.92)
        bird(flor,x,y,tilt=.65*sip)
        val seat=if(perch) phase(.48,.585) else .0
        val visit=if(share) phase(.46,.542) else .0
        val leave=when(fork) { 0 -> .463; 3 -> .698; else -> .688 }
        val out=phase(leave,leave+.115)
        val at=mix(arrive(.0,.252,259.0,root)+cx-root,cx+4,visit)
        val sy=mix(arrive(.0,.252,91.0,115.0),h-4,phase(.212,.252))-9*arc(.11,.25)
        val release=phase(leave,leave+.064)
        val bx=mix(mix(at,x-2,seat),if(perch) 115.0 else 130.0,release)+
            away(leave,leave+.262,.0,if(perch) -147.0 else 135.0)
        val by=mix(mix(sy,y-3,seat),if(perch) 98.0 else 113.0,release)-
            (if(share) 8*arc(.46,.542) else if(perch) 12*arc(.46,.585) else .0)-
            out*14+out*3*sin(sec*5)
        val turn=(perch && seat>.3) || (share && visit>.5 && release<.4)
        bug(bx,by+visit*(1-release),if(turn) -1 else 1,true,
            rest=t in .254.. .46 || (t<leave && (visit==1.0 || seat==1.0 || other)))
    }

    private val tipCup=".....ii/...iiri/..iryfi/.iiryri/iiirrrai/iraaii/.iii"
    private val dewPearl=".ii/ilwi/ili/.i"
    private fun Stage.orvalho() {
        val caught=4.51
        val shed=caught-sqrt(18/SHORE_HALF_G)
        val curl=phaseAt(sec,shed-.86,shed)-phaseAt(sec,shed+.20,shed+1.18)
        val grow=beat(.0,.202,.747,.932)
        val refill=if(fork==3) beat(.49,.594,.638,.704) else .0
        val stemX=144-8*curl-3*refill
        val py=168-66*grow+33*beat(.362,.546,.73,.90)+2*refill
        springStem(144.0,stemX,py,grow,if(curl>.51) tipCup else cup)
        ripple(144,161,(t-.043)/.096)
        // The bill gets UNDER the bead. It gives a little on impact, not before.
        val giveWay=beat(.41,.424,.43,.469)
        val back=if(fork==0) beat(.51,.658,.677,.81) else .0
        val x=mix(arrive(.0,.403,-24.0,118.0),stemX-2,refill)-28*back+
            away(.656,1.0,.0,158.0)
        val y=mix(arrive(.0,.395,98.0,124.0)+2*giveWay-4*arc(.291,.39),py-1,refill)-when(fork) {
            0 -> 30*phase(.537,.705)
            2 -> 28*phase(.655,.768)
            3 -> 27*phase(.677,.814)
            else -> -7*arc(.510,.643)+23*phase(.653,.832)
        }
        bird(flor,x,y,tilt=.36*giveWay+.52*refill+(if(fork==1) .6*arc(.510,.643) else .0))
        if(sec<shed) {
            val roll=((sec-shed+.32)/.32).coerceIn(.0,1.0)
            sprite(stemX-4*roll,py-1+5*roll,drop,1,161)
        } else if(sec<caught) {
            val dt=sec-shed
            sprite(132-14*dt/(caught-shed),106+SHORE_HALF_G*dt*dt,drop)
        } else when(fork) {
            0 -> {
                val swallow=phase(.49,.565)
                if(swallow<1) sprite(x-10*swallow,y+swallow*3,if(swallow<.36) drop else dewPearl)
                else if(t<.594) dot(x-10,y+2,'l')
            }
            1 -> {
                val dt=sec-5.555
                val hit=sqrt(37/SHORE_HALF_G)
                if(dt<0) sprite(x,y,drop)
                else if(dt<hit+.08) sprite(118,124+SHORE_HALF_G*dt*dt,drop,1,161)
                splash(118,161,(dt-hit)/1.25)
            }
            2 -> {
                // Both tips touch opposite sides while the weight changes hands.
                val a=arrive(.459,.613,265.0,120.0)+away(.662,.974,.0,-163.0)
                val b=arrive(.459,.613,100.0,124.0)+2*arc(.626,.675)+13*arc(.667,.97)
                bird(flor,a,b,-1,false,tilt=.26*arc(.615,.675))
                val give=phase(.614,.652)
                sprite(mix(x,a,give),mix(y,b,give)+2*arc(.614,.652),drop)
            }
            else -> {
                val put=phase(.594,.632)
                sprite(mix(x,stemX,put),mix(y,py-1,put),drop,1,161)
            }
        }
    }

    private fun Stage.gardenWing(x:Double,y:Double,w:Double) {
        val stroke=sin(sec*17+x*.033)
        for(d in -1..1 step 2) {
            val wide=w>.35 && stroke>-.46
            sprite(x+d*w*(if(wide) 3 else 1),y,if(wide) "..ii/.ivwi/ivvpi/ivpi/ipii/.ii" else "ii/ivi/ipi/ii",d)
        }
        line(x,y-3,x,y+1,'i')
    }

    private fun Stage.calice() {
        val lift=fork==1
        val touch=.452
        val step=.126
        val press=beat(.540,.582,.594,.625)
        val rise=phase(.606,.722)
        val perch=if(lift) beat(.47,.569,.732,.810) else .0
        val ledge=123.0+2*press-18*rise
        val first=phase(.464,.578)
        val second=phase(.590,.704)
        val x=arrive(.0,.30,-24.0,88.0)+
            (if(lift) 13*phase(.464,.565) else 32*(first+second))+
            (if(lift) away(.732,1.0,.0,173.0) else leg(.709,1.0,.0,129.0,206.0,506.0))
        val dip=arc(.253,.353)
        // The first tap reaches the surface at speed. The next two are on petals.
        val climb=if(t<.30) leg(.0,.30,102.0,161.0,38.0,325.0)
            else leg(.30,.452,161.0,126.0,-225.0,.0)-10*throwArc(.30,.452)
        val fly=if(lift) climb-18*phase(.453,.532)-24*phase(.613,.728) else climb-
            9*(first+second)-11*(throwArc(.464,.578)+throwArc(.590,.704))
        val y=mix(fly,ledge-11,perch)-
            (if(lift) .0 else 14*phase(.714,.809))+3*arc(.83,.99)
        splash(88,161,(sec-4.5)/1.32)
        for(i in 0..2) {
            if(lift && i>0) break
            val hit=touch+step*i
            val start=hit-.128
            val end=if(fork==3) .850 else .781+.029*i
            val grow=beat(start,hit-.012,end,end+.128)
            if(t<start) continue
            val xx=88.0+32*i
            val center=126.0-9*i
            val under=if(lift) 2*press-18*rise else .0
            val tap=beat(hit,hit+.012,hit+.017,hit+.042)
            val h=mix(168.0,center+under+2*tap,grow)
            val launch=.803+.020*(2-i)
            val wings=if(fork==3) phase(launch-.024,launch+.015) else .0
            val go=if(fork==3) phase(launch,launch+.046) else .0
            val flower=when {
                wings>0 -> "..iii/igmgmi/.imii"
                grow<.62 -> ".ii/irri/irai/.ii"
                grow<.92 || t<hit+.009 -> cup
                else -> bloom
            }
            springStem(xx,xx,h,grow,flower)
            if(i>0) ripple(xx,161,(t-start-.024)/.083)
            if(lift) {
                val w=phase(.47,.552)*grow
                if(w>0) for(d in -1..1 step 2) sprite(xx+9*d*w,h+5-4*w,cup,d,161)
            }
            if(wings>0) {
                // Detach the original corolla; leave only the calyx on its stem.
                val run=away(launch,.993,.0,1.0)
                val bx=xx+(263-xx)*run
                val by=mix(h,center,go)-11*go+2*go*sin(sec*7+i)
                val joint=by+1+3*wings*sin(sec*12+i)
                for(d in -1..1 step 2) {
                    // The short petiole joins the INNER end of the leaf to the seed.
                    val hinge=bx+5*d*wings
                    line(bx,by,hinge,joint,'m')
                    sprite(hinge+4*d,joint,leaf,d)
                }
                sprite(bx,by+4,bloom)
            }
            if(fork==2 && t>=hit+.067) {
                val hatch=hit+.067
                val w=phase(hatch,hatch+.043)
                val bx=xx+away(hatch,.957+.018*i,.0,-xx-17)
                val by=center-1-19*w+4*w*sin(sec*6+i)
                gardenWing(bx,by,w)
            }
        }
        bird(flor,x,y,tilt=dip,floor=if(lift && t>.53 && t<.818) ledge else null,
            fold=if(lift) beat(.538,.579,.723,.761) else .0,clip=161)
        if(lift && perch>.8) sprite(88,ledge+3,"ii.......ii/irii...iiri/.iiaaaaaii/...iiiii")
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
    // Same stripe phase under compression; the bottom row stays on the track.
    private val flatRolls=rolls.map { spin ->
        val rows=spin.split('/')
        (0..6).joinToString("/") { j -> buildString {
            val row=rows[(j*8.0/6).roundToInt()]
            for(i in 0..10) append(row[(i*.8).roundToInt()])
        }}
    }

    private fun Stage.jump(x:Double,lift:Double,speed:Double,peck:Double=.0) {
        if(lift<=0) walk(quero,x,speed,peck)
        else {
            shadow(x-11,150,(14-.31*lift).roundToInt().coerceAtLeast(5))
            bird(quero,x,134-lift,floor=150.0,pace=speed,fold=1-phaseAt(lift,.0,9.0))
        }
    }

    private fun shoreBrace(age:Double,duration:Double):Double {
        val dt=if(age<0) age+.26 else age-duration
        return if(dt<0 || dt>.26) .0 else sin(PI*dt/.26)
    }

    // Let the knees shorten before the body, with a single free leg for a kick.
    private fun Stage.shoreChick(x:Double,lift:Double,pace:Double,bend:Double,kick:Double=.0,ride:Boolean=false) {
        val sole=150-lift
        val crouch=if(bend>.68) 2 else if(bend>.25) 1 else 0
        val fly=lift>2 && !ride
        if(!ride) shadow(x,150,if(fly) 5 else 8)
        if(fly) {
            young(x,sole,fly=true)
            return
        }
        for(side in -1..1 step 2) {
            if(kick>0 && side==1) {
                line(x+1,sole-2,x+1+3*kick,sole-2*kick,'i')
                line(x+1+3*kick,sole-2*kick,x+3+3*kick,sole-3*kick,'i')
                dot(x+2+3*kick,sole-2*kick,'h')
            } else foot(x,sole.roundToInt()-3+crouch,sole.roundToInt(),1,side,8.0,pace,false)
        }
        val plum=when(crouch) {
            2 -> "..iii/.ihffhi/ihjhiiyi/ijjhhfii/.ikkkki"
            1 -> "..iiii/.ihffhi/.ihfiiyi/ihjhhfii/ijjjhfi/.ikkki"
            else -> chick
        }
        sprite(x,sole-1,plum)
    }

    // Constant acceleration between collisions. The next release keeps 67%
    // of the vertical speed; roll when the next peak is less than half a cell.
    private fun Stage.rebound(xx:Double,age:Double,first:Double) {
        var dt=age
        var flight=first
        while(flight>.185 && dt>=flight) {
            dt-=flight
            flight*=.67
        }
        val height=if(flight>.185) shoreLift(dt,flight) else .0
        val squash=flight>.35 && dt<.032
        val frames=if(squash) flatRolls else rolls
        shadow(xx,150,if(squash) 11 else max(3,(9-height*.16).roundToInt()))
        // Recover the shape during release, without pinning the ball to the
        // ground for an extra frame of flight (especially the chick's kick).
        sprite(xx,150-height,frames[(xx*2/PI).roundToInt() and 15])
    }

    private fun Stage.bola() {
        val skip=fork%2==1
        val kickAt=6.0+34.0/22.0
        val adultAge=sec-5.68
        val youngAge=sec-7.14
        val jumpTime=1.36
        val over=if(skip) phaseAt(sec,5.54,7.20) else .0
        val start=if(skip) .702 else .558
        val x=arrive(.0,.50,-22.0,120.0)+23*over+away(start,1.0,.0,if(skip) 150.0 else 166.0)
        val c=arrive(.0,.49,-49.0,80.0)+(if(fork==1) 14*phaseAt(sec,7.01,8.39) else .0)+
            away(if(skip) .677 else .604,1.0,.0,if(fork==1) 156.0 else 170.0)
        val neck=if(skip) .33*shoreBrace(adultAge,jumpTime)+
            (if(fork==3) .40*beat(.666,.710,.737,.765) else .0) else
            .24*beat(.380,.425,.431,.46)+beat(.462,.500,.502,.541)
        val pace=1-beat(.420,.5,start,start+.059)
        jump(x,if(skip) shoreLift(adultAge,jumpTime) else .0,pace,neck)
        val kick=if(fork==3) phaseAt(sec,kickAt-.14,kickAt)-phaseAt(sec,kickAt+.08,kickAt+.27) else .0
        val bend=when(fork) {
            1 -> shoreBrace(youngAge,1.12)
            3 -> beat(.584,.606,.611,.626)+.62*beat(.631,.645,.650,.670)
            else -> beat(.456,.493,.510,.56)
        }
        shoreChick(c,if(fork==1) shoreLift(youngAge,1.12) else .0,
            1-beat(.403,.49,if(skip) .677 else .604,if(skip) .72 else .664),bend,kick)

        // x=124 puts the left edge on the parent's bill at 6 s. If it passes,
        // that same edge reaches the outstretched toe (x=86) at kickAt.
        val dt=sec-6.0
        when {
            dt<0 -> rebound(leg(.0,.50,254.0,124.0,-256.0,-264.0),sec,1.20)
            fork==0 -> rebound(124+29*dt-.82*dt*dt,dt,1.42)
            fork==2 -> {
                val flight=.90
                val wet=dt-flight
                val xx:Double
                val yy:Double
                if(wet<0) {
                    xx=124+33*dt/flight
                    yy=150+11*dt/flight-shoreLift(dt,flight)
                    shadow(xx,150+11*dt/flight,7)
                } else {
                    // Buoyancy arrests the plunge. The ball leaves on its wake.
                    xx=157+15*wet+14*(1-exp(-1.7*wet))
                    yy=165+(-4*cos(10*wet)+4.9*sin(10*wet))*exp(-2.9*wet)+.8*sin(wet*4)
                    reflect(xx,161,7)
                    splash(157,161,wet/1.28)
                }
                val frames=if(dt<.032) flatRolls else rolls
                sprite(xx,yy,frames[(xx*2/PI).roundToInt() and 15],1,161)
            }
            fork==3 && sec>=kickAt -> rebound(90+48*(sec-kickAt),sec-kickAt,1.56)
            else -> rebound(124-22*dt,dt,.0)
        }
    }

    private val crab="..i..i/.iwi.iwi/.iiiiiii/irrooorri/.iaaaaai/..iiiii"
    private val shell="..iii/.irfri/ifhfhfi/.ihjhi/..iii"
    private fun Stage.pinca() {
        val snatch=fork==1
        val vault=fork==2
        val keep=fork==3
        val tug=if(snatch) phase(.514,.60) else .0
        val liftAge=sec-6.33
        val lift=if(vault) shoreLift(liftAge,1.44) else .0
        val go=if(snatch) .698 else .654
        val x=arrive(.0,.42,-26.0,119.0)-12*tug+(if(vault) 18*phase(.52,.66) else .0)+
            away(go,1.0,.0,if(snatch) 169.0 else 158.0)
        val peck=when(fork) {
            0 -> beat(.393,.493,.515,.557)+.57*beat(.57,.642,.662,.701)
            1 -> phase(.393,.493)-.875*tug-.125*phase(.612,.642)+.4*arc(.63,.70)
            2 -> beat(.393,.493,.499,.528)+.28*shoreBrace(liftAge,1.44)
            else -> beat(.393,.493,.564,.628)
        }
        val pace=1-beat(.369,.42,go,go+.066)+(if(snatch) beat(.514,.535,.579,.60) else .0)
        val bob=abs(sin(2*PI*x/18))*pace
        jump(x,lift,pace,peck)

        // The open claw leads the emergence. A closing grip stays on the bill
        // through the pull; once released the crab drops back onto its feet.
        val land=if(snatch) .704 else .562
        val retreat=fork==0 || snatch
        val dive=if(retreat) max(.0,sec-land*12) else .0
        val free=if(snatch) max(.0,sec-7.26) else .0
        val a=arrive(.194,.475,159.0,126.0)-12*tug+when(fork) {
            0 -> leg(.515,land,.0,11.0,.0,372.0)+31*dive
            1 -> leg(.605,land,.0,18.0,.0,372.0)+31*dive
            2 -> leg(.53,.96,.0,-153.0,-283.0,-333.0)
            else -> away(.502,.939,.0,142.0)
        }
        val fly=.86
        val emerge=if(t<.173) leg(.099,.173,173.0,167.0,.0,-122.0)
            else leg(.173,.338,167.0,150.0,-122.0,.0)
        val b=emerge-max(.0,10.5*tug-SHORE_HALF_G*free*free)+
            (if(retreat) 11*dive/fly-SHORE_HALF_G*dive*(fly-dive) else .0)
        ripple(159,161,(t-.173)/.132)
        if(retreat) splash((if(snatch) 132 else 137)+31*fly,161,(dive-fly)/1.23)
        if(b<=150 && dive<fly) shadow(a,150+11*dive/fly,if(b<148) 8 else 13)
        if(b<171) {
            val wave=2*phase(.19,.24)
            val planted=phaseAt(b,147.0,150.0)*(1-phaseAt(b,150.0,155.0))
            val step=sin((a-126)*PI/4)
            for(d in -1..1 step 2) {
                if(b<=161) for(k in 0..1) {
                    val stride=(if(k==0) step else -step)*d*planted
                    line(a+3*d,b-3+k,a+(7-k)*d+stride,b-max(.0,stride*2),'i')
                }
                val pinch=d<0 && snatch && t in .50.. .605
                val lock=if(d<0) beat(.344,.456,.606,.657) else .0
                val show=if(d>0) 3*beat(.397,.493,.518,.594) else .0
                val tip=b-4+wave*sin(sec*7+d)*(1-lock)-show-(if(pinch) bob else .0)
                if(b-3<=161 || tip<=161) line(a+3*d,min(161.0,b-3),a+7*d,min(161.0,tip),'a')
                sprite(a+7*d,tip+1,if(pinch)".ii/irri/iai/.i" else "i..i/iri.i/irri/.ii",d,161)
            }
            sprite(a,b-1,crab,1,161)
        }
        if(fork%2==1) {
            val dt=sec-6.0
            if(dt<0) sprite(a-7,b-2+2*phase(.19,.24)*sin(sec*7-1)*(1-beat(.344,.456,.606,.657)),shell,1,161)
            else if(keep) {
                // A short fall to the path, then the bill closes on the upper rim.
                val floor=min(150.0,148+SHORE_HALF_G*dt*dt)
                sprite(x,floor-12*(1-peck)-bob,shell)
            } else {
                val hit=sqrt(13/SHORE_HALF_G)
                if(dt<hit+.11) sprite(119+31*dt,148+SHORE_HALF_G*dt*dt,shell,1,161)
                ripple(119+31*hit,161,(dt-hit)/1.19)
            }
        }
    }

    private val schoolFlat="...iiiiiii/iiiggggggii/iggyyfgmmi/.iimmmiii"
    private val schoolEdge="...iii/..iggi/..igmi/.igymi/.igfmi/igymi/igmi/imi/ii"
    private fun Stage.escola() {
        val back=fork==1
        val surf=fork==2
        val duck=fork==3
        val lesson=sec-3.24
        val repeat=sec-7.80
        val take=1.26
        val free=(7.80+take*.5)/13
        val first=shoreLift(lesson,1.32)
        val again=if(back) shoreLift(repeat,take) else .0
        val leave=if(back) .657 else .568
        val x=leg(.0,.30,-19.0,141.0,460.0,260.0)+leg(.30,.435,.0,17.0,260.0,.0)-
            (if(back) 40*phase(.458,.590) else .0)+away(leave,1.0,.0,if(back) 178.0 else 135.0)
        val pace=1-beat(.388,.435,leave,leave+.060)+(if(back) beat(.458,.475,.575,.590) else .0)
        val bend=.38*shoreBrace(lesson,1.32)+.30*beat(.43,.458,.473,.506)+
            (if(back) .34*shoreBrace(repeat,take) else .0)
        if(again>0) {
            // For this jump the toes do not tuck up. Heel = x-13, sole = 150-h.
            shadow(x-11,150,10)
            bird(quero,x,134-again,floor=150-again,fold=1-phaseAt(again,.0,8.0))
        } else jump(x,first,pace,bend)

        val enter=arrive(.0,.425,-55.0,76.0)
        val trial=sec-7.78
        val walkOut=if(duck) .698 else .683
        val c=if(surf) enter+24*phase(.470,.566)+away(.584,1.0,.0,151.0)
            else enter+(if(fork==0) 18*phase(.58,.71) else .0)+away(walkOut,1.0,.0,if(fork==0) 158.0 else 175.0)
        val roll=leg(.0,.30,260.0,130.0,-488.0,-290.0)+leg(.30,.42,.0,-25.0,-290.0,.0)
        val a=roll+when(fork) {
            1 -> leg(free,.956,.0,-130.0,.0,-370.0)
            2 -> -5*phase(.534,.566)+away(.584,1.0,.0,151.0)+19*phase(.850,.954)
            else -> leg(.49,.96,.0,-127.0,.0,-320.0)
        }
        // A rolling edge flicks up in the gusts. Unfurled, the broad side
        // planes down slowly; the passenger and its support share ONE height.
        val wind=beat(.582,.679,.694,.848)
        val skid=shoreLift(sec-.30,.80)+shoreLift(sec-1.33,.63)+shoreLift(sec-2.22,.54)+
            shoreLift(sec-3.53,.48)
        val h=skid+when(fork) {
            1 -> if(t<free) again else SHORE_HALF_G*take*take*.25*(1-phase(free,.853))+
                2*arc(free,.853)*sin((t-free)*64)
            2 -> wind*(30+2*sin(sec*5))
            3 -> beat(.568,.653,.687,.805)*(19+2*sin(sec*9))
            else -> .0
        }
        val seat=if(surf) beat(.524,.565,.849,.889) else .0
        val turn=((105-a)/5).roundToInt() and 7
        val flat=seat>.18 || (back && t in .577.. .686)
        val shape=when {
            flat || turn%4==0 -> schoolFlat
            turn%4==2 -> schoolEdge
            else -> leaf
        }
        shadow(a,150,if(h>6) 5 else 9)
        sprite(a,150-h,shape,if(flat || turn%4<2) 1 else -1)
        val prep=beat(.327,.37,.40,.426)+when(fork) {
            0 -> shoreBrace(trial,1.18)
            1 -> beat(.558,.594,.61,.655)
            2 -> .77*beat(.54,.588,.613,.668)+beat(.803,.842,.85,.882)
            else -> beat(.582,.631,.696,.738)
        }
        val high=if(surf) h*seat+3*seat else if(fork==0) shoreLift(trial,1.18) else .0
        val run=1-beat(.376,.425,walkOut,walkOut+.05)+when(fork) {
            0 -> beat(.58,.60,.67,.683)
            2 -> beat(.47,.49,.532,.56)-beat(walkOut,walkOut+.05,.853,.894)
            else -> .0
        }
        shoreChick(c,high,run,prep,ride=seat>0)
    }

    private fun Stage.painco() {
        val pass=fork==0
        val split=fork==1
        val chase=fork==2
        val slip=fork==3
        val push=if(pass)beat(.49,.548,.556,.615) else .0
        val pull=if(split)phase(.517,.578) else .0
        val toss=if(slip)arc(.512,.576) else .0
        val ax=arrive(.0,.395,-25.0,117.0)+4*push-4*pull+
            (if(split)beat(.48,.516,.519,.552) else .0)
        val bx=arrive(.0,.41,263.0,if(variant%2==0)125.0 else 121.0)-
            (if(split)beat(.48,.516,.519,.552) else .0)+4*pull
        val left=beat(.408,.487,if(pass).552 else .515,if(pass).616 else .585)
        val right=when {
            pass -> beat(.471,.546,.563,.632)
            chase -> beat(.47,.548,.558,.606)
            else -> beat(.43,.49,.515,.588)
        }
        val take=if(chase).584 else .683
        val start=if(chase).697 else .733
        val fly=phase(take,take+.168)
        val stepA=1-phase(.358,.395)
        val stepB=1-phase(.374,.41)
        val liftA=ax+away(take,1.0,.0,169.0)
        val liftB=if(chase)bx+20+away(start,1.0,.0,136.0) else bx-away(start,1.0,.0,169.0)
        val ay=139+8*left-stepA*abs(sin(2*PI*ax/13))-3*toss+
            2*arc(take-.04,take)-45*fly-5*arc(.79,1.0)
        val by=139+8*right-stepB*abs(sin(2*PI*bx/13))+
            (if(slip)2*arc(.517,.58) else .0)+2*arc(start-.04,start)-
            (if(chase)33 else 24)*phase(start,start+.162)

        // The shell rolls ahead of the second walker. Each successive hop
        // loses normal speed; rotation is indexed by horizontal travel.
        if(t<.49) {
            val sx=arrive(.0,.378,250.0,119.0)
            val h=8.5*throwArc(.0,.064)+3.8*throwArc(.064,.107)+1.6*throwArc(.107,.135)
            shadow(sx,150,if(h>3)3 else 5)
            sprite(sx,150-h,if((sx.roundToInt()-119)/4%2==0)nut else "..ii/.iyhi/iyfji/ioyi/.ii")
        } else when(fork) {
            0 -> if(t<.674) {
                val eat=phase(.625,.674)
                val carry=phase(.541,.562)
                sprite(mix(119+4*push,bx-2+6*eat,carry),mix(150.0,by+3+eat,carry),nut)
            }
            1 -> if(t<.517) sprite(119,150,nut) else {
                val bite=phase(.594,.64)
                if(bite<1) {
                    sprite(ax+1-5*bite,ay+2,".ii/iyi/ii")
                    sprite(bx-1+5*bite,by+2,".ii/iyi/ii",-1)
                }
            }
            2 -> sprite(liftA+2,ay+3,nut)
            3 -> if(t<.512) sprite(119,150,nut) else {
                val u=linear(.512,.612)
                p3Leap(.594,.682,164.0,120.0,16.0)
                val bite=phase(.612,.639)
                if(t<.639) {
                    val px=linear(.594,.682)
                    val gx=if(t<.612)119+32*u else 164-44*px-4+4*bite
                    val gy=if(t<.612)150+5.587*u-20*throwArc(.512,.612) else 166-64*px*(1-px)
                    if(bite<.53) sprite(gx,gy,nut,1,161) else sprite(gx,gy-1,".i/iyi/.i",1,161)
                }
            }
        }
        bird(peri,liftA,ay,tilt=left,floor=150.0,pace=stepA,fold=1-phase(take-.031,take+.018),
            call=(split && t in .578.. .619) || (slip && t in .535.. .614))
        // Pivot on the same pair of toes. The leader clears the other
        // bird vertically before the two bodies overlap in projection.
        if(chase && t in .627.. .677) {
            val turn=phase(.627,.677)
            val c=bx+10; val h=by+arc(.627,.677)
            shadow(c,150,13)
            for(d in -1..1 step 2) {
                line(c+2*d,h+5,c+2*d,150,'i'); line(c+2*d,150,c+4*d,150,'i')
                sprite(c+4*d,h+5,peri.fold,-d)
            }
            sprite(c,h+7,peri.back)
            sprite(c-4+8*turn,h+3,"..iiiii/.iggyygi/iggyyyggi/itwwgwwti/igiiiyiig/itgyoygti/.ittotti/..iitii")
        } else {
            val turned=chase && t>.677
            bird(peri,if(chase && !turned)bx else liftB,by,if(turned)1 else -1,false,
                tilt=right,floor=150.0,pace=stepB,fold=1-phase(start-.028,start+.027),
                call=(pass && t in .611.. .65) || (chase && t in .586.. .62) || (split && t in .58.. .62))
        }
    }

    // With y measured at the foot of a sprite, the TOP fin breaks the
    // surface at 166. The belly touches down earlier; the wake stays there.
    private fun Stage.p3Leap(a:Double,b:Double,from:Double,to:Double,height:Double) {
        val u=linear(a,b)
        val x=mix(from,to,u)
        val y=166-4*height*u*(1-u)
        val wet=.5+.5*sqrt(1-5/height)
        val hit=mix(a,b,wet)
        // The tail pushes on the surface just before the fin clears it.
        // Start the ring at that thrust, a short distance behind the fish.
        val windup=.1*(b-a)
        ripple(from-(to-from)*.07,161,(t-a+windup)/.084)
        if(t>=a && t<b) {
            val w=min((y-146)*.64,(166-y)*2).roundToInt()
            if(w>0) reflect(x,162,w)
            sprite(x,y,fish,if(to>from)1 else -1,161)
        }
        splash(mix(from,to,wet),161,(t-hit)/.086)
    }

    // Release velocity and acceleration are in px/s and px/s², respectively.
    private fun Stage.p3Drop(at:Double,duration:Double,x:Double,y:Double,vx:Double,vy:Double) {
        val dt=(t-at)*duration
        if(dt<0) return
        val wet=(sqrt(vy*vy+230*(161-y))-vy)/115
        if(dt<wet+.12) sprite(x+dt*vx,y+dt*(vy+57.5*dt),drop,1,161)
        ripple(x+wet*vx,161,(dt-wet)/1.12)
    }
    private val boat="....................ii/iii...............iigi/.igiiiiiiiiiiiiiiggi/..iggyyygggggggggti/...imttttgtttttmmi/.....iimmmmmmmii/.......iiiiiii"
    private val p3Crest=".......iii/.....iiwwli/....ilwwlbi/...ilwlbnii/..ilwlbbi/.ilwlbbni/illbbnni"

    private fun Stage.canoa() {
        val a=pass(-28.0,.49,109.0,149.0,277.0)
        val board=fork==1
        val haul=fork==2
        val bath=fork==3
        val off=when(fork){0->.553;1->.759;2->.58;else->.601}
        val load=beat(.365,.389,off,off+.039)
        val rear=if(board)beat(.65,.674,.808,.852) else .0
        val sea=160+.42*bob()
        // Water comes aboard over the low side. The second set of feet
        // makes a second dent in the waterline, not in the first landing.
        val deck=sea+1.5*load+1.4*arc(.365,.422)+1.4*rear+
            (if(board)1.5*arc(.65,.71) else .0)
        val h=deck+when(fork){
            0->9*fall(.49,.633)
            2-> -39*phase(.634,.864)
            3-> -6*beat(.571,.597,.602,.634)+2*arc(.634,.688)
            else->.0
        }
        val grip=if(haul)phase(.475,.553) else .0
        val draw=if(haul)phase(.565,.645) else .0
        val x=a+12+leg(.0,.365,-44.0,.0,97.0,.0)+when(fork){
            1->5*phase(.51,.63)
            2-> -2*grip-4*arc(.634,.825)
            3-> -34*phase(.559,.663)+away(.746,1.0,.0,25.0)
            else->.0
        }
        val perch=h-15+leg(.112,.365,-51.0,.0,58.0,258.0)+2.3*arc(.365,.416)
        val y=when(fork) {
            0->if(t<off)perch+2*arc(.512,off) else sea-11.75+leg(off,.775,.0,-47.0,-345.0,-48.0)-6*arc(.775,1.0)
            1->perch+2*arc(.717,off)+leg(off,.963,.0,-39.0,-346.0,-36.0)
            2->perch+9*grip-14*draw
            else->if(t<off)perch else 141.12+16*fall(.601,.642)+3*arc(.642,.683)+
                2*arc(.694,.738)+leg(.746,.964,.0,-43.0,-293.0,-37.0)
        }
        if(bath) {
            val crest=a+900*(t-.594)
            sprite(crest,161,p3Crest); reflect(crest,161,13)
        }
        val width=(22*min((h-150)/9,(168-h)/6)).roundToInt()
        if(width>0) reflect(a,161,width)
        sprite(a,h,boat,1,161)
        ripple(83,161,(t-.365)/.105)
        when(fork) {
            0 -> {
                val flood=phase(.488,.59)
                if(flood>0 && h-4<162) line(a-7,h-4,a-7+14*flood,h-4,'l')
                splash(126,161,(t-.573)/.111)
            }
            1 -> {
                val xx=a+3+leg(.46,.65,-146.0,.0,794.0,.0)
                val yy=h-15+leg(.46,.65,-42.0,.0,75.0,278.0)+2*arc(.65,.7)+
                    2*arc(.77,.808)+leg(.808,1.0,.0,-31.0,-261.0,-60.0)
                bird(peri,xx,yy,1,false,clip=161,fold=beat(.622,.669,.779,.827),floor=h-4)
                ripple(142,161,(t-.65)/.105)
            }
            2 -> if(draw>0) {
                // Straightening the stem takes up slack before the blade lifts.
                line(a+9,h-5,x,y,'i'); line(a+10,h-5,x+1,y,'g')
                ripple(146,161,(t-.644)/.102)
                p3Drop(.72,13.0,172.26,148.0,28.0,-16.3)
            }
            3 -> {
                splash(117,161,(t-.637)/.102)
                splash(138,161,(t-.715)/.094)
                if(t>=.601) {
                    val span=(16*phaseAt(y,144.0,156.0)).roundToInt()
                    if(span>0) reflect(x-10,161,span)
                }
            }
        }
        val tilt=when {
            haul->grip-.28*draw
            bath->.58*beat(.556,.588,.605,.642)+.55*arc(.697,.749)
            board->.44*arc(.64,.705)
            else->.38*arc(.48,.555)
        }
        bird(peri,x,y,clip=161,tilt=tilt,fold=beat(.333,.39,off-.031,off+.022),
            floor=if(bath && t>=off)null else h-4,call=bath && t in .597.. .639)
    }
    private fun Stage.laco() {
        val heart=fork==0
        val seat=fork==1
        val flowers=fork==2
        val hoop=fork==3
        val slack=phase(.264,.414)
        val pull=23*phase(.264,.443)-2*arc(.463,.573)
        val ax=arrive(.0,.264,-24.0,119.0)-pull
        val bx=arrive(.0,.264,264.0,121.0)+pull
        val take=phase(.69,.755)
        val y=111+2.2*sin(sec*2)*(1-take)
        val slope=2*cos(sec*2)*slack*(1-take)
        val grow=phase(.457,.606)
        val swing=if(seat) -6*arc(.607,.669)+3*arc(.669,.721) else .0
        val load=if(seat)9*phase(.607,.639)-4*phase(.639,.67)+2*phase(.67,.706)-7*phase(.721,.755) else .0
        val seatY=y+mix(7*slack,15.0+load,grow)
        val throughX=leg(.46,.667,263.0,120.0,-810.0,-532.0)-159*linear(.667,.98)
        val throughY=y-21+25*phase(.574,.672)+22*arc(.672,.953)
        // Seen through the near rim on the way in, in front of it on the
        // way out. Switch layers only in the clear centre of the hoop.
        if(hoop && t<.667) young(throughX,throughY,-1,fly=true)
        if(t in .264.. .834) {
            val dt=max(.0,(t-.755)*15)
            val h0=y+57.5*dt*dt
            val paths=if((heart || hoop) && grow>0)2 else 1
            for(j in 0 until paths) {
                var xx=ax; var yy=h0-slope
                for(i in 1..40) {
                    val u=i/40.0; val s=sin(PI*u)
                    val shape=when {
                        heart && j==1 -> -16*abs(sin(2*PI*u))-4*s
                        heart -> 24*(1-abs(2*u-1))
                        seat -> (15+load)*s
                        flowers -> -22*s
                        j==1 -> -17*s
                        else -> 17*s
                    }
                    val x=mix(ax,bx,u)+swing*s
                    val h=h0+slope*(2*u-1)+mix(7*slack*s,shape,grow)
                    if(h<=161 || yy<=161) {
                        val edge=if(abs(h-yy)>abs(x-xx))1 else 0
                        for(k in -1..1) {
                            val offset=k*(1-edge)
                            line(xx+k*edge,min(161.0,yy+offset),x+k*edge,min(161.0,h+offset),
                                if(k==0)'g' else if(k<0)'i' else 'm')
                        }
                    }
                    if(flowers && i%8==0 && i<40 && h<167) {
                        val open=phaseAt(grow,(i-7)/40.0,(i+4)/40.0)
                        if(open>0) {
                            val petal=when {
                                open<.32->".i/iri/.i"
                                open<.7->".i.i/iriri/iryrri/.iai/..i"
                                else->cup
                            }
                            sprite(x,h+1,petal,1,161)
                        }
                    }
                    xx=x; yy=h
                }
            }
            if(seat && t>.473) {
                val half=(7*phase(.473,.581)).roundToInt()
                val cx=120+swing
                val floor=seatY+57.5*dt*dt
                // Weave outwards from the knot. Both feet stay on the moving seat.
                for(k in -half..half) {
                    val top=floor-abs(k)*.28
                    val bottom=top+min(3,half-abs(k)+1)
                    if(top<=161) {
                        line(cx+k,top,cx+k,min(161.0,bottom),'i')
                        if(top+1<=161) dot(cx+k,top+1,if(k%2==0)'h' else 'j')
                    }
                }
            }
        }
        val cross=17*arc(.755,.985)
        val release=t in .747.. .771
        bird(peri,ax+away(.755,1.0,.0,184.0),y-slope-cross,call=release)
        bird(peri,bx-away(.755,1.0,.0,184.0),y+slope+cross,-1,false,call=release)
        if(seat) {
            val cx=leg(.46,.607,264.0,120.0,-888.0,-250.0)+swing+leg(.721,.968,.0,-152.0,-115.0,-777.0)
            val feet=when {
                t<.607 -> y+15+leg(.556,.607,-42.0,.0,276.0,776.0)
                t<.721 -> seatY
                else -> 133+leg(.721,.795,.0,-48.0,-643.0,.0)+7*arc(.795,.979)
            }
            young(cx,feet,-1,fly=t<.607 || t>=.721)
        }
        if(hoop && t>=.667) young(throughX,throughY,-1,fly=true)
        // Drop only after the bills open. First contact is the point of
        // the heart / hammock, but BOTH ends of the flower arch.
        if(flowers) {
            splash(96,161,(t-.81717)/.09); splash(144,161,(t-.81717)/.09)
        } else {
            val hit=when {heart->.79983; seat->.80473; else->.8055}
            splash(120,161,(t-hit)/.097)
        }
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
        val share=fork==2
        val x=leg(.0,.305,-24.0,100.0,491.0,195.0)+leg(.305,.458,.0,26.0,195.0,240.0)+
            if(share)leg(.458,.622,.0,33.0,240.0,.0)+away(.644,1.0,.0,122.0)
            else leg(.458,.62,.0,35.0,240.0,127.0)+leg(.62,1.0,.0,122.0,127.0,385.0)
        p3Leap(.18,.296,66.0,111.0,32.5)
        if(fork==1) p3Leap(.498,.628,124.0,65.0,41.0)

        // Leave the tuck at the same pitch as the stored raster. Carry
        // the shoulder round the U under water. The bill returns through
        // y=161 at .454, after the fork, even on a slow display.
        val pitch=phase(.258,.358)-2*phase(.385,.442)+phase(.46,.535)+
            if(again)phase(.546,.609)-2*phase(.633,.68)+phase(.702,.78) else .0
        val frame=(8*pitch).roundToInt().coerceIn(-8,8)
        val angle=frame*PI/18
        val offset=2*cos(angle)-12*sin(angle)
        val folded=t in .253.. .54 || again && t in .54.. .782
        val y=when {
            t<.286 -> leg(.0,.286,119.0,96.0,-136.0,.0)+4*arc(.171,.264)
            t<.368 -> 96+65*fall(.286,.368)
            t<.413 -> leg(.368,.413,149.47,185.0,1585.0,.0)-offset
            t<.454 -> leg(.413,.454,185.0,173.165,.0,-785.0)-offset
            t<.546 -> leg(.454,.546,161.0,117.0,-785.0,-35.0)
            again && t<.615 -> leg(.546,.615,117.0,161.0,-35.0,1310.0)
            again && t<.651 -> leg(.615,.651,149.47,182.0,1310.0,.0)-offset
            again && t<.694 -> leg(.651,.694,182.0,173.165,.0,-699.0)-offset
            again -> leg(.694,.786,161.0,119.0,-699.0,-90.0)-15*phase(.786,1.0)
            share -> leg(.546,.622,117.0,114.0,-35.0,.0)-21*phase(.644,.805)+6*arc(.805,1.0)
            fork==1 -> 117+9*beat(.546,.594,.619,.69)-18*phase(.655,.927)
            else -> 117-8*arc(.546,.717)-17*phase(.642,.947)
        }
        if(y>145 && y<169) reflect(x,161,(16*min((y-145)/12,(169-y)/8)).roundToInt())
        if(folded) {
            val pose=dives[8+frame]
            focus(x-12*cos(angle)-2*sin(angle),y+offset)
            sprite(x+pose.dx,y+pose.dy+13,pose.cells,1,161)
        } else bird(martim,x,y,clip=161,fold=if(again)beat(.214,.253,.782,.817) else beat(.214,.253,.54,.58),
            tilt=if(fork==1)beat(.547,.594,.619,.69) else .0,call=fork==1 && t in .585.. .63)
        splash(110.18,161,(t-.368)/.094); splash(125.06,161,(t-.454)/.097)
        if(t<=.45) return
        if(again) {
            splash(160.34,161,(t-.615)/.094); splash(174.7,161,(t-.694)/.097)
            if(t>.68) sprite(x+2,y+3,leaf,1,161)
        } else if(fork!=1) {
            // Two opposed bills hold the same fish for one beat, then
            // the empty bird banks up before their flight paths cross.
            var fx=x+3; var fy=y+3
            if(share) {
                val xx=arrive(.46,.622,270.0,165.0)+away(.644,1.0,.0,-201.0)
                val yy=arrive(.46,.622,93.0,114.0)+22*arc(.644,.949)
                bird(martim,xx,yy,-1,false,call=t in .578.. .62)
                if(t>=.644) {fx=xx-3; fy=yy+3}
            }
            val twitch=t in .508.. .544 || t in .579.. .6 || t in .756.. .785
            sprite(fx,fy,if(twitch)"....ii/...iyoii/.iiyyyfyi/iyoooowii/io.irrii/i...ii" else fish,-1,161)
            p3Drop(.52,13.0,if(share)145.34 else 144.27,124.89,18.7,-25.4)
        }
    }
    private fun Stage.p3Bee(x:Double,y:Double,d:Int,rest:Boolean) {
        val wing=when {
            rest -> "..iiiii/.illwwci/..iiiii"
            sin(sec*26)>0 -> "iii..ii/ilwiiwi/.ilwwli/..iiii"
            else -> "..iiii/iiwllwi/ilwiiii/iii"
        }
        sprite(x-d,y,wing,d,161)
        sprite(x,y+2,".iiiiii/iyiyifwi/ioiyoisi/.iiiiii",d,161)
        if(y<=161) line(x+2*d,y,x+4*d,y-2,'i')
    }

    private fun Stage.resgate() {
        val raft=fork==0
        val sprint=fork==1
        val pair=fork==2
        val crown=fork==3
        val x=leg(.0,.34,-25.0,96.0,395.0,217.0)+leg(.34,.61,.0,46.0,217.0,154.0)+
            if(raft)leg(.61,.642,.0,5.77,154.0,285.0)+leg(.642,1.0,.0,136.23,285.0,452.0)
            else leg(.61,1.0,.0,142.0,154.0,452.0)
        val leafX=147.77+285*(t-.642)
        val leafY=161+.35*bob()+6*(1-phase(.46,.54))+1.3*arc(.642,.7)
        val high=leg(.0,.34,104.0,161.0,-70.0,.0)-47*phase(.34,.548)-11*arc(.62,.98)
        val y=when {
            raft && t>=.548 && t<.642 -> mix(114.0,leafY-5,leg(.548,.642,.0,1.0,.0,3.0))
            raft && t>=.642 -> leafY-5+leg(.66,.847,.0,-48.0,-311.0,-75.0)-6*arc(.847,1.0)
            crown -> high+4*arc(.634,.717)
            sprint -> high-6*arc(.565,.718)
            pair -> high+8*arc(.615,.758)
            else -> high
        }
        if(raft && t>=.46 && leafY<166.5) {
            val w=(15*min(1.0,(166.5-leafY)/4)).roundToInt()
            if(w>0) reflect(leafX,161,w)
            sprite(leafX,leafY,pad,1,161)
            ripple(147.77,161,(t-.642)/.105)
        }
        val bow=arc(.205,.462)+if(raft)beat(.546,.642,.663,.809) else .0
        bird(martim,x,y,clip=161,tilt=bow,glide=beat(.247,.315,.342,.405),
            call=pair && t in .636.. .686)
        if(t<.12)return
        ripple(96,161,(t-.137)/.094); ripple(96,161,(t-.237)/.094)
        splash(96,161,(t-.34)/.096)
        // Pick the abdomen up from below. The wing tips beat the water
        // first; the feet leave it only with the bill underneath them.
        if(t<.34) {
            val wet=166-7*phase(.12,.171)+.85*sin(sec*26)*arc(.171,.34)
            p3Bee(96.0,wet,1,false)
            return
        }
        var a=x; var b=y-2; var d=1
        var rest=t>.374
        when {
            raft && t>=.642 -> {
                a=leafX+2*phase(.705,.792); b=leafY-7-arc(.705,.792)
                rest=t<.708 || t>.797
            }
            sprint -> {
                // A first short effort to shake off the water; only then
                // does the bee pull ahead, on its own line of flight.
                rest=t in .374.. .474
                if(t<.591) {
                    a+=3*arc(.51,.591); b-=6*arc(.51,.591)
                } else {
                    a=leg(.591,.89,139.09,278.0,165.0,569.0)
                    b=108.95-17*arc(.591,.826)+6*arc(.631,.719)
                }
            }
            pair -> {
                val mateX=arrive(.46,.61,264.0,150.0)+2*phase(.61,.657)+away(.658,.901,.0,-179.0)
                val mateY=arrive(.46,.61,91.0,112.0)-19*phase(.621,.697)+7*arc(.729,.912)
                p3Bee(mateX,mateY,-1,false)
                if(t>=.61) {
                    a=142+2*phase(.61,.646)+away(.669,.969,.0,-171.0)
                    b=112-7*phase(.61,.657)+8*arc(.672,.87)
                    rest=false
                    if(t>.655)d=-1
                }
            }
            crown -> {
                val settle=phase(.482,.634)
                a-=10*settle
                b-=4*settle+14*arc(.482,.634)
                rest=t in .374.. .476 || t>.662
            }
        }
        p3Bee(a,b,d,rest)
    }
    private val mirror = "......innni/....nntttttn/..nnnbbbtlltn/innnbbbbtllltni/.iinnbnntlltbnnnsssssi/....iiiinnbtnnnnbbbbi/.........ntblbbi/........nbtbbbn/.......ibiinnn/.......i"
    private val silver="i.......ii/iwi...iillii/ilwiillwwwlli/iblwwwwlliwli/illbbllbbbbni/ii..innnnii/i......ii"

    // Sample the same bill at the frame and at each release, not the
    // bird's current position for a drop which is already in free flight.
    private fun p3StripX(q:Double):Double {
        val u=((q-.595)/.405).coerceIn(.0,1.0)
        return mix(148.0,280.0,u*u*(3-2*u))+.405*u*(1-u)*(197*(1-u)-373*u)
    }
    private fun p3Shake(q:Double):Double {
        val u=((q-.595)/.062).coerceIn(.0,2.0)
        return if(u<1)11*sin(PI*u) else 8*sin(PI*(u-1))
    }

    private fun Stage.reflexo() {
        val snap=fork==0
        val scales=fork==1
        val rain=fork==2
        val bridge=fork==3
        val x=if(t<.595)leg(.0,.365,-25.0,92.0,403.0,237.0)+leg(.365,.595,.0,56.0,237.0,197.0)
            else p3StripX(t)
        val y=leg(.0,.365,101.0,161.0,-57.0,.0)-50*phase(.365,.595)-when(fork){
            0->8*arc(.595,.899)
            1->15*arc(.595,.921)
            2->p3Shake(t)+9*phase(.719,.889)
            else->17*arc(.595,.94)
        }
        val bend=beat(.244,.354,.39,.497)+if(rain).6*arc(.63,.678) else .0
        if(t<.424) {
            val depth=(161-y)*.53
            sprite(x-11,171+depth,mirror,1,(181-20*phase(.344,.424)).roundToInt())
            val span=(22*(1-phase(.355,.424))).roundToInt()
            if(span>0) reflect(x-10,163,span)
        }
        bird(martim,x,y,tilt=bend,glide=beat(.17,.27,.39,.48),clip=161,call=snap && t in .59.. .63)
        if(t<.365)return
        splash(92,161,(t-.365)/.083)
        val curl=if(bridge)phase(.595,.686) else .0
        val root=92+17*phase(.365,.595)-22*curl
        val tipX=when {
            t<.595 -> x
            snap -> leg(.595,.657,148.0,109.0,197.0,-736.0)
            scales -> leg(.595,.676,148.0,148.0,197.0,.0)
            rain -> x
            else -> mix(x,174.0,curl)
        }
        val tipY=when {
            t<.595 || rain -> y
            snap -> 111+50*fall(.595,.657)
            scales -> 111.0
            else -> 111+50*fall(.624,.686)
        }
        val peel=when {scales->phase(.595,.676); rain->phase(.606,.692); else->.0}
        val recoil=if(snap)arc(.595,.657) else .0
        val sink=if(bridge)33*fall(.905,.956) else .0
        if(bridge) p3Leap(.744,.854,87.0,174.0,39.1)
        if(peel<1 && (!snap || t<.657) && (!bridge || t<.956)) {
            var lastX=root; var lastY=161.0
            for(i in 0..36) {
                val p=peel+(1-peel)*(i/36.0)
                val curve=sin(PI*p)
                val xx=mix(root,tipX,p)+curve*(3*sin(sec*3-6*p)*(1-curl)+8*recoil)*phase(.365,.46)
                val yy=mix(161.0,tipY,p)-30*curl*curve+sink
                if(i>0 && (yy<=163 || lastY<=163)) {
                    // Project the dark selvedge across the local normal.
                    // The stripe stays broad at the horizontal bridge crown.
                    val edge=if(abs(yy-lastY)>=abs(xx-lastX))1 else 0
                    for(k in -2..2) {
                        val color=when(k){-2,2->'n'; -1->'b'; 0->'l'; else->if(i%9<4)'w' else 't'}
                        val dy=k*(1-edge)
                        if(lastY+dy<=161 || yy+dy<=161)
                            line(lastX+k*edge,min(161.0,lastY+dy),xx+k*edge,min(161.0,yy+dy),color)
                    }
                }
                lastX=xx; lastY=yy
            }
        }
        ripple(92.36,161,(t-.385)/.205)
        if(scales) splash(75.6,161,(t-.770595)/.099)
        when(fork) {
            0 -> if(t>=.657) {
                splash(109,161,(t-.657)/.096)
                val xx=leg(.657,.988,109.0,-20.0,-736.0,-266.0)
                sprite(xx,165-4*phase(.657,.687),p3Crest,-1,161)
                reflect(xx,161,16)
            }
            1 -> if(t in .626.. .774) {
                // The tip fattens first. Only the finished fish detaches.
                val q=linear(.676,.774)
                val xx=tipX-75*q
                val yy=114+53*q-124*q*(1-q)
                val form=when {t<.641->"..ii/.ilwi/.ibi"; t<.656->"i..ii/iliwwi/ibllbi/i.ibi"; else->silver}
                sprite(xx,yy,form,-1,161)
                val span=min((yy-147)*.9,(167-yy)*2).roundToInt()
                if(span>0) reflect(xx,161,span)
            }
            2 -> for(i in 0..5) {
                val at=if(i<3).614+.01*i else .67+.012*(i-3)
                val vx=if(i<3)-49.0+18*i else -28.0+19*(i-3)
                p3Drop(at,15.0,p3StripX(at),112-p3Shake(at),vx,-20.0+9*(i%3))
            }
            else -> {
                splash(174,161,(t-.686)/.085)
                p3Leap(.699,.805,87.0,174.0,36.34)
                p3Leap(.789,.903,87.0,174.0,42.03)
                // Both intersections travel inward as the arch sinks.
                // Leave a low lip at each, then a single ring as they meet.
                if(sink>0 && sink<30) {
                    val half=43.5-87*asin(sink/30)/PI
                    for(d in -1..1 step 2) {
                        val wet=130.5+d*half
                        line(wet,161,wet+6*d,161,'l')
                        line(wet+2*d,162,wet+5*d,162,'b')
                    }
                }
                ripple(130.5,161,(t-.9536)/.046)
            }
        }
    }

    // The two plumes start at the waterline. Secondary drops fall back to it;
    // age is local seconds since first contact, not a fraction of the story.
    private fun Stage.plumageWake(x:Double,age:Double,power:Double) {
        if(age<0 || age>=1.6)return
        ripple(x,161,age/1.6)
        for(d in -1..1 step 2) for(i in 0..1) {
            val h=age*(power-i*12-57.5*age)
            if(h>0) {
                val a=x+d*(1+age*(13+i*12))
                dot(a,161-h,'l');dot(a,160-h,'w')
            }
        }
    }

    // Short broken bands spread out from the contact line. The deepest
    // stripe retreats first as the reflected crown goes below the surface.
    private fun Stage.plumageEcho(x:Double,exposed:Double,width:Int,tint:Char) {
        val extent=exposed.coerceIn(.0,1.0)
        for(row in 0 until (3*extent).roundToInt()) {
            val cx=x+1.4*sin(sec*4+row*1.8)
            val r=(width*extent*(.39-row*.07)).roundToInt()
            for(j in -r..r) if((j+row) and 3 != 1) {
                dot(cx+j,162+row*2,if(row==0 && abs(j)<2)tint else if(row==1)'c' else 'n')
            }
        }
    }

    private fun Stage.pitanga() {
        // At .42 the bill flips through the release point. A single parabola
        // reaches the tossing bill, a lower bill or the lake (no air brake).
        val path=fork
        val toss=.42
        val first=.56
        val second=.673
        val last=.758
        val miss=path==1 || path==2
        val eat=if(path==3)last else first
        val gulp=if(miss).0 else phase(eat+.012,eat+.081)
        val veer=if(miss)beat(.455,.551,.58,.758) else .0
        val x=leg(.0,toss,-21.0,142-242*(first-toss),355.0,242.0)+242*(t.coerceIn(toss,last)-toss)+
            leg(last,1.0,.0,91.0,242.0,396.0)-14*veer
        val dip=when(path) {
            1 -> -21*veer
            2 -> -10*veer+18*beat(.578,.676,.694,.82)
            3 -> 3*arc(first,.587)-3*arc(.587,.635)+2*arc(second,.697)-2*arc(.697,.728)
            else -> .0
        }
        val y=leg(.0,.389,130.0,128.0,-125.0,.0)+leg(.389,toss,.0,-6.0,.0,-971.4)+
            leg(toss,.453,.0,-7.0,-971.4,.0)+7*phase(.453,.555)+dip-19*phase(.77,.958)+
            if(miss).0 else 3*arc(eat,eat+.04)-6*arc(eat+.04,eat+.125)
        val open=t in .385.. .431 || !miss && t in eat-.026..eat+.061 || path==2 && t in .52.. .594
        bird(tuco,x,y,call=open,glide=.72*beat(.342,.39,.448,.488)+.54*beat(.524,.556,.58,.628),
            tilt=if(path==2).58*beat(.57,.65,.69,.79) else .0)
        if(t<toss){sprite(x-2,y-3,fruit);return}
        val u=(t-toss)/(first-toss)
        val a=140+242*(t-first)
        val b=119-136*u*(1-u)
        when(path) {
            1 -> {
                val meet=toss+(first-toss)*(.5+.5*sqrt(1+13.0/34))
                val take=140+242*(meet-first)-2
                val xx=leg(.45,meet,249.0,take,-970.0,-380.0)+leg(meet,1.0,.0,-190.0,-380.0,-478.0)
                val yy=leg(.45,meet,116.0,135.0,92.0,86.0)+3*arc(meet,meet+.049)-28*phase(.63,.88)
                bird(tuco,xx,yy,-1,false,call=t in meet-.037..meet+.021,glide=.68*beat(.49,.536,.594,.65))
                if(t<meet) sprite(a,b,fruit) else sprite(xx+2,yy-3,fruit)
            }
            2 -> {
                val hit=toss+(first-toss)*(.5+.5*sqrt(1+42.0/34))
                val wet=140+242*(hit-first)
                if(t<hit) sprite(a,b,fruit) else {
                    val xx=leg(hit,1.0,wet,252.0,242.0,255.0)
                    val yy=161+3*arc(hit,hit+.037)+phase(hit,hit+.032)-2*arc(hit+.037,hit+.081)+
                        phase(hit+.081,hit+.118)*bob()*.55
                    plumageEcho(xx,phase(hit,hit+.032),8,'a');sprite(xx,yy,fruit,1,161)
                    plumageWake(wet,(t-hit)*11,43.0)
                }
            }
            else -> when {
                t<first -> sprite(a,b,fruit)
                t<eat -> sprite(a,119-22*throwArc(first,second)-12.5*throwArc(second,last),fruit)
                gulp<1 -> sprite(x-2-8*gulp,y-3+8*gulp,fruit,1,(y-2).roundToInt())
            }
        }
    }

    private fun Stage.abrigo() {
        val path=fork
        val ride=path==1
        val rush=path==2
        val shield=path==3
        val leave=when(path){1->.613;3->.612;else->.525}
        val x=arrive(.0,.451,-27.0,126.0)+away(leave,1.0,.0,163.0)
        val lift=if(ride)phase(.644,.887) else .0
        val pace=1-beat(.395,.451,leave,leave+.08)
        val roof=when(path) {
            0 -> 1.5*beat(.46,.496,.514,.559)+1.5*arc(.635,.708)
            1 -> 2*arc(.466,.518)+2*arc(.59,.629)
            2 -> -2*arc(.495,.567)
            else -> 2*beat(.479,.536,.594,.68)+arc(.546,.574)
        }
        val y=139-38*lift+roof-abs(sin(2*PI*x/13))*pace*(1-lift)
        bird(tuco,x,y,floor=150.0,pace=pace,tilt=max(.0,roof)*.15,
            call=path==0 && t in .478.. .499 || rush && t in .547.. .58,
            fold=if(ride)1-phase(.611,.658) else 1.0)
        // The little one has to run past the tip before taking off: the
        // upward leg of the hop stays outside the roof, never through it.
        val hop=ride && t in .51.. .59
        val shake=if(rush)beat(.462,.486,.518,.537) else .0
        val fast=if(rush)phase(.531,.744) else .0
        val a=x-5+18*(1-phase(.028,.394))+when(path) {
            1 -> 13*beat(.458,.51,.525,.59)
            2 -> 56*fast+2*shake*sin((t-.46)*214)
            0 -> -3*arc(.518,.614)+2*arc(.67,.746)
            else -> -2*arc(.495,.57)
        }
        val h=when {
            ride && t>=.59 -> y-3
            hop -> 150-14*linear(.51,.59)-15.5*throwArc(.51,.59)
            rush -> 150-34*phase(.588,.79)+4*arc(.79,.928)
            else -> 150.0
        }
        val flying=hop && t<.59 || rush && t>.588
        val walking=!flying && (!ride || t<.51)
        val steps=when {
            ride && t>.451 -> beat(.452,.47,.50,.51)
            rush -> max(pace,phase(.515,.548))
            else -> pace
        }
        if(flying && h>136)shadow(a,150,max(1,(8-(150-h)*.38).roundToInt()))
        young(a,h,run=walking,fly=flying,pace=steps)
        if(rush && t in .491.. .518) sprite(a-3,h-6,pinion[0])
        if(rush && t in .50.. .565) {
            val u=linear(.50,.565)
            for(d in -1..1 step 2) sprite(121+d*(2+11*u),144+6*u-10*throwArc(.50,.565),"il/lw",1,150)
        }
        if(shield) {
            // The drop splits on the upper ridge (y=138); the two halves
            // clear the sheltered chick before they fall back to the path.
            val hit=.546
            if(t<hit) sprite(121,61+77*fall(.455,hit),drop)
            else if(t<hit+.066) {
                val u=linear(hit,hit+.066)
                for(d in -1..1 step 2) sprite(121+(if(d<0)-34 else 19)*u,138+12*u-10.5*throwArc(hit,hit+.066),".i/il/lw",1,150)
            }
        }
    }

    private val moon="..........ii/.........ifi/ii......ifwi/ifii..iifwyi/iyffiiwffyyi/.iyffffyyoi/..ioyyyoii/...iiiiii"
    private val full="....iiii/...iwwffi/..iwwfffii/.iwffyfyfyi/iwffyyyffyyi/ifffyfyfyoyi/ifyfyyyyyoyi/iyfyyyyyoooi/.iyyyoyyooi/..ioooooii/...iiiiii"
    private val rind=".....ii/....ifi/i..ifwi/iiifyyi/.iyyyi/..iii"
    private val facingChick=".ii.ii/ihhhhhi/iffffhi/iifiifi/.iyyyi/ijhfhji/.ikkki"

    private fun Stage.lua() {
        val path=fork
        val x=leg(.0,.46,-20.0,110.0,324.0,100.0)+3*linear(.46,.49)+
            leg(.49,1.0,.0,169.0,100.0,369.0)
        val puff=if(path==1)arc(.49,.542)+arc(.551,.612) else .0
        val y=leg(.0,.46,130.0,111.0,-127.0,.0)+when(path) {
            0 -> -4*arc(.49,.524)+2*arc(.548,.588)+13*arc(.59,.91)
            1 -> 2*puff+17*arc(.61,.94)
            2 -> -13*arc(.49,.77)+8*arc(.77,.935)
            else -> 3*arc(.461,.49)+19*arc(.49,.88)
        }
        bird(tuco,x,y,call=puff>.12 || path==3 && t in .455.. .488,
            glide=.62*beat(.365,.436,.508,.566),tilt=if(path==2).58*beat(.498,.558,.647,.742) else .0)
        if(t<.49) {
            val a=arrive(.0,.46,264.0,115.0)+3*linear(.46,.49)
            val b=leg(.0,.46,90.0,113.0,106.0,.0)
            sprite(a,b,moon);return
        }
        when(path) {
            0 -> {
                // A little flip; the concave rim seats on the upper mandible.
                val u=linear(.49,.548)
                val b=113-5*u-11*throwArc(.49,.548)
                sprite(x+5-10*u,if(u<1)b else y-3,moon)
            }
            1 -> {
                val fill=.45*phase(.49,.542)+.55*phase(.551,.612)
                val a=x+5+14*fill+17*phase(.62,.892)
                val b=113-4*fill-17*phase(.612,.882)
                if(puff>.2) {
                    val span=((a-x-5)*puff).roundToInt()
                    for(i in 1..span)dot(x+i,y-1-i*.24+sin(i*.7+sec*5),'w')
                }
                // Inflate from within the crescent, not a second disk above it.
                if(fill>0) {
                    val cap=b+7*(1-fill)
                    sprite(a,cap,full,1,b.roundToInt())
                }
                if(fill<.98)sprite(a,b,moon)
            }
            2 -> {
                val hit=.551
                val land=.677
                val wet=118+100*(hit-.49)
                val seat=118+100*(land-.49)
                val a=if(t<land)118+100*(t-.49) else leg(land,1.0,seat,262.0,100.0,441.0)
                val b=113+48*fall(.49,hit)+3*arc(hit,.578)-arc(.578,.624)+
                    2*arc(land,.71)+phase(land,.705)+.46*bob()*phase(.703,.757)
                if(t>=hit) {
                    plumageEcho(a,phase(hit,.578),14,'y')
                    plumageWake(wet,(t-hit)*15,39.0)
                    ripple(seat,161,(t-land)/.12)
                }
                val xx=leg(.509,land,255.0,seat,-848.0,54.0)
                val h=leg(.509,land,110.0,157.0,46.0,327.0)
                when {
                    t<land -> young(xx,h,-1,fly=true)
                    t in .712.. .731 -> sprite(a,b-5,facingChick)
                    else -> young(a,b-4,if(t<.712)-1 else 1)
                }
                sprite(a,b,moon,1,161)
            }
            else -> {
                // Split only after the jaws shut. The two smaller pieces bank
                // above the bill before the wings open out of their cut edges.
                val split=phase(.49,.52)
                if(split<.5)sprite(118,113-3*split,moon)
                else for(d in -1..1 step 2) {
                    val u=linear(.505,.952)
                    val a=118+d*(3+141*u)
                    val b=112-(if(d==1)19 else 13)*phase(.505,.60)+
                        d*4*arc(.61,.90)+sin(sec*7+d)*phase(.545,.63)
                    val k=(1+sin(sec*17+d)).roundToInt()
                    if(t>.522) sprite(a-4*d,b-3+2*k,pinion[k],d)
                    sprite(a,b,rind,d)
                }
            }
        }
    }

    // The two ends are actual grips. Stretching attenuates the curl; a thin
    // unbroken outline stays visible even on the dark far bank.
    private fun Stage.sabiaWorm(x:Double,y:Double,tail:Double,end:Double,curl:Double,clip:Int) {
        for(layer in 0..1) for(i in 0..30) {
            val u=i/30.0
            val fold=sin(PI*u)*curl
            val a=mix(x,tail,u)+fold*sin(7*u-sec*5)
            val b=mix(y,end,u)+fold*(1.0+.45*cos(8*u-sec*5))
            if(b>clip)continue
            if(layer==0) {
                line(a-1,b,a+1,b,'a');dot(a,b-1,'i')
                if(b+1<=clip)dot(a,b+1,'a')
            } else dot(a,b,if(i%9==2)'o' else 'r')
        }
    }

    private fun Stage.minhoca() {
        val path=fork
        val trial=beat(.316,.373,.38,.422)
        val pull=phase(.413,.50)
        val pace=1-phase(.238,.29)
        val retry=if(path==0)beat(.554,.654,.669,.781) else .0
        val peck=beat(.254,.313,.315,.378)+beat(.383,.414,.422,.472)+retry
        val recoil=if(path==3).0 else arc(.50,.563)
        val x=arrive(.0,.29,-16.0,115.0)-4*trial-9*pull-4*recoil+when(path) {
            0 -> 9*phase(.554,.653)+away(.669,1.0,.0,168.0)
            1 -> away(.537,1.0,.0,176.0)
            2 -> 8*phase(.543,.625)+away(.652,1.0,.0,168.0)
            else -> leg(.50,.53,.0,6.0,.0,368.0)+leg(.53,1.0,.0,167.0,368.0,408.0)
        }
        val y=139-abs(sin(2*PI*x/13))*pace+8*phase(.254,.313)-9*trial-22*pull-6*recoil+when(path) {
            0 -> 21*retry-24*phase(.698,.918)
            1 -> -25*phase(.555,.866)+5*arc(.73,.96)
            2 -> -4*phase(.551,.621)-21*phase(.647,.779)+9*arc(.79,.96)
            else -> 2.93*arc(.50,.53)-8*arc(.53,.591)+11*arc(.591,.735)-19*phase(.735,.935)
        }
        val hole=if(path==0)beat(.193,.234,.624,.663) else beat(.193,.234,.557,.622)
        if(hole>0) {
            line(115-4*hole,150,115+4*hole,150,'i')
            dot(115-4*hole,149,'h'); dot(115+4*hole,149,'j')
        }
        bird(sabia,x,y,tilt=peck,floor=150.0,pace=pace,fold=1-phase(.371,.432),
            glide=.29*beat(.473,.5,.552,.603)+.60*beat(.579,.621,.703,.764)+.55*beat(.782,.839,.885,.96),
            call=t in .274.. .31 || path==0 && t in .503.. .546 || path==2 && t in .636.. .659)
        val meet=.638
        val release=.651
        val cx=arrive(.459,meet,254.0,128.0)+leg(release,1.0,.0,-149.0,.0,-463.0)
        val crouch=t in .745.. .761
        val cy=arrive(.459,meet,103.0,128.0)+leg(release,.745,.0,22.0,.0,216.0)+if(crouch)1 else 0
        if(path==2) {
            if(crouch){shadow(cx,150,8);sprite(cx,150,chick,-1)}
            else young(cx,cy,-1,run=t>.761,fly=t<.745)
        }
        if(t<=.193)return
        if(t<=.50) {
            val h=if(t<.313)152-5*phase(.193,.295) else y
            sabiaWorm(if(t<.313)115.0 else x,h,115.0,150.0,.9*trial+1.7*(1-pull),150)
            return
        }
        // The loose end first springs out of the soil, then lags behind the
        // head. Only the flying tip of the last path falls freely into water.
        val free=phase(.50,if(path==3).53 else .558)
        when(path) {
            0 -> {
                val u=linear(.50,.555)
                if(u<1)sabiaWorm(106+9*u,125+26*(2*u-u*u),115.0,150.0,2*arc(.50,.555),150)
            }
            1 -> {
                val swing=phase(.558,.701)
                val tail=x+8-14*swing
                sabiaWorm(x,y,mix(115.0,tail,free),mix(150.0,y+8+3*arc(.571,.689),free),
                    2.2*free,150)
            }
            2 -> {
                if(t<release) {
                    val share=phase(.564,meet)
                    sabiaWorm(x,y,mix(115.0,x+8+3*share,free),mix(150.0,y+8-5*share,free),
                        (2.2+share)*free,150)
                } else {
                    val lift=phase(release,.722)
                    sabiaWorm(cx-14,cy-7+5*lift,cx-3,cy-4,3.2-1.8*lift,150)
                }
            }
            else -> {
                val hit=.617
                val u=linear(.53,hit)
                val a=if(t<.53)x else 112+32*u+4*phase(hit,.644)
                val h=if(t<.53)y else 125+36*u-15.67*throwArc(.53,hit)+leg(hit,.649,.0,17.0,1134.0,90.0)
                if(t<.649)sabiaWorm(a,h,mix(115.0,a-8,free),mix(150.0,h+8*cos(PI*u),free),2*free,161)
                plumageWake(144.0,(t-hit)*12,33.0)
            }
        }
    }

    private val nest="i...ii....ii....i/ihijhhijhiihhjihi/.ijhfjhhhjhhjhji/.ikhjhjhfjhjhjki/..ikjjjhhjjjkki/...iikkjjjkkii/......iiiii"
    private fun Stage.ninho() {
        val path=fork
        val jump=if(path==3).569 else .479
        val back=.547
        val land=.626
        // The twig turns out of the near canopy at a fixed hinge. Wind, the
        // push against the rim and the landing are separate loads on the tip.
        val swing=beat(.0,.326,.69,1.0)
        val sway=sin(sec*2.3)*beat(.075,.269,.358,.434)
        val x=260-94*swing+3*sway
        val press=3*beat(jump-.028,jump,jump,jump+.023)
        val y=89+28*swing+2*sway+press+when(path) {
            1 -> -4*arc(jump,back)+4*arc(back,.592)-2*arc(.592,.646)+arc(.646,.69)
            else -> -3*phase(jump,jump+.028)-3*arc(jump,jump+.058)+1.5*arc(jump+.058,jump+.112)
        }
        for(i in 0..4)line(x-10,y+i,256,106+i,if(i==0||i==4)'i' else if(i==1)'h' else 'k')
        val tip=y+(106-y)*22/(266-x)
        line(x+12,tip,x+20,tip-12,'i');line(x+13,tip,x+21,tip-12,'j')
        sprite(x+25,tip-11,leaf);sprite(x+17,tip-6,leaf,-1)
        val a=leg(.0,.401,-24.0,126.0,437.0,115.0)+leg(.401,.67,.0,30.0,115.0,154.0)+
            leg(.67,1.0,.0,146.0,154.0,538.0)
        val load=if(path==2)4*arc(land,.672)+2*phase(land,.663) else .0
        val b=leg(.0,.405,105.0,115.0,-74.0,38.0)+17*phase(.405,.54)+load-32*phase(.74,.951)+
            if(path==1)-10*arc(.57,.719) else .0
        val coast=.54*beat(.296,.397,.514,.58)+
            if(path==2).83*beat(.514,.598,.705,.784)+.49*phase(.784,.83) else .0
        bird(sabia,a,b,glide=coast,call=t in .398.. .423 || path==1 && t in .566.. .592)
        // From launch onward use the fixed takeoff point, not the rebounding
        // twig. A flapping chick can brake and turn; the short hop lands hard.
        val follow=phase(jump,.662)
        val seat=phase(jump,land)
        val lead=phase(jump,.754)
        val leap=when(path) {
            0 -> mix(166.0,a-39,follow)
            1 -> x-11*throwArc(jump,back)
            2 -> mix(166.0,a-12,seat)
            else -> mix(166.0,a+46,lead)
        }
        val xx=if(t<jump)x else leap
        val resting=t<=jump || path==1 && t>=back
        val yy=when {
            resting -> y-3+beat(jump-.028,jump-.015,jump-.011,jump)
            path==0 -> mix(117.0,b-12+4*arc(.706,.878),follow)-25*throwArc(jump,.662)
            path==1 -> 117-3*linear(jump,back)-15*throwArc(jump,back)
            path==2 -> mix(117.0,b-1,seat)-21*throwArc(jump,land)
            else -> 117-22*lead-5*arc(jump,.654)-12*beat(.574,.667,.688,.782)-4*phase(.79,.865)
        }
        val turn=when(path){0->.603;1->.514;2->.574;else->.575}
        val d=if(t<turn || path==1 && t>.593)-1 else 1
        val perched=resting || path==2 && t>=land
        if(abs(t-turn)<.006 || path==1 && abs(t-.593)<.005) sprite(xx,yy-1,facingChick)
        else young(xx,yy,d,fly=!perched)
        sprite(x,y+1,nest)
        if(path==3) {
            val catch=.536
            val u=linear(.45,catch)
            val drift=sin(3*PI*u)*sin(PI*u)
            val px=if(t<catch)arrive(.45,catch,252.0,161.0)+7*drift else xx-5
            val py=if(t<catch)84+24*u+4*drift else yy-6
            sprite(px,py,plume,-1)
        }
    }

    // Each new leaf grows outwards from its petiole. A fruit first shows a
    // green bud; its stalk holds the same point as the branch bends.
    private fun Stage.orchardFruit(x:Double,y:Double,u:Double) {
        if(u<=0 || y>167)return
        if(u<.56) sprite(x,y,".ii/igmi/.ii",1,161)
        else if(u<.82) sprite(x,y,"..ii/.imi/iyori/.iai",1,161)
        else sprite(x,y,fruit,1,161)
    }

    private fun Stage.orchardWings(x:Double,y:Double,open:Double) {
        val stroke=sin(sec*17)*open
        for(d in -1..1 step 2) {
            val a=x+d*(2+open*(8-3*abs(stroke)))
            val b=y-2+open*(8*stroke-3)
            // Give each leaf its width across the stroke, even edge-on.
            val mx=(a+x)/2
            val my=(b+y-2)/2
            for(j in -2..2) {
                val midX=mx-j*d*(b-y+2)/11
                val midY=my+j*abs(a-x)/10
                val ink=when(j){-2,2->'i';-1->'f';0->'g';else->'m'}
                line(x+d,y-2,midX,midY,ink);line(midX,midY,a,b,ink)
            }
            dot(a,b,'i')
        }
    }

    private fun Stage.semente() {
        val path=fork
        val dropAt=.285
        val wet=.336
        val speed=10/(wet-dropAt)
        val x=leg(.0,dropAt,-21.0,104.0,546.0,speed)+leg(dropAt,.664,.0,70.0,speed,124.0)+
            leg(.664,1.0,.0,109.0,124.0,422.0)
        val y=leg(.0,dropAt,104.0,120.0,-60.0,.0)+10*beat(dropAt,.352,.361,.438)-25*phase(.412,.606)+
            24*phase(.615,.806)-15*phase(.843,.977)
        bird(sabia,x,y,tilt=.67*beat(.216,.295,.365,.44),call=t in .267.. .307 ||
            path==2 && t in .618.. .651,glide=.64*beat(.203,.261,.362,.413)+.63*beat(.576,.636,.718,.796))
        if(t<dropAt) {sprite(x,y+3,nut);return}
        if(t<wet) {sprite(104+10*linear(dropAt,wet),123+38*fall(dropAt,wet),nut);return}
        val up=phase(.376,.626)
        val down=phase(.76,.952)
        val load=if(path==0)phase(.593,.732) else .0
        val top=161-46*up+5*load+70*down
        val crown=114+.08*(161-top)
        val perch=114+.08*46
        if(t<.412) sprite(114,161+3*arc(wet,.366)+6*phase(.375,.412),nut,1,161)
        val exposed=if(down>0)1-phaseAt(top,146.0,161.0) else phase(wet,.361)
        plumageEcho(114.0,exposed,(6+9*up).roundToInt(),'j')
        plumageWake(114.0,(t-wet)*16,35.0)
        ripple(114,161,(t-.388)/.122)
        ripple(114,161,(t-.78)/.175)
        if(t<.376)return
        // Tapered trunk, bark marks in local coordinates; the same slant
        // determines the joints and the base of the crown.
        for(j in 0..(161-top).roundToInt()) {
            val a=crown-.08*j
            val r=if(j<5)1 else 2
            line(a-r,top+j,a+r,top+j,'k');line(a-r+1,top+j,a+r-1,top+j,'j')
            if(j%7!=4)dot(a+r-1,top+j,'h')
        }
        for(i in 0..2) for(d in -1..1 step 2) {
            val delay=if(d<0).013 else .0
            val bud=.426+i*.023+delay
            val grow=phase(bud,bud+.137)
            if(grow<=0)continue
            val at=.647+.041*i+delay
            val flight=path==3 && t>at
            val ripen=if(path==0)phase(.558+i*.038+delay,.64+i*.038+delay) else .0
            val recoil=if(flight)2*arc(at,at+.049) else .0
            val joint=top+9+8*i
            val base=114+.08*(161-joint)
            val a=base+d*(5+5*i)*grow
            val b=joint-7*grow+4*ripen-recoil
            if(b<=161) {
                val root=mix(a,base,((161-b)/(joint-b)).coerceIn(.0,1.0))
                line(root,min(161.0,joint),a,b,'k')
                line(root,min(161.0,joint)-1,a,b-1,'h')
            }
            if(flight) {
                // Remember the release pose analytically: the sinking trunk
                // cannot drag airborne leaves down. Show the edge on a roll.
                val q=phase(at,at+.049)
                val roll=sin((t-at)*103+d)
                val dx=leg(at,.929+.026*i,.0,139.0,105.0,548.0)
                val xx=114+.08*(37-8*i)+d*(10+5*i+dx)
                val yy=117+8*i-(15+4*i)*arc(at,.929+.026*i)+q*3*roll
                if(q*roll>.61) sprite(xx,yy-2,".......ii/...iiiigi/iiigmgii/.iiii",d)
                else sprite(xx,yy,leaf,d)
            } else if(grow>.54) {
                if(grow<.8)sprite(a+2*d,b,"..iii/igmmi/iii",d,161)
                else if(grow<.93)sprite(a+3*d,b,".....ii/..iiggi/igmgmi/immii/ii",d,161)
                else sprite(a+5*d,b,leaf,d,161)
                if(ripen>0) {
                    val h=b+2+6*ripen
                    if(b<=161)line(a,b,a+d,min(161.0,h-1),'m')
                    orchardFruit(a+d,h,ripen)
                }
            }
        }
        if(path==1 && t>.539) {
            val open=phase(.539,.618)
            val fly=.716
            if(t>.602) {
                val h=if(t<fly)top+1-6*phase(.602,.694) else 110-18*arc(fly,.978)
                young(perch+away(fly,.985,.0,148.0),h,fly=t>fly)
            }
            sprite(crown,top+1,nest,1,min(161,(top-6+7*open).roundToInt()))
            for(d in -1..1 step 2) sprite(crown+8*d*open,top+3,cup,d,min(161,(top-3+6*open).roundToInt()))
        }
        if(path==2 && t>.552) {
            val fly=.67
            val rise=phase(.552,.631)
            val a=if(t<=fly)crown else perch+leg(fly,.982,.0,147.0,35.0,514.0)
            val h=if(t<=fly)top-6*rise else 109-19*arc(fly,.931)+6*phase(.825,.947)
            if(top<=161)line(crown,top,crown,top-6*rise*(1-phase(fly,.713)),'m')
            if(t>.613)orchardWings(a,h,phase(.613,.674))
            orchardFruit(a,h,rise)
        }
    }

    override val tales: List<Tale> = listOf(
        Tale("O besouro de casaca", "Bem-te-vi", "O bem-te-vi abre o bico quando um besouro cruza seu caminho.",
            listOf("O bem-te-vi ergue o bico e engole o besouro",
                   "O besouro fecha as asas e se esconde na água",
                   "Um segundo bico recebe o almoço",
                   "O besouro passa por cima da cabeça e foge"), "day", seconds = 11.0),
        Tale("Rabiola solta", "Bem-te-vi", "O bem-te-vi alcança a rabiola de uma pipa à deriva.",
            listOf("Reboca a pipa pelo lago",
                   "A linha arrebenta e só o lacinho fica no bico",
                   "Um amigo assume o reboque",
                   "A pipa ganha vento e puxa a ave para o alto"), "dry", seconds = 14.0),
        Tale("O sol de bolso", "Bem-te-vi", "O bem-te-vi pesca uma bolinha de luz que abre raios no bico.",
            listOf("Solta o sol por cima das árvores",
                   "O sol mergulha e volta como peixe dourado",
                   "De bico em bico, um sol vira dois",
                   "Os raios viram asas e a luz voa sozinha"), secret = true, seconds = 14.0),
        Tale("Casa à deriva", "João-de-barro", "O joão-de-barro alcança a casa que boia num tronco e tenta remendá-la.",
            listOf("Assenta o barro e veda a rachadura no teto",
                   "Reforça a soleira da porta",
                   "A semente no barro brota no telhado",
                   "A bolota escapa e um peixe salta atrás dela"), "rain", seconds = 15.0),
        Tale("Dois donos de um capim", "João-de-barro", "Um casal de joões-de-barro puxa as pontas da mesma palha.",
            listOf("A palha se parte e cada um leva metade",
                   "O primeiro cede a palha ao outro",
                   "Os dois vergam a palha e plantam um broto que sai boiando",
                   "A palha cai no lago e vira jangada para um besouro"), seconds = 12.0),
        Tale("Casa com pernas", "João-de-barro", "O joão-de-barro segue uma casinha de barro nas costas de um caracol.",
            listOf("O joão-de-barro pousa no teto e pega carona",
                   "Um filhote sai da porta e acompanha o adulto",
                   "A casa abre asas e leva o caracol",
                   "O caracol se recolhe e a casa vai rolando"), secret = true, seconds = 16.0),
        Tale("Vez da abelha", "Beija-flor", "Uma abelha já está na flor quando chega o beija-flor.",
            listOf("Recua e espera a abelha voar antes de beber",
                   "Passa por cima da abelha e bebe na flor vizinha",
                   "Os dois bebem em lados opostos",
                   "Oferece a ponta do bico como poleiro"), "spring", seconds = 13.0),
        Tale("Uma gota só", "Beija-flor", "O vento vira uma pétala e o beija-flor apara a gota que cai.",
            listOf("Engole a gota e sobe de ré",
                   "Solta a gota e acompanha a queda até o lago",
                   "Passa a gota a outro beija-flor",
                   "Enche de novo a concha da pétala"), "dawn", seconds = 11.0),
        Tale("O jardim submerso", "Beija-flor", "Ao tocar o lago, o beija-flor acorda um jardim que dormia debaixo d’água.",
            listOf("Toca três botões, que se abrem um a um",
                   "O pássaro dobra as asas e sobe no cálice gigante",
                   "Cada flor solta uma borboleta",
                   "As flores voam atrás do jardineiro"), secret = true, seconds = 15.0),
        Tale("A bola e o pequenino", "Quero-quero", "Uma bola perdida vem quicando na direção do filhote de quero-quero.",
            listOf("Uma bicada manda a bola de volta",
                   "Os dois saltam sobre a bola",
                   "O adulto desvia a bola e ela boia no lago",
                   "O filhote chuta a bola depois que o adulto pula"), seconds = 12.0),
        Tale("A pinça", "Quero-quero", "O quero-quero investiga duas pinças que saem do lago.",
            listOf("O caranguejo mergulha de volta no lago",
                   "Uma pinça agarra o bico e a ave ergue o caranguejo",
                   "A ave salta e o caranguejo atravessa",
                   "O caranguejo larga uma concha que a ave recolhe"), "summer", seconds = 12.0),
        Tale("Aula de salto", "Quero-quero", "O filhote hesita quando o quero-quero salta sobre uma folha que rola.",
            listOf("O pequeno imita o salto",
                   "O adulto volta de ré e lança a folha com o pé",
                   "O pequeno surfa na folha até ela pousar",
                   "O filhote se abaixa e deixa a folha passar por cima"), seconds = 13.0),
        Tale("O último grão", "Periquito", "Dois periquitos chegam ao mesmo grão de painço que veio rolando.",
            listOf("Um empurra o grão para o outro comer",
                   "Cada bico leva metade do grão",
                   "O primeiro leva o grão e o outro vai atrás",
                   "O grão escapa e um peixinho o apanha"), seconds = 12.0),
        Tale("Canoa de folha", "Periquito", "Uma folha à deriva vira pouso para um periquito cansado.",
            listOf("A folha afunda e o periquito levanta voo",
                   "Outra ave embarca e a popa cede",
                   "O periquito ergue a folha pelo talo",
                   "A onda derruba o passageiro num banho de asa"), seconds = 13.0),
        Tale("O laço verde", "Periquito", "Entre os bicos de dois periquitos cresce um cipó impossível.",
            listOf("O cipó desenha um coração e cai no lago",
                   "Um filhote pousa na rede e a faz balançar",
                   "O arco se cobre de flores",
                   "Um passarinho atravessa a argola no ar"), secret = true, seconds = 15.0),
        Tale("A flecha azul", "Martim-pescador", "Depois de ver um peixe saltar, o martim-pescador fecha as asas e mergulha.",
            listOf("Sai com o peixe atravessado no bico",
                   "O peixe salta de novo atrás dele",
                   "Passa a pesca de bico em bico",
                   "Um segundo mergulho rende uma folha"), "day", seconds = 13.0),
        Tale("Passageira molhada", "Martim-pescador", "O martim-pescador encontra uma abelha batendo as asas na água.",
            listOf("Leva a passageira até uma folha",
                   "A abelha seca as asas e ultrapassa a ave",
                   "Outra abelha vem buscá-la e as duas voltam juntas",
                   "A abelha se aninha no topete azul"), seconds = 12.0),
        Tale("A fita do lago", "Martim-pescador", "Ao raspar o bico no reflexo, o martim-pescador puxa uma fita de água azul.",
            listOf("A fita estala e uma onda corre de volta",
                   "A ponta da fita ganha escamas e salta como peixe de prata",
                   "Duas sacudidas soltam uma chuva de gotas",
                   "A fita vira uma ponte por onde saltam três peixes"), secret = true, seconds = 15.0),
        Tale("Pitanga no ar", "Tucano", "O tucano joga a pitanga para cima e abre o bico para pegá-la.",
            listOf("Apara a pitanga e a engole de um só gole",
                   "Outro tucano passa por baixo e leva a pitanga",
                   "O tucano erra o bote e a pitanga fica boiando",
                   "O tucano rebate a pitanga duas vezes antes de comer"), seconds = 11.0),
        Tale("Debaixo do bico", "Tucano", "Um passarinho se abriga da chuva debaixo do bico do tucano.",
            listOf("O tucano acerta o passo e os dois seguem bem juntinhos",
                   "O pequeno salta para cima do bico e ganha uma carona pelo ar",
                   "O pequeno sacode a água e dispara na frente",
                   "O tucano abaixa o bico e o pingo se parte em dois"), "rain", seconds = 13.0),
        Tale("Lua de gomo", "Tucano", "O tucano encontra uma lua crescente do tamanho exato do seu bico.",
            listOf("Um toque lança a lua para o alto e ela se encaixa no bico",
                   "Com dois sopros, o tucano enche a lua",
                   "A lua cai no lago e um passarinho embarca na canoa",
                   "O tucano parte a lua em dois gomos que voam"), secret = true, seconds = 15.0),
        Tale("Quem puxa quem", "Sabiá", "O sabiá puxa uma minhoca que se estica sem sair do chão.",
            listOf("A minhoca se recolhe e o sabiá bica a toca vazia",
                   "No segundo puxão, o sabiá arranca a minhoca",
                   "Um filhote pega a outra ponta e leva a refeição",
                   "A minhoca se solta e cai no lago"), seconds = 12.0),
        Tale("Ninho no balanço", "Sabiá", "O sabiá acompanha o primeiro salto de um filhote num ninho que balança.",
            listOf("O pequeno dá a volta por cima e segue o adulto",
                   "O pequeno volta ao ninho e faz o galho balançar",
                   "O sabiá se abaixa e o filhote pousa nas suas costas",
                   "Uma pena vira penacho e o filhote sai voando na frente"), "spring", seconds = 15.0),
        Tale("Da boca ao pomar", "Sabiá", "O caroço que o sabiá deixa cair germina no meio do lago.",
            listOf("Os galhos vergam e a árvore afunda carregada de pitangas",
                   "Um filhote sai do ninho florido e voa atrás do sabiá",
                   "A pitanga do alto abre asas verdes e segue o sabiá",
                   "Do alto da copa até os galhos de baixo, as folhas levantam voo"), secret = true, seconds = 16.0)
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
