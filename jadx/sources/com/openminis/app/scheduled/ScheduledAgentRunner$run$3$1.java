package com.openminis.app.scheduled;

import android.content.Context;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ScheduledAgentRunner.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.scheduled.ScheduledAgentRunner$run$3$1", f = "ScheduledAgentRunner.kt", i = {}, l = {153, 154}, m = "invokeSuspend", n = {}, s = {})
final class ScheduledAgentRunner$run$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $parentSid;
    final /* synthetic */ AgentJobRegistry $registry;
    final /* synthetic */ boolean $scheduledFire;
    final /* synthetic */ ScheduledTask $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScheduledAgentRunner$run$3$1(AgentJobRegistry agentJobRegistry, String str, Context context, ScheduledTask scheduledTask, boolean z, Continuation<? super ScheduledAgentRunner$run$3$1> continuation) {
        super(2, continuation);
        this.$registry = agentJobRegistry;
        this.$parentSid = str;
        this.$context = context;
        this.$task = scheduledTask;
        this.$scheduledFire = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScheduledAgentRunner$run$3$1(this.$registry, this.$parentSid, this.$context, this.$task, this.$scheduledFire, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScheduledAgentRunner$run$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objAwaitChildSlot = this.$registry.awaitChildSlot(this.$parentSid, 1800000L, this);
                if (objAwaitChildSlot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objAwaitChildSlot;
                if (((Boolean) $result).booleanValue()) {
                    this.label = 2;
                    if (ScheduledAgentRunner.INSTANCE.run(this.$context, this.$task, false, this.$scheduledFire, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = $result;
                } else {
                    AppLogger.INSTANCE.warning("ScheduledAgentRunner", "task " + this.$task.getId() + ": no sub agent slot freed in 30 min for parent " + StringsKt.take(this.$parentSid, 8) + " — fire skipped, cap not exceeded");
                    Unit unit = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                if (((Boolean) $result).booleanValue()) {
                    this.label = 2;
                    if (ScheduledAgentRunner.INSTANCE.run(this.$context, this.$task, false, this.$scheduledFire, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = $result;
                } else {
                    AppLogger.INSTANCE.warning("ScheduledAgentRunner", "task " + this.$task.getId() + ": no sub agent slot freed in 30 min for parent " + StringsKt.take(this.$parentSid, 8) + " — fire skipped, cap not exceeded");
                    Unit unit2 = Unit.INSTANCE;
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
