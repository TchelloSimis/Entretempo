package com.tchellosimis.entretempo

import kotlin.math.*

/** Eight regulars on the upper walk. All choreography is evaluated at the playhead. */
object Promenade : Book {
    private const val G = 150.0
    private const val T = 2 * PI
    private enum class CastMember(val namePt:String, val head:String, val suit:String,
                                 val sleeve:Char, val leg:Char, val shoe:Char, val skin:Char='f') {
        CAIO("Caio, skatista",
            "...iiiiii../..irryrrri./iirraarrri./irrrikkkki./.iikhhhihi./..ijhrhhi../...ihhhi.../....iii....",
            ".iiiiii./iblllbi./ibbwlbi./inbwwbi./inbbbbi./inbbnbi./.iiiii..", 'b','c','r','h'),
        RAUL("Raul, ciclista",
            "..iiiii../.iywyoyi./iyyyoyyoi/ioooooooi/ikkiffifi/.ikhfffi./..ikkjki./...ikki..",
            ".iiiii./igggtgi/itwwwwi/itgtggi/ittgggi/innnnni/.iiiii.", 'g','n','w'),
        DORA("Dora, corredora",
            "..ii.iii./.ikkikkki/ikkjkjkki/ikkkkkkki/.irrrrrri/ikjhfhihi/.ikjhrhi./...ijhi..",
            ".iiiii./.irwri./.irryri/.iaryri/.iarri./.innii./.innnni", 'h','h','y','h'),
        IRIS("Íris, bailarina de patins",
            ".iii...../ijjkiiii./ikkrjjjki/.irkkjjki/..ikififi/..ihfrffi/...ihffi./....iii..",
            "...iii.../..ivwvi../..ipwvi../..ipvi.../..ivwvi../.ivwvwvi./ippvvvppi", 'v','w','v'),
        NILO("Nilo, malabarista",
            "...iiii../..iryri../..irrai../.iikkkki./ikkhffifi/.ijhfffi./.ikkikiki/...ihhi..",
            ".iiiii./iaywyri/irywyri/iaywyri/iaryrai/iyyyyoi/.iiiii.", 'r','p','o'),
        ROSA("Rosa, jardineira",
            "....iiiii..../...iywwyyi.../...iooorri.../.iiyyyyyyyii./ioooooooooyi./.ijkjhfhifi../.ikkjhhfhi.../..ikjifhi....",
            ".iiiii./iytyyti/iytttti/itgggti/itgtgti/ittttti/.immmi.", 'y','m','o','h'),
        LUZ("Luz, fotógrafa",
            "..iiiii../.iwwwcwi./iwccwwwci/icciffiii/isfhihili/.iscfffi./..iiffhi./....iii..",
            ".iiiii./iovvvvi/ioiwyoi/ijoiwoi/ijooiwi/ijoooii/ijjjjji", 'o','b','w'),
        TECO("Teco, mímico",
            ".....i.../..iiirii./.irrrrrri/iaaaaaii./.ikkwwiwi/.ikcwrwi./..icwwri./...iiii..",
            ".iiiii./irraari/iwwwwwi/innnnni/iwwwwwi/innnnni/.irrai.", 'w','n','w','w')
    }
    private fun tale(who:CastMember, title:String, plot:String, a:String, b:String, c:String, d:String,
                     habitat:String="any", secret:Boolean=false, seconds:Double=13.0) =
        Tale(title, who.namePt, plot, listOf(a,b,c,d), habitat, secret, seconds)

    override val tales:List<Tale> = listOf(
        tale(CastMember.CAIO, "Bola na pista", "Uma bola quica na frente de Caio e ele dobra os joelhos.",
            "Salta com o skate por cima da bola", "Cabeceia de boné", "Devolve de voleio", "Se encolhe para a bola passar por cima", seconds=10.0),
        tale(CastMember.CAIO, "Pé no chão", "Um impulso forte demais manda o skate na frente de Caio.",
            "Corre e salta de volta na prancha", "Volta sobre as rodas de trás", "Faz a prancha girar sob os pés", "Passa à frente e abre as pernas para o skate entrar", "dry", seconds=10.0),
        tale(CastMember.CAIO, "Rodas de passarinho", "Duas asas se abrem nos eixos e tiram o skate do chão.",
            "Ganha altura de bico erguido", "Salta e reencontra a prancha no ar", "O skate recolhe as asas e vira em pleno voo", "Raspa o chão antes de subir de novo", secret=true, seconds=11.0),
        tale(CastMember.RAUL, "Uma maçã na curva", "Um solavanco lança a maçã da cesta. Raul a apara com a mão livre.",
            "Devolve a fruta à cesta", "Dá duas mordidas e guarda o miolo", "Equilibra a maçã no capacete", "Joga por cima do ombro para o bagageiro", "day", seconds=11.0),
        tale(CastMember.RAUL, "Flores de passagem", "Raul freia ao lado de Dora e oferece as flores da cesta.",
            "Dora agradece e cheira as flores", "Dora acena e Raul guarda o ramo", "Dora prende as flores no cabelo", "Dora leva a vermelha e Raul fica com a amarela", seconds=14.0),
        tale(CastMember.RAUL, "Pedal de primavera", "Pétalas brotam nos aros e a bicicleta começa a flutuar.",
            "Plana com as duas rodas no ar", "A roda dianteira puxa a bicicleta para cima", "A roda traseira levanta o banco", "O vento leva as pétalas e Raul volta à pista", "spring", secret=true, seconds=11.0),
        tale(CastMember.DORA, "Pausa para a água", "Dora recupera o fôlego e ergue a garrafinha.",
            "Bebe um gole e limpa a boca", "Esguicha água na pista", "Molha a cabeça e enxuga a testa", "Lança a garrafa por cima da cabeça e pega com a outra mão", "summer"),
        tale(CastMember.DORA, "Aula de aquecimento", "Teco observa os exercícios de Dora e tenta acompanhar.",
            "Acertam o passo no segundo salto", "Fazem dois agachamentos", "Esticam as pernas até encostar os pés", "Abrem os braços numa passada larga", "dawn", seconds=14.0),
        tale(CastMember.DORA, "Lenço no vento", "O lenço de Dora se solta e ela dispara atrás dele.",
            "Pula para pegar a ponta", "Levanta com o pé e apara com a mão", "Prende o lenço na testa", "Estica o braço, mas o vento leva o lenço", "autumn", seconds=10.0),
        tale(CastMember.IRIS, "Fita de cetim", "Íris gira a vareta e desenha no ar com uma fita de cetim.",
            "Traça um círculo em arabesque", "Passa a fita rente ao piso", "Leva a fita sobre o ombro com o joelho erguido", "Abre as pernas num salto com espiral", "dry", seconds=12.0),
        tale(CastMember.IRIS, "Dança a dois", "Íris encontra Teco e oferece a mão para uma dança de patins.",
            "Saltam de mãos dadas", "Se inclinam sem soltar as mãos", "Íris passa sob as mãos unidas e os dois trocam de lado", "Erguem os braços enquanto Íris estende a perna", seconds=13.0),
        tale(CastMember.IRIS, "Patins de lua", "Uma lua fina se forma sob os patins e leva Íris para o alto.",
            "Desliza numa perna só", "Salta e faz a lua balançar na volta", "Dá duas piruetas", "Agacha e desce até a pista", "night", secret=true, seconds=12.0),
        tale(CastMember.NILO, "Louça de circo", "Nilo faz um prato girar na ponta de uma vareta.",
            "Apara o prato como um garçom", "Domina o bamboleio e sai de prato erguido", "O prato cai de quina e Nilo corre atrás", "O prato pousa em cima do gorro", seconds=14.0),
        tale(CastMember.NILO, "Clava na palma", "Nilo apruma a clava e testa o equilíbrio.",
            "Dá uma volta e cai na mesma mão", "Gira por cima da cabeça e cai na outra mão", "Equilibra no pé e manda de volta à palma", "Sustenta no alto do gorro", "day"),
        tale(CastMember.NILO, "Eclipse de bolso", "Nilo lança duas bolinhas. Uma vira o Sol e a outra o encobre.",
            "Afasta os astros na diagonal", "Faz a Lua dar uma volta em torno do Sol", "Troca o Sol e a Lua de mão", "Faz os dois quicarem no chão", "dusk", secret=true, seconds=15.0),
        tale(CastMember.ROSA, "Um gole para o vaso", "Rosa pousa o vaso e rega um brotinho.",
            "Ampara um ramo que dá três flores", "Separa uma muda para levar", "Enfeita o chapéu com a flor", "Se inclina para sentir o perfume", seconds=15.0),
        tale(CastMember.ROSA, "Vento contra a vassoura", "Rosa junta as folhas e o vento desfaz o montinho.",
            "As folhas voltam por trás dela", "Um golpe manda tudo para o alto", "O monte se divide em duas correntes", "As folhas pousam no chapéu", "autumn", seconds=14.0),
        tale(CastMember.ROSA, "Girassol de passeio", "Uma gota faz o girassol crescer mais alto que Rosa.",
            "Rosa segura a folha enquanto o caule balança", "Rosa estica o braço e a flor cresce mais", "Rosa pega carona numa folha", "Rosa aperta uma folha e faz a corola girar", secret=true, seconds=15.0),
        tale(CastMember.LUZ, "Olha o passarinho", "Luz faz sinal com a mão livre. Teco capricha na pose.",
            "Fotografa Teco no alto do salto", "Se abaixa para captar uma reverência", "Registra um equilíbrio numa perna", "O beijo de Teco gruda na câmera", seconds=14.0),
        tale(CastMember.LUZ, "Modelo inquieta", "Uma borboleta muda de lugar quando Luz tenta enquadrá-la.",
            "Pousa no chão e Luz se abaixa", "Pousa na ponta da lente", "Sai do cabelo quando Luz leva a mão à cabeça", "Passa atrás da câmera e Luz olha para trás", "spring", seconds=14.0),
        tale(CastMember.LUZ, "Fora do retrato", "Da foto recém-revelada escapa um minúsculo pato.",
            "Se aninha no cabelo de Luz", "Voa alto e Luz bate outra foto", "Mergulha de bico no lago", "Dá a volta e segue Luz a pé", secret=true, seconds=15.0),
        tale(CastMember.TECO, "A corda teimosa", "Teco puxa uma corda que parece ter vontade própria.",
            "Teco finca os pés, mas a corda o arrasta", "Teco tropeça e se apoia na mão livre", "Enrola a corda no punho e a ergue", "Salta sobre a ponta da corda", seconds=13.0),
        tale(CastMember.TECO, "Parede de vento", "Teco esbarra numa parede invisível e procura uma saída com as mãos.",
            "Salta por cima", "É repelido, esfrega o nariz e volta", "Tateia o vão e passa agachado", "Gira o pulso e abre uma porta com os braços", seconds=13.0),
        tale(CastMember.TECO, "Degraus de ar", "Degraus surgem sob os pés de Teco e o levam para o alto.",
            "Desce pela outra escada", "Pula do último degrau e dobra os joelhos", "Desliza pela rampa e ganha velocidade", "O último degrau vira elevador", secret=true, seconds=12.0)
    )

    private fun mix(a:Double,b:Double,q:Double) = a + (b-a)*q
    private fun wave(q:Double) = sin(PI*q.coerceIn(0.0,1.0))
    private fun Stage.hold(a:Double,b:Double,c:Double,d:Double) = phase(a,b)-phase(c,d)
    private val Stage.act get() = if (t < .45) 0 else variant
    // Constant cruise outside the action; only the last part is a braking zone.
    private fun coast(q:Double):Double {
        val brake=.36
        return (if(q<brake) q*q/(2*brake) else q-brake*.5)/(1-brake*.5)
    }
    private fun Stage.stop(at:Double=108.0, a:Double=.37, b:Double=.70, right:Boolean=false, back:Boolean=false):Double {
        val enter=coast(1-linear(.0,a)); val exit=coast(linear(b,1.0))
        return at+((if(right) 268 else -28)-at)*enter+((if(right==back) 268 else -28)-at)*exit
    }
    private fun Stage.still(a:Double=.37,b:Double=.70) = hold(a-.055,a,b,b+.055)
    private fun Stage.track() = -30+300*t
    private fun flight(u:Double) = 4*u*(1-u)
    private fun Stage.air(a:Double,b:Double) = flight(linear(a,b))
    // Knees load before take-off, yield quickly at contact, then unwind.
    private fun Stage.load(a:Double,b:Double) = 2.6*hold(a-.054,a-.022,a-.021,a)+
        3.1*hold(b,b+.014,b+.016,b+.057)
    private fun ramp(x:Double,a:Double,b:Double):Double {
        val q=((x-a)/(b-a)).coerceIn(.0,1.0)
        return q*q*(3-2*q)
    }
    private fun Stage.rod(x:Double,y:Double,u:Double,v:Double,c:Char) {
        line(x-1,y,u-1,v,'i'); line(x+1,y,u+1,v,'i')
        line(x,y-1,u,v-1,'i'); line(x,y+1,u,v+1,'i'); line(x,y,u,v,c)
    }
    private fun Stage.arm(x:Double,y:Double,hx:Double,hy:Double,d:Int,sleeve:Char,hand:Char) {
        val bend=(4.0-hypot(hx-x,hy-y)*.42).coerceIn(.0,2.5)
        val ex=(x+hx)*.5-d*bend; val ey=(y+hy)*.5+bend
        rod(x,y,ex,ey,sleeve); rod(ex,ey,hx,hy,hand)
        dot(ex,ey,sleeve); dot(hx,hy,hand)
    }
    // One clock per stride, measured along the path, never in seconds. At a stop
    // the last two footprints are the actual pose marks. Do not blend a loaded
    // sole toward the pelvis during braking. Heights refer to soles, not ankles.
    private fun Stage.actor(who:CastMember,x:Double,y:Double=G,d:Int=1,pace:Double=0.0,
                            lean:Double=0.0,bend:Double=0.0,
                            front:Double=2.0,up:Double=0.0,rear:Double=-2.0,lift:Double=0.0,
                            reach:Double=3.5,high:Double=10.0,left:Double=-3.5,low:Double=9.0,
                            lead:Boolean=true,carry:Boolean=false,rest:Double?=null,
                            stairs:Boolean=false,onSteps:Boolean=stairs,faceDir:Int=d,
                            wheels:Boolean=who==CastMember.IRIS,kick:Double=.0) {
        val run=who==CastMember.DORA || who==CastMember.CAIO
        val length=if(stairs) 18.0 else if(run) 21.0 else 15.0
        val distance=(x-(rest ?: .0))*d
        val cycle=if(stairs) (x-51+4.5)/length else distance/length
        val q=cycle-floor(cycle)
        val swing=cos(T*q)*pace
        val bounce=if(run) (1-cos(T*2*(q-.125)))*.84*pace else abs(sin(T*q))*pace*.85
        val hip=y-(if(wheels) 11 else 9)-bounce+bend
        val sx=x+d*lean; val sy=hip-5+abs(lean)*.26
        val face=sx+d*lean*.36
        val hands=if(carry) .0 else pace
        val skin=who.skin
        if(lead) focus(sx,sy+1.0)
        shadow(x,G+1,if(G-y>5) 7 else 11)
        fun leg(near:Boolean,offset:Double,height:Double) {
            val p=if(near) (q+.5)%1 else q
            val duty=if(!run) .5 else if(rest==null) .36 else .5-.14*ramp(abs(distance),length*.6,length)
            val recovery=((p-duty)/(1-duty)).coerceAtLeast(.0)
            val stride=if(p<duty) (duty*.5-p)*length else -cos(PI*recovery)*duty*.5*length
            var toe:Double
            val rise:Double
            if(rest!=null) {
                // Interpolate between fixed points only during the free leg's swing.
                val plant=distance-p*length
                val mark=if(near) -length*.5 else .0
                fun sole(u:Double) = if(abs(u-mark)<.001) offset else u+length*.25
                toe=rest+d*mix(sole(plant),sole(plant+length),ramp(p,duty,1.0))
                rise=wave(recovery)
            } else {
                toe=x+d*mix(offset,stride,pace)
                rise=wave(recovery)*pace
            }
            var base=y-height*(1-pace)-rise*(if(run || stairs) 4.5 else 2.9)
            if(!near && kick>.0) {
                toe=mix(toe,x+7*d,kick); base=mix(base,y-6,kick)
            }
            if(onSteps) {
                // Pick up vertically before crossing the riser. A planted toe never
                // follows the interpolated height of the actor's center of mass.
                val landing=x-(p-.25)*length
                fun tread(z:Double) = G-4*(((z-51)/9).roundToInt().coerceIn(0,7)-
                    ((z-141)/9).roundToInt().coerceIn(0,7))
                val a=tread(landing); val b=tread(landing+length)
                base=mix(a,b,ramp(recovery,.08,.92))-rise*4.5
            }
            val ankle=base-(if(wheels) 3 else 1)
            val joint=x+(if(near) -1 else 1)*d
            val knee=(joint+toe)*.5+d*((8.6-hypot(toe-joint,ankle-hip))*.57+rise*2).coerceIn(.0,4.0)
            val ky=(hip+ankle)*.5-rise*1.1
            val col=if(near) who.leg else if(who==CastMember.DORA) 'j' else 's'
            rod(joint,hip,knee,ky,col); rod(knee,ky,toe,ankle,col)
            dot(knee,ky,col)
            val shoe=if(near) who.shoe else 'c'
            if(wheels) {
                sprite(toe+d,base,".ii../ivvi./iwwii/iyiyi",d)
            } else {
                val heel=if(recovery in .04.. .47 && rise>.15) 1 else 0
                line(toe-d,base-heel,toe+3*d,base,'i')
                line(toe,base-1-heel,toe+2*d,base-1,shoe)
                dot(toe+3*d,base-1,'i'); dot(toe-d,base-1-heel,'i')
                dot(toe,base-2-heel,if(run) 'w' else shoe)
            }
        }
        val pump=if(run) 5.0 else 4.0
        val shift=bounce-bend*.65
        arm(sx+d,sy,sx+d*mix(reach,1-swing*pump,hands),y-mix(high,if(run) 13.0-swing*2+shift else 9.0+abs(swing)+shift,hands),d,who.sleeve,skin)
        leg(false,front,up); leg(true,rear,lift)
        if(abs(lean)>1) rod(x,hip-1,sx,sy,who.sleeve)
        sprite((x+sx)*.5,hip+1,who.suit,d)
        sprite(face,sy-1,who.head,faceDir)
        if(who==CastMember.TECO) {
            val tail=sin(sec*5+x*.045)
            line(sx-2*d,sy,sx-7*d,sy+tail,'a'); line(sx-2*d,sy-1,sx-8*d,sy-1+tail,'r')
        }
        arm(sx-d,sy,sx+d*mix(left,-1+swing*pump,hands),y-mix(low,if(run) 12.0+swing*2+shift else 9.0+abs(swing)+shift,hands),d,who.sleeve,skin)
    }

