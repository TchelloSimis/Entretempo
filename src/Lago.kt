package com.tchellosimis.entretempo

import android.animation.*
import android.app.*
import android.content.*
import android.content.res.*
import android.graphics.*
import android.graphics.drawable.*
import android.os.*
import android.util.AtomicFile
import android.util.TypedValue
import android.view.*
import android.widget.*
import java.io.File
import java.time.*
import java.time.format.DateTimeFormatter
import java.util.concurrent.Executors
import kotlin.math.*
import org.json.JSONObject

const val MATCH = -1
const val WRAP = -2

class Lago : Activity() {
    val lake = Lake()
    val cast = Cast(java.security.SecureRandom().nextInt())
    var elapsed = 0.0
    private val settings by lazy { getSharedPreferences("margem", MODE_PRIVATE) }
    private val keys = listOf("theme", "hue", "unit", "pause", "season")
    private val choices =
        listOf(
            listOf("Sistema", "Claro", "Escuro"),
            listOf("Android", "Sol", "Ipê", "Céu", "Prata"),
            listOf("Celsius", "Fahrenheit"),
            listOf("Sistema", "Pausado"),
            listOf("Automática", "Verão", "Outono", "Inverno", "Primavera"),
        )

    fun pref(index: Int) = settings.getInt(keys[index], 0).coerceIn(choices[index].indices)

    fun still() = pref(3) == 1 || !ValueAnimator.areAnimatorsEnabled()

    private fun palette() =
        Paints(
            this,
            pref(0) == 2 || (pref(0) == 0 && resources.configuration.isNightModeActive),
            pref(1),
        )

    lateinit var colors: Paints
    var ink = rgb(0x102134)
    private val displayFace by lazy { Typeface.createFromAsset(assets, "Tiny5.ttf") }
    private val readingFace by lazy { Typeface.createFromAsset(assets, "Galmuri7.ttf") }

    fun axisFace(selected: Boolean) = if (selected) displayFace else readingFace

