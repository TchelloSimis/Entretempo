package com.tchellosimis.entretempo

import java.io.ByteArrayInputStream
import java.io.InputStream
import java.net.SocketTimeoutException
import java.net.URL
import java.net.UnknownHostException
import java.security.cert.Certificate
import javax.net.ssl.HttpsURLConnection

private const val api = "https://api.github.com/repos/TchelloSimis/Entretempo/releases/latest"
private const val page = "https://github.com/TchelloSimis/Entretempo/releases/tag/"
private const val start = 1_800_000_000_000L
private const val minute = 60_000L
private const val day = 24 * 60 * minute

private fun release(tag: String = "v0.23", target: String = page + tag) =
    """{"tag_name":"$tag","draft":false,"prerelease":false,"html_url":"$target",
        "url":"https://api.github.com/repos/TchelloSimis/Entretempo/releases/123",
        "assets":[{"name":"Entretempo.apk","browser_download_url":"https://invalid.example/"}],
        "body":"Novidades: \"versão\".\n{}","notes":[null,-2.15e+2,true]}"""

// No socket: replace URL.openConnection only. Exercise the actual GET policy, stream and decoder.
private class Reply(val code: Int, body: String) : HttpsURLConnection(URL(api)) {
    val fields = sortedMapOf(String.CASE_INSENSITIVE_ORDER, "Content-Type" to "application/json; charset=utf-8")
    var input: InputStream = ByteArrayInputStream(body.toByteArray())
    var reads = 0
    var closed = false
    override fun getHeaderField(name: String?) = name?.let { fields[it] }
    override fun getInputStream() = input.also { check(code == 200); reads++ }
    override fun getErrorStream() = input.also { check(code == 404); reads++ }
    override fun getResponseCode() = code
    override fun disconnect() { closed = true }
    override fun usingProxy() = false
    override fun connect() = error("No network")
    override fun getCipherSuite() = "fixture"
    override fun getLocalCertificates(): Array<Certificate>? = null
    override fun getServerCertificates() = emptyArray<Certificate>()

    fun fetch(active: () -> Boolean = { true }): ReleaseReply {
        val result = ReleaseFeed.fetch(active, { start }) { target ->
            check(target.toExternalForm() == api)
            this
        }
        check(closed && !instanceFollowRedirects && !useCaches && !doOutput)
        check(requestMethod == "GET" && connectTimeout in 1..5000 && readTimeout in 1..6000)
        check(requestProperties == mapOf(
            "User-Agent" to listOf("Entretempo"), "Accept" to listOf("application/vnd.github+json"),
            "Accept-Encoding" to listOf("identity"), "X-GitHub-Api-Version" to listOf("2026-03-10"),
        ))
        return result
    }
}

