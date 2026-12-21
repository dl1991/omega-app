package com.openminis.app.ui.settings;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.openminis.app.power.PowerOptimizationManager;
import com.openminis.app.service.DynamicIslandSupport;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BackgroundSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$1$1", f = "BackgroundSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BackgroundSettingsScreenKt$BackgroundSettingsScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $canDrawOverlays$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $dynamicIslandCapable$delegate;
    final /* synthetic */ MutableState<Boolean> $ignoringOptimizations$delegate;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackgroundSettingsScreenKt$BackgroundSettingsScreen$1$1(LifecycleOwner lifecycleOwner, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super BackgroundSettingsScreenKt$BackgroundSettingsScreen$1$1> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$context = context;
        this.$ignoringOptimizations$delegate = mutableState;
        this.$canDrawOverlays$delegate = mutableState2;
        this.$dynamicIslandCapable$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackgroundSettingsScreenKt$BackgroundSettingsScreen$1$1(this.$lifecycleOwner, this.$context, this.$ignoringOptimizations$delegate, this.$canDrawOverlays$delegate, this.$dynamicIslandCapable$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackgroundSettingsScreenKt$BackgroundSettingsScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                final Context context = this.$context;
                final MutableState<Boolean> mutableState = this.$ignoringOptimizations$delegate;
                final MutableState<Boolean> mutableState2 = this.$canDrawOverlays$delegate;
                final MutableState<Boolean> mutableState3 = this.$dynamicIslandCapable$delegate;
                LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.openminis.app.ui.settings.BackgroundSettingsScreenKt$BackgroundSettingsScreen$1$1$$ExternalSyntheticLambda0
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        BackgroundSettingsScreenKt$BackgroundSettingsScreen$1$1.invokeSuspend$lambda$0(context, mutableState, mutableState2, mutableState3, lifecycleOwner, event);
                    }
                };
                this.$lifecycleOwner.getLifecycle().addObserver(observer);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(Context $context, MutableState $ignoringOptimizations$delegate, MutableState $canDrawOverlays$delegate, MutableState $dynamicIslandCapable$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$6($ignoringOptimizations$delegate, PowerOptimizationManager.INSTANCE.isIgnoringBatteryOptimizations($context));
            BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$9($canDrawOverlays$delegate, Settings.canDrawOverlays($context));
            DynamicIslandSupport.INSTANCE.invalidateCapabilityCache();
            BackgroundSettingsScreenKt.BackgroundSettingsScreen$lambda$12($dynamicIslandCapable$delegate, DynamicIslandSupport.INSTANCE.isDynamicIslandCapable($context));
        }
    }
}
