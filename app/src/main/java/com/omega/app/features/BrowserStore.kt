package com.omega.app.features

import java.io.File
import java.net.URI
import java.net.URLEncoder
import java.util.Base64

/** 一条书签或历史记录。[url] 存的是已规范化的地址。 */
data class BrowserEntry(val title: String, val url: String, val atMillis: Long)

/**
 * 浏览器书签/历史存储：纯 Kotlin，只依赖 [File]。
 *
 * 落盘格式（bookmarks.txt / history.txt，一行一条，最新在前）：
 *   Base64(title) \t Base64(url) \t atMillis
 * 标题和地址都 Base64，避免标题里的制表符/换行冲坏格式；坏行读取时跳过。
 *
 * 书签按规范化地址去重（重复添加更新标题和时间并移到最前）；
 * 历史同样按地址去重并置顶，最多保留 [MAX_HISTORY] 条。
 */
class BrowserStore(private val dir: File) {

    init { dir.mkdirs() }

    private val bookmarksFile get() = File(dir, "bookmarks.txt")
    private val historyFile get() = File(dir, "history.txt")

    // ---- 书签 ----

    /** 添加书签；地址为空/无法规范化时返回 null，不落盘。标题为空时用主机名兜底。 */
    fun addBookmark(title: String, url: String, atMillis: Long = System.currentTimeMillis()): BrowserEntry? {
        val entry = makeEntry(title, url, atMillis) ?: return null
        val rest = listBookmarks().filterNot { it.url == entry.url }
        writeEntries(bookmarksFile, listOf(entry) + rest)
        return entry
    }

    fun listBookmarks(): List<BrowserEntry> = readEntries(bookmarksFile)

    /** 按地址删书签（传入地址会先规范化再比对），删到了返回 true。 */
    fun removeBookmark(url: String): Boolean {
        val target = normalizeUrl(url)
        val before = listBookmarks()
        val after = before.filterNot { it.url == target }
        if (after.size == before.size) return false
        writeEntries(bookmarksFile, after)
        return true
    }

    fun isBookmarked(url: String): Boolean {
        val target = normalizeUrl(url)
        return target.isNotEmpty() && listBookmarks().any { it.url == target }
    }

    // ---- 历史 ----

    /** 记一条访问历史；地址为空/无法规范化时返回 null，不落盘。 */
    fun addHistory(title: String, url: String, atMillis: Long = System.currentTimeMillis()): BrowserEntry? {
        val entry = makeEntry(title, url, atMillis) ?: return null
        val rest = listHistory(Int.MAX_VALUE).filterNot { it.url == entry.url }
        writeEntries(historyFile, (listOf(entry) + rest).take(MAX_HISTORY))
        return entry
    }

    /** 历史列表，最新在前，最多返回 [limit] 条。 */
    fun listHistory(limit: Int = 100): List<BrowserEntry> =
        readEntries(historyFile).take(limit.coerceAtLeast(0))

    fun clearHistory() { writeEntries(historyFile, emptyList()) }

    // ---- 内部 ----

    private fun makeEntry(title: String, url: String, atMillis: Long): BrowserEntry? {
        val normalized = normalizeUrl(url)
        if (normalized.isEmpty()) return null
        val cleanTitle = title.trim().ifBlank { hostOf(normalized) ?: normalized }
        return BrowserEntry(cleanTitle, normalized, atMillis)
    }

    private fun readEntries(file: File): List<BrowserEntry> {
        if (!file.exists()) return emptyList()
        return runCatching { file.readLines(Charsets.UTF_8) }.getOrDefault(emptyList())
            .mapNotNull { line ->
                val p = line.split("\t")
                if (p.size < 3) return@mapNotNull null
                runCatching {
                    BrowserEntry(dec(p[0]), dec(p[1]), p[2].toLongOrNull() ?: 0L)
                }.getOrNull()?.takeIf { it.url.isNotBlank() }
            }
            .sortedByDescending { it.atMillis }
    }

    private fun writeEntries(file: File, entries: List<BrowserEntry>) {
        dir.mkdirs()
        val body = entries.joinToString("\n") { "${enc(it.title)}\t${enc(it.url)}\t${it.atMillis}" }
        val tmp = File(dir, file.name + ".tmp")
        tmp.writeText(if (body.isEmpty()) "" else body + "\n", Charsets.UTF_8)
        if (!tmp.renameTo(file)) { // 跨文件系统等情况下 rename 会失败，退回直写
            file.writeText(tmp.readText(Charsets.UTF_8), Charsets.UTF_8)
            tmp.delete()
        }
    }

