package com.omega.app

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import android.graphics.Bitmap
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.omega.app.core.DisplayRunState
import com.omega.app.core.DisplaySessionState
import kotlinx.coroutines.delay

/**
 * Hermes 动效 × 旧 omega 融合层（2.13.0）。
 * 借 Hermes 路子：呼吸光环、全弹簧、工具胶囊转圈变对勾、顶部滑入提示、点按轻缩放。
 * 留旧 omega：深色过程卡（当前任务/当前步骤/最近步骤/停止），数据全真。
 * 固定资产不动：包子形象、底部五页、暖纸底衬线。
 */
object FusionMotion {
    // Hermes 全局弹簧：response 约 0.4、damping 约 0.8，换 Compose 参数
    fun <T> springSpec() = spring<T>(dampingRatio = 0.8f, stiffness = 260f)
    // Hermes 反编译实摘：页面级柔和弹簧 spring(0.86, 104)（defpackage/udb.java）
    fun <T> pageSpring() = spring<T>(dampingRatio = 0.86f, stiffness = 104f)
    // 旧 omega OmegaMotionKt 实摘：pressable spring(0.5, 400)
    val PressSpring = spring<Float>(dampingRatio = 0.5f, stiffness = 400f)
    // 旧 omega 过程卡深色
    val CardDark = Color(0xFF1D1B26)
    val CardDarkStroke = Color(0xFF34304A)
    val Violet = Color(0xFF8B7CF6)
    val VioletSoft = Color(0xFFB9AEFF)
    val DarkText = Color(0xFFF2F0FA)
    val DarkMuted = Color(0xFFA49EC4)
    val StopBg = Color(0xFF4A2320)
    val StopText = Color(0xFFFF6B5E)
    val DoneGreen = Color(0xFF4ADE80)
}

/** 点按轻缩放（Hermes 行点按弹簧） */
@Composable
fun Modifier.pressScale(onClick: () -> Unit): Modifier {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.96f else 1f, FusionMotion.PressSpring, label = "pressScale")
    return this.scale(scale).clickable(interactionSource = interaction, indication = null) { onClick() }
}

/** 呼吸包子：忙时包子外光环呼吸加细环扩散（Hermes 光球路子，形象还是包子） */
@Composable
fun BreathingBun(sizeDp: Int = 64, active: Boolean) {
    val transition = rememberInfiniteTransition(label = "breath")
    val breath by transition.animateFloat(
        0.94f, 1.06f,
        infiniteRepeatable(tween(1100, easing = LinearEasing), RepeatMode.Reverse), label = "breathScale")
    val ring by transition.animateFloat(
        0f, 1f,
        infiniteRepeatable(tween(2200, easing = LinearEasing), RepeatMode.Restart), label = "ring")
    val scale by animateFloatAsState(if (active) breath else 1f, FusionMotion.springSpec(), label = "bunScale")
    Box(Modifier.size((sizeDp + 22).dp), contentAlignment = Alignment.Center) {
        if (active) {
            Canvas(Modifier.size((sizeDp + 22).dp)) {
                val maxR = size.minDimension / 2f
                // 扩散细环：向外走并淡出
                drawCircle(
                    color = FusionMotion.Violet.copy(alpha = (1f - ring) * 0.45f),
                    radius = maxR * (0.72f + 0.28f * ring),
                    center = Offset(size.width / 2f, size.height / 2f),
                    style = Stroke(width = 1.5f, cap = StrokeCap.Round))
                // 呼吸柔光
                drawCircle(
                    brush = Brush.radialGradient(
                        listOf(FusionMotion.Violet.copy(alpha = 0.28f), Color.Transparent),
                        center = Offset(size.width / 2f, size.height / 2f), radius = maxR),
                    radius = maxR * breath,
                    center = Offset(size.width / 2f, size.height / 2f))
            }
        }
        Box(Modifier.scale(scale)) { BunAvatar(sizeDp) }
    }
}

