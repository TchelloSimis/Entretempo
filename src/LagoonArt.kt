package com.tchellosimis.entretempo

/** Bottom anchors. Limbs, bills and tails have separate pivots, not baked-in wakes. */
internal object LagoonArt {
    // Refracted parts keep their contours but lose warm light below the meniscus.
    private fun wet(rows: String) = buildString {
        for (c in rows) append(when (c) {
            'i', 'k', 'a' -> 'n'
            'j', 'm', 's' -> 'b'
            'w', 'f', 'y' -> 'l'
            'r', 'o', 'h', 'g' -> 't'
            else -> c
        })
    }

    const val carapace = "......iiiiii/....iiggyggmii/...igggmmggggmi/..igmmgggmmgggmi/.imgmgymggmmgmmmi/immgmmgggmmmmmmmi/ihmhhmmmmhhmmhhhi/.iiyyyyhhhhhhhii/...iiiiiiiiiii"
    const val turtle = "...iiiiii/..igyygggi/..igggiwgi/.imggyiigi/immggyggggi/igggyyiiii/iyyyhi/.iiii"
    const val paddle = "..iii/.igmi/imggi/immi/iii"
    val wetShell = wet(carapace)
    val wetHead = wet(turtle)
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
    val otterDeep = wet(otter)
    val faceDeep = wet(muzzle)
    val pawDeep = wet(paw)
    const val grebe = "..iii........ii/.iscsiiiiiiiihhi/icssccsssssjhhhhii/isnscccccskjhhhwwi/.insnnssskkjhhwwwi/.issnnnnnkjhhwwwci/..iissssschwwwcci/....iiccccccccii/......iiiiiiii"
    const val crest = "..ii.iiii/...iissssi/..issnnsnni/..innnyriniii/..ijjjnnniyyyoi/..ijhojjhiiii/..ijhhhywi/..ikjhhwi/..ikjhwwi/.ikjhhwwi/ikjjhwcci/ijjhhwci"
    const val dive = "..iii/iiissii/iccssssi/.issnnssi/..isnnsssi/..issccsssi/...innnnssii/...isssnnnjji/....iccckjhhhi/.....iichjjhhhi/.......iicchhhi/.........iiiii"
    const val chick = "...iiiii/..iwisiwi/..isiwiwiii/..iwwwwiyo/.iiiswii/iwsiscwi/iswissci/.isssii/..iii"
    val grebeDeep = wet(grebe)
    val crestDeep = wet(crest)
    const val stoop = "..iiiiii/.ijhhjjjii/ijhhwwhjjii/ihhwwwhjnnni/iwwwccihyrni/.icci.innnni/..ii..iiyyi/.......iysi/.......iyoi/........ioi/.........i"
    val stoopDeep = wet(stoop)
    val diveDeep = wet(dive)
    val mirrorBody = grebeDeep.split('/').asReversed().joinToString("/")
    val mirrorHead = crestDeep.split('/').asReversed().joinToString("/")
    const val strider = ".........iiii/..iiiiiiiywwyi/.iffffhjiiyri/ihooojkjjjii/.ikkkkkkki/...iiiiii"
    const val crab = "..iii...iii/.iwwyi.iywwi/.iyiwi.iwiyi/.iiiii.iiiii/..iorrrrroi/.irrohffhorri/irroyoooooyri/iarrooiioorai/.iaarhhhhaai/..iiaaaaiii/....iiii"
    const val claw = "..ii/...ioi/ii.iyoi/iroiyoi/iroooi/.irai/..ii"
    const val fist = "...ii/.iiyoi/iroori/iraai/.iii"
    const val husk = "...ii...ii/..ihhiiihhi/.ihffhhhffhi/ihhhjjjhhhhhi/ijjhi..ijjhji/.iji....ihii/..i......ii"
    const val larva = "...iiiii/..itllgti/.itgbbggii/itnbblwwwwi/intbbliiwwi/innbbliiwi/.inntttti/..innnni/...iiii"
    const val fry = ".iii/itgti/ibiyi/.iii"
    const val spawn = ".ll./lwbl/lbnl/.ll"
    const val clam = "..iiiiiiiiiiiiiii/.ivwvwffffffffffvi/ipvvpvvvvvpppppppi/.ippppppvpppvpvpi/..inppppppppppni/...iinnnnnnnnii/.....iiiiiiii"
    const val lid = "......iiiiiii/....iivvwvvvvii/...ivvwpvvpvvpvi/..ivwpvvppvpvvpvi/.ivpvvppvvppvpvpi/ivvvppppvpppvpppi/ippnnpppppppppnii/.iiiiiiiiiiiiii"
    const val open = ".....iiiii/....ivwvvpi/...iwvpvppvi/..ivpvvppvpi/.ivpvppvpvvi/.ipvppvpvvi/.ippnpvvvi/ivpnpvwvi/ippnvwvi/ipnvwvi/ipnvvi/invvi/ivvi/ivi/ii"
    const val sand = "......ii...iii/..iiiisciiicssi....iii/.icsscccsssssssiiiisssi/issbbsssbbbbsbbssssbbbbi/.innnnnbnnnnnnnnnnnnii"
    const val pebble = ".iii/iwvvi/ivppi/.iii"
    const val fruit = "....imgg/..iiimii/.irroori/iroyorrri/irroorrai/.iraaaai/..iiiii"
    const val morsel = ".ii/iyo/iir"
    const val tilt = "........iiiiii/......iivwwvpvi/....iivvpvvpvpi/...ivwpvvppvpvi/..ivpvvppvpvpi/.ivvppppvpvpi/ivvppnppvvvi/ippnppvvvii/ipnnvvvii/ivvviii/iiii"
    const val quarter = ".....ii/....ihki/...ijhjki/..ijjhkkki/.ihjjjjhhji/ijhkkhkjyyji/ijjkkjhhkkjhi/.ikjjkhjhhhhi/..ikjjhjiyyi/...iijhji/...iiii"
    const val front = "...iii/...ihi/..ijhji/.ihjjjhi/ijyjkjyji/ikkjhjkki/ijhhhhhji/.ihyyyhi/..iiiii"
    const val chest = "..ii..ii/.issnnsni/.inynnyni/.ijnyynji/..ihoohi/..ijhhji/..ijwwji/.ijhwwhji/isjhwwhjci/iswwwwwwci/.icccccci/..issssi/...iiii"
    val wetChest = wet(chest)
    val deepCalf = wet(hatchling)
    val wetFoot = wet(paddle)
    val wetChick = wet(chick)
    val wetKit = wet(kit)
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
    const val moon = "....iiiii/...iywwi/..iywwi/.iywwi/.ifwwi/iyfwwi/iyfwwi/iyfwwwi/.iyfwwwii...i/.iyffwwwiiiyi/..iyfffffyyi/...iiyyyyii/.....iiii"
}
