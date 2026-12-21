package com.omegabot.ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$2 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ NavController $nav;

    OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$2(NavController navController) {
        this.$nav = navController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavController $nav) {
        NavController.navigate$default($nav, "providers", (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C499@28257L70,499@28226L168:OmegaOpenBot.kt#ekthvz");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(503333826, $changed, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:499)");
        }
        $composer.startReplaceGroup(-831322333);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$nav);
        final NavController navController = this.$nav;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$2$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$2.invoke$lambda$1$lambda$0(navController);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        OmegaOpenBotKt.OmegaModelNotice((Function0) it$iv, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(6)), $composer, 48, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
