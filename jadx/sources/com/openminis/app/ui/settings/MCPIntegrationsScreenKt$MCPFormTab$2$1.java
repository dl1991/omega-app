package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material3.SegmentedButtonColors;
import androidx.compose.material3.SegmentedButtonDefaults;
import androidx.compose.material3.SegmentedButtonKt;
import androidx.compose.material3.SingleChoiceSegmentedButtonRowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class MCPIntegrationsScreenKt$MCPFormTab$2$1 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $errorText$delegate;
    final /* synthetic */ MutableIntState $transport$delegate;

    MCPIntegrationsScreenKt$MCPFormTab$2$1(MutableIntState mutableIntState, MutableState<String> mutableState) {
        this.$transport$delegate = mutableIntState;
        this.$errorText$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((SingleChoiceSegmentedButtonRowScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(SingleChoiceSegmentedButtonRowScope $this$SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
        ComposerKt.sourceInformation($composer, "C494@23954L35,495@24039L15,492@23868L255,499@24222L35,500@24307L15,497@24136L254,504@24489L35,505@24574L15,502@24403L256:MCPIntegrationsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$SingleChoiceSegmentedButtonRow) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2006934291, $dirty2, -1, "com.openminis.app.ui.settings.MCPFormTab.<anonymous>.<anonymous> (MCPIntegrationsScreen.kt:492)");
            }
            boolean z = MCPIntegrationsScreenKt.MCPFormTab$lambda$44(this.$transport$delegate) == 0;
            $composer.startReplaceGroup(-349495489);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            final MutableIntState mutableIntState = this.$transport$delegate;
            final MutableState<String> mutableState = this.$errorText$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$2$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt$MCPFormTab$2$1.invoke$lambda$1$lambda$0(mutableIntState, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z, (Function0) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(0, 3, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m250getLambda7$app_githubDebug(), $composer, ($dirty2 & 14) | 384, 6, 504);
            boolean z2 = MCPIntegrationsScreenKt.MCPFormTab$lambda$44(this.$transport$delegate) == 1;
            $composer.startReplaceGroup(-349486913);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            final MutableIntState mutableIntState2 = this.$transport$delegate;
            final MutableState<String> mutableState2 = this.$errorText$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$2$1$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt$MCPFormTab$2$1.invoke$lambda$3$lambda$2(mutableIntState2, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            boolean z3 = true;
            SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z2, (Function0) it$iv2, SegmentedButtonDefaults.INSTANCE.itemShape(1, 3, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m251getLambda8$app_githubDebug(), $composer, ($dirty2 & 14) | 384, 6, 504);
            if (MCPIntegrationsScreenKt.MCPFormTab$lambda$44(this.$transport$delegate) != 2) {
                z3 = false;
            }
            $composer.startReplaceGroup(-349478369);
            ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
            final MutableIntState mutableIntState3 = this.$transport$delegate;
            final MutableState<String> mutableState3 = this.$errorText$delegate;
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPFormTab$2$1$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return MCPIntegrationsScreenKt$MCPFormTab$2$1.invoke$lambda$5$lambda$4(mutableIntState3, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z3, (Function0) it$iv3, SegmentedButtonDefaults.INSTANCE.itemShape(2, 3, (CornerBasedShape) null, $composer, 3126, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m252getLambda9$app_githubDebug(), $composer, ($dirty2 & 14) | 384, 6, 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableIntState $transport$delegate, MutableState $errorText$delegate) {
        $transport$delegate.setIntValue(0);
        $errorText$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableIntState $transport$delegate, MutableState $errorText$delegate) {
        $transport$delegate.setIntValue(1);
        $errorText$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableIntState $transport$delegate, MutableState $errorText$delegate) {
        $transport$delegate.setIntValue(2);
        $errorText$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
