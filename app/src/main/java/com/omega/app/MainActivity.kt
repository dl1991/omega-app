package com.omega.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.omega.app.core.OmegaCore
import com.omega.app.ui.MainViewModel
import kotlin.math.sin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 分享接收：文本/文件落数据家
        try {
            val shared = intent?.getStringExtra(android.content.Intent.EXTRA_TEXT)
            if (!shared.isNullOrBlank()) {
                val dir = java.io.File(filesDir, "omega-home/sandbox").apply { mkdirs() }
                java.io.File(dir, "shared-${System.currentTimeMillis()}.txt").writeText(shared)
            }
            val uri = intent?.getParcelableExtra<android.net.Uri>(android.content.Intent.EXTRA_STREAM)
            if (uri != null) {
                val dir = java.io.File(filesDir, "omega-home/sandbox").apply { mkdirs() }
                contentResolver.openInputStream(uri)?.use { input ->
                    java.io.File(dir, "shared-${System.currentTimeMillis()}.bin").outputStream().use { input.copyTo(it) }
                }
            }
        } catch (e: Exception) {}
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = OmegaTokens.Accent,
                    secondary = OmegaTokens.Pink,
                    background = OmegaTokens.Bg,
                    surface = Color.White,
                    onBackground = OmegaTokens.Ink,
                    onSurface = OmegaTokens.Ink,
                )
            ) { OmegaApp() }
        }
    }
}

// Omega 设计令牌：简洁深色、极光毛玻璃、细线图标、白色团子单色
object OmegaTokens {
    val Bg = Color(0xFFF5F7FB)
    val Ink = Color(0xFF17202A)
    val Muted = Color(0xFF7A8699)
    val Accent = Color(0xFF2E7CF6)
    val Pink = Color(0xFFE85D8A)
    val Mint = Color(0xFF0E9F7A)
    val Glass = Color.White
    val GlassStrong = Color(0xFFEEF4FF)
    val Stroke = Color(0xFFE3E9F2)
    val Radius = 16.dp
}

@Composable
fun AuroraBackground(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize().background(OmegaTokens.Bg))
}

@Composable
fun GlassCard(modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, content: @Composable () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.99f else 1f, spring(dampingRatio = 0.6f, stiffness = 420f), label = "press")
    var m = modifier.fillMaxWidth().scale(scale)
        .clip(RoundedCornerShape(OmegaTokens.Radius))
        .background(Color.White)
        .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(OmegaTokens.Radius))
    if (onClick != null) m = m.clickable(interactionSource = interaction, indication = null) { onClick() }
    Box(m) { Column(Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) { content() } }
}

@Composable
fun PageTitle(title: String, sub: String = "") {
    Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 4.dp)) {
        Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = OmegaTokens.Ink)
        if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted, fontSize = 13.sp)
    }
}

@Composable
fun Chip(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.clip(RoundedCornerShape(50))
            .background(if (selected) OmegaTokens.Accent else Color.White)
            .border(1.dp, if (selected) OmegaTokens.Accent else OmegaTokens.Stroke, RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 5.dp)
            .semantics { contentDescription = label }
    ) { Text(label, color = if (selected) Color.White else OmegaTokens.Muted, fontSize = 12.sp) }
}

/** 白色团子头像：单色、闭眼微笑，不要五颜六色，不要机器人脑袋 */
@Composable
fun BlobAvatar(sizeDp: Int = 40) {
    Canvas(Modifier.size(sizeDp.dp).semantics { contentDescription = "Omega 白色团子头像" }) {
        val w = size.width; val h = size.height
        drawRoundRect(Color(0xFF17202A), cornerRadius = CornerRadius(w * 0.30f, w * 0.30f))
        drawRoundRect(OmegaTokens.Stroke, cornerRadius = CornerRadius(w * 0.30f, w * 0.30f), style = Stroke(1.5f))
        val blob = Path().apply {
            moveTo(w * 0.24f, h * 0.86f)
            cubicTo(w * 0.20f, h * 0.52f, w * 0.34f, h * 0.30f, w * 0.56f, h * 0.30f)
            cubicTo(w * 0.78f, h * 0.30f, w * 0.86f, h * 0.52f, w * 0.84f, h * 0.86f)
            close()
        }
        drawPath(blob, Color.White)
        val sw = w * 0.045f
        drawArc(Color(0xFF17202A), 15f, 140f, false, Offset(w * 0.38f, h * 0.50f), Size(w * 0.14f, h * 0.10f), style = Stroke(sw, cap = StrokeCap.Round))
        drawArc(Color(0xFF17202A), 15f, 140f, false, Offset(w * 0.60f, h * 0.50f), Size(w * 0.14f, h * 0.10f), style = Stroke(sw, cap = StrokeCap.Round))
        drawArc(Color(0xFF17202A), 20f, 130f, false, Offset(w * 0.47f, h * 0.60f), Size(w * 0.18f, h * 0.13f), style = Stroke(sw, cap = StrokeCap.Round))
    }
}

// ---------- 自绘细线图标：统一线宽圆角，覆盖全部现有功能 ----------
enum class OmegaIconKind {
    Chat, Tasks, Files, Cocoon, Mine, Agent, SubAgent, Memory, FindMemory, Skill, SaveSkill,
    Lesson, Evolution, Rollback, Model, Provider, Group, TestConn, Sandbox, Terminal, Calc,
    Plugin, ConnectApp, Connector, Briefing, Reminder, Voice, Approval, Ledger, Settings,
    Clock, Device, ReadScreen, Click, Input, Back, Home, OpenApp, Web, Check, Send
}

private fun DrawScope.ln(x1: Float, y1: Float, x2: Float, y2: Float, c: Color, w: Float) =
    drawLine(c, Offset(size.width * x1, size.height * y1), Offset(size.width * x2, size.height * y2), w, StrokeCap.Round)

private fun DrawScope.circ(cx: Float, cy: Float, r: Float, c: Color, w: Float) =
    drawCircle(c, size.width * r, Offset(size.width * cx, size.height * cy), style = Stroke(w, cap = StrokeCap.Round))

private fun DrawScope.dot(cx: Float, cy: Float, r: Float, c: Color) =
    drawCircle(c, size.width * r, Offset(size.width * cx, size.height * cy))

private fun DrawScope.rrect(x: Float, y: Float, ww: Float, hh: Float, c: Color, w: Float) =
    drawRoundRect(c, Offset(size.width * x, size.height * y), Size(size.width * ww, size.height * hh),
        CornerRadius(size.width * 0.10f, size.width * 0.10f), style = Stroke(w, join = StrokeJoin.Round))

private fun DrawScope.arc(x: Float, y: Float, ww: Float, hh: Float, start: Float, sweep: Float, c: Color, w: Float) =
    drawArc(c, start, sweep, false, Offset(size.width * x, size.height * y), Size(size.width * ww, size.height * hh),
        style = Stroke(w, cap = StrokeCap.Round))

