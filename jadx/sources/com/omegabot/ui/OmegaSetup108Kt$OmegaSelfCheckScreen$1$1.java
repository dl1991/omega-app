package com.omegabot.ui;

import android.content.Context;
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
@DebugMetadata(c = "com.omegabot.ui.OmegaSetup108Kt$OmegaSelfCheckScreen$1$1", f = "OmegaSetup108.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
final class OmegaSetup108Kt$OmegaSelfCheckScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaSetup108Kt$OmegaSelfCheckScreen$1$1(Context context, Continuation<? super OmegaSetup108Kt$OmegaSelfCheckScreen$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaSetup108Kt$OmegaSelfCheckScreen$1$1(this.$ctx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaSetup108Kt$OmegaSelfCheckScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:17:0x0058 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (OmegaSelfCheck.INSTANCE.getLast().getValue() != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    OmegaSelfCheck.Report value = OmegaSelfCheck.INSTANCE.getLast().getValue();
                    if (jCurrentTimeMillis - (value != null ? value.getAt() : 0L) > 60000) {
                        this.label = 1;
                        if (OmegaSelfCheck.run$default(OmegaSelfCheck.INSTANCE, this.$ctx, false, this, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    this.label = 1;
                    if (OmegaSelfCheck.run$default(OmegaSelfCheck.INSTANCE, this.$ctx, false, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
