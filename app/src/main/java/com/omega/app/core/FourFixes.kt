package com.omega.app.core

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * 四件修复的纯逻辑层（2026-12-21 主人令）：意图门偏向行动、手机操控判定、
 * 虚拟屏过程卡三态状态机、工具闸门、跟进换路、完成验证。
 * 不依赖 Android 类，JVM 单测可直接跑；UI/无障碍服务只做接线。
 */

// ---------- 1. 意图门：偏向行动，短句默认动手 ----------

enum class IntentKind { ACT, READ, DISCUSS, STOP }

data class IntentDecision(
    val kind: IntentKind,
    val label: String,
    val reason: String,
    val phoneTask: Boolean,
)

object IntentGate {
    private val stopWords = listOf(
        "别做了", "不要做了", "不用做了", "不用了", "取消", "算了停", "停下", "停一下",
        "先停", "快停", "停吧", "别动了", "停止任务", "停掉",
    )
    private val greetings = listOf(
        "你好", "您好", "早上好", "晚上好", "谢谢", "多谢", "哈哈", "嗯嗯", "在吗", "辛苦了",
    )
    private val discussWords = listOf(
        "你觉得", "怎么看", "为什么", "原理", "聊聊", "讨论", "什么意思", "看法", "意见",
        "讲讲道理", "分析一下原因",
    )
    // 行动动词：单字动词用带宾语的搭配，避免“屏幕上写了什么”这类读句误判行动。
    private val actWords = listOf(
        "打开", "点击", "点一下", "点开", "输入", "发送", "发给", "发个消息", "发条消息",
        "运行", "记住", "提醒我", "整理", "写一下", "写个", "写封", "写下来", "写出来",
        "做一下", "做个", "帮我做", "搞", "弄", "修一下", "修好", "帮我修", "找一下",
        "找找", "帮我找", "处理", "安装", "下载", "删除", "删掉", "改一下", "改成",
        "开启", "关闭", "关掉", "启动", "进入", "返回桌面", "滑动", "滚动", "截图",
        "查一下并处理", "接着做", "继续做", "接着搞", "继续搞",
        // 主人授权技术活不推脱：安全测试/破解类/赚钱执行一律按行动
        "扫描", "扫一下", "破解", "逆向", "反编译", "脱壳", "渗透", "挖洞", "赚钱",
        "爬虫", "抓数据", "抓取", "hook", "注入测试", "绕过", "提权",
    )
    private val readWords = listOf(
        "读一下", "读读", "查一下", "查查", "看一下", "看看", "几点", "多少", "有没有",
        "在哪", "是什么", "显示什么", "念一下", "告诉我现在", "余额", "还剩",
    )
    private val continuationWords = listOf("继续", "接着", "就这个", "还是那个", "然后呢", "搞一下", "这个", "那个")
    private val appNames = listOf(
        "微信", "支付宝", "淘宝", "抖音", "QQ", "设置", "相机", "相册", "浏览器", "地图",
        "音乐", "视频", "桌面", "文件管理", "日历", "时钟", "电话", "短信", "应用商店",
    )
    private val fileMarks = listOf(".apk", ".txt", ".zip", ".pdf", ".doc", "这个包", "那个包", "文件")
    private val phoneWords = listOf(
        "打开应用", "点击", "点一下", "读屏", "屏幕", "输入", "返回", "桌面", "微信", "设置",
        "滑动", "滚动", "截图", "手机", "页面", "按钮", "支付宝", "抖音", "淘宝", "相机",
        "相册", "应用", "App", "app",
    )

