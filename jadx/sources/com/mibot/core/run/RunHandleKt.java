package com.mibot.core.run;

import com.mibot.core.agent.AgentLoop;
import com.mibot.core.agent.TaskState;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RunHandle.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"start", "Lcom/mibot/core/run/RunHandle;", "Lcom/mibot/core/agent/AgentLoop;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "spec", "Lcom/mibot/core/run/RunSpec;", "core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunHandleKt {
    public static final RunHandle start(AgentLoop $this$start, CoroutineScope scope, RunSpec spec) {
        Intrinsics.checkNotNullParameter($this$start, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(spec, "spec");
        RunInbox inbox = new RunInbox();
        MutableStateFlow phase = StateFlowKt.MutableStateFlow(RunPhase.Queued.INSTANCE);
        CompletableDeferred done = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
        RunHandle handle = new RunHandle(spec, inbox, $this$start.getEvents(), phase, done);
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(phase, done, $this$start, spec, inbox, null), 3, (Object) null);
        return handle;
    }

    /* JADX INFO: renamed from: com.mibot.core.run.RunHandleKt$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunHandle.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.run.RunHandleKt$start$1", f = "RunHandle.kt", i = {0}, l = {51}, m = "invokeSuspend", n = {"watch"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<TaskState> $done;
        final /* synthetic */ RunInbox $inbox;
        final /* synthetic */ MutableStateFlow<RunPhase> $phase;
        final /* synthetic */ RunSpec $spec;
        final /* synthetic */ AgentLoop $this_start;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MutableStateFlow<RunPhase> mutableStateFlow, CompletableDeferred<TaskState> completableDeferred, AgentLoop agentLoop, RunSpec runSpec, RunInbox runInbox, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$phase = mutableStateFlow;
            this.$done = completableDeferred;
            this.$this_start = agentLoop;
            this.$spec = runSpec;
            this.$inbox = runInbox;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$phase, this.$done, this.$this_start, this.$spec, this.$inbox, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0088  */
        /* JADX WARN: Code duplicated, block: B:32:0x00bc A[PHI: r12
          0x00bc: PHI (r12v3 '$result' java.lang.Object) = (r12v2 '$result' java.lang.Object), (r12v5 '$result' java.lang.Object) binds: [B:31:0x00ba, B:41:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:38:0x00cf A[Catch: all -> 0x0103, TryCatch #2 {all -> 0x0103, blocks: (B:29:0x009f, B:36:0x00c7, B:38:0x00cf, B:39:0x00de), top: B:50:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00de A[Catch: all -> 0x0103, TRY_LEAVE, TryCatch #2 {all -> 0x0103, blocks: (B:29:0x009f, B:36:0x00c7, B:38:0x00cf, B:39:0x00de), top: B:50:0x0008 }] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.Job] */
        public final Object invokeSuspend(Object $result) {
            Job watch;
            Job watch2;
            CompletableDeferred<TaskState> completableDeferred;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                switch (r1) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                        this.$phase.setValue(RunPhase.Preparing.INSTANCE);
                        watch = BuildersKt.launch$default($this$launch, (CoroutineContext) null, (CoroutineStart) null, new RunHandleKt$start$1$watch$1(this.$this_start, this.$phase, null), 3, (Object) null);
                        try {
                            this.$phase.setValue(RunPhase.Running.INSTANCE);
                            completableDeferred = this.$done;
                            this.L$0 = watch;
                            this.L$1 = completableDeferred;
                            this.label = 1;
                            Object objRun = this.$this_start.run(this.$spec, this.$inbox, (Continuation) this);
                            if (objRun == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objRun;
                            try {
                                completableDeferred.complete($result);
                                this.$phase.setValue(RunPhase.Finishing.INSTANCE);
                                Job.DefaultImpls.cancel$default(watch, (CancellationException) null, 1, (Object) null);
                                if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                                    this.$phase.setValue(RunPhase.Ended.INSTANCE);
                                }
                            } catch (CancellationException e) {
                                watch2 = watch;
                                e = e;
                                $result = $result;
                                if (this.$inbox.getStopRequested()) {
                                    this.$done.complete(TaskState.Cancelled.INSTANCE);
                                    this.$phase.setValue(RunPhase.Finishing.INSTANCE);
                                } else {
                                    this.$done.completeExceptionally(e);
                                    this.$phase.setValue(RunPhase.Interrupted.INSTANCE);
                                }
                                Job.DefaultImpls.cancel$default(watch2, (CancellationException) null, 1, (Object) null);
                                if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                                    this.$phase.setValue(RunPhase.Ended.INSTANCE);
                                }
                            } catch (Throwable th) {
                                watch2 = watch;
                                e = th;
                                $result = $result;
                                this.$done.completeExceptionally(e);
                                this.$phase.setValue(RunPhase.Interrupted.INSTANCE);
                                Job.DefaultImpls.cancel$default(watch2, (CancellationException) null, 1, (Object) null);
                                if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                                    this.$phase.setValue(RunPhase.Ended.INSTANCE);
                                }
                            }
                            return Unit.INSTANCE;
                        } catch (CancellationException e2) {
                            e = e2;
                            watch2 = watch;
                            if (this.$inbox.getStopRequested()) {
                                this.$done.complete(TaskState.Cancelled.INSTANCE);
                                this.$phase.setValue(RunPhase.Finishing.INSTANCE);
                            } else {
                                this.$done.completeExceptionally(e);
                                this.$phase.setValue(RunPhase.Interrupted.INSTANCE);
                            }
                            Job.DefaultImpls.cancel$default(watch2, (CancellationException) null, 1, (Object) null);
                            if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                                this.$phase.setValue(RunPhase.Ended.INSTANCE);
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            e = th2;
                            watch2 = watch;
                            this.$done.completeExceptionally(e);
                            this.$phase.setValue(RunPhase.Interrupted.INSTANCE);
                            Job.DefaultImpls.cancel$default(watch2, (CancellationException) null, 1, (Object) null);
                            if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                                this.$phase.setValue(RunPhase.Ended.INSTANCE);
                            }
                            return Unit.INSTANCE;
                        }
                    case 1:
                        CompletableDeferred<TaskState> completableDeferred2 = (CompletableDeferred) this.L$1;
                        watch2 = (Job) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            watch = watch2;
                            completableDeferred = completableDeferred2;
                            completableDeferred.complete($result);
                            this.$phase.setValue(RunPhase.Finishing.INSTANCE);
                            Job.DefaultImpls.cancel$default(watch, (CancellationException) null, 1, (Object) null);
                            if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                                this.$phase.setValue(RunPhase.Ended.INSTANCE);
                            }
                        } catch (CancellationException e3) {
                            e = e3;
                            if (this.$inbox.getStopRequested()) {
                                this.$done.complete(TaskState.Cancelled.INSTANCE);
                                this.$phase.setValue(RunPhase.Finishing.INSTANCE);
                            } else {
                                this.$done.completeExceptionally(e);
                                this.$phase.setValue(RunPhase.Interrupted.INSTANCE);
                            }
                            Job.DefaultImpls.cancel$default(watch2, (CancellationException) null, 1, (Object) null);
                            if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                                this.$phase.setValue(RunPhase.Ended.INSTANCE);
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th3) {
                            e = th3;
                            this.$done.completeExceptionally(e);
                            this.$phase.setValue(RunPhase.Interrupted.INSTANCE);
                            Job.DefaultImpls.cancel$default(watch2, (CancellationException) null, 1, (Object) null);
                            if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                                this.$phase.setValue(RunPhase.Ended.INSTANCE);
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th4) {
                Job.DefaultImpls.cancel$default((Job) r1, (CancellationException) null, 1, (Object) null);
                if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                    this.$phase.setValue(RunPhase.Ended.INSTANCE);
                }
                throw th4;
            }
        }
    }
}
