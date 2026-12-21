package com.openminis.app.ui.chat.voice;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.openminis.app.ui.chat.voice.ComposableSingletons$InlineVoiceInputPanelKt$lambda-7$1, reason: invalid class name */
/* JADX INFO: compiled from: InlineVoiceInputPanel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ComposableSingletons$InlineVoiceInputPanelKt$lambda7$1 implements Function2<Composer, Integer, Unit> {
    public static final ComposableSingletons$InlineVoiceInputPanelKt$lambda7$1 INSTANCE = new ComposableSingletons$InlineVoiceInputPanelKt$lambda7$1();

    ComposableSingletons$InlineVoiceInputPanelKt$lambda7$1() {
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0() {
        VoiceSendGate.INSTANCE.discardCurrent();
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C828@40837L34,828@40816L145:InlineVoiceInputPanel.kt#ntidds");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2056296313, $changed, -1, "com.openminis.app.ui.chat.voice.ComposableSingletons$InlineVoiceInputPanelKt.lambda-7.<anonymous> (InlineVoiceInputPanel.kt:828)");
            }
            $composer.startReplaceGroup(793759845);
            ComposerKt.sourceInformation($composer, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.voice.ComposableSingletons$InlineVoiceInputPanelKt$lambda-7$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComposableSingletons$InlineVoiceInputPanelKt$lambda7$1.invoke$lambda$1$lambda$0();
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11025getLambda6$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }
}
