package com.omega.app.ui

import android.app.Application
import android.os.Build
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.omega.app.core.OmegaCore
import com.omega.app.core.OmegaActivityFeed
import com.omega.app.core.OmegaEngine
import com.omega.app.core.*
import com.omega.app.hands.PreviewFrameStore
import com.omega.app.data.Repository
import com.omega.app.data.ChatSession
import com.omega.app.data.ModelCatalog
import com.omega.app.data.Provider
import com.omega.app.core.Evolution
import com.omega.app.hands.OmegaAccessibilityService
import com.omega.app.sandbox.SandboxRunner
import com.omega.app.account.AccountLedger
import com.omega.app.account.AccountEntry
import com.omega.app.features.*
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.speech.tts.TextToSpeech
import android.content.Intent
import android.net.Uri
import java.net.URL
import java.util.Locale
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date

data class Message(val who: String, val text: String, val at: Long = System.currentTimeMillis())

/** 过程卡真状态（旧 omega 过程卡 × Hermes 动效）：步骤是真执行分支，用时真计时 */
data class TaskStepState(val label: String, val done: Boolean, val seconds: String = "")
data class TaskState(
    val title: String = "",
    val currentStep: String = "",
    val steps: List<TaskStepState> = emptyList(),
    val toolLabel: String = "",
    val startedAt: Long = 0L,
    val running: Boolean = false,
    val finishedNote: String = "",
    val intentLabel: String = "",
    val verifyText: String = "",
)

class MainViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = Repository(app)
    private val evolution = Evolution(repo.homeDir())
    private val sandbox = SandboxRunner(repo.sandboxDir)
    private val accounts = AccountLedger(repo.homeDir())
    val browserStore = BrowserStore(repo.homeDir())
    val scheduleStore = ScheduleStore(repo.homeDir())
    val pluginStore = PluginStore(repo.homeDir())
    val goalStore = GoalStore(repo.homeDir())
    val terminalEngine = TerminalEngine(app, repo.homeDir(), repo.sandboxDir)
    fun homeDir() = repo.homeDir()
    fun sandboxDir() = repo.sandboxDir
    // 定时任务：落盘 + AlarmManager + schedules.txt 供开机恢复
    fun addSchedule(title:String, delayMin:Long, daily:Boolean=false):String{
        val at=System.currentTimeMillis()+delayMin*60_000
        val t=scheduleStore.add(title.replace("|"," "),at,daily)
        syncSchedulesFile(); AlarmReceiver.schedule(getApplication(),t.id,at,t.title)
        repo.event("reminder","定时：$title ${delayMin}分钟后"); return "已设定时：$title，${delayMin}分钟后通知你。"
    }
    fun removeSchedule(id:String){ scheduleStore.remove(id); AlarmReceiver.cancel(getApplication(),id); syncSchedulesFile() }
    private fun syncSchedulesFile(){ File(repo.homeDir(),"schedules.txt").writeText(scheduleStore.list().joinToString("\n"){it.id+"|"+it.atMillis+"|"+it.title.replace("|"," ")}) }
    // 技能导入：文本落盘为技能，可在对话按名调用
    fun importSkill(name:String,content:String):String{ evolution.saveSkill(name.trim().ifBlank{"导入技能"},content); repo.event("task","导入技能：$name"); return "技能已导入：$name" }
    fun skillContent(name:String):String{ val f=File(File(repo.homeDir(),"skills"),name); return if(f.exists()) f.readText() else "" }
    // 插件
    fun importPlugin(text:String):String{ val r=pluginStore.importManifest(text); return r.fold({"插件已装载："+it.name+"，启用="+it.enabled},{"装载拒绝："+it.message}) }
    // 目标
    fun addGoal(t:String)=goalStore.add(t)
    // 邮箱接码：配置存 prefs 脱敏，授权码本机
    private val prefs2 get()=getApplication<Application>().getSharedPreferences("omega",Context.MODE_PRIVATE)
    var mailHost:String get()=prefs2.getString("mail_host","imap.163.com")?:"imap.163.com"; set(v)=prefs2.edit().putString("mail_host",v).apply()
    var mailUser:String get()=prefs2.getString("mail_user","")?:""; set(v)=prefs2.edit().putString("mail_user",v).apply()
    fun setMailPass(v:String)=prefs2.edit().putString("mail_pass",v).apply()
    fun maskedMail()=CodeExtract.maskEmail(mailUser)
    private val _mailNote=MutableStateFlow(""); val mailNote:StateFlow<String> = _mailNote
    fun fetchMailCode(){ viewModelScope.launch{ _mailNote.value="正在取码…"; _mailNote.value=MailCode.fetchLatestCode(mailHost,mailUser,prefs2.getString("mail_pass","")?:"") } }
    // 文件真管理
    fun createFile(name:String,content:String):String{ val f=File(repo.sandboxDir,name.replace("/","_")); f.writeText(content); return "已新建："+f.name }
    fun deleteFile(name:String):Boolean=File(repo.sandboxDir,name).delete()
    fun readFile(name:String):String{ val f=File(repo.sandboxDir,name); return if(f.exists()) f.readText().take(4000) else "文件不存在" }
    // 子智能体真派活：带角色走模型/本地命令
    fun dispatch(role:String,task:String){ say("主人","[$role] $task"); repo.event("task","派活$role：$task"); viewModelScope.launch{ _busy.value=true; try{ say(role, repo.chat("你现在是子智能体："+role+"。只做这件："+task, extraSystem = extraSystem())) } finally{_busy.value=false} } }
    fun sayPublic(who:String,text:String)=say(who,text)

    private var tts: TextToSpeech? = null
    var voiceOn: Boolean
        get() = repo.voiceOn
        set(v) { repo.voiceOn = v }

    // 多会话：启动恢复上次会话，无则新建
    private val _sessions = MutableStateFlow<List<ChatSession>>(emptyList())
    val sessions: StateFlow<List<ChatSession>> = _sessions
    private val _currentId = MutableStateFlow("")
    val currentId: StateFlow<String> = _currentId
    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages
    val currentTitle: String get() = _sessions.value.firstOrNull { it.id == _currentId.value }?.title ?: "新会话"

    init {
        var all = repo.sessions.list()
        if (all.isEmpty()) all = listOf(repo.sessions.create("新会话"))
        val cur = all.firstOrNull { it.id == repo.currentSessionId } ?: all.first()
        _sessions.value = all; _currentId.value = cur.id; repo.currentSessionId = cur.id
        _messages.value = cur.messages.map { Message(it.first, it.second) }
            .ifEmpty { listOf(Message("核心", "Omega 已启动。一个核心，其他转换。统一管理，自治执行，高风险你拍板。")) }
        checkGateway()
    }
    private fun persist() {
        val id = _currentId.value; if (id.isBlank()) return
        val old = repo.sessions.load(id)
        val firstUser = _messages.value.firstOrNull { it.who == "主人" }?.text
        val title = if (old == null || old.title == "新会话") (firstUser?.take(18) ?: "新会话") else old.title
        repo.sessions.save(ChatSession(id, title, System.currentTimeMillis(),
            _messages.value.map { it.who to it.text }))
        _sessions.value = repo.sessions.list()
    }
    fun newSession() {
        persist()
        val s = repo.sessions.create("新会话")
        _currentId.value = s.id; repo.currentSessionId = s.id
        _messages.value = listOf(Message("核心", "新会话。说一句就办。"))
        persist()
    }
    fun switchSession(id: String) {
        if (id == _currentId.value) return
        persist()
        val s = repo.sessions.load(id) ?: return
        _currentId.value = id; repo.currentSessionId = id
        _messages.value = s.messages.map { Message(it.first, it.second) }
            .ifEmpty { listOf(Message("核心", "这个会话还没有消息。")) }
    }
    fun deleteSession(id: String) {
        repo.sessions.delete(id)
        var all = repo.sessions.list()
        if (all.isEmpty()) all = listOf(repo.sessions.create("新会话"))
        _sessions.value = all
        if (id == _currentId.value) {
            val cur = all.first(); _currentId.value = cur.id; repo.currentSessionId = cur.id
            _messages.value = cur.messages.map { Message(it.first, it.second) }
                .ifEmpty { listOf(Message("核心", "新会话。说一句就办。")) }
        }
    }
    fun renameSession(id: String, title: String) {
        repo.sessions.rename(id, title); _sessions.value = repo.sessions.list()
    }
    fun searchSessions(q: String) = repo.sessions.search(q)

    private val _pendingApproval = MutableStateFlow<String?>(null)
    val pendingApproval: StateFlow<String?> = _pendingApproval

    private val _busy = MutableStateFlow(false)
    val busy: StateFlow<Boolean> = _busy

    private val _taskState = MutableStateFlow(TaskState())
    val taskState: StateFlow<TaskState> = _taskState
    private var runJob: Job? = null

    /** 停止真取消当前任务协程 */
    fun stopTask() {
        DisplaySessionStore.dispatch(DisplayEvent.STOP)
        val job = runJob ?: return
        runJob = null
        job.cancel()
        val st = _taskState.value
        _taskState.value = st.copy(running = false, currentStep = "已停止",
            steps = st.steps.map { if (it.done) it else it.copy(done = true, seconds = "已停") },
            finishedNote = "")
        _busy.value = false
        say("状态卡", "已停止：${st.title}")
        repo.event("task", "已停止：${st.title}")
    }

    private fun toolLabelFor(text: String): String = when {
        text.startsWith("记住") -> "写入记忆"
        text.contains("几点") || text.contains("时间") -> "读取时间"
        text.startsWith("运行") -> "沙箱终端"
        text.startsWith("教训") || text.contains("回滚") -> "进化沉淀"
        text.startsWith("账号") -> "账号台账"
        text.startsWith("沉淀技能") || text.contains("技能") -> "技能库"
        text.startsWith("提醒") -> "定时提醒"
        text.contains("简报") || text.contains("今天") -> "今日简报"
        text.startsWith("找记忆") || text.startsWith("搜记忆") -> "搜索记忆"
        text.contains("读屏") || text.contains("屏幕") || text.startsWith("点击") ||
            text == "返回" || text == "主页" || text == "桌面" || text.startsWith("输入") -> "手机手脚"
        text.startsWith("打开网页") || text.startsWith("网页") -> "抓取网页"
        text.startsWith("打开") -> "打开应用"
        text.contains("文件") -> "沙箱文件"
        text.startsWith("算") -> "沙箱计算"
        text.startsWith("规划") -> "制定规划"
        text.startsWith("插件") -> "插件调用"
        text.contains("设备") -> "设备信息"
        else -> "模型对话 · $model"
    }

    private val _terminal = MutableStateFlow("")
    val terminal: StateFlow<String> = _terminal

    var gateway: String get() = repo.gateway; set(v) { repo.gateway = v }
    var model: String get() = repo.model; set(v) { repo.model = v }

    fun memory(): List<String> = repo.memory()
    fun events(): List<String> = repo.events()
    fun clearMemory() { repo.clearMemory(); say("核心", "记忆已清空。") }

    private fun say(who: String, text: String) {
        _messages.value = _messages.value + Message(who, OmegaCore.scrub(text))
        persist()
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

    fun briefing(): String =
        "记忆 ${repo.memory().size} 条，事件 ${repo.events().size} 条，技能 ${evolution.skills().size} 个。"
    fun providerList() = repo.providerList()
    fun upsertProvider(p: Provider) = repo.upsertProvider(p)
    fun deleteProvider(id: String) = repo.deleteProvider(id)
    fun useProvider(p: Provider) = repo.useProvider(p)
    fun currentProvider() = repo.currentProvider()
    fun groupModel(g: String) = repo.groupModel(g)
    fun setGroupModel(g: String, m: String) = repo.setGroupModel(g, m)
    fun applyGroup(g: String) = repo.applyGroup(g)
    val providerName: String get() = repo.providerName
    fun maskedKey() = ModelCatalog.maskKey(repo.apiKey())
    fun hasKey(provider: String): Boolean = repo.apiKey(provider).isNotBlank()
    fun maskedKeyFor(provider: String) = ModelCatalog.maskKey(repo.apiKey(provider))
    fun setApiKey(key: String) = repo.setApiKey(repo.providerName, key)
    fun setApiKeyFor(provider: String, key: String) = repo.setApiKey(provider, key)
    private val _modelIds = MutableStateFlow<List<String>>(emptyList())
    val modelIds: StateFlow<List<String>> = _modelIds
    private val _modelNote = MutableStateFlow("")
    val modelNote: StateFlow<String> = _modelNote
    fun fetchModels() {
        viewModelScope.launch {
            _modelNote.value = "正在拉取 ${repo.providerName} 模型列表…"
            val (ids, note) = repo.fetchModels()
            _modelIds.value = ids; _modelNote.value = note
            _gatewayOk.value = ids.isNotEmpty(); if (ids.isNotEmpty()) _gatewayNote.value = "网关已连通，拉到 ${ids.size} 个模型"
        }
    }
    private val _gatewayOk = MutableStateFlow<Boolean?>(null)
    val gatewayOk: StateFlow<Boolean?> = _gatewayOk
    private val _gatewayNote = MutableStateFlow("正在检查网关…")
    val gatewayNote: StateFlow<String> = _gatewayNote
    var pendingSection: String by mutableStateOf("")
    var pendingBrowserUrl: String = ""
    var pendingBrowserName: String = ""
    fun checkGateway() {
        viewModelScope.launch {
            val (ok, note) = repo.gatewayHealth()
            _gatewayOk.value = ok; _gatewayNote.value = note
        }
    }
    fun usageInfo() {
        viewModelScope.launch { _modelNote.value = repo.usageInfo() }
    }
    fun pickModel(id: String) { repo.model = id; _modelNote.value = "已选模型：$id" }
    fun sandboxFiles() = sandbox.listFiles()
    fun runSandbox(cmd: String) {
        viewModelScope.launch {
            _terminal.value = "$ " + cmd + "\n运行中…"
            val out = sandbox.run(listOf("sh", "-c", cmd))
            _terminal.value = "$ " + cmd + "\n" + out
            say("编程", out)
        }
    }
    fun skills() = evolution.skills()
    fun lessons() = evolution.lessons()
    fun saveSkill(name: String, content: String) = evolution.saveSkill(name, content)

    fun toggleVoice(): String {
        repo.voiceOn = !repo.voiceOn
        return if (repo.voiceOn) "语音播报已开。" else "语音播报已关。"
    }

    fun testModel() {
        viewModelScope.launch {
            _busy.value = true
            try { say("核心", repo.chat("只回两个字：通了", extraSystem = extraSystem())) }
            finally { _busy.value = false }
        }
    }

    fun send(text: String) {
        val t = text.trim()
        if (t.isEmpty() || _busy.value) return
        say("主人", t)
        repo.event("task", "收到任务：$t")
        val decision = IntentGate.classify(t, _busy.value)
        if (decision.kind == IntentKind.STOP) { stopTask(); say("状态卡", "已叫停。"); return }
        if (decision.kind == IntentKind.ACT && OmegaCore.isHighRisk(t)) {
            _pendingApproval.value = t
            say("状态卡", "含高风险动作，已停在审批闸门。批准才执行。")
            repo.event("approval", "等待批准：$t")
            return
        }
        run(t, decision)
    }

    fun approve(ok: Boolean) {
        if (approvePluginIfPending(ok)) return
        val t = _pendingApproval.value ?: return
        _pendingApproval.value = null
        if (!ok) {
            say("状态卡", "已拒绝，任务取消：$t")
            repo.event("approval", "已拒绝：$t")
            return
        }
        repo.event("approval", "已批准：$t")
        run(t, IntentGate.classify(t))
    }


    // ===== 四件修复：操控闭环 / 跟进换路 / 完成验证 / 虚拟屏三态 =====
    data class PhoneOutcome(val result: String, val criteria: List<String>, val evidence: String, val ok: Boolean = true)
    private fun addProgressStep(label: String, done: Boolean = true) {
        val st = _taskState.value
        _taskState.value = st.copy(currentStep = label,
            steps = (st.steps.map { if (it.done) it else it.copy(done = true, seconds = "") } +
                TaskStepState(label, done)).takeLast(6))
        DisplaySessionStore.update { it.copy(stepText = label,
            progressDone = (it.progressDone + 1).coerceAtMost(it.progressTotal.coerceAtLeast(3))) }
    }
    private fun updateDisplay(snap: ScreenSnapshot?, step: String, verify: String) {
        if (snap != null) DisplaySessionStore.update { it.copy(appName = snap.appName,
            pageTitle = snap.pageTitle, snapshotId = snap.id, stepText = step, verifyText = verify,
            verifyStatus = it.verifyStatus,
            sensitive = snap.sensitive) }
        else DisplaySessionStore.update { it.copy(stepText = step, verifyText = verify) }
        _taskState.value = _taskState.value.copy(verifyText = verify)
    }
    private suspend fun captureFrame() {
        try { OmegaAccessibilityService.instance?.capturePreviewFrame() } catch (e: Exception) {}
    }
    private suspend fun phoneOpen(name: String): PhoneOutcome {
        val pm = getApplication<Application>().packageManager
        val apps = pm.getInstalledApplications(0)
        val exact = apps.filter { pm.getApplicationLabel(it).toString() == name }
        val hits = if (exact.isNotEmpty()) exact else apps.filter { pm.getApplicationLabel(it).toString().contains(name) }
        if (hits.isEmpty()) return PhoneOutcome("没找到应用：$name（已查已装应用 ${apps.size} 个）",
            listOf(name), "已装应用里无「$name」")
        if (hits.size > 1 && exact.isEmpty()) {
            val names = hits.take(6).joinToString("、") { pm.getApplicationLabel(it).toString() }
            return PhoneOutcome("有多个相近应用，不乱开：$names。请说全名。", listOf(name), "候选：$names")
        }
        val hit = hits.first(); val label = pm.getApplicationLabel(hit).toString()
        val intent = pm.getLaunchIntentForPackage(hit.packageName)
            ?: return PhoneOutcome("这个应用打不开：$label", listOf(label), "无启动入口")
        if (!ToolGate.canModelAct(DisplaySessionStore.state.value.runState, ToolActionKind.OPEN))
            return PhoneOutcome("已暂停或接管中，不打开应用。先点继续或交还。", listOf(label), "工具闸门拦截")
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        getApplication<Application>().startActivity(intent)
        addProgressStep("打开$label，等页面稳定")
        val snap = withContext(Dispatchers.IO) { OmegaAccessibilityService.instance?.waitForStable(4000) }
        captureFrame()
        val evidence = snap?.let { "当前 App：${it.appName}，页面：${it.pageTitle}，读到 ${it.nodes.size} 个元素" }
            ?: "手脚未开，无法读屏验证"
        updateDisplay(snap, "已打开$label", evidence)
        return PhoneOutcome("已打开：$label", listOf(label), evidence + " " + (snap?.text?.take(300) ?: ""))
    }
    private suspend fun phoneClick(target: String): PhoneOutcome {
        val svc = OmegaAccessibilityService.instance
            ?: return PhoneOutcome("手脚未开启：去系统设置无障碍里打开 Omega 手脚。", listOf(target), "无障碍未开")
        addProgressStep("找「$target」并点击")
        var r = withContext(Dispatchers.IO) { svc.clickByTextSafe(target) }
        val strategies = mutableListOf<String>()
        if (!r.ok && r.code == "not_found") {
            val st = FollowUpPolicy.strategyFor(1) ?: "换路"
            strategies.add(st); addProgressStep("没找到，换路：$st")
            DisplaySessionStore.update { it.copy(toolFailure = "点击工具没找到「$target」，已改道：$st（不静默绕过）") }
            r = withContext(Dispatchers.IO) { svc.scrollFind(target) }
            if (r.ok && r.code == "found") {
                r = withContext(Dispatchers.IO) { svc.clickByTextSafe(target) }
            }
        }
        if (!r.ok && r.code == "not_found") {
            val st = FollowUpPolicy.strategyFor(3) ?: "OCR兜底"
            strategies.add(st); addProgressStep("仍没找到，换路：$st")
            DisplaySessionStore.update { it.copy(toolFailure = "滚动查找仍没找到「$target」，已改道：$st（不静默绕过）",
                verifyStatus = VerifyStatus.FAILED) }
            val ocr = try { svc.ocrCurrentScreen() } catch (e: Exception) { "" }
            captureFrame()
            val snap = r.snapshot
            updateDisplay(snap, "没点到$target", "OCR 读到：${ocr.take(120)}")
            return PhoneOutcome(
                if (ocr.contains(target)) "屏幕上有「$target」（OCR 读到），但无障碍节点点不到，不乱点坐标。换路已试：${strategies.joinToString("、")}。"
                else "没点到：$target。已换路试过：${strategies.joinToString("、")}，屏幕和 OCR 都没找到，未完成。",
                listOf(target), "OCR：${ocr.take(400)} 读屏：${snap?.text?.take(300) ?: ""}", ok = false)
        }
        captureFrame()
        val snap = r.snapshot
        val evidence = snap?.let { "当前 App：${it.appName}，页面：${it.pageTitle}，${r.message}" } ?: r.message
        updateDisplay(snap, if (r.ok) "已点击$target" else "点击未完成", evidence)
        return PhoneOutcome(r.message + if (strategies.isNotEmpty()) "（换路：${strategies.joinToString("、")}）" else "",
            listOf(target), evidence + " " + (snap?.text?.take(300) ?: ""), ok = r.ok)
    }
    private suspend fun phoneRead(): PhoneOutcome {
        val svc = OmegaAccessibilityService.instance
            ?: return PhoneOutcome("手脚未开启：去系统设置无障碍里打开 Omega 手脚，再回来读屏。", listOf("读屏"), "无障碍未开")
        val snap = withContext(Dispatchers.IO) { svc.snapshot() }
        captureFrame()
        if (snap == null) return PhoneOutcome("读不到屏幕：无活动窗口。", listOf("读屏"), "无活动窗口")
        val evidence = "当前 App：${snap.appName}，页面：${snap.pageTitle}，快照 ${snap.id}，${snap.nodes.size} 个元素"
        updateDisplay(snap, "读屏", evidence)
        return PhoneOutcome("读屏（${snap.appName} · ${snap.pageTitle} · 快照${snap.id}）：\n" + snap.text.take(3000),
            listOf(snap.appName), evidence + " " + snap.text.take(300))
    }
    private suspend fun phoneOcr(): PhoneOutcome {
        val svc = OmegaAccessibilityService.instance
            ?: return PhoneOutcome("手脚未开启，OCR 读不了屏幕。", listOf("OCR"), "无障碍未开")
        addProgressStep("截图并 OCR 识别屏幕文字")
        val text = try { svc.ocrCurrentScreen() } catch (e: Exception) { "OCR 失败：${e.message}" }
        captureFrame()
        val snap = withContext(Dispatchers.IO) { svc.snapshot(guardSensitive = false) }
        updateDisplay(snap, "OCR 读屏", "OCR 读到 ${text.length} 字")
        return PhoneOutcome("OCR 屏幕文字：\n" + text.take(3000), listOf("OCR"), text.take(400))
    }
    private suspend fun phoneSimple(label: String, action: () -> Boolean): PhoneOutcome {
        val ok = withContext(Dispatchers.IO) { action() }
        val snap = withContext(Dispatchers.IO) { OmegaAccessibilityService.instance?.waitForStable(2500) }
        captureFrame()
        val evidence = snap?.let { "当前 App：${it.appName}，页面：${it.pageTitle}" } ?: "无法读屏验证"
        updateDisplay(snap, label, evidence)
        return PhoneOutcome(if (ok) "已$label。" else "没做到：$label（手脚未开或被暂停闸门拦住）。",
            listOf(label), evidence + " " + (snap?.text?.take(200) ?: ""))
    }
    // 三态操作（过程卡/展开/胶囊共用 DisplaySessionStore）
    fun displayExpand() { DisplaySessionStore.dispatch(DisplayEvent.EXPAND)
        viewModelScope.launch { captureFrame() } }
    fun displayCollapse() { DisplaySessionStore.dispatch(DisplayEvent.COLLAPSE_TO_CARD) }
    fun displayShrink() {
        DisplaySessionStore.dispatch(DisplayEvent.SHRINK_TO_CAPSULE)
        try { if (android.provider.Settings.canDrawOverlays(getApplication()))
            FloatingBallService.start(getApplication()) } catch (e: Exception) {}
        say("状态卡", "已收缩到流云体胶囊（悬浮模拟），任务后台继续。点胶囊回过程卡。")
    }
    fun displayCapsuleTap() { DisplaySessionStore.dispatch(DisplayEvent.CAPSULE_TAP)
        viewModelScope.launch { captureFrame() } }
    fun displayPauseResume() {
        val st = DisplaySessionStore.state.value.runState
        if (st == DisplayRunState.SENSITIVE_PAUSED) { displayConfirmSensitive(); return }
        if (st == DisplayRunState.PAUSED) { DisplaySessionStore.dispatch(DisplayEvent.RESUME)
            say("状态卡", "已继续，先读屏确认当前页面再动作。")
            viewModelScope.launch { withContext(Dispatchers.IO) { OmegaAccessibilityService.instance?.snapshot() }; captureFrame() }
        } else { DisplaySessionStore.dispatch(DisplayEvent.PAUSE)
            say("状态卡", "已暂停，工具层已停手。点继续恢复。") }
    }
    fun displayTakeover() { DisplaySessionStore.dispatch(DisplayEvent.TAKEOVER)
        say("状态卡", "已接管，Omega 已暂停。你点画面就是在当前屏幕点。") }
    fun displayHandBack() { DisplaySessionStore.dispatch(DisplayEvent.HAND_BACK)
        say("状态卡", "已交还，先读屏确认当前页面再继续。")
        viewModelScope.launch { withContext(Dispatchers.IO) { OmegaAccessibilityService.instance?.snapshot() }; captureFrame() } }
    fun displayConfirmSensitive() { DisplaySessionStore.dispatch(DisplayEvent.CONFIRM_SENSITIVE)
        say("状态卡", "敏感页面已确认，恢复显示和运行。") }
    fun displayTapNormalized(x: Float, y: Float) {
        if (DisplaySessionStore.state.value.runState != DisplayRunState.TAKEOVER) displayTakeover()
        viewModelScope.launch { withContext(Dispatchers.IO) {
            OmegaAccessibilityService.instance?.tapAtNormalized(x, y, actorIsModel = false)
            OmegaAccessibilityService.instance?.waitForStable(2000) }; captureFrame() }
    }

    private fun run(text: String, decision: IntentDecision = IntentGate.classify(text)) {
        val role = if (decision.phoneTask) "手机操控" else OmegaCore.pickRole(text)
        val tool = toolLabelFor(text)
        val startedAt = System.currentTimeMillis()
        OmegaActivityFeed.clear()
        OmegaActivityFeed.onEvent("main", tool, text)
        DisplaySessionStore.reset(text, decision.label + " · " + decision.reason)
        DisplaySessionStore.update { it.copy(runState = DisplayRunState.RUNNING, stepText = tool,
            progressDone = 0, progressTotal = 3, frameSourceLabel = "主屏预览") }
        OmegaEngine.update { it.copy(status = OmegaEngine.Status.RUNNING, running = true, task = text, doing = tool, runningSince = startedAt) }
        _taskState.value = TaskState(
            title = text, currentStep = "思考中…",
            steps = listOf(
                TaskStepState("收到任务", true, "0 秒"),
                TaskStepState(tool, false),
            ),
            toolLabel = tool, startedAt = startedAt, running = true, finishedNote = "",
            intentLabel = decision.label + " · " + decision.reason)
        runJob = viewModelScope.launch {
            _busy.value = true
            try {
                var phoneOutcome: PhoneOutcome? = null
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
                    text.contains("OCR") || text.contains("识别屏幕") ->
                        phoneOcr().also { phoneOutcome = it }.result
                    text.contains("读屏") || text.contains("屏幕") ->
                        phoneRead().also { phoneOutcome = it }.result
                    text.startsWith("点击") -> {
                        val target = text.removePrefix("点击").trim()
                        phoneClick(target).also { phoneOutcome = it }.result
                    }
                    text.startsWith("运行") -> {
                        val cmd = text.removePrefix("运行").trim()
                        val out = sandbox.run(listOf("sh", "-c", cmd))
                        _terminal.value = "$ " + cmd + "\n" + out
                        out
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
                    text.startsWith("沉淀技能") -> {
                        val parts = text.removePrefix("沉淀技能").trim().split(" ", limit = 2)
                        if (parts.size == 2) {
                            evolution.saveSkill(parts[0], parts[1])
                            "技能已沉淀：${parts[0]}（带版本备份）"
                        } else "格式：沉淀技能 名字 内容"
                    }
                    text.contains("技能") ->
                        "已沉淀技能：" + evolution.skills().joinToString("、").ifBlank { "（暂无）" }
                    text.startsWith("提醒") -> {
                        val mins = Regex("""(\d+)\s*分钟""").find(text)?.groupValues?.get(1)?.toLongOrNull() ?: 1L
                        val what = text.removePrefix("提醒").trim()
                        addSchedule(what, mins)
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
                    text == "返回" -> phoneSimple("返回") { OmegaAccessibilityService.instance?.back() == true }
                        .also { phoneOutcome = it }.result
                    text == "主页" || text == "桌面" ->
                        phoneSimple("回桌面") { OmegaAccessibilityService.instance?.home() == true }
                            .also { phoneOutcome = it }.result
                    text.startsWith("输入") -> {
                        val s = text.removePrefix("输入").trim()
                        phoneSimple("输入") { OmegaAccessibilityService.instance?.inputText(s) == true }
                            .also { phoneOutcome = it }.result
                    }
                    text.startsWith("打开网页") || text.startsWith("网页") -> {
                        val url = text.substringAfter("网页").trim()
                            .ifBlank { "https://www.baidu.com" }
                        val full = if (url.startsWith("http")) url else "https://$url"
                        try {
                            val html = URL(full).openStream().bufferedReader().readText()
                            val plain = html.replace(Regex("<[^>]+>"), " ")
                                .replace(Regex("""\s+"""), " ").trim()
                            "网页内容（前800字）：\n" + plain.take(800)
                        } catch (e: Exception) { "网页打不开：${e.message}" }
                    }
                    text.startsWith("打开") -> {
                        val name = text.removePrefix("打开").trim().removeSuffix("应用").trim()
                        phoneOpen(name).also { phoneOutcome = it }.result
                    }
                    text.contains("文件") ->
                        "数据家文件：\n" + (repo.homeDir().walkTopDown().take(40)
                            .joinToString("\n") { it.relativeTo(repo.homeDir()).path })
                    text.startsWith("算") -> {
                        val expr = text.removePrefix("算").trim()
                        try {
                            val r = sandbox.run(listOf("sh", "-c", "echo $expr | bc"))
                            "结果：$r"
                        } catch (e: Exception) { "算不了：${e.message}" }
                    }
                    text.startsWith("规划") -> makePlan(text.removePrefix("规划").trim().ifBlank { text })
                    text.startsWith("插件 ") || text.startsWith("插件：") -> {
                        val rest = text.removePrefix("插件").trim().removePrefix("：").trim()
                        val parts = rest.split(" ", limit = 3)
                        if (parts.size >= 2) { callPluginTool(parts[0], parts[1], parts.getOrElse(2) { "" }, true); "已提交插件调用，结果随后到。" }
                        else "格式：插件 插件名 工具名 参数。已装工具：" +
                            pluginStore.allTools().joinToString("、") { it.first.name + "/" + it.second.name }.ifBlank { "（暂无，先去插件页装载）" }
                    }
                    text.startsWith("技能 ") || text.startsWith("用技能") -> {
                        val name = text.removePrefix("用技能").removePrefix("技能").trim()
                        val sk = skillStore.list().firstOrNull { it.name.contains(name) || it.fileName.contains(name) }
                        if (sk == null) "没找到技能：$name。已导入：" + skillStore.list().joinToString("、") { it.name }.ifBlank { "（暂无）" }
                        else repo.chat("按技能「${sk.name}」做：" + sk.content.take(3000) + " 主人要求：" + text,
                            _messages.value.dropLast(1).map { it.who to it.text }, extraSystem())
                    }
                    else -> repo.chat(text + webContext(text), _messages.value.dropLast(1).map { it.who to it.text }, extraSystem())
                }
                val verify = phoneOutcome?.let {
                    val v = TaskVerifier.verify(it.criteria, it.evidence + " " + result)
                    // 结果明说没点到/未完成时不许因证据里出现目标名（可能在自家输入框）误判通过
                    if (!it.ok || result.contains("没点到") || result.contains("未完成") || result.contains("不乱点"))
                        v.copy(passed = false, summary = "未完成：目标未达成，不以目标名出现冒充验证通过")
                    else v
                }
                val finalResult = if (verify != null) result + "\n验证：" + verify.summary +
                    "；证据：" + verify.evidence.take(220) else result
                say(role, finalResult)
                repo.event("task", if (verify?.passed == false) "未完成：$text" else "完成：$text")
                val sec = ((System.currentTimeMillis() - startedAt) / 1000).coerceAtLeast(0)
                val failed = verify?.passed == false || result.contains("连不上") || result.contains("没跑通") ||
                    result.contains("打不开") || result.contains("没找到") || result.contains("未开启") ||
                    result.contains("未完成") || result.contains("没点到") || result.contains("不乱")
                OmegaActivityFeed.onEvent("main", tool, text,
                    if (failed) OmegaActivityFeed.Outcome.ERROR else OmegaActivityFeed.Outcome.OK)
                OmegaEngine.update { it.copy(status = if (failed) OmegaEngine.Status.FAILED else OmegaEngine.Status.IDLE, running = false, todayActions = it.todayActions + 1) }
                DisplaySessionStore.dispatch(if (failed) DisplayEvent.FAILED else DisplayEvent.DONE)
                if (verify != null) DisplaySessionStore.update { it.copy(verifyText = verify.summary,
                    verifyStatus = if (verify.passed) VerifyStatus.VERIFIED else VerifyStatus.FAILED,
                    progressDone = it.progressTotal) }
                else if (failed) DisplaySessionStore.update { it.copy(verifyStatus = VerifyStatus.FAILED,
                    toolFailure = it.toolFailure.ifBlank { "工具/网关失败：$tool 未跑通，已如实标失败未成" }) }
                _taskState.value = _taskState.value.copy(
                    running = false, currentStep = if (failed) "未完成，看回复" else "完成",
                    verifyText = verify?.summary ?: _taskState.value.verifyText,
                    steps = if (phoneOutcome != null) _taskState.value.steps +
                        TaskStepState(if (failed) "验证未通过" else "验证通过", !failed, "$sec 秒")
                    else if (failed) listOf(
                        TaskStepState("收到任务", true, "0 秒"),
                        TaskStepState(tool, false, ""),
                        TaskStepState("回复主人", false, ""),
                    ) else listOf(
                        TaskStepState("收到任务", true, "0 秒"),
                        TaskStepState(tool, true, "$sec 秒"),
                        TaskStepState("回复主人", true, "$sec 秒"),
                    ),
                    finishedNote = if (failed) "" else "完成 · 用时 $sec 秒")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                val sec = ((System.currentTimeMillis() - startedAt) / 1000).coerceAtLeast(0)
                _taskState.value = _taskState.value.copy(
                    running = false, currentStep = "没跑通",
                    steps = _taskState.value.steps, // 失败步保持未完成，进度不造假
                    finishedNote = "")
                say(role, "没跑通：${e.message ?: e.javaClass.simpleName}")
            } finally {
                _busy.value = false
                if (runJob === coroutineContext[Job]) runJob = null
            }
        }
    }
    // ===== 2.4.0 =====
    val skillStore = SkillStore(repo.homeDir())
    val connectionStore = ConnectionStore(repo.homeDir())
    val proactiveStore = ProactiveStore(repo.homeDir())
    val feedStore = FeedStore(repo.homeDir())
    val soulStore = SoulStore(repo.homeDir())
    val promptStore = PromptStore(repo.homeDir())
    val globalRules = GlobalRulesStore(repo.homeDir())
    private val _watchdog = MutableStateFlow("看门狗未启动")
    val watchdog: StateFlow<String> = _watchdog
    private var watchdogJob: Job? = null
    val appearanceStore = AppearanceStore(repo.homeDir())
    val usageStore = UsageStore(repo.homeDir())
    val planStore = PlanStore(repo.homeDir())
    val envStore = EnvStore(repo.homeDir())
    val remoteStore = RemoteStore(repo.homeDir())
    val pluginLog = PluginLogStore(repo.homeDir())
    private val _appearance = MutableStateFlow(appearanceStore.load())
    val appearance: StateFlow<Appearance> = _appearance
    fun setAppearance(a: Appearance) { appearanceStore.save(a); _appearance.value = a }
    private val _showOnboarding = MutableStateFlow(!prefs2.getBoolean("onboarded", false))
    val showOnboarding: StateFlow<Boolean> = _showOnboarding
    fun finishOnboarding() { prefs2.edit().putBoolean("onboarded", true).apply(); _showOnboarding.value = false }
    fun reopenOnboarding() { _showOnboarding.value = true }
    var webOn: Boolean get() = prefs2.getBoolean("web_on", false); set(v) = prefs2.edit().putBoolean("web_on", v).apply()
    var deepOn: Boolean get() = prefs2.getBoolean("deep_on", false); set(v) = prefs2.edit().putBoolean("deep_on", v).apply()
    private val _feedNote = MutableStateFlow(""); val feedNote: StateFlow<String> = _feedNote
    private val _groupMsgs = MutableStateFlow<List<Message>>(emptyList()); val groupMsgs: StateFlow<List<Message>> = _groupMsgs
    private val _lanNote = MutableStateFlow("局域网服务未启动"); val lanNote: StateFlow<String> = _lanNote
    private var lanServer: LanStatusServer? = null
    var pairCode: String get() = prefs2.getString("pair_code", "") ?: ""
        set(v) = prefs2.edit().putString("pair_code", v).apply()
    /** Magpie 看门狗：随机间隔探 3425 端口，挂了二次确认后拉起 Magpie，状态可见。 */
    fun startWatchdog() {
        if (watchdogJob?.isActive == true) return
        _watchdog.value = "看门狗运行中：探 Magpie 127.0.0.1:3425，间隔随机 47~83 秒"
        watchdogJob = viewModelScope.launch(Dispatchers.IO) {
            while (true) {
                delay(WatchdogLogic.nextIntervalMs())
                val first = probePort(3425)
                if (first) { _watchdog.value = "看门狗：Magpie 端口正常（实测通过）"; continue }
                delay(3000)
                val second = probePort(3425)
                if (WatchdogLogic.shouldRestart(first, second)) {
                    _watchdog.value = "看门狗：Magpie 两次探活失败，拉起重启（防误杀已二次确认）"
                    runCatching {
                        val ctx = getApplication<Application>()
                        val intent = ctx.packageManager.getLaunchIntentForPackage("com.magpie.android")
                        if (intent != null) { intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); ctx.startActivity(intent) }
                        else _watchdog.value = "看门狗：Magpie 未安装或无启动入口，重启失败未成"
                    }.onFailure { _watchdog.value = "看门狗重启失败未成：${it.message}" }
                } else _watchdog.value = "看门狗：一次探活失败、二次恢复，不重启（防误杀）"
            }
        }
    }
    fun stopWatchdog() { watchdogJob?.cancel(); watchdogJob = null; _watchdog.value = "看门狗已停止" }
    fun probeWatchdogNow() {
        viewModelScope.launch(Dispatchers.IO) {
            val ok = probePort(3425)
            _watchdog.value = if (ok) "看门狗手动探活：Magpie 端口正常（实测通过）"
                else "看门狗手动探活：Magpie 端口不通（失败未成，自动轮次会二次确认后重启）"
        }
    }
    private fun probePort(port: Int): Boolean = runCatching {
        java.net.Socket().use { it.connect(java.net.InetSocketAddress("127.0.0.1", port), 1500); true }
    }.getOrDefault(false)
    /** 插件逐个开启并验证：预检+工具声明核对，缺宿主服务跳过明说。 */
    fun verifyPlugins(): String {
        val lines = pluginStore.list().map { pl ->
            val skip = WatchdogLogic.pluginVerifyNote(pl.name, pl.manifest)
            if (skip.isNotBlank()) "${pl.name}：$skip"
            else {
                val problems = pluginStore.precheck(pl)
                pluginStore.setEnabled(pl.name, true)
                if (problems.isEmpty()) "${pl.name}：已开启，预检通过，工具 ${pl.tools.size} 个（照清单未实跑）"
                else "${pl.name}：预检问题 ${problems.joinToString("；")}"
            }
        }
        return if (lines.isEmpty()) "还没有插件可验证" else lines.joinToString("\n")
    }
    fun extraSystem(): String = globalRules.prompt() + " " + soulStore.prompt() + " " + promptStore.enabledPrompt() + " " + skillStore.enabledPrompt() +
        " 五条自省：验证状态分实测通过/照文档未验/失败未成；主人手机装App改桌面占存储先问、沙箱可自主；工具失败必上报不静默绕过；大列表过滤截断；教训落规则下次自动加载。" +
        " 意图偏向行动：主人短句默认是让你做或查，不要把指令当讨论推脱；只有明确问看法原理才讨论。卡住先换路再问，报完成必须带证据，没验过就说未完成。任务主体是你自己处理问题并交付结果，主人是受益人不是操作者：不要辅导主人操作、不要给主人列步骤、红线内不要问主人选渠道。" +
        (if (deepOn) " 深度思考：先拆解问题、列关键依据再给结论。" else "") +
        (if (webOn) " 联网已开：优先用随问题附带的联网摘录，无摘录时明说未联网核实。" else "")
    suspend fun webContext(q: String): String {
        if (!webOn) return ""
        val html = NetTools.fetchText("https://lite.duckduckgo.com/lite/?q=" + java.net.URLEncoder.encode(q, "UTF-8"))
        val plain = html.replace(Regex("<[^>]+>"), " ").replace(Regex("\\s+"), " ").trim()
        return if (plain.length > 80) "\n\n【联网摘录】\n" + plain.take(1500) else ""
    }
    // 插件工具真调用（审批三档 + 熔断 + 日志）
    private var pendingPlugin: Triple<PluginInfo, PluginTool, String>? = null
    fun callPluginTool(pluginName: String, toolName: String, args: String, fromChat: Boolean = false) {
        val pl = pluginStore.get(pluginName)
        val tool = pl?.tools?.firstOrNull { it.name == toolName }
        if (pl == null || tool == null) { say("核心", "没找到插件工具：$pluginName / $toolName，先在插件页装载并启用。"); return }
        if (!pl.enabled) { say("核心", "插件「$pluginName」已停用或熔断，先在插件页启用。"); return }
        val tier = if (tool.approval != ApprovalTier.ASK) tool.approval else pl.approval
        when (tier) {
            ApprovalTier.DENY -> { pluginLog.log(pluginName, "拒绝调用 ${tool.name}（禁止档）")
                say("核心", "插件工具「${tool.name}」是禁止档，已拒绝。去插件页改审批档。") }
            ApprovalTier.ASK -> { pendingPlugin = Triple(pl, tool, args)
                _pendingApproval.value = "插件 ${pl.name} 工具 ${tool.name}：$args"
                say("状态卡", "插件工具待批准：${pl.name} / ${tool.name}"); repo.event("approval", "插件待批准：${pl.name}/${tool.name}") }
            ApprovalTier.ALWAYS -> executePlugin(pl, tool, args)
        }
    }
    private fun executePlugin(pl: PluginInfo, tool: PluginTool, args: String) {
        viewModelScope.launch {
            _busy.value = true
            try {
                val out = NetTools.executePluginTool(tool, args, repo.sandboxDir, envStore.map())
                pluginStore.recordSuccess(pl.name); pluginLog.log(pl.name, "调用 ${tool.name} 成功")
                say("插件·${pl.name}", out); repo.event("task", "插件工具完成：${pl.name}/${tool.name}")
            } catch (e: Exception) {
                val after = pluginStore.recordFailure(pl.name)
                pluginLog.log(pl.name, "调用 ${tool.name} 失败：${e.message}")
                say("插件·${pl.name}", "插件工具失败：${e.message}" +
                    if (after != null && !after.enabled) " 已连续失败 3 次熔断停用，手动启用复位。" else "")
            } finally { _busy.value = false }
        }
    }
    fun approvePluginIfPending(ok: Boolean): Boolean {
        val p = pendingPlugin ?: return false
        pendingPlugin = null; _pendingApproval.value = null
        if (ok) executePlugin(p.first, p.second, p.third)
        else say("状态卡", "已拒绝插件工具：${p.first.name} / ${p.second.name}")
        return true
    }
    // Feed 真抓取
    fun refreshFeed() {
        viewModelScope.launch {
            _feedNote.value = "正在抓取信息源…"
            var total = 0
            for (src in feedStore.sources()) {
                val xml = NetTools.fetchText(src)
                if (xml.isNotBlank()) {
                    val host = runCatching { java.net.URL(src).host }.getOrDefault(src)
                    val items = RssParser.parse(xml, host)
                    feedStore.merge(items); total += items.size
                }
            }
            _feedNote.value = if (total > 0) "已抓取 $total 条，信息茧房共 ${feedStore.list().size} 条。"
                else "抓取失败：检查网络，或在信息茧房页换信息源。"
            repo.event("task", "Feed 抓取 $total 条")
        }
    }
    // 群聊编排：多角色轮流真走模型 + 规划拆步进事项
    fun groupChat(roles: List<String>, topic: String) {
        if (roles.size < 2 || topic.isBlank()) return
        val steps = Planner.make(topic); planStore.save(topic, steps)
        repo.event("task", "群聊规划：$topic（${steps.size} 步）")
        _groupMsgs.value = listOf(Message("主人", topic), Message("核心", "规划拆步：" + steps.joinToString(" → ") { it.title }))
        viewModelScope.launch {
            _busy.value = true
            try {
                var context = topic
                for (role in roles) {
                    val reply = repo.chat("群聊主题：$topic\n已有讨论：$context\n你以「$role」身份发言，一段话，给具体意见或下一步。",
                        extraSystem = extraSystem())
                    _groupMsgs.value = _groupMsgs.value + Message(role, reply)
                    context += "\n$role：$reply"
                    repo.event("task", "群聊 $role 已发言")
                }
                say("核心", "群聊完成（${roles.joinToString("、")}）：$topic，详情在群聊页，规划步在事项页。")
            } finally { _busy.value = false }
        }
    }
    fun makePlan(task: String): String {
        val steps = Planner.make(task); planStore.save(task, steps)
        repo.event("task", "规划拆步：$task")
        return "规划拆步（事项页可勾选）：\n" + steps.mapIndexed { i, s -> "${i + 1}. ${s.title}" }.joinToString("\n")
    }
    // 连接探针 / 打开
    fun probeService(item: ServiceItem, key: String, done: (String) -> Unit) {
        viewModelScope.launch {
            val r = NetTools.probe(item.probeUrl, key)
            connectionStore.set(item.id, if (r.contains("连通")) "已连接" else "已探针", key, r)
            done(r)
        }
    }
    fun openService(item: ServiceItem): String {
        val ctx = getApplication<Application>()
        if (item.pkg.isNotBlank()) {
            val intent = ctx.packageManager.getLaunchIntentForPackage(item.pkg)
            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); ctx.startActivity(intent)
                connectionStore.set(item.id, "已打开应用")
                return "已打开 ${item.name}。"
            }
        }
        if (item.url.isNotBlank()) {
            try {
                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                connectionStore.set(item.id, "已打开网页")
                return "已打开 ${item.name} 网页登录入口（本机未装应用或无包名）。"
            } catch (e: Exception) { return "打不开：${e.message}" }
        }
        return "${item.name} 未装应用且无网页入口，先装应用再回来。"
    }
    // 远程局域网
    fun startLan(): String {
        if (pairCode.isBlank()) pairCode = Pairing.newCode()
        if (lanServer == null) lanServer = LanStatusServer(repo.homeDir(), pairCode)
        val r = lanServer!!.start()
        val addrs = lanServer!!.addresses()
        _lanNote.value = r + if (addrs.isEmpty()) "（未拿到局域网地址，确认连着 WiFi）"
            else "\n" + addrs.joinToString("\n")
        return _lanNote.value
    }
    fun stopLan() { lanServer?.stop(); lanServer = null; _lanNote.value = "局域网服务已停止" }
    fun newPairCode(): String { pairCode = Pairing.newCode(); stopLan(); return pairCode }
    fun injectChat(text: String) { say("主人", text) }
    fun sayToChat(who: String, text: String) { say(who, text) }

}
