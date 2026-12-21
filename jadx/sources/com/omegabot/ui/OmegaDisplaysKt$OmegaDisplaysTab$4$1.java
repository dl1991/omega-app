package com.omegabot.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.openminis.app.offload.ShizukuManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OmegaDisplays.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaDisplaysKt$OmegaDisplaysTab$4$1", f = "OmegaDisplays.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
final class OmegaDisplaysKt$OmegaDisplaysTab$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<OmegaHelperLauncher.State> $helperState$delegate;
    final /* synthetic */ MutableState<Boolean> $shellUp$delegate;
    final /* synthetic */ State<ShizukuManager.Snapshot> $shizuku$delegate;
    final /* synthetic */ Function0<Unit> $startHelper;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OmegaDisplaysKt$OmegaDisplaysTab$4$1(Function0<Unit> function0, State<ShizukuManager.Snapshot> state, MutableState<Boolean> mutableState, State<? extends OmegaHelperLauncher.State> state2, Continuation<? super OmegaDisplaysKt$OmegaDisplaysTab$4$1> continuation) {
        super(2, continuation);
        this.$startHelper = function0;
        this.$shizuku$delegate = state;
        this.$shellUp$delegate = mutableState;
        this.$helperState$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaDisplaysKt$OmegaDisplaysTab$4$1(this.$startHelper, this.$shizuku$delegate, this.$shellUp$delegate, this.$helperState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaDisplaysKt$OmegaDisplaysTab$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (OmegaDisplaysKt.OmegaDisplaysTab$lambda$12(this.$shizuku$delegate).getState() == ShizukuManager.State.READY && !OmegaDisplaysKt.OmegaDisplaysTab$lambda$14(this.$shellUp$delegate) && Intrinsics.areEqual(OmegaDisplaysKt.OmegaDisplaysTab$lambda$23(this.$helperState$delegate), OmegaHelperLauncher.State.Idle.INSTANCE)) {
                    this.label = 1;
                    if (DelayKt.delay(600L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!OmegaDisplaysKt.OmegaDisplaysTab$lambda$14(this.$shellUp$delegate)) {
                        this.$startHelper.invoke();
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                if (!OmegaDisplaysKt.OmegaDisplaysTab$lambda$14(this.$shellUp$delegate)) {
                    this.$startHelper.invoke();
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
