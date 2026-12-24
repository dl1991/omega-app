package com.omegabot.next.design

// 【新增】统一 空状态 / 加载（骨架屏） / 错误 三件套。全 App 的列表页、详情页一律走这里，
// 不再各页自己写“暂无数据”。错误态必须给“原因 + 下一步按钮”，不给裸异常栈。

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

sealed interface UiLoad<out T> {
    data object Loading : UiLoad<Nothing>
    data class Ready<T>(val data: T) : UiLoad<T>
    data class Empty(val title: String, val hint: String, val action: Pair<String, () -> Unit>? = null) : UiLoad<Nothing>
    data class Failed(val reason: String, val retry: (() -> Unit)?) : UiLoad<Nothing>
}

@Composable
fun <T> OmegaLoadable(state: UiLoad<T>, skeletonRows: Int = 4, content: @Composable (T) -> Unit) {
    when (state) {
        is UiLoad.Loading -> OmegaSkeleton(skeletonRows)
        is UiLoad.Empty -> OmegaEmpty(state.title, state.hint, state.action)
        is UiLoad.Failed -> OmegaError(state.reason, state.retry)
        is UiLoad.Ready -> content(state.data)
    }
}

@Composable
fun OmegaSkeleton(rows: Int) {
    val p = LocalOmegaPalette.current
    val a by rememberInfiniteTransition(label = "sk").animateFloat(
        0.35f, 0.7f, infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "skA")
    OmegaGroup {
        repeat(rows) { i ->
            Row(Modifier.fillMaxWidth().height(OmegaSpace.rowMinHeight).padding(horizontal = OmegaSpace.m),
                verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(36.dp).graphicsLayer { alpha = a }.clip(RoundedCornerShape(OmegaCorner.chip)).background(p.surface2))
                Spacer(Modifier.width(OmegaSpace.s))
                Column {
                    Box(Modifier.width((120 + i * 17 % 60).dp).height(12.dp).graphicsLayer { alpha = a }
                        .clip(RoundedCornerShape(6.dp)).background(p.surface2))
                    Spacer(Modifier.height(6.dp))
                    Box(Modifier.width(80.dp).height(10.dp).graphicsLayer { alpha = a }
                        .clip(RoundedCornerShape(5.dp)).background(p.surface2))
                }
            }
        }
    }
}

@Composable
fun OmegaEmpty(title: String, hint: String, action: Pair<String, () -> Unit>? = null) {
    val p = LocalOmegaPalette.current
    Column(Modifier.fillMaxWidth().padding(vertical = 48.dp, horizontal = OmegaSpace.xl),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = p.ink, fontSize = OmegaType.rowTitle)
        Spacer(Modifier.height(6.dp))
        Text(hint, color = p.ink2, fontSize = OmegaType.rowSub, textAlign = TextAlign.Center)
        if (action != null) { Spacer(Modifier.height(OmegaSpace.m)); OmegaPill(action.first, PillKind.Primary, onClick = action.second) }
    }
}

@Composable
fun OmegaError(reason: String, retry: (() -> Unit)?) {
    val p = LocalOmegaPalette.current
    OmegaGroup {
        Row(Modifier.padding(OmegaSpace.m), verticalAlignment = Alignment.CenterVertically) {
            OmegaStatusDot(Dot.Bad)
            Spacer(Modifier.width(OmegaSpace.xs))
            Text(reason, color = p.ink3, fontSize = OmegaType.rowSub, modifier = Modifier.weight(1f))
            if (retry != null) OmegaPill("重试", onClick = retry)
        }
    }
}
