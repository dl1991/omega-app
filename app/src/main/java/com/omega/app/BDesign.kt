package com.omega.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.omega.app.features.EventFlow
import com.omega.app.ui.MainViewModel
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * B 设计稿四页（2026-12-17 13:26 我的/事项/信息茧房/文件）严格还原层。
 * 结构照稿：身份头（小包子+Omega小包子+副题+右侧圆钮）→ 大标题 → 内容卡。
 * 保留差异：包子黑底白团子单色（规矩优先于稿奶油色）；底部五页（稿六格不跟）；
 * 稿中假数据（128/68%/Pro/ID 等）不造，全部真实数或如实空状态。
 */

@Composable
fun CircleIconBtn(kind: OmegaIconKind, desc: String, dot: Boolean = false, onClick: () -> Unit) {
    Box(
        Modifier.size(38.dp).clip(CircleShape).background(DT.Card)
            .border(1.dp, DT.Stroke, CircleShape).clickable { onClick() }
            .semantics { contentDescription = desc },
        contentAlignment = Alignment.Center
    ) {
        OmegaIcon(kind, DT.Ink, 20)
        if (dot) Box(
            Modifier.align(Alignment.TopEnd).padding(top = 7.dp, end = 8.dp)
                .size(7.dp).clip(CircleShape).background(Color(0xFFE5484D))
        )
    }
}

/** 稿身份头：左小包子 + Omega小包子粗体 + 灰副题，右圆钮。 */
@Composable
fun IdentityHeader(sub: String, actions: List<Triple<OmegaIconKind, String, () -> Unit>>, bellDot: Boolean = false) {
    Row(Modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        BunAvatar(48)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("白团子", color = DT.Ink, fontSize = 17.sp, lineHeight = 21.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                Spacer(Modifier.width(7.dp))
                Box(Modifier.clip(RoundedCornerShape(50)).background(DT.Fill).padding(horizontal = 8.dp, vertical = 1.dp)) {
                    Text("Omega", color = DT.Secondary, fontSize = 10.sp, lineHeight = 13.sp)
                }
            }
            Text(sub, color = DT.Secondary, fontSize = 12.sp, lineHeight = 16.sp, maxLines = 1)
        }
        actions.forEachIndexed { i, (kind, desc, act) ->
            if (i > 0) Spacer(Modifier.width(8.dp))
            CircleIconBtn(kind, desc, dot = bellDot && kind == OmegaIconKind.Reminder) { act() }
        }
    }
}

@Composable
fun BigTitle(title: String, side: String = "", action: String = "", onAction: (() -> Unit)? = null) {
    Row(Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 12.dp), verticalAlignment = Alignment.Bottom) {
        Text(title, color = DT.Ink, fontSize = DT.PageTitle, lineHeight = DT.PageTitleLine, fontFamily = DT.Serif, fontWeight = FontWeight.Medium, maxLines = 1)
        if (side.isNotEmpty()) {
            Spacer(Modifier.width(10.dp))
            Text(side, color = DT.Secondary, fontSize = 13.sp, lineHeight = 18.sp,
                modifier = Modifier.padding(bottom = 3.dp))
        }
        Spacer(Modifier.weight(1f))
        if (action.isNotEmpty() && onAction != null) {
            Text("$action ›", color = DT.Secondary, fontSize = 12.sp,
                modifier = Modifier.clickable { onAction() }.padding(bottom = 4.dp)
                    .semantics { contentDescription = action })
        }
    }
}

/** 稿统计条：大数字+灰标签，竖发丝线分隔，无卡框。 */
@Composable
fun StatStrip(stats: List<Triple<String, String, Color>>) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        stats.forEachIndexed { i, (v, l, c) ->
            if (i > 0) Box(Modifier.width(1.dp).height(34.dp).background(DT.Divider))
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(v, color = c, fontSize = 19.sp, lineHeight = 23.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                Text(l, color = DT.Secondary, fontSize = 11.sp, lineHeight = 15.sp, maxLines = 1)
            }
        }
    }
}

/** 稿筛选：选中黑胶囊白字，未选纯文字灰，无描边。 */
@Composable
fun TextChips(labels: List<String>, selected: Int, onPick: (Int) -> Unit) {
    Row(
        Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        labels.forEachIndexed { i, l ->
            val on = i == selected
            Box(
                Modifier.clip(RoundedCornerShape(50))
                    .background(if (on) Color(0xFF8B7CF6) else Color.Transparent)
                    .clickable { onPick(i) }
                    .padding(horizontal = if (on) 16.dp else 2.dp, vertical = 6.dp)
                    .semantics { contentDescription = l }
            ) {
                Text(l, color = if (on) Color.White else DT.Secondary, fontSize = 14.sp,
                    lineHeight = 18.sp, fontWeight = if (on) FontWeight.SemiBold else FontWeight.Normal)
            }
        }
    }
}

