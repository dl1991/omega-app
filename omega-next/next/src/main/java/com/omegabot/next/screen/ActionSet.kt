package com.omegabot.next.screen

// 【新增】动作有限集（借鉴 OpenSky：只认原生 tool_calls 里的动作、执行前对目标二次校验、
// 发送/购买/删除/移动/录制前先给主人看确切动作；expect 断言防止重放跳步）。
// 落到安卓：动作 = 无障碍 performAction / dispatchGesture / 全局动作；全部参数可校验、可预期结果、给出回滚提示。

sealed interface PhoneAction {
    data class Tap(val node: Int) : PhoneAction
    data class LongPress(val node: Int) : PhoneAction
    data class Type(val node: Int, val text: String, val replace: Boolean = true) : PhoneAction
    data class Scroll(val dir: Dir, val node: Int? = null, val pages: Float = 0.8f) : PhoneAction
    data object Back : PhoneAction
    data object Home : PhoneAction
    data class OpenApp(val pkg: String) : PhoneAction
    data class Wait(val ms: Long) : PhoneAction
    data class Expect(val textContains: String, val timeoutMs: Long = 3_000) : PhoneAction   // 断言：页面出现某文字
    data object Screenshot : PhoneAction
    enum class Dir { UP, DOWN, LEFT, RIGHT }
}

enum class Risk { SAFE, CONFIRM }

data class Validated(val action: PhoneAction, val risk: Risk, val reason: String?, val undo: String?)

object ActionValidator {
    // 不可逆/涉钱/对外发送的按钮文字 → 先问主人（主人定的“不可逆操作先问”）
    private val IRREVERSIBLE = Regex("(支付|付款|确认支付|购买|下单|提交订单|转账|发送|发布|删除|清空|注销|解绑|退出登录|确认提现|提现)")

    /** 校验参数与当前控件树：编号存在、类型匹配、文本长度合理。失败返回原因（模型重出）。 */
    fun validate(a: PhoneAction, nodes: Map<Int, UiNode>): Result<Validated> = runCatching {
        when (a) {
            is PhoneAction.Tap -> { val n = nodes[a.node] ?: error("编号 ${a.node} 不在当前页面"); require(n.clickable) { "编号 ${a.node} 不可点" }
                Validated(a, riskOf(n), riskReason(n), "可按返回撤回（若页面已跳转）") }
            is PhoneAction.LongPress -> { nodes[a.node] ?: error("编号 ${a.node} 不在当前页面"); Validated(a, Risk.SAFE, null, null) }
            is PhoneAction.Type -> { val n = nodes[a.node] ?: error("编号 ${a.node} 不在当前页面"); require(n.editable) { "编号 ${a.node} 不能输入" }
                require(a.text.length <= 2_000) { "输入过长" }; Validated(a, Risk.SAFE, null, "原内容已缓存，可恢复") }
            is PhoneAction.Scroll -> { a.node?.let { require(nodes[it]?.scrollable == true) { "编号 $it 不可滚动" } }
                require(a.pages in 0.1f..3f) { "滚动幅度不合法" }; Validated(a, Risk.SAFE, null, "反向滚动即可") }
            is PhoneAction.OpenApp -> { require(Regex("^[a-zA-Z][\\w.]{2,200}$").matches(a.pkg)) { "包名不合法" }; Validated(a, Risk.SAFE, null, "返回桌面") }
            is PhoneAction.Wait -> { require(a.ms in 100..30_000) { "等待 100ms~30s" }; Validated(a, Risk.SAFE, null, null) }
            is PhoneAction.Expect -> { require(a.textContains.isNotBlank()); Validated(a, Risk.SAFE, null, null) }
            PhoneAction.Back, PhoneAction.Home, PhoneAction.Screenshot -> Validated(a, Risk.SAFE, null, null)
        }
    }

    private fun riskOf(n: UiNode) = if (IRREVERSIBLE.containsMatchIn(n.text + n.desc)) Risk.CONFIRM else Risk.SAFE
    private fun riskReason(n: UiNode) = if (riskOf(n) == Risk.CONFIRM) "将点击「${(n.text.ifBlank { n.desc }).take(20)}」，可能不可撤销" else null
}

/** 执行器（宿主实现：无障碍服务 / 虚拟屏注入）。每步：校验 → (确认) → 执行 → 再取控件树核对 → 失败重试 1 次。 */
interface ActionExecutor {
    suspend fun snapshot(): ScreenSnapshot
    suspend fun perform(a: PhoneAction, target: UiNode?): Boolean
    suspend fun confirm(v: Validated): Boolean            // 弹确认卡，主人点“允许”才返回 true
}

class ActionRunner(private val exec: ActionExecutor) {
    suspend fun run(a: PhoneAction, history: MutableList<ActionRecord>): ActionRecord {
        val snap = exec.snapshot()
        val byId = snap.nodes.associateBy { it.id }
        val v = ActionValidator.validate(a, byId).getOrElse { return ActionRecord(a.toString(), false, "参数校验失败：${it.message}").also(history::add) }
        if (v.risk == Risk.CONFIRM && !exec.confirm(v)) return ActionRecord(a.toString(), false, "主人未允许").also(history::add)
        val target = when (a) { is PhoneAction.Tap -> byId[a.node]; is PhoneAction.LongPress -> byId[a.node]; is PhoneAction.Type -> byId[a.node]; else -> null }
        repeat(2) { attempt ->
            // 二次校验：执行前同一编号的控件文字/位置没变（防页面刷新后点错）
            if (target != null) {
                val again = exec.snapshot().nodes.firstOrNull { it.id == target.id }
                if (again == null || again.text != target.text || again.bounds != target.bounds) return ActionRecord(a.toString(), false, "目标已变化，需重新观察").also(history::add)
            }
            if (exec.perform(a, target)) return ActionRecord(a.toString(), true, if (attempt == 0) "" else "重试后成功").also(history::add)
        }
        return ActionRecord(a.toString(), false, "执行失败（已重试 1 次）").also(history::add)
    }
}

/** 本地快捷命令：命中就零模型调用直接执行（OpenSky “scroll down 266ms、零截图零模型”思路）。 */
object LocalCommands {
    fun match(utterance: String): PhoneAction? {
        val s = utterance.trim().trimEnd('。', '！', '!')
        return when {
            s.matches(Regex("(往|向)?下(滑|滚动?|翻)(一点|一下)?")) -> PhoneAction.Scroll(PhoneAction.Dir.DOWN)
            s.matches(Regex("(往|向)?上(滑|滚动?|翻)(一点|一下)?")) -> PhoneAction.Scroll(PhoneAction.Dir.UP)
            s in setOf("返回", "后退", "上一页") -> PhoneAction.Back
            s in setOf("回到桌面", "回桌面", "主页") -> PhoneAction.Home
            s.startsWith("截图") || s == "截个图" -> PhoneAction.Screenshot
            else -> null
        }
    }
}