@Composable
fun OmegaIcon(kind: OmegaIconKind, color: Color = OmegaTokens.Ink, sizeDp: Int = 24) {
    Canvas(Modifier.size(sizeDp.dp)) {
        val w = size.width * 0.075f
        val c = color
        when (kind) {
            OmegaIconKind.Chat -> { rrect(0.14f, 0.18f, 0.72f, 0.52f, c, w); ln(0.30f, 0.70f, 0.28f, 0.86f, c, w); ln(0.28f, 0.86f, 0.48f, 0.70f, c, w); dot(0.35f, 0.44f, 0.045f, c); dot(0.50f, 0.44f, 0.045f, c); dot(0.65f, 0.44f, 0.045f, c) }
            OmegaIconKind.Tasks -> { rrect(0.20f, 0.14f, 0.60f, 0.72f, c, w); ln(0.32f, 0.38f, 0.42f, 0.48f, c, w); ln(0.42f, 0.48f, 0.58f, 0.28f, c, w); ln(0.32f, 0.66f, 0.68f, 0.66f, c, w) }
            OmegaIconKind.Files -> { ln(0.28f, 0.14f, 0.58f, 0.14f, c, w); ln(0.58f, 0.14f, 0.74f, 0.30f, c, w); ln(0.74f, 0.30f, 0.74f, 0.86f, c, w); ln(0.74f, 0.86f, 0.28f, 0.86f, c, w); ln(0.28f, 0.86f, 0.28f, 0.14f, c, w); ln(0.40f, 0.52f, 0.62f, 0.52f, c, w); ln(0.40f, 0.66f, 0.62f, 0.66f, c, w) }
            OmegaIconKind.Cocoon -> { circ(0.50f, 0.50f, 0.34f, c, w); arc(0.28f, 0.28f, 0.44f, 0.44f, -60f, 200f, c, w); dot(0.50f, 0.50f, 0.05f, c) }
            OmegaIconKind.Mine -> { circ(0.50f, 0.36f, 0.17f, c, w); arc(0.22f, 0.55f, 0.56f, 0.48f, 200f, 140f, c, w) }
            OmegaIconKind.Agent -> { arc(0.24f, 0.26f, 0.52f, 0.52f, 180f, 180f, c, w); ln(0.24f, 0.52f, 0.24f, 0.78f, c, w); ln(0.76f, 0.52f, 0.76f, 0.78f, c, w); ln(0.24f, 0.78f, 0.76f, 0.78f, c, w); arc(0.36f, 0.52f, 0.12f, 0.09f, 15f, 140f, c, w); arc(0.54f, 0.52f, 0.12f, 0.09f, 15f, 140f, c, w) }
            OmegaIconKind.SubAgent -> { circ(0.36f, 0.42f, 0.18f, c, w); circ(0.64f, 0.42f, 0.18f, c, w); arc(0.18f, 0.58f, 0.36f, 0.30f, 200f, 140f, c, w); arc(0.46f, 0.58f, 0.36f, 0.30f, 200f, 140f, c, w) }
            OmegaIconKind.Memory -> { rrect(0.22f, 0.16f, 0.56f, 0.68f, c, w); ln(0.38f, 0.16f, 0.38f, 0.84f, c, w); ln(0.50f, 0.36f, 0.66f, 0.36f, c, w); ln(0.50f, 0.52f, 0.66f, 0.52f, c, w) }
            OmegaIconKind.FindMemory -> { circ(0.44f, 0.44f, 0.26f, c, w); ln(0.64f, 0.64f, 0.84f, 0.84f, c, w); ln(0.36f, 0.44f, 0.52f, 0.44f, c, w) }
            OmegaIconKind.Skill -> { ln(0.50f, 0.14f, 0.60f, 0.40f, c, w); ln(0.60f, 0.40f, 0.86f, 0.42f, c, w); ln(0.86f, 0.42f, 0.64f, 0.58f, c, w); ln(0.64f, 0.58f, 0.72f, 0.84f, c, w); ln(0.72f, 0.84f, 0.50f, 0.68f, c, w); ln(0.50f, 0.68f, 0.28f, 0.84f, c, w); ln(0.28f, 0.84f, 0.36f, 0.58f, c, w); ln(0.36f, 0.58f, 0.14f, 0.42f, c, w); ln(0.14f, 0.42f, 0.40f, 0.40f, c, w); ln(0.40f, 0.40f, 0.50f, 0.14f, c, w) }
            OmegaIconKind.SaveSkill -> { rrect(0.20f, 0.18f, 0.60f, 0.64f, c, w); ln(0.50f, 0.34f, 0.50f, 0.62f, c, w); ln(0.36f, 0.48f, 0.64f, 0.48f, c, w) }
            OmegaIconKind.Lesson -> { rrect(0.24f, 0.14f, 0.52f, 0.72f, c, w); ln(0.38f, 0.34f, 0.62f, 0.34f, c, w); ln(0.38f, 0.50f, 0.62f, 0.50f, c, w); ln(0.38f, 0.66f, 0.52f, 0.66f, c, w) }
            OmegaIconKind.Evolution -> { arc(0.20f, 0.20f, 0.60f, 0.60f, -40f, 260f, c, w); ln(0.80f, 0.30f, 0.68f, 0.42f, c, w); ln(0.80f, 0.30f, 0.64f, 0.28f, c, w); dot(0.50f, 0.50f, 0.05f, c) }
            OmegaIconKind.Rollback -> { arc(0.22f, 0.24f, 0.56f, 0.56f, 120f, 250f, c, w); ln(0.24f, 0.24f, 0.24f, 0.44f, c, w); ln(0.24f, 0.24f, 0.44f, 0.24f, c, w) }
            OmegaIconKind.Model -> { circ(0.50f, 0.50f, 0.16f, c, w); circ(0.50f, 0.18f, 0.07f, c, w); circ(0.82f, 0.50f, 0.07f, c, w); circ(0.50f, 0.82f, 0.07f, c, w); circ(0.18f, 0.50f, 0.07f, c, w); ln(0.50f, 0.25f, 0.50f, 0.34f, c, w); ln(0.66f, 0.50f, 0.75f, 0.50f, c, w) }
            OmegaIconKind.Provider -> { rrect(0.16f, 0.24f, 0.68f, 0.24f, c, w); rrect(0.16f, 0.56f, 0.68f, 0.24f, c, w); dot(0.28f, 0.36f, 0.04f, c); dot(0.28f, 0.68f, 0.04f, c) }
            OmegaIconKind.Group -> { rrect(0.14f, 0.14f, 0.32f, 0.32f, c, w); rrect(0.54f, 0.14f, 0.32f, 0.32f, c, w); rrect(0.14f, 0.54f, 0.32f, 0.32f, c, w); rrect(0.54f, 0.54f, 0.32f, 0.32f, c, w) }
            OmegaIconKind.TestConn -> { ln(0.30f, 0.70f, 0.50f, 0.50f, c, w); arc(0.30f, 0.30f, 0.40f, 0.40f, -120f, 120f, c, w); arc(0.20f, 0.20f, 0.60f, 0.60f, -120f, 120f, c, w); dot(0.30f, 0.70f, 0.05f, c) }
            OmegaIconKind.Sandbox -> { ln(0.50f, 0.14f, 0.84f, 0.32f, c, w); ln(0.84f, 0.32f, 0.84f, 0.68f, c, w); ln(0.84f, 0.68f, 0.50f, 0.86f, c, w); ln(0.50f, 0.86f, 0.16f, 0.68f, c, w); ln(0.16f, 0.68f, 0.16f, 0.32f, c, w); ln(0.16f, 0.32f, 0.50f, 0.14f, c, w); ln(0.16f, 0.32f, 0.50f, 0.50f, c, w); ln(0.84f, 0.32f, 0.50f, 0.50f, c, w); ln(0.50f, 0.50f, 0.50f, 0.86f, c, w) }
            OmegaIconKind.Terminal -> { rrect(0.12f, 0.18f, 0.76f, 0.64f, c, w); ln(0.26f, 0.38f, 0.40f, 0.50f, c, w); ln(0.40f, 0.50f, 0.26f, 0.62f, c, w); ln(0.50f, 0.64f, 0.70f, 0.64f, c, w) }
            OmegaIconKind.Calc -> { rrect(0.24f, 0.14f, 0.52f, 0.72f, c, w); ln(0.36f, 0.32f, 0.64f, 0.32f, c, w); dot(0.38f, 0.52f, 0.04f, c); dot(0.50f, 0.52f, 0.04f, c); dot(0.62f, 0.52f, 0.04f, c); dot(0.38f, 0.68f, 0.04f, c); dot(0.50f, 0.68f, 0.04f, c); dot(0.62f, 0.68f, 0.04f, c) }
            OmegaIconKind.Plugin -> { ln(0.38f, 0.14f, 0.38f, 0.34f, c, w); ln(0.62f, 0.14f, 0.62f, 0.34f, c, w); arc(0.24f, 0.30f, 0.52f, 0.44f, 0f, 180f, c, w); ln(0.50f, 0.52f, 0.50f, 0.86f, c, w) }
            OmegaIconKind.ConnectApp -> { rrect(0.14f, 0.14f, 0.30f, 0.30f, c, w); rrect(0.56f, 0.56f, 0.30f, 0.30f, c, w); ln(0.44f, 0.29f, 0.71f, 0.56f, c, w) }
            OmegaIconKind.Connector -> { ln(0.36f, 0.64f, 0.64f, 0.36f, c, w); arc(0.14f, 0.44f, 0.42f, 0.42f, 90f, 180f, c, w); arc(0.44f, 0.14f, 0.42f, 0.42f, -90f, 180f, c, w) }
            OmegaIconKind.Briefing -> { circ(0.50f, 0.44f, 0.20f, c, w); ln(0.50f, 0.12f, 0.50f, 0.18f, c, w); ln(0.20f, 0.44f, 0.26f, 0.44f, c, w); ln(0.74f, 0.44f, 0.80f, 0.44f, c, w); ln(0.18f, 0.80f, 0.82f, 0.80f, c, w) }
            OmegaIconKind.Reminder -> { arc(0.28f, 0.22f, 0.44f, 0.50f, 180f, 180f, c, w); ln(0.28f, 0.47f, 0.24f, 0.72f, c, w); ln(0.72f, 0.47f, 0.76f, 0.72f, c, w); ln(0.24f, 0.72f, 0.76f, 0.72f, c, w); dot(0.50f, 0.84f, 0.05f, c) }
            OmegaIconKind.Voice -> { ln(0.20f, 0.42f, 0.34f, 0.42f, c, w); ln(0.34f, 0.42f, 0.54f, 0.26f, c, w); ln(0.54f, 0.26f, 0.54f, 0.74f, c, w); ln(0.54f, 0.74f, 0.34f, 0.58f, c, w); ln(0.34f, 0.58f, 0.20f, 0.58f, c, w); arc(0.58f, 0.34f, 0.28f, 0.32f, -70f, 140f, c, w) }
            OmegaIconKind.Approval -> { ln(0.50f, 0.12f, 0.80f, 0.24f, c, w); ln(0.80f, 0.24f, 0.80f, 0.52f, c, w); arc(0.20f, 0.28f, 0.60f, 0.60f, 0f, 180f, c, w); ln(0.20f, 0.52f, 0.20f, 0.24f, c, w); ln(0.20f, 0.24f, 0.50f, 0.12f, c, w); ln(0.38f, 0.50f, 0.47f, 0.60f, c, w); ln(0.47f, 0.60f, 0.64f, 0.38f, c, w) }
            OmegaIconKind.Ledger -> { rrect(0.20f, 0.16f, 0.60f, 0.68f, c, w); circ(0.50f, 0.42f, 0.13f, c, w); arc(0.32f, 0.58f, 0.36f, 0.28f, 200f, 140f, c, w) }
            OmegaIconKind.Settings -> { circ(0.50f, 0.50f, 0.16f, c, w); for (a in 0..7) { val r = a * Math.PI / 4; ln(0.50f + 0.26f * kotlin.math.cos(r).toFloat(), 0.50f + 0.26f * kotlin.math.sin(r).toFloat(), 0.50f + 0.36f * kotlin.math.cos(r).toFloat(), 0.50f + 0.36f * kotlin.math.sin(r).toFloat(), c, w) } }
            OmegaIconKind.Clock -> { circ(0.50f, 0.50f, 0.36f, c, w); ln(0.50f, 0.50f, 0.50f, 0.30f, c, w); ln(0.50f, 0.50f, 0.64f, 0.58f, c, w) }
            OmegaIconKind.Device -> { rrect(0.30f, 0.12f, 0.40f, 0.76f, c, w); ln(0.44f, 0.78f, 0.56f, 0.78f, c, w) }
            OmegaIconKind.ReadScreen -> { rrect(0.24f, 0.12f, 0.52f, 0.76f, c, w); circ(0.50f, 0.46f, 0.13f, c, w); dot(0.50f, 0.46f, 0.04f, c); ln(0.38f, 0.72f, 0.62f, 0.72f, c, w) }
            OmegaIconKind.Click -> { circ(0.50f, 0.50f, 0.30f, c, w); dot(0.50f, 0.50f, 0.06f, c); ln(0.50f, 0.08f, 0.50f, 0.20f, c, w); ln(0.50f, 0.80f, 0.50f, 0.92f, c, w); ln(0.08f, 0.50f, 0.20f, 0.50f, c, w); ln(0.80f, 0.50f, 0.92f, 0.50f, c, w) }
            OmegaIconKind.Input -> { rrect(0.12f, 0.28f, 0.76f, 0.44f, c, w); ln(0.26f, 0.44f, 0.34f, 0.44f, c, w); ln(0.44f, 0.44f, 0.52f, 0.44f, c, w); ln(0.62f, 0.44f, 0.70f, 0.44f, c, w); ln(0.34f, 0.60f, 0.66f, 0.60f, c, w) }
            OmegaIconKind.Back -> { ln(0.72f, 0.50f, 0.28f, 0.50f, c, w); ln(0.44f, 0.32f, 0.26f, 0.50f, c, w); ln(0.26f, 0.50f, 0.44f, 0.68f, c, w) }
            OmegaIconKind.Home -> { ln(0.16f, 0.48f, 0.50f, 0.18f, c, w); ln(0.50f, 0.18f, 0.84f, 0.48f, c, w); ln(0.26f, 0.42f, 0.26f, 0.84f, c, w); ln(0.74f, 0.42f, 0.74f, 0.84f, c, w); ln(0.26f, 0.84f, 0.74f, 0.84f, c, w) }
            OmegaIconKind.OpenApp -> { rrect(0.18f, 0.18f, 0.64f, 0.64f, c, w); ln(0.50f, 0.64f, 0.50f, 0.36f, c, w); ln(0.38f, 0.48f, 0.50f, 0.36f, c, w); ln(0.50f, 0.36f, 0.62f, 0.48f, c, w) }
            OmegaIconKind.Web -> { circ(0.50f, 0.50f, 0.36f, c, w); ln(0.14f, 0.50f, 0.86f, 0.50f, c, w); arc(0.34f, 0.14f, 0.32f, 0.72f, 90f, 180f, c, w); arc(0.34f, 0.14f, 0.32f, 0.72f, -90f, 180f, c, w) }
            OmegaIconKind.Check -> { ln(0.24f, 0.52f, 0.42f, 0.70f, c, w); ln(0.42f, 0.70f, 0.78f, 0.30f, c, w) }
            OmegaIconKind.Send -> { ln(0.16f, 0.50f, 0.84f, 0.18f, c, w); ln(0.84f, 0.18f, 0.56f, 0.84f, c, w); ln(0.56f, 0.84f, 0.44f, 0.56f, c, w); ln(0.44f, 0.56f, 0.16f, 0.50f, c, w); ln(0.44f, 0.56f, 0.84f, 0.18f, c, w) }
        }
    }
}

