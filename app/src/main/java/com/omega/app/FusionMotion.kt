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
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

/**
 * 旧 omega 过程卡，Hermes 动效入场：
 * 当前任务 / 当前步骤 / 最近步骤带用时 / 工具胶囊 / 红色停止。
 * 数据由调用方真传，不造假。
 */
@Composable
fun ProcessCard(
    title: String,
    currentStep: String,
    steps: List<ProcessStep>,
    toolLabel: String,
    startedAt: Long,
    running: Boolean,
    onStop: () -> Unit,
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
            .semantics { contentDescription = "任务过程卡：" + title + "，" + currentStep }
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
                    .semantics { contentDescription = if (expanded) "收起过程卡" else "展开过程卡" }
                    .padding(horizontal = 4.dp))
        }
        AnimatedVisibility(expanded,
            enter = expandVertically(FusionMotion.springSpec()) + fadeIn(tween(220)),
            exit = shrinkVertically(FusionMotion.springSpec()) + fadeOut(tween(160))) {
            Column {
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
                Text(title, color = FusionMotion.DarkText, fontSize = 18.sp, lineHeight = 23.sp,
                    fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text("当前步骤", color = FusionMotion.DarkMuted, fontSize = 12.sp)
                Text(currentStep, color = FusionMotion.DarkText, fontSize = 16.sp, lineHeight = 22.sp)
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
                if (running) {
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
