package com.openminis.app.agent.jobs;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: AgentJobRegistry.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.agent.jobs.AgentJobRegistry$parentsWithAgentWork$1$1", f = "AgentJobRegistry.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
final class AgentJobRegistry$parentsWithAgentWork$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableStateFlow<Set<String>> $flow;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentJobRegistry$parentsWithAgentWork$1$1(MutableStateFlow<Set<String>> mutableStateFlow, Continuation<? super AgentJobRegistry$parentsWithAgentWork$1$1> continuation) {
        super(2, continuation);
        this.$flow = mutableStateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AgentJobRegistry$parentsWithAgentWork$1$1(this.$flow, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AgentJobRegistry$parentsWithAgentWork$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.jobs.AgentJobRegistry$parentsWithAgentWork$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "", "Lcom/openminis/app/agent/jobs/AgentJob;", "jobs", "<unused var>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.jobs.AgentJobRegistry$parentsWithAgentWork$1$1$1", f = "AgentJobRegistry.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<Map<String, ? extends AgentJob>, Integer, Continuation<? super Map<String, ? extends AgentJob>>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends AgentJob> map, Integer num, Continuation<? super Map<String, ? extends AgentJob>> continuation) {
            return invoke((Map<String, AgentJob>) map, num.intValue(), (Continuation<? super Map<String, AgentJob>>) continuation);
        }

        public final Object invoke(Map<String, AgentJob> map, int i, Continuation<? super Map<String, AgentJob>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = map;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Map jobs = (Map) this.L$0;
                    return jobs;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow flowCombine = FlowKt.combine(AgentJobRegistry._jobs, AgentJobRegistry.queueRevision, new AnonymousClass1(null));
                final MutableStateFlow<Set<String>> mutableStateFlow = this.$flow;
                this.label = 1;
                if (flowCombine.collect(new FlowCollector() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$parentsWithAgentWork$1$1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((Map<String, AgentJob>) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(Map<String, AgentJob> map, Continuation<? super Unit> continuation) {
                        mutableStateFlow.setValue(AgentJobRegistry.INSTANCE.computeParentsWithAgentWork(map));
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
        return Unit.INSTANCE;
    }
}
