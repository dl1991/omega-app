package com.omegabot.ui;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AddKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaShellKt$TasksTab$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ OmegaHaptics $haptics;
    final /* synthetic */ Function0<Unit> $newPlan;

    OmegaShellKt$TasksTab$1$1(OmegaHaptics omegaHaptics, Function0<Unit> function0) {
        this.$haptics = omegaHaptics;
        this.$newPlan = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(OmegaHaptics $haptics, Function0 $newPlan) {
        $haptics.confirm();
        $newPlan.invoke();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C420@21557L32,420@21512L77:OmegaShell.kt#ekthvz");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1399560127, $changed, -1, "com.omegabot.ui.TasksTab.<anonymous>.<anonymous> (OmegaShell.kt:420)");
        }
        ImageVector add = AddKt.getAdd(Icons.Outlined.INSTANCE);
        $composer.startReplaceGroup(1083237700);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$haptics) | $composer.changed(this.$newPlan);
        final OmegaHaptics omegaHaptics = this.$haptics;
        final Function0<Unit> function0 = this.$newPlan;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$TasksTab$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaShellKt$TasksTab$1$1.invoke$lambda$1$lambda$0(omegaHaptics, function0);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        OmegaComponentsKt.m9137GlassCircleButtonhrj1xCI(add, "新计划", null, 0.0f, null, (Function0) it$iv, $composer, 48, 28);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
