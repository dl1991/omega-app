package com.omegabot.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaChatHome.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaChatHomeKt$OmegaChatContent$hooks$1$1 implements Function3<OmegaChatModelInfo, Composer, Integer, Unit> {
    final /* synthetic */ NavController $nav;
    final /* synthetic */ Function0<Unit> $onOpenEngine;

    OmegaChatHomeKt$OmegaChatContent$hooks$1$1(Function0<Unit> function0, NavController navController) {
        this.$onOpenEngine = function0;
        this.$nav = navController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0() {
        OmegaHomeChat.INSTANCE.showHome();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2() {
        OmegaHomeChat.newChat$default(OmegaHomeChat.INSTANCE, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(NavController $nav) {
        NavController.navigate$default($nav, "providers", (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((OmegaChatModelInfo) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(OmegaChatModelInfo info, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(info, "info");
        ComposerKt.sourceInformation($composer, "C156@8139L28,156@8210L27,156@8253L38,156@8106L186:OmegaChatHome.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(info) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-987426020, $dirty2, -1, "com.omegabot.ui.OmegaChatContent.<anonymous>.<anonymous> (OmegaChatHome.kt:156)");
        }
        $composer.startReplaceGroup(-1432413063);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaChatHome.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$OmegaChatContent$hooks$1$1$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return OmegaChatHomeKt$OmegaChatContent$hooks$1$1.invoke$lambda$1$lambda$0();
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Function0 function0 = (Function0) it$iv;
        $composer.endReplaceGroup();
        Function0<Unit> function1 = this.$onOpenEngine;
        $composer.startReplaceGroup(-1432410792);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaChatHome.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$OmegaChatContent$hooks$1$1$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return OmegaChatHomeKt$OmegaChatContent$hooks$1$1.invoke$lambda$3$lambda$2();
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        Function0 function2 = (Function0) it$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1432409405);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaChatHome.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$nav);
        final NavController navController = this.$nav;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaChatHomeKt$OmegaChatContent$hooks$1$1$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return OmegaChatHomeKt$OmegaChatContent$hooks$1$1.invoke$lambda$5$lambda$4(navController);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        $composer.endReplaceGroup();
        OmegaOpenBotKt.OmegaChatTopBarOB(info, function0, function1, function2, (Function0) it$iv3, $composer, ($dirty2 & 14) | 3120);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
