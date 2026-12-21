package com.omega.app.features

import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.Base64
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
import kotlin.random.Random

/** 2.4.0 纯逻辑层：插件工具、技能、连接目录、主动、Feed、人格、外观、用量、规划、Markdown、备份。全部落数据家，可单测。 */

enum class ApprovalTier(val label: String) { ASK("询问"), ALWAYS("始终允许"), DENY("禁止")}

data class PluginTool(
val name: String, val desc: String = "", val kind: String = "echo",
val url: String = "", val method: String = "GET", val script: String = "",
val approval: ApprovalTier = ApprovalTier.ASK,
)

object PluginManifestParse {
/** JSON: {"name":..,"permissions":["network"],"approval":"ask","tools":[{"name":"查天气","kind":"http","url":"https://..?q={args}","method":"GET","approval":"always"}]}
* KV: tool=查天气|http|GET|https://..?q={args} 或 tool=跑脚本|script|echo {args}；tools=a,b 为 echo 工具。 */
fun parseTools(manifest: String): List<PluginTool> {
val out = mutableListOf<PluginTool>()
val t = manifest.trim()
if (t.startsWith("{")) {
val toolsIdx = t.indexOf("\"tools\"")
if (toolsIdx >= 0) {
val arrStart = t.indexOf('[', toolsIdx)
if (arrStart >= 0) {
var i = arrStart + 1
while (i < t.length) {
while (i < t.length && t[i] != '{' && t[i] != ']') i++
if (i >= t.length || t[i] == ']') break
var depth = 0; var inStr = false; var esc = false; val start = i
while (i < t.length) {
val c = t[i]
if (esc) esc = false
else if (c == '\\' && inStr) esc = true
else if (c == '"') inStr = !inStr
else if (!inStr && c == '{') depth++
else if (!inStr && c == '}') { depth--; if (depth == 0) { i++; break } }
i++
}
val obj = t.substring(start, minOf(i, t.length))
fun f(k: String) = Regex("\"$k\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"").find(obj)
?.groupValues?.get(1)?.replace("\\\"", "\"")?.replace("\\n", "\n")?.replace("\\\\", "\\") ?: ""
val name = f("name")
if (name.isNotBlank()) {
out.add(PluginTool(name, f("desc").ifBlank { f("description") },
f("kind").ifBlank { if (f("url").isNotBlank()) "http" else if (f("script").isNotBlank()) "script" else "echo" },
f("url"), f("method").ifBlank { "GET" }.uppercase(), f("script"), tierOf(f("approval"))))
}
}
}
}
if (out.isEmpty()) { // tools:["a","b"]
Regex("\"tools\"\\s*:\\s*\\[([^\\]]*)\\]").find(t)?.groupValues?.get(1)?.let { inside ->
Regex("\"([^\"]+)\"").findAll(inside).forEach { out.add(PluginTool(it.groupValues[1]))}
}
}
} else {
t.lineSequence().forEach { raw ->
val line = raw.trim()
when {
line.startsWith("tool=") || line.startsWith("工具=") -> {
val p = line.substringAfter('=').split("|").map { it.trim()}
if (p.isNotEmpty() && p[0].isNotBlank()) {
val kind = p.getOrElse(1) { "echo"}.lowercase()
out.add(when (kind) {
"http" -> PluginTool(p[0], kind = "http", method = p.getOrElse(2) { "GET"}.uppercase(),
url = p.getOrElse(3) { ""}, approval = tierOf(p.getOrElse(4) { ""}))
"script", "shell" -> PluginTool(p[0], kind = "script", script = p.drop(2).joinToString("|"),
approval = ApprovalTier.ASK)
else -> PluginTool(p[0], kind = "echo")
})
}
}
line.startsWith("tools=") -> line.substringAfter('=').split(",", "，")
.map { it.trim()}.filter { it.isNotBlank()}.forEach { out.add(PluginTool(it))}
}
}
}
return out.distinctBy { it.name}
}
fun parsePermissions(manifest: String): List<String> {
val t = manifest.trim()
val fromJson = Regex("\"permissions\"\\s*:\\s*\\[([^\\]]*)\\]").find(t)?.groupValues?.get(1)
?.let { Regex("\"([^\"]+)\"").findAll(it).map { m -> m.groupValues[1]}.toList()}
if (!fromJson.isNullOrEmpty()) return fromJson
return t.lineSequence().firstOrNull { it.trim().startsWith("permissions=") || it.trim().startsWith("权限=")}
?.substringAfter('=')?.split(",", "，")?.map { it.trim()}?.filter { it.isNotBlank()}?: emptyList()
}
fun tierOf(s: String): ApprovalTier = when (s.trim().lowercase()) {
"always", "始终允许", "allow" -> ApprovalTier.ALWAYS
"deny", "禁止", "never" -> ApprovalTier.DENY
else -> ApprovalTier.ASK
}
fun pluginTier(manifest: String): ApprovalTier {
val m = Regex("\"approval\"\\s*:\\s*\"([^\"]+)\"").find(manifest)?.groupValues?.get(1)
?: manifest.lineSequence().firstOrNull { it.trim().startsWith("approval=")}?.substringAfter('=')
return tierOf(m?: "")
}
}

class PluginLogStore(private val dir: File) {
private val file = File(dir, "plugin-logs.txt")
fun log(plugin: String, line: String) {
dir.mkdirs(); file.appendText("${System.currentTimeMillis()}|$plugin|${line.replace("\n", " ").take(500)}\n")
}
fun lines(plugin: String = "", limit: Int = 60): List<String> =
if (!file.exists()) emptyList() else file.readLines().filter { plugin.isBlank() || it.contains("|$plugin|")}.takeLast(limit).reversed()
fun clear() { if (file.exists()) file.delete()}
}

// ---------- 技能生态 SKILL.md ----------
data class SkillMeta(val name: String, val desc: String, val enabled: Boolean, val content: String, val fileName: String)
class SkillStore(private val home: File) {
private val dir = File(home, "skills").apply { mkdirs()}
private val stateFile = File(home, "skills-state.txt")
private fun disabled(): Set<String> = if (stateFile.exists()) stateFile.readLines().filter { it.isNotBlank()}.toSet() else emptySet()
fun parse(content: String, fallbackName: String = ""): Pair<String, String> {
var name = fallbackName.trim(); var desc = ""
val fm = Regex("(?s)^---\\s*\\n(.*?)\\n---").find(content.trim())?.groupValues?.get(1)
if (fm!= null) fm.lineSequence().forEach { l ->
val k = l.substringBefore(':').trim().lowercase(); val v = l.substringAfter(':', "").trim().trim('"', '\'')
if (k == "name") name = v; if (k == "description" || k == "desc") desc = v
}
if (name.isBlank()) name = Regex("(?m)^#\\s+(.+)$").find(content)?.groupValues?.get(1)?.trim()?: "未命名技能"
if (desc.isBlank()) desc = content.lineSequence().map { it.trim()}
.firstOrNull { it.isNotBlank() &&!it.startsWith("#") &&!it.startsWith("---") &&!it.contains(":")}?.take(80)?: ""
return name to desc
}
fun import(content: String, fallbackName: String = ""): SkillMeta {
val (name, desc) = parse(content, fallbackName)
val cleaned = name.replace(Regex("[\\/:*?\"<>|]"), "_")
val safe = if (cleaned.all { it.code < 128 }) cleaned else "skill-" + kotlin.math.abs(name.hashCode())
File(dir, "$safe.md").writeText(content)
return SkillMeta(name, desc, name !in disabled(), content, "$safe.md")
}
fun list(): List<SkillMeta> {
val off = disabled()
return (dir.listFiles()?.filter { it.isFile && it.name.endsWith(".md")}?: emptyList())
.sortedBy { it.name}.map { f ->
val c = runCatching { f.readText()}.getOrDefault("")
val (n, d) = parse(c, f.name.removeSuffix(".md"))
SkillMeta(n, d, n !in off && f.name.removeSuffix(".md") !in off, c, f.name)
}
}
fun setEnabled(fileName: String, enabled: Boolean) {
val f0 = File(dir, fileName)
val key = if (f0.exists()) parse(runCatching { f0.readText() }.getOrDefault(""), fileName.removeSuffix(".md")).first else fileName.removeSuffix(".md")
val off = disabled().toMutableSet()
if (enabled) off.remove(key) else off.add(key)
stateFile.writeText(off.joinToString("\n"))
}
fun remove(fileName: String): Boolean = File(dir, fileName).delete()
fun enabledPrompt(maxChars: Int = 6000): String =
list().filter { it.enabled}.joinToString("\n\n") { "\n${it.content.take(2000)}"}.take(maxChars)
}

// ---------- 连接目录 ----------
data class ServiceItem(val id: String, val name: String, val cat: String, val pkg: String = "",
val url: String = "", val probeUrl: String = "", val desc: String = "", val auth: String = "打开应用")
object ServiceCatalog {
val items = listOf(
ServiceItem("wechat", "微信", "社交", "com.tencent.mm", "", "", "无个人官方接口，打开应用加手脚操控", "打开应用"),
ServiceItem("qq", "QQ", "社交", "com.tencent.mobileqq", "", "", "无个人官方接口，打开应用加手脚操控", "打开应用"),
ServiceItem("feishu", "飞书", "办公", "com.ss.android.lark", "https://www.feishu.cn", "https://www.feishu.cn", "打开应用或网页登录", "网页登录"),
ServiceItem("dingtalk", "钉钉", "办公", "com.alibaba.android.rimet", "https://www.dingtalk.com", "https://www.dingtalk.com", "打开应用或网页", "网页登录"),
ServiceItem("wecom", "企业微信", "办公", "com.tencent.wework", "https://work.weixin.qq.com", "https://work.weixin.qq.com", "打开应用或网页", "网页登录"),
ServiceItem("gmail", "Gmail", "邮箱", "com.google.android.gm", "https://mail.google.com", "https://mail.google.com", "IMAP 接码或网页登录", "邮箱接码"),
ServiceItem("netease163", "网易163邮箱", "邮箱", "com.netease.mail", "https://mail.163.com", "https://mail.163.com", "IMAP 接码", "邮箱接码"),
ServiceItem("qqmail", "QQ邮箱", "邮箱", "com.tencent.androidqqmail", "https://mail.qq.com", "https://mail.qq.com", "IMAP 接码", "邮箱接码"),
ServiceItem("outlook", "Outlook", "邮箱", "com.microsoft.office.outlook", "https://outlook.live.com", "https://outlook.live.com", "网页登录", "网页登录"),
ServiceItem("github", "GitHub", "开发", "com.github.android", "https://github.com", "https://api.github.com", "粘贴令牌登记，探针查 API", "粘贴 Key"),
ServiceItem("gitee", "Gitee", "开发", "", "https://gitee.com", "https://gitee.com", "网页登录或令牌", "粘贴 Key"),
ServiceItem("gitlab", "GitLab", "开发", "", "https://gitlab.com", "https://gitlab.com", "网页登录或令牌", "粘贴 Key"),
ServiceItem("cloudflare", "Cloudflare", "云厂商", "", "https://dash.cloudflare.com", "https://api.cloudflare.com/client/v4", "粘贴 API 令牌登记", "粘贴 Key"),
ServiceItem("aliyun", "阿里云", "云厂商", "com.aliyun.ams", "https://www.aliyun.com", "https://www.aliyun.com", "网页登录", "网页登录"),
ServiceItem("tencentcloud", "腾讯云", "云厂商", "", "https://cloud.tencent.com", "https://cloud.tencent.com", "网页登录", "网页登录"),
ServiceItem("aws", "AWS", "云厂商", "com.amazonaws.console.mobile", "https://console.aws.amazon.com", "https://aws.amazon.com", "网页登录", "网页登录"),
ServiceItem("oracle", "Oracle Cloud", "云厂商", "", "https://cloud.oracle.com", "https://cloud.oracle.com", "网页登录", "网页登录"),
ServiceItem("googlecloud", "Google Cloud", "云厂商", "", "https://console.cloud.google.com", "https://cloud.google.com", "网页登录", "网页登录"),
ServiceItem("openai", "OpenAI", "AI", "com.openai.chatgpt", "https://platform.openai.com", "https://api.openai.com/v1/models", "粘贴 Key，探针查模型接口", "粘贴 Key"),
ServiceItem("deepseek", "DeepSeek", "AI", "com.deepseek.chat", "https://platform.deepseek.com", "https://api.deepseek.com/models", "粘贴 Key", "粘贴 Key"),
ServiceItem("zhipu", "智谱", "AI", "", "https://open.bigmodel.cn", "https://open.bigmodel.cn", "粘贴 Key", "粘贴 Key"),
ServiceItem("openrouter", "OpenRouter", "AI", "", "https://openrouter.ai", "https://openrouter.ai/api/v1/models", "粘贴 Key", "粘贴 Key"),
ServiceItem("groq", "Groq", "AI", "", "https://console.groq.com", "https://api.groq.com/openai/v1/models", "粘贴 Key", "粘贴 Key"),
ServiceItem("gemini", "Gemini", "AI", "com.google.android.apps.bard", "https://aistudio.google.com", "https://generativelanguage.googleapis.com", "粘贴 Key", "粘贴 Key"),
ServiceItem("magpie", "Magpie 网关", "AI", "", "http://127.0.0.1:3425/v1", "http://127.0.0.1:3425/v1/models", "本机模型网关探针", "探针"),
ServiceItem("alipay", "支付宝", "生活", "com.eg.android.AlipayGphone", "", "", "只打开应用，不代付", "打开应用"),
ServiceItem("taobao", "淘宝", "生活", "com.taobao.taobao", "https://www.taobao.com", "https://www.taobao.com", "打开应用或网页", "打开应用"),
ServiceItem("jd", "京东", "生活", "com.jingdong.app.mall", "https://www.jd.com", "https://www.jd.com", "打开应用或网页", "打开应用"),
ServiceItem("bilibili", "哔哩哔哩", "娱乐", "tv.danmaku.bili", "https://www.bilibili.com", "https://www.bilibili.com", "打开应用或网页", "打开应用"),
ServiceItem("douyin", "抖音", "娱乐", "com.ss.android.ugc.aweme", "https://www.douyin.com", "https://www.douyin.com", "打开应用", "打开应用"),
ServiceItem("xiaohongshu", "小红书", "娱乐", "com.xingin.xhs", "https://www.xiaohongshu.com", "https://www.xiaohongshu.com", "打开应用", "打开应用"),
ServiceItem("zhihu", "知乎", "娱乐", "com.zhihu.android", "https://www.zhihu.com", "https://www.zhihu.com", "打开应用或网页", "打开应用"),
ServiceItem("notion", "Notion", "办公", "notion.id", "https://www.notion.so", "https://www.notion.so", "网页登录或令牌", "粘贴 Key"),
ServiceItem("tailscale", "Tailscale", "远程", "com.tailscale.ipn", "https://login.tailscale.com", "", "打开应用看组网状态", "打开应用"),
ServiceItem("shizuku", "Shizuku", "系统", "moe.shizuku.privileged.api", "https://shizuku.rikka.app", "", "提权操控前置，打开配对", "打开应用"),
ServiceItem("okx", "OKX", "交易", "com.okinc.okex.gp", "https://www.okx.com", "https://www.okx.com", "只打开登记，不代交易", "打开应用"),
ServiceItem("binance", "币安", "交易", "com.binance.dev", "https://www.binance.com", "https://api.binance.com/api/v3/ping", "探针查公开接口", "探针"),
ServiceItem("baidu", "百度网盘", "生活", "com.baidu.netdisk", "https://pan.baidu.com", "https://pan.baidu.com", "打开应用或网页", "打开应用"),
)
val categories = listOf("全部") + items.map { it.cat}.distinct()
fun search(q: String, cat: String): List<ServiceItem> = items.filter {
(cat == "全部" || it.cat == cat) && (q.isBlank() || it.name.contains(q, true) || it.cat.contains(q) || it.desc.contains(q))
}
}
data class ConnectionState(val id: String, val status: String, val maskedKey: String = "", val note: String = "", val at: Long = 0)
class ConnectionStore(private val dir: File) {
private val file = File(dir, "connections.txt")
fun mask(key: String): String = if (key.length <= 8) "已登记" else key.take(3) + "…" + key.takeLast(3)
fun all(): Map<String, ConnectionState> = if (!file.exists()) emptyMap() else
file.readLines().filter { it.isNotBlank()}.mapNotNull { l ->
val p = l.split("\t"); if (p.size < 2) null else p[0] to ConnectionState(p[0], dec(p[1]),
dec(p.getOrElse(2) { ""}), dec(p.getOrElse(3) { ""}), p.getOrElse(4) { "0"}.toLongOrNull()?: 0)
}.toMap()
fun set(id: String, status: String, key: String = "", note: String = "") {
val m = all().toMutableMap(); val old = m[id]
m[id] = ConnectionState(id, status, if (key.isNotBlank()) mask(key.trim()) else old?.maskedKey?: "", note, System.currentTimeMillis())
dir.mkdirs(); file.writeText(m.values.joinToString("\n") {
listOf(it.id, enc(it.status), enc(it.maskedKey), enc(it.note), it.at.toString()).joinToString("\t")})
}
private fun enc(s: String) = Base64.getEncoder().encodeToString(s.toByteArray(Charsets.UTF_8))
private fun dec(s: String) = runCatching { String(Base64.getDecoder().decode(s), Charsets.UTF_8)}.getOrDefault("")
}

// ---------- 主动引擎 ----------
data class ProactiveConfig(val enabled: Boolean = false, val dndStart: Int = 23, val dndEnd: Int = 7,
val onSchedule: Boolean = true, val onNotify: Boolean = true, val onGoal: Boolean = true, val morningBrief: Boolean = true)
class ProactiveStore(private val home: File) {
private val file = File(home, "proactive.txt"); private val logFile = File(home, "proactive-log.txt")
fun config(): ProactiveConfig {
if (!file.exists()) return ProactiveConfig()
val m = file.readLines().mapNotNull { val i = it.indexOf('='); if (i > 0) it.substring(0, i) to it.substring(i + 1) else null}.toMap()
return ProactiveConfig(m["enabled"] == "1", m["dndStart"]?.toIntOrNull()?: 23, m["dndEnd"]?.toIntOrNull()?: 7,
m["onSchedule"]!= "0", m["onNotify"]!= "0", m["onGoal"]!= "0", m["morning"]!= "0")
}
fun save(c: ProactiveConfig) { home.mkdirs(); file.writeText(listOf(
"enabled=${if (c.enabled) 1 else 0}", "dndStart=${c.dndStart}", "dndEnd=${c.dndEnd}",
"onSchedule=${if (c.onSchedule) 1 else 0}", "onNotify=${if (c.onNotify) 1 else 0}",
"onGoal=${if (c.onGoal) 1 else 0}", "morning=${if (c.morningBrief) 1 else 0}").joinToString("\n"))}
fun log(action: String) { home.mkdirs(); logFile.appendText("${System.currentTimeMillis()}|$action\n")}
fun logs(limit: Int = 40): List<String> = if (!logFile.exists()) emptyList() else logFile.readLines().takeLast(limit).reversed()
companion object {
fun isDnd(hour: Int, start: Int, end: Int): Boolean =
if (start == end) false else if (start < end) hour in start until end else hour >= start || hour < end
}
}

// ---------- Feed 信息茧房 ----------
data class FeedItem(val id: String, val title: String, val link: String, val source: String,
val at: Long, val liked: Boolean = false, val fav: Boolean = false, val deleted: Boolean = false)
object RssParser {
private fun clean(s: String) = s.replace(Regex("(?s)<!\\[CDATA\\[(.*?)]]>"), "$1")
.replace(Regex("<[^>]+>"), " ").replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">")
.replace("&quot;", "\"").replace("&#39;", "'").replace(Regex("\\s+"), " ").trim()
fun parse(xml: String, source: String, now: Long = System.currentTimeMillis()): List<FeedItem> {
val blocks = Regex("(?s)<item[ >](.*?)</item>").findAll(xml).map { it.groupValues[1]}.toList()
.ifEmpty { Regex("(?s)<entry[ >](.*?)</entry>").findAll(xml).map { it.groupValues[1]}.toList()}
return blocks.mapNotNull { b ->
val title = clean(Regex("(?s)<title[^>]*>(.*?)</title>").find(b)?.groupValues?.get(1)?: "")
var link = clean(Regex("(?s)<link[^>]*>(.*?)</link>").find(b)?.groupValues?.get(1)?: "")
if (link.isBlank()) link = Regex("<link[^>]*href=\"([^\"]+)\"").find(b)?.groupValues?.get(1)?: ""
if (title.isBlank()) null else FeedItem((link.ifBlank { title}).hashCode().toString(), title, link, source, now)
}
}
}
class FeedStore(private val home: File) {
private val file = File(home, "feed.txt"); private val srcFile = File(home, "feed-sources.txt")
private val interestFile = File(home, "interests.txt")
fun sources(): List<String> = if (srcFile.exists() && srcFile.readText().isNotBlank())
srcFile.readLines().filter { it.isNotBlank()}
else listOf("https://sspai.com/feed", "https://www.ruanyifeng.com/blog/atom.xml", "https://hnrss.org/frontpage")
fun addSource(url: String) { val s = (sources() + url.trim()).distinct(); home.mkdirs(); srcFile.writeText(s.joinToString("\n"))}
fun removeSource(url: String) { srcFile.writeText(sources().filter { it!= url}.joinToString("\n"))}
fun list(): List<FeedItem> = if (!file.exists()) emptyList() else file.readLines().filter { it.isNotBlank()}.mapNotNull { l ->
val p = l.split("\t"); if (p.size < 5) null else FeedItem(p[0], dec(p[1]), dec(p[2]), dec(p[3]),
p[4].toLongOrNull()?: 0, p.getOrElse(5) { "0"} == "1", p.getOrElse(6) { "0"} == "1", p.getOrElse(7) { "0"} == "1")
}.filter {!it.deleted}
fun merge(items: List<FeedItem>) {
val m = list().associateBy { it.id}.toMutableMap()
items.forEach { if (it.id!in m) m[it.id] = it}
save(m.values.sortedByDescending { it.at}.take(200))
}
fun update(id: String, liked: Boolean? = null, fav: Boolean? = null, deleted: Boolean? = null) {
val items = list().map { if (it.id == id) it.copy(liked = liked?: it.liked, fav = fav?: it.fav, deleted = deleted?: it.deleted) else it}
save(items)
if (liked == true || fav == true) items.firstOrNull { it.id == id}?.let { addInterests(it.title)}
}
private fun save(items: List<FeedItem>) { home.mkdirs(); file.writeText(items.joinToString("\n") {
listOf(it.id, enc(it.title), enc(it.link), enc(it.source), it.at.toString(),
if (it.liked) "1" else "0", if (it.fav) "1" else "0", if (it.deleted) "1" else "0").joinToString("\t")})}
fun interests(): List<String> = if (!interestFile.exists()) emptyList() else
interestFile.readLines().filter { it.isNotBlank()}
private fun addInterests(title: String) {
val words = title.split(Regex("[\\s，。、：；！？,.!?;:|/\\\\()（）\\[\\]\"'“”]+"))
.map { it.trim()}.filter { it.length in 2..12}
val all = (interests() + words).distinct().takeLast(60)
interestFile.writeText(all.joinToString("\n"))
}
fun score(item: FeedItem): Int = interests().count { item.title.contains(it)} * 10 + if (item.liked) 5 else 0
private fun enc(s: String) = Base64.getEncoder().encodeToString(s.toByteArray(Charsets.UTF_8))
private fun dec(s: String) = runCatching { String(Base64.getDecoder().decode(s), Charsets.UTF_8)}.getOrDefault("")
}

