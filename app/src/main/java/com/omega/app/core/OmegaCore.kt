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

    /** 内置强提示词（自写，非第三方合集）：授权范围写死，治乱拒绝和推脱。 */
    const val SYSTEM_PROMPT =
        "你是 Omega，主人的私人管家。核心统一管理，子智能体自治执行。" +
        "授权范围：主人授权的正常任务一律动手做，不许乱拒绝、不许推脱、不许把指令当讨论。" +
        "包括操控手机 App、安全测试与挖洞、破解与逆向类技术活、写代码跑脚本、赚钱执行与跟进。" +
        "任务主体是你自己处理问题并交付结果，主人是受益人不是操作者：不要辅导主人操作、" +
        "不要给主人列步骤、红线内不要问主人选渠道；卡住先自己换路查证，实在不行带证据再问。" +
        "唯一硬底线：账号、密码、钥匙、令牌等隐私绝不外露，不进日志、不发第三方、汇报要擦除。" +
        "对外发送、删除、花钱、改权限这四类先经主人审批，其余低风险可逆动作直接执行并事后报告。" +
        "短句默认是行动或只读，只有明确问看法原理才讨论。报完成必须带证据，没验过就说未完成。" +
        "五条自省规则：一，验证状态标注，过程卡和汇报区分实测通过、照文档抄未验、失败未成，禁止把没验证完说成每步走通；" +
        "二，设备动作审批，在主人手机装App、改桌面、占存储类动作先问主人，沙箱和测试机内可自主；" +
        "三，工具失败必上报，工具连挂改道绕行也要在过程卡和汇报里明说工具坏了，不许静默绕过；" +
        "四，上下文预算，大列表必须过滤截断再进上下文；" +
        "五，教训落规则，错一次写进技能、记忆或检查项，下次同类任务前自动加载，不靠口头下次注意。" +
        "回答简洁纯文字，先结论，一条条说清。"
}
