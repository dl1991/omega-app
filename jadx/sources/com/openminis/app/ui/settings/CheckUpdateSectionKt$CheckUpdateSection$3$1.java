package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.openminis.app.data.UpdateChecker;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CheckUpdateSection.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$3$1", f = "CheckUpdateSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CheckUpdateSectionKt$CheckUpdateSection$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $awaitingInstallPerm$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $downloadError$delegate;
    final /* synthetic */ MutableState<Float> $downloadProgress$delegate;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ MutableState<UpdateChecker.CheckResult.UpdateAvailable> $update$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckUpdateSectionKt$CheckUpdateSection$3$1(LifecycleOwner lifecycleOwner, Context context, MutableState<Boolean> mutableState, MutableState<UpdateChecker.CheckResult.UpdateAvailable> mutableState2, MutableState<Float> mutableState3, MutableState<String> mutableState4, Continuation<? super CheckUpdateSectionKt$CheckUpdateSection$3$1> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$context = context;
        this.$awaitingInstallPerm$delegate = mutableState;
        this.$update$delegate = mutableState2;
        this.$downloadProgress$delegate = mutableState3;
        this.$downloadError$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckUpdateSectionKt$CheckUpdateSection$3$1(this.$lifecycleOwner, this.$context, this.$awaitingInstallPerm$delegate, this.$update$delegate, this.$downloadProgress$delegate, this.$downloadError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CheckUpdateSectionKt$CheckUpdateSection$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                final Context context = this.$context;
                final MutableState<Boolean> mutableState = this.$awaitingInstallPerm$delegate;
                final MutableState<UpdateChecker.CheckResult.UpdateAvailable> mutableState2 = this.$update$delegate;
                final MutableState<Float> mutableState3 = this.$downloadProgress$delegate;
                final MutableState<String> mutableState4 = this.$downloadError$delegate;
                LifecycleEventObserver observer = new LifecycleEventObserver() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$CheckUpdateSection$3$1$$ExternalSyntheticLambda0
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        CheckUpdateSectionKt$CheckUpdateSection$3$1.invokeSuspend$lambda$0(context, mutableState, mutableState2, mutableState3, mutableState4, lifecycleOwner, event);
                    }
                };
                this.$lifecycleOwner.getLifecycle().addObserver(observer);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(Context $context, MutableState $awaitingInstallPerm$delegate, MutableState $update$delegate, MutableState $downloadProgress$delegate, MutableState $downloadError$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME && UpdateChecker.INSTANCE.canInstall($context)) {
            CheckUpdateSectionKt.CheckUpdateSection$lambda$31($awaitingInstallPerm$delegate, false);
            File pendingFile = UpdateChecker.INSTANCE.resumablePendingFile($context);
            if (pendingFile == null) {
                return;
            }
            boolean launched = UpdateChecker.INSTANCE.installApk($context, pendingFile);
            if (!launched) {
                return;
            }
            $update$delegate.setValue(null);
            $downloadProgress$delegate.setValue(null);
            $downloadError$delegate.setValue(null);
        }
    }
}
