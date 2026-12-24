package com.tchellosimis.entretempo

import kotlin.math.*

/** Eight regulars on the upper walk. All choreography is evaluated at the playhead. */
object Promenade : Book {
    private const val G = 149.0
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
            "Salta com o skate", "Devolve de voleio", "Sobe para cabecear", "Passa por baixo da bola", seconds=10.0),
        tale(CastMember.CAIO, "Pé no chão", "Um impulso forte demais manda o skate na frente de Caio.",
            "Corre e alcança a prancha", "Volta sobre as rodas de trás", "Vira a prancha no ar", "Abre as pernas e deixa o skate passar por baixo", "dry", seconds=10.0),
        tale(CastMember.CAIO, "Rodas de passarinho", "Duas asas se abrem nos eixos e tiram o skate do chão.",
            "Ganha altura de bico erguido", "Salta enquanto a prancha faz a volta", "Vira o skate em pleno voo", "Raspa o chão antes de subir de novo", secret=true, seconds=11.0),
        tale(CastMember.RAUL, "Uma maçã na curva", "Uma maçã pula da cesta e Raul a apara com a mão livre.",
            "Devolve a fruta à cesta", "Come sem parar de pedalar", "Equilibra no capacete", "Joga por cima do ombro para o bagageiro", "day", seconds=11.0),
        tale(CastMember.RAUL, "Flores de passagem", "Raul freia ao lado de Dora e oferece as flores da cesta.",
            "Dora agradece e cheira as flores", "Dora acena e deixa o ramo na cesta", "Dora prende uma flor no cabelo", "Cada um fica com uma flor", seconds=14.0),
        tale(CastMember.RAUL, "Pedal de primavera", "Pétalas brotam nos aros e a bicicleta começa a flutuar.",
            "Plana com as duas rodas no ar", "A roda dianteira puxa a bicicleta para cima", "A roda traseira levanta o banco", "As flores se soltam ao vento", "spring", secret=true, seconds=11.0),
        tale(CastMember.DORA, "Pausa para a água", "Dora recupera o fôlego e abre a garrafinha.",
            "Bebe um gole", "Deixa a água correr à frente", "Refresca a cabeça", "Passa a garrafa por cima da cabeça", "summer"),
        tale(CastMember.DORA, "Aula de aquecimento", "Teco para para aprender os exercícios de Dora.",
            "Pulam juntos", "Fazem agachamentos", "Alongam a perna em frente um ao outro", "Esticam os braços numa passada larga", "dawn", seconds=14.0),
        tale(CastMember.DORA, "Lenço no vento", "O lenço de Dora se solta e ela dispara atrás dele.",
            "Pula para pegar a ponta", "Levanta com o pé e enrola no pescoço", "Prende o lenço na testa", "Estica o braço, mas o vento leva o lenço", "autumn", seconds=10.0),
        tale(CastMember.IRIS, "Fita de cetim", "Íris desenrola a fita e desenha no ar enquanto patina.",
            "Traça um círculo em arabesque", "Passa a fita rente ao piso", "Leva a fita sobre o ombro com o joelho erguido", "Abre as pernas num salto com espiral", "dry", seconds=12.0),
        tale(CastMember.IRIS, "Dança a dois", "Íris encontra Teco e oferece a mão para uma dança de patins.",
            "Saltam de mãos dadas", "Apoiam um no outro e se inclinam", "Trocam de lado num giro", "Erguem os braços enquanto Íris estende a perna", seconds=13.0),
        tale(CastMember.IRIS, "Patins de lua", "Uma lua fina se forma sob os patins e leva Íris para o alto.",
            "Desliza numa perna só", "Salta para fora da lua e volta", "Dá duas piruetas", "Agacha e desce até a pista", "night", secret=true, seconds=12.0),
        tale(CastMember.NILO, "As três bolinhas", "Nilo abre as mãos e põe três bolas em movimento.",
            "Aumenta a altura da cascata", "Empilha as três na palma", "Usa o pé para salvar uma bola", "Faz uma roda ao redor do rosto", seconds=14.0),
        tale(CastMember.NILO, "Clava na palma", "Nilo apruma a clava e testa o equilíbrio.",
            "Lança e pega depois de um giro", "Passa por cima da cabeça", "Equilibra na ponta do pé", "Sustenta no alto do gorro", "day"),
        tale(CastMember.NILO, "Eclipse de bolso", "Nas mãos de Nilo duas bolinhas viram sol e lua e o dia se esconde.",
            "Afasta os astros na diagonal", "Faz um astro orbitar o outro", "Troca o sol e a lua de mão", "Faz os dois quicarem dos lados", "dusk", secret=true, seconds=15.0),
        tale(CastMember.ROSA, "Um gole para o vaso", "Rosa pousa o vaso e rega um brotinho.",
            "O ramo dá três flores", "Separa uma muda para levar", "Enfeita o chapéu com a flor", "Se inclina para sentir o perfume", seconds=15.0),
        tale(CastMember.ROSA, "Vento contra a vassoura", "Rosa junta as folhas e o vento desfaz o montinho.",
            "As folhas voltam por trás dela", "Um golpe manda tudo para o alto", "O monte se divide em duas correntes", "As folhas pousam no chapéu", "autumn", seconds=14.0),
        tale(CastMember.ROSA, "Girassol de passeio", "Uma gota faz o girassol crescer mais alto que Rosa.",
            "O caule balança de um lado para o outro", "Rosa estica o braço e a flor cresce mais", "Rosa sobe agarrada ao caule", "A corola gira como um moinho", secret=true, seconds=15.0),
        tale(CastMember.LUZ, "Olha o passarinho", "Luz aponta a câmera e Teco prepara sua melhor pose.",
            "Fotografa um salto", "Se abaixa para captar uma reverência", "Registra um equilíbrio numa perna", "Recebe um beijo pelo ar", seconds=14.0),
        tale(CastMember.LUZ, "Modelo inquieta", "Uma borboleta muda de lugar quando Luz tenta enquadrá-la.",
            "Pousa no chão e Luz se abaixa", "Inspeciona a lente", "Se esconde no cabelo de Luz", "Dá a volta e sai por trás da câmera", "spring", seconds=14.0),
        tale(CastMember.LUZ, "Fora do retrato", "Da foto recém-revelada escapa um minúsculo pato.",
            "Faz ninho no cabelo de Luz", "Ganha o céu", "Mergulha no lago", "Acompanha Luz a pé", secret=true, seconds=15.0),
        tale(CastMember.TECO, "A corda teimosa", "Teco puxa uma corda que parece ter vontade própria.",
            "A corda arrasta Teco", "Teco tropeça para trás", "Enrola a corda no punho", "Salta sobre a volta da corda", seconds=13.0),
        tale(CastMember.TECO, "Parede de vento", "Teco esbarra numa parede invisível e procura uma saída com as mãos.",
            "Salta por cima", "É repelido e volta pelo caminho", "Passa agachado", "Abre uma porta com os braços", seconds=13.0),
        tale(CastMember.TECO, "Degraus de ar", "Degraus surgem sob os pés de Teco e o levam para o alto.",
            "Desce pela outra escada", "Pula do último degrau", "Desliza por uma rampa", "Pega um elevador de um degrau só", secret=true, seconds=12.0)
    )

    private fun mix(a:Double,b:Double,q:Double) = a + (b-a)*q
    private fun wave(q:Double) = sin(PI*q.coerceIn(0.0,1.0))
    private fun Stage.hold(a:Double,b:Double,c:Double,d:Double) = phase(a,b)-phase(c,d)
    private val Stage.act get() = if (t < .45) 0 else variant
    // Quadratic brakes and launches: arrive at rest without crawling in from the edge.
    private fun Stage.stop(at:Double=108.0, a:Double=.37, b:Double=.70, right:Boolean=false, back:Boolean=false):Double {
        val u=1-linear(0.0,a); val v=linear(b,1.0)
        return at+((if(right) 267 else -27)-at)*u*u+((if(right==back) 267 else -27)-at)*v*v
    }
    private fun Stage.still(a:Double=.37,b:Double=.70) = hold(a-.075,a,b,b+.075)
    private fun Stage.track() = -22+284*t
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
    // Feet are constrained to the floor on the support half of each step; only the
    // free foot travels forward. Manual targets are sole positions, not ankles.
    private fun Stage.actor(who:CastMember,x:Double,y:Double=G,d:Int=1,pace:Double=0.0,
                            lean:Double=0.0,bend:Double=0.0,
                            front:Double=1.5,up:Double=0.0,rear:Double=-1.5,lift:Double=0.0,
                            reach:Double=3.5,high:Double=10.0,left:Double=-3.5,low:Double=9.0,
                            lead:Boolean=true,ground:Double=G,carry:Boolean=false,stairs:Boolean=false,onSteps:Boolean=stairs) {
        val run=who==CastMember.DORA
        val wheels=who==CastMember.IRIS
        val length=if(stairs) 18.0 else if(run) 21.0 else 15.0
        val cycle=if(stairs) (x-51+4.5)/length else x*d/length
        val q=cycle-floor(cycle)
        val swing=cos(T*q)*pace
        val bounce=abs(sin(T*q))*pace*(if(run) 1.75 else .85)
        val hip=y-(if(wheels) 11 else 9)-bounce+bend
        val sx=x+d*lean; val sy=hip-5+abs(lean)*.30
        val face=sx+d*lean*.36
        val hands=if(carry || who==CastMember.NILO || who==CastMember.LUZ || who==CastMember.ROSA) .0 else pace
        val skin=who.skin
        if(lead) focus(sx,sy+1.0)
        shadow(x,ground+1,if(ground-y>4) 7 else 11)
        fun leg(near:Boolean,offset:Double,height:Double) {
            val p=if(near) q else (q+.5)%1.0
            val duty=if(run) .35 else .50
            val recovery=((p-duty)/(1-duty)).coerceAtLeast(0.0)
            val stride=if(p<duty) (duty*.5-p)*length else -cos(PI*recovery)*duty*.5*length
            val toe=x+d*mix(offset,stride,pace)
            val rise=wave(recovery)*pace
            val support=if(onSteps) {
                val step=((toe-51)/9).roundToInt().coerceIn(0,7)-((toe-141)/9).roundToInt().coerceIn(0,7)
                mix(G-4*step,y,rise)
            } else y
            val base=support-height*(1-pace)-rise*(if(run || stairs) 4.7 else 2.8)
            val ankle=base-(if(wheels) 3 else 1)
            val joint=x+(if(near) -1 else 1)*d
            val knee=(joint+toe)*.5+d*((7-hypot(toe-joint,ankle-hip))*.53+rise*2).coerceIn(.0,4.0)
            val ky=(hip+ankle)*.5-rise*1.1
            val col=if(near) who.leg else if(run) 'j' else 's'
            rod(joint,hip,knee,ky,col); rod(knee,ky,toe,ankle,col)
            dot(knee,ky,col)
            val shoe=if(near) who.shoe else 'c'
            if(wheels) {
                sprite(toe+d,base,".ii../ivvi./iwwii/iyiyi",d)
            } else {
                // Raised heel on toe-off; a flat four-pixel sole while planted.
                val heel=if(recovery in .04.. .47 && pace>.4) 1 else 0
                line(toe-d,base-heel,toe+3*d,base,'i')
                line(toe,base-1-heel,toe+2*d,base-1,shoe)
                dot(toe+3*d,base-1,'i'); dot(toe-d,base-1-heel,'i')
                dot(toe,base-2-heel,if(run) 'w' else shoe)
            }
        }
        val pump=if(run) 5.0 else 4.0
        arm(sx+d,sy,sx+d*mix(reach,2+swing*pump,hands),y-mix(high,if(run) 13.0+swing*2 else 9.0+abs(swing),hands),d,who.sleeve,skin)
        leg(false,front,up); leg(true,rear,lift)
        // Shear the waist into the shoulder in a deep lean.
        if(abs(lean)>1) rod(x,hip-1,sx,sy,who.sleeve)
        sprite((x+sx)*.5,hip+1,who.suit,d)
        sprite(face,sy-1,who.head,d)
        if(who==CastMember.TECO) {
            val tail=sin(sec*6+x*.09)
            line(sx-2*d,sy,sx-7*d,sy+tail,'a'); line(sx-2*d,sy-1,sx-8*d,sy-1+tail,'r')
        }
        arm(sx-d,sy,sx+d*mix(left,-1-swing*pump,hands),y-mix(low,if(run) 12.0-swing*2 else 9.0+abs(swing),hands),d,who.sleeve,skin)
    }

    private const val BALL=".iii./iryri/irrai/iaaai/.iii."
    private const val LEAF="...i./.iyyi/iooi./iji../i...."
    private const val APPLE="...gi/.iiki/iryri/irrai/.iai."
    private const val FLOWER=".iri./irrri/iryri/.iri."
    private const val POT="iiiiii/ioyyoi/ijjoji/.ijoi./.iiii."
    private fun Stage.flower(x:Double,y:Double,h:Double=9.0) {
        line(x,y,x,y-h,'m'); line(x-3,y-h*.68,x,y-h*.48,'g'); line(x,y-h*.34,x+3,y-h*.58,'g')
        sprite(x,y-h+2,FLOWER)
    }
    private fun Stage.fly(x:Double,y:Double,d:Int=1) {
        val flap=sin(sec*14)
        sprite(x,y+1,when {
            flap>.4 -> "ii...ii/iyirioi/.ioioi./.ioioi./..iii.."
            flap<-.4 -> "...i.../iiyiyii/ioyiyoi/.ii.ii."
            else -> ".ii../.iyii/..ioi/..ii."
        },d)
    }
    private fun Stage.wing(x:Double,y:Double,d:Int,q:Double,grow:Double=1.0) {
        val tip=x+d*(5+3*abs(cos(q)))*grow; val top=y-6*sin(q)*grow
        for(j in 0..2) rod(x,y+j,tip-d*j,top+2*j,if(j==2) 'l' else 'w')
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

    private fun Stage.board(id:Int) {
        val x=track(); val v=act
        val roll=sin(x*.21)
        var push=max(.0,roll)*(1-hold(.25,.37,.72,.82))
        var deck=x; var air=0.0; var gap=0.0; var pitch=0.0; var turn=0.0
        var split=0.0; var tuck=0.0; var hand=0.0; var run=.0
        when(id) {
            0 -> {
                val kick=if(v==1) arc(.48,.56) else .0
                val head=if(v==2) arc(.465,.575) else .0
                val dodge=if(v==3) hold(.46,.51,.55,.60) else .0
                air=if(v==0) 11*arc(.46,.59) else 5*head
                split=kick; tuck=hold(.36,.43,.45,.49)+dodge*2
                pitch=kick*3; hand=head+dodge
                val dist=t-.52
                val target=if(v==2) 3.0 else 9.0
                val hit=if(v==2) 31.0 else if(v==3) 24.0 else 5.0
                val blend=phase(.45,.52)
                val bx=if(dist<=0) 126+mix(9.0,target,blend)-280*dist
                       else 126+target+(if(v==1 || v==2) 410 else -335)*dist
                val by=G-2-mix(3+abs(sin(dist*26))*12,hit,blend)-
                    if(dist<=0) .0 else when(v) {
                        2 -> 17*arc(.52,.66)-29*phase(.60,.78)+6*abs(sin(max(.0,t-.78)*25))
                        3 -> -22*phase(.53,.65)+10*abs(sin(max(.0,t-.65)*27))
                        else -> (if(v==1) 23 else 7)*abs(sin(dist*24))
                    }
                shadow(bx,G+1,5); sprite(bx,by+2,BALL)
            }
            1 -> {
                // The deck rolls out from under the pushing foot.
                val slip=hold(.32,.445,.54,.64)
                push+=arc(.27,.39); deck+=13*slip; hand=slip
                run=hold(.34,.42,.53,.59); gap=-3*run+7*arc(.53,.65)
                when(v) {
                    0 -> { deck+=6*arc(.45,.59); gap+=3*arc(.53,.65) }
                    1 -> { pitch=6*hold(.59,.65,.74,.81); tuck=arc(.56,.72) }
                    2 -> { turn=T*phase(.54,.64); gap+=7*arc(.54,.64); air=3*arc(.54,.64) }
                    3 -> { deck-=23*arc(.535,.65); gap+=9*arc(.535,.65); split=arc(.535,.65) }
                }
            }
            else -> {
                val grow=phase(.29,.41)
                val high=hold(.365,.50,.73,.855)
                air=high*(13+2*sin(sec*4)); hand=high
                when(v) {
                    0 -> { pitch=4*arc(.48,.62); air+=19*arc(.50,.69) }
                    1 -> { gap=15*arc(.49,.67); deck+=10*sin(T*linear(.49,.67)); split=arc(.49,.67) }
                    2 -> { turn=T*phase(.50,.68); gap=12*arc(.49,.69); tuck=arc(.49,.69) }
                    3 -> { tuck=2*arc(.49,.70); air-=12*arc(.48,.59); air+=23*arc(.59,.74); pitch=4*arc(.59,.70) }
                }
                if(grow>0) for(d in -1..1 step 2) {
                    val root=deck+5*d*cos(turn)
                    wing(root,G-3-air-(pitch+6*sin(turn))*(.5+.35*d),d,sec*10,grow)
                }
            }
        }
        val floor=G-air-3
        val stretch=cos(turn); val tip=pitch+6*sin(turn)
        val a=deck-7*stretch; val b=deck+7*stretch
        val ya=floor+1; val yb=ya-tip
        rod(a,ya,b,yb,if(stretch<0) 'y' else 't'); dot(a,ya-1,'i'); dot(b,yb-1,'i')
        for(i in 0..1) {
            val q=if(i==0) .18 else .82
            sprite(mix(a,b,q),mix(ya,yb,q)+2,"iyi/.i.")
        }
        val reach=arc(.40,.55)+hand
        actor(CastMember.CAIO,x,floor-gap,pace=run,lean=1.0+push+hand,bend=1+2*tuck+push,
            front=4+4*split,up=pitch*.8+split*2,rear=-4-3*push-2*split,lift=-2*push+2*split,
            reach=6.0,high=12+reach*3,left=-7.0,low=10+roll+hand*5-tuck*3)
    }

    private fun Stage.wheel(x:Double,y:Double,q:Double,bloom:Double) {
        if(bloom>0) for(i in 0..5) {
            val a=q+i*T/6
            rod(x+4*cos(a),y+4*sin(a),x+(4+4*bloom)*cos(a),y+(4+4*bloom)*sin(a),if(i%2==0) 'y' else 'r')
        }
        sprite(x,y+5,"...iiiii.../..icwwwci../.ic.....ci./ic.......ci/iw.......wi/iw.......wi/iw.......wi/ic.......ci/.ic.....ci./..iccccci../...iiiii...")
        line(x-3*cos(q),y-3*sin(q),x+3*cos(q),y+3*sin(q),'c'); dot(x,y,'i')
    }
    private fun Stage.cycle(id:Int) {
        val v=act
        val stop=if(id==4) still() else .0
        val x=if(id==4) stop() else track()
        var lift=.0; var nose=.0; var flowerBack=.0; var flowerFront=.0
        if(id==5) {
            val opening=phase(.28,.43)
            flowerBack=opening; flowerFront=opening
            lift=6*phase(.38,.49)
            when(v) {
                0 -> { lift+=16*arc(.47,.80); nose=4*arc(.47,.63) }
                1 -> { nose=9*hold(.47,.55,.73,.81); lift-=6*phase(.47,.57); flowerBack-=phase(.47,.55) }
                2 -> { nose=-8*hold(.47,.54,.71,.81); lift+=12*hold(.47,.54,.71,.81); flowerFront-=phase(.47,.55) }
                3 -> { lift+=11*arc(.47,.66); flowerBack-=phase(.63,.74); flowerFront-=phase(.63,.74) }
            }
            lift*=1-phase(.80,.90)
        }
        val y=G-5-lift; val front=y-nose
        val q=x*.21
        shadow(x-8,G+1,10); shadow(x+8,G+1,10)
        wheel(x-8,y,q,flowerBack); wheel(x+8,front,q,flowerFront)
        if(id==5 && v==3 && t>.63) {
            // Two ripe seed heads break loose, leaving the tyres on the path.
            for(d in -1..1 step 2) {
                val u=phase(.63,.95)
                val px=x+8*d-290*u; val py=y-5-28*u-7*d*arc(.63,.95)
                sprite(px,py,FLOWER)
            }
        }
        val seat=x-3; val hip=y-6; val bar=x+6; val by=front-7
        val pedal=x-1; val crank=y-1-nose*.32
        rod(x-8,y,seat,hip,'r'); rod(seat,hip,bar,by+2,'o'); rod(bar,by+2,pedal,crank,'r')
        rod(pedal,crank,x-8,y,'a'); rod(bar,by,x+8,front,'c'); rod(seat,hip,pedal,crank,'r')
        rect(seat-2,hip,5,2,'i'); line(bar-2,by,bar+1,by,'i')
        val angle=x*.32
        for(i in 0..1) {
            val a=angle+i*PI
            val px=mix(pedal+cos(a)*2.6,seat-1,stop*i)
            val py=mix(crank+sin(a)*2.6,G-1,stop*i)
            val knee=px+2.5; val ky=(hip+py)*.5-1.7
            rod(seat,hip,knee,ky,if(i==1) 'b' else 's'); rod(knee,ky,px,py,'n')
            sprite(px+1,py+1,"iwwi/iiii")
        }
        val sx=x; val sy=hip-5+.18*(-nose)
        val salute=if(id==5) hold(.4,.5,.75,.82) else .0
        arm(sx,sy,bar,by,1,'g','f')
        sprite(x-2,hip+1,CastMember.RAUL.suit); sprite(x+1,sy-1,CastMember.RAUL.head)
        focus(sx,sy+2)
        val basket=x+11; val rim=by+1
        var hx=bar; var hy=by
        when(id) {
            3 -> {
                val toss=arc(.32,.55)
                val catch=hold(.42,.54,.65,.72)
                hx-=2*catch; hy-=5*catch
                val ax=mix(basket,hx,phase(.32,.55)); val ay=mix(rim,hy,phase(.32,.55))-18*toss
                var fx=ax; var fy=ay
                when(v) {
                    0 -> { fx=mix(ax,basket,phase(.58,.70)); fy=mix(ay,rim,phase(.58,.70))-7*arc(.58,.70) }
                    1 -> { fx-=2*catch*phase(.45,.55); fy-=2*catch*phase(.45,.55) }
                    2 -> { fx=mix(ax,x+1,phase(.55,.68)); fy=mix(ay,sy-10,phase(.55,.68))-12*arc(.55,.68) }
                    3 -> { fx=mix(ax,x-9,phase(.55,.74)); fy=mix(ay,hip-1,phase(.55,.74))-19*arc(.55,.74) }
                }
                rect(x-12,hip-1,7,2,'k')
                if(v!=1 || t<.63) sprite(fx,fy,APPLE)
                else if(t<.68) sprite(fx,fy,".i./iri/.i.")
            }
            4 -> {
                val runner=stop(126.0,.38,.68,true,true)
                val turn=if(t>.675) 1 else -1
                val give=phase(.42,.54)
                val take=if(v==1) .0 else phase(.54,.64)
                val run=1-still(.38,.68)
                val hand=runner+(2*phase(.645,.705)-1)*(6-3*take)
                val bloomX=mix(basket,hand,give)
                val bloomY=mix(rim+1,G-10,give)
                val bow=if(v==0) arc(.57,.68) else .0
                actor(CastMember.DORA,runner,d=turn,pace=run,lean=bow*2,bend=bow*2,reach=6-3*take,high=10.0,carry=v==0 || v==3,
                    left=-3-3*(if(v==3) arc(.46,.67) else .0),low=10+8*arc(.55,.68),lead=false)
                hx+=3*hold(.36,.44,.56,.65); hy-=2*arc(.40,.55)
                when(v) {
                    0 -> flower(bloomX,bloomY-5*bow,7.0)
                    1 -> flower(mix(bloomX,basket,phase(.54,.65)),mix(bloomY,rim,phase(.54,.65)))
                    2 -> flower(mix(bloomX,runner+turn*2,phase(.54,.65)),bloomY-8*take,6.0)
                    3 -> { flower(bloomX,bloomY,7.0); if(t>.54) flower(mix(bloomX,basket,take),mix(bloomY,rim,take),7.0) }
                }
            }
            else -> { hx-=10*salute; hy-=7*salute }
        }
        if(id!=5) sprite(basket,rim+4,"iiiiiii/iyoyoyi/ioyoyoi/.ijjji./..iii..")
        arm(sx-2,sy,hx,hy,1,'g','f')
    }

    private fun Stage.runPath(id:Int) {
        val v=act
        val x=if(id==8) track() else stop()
        val wait=if(id==8) .0 else still()
        when(id) {
            6 -> {
                val breathe=hold(.32,.41,.63,.69)
                val drink=if(v==0) hold(.46,.53,.61,.66) else .0
                val pour=if(v==1) hold(.46,.54,.62,.68) else .0
                val cool=if(v==2) hold(.46,.54,.62,.68) else .0
                val toss=if(v==3) arc(.48,.65) else .0
                val side=if(v==3) phase(.48,.65) else .0
                val high=11+2*breathe+4*drink+8*pour+13*cool
                val reach=5+2*breathe-3*drink-4*cool
                val lean=1+2*breathe+sin(sec*5)*breathe*.45-2*(pour+cool)
                actor(CastMember.DORA,x,pace=1-wait,lean=lean,bend=breathe,
                    reach=reach,high=high,left=-5.0,low=9+side*3,carry=true)
                val bx=x+lean+mix(reach,-5.0,side); val by=G-mix(high,12.0,side)-19*toss
                val a=1.55*drink+2.8*(cool+pour)+T*side
                val dx=sin(a); val dy=cos(a)
                rod(bx+2*dx,by+2*dy,bx-2*dx,by-2*dy,'l'); dot(bx,by,'w')
                rect(bx-3*dx,by-3*dy,2,2,'b')
                if(pour+cool>.8) for(i in 0..3) {
                    val drop=(sec*2.4+i*.25)%1.0
                    val u=bx-1+sin(i*4.0)*drop*3
                    val h=by+3+(G-by-3)*drop
                    rect(u,h,1,2,if(i%2==0) 'w' else 'l')
                }
            }
            7 -> {
                val partner=stop(133.0,.40,.7,true,true)
                val show=arc(.31,.45)
                val u=hold(.46,.515,.615,.68)
                val beat=abs(sin(T*linear(.46,.66)))*u
                fun drill(px:Double,k:Int) {
                    val run=if(k==1) 1-wait else 1-still(.40,.7)
                    val hop=if(v==0) beat else .0
                    val squat=if(v==1) beat else .0
                    val heel=if(v==2) u else .0
                    val lunge=if(v==3) u else .0
                    val direction=if(k==-1 && t<.69) -1 else 1
                    val greet=if(k==1) show else arc(.37,.49)
                    actor(if(k==1) CastMember.DORA else CastMember.TECO,px,G-5*hop,direction,run,
                        lean=1+2*lunge,bend=4*squat+3*lunge,front=2+4*hop+4*lunge,
                        rear=-2-4*hop-5*lunge-4*heel,lift=heel*7,
                        reach=4+2*squat+3*lunge,high=11+8*greet+9*hop+4*heel+4*squat,
                        left=-4-2*heel+10*squat,low=10+10*hop+4*squat+4*lunge,lead=k==1)
                }
                drill(x,1); drill(partner,-1)
            }
            else -> {
                // A gust undoes the runner's yellow scarf. Stay with the same end of it.
                val gust=phase(.26,.45); val collect=phase(.46,.61)
                val catch=hold(.46,.60,.65,.74)
                val kick=if(v==1) arc(.54,.68) else .0
                val raised=if(v==0) catch else .0
                val y=G-4*raised
                actor(CastMember.DORA,x,y,pace=1-max(catch,kick),lean=1+catch,carry=v==0 && t>.60,
                    front=2+6*kick,up=kick*6,reach=4+3*catch,high=11+10*raised,left=-5.0,low=10+5*catch)
                val blow=if(v==3) phase(.58,.90) else .0
                val endX=when(v) { 0->5+4*catch;1->10.0;2->1.0;else->19.0 }
                val endY=when(v) { 0->11+14*catch;1->7.0;2->20.0;else->13.0 }
                val returnToNeck=if(v==1) phase(.61,.74) else .0
                val dx=mix(mix(-2.0,18.0,gust),endX,collect)
                val tip=x+mix(dx,-2.0,returnToNeck)+blow*94
                val ty=G-mix(mix(16+11*arc(.26,.49),endY,collect),16.0,returnToNeck)-13*arc(.61,.74)*kick-15*blow
                for(i in 0..10) {
                    val h=ty+i*.22+sin(sec*8-i*.5)*i*.22
                    rect(tip-i,h,1,2,'o'); dot(tip-i,h,'y')
                }
            }
        }
    }

    private fun Stage.dance(id:Int) {
        val v=act
        val x=if(id==10) stop(114.0,.41,.69) else track()
        val glide=sin(x*.14); val begin=hold(.24,.39,.72,.83)
        val pose=hold(.455,.53,.65,.74)
        var y=G; var lean=1+glide; var bend=1.0
        var front=2+glide*2; var rear=-2+glide*2
        var lift=max(.0,-glide)*2; var up=max(.0,glide)*2
        var right=6.0; var high=12+2*glide; var left=-6.0; var low=12-2*glide
        var d=1
        if(id==9) {
            val curl=linear(.45,.72)
            val theta=when(v) {
                0 -> T*curl
                1 -> -PI*pose*.65
                2 -> PI*pose*.82
                else -> -T*curl
            }
            val spiral=if(v==3) pose else .0
            high+=begin*3+5*sin(theta); right=6*cos(theta)
            when(v) {
                0 -> { lift+=8*pose; rear-=7*pose; lean+=2*pose }
                1 -> { bend+=4*pose; up+=4*pose; front+=7*pose }
                2 -> { low+=9*pose; left+=3*pose; lean-=2*pose; up+=4*pose; front+=4*pose }
                3 -> { val leap=arc(.48,.65); y-=13*leap; front+=6*leap; rear-=6*leap; up+=4*leap; lift+=4*leap }
            }
            // Cloth trails the wand in a traveling wave, never a detached effect.
            val ax=x+lean+right; val ay=y-high
            val length=6.0
            var px=ax+length*cos(theta); var py=ay-length*sin(theta)
            rod(ax,ay,px,py,'w')
            for(i in 1..24) {
                val u=i/24.0
                val a=theta-u*(2.5+4*spiral)
                val xx=ax+length*cos(theta)-u*19+begin*u*10*cos(a)
                val yy=(ay-length*sin(theta)+u*5*sin(sec*5-u*7)-u*begin*(7*sin(a)+5)).coerceAtMost(G-1)
                line(px,py+1,xx,yy+1,'p'); line(px,py,xx,yy,if(i>18) 'y' else 'r')
                px=xx; py=yy
            }
        } else if(id==10) {
            val meet=hold(.17,.41,.68,.86)
            val swap=if(v==2) phase(.47,.66) else .0
            val px=stop(128.0,.41,.69,true,true)-28*swap-275*swap*linear(.69,1.0).pow(2)
            val leap=if(v==0) arc(.485,.63) else .0
            val dip=if(v==1) pose else .0
            val tail=if(v==3) pose else .0
            val partnerDir=if((swap>.5 && t<.68) || (t>.69 && v!=2)) 1 else -1
            val pY=G-7*leap-3*arc(.47,.66)*(if(v==2) 1 else 0)
            actor(CastMember.TECO,px,pY,partnerDir,1-meet,lean=1-3*dip,bend=3*dip,
                rear=-3-5*leap,lift=6*leap,reach=6.0,high=14+6*tail,left=-6.0,low=12+7*leap+4*tail,lead=false)
            d=if(swap>.5 && t<.70) -1 else 1
            y-=7*leap; lift+=9*tail+5*leap; rear-=7*tail+3*leap
            high=mix(high,14.0,meet)+6*tail; low+=7*leap+4*tail
            lean=mix(lean,1.0,meet)-3*dip; bend+=3*dip
        } else {
            val rise=hold(.30,.45,.74,.87)
            val crescent=hold(.25,.38,.80,.92)
            val sail=if(v==0) pose else .0
            val jump=if(v==1) arc(.475,.70) else .0
            val spin=if(v==2) linear(.465,.705) else .0
            val fall=if(v==3) arc(.47,.70) else .0
            val h=rise*16+sail*13-fall*15+3*rise*sin(sec*2)
            val moon=G-h
            y=moon-16*jump
            lift+=sail*9+6*jump; rear-=7*sail+5*jump; front+=6*jump; up+=5*jump+4*fall
            high+=6*rise; low+=8*spin*(1-spin)*4; bend+=4*fall
            d=if(cos(spin*T*2)<0) -1 else 1
            val w=(11*crescent).roundToInt()
            if(w>0) for(i in -w..w) {
                val u=i.toDouble()/w
                val cy=moon-5*u*u
                line(x+i,cy,x+i,cy+3*(1-u*u),'o'); line(x+i,cy,x+i,cy+2*(1-u*u),'y'); dot(x+i,cy,'w')
            }
        }
        actor(CastMember.IRIS,x,y,d,lean=lean,bend=bend,front=front,up=up,rear=rear,lift=lift,
            reach=right,high=high,left=left,low=low)
    }

    private fun Stage.circus(id:Int) {
        val v=act
        val x=stop(119.0,.34,.73)
        val wait=still(.34,.73)
        val demo=hold(.28,.385,.685,.75)
        val finale=hold(.465,.545,.62,.70)
        val bow=arc(.69,.76)
        var reach=6.0; var high=11.0; var left=-6.0; var low=11.0
        var step=.0; var lean=bow*3; var bend=bow*2
        if(id==12) {
            val spin=linear(.315,.705)*3*T
            high+=demo*1.5*cos(spin*3); low-=demo*1.5*cos(spin*3)
            if(v==2) { step=finale; lean-=finale*2 }
            if(v==3) { high+=4*finale; low+=4*finale }
            actor(CastMember.NILO,x,pace=1-wait,lean=lean,bend=bend,front=2+step*6,up=step*5,
                reach=reach,high=high,left=left,low=low)
            for(i in 0..2) {
                val a=spin+i*T/3
                val origin=if(i==0) -5.0 else 5.0
                var dx=mix(origin,7*cos(a),demo)
                var dy=mix(12.0+i,12+abs(sin(a))*18,demo)
                when(v) {
                    0 -> dy+=finale*14*abs(sin(a))
                    1 -> { dx=mix(dx,6.0,finale); dy=mix(dy,14.0+5*i,finale) }
                    2 -> if(i==1) { dx=mix(dx,9.0,finale); dy=mix(dy,8.0+5*abs(sin(a)),finale) }
                    3 -> { dx=mix(dx,12*cos(a),finale); dy=mix(dy,22+11*sin(a),finale) }
                }
                sprite(x+dx+lean,G-dy+2,when(i) {
                    0 -> BALL
                    1 -> ".iii./iwyoi/iyyoi/ioooi/.iii."
                    else -> ".iii./iwlli/illbi/ibbbi/.iii."
                })
            }
        } else if(id==13) {
            val raise=hold(.31,.405,.655,.73)
            high+=raise*5
            val kick=if(v==2) finale else .0
            val flip=if(v==0) linear(.47,.65) else .0
            if(v==1) low+=finale*6
            actor(CastMember.NILO,x,pace=1-wait,lean=lean,bend=bend,front=2+6*kick,up=5*kick,
                reach=reach,high=high,left=left,low=low)
            val angle=mix(1.1+sin(sec*5)*.2,.08*sin(sec*7),raise)+T*flip
            val pass=if(v==1) phase(.47,.63) else .0
            val balance=if(v==3) finale else .0
            val px=x+lean+mix(6.0,-6.0,pass)-6*balance+kick*3
            val py=G-mix(high,low,pass)-21*wave(flip)-18*wave(pass)-6*balance+9*kick-8*arc(.47,.545)*kick
            val endX=px+10*sin(angle); val endY=py-10*cos(angle)
            rod(px,py,endX,endY,'w'); rod(mix(px,endX,.55),mix(py,endY,.55),endX,endY,'r')
            sprite(endX,endY+2,".ii./iyyi/irri/.ii.")
            dot(px,py,'y')
        } else {
            // Two contact balls grow into a tiny eclipse. A cutout is a dark disc, not a fade.
            high+=demo*5; low+=demo*5
            val eclipse=hold(.31,.435,.465,.655)
            actor(CastMember.NILO,x,pace=1-wait,lean=lean,bend=bend,reach=reach,high=high,left=left,low=low)
            val a=T*linear(.465,.655)
            val radius=(2+4*demo).roundToInt()
            for(i in 0..1) {
                val sign=2*i-1
                var dx=(7-7*eclipse)*sign; var dy=high+2+17*eclipse
                when(v) {
                    0 -> { dx+=sign*11*finale; dy+=sign*6*finale }
                    1 -> { dx+=sign*12*finale*cos(a); dy+=12*finale*(1+sign*sin(a)) }
                    2 -> { dy+=sign*10*finale; dx*=1-2*phase(.465,.655) }
                    3 -> { dx+=sign*finale*18; dy-=finale*13; dy+=abs(sin(a))*10*finale }
                }
                val cx=x+lean+dx; val cy=G-dy
                for(j in -radius..radius) {
                    val w=sqrt((radius*radius-j*j).toDouble()).roundToInt()
                    line(cx-w-1,cy+j,cx+w+1,cy+j,'i')
                    line(cx-w,cy+j,cx+w,cy+j,if(i==0) (if(j<1) 'y' else 'o') else 'n')
                    if(i==1 && j<radius-1) dot(cx+w,cy+j,'w')
                }
                if(i==0 && demo>.2) for(j in 0..7) {
                    val theta=j*T/8+sec*.6
                    line(cx+7*cos(theta),cy+7*sin(theta),cx+(7+3*demo)*cos(theta),cy+(7+3*demo)*sin(theta),'y')
                }
            }
        }
    }

    private fun Stage.tend(id:Int) {
        val x=stop(108.0,.355,.735)
        val v=act; val wait=still(.355,.735)
        val dip=arc(.355,.465)+arc(.625,.735)
        val action=hold(.455,.53,.605,.675)
        if(id==16) {
            val sweep=hold(.30,.39,.635,.725)
            val gust=linear(.45,.69)
            val stroke=sin(3*T*linear(.31,.655))
            val toss=if(v==1) arc(.47,.62) else .0
            val fan=if(v==2) action else .0
            val raised=if(v==3) action else .0
            val tip=x+9+sweep*(3+5*stroke)-4*raised
            val foot=G-1-9*toss-16*raised
            actor(CastMember.ROSA,x,pace=1-wait,lean=1+sweep,bend=sweep,
                reach=5.0,high=12+raised*4,left=2.0,low=15+raised*3)
            rod(x+1,G-19,tip,foot-2,'j'); sprite(tip,foot+1,"..ii.../.ijji../.iooyi./ioyoyyi/iiiiiii")
            for(i in 0..2) {
                val dx=when(v) { 0 -> -150.0; 1 -> 150.0; 2 -> if(i==1) 155.0 else -151.0; else -> 0.0 }
                val meet=phase(.10+i*.04,.42+i*.02)
                val px=mix(265.0+i*8,121.0+i*3,meet)+dx*gust
                val py=G-1-abs(sin(12*t+i))*11*(1-meet)-toss*(24+i*6)-fan*7*abs(sin(15*t+i))
                val stuck=if(v==3) phase(.455,.56) else .0
                sprite(mix(px,x+i*3-3.0,stuck),mix(py,G-21,stuck)-arc(.455,.56)*12*stuck,LEAF)
            }
            return
        }
        val down=hold(.34,.43,.645,.72)
        val pour=hold(.36,.415,.475,.52)
        val pot=x+6+4*down; val floor=G-8+8*down
        val growth=if(id==17) hold(.415,.545,.62,.705) else phase(.43,.59)
        val stretch=if(id==17 && v==1) action else .0
        val rise=if(id==17 && v==2) 14*action else .0
        val palm=if(id==15 && v==1) action else .0
        val bow=if(id==15 && v==3) action else .0
        val tilt=if(id==17 && v==0) sin(sec*5)*8*action else .0
        actor(CastMember.ROSA,x,G-rise,pace=1-wait,lean=1+2*dip+2*bow,bend=4*dip+3*bow,
            front=2+rise*.28,up=rise*.25,reach=5+2*down,high=10-4*dip+6*down+3*stretch,
            left=-5+9*pour-2*dip,low=10+7*pour+4*palm)
        sprite(pot,floor,POT)
        val h=3+growth*(if(id==17) 25+9*stretch else 9.0)
        val cx=pot+tilt; val cy=floor-4-h
        val bloom=if(id==15 && v==2) phase(.54,.66) else .0
        rod(pot,floor-4,cx,cy,'m')
        val spread=(h*.4).coerceAtMost(7.0)
        for(d in -1..1 step 2) rod((cx+pot)*.5,floor-4-h*.44,(cx+pot)*.5+spread*d,cy+h*.26,'g')
        if(id==15) {
            if(growth>.1) sprite(mix(cx,x-3,bloom),mix(cy+2,G-20,bloom)-arc(.54,.66)*10*bloom,FLOWER)
            if(v==1 && t>.49) {
                val take=phase(.49,.68)
                flower(mix(cx,x-4,take),mix(cy+3,G-10,take),7*take)
            }
            if(v==0 && t>.50) {
                val buds=phase(.50,.65)
                for(d in -1..1 step 2) {
                    line(pot,cy+6,pot+5*d*buds,cy+3,'m'); sprite(pot+5*d*buds,cy+4,FLOWER)
                }
            }
        } else {
            for(i in 0..7) {
                val a=T*i/8+if(v==3) 2*T*linear(.46,.67) else .0
                val r=growth*(if(v==3 && i%2==1) 9 else 6)
                val tx=cx+r*cos(a); val ty=cy+r*sin(a)
                rod(cx,cy,tx,ty,'o')
                if(growth>.5) sprite(tx,ty+1,if(i%2==0) ".y./yyy/.o." else ".o./oyo/.o.")
            }
            if(growth>.3) sprite(cx,cy+2,".iii./ijhji/ijkji/ijjji/.iii.")
        }
        // The can is carried behind the apron until the pot is on the ground.
        val can=x-4+10*pour; val spout=G-10-7*pour-rise
        sprite(can,spout+3,".iii.../ititi.i/iltttii/ibbbbi./.iiii..")
        line(can+2,spout+1,can+5,spout-2,'l')
        if(pour>.8) for(i in 0..2) {
            val drop=(sec*3+i*.33)%1.0
            dot(can+5+i-1,spout-1+drop*10,'l')
        }
    }

    private fun Stage.photo(id:Int) {
        val v=act
        val x=stop(104.0,.35,.725)
        val wait=still(.35,.725)
        val raise=hold(.30,.39,.615,.69)
        val pose=hold(.455,.54,.615,.69)
        val trigger=if(id==20) .415 else .575
        var crouch=.0; var lean=1.0
        if(id==18) {
            val mx=stop(137.0,.38,.67,true,true)
            val hop=if(v==0) arc(.52,.63) else .0
            val bow=if(v==1) pose else .0
            val split=if(v==2) pose else .0
            val kiss=if(v==3) pose else .0
            val curtsy=arc(.615,.67)
            actor(CastMember.TECO,mx,G-12*hop,if(t<.67) -1 else 1,1-still(.38,.67),
                lean=4*bow+2*curtsy,bend=3*bow+3*curtsy,
                rear=-2-5*hop-6*split,lift=4*hop+7*split,front=2+5*hop,up=4*hop,
                reach=4+3*split+3*kiss,high=11+9*hop+4*split+5*kiss,
                left=-4-2*split+8*kiss,low=10+10*hop+6*split+6*kiss,lead=false)
            if(v==3 && t in .55.. .665) {
                val u=phase(.55,.665)
                sprite(mx-7-19*u,G-15-6*arc(.55,.665),if(u<.85) "rr.rr/rrrrr/.rar./..r.." else ".r.")
            }
            crouch=3*bow; lean+=1.5*pose
        }
        if(id==19) {
            crouch=if(v==0) 4*pose else .0
            lean+=if(v==1) 2*pose else .0
        }
        val camX=x+lean+5; val camY=G-11-6*raise+crouch
        actor(CastMember.LUZ,x,pace=1-wait,lean=lean,bend=crouch,reach=5.0,high=G-camY,
            left=3.0,low=G-camY-1)
        line(x-1,G-15+crouch,camX,camY+2,'k')
        sprite(camX,camY+2,".iii.../issssi./inbiiwi/insiiwi/.iiii..")
        if(t in trigger..trigger+.021) {
            val r=1+2*arc(trigger,trigger+.021)
            line(camX+4-r,camY,camX+4+r,camY,'w'); line(camX+4,camY-r,camX+4,camY+r,'w')
        }
        if(id==19) {
            val inAir=1-phase(.065,.43); val away=phase(.64,.95)
            val land=phase(.455,.55)
            val px=when(v) { 0->camX+17;1->camX+2;2->x+1;else->x-9 }
            val py=when(v) { 0->G-1;1->camY-3;2->G-22;else->G-27 }
            val bx=mix(137.0,px,land)+inAir*128+away*170+7*sin(sec*5)*(inAir+away)
            val by=mix(G-18,py,land)-10*arc(.45,.55)-15*away+6*sin(sec*3)*max(inAir,away)
            fly(bx,by,-1)
        } else if(id==20) {
            val eject=phase(.42,.51)
            val frameX=camX+3+eject*5; val frameY=camY+2
            if(eject>0) {
                val h=(9*eject).roundToInt()
                rect(frameX-5,frameY-h,11,h,'w')
                if(h>=4) rect(frameX-4,frameY-h+1,9,h-3,'b')
            }
            if(t>.48) {
                val hatch=phase(.505,.59)
                val ax=mix(frameX,133.0,hatch); val ay=mix(frameY-2,123.0,hatch)
                var bx=ax; var by=ay; var walk=.0
                when(v) {
                    0 -> { bx=mix(ax,x+1,phase(.59,.72)); by=mix(ay,G-22,phase(.59,.72))-14*arc(.59,.72) }
                    1 -> { bx+=140*phase(.59,.955); by-=23*arc(.59,.955) }
                    2 -> { bx+=34*phase(.59,.755); by+=38*phase(.59,.755)-9*arc(.59,.755) }
                    3 -> { walk=phase(.59,.715); bx=mix(ax,x-15,walk); by=mix(ay,G-1,walk)-9*arc(.59,.715) }
                }
                val tiny="....iii../...iwwii./...iwiiyo/i..iwwi../iwwwwwi../.iccci.../..iii...."
                if(v!=2 || t<.755) {
                    if(walk>.99) { shadow(bx,G+1,7); dot(bx+sin(sec*15)*2,G,'o') }
                    sprite(bx,by,tiny,clip=if(v==2) 154 else 233)
                    if(t in .51.. .72 && walk<.9) line(bx,by-2,bx-3,by-3+sin(sec*18)*3,'w')
                }
                if(v==2 && t>.715) splash(166,155,linear(.715,.85))
            }
        }
    }

    private fun Stage.mime(id:Int) {
        val v=act
        when(id) {
            21 -> {
                val x=stop(108.0,.36,.7,back=v==1)
                val wait=still(.36,.70)
                val pull=hold(.28,.38,.56,.69)
                val effort=abs(sin(linear(.32,.59)*2*PI))*pull
                val release=phase(.50,.685)
                val trip=if(v==1) arc(.49,.645) else .0
                val roll=if(v==2) release else .0
                val skip=if(v==3) arc(.535,.665) else .0
                val tug=if(v==0) arc(.485,.675) else .0
                val px=x-4*effort-7*trip+13*tug
                val y=G-9*skip
                val d=if(v==1 && t>.7) -1 else 1
                val lean=1-4*effort-3*trip+2*tug
                val unwind=if(v==1) abs(1-2*phase(.655,.745)) else 1.0
                actor(CastMember.TECO,px,y,d,1-wait,lean=lean,bend=effort*2+trip*4,
                    front=2+3*pull,up=skip*3,rear=-2-3*pull,lift=3*skip,
                    reach=6*unwind,high=13+6*roll,left=3.0,low=12+5*roll,carry=true)
                val hand=px+d*(lean+6*unwind); val h=y-13-6*roll
                // A red skipping rope comes out of the fist and pulls back.
                val length=29*hold(.23,.38,.625,.695)
                var a=hand; var b=h
                for(i in 1..28) {
                    val u=i/28.0
                    val angle=T*u*(1+roll*2)
                    val dx=mix(u*length,6*sin(angle),roll*wait)
                    val rx=hand+dx-26*trip*u-18*skip*u
                    val ry=min(G,h+u*length*.37+3*sin(u*7+sec*7)*u*(1-roll)*pull+6*roll*cos(angle)*wait+19*skip*wave(u)-13*tug*u)
                    line(a,b,rx,ry,'r'); a=rx; b=ry
                }
                sprite(a,b,".i./iyi/.i.")
            }
            22 -> {
                val x=stop(107.0,.345,.675,back=v==1)
                val hit=arc(.33,.425)
                val brace=hold(.26,.35,.59,.68)
                val push=hold(.46,.54,.60,.68)
                val jump=if(v==0) arc(.51,.68) else .0
                val recoil=if(v==1) arc(.52,.68) else .0
                val under=if(v==2) push else .0
                val open=if(v==3) push else .0
                val pass=if(v==1) .0 else phase(.515,.68)
                val px=x+pass*17-4*hit-10*recoil
                val y=G-16*jump
                val palm=7+hit-5*pass
                val d=if(v==1 && t>.68) -1 else 1
                actor(CastMember.TECO,px,y,d,1-still(.345,.675),lean=brace+under*3-3*recoil,
                    bend=2*hit+under*6,front=2+3*brace,up=4*jump,rear=-2-4*brace,lift=4*jump,
                    reach=palm,high=12+6*brace-8*under-5*open,left=-4+10*brace-12*open,low=10+3*brace-6*under+3*open)
                if(brace>.65 && pass<.28) rect(px+palm+1,y-20+8*under+5*open,2,4,'w')
            }
            else -> {
                val x=track()
                val stairs=((x-51)/9).coerceIn(.0,7.0)
                val down=((x-141)/9).coerceIn(.0,7.0)
                val u=linear(.45,.75)
                val leap=if(v==1) arc(.47,.705) else .0
                val slide=if(v==2) phase(.47,.735) else .0
                val lift=if(v==3) arc(.46,.73) else .0
                val climb=when(v) {
                    0 -> stairs-down
                    1 -> stairs*(1-phase(.47,.705))
                    2 -> stairs*(1-slide)
                    else -> stairs*(1-phase(.64,.74))
                }
                val floor=G-climb*4-16*lift
                for(i in 1..7) {
                    val px=51+9*i; val life=(1-abs(px-x)/26).coerceIn(.0,1.0)
                    if(life>0) rect(px-4*life,G-i*4+1,(9*life).roundToInt(),2,'l')
                    if(v==0 && t>.45) {
                        val xx=141+9*(7-i); val fall=(1-abs(xx-x)/24).coerceIn(.0,1.0)
                        if(fall>0) rect(xx-4*fall,G-i*4+1,(9*fall).roundToInt(),2,'w')
                    }
                }
                if(v==2 && u>0 && u<1) {
                    val r=hold(.45,.49,.70,.75)
                    line(x-8*r,floor-3*r,x+9*r,floor+5*r,'l'); line(x-8*r,floor-4*r,x+9*r,floor+4*r,'w')
                }
                if(v==3 && u>0 && u<1) {
                    val w=10*wave(u); rod(x-w,floor+1,x+w,floor+1,'y')
                }
                val pose=if(v==0) .0 else wave(u)
                actor(CastMember.TECO,x,floor-18*leap,pace=1-pose,lean=1-3*pose,
                    bend=4*pose*slide,front=2+5*pose,up=6*leap,rear=-2-4*leap+6*slide,
                    lift=4*leap,reach=6.0,high=15+4*pose,left=-6.0,low=14+6*pose,stairs=true,onSteps=v==0 || t<=.45)
            }
        }
    }
}