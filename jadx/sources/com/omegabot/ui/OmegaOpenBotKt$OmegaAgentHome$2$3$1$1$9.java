package com.omegabot.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$9 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ NavController $nav;
    final /* synthetic */ OmegaSkin $s;

    OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$9(NavController navController, OmegaSkin omegaSkin) {
        this.$nav = navController;
        this.$s = omegaSkin;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C566@33145L39,568@33332L36,565@33101L290:OmegaOpenBot.kt#ekthvz");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-409996849, $changed, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:565)");
            }
            final OmegaSkin omegaSkin = this.$s;
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1322018741, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$9.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C566@33147L35:OmegaOpenBot.kt#ekthvz");
                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1322018741, $changed2, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:566)");
                    }
                    OmegaOpenBotKt.m235TaskTileRPmYEkk(OmegaIcons.INSTANCE.getPlus(), omegaSkin.m382getAccent0d7_KjU(), $composer2, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54);
            $composer.startReplaceGroup(-831159967);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$nav);
            final NavController navController = this.$nav;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$9$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$9.invoke$lambda$1$lambda$0(navController);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            OmegaOpenBotKt.ListRowOB(function2RememberComposableLambda, "新计划", "", "说一个目标，Omega 先拆成步骤给你看", null, false, (Function0) it$iv, null, null, $composer, 224694, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavController $nav) {
        NavController.navigate$default($nav, OmegaRoutes.plan$default(OmegaRoutes.INSTANCE, null, null, 3, null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }
}
