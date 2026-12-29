package com.tchellosimis.entretempo

import java.io.ByteArrayOutputStream
import java.io.IOException
import java.net.CookieHandler
import java.net.SocketTimeoutException
import java.net.URL
import java.net.UnknownHostException
import java.nio.charset.CharacterCodingException
import javax.net.ssl.HttpsURLConnection
import org.json.JSONObject
import org.json.JSONTokener

private const val REPO = "TchelloSimis/Entretempo"
private const val API = "https://api.github.com/repos/$REPO/releases"
private const val PAGE = "https://github.com/$REPO/releases/tag/"
private const val MINUTE = 60_000L
private const val DAY = 24 * 60 * MINUTE

internal enum class ReleaseError { OFFLINE, TIMEOUT, INVALID, UNAVAILABLE, LIMIT }
internal enum class ReleaseStatus { BAD_VERSION, UNKNOWN, CURRENT, AVAILABLE }

// A missing tag is inconclusive: GitHub also returns 404 for an inaccessible repo.
internal data class ReleaseReply(
    val tag: String? = null,
    val error: ReleaseError? = null,
    val waitMillis: Long = 0,
)

internal object ReleaseFeed {
    const val MAX_BYTES = 256 * 1024
    private const val PART = "(0|[1-9][0-9]{0,8})"
    private val version = Regex("$PART\\.$PART(?:\\.$PART)?")
    private val apiRelease = Regex(Regex.escape(API) + "/[1-9][0-9]{0,18}")

    // The APK uses X.Y or X.Y.Z. Missing patch means zero, never lexicographic order.
    fun numbers(name: String): List<Int>? = version.matchEntire(name)?.groupValues?.let {
        listOf(it[1].toInt(), it[2].toInt(), it[3].toIntOrNull() ?: 0)
    }

    fun valid(tag: String) = tag.startsWith('v') && version.matches(tag.substring(1))

    private fun parse(text: String, code: Int): String? {
        val json = ReleaseJson(text).read()
        if (code == 404) {
            require(json.opt("message") == "Not Found" && !json.has("tag_name"))
            return null
        }
        val tag = requireNotNull(json.opt("tag_name") as? String)
        require(valid(tag) && json.opt("draft") == false && json.opt("prerelease") == false)
        require(json.opt("html_url") == PAGE + tag)
        if (json.has("url")) require(apiRelease.matches(json.opt("url") as? String ?: ""))
        return tag
    }

    private fun pause(c: HttpsURLConnection, code: Int, now: Long): Long {
        val exhausted = c.getHeaderField("X-RateLimit-Remaining") == "0"
        if (code != 403 && code != 429 && !exhausted) return 0
        val after = c.getHeaderField("Retry-After")?.toLongOrNull() ?: 0
        val reset = c.getHeaderField("X-RateLimit-Reset")?.toLongOrNull() ?: 0
        val seconds = if (exhausted && reset > now / 1000) maxOf(after, reset - now / 1000) else after
        return if (seconds <= 0) 5 * MINUTE else seconds.coerceIn(60, DAY / 1000) * 1000
    }

    private fun read(c: HttpsURLConnection, code: Int, active: () -> Boolean): String {
        val mime = c.contentType?.substringBefore(';')?.trim()?.lowercase()
        require(mime == "application/json" || mime == "application/vnd.github+json")
        require(c.contentEncoding == null || c.contentEncoding.equals("identity", true))
        val length = c.getHeaderField("Content-Length")?.let {
            requireNotNull(it.toIntOrNull()).also { n -> require(n in 1..MAX_BYTES) }
        }
        val bytes = ByteArrayOutputStream()
        val buffer = ByteArray(8192)
        val input = if (code == 404) requireNotNull(c.errorStream) else c.inputStream
        input.use { stream ->
            while (true) {
                if (!active()) throw SocketTimeoutException()
                val n = stream.read(buffer, 0, minOf(buffer.size, MAX_BYTES + 1 - bytes.size()))
                if (n == -1) break
                require(n > 0 && bytes.size() + n <= MAX_BYTES)
                bytes.write(buffer, 0, n)
            }
        }
        require(length == null || bytes.size() == length)
        return bytes.toByteArray().decodeToString(throwOnInvalidSequence = true)
    }

