package com.openminis.app.ui.settings;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.openminis.app.ui.settings.ComposableSingletons$NetworkSettingsScreenKt$lambda-2$1, reason: invalid class name */
/* JADX INFO: compiled from: NetworkSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ComposableSingletons$NetworkSettingsScreenKt$lambda2$1 implements Function2<Composer, Integer, Unit> {
    public static final ComposableSingletons$NetworkSettingsScreenKt$lambda2$1 INSTANCE = new ComposableSingletons$NetworkSettingsScreenKt$lambda2$1();

    ComposableSingletons$NetworkSettingsScreenKt$lambda2$1() {
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0() {
        NetworkHub.INSTANCE.resume();
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C189@9231L23,189@9205L158:NetworkSettingsScreen.kt#jsbuih");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-556098337, $changed, -1, "com.openminis.app.ui.settings.ComposableSingletons$NetworkSettingsScreenKt.lambda-2.<anonymous> (NetworkSettingsScreen.kt:189)");
            }
            $composer.startReplaceGroup(1096725298);
            ComposerKt.sourceInformation($composer, "CC(remember):NetworkSettingsScreen.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ComposableSingletons$NetworkSettingsScreenKt$lambda-2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComposableSingletons$NetworkSettingsScreenKt$lambda2$1.invoke$lambda$1$lambda$0();
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$NetworkSettingsScreenKt.INSTANCE.m12026getLambda1$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }
}
