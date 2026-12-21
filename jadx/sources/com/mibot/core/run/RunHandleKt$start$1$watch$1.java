package com.mibot.core.run;

import com.mibot.core.agent.AgentLoop;
import com.mibot.core.agent.TaskState;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RunHandle.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.run.RunHandleKt$start$1$watch$1", f = "RunHandle.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
final class RunHandleKt$start$1$watch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableStateFlow<RunPhase> $phase;
    final /* synthetic */ AgentLoop $this_start;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunHandleKt$start$1$watch$1(AgentLoop agentLoop, MutableStateFlow<RunPhase> mutableStateFlow, Continuation<? super RunHandleKt$start$1$watch$1> continuation) {
        super(2, continuation);
        this.$this_start = agentLoop;
        this.$phase = mutableStateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunHandleKt$start$1$watch$1(this.$this_start, this.$phase, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RunHandleKt$start$1$watch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                StateFlow<TaskState> state = this.$this_start.getState();
                final MutableStateFlow<RunPhase> mutableStateFlow = this.$phase;
                final AgentLoop agentLoop = this.$this_start;
                this.label = 1;
                if (state.collect(new FlowCollector() { // from class: com.mibot.core.run.RunHandleKt$start$1$watch$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((TaskState) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(TaskState current, Continuation<? super Unit> continuation) {
                        RunPhase.WaitingUser waitingUser;
                        MutableStateFlow<RunPhase> mutableStateFlow2 = mutableStateFlow;
                        if (Intrinsics.areEqual(current, TaskState.Idle.INSTANCE)) {
                            waitingUser = RunPhase.Preparing.INSTANCE;
                        } else if (current instanceof TaskState.Running) {
                            waitingUser = RunPhase.Running.INSTANCE;
                        } else if ((current instanceof TaskState.WaitingInput) || (current instanceof TaskState.WaitingConfirmation) || (current instanceof TaskState.WaitingTakeover)) {
                            Delivery.Ask activeAsk = agentLoop.getActiveAsk();
                            waitingUser = new RunPhase.WaitingUser(activeAsk != null ? activeAsk.getAskId() : null);
                        } else if (current instanceof TaskState.Held) {
                            waitingUser = new RunPhase.Paused(((TaskState.Held) current).getReason().getCode());
                        } else {
                            if (!(current instanceof TaskState.Succeeded) && !(current instanceof TaskState.Failed) && !Intrinsics.areEqual(current, TaskState.Cancelled.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            waitingUser = RunPhase.Finishing.INSTANCE;
                        }
                        mutableStateFlow2.setValue(waitingUser);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }
}
