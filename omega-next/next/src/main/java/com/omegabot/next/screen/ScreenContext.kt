package com.omegabot.next.screen

// 【新增】屏幕理解上下文组装（借鉴 OpenSky：saadkamal/opensky，MIT）。
// 借的思路：
//  ① 先本地查控件树，能定位就不发截图（OpenSky “point to X” 先查活动窗口）；
//  ② 给控件编号（show numbers / click 2）→ 模型只回编号，执行前用同一编号再校验一次；
//  ③ 截图按需（on demand），不常开“直播”；
//  ④ 历史动作压缩：最近几步原样，更早的合成一句摘要。
// 舍弃的桌面做法：全局快捷键、桌面多显示器选择、蓝色虚拟鼠标、xdotool/系统输入注入、Electron 叠加层、
//  “Live conversation 持续把屏幕和麦克风推给云端”（手机上耗电、耗流量、隐私风险大）。
// 隐私：密码框/敏感页（宿主 sensitive latch）→ 文本置为 [已隐藏]，截图该区域打黑块后才可能出手机；
//  默认只发控件树文本；需要视觉时先本地缩放到长边 1080 + 打码。

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect

data class UiNode(
    val id: Int,                 // 编号（给模型用的唯一标识）
    val cls: String,             // Button / EditText / TextView …
    val text: String,
    val desc: String,
    val bounds: Rect,
    val clickable: Boolean,
    val editable: Boolean,
    val scrollable: Boolean,
    val password: Boolean,
    val resId: String?,
)

data class ActionRecord(val action: String, val ok: Boolean, val note: String)

data class ScreenSnapshot(
    val packageName: String,
    val appLabel: String,
    val activity: String?,
    val nodes: List<UiNode>,
    val sensitive: Boolean,
    val screenshot: Bitmap?,
)

object ScreenContextBuilder {
    private const val MAX_NODES = 80
    private const val MAX_TEXT = 40
    private const val KEEP_RECENT = 4

    /** 只保留可交互或有文字的节点，按从上到下排序，最多 80 个，文字截到 40 字。 */
    fun compress(nodes: List<UiNode>): List<UiNode> = nodes
        .filter { it.clickable || it.editable || it.scrollable || it.text.isNotBlank() || it.desc.isNotBlank() }
        .sortedWith(compareBy({ it.bounds.top }, { it.bounds.left }))
        .take(MAX_NODES)

    fun redact(n: UiNode, sensitive: Boolean): String {
        val raw = (n.text.ifBlank { n.desc }).take(MAX_TEXT)
        return when {
            n.password -> "[已隐藏]"
            sensitive && n.editable -> "[已隐藏]"
            looksPrivate(raw) -> "[已隐藏]"
            else -> raw
        }
    }

    // 手机号/身份证/银行卡/验证码样式的数字串 → 不出手机
    private val PRIVATE = Regex("(?<!\\d)(1\\d{10}|\\d{15,19}|\\d{17}[0-9Xx])(?!\\d)")
    private fun looksPrivate(s: String) = PRIVATE.containsMatchIn(s)

    /** 拼成模型输入（纯文本）：应用/页面 + 编号控件表 + 压缩历史。 */
    fun build(s: ScreenSnapshot, history: List<ActionRecord>, task: String): String = buildString {
        appendLine("任务：$task")
        appendLine("当前应用：${s.appLabel}（${s.packageName}）页面：${s.activity ?: "未知"}${if (s.sensitive) " [敏感页：输入内容已隐藏]" else ""}")
        appendLine("可操作控件（编号|类型|文字|位置|能力）：")
        compress(s.nodes).forEach { n ->
            val caps = listOfNotNull("点".takeIf { n.clickable }, "输".takeIf { n.editable }, "滚".takeIf { n.scrollable }).joinToString("")
            appendLine("${n.id}|${n.cls.substringAfterLast('.')}|${redact(n, s.sensitive)}|${n.bounds.centerX()},${n.bounds.centerY()}|$caps")
        }
        if (history.isNotEmpty()) {
            val old = history.dropLast(KEEP_RECENT)
            if (old.isNotEmpty()) appendLine("更早：已执行 ${old.size} 步，成功 ${old.count { it.ok }}，失败 ${old.count { !it.ok }}；最后一次失败：${old.lastOrNull { !it.ok }?.note ?: "无"}")
            appendLine("最近动作："); history.takeLast(KEEP_RECENT).forEach { appendLine("- ${it.action} → ${if (it.ok) "成功" else "失败：${it.note}"}") }
        }
        appendLine("只能用动作集里的动作，按编号指控件。看不清时请求 screenshot。")
    }

    /** 需要视觉时：本地缩放 + 给密码框/敏感区域打黑块，处理完的图才允许给模型。 */
    fun redactedScreenshot(s: ScreenSnapshot): Bitmap? {
        val src = s.screenshot ?: return null
        val scale = minOf(1f, 1080f / maxOf(src.width, src.height))
        val out = Bitmap.createScaledBitmap(src, (src.width * scale).toInt(), (src.height * scale).toInt(), true).copy(Bitmap.Config.ARGB_8888, true)
        val c = Canvas(out); val p = Paint().apply { color = Color.BLACK }
        s.nodes.filter { it.password || (s.sensitive && it.editable) || looksPrivate(it.text) }.forEach { n ->
            c.drawRect(n.bounds.left * scale, n.bounds.top * scale, n.bounds.right * scale, n.bounds.bottom * scale, p)
        }
        return out
    }
}
