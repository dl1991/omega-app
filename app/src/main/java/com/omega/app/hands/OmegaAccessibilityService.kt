package com.omega.app.hands

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Bitmap
import android.graphics.Path
import android.graphics.Rect
import android.os.Build
import android.os.Bundle
import android.view.Display
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.chinese.ChineseTextRecognizerOptions
import com.omega.app.core.ClickDecision
import com.omega.app.core.DisplayEvent
import com.omega.app.core.DisplayRunState
import com.omega.app.core.DisplaySessionStore
import com.omega.app.core.PhoneControlLogic
import com.omega.app.core.ScreenNodeInfo
import com.omega.app.core.ScreenSnapshot
import com.omega.app.core.ToolActionKind
import com.omega.app.core.ToolGate
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicLong
import kotlin.coroutines.resume
import kotlin.math.min
import kotlinx.coroutines.suspendCancellableCoroutine

/**
 * 手机动作的统一回执：ok/code/message 给模型和过程卡读，
 * candidates 是重名或滚动查找时的候选清单，snapshot 是动作后验证读到的页面。
 */
data class PhoneActionResult(
    val ok: Boolean,
    val code: String,
    val message: String,
    val candidates: List<ScreenNodeInfo> = emptyList(),
    val snapshot: ScreenSnapshot? = null
)

/**
 * 手脚重整为核心工具：只听核心派活，不自己规划、不自己对外。
 * 观察—动作—验证闭环：snapshot 发编号快照，clickNode 校验编号属于当前快照，
 * 重名不乱点（返回候选），动作后等界面稳定再读屏验证。
 * 暂停/接管/敏感暂停时模型动作被 ToolGate 拦下，只允许读屏和截图。
 * 敏感应用防护：密码框不读内容，敏感页触发 DisplaySessionStore 敏感暂停。
 */
class OmegaAccessibilityService : AccessibilityService() {

    companion object {
        var instance: OmegaAccessibilityService? = null

        /** 单次快照最多收的节点数，避免长列表把模型上下文撑爆。 */
        private const val MAX_NODES = 300

        /** 遍历深度上限，防异常深的节点树递归爆栈。 */
        private const val MAX_DEPTH = 50
    }

    private val snapshotSeq = AtomicLong(0)

    /** 最近一次快照，clickNode 校验编号时以它为准。 */
    @Volatile
    var lastSnapshot: ScreenSnapshot? = null
        private set

    /** 最近一次快照的节点编号到无障碍节点的映射，与 lastSnapshot 同步替换。 */
    @Volatile
    private var lastNodeMap: Map<Int, AccessibilityNodeInfo> = emptyMap()

    override fun onServiceConnected() {
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // 事件只上报核心事件流，不在此自主行动。
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        if (instance === this) instance = null
        super.onDestroy()
    }

    // ---------------------------------------------------------------- 读屏