    // Fixed endpoint and headers. No version, device, weather data, shared cookies or redirects.
    fun fetch(
        active: () -> Boolean,
        now: () -> Long = System::currentTimeMillis,
        open: (URL) -> HttpsURLConnection = { it.openConnection() as HttpsURLConnection },
    ): ReleaseReply {
        var wait = 0L
        try {
            if (!active()) throw SocketTimeoutException()
            check(CookieHandler.getDefault() == null)
            val c = open(URL("$API/latest"))
            try {
                c.requestMethod = "GET"
                c.useCaches = false
                c.instanceFollowRedirects = false
                c.connectTimeout = 5000
                c.readTimeout = 6000
                c.setRequestProperty("Accept", "application/vnd.github+json")
                c.setRequestProperty("Accept-Encoding", "identity")
                c.setRequestProperty("User-Agent", "Entretempo")
                c.setRequestProperty("X-GitHub-Api-Version", "2026-03-10")
                if (!active()) throw SocketTimeoutException()
                val code = c.responseCode
                require(c.url.toExternalForm() == "$API/latest")
                wait = pause(c, code, now())
                return when (code) {
                    403, 429 -> ReleaseReply(error = ReleaseError.LIMIT, waitMillis = wait)
                    200, 404 -> {
                        val tag = parse(read(c, code, active), code)
                        if (!active()) throw SocketTimeoutException()
                        if (tag == null) ReleaseReply(error = ReleaseError.UNAVAILABLE, waitMillis = wait)
                        else ReleaseReply(tag, waitMillis = wait)
                    }
                    else -> ReleaseReply(error = ReleaseError.UNAVAILABLE, waitMillis = wait)
                }
            } finally {
                c.disconnect()
            }
        } catch (e: Exception) {
            val reason = when (e) {
                is SocketTimeoutException -> ReleaseError.TIMEOUT
                is UnknownHostException, is java.net.NoRouteToHostException -> ReleaseError.OFFLINE
                is CharacterCodingException -> ReleaseError.INVALID
                is IOException, is IllegalStateException -> ReleaseError.UNAVAILABLE
                else -> ReleaseError.INVALID
            }
            return ReleaseReply(error = reason, waitMillis = wait)
        }
    }
}

// Android's org.json also accepts comments, unquoted names, duplicate keys and trailing input.
// Check grammar and depth first; only decode the scalar fields used at the root, never the notes.
private class ReleaseJson(private val text: String) {
    private var at = 0
    private val root = JSONObject()

    private fun peek(): Char {
        while (at < text.length && text[at] in " \t\n\r") at++
        return text.getOrNull(at) ?: '\u0000'
    }

    private fun take(c: Char): Boolean {
        if (peek() != c) return false
        at++
        return true
    }

    private fun string(decode: Boolean): String {
        require(take('"'))
        val start = at - 1
        while (true) {
            val c = text[at++]
            if (c == '"') break
            require(c >= ' ')
            if (c == '\\') {
                val esc = text[at++]
                if (esc == 'u') repeat(4) { require(text[at++] in "0123456789abcdefABCDEF") }
                else require(esc in "\"\\/bfnrt")
            }
        }
        return if (decode) JSONTokener(text.substring(start, at)).nextValue() as String else ""
    }

    private fun value(depth: Int, keep: Boolean = false): Any {
        require(depth <= 24)
        when (peek()) {
            '{' -> {
                at++
                val keys = HashSet<String>()
                if (!take('}')) {
                    do {
                        val key = string(true)
                        require(keys.add(key) && take(':'))
                        val use = depth == 0 && key in wanted
                        val field = value(depth + 1, use)
                        if (use) root.put(key, field)
                    } while (take(','))
                    require(take('}'))
                }
            }
            '[' -> {
                at++
                if (!take(']')) {
                    do { value(depth + 1) } while (take(','))
                    require(take(']'))
                }
            }
            '"' -> return string(keep)
            else -> {
                val begin = at
                while (at < text.length && text[at] !in ",]} \r\n\t") at++
                require(at - begin in 1..80)
                when (val token = text.substring(begin, at)) {
                    "false" -> return false
                    "true" -> return true
                    "null" -> Unit
                    else -> require(number.matches(token))
                }
            }
        }
        return JSONObject.NULL
    }

    fun read(): JSONObject {
        require(peek() == '{')
        value(0)
        peek()
        require(at == text.length)
        return root
    }

    private companion object {
        val wanted = setOf("message", "tag_name", "draft", "prerelease", "html_url", "url")
        val number = Regex("-?(0|[1-9][0-9]*)(\\.[0-9]+)?([Ee][+-]?[0-9]+)?")
    }
}

// Persist only our small receipt, never response bytes or an external URL. The preference is a
// separate boolean, so a damaged receipt cannot silently turn automatic requests back on.
internal data class ReleaseRecord(
    val automatic: Boolean = true,
    val tag: String? = null,
    val checked: Long = 0,
    val attempted: Long = 0,
    val error: ReleaseError? = null,
    val retryAt: Long = 0,
) {
    fun encode(): String = JSONObject().put("repo", REPO).put("tag", tag ?: "")
        .put("checked", checked).put("attempted", attempted).put("error", error?.name ?: "")
        .put("retryAt", retryAt).toString()

    companion object {
        fun restore(automatic: Boolean, saved: String?): ReleaseRecord {
            val empty = ReleaseRecord(automatic)
            if (saved.isNullOrBlank() || saved.length > 512) return empty
            return try {
                val j = JSONObject(saved)
                require(j.opt("repo") == REPO)
                val tag = (j.get("tag") as String).takeIf { it.isNotEmpty() }
                val error = (j.get("error") as String).takeIf { it.isNotEmpty() }?.let(ReleaseError::valueOf)
                fun time(key: String) = when (val n = j.get(key)) {
                    is Int -> n.toLong()
                    is Long -> n
                    else -> throw IllegalArgumentException()
                }
                val checked = time("checked")
                val attempted = time("attempted")
                val retry = time("retryAt")
                require(checked in 0..attempted && (error != null || checked == attempted))
                require(tag == null || checked > 0 && ReleaseFeed.valid(tag))
                require(retry == 0L || attempted > 0 && retry > attempted && retry - attempted <= DAY)
                ReleaseRecord(automatic, tag, checked, attempted, error, retry)
            } catch (_: Exception) {
                empty
            }
        }
    }
}

