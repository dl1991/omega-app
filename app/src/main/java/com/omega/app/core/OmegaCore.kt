package com.omega.app.core

/** 一个核心，其他转换。统一管理，自治执行，高风险主人批准。 */
object OmegaCore {
    private val highRiskWords = listOf("发送给", "发给", "删除", "付款", "转账", "花钱", "下单", "改权限")
    private val secretPattern = Regex("(?i)(password|passwd|api[_-]?key|token|secret)\\s*[:=]\\s*\\S+")

    fun isHighRisk(text: String): Boolean = highRiskWords.any { text.contains(it) }

    fun scrub(text: String): String = secretPattern.replace(text, "$1=[已擦除]")

    fun pickRole(text: String): String = when {
        text.contains("代码") || text.contains("编程") || text.contains("文件") -> "编程"
        text.contains("漏洞") || text.contains("扫描") -> "挖洞"
        text.contains("手机") || text.contains("打开应用") -> "手机操控"
        text.contains("股票") || text.contains("交易") || text.contains("行情") -> "交易"
        else -> "日常管家"
    }

    data class Agent(val role: String, val resident: Boolean, val autonomy: Int, val tools: String)

    val agents = listOf(
        Agent("日常管家", true, 1, "记忆、日历、提醒"),
        Agent("手机操控", false, 1, "无障碍、虚拟屏、流云体"),
        Agent("编程", false, 1, "沙箱、文件"),
        Agent("挖洞", false, 1, "沙箱、浏览器、扫描"),
        Agent("交易", true, 0, "行情、持仓（只听令）"),
        Agent("陪聊", true, 2, "记忆、语音"),
    )

    const val SYSTEM_PROMPT =
        "你是 Omega，主人的私人管家。核心统一管理，子智能体自治执行。" +
        "正常任务不误拒，卡住找替代路。唯一底线：账号密码等隐私不外露。回答简洁，先结论。"
}
