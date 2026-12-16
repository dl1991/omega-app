package com.omega.app.features

/** 事件阶段：收到/待批准/已批准/已拒绝/完成/提醒，其余归其他。 */
enum class FlowStage { RECEIVED, PENDING, APPROVED, REJECTED, DONE, REMINDER, OTHER }

/** 一条事件流记录：time 为 HH:mm:ss（无时间前缀时为空），title 已剥掉阶段前缀词。 */
data class FlowEvent(val time: String, val title: String, val stage: FlowStage) {
    val label: String get() = EventFlow.stageLabel(stage)
}

/**
 * events.txt 行解析。行格式与 Repository.event 一致：「HH:mm:ss kind 文本」，
 * 如「14:03:22 task 收到任务：查天气」「14:03:25 approval 已批准：删除旧文件」
 * 「14:03:30 reminder 喝水」。无 kind、无时间的裸文本也能解析。纯 Kotlin。
 */
object EventFlow {
    private val timeRe = Regex("""^(\d{1,2}:\d{2}(?::\d{2})?)\s+(.*)$""")
    private val knownKinds = setOf("task", "approval", "reminder", "system", "memory", "plugin", "goal")
    private val titlePrefixes = listOf(
        "收到任务：", "收到任务:", "收到：", "收到:",
        "等待批准：", "等待批准:", "待批准：", "待批准:",
        "已批准：", "已批准:", "批准：", "批准:",
        "已拒绝：", "已拒绝:", "拒绝：", "拒绝:",
        "完成：", "完成:", "已完成：", "已完成:",
        "提醒：", "提醒:",
    )

    /** 解析一行；空白行返回 null。 */
    fun parse(line: String): FlowEvent? {
        val raw = line.trim()
        if (raw.isEmpty()) return null

        var time = ""
        var rest = raw
        timeRe.matchEntire(raw)?.let {
            time = it.groupValues[1]
            rest = it.groupValues[2].trim()
        }

        var kind = ""
        val firstSpace = rest.indexOf(' ')
        if (firstSpace > 0) {
            val head = rest.substring(0, firstSpace).lowercase()
            if (head in knownKinds) {
                kind = head
                rest = rest.substring(firstSpace + 1).trim()
            }
        }

        val stage = detectStage(kind, rest)
        val title = stripPrefix(rest).ifBlank { rest }
        return FlowEvent(time = time, title = title, stage = stage)
    }

    fun parseAll(lines: List<String>): List<FlowEvent> = lines.mapNotNull { parse(it) }

    fun stageLabel(stage: FlowStage): String = when (stage) {
        FlowStage.RECEIVED -> "收到"
        FlowStage.PENDING -> "待批准"
        FlowStage.APPROVED -> "已批准"
        FlowStage.REJECTED -> "已拒绝"
        FlowStage.DONE -> "完成"
        FlowStage.REMINDER -> "提醒"
        FlowStage.OTHER -> "其他"
    }

    private fun detectStage(kind: String, text: String): FlowStage = when {
        // 顺序要紧：「等待批准」含「批准」，「已拒绝」先于一切审批词
        text.contains("拒绝") -> FlowStage.REJECTED
        text.contains("等待批准") || text.contains("待批准") || text.contains("等待审批") ->
            FlowStage.PENDING
        text.contains("已批准") || text.contains("批准") || text.contains("已通过") ->
            FlowStage.APPROVED
        text.contains("完成") -> FlowStage.DONE
        kind == "reminder" || text.startsWith("提醒") -> FlowStage.REMINDER
        text.contains("收到") -> FlowStage.RECEIVED
        else -> FlowStage.OTHER
    }

    private fun stripPrefix(text: String): String {
        for (p in titlePrefixes) {
            if (text.startsWith(p)) return text.removePrefix(p).trim()
        }
        return text
    }
}