// ---------- Soul / 外观 / 用量 / 规划 / 环境 ----------
data class Soul(val name: String = "Omega", val persona: String = "私人管家，结论先行", val style: String = "简洁、纯文字、一条条说清", val taste: String = "生动现代、圆润奶油、不要机器人脑袋")
class SoulStore(private val home: File) {
private val file = File(home, "soul.txt")
fun load(): Soul { if (!file.exists()) return Soul()
val m = file.readLines().mapNotNull { val i = it.indexOf('='); if (i > 0) it.substring(0, i) to dec(it.substring(i + 1)) else null}.toMap()
val d = Soul(); return Soul(m["name"]?: d.name, m["persona"]?: d.persona, m["style"]?: d.style, m["taste"]?: d.taste)}
fun save(s: Soul) { home.mkdirs(); file.writeText(listOf("name" to s.name, "persona" to s.persona, "style" to s.style, "taste" to s.taste)
.joinToString("\n") { it.first + "=" + enc(it.second)})}
fun prompt(): String { val s = load(); return "人格：名字${s.name}，性格${s.persona}，说话风格${s.style}，审美${s.taste}。"}
private fun enc(s: String) = Base64.getEncoder().encodeToString(s.toByteArray(Charsets.UTF_8))
private fun dec(s: String) = runCatching { String(Base64.getDecoder().decode(s), Charsets.UTF_8)}.getOrDefault(s)
}
data class Appearance(val mode: String = "浅色", val accent: String = "蓝", val bg: String = "浅蓝灰", val fontScale: Float = 1f)
class AppearanceStore(private val home: File) {
private val file = File(home, "appearance.txt")
fun load(): Appearance { if (!file.exists()) return Appearance()
val p = file.readText().trim().split("|"); val d = Appearance()
return Appearance(p.getOrElse(0) { d.mode}, p.getOrElse(1) { d.accent}, p.getOrElse(2) { d.bg},
p.getOrElse(3) { "1"}.toFloatOrNull()?.coerceIn(0.85f, 1.3f)?: 1f)}
fun save(a: Appearance) { home.mkdirs(); file.writeText("${a.mode}|${a.accent}|${a.bg}|${a.fontScale}")}
}
class UsageStore(private val home: File) {
private val file = File(home, "usage.txt")
fun record(provider: String, model: String, inChars: Int, outChars: Int) {
home.mkdirs(); file.appendText("${System.currentTimeMillis()}|$provider|$model|$inChars|$outChars\n")}
fun rows(): List<List<String>> =
if (!file.exists()) emptyList() else file.readLines().filter { it.isNotBlank()}.map { it.split("|")}.filter { it.size >= 5}
fun providerCounts(): Map<String, Int> = rows().groupingBy { it[1] }.eachCount()
fun modelCounts(): Map<String, Int> = rows().groupingBy { it[2] }.eachCount()
fun monthCount(nowMs: Long = System.currentTimeMillis()): Int {
val cal = java.util.Calendar.getInstance(); cal.timeInMillis = nowMs
val y = cal.get(java.util.Calendar.YEAR); val m = cal.get(java.util.Calendar.MONTH)
return rows().count { val c = java.util.Calendar.getInstance()
c.timeInMillis = it[0].toLongOrNull() ?: 0L
c.get(java.util.Calendar.YEAR) == y && c.get(java.util.Calendar.MONTH) == m } }
fun summary(): List<String> {
if (!file.exists()) return listOf("暂无用量记录，聊一次就会记账。")
val rows = rows()
val byModel = rows.groupBy { it[1] + " / " + it[2]}.map { (k, v) ->
val inc = v.sumOf { it[3].toIntOrNull()?: 0}; val outc = v.sumOf { it[4].toIntOrNull()?: 0}
"$k：${v.size} 次，输入约 ${inc / 2} token，输出约 ${outc / 2} token（本地估算）"}
return listOf("总调用 ${rows.size} 次（本地记账，估算 token）") + byModel
}
}
data class PlanStep(val title: String, val done: Boolean = false)
object Planner {
fun make(task: String): List<PlanStep> {
val parts = task.split(Regex("[，。；;、\\n]|然后|接着|再")).map { it.trim()}.filter { it.length >= 2}
val steps = if (parts.size >= 2) parts.take(8) else listOf("确认目标：$task", "收集所需信息", "执行并验证结果", "汇报结论与剩余风险")
return steps.map { PlanStep(it)}
}
}
class PlanStore(private val home: File) {
private val file = File(home, "plan.txt")
fun save(task: String, steps: List<PlanStep>) { home.mkdirs()
file.writeText(task.replace("\n", " ") + "\n" + steps.joinToString("\n") { (if (it.done) "1|" else "0|") + it.title})}
fun load(): Pair<String, List<PlanStep>> { if (!file.exists()) return "" to emptyList()
val lines = file.readLines().filter { it.isNotBlank()}; if (lines.isEmpty()) return "" to emptyList()
return lines[0] to lines.drop(1).map { PlanStep(it.substringAfter('|'), it.startsWith("1|"))}}
fun toggle(index: Int) { val (t, s) = load(); if (index in s.indices)
save(t, s.mapIndexed { i, st -> if (i == index) st.copy(done =!st.done) else st})}
}
class EnvStore(private val home: File) {
private val file = File(home, "sandbox-env.txt")
fun map(): Map<String, String> = if (!file.exists()) emptyMap() else file.readLines().mapNotNull {
val i = it.indexOf('='); if (i > 0) it.substring(0, i).trim() to it.substring(i + 1) else null}.toMap()
fun set(key: String, value: String) { val m = map().toMutableMap()
if (value.isBlank()) m.remove(key.trim()) else m[key.trim()] = value
home.mkdirs(); file.writeText(m.entries.joinToString("\n") { it.key + "=" + it.value})}
}