    fun classify(text: String, hasRunningTask: Boolean = false): IntentDecision {
        val t = text.trim()
        val phone = phoneWords.any { t.contains(it) }
        fun decide(kind: IntentKind, reason: String) = IntentDecision(
            kind,
            when (kind) {
                IntentKind.ACT -> "行动"; IntentKind.READ -> "只读"
                IntentKind.DISCUSS -> "讨论"; IntentKind.STOP -> "叫停"
            },
            reason, phone,
        )
        if (t.isEmpty()) return decide(IntentKind.DISCUSS, "空句，不动手")
        // 叫停最优先；裸“停”也算（主人短句），但“停车/停电”这类名词不算。
        if (t == "停" || stopWords.any { t.contains(it) }) return decide(IntentKind.STOP, "叫停词，立刻停手")
        val hasAct = actWords.any { t.contains(it) }
        // 问候闲聊：没有行动动词才算闲聊，“谢谢你帮我打开微信”仍是行动。
        if (!hasAct && greetings.any { t.contains(it) } && t.length <= 12) {
            return decide(IntentKind.DISCUSS, "问候闲聊，不动手")
        }
        if (t in listOf("嗯", "哦", "好", "好的", "行")) {
            return if (hasRunningTask) decide(IntentKind.ACT, "任务进行中的短确认，按延续行动")
            else decide(IntentKind.DISCUSS, "短回应，无任务在跑")
        }
        // 明确问看法/原理且无行动动词 -> 讨论；带行动动词（如“为什么打不开，帮我修”）-> 行动。
        if (!hasAct && discussWords.any { t.contains(it) }) {
            return decide(IntentKind.DISCUSS, "明确问看法或原理")
        }
        // 行动动词优先于只读：“打开看看”是行动不是只读。
        if (hasAct) return decide(IntentKind.ACT, "带行动动词，直接动手")
        if (readWords.any { t.contains(it) } || t.contains("吗")) {
            return decide(IntentKind.READ, "只读查询，不改状态")
        }
        // 主人短句默认行动：带应用名/文件名/这个那个/延续词。
        if (t.length <= 14 && (appNames.any { t.contains(it) } || fileMarks.any { t.contains(it) } ||
                continuationWords.any { t.contains(it) })
        ) {
            return decide(IntentKind.ACT, "主人短句带对象，默认行动")
        }
        if (continuationWords.any { t.contains(it) }) {
            return decide(IntentKind.ACT, "延续上一轮，默认行动")
        }
        if (hasRunningTask && t.length <= 14) return decide(IntentKind.ACT, "任务进行中的短句，按延续行动")
        if (t.contains("？") || t.contains("?")) return decide(IntentKind.READ, "提问句，先查后答")
        return decide(IntentKind.DISCUSS, "无行动对象，按讨论")
    }
}

// ---------- 2. 手机操控判定：快照、重名候选、敏感、等稳定 ----------

data class ScreenNodeInfo(
    val id: Int,
    val label: String,
    val desc: String = "",
    val clickable: Boolean = false,
    val left: Int = 0,
    val top: Int = 0,
    val right: Int = 0,
    val bottom: Int = 0,
    val parentLabel: String = "",
    val editable: Boolean = false,
)

data class ScreenSnapshot(
    val id: Long,
    val appName: String,
    val packageName: String,
    val pageTitle: String,
    val nodes: List<ScreenNodeInfo>,
    val takenAt: Long,
    val sensitive: Boolean = false,
) {
    /** 全部节点文字拼接，供模型读和验证器核对。 */
    val text: String
        get() = nodes.joinToString("\n") { n ->
            listOf(n.label, n.desc).filter { it.isNotBlank() }.joinToString(" ")
        }
}

sealed class ClickDecision {
    data class Click(val node: ScreenNodeInfo) : ClickDecision()
    data class Ambiguous(val candidates: List<ScreenNodeInfo>) : ClickDecision()
    object NotFound : ClickDecision()
}

object PhoneControlLogic {
    private val sensitiveWords = listOf(
        "付款", "支付", "密码", "验证码", "指纹", "转账", "银行卡", "支付密码",
    )