    /**
     * 读当前屏幕为带编号的快照：节点带 bounds/父级上下文/可点标记，密码框不读文字。
     * snapshotId 单调递增；同步更新 DisplaySessionStore 的 App 名/页面标题/快照号
     * （不碰 runState，运行状态只归状态机管）。
     * guardSensitive 且命中敏感词时派发 SENSITIVE_DETECTED，让状态机暂停并遮黑。
     * 无活动窗口返回 null。
     */
    fun snapshot(guardSensitive: Boolean = true): ScreenSnapshot? {
        val root = rootInActiveWindow ?: return null
        val nodes = mutableListOf<ScreenNodeInfo>()
        val nodeMap = mutableMapOf<Int, AccessibilityNodeInfo>()
        var heading: String? = null

        fun labelOf(node: AccessibilityNodeInfo): String =
            if (node.isPassword) "[密码框]"
            else node.text?.toString()?.trim().orEmpty()

        fun descOf(node: AccessibilityNodeInfo): String =
            if (node.isPassword) ""
            else node.contentDescription?.toString()?.trim().orEmpty()

        fun walk(node: AccessibilityNodeInfo, parentLabel: String, depth: Int, inEditable: Boolean = false) {
            if (nodes.size >= MAX_NODES || depth > MAX_DEPTH) return
            val label = labelOf(node)
            val desc = descOf(node)
            if (heading == null && Build.VERSION.SDK_INT >= 28 && node.isHeading &&
                label.isNotBlank()
            ) {
                heading = label
            }
            if (label.isNotBlank() || desc.isNotBlank() || node.isClickable || node.isEditable) {
                val bounds = Rect()
                node.getBoundsInScreen(bounds)
                val id = nodes.size + 1
                nodes += ScreenNodeInfo(
                    id = id,
                    label = label,
                    desc = desc,
                    clickable = node.isClickable,
                    left = bounds.left,
                    top = bounds.top,
                    right = bounds.right,
                    bottom = bounds.bottom,
                    parentLabel = parentLabel,
                    editable = node.isEditable || inEditable
                )
                nodeMap[id] = node
            }
            val childParent = label.ifBlank { desc }.ifBlank { parentLabel }
            for (i in 0 until node.childCount) {
                if (nodes.size >= MAX_NODES) break
                node.getChild(i)?.let { walk(it, childParent, depth + 1, inEditable || node.isEditable) }
            }
        }
        walk(root, "", 0)

        val packageName = root.packageName?.toString().orEmpty()
        val appName = appLabelOf(packageName)
        val pageTitle = heading
            ?: nodes.firstOrNull { it.label.isNotBlank() && it.label.length <= 60 }?.label
            ?: nodes.firstOrNull { it.desc.isNotBlank() }?.desc
            ?: appName
        val fullText = nodes.joinToString("\n") {
            listOf(it.label, it.desc).filter { s -> s.isNotBlank() }.joinToString(" ")
        }
        val snap = ScreenSnapshot(
            id = snapshotSeq.incrementAndGet(),
            appName = appName,
            packageName = packageName,
            pageTitle = pageTitle,
            nodes = nodes,
            takenAt = System.currentTimeMillis(),
            sensitive = PhoneControlLogic.isSensitive(fullText)
        )
        lastSnapshot = snap
        lastNodeMap = nodeMap
        DisplaySessionStore.update {
            it.copy(appName = snap.appName, pageTitle = snap.pageTitle, snapshotId = snap.id)
        }
        if (guardSensitive && snap.sensitive) {
            DisplaySessionStore.dispatch(DisplayEvent.SENSITIVE_DETECTED)
        }
        return snap
    }

    private fun appLabelOf(packageName: String): String {
        if (packageName.isBlank()) return "未知应用"
        return try {
            @Suppress("DEPRECATION")
            val info = packageManager.getApplicationInfo(packageName, 0)
            packageManager.getApplicationLabel(info).toString()
        } catch (e: Exception) {
            packageName
        }
    }

    /**
     * 等界面稳定：轮询快照签名，连续两次相同就返回，超时返回最后一次。
     * 轮询不触发敏感派发（guardSensitive=false），避免等待过程反复派发；
     * 调用方拿到结果后如需敏感守卫，再做一次正式 snapshot()。
     * 会阻塞调用线程，模型工具应在 IO 线程调用。
     */
    fun waitForStable(timeoutMs: Long = 3000): ScreenSnapshot? {
        val deadline = System.currentTimeMillis() + timeoutMs.coerceAtLeast(0)
        // 先等一小段让页面过渡开始，避免把点击前的旧页面误判为稳定。
        val initialWait = min(500L, timeoutMs / 2).coerceAtLeast(0)
        if (initialWait > 0) Thread.sleep(initialWait)
        var prev: ScreenSnapshot? = null
        var prevSignature: String? = null
        while (true) {
            val snap = snapshot(guardSensitive = false) ?: return prev
            val signature = PhoneControlLogic.signature(snap)
            if (prev != null && signature == prevSignature) return snap
            prev = snap
            prevSignature = signature
            val remain = deadline - System.currentTimeMillis()
            if (remain <= 0) return snap
            Thread.sleep(min(350L, remain))
        }
    }