@Composable
fun ThinkingText() {
    val transition = rememberInfiniteTransition(label = "thinking")
    val alpha by transition.animateFloat(0.35f, 1f, infiniteRepeatable(tween(700), RepeatMode.Reverse), label = "alpha")
    val phase by transition.animateFloat(0f, 3.99f, infiniteRepeatable(tween(1400), RepeatMode.Restart), label = "dots")
    val lift = sin(phase * 1.57f) * 2f
    Text(
        "思考中" + ".".repeat(phase.toInt() + 1),
        Modifier.padding(start = 14.dp, top = (8 + lift).dp, bottom = 8.dp),
        color = OmegaTokens.Pink.copy(alpha = alpha),
        fontSize = 16.sp, fontWeight = FontWeight.Medium
    )
}

@Composable
fun OmegaTextField(value: String, onChange: (String) -> Unit, label: String, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = value, onValueChange = onChange, label = { Text(label) },
        modifier = modifier.fillMaxWidth().padding(vertical = 6.dp),
        shape = RoundedCornerShape(18.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = OmegaTokens.Ink, unfocusedTextColor = OmegaTokens.Ink,
            focusedBorderColor = OmegaTokens.Accent, unfocusedBorderColor = OmegaTokens.Stroke,
            focusedLabelColor = OmegaTokens.Accent, unfocusedLabelColor = OmegaTokens.Muted,
            cursorColor = OmegaTokens.Accent
        )
    )
}