    // Both fonts use an eight-cell em. Quantize after Android applies its font scale.
    // At low densities don't let rounding reduce the size of the smallest captions.
    fun gridSize(em: Float): Float {
        val px = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, em, resources.displayMetrics)
        val cells = px / 8f
        return max(1, if (cells < 3f) ceil(cells).toInt() else cells.roundToInt()) * 8f
    }

    fun dp(n: Int) = (n * resources.displayMetrics.density).roundToInt()

    fun sp(n: Int) =
        TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, n.toFloat(), resources.displayMetrics)

    private val wide
        get() = resources.configuration.screenWidthDp >= 840

    private val compact
        get() = resources.configuration.screenWidthDp / resources.configuration.fontScale < 335

    private val pad
        get() = dp(if (resources.configuration.screenWidthDp < 360) 16 else 22)

    private val pool = Executors.newSingleThreadExecutor()
    private val localPool = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())
    private val cache by lazy { AtomicFile(File(filesDir, "forecast")) }
    private lateinit var forecast: Forecast
    val days
        get() = forecast.days

    private var index = 0
    val day
        get() = days[index]

    var hour = 0
    var mode = 0
    var here = true
    var position = 0.0
    var dragging = false
    var active = false
    var sheet: Dialog? = null
    private var panel = ""
    private var journey: ValueAnimator? = null
    private var fetching = false
    private var offline = true
    private var retry = 0L
    private var date = LocalDate.now(SP)
    val uvStart
        get() = min(5, days.minOf { it.guard.firstOrNull()?.first ?: 5 })

    val uvEnd
        get() = max(19, days.maxOf { it.guard.lastOrNull()?.last ?: 19 })

    private fun value(t: Double) = (if (pref(2) == 0) t else t * 1.8 + 32).roundToInt()

    private fun deg(t: Double?) = if (t == null) "—" else "${value(t)}°"

    private fun stamp() =
        forecast.received.atZone(forecast.zone).let {
            it.format(
                DateTimeFormatter.ofPattern(
                    if (it.toLocalDate() == date) "HH:mm" else "dd/MM · HH:mm",
                    BR,
                )
            )
        }

    private fun real() = forecast.today(date)

    private fun load(): Forecast {
        val seed = assets.open("seed.json").bufferedReader().use { it.readText() }
        val at =
            Instant.parse(
                JSONObject(assets.open("capture.json").bufferedReader().use { it.readText() })
                    .getString("fetchedAt")
            )
        return runCatching {
                val text = cache.readFully().toString(Charsets.UTF_8)
                val t = Instant.parse(text.substringBefore('\n'))
                require(t.isAfter(at) && !t.isAfter(Instant.now().plusSeconds(60)))
                Weather.parse(text.substringAfter('\n'), t)
            }
            .getOrElse { Weather.parse(seed, at) }
    }

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        window.setDecorFitsSystemWindows(false)
        window.isNavigationBarContrastEnforced = false
        val memory = getSharedPreferences("lake-visits", MODE_PRIVATE)
        cast.host(
            Director(
                java.security.SecureRandom().nextInt(),
                lakeBooks(),
                memory.getString("history", "").orEmpty(),
            ) { history ->
                memory.edit().putString("history", history).apply()
            }
        )
        forecast = load()
        date = localClock().toLocalDate()
        mode = state?.getInt("mode")?.coerceIn(0, 2) ?: 0
        val saved = days.indexOfFirst { it.dateText == state?.getString("day") }
        here = (saved < 0 || state?.getBoolean("now") != false) && real() >= 0
        index = if (!here && saved >= 0) saved else max(0, real())
        hour =
            if (!here && saved >= 0) state!!.getInt("hour").coerceIn(0, 23) else localClock().hour
        position = hour.toDouble()
        layout(state?.getInt("scroll") ?: 0)
        state
            ?.getString("panel")
            ?.takeIf { it.isNotBlank() }
            ?.let { open(it, state.getInt("panelScroll")) }
        if (state == null && !settings.getBoolean("placeChosen", false)) {
            settings.edit().putBoolean("placeChosen", true).apply()
            open("location")
        }
    }

    override fun onSaveInstanceState(out: Bundle) {
        cancelScrub()
        super.onSaveInstanceState(out)
        out.putString("day", day.dateText)
        out.putInt("hour", hour)
        out.putBoolean("now", here)
        out.putInt("mode", mode)
        out.putInt("scroll", scroll.scrollY)
        out.putString("panel", panel)
        out.putInt("panelScroll", panelScroll?.scrollY ?: 0)
    }

    // A fix belongs to a single foreground refresh. Never mix the SP disk cache and a local result.
    private val locator by lazy { Locator(this) }
    private val names = Executors.newSingleThreadExecutor()
    @Volatile private var request = 0L
    private var needsRefresh = true
    private var pausedAt = 0L
    private var locating = false
    private var placeError: String? = null
    private var placeName = "São Paulo"
    private var localResult = false
    private lateinit var city: TextView
    private lateinit var cityButton: LinearLayout
    private val automatic
        get() = settings.getBoolean("local", false)

    private fun localClock() = ZonedDateTime.now(forecast.zone)

    private fun allowed() =
        checkSelfPermission(android.Manifest.permission.ACCESS_COARSE_LOCATION) ==
            android.content.pm.PackageManager.PERMISSION_GRANTED ||
            checkSelfPermission(android.Manifest.permission.ACCESS_FINE_LOCATION) ==
                android.content.pm.PackageManager.PERMISSION_GRANTED

    private fun showPlace() {
        val label = placeName
        val room =
            if (city.width > 0) city.width.toFloat()
            else
                (min(540, resources.configuration.screenWidthDp) *
                    resources.displayMetrics.density - 2 * pad) * .53f - dp(25)
        val baseSize = gridSize(if (compact) 28f else 33f)
        val display = gridSize(23f)
        fun fits(s: String, sz: Float) = city.paint.measureText(s) * sz / city.textSize <= room
        val chosen = if (fits(label, baseSize)) baseSize else display
        val safe =
            label.all {
                (it.code in 32..126 || it.code in 192..255) &&
                    (city.paint.hasGlyph(it.toString()) || it == ' ')
            }
        val title =
            when {
                !localResult -> "São Paulo"
                safe && fits(label, chosen) -> label
                compact &&
                    safe &&
                    label.length <= 22 &&
                    label.split(' ').all { fits(it, chosen) } -> label
                else -> "Local atual"
            }
        if (city.textSize != chosen) city.setTextSize(TypedValue.COMPLEX_UNIT_PX, chosen)
        if (city.text.toString() != title) city.text = title
        cityButton.contentDescription = "$label. Escolher local da previsão"
    }

    private fun stopRequest() {
        request++
        locator.cancel()
        fetching = false
        locating = false
    }

    private fun choosePlace(useDevice: Boolean) {
        stopRequest()
        settings.edit().putBoolean("local", useDevice).putBoolean("placeChosen", true).apply()
        placeError = null
        if (!useDevice && localResult) {
            offline = true
            replaceWeather(load(), false)
        }
        needsRefresh = true
        if (useDevice && !allowed()) {
            requestPermissions(
                arrayOf(
                    android.Manifest.permission.ACCESS_COARSE_LOCATION,
                    android.Manifest.permission.ACCESS_FINE_LOCATION,
                ),
                101,
            )
        } else if (active) refresh()
    }

    override fun onRequestPermissionsResult(
        code: Int,
        permissions: Array<out String>,
        results: IntArray,
    ) {
        super.onRequestPermissionsResult(code, permissions, results)
        if (code != 101 || !automatic) return
        needsRefresh = true
        if (active && !fetching) refresh()
    }

    private fun valid(id: Long) = active && id == request && !isFinishing && !isDestroyed

    private fun failed(message: String) {
        fetching = false
        locating = false
        offline = true
        placeError = message
        status()
    }

    private fun refresh() {
        if (fetching || !active) return
        needsRefresh = false
        val id = ++request
        retry = SystemClock.elapsedRealtime()
        fetching = true
        locating = automatic
        placeError = null
        status()
        if (!automatic) {
            downloadFor(id, null)
            return
        }
        if (!allowed()) {
            if (localResult) replaceWeather(load(), false)
            failed("Sem permissão · Escolher local")
            return
        }
        locator.locate { fix ->
            if (!valid(id)) return@locate
            val point =
                fix?.let {
                    runCatching {
                            Point(round(it.latitude * 100) / 100, round(it.longitude * 100) / 100)
                        }
                        .getOrNull()
                }
            if (point == null || !allowed()) failed("Local indisponível · Tentar de novo")
            else {
                locating = false
                status()
                downloadFor(id, point)
            }
        }
    }

    @Suppress("DEPRECATION")
    private fun lookupName(id: Long, point: Point) {
        val ctx = applicationContext
        names.execute {
            val label =
                runCatching {
                        if (
                            !android.location.Geocoder.isPresent() ||
                                !allowed() ||
                                !automatic ||
                                id != request
                        )
                            return@execute
                        val address =
                            android.location
                                .Geocoder(ctx, BR)
                                .getFromLocation(point.lat, point.lon, 1)
                                ?.firstOrNull()
                        (address?.locality ?: address?.subAdminArea)
                            ?.removePrefix("Região Geográfica Imediata de ")
                            ?.trim()
                    }
                    .getOrNull()
            if (
                !label.isNullOrBlank() &&
                    label.length <= 75 &&
                    label.all { it.isLetter() || it in " '-.’" }
            )
                handler.post {
                    if (valid(id) && localResult && allowed()) {
                        placeName = label
                        showPlace()
                    }
                }
        }
    }

    private fun downloadFor(id: Long, point: Point?) {
        (if (point == null) pool else localPool).execute {
            val fresh =
                runCatching {
                        if (request != id) return@execute
                        if (point != null) require(allowed() && automatic)
                        val raw = Weather.download(point)
                        val f = Weather.parse(raw, Instant.now(), point)
                        require(f.today(LocalDate.now(f.zone)) == 0)
                        if (point == null)
                            runCatching {
                                val stream = cache.startWrite()
                                try {
                                    stream.write((f.received.toString() + "\n" + raw).toByteArray())
                                    cache.finishWrite(stream)
                                } catch (e: Exception) {
                                    cache.failWrite(stream)
                                    throw e
                                }
                            }
                        f
                    }
                    .getOrNull()
            handler.post {
                if (!valid(id)) return@post
                if (point != null && !allowed()) {
                    failed("Sem permissão · Escolher local")
                    return@post
                }
                fetching = false
                offline = fresh == null
                if (fresh != null) {
                    replaceWeather(fresh, point != null)
                    if (point != null) lookupName(id, point)
                } else if (point != null) failed("Previsão local indisponível · Tentar de novo")
                status()
            }
        }
    }

    private fun replaceWeather(fresh: Forecast, local: Boolean) {
        val prior = day.date
        val changed = local != localResult || fresh.zone != forecast.zone
        localResult = local
        placeName = if (local) "Local atual" else "São Paulo"
        showPlace()
        forecast = fresh
        val now = localClock()
        date = now.toLocalDate()
        val i = days.indexOfFirst { it.date == prior }
        if (here || i < 0 || changed) {
            index = max(0, real())
            here = real() >= 0
            hour = now.hour
        } else index = i
        if (!dragging) seek(hour.toDouble(), true)
        read(true)
        week()
        if (panel in setOf("hours", "source", "dates")) open(panel, panelScroll?.scrollY ?: 0)
    }

    private val tick =
        object : Runnable {
            override fun run() {
                if (!active) return
                val now = localClock()
                val changed = date != now.toLocalDate()
                date = now.toLocalDate()
                if (here && !dragging) {
                    val i = real()
                    if (i < 0) here = false
                    else if (i != index || hour != now.hour) {
                        index = i
                        pick(now.hour.toDouble(), false, true)
                    }
                    read(false)
                }
                if (changed) {
                    week()
                    read(true)
                }
                if (
                    changed ||
                        SystemClock.elapsedRealtime() - retry > if (real() == 0) 900000L else 60000L
                )
                    refresh()
                status()
                Updates.refresh()
                handler.postDelayed(this, 15000)
            }
        }

    override fun onResume() {
        super.onResume()
        active = true
        if (pausedAt != 0L && SystemClock.elapsedRealtime() - pausedAt >= 60_000)
            cast.program?.returnVisit()
        val fresh = palette()
        if (colors.tone != fresh.tone || colors.dark != fresh.dark) repaint()
        Updates.attach(applicationContext, onUpdates)
        if (
            needsRefresh ||
                automatic &&
                    (!allowed() ||
                        placeError != null ||
                        SystemClock.elapsedRealtime() - pausedAt > 60000L)
        )
            refresh()
        tick.run()
        art.update()
        week()
        if (still()) {
            seek(hour.toDouble(), true)
            read(true)
        }
    }

    override fun onPause() {
        active = false
        Updates.detach(onUpdates)
        art.suspendClock()
        pausedAt = SystemClock.elapsedRealtime()
        if (fetching) needsRefresh = true
        stopRequest()
        passage?.cancel()
        handler.removeCallbacks(tick)
        cancelScrub()
        seek(hour.toDouble(), true)
        wheels.anim?.end()
        super.onPause()
    }

    override fun onDestroy() {
        sheet?.dismiss()
        names.shutdownNow()
        pool.shutdownNow()
        localPool.shutdownNow()
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    private fun cancelScrub() {
        art.cancelPendingInputEvents()
        chart.cancelPendingInputEvents()
    }

    private fun seek(to: Double, exact: Boolean) {
        journey?.cancel()
        journey = null
        val from = position
        fun frame(t: Double) {
            position = t
            art.update()
            chart.invalidate()
        }
        if (exact || still() || !active || from == to) {
            frame(to)
            return
        }
        val path = ValueAnimator.ofFloat(0f, 1f)
        journey = path
        path.apply {
            duration = (180 + 19 * abs(from - to)).toLong()
            interpolator = android.view.animation.LinearInterpolator()
            addUpdateListener {
                val f = it.animatedFraction.toDouble()
                frame(from + (to - from) * f * f * (3 - 2 * f))
            }
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    if (journey === animation) journey = null
                }
            })
            start()
        }
    }

    fun pick(to: Double, exact: Boolean, now: Boolean = false) {
        val n = to.roundToInt()
        val changed = hour != n || here != now
        hour = n
        here = now
        seek(to, exact)
        if (changed || !exact) read(false)
    }

    private lateinit var shore: Shore
    private lateinit var weekToggle: LinearLayout
    private lateinit var weekArrow: Symbol
    private var passage: ValueAnimator? = null

    private fun weekOffset(): Int {
        val limit = max(0, background.height - scroll.height)
        return min(limit, max(0, shore.top - (if (wide) 0 else tabs.height)))
    }

    private fun onPassage(y: Int) {
        if (!wide) tabs.translationY = max(0, y - tabs.top).toFloat()
        val t = (y.toFloat() / max(1, weekOffset())).coerceIn(0f, 1f)
        val back = t >= .70f
        weekArrow.rotation = if (still()) (if (back) 180f else 0f) else 180f * t * t * (3 - 2 * t)
        shore.move(t)
        if (weekToggle.isSelected != back) {
            weekToggle.isSelected = back
            weekToggle.contentDescription =
                if (back) "Sete dias. Voltar à previsão por hora" else "Sete dias. Ver a semana"
        }
    }

    private fun glide(to: Int) {
        passage?.cancel()
        val start = scroll.scrollY
        if (still() || to == start) {
            scroll.scrollTo(0, to)
            return
        }
        passage =
            ValueAnimator.ofInt(start, to).apply {
                duration =
                    (320 + 160 * abs(start - to).toLong() / max(1, scroll.height)).coerceAtMost(
                        570L
                    )
                interpolator = android.view.animation.PathInterpolator(.23f, .04f, .16f, 1f)
                addUpdateListener { scroll.scrollTo(0, it.animatedValue as Int) }
                start()
            }
    }

    private fun select(i: Int, h: Int, now: Boolean = false) {
        index = i
        pick(h.toDouble(), false, now)
        week()
        glide(0)
    }

    private fun summary(now: ZonedDateTime): Pair<String, String> {
        val d = day
        val o = d.hours[hour]
        val t = if (here) hour + now.minute / 60.0 else hour.toDouble()
        val sun =
            when {
                t < d.rise -> "Amanhece às ${solarTime(d.rise)}"
                t < d.set -> "Sol se põe às ${solarTime(d.set)}"
                index < 6 -> "Amanhece às ${solarTime(days[index+1].rise)}"
                else -> "Fim do dia"
            }
        val wind = o.wind?.let { "Vento: ${it.fmt()}\u00a0km/\u2060h" } ?: "Vento indisponível"
        val wet = d.wet.filter { it.last >= hour }.map { max(hour, it.first)..it.last }
        if (mode == 1)
            return "${o.mm.mm()} das ${hour}h às ${hour+1}h" to
                when {
                    wet.isNotEmpty() -> "Chuva: ${wet.label(true)}"
                    d.volume != null -> "Sem acúmulo até o fim do dia"
                    else -> "Volume diário incompleto"
                }
        if (mode == 2) {
            val peak = if ((d.peak ?: 0.0) > 0) " · pico ${d.peak.uv()} às ${d.peakHour}h" else ""
            return (o.uv?.let { "UV ${grade(it)}$peak" } ?: "UV indisponível") to
                if (d.guard.isNotEmpty()) "Proteção solar: ${d.protection}" else d.protection
        }
        if (wet.isNotEmpty() && (here || wet.first().first <= hour + 3)) {
            val w = wet.first()
            val list = d.hours.slice(w)
            val chance = list.mapNotNull { it.prob }.maxOrNull()
            val total = list.sumOf { it.mm!! }
            return (if (w.first == hour) "Chuva prevista até ${w.last+1}h"
            else "Chuva das ${w.first}h às ${w.last+1}h") to
                ("${total.mm()} no período" + (chance?.let { " · até ${it.pct()}" } ?: ""))
        }
        if (o.uv != null && o.uv >= 3)
            return "UV ${grade(o.uv)} · use protetor" to
                "Proteção: ${d.guard.filter{hour in it}.label()} · ${wind.lowercase(BR)}"
        if (!here) {
            val h = min(23, hour + 3)
            return (if (h > hour) "${deg(d.hours[h].t)} às ${h}h"
            else "Máxima de ${deg(d.high)} às ${d.maxHour}h") to "$wind · ${sun.lowercase(BR)}"
        }
        return sun to wind
    }

    lateinit var scroll: ScrollView
    private lateinit var art: LakeView
    private lateinit var wheels: Wheels
    private lateinit var chart: Hours
    private lateinit var top: LinearLayout
    private lateinit var tabs: LinearLayout
    private lateinit var below: LinearLayout
    private lateinit var titleRow: LinearLayout
    private lateinit var root: FrameLayout
    private lateinit var background: LinearLayout
    private lateinit var cond: TextView
    private lateinit var feel: TextView
    private lateinit var picked: TextView
    private lateinit var extremes: TextView
    private lateinit var home: TextView
    private lateinit var headline: TextView
    private lateinit var detail: TextView
    private lateinit var warning: TextView
    private lateinit var source: TextView
    private lateinit var refreshBtn: Symbol
    private lateinit var settingsButton: Symbol
    private var updateDot: Drawable? = null
    private var releaseSection: ((ReleaseView?) -> Unit)? = null
    private val onUpdates: (ReleaseView) -> Unit = {
        showSignal(it.available)
        releaseSection?.invoke(it)
    }
    private lateinit var summaryView: LinearLayout
    private lateinit var log: LinearLayout
    private lateinit var chooser: LinearLayout
    private val values = mutableListOf<TextView>()
    private val metrics = listOf("Temperatura", "Chuva", "Índice UV")

    private fun text(
        s: String,
        size: Int = 15,
        color: Int = colors.text,
        weight: Int = 480,
        g: Int = Gravity.START or Gravity.CENTER_VERTICAL,
    ) =
        object : TextView(this@Lago) {
                // The tilde/acute and cedilla exceed the fonts' standard vertical metrics.
                override fun getCompoundPaddingTop() =
                    super.getCompoundPaddingTop() + (textSize / 8f).roundToInt()

                override fun getCompoundPaddingBottom() =
                    super.getCompoundPaddingBottom() + (textSize / 8f).roundToInt()
            }
            .apply {
                text = s
                val title = size >= 20 && weight >= 660
                val display = title || (size >= 15 && weight >= 610)
                typeface = if (display) displayFace else readingFace
                val em =
                    when {
                        title -> size * 1.28f
                        display -> size * 1.19f
                        else -> size * .92f
                    }
                setTextSize(TypedValue.COMPLEX_UNIT_PX, gridSize(em))
                setTextColor(color)
                gravity = g
                includeFontPadding = false
                paint.isAntiAlias = false
                paint.isSubpixelText = false
                paint.hinting = Paint.HINTING_OFF
                if (!display) fontFeatureSettings = "'tnum' 1"
                setLineSpacing(0f, if (display) 1.12f else 1.31f)
                hyphenationFrequency = android.text.Layout.HYPHENATION_FREQUENCY_NONE
            }

    private fun row(vertical: Boolean = false) =
        LinearLayout(this).apply {
            orientation = if (vertical) LinearLayout.VERTICAL else LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            isBaselineAligned = false
        }

    private fun <T : View> LinearLayout.put(
        v: T,
        w: Int = MATCH,
        h: Int = WRAP,
        weight: Float = 0f,
    ): T {
        addView(v, LinearLayout.LayoutParams(w, h, weight))
        return v
    }

    private fun <T : View> LinearLayout.flex(v: T, wt: Float = 1f, h: Int = WRAP) = put(v, 0, h, wt)

    private fun block(tint: Int, r: Int = 16) =
        GradientDrawable().apply {
            setColor(tint)
            cornerRadius = dp(r).toFloat()
        }

    private val buttonRole = object : View.AccessibilityDelegate() {
        override fun onInitializeAccessibilityNodeInfo(host: View, info: android.view.accessibility.AccessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(host, info)
            info.className = Button::class.java.name
        }
    }

    private fun View.action(name: String? = null, run: () -> Unit) {
        if (name != null) contentDescription = name
        isFocusable = true
        isClickable = true
        minimumHeight = max(minimumHeight, dp(48))
        setOnClickListener { run() }
        foreground =
            RippleDrawable(
                ColorStateList.valueOf((colors.key and 0xffffff) or 0x40000000),
                null,
                block(Color.WHITE),
            )
    }

    private fun LinearLayout.icon(label: String, tint: Int, go: () -> Unit) =
        put(Symbol(this@Lago, label, tint), dp(48), dp(48)).apply { action(label, go) }

    private fun LinearLayout.inset(t: Int = 0, b: Int = 0) = setPadding(pad, dp(t), pad, dp(b))

    fun shade(ground: Int, sky: Int) {
        ink = ground
        top.setBackgroundColor(ink)
        tabs.setBackgroundColor(ink)
        below.setBackgroundColor(ink)
        shore.tint(ink)
        root.setBackgroundColor(sky)
        titleRow.setBackgroundColor(if (compact) sky else Color.TRANSPARENT)
    }

    private fun layout(offset: Int) {
        passage?.cancel()
        colors = palette()
        val col = colors
        val frame = FrameLayout(this)
        root = frame
        val safe = FrameLayout(this)
        frame.addView(safe, FrameLayout.LayoutParams(MATCH, MATCH))
        val nav = View(this).apply { setBackgroundColor(col.paper) }
        frame.addView(nav, FrameLayout.LayoutParams(MATCH, 0, Gravity.BOTTOM))
        frame.setOnApplyWindowInsetsListener { _, i ->
            val b = i.getInsets(WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout())
            safe.setPadding(b.left, b.top, b.right, b.bottom)
            if (nav.layoutParams.height != b.bottom)
                nav.layoutParams = FrameLayout.LayoutParams(MATCH, b.bottom, Gravity.BOTTOM)
            WindowInsets.CONSUMED
        }
        val viewport = FrameLayout(this).apply { setBackgroundColor(col.paper) }
        safe.addView(viewport, FrameLayout.LayoutParams(MATCH, MATCH))
        var viewportHeight = 0
        scroll =
            object : ScrollView(this@Lago) {
                    override fun onMeasure(w: Int, h: Int) {
                        viewportHeight = MeasureSpec.getSize(h)
                        super.onMeasure(w, h)
                    }

                    override fun dispatchTouchEvent(event: MotionEvent): Boolean {
                        if (event.actionMasked == MotionEvent.ACTION_DOWN) passage?.cancel()
                        // Cancel before Android can split pointers between lake and chart.
                        if (event.actionMasked == MotionEvent.ACTION_POINTER_DOWN &&
                            (art.tracking || chart.tracking)) {
                            val cancel = MotionEvent.obtain(event)
                            cancel.action = MotionEvent.ACTION_CANCEL
                            try { super.dispatchTouchEvent(cancel) } finally { cancel.recycle() }
                            cancelScrub()
                            return true
                        }
                        return super.dispatchTouchEvent(event)
                    }
                }
                .apply {
                    isVerticalScrollBarEnabled = false
                    isFillViewport = true
                    overScrollMode = View.OVER_SCROLL_IF_CONTENT_SCROLLS
                }
        viewport.addView(
            scroll,
            FrameLayout.LayoutParams(
                if (wide) min(dp(1080), resources.displayMetrics.widthPixels)
                else if (resources.configuration.screenWidthDp > 540) dp(540) else MATCH,
                MATCH,
                Gravity.CENTER_HORIZONTAL,
            ),
        )
        background = row(!wide).apply { gravity = Gravity.TOP }
        scroll.addView(background, FrameLayout.LayoutParams(MATCH, WRAP))
        top = row(true)
        val right = if (wide) row(true) else background
        if (wide) {
            background.flex(top, 1.07f)
            background.flex(right)
        } else background.put(top)
        val land = FrameLayout(this)
        art = LakeView(this)
        titleRow =
            row().apply {
                gravity = Gravity.TOP
                inset(if (compact) 16 else 21, 4)
                isClickable = false
            }
        val lhs = titleRow.flex(row(true), 1.15f)
        cityButton = lhs.put(row())
        city = cityButton.flex(text("", if (compact) 22 else 26, snow, 705))
        cityButton.put(Symbol(this, "v", snow), dp(23), dp(24))
        cityButton.action { open("location") }
        cityButton.isAccessibilityHeading = true
        cityButton.addOnLayoutChangeListener { view, l, _, r, _, oldL, _, oldR, _ ->
            if (view === cityButton && r - l != oldR - oldL) showPlace()
        }
        showPlace()
        cond =
            lhs.put(text("", if (compact) 13 else 15, snow, 480)).apply {
                setPadding(0, dp(4), 0, 0)
            }
        val rhs = titleRow.flex(row(true))
        wheels = rhs.put(Wheels(this), MATCH, dp(if (compact) 50 else 58))
        feel =
            rhs.put(text("", if (compact) 13 else 14, snow, 500, Gravity.END)).apply {
                setPadding(0, dp(5), 0, 0)
            }
        if (compact) top.put(titleRow)
        land.addView(art, FrameLayout.LayoutParams(MATCH, WRAP))
        if (!compact) land.addView(titleRow, FrameLayout.LayoutParams(MATCH, WRAP))
        top.put(land)
        val whenRow = top.put(row(compact)).apply { inset() }
        chooser = row()
        if (compact) whenRow.put(chooser) else whenRow.flex(chooser, 1.07f)
        picked = chooser.put(text("", 16, snow, 620), WRAP)
        chooser.put(Symbol(this, "v", snow), dp(32), dp(32))
        chooser.action { open("dates") }
        extremes = text("", 13, col.hint, 550, Gravity.END or Gravity.CENTER_VERTICAL)
        home =
            text("Agora", 15, col.key, 650, Gravity.END or Gravity.CENTER_VERTICAL).apply {
                action { select(real().coerceAtLeast(0), localClock().hour, true) }
            }
        if (compact) {
            whenRow.put(extremes)
            whenRow.put(home)
        } else {
            whenRow.flex(extremes)
            whenRow.put(home, dp(85))
        }
        chart = Hours(this)
        top.put(row(true)).apply {
            inset(2, 5)
            put(chart, MATCH, dp(56) + sp(24).roundToInt())
        }
        tabs =
            row().apply {
                inset(3, 0)
                translationZ = dp(1).toFloat()
            }
        if (wide) top.put(tabs) else background.put(tabs)
        below = right.put(row(true)).apply { inset(5, 9) }
        summaryView =
            below.put(row()).apply {
                minimumHeight = dp(70)
                action { open("hours") }
            }
        val info = summaryView.flex(row(true))
        headline = info.put(text("", 17, snow, 635))
        detail = info.put(text("", 14, col.hint)).apply { setPadding(0, dp(4), 0, 0) }
        summaryView.put(Symbol(this, ">", col.hint), dp(33), dp(33))
        warning =
            below.put(text("", 14, col.key, 620)).apply {
                action { if (automatic && !allowed()) open("location") else refresh() }
            }
        shore = right.put(Shore(this), MATCH, dp(35))
        // Give short weeks the remaining viewport instead of cutting the bars at the top.
        val list =
            right
                .put(
                    object : LinearLayout(this@Lago) {
                        override fun onMeasure(w: Int, h: Int) {
                            super.onMeasure(w, h)
                            val room = viewportHeight - tabs.measuredHeight - shore.measuredHeight
                            if (!wide && measuredHeight < room)
                                super.onMeasure(
                                    w,
                                    MeasureSpec.makeMeasureSpec(room, MeasureSpec.EXACTLY),
                                )
                        }
                    }
                )
                .apply {
                    orientation = LinearLayout.VERTICAL
                    isBaselineAligned = false
                    inset(0, 14)
                }
        val heading = list.put(row())
        weekToggle = heading.flex(row())
        weekToggle.put(text("Sete dias", 22, col.text, 665), WRAP)
        weekArrow = weekToggle.put(Symbol(this, "v", col.secondary), dp(35), dp(35))
        weekToggle.isAccessibilityHeading = true
        weekToggle.action("Sete dias. Ver a semana") {
            glide(if (weekToggle.isSelected) 0 else weekOffset())
        }

        settingsButton = heading.icon("Ajustes", col.text) {
            Updates.search()
            open("settings")
        }
        updateDot = null
        showSignal(Updates.state?.available)
        log = list.put(row(true), MATCH, WRAP, 1f)
        val footer = list.put(row())
        source = footer.flex(text("", 13, col.secondary)).apply { action { open("source") } }
        refreshBtn = footer.icon("Atualizar previsão", col.secondary) { refresh() }
        shade(ink, rgb(0x102134))
        makeTabs()
        read(true)
        week()
        status()
        setContentView(frame)
        val mask = WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
        window.insetsController?.setSystemBarsAppearance(
            if (col.dark) 0 else mask,
            mask or WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
        )
        frame.requestApplyInsets()
        // LakeView observes its own visible rect, including the compact title offset.
        scroll.setOnScrollChangeListener { _, _, y, _, _ -> onPassage(y) }
        background.addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ ->
            onPassage(scroll.scrollY)
        }
        if (offset != 0) scroll.post { scroll.scrollTo(0, offset) }
    }

    private fun makeTabs() {
        val col = colors
        tabs.removeAllViews()
        values.clear()
        metrics.forEachIndexed { i, label ->
            val cell =
                tabs.flex(row(true), if (i == 0) 1.19f else 1f).apply {
                    isSelected = mode == i
                    action {
                        if (mode != i) {
                            mode = i
                            makeTabs()
                            read(false)
                            week()
                            chart.invalidate()
                        }
                    }
                }
            val color = if (mode == i) col.key else snow
            val caption =
                text(label, if (compact) 12 else 14, if (mode == i) col.key else col.hint, 590)
            // Keep all three baselines aligned without shrinking accessible type.
            val share = if (i == 0) 1.19f else 1f
            val available = (resources.displayMetrics.widthPixels - 2 * pad) * share / 3.19f
            if (caption.paint.measureText(label) + dp(6) > available) {
                caption.text =
                    when (i) {
                        0 -> "Temp."
                        2 -> "UV"
                        else -> label
                    }
                caption.contentDescription = label
            }
            cell.put(caption)
            values +=
                cell.put(text("", if (compact) 20 else 23, color, 625)).apply {
                    setPadding(0, dp(1), 0, dp(8))
                }
            cell.put(
                View(this).apply {
                    background = block(if (i == mode) col.key else Color.TRANSPARENT, 2)
                },
                dp(if (compact) 52 else 78),
                dp(3),
            )
        }
    }

    private fun read(exact: Boolean) {
        val now = localClock()
        val d = day
        val o = d.hours[hour]
        val label = o.condition(hour < d.rise || hour >= d.set)
        cond.text = label
        feel.text = if (o.feel != null) "Sensação ${deg(o.feel)}" else ""
        wheels.roll(value(o.t), exact)
        wheels.contentDescription = deg(o.t) + if (pref(2) == 0) "C" else "F"
        picked.text =
            if (here) "Agora · " + now.format(DateTimeFormatter.ofPattern("HH:mm"))
            else "${d.name(date)} · ${hour}h"
        chooser.contentDescription = "${picked.text}. Escolher dia"
        extremes.text = "Mín ${deg(d.low)}    Máx ${deg(d.high)}"
        extremes.visibility = if (here) View.VISIBLE else View.GONE
        home.visibility = if (!here && real() >= 0) View.VISIBLE else View.GONE
        val data = listOf(deg(o.t), o.prob.pct(), o.uv.uv())
        values.forEachIndexed { i, v ->
            v.text = data[i]
            tabs.getChildAt(i).contentDescription = "${metrics[i]}: ${data[i]}"
        }
        chart.contentDescription =
            "${d.name(date,true)}, ${hour}h, ${deg(o.t)}, $label, chance de chuva ${o.prob.pct()}, ${o.mm.mm()}, UV ${o.uv.uv()}"
        val (above, sub) = summary(now)
        headline.text = above
        detail.text = sub
        summaryView.contentDescription = "$above. $sub. Previsão por hora"
        chart.invalidate()
    }

    private fun status() {
        source.text =
            "Open-Meteo · " +
                if (fetching) "Atualizando…" else (if (offline) "Cópia local · " else "") + stamp()
        refreshBtn.isEnabled = !fetching
        warning.visibility =
            if (placeError != null || automatic && fetching || forecast.stale(localClock()))
                View.VISIBLE
            else View.GONE
        warning.isEnabled = !fetching
        warning.text =
            when {
                placeError != null ->
                    placeError + if (localResult) " · Última consulta" else " · São Paulo"
                locating -> "Buscando localização…"
                fetching && automatic -> "Consultando previsão local…"
                fetching -> "Atualizando…"
                real() < 0 -> "Previsão vencida (${stamp()}) · Atualizar"
                else -> "Cópia de ${stamp()} · Atualizar"
            }
    }

    private fun week() {
        log.removeAllViews()
        val co = colors
        val small = if (compact) 12 else 13
        val medium = if (compact) 14 else 15
        // Compact layouts move the sparkline onto its own line. Reserve room for °F.
        val dayWeight = if (compact) 1.58f else 1.47f
        val lowWeight = if (compact) .83f else .53f
        val highWeight = if (compact) .83f else .55f
        val end = Gravity.END or Gravity.CENTER_VERTICAL
        val key = log.put(row()).apply { minimumHeight = dp(39) }
        fun LinearLayout.legend(
            label: String,
            w: Float,
            g: Int = Gravity.START or Gravity.CENTER_VERTICAL,
        ) = flex(text(label, small, co.secondary, 510, g), w)
        if (mode == 0) {
            key.legend("Dia", dayWeight)
            key.legend("Chuva máx.", 1.04f, Gravity.CENTER)
            key.legend("Mín", lowWeight, end)
            if (!compact) key.legend("", 1.18f)
            key.legend("Máx", highWeight, end)
        } else {
            key.legend(if (mode == 1) "Chuva prevista" else "Proteção · UV 3+", 1.45f)
            if (!compact)
                key.legend(
                    if (mode == 1) "0h · 12h · 24h" else "${uvStart}h · 12h · ${uvEnd}h",
                    1.34f,
                    Gravity.CENTER,
                )
            key.legend(if (mode == 1) "Total / %" else "Pico", .89f, end)
        }
        days.forEachIndexed { i, d ->
            val cell = log.put(row(true), MATCH, WRAP, 1f)
            val inner = cell.put(row()).apply { minimumHeight = dp(if (mode == 0) 53 else 67) }
            val selected = i == index
            val accent = if (selected) co.accent else co.text
            val goal = d.goal(mode, hour)
            val full = d.name(date, true)
            val name = inner.flex(row(), if (mode == 0) dayWeight else 1.45f)
            val stack = row(true)
            if (mode == 0 && !compact) {
                name.put(Stamp(this, d.icon, i), dp(27), dp(27))
                name.put(Space(this), dp(5), dp(1))
            }
            name.flex(stack)
            stack.put(text(d.name(date), medium, accent, if (selected) 710 else 560))
            val graph = Spark(this, d)
            if (mode == 0) {
                inner.flex(text(d.chance.pct(), medium, co.secondary, 500, Gravity.CENTER), 1.04f)
                inner.flex(text(deg(d.low), medium, co.secondary, 500, end), lowWeight)
                if (!compact) inner.flex(graph, 1.18f, dp(34))
                inner.flex(text(deg(d.high), medium, accent, 670, end), highWeight)
            } else {
                stack
                    .put(
                        text(if (mode == 1) d.rainText else d.protection, small, co.secondary, 500)
                    )
                    .setPadding(0, dp(3), 0, 0)
                if (!compact) inner.flex(graph, 1.34f, dp(39))
                val measure = inner.flex(row(true), .89f)
                measure.put(
                    text(
                        if (mode == 1) d.volume.mm() else d.peak.uv(),
                        if (compact) 15 else 17,
                        accent,
                        665,
                        end,
                    )
                )
                measure.put(
                    text(
                        if (mode == 1) d.chance.pct()
                        else if ((d.peak ?: 0.0) > 0) "${d.peakHour}h" else "",
                        small,
                        co.secondary,
                        530,
                        end,
                    )
                )
            }
            if (compact) cell.put(graph, MATCH, dp(if (mode == 0) 21 else 34))
            val msg =
                when (mode) {
                    0 ->
                        "Chance máxima de chuva ${d.chance.pct()}, mínima ${deg(d.low)}, máxima ${deg(d.high)}"
                    1 ->
                        "Chuva ${d.rainText}, volume ${d.volume.mm()}, chance máxima ${d.chance.pct()}"
                    else -> "Proteção solar ${d.protection}, pico UV ${d.peak.uv()}"
                }
            cell.isSelected = selected
            cell.action(
                "$full. $msg. " + if (mode == 0) "Manter hora selecionada" else "Abrir às ${goal}h"
            ) {
                select(i, d.goal(mode, hour))
            }
        }
    }

    private var panelScroll: ScrollView? = null

    private fun showSignal(tag: String?) {
        if (tag == null) {
            updateDot?.let { settingsButton.overlay.remove(it) }
            updateDot = null
            settingsButton.contentDescription = "Ajustes"
        } else {
            if (updateDot == null) updateDot = releaseSignal().also { settingsButton.overlay.add(it) }
            settingsButton.contentDescription = "Ajustes. Atualização disponível: $tag"
        }
    }

    private fun updateControls(body: LinearLayout) {
        val co = colors
        body.put(text("Atualizações", 16, co.text, 665)).apply {
            setPadding(0, dp(16), 0, dp(8))
            isAccessibilityHeading = true
        }
        val auto = body.put(Switch(this)).apply {
            text = "Busca automática"
            typeface = readingFace
            setTextSize(TypedValue.COMPLEX_UNIT_PX, gridSize(14f))
            setTextColor(co.text)
            paint.isAntiAlias = false
            paint.isSubpixelText = false
            paint.hinting = Paint.HINTING_OFF
            setSingleLine(false)
            setLineSpacing(0f, 1.31f)
            setPadding(0, dp(6), 0, dp(6))
            minimumHeight = dp(48)
            switchPadding = dp(8)
            showText = false
            thumbTintList = ColorStateList.valueOf(co.paper)
            trackTintList = ColorStateList(arrayOf(intArrayOf(android.R.attr.state_checked), intArrayOf()),
                intArrayOf(co.accent, co.secondary))
            setOnCheckedChangeListener { _, checked ->
                if (Updates.state?.automatic == !checked) Updates.automatic(checked)
            }
        }
        val manual = body.put(text("", 16, co.accent, 620)).apply {
            accessibilityDelegate = buttonRole
            action { Updates.search(manual = true) }
        }
        val report = body.put(text("", 15, co.text)).apply {
            accessibilityLiveRegion = View.ACCESSIBILITY_LIVE_REGION_POLITE
            setPadding(0, dp(6), 0, dp(6))
        }
        val release = body.put(text("", 16, co.accent, 620)).apply { accessibilityDelegate = buttonRole }
        body.put(text("O GitHub vê o IP da conexão. A busca não envia sua localização.", 14, co.secondary))
            .setPadding(0, dp(7), 0, dp(7))
        releaseSection = { state ->
            auto.isEnabled = state != null
            auto.isChecked = state?.automatic == true
            manual.isEnabled = state != null && state.status != ReleaseStatus.BAD_VERSION &&
                !state.busy && state.retryAt == 0L
            manual.setTextColor(if (manual.isEnabled) co.accent else co.secondary)
            manual.text = state?.searchLabel() ?: "Buscar agora"
            val message = state?.report() ?: "Lendo versão instalada…"
            if (report.text.toString() != message) report.text = message
            val tag = state?.available
            release.visibility = if (tag == null) View.GONE else View.VISIBLE
            if (tag != null) {
                release.text = "Ver $tag no GitHub"
                release.action {
                    val url = Updates.link(tag)
                    if (url == null) {
                        Toast.makeText(this, "Confira a versão de novo.", Toast.LENGTH_SHORT).show()
                    } else try {
                        startActivity(Intent(Intent.ACTION_VIEW, android.net.Uri.parse(url))
                            .addCategory(Intent.CATEGORY_BROWSABLE))
                    } catch (_: ActivityNotFoundException) {
                        Toast.makeText(this, "Nenhum app para abrir o GitHub.", Toast.LENGTH_LONG).show()
                    } catch (_: SecurityException) {
                        Toast.makeText(this, "Não foi possível abrir o GitHub.", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
        releaseSection?.invoke(Updates.state)
    }

    private fun repaint() {
        val kind = panel
        val offset = panelScroll?.scrollY
        cancelScrub()
        journey?.cancel()
        journey = null
        position = hour.toDouble()
        layout(scroll.scrollY)
        if (kind.isNotEmpty()) open(kind, offset)
    }

    private fun open(kind: String, offset: Int? = null) {
        passage?.cancel()
        releaseSection = null
        val previous = sheet
        val dialog = Dialog(this, android.R.style.Theme_Material_Dialog_NoActionBar)
        sheet = dialog
        art.suspendClock()
        panel = kind
        previous?.dismiss()
        val co = colors
        val content =
            row(true).apply {
                background = block(co.paper, 27)
                inset(12, 16)
            }
        val title =
            when (kind) {
                "hours" -> day.name(date, true)
                "dates" -> "Escolher dia"
                "settings" -> "Ajustes"
                "location" -> "Local da previsão"
                else -> "Dados da previsão"
            }
        val heading = content.put(row())
        heading.flex(text(title, 23, co.text, 675)).isAccessibilityHeading = true
        heading.icon("Fechar", co.text) { dialog.dismiss() }
        val sc = ScrollView(this).apply { isVerticalScrollBarEnabled = false }
        panelScroll = sc
        val body = row(true)
        sc.addView(body, FrameLayout.LayoutParams(MATCH, WRAP))
        val end = Gravity.END or Gravity.CENTER_VERTICAL
        fun note(s: String) {
            body.put(text(s, 15, co.secondary)).apply {
                setPadding(0, dp(7), 0, dp(7))
                setLineSpacing(dp(3).toFloat(), 1f)
            }
        }
        fun link(label: String, f: () -> Unit) {
            body.put(text(label, 16, co.accent, 605)).apply { action(label, f) }
        }
        var target: View? = null
        when (kind) {
            "dates" ->
                days.forEachIndexed { i, d ->
                    val stack =
                        resources.configuration.screenWidthDp / resources.configuration.fontScale <
                            268
                    val r = body.put(row(stack))
                    val label =
                        text(
                            d.name(date, true),
                            16,
                            if (i == index) co.accent else co.text,
                            if (i == index) 700 else 490,
                        )
                    if (stack) {
                        r.setPadding(0, dp(8), 0, dp(8))
                        r.put(label)
                    } else r.flex(label)
                    r.put(text("${deg(d.low)} / ${deg(d.high)}", 15, co.secondary), WRAP)
                    r.isSelected = i == index
                    r.action {
                        dialog.dismiss()
                        select(i, hour)
                    }
                }
            "hours" -> {
                val d = day
                fun line(i: Int, strings: List<String>): LinearLayout {
                    val r = (if (i < 0) content else body).put(row())
                    r.minimumHeight = dp(if (i < 0) 38 else 58)
                    val sel = i == hour
                    r.isSelected = sel
                    if (sel) r.background = block(co.wash, 14)
                    r.setPadding(dp(4), dp(4), dp(4), dp(4))
                    val weights = listOf(.82f, .99f, 1.09f, 1.46f)
                    strings.forEachIndexed { j, v ->
                        r.flex(
                            text(
                                v,
                                if (i < 0 || compact) 13 else 15,
                                if (i < 0) co.secondary else if (sel) co.accent else co.text,
                                if (sel) 680 else 510,
                                if (j == 0) Gravity.START or Gravity.CENTER_VERTICAL else end,
                            ),
                            weights[j],
                        )
                    }
                    return r
                }
                val tight =
                    resources.configuration.screenWidthDp / resources.configuration.fontScale < 220
                val unit = if (pref(2) == 0) "°C" else "°F"
                line(
                        -1,
                        listOf(
                            if (tight) "h" else "Hora",
                            if (tight) unit else "Temp.",
                            "UV",
                            "Chuva",
                        ),
                    )
                    .isAccessibilityHeading = true
                d.hours.forEachIndexed { i, h ->
                    val r =
                        line(
                            i,
                            listOf("${i}h", deg(h.t), h.uv.uv(), "${h.prob.pct()}\n${h.mm.mm()}"),
                        )
                    if (i == hour) target = r
                    r.action(
                        "${i}h, ${deg(h.t)}, UV ${h.uv.uv()}, chuva ${h.prob.pct()}, ${h.mm.mm()}"
                    ) {
                        dialog.dismiss()
                        select(index, i)
                    }
                }
                note("Nascer do sol ${solarTime(d.rise)} · Pôr do sol ${solarTime(d.set)}")
                note(if (d.guard.isEmpty()) d.protection else "Proteção solar: ${d.protection}")
            }
            "settings" -> {
                val titles = listOf("Aparência", "Paleta", "Temperatura", "Movimento", "Vegetação")
                choices.forEachIndexed { k, labels ->
                    body.put(text(titles[k], 16, co.text, 665)).setPadding(0, dp(16), 0, dp(8))
                    val lines =
                        when {
                            compact &&
                                resources.configuration.screenWidthDp /
                                    resources.configuration.fontScale < 200 ->
                                if (k == 1) listOf(0..0, 1..2, 3..4)
                                else labels.indices.map { it..it }
                            k == 4 -> listOf(0..0, 1..2, 3..4)
                            labels.size == 5 && compact -> listOf(0..1, 2..4)
                            compact && labels.size == 3 -> listOf(0..0, 1..2)
                            else -> listOf(labels.indices)
                        }
                    val group =
                        body.put(row(true)).apply {
                            background = block(co.wash, 21)
                            setPadding(dp(3), dp(3), dp(3), dp(3))
                        }
                    for (indices in lines) {
                        val line = group.put(row())
                        for (i in indices) {
                            val selected = pref(k) == i
                            val button =
                                line.flex(row(true)).apply {
                                    gravity = Gravity.CENTER
                                    minimumHeight = dp(48)
                                    setPadding(dp(2), dp(5), dp(2), dp(5))
                                    if (selected) background = block(co.accent, 18)
                                }
                            if (k == 1) {
                                val chip = View(this)
                                val op = co.options[i]
                                chip.background =
                                    GradientDrawable().apply {
                                        shape = GradientDrawable.OVAL
                                        setColor(rgb(op[0]))
                                        setStroke(dp(4), rgb(op[1]))
                                    }
                                button.put(chip, dp(22), dp(22))
                            }
                            button.put(
                                text(
                                    labels[i],
                                    if (k == 1) 12 else 14,
                                    if (selected) co.paper else co.text,
                                    if (selected) 660 else 495,
                                    Gravity.CENTER,
                                )
                            )
                            button.isSelected = selected
                            button.action(labels[i]) {
                                if (!selected) {
                                    settings.edit().putInt(keys[k], i).apply()
                                    repaint()
                                }
                            }
                        }
                    }
                }
                if (!still()) {
                    body.put(text("No lago", 16, co.text, 665)).setPadding(0, dp(16), 0, dp(8))
                    note(
                        "Toque no caminho para chamar um visitante. Toque nele enquanto se aproxima para mudar a história."
                    )
                    val hint = cast.program?.hint().orEmpty()
                    if (hint.isNotEmpty())
                        note(
                            "Uma pista: toque na água perto da borda de baixo, em sequência: $hint."
                        )
                }
                link("Local da previsão") { open("location") }
                link("Dados da previsão") { open("source") }
                updateControls(body)
            }
            "location" -> {
                note(
                    "A localização aproximada basta. O app só consulta sua posição enquanto está aberto."
                )
                note(
                    "O Open-Meteo e o serviço de nomes de cidades do Android recebem a posição arredondada para duas casas decimais."
                )
                link("Usar minha localização") {
                    dialog.dismiss()
                    choosePlace(true)
                }
                link("Usar São Paulo") {
                    dialog.dismiss()
                    choosePlace(false)
                }
                if (automatic && !allowed())
                    link("Permissões do app") {
                        runCatching {
                            startActivity(
                                Intent(
                                    android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                                    android.net.Uri.parse("package:$packageName"),
                                )
                            )
                        }
                    }
                if (automatic && allowed())
                    link("Localização do Android") {
                        runCatching {
                            startActivity(
                                Intent(android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                            )
                        }
                    }
            }
            "source" -> {
                note(
                    if (localResult) "$placeName · Localização do celular"
                    else "São Paulo · Parque Ibirapuera"
                )
                note(
                    "Previsão horária do Open-Meteo, no fuso ${forecast.zone.id.replace('_',' ')}. Consulta em " +
                        forecast.received
                            .atZone(forecast.zone)
                            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm", BR)) +
                        "."
                )
                note(
                    "As barras de chuva mostram a chance de chover na hora indicada. Na semana, o percentual é a maior chance horária do dia. O gráfico mostra o volume por hora e o valor em mm é o total do dia."
                )
                note(
                    "O destaque de proteção solar inclui as horas com índice UV a partir de 3. Os horários são amostras, não limites ao minuto."
                )
                fun browse(url: String) {
                    try {
                        startActivity(Intent(Intent.ACTION_VIEW, android.net.Uri.parse(url)))
                    } catch (_: ActivityNotFoundException) {
                        Toast.makeText(this, url, Toast.LENGTH_LONG).show()
                    }
                }
                link("Open-Meteo") { browse("https://open-meteo.com/") }
                link("CC BY 4.0 · Valores agrupados por dia") {
                    browse("https://creativecommons.org/licenses/by/4.0/")
                }
                link("Atualizar previsão") {
                    dialog.dismiss()
                    refresh()
                }
            }
        }
        content.put(sc, MATCH, WRAP, 1f)
        dialog.setContentView(content)
        dialog.setCanceledOnTouchOutside(true)
        dialog.setOnDismissListener {
            if (sheet === dialog) {
                sheet = null
                releaseSection = null
                panel = ""
                panelScroll = null
                art.update()
                week()
            }
        }
        val w = dialog.window!!
        w.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        w.setGravity(Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL)
        w.setDimAmount(.48f)
        val metrics = windowManager.currentWindowMetrics
        val insets =
            metrics.windowInsets.getInsetsIgnoringVisibility(
                WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout()
            )
        val width = min(dp(560), metrics.bounds.width() - insets.left - insets.right - dp(12))
        val maxHeight = ((metrics.bounds.height() - insets.top - insets.bottom) * .91).toInt()
        content.measure(
            View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(maxHeight, View.MeasureSpec.AT_MOST),
        )
        w.setLayout(width, min(maxHeight, content.measuredHeight))
        w.attributes =
            w.attributes.apply {
                y = dp(6)
                if (previous != null || still()) windowAnimations = 0
            }
        dialog.show()
        sc.post {
            // Use the actual row bounds even when text wraps. The labels stay above the scroll.
            val first =
                target?.let { chosen ->
                    var i = body.indexOfChild(chosen)
                    val before = min(dp(180), max(0, sc.height - chosen.height) / 2)
                    while (i > 0 && chosen.top - body.getChildAt(i - 1).top <= before) i--
                    val bottomLimit = max(0, body.height - sc.height)
                    while (
                        i > 0 &&
                            body.getChildAt(i).top > bottomLimit &&
                            chosen.bottom - body.getChildAt(i - 1).top <= sc.height
                    ) i--
                    body.getChildAt(i).top
                }
            sc.scrollTo(0, offset ?: first ?: 0)
        }
    }
}