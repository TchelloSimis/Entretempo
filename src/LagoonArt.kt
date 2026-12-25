package com.tchellosimis.entretempo

/** Bottom anchors. Limbs, bills and tails have separate pivots, not baked-in wakes. */
internal object LagoonArt {
    // Refracted parts keep their contours but lose warm light below the meniscus.
    private fun wet(rows: String) = buildString {
        for (c in rows) append(when (c) {
            'k', 'a' -> 'n'
            'j', 'm', 's' -> 'b'
            'f', 'y' -> 'l'
            'r', 'o', 'h', 'g' -> 't'
            else -> c
        })
    }

    const val carapace = "......iiiiii/....iiggyggmii/...igggmmggggmi/..igmmgggmmgggmi/.imgmgymggmmgmmmi/immgmmgggmmmmmmmi/ihmhhmmmmhhmmhhhi/.iiyyyyhhhhhhhii/...iiiiiiiiiii"
    const val turtle = "...iiiiii/..igyygggi/..igggiwgi/.imggyiigi/immggyggggi/igggyyiiii/iyyyhi/.iiii"
    const val paddle = "..iii/.igmi/imggi/immi/iii"
    const val hatchling = "..iiii..iii/.igmggiiiggi/imgmgmiggiyi/ihmmmhiyggi/.iyyyyiii/..iimi"
    const val fin = "i.../.ii./.ioi/..iyi/.ioi/.ii./i..."
    const val silver = "....ii/...ihbi/..itttiii/.itlyyyywi/inywwwwiyi/itlccclli/.iibbbii/...ioi"
    const val shoal = "i...iiii/ioiitttyyi/.inwwwiywi/ioiblllii/i..iiii"
    const val pleco = ".......ii/......ihki/.....ijhki/....ijhjjki/....ikkkkkiiii/..iihjjhjjjhhjii/iijjjkkjjkjjyijji/ikhjkkhjkkhjkkjhji/ikjjjkhjjkijjhhhhhi/.iikkkkkjjhihhjjjji/...iiiiijhjiiiiiyyi/......ikjji.....ii/......iiii"
    const val plecoFin = "ii/ihiii/ijjhkii/.ikjjjki/.ijhkkki/ijjkiii/ikii/ii"
    const val otter = ".......iiii/...iiijjjjji/.iijjjjhhhjji/ijjhhjjjjjkhhi/ijjjjjjkkkhhhi/ikkkkkkkjhhhi/.iikkkkkkkii/...iiiiiii"
    const val muzzle = "..iii.iiiii/.ihjijjhhhji/.ikjjhhffhhji/ijjjjhhiiwhji/ikjjhhhiiiffii/ikjhhfffffwkii/.ikhffwffikki/..ihhfffffii/...iihhhii"
    const val paw = ".ii/ihji/ijjji/.ikki/..ii"
    const val kit = ".....iiiii/....ijhhjhi/...iijhhiiji/.iijjjhfffi/ijhjkkhhii/ikkkkkii/.iiiii"
    const val grebe = "..iii........ii/.iscsiiiiiiiihhi/icssccsssssjhhhhii/isnscccccskjhhhwwi/.insnnssskkjhhwwwi/.issnnnnnkjhhwwwci/..iissssschwwwcci/....iiccccccccii/......iiiiiiii"
    const val crest = "..ii.iiii/...iissssi/..issnnsnni/..innnyriniii/..ijjjnnniyyyoi/..ijhojjhiiii/..ijhhhywi/..ikjhhwi/..ikjhwwi/.ikjhhwwi/ikjjhwcci/ijjhhwci"
    const val chick = "...iiiii/..iwisiwi/..isiwiwiii/..iwwwwiyo/.iiiswii/iwsiscwi/iswissci/.isssii/..iii"
    const val strider = ".........iiii/..iiiiiiiywwyi/.iffffhjiiyri/ihooojkjjjii/.ikkkkkkki/...iiiiii"
    const val crab = "..iii...iii/.iwwyi.iywwi/.iyiwi.iwiyi/.iiiii.iiiii/..iorrrrroi/.irrohffhorri/irroyoooooyri/iarrooiioorai/.iaarhhhhaai/..iiaaaaiii/....iiii"
    const val claw = "..ii/...ioi/ii.iyoi/iroiyoi/iroooi/.irai/..ii"
    const val fist = "...ii/.iiyoi/iroori/iraai/.iii"
    const val husk = "...ii...ii/..ihhiiihhi/.ihffhhhffhi/ihhhjjjhhhhhi/ijjhi..ijjhji/.iji....ihii/..i......ii"
    const val larva = "...iiiii/..itllgti/.itgbbggii/itnbblwwwwi/intbbliiwwi/innbbliiwi/.inntttti/..innnni/...iiii"
    const val fry = ".iii/itgti/ibiyi/.iii"
    const val spawn = ".ll./lwbl/lbnl/.ll"
    const val clam = "..iiiiiiiiiiiiiii/.ivwvwffffffffffvi/ipvvpvvvvvpppppppi/.ippppppvpppvpvpi/..inppppppppppni/...iinnnnnnnnii/.....iiiiiiii"
    const val pebble = ".iii/iwvvi/ivppi/.iii"
    const val fruit = "....imgg/..iiimii/.irroori/iroyorrri/irroorrai/.iraaaai/..iiiii"
    const val beetle = "..i..i/.iiiii/iriroii/ioriiwi/iaarii/.iiii"
    const val wings = "ii.....ii/iyoi.ioyi/iyyoioyyi/.iooiooi/.iraiari/..iiiii"
    const val pad = "....iiiiiiiiii/...iggggggggmgii/.iggyggggmmmmii/igggggmmmmii..ii/immmmtgggggggmmi/.iimmmmmmmmmmii/...iiiiiiiiii"
    const val leaf = "........ii/......iiyoi/...iiiyyoii/.iioyyoori/iooyyorrri/.irorraai/..iiiiii"
    const val sprout = "ii....iii/iggi.iggi/.imgigmi/...imi/....i"
    const val flower = "....ii..ii/..iivwiivwi/.ivwwvvvvvi/ivvpvyyvpvvi/.ivvyooyvvi/..ippvvppi/....iiii"
    const val bud = ".ii/ivwi/ivpi/.ii"
    const val stick = "....ii...........ii/...ihji........ijhi/....ijiiiiiiiijjhii/iiiiiihhhhhhjjjhhi/ijhhhhjjjjjhhhhji/.ijjjjkkkkjjjjji/..iiiiiiiiiiiii"
    const val weed = ".i...ii/.ig..mg/iggi.ig./.igmigm..gi/..mgmgm.gmi/..immmgmmi/..igmmgmi"
    const val rock = ".......iiiii/....iiiscccsi/...isccssssbbi/..issssbbbbbbii/.issbbbbbnnnnnbi/isbbnnnnnnnnnnnni/.iiiiiiiiiiiiiii"
    const val snail = "..iii/.iyori..i/iyhyoi.i/ioyraiigi/.iaaiggi/..immmi"
    const val pearl = "..iii/.iwfwi/iwffwvi/ifwwvvi/iwvvvpi/.ippvi/..iii"
    const val down = "..iiiiiii/.ijhhffhji/ihhwwfhjni/iwfcchyrni/.ii..innni/.....ijoyi/......iyoi/.......iyi/........i"
    const val nod = "..iiiii/.ijhhhji/ijhhfffni/ihhwnyrnii/ihwfinnnyoi/.ihc.iiiyyo/.ici....ii/..ii"
    const val wing = "..iii/...iwii/.iiswwi/isccsswi/issnnscwi/.issnnsswi/..iisssssi/....iii"
    const val bit = ".ii/iyoi/iorri/.iai"
    const val fern = ".iii/.igmi/igmgi/imi/.i"
    const val seed = ".ii/iyji/.ii"
    const val carmine = "...ii.ii/..irvirri/..ivwvyi/.irryfori/..ippvii/...ii"
    const val ribbon = "...iiiii..ii/.iigmgmmiiymi/immjjgygggmi/.immmmhjmmi/..iiiiiiii"
    const val nymph = "..iii/.iwywi/iyyrri/.irrri/..ii"
    const val daughter = "..iii...iii/.ivwviiivwvi/.ippvvwvvppi/..ipvvvvpi/...iiiiii"
    const val sidePetal = "ii/ivii/ivwvi/.ipvvi/..ipi/...i"
    const val beetleBack = ".i..i/i.ii.i/ikkkki/irhrri/.irri/..ii"
    const val fan = "..i.ii/.iyiri/iorri/iaoi/.ii"
    const val wink = "..iii/.iwwfi/ifwvi/.ivi/..i"
    const val finlet = ".ii/iyoi/.iri/..i"
    const val turnFish = "..ii/.itti/.iywi/iywiyi/.ibli/..ii"
    const val point = "...iii/..iyyri/.iyorri/iraari/.iii"