@Composable
fun OmegaButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick, modifier = modifier.padding(vertical = 4.dp),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(containerColor = OmegaTokens.Accent.copy(alpha = 0.85f), contentColor = Color.White)
    ) { Text(text) }
}

@Composable
fun EntryRow(kind: OmegaIconKind, label: String, sub: String = "", onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 3.dp)
            .clip(RoundedCornerShape(12.dp)).background(Color.White)
            .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(12.dp))
            .clickable { onClick() }.padding(horizontal = 12.dp, vertical = 9.dp)
            .semantics { contentDescription = label },
        verticalAlignment = Alignment.CenterVertically
    ) {
        OmegaIcon(kind, OmegaTokens.Accent, 22)
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(label, color = OmegaTokens.Ink, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            if (sub.isNotEmpty()) Text(sub, color = OmegaTokens.Muted, fontSize = 11.sp)
        }
        Text("›", color = OmegaTokens.Muted, fontSize = 18.sp)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OmegaApp(vm: MainViewModel = viewModel()) {
    var tab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        Triple("对话", OmegaIconKind.Chat, 0),
        Triple("事项", OmegaIconKind.Tasks, 1),
        Triple("文件", OmegaIconKind.Files, 2),
        Triple("信息茧房", OmegaIconKind.Cocoon, 3),
        Triple("我的", OmegaIconKind.Mine, 4),
    )
    Box(Modifier.fillMaxSize().background(OmegaTokens.Bg)) {
        AuroraBackground()
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                Row(
                    Modifier.fillMaxWidth().statusBarsPadding().padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BlobAvatar(32)
                    Spacer(Modifier.width(10.dp))
                    Text("Omega", color = OmegaTokens.Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Row(
                        Modifier.clip(RoundedCornerShape(50)).background(Color(0xFFEEF2F8))
                            .padding(3.dp)
                    ) {
                        listOf("智能体" to 0, "信息茧房" to 3).forEach { (label, target) ->
                            val on = (target == 0 && tab != 3) || (target == 3 && tab == 3)
                            Box(
                                Modifier.clip(RoundedCornerShape(50))
                                    .background(if (on) OmegaTokens.Accent else Color.Transparent)
                                    .clickable { tab = target }
                                    .padding(horizontal = 12.dp, vertical = 5.dp)
                                    .semantics { contentDescription = label }
                            ) { Text(label, color = if (on) Color.White else OmegaTokens.Muted, fontSize = 13.sp) }
                        }
                    }
                }
            },
            bottomBar = {
                Row(
                    Modifier.fillMaxWidth().navigationBarsPadding().background(Color.White).border(1.dp, OmegaTokens.Stroke).padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    tabs.forEach { (label, kind, idx) ->
                        val on = tab == idx
                        val scale by animateFloatAsState(if (on) 1.06f else 1f, spring(dampingRatio = 0.5f, stiffness = 380f), label = "tab")
                        Column(
                            Modifier.weight(1f).scale(scale)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.Transparent)
                                .clickable { tab = idx }
                                .padding(vertical = 4.dp)
                                .semantics { contentDescription = label + "页" },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            OmegaIcon(kind, if (on) OmegaTokens.Accent else OmegaTokens.Muted, 22)
                            Text(label, color = if (on) OmegaTokens.Accent else OmegaTokens.Muted, fontSize = 10.sp)
                        }
                    }
                }
            }
        ) { padding ->
            Column(Modifier.padding(padding).fillMaxSize()) {
                when (tab) {
                    0 -> ChatScreen(vm)
                    1 -> TasksScreen(vm)
                    2 -> FilesScreen(vm)
                    3 -> CocoonScreen(vm)
                    else -> MineScreen(vm) { tab = 0 }
                }
            }
        }
    }
    val pending by vm.pendingApproval.collectAsState()
    if (pending != null) {
        AlertDialog(
            onDismissRequest = { vm.approve(false) },
            title = { Text("需要你批准") },
            text = { Text("高风险任务：$pending") },
            confirmButton = { TextButton(onClick = { vm.approve(true) }) { Text("批准执行") } },
            dismissButton = { TextButton(onClick = { vm.approve(false) }) { Text("拒绝") } }
        )
    }
}