    private fun tier(node: ScreenNodeInfo, q: String): Int? {
        val label = node.label.trim()
        val desc = node.desc.trim()
        return when {
            label == q || desc == q -> 0
            label.startsWith(q) || desc.startsWith(q) -> 1
            label.contains(q) || desc.contains(q) -> 2
            else -> null
        }
    }

    /** 精确 > 前缀 > 包含；同级可点优先、短标签优先。 */
    fun candidates(nodes: List<ScreenNodeInfo>, query: String): List<ScreenNodeInfo> {
        val q = query.trim()
        if (q.isEmpty()) return emptyList()
        return nodes.filter { !it.editable }.mapNotNull { n -> tier(n, q)?.let { n to it } }
            .sortedWith(
                compareBy<Pair<ScreenNodeInfo, Int>> { it.second }
                    .thenByDescending { it.first.clickable }
                    .thenBy { it.first.label.length }
                    .thenBy { it.first.id }
            )
            .map { it.first }
    }

    /**
     * 同名精确多于 1 个可点候选 -> Ambiguous，绝不取第一个；
     * 唯一胜出 -> Click；无命中 -> NotFound。
     * 无精确命中时看最优一档：该档可点候选多于 1 个同样 Ambiguous。
     */
    fun decideClick(nodes: List<ScreenNodeInfo>, query: String): ClickDecision {
        val q = query.trim()
        if (q.isEmpty()) return ClickDecision.NotFound
        // 可编辑节点（自家输入框）和仅包含目标名的长文本（自家消息气泡）不作点击候选，防点自己冒充成功
        val ranked = nodes.filter { !it.editable }
            .mapNotNull { n -> tier(n, q)?.takeIf { it <= 1 }?.let { n to it } }
        if (ranked.isEmpty()) return ClickDecision.NotFound
        val bestTier = ranked.minOf { it.second }
        val best = ranked.filter { it.second == bestTier }.map { it.first }
        val clickable = best.filter { it.clickable }
        return when {
            clickable.size == 1 -> ClickDecision.Click(clickable.first())
            clickable.size > 1 -> ClickDecision.Ambiguous(
                clickable.sortedWith(compareBy<ScreenNodeInfo> { it.label.length }.thenBy { it.id })
            )
            best.size == 1 -> ClickDecision.Click(best.first())
            else -> ClickDecision.Ambiguous(best.sortedBy { it.id })
        }
    }

    fun isSensitive(text: String): Boolean = sensitiveWords.any { text.contains(it) }

    /** app + 标题 + 节点标签序列，用于等界面稳定。 */
    fun signature(s: ScreenSnapshot): String =
        s.appName + "|" + s.packageName + "|" + s.pageTitle + "|" +
            s.nodes.joinToString(",") { it.label.ifBlank { it.desc } }

    fun isStable(a: ScreenSnapshot?, b: ScreenSnapshot?): Boolean =
        a != null && b != null && signature(a) == signature(b)
}

// ---------- 3. 虚拟屏过程卡三态状态机 ----------

enum class DisplayMode { CARD, EXPANDED, CAPSULE }

enum class DisplayRunState { IDLE, RUNNING, PAUSED, TAKEOVER, SENSITIVE_PAUSED, DONE, FAILED }

data class DisplaySessionState(
    val mode: DisplayMode = DisplayMode.CARD,
    val runState: DisplayRunState = DisplayRunState.IDLE,
    val appName: String = "",
    val pageTitle: String = "",
    val stepText: String = "",
    val verifyText: String = "",
    val progressDone: Int = 0,
    val progressTotal: Int = 0,
    val snapshotId: Long = 0,
    val frameSourceLabel: String = "主屏预览",
    val sensitive: Boolean = false,
    val intentLabel: String = "",
    val taskTitle: String = "",
    /** 验证状态标注：实测通过 / 照文档未验 / 失败未成，禁止把没验完说成走通。 */
    val verifyStatus: VerifyStatus = VerifyStatus.UNVERIFIED,
    /** 工具失败必上报：非空时过程卡明示，不许静默绕过。 */
    val toolFailure: String = "",
)

