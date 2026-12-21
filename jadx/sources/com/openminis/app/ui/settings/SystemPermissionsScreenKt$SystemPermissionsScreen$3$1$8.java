package com.openminis.app.ui.settings;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SystemPermissionsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$8 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $showClearCorrectionConfirm$delegate;

    SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$8(MutableState<Boolean> mutableState) {
        this.$showClearCorrectionConfirm$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $showClearCorrectionConfirm$delegate) {
        SystemPermissionsScreenKt.AnonymousClass3.invoke$lambda$8$lambda$5($showClearCorrectionConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C356@18898L38,356@18872L185:SystemPermissionsScreen.kt#jsbuih");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1707446390, $changed, -1, "com.openminis.app.ui.settings.SystemPermissionsScreen.<anonymous>.<anonymous>.<anonymous> (SystemPermissionsScreen.kt:356)");
        }
        $composer.startReplaceGroup(-1963835203);
        ComposerKt.sourceInformation($composer, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
        final MutableState<Boolean> mutableState = this.$showClearCorrectionConfirm$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$8$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$8.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SystemPermissionsScreenKt.INSTANCE.m12173getLambda4$app_githubDebug(), $composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