    private const val BALL=".iii./iryri/irrai/iaaai/.iii."
    private const val LEAF="...i./.iyyi/iooi./iji../i...."
    private const val APPLE="...gi/.iiki/iryri/irrai/.iai."
    private const val FLOWER=".iri./irrri/iryri/.iri."
    private const val POT="iiiiii/ioyyoi/ijjoji/.ijoi./.iiii."
    private fun Stage.fly(x:Double,y:Double,d:Int=1) {
        val flap=sin(sec*14)
        sprite(x,y+1,when {
            flap>.4 -> "ii...ii/iyirioi/.ioioi./.ioioi./..iii.."
            flap<-.4 -> "...i.../iiyiyii/ioyiyoi/.ii.ii."
            else -> ".ii../.iyii/..ioi/..ii."
        },d)
    }
    private fun Stage.wing(x:Double,y:Double,d:Int,q:Double,grow:Double=1.0) {
        val tip=x+d*(5+3*abs(cos(q)))*grow
        val top=min(y-6*sin(q)*grow,G-4)
        for(j in 0..2) {
            val spread=j*grow
            rod(x,y+.5*spread,tip-d*spread,top+1.6*spread,if(j==2) 'l' else 'w')
        }
    }
    override fun play(f:Stage,index:Int) {
        with(f) {
            when(index) {
                in 0..2 -> board(index)
                in 3..5 -> cycle(index)
                in 6..8 -> runPath(index)
                in 9..11 -> dance(index)
                in 12..14 -> circus(index)
                in 15..17 -> tend(index)
                in 18..20 -> photo(index)
                in 21..23 -> mime(index)
            }
        }
    }

    // Free flight in seconds: 116 px/s² on this stretch of pavement. Endpoints
    // are the actual supports, not extrapolations of the moving catching hand.
    private fun walkArc(start:Double,end:Double,u:Double,seconds:Double) =
        mix(start,end,u)+58*seconds*seconds*u*(1-u)

    private fun Stage.looseBall() {
        val high=variant%2==1
        val strike=act==1 || act==2
        val dt=sec-5.2
        val incoming=if(high) .76 else .20
        val speed=if(high) 74.35 else 41.0
        val atHit=incoming*(speed-58*incoming)
        val bx=(if(high) 134.5 else 138.5)+dt*(if(strike && dt>0) 50 else -34)
        var age=dt+incoming
        var vy=speed
        var h0=.0
        // Roll back from the known last floor contact to find earlier bounces.
        while(age<0) {
            vy=min(101.0,vy/.85)
            age+=vy/58
        }
        if(strike && dt>=0) {
            age=dt; h0=atHit; vy=if(high) 42.0 else 72.0
        }
        var impact=sqrt(vy*vy+232*h0)
        var span=(vy+impact)/116
        while(age>=span && impact>10) {
            age-=span; vy=impact*.68; impact=vy; span=vy/58; h0=.0
        }
        val h=if(impact<=10) .0 else h0+age*(vy-58*age)
        val flat=impact>14 && h<1.2
        shadow(bx,G+1,if(h<5) 5 else 3)
        sprite(bx,G-h,when {
            flat -> ".iiiii./irryrai/iaaaari/.iiiii."
            strike && dt>=0 && dt<.05 -> ".ii./iyri/irri/irai/iaai/.ii."
            else -> BALL
        })
    }

    // Separate primaries fan out from the truck. During a roll they tuck
    // against the axle, then open as a brake before the rider returns.
    private fun Stage.truckWing(x:Double,y:Double,d:Int,beat:Double,fan:Double) {
        if(fan<=.0) return
        val flap=sin(beat)
        val tip=y+min(G-4-y,-7*flap)*fan
        val length=(9-2*abs(flap))*fan
        for(j in 2 downTo 0) {
            val tx=x+d*(length-j*1.6*fan)
            val ty=tip+j*1.55*fan
            rod(x,y,tx,ty,if(j==2) 'l' else 'w')
            dot(tx,ty,if(j==0) 'w' else 'l')
        }
        line(x,y,x+d*length*.5,y+(tip-y)*.45+fan,'c')
    }

    private fun Stage.board(id:Int) {
        val v=act
        val deck=track()+if(id==1) 7*phase(.299,.365) else .0
        var x=deck; var rise=.0; var gap=.0; var pitch=.0; var turn=.0
        var spread=.0; var crouch=.0; var lean=1.0
        var fore=3.0; var back=-4.0; var toe=.0; var heel=.0
        var reach=6.0; var high=11.0; var left=-7.0; var low=10.0
        var wings=.0; var beat=.0
        // A complete push has a fixed footprint, then an arched recovery.
        val r=deck-42*floor(deck/42)
        if(t<.21 || (id==0 && t<.32) || (id==0 && t>.79) || (id==1 && t>.772)) {
            val push=ramp(r,1.0,6.0)-ramp(r,13.0,20.0)
            back=mix(back,5-r,push)
            heel=2.4*flight(((r-13)/7).coerceIn(.0,1.0))-3*push
            crouch=push; lean+=push; low+=3*push
        }
        when(id) {
            0 -> {
                val sight=hold(.36,.429,.45,.484)
                lean+=sight; crouch+=1.5*sight; left-=sight; high+=2*sight
                when(v) {
                    0 -> {
                        val jump=air(.489,.595)
                        rise=walkArc(.0,.0,linear(.489,.595),1.06)
                        pitch=5*jump*cos(PI*linear(.489,.595))
                        crouch+=2.6*hold(.45,.467,.468,.489)+3*hold(.595,.608,.61,.65)
                        lean-=1.5*arc(.45,.53); lean+=arc(.566,.637)
                        high+=7*jump; low+=4*jump; left-=jump
                    }
                    1 -> {
                        // Bring the front seam of the cap to the descending ball.
                        val nod=hold(.476,.52,.521,.567)
                        lean+=1.8*nod-1.5*arc(.521,.598)
                        crouch+=2*arc(.45,.506)+2.4*arc(.52,.574)
                        low+=5*nod; high-=2*nod
                    }
                    2 -> {
                        val kick=hold(.476,.524,.54,.608)
                        val wind=arc(.45,.498)
                        fore+=4.5*kick-2*wind; toe+=4.6*kick+2*wind
                        lean-=2.7*kick; crouch+=2*wind+1.6*arc(.608,.652)
                        high+=5*kick; low+=3*wind; left-=kick
                    }
                    3 -> {
                        val duck=hold(.458,.512,.554,.628)
                        lean+=2.5*duck; crouch+=5.3*duck
                        reach-=3*duck; high-=6*duck; left+=duck; low-=5*duck
                        lean-=arc(.62,.685)
                    }
                }
            }
            1 -> {
                val pass=v==3
                val drift=if(pass) 12.0 else .0
                // Accelerate over .80 s on foot. Keep that horizontal speed
                // through the .90 s jump: land on the deck, or just beyond it.
                val gain=(19+drift)/1.3
                val take=117+.4*gain
                val runStart=phase(.278,.302)
                val launch=linear(.53,.62)
                val stride=hold(.297,.344,.53,.55)
                val spring=linear(.65,.722)
                val slow=linear(.62,.65)
                val brake=(drift+.15*gain)/.87
                x=when {
                    t<.45 -> track()-12*phase(.31,.438)
                    t<.53 -> deck-19+.4*gain*linear(.45,.53).pow(2)
                    t<.62 -> deck-19+gain*(.4+.9*launch)
                    pass && t<.65 -> deck+drift+.30*slow*(gain-.5*(gain+brake)*slow)
                    pass -> deck+.72*brake*(1-spring)
                    else -> deck
                }
                // The first pushing foot becomes the first running footprint.
                // Close the stride only after takeoff, not while the sole bears weight.
                val q=(min(x,take)-60)/21+.25
                val p=q-floor(q); val a=(p+.5)%1
                fun strideX(f:Double) = if(f<.46) (.23-f)*21 else -4.83*cos(PI*(f-.46)/.54)
                fun strideY(f:Double) = 4.6*wave((f-.46)/.54)
                val land=phase(.53,.552)
                if(t>=.269 && t<.552) {
                    fore=mix(3+deck-x,strideX(a),phase(.30,.337))
                    toe=mix(3*runStart,strideY(a),phase(.30,.337))+3*arc(.306,.34)
                    back=mix(-4.0,strideX(p),runStart)
                    heel=strideY(p)*runStart
                    fore=mix(fore,3.0,land); toe*=1-land
                    back=mix(back,-4.0,land); heel*=1-land
                }
                gap=-3*runStart+walkArc(.0,if(pass) .0 else 3.0,launch,.90)
                val arms=cos(T*q)*stride
                crouch+=load(.53,.62)+1.7*arc(.269,.323)-stride*(1-sin(2*T*p))*.78
                lean+=1.7*stride+1.4*arc(.296,.397)
                high+=4*stride+4*air(.53,.62); low+=2*stride+5*air(.53,.62)
                reach-=5*stride+5*arms; left+=6*stride+5*arms
                spread=.46*air(.53,.62)
                when(v) {
                    0 -> {
                        val steady=arc(.62,.722)
                        lean+=1.5*steady; low+=5*steady; high-=4*steady
                    }
                    1 -> {
                        val manual=hold(.627,.683,.752,.803)
                        pitch=5*manual; lean-=3*manual
                        high+=5*manual; low-=3*manual; left+=2*manual
                        crouch+=1.8*arc(.803,.852)
                    }
                    2 -> {
                        val flip=air(.679,.765)
                        turn=T*linear(.682,.731)
                        crouch+=load(.679,.765)
                        rise=walkArc(.0,.0,linear(.679,.734),.55)
                        gap+=walkArc(.0,.0,linear(.679,.765),.86)-rise
                        spread+=flip; high+=7*flip; low+=5*flip; lean-=2*flip
                    }
                    3 -> {
                        // Touch down in front, plant the other foot, then let
                        // the coasting deck catch up between the open legs.
                        val landAhead=hold(.592,.62,.62,.634)
                        if(t>=.62 && t<.65) {
                            val change=phase(.629,.646)
                            fore=mix(179-x,3.0,change); toe=3*arc(.629,.657)
                            back=mix(-2.0,184-x,phase(.62,.633)); heel=2.2*(1-phase(.62,.633))
                        } else if(t>=.65) {
                            back=mix(184-172-.72*brake,-4.0,phase(.65,.67))
                            toe=3*arc(.629,.657)
                        } else { fore+=landAhead; back+=2*landAhead; heel+=2.2*landAhead }
                        gap+=walkArc(.0,3.0,spring,.72)
                        val split=air(.65,.722)
                        spread+=1.35*split; lean-=2*arc(.6,.667)
                        high+=6*split; low+=7*split; crouch+=3*hold(.722,.735,.737,.774)
                    }
                }
            }
            else -> {
                beat=(sec-3.85)*9.6+PI*.5
                wings=hold(.245,.347,.842,.904)
                val cruise=phase(.348,.467)*(1-linear(.736,.835).pow(2))
                val steady=if(v==1 || v==2) hold(.461,.5,.617,.68) else .0
                rise=cruise*(14+.82*cos(beat)*(1-steady))
                crouch+=2*arc(.294,.35)+2.5*arc(.835,.886)
                lean+=1.8*arc(.263,.36); high+=4*cruise; low+=4*cruise
                when(v) {
                    0 -> {
                        val climb=hold(.47,.574,.602,.738)
                        pitch=4.6*hold(.461,.534,.559,.662)-2*arc(.663,.765)
                        rise+=16*climb; lean-=2.6*climb; high+=5*climb; left+=2*climb
                    }
                    1,2 -> {
                        val roll=v==2
                        val start=if(roll) .502 else .517; val end=if(roll) .591 else .611
                        val u=linear(start,end)
                        val leap=flight(u)
                        val dip=3*leap+1.6*arc(end,end+.047)
                        rise-=dip
                        gap=walkArc(.0,.0,u,(end-start)*11)+3*leap
                        crouch+=load(start,end)
                        if(roll) {
                            turn=T*linear(.51,.583); wings*=1-.85*hold(.499,.523,.565,.601)
                            spread=leap; lean-=2*leap; high-=4*leap; low+=4*leap
                        } else {
                            fore+=2*leap; toe+=5*leap; heel+=3*leap
                            high+=6*leap; low+=5*leap; reach-=3*leap; left+=4*leap
                        }
                    }
                    3 -> {
                        val skim=linear(.463,.563)
                        val lift=phase(.587,.712)
                        rise=rise*(1-skim*skim+lift)+6*hold(.587,.701,.718,.808)
                        pitch=-2*arc(.473,.557)+4.4*arc(.587,.72)
                        crouch+=3.4*arc(.563,.612); lean+=1.6*arc(.493,.57)-2*arc(.587,.691)
                        high-=7*arc(.506,.599); low+=4*arc(.59,.715)
                    }
                }
            }
        }
        val base=G-3-rise-abs(pitch)*.5
        fun deckY(dx:Double) = base-dx*pitch/10
        val roll=cos(turn)
        shadow(deck,G+1,(17-rise*.38).roundToInt().coerceIn(9,17))
        for(d in -1..1 step 2) {
            val dx=d*5.0
            val wy=deckY(dx)+1+1.6*roll
            truckWing(deck+dx,wy-.5,d,beat,wings)
            rect(deck+dx-1,wy-.6,3,2,'i')
        }
        rod(deck-7,deckY(-7.0)+1,deck+7,deckY(7.0)+1,if(roll<0) 'y' else 't')
        if(turn>.0 && turn<T) {
            val edge=2.5*sin(turn)
            line(deck-6,deckY(-6.0)+1+edge,deck+6,deckY(6.0)+1+edge,'i')
            line(deck-5,deckY(-5.0)+1+edge*.55,deck+5,deckY(5.0)+1+edge*.55,if(roll<0) 'r' else 'l')
        }
        for(d in -1..1 step 2) {
            dot(deck+7*d,deckY(7.0*d),'i')
            dot(deck+5*d,deckY(5.0*d)+.4+1.6*roll,'y')
        }
        actor(CastMember.CAIO,x,base-gap,lean=lean,bend=.8+crouch,
            front=fore+4*spread,up=fore*pitch/10+3*spread+toe,rear=back-3*spread,
            lift=back*pitch/10+3*spread+heel,reach=reach,high=high-crouch*.4,
            left=left,low=low-crouch*.4)
        if(id==0) looseBall()
    }