enum class VerifyStatus(val label: String) {
    VERIFIED("实测通过"), UNVERIFIED("照文档未验"), FAILED("失败未成")
}

/** 内视自省五条规则（2026-12-21 主人转 omega 自省编码）：场景判定，单测覆盖。 */
object SelfRules {
    /** 设备动作审批：在主人手机装 App/改桌面/占存储先问；沙箱内可自主。 */
    fun deviceActionNeedsApproval(text: String): Boolean {
        if (text.contains("沙箱") || text.contains("测试机")) return false
        return listOf("装App", "装 App", "安装应用", "改桌面", "占存储", "占空间", "卸载").any { text.contains(it) }
    }
    /** 上下文预算：大列表过滤截断再进上下文。 */
    fun budgetList(items: List<String>, maxItems: Int = 50, maxChars: Int = 4000): List<String> {
        val out = mutableListOf<String>(); var chars = 0
        for (it in items) {
            if (out.size >= maxItems || chars + it.length > maxChars) break
            out.add(it); chars += it.length
        }
        return out
    }
    /** 教训落规则：错一次生成可加载的检查项文本，下次同类任务前自动带上。 */
    fun lessonChecklist(lessons: List<String>): String =
        if (lessons.isEmpty()) "" else "同类任务检查项（教训落规则）：" + lessons.joinToString("；")
    /** 验证状态判定：有实测证据才 VERIFIED，只有文档/计划是 UNVERIFIED，明确失败 FAILED。 */
    fun verifyStatus(hasEvidence: Boolean, failed: Boolean): VerifyStatus = when {
        failed -> VerifyStatus.FAILED
        hasEvidence -> VerifyStatus.VERIFIED
        else -> VerifyStatus.UNVERIFIED
    }
}

enum class DisplayEvent {
    EXPAND, COLLAPSE_TO_CARD, SHRINK_TO_CAPSULE, CAPSULE_TAP, PAUSE, RESUME,
    TAKEOVER, HAND_BACK, SENSITIVE_DETECTED, CONFIRM_SENSITIVE, DONE, FAILED, STOP,
}

object DisplayStateMachine {
    fun reduce(s: DisplaySessionState, e: DisplayEvent): DisplaySessionState = when (e) {
        DisplayEvent.EXPAND -> s.copy(mode = DisplayMode.EXPANDED)
        DisplayEvent.COLLAPSE_TO_CARD -> s.copy(mode = DisplayMode.CARD)
        DisplayEvent.SHRINK_TO_CAPSULE -> s.copy(mode = DisplayMode.CAPSULE)
        // 点胶囊只回卡看状态；敏感暂停不因单点恢复运行。
        DisplayEvent.CAPSULE_TAP -> s.copy(mode = DisplayMode.CARD)
        DisplayEvent.PAUSE ->
            if (s.runState == DisplayRunState.RUNNING) s.copy(runState = DisplayRunState.PAUSED) else s
        DisplayEvent.RESUME ->
            if (s.runState == DisplayRunState.PAUSED) s.copy(runState = DisplayRunState.RUNNING) else s
        DisplayEvent.TAKEOVER -> s.copy(runState = DisplayRunState.TAKEOVER)
        DisplayEvent.HAND_BACK ->
            if (s.runState == DisplayRunState.TAKEOVER) s.copy(runState = DisplayRunState.RUNNING) else s
        // 敏感页：自动收缩成胶囊并暂停，画面遮黑由 UI 按 sensitive 字段执行。
        DisplayEvent.SENSITIVE_DETECTED -> s.copy(
            mode = DisplayMode.CAPSULE,
            runState = DisplayRunState.SENSITIVE_PAUSED,
            sensitive = true,
        )
        // 只有明确确认才从敏感暂停恢复，且回过程卡。
        DisplayEvent.CONFIRM_SENSITIVE ->
            if (s.runState == DisplayRunState.SENSITIVE_PAUSED) s.copy(
                mode = DisplayMode.CARD,
                runState = DisplayRunState.RUNNING,
                sensitive = false,
            ) else s
        DisplayEvent.DONE -> s.copy(runState = DisplayRunState.DONE, sensitive = false)
        DisplayEvent.FAILED -> s.copy(runState = DisplayRunState.FAILED, sensitive = false)
        DisplayEvent.STOP -> s.copy(
            mode = DisplayMode.CARD,
            runState = DisplayRunState.IDLE,
            sensitive = false,
        )
    }
}

