package com.omegabot.next.vscreen

// 【新增】WindowManager 悬浮层宿主：一个胶囊窗 + 一个展开窗（展开窗内部切换多个虚拟屏，
// 不为每个虚拟屏各开一个系统窗 —— 多个 TYPE_APPLICATION_OVERLAY 叠加会让 z-order 与触摸穿透失控）。
//
// 关键 flags：
//  胶囊：WRAP_CONTENT + FLAG_NOT_FOCUSABLE + FLAG_NOT_TOUCH_MODAL + FLAG_LAYOUT_NO_LIMITS
//        → 只有胶囊本身那块区域吃触摸，其余全部穿透；永不抢输入法/返回键焦点。
//  展开：固定尺寸卡片（屏宽 92% × 62%）+ FLAG_NOT_FOCUSABLE + FLAG_WATCH_OUTSIDE_TOUCH
//        → 点卡片外 = 收起（不吃掉那次点击，底下 App 照常收到）；不可聚焦 = 不拦返回手势/返回键，
//          返回仍归前台 App（系统手势冲突的根治办法）；收起靠卡片右上“收起”或点外部。
//  位置避让：胶囊吸边时让出 systemGestures insets（左右边缘返回手势区），只吸在边缘内侧 8dp。
// Android 差异：
//  • 8.0+ 必须 TYPE_APPLICATION_OVERLAY（PHONE/SYSTEM_ALERT 类型已禁用）。
//  • 悬浮窗权限 Settings.canDrawOverlays；无权限时不弹窗、不崩，只在功能页显示“去授权”行。
//  • 12+ 不可信触摸拦截只针对 FLAG_NOT_TOUCHABLE 的覆盖窗；我们的窗都可触摸且 WRAP_CONTENT 不覆盖全屏，不受影响。
//  • 后台启动 Activity 限制（10+）：展开/接管都在 overlay 内完成，不 startActivity，不触发该限制。

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.PixelFormat
import android.provider.Settings
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ComposeView
import androidx.lifecycle.*
import androidx.savedstate.SavedStateRegistry
import androidx.savedstate.SavedStateRegistryController
import androidx.savedstate.SavedStateRegistryOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner

class OverlayHost(private val context: Context) {
    private val wm = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private var capsuleView: ComposeView? = null
    private var expandedView: ComposeView? = null
    private val owner = OverlayOwner()

    fun canDraw() = Settings.canDrawOverlays(context)

    private fun baseParams(w: Int, h: Int) = WindowManager.LayoutParams(
        w, h,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
            WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
        PixelFormat.TRANSLUCENT,
    ).apply {
        gravity = Gravity.TOP or Gravity.START
    }

    val capsuleParams = baseParams(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT)

    fun showCapsule(content: @Composable () -> Unit) {
        if (!canDraw()) return
        if (capsuleView == null) {
            capsuleView = compose(content)
            wm.addView(capsuleView, capsuleParams)
        }
    }

    fun moveCapsule(x: Int, y: Int) { capsuleView?.let { capsuleParams.x = x; capsuleParams.y = y; wm.updateViewLayout(it, capsuleParams) } }

    @SuppressLint("ClickableViewAccessibility")
    fun showExpanded(onOutside: () -> Unit, content: @Composable () -> Unit) {
        if (!canDraw() || expandedView != null) return
        val dm = context.resources.displayMetrics
        val p = baseParams((dm.widthPixels * 0.92f).toInt(), (dm.heightPixels * 0.62f).toInt()).apply {
            flags = flags or WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH
            gravity = Gravity.CENTER
            windowAnimations = android.R.style.Animation_Dialog
        }
        expandedView = compose(content).also { v ->
            v.setOnTouchListener { _, ev -> if (ev.actionMasked == MotionEvent.ACTION_OUTSIDE) onOutside(); false }
            wm.addView(v, p)
        }
    }

    fun hideExpanded() { expandedView?.let { runCatching { wm.removeViewImmediate(it) } }; expandedView = null }
    fun hideCapsule() { capsuleView?.let { runCatching { wm.removeViewImmediate(it) } }; capsuleView = null }
    fun hideAll() { hideExpanded(); hideCapsule() }

    private fun compose(content: @Composable () -> Unit) = ComposeView(context).apply {
        setViewTreeLifecycleOwner(owner)
        setViewTreeViewModelStoreOwner(owner)
        setViewTreeSavedStateRegistryOwner(owner)
        setContent(content)
        // 无障碍：胶囊可被 TalkBack 读出
        importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_YES
    }

    /** 悬浮层里的 ComposeView 没有 Activity，需要自备 Lifecycle/SavedState/ViewModelStore。 */
    private class OverlayOwner : LifecycleOwner, ViewModelStoreOwner, SavedStateRegistryOwner {
        private val reg = LifecycleRegistry(this)
        private val ssc = SavedStateRegistryController.create(this)
        override val lifecycle: Lifecycle get() = reg
        override val viewModelStore = ViewModelStore()
        override val savedStateRegistry: SavedStateRegistry get() = ssc.savedStateRegistry
        init { ssc.performRestore(null); reg.currentState = Lifecycle.State.RESUMED }
    }
}