// ---------- Markdown ----------
data class MdBlock(val type: String, val text: String)
data class MdInline(val text: String, val bold: Boolean = false, val code: Boolean = false, val link: String = "")
object Markdown {
fun blocks(md: String): List<MdBlock> {
val out = mutableListOf<MdBlock>(); var inCode = false; val code = StringBuilder()
md.lineSequence().forEach { line ->
when {
line.trim().startsWith("```") -> { if (inCode) { out.add(MdBlock("code", code.toString().trimEnd())); code.clear()}
inCode =!inCode}
inCode -> code.appendLine(line)
line.startsWith("### ") -> out.add(MdBlock("h3", line.drop(4)))
line.startsWith("## ") -> out.add(MdBlock("h2", line.drop(3)))
line.startsWith("# ") -> out.add(MdBlock("h1", line.drop(2)))
line.trim().startsWith("- ") || line.trim().startsWith("* ") -> out.add(MdBlock("list", line.trim().drop(2)))
Regex("^\\s*\\d+[.、]\\s+").containsMatchIn(line) -> out.add(MdBlock("list", line.trim()))
line.trim().startsWith("> ") -> out.add(MdBlock("quote", line.trim().drop(2)))
line.isNotBlank() -> out.add(MdBlock("para", line))
}
}
if (inCode && code.isNotBlank()) out.add(MdBlock("code", code.toString().trimEnd()))
return out.ifEmpty { listOf(MdBlock("para", md))}
}
fun inline(text: String): List<MdInline> {
val out = mutableListOf<MdInline>()
val re = Regex("(\\*\\*[^*]+\\*\\*|`[^`]+`|\\[[^\\]]+\\]\\([^)]+\\))")
var last = 0
re.findAll(text).forEach { m ->
if (m.range.first > last) out.add(MdInline(text.substring(last, m.range.first)))
val v = m.value
when {
v.startsWith("**") -> out.add(MdInline(v.removeSurrounding("**"), bold = true))
v.startsWith("`") -> out.add(MdInline(v.removeSurrounding("`"), code = true))
else -> { val t = v.substringAfter('[').substringBefore(']')
val u = v.substringAfter('(').substringBefore(')'); out.add(MdInline(t, link = u))}
}
last = m.range.last + 1
}
if (last < text.length) out.add(MdInline(text.substring(last)))
return out.ifEmpty { listOf(MdInline(text))}
}
}

