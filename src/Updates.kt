package com.tchellosimis.entretempo

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.concurrent.Executors

// One owner across rotations and simultaneous Lago instances. Never keep an Activity in a task.
// Disk has its own serial queue so an opt-out isn't waiting behind a stalled socket.
internal object Updates {
    private val main = Handler(Looper.getMainLooper())
    private val disk = Executors.newSingleThreadExecutor()
    // At most one live ticket. An old DNS lookup can outlive cancellation.
    private val network = Executors.newFixedThreadPool(2)
    private val closer = Executors.newSingleThreadExecutor()
    private var persisted: Boolean? = null
    private var unsaved = false
    private val visible = mutableSetOf<(ReleaseView) -> Unit>()
    private var loading = false
    private var checks: ReleaseChecks? = null
    private var preferences: SharedPreferences? = null
    private var queued: ReleaseRecord? = null
    private lateinit var app: Context
    private val wake = Runnable { refresh() }
    var state: ReleaseView? = null
        private set

    @Suppress("DEPRECATION")
    fun attach(context: Context, render: (ReleaseView) -> Unit) {
        visible += render
        if (checks != null) {
            val previous = state
            search()
            if (state == previous) state?.let(render)
            return
        }
        if (loading) return
        loading = true
        app = context.applicationContext
        disk.execute {
            val version = runCatching {
                app.packageManager.getPackageInfo(app.packageName, 0).versionName
            }.getOrNull().orEmpty()
            val prefs = runCatching { app.getSharedPreferences("github-releases", Context.MODE_PRIVATE) }
                .getOrNull()
            val initial = runCatching {
                val data = requireNotNull(prefs).all
                val enabled = !data.containsKey("automatic") || data["automatic"] == true
                ReleaseRecord.restore(enabled, data["receipt"] as? String)
            }.getOrElse { ReleaseRecord(automatic = false) }
            main.post {
                loading = false
                preferences = prefs
                queued = initial
                persisted = initial.automatic
                checks = ReleaseChecks(version, initial, System::currentTimeMillis, SystemClock::elapsedRealtime)
                if (visible.isNotEmpty()) search() else refresh()
            }
        }
    }

    fun detach(render: (ReleaseView) -> Unit) {
        visible -= render
    }

    fun automatic(enabled: Boolean) {
        checks?.automatic(enabled)
        if (enabled) search() else refresh()
    }

    fun search(manual: Boolean = false) {
        val owner = checks ?: return
        val ticket = owner.begin(manual)
        refresh()
        if (ticket == null) return
        network.execute {
            val reply = try {
                ReleaseFeed.fetch(ticket::active) { url ->
                    val connection = url.openConnection() as javax.net.ssl.HttpsURLConnection
                    ticket.bind { closer.execute { runCatching { connection.disconnect() } } }
                    connection
                }
            } finally { ticket.unbind() }
            main.post {
                owner.finish(ticket, reply)
                refresh()
            }
        }
    }

    // Also used on foreground clock ticks, after deep sleep and on the link itself. No polling.
    fun refresh() {
        val owner = checks ?: return
        val current = owner.view().copy(unsaved = unsaved)
        val receipt = owner.record
        if (queued != receipt) {
            queued = receipt
            save(receipt, 0)
        }
        main.removeCallbacks(wake)
        owner.nextDelay()?.let { main.postDelayed(wake, it) }
        if (state == current) return
        state = current
        visible.toList().forEach { it(current) }
    }

    private fun save(receipt: ReleaseRecord, attempt: Int) {
        val prefs = preferences
        disk.execute {
            val ok = runCatching {
                // A failed commit may already have changed the in-memory map.
                // Force a fresh disk write on retries even for identical values.
                prefs?.edit()?.putBoolean("automatic", receipt.automatic)
                    ?.putString("receipt", receipt.encode())
                    ?.putLong("write", SystemClock.elapsedRealtimeNanos())?.commit() == true
            }.getOrDefault(false)
            main.post {
                if (ok) persisted = receipt.automatic
                if (queued !== receipt) return@post
                if (!ok && attempt < 2) {
                    main.postDelayed({ if (queued === receipt) save(receipt, attempt + 1) },
                        if (attempt == 0) 300L else 1200L)
                    return@post
                }
                unsaved = !ok && (persisted != receipt.automatic || unsaved)
                refresh()
            }
        }
    }

    fun link(tag: String): String? {
        val url = checks?.link(tag)
        refresh()
        return url
    }
}

private fun receiptTime(time: Long, pattern: String) = Instant.ofEpochMilli(time)
    .atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(pattern, BR))

internal fun ReleaseView.report(): String {
    if (status == ReleaseStatus.BAD_VERSION) return "Não foi possível identificar a versão instalada."
    val lines = mutableListOf("Versão instalada: $installed")
    if (available != null) lines += "$available disponível"
    if (busy) lines += "Buscando no GitHub…"
    else if (error != null) lines += when (error) {
        ReleaseError.OFFLINE -> "Sem conexão. Tente de novo quando tiver internet."
        ReleaseError.TIMEOUT -> "O GitHub demorou a responder."
        ReleaseError.INVALID -> "Não foi possível validar a resposta do GitHub."
        ReleaseError.UNAVAILABLE -> "Não foi possível consultar o GitHub."
        ReleaseError.LIMIT -> if (retryAt > 0) "Limite de consultas do GitHub." else "A última busca atingiu o limite do GitHub."
    }
    else if (status == ReleaseStatus.CURRENT) lines += "Em dia"
    else if (status == ReleaseStatus.UNKNOWN) lines += "Sem consulta recente."
    if (unsaved) lines += "A opção de busca só vale nesta sessão. Não foi possível salvá-la."
    if (checked > 0) lines += "Verificado em ${receiptTime(checked, "dd/MM 'às' HH:mm")}"
    return lines.joinToString("\n")
}

internal fun ReleaseView.searchLabel() =
    if (retryAt > 0) "Tente em ${receiptTime(retryAt, "dd/MM 'às' HH:mm:ss")}" else "Buscar agora"

// Stepped glint in the unused corner of the original 48 dp control. No layout or icon change.
internal fun Lago.releaseSignal(): BitmapDrawable {
    val pixels = intArrayOf(
        0, 1, 1, 1, 0,
        1, 2, 2, 1, 1,
        1, 2, 1, 1, 1,
        1, 1, 1, 1, 1,
        0, 1, 1, 1, 0,
    )
    for (i in pixels.indices) pixels[i] = when (pixels[i]) {
        1 -> colors.hot
        2 -> colors.paper
        else -> 0
    }
    val bitmap = Bitmap.createBitmap(pixels, 5, 5, Bitmap.Config.ARGB_8888)
    return BitmapDrawable(resources, bitmap).apply {
        isFilterBitmap = false
        setBounds(dp(33), dp(5), dp(43), dp(15))
    }
}