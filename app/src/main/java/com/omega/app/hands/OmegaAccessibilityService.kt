package com.omega.app.hands

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.os.Bundle

/**
 * 手脚重整为核心工具：只听核心派活，不自己规划、不自己对外。
 * 读屏、点按、输入。敏感应用防护：密码框不读内容。
 */
class OmegaAccessibilityService : AccessibilityService() {

    companion object {
        var instance: OmegaAccessibilityService? = null
    }

    override fun onServiceConnected() {
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // 事件只上报核心事件流，不在此自主行动。
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        instance = null
        super.onDestroy()
    }

    /** 读当前屏幕文字，密码框跳过。 */
    fun readScreen(): String {
        val root = rootInActiveWindow ?: return "（无活动窗口）"
        val sb = StringBuilder()
        collect(root, sb)
        return sb.toString().ifBlank { "（屏幕无文字）" }
    }

    private fun collect(node: AccessibilityNodeInfo, sb: StringBuilder) {
        if (!node.isPassword) {
            node.text?.let { if (it.isNotBlank()) sb.append(it).append("\n") }
            node.contentDescription?.let { if (it.isNotBlank()) sb.append(it).append("\n") }
        }
        for (i in 0 until node.childCount) {
            node.getChild(i)?.let { collect(it, sb) }
        }
    }

    /** 按文字点按，找不到返回 false。 */
    fun clickByText(text: String): Boolean {
        val root = rootInActiveWindow ?: return false
        val nodes = root.findAccessibilityNodeInfosByText(text)
        for (node in nodes) {
            var target: AccessibilityNodeInfo? = node
            while (target != null && !target.isClickable) target = target.parent
            if (target != null && target.performAction(AccessibilityNodeInfo.ACTION_CLICK)) {
                return true
            }
        }
        return false
    }

    fun inputText(s: String): Boolean {
        val root = rootInActiveWindow ?: return false
        val focused = root.findFocus(AccessibilityNodeInfo.FOCUS_INPUT) ?: return false
        val args = Bundle().apply {
            putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, s)
        }
        return focused.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args)
    }

    /** 截图存数据家 sandbox（API 30+ 无障碍截图），成功返回 true。 */
    fun screenshotToSandbox(): Boolean {
        if (android.os.Build.VERSION.SDK_INT < 30) return false
        return try {
            var ok = false
            val latch = java.util.concurrent.CountDownLatch(1)
            takeScreenshot(android.view.Display.DEFAULT_DISPLAY,
                java.util.concurrent.Executors.newSingleThreadExecutor(),
                object : TakeScreenshotCallback {
                    override fun onSuccess(result: ScreenshotResult) {
                        try {
                            val bmp = android.graphics.Bitmap.wrapHardwareBuffer(result.hardwareBuffer, result.colorSpace)
                            val dir = java.io.File(filesDir, "omega-home/sandbox").apply { mkdirs() }
                            val f = java.io.File(dir, "screenshot-${System.currentTimeMillis()}.png")
                            java.io.FileOutputStream(f).use { bmp?.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, it) }
                            ok = f.exists() && f.length() > 0
                        } catch (e: Exception) {}
                        latch.countDown()
                    }
                    override fun onFailure(errorCode: Int) { latch.countDown() }
                })
            latch.await(5, java.util.concurrent.TimeUnit.SECONDS); ok
        } catch (e: Exception) { false }
    }
    fun back(): Boolean = performGlobalAction(GLOBAL_ACTION_BACK)
    fun home(): Boolean = performGlobalAction(GLOBAL_ACTION_HOME)
}