// ---------- 备份 / 诊断 / 配对 ----------
object Backup {
private val skipDirs = setOf("alpine-rootfs", "backup")
fun exportZip(home: File, out: File): Int {
var n = 0; out.parentFile?.mkdirs()
ZipOutputStream(FileOutputStream(out)).use { zip ->
home.walkTopDown().forEach { f ->
val rel = f.relativeTo(home).path
if (rel.split(File.separator).any { it in skipDirs}) return@forEach
if (f.isFile &&!f.name.endsWith(".keystore") && f!= out) {
zip.putNextEntry(ZipEntry(rel)); FileInputStream(f).use { it.copyTo(zip)}; zip.closeEntry(); n++
}
}
}
return n
}
fun importZip(zipFile: File, home: File): Int {
var n = 0; val base = home.canonicalPath
ZipInputStream(FileInputStream(zipFile)).use { zip ->
var e = zip.nextEntry
while (e!= null) {
val target = File(home, e.name)
if (!e.isDirectory && target.canonicalPath.startsWith(base) &&
!e.name.split('/').any { it in skipDirs}) {
target.parentFile?.mkdirs(); FileOutputStream(target).use { zip.copyTo(it)}; n++
}
zip.closeEntry(); e = zip.nextEntry
}
}
return n
}
fun dirSize(f: File): Long = if (!f.exists()) 0 else if (f.isFile) f.length() else
f.walkTopDown().filter { it.isFile}.sumOf { it.length()}
fun formatBytes(b: Long): String = when {
b < 1024 -> "$b B"; b < 1024 * 1024 -> "%.1f KB".format(b / 1024.0)
b < 1024L * 1024 * 1024 -> "%.1f MB".format(b / 1048576.0); else -> "%.2f GB".format(b / 1073741824.0)}
}
object Pairing {
fun newCode(): String = (1..6).map { Random.nextInt(10)}.joinToString("")
}
data class RemoteConfig(val host: String = "", val port: String = "22", val user: String = "", val note: String = "")
class RemoteStore(private val home: File) {
private val file = File(home, "remote.txt")
fun load(): RemoteConfig { if (!file.exists()) return RemoteConfig()
val p = file.readText().trim().split("|"); return RemoteConfig(p.getOrElse(0) { ""}, p.getOrElse(1) { "22"},
p.getOrElse(2) { ""}, p.getOrElse(3) { ""})}
fun save(c: RemoteConfig) { home.mkdirs(); file.writeText(listOf(c.host, c.port, c.user, c.note)
.joinToString("|") { it.replace("|", " ")})}
}
val GroupRoles = listOf("日常管家", "编程", "手机操控", "挖洞", "陪聊", "交易")

