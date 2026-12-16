package com.omega.app.ui

import android.app.Application
import android.os.Build
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.omega.app.core.OmegaCore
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date

data class Message(val who: String, val text: String)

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
    fun dispatch(role:String,task:String){ say("主人","[$role] $task"); repo.event("task","派活$role：$task"); viewModelScope.launch{ _busy.value=true; try{ say(role, repo.chat("你现在是子智能体："+role+"。只做这件："+task)) } finally{_busy.value=false} } }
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
    fun setApiKey(key: String) = repo.setApiKey(repo.providerName, key)
    private val _modelIds = MutableStateFlow<List<String>>(emptyList())
    val modelIds: StateFlow<List<String>> = _modelIds
    private val _modelNote = MutableStateFlow("")
    val modelNote: StateFlow<String> = _modelNote
    fun fetchModels() {
        viewModelScope.launch {
            _modelNote.value = "正在拉取 ${repo.providerName} 模型列表…"
            val (ids, note) = repo.fetchModels()
            _modelIds.value = ids; _modelNote.value = note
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
        repo.event("approval", "已批准：$t")
        run(t)
    }

    private fun run(text: String) {
        val role = OmegaCore.pickRole(text)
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
                    text == "返回" -> if (OmegaAccessibilityService.instance?.back() == true) "已返回。" else "手脚未开。"
                    text == "主页" || text == "桌面" ->
                        if (OmegaAccessibilityService.instance?.home() == true) "已回桌面。" else "手脚未开。"
                    text.startsWith("输入") -> {
                        val s = text.removePrefix("输入").trim()
                        val ok = OmegaAccessibilityService.instance?.inputText(s) ?: false
                        if (ok) "已输入：$s" else "没输进去：先点进输入框，手脚要开着。"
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
                        val name = text.removePrefix("打开").trim()
                        val pm = getApplication<Application>().packageManager
                        val apps = pm.getInstalledApplications(0)
                        val hit = apps.firstOrNull {
                            pm.getApplicationLabel(it).toString().contains(name)
                        }
                        if (hit == null) "没找到应用：$name"
                        else {
                            val intent = pm.getLaunchIntentForPackage(hit.packageName)
                            if (intent == null) "这个应用打不开：$name"
                            else {
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                getApplication<Application>().startActivity(intent)
                                "已打开：${pm.getApplicationLabel(hit)}"
                            }
                        }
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
                    else -> repo.chat(text, _messages.value.dropLast(1).map { it.who to it.text })
                }
                say(role, result)
                repo.event("task", "完成：$text")
            } finally {
                _busy.value = false
            }
        }
    }
}