/** 稿分区头：粗标题 + 灰计数胶囊 + 右查看全部。 */
@Composable
fun SectionHead(title: String, count: Int? = null, action: String = "", onAction: (() -> Unit)? = null) {
    Row(Modifier.fillMaxWidth().padding(top = 20.dp, bottom = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title, color = DT.Ink, fontSize = 16.sp, lineHeight = 21.sp, fontWeight = FontWeight.SemiBold)
        if (count != null) {
            Spacer(Modifier.width(8.dp))
            Box(Modifier.clip(RoundedCornerShape(50)).background(DT.Fill).padding(horizontal = 8.dp, vertical = 1.dp)) {
                Text("$count", color = DT.Secondary, fontSize = 11.sp, lineHeight = 15.sp)
            }
        }
        Spacer(Modifier.weight(1f))
        if (action.isNotEmpty() && onAction != null)
            Text("$action ›", color = DT.Secondary, fontSize = 12.sp,
                modifier = Modifier.clickable { onAction() }.semantics { contentDescription = action })
    }
}

@Composable
fun EmptyCompact(text: String) {
    Box(
        Modifier.fillMaxWidth().commercialCard().padding(horizontal = 16.dp, vertical = 14.dp)
    ) { Text(text, color = DT.Secondary, fontSize = 13.sp, lineHeight = 19.sp) }
}

/** 稿进度环：浅灰轨 + 黑弧，中心百分比。 */
@Composable
fun RingProgress(pct: Int, sizeDp: Int = 76) {
    Box(Modifier.size(sizeDp.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val sw = size.width * 0.09f
            val inset = sw / 2
            drawArc(Color(0xFFEEE6D6), -90f, 360f, false, Offset(inset, inset),
                Size(size.width - sw, size.height - sw), style = Stroke(sw, cap = StrokeCap.Round))
            if (pct > 0) drawArc(DT.Ink, -90f, 360f * pct / 100f, false, Offset(inset, inset),
                Size(size.width - sw, size.height - sw), style = Stroke(sw, cap = StrokeCap.Round))
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("$pct%", color = DT.Ink, fontSize = 19.sp, lineHeight = 22.sp, fontWeight = FontWeight.Bold)
            Text("已完成", color = DT.Secondary, fontSize = 10.sp, lineHeight = 13.sp)
        }
    }
}

fun greetingWord(): String = when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
    in 5..10 -> "早上好"; in 11..13 -> "中午好"; in 14..18 -> "下午好"; in 19..23 -> "晚上好"; else -> "夜深了"
}
fun todayLabel(): String =
    SimpleDateFormat("M月d日 EEEE", Locale.CHINA).format(Date())
fun weekLabel(): String {
    val cal = Calendar.getInstance()
    cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
    val mon = cal.time
    cal.add(Calendar.DAY_OF_YEAR, 6)
    val f = SimpleDateFormat("M月d日", Locale.CHINA)
    return "本周 · ${f.format(mon)} — ${f.format(cal.time)}"
}