    private fun Stage.springRing(x:Double,y:Double,q:Double,bloom:Double) {
        val side=if(x<track()) -1 else 1
        for(i in 0..7) {
            val drop=.544+.012*i+(side+1)*.016
            val shed=act==3 && t>=drop
            val angle=(if(shed) (-30+300*drop)/5 else q)+i*T/8
            val radius=4.5+3.1*bloom
            val dx=radius*cos(angle); val dy=radius*sin(angle)
            var px=x+dx; var py=min(G-2,y+dy)
            val warm=i%2==0
            if(shed) {
                // Same petal and tangent as on the rim. Air drag relaxes its
                // velocity into the updraft; no second set of loose particles.
                val dt=sec-11*drop
                val fall=max(.0,11*(drop-.63))
                val lag=.17*(1-exp(-dt/.17)); val wind=dt-lag
                px=-30+300*drop+side*8+dx+(300.0/11-dy*300/55)*lag-66*wind
                py=G-5-17+58*fall*fall+dy+(116*fall+dx*300/55)*lag-9*wind+
                    2.8*sin(8*dt)*ramp(dt,.0,.32)
            } else {
                line(x+dx*.61,y+dy*.61,px,py,'m')
            }
            if(bloom<.38) dot(px,py,if(warm) 'y' else 'r')
            else sprite(px,py+1,if(warm) ".ii./iyyi/.oi." else ".ii./irri/.ai.")
        }
    }

    private fun Stage.wheel(x:Double,y:Double,q:Double,bloom:Double) {
        if(bloom>.0) springRing(x,y,q,bloom)
        sprite(x,y+5,"...iiiii.../..icwwwci../.ic.....ci./ic.......ci/iw.......wi/iw.......wi/iw.......wi/ic.......ci/.ic.....ci./..iccccci../...iiiii...")
        line(x-3*cos(q),y-3*sin(q),x+3*cos(q),y+3*sin(q),'c'); dot(x,y,'i')
        if(bloom>.35 && !(act==3 && t>.66)) dot(x,y,'y')
    }

    private fun Stage.hopApple(x:Double,sx:Double,sy:Double,bar:Double,by:Double) {
        val v=act
        val eat=v==1
        val toss=v>=2
        val catch=phase(.386,.465)
        val bite=if(eat) hold(.508,.535,.547,.572)+hold(.586,.616,.629,.655) else .0
        val put=if(toss) .0 else phase(if(eat) .659 else .548,if(eat) .747 else .657)
        val release=if(toss) phase(.59,.677) else if(eat) phase(.747,.829) else phase(.682,.768)
        val pull=if(toss) phase(.508,.565) else .0
        val flick=if(toss) linear(.565,.585) else .0
        val hand=mix(bar,x+8,catch)-1.4*bite
        val palm=mix(by,132.0,catch)+2.3*arc(.47,.512)+4*pull-6*flick*flick-
            (if(toss) 2*arc(.585,.612) else .0)
        val bx=x+11-.625*linear(.35,.375)*(1-phase(.375,.412)); val lip=by+2
        val carriedX=mix(hand,bx,put)
        val carriedY=mix(palm,lip,put)-3*flight(put)
        val hx=mix(carriedX,bar,release)
        val hy=mix(carriedY,by,release)-2*flight(release)
        val rack=x-10
        var fx=carriedX; var fy=carriedY
        if(t<=.375) {
            fx=bx; fy=lip
        } else if(t<.47) {
            // The handlebar snaps up; the basket stops at a 3.2 px nose lift.
            val u=linear(.375,.47)
            val c=sqrt(.96)
            fx=x+mix(10.375,8.0,u)
            fy=-walkArc(-(G-5-1.6-1.2-7.5*c+2),-132.0,u,1.045)
        } else if(toss && t>=.585) {
            val cap=v==2
            val end=if(cap) .664 else .69
            val u=linear(.585,end)
            fx=mix(x+8,if(cap) x+1 else rack,u)
            fy=-walkArc(-130.0,if(cap) -124.5 else -136.0,u,(end-.585)*11)
            if(t>=end) {
                if(cap) {
                    fx=sx+1+1.3*arc(.665,.718)-.8*arc(.718,.761)
                    fy=sy-9
                } else fy-=1.0*air(.69,.714)
            }
        }
        arm(sx-1,sy,hx,hy,1,'g','f')
        val fruit=when {
            eat && t>=.616 -> ".gi/.ki/iwi/.wi/iri"
            eat && t>=.535 -> "...gi/.iiki/.wwri/..wri/.irai/.iii."
            else -> "...gg/.iiki/irwri/irrri/iraai/.iii."
        }
        sprite(fx,fy,fruit)
        if(t>=.47 && (if(toss) t<.585 else put<1)) {
            dot(hx-1,hy,'f'); dot(hx+1,hy,'f')
        }
    }

    private fun Stage.exchangeFlowers(sx:Double,sy:Double,bar:Double,by:Double) {
        val v=act
        val runner=stop(129.0,.39,.706,true,true)
        val dir=if(t<.687) -1 else 1
        val pace=1-still(.39,.706)
        val step=T*(runner-129)*dir/21
        val bob=(1-sin(2*step))*.84*pace
        val swing=cos(step)*pace
        val decline=v==1; val pin=v==2; val share=v==3
        val offer=hold(.373,.476,.541,if(share) .674 else .636)
        val extend=if(decline) .0 else hold(.456,.526,.548,.616)
        val wave=if(decline) hold(.454,.514,.562,.634) else .0
        val sniff=if(v==0) hold(.548,.601,.626,.671) else .0
        val cheers=if(share) arc(.547,.649) else .0
        val hair=if(pin) phase(.544,.619) else .0
        val pinned=if(pin) phase(.62,.665) else .0
        val turn=2*phase(.662,.71)-1
        val thanks=if(decline) arc(.595,.668) else arc(.555,.628)
        val lean=(1+extend+.85*sniff+.45*thanks-.8*wave)*turn
        val wrist=6.0+3*extend+4*sniff*(1-extend)-1.4*cheers+wave*(1+1.8*sin(sec*7))-
            4*(hair-pinned)+2*pace
        val running=if(decline || pin) 5*swing else 1.5*swing
        val hand=runner+turn*(wrist-running)
        val palm=G-11-3*extend*(1-sniff)-3*cheers-10*(hair-pinned)-
            9*wave-2*pace-bob
        actor(CastMember.DORA,runner,d=dir,pace=pace,rest=129.0,lean=lean*dir,
            bend=1.2*sniff+thanks,reach=(hand-runner-lean)*dir,high=G-palm,carry=true,lead=false,
            left=-4+4*thanks+4*swing,low=10+5*thanks+2*pace+2*swing+bob)
        val stem=mix(bar+5,120.0,offer)
        val level=mix(by+2,G-14,offer)-2.8*arc(.373,.476)-
            (if(share) 3.6*arc(.545,.663) else 1.8*arc(.542,.636))
        val grip=hold(.297,.369,if(share) .675 else .638,.723)
        val hx=mix(bar,stem,grip); val hy=mix(by,level,grip)
        // A single common grip at (120,136). In the split, let the flower
        // nearest Dora travel with her; the other stays in Raul's hand.
        for(i in 0..1) {
            val held=t>=.536 && !decline && (!share || i==1)
            val spread=if(i==0) -2.4 else 2.4
            val pinX=runner+lean*1.36-2.4*turn
            val px=if(held) mix(hand,pinX,hair) else stem
            val py=if(held) mix(palm,G-22-bob,hair) else level
            val dx=spread*(1-.25*hair)+if(share) (if(held) -1 else 1)*2.2*phase(.538,.61) else .0
            val bud=px+dx
            val top=py-5.5*(1-hair)+.5*i
            if(hair<.92) {
                line(px,py,bud,top,'m'); line(px,py-1,bud+1,(py+top)*.5,'g')
            }
            sprite(bud,top+1,if(i==0) ".iyi./iyyyi/ioyoi/.ioi." else FLOWER)
        }
        if(wave>.65) {
            line(hand-1,palm,hand-1,palm-2,'h'); dot(hand+1,palm-1,'h')
        }
        arm(sx-1+2*offer,sy,hx,hy,1,'g','f')
    }

    private fun Stage.cycle(id:Int) {
        val v=act
        val x=if(id==4) stop(106.0,.37,.725) else track()
        val prop=if(id==4) still(.37,.725) else .0
        var lift=.0; var nose=.0; var back=.0; var front=.0
        var lean=.0; var shock=.0; var balance=.0; var salute=.0
        when(id) {
            3 -> {
                // Bend into the turn, pull on the bar, then absorb both hits.
                nose=3.2*linear(.36458,.375).pow(3)*(1-linear(.375,.412).pow(2))
                lean=1.2*arc(.285,.349)-1.5*arc(.349,.408)+1.7*arc(.412,.49)
                shock=1.6*arc(.312,.351)+1.9*arc(.412,.453)+1.3*arc(.47,.515)
                when(v) {
                    0 -> lean+=1.8*arc(.562,.723)
                    1 -> {
                        val bite=arc(.502,.571)+arc(.581,.651)
                        lean+=1.3*bite+1.5*arc(.673,.795); shock+=bite
                    }
                    2 -> shock+=2*arc(.664,.715)
                    3 -> lean-=1.5*arc(.566,.662)
                }
            }
            4 -> {
                lean=prop-2*arc(.263,.398)+2.1*hold(.349,.46,.546,.67)
                shock=1.4*arc(.348,.405)+1.8*arc(if(v==1) .555 else .582,.685)
            }
            else -> {
                // Once free, keep the flowers intact until they leave the frame.
                back=if(v==3) phase(.274,.389) else hold(.274,.389,.763,.826)
                front=if(v==3) phase(.248,.371) else hold(.248,.371,.749,.815)
                lift=7.5*phase(.334,.464)*(1-linear(.729,.818).pow(2))
                lean=1.5*arc(.267,.349); shock=1.5*arc(.304,.353)
                balance=hold(.373,.47,.736,.813)
                when(v) {
                    0 -> {
                        val glide=hold(.465,.592,.636,.77)
                        lift+=14*glide; nose=2.8*arc(.472,.589)-2*arc(.676,.782)
                        salute=glide; lean-=1.3*glide; shock+=2*arc(.818,.858)
                    }
                    1,2 -> {
                        val rear=v==2
                        val tip=hold(.469,.57,.701,.812)
                        lift*=1-linear(.471,.574).pow(2)
                        nose=(if(rear) -9.5 else 10.0)*tip
                        if(rear) front*=1-phase(.466,.551) else back*=1-phase(.465,.55)
                        lean+=(if(rear) .0 else -1.0)*tip
                        shock+=1.6*arc(.574,.613)+1.4*arc(.812,.861)+(if(rear) 1.2*tip else .0)
                        balance*=1-(if(rear) 1.0 else .25)*tip
                        salute=(if(rear) .0 else -.85)*tip
                    }
                    3 -> {
                        // The last few loose petals cannot carry the bike.
                        val drop=max(.0,sec-11*.63)
                        lift=max(.0,lift+9.5*phase(.464,.542)-58*drop*drop)
                        balance*=1-phase(.566,.646)
                        lean-=2*arc(.537,.643); lean+=2*arc(.672,.748)
                        shock+=2.8*arc(.63+sqrt(17.0/58)/11,.731)
                    }
                }
            }
        }
        // One rigid frame, including rack, fork, pedals and the planted shoe.
        val s=nose/16; val c=sqrt(1-s*s)
        val y=G-5-lift-abs(nose)*.5
        fun u(dx:Double,dy:Double) = x+c*dx+s*dy
        fun w(dx:Double,dy:Double) = y-s*dx+c*dy
        val q=x/5
        for(d in -1..1 step 2) {
            val axle=u(8.0*d,.0); val center=w(8.0*d,.0)
            shadow(axle,G+1,(10-(G-5-center)*.5).roundToInt().coerceIn(4,10))
            wheel(axle,center,q,if(d==1) front else back)
        }
        val seat=u(-3.0,-6.5); val hip=w(-3.0,-6.5)
        val bar=u(6.0,-7.5); val by=w(6.0,-7.5)
        val pedal=u(-1.0,-1.0); val crank=w(-1.0,-1.0)
        if(id==3) {
            rod(u(-13.0,-7.0),w(-13.0,-7.0),u(-7.0,-7.0),w(-7.0,-7.0),'k')
            line(u(-10.0,-7.0),w(-10.0,-7.0),u(-8.0,.0),w(-8.0,.0),'s')
            line(u(-13.0,-7.0),w(-13.0,-7.0),u(-13.0,-10.0),w(-13.0,-10.0),'i')
        }
        rod(u(-8.0,.0),w(-8.0,.0),seat,hip,'r'); rod(seat,hip,bar,by+2,'o')
        rod(bar,by+2,pedal,crank,'r'); rod(pedal,crank,u(-8.0,.0),w(-8.0,.0),'a')
        rod(bar,by,u(8.0,.0),w(8.0,.0),'c'); rod(seat,hip,pedal,crank,'r')
        rect(seat-2,hip,5,2,'i'); line(bar-2,by,bar+1,by,'i')
        for(i in 0..1) {
            val a=x*.135+i*PI-asin(s)
            val axleX=pedal+cos(a)*2.8; val axleY=crank+sin(a)*2.8
            line(pedal,crank,axleX,axleY,'c'); rect(axleX-1,axleY,3,1,'i')
            val px=mix(axleX,102.0,prop*i); val py=mix(axleY-1,G,prop*i)
            val knee=(seat+px)*.5+max(1.0,5.3-.34*hypot(px-seat,py-hip))
            val ky=(hip+py)*.5-1.9
            rod(seat,hip,knee,ky,if(i==1) 'b' else 's'); rod(knee,ky,px,py-1,'n')
            sprite(px+1,py,"iwwi/iiii")
        }
        val bob=if(id==3 && v==2) 1-hold(.618,.659,.717,.762) else 1-prop
        val sx=seat+3+lean; val sy=hip-5+shock+.48*sin(q*1.35)*bob
        arm(sx,sy,bar,by,1,'g','f')
        if(lean>1) rod(seat,hip-1,sx,sy,'g')
        sprite((sx+seat)*.5,hip+1,CastMember.RAUL.suit); sprite(sx+1,sy-1,CastMember.RAUL.head)
        focus(sx,sy+2)
        when(id) {
            3 -> hopApple(x,sx,sy,bar,by)
            4 -> exchangeFlowers(sx,sy,bar,by)
            else -> {
                val hx=mix(bar,sx-6-2*salute,balance)
                val hy=mix(by,sy-4+4*salute,balance)
                arm(sx-1,sy,hx,hy,1,'g','f')
            }
        }
        if(id!=5) {
            val basket=if(id==3) x+11-.625*linear(.35,.375)*(1-phase(.375,.412)) else bar+5
            line(bar,by,basket-2,by+1,'s')
            sprite(basket,by+5,"iiiiiii/iyoyoyi/ioyoyoi/.ijjji./..iii..")
        }
    }

