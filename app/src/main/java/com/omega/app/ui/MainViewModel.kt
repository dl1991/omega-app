package com.omega.app.ui

import android.app.Application
import android.os.Build
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.omega.app.core.OmegaCore
import com.omega.app.data.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Message(val who: String, val text: String)

class MainViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = Repository(app)

    private val _messages = MutableStateFlow(
        listOf(Message("核心", "Omega 已启动。一个核心，其他转换。统一管理，自治执行，高风险你拍板。"))
    )
    val messages: StateFlow<List<Message>> = _messages

    private val _pendingApproval = MutableStateFlow<String?>(null)
    val pendingApproval: StateFlow<String?> = _pendingApproval

    private val _busy = MutableStateFlow(false)
    val busy: StateFlow<Boolean> = _busy

    var gateway: String get() = repo.gateway; set(v) { repo.gateway = v }
    var model: String get() = repo.model; set(v) { repo.model = v }

    fun memory(): List<String> = repo.memory()
    fun events(): List<String> = repo.events()
    fun clearMemory() { repo.clearMemory(); say("核心", "记忆已清空。") }

    private fun say(who: String, text: String) {
        _messages.value = _messages.value + Message(who, OmegaCore.scrub(text))
    }

    fun send(text: String) {
        val t = text.trim()
        if (t.isEmpty() || _busy.value) return
        say("主人", t)
        repo.event("task", "收到任务：$t")
        if (OmegaCore.isHighRisk(t)) {
            _pendingApproval.value = t
            say("状态卡", "含高风险动作，已停在审批闸门。批准才执行。")
            repo.event("approval", "等待批准：$t")
            return
        }
        run(t)
    }

    fun approve(ok: Boolean) {
        val t = _pendingApproval.value ?: return
        _pendingApproval.value = null
        if (!ok) {
            say("状态卡", "已拒绝，任务取消：$t")
            repo.event("approval", "已拒绝：$t")
            return
        }
        say("状态卡", "已批准，开始执行。")
        repo.event("approval", "已批准：$t")
        run(t)
    }

    private fun run(text: String) {
        val role = OmegaCore.pickRole(text)
        say("状态卡", "规划：生成子智能体「$role」→ 调工具 → 验证 → 回报。")
        viewModelScope.launch {
            _busy.value = true
            try {
                val result = when {
                    text.startsWith("记住") -> {
                        val memo = text.removePrefix("记住").trim()
                        repo.remember(memo); "已记入记忆：$memo"
                    }
                    text.contains("几点") || text.contains("时间") ->
                        "现在是 " + SimpleDateFormat("yyyy-MM-dd HH:mm:ss EEEE", Locale.CHINA).format(Date())
                    text.contains("文件") -> {
                        val f = File(repo.sandboxDir, "test.txt")
                        f.writeText("Omega 沙箱写入测试 ${Date()}")
                        "沙箱真写入成功：${f.absolutePath}，读回：${f.readText()}"
                    }
                    text.contains("设备") ->
                        "设备：${Build.MANUFACTURER} ${Build.MODEL}，安卓 ${Build.VERSION.RELEASE}"
                    else -> repo.chat(text)
                }
                say(role, result)
                say("状态卡", "任务完成。经验已沉淀。")
                repo.event("task", "完成：$text")
            } finally {
                _busy.value = false
            }
        }
    }
}
