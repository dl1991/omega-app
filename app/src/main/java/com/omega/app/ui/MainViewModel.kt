package com.omega.app.ui

import android.app.Application
import android.os.Build
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.omega.app.core.OmegaCore
import com.omega.app.data.Repository
import com.omega.app.core.Evolution
import com.omega.app.hands.OmegaAccessibilityService
import com.omega.app.sandbox.SandboxRunner
import com.omega.app.account.AccountLedger
import com.omega.app.account.AccountEntry
import android.speech.tts.TextToSpeech
import java.util.Locale
import kotlinx.coroutines.delay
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
    private val evolution = Evolution(repo.homeDir())
    private val sandbox = SandboxRunner(repo.sandboxDir)
    private val accounts = AccountLedger(repo.homeDir())
    private var tts: TextToSpeech? = null
    var voiceOn: Boolean
        get() = repo.voiceOn
        set(v) { repo.voiceOn = v }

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
        if (repo.voiceOn && who != "主人" && who != "状态卡") speak(text)
    }

    private fun speak(text: String) {
        if (tts == null) {
            tts = TextToSpeech(getApplication()) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    tts?.language = Locale.CHINA
                    tts?.speak(text, TextToSpeech.QUEUE_ADD, null, "omega")
                }
            }
        } else {
            tts?.speak(text, TextToSpeech.QUEUE_ADD, null, "omega")
        }
    }

    fun toggleVoice(): String {
        repo.voiceOn = !repo.voiceOn
        return if (repo.voiceOn) "语音播报已开。" else "语音播报已关。"
    }

    fun testModel() {
        viewModelScope.launch {
            _busy.value = true
            try { say("核心", repo.chat("只回两个字：通了")) }
            finally { _busy.value = false }
        }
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
                    text.contains("读屏") || text.contains("屏幕") ->
                        OmegaAccessibilityService.instance?.readScreen()
                            ?: "手脚未开启：去系统设置无障碍里打开 Omega 手脚，再回来读屏。"
                    text.startsWith("点击") -> {
                        val target = text.removePrefix("点击").trim()
                        val ok = OmegaAccessibilityService.instance?.clickByText(target) ?: false
                        if (ok) "已点击：$target" else "没点到：$target（手脚未开或屏幕上没有）"
                    }
                    text.startsWith("运行") -> {
                        val cmd = text.removePrefix("运行").trim()
                        sandbox.run(listOf("sh", "-c", cmd))
                    }
                    text.startsWith("教训") -> {
                        val lesson = text.removePrefix("教训").trim()
                        if (evolution.proposeLesson(lesson)) "教训已自动生效（能回滚）：$lesson"
                        else "这条含高风险，先批准再沉淀。"
                    }
                    text.contains("回滚") ->
                        if (evolution.rollback()) "已回滚到上一版教训。" else "没有可回滚的备份。"
                    text.startsWith("账号") -> {
                        val parts = text.removePrefix("账号").trim().split(" ")
                        if (parts.size >= 2) {
                            accounts.add(AccountEntry(parts[0], parts[1], parts.getOrElse(2) { "" }))
                            "账号已记入台账（密码不落盘）：${parts[0]} ${parts[1]}"
                        } else {
                            "账号台账：" + accounts.list().joinToString("；") { "${it.service} ${it.account}" }
                                .ifBlank { "（空）" }
                        }
                    }
                    text.contains("技能") ->
                        "已沉淀技能：" + evolution.skills().joinToString("、").ifBlank { "（暂无）" }
                    text.startsWith("提醒") -> {
                        val mins = Regex("(\d+)\s*分钟").find(text)?.groupValues?.get(1)?.toLongOrNull() ?: 1L
                        val what = text.removePrefix("提醒").trim()
                        viewModelScope.launch {
                            delay(mins * 60_000)
                            say("日常管家", "提醒时间到：$what")
                            repo.event("reminder", what)
                        }
                        "好，${mins}分钟后提醒你：$what"
                    }
                    text.contains("简报") || text.contains("今天") ->
                        "今日简报：记忆 ${repo.memory().size} 条，事件 ${repo.events().size} 条，" +
                        "技能 ${evolution.skills().size} 个，账号 ${accounts.list().size} 个。" +
                        "最近记忆：" + (repo.memory().lastOrNull() ?: "无")
                    text.startsWith("找记忆") || text.startsWith("搜记忆") -> {
                        val q = text.substring(3).trim()
                        val hits = repo.memory().filter { it.contains(q) }
                        if (hits.isEmpty()) "记忆里没找到：$q" else "找到：\n" + hits.joinToString("\n")
                    }
                    text.contains("语音") -> toggleVoice()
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