    private fun enc(s: String): String =
        Base64.getEncoder().encodeToString(s.toByteArray(Charsets.UTF_8))

    private fun dec(s: String): String =
        String(Base64.getDecoder().decode(s), Charsets.UTF_8)

    companion object {
        const val MAX_HISTORY = 500

        /**
         * 把用户输入规范化成可打开的地址：
         * - 已有 http/https 协议：协议和主机名转小写，去掉默认端口，路径/查询原样保留
         * - 以 // 开头：补 https:
         * - localhost / 127.0.0.1（含端口）：补 http://（本机服务多半没证书）
         * - 像域名/IP（含端口、路径）：补 https://
         * - 其余（带空格、没点号的词）：当搜索词，拼 DuckDuckGo 搜索地址
         * - 空输入返回空串
         */
        fun normalizeUrl(input: String): String {
            var s = input.trim().trim('"', '\'', '<', '>')
            if (s.isEmpty()) return ""
            if (s.any { it.isWhitespace() }) return searchUrl(s)

            val lower = s.lowercase()
            when {
                lower.startsWith("http://") || lower.startsWith("https://") -> Unit
                s.startsWith("//") -> s = "https:$s"
                isLocalHost(s) -> s = "http://$s"
                looksLikeHost(s) -> s = "https://$s"
                else -> return searchUrl(s)
            }
            return tidy(s)
        }

        fun cleanDisplayUrl(url: String): String {
            val uri = runCatching { URI(url) }.getOrNull() ?: return url.take(80)
            val host = uri.host ?: return url.take(80)
            val path = uri.rawPath.orEmpty().takeIf { it != "/" } ?: ""
            return host + path
        }
        private fun searchUrl(query: String): String =
            "https://duckduckgo.com/?q=" + URLEncoder.encode(query.trim(), "UTF-8")

        private fun isLocalHost(s: String): Boolean {
            val host = s.substringBefore('/').substringBefore('?').substringBefore('#')
                .substringBefore(':').lowercase()
            return host == "localhost" || host == "127.0.0.1" || host == "[::1]"
        }

        /** 主机部分含点号、或带端口、或是 IPv4，才当地址；否则当搜索词。 */
        private fun looksLikeHost(s: String): Boolean {
            val authority = s.substringBefore('/').substringBefore('?').substringBefore('#')
            if (authority.isEmpty() || authority.contains('@')) return authority.contains('.')
            val host = authority.substringBefore(':')
            if (host.isEmpty()) return false
            val port = authority.substringAfter(':', "")
            if (port.isNotEmpty() && port.toIntOrNull() == null) return false
            if (host.all { it.isDigit() || it == '.' }) { // IPv4
                val parts = host.split('.')
                return parts.size == 4 && parts.all { (it.toIntOrNull() ?: -1) in 0..255 }
            }
            return host.contains('.') && !host.startsWith('.') && !host.endsWith('.') &&
                host.all { it.isLetterOrDigit() || it == '-' || it == '.' || it == '_' }
        }

        /** 协议/主机小写、去默认端口；解析失败就原样返回（至少协议已补上）。 */
        private fun tidy(url: String): String {
            val uri = runCatching { URI(url) }.getOrNull() ?: return url
            val scheme = uri.scheme?.lowercase() ?: return url
            val host = uri.host?.lowercase() ?: return url
            val port = uri.port
            val keepPort = port != -1 &&
                !(scheme == "https" && port == 443) &&
                !(scheme == "http" && port == 80)
            return buildString {
                append(scheme).append("://")
                uri.rawUserInfo?.let { append(it).append('@') }
                append(if (host.contains(':')) "[$host]" else host) // IPv6 主机加方括号
                if (keepPort) append(':').append(port)
                append(uri.rawPath.orEmpty())
                uri.rawQuery?.let { append('?').append(it) }
                uri.rawFragment?.let { append('#').append(it) }
            }
        }

        private fun hostOf(url: String): String? =
            runCatching { URI(url).host }.getOrNull()?.takeIf { it.isNotBlank() }
    }
}