    // Dora is 21–22 px tall. Work in seconds; jump height and the much
    // shorter compression stroke share the same speed at the ground.
    private const val WALK_G = 124.0
    private fun Stage.walkRise(a:Double,b:Double,seconds:Double):Double {
        val s=linear(a,b)*(b-a)*seconds
        return .5*WALK_G*s*((b-a)*seconds-s)
    }
    private fun Stage.walkSpring(a:Double,b:Double,seconds:Double):Double {
        val speed=.5*WALK_G*(b-a)*seconds
        val depth=min(3.0,speed*.055)
        val stroke=2*depth/speed
        val s=if(t<a) (a-t)*seconds else (t-b)*seconds
        if(s<=0) return .0
        if(s>=stroke) return depth*(1-ramp(s,stroke,stroke+if(t<a) .23 else .26))
        val u=s/stroke
        return depth*u*(2-u)
    }

    private fun Stage.runPath(id:Int) {
        when(id) {
            6 -> waterBreak()
            7 -> { warmup(true); warmup(false) }
            else -> scarf()
        }
    }

    private fun Stage.waterBreak() {
        val v=act; val x=stop(b=.69); val pace=1-still(b=.69)
        val stride=T*(x-108)/21
        val swing=cos(stride)*pace
        val bob=.84*(1-cos(2*stride-PI*.5))*pace
        val pant=hold(.28,.37,.42,.50)
        val breath=pant*sin(sec*5)
        val raise=hold(.35,.446,.61,.69)
        val sip=if(v==0) hold(.455,.513,.586,.632) else .0
        val jet=if(v==1) hold(.453,.51,.609,.656) else .0
        val bath=if(v==2) hold(.453,.51,.605,.656) else .0
        val lob=if(v==3) hold(.454,.51,.605,.665) else .0
        val wipe=when(v) {
            0 -> hold(.61,.647,.653,.69)
            2 -> hold(.605,.641,.661,.7)
            else -> .0
        }
        val prepare=if(v==3) walkSpring(.519,.597,13.0) else .0
        val swallow=if(v==0) arc(.536,.578) else .0
        val look=if(v==1) arc(.609,.704) else .0
        val lean=1+2*pant+.45*breath-2*sip-.8*swallow-lob+1.8*look
        val bend=pant+.65*breath+2.8*bath+prepare*.58+look
        val shoulder=G-14+bend+abs(lean)*.26-bob
        val tilt=if(v==0) hold(.508,.546,.57,.593) else .0
        val angle=-(1.5+.47*tilt)*sip+2.05*jet-1.95*bath
        var reach=5+raise-1.3*swing
        var high=11+3*raise+bob-1.4*swing
        var left=-4+2.8*swing
        var low=10+bob+2*swing-2*pant
        // The cap stays at the mouth even as she tips the bottom up.
        reach=mix(reach,.36*lean+2.7-3*sin(angle),sip)
        high=mix(high,G-shoulder+2-3*cos(angle),sip)
        reach=mix(reach,7.0,jet); high=mix(high,16.0,jet)
        reach=mix(reach,4.0,bath); high=mix(high,22.1,bath)
        left=mix(left,2+.36*lean,wipe)
        low=mix(low,G-shoulder+(if(v==2) 4.0 else 2.0),wipe)
        val toss=if(v==3) linear(.519,.597) else .0
        if(v==3) {
            val receive=hold(.535,.585,.616,.69)
            val cast=phase(.519,.558)
            high=mix(high,17-prepare-7*cast,lob)
            reach=mix(reach,6.0,lob)
            left=mix(left,-6.0,receive)
            low=mix(low,17-prepare,receive)
        }
        if(v==1) {
            // First impact at x=127.57. Her next near shoe plants at x=123.75
            // after half a stride and breaks up the puddle with its toe.
            val step=.69+.31*sqrt(10.5*2*.36*.82/160)
            val wet=hold(.54488,.602,step,step+.01)
            if(wet>.0) line(127-3*wet,G,127+4*wet,G,'b')
            if(wet>.4) line(127-2*wet,G,127+wet,G,'l')
            val age=(t-step)*13
            if(age in .0.. .25) dot(127+12*age,G-.5*WALK_G*age*(.25-age),'l')
        }
        actor(CastMember.DORA,x,pace=pace,rest=108.0,front=4.0,lean=lean,bend=bend,
            reach=reach,high=high,left=left,low=low,carry=true)
        // After release the two arms may move independently of the bottle.
        val bx=when(toss) { .0 -> x+lean+reach; 1.0 -> x+lean+left; else -> x+6-12*toss }
        val by=when(toss) { .0 -> G-high; 1.0 -> G-low; else -> G-17-walkRise(.519,.597,13.0) }
        val dx=sin(angle+T*toss); val dy=-cos(angle+T*toss)
        val nozzle=bx+3*dx; val tip=by+3*dy
        rod(bx-2*dx,by-2*dy,bx+2*dx,by+2*dy,'l')
        line(bx-2*dx+dy,by-2*dy-dx,bx+dx+dy,by+dy-dx,'b')
        dot(bx-dx,by-dy,'w'); dot(nozzle,tip,'w')
        if(toss==.0 || toss==1.0) dot(bx,by,'h')
        if(t>=.514 && (jet==1.0 || bath==1.0)) {
            // The hold outlasts the last impact. In the bath branch the hair
            // interrupts the jet; only a rivulet continues round the temple.
            val cool=v==2
            val floorY=if(cool) shoulder-8 else G
            val speed=if(cool) 6.0 else 25.0
            val fall=(sqrt((speed*dy).pow(2)+2*WALK_G*(floorY-tip))-speed*dy)/WALK_G
            for(i in 0..13) {
                val age=(t-.514-i*.0036)*13
                if(age<0) break
                val vx=speed*dx*(1+.06*(i%3-1))
                val u=min(fall,age)
                val px=nozzle+vx*u; val py=tip+speed*dy*u+.5*WALK_G*u*u
                val elapsed=age-fall
                if(elapsed<0) {
                    line(px,py,px-vx*min(.022,u),py-(speed*dy+WALK_G*u)*min(.022,u),if(i%3==0) 'w' else 'l')
                } else if(cool) {
                    val side=if(i%3==0) -1 else 1
                    val run=ramp(elapsed,.0,.125)
                    if(elapsed<.31) dot(mix(px,x+lean+side*4,run),floorY+2*run+4*ramp(elapsed,.12,.31),'l')
                } else if(elapsed<.204 && i%3!=1) {
                    val h=.5*WALK_G*elapsed*(.204-elapsed)
                    dot(px+(if(i%3==0) -10 else 12)*elapsed,G-h,'w')
                }
            }
        }
    }

    private fun Stage.warmup(teacher:Boolean) {
        val v=act
        val mark=if(teacher) 108.0 else 131.0
        val px=if(teacher) stop() else stop(mark,.39,.70,true,true)
        val lag=if(teacher) .0 else .011
        val cue=if(teacher) arc(.343,.456) else arc(.385,.479)
        val first=.495+lag
        // Teco watches the first count and catches the second one on time.
        val hop=if(v==0) air(first,first+.044)+air(.601,.652) else .0
        val height=if(v==0) walkRise(first,first+.044,14.0)+walkRise(.601,.652,14.0) else .0
        val load=if(v==0) walkSpring(first,first+.044,14.0)+walkSpring(.601,.652,14.0) else .0
        val squat=if(v==1) .78*hold(.456+lag,.497+lag,.504+lag,.548+lag)+hold(.559,.602,.616,.661) else .0
        val extend=if(v==2) hold(.475+lag,.551+lag,.595,.652) else .0
        val heel=if(v==2) hold(.456+lag,.515+lag,.622,.668) else .0
        val plant=if(v==3) hold(.459+lag,.51+lag,.625,.671) else .0
        val step=if(v==3) arc(.459+lag,.51+lag)+arc(.625,.671) else .0
        val lunge=if(v==3) hold(.508+lag,.558+lag,.584,.627) else .0
        val shift=3*lunge-1.35*heel
        val dir=if(teacher || t>.69) 1 else -1
        val pivot=if(teacher) .0 else arc(.667,.713)
        val salute=if(teacher) arc(.654,.723) else arc(.682,.751)
        val lean=(.5+1.5*lunge-heel+1.6*squat)*(1-pivot)
        // Only the unloaded foot changes marks. The two toe tips meet at 119.5.
        actor(if(teacher) CastMember.DORA else CastMember.TECO,px+dir*shift,G-height,dir,
            1-still(if(teacher) .37 else .39,.70),rest=mark+dir*shift,
            lean=lean,bend=4.6*squat+3*lunge+load+.7*pivot,
            front=2+4*hop+6*plant+2*heel+4.5*extend-shift-pivot,up=5*heel+1.5*extend+2*step+2*pivot,
            rear=-2-4*hop-shift+pivot,reach=4+2*squat+3*lunge+2*hop-2*pivot,
            high=11+8*cue+10*hop+6*heel-3*extend+2*squat+6*lunge-load+8*salute,
            left=-4-2*heel+10*squat-3*lunge-2*hop+2*pivot,
            low=10+11*hop+4*squat+6*lunge+5*extend-load,lead=teacher)
    }

    private fun Stage.scarf() {
        val v=act; val x=track()
        val stride=T*x/21
        val gust=phase(.273,.446)
        val chase=hold(.275,.433,.631,.751)
        // Leave on the last rear support and land at the next full stride.
        val jump=if(v==0) walkRise(.51,.59,10.0) else .0
        val load=if(v==0) walkSpring(.51,.59,10.0) else .0
        val tuck=if(v==0) hold(.51,.527,.575,.59) else .0
        val toe=if(v==1) hold(.567,.58,.58,.59) else .0
        val brace=if(v==1) hold(.541,.574,.58,.62) else .0
        val miss=if(v==3) hold(.464,.554,.575,.661) else .0
        val wrap=if(v==2) phase(.548,.652) else .0
        val tie=if(v==2) hold(.548,.652,.673,.729) else .0
        val take=when(v) {
            1 -> hold(.585,.654,.666,.749)
            2 -> hold(.466,.548,.673,.729)
            else -> hold(.466,.55,.577,.683)
        }
        val catchAt=when(v) { 1 -> .654; 2 -> .548; else -> .55 }
        val held=if(v==3) .0 else phase(catchAt,catchAt+.064)*(1-tie)
        val swing=cos(stride)*(1-tuck)
        val bob=(1-cos(2*stride-PI*.5))*.84*(1-tuck)
        val lean=1.2+1.1*chase-3.1*brace+1.4*miss-1.2*tuck
        val y=G-jump
        val head=x+1.36*lean
        val neck=y-14-bob+load+abs(lean)*.26
        val reach=mix(mix(1-4*swing,5.3,held),6.8,take)*(1-tie)+(.36*lean+3)*tie
        val high=mix(mix(12-2*swing+bob,11+bob,held),19-2*miss-load,take)*(1-tie)+(y-neck+5)*tie
        val hand=x+lean+reach; val palm=y-high
        actor(CastMember.DORA,x,y,pace=1-tuck,lean=lean,bend=load,
            front=5.0,up=3.0,rear=-5.0,lift=4.0,kick=toe,
            reach=reach,high=high,left=mix(-1+5*swing,-6.0,max(tuck,toe)),
            low=12+2*swing+bob+4*toe-load,carry=true)

        // The loose end flips up over her head before the knot breaks free.
        // Follow the near end, not the far edge of a strip crossing her face.
        var tip=mix(head-3,x+19,gust)
        var ty=mix(neck-1,G-27,gust)-6*arc(.273,.446)
        val takeoff=.578
        val capture=phase(.45,catchAt)
        when(v) {
            1 -> {
                val drop=linear(.45,takeoff)
                val lob=linear(takeoff,catchAt)
                // At full extension the shoe occupies x+6..x+10, y=G-6..G-8.
                // A short, drag-limited toss after the toe has touched the knot.
                tip-=10*ramp(drop,.0,1.0)
                ty+=19.5*drop*drop
                if(t>=takeoff) {
                    tip=x+9+.1*lob+1.8*flight(lob)
                    ty=G-7.5-11.5*lob-7*flight(lob)
                }
            }
            3 -> {
                val blow=coast(linear(.554,.851))
                tip+=106*blow-4.2*capture
                ty+=8*capture-16*blow-6*arc(.554,.731)
            }
            else -> {
                val grab=if(v==0) 7.9 else 9.1
                tip=mix(tip,x+grab,capture)
                ty=mix(ty,G-19-(if(v==0) 9.92 else .0),capture)-3*arc(.45,catchAt)
            }
        }
        if(t>=catchAt && v!=3) {
            tip=if(wrap==1.0) head+3 else hand
            ty=if(wrap==1.0) neck-5 else palm
        }
        val turn=PI*(1-phase(.219,.355)+wrap)
        val flare=if(v==3) arc(.524,.671) else brace
        var px=tip; var py=ty
        for(i in 1..13) {
            val fixed=if(i<=7) wrap else .0
            val curve=(.42*sin(sec*7-i*.57)+.11-.48*flare)*(1-fixed)
            val angle=turn+curve
            val xx=px+cos(angle); val yy=py-sin(angle)
            line(px,py-1,xx,yy-1,'i'); line(px,py+1,xx,yy+1,'o')
            line(px,py,xx,yy,if(i==11 || i==2) 'w' else 'y')
            px=xx; py=yy
        }
        if(t>=catchAt && v!=3 && wrap<.95) dot(hand,palm,'h')
    }

    private fun Stage.duet() {
        val v=act
        val offer=hold(.323,.401,.66,.691)
        val answer=hold(.353,.401,.66,.691)
        val swap=if(v==2) PI*phase(.462,.656) else .0
        val cross=sin(swap); val side=cos(swap)
        val turn=if(side<0) -1 else 1
        val jump=if(v==0) air(.526,.592) else .0
        val height=if(v==0) walkRise(.526,.592,13.0) else .0
        val load=if(v==0) walkSpring(.526,.592,13.0) else .0
        val dip=if(v==1) hold(.46,.547,.58,.658) else .0
        val arch=if(v==1) arc(.503,.65) else .0
        val tail=if(v==3) hold(.486,.57,.599,.65) else .0
        val raise=if(v==3) hold(.453,.533,.584,.657) else .0
        val offset=stop(112.0,.401,.705,back=true)-112
        val radius=(8+.7*dip)*side-turn*offset
        val x=120-radius; val px=120+radius
        val y=G-height; val back=y-3.2*cross
        val gripX=120-5*cross
        val gripY=y-14-7*raise-9*cross+load+3*dip
        // Push away backwards, eyes on the other skater. Reversing both
        // profiles at rest would snap Teco's scarf across the pair.
        val farewell=arc(.666,.771)
        val release=1-.45*arc(.665,.73)
        val dir=turn
        val lean=(1-2.6*dip+1.5*tail)*release*abs(side)
        val counter=(1-2.6*dip-1.7*tail)*release*abs(side)
        val stride=sin(radius*.21)*(1-offer)
        val bow=arc(.401,.457)
        // Both forearms end at the very same point. Teco travels on the far
        // edge of the path; Iris folds under the arch on the near side.
        val hand=mix(5*release,dir*(gripX-x)-lean,offer)
        val glove=mix(5*release,dir*(px-gripX)-counter,answer)
        val high=mix(12+2*stride+7*farewell,y-gripY,offer)
        val other=mix(12-2*stride+6*farewell,back-gripY,answer)
        val width=abs(side)*release
        if(cross>.15) shadow(px,back+1,7)
        actor(CastMember.TECO,px,back,-dir,wheels=true,lean=counter,bend=load+2*dip+tail+.8*bow,
            front=2*width+2*jump,up=3*jump+max(.0,-stride),
            rear=(-2-4*jump-2*tail)*width+stride,lift=5*jump+4*cross+max(.0,stride),
            reach=glove,high=other,left=(-6-2*dip)*width,low=11+8*jump+7*raise+6*arch+9*cross-load,
            lead=false)
        actor(CastMember.IRIS,x,y,dir,lean=lean,bend=1+load+2*dip+3.7*cross+bow-tail,
            front=(2-tail)*width+2*jump,up=3*jump+max(.0,stride),
            rear=(-2-7*tail-4*jump)*width-stride,lift=9*tail+4*jump+max(.0,-stride),
            reach=hand,high=high,left=(-6-2*tail)*width,low=12+8*jump+7*raise+6*arch-4*cross-load)
        if(offer==1.0 && answer==1.0) {
            // Keep the clasp visible over the bowed head, not over the faces.
            line(gripX-1,gripY,gripX+1,gripY,'w'); dot(gripX-turn,gripY,'f')
        }
    }

