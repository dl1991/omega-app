package com.openminis.app.ui.sandbox;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RootfsManagementScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class RootfsManagementScreenKt$RootfsManagementScreen$4$1$5$2$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ float $p;

    RootfsManagementScreenKt$RootfsManagementScreen$4$1$5$2$1(float f) {
        this.$p = f;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C261@12251L5,260@12179L184:RootfsManagementScreen.kt#ov3rmr");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1840680531, $changed, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:260)");
            }
            $composer.startReplaceGroup(-2093294263);
            ComposerKt.sourceInformation($composer, "CC(remember):RootfsManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$p);
            final float f = this.$p;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$5$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(RootfsManagementScreenKt$RootfsManagementScreen$4$1$5$2$1.invoke$lambda$1$lambda$0(f));
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ProgressIndicatorKt.m2903LinearProgressIndicatorGJbTh5U((Function0) it$iv, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, $composer, 48, ConfigOffloadHandler.EXIT_TIMEOUT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invoke$lambda$1$lambda$0(float $p) {
        return $p;
    }
}