    /** 读当前屏幕文字（带快照号和 App 名行），密码框不读内容。 */
    fun readScreen(): String {
        val snap = snapshot() ?: return "（无活动窗口）"
        val sb = StringBuilder()
        sb.append("snapshotId=").append(snap.id)
            .append(" App=").append(snap.appName)
            .append("（").append(snap.packageName).append("）")
            .append(" 页面=").append(snap.pageTitle).append('\n')
        if (snap.sensitive) {
            sb.append("敏感页面：已暂停模型动作并遮黑预览，等主人确认继续。\n")
        }
        if (snap.nodes.isEmpty()) {
            sb.append("（屏幕无文字）")
            return sb.toString()
        }
        for (node in snap.nodes) {
            sb.append('#').append(node.id)
            if (node.clickable) sb.append(" [可点]")
            val text = listOf(node.label, node.desc)
                .filter { it.isNotBlank() }.distinct().joinToString(" · ")
            if (text.isNotBlank()) sb.append(' ').append(text.take(100))
            if (node.parentLabel.isNotBlank()) {
                sb.append("（父：").append(node.parentLabel.take(40)).append('）')
            }
            sb.append(" [").append(node.left).append(',').append(node.top)
                .append('-').append(node.right).append(',').append(node.bottom).append(']')
            sb.append('\n')
        }
        return sb.toString().trimEnd()
    }

    // ---------------------------------------------------------------- 点击

    private fun gated(kind: ToolActionKind): PhoneActionResult? {
        val runState = DisplaySessionStore.state.value.runState
        if (ToolGate.canModelAct(runState, kind)) return null
        return PhoneActionResult(
            ok = false,
            code = "gated",
            message = "当前状态 $runState 不允许模型执行 $kind，已拒绝。" +
                "暂停/接管/敏感暂停期间只允许读屏和截图，等主人继续或交还后再动作。",
            snapshot = lastSnapshot
        )
    }

    private fun describeCandidates(candidates: List<ScreenNodeInfo>): String =
        candidates.joinToString("；") { node ->
            val text = node.label.ifBlank { node.desc }.ifBlank { "（无文字）" }
            val parent = if (node.parentLabel.isNotBlank()) "，父：${node.parentLabel}" else ""
            val clickable = if (node.clickable) "，可点" else ""
            "#${node.id}「$text」$parent$clickable [${node.left},${node.top}-${node.right},${node.bottom}]"
        }

