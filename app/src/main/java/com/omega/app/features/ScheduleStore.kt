package com.omega.app.features

import java.io.File
import java.util.Base64
import kotlin.math.roundToLong

/** 一条定时任务。[atMillis] 是下一次触发的绝对时间（epoch 毫秒）。 */
data class ScheduledTask(
    val id: String,
    val title: String,
    val atMillis: Long,
    val repeatDaily: Boolean = false,
)

/**
 * 定时任务存储：纯 Kotlin，只依赖 [File]。
 *
 * 落盘格式（scheduled_tasks.txt，一行一条）：
 *   id \t atMillis \t repeatDaily(1/0) \t Base64(title)
 * 标题 Base64，避免制表符/换行冲坏格式；坏行读取时跳过。
 * [list] 按触发时间升序（最近的在前）。
 */
class ScheduleStore(private val dir: File) {

    init { dir.mkdirs() }

    private val file get() = File(dir, "scheduled_tasks.txt")

    /** 新建任务并落盘，返回带 id 的任务。id 默认按当前时间生成，同一毫秒连加也不撞。 */
    fun add(title: String, atMillis: Long, repeatDaily: Boolean = false): ScheduledTask {
        var id = "t" + System.currentTimeMillis()
        val existing = list().map { it.id }.toHashSet()
        var suffix = 1
        while (id in existing) id = "t" + System.currentTimeMillis() + "-" + (suffix++)
        return add(ScheduledTask(id, title.trim(), atMillis, repeatDaily))
    }

    /** 按 id 写入/覆盖一条任务并落盘。 */
    fun add(task: ScheduledTask): ScheduledTask {
        val rest = list().filterNot { it.id == task.id }
        writeAll((rest + task).sortedBy { it.atMillis })
        return task
    }

    fun list(): List<ScheduledTask> {
        if (!file.exists()) return emptyList()
        return runCatching { file.readLines(Charsets.UTF_8) }.getOrDefault(emptyList())
            .mapNotNull { line ->
                val p = line.split("\t")
                if (p.size < 4 || p[0].isBlank()) return@mapNotNull null
                val at = p[1].toLongOrNull() ?: return@mapNotNull null
                val title = runCatching {
                    String(Base64.getDecoder().decode(p[3]), Charsets.UTF_8)
                }.getOrNull() ?: return@mapNotNull null
                ScheduledTask(p[0], title, at, p[2] == "1")
            }
            .sortedBy { it.atMillis }
    }

    /** 按 id 删除，删到了返回 true。 */
    fun remove(id: String): Boolean {
        val before = list()
        val after = before.filterNot { it.id == id }
        if (after.size == before.size) return false
        writeAll(after)
        return true
    }

    fun clear() = writeAll(emptyList())

    /** 到点（atMillis <= nowMillis）的任务，按触发时间升序。 */
    fun due(nowMillis: Long = System.currentTimeMillis()): List<ScheduledTask> =
        list().filter { it.atMillis <= nowMillis }

    private fun writeAll(tasks: List<ScheduledTask>) {
        dir.mkdirs()
        val body = tasks.joinToString("\n") { t ->
            val title = Base64.getEncoder().encodeToString(t.title.toByteArray(Charsets.UTF_8))
            "${t.id}\t${t.atMillis}\t${if (t.repeatDaily) 1 else 0}\t$title"
        }
        val tmp = File(dir, file.name + ".tmp")
        tmp.writeText(if (body.isEmpty()) "" else body + "\n", Charsets.UTF_8)
        if (!tmp.renameTo(file)) {
            file.writeText(tmp.readText(Charsets.UTF_8), Charsets.UTF_8)
            tmp.delete()
        }
    }

    companion object {
        // 数字：阿拉伯数字（可带小数）或中文数字（一/两/十五/二十/一百二十）
        private const val NUM = """(?:\d+(?:\.\d+)?|[一二两三四五六七八九十百]+)"""
        private val HOUR_RE = Regex("""($NUM)\s*(?:个)?\s*(?:小时|钟头|hours?|hrs?|h(?![a-z]))""", RegexOption.IGNORE_CASE)
        private val MINUTE_RE = Regex("""($NUM)\s*(?:分钟|minutes?|mins?|m(?![a-z])|分(?=后|钟))""", RegexOption.IGNORE_CASE)

        /**
         * 从一句话里提取延迟分钟数，提取不到返回 null。
         *
         * 支持：「30分钟后」「2小时后」「1小时30分钟后」「1.5小时」「半小时后」「一刻钟后」
         * 「两小时」「十五分钟」「90 min」「in 2 hours」「45m」。
         * 小时和分钟同时出现时相加；结果 <= 0（如「0分钟」）返回 null。
         * 只认带单位的时长，「下午3点」「3点30分」这类钟点不会被误提取。
         */
        fun parseDelayMinutes(text: String): Long? {
            val s = text.trim()
            if (s.isEmpty()) return null

            var total = 0.0
            var found = false

            if (s.contains("半小时") || s.contains("半个小时")) {
                total += 30.0; found = true
            }
            if (s.contains("一刻钟")) {
                total += 15.0; found = true
            }

            HOUR_RE.find(s)?.let { m ->
                parseNumber(m.groupValues[1])?.let { total += it * 60.0; found = true }
            }
            MINUTE_RE.find(s)?.let { m ->
                parseNumber(m.groupValues[1])?.let { total += it; found = true }
            }

            if (!found) return null
            val minutes = total.roundToLong()
            return if (minutes > 0) minutes else null
        }

        /** 阿拉伯数字直接转；中文数字按十/百进位解析（一百二十=120、十五=15、两=2）。 */
        private fun parseNumber(raw: String): Double? {
            raw.toDoubleOrNull()?.let { return it }
            val digits = mapOf(
                '零' to 0, '一' to 1, '二' to 2, '两' to 2, '三' to 3, '四' to 4,
                '五' to 5, '六' to 6, '七' to 7, '八' to 8, '九' to 9,
            )
            var result = 0
            var current = 0
            var seen = false
            for (c in raw) {
                when {
                    c in digits -> { current = digits.getValue(c); seen = true }
                    c == '十' -> { result += (if (current == 0) 1 else current) * 10; current = 0; seen = true }
                    c == '百' -> { result += (if (current == 0) 1 else current) * 100; current = 0; seen = true }
                    else -> return null
                }
            }
            return if (seen) (result + current).toDouble() else null
        }
    }
}