    // Pre-shear individual pieces once; Stage caches their strings. The foot of the
    // sprite stays on its pivot, including through the colour break at the surface.
    class Joint(rows: String, val range: Int = 0) {
        val dry = Array(range * 2 + 1) { index ->
            if (range == 0) rows else {
                val lines = rows.split('/')
                val center = lines.maxOf { it.length } / 2
                val slope = index - range
                val width = lines.maxOf { it.length }
                val shifts = IntArray(width) {
                    kotlin.math.round((it - center) * slope.toDouble() / center).toInt()
                }
                (0 until lines.size + range * 2).joinToString("/") { j ->
                    buildString {
                        for (x in 0 until width) {
                            val row = lines.getOrNull(j - range - shifts[x])
                            append(row?.getOrNull(x) ?: '.')
                        }
                    }
                }
            }
        }
        val deep = dry.map { wet(it) }
    }
    val shell = Joint(carapace, 2)
    val nose = Joint(turtle)
    val leg = Joint(paddle)
    val calf = Joint(hatchling, 1)
    val back = Joint(otter, 3)
    val face = Joint(muzzle, 2)
    val hand = Joint(paw)
    val cub = Joint(kit, 2)
    const val quarter = ".....ii/....ihki/...ijhjki/..ijjhkkki/.ihjjjjhhji/ijhkkhkjyyji/ijjkkjhhkkjhi/.ikjjkhjhhhhi/..ikjjhjiyyi/...iijhji/...iiii"
    const val front = "...iii/...ihi/..ijhji/.ihjjjhi/ijyjkjyji/ikkjhjkki/ijhhhhhji/.ihyyyhi/..iiiii"
    const val chest = "..ii...ii/..isiiisi/.issnnsnsi/.inynyynni/.ijnnonnji/..ihoyohhi/...ijhhji/...ijhwji/..ijhwwhji/..ijhwwhji/.isjhwwhjci/iswwwwwwwci/.isscccscsi/..issssssi/...iiiiii"
    val turn = Joint(chest)
    private const val stern = "..ii......ii/.icsiiiiijhhi/isccsssjhhhhi/isnsskjhhwwi/.isskjhhwwci/.isssjhwwci/..iscwwcci/...icccci/....iiii"
    val foreshortened = Joint(stern, 2)
    val breast = Joint(grebe, 3)
    val head = Joint(crest, 1)
    val bowed = Joint(nod)
    val peck = Joint(down)
    val little = Joint(chick, 1)
    val minnow = Joint(silver, 2)
    val school = Joint(shoal, 1)
    val mouth = Joint(pleco, 2)
    val shield = Joint(leaf, 2)
    val log = Joint(stick, 2)
    val kid = Joint(larva, 2)
}