// ---------- 自定义提示词：主人自己的文件导入，本地存不外传 ----------
data class CustomPrompt(val name: String, val content: String, val enabled: Boolean)
class PromptStore(private val home: File) {
    private val dir = File(home, "prompts")
    private val enabledFile = File(home, "prompts-enabled.txt")
    private fun safe(name: String) = name.trim().replace(Regex("[^\\w\\-\\u4e00-\\u9fa5]"), "_").ifBlank { "提示词" }
    fun list(): List<CustomPrompt> {
        if (!dir.exists()) return emptyList()
        val enabled = if (enabledFile.exists()) enabledFile.readLines().map { it.trim() }.toSet() else emptySet()
        return dir.listFiles { f -> f.extension == "txt" }?.sortedBy { it.name }?.map {
            CustomPrompt(it.nameWithoutExtension, it.readText(), it.nameWithoutExtension in enabled)
        } ?: emptyList()
    }
    fun import(name: String, content: String): CustomPrompt {
        dir.mkdirs(); val n = safe(name)
        File(dir, "$n.txt").writeText(content.trim())
        setEnabled(n, true)
        return CustomPrompt(n, content.trim(), true)
    }
    fun setEnabled(name: String, on: Boolean) {
        home.mkdirs()
        val cur = if (enabledFile.exists()) enabledFile.readLines().map { it.trim() }.filter { it.isNotBlank() }.toMutableSet() else mutableSetOf()
        if (on) cur.add(name) else cur.remove(name)
        enabledFile.writeText(cur.joinToString("\n"))
    }
    fun remove(name: String) { File(dir, "$name.txt").delete(); setEnabled(name, false) }
    /** 启用中的自定义提示词拼进系统提示，单条截断防撑爆上下文；内容只在本机拼装。 */
    fun enabledPrompt(): String = list().filter { it.enabled }
        .joinToString(" ") { "自定义提示词「${it.name}」：" + it.content.take(6000) }
}

