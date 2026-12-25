package com.tchellosimis.entretempo

// Colors used by ../16/visits.js; the rest of the landscape is a uniform background.
private fun rgb(value: Int) = value or -0x1000000
private val palette = Palette(0,0,0,0,0,0,0,rgb(0x254258),0,rgb(0x487888),rgb(0xb46e64),0,0,
    rgb(0xffb685),rgb(0xfff2cf),rgb(0xffd574),rgb(0xeb6748),rgb(0x112538))
private val base = Scene(0.0,16.5,"2026-12-23",1,0.0,false,6.0,18.0,0.0,Tone(0,0,0,0,0))
private val pixels = IntArray(240*234)
private fun render(a: Cast, v: Scene, night: Boolean = false): Int {
    pixels.fill(rgb(0x294052))
    a.draw(pixels,v,palette,night)
    return pixels.contentHashCode()
}

private class Story(val name: String, val seconds: Int, val expected: IntArray,
                    val x: Double? = null, val y: Double = 0.0, val action: Double = -1.0,
                    val bx: Double = 0.0, val by: Double = 0.0)

// Reviewed 0.22 Kotlin poses on the original JS timing and input fixtures.
// Composite the runs over an opaque RGB background. Fold all row-major
// ARGB pixels, then all frames in each block, with h = 31*h + value, starting at 1.
// One second per block at 30 Hz; ten seconds at 5 Hz for autonomous three-minute runs.
private val stories = listOf(
    Story("capy", 25, intArrayOf(
            -1901269718,-191665234,615402995,-701462800,-1926151267,9050642,
            -612130445,-237076348,-1150637678,-1049916794,-840198342,-733286579,
            159464975,-288347332,942651410,-1801614577,-1178903652,225997217,
            -1533671481,-511709347,748786998,404304346,-199524742,-1372968682,
            -1087428458), 12.0, 144.0, 8.0, 103.0, 143.0),
    Story("owl", 13, intArrayOf(
            380587005,-865583313,-1557403949,1823337266,-1715517703,-1100931417,
            492570098,167109381,-355639664,965663717,-1343478869,975788528,
            1263521552), 18.0, 123.0, 5.1, 61.0, 137.0),
    Story("boat", 14, intArrayOf(
            1809435172,1853150219,-744942493,1523693230,-1537171526,856824391,
            744970916,-1127455107,1095628512,-276162301,-296160585,-1347753892,
            -900019730,-1436305383), 182.0, 161.0, 5.5, 126.0, 172.0),
    Story("frog", 7, intArrayOf(
            -1000024810,-1688209697,1245741620,-664267365,-502484957,-1249595784,
            1403368669), 52.0, 199.0, 1.0, 52.0, 199.0),
    Story("carp", 11, intArrayOf(
            -828795065,-1386480742,-1726483394,2082946930,425460420,308687294,
            -998130123,-24529717,1678958744,288146344,165541066), 157.0, 183.0, 0.2, 157.0, 183.0),
    Story("owl", 13, intArrayOf(
            513308194,-1373166132,1675208499,-640341612,-722816498,-1125238809,
            859480178,1627553925,1873461648,1132074085,-2084582229,-633096276,
            -2024860239), 222.0, 123.0, 5.1, 179.0, 137.0),
    Story("capy", 23, intArrayOf(
            1084243996,539107971,-605956084,1590782332,952576175,772451543,
            1576594491,-845972470,10750932,-2067693633,-11449046,102882030,
            1459335101,467463929,289168326,-1087313973,-1894147430,-356682634,
            -463371148,1777318143,126623398,-1231392674,-644473279), 222.0, 144.0),
    Story("boat", 15, intArrayOf(
            208131665,-1290019640,-1765651382,813485721,1496611207,-2040743806,
            -2119398375,-1133590572,1073802665,-2024849841,-1892865111,-650994734,
            154720215,900470969,1890055950), 72.0, 163.75),
    Story("frog", 7, intArrayOf(
            957362535,1037538691,-1515296394,1413212397,-2053529218,-958161374,
            869958877), 215.75, 199.25),
    Story("carp", 11, intArrayOf(
            1389574217,-1684328643,-1643279018,1120069049,1579169808,1447033801,
            -635425404,-618912481,189404688,-856727876,906240172), 80.75, 179.5),
    Story("quack", 2, intArrayOf(
            -1807777896,1333907095)),
    Story("flap", 3, intArrayOf(
            1772429171,1184654176,1429361963)),
    Story("dip", 4, intArrayOf(
            912843902,-1043050387,49573962,189227903)),
    Story("ship", 11, intArrayOf(
            720991901,-157112849,-1959302155,1855252284,870401225,1682374347,
            1103703064,-1969845527,-1699675348,-216616088,-1018275080)),
    Story("day", 180, intArrayOf(
            584677803,-1540638513,-801309297,1235145760,-2057004937,-1864110343,
            -1453091718,1984910577,2040505207,-817313374,-2131344240,-914420687,
            -438934889,1364103654,-927956725,-700179698,1110576778,-1215151186)),
    Story("night", 180, intArrayOf(
            1431819027,1958889269,-1384116177,-155673712,-2140015565,-1122299816,
            -931062785,1920734424,107338144,-787924375,-1698729932,320938145,
            -847997233,-555747854,850445211,-1269716733,76488079,-1783847210)),
    Story("rain", 180, intArrayOf(
            1838609461,1460708455,-201258182,1885990611,-749222416,-631766441,
            -1569715713,-1322012241,-914748647,741515888,774478217,-1903881068,
            1093053458,-1554188943,380045442,782481795,-141225700,1517284128)),
    Story("autumn", 180, intArrayOf(
            584677803,-1599796285,1624025358,-1138091177,-1473896485,-657142305,
            554878590,1711038737,-1865812698,271807087,2084022719,-556943088,
            -1761161998,228929680,-2113787272,1016701658,-1145463125,1553111086))
)

