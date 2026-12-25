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
            "Salta com o skate", "Cabeceia de boné", "Devolve de voleio", "Passa por baixo da bola", seconds=10.0),
        tale(CastMember.CAIO, "Pé no chão", "Um impulso forte demais manda o skate na frente de Caio.",
            "Corre e alcança a prancha", "Volta sobre as rodas de trás", "Vira a prancha no ar", "Abre as pernas e deixa o skate passar por baixo", "dry", seconds=10.0),
        tale(CastMember.CAIO, "Rodas de passarinho", "Duas asas se abrem nos eixos e tiram o skate do chão.",
            "Ganha altura de bico erguido", "Salta e reencontra a prancha no ar", "Vira o skate em pleno voo", "Raspa o chão antes de subir de novo", secret=true, seconds=11.0),
        tale(CastMember.RAUL, "Uma maçã na curva", "Uma maçã pula da cesta e Raul a apara com a mão livre.",
            "Devolve a fruta à cesta", "Dá duas mordidas e guarda o miolo", "Equilibra no capacete", "Joga por cima do ombro para o bagageiro", "day", seconds=11.0),
        tale(CastMember.RAUL, "Flores de passagem", "Raul freia ao lado de Dora e oferece as flores da cesta.",
            "Dora agradece e cheira as flores", "Dora acena e deixa o ramo na cesta", "Dora prende as flores no cabelo", "Cada um fica com uma flor", seconds=14.0),
        tale(CastMember.RAUL, "Pedal de primavera", "Pétalas brotam nos aros e a bicicleta começa a flutuar.",
            "Plana com as duas rodas no ar", "A roda dianteira puxa a bicicleta para cima", "A roda traseira levanta o banco", "As flores se soltam ao vento", "spring", secret=true, seconds=11.0),
        tale(CastMember.DORA, "Pausa para a água", "Dora recupera o fôlego e ergue a garrafinha.",
            "Bebe um gole", "Esguicha água na pista", "Refresca a cabeça", "Passa a garrafa por cima da cabeça", "summer"),
        tale(CastMember.DORA, "Aula de aquecimento", "Teco observa os exercícios de Dora e tenta acompanhar.",
            "Pulam juntos", "Fazem agachamentos", "Alongam a perna em frente um ao outro", "Esticam os braços numa passada larga", "dawn", seconds=14.0),
        tale(CastMember.DORA, "Lenço no vento", "O lenço de Dora se solta e ela dispara atrás dele.",
            "Pula para pegar a ponta", "Levanta com o pé e apara com a mão", "Prende o lenço na testa", "Estica o braço, mas o vento leva o lenço", "autumn", seconds=10.0),
        tale(CastMember.IRIS, "Fita de cetim", "Íris gira a vareta e desenha no ar com uma fita de cetim.",
            "Traça um círculo em arabesque", "Passa a fita rente ao piso", "Leva a fita sobre o ombro com o joelho erguido", "Abre as pernas num salto com espiral", "dry", seconds=12.0),
        tale(CastMember.IRIS, "Dança a dois", "Íris encontra Teco e oferece a mão para uma dança de patins.",
            "Saltam de mãos dadas", "Se inclinam sem soltar as mãos", "Trocam de lado num giro", "Erguem os braços enquanto Íris estende a perna", seconds=13.0),
        tale(CastMember.IRIS, "Patins de lua", "Uma lua fina se forma sob os patins e leva Íris para o alto.",
            "Desliza numa perna só", "Salta para fora da lua e volta", "Dá duas piruetas", "Agacha e desce até a pista", "night", secret=true, seconds=12.0),
        tale(CastMember.NILO, "Louça de circo", "Nilo faz um prato girar na ponta de uma vareta.",
            "Apara o prato como um garçom", "Domina o bamboleio e sai de prato erguido", "O prato cai de quina e Nilo corre atrás", "O prato vira aba do gorro", seconds=14.0),
        tale(CastMember.NILO, "Clava na palma", "Nilo apruma a clava e testa o equilíbrio.",
            "Lança e pega depois de um giro", "Passa por cima da cabeça", "Equilibra na ponta do pé", "Sustenta no alto do gorro", "day"),
        tale(CastMember.NILO, "Eclipse de bolso", "Nilo lança duas bolinhas. Uma vira o Sol e a outra o encobre.",
            "Afasta os astros na diagonal", "Faz um astro orbitar o outro", "Troca o sol e a lua de mão", "Faz os dois quicarem no chão", "dusk", secret=true, seconds=15.0),
        tale(CastMember.ROSA, "Um gole para o vaso", "Rosa pousa o vaso e rega um brotinho.",
            "O ramo dá três flores", "Separa uma muda para levar", "Enfeita o chapéu com a flor", "Se inclina para sentir o perfume", seconds=15.0),
        tale(CastMember.ROSA, "Vento contra a vassoura", "Rosa junta as folhas e o vento desfaz o montinho.",
            "As folhas voltam por trás dela", "Um golpe manda tudo para o alto", "O monte se divide em duas correntes", "As folhas pousam no chapéu", "autumn", seconds=14.0),
        tale(CastMember.ROSA, "Girassol de passeio", "Uma gota faz o girassol crescer mais alto que Rosa.",
            "O caule balança de um lado para o outro", "Rosa estica o braço e a flor cresce mais", "Rosa pega carona numa folha", "A corola gira como um moinho", secret=true, seconds=15.0),
        tale(CastMember.LUZ, "Olha o passarinho", "Luz aponta a câmera e Teco prepara sua melhor pose.",
            "Fotografa um salto", "Se abaixa para captar uma reverência", "Registra um equilíbrio numa perna", "Recebe um beijo pelo ar", seconds=14.0),
        tale(CastMember.LUZ, "Modelo inquieta", "Uma borboleta muda de lugar quando Luz tenta enquadrá-la.",
            "Pousa no chão e Luz se abaixa", "Inspeciona a lente", "Se esconde no cabelo de Luz", "Dá a volta e sai por trás da câmera", "spring", seconds=14.0),
        tale(CastMember.LUZ, "Fora do retrato", "Da foto recém-revelada escapa um minúsculo pato.",
            "Se acomoda no cabelo de Luz", "Ganha o céu", "Mergulha no lago", "Acompanha Luz a pé", secret=true, seconds=15.0),
        tale(CastMember.TECO, "A corda teimosa", "Teco puxa uma corda que parece ter vontade própria.",
            "Teco finca os pés, mas a corda o arrasta", "Teco tropeça para trás", "Enrola a corda no punho", "Salta sobre a ponta da corda", seconds=13.0),
        tale(CastMember.TECO, "Parede de vento", "Teco esbarra numa parede invisível e procura uma saída com as mãos.",
            "Salta por cima", "É repelido e volta pelo caminho", "Passa agachado", "Abre uma porta com os braços", seconds=13.0),
        tale(CastMember.TECO, "Degraus de ar", "Degraus surgem sob os pés de Teco e o levam para o alto.",
            "Desce pela outra escada", "Pula do último degrau", "Desliza por uma rampa", "Pega um elevador de um degrau só", secret=true, seconds=12.0)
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

    // A low bounce and a high one are set up before the fork. Only an actual
    // strike changes the incoming velocity; each subsequent bounce loses energy.
    private fun Stage.looseBall() {
        val high=variant%2==1
        val hit=act==1 || act==2
        val dt=t-.52
        val origin=if(high) .418 else .495
        val interval=if(high) .206 else .128
        fun bounce(at:Double):Double {
            val p=(at-origin)/interval
            return flight(p-floor(p))*(if(high) 25 else 7)
        }
        val bx=(if(high) 132 else 138)+dt*(if(hit && dt>0) 460 else -340)
        var h=bounce(t)
        if(!hit && t>origin+interval) {
            var after=t-origin-interval
            var span=interval*.72; var top=if(high) 13.0 else 3.6
            while(after>span && span>.017) { after-=span; span*=.72; top*=.52 }
            h=if(span>.017) top*flight(after/span) else .0
        }
        if(hit && dt>0) {
            val duration=if(high) .216 else .174
            val u=(dt/duration).coerceAtMost(1.0)
            h=bounce(.52)*(1-u)+flight(u)*(if(high) 22 else 26)
            var after=dt-duration
            var span=.108; var top=10.0
            while(after>span && span>.018) { after-=span; span*=.63; top*=.40 }
            if(after>.0 && span>.018) h=top*flight(after/span)
        }
        shadow(bx,G+1,if(h<4) 5 else 3)
        sprite(bx,G-h,BALL)
    }

    private fun Stage.board(id:Int) {
        val deck=track(); val v=act
        var x=deck; var air=.0; var gap=.0; var pitch=.0; var turn=.0
        var split=.0; var tuck=.0; var hand=.0; var run=.0; var lean=1.0
        var toe=.0; var kick=.0
        // The back foot comes off the board, plants on the paving at a fixed x,
        // then sweeps UP to return. The front shoe stays over the front truck.
        val r=deck-42*floor(deck/42)
        val push=(ramp(r,1.0,6.0)-ramp(r,13.0,20.0))*(1-hold(.19,.265,.81,.86))
        val sweep=mix(-4.0,5-r,push)
        val recover=2.4*flight(((r-13)/7).coerceIn(.0,1.0))*(1-hold(.19,.265,.81,.86))
        tuck+=push; lean+=push
        when(id) {
            0 -> {
                val high=variant%2==1
                val jump=if(v==0) air(.464,.604) else .0
                kick=if(v==2) hold(.464,.519,.523,.59) else .0
                val duck=if(v==3) hold(.455,.508,.55,.615) else .0
                val nod=if(v==1) hold(.468,.52,.523,.562) else .0
                air=12*jump
                pitch=2.3*jump*cos(PI*linear(.464,.604))
                tuck+=if(v==0) load(.464,.604) else 2*hold(.39,.45,.451,.48)
                tuck+=5*duck+1.8*arc(.52,.558)*nod
                lean+=2.2*duck+nod-2*kick
                hand=jump+duck+kick+nod
                if(!high) toe+=3*kick
                looseBall()
            }
            1 -> {
                // The board coasts. Caio first loses speed, then outruns it.
                val off=hold(.296,.441,.443,.638)
                x-=off*(if(v==3) 17+3*air(.45,.58) else 17.0)
                val step=hold(.285,.34,.526,.552)
                val leap=air(.546,.645)
                gap=-3*step+10*leap
                run=step; hand=off; lean+=1.8*step
                tuck+=load(.546,.645)
                when(v) {
                    1 -> { pitch=5*hold(.648,.702,.771,.842); lean-=pitch*.55 }
                    2 -> {
                        // Land first, then pop the tail; the deck rolls under him.
                        val flip=air(.688,.806)
                        tuck+=load(.688,.806); turn=T*linear(.688,.806)
                        air=7*flip; gap+=6*flip; split=flip
                    }
                    3 -> { split=leap; gap+=5*leap }
                }
            }
            else -> {
                val growth=hold(.245,.372,.825,.897)
                val float=hold(.345,.49,.731,.846)
                val flap=sec*10
                air=float*(14+1.4*sin(flap-1.0)); hand=float
                tuck+=2*arc(.303,.357)+2.6*arc(.834,.886)
                when(v) {
                    0 -> { pitch=4*arc(.48,.62); air+=18*air(.49,.718) }
                    1 -> { gap=15*air(.504,.665); split=gap/15; tuck+=load(.504,.665) }
                    2 -> {
                        turn=T*linear(.501,.667); gap=12*air(.488,.68)
                        tuck+=load(.488,.68); split=gap/12
                    }
                    3 -> {
                        val skim=hold(.469,.585,.606,.721)
                        air=air*(1-skim)+20*air(.606,.781)
                        tuck+=load(.606,.585); pitch=4*arc(.606,.741)
                    }
                }
                if(growth>.0) for(d in -1..1 step 2) {
                    wing(deck+5*d,G-2-air-max(.0,pitch)*.5-d*pitch*.5,d,flap,growth)
                }
            }
        }
        // Pitch is the difference between axle heights. Pivot around the low
        // wheel; roll changes which side of the deck the trucks are on.
        val base=G-3-air-abs(pitch)*.5
        fun deckY(dx:Double) = base-dx*pitch/10
        val paint=if(cos(turn)<0) 'y' else 't'
        shadow(deck,G+1,if(air>5) 11 else 17)
        rod(deck-7,deckY(-7.0)+1,deck+7,deckY(7.0)+1,paint)
        for(d in -1..1 step 2) {
            val dx=d*5.0
            dot(deck+7*d,deckY(7.0*d),'i')
            val wy=deckY(dx)+1+1.6*cos(turn)
            rect(deck+dx-1,wy-.6,3,2,'i'); dot(deck+dx,wy-.6,'y')
        }
        actor(CastMember.CAIO,x,base-gap,pace=run,lean=lean,bend=.8+tuck,
            front=3+4*split+4*kick,up=pitch*.3+3*split+toe,rear=sweep-3*split,
            lift=sweep*pitch/10-3*push+3*split+recover,reach=6.0,high=11+5*hand-tuck*.7,
            left=-7.0,low=10+sin(deck*.15)+hand*5-tuck*.7)
    }

    private fun Stage.wheel(x:Double,y:Double,q:Double,bloom:Double) {
        if(bloom>0) for(i in 0..7) {
            val a=q+i*T/8
            val reach=5+3.5*bloom
            rod(x+4*cos(a),y+4*sin(a),x+reach*cos(a),min(G-1,y+reach*sin(a)),if(i%2==0) 'y' else 'r')
        }
        sprite(x,y+5,"...iiiii.../..icwwwci../.ic.....ci./ic.......ci/iw.......wi/iw.......wi/iw.......wi/ic.......ci/.ic.....ci./..iccccci../...iiiii...")
        line(x-3*cos(q),y-3*sin(q),x+3*cos(q),y+3*sin(q),'c'); dot(x,y,'i')
    }

    private fun Stage.cycle(id:Int) {
        val v=act
        val x=if(id==4) stop(106.0,.37,.725) else track()
        val prop=if(id==4) still(.37,.725) else .0
        var lift=.0; var nose=.0; var back=.0; var front=.0
        if(id==5) {
            val bloom=hold(.26,.393,.759,.871)
            back=bloom; front=bloom
            val glide=hold(.327,.469,.728,.842)
            lift=(7+1.2*sin(sec*4))*glide
            when(v) {
                0 -> { lift+=14*arc(.463,.798); nose=4*arc(.485,.646) }
                1 -> {
                    nose=10*hold(.468,.557,.703,.815)
                    lift*=1-hold(.466,.56,.763,.861); back*=1-phase(.464,.546)
                }
                2 -> {
                    nose=-9*hold(.467,.561,.715,.804)
                    lift+=4*arc(.48,.79); front*=1-phase(.466,.566)
                }
                3 -> {
                    lift=lift*(1-phase(.61,.732))+10*air(.469,.732)
                    back*=1-phase(.571,.632); front*=1-phase(.601,.662)
                    // Each petal starts on the revolving rim, inherits its tangent
                    // and is carried away on the same crosswind.
                    for(d in -1..1 step 2) for(i in 0..5) {
                        val a=.572+.011*i+(d+1)*.015
                        if(t<a) continue
                        val dt=t-a
                        val start=-30+300*a
                        val angle=start/5+i*T/6
                        val h=(7+1.2*sin(11*a*4))*(1-ramp(a,.61,.732))+10*flight((a-.469)/.263)
                        val drift=dt-.023*(1-exp(-dt/.023))
                        val px=start+8*d+7*cos(angle)+(220-250*sin(angle))*(dt-drift)-710*drift
                        val py=G-5-h+7*sin(angle)+140*cos(angle)*(dt-drift)-64*drift+3*sin(57*dt)*ramp(dt,.0,.05)
                        sprite(px,py+1,if(i%2==0) ".y./yyo/.o." else ".r./rro/.a.")
                    }
                }
            }
        }
        if(id==3) nose=2*air(.316,.385)-1.6*air(.37,.433)
        // Project the whole frame in one basis, rather than stretching it when
        // one hub rises. Cranks, feet, fork, saddle and hands share the tilt.
        val s=nose/16; val c=sqrt(1-s*s)
        val y=G-5-lift-abs(nose)*.5
        fun u(dx:Double,dy:Double) = x+c*dx+s*dy
        fun w(dx:Double,dy:Double) = y-s*dx+c*dy
        val q=x/5
        for(d in -1..1 step 2) {
            val axle=u(8.0*d,.0)
            shadow(axle,G+1,if(lift>4) 6 else 10)
            wheel(axle,w(8.0*d,.0),q,if(d==1) front else back)
        }
        val seat=u(-3.0,-6.5); val hip=w(-3.0,-6.5)
        val bar=u(6.0,-7.5); val by=w(6.0,-7.5)
        val pedal=u(-1.0,-1.0); val crank=w(-1.0,-1.0)
        rod(u(-8.0,.0),w(-8.0,.0),seat,hip,'r'); rod(seat,hip,bar,by+2,'o')
        rod(bar,by+2,pedal,crank,'r'); rod(pedal,crank,u(-8.0,.0),w(-8.0,.0),'a')
        rod(bar,by,u(8.0,.0),w(8.0,.0),'c'); rod(seat,hip,pedal,crank,'r')
        rect(seat-2,hip,5,2,'i'); line(bar-2,by,bar+1,by,'i')
        for(i in 0..1) {
            val a=x*.135+i*PI
            val axleX=pedal+cos(a)*2.8; val axleY=crank+sin(a)*2.8
            line(pedal,crank,axleX,axleY,'c'); rect(axleX-1,axleY,3,1,'i')
            val px=mix(axleX,102.0,prop*i); val py=mix(axleY-1,G,prop*i)
            val knee=(seat+px)*.5+max(1.0,5.3-.34*hypot(px-seat,py-hip))
            val ky=(hip+py)*.5-1.9
            rod(seat,hip,knee,ky,if(i==1) 'b' else 's'); rod(knee,ky,px,py-1,'n')
            sprite(px+1,py,"iwwi/iiii")
        }
        val brake=if(id==4) arc(.263,.398) else .0
        val shock=if(id==3) arc(.351,.395) else if(id==5 && v==3) arc(.731,.774) else .0
        val sx=seat+3-2*brake+prop; val sy=hip-5+1.8*shock+.48*sin(q*1.35)*(1-prop)
        arm(sx,sy,bar,by,1,'g','f')
        sprite((sx+seat)*.5,hip+1,CastMember.RAUL.suit); sprite(sx+1,sy-1,CastMember.RAUL.head)
        focus(sx,sy+2)
        val basket=bar+5; val rim=by+1
        var hx=bar; var hy=by
        when(id) {
            3 -> {
                val take=hold(.399,.498,.599,.711)
                val catch=2*arc(.499,.546)
                val bite=if(v==1) hold(.538,.565,.58,.595)+hold(.599,.618,.635,.655) else .0
                val pitch=if(v>=2) hold(.55,.58,.581,.612) else .0
                hx=mix(bar,x+6,take)-1.5*bite; hy=by-5*take+catch-2*bite-3*pitch
                val receive=linear(.349,.5)
                var fx=mix(x+11,hx,receive); var fy=mix(rim+1,hy,receive)-15*flight(receive)
                val rack=x-10
                rect(rack-3,hip-1,7,2,'k'); line(rack,hip,x-8,y,'s'); rect(rack-3,hip-3,1,3,'i')
                if(v>=2 && t>=.58) {
                    val cap=v==2
                    val pass=linear(.58,if(cap) .701 else .759)
                    fx=mix(x+6,if(cap) sx+1 else rack,pass)
                    fy=mix(G-20.5,if(cap) sy-9 else hip-2,pass)-(if(cap) 10 else 18)*flight(pass)
                } else if(v<=1 && t>.59) {
                    val put=phase(if(v==1) .645 else .59,.735)
                    fx=mix(hx,basket,put); fy=mix(hy,rim+1,put)-4*flight(put)
                    hx=fx-3*phase(.736,.79)-2*phase(.75,.807)
                    hy=fy-2*phase(.736,.79)
                }
                val fruit=if(v!=1 || t<.568) APPLE else if(t<.621) "..gi/..ki/.yri/.rai/.iai" else ".g./.k./.w./.h./.r."
                sprite(fx,fy,fruit)
            }
            4 -> {
                val runner=stop(129.0,.39,.706,true,true)
                val dir=if(t<.687) -1 else 1
                val still=still(.39,.706)
                val offer=hold(.373,.476,.54,.639)
                val extend=hold(.458,.531,.537,.63)
                val refuse=v==1; val got=if(refuse) .0 else phase(.536,.615)
                val hair=if(v==2) got else .0
                val sniff=if(v==0) arc(.549,.683) else .0
                val wave=if(refuse) hold(.459,.538,.59,.663) else .0
                val turn=2*phase(.659,.717)-1
                val lean=(2*sniff+extend+1)*turn
                val pinned=hair*phase(.618,.672)
                val hand=runner+turn*(6+3*extend-2*sniff-4*(hair-pinned))
                val palm=G-11-2*extend-5*sniff-8*(hair-pinned)-7*wave+wave*sin(sec*10)
                actor(CastMember.DORA,runner,d=dir,pace=1-still,rest=129.0,lean=lean*dir,
                    bend=sniff,reach=(hand-runner-lean)*dir,high=G-palm,carry=true,lead=false,
                    left=-3-2*extend,low=10+3*extend+sin(runner*.3)*(1-still))
                val stem=mix(basket,120.0,offer)
                val level=mix(rim+1,G-13,offer)-2.5*arc(.373,.474)-2*arc(.542,.634)
                val reach=hold(.308,.37,.642,.704)
                hx=mix(bar,stem,reach); hy=mix(by,level,reach)
                // Both flowers are visible on the ride in. At the exchange the
                // two hands and the stems meet at the same point (120,137).
                for(i in 0..1) {
                    val keep=refuse || (v==3 && i==1)
                    val held=!keep && t>=.536
                    val bob=(1-cos(T*2*((runner-129)*dir/21-.125)))*.84*(1-still)
                    val px=if(held) mix(hand,runner+lean*1.36-2*turn,pinned) else stem
                    val py=if(held) mix(palm,G-19-bob,pinned) else level
                    val angle=(2*i-1)*(2.0+got)+sniff*2
                    val height=if(held) 6-5*hair else 6.0
                    val bud=px+angle*(1-.5*hair)
                    line(px,py,bud,py-height,'m'); line(px,py-1,bud+1,py-height*.5,'g')
                    sprite(bud,py-height+1,if(i==0) FLOWER else ".iyo./iyyyi/.oyo./..o..")
                }
            }
            else -> {
                val counter=hold(.381,.5,.723,.831)
                hx-=11*counter; hy=mix(by,sy-4+2*sin(sec*3),counter)
            }
        }
        if(id!=5) sprite(basket,rim+4,"iiiiiii/iyoyoyi/ioyoyoi/.ijjji./..iii..")
        arm(sx-1,sy,hx,hy,1,'g','f')
    }

    private fun Stage.runPath(id:Int) {
        val v=act
        val wait=still()
        when(id) {
            6 -> {
                val x=stop()
                val breathe=hold(.29,.39,.614,.698)
                val pulse=sin(sec*5)*breathe
                val drink=if(v==0) hold(.46,.526,.598,.666) else .0
                val pour=if(v==1) hold(.46,.529,.601,.677) else .0
                val cool=if(v==2) hold(.46,.536,.601,.685) else .0
                val toss=if(v==3) linear(.49,.637) else .0
                val ready=if(v==3) hold(.46,.49,.493,.541) else .0
                val receive=if(v==3) hold(.52,.622,.638,.689) else .0
                val sink=if(v==3) arc(.636,.679) else .0
                val lean=1+2*breathe+.5*pulse-3*(pour+cool)-drink
                val high=11+2*breathe+5*drink+5*pour+12*cool+4*ready
                val reach=5+2*breathe-drink-4*cool+pour
                val low=10+6*receive-2*sink
                actor(CastMember.DORA,x,pace=1-wait,rest=108.0,lean=lean,bend=breathe+.58*pulse+sink,
                    reach=reach,high=high,left=-5.0,low=low,carry=true)
                val bx=x+lean+mix(reach,-5.0,toss)
                val by=G-mix(high,low,toss)-16*flight(toss)
                val angle=1.83*drink-2.66*pour+2.83*cool+T*toss
                val dx=sin(angle); val dy=cos(angle)
                rod(bx+2*dx,by+2*dy,bx-2*dx,by-2*dy,'l'); dot(bx,by,'w')
                val nozzle=bx-3*dx; val tip=by-3*dy
                rect(nozzle,tip,2,2,'b'); dot(nozzle,tip,'w')
                if(v==1 || v==2) for(i in 0..7) {
                    val q=(t-.538-i*.008)/.055
                    if(q !in .0..1.0) continue
                    val foot=v==1
                    val sx=if(foot) 118.0 else 110.0
                    val sy=if(foot) G-15 else G-22
                    val px=sx+(if(foot) 7+i%3 else -6+i%4)*q
                    val py=sy+(G-sy)*q*q
                    if(q<.94) rect(px,py,1,2,if(i%2==0) 'w' else 'l')
                    else if(q<.98) line(px-1,G,px+1,G,'l') else dot(px,G,'l')
                }
            }
            7 -> {
                // The pupil watches, then copies a fraction of a beat late.
                fun drill(teacher:Boolean) {
                    val mark=if(teacher) 108.0 else 135.0
                    val px=if(teacher) stop() else stop(mark,.39,.70,true,true)
                    val lag=if(teacher) .0 else .016
                    val pose=hold(.464+lag,.528+lag,.61+lag,.672+lag)
                    val one=.495+lag; val two=.583+lag
                    val hop=if(v==0) air(one,one+.063)+air(two,two+.063) else .0
                    val load=if(v==0) load(one,one+.063)+load(two,two+.063) else .0
                    val squat=if(v==1) air(.458+lag,.559+lag)+air(.559+lag,.66+lag) else .0
                    val heel=if(v==2) pose else .0
                    val lunge=if(v==3) pose else .0
                    val dir=if(teacher || t>.69) 1 else -1
                    val greet=if(teacher) arc(.347,.455) else arc(.384,.479)
                    val plant=if(v==3) arc(.459+lag,.534+lag)+arc(.61+lag,.668+lag) else .0
                    // Move the hips over the supporting leg, not the other way round.
                    val shift=3*lunge-1.4*heel
                    actor(if(teacher) CastMember.DORA else CastMember.TECO,px+dir*shift,G-7*hop,dir,
                        1-still(if(teacher) .37 else .39,.70),rest=mark+dir*shift,
                        lean=.5+1.5*lunge-heel,bend=4.4*squat+3*lunge+.76*load,
                        front=2+4*hop+7*lunge+6*heel-shift,up=5*heel+2*plant,
                        rear=-2-4*hop-shift,reach=4+2*squat+3*lunge,high=11+8*greet+10*hop+5*heel+4*squat+6*lunge,
                        left=-4-2*heel+10*squat-3*lunge,low=10+11*hop+4*squat+7*lunge,lead=teacher)
                }
                drill(true); drill(false)
            }
            else -> scarf()
        }
    }

    private fun Stage.scarf() {
        val v=act
        val x=track(); val gust=phase(.25,.443)
        val take=hold(.463,.571,.608,.717)
        val kick=if(v==1) air(.55,.589) else .0
        val leap=if(v==0) air(.514,.636) else .0
        val miss=if(v==3) take else .0
        val tuck=if(v==0) load(.514,.636) else .0
        val tie=if(v==2) phase(.58,.683) else .0
        val lift=if(v==1) hold(.554,.646,.692,.77) else take
        val lean=1.6+.9*take-3*kick+1.3*miss
        val wrap=if(v==2) hold(.58,.663,.68,.744) else .0
        val height=mix(12+7*lift+2*leap-2*miss-1.25*tuck,19.0,wrap)
        val reach=5+2*lift-4*wrap
        val y=G-7*leap
        val still=if(v==0) hold(.514,.543,.613,.636) else .0
        actor(CastMember.DORA,x,y,pace=1-still,lean=lean,bend=tuck,
            front=2+4*leap,up=3*leap,rear=-3-2*leap,lift=3*leap,kick=kick,
            reach=reach,high=height,left=-5.0,low=10+4*take,carry=true)
        val hand=x+lean+reach; val palm=y-height
        // On the toe branch the cloth doesn't reverse until the raised shoe
        // reaches it. The same knot then follows a short arc to the hand.
        val catch=linear(.451,.573)
        var tip=mix(x-1+20*gust,hand,catch)
        var ty=mix(G-15-10*air(.25,.51)-6*gust,palm,catch)-3*air(.451,.573)
        when(v) {
            1 -> {
                val lob=linear(.573,.65)
                tip=mix(mix(x+19,x+9,catch),hand,lob)
                ty=mix(G-21-10*air(.25,.51),G-7,catch)-13*flight(lob)-(height-7)*lob
            }
            2 -> {
                val bob=(1-cos(T*2*(x/21-.125)))*.84
                tip=mix(tip,x+lean*1.36+3,tie)
                ty=mix(ty,G-18-bob,tie)
            }
            3 -> {
                val escape=coast(linear(.54,.873))
                tip+=5*catch+105*escape; ty-=14*escape+7*air(.538,.715)
            }
        }
        for(i in 0..12) {
            val loose=max(.0,i-7*tie)
            val h=ty+loose*.16+sin(sec*8-i*.44)*loose*.22
            rect(tip-i,h,1,2,'o'); dot(tip-i,h,if(i==10) 'w' else 'y')
        }
    }

    private fun Stage.duet() {
        val v=act
        val meet=hold(.318,.407,.65,.717)
        val swap=if(v==2) phase(.466,.65) else .0
        val spin=if(v==2) air(.466,.65) else .0
        val jump=if(v==0) air(.502,.62) else .0
        val load=if(v==0) load(.502,.62) else .0
        val dip=if(v==1) hold(.463,.546,.591,.662) else .0
        val tail=if(v==3) hold(.461,.535,.604,.667) else .0
        val turn=if(swap>.5) -1 else 1
        val offset=stop(112.0,.401,.693,back=true)-112
        val pivot=8-16*swap
        // Skaters separate to the side they now occupy. The handhold, not the
        // distance between the two waists, is the pivot during the exchange.
        val x=120-pivot+turn*offset
        val px=120+pivot-turn*offset
        val y=G-9*jump
        val gripY=14+6*tail+5*spin-load*.65-3*dip
        val dir=if(t<.683) turn else -turn
        val swivel=abs(1-2*phase(.652,.714))
        val lean=(1-3*dip)*swivel
        val hand=swivel*mix(6.0,turn*(120-x)-lean,meet)
        val partnerHand=swivel*mix(6.0,turn*(px-120)-lean,meet)
        val skate=sin(px*.2)*(1-meet)
        actor(CastMember.TECO,px,y,-dir,wheels=true,lean=lean,bend=load+2*dip,
            rear=-2-4*jump+skate,lift=5*jump+3*spin+max(.0,skate),up=2*jump+max(.0,-skate),
            reach=partnerHand,high=gripY,left=-6.0*swivel,low=11+7*jump+5*tail+5*dip,lead=false,
            faceDir=if(t<.669) -turn else turn)
        actor(CastMember.IRIS,x,y,dir,lean=lean,bend=1+load+2*dip,
            front=2.0,up=3*jump+max(.0,skate),rear=-2-7*tail-4*jump-skate,lift=8*tail+4*jump+max(.0,-skate),
            reach=hand,high=gripY,left=-6.0*swivel,low=12+7*jump+6*tail+4*dip,
            faceDir=if(t<.67) turn else -turn)
        // The joined gloves come in front of both costumes during the turn.
        if(meet>.97 && swivel>.94) rect(119,y-gripY,3,1,'w')
    }

    private fun Stage.dance(id:Int) {
        if(id==10) { duet(); return }
        val v=act; val x=track()
        val glide=sin(x*.144); val begin=hold(.242,.398,.727,.857)
        val pose=hold(.457,.543,.638,.739)
        var y=G; var lean=1+glide; var bend=1.0
        var front=2+glide*1.7; var rear=-2+glide*1.7
        var lift=max(.0,-glide)*2; var up=max(.0,glide)*2
        var right=6.0; var high=12+2*glide; var left=-6.0; var low=12-2*glide
        var d=1
        if(id==9) {
            val curl=phase(.45,.721)
            val theta=when(v) { 0->T*curl; 1->-PI*pose*.42; 2->PI*pose*.79; else->-T*curl }
            val spiral=if(v==3) pose else .0
            high+=begin*3+4*sin(theta); right=6*cos(theta)
            when(v) {
                0 -> { lift=lift*(1-pose)+8*pose; up*=1-pose; rear-=6*pose; lean+=2*pose }
                1 -> { bend+=4*pose; up+=4*pose; high-=2*pose; lift*=1-pose; front+=6*pose }
                2 -> { low+=9*pose; left+=3*pose; lean-=2*pose; up+=5*pose; lift*=1-pose; front+=4*pose }
                3 -> {
                    val leap=air(.494,.635)
                    y-=13*leap; bend+=load(.494,.635)
                    front+=6*leap; rear-=6*leap; up+=4*leap; lift+=4*leap
                }
            }
            val ax=x+lean+right; val ay=y-high
            var px=ax+6*cos(theta); var py=ay-6*sin(theta)
            rod(ax,ay,px,py,'w')
            // Fixed-length cloth links. A delayed curl travels out from the
            // wand instead of the tip stretching and shrinking with the wave.
            for(i in 1..31) {
                val u=i/31.0
                val direction=.48*sin(sec*6-u*8)+begin*(.57*sin(theta-u*4)+.7*sin(sec*4-u*6))+
                    spiral*5.7*u-.56*begin
                val xx=px-cos(direction); val yy=min(G-1,py+sin(direction))
                line(px,py+1,xx,yy+1,'p'); line(px,py,xx,yy,if(i>24) 'y' else 'r')
                px=xx; py=yy
            }
        } else {
            val rise=hold(.314,.453,.729,.855)
            val crescent=hold(.255,.387,.796,.89)
            val sail=if(v==0) pose else .0
            val jump=if(v==1) air(.492,.654) else .0
            val spin=if(v==2) phase(.462,.702) else .0
            val dive=if(v==3) hold(.473,.654,.855,.89) else .0
            val rocking=sin(sec*2.6)
            val h=(rise*(17+2*rocking)+sail*12)*(1-dive)
            val moon=G-h
            y=moon-16*jump
            lift+=sail*8+6*jump; rear-=6*sail+5*jump; front+=6*jump
            up=up*(1-sail)+5*jump+3*dive*rise
            high+=6*rise; low+=8*flight(spin); bend+=3*dive*rise
            if(v==1) bend+=load(.492,.654)
            val face=cos(spin*T*2)
            d=if(face<0) -1 else 1
            val fold=abs(face)
            lean*=fold; right=2+4*fold; left=-right
            val w=(12*crescent).roundToInt()
            // The inside of the crescent is a flat runner under the wheels.
            // Only the horns curl up; as it settles, the keel sinks into the path.
            if(w>0) for(i in -w..w) {
                val u=i.toDouble()/w
                val cy=moon+1-6*max(.0,(abs(u)-.36)/.64).pow(2)
                val depth=(1-u*u)*min(3.5,h)
                line(x+i,cy,x+i,cy+depth,'o'); line(x+i,cy,x+i,cy+depth*.6,'y'); dot(x+i,cy,'w')
            }
        }
        actor(CastMember.IRIS,x,y,d,lean=lean,bend=bend,front=front,up=up,rear=rear,lift=lift,
            reach=right,high=high,left=left,low=low)
    }

    // A blue foot ring, white lip and a single painted red seed. When the
    // plate tips over we see the glazed face; the seed then tracks the roll.
    private fun Stage.china(x:Double,y:Double,slope:Double,face:Double,spin:Double) {
        val a=cos(slope); val b=sin(slope)
        fun stripe(dx:Double,h:Double,c:Char) = dot(x+a*dx-b*h,y+b*dx+a*h,c)
        for(i in -7..7) {
            val half=sqrt((49-i*i).toDouble())
            val height=(half*face).roundToInt()
            val bottom=height+if(abs(i)<5) 2 else 1
            for(j in -height-1..bottom) stripe(i.toDouble(),j.toDouble(),when {
                j==bottom || j < -height || abs(i)==7 -> 'i'
                j>height -> 'b'
                j==height && abs(i)<5 -> 'l'
                else -> 'w'
            })
        }
        if(face>.15) {
            for(i in 0..27) {
                val a=i*T/28
                stripe(5*cos(a),face*5*sin(a),'b')
            }
            for(i in 0..4) {
                val a=spin+i*T/5
                stripe(2*cos(a),2*face*sin(a),if(i==0) 'o' else 'r')
                stripe(3*cos(a),3*face*sin(a),'o')
            }
            stripe(.0,.0,'y')
        }
        val seed=5*cos(spin)
        stripe(seed,5*sin(spin)*face,'r'); stripe(seed+1,5*sin(spin)*face,'o')
    }

    private fun Stage.plate(x:Double,pace:Double) {
        val v=act
        val show=hold(.264,.395,.667,.755)
        val toss=v!=1
        val wind=if(toss) hold(.454,.479,.481,.504) else .0
        val thrust=if(toss) hold(.48,.507,.509,.59) else .0
        val land=if(v==2) .683 else .654
        val pass=if(toss) linear(.507,land) else .0
        val chase=if(v==2) phase(.57,.705) else .0
        val serve=if(v==0) phase(.502,.644) else .0
        val yield=if(v==0 || v==3) arc(land,land+.063) else .0
        val strain=if(v==1) hold(.46,.552,.606,.684) else .0
        val wrist=sin(sec*11)*show
        val lean=1.0+2*chase-serve+strain*wrist
        val bend=2*wind+1.8*yield+chase+strain*.8
        val high=10+6*show+3*thrust-2*wind+2*strain
        val reach=6+wrist*(.7+strain)-3*chase
        val low=10+5*serve-2*yield+5*strain
        val left=-5-2*serve
        val hx=x+lean+reach; val hy=G-high
        val tilt=.54*(1-show)+wrist*(.07+.21*strain)+.73*pass
        val tip=hx+11*sin(tilt); val top=hy-11*cos(tilt)
        actor(CastMember.NILO,x,pace=pace,lean=lean,bend=bend,rest=119.0,carry=true,
            reach=reach,high=high,left=left,low=low,faceDir=if(v==0 && t in .59.. .706) -1 else 1)
        rod(hx,hy,tip,top,'o'); dot(tip,top,'y')
        var px=tip; var py=top-2
        var slope=(.08+.29*strain)*sin(sec*11+1)
        var face=.0; var spin=sec*12
        if(t>.507 && toss) {
            val u=pass
            val end=when(v) { 0->x+lean+left; 2->176.0; else->x+lean*1.36 }
            val hat=G-24+bend+.26*abs(lean)-.85*abs(sin(T*(x-119)/15))*pace
            val finish=when(v) { 0->G-low-2; 2->G-8; else->hat }
            val throwWrist=sin(.507*14*11)
            val launchX=126+throwWrist*.7+11*sin(.07*throwWrist)
            px=mix(launchX,end,u); py=mix(G-32,finish,u)-15*flight(u)
            slope=(1-u)*.08*sin(sec*11+1)
            spin=12*min(sec,land*14.0)
            if(v==2) {
                face=.88*phase(.534,.682)
                val dt=max(.0,t-land)
                px+=dt*287-78*dt*dt
                py-=4*air(.683,.745)+air(.745,.779)
                spin+=(px-176)/7
                shadow(px,G+1,(11*ramp(u,.49,1.0)).roundToInt())
            }
        }
        china(px,py,slope,face,spin)
    }

    private fun Stage.club(x:Double,pace:Double) {
        val v=act
        val steady=phase(.3,.408)
        val send=hold(.452,.482,.483,.511)
        val end=if(v==2) .652 else .64
        val pass=linear(.514,end)
        val kick=if(v==2) hold(.538,.644,.694,.734) else .0
        val flick=if(v==2) linear(.687,.754) else .0
        val sink=arc(end,end+.052)
        val receive=if(v==1) phase(.546,.63) else .0
        val reach=6.0
        val lean=1-3*kick+1.6*send
        val high=11+5*steady-3*send+3*hold(.484,.514,.515,.571)-
            (if(v==0) 2*sink else 5*pass)
        val low=11+5*receive-2*receive*sink
        val bend=2*send+1.6*sink
        actor(CastMember.NILO,x,pace=pace,rest=119.0,carry=true,lean=lean,bend=bend,
            front=2+5*kick,up=5*kick-sink*kick,reach=reach,high=high,left=-6.0,low=low,
            faceDir=if(v==1 && t in .565.. .701) -1 else 1)
        val goal=when(v) { 1->x+lean-6; 2->mix(x+9,x+lean+reach,flick); 3->x+lean*1.36; else->x+lean+reach }
        val hat=G-22+bend+.26*abs(lean)-.85*abs(sin(T*(x-119)/15))*pace
        val top=when(v) { 1->G-low; 2->mix(G-7+sink,G-high,flick)-7*flight(flick); 3->hat; else->G-high }
        // Rotate about the centre of mass, not the handle. The handle settles
        // on the exact sole, hat or palm and travels out with its support.
        val angle=mix(1.12+.13*sin(sec*5),.084*sin(sec*7),steady)*(1-flight(pass))+
            (if(v==0) T*pass else .37*flight(pass))
        val px=if(pass==.0) x+lean+reach else mix(126.0,goal,pass)
        val py=if(pass==.0) G-high else mix(G-19,top,pass)-20*flight(pass)
        val cx=px+6*sin(angle)*(1-flight(pass)); val cy=py-6
        val ax=cx-6*sin(angle); val ay=cy+6*cos(angle)
        val ex=cx+5*sin(angle); val ey=cy-5*cos(angle)
        rod(ax,ay,ex,ey,'w'); rod(cx,cy,ex,ey,'r')
        sprite(ex,ey+2,".ii./iyyi/irri/.ii."); dot(ax,ay,'y')
    }

    private fun Stage.circus(id:Int) {
        val v=act
        val x=stop(119.0,.34,.73)
        val pace=1-still(.34,.73)
        if(id==12) { plate(x,pace); return }
        if(id==13) { club(x,pace); return }
        val demo=hold(.307,.393,.657,.742)
        val launch=hold(.302,.353,.358,.423)
        val catch=arc(.676,.724)
        val high=11+5*demo+3*launch-2*catch
        val fore=6+2*demo
        val bend=2*arc(.262,.354)+2*catch
        actor(CastMember.NILO,x,pace=pace,rest=119.0,carry=true,bend=bend,
            reach=fore,high=high,left=-fore,low=high)
        // Both balls leave the hands together, converge in an eclipse and
        // separate again. Only the orbital version suspends the fall.
        val pass=linear(.355,.676)
        val together=hold(.355,.461,.492,.657)
        val radius=(2+4*demo).roundToInt()
        for(i in 0..1) {
            val sign=2*i-1
            var dx=fore*(1-together)*sign; var h=high+3+19*flight(pass)
            val u=linear(.491,.676)
            when(v) {
                0 -> { dx+=sign*11*flight(u); h+=sign*7*flight(u) }
                1 -> {
                    val a=T*u
                    dx+=sign*11*flight(u)*cos(a)
                    h+=flight(u)*(7+sign*12*sin(a))
                }
                2 -> { h+=sign*11*flight(u); dx*=1-2*phase(.49,.59) }
                3 -> {
                    val down=linear(.491,.603); val up=linear(.603,.676)
                    dx+=sign*13*flight(u)
                    h=mix(h,radius+1.0,down*(1-up))+9*flight(up)
                }
            }
            val cx=x+dx; val cy=G-h
            for(j in -radius..radius) {
                val w=sqrt((radius*radius-j*j).toDouble()).roundToInt()
                line(cx-w-1,cy+j,cx+w+1,cy+j,'i')
                line(cx-w,cy+j,cx+w,cy+j,if(i==0) (if(j<1) 'y' else 'o') else 'n')
                if(i==1 && j<radius-1) dot(cx+w,cy+j,'w')
            }
            if(i==0 && demo>.2) for(j in 0..7) {
                val theta=j*T/8+sec*.6
                val ray=radius+3*demo
                line(cx+radius*cos(theta),cy+radius*sin(theta),cx+ray*cos(theta),min(G,cy+ray*sin(theta)),'y')
            }
        }
    }

    private fun Stage.sweep(x:Double,pace:Double) {
        val v=act
        val work=hold(.269,.356,.613,.725)
        val rake=phase(.335,.426)
        val push=if(v==1 || v==2) arc(.45,.601) else .0
        val duck=if(v==0 || v==3) arc(.478,.635) else .0
        val backswing=arc(.359,.407)
        val lean=1+2*work-2*backswing+push+2*duck
        val bend=work+2*duck+backswing
        val tip=x+7+work*(9-8*rake)+6*push
        val foot=G-2*(1-work)-7*push*phase(.478,.517)
        // Both hands lie ON the handle. The bundle stays down through the
        // collecting stroke; it only comes up on the follow-through.
        val grip=(tip-x-2)/18
        val stem=foot-3
        val head=x+2.0; val top=stem-sqrt(max(12.0,324-(tip-head)*(tip-head)))
        fun shaft(u:Double) = mix(top,stem,u)
        actor(CastMember.ROSA,x,pace=pace,rest=108.0,lean=lean,bend=bend,carry=true,
            reach=2+grip*10-lean,high=G-shaft(.55),left=2+grip*4-lean,low=G-shaft(.22))
        rod(head,top,tip,stem,'j'); sprite(tip,foot,"..ii.../.ijji../.iooyi./ioyoyyi/iiiiiii")
        for(i in 0..3) {
            val start=.058+.025*i
            val drift=1-coast(1-linear(start,.339+.013*i))
            val gather=phase(.364+i*.01,.427)
            val rest=120.0+1.7*i
            var px=mix(264.0,126.0+3*i,drift)-(6+1.3*i)*gather
            var py=G-(1-drift)*(10+9*abs(sin(sec*5+i)))-(i%2)*gather
            val depart=.463+.009*i
            if(t>depart) {
                val dt=t-depart
                val cast=linear(depart,.666+i*.013)
                val gust=dt-.03*(1-exp(-dt/.03))
                if(v==3) {
                    val catch=linear(depart,.612+.021*i)
                    val hat=x+lean*1.36+(i-1.5)*2.8
                    val brim=G-21+bend+.26*lean-.85*abs(sin(T*(x-108)/15))*pace
                    px=mix(rest,hat,catch)+3*sin(T*catch)
                    py=mix(G-i%2,brim,catch)-(14+i)*flight(catch)
                } else {
                    val right=v==1 || (v==2 && i%2==1)
                    val dx=if(right) 1 else -1
                    px=rest+dx*(403+i*29)*gust
                    val h=if(v==1) 31+i*3 else if(v==0) 17+i*3 else 12+i*4
                    py=G-(1-cast)*(i%2)-h*flight(cast)-6*abs(sin(43*dt))*cast
                    if(v!=1) py-=6*flight(cast)*sin(36*dt+i)
                }
            }
            sprite(px,py,if(sin(sec*6+i)>.4 && t in depart.. .616) ".iy./ioi./.i.." else LEAF,if(i%2==0) 1 else -1)
        }
    }

    private fun Stage.tend(id:Int) {
        val x=stop(108.0,.355,.735)
        val pace=1-still(.355,.735)
        if(id==16) { sweep(x,pace); return }
        val v=act; val giant=id==17
        val down=hold(.306,.392,.69,.759)
        val release=hold(.393,.445,.646,.689)
        val dip=hold(.311,.378,.399,.455)+hold(.637,.684,.696,.754)
        val pour=hold(.362,.409,.45,.502)
        val pot=x+7+4*down; val base=G-8+8*down
        val growth=phase(.433,if(giant) .558 else .545)
        val reach=if(giant && v==1) phase(.529,.656) else .0
        val ride=if(giant && v==2) hold(.478,.553,.596,.673) else .0
        val bow=if(!giant && v==3) arc(.526,.654) else .0
        val sprig=!giant && v==1; val pin=!giant && v==2
        val pluck=if(sprig || pin) phase(.478,.553) else .0
        val take=if(sprig || pin) phase(.553,.649) else .0
        val lean=1+2*dip+2*pour+3.8*bow+ride+reach+2*pluck*(1-take)
        val bend=4.5*dip+2.3*bow+ride*1.2
        val height=3+growth*(if(giant) 25+10*reach else 9.0)
        val tilt=if(giant && v==0) sin(sec*5)*8*growth else .0
        val cx=pot+tilt; val cy=base-4-height
        val y=G-14*ride
        val can=x-4+10*pour; val handle=y-11-5*pour+2*dip
        val hatX=x+lean*1.36-2
        val hatY=y-21+bend+.26*lean-.85*abs(sin(T*(x-108)/15))*pace
        val staging=x+lean+5
        val right=mix(pot-2,staging+ride*2,release)
        val palm=mix(base-3,y-11-9*reach-2*ride,release)
        val root=if(sprig) cx-4 else cx
        val head=if(sprig) cy+2 else cy
        val bouquetX=mix(root,if(sprig) x-7 else hatX,take)
        val bouquetY=mix(head,if(sprig) y-15 else hatY,take)-5*flight(take)
        val grip=if(pin) pluck*(1-phase(.642,.712)) else pluck
        val left=mix(can,bouquetX,grip); val low=mix(handle,bouquetY+if(sprig) 5 else 1,grip)
        // The magic leaf unfolds first, then actually carries her shoes.
        if(giant && v==2 && t in .451.. .696) {
            val open=hold(.451,.478,.672,.696)
            val end=pot-16*open
            rod(pot,base-4,(pot+end)*.5,y+1,'m')
            line(end,y+1,pot-3*open,y+1,'g'); line(end+2,y+2,pot-5*open,y+2,'m')
        }
        actor(CastMember.ROSA,x,y,pace=pace,rest=108.0,lean=lean,bend=bend,carry=true,
            reach=right-x-lean,high=y-palm,left=left-x-lean,low=y-low)
        shadow(pot,G+1,7)
        rod(pot,base-4,cx,cy,'m')
        for(d in -1..1 step 2) {
            val ax=mix(pot,cx,.44); val ay=base-4-height*.44
            val span=min(7.0,height*.4)
            rod(ax,ay,ax+d*span,ay-span*.64,'g')
        }
        sprite(pot,base,POT)
        if(giant) {
            val wind=if(v==3) 2*T*phase(.47,.717) else .0
            if(growth>.04) for(i in 0..9) {
                val a=T*i/10+wind
                val r=growth*(if(v==3 && i%2==1) 8 else 6)
                val tx=cx+r*cos(a); val ty=cy+r*sin(a)
                rod(cx,cy,tx,ty,if(i%2==0) 'o' else 'y')
                if(growth>.44) sprite(tx,ty+1,if(i%2==0) ".y./yyy/.o." else ".o./oyo/.o.")
            }
            if(growth>.26) sprite(cx,cy+2,".iii./ijhji/ijkji/ijjji/.iii.")
        } else {
            if(growth>.1) {
                val bud=if(growth<.44) ".r./iri/.i." else FLOWER
                sprite(if(pin) bouquetX else cx,if(pin) bouquetY+1 else cy+1,bud)
            }
            if(sprig && t>.461) {
                val branch=phase(.461,.548)
                val shoot=mix(pot,bouquetX,branch); val tip=mix(cy+6,bouquetY,branch)
                line(mix(pot,shoot,take),mix(cy+7,tip+5,take),shoot,tip,'m')
                if(branch>.42) sprite(shoot,tip+1,".iyo./iyyyi/.oyo./..o..")
            }
            if(v==0) for(d in -1..1 step 2) {
                val buds=phase(.497+.019*d,.629+.019*d)
                val tx=pot+5*d*buds; val ty=cy+7-5*buds
                line(pot,cy+7,tx,ty,'m')
                if(buds>.18) sprite(tx,ty+1,if(buds>.6) FLOWER else ".r./iri/.i.")
            }
        }
        // The can hooks back onto the apron when the left hand takes a cutting.
        line(x-2,y-10,can,handle,'j')
        sprite(can,handle+4,".iii.../ititi.i/iltttii/ibbbbi./.iiii..")
        val spout=handle-1+3*pour
        line(can+2,handle+2,can+5,spout,'l')
        for(i in 0..4) {
            val u=(t-.41-i*.009)/.034
            if(u in .0..1.0) rect(119+(i%3-1)*u,136+10*u*u,1,2,if(i%2==0) 'l' else 'w')
        }
    }

    private fun Stage.photo(id:Int) {
        val v=act
        val x=stop(104.0,.35,.725)
        val pace=1-still(.35,.725)
        val raise=hold(.302,.395,.622,.697)
        val pose=hold(.455,.54,.615,.69)
        val trigger=if(id==20) .415 else .575
        val snap=arc(trigger,trigger+.033)
        var crouch=.0; var lean=1.0
        if(id==18) {
            val mx=stop(140.0,.38,.683,true,true)
            val hop=if(v==0) air(.522,.628) else .0
            val knees=if(v==0) load(.522,.628) else .0
            val bow=if(v==1) pose else .0
            val split=if(v==2) pose else .0
            val kiss=if(v==3) hold(.463,.537,.54,.603) else .0
            val blow=if(v==3) arc(.544,.632) else .0
            val curtsy=arc(.619,.682)
            actor(CastMember.TECO,mx,G-12*hop,if(t<.68) -1 else 1,1-still(.38,.683),rest=140.0,
                lean=4.3*bow+2*curtsy+1.5*kiss,bend=3*bow+2*curtsy+knees,
                rear=-2-5*hop-6*split,lift=4*hop+7*split,front=2+5*hop,up=4*hop,
                reach=4+3*split+4*blow,high=11+9*hop+4*split+5*(kiss+blow),
                left=-4-2*split+8*kiss+9*blow,low=10+10*hop+6*split+6*(kiss+blow),lead=false)
            crouch=3*bow; lean+=1.5*pose
        }
        if(id==19) {
            crouch=if(v==0) 5*pose else .0
            lean+=if(v==1) 2*pose else pose
        }
        if(id==20) lean+=arc(.498,.622)
        val camX=x+lean+5-snap; val camY=G-11-6*raise+crouch+snap
        val eject=if(id==20) phase(.422,.507) else .0
        val open=if(id==20) phase(.483,.565) else .0
        val frameX=camX+1+5*open
        val frameY=camY+2-3*eject+4*open
        actor(CastMember.LUZ,x,pace=pace,rest=104.0,carry=true,lean=lean,bend=crouch,
            reach=5-snap+3*open,high=G-mix(camY,frameY,open),left=3.0,low=G-camY-1,
            faceDir=if(id==19 && v==3 && t in .556.. .712) -1 else 1)
        line(x-1,G-15+crouch,camX,camY+2,'k')
        if(eject>.0) {
            val h=(10*eject).roundToInt()
            rect(frameX-5,frameY-h,11,h,'w')
            if(h>=4) rect(frameX-4,frameY-h+1,9,h-3,'b')
        }
        sprite(camX,camY+2,".iii.../issssi./inbiiwi/insiiwi/.iiii..")
        if(t in trigger..trigger+.021) {
            val r=1+2*arc(trigger,trigger+.021)
            line(camX+4-r,camY,camX+4+r,camY,'w'); line(camX+4,camY-r,camX+4,camY+r,'w')
        }
        when(id) {
            18 -> if(v==3 && t>=.544) {
                val u=linear(.544,.652)
                val heart=mix(134.0,camX+2,u); val top=mix(G-16,camY-2,u)-8*flight(u)
                sprite(heart,top,if(u<.97) "rr.rr/rrrrr/.rar./..r.." else "r.r/.r.")
            }
            19 -> {
                val approach=linear(.048,.542)
                val land=phase(.435,.556)
                val takeoff=coast(linear(.626,.97))
                val px=when(v) { 0->128.0; 1->min(camX+2,114.0); 2->105.0; else->95.0 }
                val py=when(v) { 0->G-1; 1->camY-4; 2->G-23; else->G-21 }
                val dart=if(v==3) 1.0 else 1-land
                val wing=sin(sec*6)
                val bx=mix(131.0,px,land)+135*coast(1-approach)+4*wing*dart+
                    takeoff*(if(v==3) -250 else 248)
                val by=mix(G-18,py,land)-12*air(.442,.555)-17*takeoff+
                    4*sin(sec*4.6)*max(dart,takeoff)
                if(v==0 && t in .51.. .721) shadow(bx,G+1,(5*hold(.51,.557,.642,.721)).roundToInt())
                fly(bx,by,if(v==3 || t<.661) -1 else 1)
            }
            20 -> if(t>.455) {
                // A developing print, then feet over the lip. The landing point
                // on Luz travels with her; the water contact is in world space.
                val hatch=linear(.499,.576)
                val startX=mix(frameX,131.0,hatch)
                val startY=mix(frameY-3,122.0,hatch)-5*flight(hatch)
                var bx=startX; var by=startY
                var dir=1; var walk=.0; var fold=.0
                val head=G-22+abs(lean)*.26-.85*abs(sin(T*(x-104)/15))*pace
                when(v) {
                    0 -> {
                        val q=linear(.576,.706)
                        bx=mix(startX,x+lean,q)+7*flight(q)
                        by=mix(startY,head,q)-12*flight(q)
                        dir=if(t in .617.. .721) -1 else 1
                        fold=phase(.684,.725)
                    }
                    1 -> {
                        val q=linear(.576,.978)
                        bx+=146*q; by-=29*q+6*flight(q)+1.4*sin(q*31)
                    }
                    2 -> {
                        val q=linear(.576,.79)
                        bx+=43*q; by+=49*q*q-7*q
                        if(by>=154) {
                            val impact=(7+sqrt(49.0+4*49*32))/98
                            val a=.576+impact*.214
                            splash(131+43*impact,154,linear(a,a+.174))
                        } else if(t>.625) shadow(bx,154,(7*phase(.625,.739)).roundToInt())
                    }
                    3 -> {
                        walk=linear(.576,.708)
                        bx=mix(startX,x-13,walk)
                        by=mix(startY,G-1,walk)-6*flight(walk)
                        dir=if(t in .574.. .709) -1 else 1
                        fold=phase(.684,.721)
                        if(t>.592) shadow(bx,G+1,(7*phase(.592,.698)).roundToInt())
                        if(walk>=1) {
                            val step=sin(bx*.68)
                            by-=abs(step)*.65
                            line(bx-1,by,bx-1+2*step,G,'o'); line(bx+1,by,bx+1-2*step,G,'o')
                        }
                    }
                }
                val tiny="....iii../...iwwii./...iwiiyo/i..iwwi../iwwwwwi../.iccci.../..iii...."
                if(t<.492) {
                    sprite(frameX,frameY-3,if(t<.473) ".w./wcw" else "..ww./..wwo/wwww./.cc..")
                } else {
                    sprite(bx,by,tiny,dir,clip=if(v==2) 153 else 233)
                    if(t>.501 && by<154) {
                        val flap=sin(sec*19)*(1-fold)
                        line(bx,by-2,bx-dir*4,by-2+4*flap,'w')
                        line(bx,by-1,bx-dir*3,by-1+3*flap,'c')
                    }
                }
            }
        }
    }

    private fun Stage.rope() {
        val v=act
        val wait=still(.36,.70)
        val strain=hold(.284,.367,.48,.566)
        val heave=air(.314,.41)+air(.41,.504)
        val drag=if(v==0) phase(.49,.677) else .0
        val slip=if(v==1) phase(.494,.607) else .0
        val trip=if(v==1) air(.494,.605) else .0
        val wind=if(v==2) phase(.462,.654) else .0
        val leap=if(v==3) air(.528,.646) else .0
        val loop=if(v==3) arc(.474,.704) else .0
        val pull=if(v==0) arc(.466,.683) else .0
        val shift=29*drag-13*slip
        val back=v==1
        val d=if(back && t>.697) -1 else 1
        val x=stop(108.0,.36,.70,back=back)+shift
        val y=G-11*leap-4*trip
        val squash=when(v) {
            1 -> 6*hold(.594,.619,.638,.695)
            3 -> load(.528,.646)
            else -> .0
        }
        val lean=1-4*heave-3*trip+3.5*pull+wind
        val reach=6+heave+pull-3*trip
        val high=12+2*heave+5*wind+4*trip-3*loop-squash*.62
        val lead=if(back) 1-2*phase(.641,.754) else 1.0
        val grip=x+lead*(lean+reach); val h=y-high
        actor(CastMember.TECO,x,y,d,1-wait,rest=108+shift,lean=lean*lead*d,
            bend=heave*2+squash,front=2+2*strain+4*pull,up=leap*4+pull,
            rear=-2-3*strain-3*pull,lift=4*leap+4*trip,
            reach=reach*lead*d,high=high,left=3.0,low=high-1,carry=true)
        // Thirty-four one-pixel links deploy from a loose travelling loop.
        // Tension straightens them from the tip back; the loose end can sweep
        // underneath the shoes or coil around the fist, never disappear into it.
        val slack=hold(.22,.371,.633,.736)
        val loose=1-slack
        var px=grip; var py=h
        for(i in 1..34) {
            val u=i/34.0
            val wriggle=sin(sec*6-7*u)*(.38*slack+.18)*(1-pull)
            val restAngle=.32+loose*(T*u+.13)+wriggle
            var angle=mix(restAngle,-.24+.08*sin(u*6),pull)
            if(v==1) angle+=1.63*air(.475,.678)+.65*slip
            if(v==2) {
                // Gather starting at the loose end. Interpolating an absolute
                // clock angle would spin the whole rope several extra turns.
                val wound=max(.0,u+wind-1)
                angle=mix(restAngle,.3,wind)+2*T*wound-.45*sin(T*wind)*wind
            }
            if(v==3) angle=mix(angle,1.02+1.81*u,loop)
            val dx=cos(angle); val dy=sin(angle)
            val tx=px+dx; val ty=min(G-1,py+dy)
            line(px,py,tx,ty,if(i%6==0) 'o' else 'r')
            px=tx; py=ty
        }
        sprite(px,py+1,".i./iyi/.i.")
    }

    private fun Stage.wall() {
        val v=act
        val brace=hold(.252,.337,.497,.573)
        val press=hold(.452,.521,.567,.64)
        val shock=arc(.344,.41)
        val jump=if(v==0) air(.512,.661) else .0
        val recoil=if(v==1) air(.521,.639) else .0
        val crouch=if(v==2) hold(.472,.536,.641,.694) else .0
        val open=if(v==3) hold(.475,.577,.626,.695) else .0
        val move=if(v==1) -21*phase(.521,.658) else 21*phase(.512,.669)
        val mark=107+move
        val x=stop(107.0,.345,.692,back=v==1)+move
        val y=G-19*jump-6*recoil
        val d=if(v==1 && t>.687) -1 else 1
        val weight=if(v==0) load(.512,.661) else if(v==1) load(.521,.639) else .0
        val lean=brace+2.4*shock+1.7*press+2*crouch-4*recoil
        val bend=2*shock+5.6*crouch+weight
        val stand=1-still(.345,.692)
        val walk=if(v>=2) hold(.505,.54,.64,.673) else .0
        // The wall is x=116, never x=the current shoulder plus a constant.
        // Elbows fold under the impact. Fingers slide in opposite directions.
        val contact=hold(.32,.345,.515,.55)
        val hx=mix(x+d*(lean+5+3*open),116.0,contact)
        val hy=12+6*brace+3*jump-6*crouch-4*open+press
        val lx=mix(x+d*(lean-4-3*open),116.0,contact*(1-open))
        val ly=10+2*brace+9*jump-4*crouch+7*open
        actor(CastMember.TECO,x,y,d,stand+walk,rest=if(walk>.0) null else mark,
            lean=lean,bend=bend,front=2+2*brace,up=5*jump+2*recoil,rear=-2-2*brace,lift=4*jump+3*recoil,
            reach=(hx-x)*d-lean,high=hy,left=(lx-x)*d-lean,low=ly,carry=t in .28.. .685)
        if(contact>.15) {
            val fingers=(3*contact).roundToInt()
            rect(hx,y-hy-fingers+1,2,fingers,'w'); rect(lx,y-ly,2,fingers,'w')
        }
    }

    private fun Stage.stairway() {
        val v=act
        val x=track()
        val up=((x-51)/9).coerceIn(.0,7.0)
        val down=((x-141)/9).coerceIn(.0,7.0)
        val height=G-28
        val slide=linear(.51,.711)
        val cabin=if(v==3) hold(.482,.531,.71,.754) else .0
        val lift=10*air(.509,.618)-28*phase(.598,.724)
        val jump=if(v==1) air(.503,.689) else .0
        val leave=if(v==0) .0 else hold(.471,.502,if(v==1) .688 else .713,.753)
        val knees=if(v==1) load(.503,.689) else .0
        val floor=when {
            v==0 -> G-4*(up-down)
            x<114 -> G-4*up
            v==1 -> height+28*linear(.503,.689)-24*jump
            v==2 -> height+28*slide
            else -> height-lift
        }
        for(i in 1..7) {
            fun step(px:Double,y:Double,c:Char) {
                val life=1-ramp(abs(px-x),8.0,21.0)
                val w=(9*life).roundToInt()
                if(w>0) {
                    val left=if(px>x) px-4 else px+5-w
                    rect(left,y+1,w,1,c)
                    if(w>=3) rect(left+1,y+2,w-2,1,'b')
                }
            }
            step(51.0+9*i,G-i*4,'l')
            if(v==0) step(141.0+9*(7-i),G-i*4,'w')
            if(i==7) {
                step(123.0,height,'l')
                if(v==0) step(132.0,height,'l')
            }
        }
        var run=.0
        if(v==2 && t in .47.. .766) {
            run=hold(.481,.523,.695,.733)
            val extent=hold(.47,.515,.727,.766)*19
            for(i in -20..20) if(abs(i)<=extent) {
                val y=height+28*((x+i-123)/60.3).coerceIn(.0,1.0)
                dot(x+i,y+1,'w'); dot(x+i,y+2,'l')
            }
        }
        if(cabin>.0) {
            rod(x-9*cabin,floor+2,x+9*cabin,floor+2,'y')
            line(x-7*cabin,floor+1,x+7*cabin,floor+1,'w')
        }
        val bound=v==0 || x<=111 || x>=199
        actor(CastMember.TECO,x,floor,pace=1-leave,lean=1-3*leave,
            bend=knees+3*run+1.7*cabin,front=2+4*leave,up=5*jump-2.7*run,
            rear=-2-3*leave,lift=4*jump+2.3*run,reach=6.0,high=15+4*leave,
            left=-6.0,low=14+6*leave,stairs=true,onSteps=bound)
    }

    private fun Stage.mime(id:Int) {
        when(id) {
            21 -> rope()
            22 -> wall()
            else -> stairway()
        }
    }
}
