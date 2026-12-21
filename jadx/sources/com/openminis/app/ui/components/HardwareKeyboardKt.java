package com.openminis.app.ui.components;

import android.content.Context;
import android.content.res.Configuration;
import android.hardware.input.InputManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HardwareKeyboard.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003²\u0006\n\u0010\u0004\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2 = {"rememberHasHardwareKeyboard", "", "(Landroidx/compose/runtime/Composer;I)Z", "app_githubDebug", "attached"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HardwareKeyboardKt {
    public static final boolean rememberHasHardwareKeyboard(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-385526109);
        ComposerKt.sourceInformation($composer, "C(rememberHasHardwareKeyboard)101@4769L7,102@4820L7,103@4848L80,105@5063L78,105@5033L108,108@5172L670,108@5146L696:HardwareKeyboard.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-385526109, $changed, -1, "com.openminis.app.ui.components.rememberHasHardwareKeyboard (HardwareKeyboard.kt:100)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final Context context = (Context) objConsume;
        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = $composer.consume(localConfiguration);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final Configuration configuration = (Configuration) objConsume2;
        $composer.startReplaceGroup(1437487096);
        ComposerKt.sourceInformation($composer, "CC(remember):HardwareKeyboard.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(HardwareKeyboard.INSTANCE.isAttached(context, configuration)), null, 2, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        final MutableState attached$delegate = (MutableState) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(1437493974);
        ComposerKt.sourceInformation($composer, "CC(remember):HardwareKeyboard.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(context) | $composer.changedInstance(configuration);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = (Function2) new HardwareKeyboardKt$rememberHasHardwareKeyboard$1$1(context, configuration, attached$delegate, null);
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(configuration, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer, 0);
        $composer.startReplaceGroup(1437498054);
        ComposerKt.sourceInformation($composer, "CC(remember):HardwareKeyboard.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(context) | $composer.changedInstance(configuration);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.components.HardwareKeyboardKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HardwareKeyboardKt.rememberHasHardwareKeyboard$lambda$6$lambda$5(context, configuration, attached$delegate, (DisposableEffectScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        $composer.endReplaceGroup();
        EffectsKt.DisposableEffect(context, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv3, $composer, 0);
        boolean zRememberHasHardwareKeyboard$lambda$1 = rememberHasHardwareKeyboard$lambda$1(attached$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return zRememberHasHardwareKeyboard$lambda$1;
    }

    private static final boolean rememberHasHardwareKeyboard$lambda$1(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberHasHardwareKeyboard$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.openminis.app.ui.components.HardwareKeyboardKt$rememberHasHardwareKeyboard$2$1$listener$1] */
    public static final DisposableEffectResult rememberHasHardwareKeyboard$lambda$6$lambda$5(final Context $context, final Configuration $configuration, final MutableState $attached$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Object systemService = $context.getSystemService("input");
        final InputManager im = systemService instanceof InputManager ? (InputManager) systemService : null;
        final ?? r1 = new InputManager.InputDeviceListener() { // from class: com.openminis.app.ui.components.HardwareKeyboardKt$rememberHasHardwareKeyboard$2$1$listener$1
            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceAdded(int deviceId) {
                HardwareKeyboardKt.rememberHasHardwareKeyboard$lambda$2($attached$delegate, HardwareKeyboard.INSTANCE.isAttached($context, $configuration));
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceRemoved(int deviceId) {
                HardwareKeyboardKt.rememberHasHardwareKeyboard$lambda$2($attached$delegate, HardwareKeyboard.INSTANCE.isAttached($context, $configuration));
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceChanged(int deviceId) {
                HardwareKeyboardKt.rememberHasHardwareKeyboard$lambda$2($attached$delegate, HardwareKeyboard.INSTANCE.isAttached($context, $configuration));
            }
        };
        if (im != null) {
            im.registerInputDeviceListener((InputManager.InputDeviceListener) r1, null);
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.components.HardwareKeyboardKt$rememberHasHardwareKeyboard$lambda$6$lambda$5$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                if (im != null) {
                    im.unregisterInputDeviceListener(r1);
                }
            }
        };
    }
}