@Composable
fun ChatScreen(vm: MainViewModel) {
    val messages by vm.messages.collectAsState()
    val busy by vm.busy.collectAsState()
    val terminal by vm.terminal.collectAsState()
    var input by remember { mutableStateOf("") }
    var showSessions by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }
    var renameId by remember { mutableStateOf<String?>(null) }
    var renameText by remember { mutableStateOf("") }
    val sessions by vm.sessions.collectAsState()
    val currentId by vm.currentId.collectAsState()
    val listState = rememberLazyListState()
    val voiceLauncher = androidx.activity.compose.rememberLauncherForActivityResult(androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult()) { r ->
        val txt = r.data?.getStringArrayListExtra(android.speech.RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
        if (!txt.isNullOrBlank()) { input = txt; vm.send(txt); input = "" }
    }
    LaunchedEffect(messages.size, busy) {
        val n = messages.size + if (busy) 1 else 0
        if (n > 0) listState.animateScrollToItem(n - 1)
    }
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            Chip("会话 ${sessions.size}", false) { showSessions = true }
            Spacer(Modifier.width(8.dp))
            Text(vm.currentTitle, color = OmegaTokens.Ink, fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.weight(1f))
            Chip("新建", false) { vm.newSession() }
        }
        if (showSessions) {
            AlertDialog(onDismissRequest = { showSessions = false },
                title = { Text("会话") },
                text = {
                    Column {
                        OmegaTextField(query, { query = it }, "搜索会话")
                        val shown = if (query.isBlank()) sessions else vm.searchSessions(query)
                        LazyColumn(Modifier.heightIn(max = 360.dp)) {
                            items(shown) { sess ->
                                Row(Modifier.fillMaxWidth().clickable { vm.switchSession(sess.id); showSessions = false }
                                    .padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text((if (sess.id == currentId) "● " else "") + sess.title,
                                            color = if (sess.id == currentId) OmegaTokens.Accent else OmegaTokens.Ink,
                                            fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                        Text("${sess.messages.size} 条消息", color = OmegaTokens.Muted, fontSize = 12.sp)
                                    }
                                    TextButton(onClick = { renameId = sess.id; renameText = sess.title }) { Text("改名") }
                                    TextButton(onClick = { vm.deleteSession(sess.id) }) { Text("删除") }
                                }
                            }
                        }
                        if (renameId != null) {
                            OmegaTextField(renameText, { renameText = it }, "新名字")
                            OmegaButton("保存名字") { vm.renameSession(renameId!!, renameText); renameId = null }
                        }
                    }
                },
                confirmButton = { TextButton(onClick = { vm.newSession(); showSessions = false }) { Text("新建会话") } },
                dismissButton = { TextButton(onClick = { showSessions = false }) { Text("关闭") } })
        }
        Row(Modifier.padding(horizontal = 16.dp, vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            OmegaIcon(OmegaIconKind.Terminal, OmegaTokens.Mint, 18)
            Text(terminal.lineSequence().firstOrNull()?.take(28) ?: "终端就绪", color = OmegaTokens.Muted, fontFamily = FontFamily.Monospace, fontSize = 11.sp, modifier = Modifier.weight(1f))
            Chip("ls", false) { vm.runSandbox("ls -la") }
            Chip("简报", false) { vm.send("简报") }
            Chip("读屏", false) { vm.send("读屏") }
            Chip("报时", false) { vm.send("几点") }
        }
        LazyColumn(state = listState, modifier = Modifier.weight(1f)) {
            items(messages) { m ->
                val mine = m.who == "主人"
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start,
                    verticalAlignment = Alignment.Top
                ) {
                    if (!mine) { BlobAvatar(32); Spacer(Modifier.width(8.dp)) }
                    Box(
                        Modifier.fillMaxWidth(0.82f).clip(RoundedCornerShape(22.dp))
                            .background(if (mine) Color(0xFFDCEBFF) else Color.White)
                            .border(1.dp, if (mine) OmegaTokens.Accent.copy(alpha = 0.5f) else OmegaTokens.Stroke, RoundedCornerShape(22.dp))
                            .padding(14.dp)
                    ) {
                        val mono = m.text.contains("退出码") || m.text.contains("\n$")
                        Text(
                            m.text, color = OmegaTokens.Ink, fontSize = 15.sp,
                            fontFamily = if (mono) FontFamily.Monospace else FontFamily.Default
                        )
                    }
                }
            }
            if (busy) item { ThinkingText() }
        }
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = input, onValueChange = { input = it },
                placeholder = { Text("发消息或按住说话…", color = OmegaTokens.Muted) },
                modifier = Modifier.weight(1f).semantics { contentDescription = "输入框" },
                shape = RoundedCornerShape(50),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = OmegaTokens.Ink, unfocusedTextColor = OmegaTokens.Ink,
                    focusedBorderColor = OmegaTokens.Accent, unfocusedBorderColor = OmegaTokens.Stroke,
                    cursorColor = OmegaTokens.Accent,
                    focusedContainerColor = Color.White, unfocusedContainerColor = Color.White
                )
            )
            Spacer(Modifier.width(8.dp))
            Box(
                Modifier.size(44.dp).clip(CircleShape).background(Color.White)
                    .border(1.dp, OmegaTokens.Stroke, CircleShape)
                    .clickable { try { voiceLauncher.launch(voiceIntent()) } catch (e: Exception) {} }
                    .semantics { contentDescription = "语音输入" },
                contentAlignment = Alignment.Center
            ) { OmegaIcon(OmegaIconKind.Voice, OmegaTokens.Accent, 22) }
            Spacer(Modifier.width(8.dp))
            Box(
                Modifier.size(44.dp).clip(CircleShape)
                    .background(if (busy) OmegaTokens.Muted else OmegaTokens.Accent)
                    .clickable(enabled = !busy) { vm.send(input); input = "" }
                    .semantics { contentDescription = "发送按钮" },
                contentAlignment = Alignment.Center
            ) { OmegaIcon(OmegaIconKind.Send, Color.White, 24) }
        }
    }
}

