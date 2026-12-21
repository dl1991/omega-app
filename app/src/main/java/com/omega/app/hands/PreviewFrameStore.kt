package com.omega.app.hands

import android.graphics.Bitmap
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * 过程卡预览帧的单一存放处（阶段一：无障碍截图的主屏帧）。
 * 过程卡/展开态订阅 [frame] 显示最新帧；敏感页时由手脚层 [clear] 遮黑。
 * 只存最新一帧，不做帧队列，避免预览拖慢任务本身。
 */
object PreviewFrameStore {

    private val _frame = MutableStateFlow<Bitmap?>(null)

    /** 最新预览帧，null 表示暂无帧或敏感页已遮黑。 */
    val frame: StateFlow<Bitmap?> = _frame.asStateFlow()

    private val _updatedAt = MutableStateFlow(0L)

    /** 最新帧的更新时间（毫秒时间戳），0 表示从未更新。 */
    val updatedAt: StateFlow<Long> = _updatedAt.asStateFlow()

    fun update(bitmap: Bitmap) {
        _frame.value = bitmap
        _updatedAt.value = System.currentTimeMillis()
    }

    /** 遮黑：敏感页或任务结束时清掉预览帧，不留旧画面。 */
    fun clear() {
        _frame.value = null
        _updatedAt.value = System.currentTimeMillis()
    }
}