private fun wire() {
    val valid = release()
    check(Reply(200, valid).fetch() == ReleaseReply("v0.23"))
    check(Reply(200, valid.replace("/", "\\/")).fetch().tag == "v0.23")
    val invalid = listOf(
        "[$valid]", "$valid{}", "$valid\u0000", valid.dropLast(1), "{}", "/*comment*/$valid",
        valid.replace("\"draft\"", "draft"), valid.replace("false", "FALSE"),
        valid.replace("false", "\"false\""), valid.replace("false", "0"),
        valid.replace("\"draft\":false,", ""), valid.replace("\"prerelease\":false,", ""),
        valid.replaceFirst("false", "true"), valid.replace("prerelease\":false", "prerelease\":true"),
        valid.replaceFirst("\"v0.23\"", "null"), valid.replace("html_url", "download"),
        valid.replace("\"draft\"", "\"dr\\u0061ft\":true,\"draft\""),
        valid.replace("/releases/123", "/releases/123?next=x"),
        valid.replace("[null,-2.15e+2,true]", "[true,]"),
        valid.replace("[null,-2.15e+2,true]", "[".repeat(1000) + "]".repeat(1000)),
    ) + listOf("0.23", "v0", "v0.23.1.2", "v01.23", "v0.03", "v0.23.00", "v0.-1", "v0.2e1",
        "v0.23-beta", "v0.23+foo", "V0.23", "v0.23/..", " v0.23", "v0.23 ", "v0.٢٣",
        "v0.9999999999999999999").map { release(it) } + listOf(
        page + "v0.24", page + "v0.23#notes", page + "v0.23?x", page + "v0.23/",
        page.replace("https:", "http:") + "v0.23", page.replace(".com", ".com.invalid") + "v0.23",
        page.replace("Entretempo", "Other") + "v0.23", page.replace(".com", ".com@evil.invalid") + "v0.23",
    ).map { release(target = it) }
    invalid.forEachIndexed { i, body ->
        check(Reply(200, body).fetch().error == ReleaseError.INVALID) { "bad document $i" }
    }
    val missing = Reply(404, """{"message":"Not Found","status":"404"}""").fetch()
    check(missing.error == ReleaseError.UNAVAILABLE)
    check(Reply(404, "<html>proxy</html>").fetch().error != null)
    for (code in listOf(204, 301, 302, 307, 308, 401, 500)) {
        val redirect = Reply(code, valid).apply { fields["Location"] = "https://invalid.example/" }
        check(redirect.fetch().error != null && redirect.reads == 0)
    }
    for ((name, value) in listOf("Content-Type" to "text/html", "Content-Encoding" to "gzip",
        "Content-Length" to "999999999999", "Content-Length" to "1")) {
        check(Reply(200, valid).apply { fields[name] = value }.fetch().error == ReleaseError.INVALID)
    }
    val edge = valid + " ".repeat(ReleaseFeed.MAX_BYTES - valid.toByteArray().size)
    check(Reply(200, edge).fetch().tag == "v0.23")
    check(Reply(200, edge + " ").fetch().error == ReleaseError.INVALID)
    val badUtf = Reply(200, valid).apply {
        input = ByteArrayInputStream(valid.toByteArray().also { it[valid.indexOf("Novidades")] = -1 })
    }
    check(badUtf.fetch().error == ReleaseError.INVALID)
    val slow = Reply(200, valid)
    check(slow.fetch { slow.reads == 0 }.error == ReleaseError.TIMEOUT)
    check(ReleaseFeed.fetch({ true }) { throw SocketTimeoutException() }.error == ReleaseError.TIMEOUT)
    check(ReleaseFeed.fetch({ true }) { throw UnknownHostException() }.error == ReleaseError.OFFLINE)
    check(ReleaseFeed.fetch({ false }) { error("revoked before opening") }.error == ReleaseError.TIMEOUT)
    println("PASS GitHub GET offline, ${invalid.size} documentos rejeitados, HTTP, UTF-8, limites e prazo")
}

private fun versions() {
    val cases = listOf(
        Triple("0.22", "v0.23", true), Triple("0.9", "v0.10", true), Triple("0.23", "v0.22.9", false),
        Triple("0.23", "v0.23.0", false), Triple("0.23.0", "v0.23", false), Triple("0.23", "v0.23.1", true),
        Triple("1.9.10", "v1.9.9", false), Triple("2.10.0", "v10.0", true), Triple("0.23", "v0.23", false),
    )
    for ((version, tag, newer) in cases) {
        val checks = ReleaseChecks(version, ReleaseRecord(), { start }, { 0L })
        checks.finish(checkNotNull(checks.begin()), Reply(200, release(tag)).fetch())
        val view = checks.view()
        check(view.status == if (newer) ReleaseStatus.AVAILABLE else ReleaseStatus.CURRENT)
        check(view.available == if (newer) tag else null)
        check(checks.link(tag) == if (newer) page + tag else null)
        check(checks.link("v0.99") == null)
    }
    val bad = ReleaseChecks("0.22-beta", ReleaseRecord(), { start }, { 0L })
    check(bad.view().status == ReleaseStatus.BAD_VERSION && bad.begin(true) == null)
    println("PASS ${cases.size} comparações numéricas e versão instalada inválida")
}