    /**
     * 按快照编号点击节点。编号不属于当前快照（界面已变）直接拒绝，不按旧编号乱点；
     * 模型动作先过工具闸门。点击后等界面稳定并读屏验证，回执带验证读到了什么。
     */
    fun clickNode(
        snapshotId: Long,
        nodeId: Int,
        actorIsModel: Boolean = true
    ): PhoneActionResult {
        val current = lastSnapshot ?: return PhoneActionResult(
            ok = false, code = "no_snapshot",
            message = "还没有读屏快照，先读屏拿到 snapshotId 再点击。"
        )
        if (snapshotId != current.id) {
            return PhoneActionResult(
                ok = false, code = "stale_snapshot",
                message = "快照已过期：要点的属于 snapshotId=$snapshotId，" +
                    "当前是 ${current.id}（${current.appName} · ${current.pageTitle}）。" +
                    "界面可能已变，重新读屏后按新编号点。",
                snapshot = current
            )
        }
        if (actorIsModel) gated(ToolActionKind.TAP)?.let { return it }
        val info = current.nodes.firstOrNull { it.id == nodeId } ?: return PhoneActionResult(
            ok = false, code = "not_found",
            message = "当前快照里没有 #$nodeId 这个节点，重新读屏确认编号。",
            snapshot = current
        )
        val node = lastNodeMap[nodeId] ?: return PhoneActionResult(
            ok = false, code = "stale_snapshot",
            message = "节点 #$nodeId 的无障碍对象已失效，重新读屏后再点。",
            snapshot = current
        )

        var target: AccessibilityNodeInfo? = node
        while (target != null && !target.isClickable) target = target.parent
        var clicked = target?.performAction(AccessibilityNodeInfo.ACTION_CLICK) == true
        var how = "节点点击"
        if (!clicked && info.right > info.left && info.bottom > info.top) {
            // 没有可点父级或节点点击被拒时，按节点中心手势点按兜底。
            clicked = gestureTap((info.left + info.right) / 2f, (info.top + info.bottom) / 2f)
            how = "手势点按节点中心"
        }
        val label = info.label.ifBlank { info.desc }.ifBlank { "（无文字节点）" }
        if (!clicked) {
            return PhoneActionResult(
                ok = false, code = "click_failed",
                message = "点「$label」（#$nodeId）失败：节点不可点且手势点按未派发成功。" +
                    "换一个候选或先滚动查找。",
                snapshot = snapshot() ?: current
            )
        }

        val stable = waitForStable()
        // 验证读屏走正式守卫：点进了付款/验证码等敏感页要立刻触发敏感暂停。
        val after = snapshot() ?: stable
        val verify = if (after != null) {
            val seen = after.nodes.asSequence()
                .map { it.label.ifBlank { it.desc } }
                .filter { it.isNotBlank() }
                .take(6).joinToString("、")
            "验证读到：App「${after.appName}」页面「${after.pageTitle}」" +
                if (seen.isNotBlank()) "，看到：$seen" else "，页面暂无文字"
        } else {
            "点击后读不到屏幕，无法验证落点"
        }
        return PhoneActionResult(
            ok = true,
            code = if (after != null) "ok" else "clicked_unverified",
            message = "已点击「$label」（#$nodeId，$how）。$verify",
            snapshot = after
        )
    }

    /**
     * 按文字安全点击：先读屏判定，重名不点、返回候选清单让模型按编号选；
     * 找不到返回 not_found；唯一命中才走 clickNode。
     */
    fun clickByTextSafe(text: String, actorIsModel: Boolean = true): PhoneActionResult {
        val snap = snapshot() ?: return PhoneActionResult(
            ok = false, code = "no_snapshot",
            message = "读不到屏幕：无活动窗口，没点「$text」。"
        )
        return when (val decision = PhoneControlLogic.decideClick(snap.nodes, text)) {
            is ClickDecision.Click -> clickNode(snap.id, decision.node.id, actorIsModel)
            is ClickDecision.Ambiguous -> PhoneActionResult(
                ok = false, code = "ambiguous",
                message = "「$text」有 ${decision.candidates.size} 个候选，没点，怕点错。" +
                    "请按编号选一个再 clickNode：${describeCandidates(decision.candidates)}",
                candidates = decision.candidates,
                snapshot = snap
            )
            ClickDecision.NotFound -> PhoneActionResult(
                ok = false, code = "not_found",
                message = "当前屏（${snap.appName} · ${snap.pageTitle}）没找到「$text」，没点。" +
                    "可以滚动查找或 OCR 兜底。",
                snapshot = snap
            )
        }
    }

    /** 按文字点按，找不到或重名返回 false（重名不乱点）。兼容旧调用。 */
    fun clickByText(text: String): Boolean = clickByTextSafe(text).ok