/** 工具胶囊：转圈中变对勾（Hermes 工具行路子，旧 omega 胶囊形） */
@Composable
fun ToolCapsule(label: String, done: Boolean, seconds: String = "") {
    val transition = rememberInfiniteTransition(label = "spin")
    val angle by transition.animateFloat(
        0f, 360f, infiniteRepeatable(tween(900, easing = LinearEasing), RepeatMode.Restart), label = "angle")
    val pop by animateFloatAsState(if (done) 1f else 0.9f, FusionMotion.PressSpring, label = "pop")
    Row(
        Modifier.clip(RoundedCornerShape(50)).background(Color(0xFF2A2739))
            .border(1.dp, FusionMotion.CardDarkStroke, RoundedCornerShape(50))
            .padding(horizontal = 13.dp, vertical = 8.dp)
            .semantics { contentDescription = "工具：" + label + if (done) "，已完成" else "，进行中" },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(16.dp).scale(pop), contentAlignment = Alignment.Center) {
            if (done) {
                Canvas(Modifier.size(16.dp)) {
                    val w = 2.2f
                    drawLine(FusionMotion.DoneGreen, Offset(size.width * 0.18f, size.height * 0.55f),
                        Offset(size.width * 0.42f, size.height * 0.78f), w, StrokeCap.Round)
                    drawLine(FusionMotion.DoneGreen, Offset(size.width * 0.42f, size.height * 0.78f),
                        Offset(size.width * 0.84f, size.height * 0.26f), w, StrokeCap.Round)
                }
            } else {
                Canvas(Modifier.size(16.dp)) {
                    drawArc(FusionMotion.VioletSoft, angle, 270f, false,
                        style = Stroke(width = 2.2f, cap = StrokeCap.Round))
                }
            }
        }
        Spacer(Modifier.width(8.dp))
        Text(label, color = FusionMotion.DarkText, fontSize = 13.sp, lineHeight = 17.sp, maxLines = 1)
        if (seconds.isNotEmpty()) {
            Spacer(Modifier.width(8.dp))
            Text(seconds, color = FusionMotion.DarkMuted, fontSize = 12.sp)
        }
    }
}

data class ProcessStep(val label: String, val done: Boolean, val seconds: String = "")

/** 虚拟屏三态共用：运行状态纯文字（读屏主信息源，不靠颜色）。 */
private fun displayRunStateText(state: DisplayRunState): String = when (state) {
    DisplayRunState.IDLE -> "待命"
    DisplayRunState.RUNNING -> "运行中"
    DisplayRunState.PAUSED -> "已暂停"
    DisplayRunState.TAKEOVER -> "接管中，Omega 已暂停"
    DisplayRunState.SENSITIVE_PAUSED -> "敏感页面已暂停"
    DisplayRunState.DONE -> "已完成"
    DisplayRunState.FAILED -> "已失败"
}

private fun displayProgressText(display: DisplaySessionState): String =
    if (display.progressTotal > 0) "第 ${display.progressDone}/${display.progressTotal} 步"
    else "第 ${display.progressDone} 步"