    private fun Stage.dance(id:Int) {
        when(id) {
            9 -> satin()
            10 -> duet()
            else -> moonSkates()
        }
    }

    private fun Stage.satin() {
        val v=act; val x=track()
        val ready=hold(.233,.401,.727,.839)
        val pose=hold(.455,.542,.613,.719)
        val arabesque=if(v==0) pose else .0
        val skim=if(v==1) pose else .0
        val shoulder=if(v==2) pose else .0
        val coil=if(v==3) pose else .0
        val split=if(v==3) air(.52,.598) else .0
        val load=if(v==3) walkSpring(.52,.598,12.0) else .0
        val y=if(v==3) G-walkRise(.52,.598,12.0) else G
        val skate=sin(x*.144)*(1-pose)
        val lean=1+skate+1.7*arabesque+1.5*skim-1.7*shoulder
        val theta=.18+.23*sin(sec*3)*(1-pose)+when(v) {
            0 -> T*phase(.45,.714)
            1 -> -1.22*skim
            2 -> 2.34*shoulder
            else -> .82*coil
        }
        val right=6*cos(theta)
        val high=12+3*ready+2*skate+4*sin(theta)+3*shoulder-1.6*skim-load
        val ax=x+lean+right; val ay=y-high
        val tip=ax+6*cos(theta); val top=ay-6*sin(theta)
        var px=tip; var py=top
        // A closed loop behind the supporting leg, a floor sweep, a loose
        // drape over the shoulder or a tightening spiral above the split.
        // Each link is a pixel of satin; the tip can slide, not sink or stick.
        for(i in 1..31) {
            val u=(i-.5)/31.0
            val wave=.46*sin(sec*5-u*8)+ready*(.43*sin(sec*3-u*5)-.38)
            val curl=when(v) {
                0 -> -1.39+5.78*u
                1 -> .48+.45*sin(sec*4-u*7)
                2 -> -.96+2.31*u+.34*sin(sec*3-u*7)
                else -> -.57-8.5*u*u
            }
            val delay=.012*u
            val phi=mix(wave,curl,hold(.455+delay,.562+delay,.593+delay,.719+delay))
            val yy=min(G-1,py+sin(phi))
            val xx=if(yy==G-1 && py==G-1) px-1 else px-cos(phi)
            line(px,py+1,xx,yy+1,'i')
            line(px,py,xx,yy,if(i>25) 'y' else 'r')
            if(i%4==0) dot(px,py,if(i>25) 'w' else 'o')
            px=xx; py=yy
        }
        rod(ax,ay,tip,top,'w')
        actor(CastMember.IRIS,x,y,lean=lean,bend=1+4*skim+load,
            front=2+1.7*skate+5*skim+3*shoulder+6*split,up=2*max(.0,skate)+4*skim+7*shoulder+4*split,
            rear=-2+1.7*skate-6*arabesque-6*split,lift=2*max(.0,-skate)+9*arabesque+4*split,
            reach=right,high=high,left=-6-2*arabesque+3*shoulder,
            low=12-2*skate+6*arabesque+8*shoulder+6*split+3*skim-load)
    }

    private fun Stage.moonSkates() {
        val v=act; val x=track()
        val afloat=hold(.317,.442,.687,.805)
        val board=hold(.252,.369,.713,.828)
        val sail=if(v==0) hold(.455,.552,.618,.706) else .0
        val dive=if(v==3) phase(.473,.65) else .0
        val fold=if(v==3) hold(.451,.516,.656,.715) else .0
        val spin=if(v==2) phase(.461,.687) else .0
        val turns=spin*T*2
        val close=if(v==2) hold(.465,.519,.629,.691) else .0
        val jump=if(v==1) air(.518,.602) else .0
        val load=if(v==1) walkSpring(.518,.602,12.0) else .0
        val push=if(v==1) arc(.602,.658) else .0
        // The runner coasts at a fixed height while she is in free flight.
        // It gives under the landing wheels, then lifts them on the rebound.
        val recoil=if(v==1) 3*push-arc(.658,.706) else .0
        val h=afloat*(17+11*sail-recoil)*(1-dive)
        val moon=G-h
        val y=if(v==1) moon-walkRise(.518,.602,12.0) else moon
        val brace=if(v==3) arc(.65,.69) else arc(.805,.845)
        val platform=board*(1-ramp(dive,.78,1.0))
        val w=(12*platform).roundToInt()
        if(w>0) for(i in -w..w) {
            val u=abs(i)/12.0
            val horn=6*max(.0,(u-.42)/.58).pow(2)
            val top=min(G,moon+1-horn)
            val bottom=min(G,top+4*max(.0,1-u*u))
            line(x+i,top,x+i,bottom,'o')
            line(x+i,top,x+i,mix(top,bottom,.55),'y')
            dot(x+i,top,if(abs(i)==w) 'y' else 'w')
        }
        val glide=sin(x*.144)*(1-platform)*(1-fold)
        val d=if(cos(turns)<0) -1 else 1
        val width=abs(cos(turns))
        val lean=(1+glide+1.3*sail+1.6*fold)*width
        val bend=1+load+3.2*fold+1.6*brace+.8*push-sail
        val arm=(6-3*close)*width
        val high=12+2*glide+5*afloat+3*sail+6*close-5*fold-load
        val low=12-2*glide+7*jump+4*sail+10*close-3*fold-load
        actor(CastMember.IRIS,x,y,d,lean=lean,bend=bend,
            front=(2+1.7*glide+5*jump)*(1-close)*width,up=2*max(.0,glide)+6*jump,
            rear=(-2+1.7*glide-6*sail-5*jump)*width,lift=2*max(.0,-glide)+8*sail+6*jump+5*close,
            reach=arm,high=high,left=-arm,low=low)
        // The bun crosses the back of the head on the far half-turn.
        if(sin(turns)<-.58) {
            val face=x+1.36*d*lean
            sprite(face,y-17+bend+abs(lean)*.26,"..iiii.../.ikkkkii./ikkjjjjki/ikkjjjkki/ikkkkkkki/.irrrrrri/..ihhhi../...iii..",d)
        }
    }

    // A blue foot ring, white lip and a single painted red seed. When the
    // plate tips over we see the glazed face; the seed then tracks the roll.
    // At 22 px to the crown, g ≈ 125 px/s². Durations here are seconds.
    private fun niloHeight(start:Double,end:Double,seconds:Double,u:Double) =
        mix(start,end,u)+62.5*seconds*seconds*u*(1-u)

    private fun walkCrown(x:Double,lean:Double,bend:Double,pace:Double,rest:Double=119.0) =
        G-22+bend+.26*abs(lean)-.85*abs(sin(T*(x-rest)/15))*pace

    private fun Stage.china(x:Double,y:Double,slope:Double,face:Double,spin:Double) {
        // One full column per sample: even the wobbling lip stays watertight.
        for(i in -7..7) {
            val h=(sqrt((49-i*i).toDouble())*face).roundToInt()
            val bottom=h+if(abs(i)<5) 2 else 1
            val axis=y+slope*i
            line(x+i,axis-h-1,x+i,axis+bottom,'i')
            if(abs(i)<7) {
                line(x+i,axis-h,x+i,axis+bottom-1,'b')
                line(x+i,axis-h,x+i,axis+h,'w')
            }
        }
        fun glaze(dx:Double,dy:Double,c:Char) = dot(x+dx,y+slope*dx+face*dy,c)
        if(face>.20) {
            for(i in 0..27) {
                val a=i*T/28
                glaze(5*cos(a),5*sin(a),'b')
            }
            for(i in 0..4) {
                val a=spin+i*T/5
                glaze(2*cos(a),2*sin(a),'r'); glaze(3*cos(a),3*sin(a),'o')
            }
            glaze(.0,.0,'y')
        }
        val seed=5*cos(spin)
        glaze(seed,5*sin(spin),'r'); glaze(seed+1,5*sin(spin),'o')
    }

    private fun Stage.plate(x:Double,pace:Double) {
        val v=act
        val toss=v!=1
        val show=phase(.26,.39)
        val balance=show*(1-phase(.459,.493))
        val tremor=if(!toss) hold(.46,.52,.548,.625) else .0
        val brace=if(!toss) hold(.49,.553,.624,.696) else .0
        val launch=.52
        val land=when(v) { 2->.604; 3->.592; else->.598 }
        val endX=when(v) { 0->109.5; 2->153.0; else->120.36 }
        val endH=when(v) { 0->15.0; 2->8.0; else->23.74 }
        val duration=(land-launch)*14
        val speed=62.5*duration+(endH-32)/duration
        val vx=(endX-126)/duration
        val load=if(toss) phase(.463,.499) else .0
        val drive=linear(launch-12/speed/14,launch)
        val push=drive*drive*load
        val clear=if(toss) phase(launch,.573) else .0
        val catch=if(v==0 || v==3) hold(land,land+.009,land+.011,land+.053) else .0
        val serve=if(v==0) phase(.525,.59) else .0
        val bow=if(v==0) hold(.632,.683,.691,.76) else .0
        val salute=if(v==3) hold(.602,.656,.68,.762) else .0
        val chase=if(v==2) phase(.556,.623) else .0
        val stride=cos(T*(x-119)/15)*pace*chase
        val wobble=sin(sec*10.5)
        val lean=1-serve+1.4*bow+2.2*chase+tremor*wobble
        val bend=2.6*(load-push)+2*catch+brace+chase*.5+2.4*bow
        val high=10+6*show-3*load+6*push-9*clear+2*phase(.591,.67)*(1-clear)+stride
        val reach=6+.7*wobble*(balance+tremor)+vx*6/speed*(push-load)+2*chase
        val left=-5-4.5*serve+11*brace+1.5*salute-2*chase
        val low=10+3*serve-2*bow-2*catch+6*brace+11*salute-2*stride
        val hx=x+lean+reach; val hy=G-high
        val tilt=.52*(1-show)+wobble*(.07*balance+.19*tremor)+clear*(.89+.12*stride+.49*bow-.33*salute)
        val tip=hx+11*sin(tilt); val top=hy-11*cos(tilt)
        actor(CastMember.NILO,x,pace=pace,lean=lean,bend=bend,rest=119.0,carry=true,
            reach=reach,high=high,left=left,low=low,faceDir=if(v==0 && t in .551.. .728) -1 else 1)
        rod(hx,hy,tip,top,'o'); dot(tip,top,'y')
        if(brace>.0) dot(x+lean+left,G-low,'f')
        var face=.19*balance+.39*tremor
        var px=tip; var py=top-2-(7*face).roundToInt()
        var slope=(.11*balance+.37*tremor)*sin(sec*10.5+1)
        var spin=sec*10
        if(toss && t>=launch) {
            val u=linear(launch,land)
            val dt=max(.0,(t-land)*14)
            px=mix(126.0,endX,u)
            py=G-niloHeight(32.0,endH,duration,u)
            spin=10*min(sec,land*14)
            if(v==2) {
                // The rim comes upright; restitution falls on each contact.
                face=.86*phase(.527,.594)
                px+=vx*dt-.4*dt*dt
                py-=niloHeight(.0,.0,.44,(dt/.44).coerceIn(.0,1.0))+
                    niloHeight(.0,.0,.21,((dt-.44)/.21).coerceIn(.0,1.0))
                spin+=(px-endX)/7
                shadow(px,G+1,(11*ramp(G-py,36.0,8.0)).roundToInt())
            } else if(t>=land) {
                val hat=v==3
                px=if(hat) x+lean*1.36 else x+lean+left
                py=if(hat) walkCrown(x,lean,bend,pace)-2 else G-low-2
                slope=.12*sin(18*dt)*exp(-5*dt)
                spin+=2*(1-exp(-5*dt))
                if(!hat) line(px-2,py+3,px+2,py+3,'f')
            }
        }
        china(px,py,slope,face,spin)
    }

    private fun Stage.club(x:Double,pace:Double) {
        val v=act
        val launch=.514
        val land=when(v) { 2->.614; 3->.603; else->.608 }
        val endX=when(v) { 1->110.5; 2->128.0; 3->120.36; else->127.0 }
        val endH=when(v) { 2->14.0; 3->28.74; else->22.0 }
        val duration=(land-launch)*13
        val speed=62.5*duration+(endH-26)/duration
        val steady=phase(.286,.404)
        val load=phase(.456,.492)
        val drive=linear(launch-12/speed/13,launch)
        val push=drive*drive
        val open=phase(launch,.587)
        val foot=if(v==2) hold(.527,.6,.677,.722) else .0
        val back=if(v==1) open else .0
        val crown=if(v==3) open else .0
        val sink=hold(land,land+.009,land+.012,land+.045)
        val flick=if(v==2) linear(.66745,.674) else .0
        val collect=if(v==2) phase(.676,.717) else .0
        val second=if(v==2) hold(.722,.731,.733,.77) else .0
        val flourish=hold(.639,.7,.733,.802)
        val lean=1-2*foot-back
        val bend=2.6*(load-push)+1.8*sink+1.3*second
        val ready=when(v) {
            0 -> 15-2*sink+3*flourish
            1 -> 9+2*flourish
            2 -> 16-6*phase(.54,.589)+4*collect-1.5*second
            else -> 10+6*flourish
        }
        val high=mix(11+5*steady-3*load+6*push,ready,open)
        val reach=6+(endX-126)/duration*6/speed*(push-load)+
            (if(v==0) open else if(v==2) -2.0*foot else 2*open)
        val left=-5-3.5*back-2*foot-2*crown
        val low=10+back*(5-2*sink)+5*foot+6*crown*flourish
        val up=foot*(5-sink+2*flick*flick)
        actor(CastMember.NILO,x,pace=pace,rest=119.0,carry=true,lean=lean,bend=bend,
            front=2+5*foot,up=up,reach=reach,high=high,left=left,low=low,
            faceDir=if(v==1 && t in .551.. .719) -1 else 1)

        // Only a supported club pivots about the grip. Free rotation is
        // about its centre of mass, seven pixels above the knob.
        val u=linear(launch,land)
        val handX=x+lean+reach
        val handY=G-high
        var angle=mix(1.1+.11*sin(sec*5),.15*sin(sec*8),steady)*(1-load)
        var gripX=handX; var gripY=handY
        if(t>=launch && t<land) {
            angle=when(v) { 0->T*u; 1->-T*u; else->.0 }
            gripX=mix(126.0,endX,u)-7*sin(angle)
            gripY=G-niloHeight(26.0,endH,duration,u)+7*cos(angle)
        } else if(t>=land) {
            val settle=sin((t-land)*13*14)*exp(-4*(t-land)*13)
            when(v) {
                0 -> angle=.23*settle+.7*phase(.683,.8)
                1 -> {
                    gripX=x+lean+left; gripY=G-low
                    angle=-.23*settle-1.16*phase(.65,.759)
                }
                2 -> if(t<.674) {
                    gripX=x+9; gripY=G-up-2
                    angle=.22*settle*(1-flick)
                } else if(t<.722) {
                    val pop=linear(.674,.722)
                    gripX=mix(128.0,126.0,pop)
                    gripY=G-niloHeight(16.0,21.0,.624,pop)+7
                } else angle=1.39*phase(.738,.814)
                else -> {
                    gripX=x+lean*1.36; gripY=walkCrown(x,lean,bend,pace)
                    angle=.29*settle+.08*pace*sin(T*(x-119)/15)
                }
            }
        }
        val dx=sin(angle); val dy=-cos(angle)
        val cx=gripX+7*dx; val cy=gripY+7*dy
        val ex=cx+4*dx; val ey=cy+4*dy
        rod(gripX,gripY,ex,ey,'w')
        rod(cx-dy,cy+dx,ex,ey,'r'); rod(cx+dy,cy-dx,ex,ey,'a')
        line(cx,cy,ex,ey,'r'); line(cx-dy,cy+dx,cx+dy,cy-dx,'y')
        dot(ex,ey,'w'); dot(gripX,gripY,'y')
    }