    /**
     * 滚动查找：逐屏读屏找候选，找到返回 found 加候选清单（不自动点）；
     * 找不到手势上滑翻屏，签名重复说明到底，停下如实报没找到。
     */
    fun scrollFind(
        text: String,
        maxScrolls: Int = 5,
        actorIsModel: Boolean = true
    ): PhoneActionResult {
        if (actorIsModel) gated(ToolActionKind.SWIPE)?.let { return it }
        var snap = snapshot() ?: return PhoneActionResult(
            ok = false, code = "no_snapshot",
            message = "读不到屏幕：无活动窗口，无法滚动查找「$text」。"
        )
        var scrolls = 0
        while (true) {
            val candidates = PhoneControlLogic.candidates(snap.nodes, text)
            if (snap.sensitive) {
                return PhoneActionResult(
                    ok = false, code = "sensitive_paused",
                    message = "滚到敏感页面（${snap.appName} · ${snap.pageTitle}），" +
                        "已暂停并遮黑，不再滚动或点击，等主人确认继续。",
                    candidates = candidates,
                    snapshot = snap
                )
            }
            if (candidates.isNotEmpty()) {
                return PhoneActionResult(
                    ok = true, code = "found",
                    message = "在第 ${scrolls + 1} 屏找到「$text」共 ${candidates.size} 个候选：" +
                        describeCandidates(candidates) +
                        "。唯一候选可直接 clickNode，多候选请按编号选。",
                    candidates = candidates,
                    snapshot = snap
                )
            }
            if (scrolls >= maxScrolls.coerceAtLeast(0)) {
                return PhoneActionResult(
                    ok = false, code = "not_found",
                    message = "滚动查找「$text」：已看 ${scrolls + 1} 屏（上滑 $scrolls 次）仍没找到。" +
                        "当前停在 ${snap.appName} · ${snap.pageTitle}。",
                    snapshot = snap
                )
            }
            val beforeSignature = PhoneControlLogic.signature(snap)
            if (!swipeUp(actorIsModel)) {
                return PhoneActionResult(
                    ok = false, code = "swipe_failed",
                    message = "上滑手势没派发成功（无障碍手势可能未开启），滚动查找「$text」中止。",
                    snapshot = snap
                )
            }
            scrolls++
            val after = waitForStable() ?: return PhoneActionResult(
                ok = false, code = "no_snapshot",
                message = "上滑后读不到屏幕，滚动查找「$text」中止。",
                snapshot = snap
            )
            // 正式读屏做敏感守卫，并作为下一轮查找的当前屏。
            val guarded = snapshot() ?: after
            if (PhoneControlLogic.signature(after) == beforeSignature) {
                val bottomCandidates = PhoneControlLogic.candidates(guarded.nodes, text)
                if (bottomCandidates.isNotEmpty() && !guarded.sensitive) {
                    return PhoneActionResult(
                        ok = true, code = "found",
                        message = "滑到底部找到「$text」共 ${bottomCandidates.size} 个候选：" +
                            describeCandidates(bottomCandidates),
                        candidates = bottomCandidates,
                        snapshot = guarded
                    )
                }
                return PhoneActionResult(
                    ok = false, code = "not_found",
                    message = "滚动查找「$text」：上滑后页面不再变化，已到底，仍没找到。" +
                        "当前停在 ${guarded.appName} · ${guarded.pageTitle}。",
                    snapshot = guarded
                )
            }
            snap = guarded
        }
    }

    // ---------------------------------------------------------------- 手势

