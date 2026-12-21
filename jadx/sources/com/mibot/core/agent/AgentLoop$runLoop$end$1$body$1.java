package com.mibot.core.agent;

import com.mibot.core.run.RunInbox;
import com.openminis.app.ui.chat.SessionEnteringDots;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/agent/TaskState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.AgentLoop$runLoop$end$1$body$1", f = "AgentLoop.kt", i = {}, l = {SessionEnteringDots.EXIT_MS}, m = "invokeSuspend", n = {}, s = {})
final class AgentLoop$runLoop$end$1$body$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TaskState>, Object> {
    final /* synthetic */ RunInbox $inbox;
    final /* synthetic */ List<Turn> $priorTurns;
    final /* synthetic */ String $task;
    int label;
    final /* synthetic */ AgentLoop this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$runLoop$end$1$body$1(AgentLoop agentLoop, String str, List<Turn> list, RunInbox runInbox, Continuation<? super AgentLoop$runLoop$end$1$body$1> continuation) {
        super(2, continuation);
        this.this$0 = agentLoop;
        this.$task = str;
        this.$priorTurns = list;
        this.$inbox = runInbox;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AgentLoop$runLoop$end$1$body$1(this.this$0, this.$task, this.$priorTurns, this.$inbox, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TaskState> continuation) {
        return ((AgentLoop$runLoop$end$1$body$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objLoop = this.this$0.loop(this.$task, this.$priorTurns, this.$inbox, this);
                return objLoop == coroutine_suspended ? coroutine_suspended : objLoop;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