    private fun Stage.pocketLight(cx:Double,cy:Double,sun:Boolean,r:Int,shine:Double,squash:Double) {
        val flat=(2*squash).roundToInt()
        val rx=r+flat; val ry=r-flat
        val y=cy+flat
        if(sun && shine>.05) for(j in 0..7) {
            val a=j*T/8+sec*.48
            val tip=r+(if(j%2==0) 4 else 3)*shine
            line(cx+r*cos(a),y+r*sin(a),cx+tip*cos(a),y+tip*sin(a),'y')
        }
        for(i in -rx-1..rx+1) {
            val edge=(sqrt(1.0-i*i/((rx+1.0)*(rx+1)))*(ry+1)).roundToInt()
            for(j in -edge..edge) {
                val c=when {
                    abs(j)==edge || i*i*ry*ry+j*j*rx*rx>rx*rx*ry*ry -> 'i'
                    sun -> if(j>ry*.5) 'o' else 'y'
                    i>0 && i>=rx-1-abs(j)/2 -> if(i==rx || j<0) 'w' else 'l'
                    else -> 'n'
                }
                dot(cx+i,y+j,c)
            }
        }
        if(flat==0) {
            dot(cx-r/2,y-r/2,if(sun) 'w' else 'b')
            if(r>=5 && !sun) rect(cx-1,y+1,2,2,'s')
        }
    }

    private fun Stage.circus(id:Int) {
        val v=act
        val leave=if(id==12 && v==2) .605 else .73
        val x=stop(119.0,.34,leave)
        val pace=1-still(.34,leave)
        if(id==12) { plate(x,pace); return }
        if(id==13) { club(x,pace); return }

        val floorShow=v==3
        val present=phase(.29,.354)
        val dip=phase(.36,.394)
        val drive=linear(.39784,.408)
        val cast=drive*drive
        val waveArms=hold(.452,.51,.553,.597)
        val end=phase(.699,.785)
        val crown=21+62.5*.63*.63
        val drop=if(floorShow) .570 else .621
        val shrink=phase(drop-.026,drop)
        val grow=phase(.414,.449)-shrink
        val size=2+(4*grow).roundToInt()
        val show=phase(.497,.577)
        val orbit=T*linear(.505,.595)
        val point=if(v==1) sin(orbit) else .0
        val follow=phase(.408,.446)
        val catch=phase(.574,.639)
        val sunHigh=if(v==0) 37.0 else 45.0
        val moonHigh=if(v==0) 55.0 else 45.0
        fun palm(d:Int):Double = if(v==0) 15+3*d.toDouble() else if(floorShow) 14.0 else 15.0
        fun landing(d:Int):Double {
            val h=if(d<0) sunHigh else moonHigh
            return if(floorShow) .691 else drop+sqrt((h-palm(d)-3)/62.5)/15
        }
        fun receive(d:Int):Double {
            val at=landing(d)
            return hold(at,at+.009,at+.011,at+.046)
        }
        fun hand(d:Int):Double {
            val lead=when(v) { 0->4.0*d; 1->5*point*d; 2->-4.0*d; else->-4.0 }
            val lift=mix(10+6*present-4*dip+6*cast,13+lead*waveArms,follow)
            val display=when(v) { 0->13+3.0*d; 1->10.0; 2->14-3.0*d; else->12.0 }
            return mix(mix(lift,palm(d),catch)-2*receive(d),display,end)
        }
        val span=6+2*present+dip-cast+waveArms-2*end
        val bend=2.7*(dip-cast)+.9*(receive(-1)+receive(1))+
            if(floorShow) 2*arc(.579,.653) else .0
        actor(CastMember.NILO,x,pace=pace,rest=119.0,carry=true,bend=bend,
            reach=span,high=hand(1),left=-span,low=hand(-1),
            faceDir=if((v==1 && cos(orbit)<-.25) || (v==2 && t in .547.. .656)) -1 else 1)

        // The corona opens at the apex. While lit it suspends the two
        // balls; extinguishing it releases them from rest, not in slow motion.
        for(i in 0..1) {
            val sign=2*i-1
            val d=if(v==2) -sign else sign
            val at=landing(d)
            var dx=d*span; var h=hand(d)+3
            var squash=.0
            var r=size
            if(t in .408.. .45) {
                val dt=(.45-t)*15
                dx=sign*8*dt/.63
                h=crown-62.5*dt*dt
            } else if(t>.45 && t<drop) {
                val opening=if(floorShow) phase(.487,drop) else show
                dx=d*8*opening
                h=mix(crown,if(i==0) sunHigh else moonHigh,opening)
                when(v) {
                    0 -> dx+=d*10*arc(.493,drop)
                    1 -> {
                        // Hold the Sun at the focus for the entire revolution.
                        val round=hold(.485,.505,.595,drop)
                        dx*=1-round
                        if(i==1) { dx+=17*round*cos(orbit); h+=13*round*sin(orbit) }
                    }
                    2 -> {
                        dx+=d*7*phase(.544,.586)*(1-phase(.586,drop))
                        h+=d*11*arc(.486,drop)
                    }
                    else -> dx+=d*10*opening
                }
            } else if(t>=drop && t<at) {
                dx=d*8.0
                if(floorShow) {
                    val hit=drop+sqrt(41/62.5)/15
                    val rebound=hit+.008
                    val up=linear(rebound,at)
                    dx+=d*10*(1-up)
                    r=3-phase(hit,at).roundToInt()
                    h=if(t<hit) 45-62.5*(sec-15*drop)*(sec-15*drop)
                        else niloHeight(4.0,17.0,(at-rebound)*15,up)
                    squash=hold(hit,hit+.003,hit+.004,rebound)
                    shadow(x+dx,G+1,(7*ramp(h,17.0,4.0)).roundToInt())
                } else {
                    val start=if(i==0) sunHigh else moonHigh
                    h=start-62.5*(sec-15*drop)*(sec-15*drop)
                }
            }
            if(floorShow && t<drop) r+=phase(.544,drop).roundToInt()
            pocketLight(x+dx,G-h,i==0,r,grow,squash)
        }
    }

    private fun Stage.sweep(x:Double,pace:Double) {
        val v=act
        val throwRight=v==1 || v==2
        val work=hold(.267,.345,.664,.748)
        val rake=phase(.355,.418)
        val reset=phase(.422,.455)
        val lift=hold(.417,.437,.448,.472)
        val strike=if(throwRight) linear(.476,.491) else .0
        val finish=if(throwRight) linear(.491,.54) else .0
        val high=if(throwRight) hold(.478,.542,.566,.664) else .0
        val relax=phase(.566,.677)
        val duck=if(throwRight) .0 else arc(.487,.616)
        val checkHat=if(v==3) hold(.62,.677,.705,.761) else .0
        val turn=if(v==0) hold(.505,.566,.637,.698) else .0
        val split=if(v==2) hold(.518,.579,.635,.71) else .0
        val look=turn+.8*split
        val nod=if(v==3) arc(.609,.634)+arc(.659,.695) else .0
        val lean=1+2.6*work-2*reset+2*high+1.5*duck-2*look+1.5*relax
        val bend=work+2*rake*(1-reset)+2*duck+nod
        // Pull with the left edge, clear the pile, then scoop with the right.
        // Through the contact interval the bristles travel 1.5 px per leaf.
        val toe=mix(21-6.5*rake,4.0,reset)+4.5*strike+7.35*finish*(2-finish)
        val tip=x+mix(7.0,mix(toe,9.0,relax),work)-3*split
        val foot=G-3*(1-work)-7*lift-(9-3*split)*high
        val stem=foot-3
        val head=x+8+reset+2*look+2.5*high
        val top=stem-sqrt(324-(tip-head)*(tip-head))
        val farX=mix(head,tip,.53); val farY=mix(top,stem,.53)
        val nearX=mix(mix(head,tip,.18),x+lean*1.36-4,checkHat)
        val nearY=mix(mix(top,stem,.18),G-19,checkHat)
        val crown=walkCrown(x,lean,bend,pace,108.0)
        for(layer in 0..1) {
            if(layer==1) {
                actor(CastMember.ROSA,x,pace=pace,rest=108.0,lean=lean,bend=bend,carry=true,
                    reach=farX-x-lean,high=G-farY,left=nearX-x-lean,low=G-nearY,
                    faceDir=if(look>.55) -1 else 1)
                rod(head,top,tip,stem,'j')
                sprite(tip,foot,"..ii.../.ijji../.iooyi./ioyoyyi/iiiiiii")
                dot(farX,farY,'h'); dot(nearX,nearY,'h')
            }
            for(i in 0..3) {
                val right=v==1 || (v==2 && i%2==1)
                val depart=.476+.005*i
                val dt=(t-depart)*14
                val behind=dt>0 && !right && v!=3
                if(behind!=(layer==0)) continue
                val home=116+3.0*i
                val drift=1-coast(1-linear(.046+.018*i,.302+.013*i))
                val rest=115+1.5*i
                val limit=129-6.5*rake-3-1.5*(3-i)
                var px=mix(262.0,min(home,limit),drift)
                var py=G-(1-drift)*(12+6*sin(sec*4+i))-(i%2)*ramp(home-px,.0,home-rest)
                if(dt>=0 && v==3) {
                    val caught=linear(depart,.609+.025*i)
                    val curl=flight(caught)
                    px=mix(rest,x+lean*1.36+(i-1.5)*2.8,phase(depart,.609+.025*i))+
                        curl*(6+2*sin(T*caught+i))
                    py=mix(G-i%2,crown+1+abs(i-1.5),caught)-curl*(16+i+2*sin(T*caught+i))
                } else if(dt>=0) {
                    // A short impulse against air drag; the same gust keeps
                    // carrying the leaf along the walk after its first skid.
                    val speed=if(right) 25.0+1.9*i else -24.0-1.7*i
                    val launch=if(right) 300.0/14 else .0
                    px=rest+speed*dt+(launch-speed)*.34*(1-exp(-dt/.34))
                    val peak=when(v) { 1->35+3*i; 2->if(right) 26+i else 12+i; else->24+2*i }
                    val span=2.25+.19*i
                    val u=min(1.0,dt/span)
                    val loft=(1-exp(-dt/.39))-(1-exp(-span/.39))*u
                    val skid=max(.0,dt-span)
                    py=G-(1-u)*(i%2)-loft*(peak+4*sin(6*dt+i))-
                        3*abs(sin(8*skid))*exp(-1.6*skid)
                }
                val twist=py<G-3 && (v!=3 || t<.609+.025*i)
                val tilt=sin(sec*7+i)
                val leaf=if(!twist || tilt<-.33) LEAF else if(tilt>.4) ".iy./ioi./.i.." else ".iii./iyoyi/..i.."
                sprite(px,py,leaf,if(i%2==0) 1 else -1)
            }
        }
    }

    private fun Stage.rosaCan(cx:Double,handle:Double,pour:Double,one:Boolean) {
        // The spout finishes its tilt before shedding any water. The stream
        // keeps its own origin when she lowers the can again.
        val spoutX=cx+6
        val spoutY=handle-1+3*pour
        rod(cx+1,handle+3,spoutX,spoutY,'l')
        sprite(cx,handle+5,if(pour>.6) ".iii.../ittti../ibllti./.ibbbi./..iii.." else
            ".iii.../ititi../ilttti./ibbbbi./.iiii..")
        dot(cx,handle,'h'); dot(spoutX,spoutY,'w')
        for(i in 0..(if(one) 0 else 4)) {
            val dt=sec-(.414+.008*i)*15
            if(dt<0 || dt>.48) continue
            val drop=min(.4,dt)
            val px=118+(if(one) 5.0 else 5.0+(i%3-1)*2)*drop
            val py=136+62.5*drop*drop
            if(dt<.4) {
                if(one) sprite(px,py,".b./blb/.w.") else rect(px,py-1,1,2,'l')
                dot(px,py,'w')
            } else line(px-1,py,px+1,py,'l')
        }
    }

    private fun Stage.rosaSun(cx:Double,cy:Double,bloom:Double,angle:Double) {
        if(bloom<=.04) return
        // A single russet petal makes the direction of the turn readable.
        for(i in 0..9) {
            val a=angle+i*T/10
            val reach=bloom*(if(i==0) 8.0 else 6.5)
            val px=cx+reach*cos(a); val py=cy+reach*sin(a)
            rod(cx,cy,px,py,if(i%2==0) 'o' else 'y')
        }
        for(i in 0..9) {
            val a=angle+i*T/10
            val reach=bloom*(if(i==0) 8.0 else 6.5)
            val px=cx+reach*cos(a); val py=cy+reach*sin(a)
            val c=when { i==0 -> 'r'; i%2==0 -> 'y'; else -> 'o' }
            line(cx,cy,px,py,c)
            if(bloom>.57) sprite(px,py+1,when {
                i==0 -> ".rr./rrrr/.aa."
                i%2==0 -> ".y./yyy/oyo"
                else -> ".o./yyo/.o."
            })
        }
        if(bloom>.45) sprite(cx,cy+3,"..iii../.ijhji./ijhkjji/ikjhjki/ijkjkji/.ijjji./..iii..")
    }