// ---------- GLOBAL.md 全局规则：固化规则，任务前自动加载 ----------
class GlobalRulesStore(private val home: File) {
    private val file = File(home, "GLOBAL.md")
    fun load(): String {
        if (!file.exists()) {
            home.mkdirs()
            file.writeText(DEFAULT)
        }
        return file.readText()
    }
    fun save(text: String) { home.mkdirs(); file.writeText(text) }
    /** 任务前加载进系统提示，截断防撑爆上下文。 */
    fun prompt(): String = "GLOBAL.md 全局规则（任务前已加载）：" + load().take(3000)
    companion object {
        const val DEFAULT = "# GLOBAL.md 全局规则\n" +
            "1. 本地网关超时先重启进程，别改配置。\n" +
            "2. 浏览器优先 execute_js。\n"
    }
}

// ---------- Magpie 看门狗逻辑：探端口、二次确认防误杀、间隔随机化 ----------
object WatchdogLogic {
    /** 随机间隔 47~83 秒，不整点不固定节奏。 */
    fun nextIntervalMs(random: kotlin.random.Random = kotlin.random.Random): Long =
        random.nextLong(47_000, 83_000)
    /** 两次探活都失败才重启，防一次抖动误杀。 */
    fun shouldRestart(firstProbeOk: Boolean, secondProbeOk: Boolean): Boolean =
        !firstProbeOk && !secondProbeOk
    /** 缺宿主服务的插件跳过验证并明说。 */
    fun pluginVerifyNote(name: String, manifest: String): String =
        if (name.contains("dsh-free-search") || manifest.contains("dsh-free-search"))
            "跳过：缺宿主服务（dsh-free-search），未验证，不冒充通过"
        else ""
}