// ================= 事项页（照 B 稿事项页） =================
@Composable
fun TasksScreenB(vm: MainViewModel) {
    var filter by remember { mutableIntStateOf(0) }
    var refresh by remember { mutableIntStateOf(0) }
    val pending by vm.pendingApproval.collectAsState()
    val events = remember(refresh, pending) { vm.events() }
    val (planTask, planSteps) = remember(refresh) { vm.planStore.load() }
    val doneSteps = planSteps.count { it.done }
    val total = planSteps.size
    val approvalEvents = events.filter { it.contains("等待批准") }
    val doing = events.count { it.contains("收到任务") } + (total - doneSteps)
    val done = events.count { it.contains("完成") || it.contains("已批准") } + doneSteps
    // 进度卡与四格同源：分母=进行中+已完成，不再单独用规划步数
    val totalAll = doing + done
    val pct = if (totalAll == 0) 0 else done * 100 / totalAll
    val waiting = approvalEvents.size + if (pending != null) 1 else 0
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = DT.PagePad, vertical = 4.dp)
    ) {
        IdentityHeader(
            if (waiting > 0) "${greetingWord()}，今天有 $waiting 项待处理" else "${greetingWord()}，今天没有待处理",
            listOf(
                Triple(OmegaIconKind.FindMemory, "搜索事项") { filter = 0 },
                Triple(OmegaIconKind.Reminder, "待审批") { filter = 1 }
            ), bellDot = waiting > 0
        )
        BigTitle("事项", todayLabel(), "全部已读") { refresh++ }
        // 任务进度卡（稿同款：左标题周区间+进度条，右环，下四格）
        Column(Modifier.fillMaxWidth().commercialCard().padding(DT.CardPad)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("任务进度", color = DT.Ink, fontSize = 16.sp, lineHeight = 21.sp, fontWeight = FontWeight.Bold)
                    Text(weekLabel(), color = DT.Secondary, fontSize = 12.sp, lineHeight = 16.sp)
                    Spacer(Modifier.height(14.dp))
                    ProgressBar(if (totalAll == 0) 0f else done.toFloat() / totalAll)
                    Spacer(Modifier.height(7.dp))
                    Row {
                        Text("已完成 $done / $totalAll 项", color = DT.Secondary, fontSize = 12.sp, modifier = Modifier.weight(1f))
                        Text("保持节奏", color = Color(0xFF7A8BA8), fontSize = 12.sp)
                    }
                }
                Spacer(Modifier.width(14.dp))
                RingProgress(pct)
            }
            Spacer(Modifier.height(14.dp))
            StatStrip(listOf(
                Triple("$waiting", "待处理", DT.Ink),
                Triple("$doing", "进行中", DT.Ink),
                Triple("$done", "已完成", DT.Ink),
                Triple("0", "已逾期", Color(0xFFE5484D))
            ))
        }
        Spacer(Modifier.height(16.dp))
        TextChips(listOf("全部", "待审批", "任务", "已逾期"), filter) { filter = it }
        // 待审批分区
        if (filter == 0 || filter == 1) {
            SectionHead("待审批", waiting, "查看全部") { filter = 1 }
            if (pending != null) {
                Column(Modifier.fillMaxWidth().commercialCard().padding(DT.CardPad)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.clip(RoundedCornerShape(6.dp)).background(Color(0xFFE8EEF7))
                            .padding(horizontal = 7.dp, vertical = 2.dp)) {
                            Text("审批", color = Color(0xFF4A6FA5), fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Spacer(Modifier.width(8.dp))
                        Text("高风险任务待批准", color = DT.Ink, fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(pending ?: "", color = DT.Secondary, fontSize = 13.sp, lineHeight = 18.sp)
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        SecondaryButton("驳回", Modifier.weight(1f)) { vm.approve(false); refresh++ }
                        PrimaryButton("通过", Modifier.weight(1f)) { vm.approve(true); refresh++ }
                    }
                }
            } else if (approvalEvents.isEmpty()) {
                EmptyCompact("暂无待审批。在对话里交代高风险的事，这里会出现审批卡。")
            } else {
                GroupCard {
                    approvalEvents.takeLast(5).reversed().forEachIndexed { i, line ->
                        if (i > 0) DividerLine()
                        val ev = EventFlow.parse(line)
                        ListRow(OmegaIconKind.Approval, ev?.title ?: line, ev?.time ?: "", showChevron = false)
                    }
                }
            }
        }
        // 今日任务分区（规划拆步真数据）
        if (filter == 0 || filter == 2) {
            SectionHead("今日任务", total, "查看全部") { filter = 2 }
            if (planSteps.isEmpty()) {
                EmptyCompact("暂无任务。在对话里交代一件事，规划拆步会出现在这里。")
            } else {
                if (planTask.isNotBlank())
                    Text(planTask, color = DT.Secondary, fontSize = 12.sp, modifier = Modifier.padding(bottom = 6.dp))
                Column {
                    planSteps.forEachIndexed { i, step ->
                        Row(
                            Modifier.fillMaxWidth().clickable { vm.planStore.toggle(i); refresh++ }
                                .padding(vertical = 9.dp)
                                .semantics { contentDescription = step.title },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                Modifier.size(22.dp).clip(CircleShape)
                                    .background(if (step.done) Color(0xFF8B7CF6) else DT.Card)
                                    .border(1.5.dp, if (step.done) DT.Ink else DT.Tertiary, CircleShape),
                                contentAlignment = Alignment.Center
                            ) { if (step.done) OmegaIcon(OmegaIconKind.Check, Color.White, 13) }
                            Spacer(Modifier.width(12.dp))
                            Text(step.title, color = if (step.done) DT.Secondary else DT.Ink,
                                fontSize = 15.sp, lineHeight = 20.sp, modifier = Modifier.weight(1f))
                            Box(Modifier.clip(RoundedCornerShape(6.dp))
                                .background(if (step.done) Color(0xFFE6F2E6) else Color(0xFFE8EEF7))
                                .padding(horizontal = 8.dp, vertical = 3.dp)) {
                                Text(if (step.done) "已完成" else "进行中",
                                    color = if (step.done) Color(0xFF4E7A4E) else Color(0xFF4A6FA5), fontSize = 11.sp)
                            }
                            Text("  ›", color = DT.Tertiary, fontSize = 16.sp)
                        }
                        if (i < planSteps.size - 1)
                            Box(Modifier.fillMaxWidth().padding(start = 34.dp).height(1.dp).background(DT.Divider))
                    }
                }
            }
        }
        if (filter == 3) {
            SectionHead("已逾期", 0)
            EmptyCompact("没有已逾期事项。")
        }
        // 事件动态（真实事件流，稿结构延伸）
        if (filter == 0 && events.isNotEmpty()) {
            SectionHead("最近动态", events.size)
            GroupCard {
                events.takeLast(6).reversed().forEachIndexed { i, line ->
                    if (i > 0) DividerLine()
                    val ev = EventFlow.parse(line)
                    ListRow(
                        if (line.contains("完成")) OmegaIconKind.Check else OmegaIconKind.Clock,
                        (ev?.label ?: "") + " · " + (ev?.title ?: line), ev?.time ?: "",
                        showChevron = false
                    )
                }
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}

// ================= 文件页（照 B 稿文件页） =================
private fun fmtSize(bytes: Long): String = when {
    bytes >= 1024L * 1024 * 1024 -> "%.1f GB".format(bytes / 1073741824.0)
    bytes >= 1024L * 1024 -> "%.1f MB".format(bytes / 1048576.0)
    bytes >= 1024 -> "%.0f KB".format(bytes / 1024.0)
    else -> "$bytes B"
}
private fun fileKind(name: String): Triple<String, Color, Color> {
    val e = name.substringAfterLast('.', "").lowercase()
    return when (e) {
        "pdf" -> Triple("PDF", Color(0xFFFDECEC), Color(0xFFD64545))
        "png", "jpg", "jpeg", "webp", "gif" -> Triple("图片", Color(0xFFE8EEF7), Color(0xFF4A6FA5))
        "doc", "docx", "txt", "md" -> Triple("文档", Color(0xFFE6F2E6), Color(0xFF4E7A4E))
        "mp3", "wav", "m4a" -> Triple("音频", Color(0xFFFBF0DC), Color(0xFFA87A3F))
        "xls", "xlsx", "csv" -> Triple("表格", Color(0xFFE6F2E6), Color(0xFF3E7A5E))
        "zip", "tar", "gz" -> Triple("压缩包", Color(0xFFF1EEF7), Color(0xFF6B6257))
        "kt", "py", "js", "json", "html", "sh" -> Triple("代码", Color(0xFFF1EEF7), Color(0xFF5B5BD6))
        else -> Triple("文件", DT.Fill, DT.Secondary)
    }
}

@Composable
fun FilesScreenB(vm: MainViewModel) {
    val ctx = LocalContext.current
    val prefs = remember { ctx.getSharedPreferences("omega_files", Context.MODE_PRIVATE) }
    var filter by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    var showNew by remember { mutableStateOf(false) }
    var starred by remember {
        mutableStateOf(prefs.getStringSet("starred", emptySet())?.toSet() ?: emptySet())
    }
    var recent by remember {
        mutableStateOf(prefs.getString("recent", "")?.split("\n")?.filter { it.isNotBlank() } ?: emptyList())
    }
    val terminal by vm.terminal.collectAsState()
    var cmd by remember { mutableStateOf("ls -la") }
    val dir = remember(refresh) {
        File(ctx.filesDir, "omega-home/sandbox").apply { mkdirs() }
    }
    val allFiles = remember(refresh) {
        (dir.listFiles()?.filter { it.isFile }?.sortedByDescending { it.lastModified() } ?: emptyList())
    }
    val totalBytes = allFiles.sumOf { it.length() }
    val shown = allFiles.filter { f ->
        val e = f.extension.lowercase()
        val byFilter = when (filter) {
            1 -> f.lastModified() > System.currentTimeMillis() - 7L * 24 * 3600 * 1000
            2 -> f.name in starred
            3 -> e in listOf("txt", "md", "doc", "docx", "pdf")
            4 -> e in listOf("png", "jpg", "jpeg", "webp", "gif")
            5 -> e !in listOf("txt", "md", "doc", "docx", "pdf", "png", "jpg", "jpeg", "webp", "gif")
            else -> true
        }
        byFilter && (query.isBlank() || f.name.contains(query, ignoreCase = true))
    }
    fun openFile(f: File) {
        recent = (listOf(f.name) + recent.filter { it != f.name }).take(20)
        prefs.edit().putString("recent", recent.joinToString("\n")).apply()
        vm.runSandbox("cat \"${f.name}\" | head -n 40")
    }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = DT.PagePad, vertical = 4.dp)
    ) {
        IdentityHeader("让文件，轻一点。", listOf(
            Triple(OmegaIconKind.FindMemory, "搜索文件") { },
            Triple(OmegaIconKind.SaveSkill, "新建文件") { showNew = !showNew }
        ))
        BigTitle("文件")
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("共 ${allFiles.size} 个文件 · 已用 ${fmtSize(totalBytes)}",
                color = DT.Secondary, fontSize = 13.sp, modifier = Modifier.weight(1f))
            Text("管理 ›", color = DT.Secondary, fontSize = 12.sp,
                modifier = Modifier.clickable { showNew = true }.semantics { contentDescription = "管理文件" })
        }
        Spacer(Modifier.height(8.dp))
        ProgressBar(if (allFiles.isEmpty()) 0f else 1f)
        Spacer(Modifier.height(14.dp))
        // 搜索胶囊（稿同款灰底）
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(50)).background(DT.FillSoft)
                .padding(horizontal = 16.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OmegaIcon(OmegaIconKind.FindMemory, DT.Secondary, 19)
            Spacer(Modifier.width(9.dp))
            Box(Modifier.weight(1f)) {
                if (query.isEmpty()) Text("搜索文件名、类型", color = DT.Tertiary, fontSize = 14.sp)
                BasicTextField(
                    value = query, onValueChange = { query = it }, singleLine = true,
                    textStyle = TextStyle(color = DT.Ink, fontSize = 14.sp),
                    modifier = Modifier.fillMaxWidth().semantics { contentDescription = "搜索文件名" }
                )
            }
            OmegaIcon(OmegaIconKind.Settings, DT.Secondary, 19)
        }
        Spacer(Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.weight(1f)) {
                TextChips(listOf("全部", "近期", "收藏", "文档", "图片", "其他"), filter) { filter = it }
            }
            Text("最近更新", color = DT.Ink, fontSize = 12.sp)
        }
        Spacer(Modifier.height(16.dp))
        // 三快捷格（稿同款灰格+图标+名+计数，真实数）
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            val tiles = listOf(
                Triple(OmegaIconKind.Files, "全部文件", "${allFiles.size} 项"),
                Triple(OmegaIconKind.Skill, "收藏", "${starred.count { s -> allFiles.any { it.name == s } }} 项"),
                Triple(OmegaIconKind.Clock, "最近使用", "${recent.count { r -> allFiles.any { it.name == r } }} 项")
            )
            tiles.forEachIndexed { i, (kind, label, count) ->
                Column(Modifier.weight(1f).clickable { filter = when (i) { 1 -> 2; 2 -> 1; else -> 0 } }
                    .semantics { contentDescription = label }) {
                    Box(
                        Modifier.fillMaxWidth().height(72.dp).commercialCard(16),
                        contentAlignment = Alignment.Center
                    ) { OmegaIcon(kind, DT.Secondary, 30) }
                    Spacer(Modifier.height(7.dp))
                    Text(label, color = DT.Ink, fontSize = 13.sp, fontWeight = FontWeight.Medium,
                        modifier = Modifier.align(Alignment.CenterHorizontally))
                    Text(count, color = DT.Secondary, fontSize = 11.sp,
                        modifier = Modifier.align(Alignment.CenterHorizontally))
                }
            }
        }
        SectionHead("最近文件", null, "查看全部") { filter = 0; query = "" }
        if (shown.isEmpty()) {
            EmptyCompact(
                if (allFiles.isEmpty()) "还没有文件。让智能体写文件，或点右上角加号新建。"
                else "这个分类下没有文件，换个筛选看看。"
            )
        } else {
            Column {
                shown.forEachIndexed { i, f ->
                    val (kindLabel, bg, fg) = fileKind(f.name)
                    Row(
                        Modifier.fillMaxWidth().clickable { openFile(f) }.padding(vertical = 9.dp)
                            .semantics { contentDescription = f.name },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            Modifier.size(44.dp).clip(RoundedCornerShape(11.dp)).background(bg),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                f.extension.uppercase().take(4).ifBlank { "FILE" },
                                color = fg, fontSize = 9.sp, fontWeight = FontWeight.Bold, maxLines = 1
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(f.name, color = DT.Ink, fontSize = 15.sp, lineHeight = 20.sp,
                                fontWeight = FontWeight.Medium, maxLines = 1)
                            Text(
                                "$kindLabel · ${fmtSize(f.length())} · " +
                                    SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(Date(f.lastModified())),
                                color = DT.Secondary, fontSize = 12.sp, lineHeight = 16.sp, maxLines = 1
                            )
                        }
                        val isStar = f.name in starred
                        Box(
                            Modifier.size(36.dp).clickable {
                                starred = if (isStar) starred - f.name else starred + f.name
                                prefs.edit().putStringSet("starred", starred).apply()
                            }.semantics { contentDescription = if (isStar) "取消收藏 ${f.name}" else "收藏 ${f.name}" },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(if (isStar) "★" else "☆",
                                color = if (isStar) DT.Ink else DT.Tertiary, fontSize = 20.sp)
                        }
                    }
                    if (i < shown.size - 1)
                        Box(Modifier.fillMaxWidth().padding(start = 56.dp).height(1.dp).background(DT.Divider))
                }
            }
        }
        if (showNew) {
            var newName by remember { mutableStateOf("note.txt") }
            var newText by remember { mutableStateOf("") }
            Spacer(Modifier.height(16.dp))
            SectionCard("新建文件", "写进数据家沙箱目录", OmegaIconKind.SaveSkill) {
                OmegaTextField(newName, { newName = it }, "文件名")
                OmegaTextField(newText, { newText = it }, "文件内容", minLines = 3)
                ButtonRow("新建文件", "删除该文件",
                    onPrimary = { vm.createFile(newName, newText); refresh++ },
                    onSecondary = { vm.deleteFile(newName); refresh++ })
            }
        }
        Spacer(Modifier.height(16.dp))
        SectionCard("终端", "在沙箱目录运行命令，点文件预览也显示在这里", OmegaIconKind.Terminal) {
            Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Color(0xFF211D19)).padding(14.dp)) {
                Text(terminal.ifBlank { "$ 待运行" }, color = Color(0xFFD8CDB8),
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace, fontSize = 13.sp, lineHeight = 19.sp)
            }
            OmegaTextField(cmd, { cmd = it }, "命令")
            PrimaryButton("运行命令", Modifier.fillMaxWidth()) { vm.runSandbox(cmd) }
        }
        Spacer(Modifier.height(20.dp))
    }
}