private fun lifecycle() {
    var now = start
    var elapsed = 1L
    fun session(record: ReleaseRecord = ReleaseRecord(), version: String = "0.22") =
        ReleaseChecks(version, record, { now }, { elapsed })
    fun restart(c: ReleaseChecks) = session(ReleaseRecord.restore(c.record.automatic, c.record.encode()))
    var c = session()
    check(c.view().status == ReleaseStatus.UNKNOWN && c.view().automatic)
    val first = checkNotNull(c.begin())
    check(c.view().busy && c.begin() == null && c.begin(true) == null)
    var closed = 0
    first.bind { closed++ }
    c.automatic(false)
    check(closed == 1)
    check(!first.active() && !c.view().busy && restart(c).begin() == null)
    c.automatic(true)
    val second = checkNotNull(c.begin())
    c.finish(first, ReleaseReply("v7.0"))
    check(c.view().busy && c.view().available == null)
    c.finish(second, ReleaseReply("v0.23"))
    check(c.begin() == null && c.link("v0.23") == page + "v0.23")
    check(session(c.record, "0.23").link("v0.23") == null)
    c.automatic(false)
    c = restart(c)
    check(!c.view().automatic && c.begin() == null)
    val manual = checkNotNull(c.begin(true))
    c.automatic(true)
    c.automatic(false)
    check(manual.active() && c.view().busy) { "manual search cancelled by automatic preference" }
    c.finish(manual, ReleaseReply(error = ReleaseError.OFFLINE))
    c = restart(c)
    check(c.view().error == ReleaseError.OFFLINE && c.view().available == "v0.23")
    check(c.link("v0.23") == page + "v0.23" && c.begin(true) == null)
    now += minute
    check(c.begin() == null)
    c.automatic(true)
    check(c.begin() == null) // recent error survives relaunch
    now = start + day - 1
    check(c.link("v0.23") != null)
    now++ // wall time passed during deep sleep; no scheduler callback
    check(c.link("v0.23") == null && c.view().status == ReleaseStatus.UNKNOWN)
    check(c.view().error == ReleaseError.OFFLINE && c.view().available == null)
    c.finish(checkNotNull(c.begin()), ReleaseReply())
    check(restart(c).view().status == ReleaseStatus.UNKNOWN && c.view().error == ReleaseError.UNAVAILABLE)
    c.finish(checkNotNull(c.begin(true)), ReleaseReply("v0.24"))
    now += minute
    check(c.view().available == "v0.24")
    c.finish(checkNotNull(c.begin(true)), ReleaseReply())
    check(c.link("v0.24") == page+"v0.24" && c.view().error == ReleaseError.UNAVAILABLE)
    now += 15 * minute
    val late = checkNotNull(c.begin())
    late.bind { closed++ }
    elapsed += 15_000
    check(!late.active() && c.view().error == ReleaseError.TIMEOUT && !c.view().busy)
    check(closed == 2)
    c.finish(late, ReleaseReply("v9.1"))
    check(c.link("v9.1") == null)
    now += 5 * minute
    c.finish(checkNotNull(c.begin()), ReleaseReply("v1.0"))
    val saved = c.record
    now--
    check(c.link("v1.0") == null && c.begin() != null) // backward clock
    now++
    check(c.view().available == null)
    for (broken in listOf("{}", "not JSON", saved.encode().replace("v1.0", "v1.0-rc"),
        saved.encode().replace("Entretempo", "Other"))) {
        val copy = session(ReleaseRecord.restore(false, broken))
        check(copy.view().status == ReleaseStatus.UNKNOWN && copy.begin() == null)
    }
    println("PASS partida, concorrência, revogação, manual, persistência, falha, 404, expiração e relógios")
}

private fun limits() {
    var now = start
    val limited = Reply(429, "").apply { fields["Retry-After"] = "120" }.fetch()
    check(limited.error == ReleaseError.LIMIT && limited.waitMillis == 2 * minute)
    check(Reply(403, "").fetch().waitMillis >= minute)
    check(Reply(403, "").apply { fields["Retry-After"] = "99999999" }.fetch().waitMillis == day)
    val emptyQuota = Reply(200, release()).apply {
        fields["X-RateLimit-Remaining"] = "0"
        fields["X-RateLimit-Reset"] = (start / 1000 + 3600).toString()
    }.fetch()
    check(emptyQuota.tag == "v0.23" && emptyQuota.waitMillis == 60 * minute)
    val c = ReleaseChecks("0.22", ReleaseRecord(), { now }, { 0L })
    c.finish(checkNotNull(c.begin()), emptyQuota)
    val restored = ReleaseChecks("0.22", ReleaseRecord.restore(true, c.record.encode()), { now }, { 0L })
    now += 60 * minute - 1
    check(restored.begin() == null && restored.begin(true) == null && restored.link("v0.23") != null)
    now++
    restored.finish(checkNotNull(restored.begin(true)), limited)
    check(restored.view().available == "v0.23" && restored.view().error == ReleaseError.LIMIT)
    now += 2 * minute
    check(restored.begin(true) != null)
    println("PASS limites do GitHub, espera persistente e esgotamento de cota no sucesso")
}

fun main() {
    wire()
    versions()
    lifecycle()
    limits()
}