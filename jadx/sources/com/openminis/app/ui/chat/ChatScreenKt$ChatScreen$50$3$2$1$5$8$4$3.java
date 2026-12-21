package com.openminis.app.ui.chat;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $showMoveSheet$delegate;

    ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$3(MutableState<Boolean> mutableState) {
        this.$showMoveSheet$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C6548@411110L11,6553@411412L10,6555@411537L24,6540@410543L2935:ChatScreen.kt#6dln9g");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2027081813, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:6540)");
            }
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            long j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU();
            float f = Dp.constructor-impl(0);
            float f2 = Dp.constructor-impl(0);
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float) 0.5d), ChatColorsKt.getChatColors($composer, 0).getThumbnailBorder-0d7_KjU());
            Modifier modifier = Modifier.Companion;
            $composer.startReplaceGroup(-1687961626);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showMoveSheet$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$3.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SurfaceKt.Surface-T9BRK9s(ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), circleShape, j, 0L, f2, f, borderStroke, ComposableSingletons$ChatScreenKt.INSTANCE.m395getLambda37$app_githubDebug(), $composer, 12804096, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $showMoveSheet$delegate) {
        ChatScreenKt.ChatScreen$lambda$137($showMoveSheet$delegate, true);
        return Unit.INSTANCE;
    }
}
