package com.openminis.app.ui.settings;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.openminis.app.config.confirm.ConfigConfirmationGate;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.openminis.app.ui.settings.ComposableSingletons$ConfigConfirmDialogKt$lambda-2$1, reason: invalid class name */
/* JADX INFO: compiled from: ConfigConfirmDialog.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ComposableSingletons$ConfigConfirmDialogKt$lambda2$1 implements Function2<Composer, Integer, Unit> {
    public static final ComposableSingletons$ConfigConfirmDialogKt$lambda2$1 INSTANCE = new ComposableSingletons$ConfigConfirmDialogKt$lambda2$1();

    ComposableSingletons$ConfigConfirmDialogKt$lambda2$1() {
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0() {
        ConfigConfirmationGate.INSTANCE.userReject();
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C165@7493L39,165@7467L151:ConfigConfirmDialog.kt#jsbuih");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1075806760, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$ConfigConfirmDialogKt.lambda-2.<anonymous> (ConfigConfirmDialog.kt:165)");
            }
            $composer.startReplaceGroup(-1232543655);
            ComposerKt.sourceInformation($composer, "CC(remember):ConfigConfirmDialog.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ComposableSingletons$ConfigConfirmDialogKt$lambda-2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComposableSingletons$ConfigConfirmDialogKt$lambda2$1.invoke$lambda$1$lambda$0();
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ConfigConfirmDialogKt.INSTANCE.m11896getLambda1$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }
}
