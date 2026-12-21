package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SystemResourceMonitor.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002"}, d2 = {"rememberSystemResourceMonitor", "Lcom/openminis/app/ui/chat/SystemResourceMonitor;", "active", "", "(ZLandroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/chat/SystemResourceMonitor;", "app_githubDebug", "tick", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SystemResourceMonitorKt {
    /* JADX WARN: Code duplicated, block: B:21:0x00bc  */
    public static final SystemResourceMonitor rememberSystemResourceMonitor(boolean active, Composer $composer, int $changed) {
        boolean z;
        $composer.startReplaceGroup(-914179714);
        ComposerKt.sourceInformation($composer, "C(rememberSystemResourceMonitor)263@12052L7,264@12078L36,265@12131L30,266@12189L733,266@12166L756:SystemResourceMonitor.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-914179714, $changed, -1, "com.openminis.app.ui.chat.rememberSystemResourceMonitor (SystemResourceMonitor.kt:262)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        $composer.startReplaceGroup(116805794);
        ComposerKt.sourceInformation($composer, "CC(remember):SystemResourceMonitor.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new SystemResourceMonitor();
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        SystemResourceMonitor monitor = (SystemResourceMonitor) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(116807484);
        ComposerKt.sourceInformation($composer, "CC(remember):SystemResourceMonitor.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        MutableState tick$delegate = (MutableState) it$iv2;
        $composer.endReplaceGroup();
        Boolean boolValueOf = Boolean.valueOf(active);
        $composer.startReplaceGroup(116810043);
        ComposerKt.sourceInformation($composer, "CC(remember):SystemResourceMonitor.kt#9igjgp");
        if ((($changed & 14) ^ 6) <= 4 || !$composer.changed(active)) {
            z = ($changed & 6) == 4;
        }
        boolean invalid$iv = z | $composer.changedInstance(monitor) | $composer.changedInstance(context);
        Object value$iv3 = $composer.rememberedValue();
        if (invalid$iv || value$iv3 == Composer.INSTANCE.getEmpty()) {
            value$iv3 = new SystemResourceMonitorKt$rememberSystemResourceMonitor$1$1(active, monitor, context, tick$delegate, null);
            $composer.updateRememberedValue(value$iv3);
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3, $composer, $changed & 14);
        rememberSystemResourceMonitor$lambda$2(tick$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return monitor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int rememberSystemResourceMonitor$lambda$2(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberSystemResourceMonitor$lambda$3(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }
}