    private fun Stage.tend(id:Int) {
        if(id==16) { sweep(stop(108.0,.31,.704),1-still(.31,.704)); return }
        val x=stop(108.0,.327,.753)
        val pace=1-still(.327,.753)
        val v=act
        val giant=id==17
        val down=hold(.327,.382,.699,.753)
        val release=hold(.386,.421,.661,.697)
        val dip=hold(.315,.38,.391,.435)+hold(.659,.699,.706,.76)
        val pour=hold(.367,.414,.446,.493)
        val pot=x+9+3*down; val base=G-7+7*down; val soil=base-4
        val wet=.414+.4/15
        val growth=phase(wet,.553)
        val sprig=!giant && v==1; val pin=!giant && v==2
        val bow=if(!giant && v==3) hold(.519,.575,.608,.663) else .0
        val pluck=if(sprig || pin) phase(.493,.555) else .0
        val take=if(sprig || pin) phase(.559,.642) else .0
        val reach=if(giant && v==1) hold(.491,.537,.592,.662) else .0
        val boost=if(giant && v==1) phase(.544,.668) else .0
        val ride=if(giant && v==2) hold(.486,.557,.588,.659)+.07*arc(.557,.588) else .0
        val brace=if(giant && v==2) hold(.47,.49,.491,.528)+hold(.656,.664,.665,.692) else .0
        val pump=if(giant && v==3) arc(.499,.557)+arc(.574,.631) else .0
        val sway=if(giant && v==0) sin((t-.526)*15*4.9)*hold(.526,.568,.671,.752) else .0
        val guide=hold(.487,.55,.613,.664)
        val lean=1+2.2*dip+1.4*pour+3*bow+ride+reach+1.7*pluck*(1-take)+
            guide+.85*pump-.85*sway
        val bend=5*dip+2*bow+2.2*brace+1.6*pump
        val y=G-14*ride
        val hatX=x+lean*1.36
        val hatY=y-G+walkCrown(x,lean,bend,pace,108.0)
        val can=x-5+9*pour; val handle=y-11-5*pour+.45*bend*(1-pour)
        val height=when {
            !giant -> 3+10*growth
            v==1 -> 3+mix(28*growth,12*phase(wet,.526),phase(.45,.489))+23*boost
            else -> 3+28*growth
        }
        val tilt=8*sway+4*ride+2.5*reach+2*pump-(if(giant) 2*phase(.7,.815) else .0)
        val cx=mix(pot+tilt,hatX+4.5,bow)
        val cy=mix(soil-height,hatY+5,bow)
        val ax=mix(pot,cx,.43)-1.7*sway; val ay=mix(soil,cy,.43)
        val side=if(!giant && v==0) phase(.501,.587) else .0
        val branch=if(sprig) phase(.476,.55) else .0
        val topX=mix(cx,hatX+4,take); val topY=mix(cy,hatY+3,take)-4*flight(take)
        val twigX=mix(ax-5.5*branch,x-8,take)
        val twigY=mix(ay-5*branch,y-16+.35*bend,take)+5*flight(take)
        val leafX=max(x+8,ax-min(6.0,height*.24))
        val leafY=ay-min(4.0,height*.16)+6*pump
        val reachX=when {
            pin -> mix(x+6,topX,pluck*(1-phase(.642,.68)))
            bow>0 -> mix(x+6,cx,bow)
            giant -> mix(mix(leafX,ax,ride),cx-4,reach)
            else -> pot-5*side
        }
        val reachY=when {
            pin -> mix(y-11,topY+1,pluck*(1-phase(.642,.68)))
            bow>0 -> mix(y-11,cy+4,bow)
            giant -> mix(mix(leafY,y-11,ride),max(y-21,cy+4),reach)
            else -> ay-3*side
        }
        val help=if(pin || (v==3 && !giant)) 1.0 else if(sprig) .0 else guide
        val right=mix(pot-2,mix(x+6,reachX,help),release)
        val palm=mix(base-3,mix(y-11,reachY,help),release)
        val left=if(sprig) mix(can,twigX,pluck) else can
        val low=if(sprig) mix(handle,twigY+4,pluck) else handle

        if(giant && v==2 && t in .454.. .692) {
            // A leaf unfolds from the rim and gets under BOTH shoes before
            // it rises. It doesn't fold back until the second knee bend.
            val open=hold(.454,.486,.663,.692)
            val end=pot-18*open
            val slab=mix(soil,y+1,open)
            rod(pot,soil,pot-4*open,slab,'m')
            line(end,slab,pot-4*open,slab,'m')
            line(end+open,slab+1,pot-3*open,slab+1,'g')
            line(end+3*open,slab+2,pot-5*open,slab+2,'m')
            if(ride>.1) {
                val lip=end+4*open
                line(lip,slab+2,lip+4,slab+2+ride,'g')
                line(lip+4,slab+2+ride,pot-6,slab+2,'m')
                line(end,slab,end-2*ride,slab-2*ride,'g')
            }
        }
        actor(CastMember.ROSA,x,y,pace=pace,rest=108.0,lean=lean,bend=bend,carry=true,
            reach=right-x-lean,high=y-palm,left=left-x-lean,low=y-low)
        shadow(pot,G+1,4+(3*down).roundToInt())
        rod(pot,soil,ax,ay,'m'); rod(ax,ay,cx,cy,'m')
        if(giant) {
            rod(ax,ay,leafX,leafY,'g')
            rod(ax,ay,2*ax-leafX,ay-min(4.0,height*.16)-2*pump,'g')
            if(growth>.5) {
                line(leafX+1,leafY,ax-1,ay-2,'g')
                line(ax+1,ay,2*ax-leafX-1,ay-2-2*pump,'g')
            }
            val spin=if(v==3) T*(phase(.519,.616)+phase(.6,.722)) else .0
            rosaSun(cx,cy,phase(.469,.563),spin+.28*sway)
        } else {
            rod(ax,ay,ax-3,ay-2,'g')
            rod(ax,ay,ax+3,ay-2,'g')
            if(growth>.09) {
                val bud=if(growth<.48) ".r./iri/.i." else FLOWER
                sprite(if(pin) topX else cx,if(pin) topY+1 else cy+1,bud)
                if(pin && take>.08) sprite(cx,cy+1,".g./igi/.i.")
            }
            if(sprig && branch>.0) {
                line(mix(ax,twigX,take),mix(ay,twigY+4,take),twigX,twigY,'m')
                if(branch>.35) sprite(twigX,twigY+1,".iyo./iyyyi/.oyo./..o..")
            }
            if(v==0) for(d in -1..1 step 2) {
                val bud=if(d<0) side else phase(.549,.64)
                val tx=ax+5*d*bud; val ty=ay-5*bud
                if(bud>.0) line(ax,ay,tx,ty,'m')
                if(bud>.2) sprite(tx,ty+1,if(bud>.66) FLOWER else ".r./iri/.i.")
            }
        }
        sprite(pot,base,POT)
        dot(right,palm,'h')
        if(sprig && pluck>.0) line(x-2,y-10,can,handle,'j')
        rosaCan(can,handle,pour,giant)
    }

    private fun Stage.photo(id:Int) {
        val v=act
        val x=stop(104.0,.35,.725)
        val pace=1-still(.35,.725)
        val trigger=when(id) { 18->.568; 19->.588; else->.404 }
        val second=if(id==20 && v==1) arc(.668,.694) else .0
        val click=arc(trigger,trigger+.026)+second
        val ready=hold(.293,.386,.633,.712)
        var raise=ready
        var bend=.0; var lean=1.0; var aim=.0
        var sign=.0; var turn=false; var touch=.0
        when(id) {
            18 -> {
                sign=hold(.341,.390,.414,.469)
                portraitTeco(sign)
                val frame=hold(.466,.546,.591,.652)
                lean+=1.3*frame
                when(v) {
                    0 -> aim=2.5*hold(.514,.557,.574,.607)-1.5*arc(.599,.645)
                    1 -> { bend=4*frame; aim=-1.5*frame }
                    2 -> { lean-=2.4*arc(.480,.553); bend=1.6*frame }
                    3 -> {
                        val surprise=arc(.644,.697)
                        lean-=3.8*surprise; bend=2*surprise; raise-=.53*phase(.584,.643)*ready
                    }
                }
            }
            19 -> {
                val watch=hold(.451,.556,.615,.695)
                aim=1.8*arc(.35,.47)
                when(v) {
                    0 -> { bend=5.5*watch; lean+=2.6*watch; aim-=4.5*watch }
                    1 -> { lean+=1.9*watch-3*arc(.542,.612); aim+=2*watch-2*arc(.552,.603) }
                    2 -> {
                        touch=hold(.561,.615,.634,.694)
                        lean-=2.5*watch; raise-=.86*watch*ready; bend=1.3*arc(.552,.604)
                    }
                    3 -> {
                        lean-=2.6*watch; aim+=2*arc(.466,.54)-3*watch
                        turn=t in .571.. .708
                    }
                }
            }
            else -> {
                // The strap takes the camera's weight; the free hand keeps the print.
                raise-=.95*phase(.474,.548)*ready
                lean+=1.3*arc(.424,.519)-2.9*arc(.496,.581)
                when(v) {
                    0 -> { bend=2*arc(.672,.719); touch=hold(.679,.722,.76,.815) }
                    1 -> { raise+=hold(.595,.662,.701,.757); aim+=3*arc(.609,.729) }
                    2 -> { lean+=2.4*arc(.604,.735); bend=3.4*arc(.657,.733) }
                    3 -> { turn=t in .638.. .791; lean-=2.1*arc(.635,.742) }
                }
            }
        }
        val bounce=.85*abs(sin(T*(x-104)/15))*pace
        val headX=x+1.36*lean
        val headY=G-22+abs(lean)*.26-bounce+bend
        val cx=x+lean+6-click
        val cy=G-11-6*raise+bend+click-aim-bounce
        val eject=if(id==20) phase(.414,.482) else .0
        val show=if(id==20) hold(.454,.509,.581,.669) else .0
        val cardX=mix(cx,x+lean+11,show)-3*eject*phase(.581,.669)
        val cardY=cy+1-2*eject+3*show+4*eject*phase(.581,.669)
        // The butterfly crosses behind the lens; the duck rounds the far shoulder.
        val behind=id==19 && (v==2 || v==3) && t in .503.. .662
        if(behind) lensButterfly(v,cx,cy,headX,headY)
        val farDuck=id==20 && v==3 && t in .595.. .681
        if(farDuck) snapshotDuck(v,cardX,cardY,x,headX,headY)
        val palm=3+4*show+3*arc(.570,.652)*eject
        val lift=mix(G-cy-1,G-cardY+1,eject*(1-phase(.633,.688)))
        val freeX=mix(palm+4*sign,headX-x-lean-3,touch)
        val freeH=mix(lift+6*sign,G-headY,touch)
        actor(CastMember.LUZ,x,pace=pace,rest=104.0,carry=true,lean=lean,bend=bend,
            reach=cx-x-lean,high=G-cy-1,left=freeX,low=freeH,faceDir=if(turn) -1 else 1)
        line(x-1,G-15+bend-bounce,cx,cy+2,'k')
        if(id==20 && t in .414.. .669) {
            val h=(10*eject*(1-phase(.626,.669))).roundToInt()
            val half=(5*(1-phase(.581,.648))).roundToInt()
            if(h>0) {
                rect(cardX-half-1,cardY-h-1,2*half+3,h+2,'i')
                rect(cardX-half,cardY-h,2*half+1,h,'w')
                if(h>=4 && half>=1) rect(cardX-half+1,cardY-h+1,2*half-1,h-3,'b')
                if(t in .460.. .609) dot(x+lean+freeX,G-freeH,'f')
            }
        }
        sprite(cx,cy+2,".iii.../issssi./inbiiwi/insiiwi/.iiii..")
        // Depress the shutter and move the lens, without a flash over the subject.
        val lens=cy-(aim*.45).roundToInt()
        line(cx+2,cy,cx+4,lens,'i')
        rect(cx+3,lens-1,2,3,'i'); dot(cx+4,lens,if(click>.45) 'b' else 'l')
        dot(cx-1,cy-2+click,'y')
        when(id) {
            18 -> if(v==3 && t>=.556) {
                val u=linear(.556,.644)
                val hx=mix(126.0,cx+3,u)
                val hy=mix(G-16,cy+1,u)-8*flight(u)
                sprite(hx,hy,if(u<.92) ".i.i./iriri/irrai/.iai./..i.." else "r.r/rar/.a.")
            }
            19 -> if(!behind) lensButterfly(v,cx,cy,headX,headY)
            20 -> if(!farDuck) snapshotDuck(v,cardX,cardY,x,headX,headY)
        }
    }

    private fun Stage.portraitTeco(cue:Double) {
        val v=act
        val mx=stop(135.0,.38,.698,true,true)
        val jump=if(v==0) air(.536,.600) else .0
        val knees=if(v==0) load(.536,.600) else .0
        val bow=if(v==1) hold(.471,.553,.587,.660) else .0
        val balance=if(v==2) hold(.469,.537,.609,.663) else .0
        val tilt=if(v==2) arc(.497,.551)-.57*arc(.551,.607) else .0
        val kiss=if(v==3) hold(.464,.513,.536,.556) else .0
        val blow=if(v==3) hold(.536,.556,.587,.634) else .0
        val answer=arc(.389,.465)+arc(.641,.694)
        val lean=4.8*bow+1.3*answer+kiss+blow+1.7*balance+1.8*tilt
        actor(CastMember.TECO,mx,G-12*jump,if(t<.695) -1 else 1,1-still(.38,.698),rest=135.0,
            lean=lean,bend=4*bow+1.4*answer+knees+.7*abs(tilt),
            rear=-2-5*jump-7*balance,lift=4*jump+8*balance,front=2+5*jump,up=4*jump,
            reach=4+3*balance+3*bow+2*cue+3*jump,high=11+11*jump+4*balance-3*tilt-5*bow+6*cue,
            left=-4-4*balance+7*kiss+12*blow+6*bow-3*jump+6*answer,
            low=10+11*jump+7*balance+3*tilt+7*kiss+6*blow+5*answer,lead=false)
    }

    private fun Stage.lensButterfly(v:Int,cx:Double,cy:Double,headX:Double,headY:Double) {
        val approach=coast(1-linear(.033,.424))
        val land=phase(.450,.560)
        val lift=phase(.618,.672)
        val depart=coast(linear(.622,.992))
        val drift=1-land+lift
        val px=when(v) { 0->128.0; 1->cx+4; 2->headX-1; else->93.0 }
        val py=when(v) { 0->G; 1->cy-2; 2->headY+1; else->G-16 }
        val turn=if(v==3) arc(.56,.659) else .0
        val bx=mix(135.0,px,land)+132*approach+3*sin(sec*5.6)*drift-6*turn+
            (if(v==3) -166 else 172)*depart
        val by=mix(G-22,py,land)-(if(v==3) 3 else 10)*arc(.450,.560)-
            9*lift-13*depart+3*sin(sec*4.6)*drift+5*turn
        if(v==0 && t in .494.. .683) shadow(bx,G+1,(6*hold(.494,.56,.618,.683)).roundToInt())
        val dir=if(v==3 || t<.620) -1 else 1
        val beat=sin(sec*16)
        val perch=land-lift-turn
        sprite(bx,by,when {
            perch>.85 && beat<.5 -> "..iii./.iyyoi/.iooi./..iai./...i.."
            beat>.32 -> "ii...ii/iyirioi/.ioioi./..iai../..i.i.."
            beat<-.38 -> "..i.i../iiyiyii/ioyiyoi/.ii.ii."
            else -> ".ii../.iyii/..ioi/..ii."
        },dir)
    }

    private fun Stage.snapshotDuck(v:Int,cardX:Double,cardY:Double,x:Double,headX:Double,headY:Double) {
        if(t<.455) return
        if(t<.491) {
            sprite(cardX,cardY-3,if(t<.470) ".w./wcw" else "..ww./..wwo/wwww./.cc..")
            return
        }
        val hatch=phase(.499,.568)
        var bx=mix(cardX,131.0,hatch)
        var by=mix(cardY-3,122.0,hatch)-6*flight(hatch)
        var dir=1; var fold=.0; var tuck=.0
        val dive=v==2 && t>=.612
        when(v) {
            0 -> {
                val q=phase(.568,.672)
                bx=mix(bx,headX,q)+5*arc(.568,.620)
                by=mix(by,headY-1,q)-12*flight(q)
                dir=if(t in .592.. .717) -1 else 1
                fold=phase(.646,.687); tuck=hold(.703,.747,.812,.874)
            }
            1 -> {
                val q=linear(.568,.978)
                bx+=143*coast(q); by-=31*q+7*flight(q)+1.65*sin(q*31)
                fold=.78*arc(.673,.770)
            }
            2 -> {
                // Draw the bill, the reflection and the splash from one water crossing.
                val bank=linear(.568,.612)
                val dt=max(.0,sec-.612*15)
                val hit=sqrt(2.0*(154-122)/120)
                val wet=dt-hit
                bx+=10*bank*bank*(1.284-.284*bank)+26*min(dt,hit)
                by-=3*flight(bank)*flight(bank)
                fold=phase(.576,.616)
                if(wet<0) {
                    by+=60*dt*dt
                    if(dt>.45) reflect(bx,154,(8*ramp(dt,.39,hit)).roundToInt())
                } else {
                    by=154+120*hit*wet/(1+5*wet)
                    if(by<=162) bx+=26*wet/(1+5*wet)
                    val strike=141+26*hit
                    snapshotWake(strike,wet/1.46)
                    if(wet>.25) snapshotWake(strike,(wet-.25)/1.79)
                    for(i in -2..2) {
                        val top=wet*(sqrt(240.0*(3+2*abs(i)))-60*wet)
                        if(top>=0) {
                            val drop=strike+i*(1+8*wet)
                            dot(drop,154-top,'w'); dot(drop,155-top,'l')
                        }
                    }
                    if(by>162) return
                }
            }
            3 -> {
                val q=phase(.566,.704)
                bx=mix(bx,x-14,q)
                by=mix(by,G-2,q)-10*flight(q)
                dir=if(t in .569.. .699) -1 else 1
                fold=phase(.667,.710)
                if(t>.641) shadow(bx,G+1,(6*phase(.641,.702)).roundToInt())
                if(t>=.684) {
                    val ground=phase(.684,.704)
                    val stride=(x-104)/7
                    val stridePhase=stride-floor(stride)
                    by+=arc(.704,.732)-.7*abs(sin(T*stride))
                    for(i in 0..1) {
                        val p=(stridePhase+i*.5)%1
                        val foot=if(p<.5) (.25-p)*7 else -1.75*cos(T*(p-.5))
                        val heel=if(p<.5) .0 else sin(T*(p-.5))*1.6
                        val toe=bx+foot*ground
                        line(bx+i*2-1,by-1,toe,mix(by,G-heel,ground),'o')
                        dot(toe+1,mix(by,G-heel,ground),'y')
                    }
                }
            }
        }
        val bird=when {
            dive -> "i....ii/iwwwici/.icwwi./.iwwii./..iwwi./..iwiwi/...iio./...y..."
            tuck>.5 -> "....iii../...iwwii./i..iwiwi./iwwoywi../.icwwi.../..iii...."
            else -> "....iii../...iwwii./...iwiiyo/i..iwwi../iwwwwwi../.iccci.../..iii...."
        }
        sprite(bx,by,bird,dir,clip=if(dive) 153 else 233)
        if(!dive && t>.499 && fold<.98) {
            val flap=sin(sec*19)*(1-fold)*phase(.499,.523)
            rod(bx,by-2,bx-dir*4,by-2+4*flap,'w')
            line(bx,by-1,bx-dir*3,by-1+3*flap,'c')
        }
    }