@Composable
fun TasksScreen(vm: MainViewModel) {
    var filter by remember { mutableIntStateOf(0) }
    val filters = listOf("全部", "进行中", "已完成", "待回复")
    val events = vm.events()
    val lines = when (filter) {
        1 -> events.filter { it.contains("收到任务") || it.contains("等待批准") }
        2 -> events.filter { it.contains("完成") || it.contains("已批准") }
        3 -> events.filter { it.contains("等待批准") }
        else -> events
    }
    Column(Modifier.fillMaxSize()) {
        PageTitle("事项", "任务进度、审批和提醒都在这里")
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            filters.forEachIndexed { i, f -> Chip(f, filter == i) { filter = i } }
        }
        Spacer(Modifier.height(8.dp))
        if (lines.isEmpty()) {
            GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
                Text("暂无事项", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold)
                Text("在对话里交代一件事，这里就会出现进度。", color = OmegaTokens.Muted, fontSize = 13.sp)
            }
        }
        LazyColumn {
            items(lines.reversed()) { line ->
                GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 3.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OmegaIcon(
                            if (line.contains("完成")) OmegaIconKind.Check else OmegaIconKind.Clock,
                            if (line.contains("完成")) OmegaTokens.Mint else OmegaTokens.Pink, 22
                        )
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            val ev = com.omega.app.features.EventFlow.parse(line)
                            Text((ev?.label ?: "") + " · " + (ev?.title ?: line), color = OmegaTokens.Ink, fontSize = 14.sp)
                            Text(ev?.time ?: "", color = OmegaTokens.Muted, fontSize = 11.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FilesScreen(vm: MainViewModel) {
    var filter by remember { mutableIntStateOf(0) }
    val filters = listOf("全部", "文档", "PDF", "图片", "其他")
    var cmd by remember { mutableStateOf("ls -la") }
    val terminal by vm.terminal.collectAsState()
    val all = vm.sandboxFiles()
    val files = all.filter { f ->
        val e = f.substringAfterLast('.', "").lowercase()
        when (filter) {
            1 -> e in listOf("txt", "md", "doc", "docx", "kt", "py", "js", "json")
            2 -> e == "pdf"
            3 -> e in listOf("png", "jpg", "jpeg", "webp", "gif")
            4 -> e !in listOf("txt", "md", "doc", "docx", "kt", "py", "js", "json", "pdf", "png", "jpg", "jpeg", "webp", "gif")
            else -> true
        }
    }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("文件", "数据家和沙箱的代码文件")
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            filters.forEachIndexed { i, f -> Chip(f, filter == i) { filter = i } }
        }
        Spacer(Modifier.height(8.dp))
        if (files.isEmpty()) {
            GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
                Text("还没有文件", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold)
                Text("让智能体写文件，或在下面终端运行命令生成。", color = OmegaTokens.Muted, fontSize = 13.sp)
            }
        }
        var newName by remember { mutableStateOf("note.txt") }
        var newText by remember { mutableStateOf("") }
        var frefresh by remember { mutableIntStateOf(0) }
        key(frefresh) {
        files.forEach { f ->
            EntryRow(OmegaIconKind.Files, f, "点预览，长按删除走下面") { vm.runSandbox("cat \"$f\" | head -n 40") }
        }
        }
        Box(Modifier.padding(horizontal = 16.dp)) { GlassCard {
            OmegaTextField(newName, { newName = it }, "新文件名")
            OmegaTextField(newText, { newText = it }, "文件内容")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OmegaButton("新建文件") { vm.createFile(newName, newText); frefresh++ }
                OmegaButton("删除该文件") { vm.deleteFile(newName); frefresh++ }
            }
        } }
        Spacer(Modifier.height(10.dp))
        GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                OmegaIcon(OmegaIconKind.Terminal, OmegaTokens.Mint, 22)
                Spacer(Modifier.width(8.dp))
                Text("终端输出", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(8.dp))
            Text(terminal.ifBlank { "$ 待运行" }, color = OmegaTokens.Mint, fontFamily = FontFamily.Monospace, fontSize = 13.sp)
            OmegaTextField(cmd, { cmd = it }, "命令")
            OmegaButton("运行命令") { vm.runSandbox(cmd) }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun CocoonScreen(vm: MainViewModel) {
    var filter by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("信息茧房", "只装你关心的，越用越懂你")
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("最近", filter == 0) { filter = 0 }
            Chip("收藏", filter == 1) { filter = 1 }
        }
        Spacer(Modifier.height(8.dp))
        GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                OmegaIcon(OmegaIconKind.Briefing, OmegaTokens.Pink, 24)
                Spacer(Modifier.width(8.dp))
                Text("晨间小报", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            }
            Spacer(Modifier.height(6.dp))
            Text("今日 Top3", color = OmegaTokens.Accent, fontSize = 13.sp)
            Text(vm.briefing(), color = OmegaTokens.Ink, fontSize = 14.sp)
            Text(
                if (filter == 1) "收藏：暂无，在对话里说记住即可收藏。" else "最近记忆：" + (vm.memory().lastOrNull() ?: "暂无"),
                color = OmegaTokens.Muted, fontSize = 13.sp
            )
            OmegaButton("生成今日简报") { vm.send("简报") }
        }
        GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                OmegaIcon(OmegaIconKind.SubAgent, OmegaTokens.Ink, 24)
                Spacer(Modifier.width(8.dp))
                Text("子智能体", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            }
            Spacer(Modifier.height(8.dp))
            OmegaCore.agents.forEach { a ->
                Row(Modifier.padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                    BlobAvatar(30)
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(a.role, color = OmegaTokens.Ink, fontSize = 15.sp)
                        Text(if (a.resident) "常驻" else "临时，干完退役沉淀", color = OmegaTokens.Muted, fontSize = 12.sp)
                    }
                    Box(Modifier.size(8.dp).clip(CircleShape).background(OmegaTokens.Mint))
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

data class Entry(val kind: OmegaIconKind, val label: String, val sub: String, val section: String)

@Composable
fun MineScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    var section by remember { mutableStateOf("菜单") }
    if (section != "菜单") {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.padding(start = 12.dp, top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.clip(RoundedCornerShape(50)).background(OmegaTokens.Glass)
                        .border(1.dp, OmegaTokens.Stroke, RoundedCornerShape(50))
                        .clickable { section = "菜单" }.padding(horizontal = 14.dp, vertical = 8.dp)
                        .semantics { contentDescription = "返回我的菜单" }
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OmegaIcon(OmegaIconKind.Back, OmegaTokens.Ink, 18)
                        Spacer(Modifier.width(4.dp))
                        Text("我的", color = OmegaTokens.Ink, fontSize = 14.sp)
                    }
                }
                Spacer(Modifier.width(10.dp))
                Text(section, color = OmegaTokens.Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Box(Modifier.weight(1f)) {
                when (section) {
                    "连接应用", "连接器" -> ConnectScreen(vm)
                    "模型", "模型供应商", "模型组", "测试连接" -> ModelScreen(vm)
                    "沙箱", "运行命令", "计算" -> SandboxScreen(vm)
                    "插件", "技能导入" -> PluginSkillScreen(vm)
                    "技能", "沉淀技能", "教训", "进化", "回滚" -> SkillScreen(vm)
                    "记忆", "找记忆" -> MemoryScreen(vm)
                    "智能体" -> CocoonScreen(vm)
                    "子智能体" -> DispatchScreen(vm, onGoChat)
                    "浏览器" -> BrowserScreen(vm)
                    "定时任务" -> ScheduleScreen(vm)
                    "邮箱接码" -> MailScreen(vm)
                    "通知监听" -> NotifyScreen(vm)
                    "目标" -> GoalScreen(vm)
                    "权限中心" -> PermissionGuideScreen(vm)
                    "晨间小报" -> CocoonScreen(vm)
                    "提醒", "语音播报", "审批", "账号台账", "报时", "设备状态" -> ButlerScreen(vm, onGoChat)
                    "读屏", "点击", "输入", "返回", "桌面", "打开应用", "网页抓取" -> HandsScreen(vm, onGoChat)
                    else -> SettingsScreen(vm)
                }
            }
        }
        return
    }
    val groups: List<Pair<String, List<Entry>>> = listOf(
        "智能体" to listOf(
            Entry(OmegaIconKind.Agent, "智能体", "一个核心，其他转换", "智能体"),
            Entry(OmegaIconKind.SubAgent, "子智能体", "日常、编程、手脚等", "子智能体"),
        ),
        "记忆进化" to listOf(
            Entry(OmegaIconKind.Memory, "记忆", "可看可删", "记忆"),
            Entry(OmegaIconKind.FindMemory, "找记忆", "搜已记住的事", "找记忆"),
            Entry(OmegaIconKind.Skill, "技能", "已沉淀的本事", "技能"),
            Entry(OmegaIconKind.SaveSkill, "沉淀技能", "把做法存下来", "沉淀技能"),
            Entry(OmegaIconKind.Lesson, "教训", "自动生效，能回滚", "教训"),
            Entry(OmegaIconKind.Evolution, "进化", "越用越懂你", "进化"),
            Entry(OmegaIconKind.Rollback, "回滚", "退回上一版教训", "回滚"),
        ),
        "模型" to listOf(
            Entry(OmegaIconKind.Model, "模型", "一个入口自动选", "模型"),
            Entry(OmegaIconKind.Provider, "模型供应商", "增删切换供应商", "模型供应商"),
            Entry(OmegaIconKind.Group, "模型组", "auto、fast、smart 等", "模型组"),
            Entry(OmegaIconKind.TestConn, "测试连接", "验模型通不通", "测试连接"),
        ),
        "工具" to listOf(
            Entry(OmegaIconKind.Sandbox, "沙箱", "数据家，能写能跑", "沙箱"),
            Entry(OmegaIconKind.Terminal, "运行命令", "终端执行", "运行命令"),
            Entry(OmegaIconKind.Calc, "计算", "算式直接算", "计算"),
            Entry(OmegaIconKind.Plugin, "插件", "装备包，预检熔断", "插件"),
            Entry(OmegaIconKind.ConnectApp, "连接应用", "微信、邮箱、网关", "连接应用"),
            Entry(OmegaIconKind.Connector, "连接器", "已连接和可连接", "连接器"),
            Entry(OmegaIconKind.Web, "浏览器", "内置浏览器，登录态保存", "浏览器"),
            Entry(OmegaIconKind.Skill, "技能导入", "粘贴或选文件导入", "技能导入"),
        ),
        "管家" to listOf(
            Entry(OmegaIconKind.Briefing, "晨间小报", "今日简报", "晨间小报"),
            Entry(OmegaIconKind.Reminder, "提醒", "到点叫你", "提醒"),
            Entry(OmegaIconKind.Voice, "语音播报", "开关朗读", "语音播报"),
            Entry(OmegaIconKind.Approval, "审批", "高风险你拍板", "审批"),
            Entry(OmegaIconKind.Ledger, "账号台账", "密码不落盘", "账号台账"),
            Entry(OmegaIconKind.Settings, "个人设置", "网关、模型、语音", "个人设置"),
            Entry(OmegaIconKind.Clock, "报时", "现在几点", "报时"),
            Entry(OmegaIconKind.Device, "设备状态", "本机信息", "设备状态"),
            Entry(OmegaIconKind.Clock, "定时任务", "闹钟通知开机恢复", "定时任务"),
            Entry(OmegaIconKind.Ledger, "邮箱接码", "IMAP 取验证码", "邮箱接码"),
            Entry(OmegaIconKind.Reminder, "通知监听", "看通知并回复", "通知监听"),
            Entry(OmegaIconKind.Tasks, "目标", "长期目标", "目标"),
            Entry(OmegaIconKind.Approval, "权限中心", "按需开启引导", "权限中心"),
        ),
        "手脚" to listOf(
            Entry(OmegaIconKind.ReadScreen, "读屏", "看当前屏幕", "读屏"),
            Entry(OmegaIconKind.Click, "点击", "按文字点按", "点击"),
            Entry(OmegaIconKind.Input, "输入", "往输入框打字", "输入"),
            Entry(OmegaIconKind.Back, "返回", "系统返回", "返回"),
            Entry(OmegaIconKind.Home, "桌面", "回主屏幕", "桌面"),
            Entry(OmegaIconKind.OpenApp, "打开应用", "按名字打开", "打开应用"),
            Entry(OmegaIconKind.Web, "网页抓取", "抓网页正文", "网页抓取"),
        ),
    )
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            Column(Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BlobAvatar(40)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Omega", color = OmegaTokens.Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("私人管家 · 编程智能体", color = OmegaTokens.Muted, fontSize = 13.sp)
                    }
                }
            }
        }
        groups.forEach { (title, entries) ->
            item {
                Text(
                    title, color = OmegaTokens.Muted, fontSize = 13.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 2.dp)
                )
            }
            items(entries) { e -> EntryRow(e.kind, e.label, e.sub) { section = e.section } }
        }
        item { Spacer(Modifier.height(18.dp)) }
    }
}