    private fun dispatchPath(path: Path, durationMs: Long): Boolean {
        if (Build.VERSION.SDK_INT < 24) return false
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, durationMs))
            .build()
        // 只确认手势已派发，不阻塞等完成回调：主线程调用时等回调会死锁，
        // 动作效果由随后的 waitForStable 读屏验证。
        return try {
            dispatchGesture(gesture, null, null)
        } catch (e: Exception) {
            false
        }
    }

    private fun gestureTap(xPx: Float, yPx: Float): Boolean {
        val path = Path().apply { moveTo(xPx, yPx) }
        return dispatchPath(path, 60)
    }

    /**
     * 归一化坐标点按（0..1），展开态主人接管点画面时映射到主屏。
     * 默认是主人自己的动作，不走模型闸门；actorIsModel=true 时按 TAP 闸门拦。
     */
    fun tapAtNormalized(x: Float, y: Float, actorIsModel: Boolean = false): Boolean {
        if (actorIsModel && gated(ToolActionKind.TAP) != null) return false
        val metrics = resources.displayMetrics
        val xPx = x.coerceIn(0f, 1f) * metrics.widthPixels
        val yPx = y.coerceIn(0f, 1f) * metrics.heightPixels
        return gestureTap(xPx, yPx)
    }

    /** 手势上滑一屏（屏幕中下到中上）。模型动作走 SWIPE 闸门。 */
    fun swipeUp(actorIsModel: Boolean = true): Boolean {
        if (actorIsModel && gated(ToolActionKind.SWIPE) != null) return false
        val metrics = resources.displayMetrics
        val x = metrics.widthPixels * 0.5f
        val path = Path().apply {
            moveTo(x, metrics.heightPixels * 0.75f)
            lineTo(x, metrics.heightPixels * 0.30f)
        }
        return dispatchPath(path, 350)
    }

    // ---------------------------------------------------------------- 输入与导航

    /** 向当前输入焦点填文字。模型动作走 TYPE 闸门；旧调用默认按模型动作拦。 */
    fun inputText(s: String, actorIsModel: Boolean = true): Boolean {
        if (actorIsModel && gated(ToolActionKind.TYPE) != null) return false
        val root = rootInActiveWindow ?: return false
        val focused = root.findFocus(AccessibilityNodeInfo.FOCUS_INPUT) ?: return false
        val args = Bundle().apply {
            putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, s)
        }
        return focused.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args)
    }

    /** 系统返回。模型动作走 BACK 闸门。 */
    fun back(actorIsModel: Boolean = true): Boolean {
        if (actorIsModel && gated(ToolActionKind.BACK) != null) return false
        return performGlobalAction(GLOBAL_ACTION_BACK)
    }

    /** 回桌面。没有单独的 HOME 闸门种类，按 BACK 同级导航闸门拦模型动作。 */
    fun home(actorIsModel: Boolean = true): Boolean {
        if (actorIsModel && gated(ToolActionKind.BACK) != null) return false
        return performGlobalAction(GLOBAL_ACTION_HOME)
    }

    // ---------------------------------------------------------------- 截图与 OCR

    /**
     * 无障碍截图（API 30+），回调在单线程 executor 上，不阻塞主线程。
     * 返回软件 Bitmap 副本（硬件缓冲已释放），失败返回 null。
     * 注意系统对无障碍截图有限频，连续高频调用可能失败。
     */
    suspend fun screenshotBitmap(): Bitmap? {
        if (Build.VERSION.SDK_INT < 30) return null
        return suspendCancellableCoroutine { cont ->
            requestScreenshot { bitmap ->
                if (cont.isActive) cont.resume(bitmap)
            }
        }
    }

    private fun requestScreenshot(onResult: (Bitmap?) -> Unit) {
        if (Build.VERSION.SDK_INT < 30) {
            onResult(null)
            return
        }
        val executor = Executors.newSingleThreadExecutor()
        try {
            takeScreenshot(
                Display.DEFAULT_DISPLAY,
                executor,
                object : TakeScreenshotCallback {
                    override fun onSuccess(result: ScreenshotResult) {
                        val bitmap = try {
                            val hardware = Bitmap.wrapHardwareBuffer(
                                result.hardwareBuffer, result.colorSpace
                            )
                            // 拷成软件 Bitmap：硬件 Bitmap 不能压缩存文件，ML Kit 也不一定吃。
                            hardware?.copy(Bitmap.Config.ARGB_8888, false)
                        } catch (e: Exception) {
                            null
                        } finally {
                            try {
                                result.hardwareBuffer.close()
                            } catch (e: Exception) {
                            }
                        }
                        executor.shutdown()
                        onResult(bitmap)
                    }

                    override fun onFailure(errorCode: Int) {
                        executor.shutdown()
                        onResult(null)
                    }
                }
            )
        } catch (e: Exception) {
            executor.shutdown()
            onResult(null)
        }
    }

    /**
     * 截图并用 ML Kit 中文离线 OCR 识别当前屏文字，返回文字或失败原因。
     * 这是模型读屏兜底：敏感页或闸门不允许截图时拒绝，不把敏感文字读给模型。
     */
    suspend fun ocrCurrentScreen(): String {
        val runState = DisplaySessionStore.state.value.runState
        if (runState == DisplayRunState.SENSITIVE_PAUSED || lastSnapshot?.sensitive == true) {
            return "OCR 已拒绝：当前是敏感页面，已暂停并遮黑，等主人确认继续后再识别。"
        }
        if (!ToolGate.canModelAct(runState, ToolActionKind.SCREENSHOT)) {
            return "OCR 已拒绝：当前状态 $runState 不允许模型截图。"
        }
        val bitmap = screenshotBitmap()
            ?: return "OCR 失败：截图没拿到（需 Android 11 以上且无障碍截图可用，" +
                "也可能被系统截图限频，稍等再试）。"
        val recognizer = TextRecognition.getClient(
            ChineseTextRecognizerOptions.Builder().build()
        )
        return try {
            suspendCancellableCoroutine { cont ->
                recognizer.process(InputImage.fromBitmap(bitmap, 0))
                    .addOnSuccessListener { text ->
                        if (cont.isActive) {
                            cont.resume(
                                text.text.ifBlank { "（OCR 未识别出文字）" }
                            )
                        }
                    }
                    .addOnFailureListener { e ->
                        if (cont.isActive) cont.resume("OCR 失败：${e.message}")
                    }
            }
        } catch (e: Exception) {
            "OCR 失败：${e.message}"
        } finally {
            recognizer.close()
        }
    }

    /**
     * 截一帧存进 PreviewFrameStore 供过程卡预览（阶段一主屏帧，短边缩到 720 以内）。
     * 敏感页不清帧不行：直接遮黑并返回 false，不把敏感画面留给预览。
     */
    suspend fun capturePreviewFrame(): Boolean {
        val runState = DisplaySessionStore.state.value.runState
        if (runState == DisplayRunState.SENSITIVE_PAUSED || lastSnapshot?.sensitive == true) {
            PreviewFrameStore.clear()
            return false
        }
        val bitmap = screenshotBitmap() ?: return false
        val shortEdge = min(bitmap.width, bitmap.height)
        val scaled = if (shortEdge > 720) {
            val ratio = 720f / shortEdge
            Bitmap.createScaledBitmap(
                bitmap,
                (bitmap.width * ratio).toInt().coerceAtLeast(1),
                (bitmap.height * ratio).toInt().coerceAtLeast(1),
                true
            )
        } else {
            bitmap
        }
        PreviewFrameStore.update(scaled)
        if (scaled !== bitmap) bitmap.recycle()
        return true
    }

    /** 截图存数据家 sandbox（API 30+ 无障碍截图），成功返回 true。兼容旧调用。 */
    fun screenshotToSandbox(): Boolean {
        if (Build.VERSION.SDK_INT < 30) return false
        var ok = false
        val latch = CountDownLatch(1)
        requestScreenshot { bitmap ->
            try {
                if (bitmap != null) {
                    val dir = File(filesDir, "omega-home/sandbox").apply { mkdirs() }
                    val file = File(dir, "screenshot-${System.currentTimeMillis()}.png")
                    FileOutputStream(file).use {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
                    }
                    ok = file.exists() && file.length() > 0
                }
            } catch (e: Exception) {
                ok = false
            } finally {
                latch.countDown()
            }
        }
        latch.await(5, TimeUnit.SECONDS)
        return ok
    }
}
