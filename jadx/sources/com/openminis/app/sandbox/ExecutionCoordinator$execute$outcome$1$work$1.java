package com.openminis.app.sandbox;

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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ExecutionCoordinator.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/sandbox/GlobalShellThrottle$Outcome;", "Lcom/openminis/app/sandbox/ExecutionCoordinator$CommandResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator$execute$outcome$1$work$1", f = "ExecutionCoordinator.kt", i = {}, l = {341}, m = "invokeSuspend", n = {}, s = {})
final class ExecutionCoordinator$execute$outcome$1$work$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GlobalShellThrottle.Outcome<? extends ExecutionCoordinator.CommandResult>>, Object> {
    final /* synthetic */ String $command;
    final /* synthetic */ long $epoch;
    final /* synthetic */ String $fsSessionId;
    final /* synthetic */ Function1<String, Unit> $lineCallback;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ AtomicBoolean $spawned;
    final /* synthetic */ long $timeout;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ExecutionCoordinator$execute$outcome$1$work$1(String str, long j, String str2, long j2, Function1<? super String, Unit> function1, String str3, AtomicBoolean atomicBoolean, Continuation<? super ExecutionCoordinator$execute$outcome$1$work$1> continuation) {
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
        return new ExecutionCoordinator$execute$outcome$1$work$1(this.$sessionId, this.$epoch, this.$command, this.$timeout, this.$lineCallback, this.$fsSessionId, this.$spawned, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super GlobalShellThrottle.Outcome<? extends ExecutionCoordinator.CommandResult>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super GlobalShellThrottle.Outcome<ExecutionCoordinator.CommandResult>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super GlobalShellThrottle.Outcome<ExecutionCoordinator.CommandResult>> continuation) {
        return ((ExecutionCoordinator$execute$outcome$1$work$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRun$default = GlobalShellThrottle.run$default(GlobalShellThrottle.INSTANCE, this.$sessionId, 0L, new AnonymousClass1(ExecutionCoordinator.INSTANCE), new AnonymousClass2(this.$sessionId, this.$epoch, this.$command, this.$timeout, this.$lineCallback, this.$fsSessionId, this.$spawned, null), this, 2, null);
                return objRun$default == coroutine_suspended ? coroutine_suspended : objRun$default;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ExecutionCoordinator$execute$outcome$1$work$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ExecutionCoordinator.CommandResult, Boolean> {
        AnonymousClass1(Object obj) {
            super(1, obj, ExecutionCoordinator.class, "isStartFailure", "isStartFailure$app_githubDebug(Lcom/openminis/app/sandbox/ExecutionCoordinator$CommandResult;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(ExecutionCoordinator.CommandResult p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(((ExecutionCoordinator) this.receiver).isStartFailure$app_githubDebug(p0));
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.ExecutionCoordinator$execute$outcome$1$work$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExecutionCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/sandbox/ExecutionCoordinator$CommandResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.ExecutionCoordinator$execute$outcome$1$work$1$2", f = "ExecutionCoordinator.kt", i = {}, l = {348, 351}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ExecutionCoordinator.CommandResult>, Object> {
        final /* synthetic */ String $command;
        final /* synthetic */ long $epoch;
        final /* synthetic */ String $fsSessionId;
        final /* synthetic */ Function1<String, Unit> $lineCallback;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ AtomicBoolean $spawned;
        final /* synthetic */ long $timeout;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, long j, String str2, long j2, Function1<? super String, Unit> function1, String str3, AtomicBoolean atomicBoolean, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$sessionId = str;
            this.$epoch = j;
            this.$command = str2;
            this.$timeout = j2;
            this.$lineCallback = function1;
            this.$fsSessionId = str3;
            this.$spawned = atomicBoolean;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$sessionId, this.$epoch, this.$command, this.$timeout, this.$lineCallback, this.$fsSessionId, this.$spawned, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ExecutionCoordinator.CommandResult> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object $result;
            Object $result2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (ExecutionCoordinator.INSTANCE.stoppedSince(this.$sessionId, this.$epoch)) {
                        return new ExecutionCoordinator.CommandResult(ExecutionCoordinator.NOT_STARTED_OUTPUT, 130, 0L, null, 8, null);
                    }
                    if (ExecutionCoordinator.INSTANCE.getExecutionStrategy$app_githubDebug() == ShellExecutionStrategy.FRESH_PROCESS) {
                        this.label = 1;
                        Object objExecuteFresh = ExecutionCoordinator.INSTANCE.executeFresh(this.$sessionId, this.$command, this.$timeout, this.$lineCallback, this.$fsSessionId, this.$epoch, this.$spawned, this);
                        if (objExecuteFresh == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = objExecuteFresh;
                        return (ExecutionCoordinator.CommandResult) $result2;
                    }
                    this.$spawned.set(true);
                    this.label = 2;
                    Object objExecuteWarm = ExecutionCoordinator.INSTANCE.executeWarm(this.$sessionId, this.$command, this.$timeout, this.$lineCallback, this.$fsSessionId, this);
                    if (objExecuteWarm == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objExecuteWarm;
                    return (ExecutionCoordinator.CommandResult) $result;
                case 1:
                    $result2 = obj;
                    ResultKt.throwOnFailure($result2);
                    return (ExecutionCoordinator.CommandResult) $result2;
                case 2:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    return (ExecutionCoordinator.CommandResult) $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