@Composable
fun ConnectScreen(vm: MainViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    var query by remember { mutableStateOf("") }
    val apps = listOf("微信", "QQ", "飞书", "QQ邮箱", "网易邮箱", "Gmail", "Magpie 网关")
        .filter { query.isBlank() || it.contains(query, ignoreCase = true) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("连接应用", "可连接和已连接，密钥不落盘")
        Box(Modifier.padding(horizontal = 16.dp)) { OmegaTextField(query, { query = it }, "搜索应用") }
        val ctx = androidx.compose.ui.platform.LocalContext.current
        apps.forEach { name ->
            EntryRow(OmegaIconKind.Connector, name, if (name.contains("Magpie")) "已连接 · 本机网关，点测连通" else "点打开应用/邮箱接码") {
                when {
                    name.contains("Magpie") -> vm.testModel()
                    name.contains("邮箱") || name.contains("Gmail") -> vm.fetchMailCode()
                    else -> vm.send("打开 $name")
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun ButlerScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    var note by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("管家", "提醒、语音、审批、台账、报时、设备")
        EntryRow(OmegaIconKind.Reminder, "提醒", "一分钟后提醒示例") { vm.send("提醒 1分钟 看一下 Omega"); onGoChat() }
        EntryRow(OmegaIconKind.Voice, "语音播报", "开关朗读回复") { note = vm.toggleVoice() }
        EntryRow(OmegaIconKind.Approval, "审批", "删除、发送、花钱先批准") { note = "高风险动作会停在审批闸门，你批准才执行。" }
        EntryRow(OmegaIconKind.Ledger, "账号台账", "只记服务和账号，密码不落盘") { vm.send("账号"); onGoChat() }
        EntryRow(OmegaIconKind.Clock, "报时", "现在几点") { vm.send("几点"); onGoChat() }
        EntryRow(OmegaIconKind.Device, "设备状态", "本机型号和安卓版本") { vm.send("设备"); onGoChat() }
        if (note.isNotEmpty()) {
            GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) { Text(note, color = OmegaTokens.Ink) }
        }
    }
}

@Composable
fun HandsScreen(vm: MainViewModel, onGoChat: () -> Unit) {
    var target by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("手脚", "先在系统无障碍里打开 Omega 手脚")
        EntryRow(OmegaIconKind.ReadScreen, "读屏", "读当前屏幕文字") { vm.send("读屏"); onGoChat() }
        Box(Modifier.padding(horizontal = 16.dp)) { OmegaTextField(target, { target = it }, "点击、输入、打开应用或网址") }
        EntryRow(OmegaIconKind.Click, "点击", "按上面文字点按") { if (target.isNotBlank()) { vm.send("点击 $target"); onGoChat() } }
        EntryRow(OmegaIconKind.Input, "输入", "把上面文字打进输入框") { if (target.isNotBlank()) { vm.send("输入 $target"); onGoChat() } }
        EntryRow(OmegaIconKind.OpenApp, "打开应用", "按名字打开应用") { if (target.isNotBlank()) { vm.send("打开 $target"); onGoChat() } }
        EntryRow(OmegaIconKind.Web, "网页抓取", "抓上面网址正文") { vm.send("打开网页 $target"); onGoChat() }
        EntryRow(OmegaIconKind.Back, "返回", "系统返回") { vm.send("返回"); onGoChat() }
        EntryRow(OmegaIconKind.Home, "桌面", "回主屏幕") { vm.send("桌面"); onGoChat() }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun MemoryScreen(vm: MainViewModel) {
    var refresh by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("记忆", "可看可删，找记忆在这里搜")
        Box(Modifier.padding(horizontal = 16.dp)) { OmegaTextField(query, { query = it }, "找记忆") }
        key(refresh) {
            val lines = vm.memory().filter { query.isBlank() || it.contains(query) }
            if (lines.isEmpty()) {
                GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
                    Text("暂无记忆。对话里说记住加内容即可添加。", color = OmegaTokens.Muted)
                }
            }
            lines.forEach { line ->
                GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 5.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OmegaIcon(OmegaIconKind.Memory, OmegaTokens.Pink, 22)
                        Spacer(Modifier.width(10.dp))
                        val ev = com.omega.app.features.EventFlow.parse(line)
                            Text((ev?.label ?: "") + " · " + (ev?.title ?: line), color = OmegaTokens.Ink, fontSize = 14.sp)
                            Text(ev?.time ?: "", color = OmegaTokens.Muted, fontSize = 11.sp)
                    }
                }
            }
        }
        Box(Modifier.padding(horizontal = 16.dp)) {
            OmegaButton("清空记忆") { vm.clearMemory(); refresh++ }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun SettingsScreen(vm: MainViewModel) {
    var gateway by remember { mutableStateOf(vm.gateway) }
    var model by remember { mutableStateOf(vm.model) }
    var saved by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("个人设置", "模型网关、模型组、语音")
        Box(Modifier.padding(horizontal = 16.dp)) {
            GlassCard {
                OmegaTextField(gateway, { gateway = it }, "模型网关地址")
                OmegaTextField(model, { model = it }, "模型名，auto 自动选")
                OmegaButton("保存设置") { vm.gateway = gateway.trim(); vm.model = model.trim(); saved = "已保存。" }
                OmegaButton("测试模型连接") { vm.testModel() }
                OmegaButton("开关语音播报") { saved = vm.toggleVoice() }
                if (saved.isNotEmpty()) Text(saved, color = OmegaTokens.Mint)
                Spacer(Modifier.height(8.dp))
                Text("默认接 Magpie 本机网关。唯一底线：账号密码隐私不外露。", color = OmegaTokens.Muted, fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun ModelScreen(vm: MainViewModel) {
    var name by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("") }
    var group by remember { mutableStateOf("auto") }
    var refresh by remember { mutableIntStateOf(0) }
    var keyInput by remember { mutableStateOf("") }
    val modelIds by vm.modelIds.collectAsState()
    val modelNote by vm.modelNote.collectAsState()
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("模型供应商", "当前 ${vm.providerName} · ${vm.model}")
        Box(Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
            GlassCard {
                Text("接入当前供应商", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold)
                Text(vm.maskedKey() + "，Key 只存本机、脱敏显示。Magpie 本机网关可不填。", color = OmegaTokens.Muted, fontSize = 13.sp)
                OmegaTextField(keyInput, { keyInput = it }, "填 Key（保存后清空输入框）")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OmegaButton("保存 Key") { vm.setApiKey(keyInput); keyInput = ""; refresh++ }
                    OmegaButton("拉取模型") { vm.fetchModels() }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OmegaButton("测试连接") { vm.testModel() }
                    OmegaButton("查用量") { vm.usageInfo() }
                }
                if (modelNote.isNotEmpty()) Text(modelNote, color = OmegaTokens.Muted, fontSize = 13.sp)
                modelIds.take(60).forEach { id ->
                    Row(Modifier.fillMaxWidth().clickable { vm.pickModel(id); refresh++ }.padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Text((if (id == vm.model) "● " else "") + id,
                            color = if (id == vm.model) OmegaTokens.Accent else OmegaTokens.Ink, fontSize = 14.sp)
                    }
                }
            }
        }
        key(refresh) {
            vm.providers().forEach { line ->
                GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 5.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OmegaIcon(OmegaIconKind.Provider, OmegaTokens.Accent, 24)
                        Spacer(Modifier.width(10.dp))
                        Text(line.replace("|", " · "), color = OmegaTokens.Ink, fontSize = 14.sp, modifier = Modifier.weight(1f))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OmegaButton("使用") { vm.useProvider(line); refresh++ }
                        OmegaButton("删除") { vm.removeProvider(line.substringBefore("|")); refresh++ }
                    }
                }
            }
        }
        Text("模型组", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 20.dp, top = 12.dp))
        Row(Modifier.padding(horizontal = 16.dp, vertical = 6.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            vm.modelGroups().take(3).forEach { g -> Chip(g, group == g.substringBefore(" ")) { group = g.substringBefore(" "); vm.model = group; refresh++ } }
        }
        Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            vm.modelGroups().drop(3).forEach { g -> Chip(g, group == g.substringBefore(" ")) { group = g.substringBefore(" "); vm.model = group; refresh++ } }
        }
        Box(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            GlassCard {
                OmegaTextField(name, { name = it }, "供应商名字")
                OmegaTextField(url, { url = it }, "地址")
                OmegaTextField(group, { group = it }, "模型组")
                OmegaButton("添加供应商") {
                    if (name.isNotBlank() && url.isNotBlank()) { vm.addProvider(name, url, group); name = ""; url = ""; refresh++ }
                }
                OmegaButton("测试模型连接") { vm.testModel() }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun SandboxScreen(vm: MainViewModel) {
    var cmd by remember { mutableStateOf("ls -la") }
    var expr by remember { mutableStateOf("1+2*3") }
    val terminal by vm.terminal.collectAsState()
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("沙箱", "数据家目录，命令超时熔断")
        vm.sandboxFiles().forEach { f -> EntryRow(OmegaIconKind.Files, f, "代码文件") { vm.runSandbox("cat \"$f\" | head -n 40") } }
        Box(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OmegaIcon(OmegaIconKind.Terminal, OmegaTokens.Mint, 22)
                    Spacer(Modifier.width(8.dp))
                    Text("终端", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(8.dp))
                Text(terminal.ifBlank { "$ 待运行" }, color = OmegaTokens.Mint, fontFamily = FontFamily.Monospace, fontSize = 13.sp)
                OmegaTextField(cmd, { cmd = it }, "命令")
                OmegaButton("运行命令") { vm.runSandbox(cmd) }
                OmegaTextField(expr, { expr = it }, "算式")
                OmegaButton("计算") { vm.send("算 $expr") }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun PluginScreen() {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("插件装备包", "清单声明、装前预检、失败三次熔断")
        listOf(
            Triple(OmegaIconKind.ReadScreen, "手脚装备", "读屏、点击、输入、返回、桌面"),
            Triple(OmegaIconKind.Sandbox, "沙箱装备", "文件、命令、算式"),
            Triple(OmegaIconKind.Ledger, "账号装备", "台账，接码待接"),
            Triple(OmegaIconKind.Model, "模型装备", "Magpie 一个入口自动选模"),
            Triple(OmegaIconKind.Evolution, "进化装备", "教训、技能、回滚"),
        ).forEach { (kind, title, sub) -> EntryRow(kind, title, sub) {} }
        GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Text("对外发送、删除、花钱、改权限永不自治，先审批。", color = OmegaTokens.Muted, fontSize = 13.sp)
        }
    }
}

@Composable
fun SkillScreen(vm: MainViewModel) {
    var name by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var refresh by remember { mutableIntStateOf(0) }
    var note by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        PageTitle("技能与进化", "教训自动生效，技能沉淀带版本备份")
        key(refresh) {
            GlassCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OmegaIcon(OmegaIconKind.Skill, OmegaTokens.Pink, 24)
                    Spacer(Modifier.width(8.dp))
                    Text("已沉淀技能", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold)
                }
                Text(vm.skills().joinToString("、").ifBlank { "暂无" }, color = OmegaTokens.Muted)
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OmegaIcon(OmegaIconKind.Lesson, OmegaTokens.Accent, 24)
                    Spacer(Modifier.width(8.dp))
                    Text("教训", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold)
                }
                vm.lessons().forEach { Text(it, color = OmegaTokens.Ink, fontSize = 14.sp) }
                if (vm.lessons().isEmpty()) Text("暂无教训", color = OmegaTokens.Muted)
                OmegaButton("回滚教训") { vm.send("回滚"); note = "已请求回滚，结果在对话页。" }
            }
        }
        Box(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OmegaIcon(OmegaIconKind.SaveSkill, OmegaTokens.Mint, 24)
                    Spacer(Modifier.width(8.dp))
                    Text("沉淀技能", color = OmegaTokens.Ink, fontWeight = FontWeight.Bold)
                }
                OmegaTextField(name, { name = it }, "技能名字")
                OmegaTextField(content, { content = it }, "技能内容")
                OmegaButton("沉淀技能") {
                    if (name.isNotBlank() && content.isNotBlank()) {
                        vm.saveSkill(name, content); name = ""; content = ""; refresh++; note = "技能已沉淀。"
                    }
                }
                if (note.isNotEmpty()) Text(note, color = OmegaTokens.Mint)
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}