/** 三态按钮行共用文字按钮：全文字标签，读屏可达。 */
@Composable
private fun DisplayActionButton(label: String, danger: Boolean = false, onClick: () -> Unit) {
    Box(
        Modifier.clip(RoundedCornerShape(50))
            .background(if (danger) FusionMotion.StopBg else Color(0xFF2A2739))
            .border(1.dp, FusionMotion.CardDarkStroke, RoundedCornerShape(50))
            .pressScale { onClick() }
            .padding(horizontal = 16.dp, vertical = 9.dp)
            .semantics { contentDescription = label }
    ) {
        Text(label, color = if (danger) FusionMotion.StopText else FusionMotion.DarkText,
            fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
    }
}

/**
 * 旧 omega 过程卡，Hermes 动效入场：
 * 当前任务 / 当前步骤 / 最近步骤带用时 / 工具胶囊 / 红色停止。
 * 数据由调用方真传，不造假。
 * display 非空时嵌虚拟屏三态的过程卡态：意图判定行、预览帧加文字三件
 * （当前 App / 当前步 / 验证结果）、展开/收缩/暂停/接管/停止按钮行。
 * 帧来源如实标 frameSourceLabel（如“主屏预览”），不冒充虚拟屏；
 * sensitive 时预览遮黑、文字不报具体页面。
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProcessCard(
    title: String,
    currentStep: String,
    steps: List<ProcessStep>,
    toolLabel: String,
    startedAt: Long,
    running: Boolean,
    onStop: () -> Unit,
    display: DisplaySessionState? = null,
    preview: Bitmap? = null,
    onExpand: () -> Unit = {},
    onShrink: () -> Unit = {},
    onPauseResume: () -> Unit = {},
    onTakeover: () -> Unit = {},
    onHandBack: () -> Unit = {},
    onConfirmSensitive: () -> Unit = {},
) {
    var expanded by remember { mutableStateOf(true) }
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(running, startedAt) {
        now = System.currentTimeMillis()
        while (running) { delay(500); now = System.currentTimeMillis() }
        now = System.currentTimeMillis()
    }
    val elapsedSec = ((now - startedAt).coerceAtLeast(0) / 1000)
    val elapsed = if (elapsedSec >= 60) "${elapsedSec / 60} 分 ${elapsedSec % 60} 秒" else "$elapsedSec 秒"
    Column(
        Modifier.fillMaxWidth().padding(horizontal = DT.PagePad, vertical = 6.dp)
            .shadow(14.dp, RoundedCornerShape(24.dp), ambientColor = FusionMotion.Violet.copy(alpha = 0.25f),
                spotColor = FusionMotion.Violet.copy(alpha = 0.25f))
            .clip(RoundedCornerShape(24.dp)).background(FusionMotion.CardDark)
            .border(1.dp, FusionMotion.CardDarkStroke, RoundedCornerShape(24.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .semantics {
                contentDescription = if (display == null) "任务过程卡：" + title + "，" + currentStep
                else if (display.sensitive)
                    "虚拟屏过程卡，敏感页面已隐藏并暂停，等你确认。按钮：展开画面、收缩到胶囊、确认继续、停止"
                else "虚拟屏过程卡，" + display.appName + "，" + displayProgressText(display) +
                    " " + display.stepText + "，上一步验证：" +
                    display.verifyText.ifBlank { "尚未验证" } + "，" +
                    displayRunStateText(display.runState) +
                    "。按钮：展开画面、收缩到胶囊、暂停或继续、接管或交还、停止"
            }
    ) {
        val failed = !running && (currentStep.contains("没跑通") || currentStep.contains("已停止") || currentStep.contains("失败"))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(9.dp).clip(CircleShape)
                .background(when { running -> FusionMotion.Violet; failed -> Color(0xFFFF3B30); else -> FusionMotion.DoneGreen }))
            Spacer(Modifier.width(9.dp))
            Text(when { running -> "Omega 正在"; currentStep.contains("没跑通") || currentStep.contains("已停止") -> "Omega 已停下"; else -> "Omega 已完成" },
                color = FusionMotion.DarkMuted, fontSize = 14.sp)
            Spacer(Modifier.width(7.dp))
            Text(currentStep, color = FusionMotion.DarkText, fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold, maxLines = 1, modifier = Modifier.weight(1f))
            Text(elapsed, color = FusionMotion.DarkMuted, fontSize = 13.sp)
            Spacer(Modifier.width(8.dp))
            Text(if (expanded) "⌃" else "⌄", color = FusionMotion.DarkMuted, fontSize = 17.sp,
                modifier = Modifier.clickable { expanded = !expanded }
                    .semantics { contentDescription = if (expanded) "收起最近步骤" else "展开最近步骤" }
                    .padding(horizontal = 4.dp))
        }
        AnimatedVisibility(expanded,
            enter = expandVertically(FusionMotion.springSpec()) + fadeIn(tween(220)),
            exit = shrinkVertically(FusionMotion.springSpec()) + fadeOut(tween(160))) {
            Column {
                if (display != null) {
                    // 意图判定行：这一步为什么做，纯文字
                    if (display.intentLabel.isNotBlank()) {
                        Spacer(Modifier.height(10.dp))
                        Text("意图判定：" + display.intentLabel, color = FusionMotion.VioletSoft,
                            fontSize = 13.sp, lineHeight = 18.sp,
                            modifier = Modifier.semantics {
                                contentDescription = "意图判定：" + display.intentLabel })
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(Modifier.fillMaxWidth()) {
                        // 预览帧 9:16，点按进展开态；敏感遮黑不露画面
                        Box(
                            Modifier.width(108.dp).aspectRatio(9f / 16f)
                                .clip(RoundedCornerShape(14.dp)).background(Color.Black)
                                .border(1.dp, FusionMotion.CardDarkStroke, RoundedCornerShape(14.dp))
                                .clickable { onExpand() }
                                .semantics {
                                    contentDescription = if (display.sensitive)
                                        "敏感页面已隐藏，点按展开画面"
                                    else (display.frameSourceLabel.ifBlank { "预览" }) + "，" +
                                        display.appName + " " + display.pageTitle + "，点按展开画面"
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            when {
                                display.sensitive -> Text("敏感页面已隐藏", color = FusionMotion.DarkText,
                                    fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 8.dp))
                                preview != null -> Image(preview.asImageBitmap(),
                                    contentDescription = null, contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize())
                                else -> Text("暂无预览帧", color = FusionMotion.DarkMuted, fontSize = 12.sp)
                            }
                            // 帧来源小字标：主屏预览就写主屏预览，不冒充虚拟屏
                            Text(display.frameSourceLabel.ifBlank { "预览" },
                                color = Color.White, fontSize = 10.sp, maxLines = 1,
                                modifier = Modifier.align(Alignment.BottomStart)
                                    .padding(6.dp).clip(RoundedCornerShape(50))
                                    .background(Color.Black.copy(alpha = 0.55f))
                                    .padding(horizontal = 7.dp, vertical = 2.dp))
                        }
                        Spacer(Modifier.width(12.dp))
                        // 文字三件：当前 App / 当前步 / 验证结果（盲人主信息源）
                        Column(Modifier.weight(1f)) {
                            if (display.sensitive) {
                                Text("敏感页面已隐藏，任务已暂停，等你确认继续。",
                                    color = FusionMotion.DarkText, fontSize = 14.sp, lineHeight = 20.sp)
                            } else {
                                Text("当前 App", color = FusionMotion.DarkMuted, fontSize = 12.sp)
                                Text(display.appName.ifBlank { "未知应用" } +
                                    if (display.pageTitle.isNotBlank()) " · " + display.pageTitle else "",
                                    color = FusionMotion.DarkText, fontSize = 15.sp, lineHeight = 20.sp,
                                    fontWeight = FontWeight.SemiBold)
                                Spacer(Modifier.height(7.dp))
                                Text("当前步", color = FusionMotion.DarkMuted, fontSize = 12.sp)
                                Text(displayProgressText(display) + " " + display.stepText,
                                    color = FusionMotion.DarkText, fontSize = 14.sp, lineHeight = 19.sp)
                                Spacer(Modifier.height(7.dp))
                                Text("验证结果 · " + display.verifyStatus.label,
                                    color = FusionMotion.DarkMuted, fontSize = 12.sp)
                                Text(display.verifyText.ifBlank { "尚未验证" },
                                    color = FusionMotion.DarkText, fontSize = 14.sp, lineHeight = 19.sp)
                                if (display.toolFailure.isNotBlank()) {
                                    Spacer(Modifier.height(7.dp))
                                    Text("工具失败", color = Color(0xFFFF9D8A), fontSize = 12.sp)
                                    Text(display.toolFailure, color = Color(0xFFFFC4B8),
                                        fontSize = 14.sp, lineHeight = 19.sp)
                                }
                            }
                            Spacer(Modifier.height(7.dp))
                            Text("状态：" + displayRunStateText(display.runState),
                                color = FusionMotion.VioletSoft, fontSize = 13.sp)
                        }
                    }
                    // 按钮行：按 runState 显示，全文字按钮
                    Spacer(Modifier.height(12.dp))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        DisplayActionButton("展开画面") { onExpand() }
                        if (display.runState != DisplayRunState.DONE &&
                            display.runState != DisplayRunState.FAILED) {
                            DisplayActionButton("收缩到胶囊") { onShrink() }
                            when (display.runState) {
                                DisplayRunState.SENSITIVE_PAUSED ->
                                    DisplayActionButton("确认继续") { onConfirmSensitive() }
                                DisplayRunState.PAUSED ->
                                    DisplayActionButton("继续") { onPauseResume() }
                                DisplayRunState.RUNNING ->
                                    DisplayActionButton("暂停") { onPauseResume() }
                                else -> {}
                            }
                            when (display.runState) {
                                DisplayRunState.TAKEOVER ->
                                    DisplayActionButton("交还给 Omega") { onHandBack() }
                                DisplayRunState.RUNNING, DisplayRunState.PAUSED ->
                                    DisplayActionButton("接管") { onTakeover() }
                                else -> {}
                            }
                            DisplayActionButton("停止", danger = true) { onStop() }
                        }
                    }
                }
                if (steps.isNotEmpty()) {
                    Spacer(Modifier.height(10.dp))
                    // 布局原则4 进度用进度条：完成步/总步，紫填充
                    val frac = steps.count { it.done }.toFloat() / steps.size
                    Box(Modifier.fillMaxWidth().height(5.dp).clip(RoundedCornerShape(50))
                        .background(Color(0xFF2A2739))
                        .semantics { contentDescription = "进度 ${steps.count { it.done }}/${steps.size}" }) {
                        Box(Modifier.fillMaxWidth(frac.coerceIn(0.04f, 1f)).height(5.dp)
                            .clip(RoundedCornerShape(50)).background(if (failed) Color(0xFFFF3B30) else FusionMotion.Violet))
                    }
                }
                Spacer(Modifier.height(10.dp))
                Text("当前任务", color = FusionMotion.DarkMuted, fontSize = 12.sp)
                Text(title, color = FusionMotion.DarkText, fontSize = 17.sp, lineHeight = 21.sp,
                    fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text("当前步骤", color = FusionMotion.DarkMuted, fontSize = 12.sp)
                Text(currentStep, color = FusionMotion.DarkText, fontSize = 15.sp, lineHeight = 20.sp)
                if (steps.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    Text("最近步骤", color = FusionMotion.DarkMuted, fontSize = 12.sp)
                    Spacer(Modifier.height(6.dp))
                    steps.takeLast(4).forEach { s ->
                        Row(Modifier.fillMaxWidth().padding(vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(8.dp).clip(CircleShape)
                                .background(when { s.done -> FusionMotion.DoneGreen; failed -> Color(0xFFFF3B30); else -> FusionMotion.Violet }))
                            Spacer(Modifier.width(11.dp))
                            Text(s.label, color = FusionMotion.DarkText, fontSize = 14.sp,
                                lineHeight = 19.sp, maxLines = 1, modifier = Modifier.weight(1f))
                            Text(if (s.done) s.seconds else if (failed) "未完成" else "进行中",
                                color = FusionMotion.DarkMuted, fontSize = 12.sp)
                        }
                    }
                }
                if (toolLabel.isNotBlank()) {
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ToolCapsule(toolLabel, done = !running && !failed, seconds = if (running) "" else elapsed)
                    }
                }
                if (running && display == null) {
                    Spacer(Modifier.height(14.dp))
                    Box(
                        Modifier.clip(RoundedCornerShape(50)).background(FusionMotion.StopBg)
                            .pressScale { onStop() }
                            .padding(horizontal = 26.dp, vertical = 10.dp)
                            .semantics { contentDescription = "停止任务" }
                    ) { Text("停止", color = FusionMotion.StopText, fontSize = 15.sp, fontWeight = FontWeight.SemiBold) }
                }
            }
        }
    }
}

/**
 * 虚拟屏展开态：近全屏深色层，大画面 9:16，文字状态条加按钮行。
 * 观看模式点画面任意处先接管（onTakeover）再映射该点 onTapNormalized(x,y)，
 * 坐标归一化 0..1；接管中点画面直接映射。敏感页遮黑且点画面不触发接管。
 * SENSITIVE_PAUSED 时“确认继续”走 onPauseResume，调用方按状态路由到确认继续事件。
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VirtualDisplayExpanded(
    display: DisplaySessionState,
    preview: Bitmap?,
    onCollapse: () -> Unit,
    onShrink: () -> Unit,
    onPauseResume: () -> Unit,
    onTakeover: () -> Unit,
    onHandBack: () -> Unit,
    onStop: () -> Unit,
    onTapNormalized: (Float, Float) -> Unit,
) {
    val takeover = display.runState == DisplayRunState.TAKEOVER
    val ended = display.runState == DisplayRunState.DONE || display.runState == DisplayRunState.FAILED
    Column(
        Modifier.fillMaxSize().background(FusionMotion.CardDark)
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .semantics {
                contentDescription = if (display.sensitive)
                    "已展开，敏感页面已隐藏并暂停，等你确认继续"
                else "已展开画面，" + display.appName + "，" + display.pageTitle + "，" +
                    displayProgressText(display) + "，" +
                    if (takeover) "接管中，你点画面就是在目标屏里点" else "观看中，Omega 正在操作"
            }
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Ω", color = FusionMotion.VioletSoft, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(9.dp))
            Text(display.taskTitle.ifBlank { display.appName.ifBlank { "虚拟屏" } },
                color = FusionMotion.DarkText, fontSize = 16.sp, fontWeight = FontWeight.SemiBold,
                maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
            Text(if (takeover) "接管中" else "观看中", color = FusionMotion.VioletSoft, fontSize = 13.sp)
        }
        Spacer(Modifier.height(12.dp))
        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            Box(
                Modifier.fillMaxHeight().aspectRatio(9f / 16f)
                    .clip(RoundedCornerShape(18.dp)).background(Color.Black)
                    .border(1.dp, FusionMotion.CardDarkStroke, RoundedCornerShape(18.dp))
                    .pointerInput(display.runState, display.sensitive) {
                        detectTapGestures { offset ->
                            if (!display.sensitive && !ended) {
                                if (!takeover) onTakeover()
                                onTapNormalized(
                                    (offset.x / size.width).coerceIn(0f, 1f),
                                    (offset.y / size.height).coerceIn(0f, 1f))
                            }
                        }
                    }
                    .semantics {
                        contentDescription = if (display.sensitive) "敏感页面已隐藏"
                        else (display.frameSourceLabel.ifBlank { "预览" }) + "大画面，" +
                            display.appName + " " + display.pageTitle + "，" +
                            if (takeover) "接管中，点画面即在目标屏点击"
                            else "观看中，点画面任意处接管并点击该处"
                    },
                contentAlignment = Alignment.Center
            ) {
                when {
                    display.sensitive -> Text("敏感页面已隐藏", color = FusionMotion.DarkText,
                        fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                    preview != null -> Image(preview.asImageBitmap(), contentDescription = null,
                        contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                    else -> Text("暂无预览帧", color = FusionMotion.DarkMuted, fontSize = 14.sp)
                }
                Text(display.frameSourceLabel.ifBlank { "预览" }, color = Color.White,
                    fontSize = 11.sp, maxLines = 1,
                    modifier = Modifier.align(Alignment.TopStart).padding(10.dp)
                        .clip(RoundedCornerShape(50)).background(Color.Black.copy(alpha = 0.55f))
                        .padding(horizontal = 8.dp, vertical = 3.dp))
            }
        }
        Spacer(Modifier.height(12.dp))
        // 文字状态条：App / 页面 / 当前步 / 验证 / 观看或接管
        if (display.sensitive) {
            Text("敏感页面已隐藏，任务已暂停，等你确认继续。",
                color = FusionMotion.DarkText, fontSize = 14.sp, lineHeight = 20.sp)
        } else {
            Text(display.appName.ifBlank { "未知应用" } +
                if (display.pageTitle.isNotBlank()) " · " + display.pageTitle else "",
                color = FusionMotion.DarkText, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Text("当前步：" + displayProgressText(display) + " " + display.stepText,
                color = FusionMotion.DarkText, fontSize = 14.sp, lineHeight = 19.sp)
            Text("验证结果：" + display.verifyText.ifBlank { "尚未验证" },
                color = FusionMotion.DarkMuted, fontSize = 13.sp, lineHeight = 18.sp)
        }
        Text("状态：" + displayRunStateText(display.runState) + "，" +
            if (takeover) "接管中" else "观看中",
            color = FusionMotion.VioletSoft, fontSize = 13.sp)
        Spacer(Modifier.height(12.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (!ended) {
                if (takeover) DisplayActionButton("交还给 Omega") { onHandBack() }
                else if (!display.sensitive) DisplayActionButton("接管虚拟屏") { onTakeover() }
                when (display.runState) {
                    DisplayRunState.SENSITIVE_PAUSED ->
                        DisplayActionButton("确认继续") { onPauseResume() }
                    DisplayRunState.PAUSED -> DisplayActionButton("继续任务") { onPauseResume() }
                    DisplayRunState.RUNNING -> DisplayActionButton("暂停任务") { onPauseResume() }
                    else -> {}
                }
                DisplayActionButton("收缩到流云体胶囊") { onShrink() }
            }
            DisplayActionButton("收起回过程卡") { onCollapse() }
            if (!ended) DisplayActionButton("停止任务", danger = true) { onStop() }
        }
    }
}

/**
 * 应用内顶部胶囊（收缩态在 Omega 内 / 无悬浮权限时的形态）：
 * 包子标记 Ω、状态文字、进度小环；点按回过程卡，长按展开暂停/停止行。
 * 敏感时只写“敏感页面已暂停”，不报具体页面。
 * SENSITIVE_PAUSED 时长按行“确认继续”走 onPauseResume，调用方按状态路由。
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DisplayCapsule(
    display: DisplaySessionState,
    onTap: () -> Unit,
    onPauseResume: () -> Unit,
    onStop: () -> Unit,
) {
    var menuOpen by remember { mutableStateOf(false) }
    val ended = display.runState == DisplayRunState.DONE || display.runState == DisplayRunState.FAILED
    val label = if (display.sensitive) "敏感页面已暂停"
        else display.appName.ifBlank { "Omega" } + " · " + displayProgressText(display) +
            if (display.stepText.isNotBlank()) " " + display.stepText else ""
    val frac = if (display.progressTotal > 0)
        (display.progressDone.toFloat() / display.progressTotal).coerceIn(0f, 1f) else 0f
    Box(Modifier.fillMaxWidth().padding(horizontal = DT.PagePad, vertical = 6.dp),
        contentAlignment = Alignment.Center) {
        Column(
            Modifier.shadow(12.dp, RoundedCornerShape(50),
                ambientColor = FusionMotion.Violet.copy(alpha = 0.3f),
                spotColor = FusionMotion.Violet.copy(alpha = 0.3f))
                .clip(RoundedCornerShape(50)).background(FusionMotion.CardDark)
                .border(1.dp, FusionMotion.CardDarkStroke, RoundedCornerShape(50))
                .combinedClickable(onClick = { onTap() }, onLongClick = { menuOpen = !menuOpen })
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .semantics {
                    contentDescription = "Omega 虚拟屏胶囊，" + label + "，" +
                        displayRunStateText(display.runState) +
                        "。点按展开过程卡，长按更多操作"
                }
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(26.dp).clip(CircleShape).background(FusionMotion.Violet),
                    contentAlignment = Alignment.Center) {
                    Text("Ω", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(9.dp))
                Text(label, color = FusionMotion.DarkText, fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold, maxLines = 1,
                    overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f, fill = false))
                Spacer(Modifier.width(9.dp))
                Canvas(Modifier.size(20.dp)
                    .semantics { contentDescription = "进度 " + displayProgressText(display) }) {
                    drawArc(FusionMotion.CardDarkStroke, -90f, 360f, false,
                        style = Stroke(width = 2.6f, cap = StrokeCap.Round))
                    if (frac > 0f) drawArc(FusionMotion.VioletSoft, -90f, 360f * frac, false,
                        style = Stroke(width = 2.6f, cap = StrokeCap.Round))
                }
            }
            AnimatedVisibility(menuOpen,
                enter = expandVertically(FusionMotion.springSpec()) + fadeIn(tween(180)),
                exit = shrinkVertically(FusionMotion.springSpec()) + fadeOut(tween(140))) {
                Row(Modifier.padding(top = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (!ended) {
                        DisplayActionButton(when (display.runState) {
                            DisplayRunState.SENSITIVE_PAUSED -> "确认继续"
                            DisplayRunState.PAUSED -> "继续"
                            else -> "暂停"
                        }) { menuOpen = false; onPauseResume() }
                        DisplayActionButton("停止", danger = true) { menuOpen = false; onStop() }
                    } else {
                        DisplayActionButton("回过程卡") { menuOpen = false; onTap() }
                    }
                }
            }
        }
    }
}

/** 顶部滑入提示（Hermes 装好提示路子）：滑入停一会滑回，真事件才报 */
@Composable
fun SlideToast(text: String, show: Boolean) {
    AnimatedVisibility(show,
        enter = slideInVertically(FusionMotion.springSpec()) { -it } + fadeIn(tween(200)),
        exit = slideOutVertically(tween(280)) { -it } + fadeOut(tween(200))) {
        Box(Modifier.fillMaxWidth().padding(horizontal = DT.PagePad, vertical = 6.dp),
            contentAlignment = Alignment.Center) {
            Row(
                Modifier.shadow(10.dp, RoundedCornerShape(50))
                    .clip(RoundedCornerShape(50)).background(Color(0xFF1E3A2A)).border(1.dp, Color(0xFF2DBA5A).copy(alpha=0.5f), RoundedCornerShape(50))
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .semantics { contentDescription = "提示：" + text },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(20.dp).clip(CircleShape).background(Color(0xFF2DBA5A)),
                    contentAlignment = Alignment.Center) {
                    Canvas(Modifier.size(12.dp)) {
                        val w = 2.4f
                        drawLine(Color.White, Offset(size.width * 0.16f, size.height * 0.55f),
                            Offset(size.width * 0.42f, size.height * 0.8f), w, StrokeCap.Round)
                        drawLine(Color.White, Offset(size.width * 0.42f, size.height * 0.8f),
                            Offset(size.width * 0.86f, size.height * 0.24f), w, StrokeCap.Round)
                    }
                }
                Spacer(Modifier.width(9.dp))
                Text(text, color = Color(0xFFB9F5CB), fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
