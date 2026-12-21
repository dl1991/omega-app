package com.openminis.app.sandbox.offload;

import com.openminis.app.scheduled.ScheduledAgentRunner;
import com.openminis.app.scheduled.ScheduledTask;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ScheduledTaskOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.ScheduledTaskOffloadHandler$handleRun$sessionId$1", f = "ScheduledTaskOffloadHandler.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
final class ScheduledTaskOffloadHandler$handleRun$sessionId$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ ScheduledTask $task;
    int label;
    final /* synthetic */ ScheduledTaskOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScheduledTaskOffloadHandler$handleRun$sessionId$1(ScheduledTaskOffloadHandler scheduledTaskOffloadHandler, ScheduledTask scheduledTask, Continuation<? super ScheduledTaskOffloadHandler$handleRun$sessionId$1> continuation) {
        super(2, continuation);
        this.this$0 = scheduledTaskOffloadHandler;
        this.$task = scheduledTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScheduledTaskOffloadHandler$handleRun$sessionId$1(this.this$0, this.$task, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((ScheduledTaskOffloadHandler$handleRun$sessionId$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRun$default = ScheduledAgentRunner.run$default(ScheduledAgentRunner.INSTANCE, this.this$0.context, this.$task, false, false, this, 12, null);
                if (objRun$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objRun$default;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
