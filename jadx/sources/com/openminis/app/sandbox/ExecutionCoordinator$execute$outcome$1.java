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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ExecutionCoordinator.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome;", "Lcom/openminis/app/sandbox/ExecutionCoordinator$CommandResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator$execute$outcome$1", f = "ExecutionCoordinator.kt", i = {0}, l = {368}, m = "invokeSuspend", n = {"watcher"}, s = {"L$0"})
final class ExecutionCoordinator$execute$outcome$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GlobalShellThrottle.Outcome<? extends ExecutionCoordinator.CommandResult>>, Object> {
    final /* synthetic */ String $command;
    final /* synthetic */ long $epoch;
    final /* synthetic */ String $fsSessionId;
    final /* synthetic */ Function1<String, Unit> $lineCallback;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ AtomicBoolean $spawned;
    final /* synthetic */ long $timeout;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ExecutionCoordinator$execute$outcome$1(String str, long j, String str2, long j2, Function1<? super String, Unit> function1, String str3, AtomicBoolean atomicBoolean, Continuation<? super ExecutionCoordinator$execute$outcome$1> continuation) {
        super(2, continuation);
        this.$sessionId = str;
        this.$epoch = j;
        this.$command = str2;
        this.$timeout = j2;
        this.$lineCallback = function1;
        this.$fsSessionId = str3;
        this.$spawned = atomicBoolean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ExecutionCoordinator$execute$outcome$1 executionCoordinator$execute$outcome$1 = new ExecutionCoordinator$execute$outcome$1(this.$sessionId, this.$epoch, this.$command, this.$timeout, this.$lineCallback, this.$fsSessionId, this.$spawned, continuation);
        executionCoordinator$execute$outcome$1.L$0 = obj;
        return executionCoordinator$execute$outcome$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super GlobalShellThrottle.Outcome<? extends ExecutionCoordinator.CommandResult>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super GlobalShellThrottle.Outcome<ExecutionCoordinator.CommandResult>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super GlobalShellThrottle.Outcome<ExecutionCoordinator.CommandResult>> continuation) {
        return ((ExecutionCoordinator$execute$outcome$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Job watcher;
        Job watcher2;
        Object $result2;
        Object $result3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                Deferred work = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new ExecutionCoordinator$execute$outcome$1$work$1(this.$sessionId, this.$epoch, this.$command, this.$timeout, this.$lineCallback, this.$fsSessionId, this.$spawned, null), 3, null);
                watcher = BuildersKt__Builders_commonKt.launch$default($this$coroutineScope, null, null, new ExecutionCoordinator$execute$outcome$1$watcher$1(this.$spawned, this.$sessionId, this.$epoch, work, null), 3, null);
                try {
                    this.L$0 = watcher;
                    this.label = 1;
                    Object objAwait = work.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = $result;
                    $result3 = objAwait;
                    try {
                        Object $result4 = (GlobalShellThrottle.Outcome) $result3;
                        Job.DefaultImpls.cancel$default(watcher, (CancellationException) null, 1, (Object) null);
                        return $result4;
                    } catch (Throwable th) {
                        th = th;
                        watcher2 = watcher;
                        Job.DefaultImpls.cancel$default(watcher2, (CancellationException) null, 1, (Object) null);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    watcher2 = watcher;
                    Job.DefaultImpls.cancel$default(watcher2, (CancellationException) null, 1, (Object) null);
                    throw th;
                }
            case 1:
                $result3 = $result;
                watcher2 = (Job) this.L$0;
                try {
                    ResultKt.throwOnFailure($result3);
                    watcher = watcher2;
                    $result2 = $result3;
                    Object $result5 = (GlobalShellThrottle.Outcome) $result3;
                    Job.DefaultImpls.cancel$default(watcher, (CancellationException) null, 1, (Object) null);
                    return $result5;
                } catch (Throwable th3) {
                    th = th3;
                    Job.DefaultImpls.cancel$default(watcher2, (CancellationException) null, 1, (Object) null);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