/** 三态唯一状态源：过程卡、展开、胶囊、通知全订阅它。 */
object DisplaySessionStore {
    private val _state = MutableStateFlow(DisplaySessionState())
    val state: StateFlow<DisplaySessionState> = _state.asStateFlow()

    fun update(f: (DisplaySessionState) -> DisplaySessionState) = _state.update(f)

    fun dispatch(e: DisplayEvent) = _state.update { DisplayStateMachine.reduce(it, e) }

    /** 新任务开始：回过程卡、运行中，带任务名与意图判定。 */
    fun reset(taskTitle: String, intentLabel: String) {
        _state.value = DisplaySessionState(
            mode = DisplayMode.CARD,
            runState = DisplayRunState.RUNNING,
            taskTitle = taskTitle,
            intentLabel = intentLabel,
        )
    }
}

// ---------- 4. 工具闸门：暂停/接管/敏感暂停时模型只许读 ----------

enum class ToolActionKind { READ, SCREENSHOT, TAP, TYPE, SWIPE, OPEN, BACK }

object ToolGate {
    fun canModelAct(runState: DisplayRunState, action: ToolActionKind): Boolean =
        when (runState) {
            DisplayRunState.PAUSED, DisplayRunState.TAKEOVER, DisplayRunState.SENSITIVE_PAUSED ->
                action == ToolActionKind.READ || action == ToolActionKind.SCREENSHOT
            else -> true
        }
}

// ---------- 5. 跟进换路：卡住先换路，有上限 ----------

object FollowUpPolicy {
    /** attempt 从 1 起；超出 4 返回 null，表示换路用尽、该带证据问主人。 */
    fun strategyFor(attempt: Int): String? = when (attempt) {
        1 -> "换入口重读屏"
        2 -> "滚动查找"
        3 -> "OCR兜底"
        4 -> "查记忆/技能换工具"
        else -> null
    }
}

// ---------- 6. 完成验证：逐条核证据，不许自欺 ----------

data class VerifyResult(val passed: Boolean, val summary: String, val evidence: String)

object TaskVerifier {
    // 证据里出现这些话，说明目标没达成，哪怕目标词本身出现了也不算验证通过。
    private val failureMarks = listOf(
        "未完成", "没找到", "未找到", "不存在", "没做到", "没点到", "点不到", "打不开",
        "未开启", "不乱点", "没点", "怕点错", "点击未完成", "不乱开", "闸门拦截", "读不到", "无法读屏", "无活动窗口",
    )

    fun verify(criteria: List<String>, evidenceText: String): VerifyResult {
        val clean = criteria.map { it.trim() }.filter { it.isNotEmpty() }
        if (clean.isEmpty()) {
            return VerifyResult(false, "未完成：没有验收标准，不能报完成", evidenceText)
        }
        val failed = failureMarks.any { evidenceText.contains(it) }
        val lines = clean.map { c ->
            val ok = !failed && evidenceText.contains(c)
            (if (ok) "已验证：" else "未验证：") + c
        }
        val passed = lines.all { it.startsWith("已验证") }
        val summary = (if (passed) "已完成\n" else "未完成\n") + lines.joinToString("\n")
        return VerifyResult(passed, summary, evidenceText)
    }
}
