package com.openminis.app.sandbox;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ExecutionCoordinator.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator$execute$outcome$1$watcher$1", f = "ExecutionCoordinator.kt", i = {0}, l = {365}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class ExecutionCoordinator$execute$outcome$1$watcher$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $epoch;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ AtomicBoolean $spawned;
    final /* synthetic */ Deferred<GlobalShellThrottle.Outcome<ExecutionCoordinator.CommandResult>> $work;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ExecutionCoordinator$execute$outcome$1$watcher$1(AtomicBoolean atomicBoolean, String str, long j, Deferred<? extends GlobalShellThrottle.Outcome<ExecutionCoordinator.CommandResult>> deferred, Continuation<? super ExecutionCoordinator$execute$outcome$1$watcher$1> continuation) {
        super(2, continuation);
        this.$spawned = atomicBoolean;
        this.$sessionId = str;
        this.$epoch = j;
        this.$work = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ExecutionCoordinator$execute$outcome$1$watcher$1 executionCoordinator$execute$outcome$1$watcher$1 = new ExecutionCoordinator$execute$outcome$1$watcher$1(this.$spawned, this.$sessionId, this.$epoch, this.$work, continuation);
        executionCoordinator$execute$outcome$1$watcher$1.L$0 = obj;
        return executionCoordinator$execute$outcome$1$watcher$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExecutionCoordinator$execute$outcome$1$watcher$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$launch;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$launch = (CoroutineScope) this.L$0;
                break;
            case 1:
                $this$launch = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (CoroutineScopeKt.isActive($this$launch) && !this.$spawned.get()) {
            if (ExecutionCoordinator.INSTANCE.stoppedSince(this.$sessionId, this.$epoch) && !this.$spawned.get()) {
                this.$work.cancel((CancellationException) new ExecutionCoordinator.StoppedBeforeStart());
                return Unit.INSTANCE;
            }
            this.L$0 = $this$launch;
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