    private fun Stage.snapshotWake(x:Double,q:Double) {
        if(q>=1) return
        val radius=3+13*q
        for(d in -1..1 step 2) {
            val end=x+d*radius
            line(end,154,end-4*d*(1-q),154,'w')
            line(end-d,155+3*q,end-d*(1+7*(1-q)),155+3*q,'l')
        }
    }

    private fun Stage.rope() {
        val v=act
        val plant=hold(.289,.367,.467,.530)
        val heave=air(.325,.401)+air(.401,.477)
        val taut=hold(.428,.481,.504,.568)
        val tow=if(v==0) hold(.459,.488,.615,.682) else .0
        val drag=if(v==0) 29*phase(.492,.656) else .0
        val back=v==1
        val trip=if(back) air(.520,.560) else .0
        val sit=if(back) hold(.560,.577,.602,.680) else .0
        val skid=linear(.560,.584)
        val slip=if(back) 10*linear(.520,.560)+3*skid*(2-skid) else .0
        val wind=if(v==2) phase(.466,.641) else .0
        val reel=if(v==2) arc(.466,.641) else .0
        val leap=if(v==3) air(.547,.613) else .0
        val sweep=if(v==3) hold(.467,.536,.625,.702) else .0
        val under=if(v==3) linear(.531,.608) else .0
        val shift=drag-slip
        val x=stop(108.0,.36,.70,back=back)+shift
        val y=G-11*leap-4*trip
        val side=if(back) 1-2*phase(.646,.713) else 1.0
        val d=if(side<0) -1 else 1
        val load=when(v) {
            1 -> 2*arc(.474,.520)+6*sit
            3 -> load(.547,.613)
            else -> .0
        }
        val lean=side*(1-4*heave+2.9*tow-4*trip-3*sit+1.6*reel-2*leap)
        val reach=side*(6+1.5*tow+heave+wind-1.5*trip)-12*under
        val open=if(v==3) hold(.218,.361,.702,.786) else max(hold(.218,.361,.620,.751),wind)
        val high=13+heave+2*taut+4*wind-2*reel-4*sweep-4*sit+2*flight(open)
        val sweepHand=if(back) hold(.513,.555,.602,.664) else .0
        val helper=side*(4+2*tow+3*reel-10*sweepHand+4*leap)
        val helpH=mix(high-1,1.5,sweepHand)+9*leap+3*reel*sin(T*2*wind)
        val spread=2+1.7*plant+2.6*tow
        val scuff=if(v==0) arc(.492,.656) else .0
        actor(CastMember.TECO,x,y,d,1-still(.36,.70),rest=108+shift,lean=lean*d,
            bend=heave*2+load+1.5*scuff,front=spread+4*trip+4*sit,up=leap*4+scuff+3*trip,
            rear=-spread+6*sit,lift=4*leap+3*trip,
            reach=helper*d,high=helpH,left=reach*d,low=high,carry=true,
            faceDir=if(back && t>.653) -1 else 1)
        val grip=x+lean+reach
        val wrist=y-high
        val tight=max(taut,tow)
        // Equal links. A travelling bend leaves the hand, then the last link
        // winds in first. The second turn of the coil goes outside the first.
        val yaw=cos(PI*under)
        var tipX=grip; var tipY=wrist
        for(pass in 0..1) {
            var px=grip; var py=wrist
            for(i in 1..34) {
                val s=i-.5
                val u=s/34
                val curl=max(.0,s-34*(1-wind)-3)
                val roll=T*(.25+.065*curl-.0007*curl*curl)*ramp(curl,.0,2.0)
                val sag=.32*sin(T*u)+.15*sin(sec*6-7*u)+.15*heave
                val slack=T*max(.0,u-open)+open*(1-wind)*mix(sag,-.13,tight)
                // As the knot sweeps across the ground the tail turns in depth,
                // not through the pavement. Its bend follows the moving wrist.
                val drop=G-1.6-wrist
                val pendant=PI*.5*(1-ramp(s,drop-2.0,drop+2.0))
                val angle=mix(slack+roll,pendant,sweep)
                val tx=px+side*yaw*cos(angle)
                val ty=py+sin(angle)
                if(pass==0) {
                    line(px,py+1,tx,ty+1,'i'); line(px+1,py,tx+1,ty,'i')
                } else line(px,py,tx,ty,if(i%6==0) 'y' else if(curl>17) 'o' else 'r')
                px=tx; py=ty
            }
            tipX=px; tipY=py
        }
        sprite(tipX,tipY+1,".ii./iyoi/.ii.")
        dot(grip,wrist,'w')
    }

    private fun Stage.wall() {
        val v=act
        val brace=hold(.271,.345,.486,.537)
        val shock=arc(.345,.392)
        val search=phase(.372,.447)
        val press=arc(.436,.516)
        val jump=if(v==0) air(.527,.613) else .0
        val recoil=if(v==1) air(.519,.568) else .0
        val sting=if(v==1) hold(.572,.601,.642,.682) else .0
        val crouch=if(v==2) hold(.467,.534,.637,.682) else .0
        val latch=if(v==3) arc(.451,.530) else .0
        val open=if(v==3) hold(.503,.560,.628,.678) else .0
        // Horizontal impulse ends on release, not at the apex. The heels can
        // only brake after touching down. The two passages use full strides.
        val skid=linear(.568,.617)
        val move=when(v) {
            0 -> 21*linear(.527,.613)
            1 -> -14*linear(.519,.568)-7*skid*(2-skid)
            2 -> 30*phase(.524,.684)
            else -> 30*phase(.535,.695)
        }
        val mark=if(v<2) 107+move else 107.0
        val x=stop(107.0,.345,.703,back=v==1)+move
        val y=G-19*jump-6*recoil
        val d=if(v==1 && t>.680) -1 else 1
        val weight=when(v) {
            0 -> load(.527,.613)
            1 -> load(.519,.568)
            else -> .0
        }
        val lean=brace+2.5*shock+1.4*press+2.8*crouch-4*recoil-2*sting+1.3*latch
        val bend=2.2*shock+5.9*crouch+weight+sting
        val walk=when(v) {
            2 -> hold(.524,.552,.656,.684)
            3 -> hold(.535,.563,.667,.695)
            else -> .0
        }
        val pace=1-still(.345,.703)+walk
        val lift=hold(.268,.333,.666,.742)
        val lead=hold(.308,.345,.495,.525)
        val follow=hold(.329,.366,.496,.520)
        val swing=cos(T*(x-mark)/15)*pace
        val sx=x+d*lean
        // Stop the two flat gloves on the same plane. The upper one feels down
        // as the lower one slides up. A turn of the wrist releases the door.
        val push=if(v==3) hold(.493,.517,.560,.612) else .0
        val hinge=if(v==3) hold(.493,.515,.589,.620) else .0
        val lintel=if(v==2) hold(.481,.530,.601,.637) else .0
        val px=mix(sx+d*(1-4*swing),sx+d*(5+2*jump+2*open+2*crouch),lift)
        val hx=mix(mix(px,116.0,lead),116+4*open,push)
        val hy=mix(mix(9+abs(swing),12+8*jump-5*crouch+5*open+4*recoil,lift),
            18-8*search+2*press-3*latch,lead)
        val nx=mix(sx+d*(-1+4*swing),sx+d*(-4-3*jump-4*open+8*sting+arc(.605,.635)*sting),lift)
        val lx=mix(mix(mix(nx,116.0,follow),116.0,hinge),x+3,lintel)
        val ly=mix(mix(mix(9+abs(swing),10+10*jump+7*recoil+6*sting+2*open,lift),
            10+9*search-press-6*latch,follow),17.5,lintel)
        val stance=2+1.75*phase(.285,.345)
        actor(CastMember.TECO,x,y,d,pace,rest=mark,lean=lean,bend=bend,
            front=stance+3*recoil+2*jump,up=5*jump+2*recoil,rear=-stance-3*jump,lift=5*jump+3*recoil,
            reach=(hx-x)*d-lean,high=hy,left=(lx-x)*d-lean,low=ly,carry=true,
            faceDir=if(v==1 && t in .682.. .736) 1 else d)
        if(lead>.6 || push>.36) sprite(hx,y-hy+1,if(latch>.47) "ii./iwi/.ii" else ".i./iwi/iwi/.i.")
        if(lintel>.42) sprite(lx,y-ly,".iii./iwwwi")
        else if(follow>.56 || hinge>.36) sprite(lx,y-ly+2,".i./iwi/iwi/.i.")
    }

    private fun Stage.airTread(px:Double,py:Double,x:Double,c:Char,keep:Double=1.0) {
        val life=1-ramp(abs(px-x),8.0,21.0)
        val w=(9*life*keep).roundToInt()
        if(w<=0) return
        val left=if(px>x) px-4 else px+5-w
        rect(left,py+1,w,1,c)
        if(w>=3) {
            rect(left,py+2,w,1,'i'); rect(left+1,py+2,w-2,1,'b')
            dot(left+1,py+1,'w')
        }
    }

    private fun Stage.stairway() {
        val v=act
        val top=G-28
        val climb=track()
        val up=((climb-51)/9).coerceIn(.0,7.0)
        val down=((climb-141)/9).coerceIn(.0,7.0)
        val steps=v==0 || t<.525
        val leap=if(v==1) air(.525,.630) else .0
        val surf=if(v==2) hold(.478,.525,.651,.721) else .0
        val cab=if(v==3) hold(.500,.531,.740,.783) else .0
        val look=if(v==0) arc(.467,.564) else .0
        var x=climb; var y=G-4*(up-down)
        var far=-4.5; var near=4.5
        var farLift=.0; var nearLift=.0
        var pace=1.0; var bend=.0
        var mark:Double?=null
        var stairStride=true
        // At x=127.5 both soles are on the landing, x=123 and x=132.
        // Leave the stair gait there, not in the middle of a rising step.
        when(v) {
            0 -> bend=1.4*look+1.7*arc(.674,.723)
            1 -> {
                val q=linear(.525,.630)
                bend=load(.525,.630)+1.4*arc(.630,.681)
                if(!steps) {
                    y=top+28*q-24*flight(q)
                    pace=phase(.630,.660)
                    far=-4.5+8.25*phase(.534,.610); near=-far
                    farLift=5*leap; nearLift=6*leap
                    stairStride=false
                    if(t>=.630) mark=159.0
                }
            }
            2 -> {
                val q=linear(.525,.660)
                // Leave room to brake before the trees. The rear shoe clears
                // x=177 at 41 2/3 px/s; the skid absorbs that speed in .36 s.
                val brake=linear(.660,.690)
                if(!steps) {
                    x=127.5+40.5*q+13.5*q*q+7.5*brake*(2-brake)+79*coast(linear(.732,1.0))
                    fun level(z:Double) = top+28*((z-132)/45).coerceIn(.0,1.0)
                    far=-4.5+.75*phase(.660,.690); near=-far
                    y=level(x); farLift=y-level(x+far); nearLift=y-level(x+near)
                    pace=phase(.732,.787); stairStride=false
                    if(t>=.690) { far=3.75; near=-3.75; mark=196.5 }
                }
                bend=3.6*surf+2.4*arc(.655,.705)
                val extent=hold(.479,.524,.660,.690)*17
                val start=max(132,(x-extent).roundToInt())
                val end=min(177,(x+extent).roundToInt())
                for(i in start..end) {
                    val rail=top+28*(i-132)/45.0
                    dot(i,rail+1,'w')
                    if(i<177) dot(i,rail+2,'l')
                    if(i<175) dot(i,rail+3,'i')
                }
            }
            3 -> {
                val brake=linear(.525,.555)
                val lift=phase(.565,.625)
                val sink=phase(.625,.740)
                val settle=arc(.728,.774)
                if(!steps) {
                    x=127.5+4.5*brake*(2-brake)+136*coast(linear(.754,1.0))
                    y=top-7*lift+35*sink
                    pace=phase(.754,.809); stairStride=false
                    if(t<.586) {
                        far=123+5.25*phase(.525,.555)-x
                        near=132+3.75*phase(.555,.586)-x
                        farLift=2*arc(.525,.555); nearLift=2*arc(.555,.586)
                    } else {
                        far=3.75; near=-3.75; mark=139.5
                    }
                }
                bend=2.6*arc(.531,.597)+1.8*arc(.615,.681)+3*settle
                if(cab>.0) {
                    val deck=top-7*lift+35*sink
                    val left=132-11*cab; val right=132+9*cab
                    rod(left,deck+2,right,deck+2,'o')
                    line(left,deck+1,right,deck+1,'y')
                    dot(left,deck+1,'w'); dot(right,deck+1,'w')
                }
            }
        }
        for(i in 1..7) {
            airTread(51.0+9*i,G-i*4,x,'l',if(v==3) 1-phase(.530,.570) else 1.0)
            if(v==0) airTread(141.0+9*(7-i),G-i*4,x,'w')
        }
        airTread(123.0,top,x,'l',if(v==3) 1-phase(.528,.557) else 1.0)
        airTread(132.0,top,x,'l',when(v) {
            2 -> 1-phase(.513,.536)
            3 -> 1-phase(.498,.530)
            else -> 1.0
        })
        val reach=when(v) {
            0 -> hold(.458,.531,.660,.731)
            1 -> hold(.487,.536,.622,.697)
            2 -> surf
            else -> hold(.489,.543,.706,.763)
        }
        val lean=1+1.9*look-2.5*reach+1.2*leap+1.6*arc(.685,.735)
        val swing=cos(T*(if(stairStride) (x-46.5)/18 else (x-(mark ?: x))/15))*pace
        actor(CastMember.TECO,x,y,pace=pace,rest=mark,lean=lean,bend=bend,
            front=far,up=farLift,rear=near,lift=nearLift,stairs=stairStride,onSteps=steps,
            reach=mix(1-4*swing,7-3*cab,reach),high=10+abs(swing)+5*reach-7*look+6*leap+7*cab,
            left=mix(-1+4*swing,-7.0,reach),low=10+abs(swing)+7*reach+4*surf-6*cab,carry=true)
    }

    private fun Stage.mime(id:Int) {
        when(id) {
            21 -> rope()
            22 -> wall()
            else -> stairway()
        }
    }
}
