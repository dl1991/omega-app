package com.mibot.core.selfcheck;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SelfCheckRunner.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/selfcheck/CheckOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.selfcheck.SelfCheckRunner$step$outcome$1", f = "SelfCheckRunner.kt", i = {}, l = {70, 70}, m = "invokeSuspend", n = {}, s = {})
final class SelfCheckRunner$step$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CheckOutcome>, Object> {
    final /* synthetic */ SelfCheck $c;
    int label;
    final /* synthetic */ SelfCheckRunner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelfCheckRunner$step$outcome$1(SelfCheck selfCheck, SelfCheckRunner selfCheckRunner, Continuation<? super SelfCheckRunner$step$outcome$1> continuation) {
        super(2, continuation);
        this.$c = selfCheck;
        this.this$0 = selfCheckRunner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelfCheckRunner$step$outcome$1(this.$c, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CheckOutcome> continuation) {
        return ((SelfCheckRunner$step$outcome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objCheck;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$c == SelfCheck.DEVICE) {
                    this.label = 1;
                    objCheck = this.this$0.device(this);
                    if (objCheck == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.label = 2;
                    objCheck = this.this$0.port.check(this.$c, this);
                    if (objCheck == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                $result = objCheck;
            case 1:
            case 2:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (CheckOutcome) $result;
    }
}
