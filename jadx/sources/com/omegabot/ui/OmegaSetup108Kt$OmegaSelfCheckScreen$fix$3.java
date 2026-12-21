package com.omegabot.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.omegabot.core.OmegaSelfCheck;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaSetup108.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaSetup108Kt$OmegaSelfCheckScreen$fix$3", f = "OmegaSetup108.kt", i = {}, l = {92, 95}, m = "invokeSuspend", n = {}, s = {})
final class OmegaSetup108Kt$OmegaSelfCheckScreen$fix$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $busyAction$delegate;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ OmegaSelfCheck.Fix $f;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaSetup108Kt$OmegaSelfCheckScreen$fix$3(Context context, OmegaSelfCheck.Fix fix, MutableState<String> mutableState, Continuation<? super OmegaSetup108Kt$OmegaSelfCheckScreen$fix$3> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$f = fix;
        this.$busyAction$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaSetup108Kt$OmegaSelfCheckScreen$fix$3(this.$ctx, this.$f, this.$busyAction$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaSetup108Kt$OmegaSelfCheckScreen$fix$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRunAction = OmegaSelfCheck.INSTANCE.runAction(this.$ctx, this.$f.getAction(), this);
                if (objRunAction == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRunAction;
                String msg = (String) $result;
                this.$busyAction$delegate.setValue(null);
                OmegaSetup108Kt.toast(this.$ctx, msg);
                this.label = 2;
                if (OmegaSelfCheck.INSTANCE.run(this.$ctx, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                String msg2 = (String) $result;
                this.$busyAction$delegate.setValue(null);
                OmegaSetup108Kt.toast(this.$ctx, msg2);
                this.label = 2;
                if (OmegaSelfCheck.INSTANCE.run(this.$ctx, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