// ================= 信息茧房页（照 B 稿信息茧房页） =================
@Composable
fun CocoonScreenB(vm: MainViewModel, onGoChat: () -> Unit) {
    val ctx = LocalContext.current
    var filter by remember { mutableStateOf("最近") }
    var source by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    val feedNote by vm.feedNote.collectAsState()
    val itemsAll = remember(refresh, feedNote) { vm.feedStore.list() }
    val favCount = itemsAll.count { it.fav }
    val interests = remember(refresh, feedNote) { vm.feedStore.interests() }
    val items = when (filter) {
        "收藏" -> itemsAll.filter { it.fav }
        "为你挑" -> itemsAll.sortedByDescending { vm.feedStore.score(it) }
        else -> itemsAll
    }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = DT.PagePad, vertical = 4.dp)
    ) {
        // 稿页头：左茧房图标+大标题+副题，右铃+齿轮
        Row(Modifier.fillMaxWidth().padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            OmegaIcon(OmegaIconKind.Cocoon, DT.Ink, 30)
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text("信息茧房", color = DT.Ink, fontSize = 25.sp, lineHeight = 30.sp, fontFamily = DT.Serif, fontWeight = FontWeight.Medium)
                Text("只留重要的，屏蔽噪音", color = DT.Secondary, fontSize = 12.sp, lineHeight = 16.sp)
            }
            CircleIconBtn(OmegaIconKind.Reminder, "刷新抓取", dot = feedNote.contains("正在")) { vm.refreshFeed() }
            Spacer(Modifier.width(8.dp))
            CircleIconBtn(OmegaIconKind.Settings, "信息源设置") { filter = "信息源" }
        }
        Spacer(Modifier.height(18.dp))
        // 问候行（稿同款）
        Row(verticalAlignment = Alignment.CenterVertically) {
            BunAvatar(52)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("${greetingWord()}，白团子", color = DT.Ink, fontSize = 16.sp,
                        lineHeight = 21.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                }
                Text("${todayLabel()} · " + if (itemsAll.isEmpty()) "今天的茧房很干净" else "已收纳 ${itemsAll.size} 条",
                    color = DT.Secondary, fontSize = 12.sp, lineHeight = 16.sp, maxLines = 1)
            }
            Box(
                Modifier.clip(RoundedCornerShape(50)).background(DT.FillSoft)
                    .clickable { filter = "收藏" }.padding(horizontal = 12.dp, vertical = 7.dp)
                    .semantics { contentDescription = "我的茧房" }
            ) { Text("› 我的茧房", color = DT.Ink, fontSize = 12.sp, fontWeight = FontWeight.Medium) }
        }
        Spacer(Modifier.height(16.dp))
        // 晨间小报卡（稿同款暖白卡：标签行+大标题+编号三行+页脚）
        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(DT.CardRadius.dp))
                .background(Color(0xFFFCFAF6)).border(1.dp, Color(0xFFF3EDE2), RoundedCornerShape(DT.CardRadius.dp))
                .padding(DT.CardPad)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.clip(RoundedCornerShape(6.dp)).background(DT.Card)
                    .padding(horizontal = 7.dp, vertical = 2.dp)) {
                    Text("☀ 晨间小报", color = DT.Ink, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(Modifier.width(8.dp))
                Text("MORNING BRIEF", color = DT.Tertiary, fontSize = 10.sp, modifier = Modifier.weight(1f))
                Text(SimpleDateFormat("M月d日 HH:mm", Locale.CHINA).format(Date()) + " ›",
                    color = DT.Secondary, fontSize = 11.sp)
            }
            Spacer(Modifier.height(12.dp))
            Text("今天，值得知道的三件事", color = DT.Ink, fontSize = 19.sp,
                lineHeight = 25.sp, fontFamily = DT.Serif, fontWeight = FontWeight.Medium)
            Box(Modifier.padding(top = 7.dp).width(34.dp).height(2.dp).background(Color(0xFFE8C98A)))
            Spacer(Modifier.height(8.dp))
            val top3 = itemsAll.take(3)
            if (top3.isEmpty()) {
                Text("暂无抓取内容，点右上角铃铛或下方按钮刷新抓取。",
                    color = DT.Secondary, fontSize = 13.sp, lineHeight = 19.sp,
                    modifier = Modifier.padding(vertical = 8.dp))
            } else {
                top3.forEachIndexed { i, item ->
                    Row(
                        Modifier.fillMaxWidth().clickable {
                            if (item.link.isNotBlank()) try {
                                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.link)))
                            } catch (e: Exception) {}
                        }.padding(vertical = 9.dp).semantics { contentDescription = item.title },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(24.dp).clip(CircleShape).background(Color(0xFFF1EDE4)),
                            contentAlignment = Alignment.Center) {
                            Text("${i + 1}", color = DT.Secondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(item.title, color = DT.Ink, fontSize = 15.sp, lineHeight = 20.sp,
                                fontWeight = FontWeight.Medium, maxLines = 1)
                            Text(item.source, color = DT.Secondary, fontSize = 12.sp, maxLines = 1)
                        }
                        Text("›", color = DT.Tertiary, fontSize = 17.sp)
                    }
                    if (i < top3.size - 1)
                        Box(Modifier.fillMaxWidth().padding(start = 36.dp).height(1.dp).background(Color(0xFFF3EDE2)))
                }
            }
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    if (interests.isEmpty()) "兴趣词本地学习中" else "已学兴趣词 ${interests.size} 个",
                    color = DT.Secondary, fontSize = 12.sp, modifier = Modifier.weight(1f)
                )
                Box(
                    Modifier.clip(RoundedCornerShape(50)).background(Color(0xFF8B7CF6))
                        .clickable { vm.send("简报"); onGoChat() }
                        .padding(horizontal = 14.dp, vertical = 7.dp)
                        .semantics { contentDescription = "查看小报" }
                ) { Text("查看小报 →", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold) }
            }
        }
        Spacer(Modifier.height(16.dp))
        if (feedNote.contains("正在")) LoadingRow(feedNote) else NoteBar(feedNote, feedNote.contains("失败"))
        // 统计条（稿同款无框三格）
        StatStrip(listOf(
            Triple("${itemsAll.size}", "今日已收纳", DT.Ink),
            Triple("$favCount", "已收藏", DT.Ink),
            Triple("${interests.size}", "兴趣词", DT.Ink)
        ))
        // 收藏三色格（稿同款）
        SectionHead("收藏", null, "全部") { filter = "收藏" }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            val tiles = listOf(
                Triple("收藏夹", "$favCount 篇文章", Color(0xFFFBF6EC)),
                Triple("稍后看", "${itemsAll.count { it.liked }} 条待读", Color(0xFFEFF3F9)),
                Triple("精选标签", "${interests.size} 个标签", Color(0xFFEDF5F0))
            )
            tiles.forEach { (label, count, bg) ->
                Column(
                    Modifier.weight(1f).clip(RoundedCornerShape(16.dp)).background(bg)
                        .clickable { filter = "收藏" }.padding(14.dp)
                        .semantics { contentDescription = label }
                ) {
                    OmegaIcon(
                        when (label) { "收藏夹" -> OmegaIconKind.Skill; "稍后看" -> OmegaIconKind.Files; else -> OmegaIconKind.Lesson },
                        DT.Secondary, 22
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(label, color = DT.Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                    Text(count, color = DT.Secondary, fontSize = 11.sp, maxLines = 1)
                    Spacer(Modifier.height(8.dp))
                    Text("→", color = DT.Tertiary, fontSize = 13.sp, modifier = Modifier.align(Alignment.End))
                }
            }
        }
        // 已收进茧房列表（稿同款行）
        SectionHead("已收进茧房", items.size, "全部") { filter = "最近" }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            listOf("最近", "为你挑", "收藏").forEach { Chip(it, filter == it) { filter = it } }
            Spacer(Modifier.weight(1f))
            Chip("刷新抓取", false) { vm.refreshFeed() }
        }
        Spacer(Modifier.height(10.dp))
        if (items.isEmpty()) {
            EmptyCompact("还没有内容。点刷新抓取，从信息源拉最新文章。")
        } else {
            Column {
                items.take(30).forEachIndexed { i, item ->
                    Row(
                        Modifier.fillMaxWidth().padding(vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconBadge(OmegaIconKind.Lesson, sizeDp = 40)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(item.title, color = DT.Ink, fontSize = 14.sp, lineHeight = 19.sp,
                                fontWeight = FontWeight.Medium, maxLines = 2)
                            Text(
                                item.source + " · " +
                                    SimpleDateFormat("MM-dd HH:mm", Locale.CHINA).format(Date(item.at)),
                                color = DT.Secondary, fontSize = 11.sp, maxLines = 1
                            )
                        }
                        Text(
                            SimpleDateFormat("HH:mm", Locale.CHINA).format(Date(item.at)),
                            color = DT.Secondary, fontSize = 11.sp
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(start = 52.dp, bottom = 8.dp)) {
                        ToolChip(if (item.liked) "已点赞" else "点赞", Modifier.weight(1f)) {
                            vm.feedStore.update(item.id, liked = !item.liked); refresh++ }
                        ToolChip(if (item.fav) "已收藏" else "收藏", Modifier.weight(1f)) {
                            vm.feedStore.update(item.id, fav = !item.fav); refresh++ }
                        ToolChip("打开", Modifier.weight(1f)) {
                            if (item.link.isNotBlank()) try {
                                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.link)))
                            } catch (e: Exception) {} }
                        ToolChip("删除", Modifier.weight(1f)) {
                            vm.feedStore.update(item.id, deleted = true); refresh++ }
                    }
                    if (i < items.take(30).size - 1)
                        Box(Modifier.fillMaxWidth().padding(start = 52.dp).height(1.dp).background(DT.Divider))
                }
            }
        }
        // 子智能体动态
        val events = vm.events().take(4)
        SectionHead("子智能体动态", events.size)
        if (events.isEmpty()) EmptyCompact("暂无动态。派一次活，这里就有动态卡。")
        else GroupCard {
            events.forEachIndexed { i, line ->
                if (i > 0) DividerLine()
                val ev = EventFlow.parse(line)
                ListRow(OmegaIconKind.SubAgent, (ev?.label ?: "") + " · " + (ev?.title ?: line),
                    ev?.time ?: "", showChevron = false)
            }
        }
        if (filter == "信息源") {
            Spacer(Modifier.height(16.dp))
            SectionCard("信息源", "RSS 或 Atom 地址，可加可删", OmegaIconKind.Web) {
                vm.feedStore.sources().forEach { src ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(src, color = DT.Ink, fontSize = 12.sp, modifier = Modifier.weight(1f))
                        ToolChip("删") { vm.feedStore.removeSource(src); refresh++ }
                    }
                }
                OmegaTextField(source, { source = it }, "新信息源地址")
                PrimaryButton("添加信息源", Modifier.fillMaxWidth()) {
                    if (source.isNotBlank()) { vm.feedStore.addSource(source.trim()); source = ""; refresh++ } }
            }
        }
        Spacer(Modifier.height(20.dp))
    }
}