private fun compare(story: Story): Int = with(story) {
    val auto = seconds==180
    val a = Cast(if (auto) -1 else 15)
    val night = name=="night" || name=="ship" || name=="owl"
    val view = base.copy(hour=if (name=="ship") 21.5 else 16.5, rain=if (name=="rain") .35 else 0.0,
        season=if (name=="autumn") 3 else 1)
    val fps = if (auto) 5 else 30
    val block = if (auto) 50 else 30
    check(expected.size*block == seconds*fps)
    var hash = 1
    for (i in 0 until seconds*fps) {
        hash = hash*31 + render(a,view.copy(time=i.toDouble()/fps),night)
        if (i==0) {
            if (x!=null) check(a.explore(x,y) && a.scene()==name)
            val taps = when (name) { "quack" -> 1; "flap" -> 2; "dip", "ship" -> 3; else -> 0 }
            repeat(taps) { check(a.tap(91.0,184.0)) }
        }
        if (i==(action*fps+.5).toInt()) check(a.explore(bx,by))
        if ((i+1)%block==0) {
            check(hash==expected[i/block]) { "$name x=$x frame $i: $hash != ${expected[i/block]}" }
            hash = 1
        }
    }
    if (!auto) check(a.scene()==null)
    seconds*fps
}

private fun gates() {
    val a = Cast(15)
    check(!a.tap(91.0,184.0) && !a.explore(12.0,144.0))
    render(a,base)
    check(!a.tap(108.01,184.0) && !a.tap(91.0,197.01))
    check(!a.explore(38.0,153.0) && !a.explore(202.0,101.0) && !a.explore(200.0,222.0))
    check(a.explore(12.0,144.0))
    val live = render(a,base.copy(time=1.4))
    check(live==render(a,base.copy(time=10.0,still=true)))
    check(!a.explore(12.0,144.0) && a.scene()=="capy")
    check(render(a,base.copy(time=10.1))!=live)
    val b = Cast(15)
    render(b,base.copy(still=true))
    check(b.tap(108.0,184.0) && b.tap(91.0,197.0))
    val c = Cast(15)
    check(render(b,base.copy(time=.6))==render(c,base.copy(time=.6)))
    val ship = Cast(15)
    render(ship,base.copy(hour=21.0),true)
    repeat(3) { check(ship.tap(91.0,184.0)) }
    check(!ship.explore(12.0,144.0))
    render(ship,base.copy(hour=21.1,time=4.0),true)
    check(ship.tap(91.0,166.0) && !ship.explore(52.0,199.0))
    val reset = Cast(15)
    render(reset,base)
    repeat(2) { check(reset.tap(91.0,184.0)) }
    render(reset,base.copy(hour=21.0),true)
    check(reset.tap(91.0,184.0) && reset.explore(12.0,123.0) && reset.scene()=="owl")
    val rain = Cast(15)
    render(rain,base.copy(time=5.0,rain=.5))
    check(!rain.explore(12.0,144.0))
}

private fun cadence(fps: Int): List<Int> {
    val a = Cast(15)
    val samples = ArrayList<Int>()
    render(a,base)
    check(a.explore(157.0,183.0))
    for (i in 1..fps*11) {
        val frame = render(a,base.copy(time=i.toDouble()/fps))
        if (i==fps/5) check(a.explore(157.0,183.0))
        if (i%fps==0) samples.add(frame)
    }
    return samples
}

fun main() {
    val count = stories.sumOf { compare(it) }
    gates()
    val reference = cadence(30)
    check(reference==cadence(15) && reference==cadence(60))
    println("Cast OK: ${stories.size} classic scenarios, $count frames; gates and 15/30/60 Hz")
}
