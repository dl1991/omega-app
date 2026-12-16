package com.omega.app.data

import java.io.File
import java.util.Base64

data class ChatSession(val id: String, val title: String, val updatedAt: Long,
                       val messages: List<Pair<String, String>>)

/** 多会话存储：data home/sessions/<id>.txt，标题与消息 Base64，避免分隔符冲突。 */
class SessionStore(private val dir: File) {
    init { dir.mkdirs() }
    private fun enc(s: String) = Base64.getEncoder().encodeToString(s.toByteArray(Charsets.UTF_8))
    private fun dec(s: String) = String(Base64.getDecoder().decode(s), Charsets.UTF_8)
    private fun file(id: String) = File(dir, "$id.txt")

    fun list(): List<ChatSession> = (dir.listFiles { f -> f.extension == "txt" } ?: emptyArray())
        .mapNotNull { runCatching { load(it.nameWithoutExtension) }.getOrNull() }
        .sortedByDescending { it.updatedAt }

    fun load(id: String): ChatSession? {
        val f = file(id); if (!f.exists()) return null
        val lines = f.readLines(); if (lines.size < 2) return null
        val msgs = lines.drop(2).filter { it.isNotBlank() }.map {
            val p = it.split("\t", limit = 2); dec(p[0]) to dec(p.getOrElse(1) { "" })
        }
        return ChatSession(id, dec(lines[0]), lines[1].toLongOrNull() ?: 0L, msgs)
    }

    fun save(s: ChatSession) {
        val body = buildString {
            appendLine(enc(s.title)); appendLine(s.updatedAt.toString())
            s.messages.forEach { appendLine(enc(it.first) + "\t" + enc(it.second)) }
        }
        val tmp = File(dir, s.id + ".tmp"); tmp.writeText(body)
        tmp.renameTo(file(s.id))
    }

    fun create(title: String = "新会话"): ChatSession {
        val s = ChatSession("s" + System.currentTimeMillis() + "-" + (1000..9999).random(), title, System.currentTimeMillis(), emptyList())
        save(s); return s
    }

    fun delete(id: String) { file(id).delete() }

    fun rename(id: String, title: String) {
        load(id)?.let { save(it.copy(title = title.ifBlank { "新会话" }, updatedAt = System.currentTimeMillis())) }
    }

    fun search(query: String): List<ChatSession> {
        val q = query.trim(); if (q.isEmpty()) return list()
        return list().filter { it.title.contains(q, true) || it.messages.any { m -> m.second.contains(q, true) } }
    }
}
