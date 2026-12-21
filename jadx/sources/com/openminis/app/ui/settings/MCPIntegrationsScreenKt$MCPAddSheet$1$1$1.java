package com.openminis.app.ui.settings;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.TabKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.ui.Modifier;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MCPIntegrationsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class MCPIntegrationsScreenKt$MCPAddSheet$1$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableIntState $selectedTab$delegate;

    MCPIntegrationsScreenKt$MCPAddSheet$1$1$1(MutableIntState mutableIntState) {
        this.$selectedTab$delegate = mutableIntState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableIntState $selectedTab$delegate) {
        $selectedTab$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C257@11649L19,257@11606L191,260@11861L19,260@11818L193:MCPIntegrationsScreen.kt#jsbuih");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1693608585, $changed, -1, "com.openminis.app.ui.settings.MCPAddSheet.<anonymous>.<anonymous>.<anonymous> (MCPIntegrationsScreen.kt:257)");
        }
        boolean z = MCPIntegrationsScreenKt.MCPAddSheet$lambda$24(this.$selectedTab$delegate) == 0;
        $composer.startReplaceGroup(-1094703071);
        ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
        final MutableIntState mutableIntState = this.$selectedTab$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPAddSheet$1$1$1$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return MCPIntegrationsScreenKt$MCPAddSheet$1$1$1.invoke$lambda$1$lambda$0(mutableIntState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        TabKt.Tab-bogVsAg(z, (Function0) it$iv, (Modifier) null, false, 0L, 0L, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m248getLambda5$app_githubDebug(), $composer, 12582960, 124);
        boolean z2 = MCPIntegrationsScreenKt.MCPAddSheet$lambda$24(this.$selectedTab$delegate) == 1;
        $composer.startReplaceGroup(-1094696287);
        ComposerKt.sourceInformation($composer, "CC(remember):MCPIntegrationsScreen.kt#9igjgp");
        final MutableIntState mutableIntState2 = this.$selectedTab$delegate;
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.MCPIntegrationsScreenKt$MCPAddSheet$1$1$1$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return MCPIntegrationsScreenKt$MCPAddSheet$1$1$1.invoke$lambda$3$lambda$2(mutableIntState2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        TabKt.Tab-bogVsAg(z2, (Function0) it$iv2, (Modifier) null, false, 0L, 0L, (MutableInteractionSource) null, ComposableSingletons$MCPIntegrationsScreenKt.INSTANCE.m249getLambda6$app_githubDebug(), $composer, 12582960, 124);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableIntState $selectedTab$delegate) {
        $selectedTab$delegate.setIntValue(1);
        return Unit.INSTANCE;
    }
}
