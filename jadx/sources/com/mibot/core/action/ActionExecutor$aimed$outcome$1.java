package com.mibot.core.action;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ActionExecutor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/action/ActionOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.action.ActionExecutor$aimed$outcome$1", f = "ActionExecutor.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
final class ActionExecutor$aimed$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionOutcome>, Object> {
    final /* synthetic */ ActionExecutor.Step $step;
    int label;
    final /* synthetic */ ActionExecutor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActionExecutor$aimed$outcome$1(ActionExecutor actionExecutor, ActionExecutor.Step step, Continuation<? super ActionExecutor$aimed$outcome$1> continuation) {
        super(2, continuation);
        this.this$0 = actionExecutor;
        this.$step = step;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActionExecutor$aimed$outcome$1(this.this$0, this.$step, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionOutcome> continuation) {
        return ((ActionExecutor$aimed$outcome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRan = this.this$0.ran(this.$step, this);
                return objRan == coroutine_suspended ? coroutine_suspended : objRan;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
