package com.openminis.app.ui.chat.share;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.openminis.app.speech.correction.CorrectionContextBudget;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareSelectionScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
final class ChatShareSelectionScreenKt$ChatShareRow$1$5 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $menu$delegate;
    final /* synthetic */ Function1<Boolean, Unit> $onBelow;

    /* JADX WARN: Multi-variable type inference failed */
    ChatShareSelectionScreenKt$ChatShareRow$1$5(Function1<? super Boolean, Unit> function1, MutableState<Boolean> mutableState) {
        this.$onBelow = function1;
        this.$menu$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C423@19883L31,421@19752L311,428@20209L32,426@20076L316:ChatShareSelectionScreen.kt#nvadn7");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-155428705, $changed, -1, "com.openminis.app.ui.chat.share.ChatShareRow.<anonymous>.<anonymous> (ChatShareSelectionScreen.kt:421)");
            }
            Function2<Composer, Integer, Unit> function2M113getLambda1$app_githubDebug = ComposableSingletons$ChatShareSelectionScreenKt.INSTANCE.m113getLambda1$app_githubDebug();
            $composer.startReplaceGroup(-1568665103);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onBelow);
            final Function1<Boolean, Unit> function1 = this.$onBelow;
            final MutableState<Boolean> mutableState = this.$menu$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareRow$1$5$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt$ChatShareRow$1$5.invoke$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M113getLambda1$app_githubDebug, (Function0) it$iv, (Modifier) null, ComposableSingletons$ChatShareSelectionScreenKt.INSTANCE.m114getLambda2$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, CorrectionContextBudget.GROUNDING_EXCERPT);
            Function2<Composer, Integer, Unit> function2M115getLambda3$app_githubDebug = ComposableSingletons$ChatShareSelectionScreenKt.INSTANCE.m115getLambda3$app_githubDebug();
            $composer.startReplaceGroup(-1568654670);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatShareSelectionScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$onBelow);
            final Function1<Boolean, Unit> function2 = this.$onBelow;
            final MutableState<Boolean> mutableState2 = this.$menu$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatShareSelectionScreenKt$ChatShareRow$1$5$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ChatShareSelectionScreenKt$ChatShareRow$1$5.invoke$lambda$3$lambda$2(function2, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M115getLambda3$app_githubDebug, (Function0) it$iv2, (Modifier) null, ComposableSingletons$ChatShareSelectionScreenKt.INSTANCE.m116getLambda4$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, CorrectionContextBudget.GROUNDING_EXCERPT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onBelow, MutableState $menu$delegate) {
        ChatShareSelectionScreenKt.ChatShareRow_uDo3WH8$lambda$69($menu$delegate, false);
        $onBelow.invoke(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function1 $onBelow, MutableState $menu$delegate) {
        ChatShareSelectionScreenKt.ChatShareRow_uDo3WH8$lambda$69($menu$delegate, false);
        $onBelow.invoke(false);
        return Unit.INSTANCE;
    }
}