internal data class ReleaseView(
    val installed: String,
    val automatic: Boolean,
    val busy: Boolean,
    val status: ReleaseStatus,
    val available: String?,
    val checked: Long,
    val error: ReleaseError?,
    val retryAt: Long,
    val unsaved: Boolean = false,
)

// One process owner. All transitions run on the UI dispatcher; the worker sees only its ticket.
internal class ReleaseChecks(
    private val installed: String,
    initial: ReleaseRecord,
    private val wall: () -> Long,
    private val elapsed: () -> Long,
) {
    class Ticket(val manual: Boolean, private val elapsed: () -> Long) {
        private val started = elapsed()
        @Volatile private var cancelled = false
        private val abort = java.util.concurrent.atomic.AtomicReference<(() -> Unit)?>(null)
        fun bind(close: () -> Unit) {
            abort.set(close)
            if (!active()) cancel()
        }
        fun unbind() { abort.set(null) }
        fun cancel() {
            cancelled = true
            abort.getAndSet(null)?.invoke()
        }
        fun remaining() = 15_000L - (elapsed() - started)
        fun active() = !cancelled && remaining() > 0
    }

    private val local = ReleaseFeed.numbers(installed)
    private var running: Ticket? = null
    var record = initial
        private set

    fun automatic(enabled: Boolean) {
        if (record.automatic == enabled) return
        if (!enabled && running?.manual == false) {
            running?.cancel()
            running = null
        }
        record = record.copy(automatic = enabled)
    }

    private fun expire(now: Long) {
        if (record.checked > 0 && (now < record.checked || now - record.checked >= DAY))
            record = if (record.error == null) ReleaseRecord(record.automatic)
                else record.copy(tag = null, checked = 0)
        if (record.attempted > now) record = ReleaseRecord(record.automatic)
        else if (record.retryAt != 0L && now >= record.retryAt) record = record.copy(retryAt = 0)
    }

    fun begin(manual: Boolean = false): Ticket? {
        val now = wall()
        expire(now)
        if (local == null || running != null || now < record.retryAt) return null
        if (!manual) {
            val interval = if (record.error == null) 15 * MINUTE else 5 * MINUTE
            if (!record.automatic || record.attempted > 0 && now - record.attempted < interval) return null
        }
        return Ticket(manual, elapsed).also { running = it }
    }

    fun finish(ticket: Ticket, reply: ReleaseReply) {
        if (running !== ticket) return
        val now = wall()
        expire(now)
        val error = when {
            !ticket.active() -> ReleaseError.TIMEOUT
            reply.tag == null -> reply.error ?: ReleaseError.UNAVAILABLE
            !ReleaseFeed.valid(reply.tag) -> ReleaseError.INVALID
            else -> reply.error
        }
        ticket.cancel()
        running = null
        val wait = maxOf(reply.waitMillis, if (ticket.manual) MINUTE else 0L)
        record = record.copy(
            tag = if (error == null) reply.tag else record.tag,
            checked = if (error == null) now else record.checked,
            attempted = now,
            error = error,
            retryAt = if (wait > 0) now + wait else 0L,
        )
    }

    fun view(): ReleaseView {
        running?.takeUnless { it.active() }?.let { finish(it, ReleaseReply(error = ReleaseError.TIMEOUT)) }
        expire(wall())
        val cached = record
        val remote = cached.tag?.takeIf(ReleaseFeed::valid)?.let { ReleaseFeed.numbers(it.substring(1)) }
        val status = when {
            local == null -> ReleaseStatus.BAD_VERSION
            cached.checked == 0L -> ReleaseStatus.UNKNOWN
            remote == null -> ReleaseStatus.UNKNOWN
            remote == local -> ReleaseStatus.CURRENT
            else -> {
                val i = local.indices.first { local[it] != remote[it] }
                if (remote[i] > local[i]) ReleaseStatus.AVAILABLE else ReleaseStatus.CURRENT
            }
        }
        return ReleaseView(installed, cached.automatic, running != null, status,
            cached.tag.takeIf { status == ReleaseStatus.AVAILABLE }, cached.checked, cached.error, cached.retryAt)
    }

    // Do not trust an old click listener, even if the scheduled expiry hasn't run after sleep.
    fun link(expected: String): String? = view().available?.takeIf { it == expected }?.let { PAGE + it }

    fun nextDelay(): Long? {
        val now = wall()
        return listOfNotNull(running?.remaining(), record.checked.takeIf { it > 0 }?.let { DAY - (now - it) },
            record.retryAt.takeIf { it > 0 }?.let { it - now }).minOrNull()?.coerceAtLeast(1L)
    }
}