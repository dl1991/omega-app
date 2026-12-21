package com.openminis.app.ui.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: IosBounceOverscrollEffect.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"rememberIosBounceOverscrollEffect", "Lcom/openminis/app/ui/components/IosBounceOverscrollEffect;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/components/IosBounceOverscrollEffect;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IosBounceOverscrollEffectKt {
    public static final IosBounceOverscrollEffect rememberIosBounceOverscrollEffect(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1859762154);
        ComposerKt.sourceInformation($composer, "C(rememberIosBounceOverscrollEffect)137@5908L24,138@5944L52:IosBounceOverscrollEffect.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1859762154, $changed, -1, "com.openminis.app.ui.components.rememberIosBounceOverscrollEffect (IosBounceOverscrollEffect.kt:136)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart($composer, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object it$iv$iv = $composer.rememberedValue();
        if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            it$iv$iv = value$iv$iv;
        }
        CoroutineScope scope = (CoroutineScope) it$iv$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.startReplaceGroup(-896351718);
        ComposerKt.sourceInformation($composer, "CC(remember):IosBounceOverscrollEffect.kt#9igjgp");
        boolean invalid$iv = $composer.changed(scope);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new IosBounceOverscrollEffect(scope, 0.0f, 2, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        IosBounceOverscrollEffect iosBounceOverscrollEffect = (IosBounceOverscrollEffect) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return iosBounceOverscrollEffect;
    }
}
