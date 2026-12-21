package com.openminis.app.ui.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReopenOnResume.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"rememberReopenOnResume", "Lkotlin/Function0;", "", "onReopen", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "app_githubDebug", "pending", "", "latestOnReopen"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ReopenOnResumeKt {
    public static final Function0<Unit> rememberReopenOnResume(Function0<Unit> onReopen, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(onReopen, "onReopen");
        $composer.startReplaceGroup(1216894879);
        ComposerKt.sourceInformation($composer, "C(rememberReopenOnResume)28@1230L25,28@1213L42,29@1282L30,30@1378L7,31@1427L24,32@1480L1060,32@1456L1084,53@2552L31:ReopenOnResume.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1216894879, $changed, -1, "com.openminis.app.ui.components.rememberReopenOnResume (ReopenOnResume.kt:27)");
        }
        Object[] objArr = new Object[0];
        $composer.startReplaceGroup(-722433533);
        ComposerKt.sourceInformation($composer, "CC(remember):ReopenOnResume.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.components.ReopenOnResumeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReopenOnResumeKt.rememberReopenOnResume$lambda$1$lambda$0();
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        final MutableState pending$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv, $composer, 48);
        final State latestOnReopen$delegate = SnapshotStateKt.rememberUpdatedState(onReopen, $composer, $changed & 14);
        ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localLifecycleOwner);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final LifecycleOwner owner = (LifecycleOwner) objConsume;
        ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart($composer, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object it$iv$iv = $composer.rememberedValue();
        if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            it$iv$iv = value$iv$iv;
        }
        final CoroutineScope scope = (CoroutineScope) it$iv$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.startReplaceGroup(-722424498);
        ComposerKt.sourceInformation($composer, "CC(remember):ReopenOnResume.kt#9igjgp");
        boolean invalid$iv = $composer.changed(pending$delegate) | $composer.changedInstance(scope) | $composer.changed(latestOnReopen$delegate) | $composer.changedInstance(owner);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.components.ReopenOnResumeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReopenOnResumeKt.rememberReopenOnResume$lambda$8$lambda$7(owner, scope, pending$delegate, latestOnReopen$delegate, (DisposableEffectScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        EffectsKt.DisposableEffect(owner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv2, $composer, 0);
        $composer.startReplaceGroup(-722391223);
        ComposerKt.sourceInformation($composer, "CC(remember):ReopenOnResume.kt#9igjgp");
        Object it$iv3 = $composer.rememberedValue();
        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.components.ReopenOnResumeKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReopenOnResumeKt.rememberReopenOnResume$lambda$10$lambda$9(pending$delegate);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        Function0<Unit> function0 = (Function0) it$iv3;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState rememberReopenOnResume$lambda$1$lambda$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean rememberReopenOnResume$lambda$2(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void rememberReopenOnResume$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> rememberReopenOnResume$lambda$4(State<? extends Function0<Unit>> state) {
        Object thisObj$iv = state.getValue();
        return (Function0) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberReopenOnResume$lambda$8$lambda$7(final LifecycleOwner $owner, final CoroutineScope $scope, final MutableState $pending$delegate, final State $latestOnReopen$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.openminis.app.ui.components.ReopenOnResumeKt$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ReopenOnResumeKt.rememberReopenOnResume$lambda$8$lambda$7$lambda$5($scope, $pending$delegate, $latestOnReopen$delegate, lifecycleOwner, event);
            }
        };
        $owner.getLifecycleRegistry().addObserver(observer);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.components.ReopenOnResumeKt$rememberReopenOnResume$lambda$8$lambda$7$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $owner.getLifecycleRegistry().removeObserver(observer);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberReopenOnResume$lambda$8$lambda$7$lambda$5(CoroutineScope $scope, MutableState $pending$delegate, State $latestOnReopen$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME && rememberReopenOnResume$lambda$2($pending$delegate)) {
            rememberReopenOnResume$lambda$3($pending$delegate, false);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new ReopenOnResumeKt$rememberReopenOnResume$1$1$observer$1$1($latestOnReopen$delegate, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberReopenOnResume$lambda$10$lambda$9(MutableState $pending$delegate) {
        rememberReopenOnResume$lambda$3($pending$delegate, true);
        return Unit.INSTANCE;
    }
}
