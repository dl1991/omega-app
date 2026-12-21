package com.openminis.app.scheduled;

import android.content.Context;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobCompletion;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ScheduledCompletionTriggers.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ)\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0015J(\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b\u001fJ\u001f\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\"J(\u0010#\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledCompletionTriggers;", "", "<init>", "()V", "TAG", "", "RESULT_CAP_CHARS", "", MainScreenWatch.KEY_LISTENING, "Ljava/util/concurrent/atomic/AtomicBoolean;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "ensureListening", "", "context", "Landroid/content/Context;", "dependents", "", "Lcom/openminis/app/scheduled/ScheduledTask;", "tasks", "upstreamId", "dependents$app_githubDebug", "onScheduledRunFinished", "taskId", "result", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scheduleFinished", "", MainScreenWatch.KEY_TASK, MainScreenWatch.KEY_NOW, "", "scheduleFinished$app_githubDebug", "substitute", PageDialog.PROMPT, "substitute$app_githubDebug", "onUpstreamFinished", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledCompletionTriggers {
    public static final int RESULT_CAP_CHARS = 8000;
    private static final String TAG = "ScheduledCompletion";
    public static final ScheduledCompletionTriggers INSTANCE = new ScheduledCompletionTriggers();
    private static final AtomicBoolean listening = new AtomicBoolean(false);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ScheduledCompletionTriggers.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScheduledTriggerKind.values().length];
            try {
                iArr[ScheduledTriggerKind.AFTER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScheduledTriggerKind.ON_COMPLETION.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScheduledTriggerKind.INTERVAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ScheduledTriggerKind.CALENDAR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledCompletionTriggers$onUpstreamFinished$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledCompletionTriggers.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledCompletionTriggers", f = "ScheduledCompletionTriggers.kt", i = {0, 0, 0, 0, 0}, l = {112}, m = "onUpstreamFinished", n = {"this", "context", "upstreamId", "result", "manager"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C17141 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C17141(Continuation<? super C17141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScheduledCompletionTriggers.this.onUpstreamFinished(null, null, null, this);
        }
    }

    private ScheduledCompletionTriggers() {
    }

    public final void ensureListening(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (listening.compareAndSet(false, true)) {
            Context app = context.getApplicationContext();
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(app, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledCompletionTriggers$ensureListening$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledCompletionTriggers.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledCompletionTriggers$ensureListening$1", f = "ScheduledCompletionTriggers.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$app, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledCompletionTriggers$ensureListening$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScheduledCompletionTriggers.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02171<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ Context $app;

            C02171(CoroutineScope coroutineScope, Context context) {
                this.$$this$launch = coroutineScope;
                this.$app = context;
            }

            /* JADX WARN: Code duplicated, block: B:33:0x0084  */
            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            public final Object emit(AgentJobCompletion c, Continuation<? super Unit> continuation) {
                ScheduledCompletionTriggers$ensureListening$1$1$emit$1 scheduledCompletionTriggers$ensureListening$1$1$emit$1;
                AgentJobCompletion c2;
                Throwable th;
                Object objM13175constructorimpl;
                Throwable it;
                if (continuation instanceof ScheduledCompletionTriggers$ensureListening$1$1$emit$1) {
                    scheduledCompletionTriggers$ensureListening$1$1$emit$1 = (ScheduledCompletionTriggers$ensureListening$1$1$emit$1) continuation;
                    if ((scheduledCompletionTriggers$ensureListening$1$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                        scheduledCompletionTriggers$ensureListening$1$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        scheduledCompletionTriggers$ensureListening$1$1$emit$1 = new ScheduledCompletionTriggers$ensureListening$1$1$emit$1(this, continuation);
                    }
                } else {
                    scheduledCompletionTriggers$ensureListening$1$1$emit$1 = new ScheduledCompletionTriggers$ensureListening$1$1$emit$1(this, continuation);
                }
                Object $result = scheduledCompletionTriggers$ensureListening$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (scheduledCompletionTriggers$ensureListening$1$1$emit$1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        AgentJob agentJobJob = AgentJobRegistry.INSTANCE.job(c.getJobId());
                        String result = agentJobJob != null ? agentJobJob.getResultText() : null;
                        Context context = this.$app;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            ScheduledCompletionTriggers scheduledCompletionTriggers = ScheduledCompletionTriggers.INSTANCE;
                            Intrinsics.checkNotNull(context);
                            String jobId = c.getJobId();
                            scheduledCompletionTriggers$ensureListening$1$1$emit$1.L$0 = c;
                            scheduledCompletionTriggers$ensureListening$1$1$emit$1.label = 1;
                            if (scheduledCompletionTriggers.onUpstreamFinished(context, jobId, result, scheduledCompletionTriggers$ensureListening$1$1$emit$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            c2 = c;
                            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                            it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it != null) {
                                AppLogger.INSTANCE.warning(ScheduledCompletionTriggers.TAG, "on-completion for job " + StringsKt.take(c2.getJobId(), 8) + " failed: " + it.getMessage());
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            c2 = c;
                            th = th2;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        break;
                    case 1:
                        c2 = (AgentJobCompletion) scheduledCompletionTriggers$ensureListening$1$1$emit$1.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th3) {
                            th = th3;
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (it != null) {
                            AppLogger.INSTANCE.warning(ScheduledCompletionTriggers.TAG, "on-completion for job " + StringsKt.take(c2.getJobId(), 8) + " failed: " + it.getMessage());
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit((AgentJobCompletion) value, (Continuation<? super Unit>) $completion);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    this.label = 1;
                    if (AgentJobRegistry.INSTANCE.getCompletions().collect(new C02171($this$launch, this.$app), this) == coroutine_suspended) {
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

    public final List<ScheduledTask> dependents$app_githubDebug(List<ScheduledTask> tasks, String upstreamId) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(upstreamId, "upstreamId");
        List<ScheduledTask> $this$filter$iv = tasks;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ScheduledTask it = (ScheduledTask) element$iv$iv;
            if (it.getEnabled() && it.getTriggerKind() == ScheduledTriggerKind.ON_COMPLETION && Intrinsics.areEqual(it.getOnCompletionOf(), upstreamId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final Object onScheduledRunFinished(Context context, String taskId, String result, Continuation<? super Unit> continuation) {
        Object objOnUpstreamFinished;
        ScheduledTask task = new ScheduledTaskManager(context).get(taskId);
        return (scheduleFinished$app_githubDebug(task, System.currentTimeMillis()) && (objOnUpstreamFinished = onUpstreamFinished(context, taskId, result, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objOnUpstreamFinished : Unit.INSTANCE;
    }

    public final boolean scheduleFinished$app_githubDebug(ScheduledTask task, long now) {
        if (task == null) {
            return false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[task.getTriggerKind().ordinal()]) {
            case 1:
            case 2:
                return true;
            case 3:
                Integer remainingFires = task.getRemainingFires();
                return remainingFires != null && remainingFires.intValue() == 0;
            case 4:
                if (task.getRepeatMode() != ScheduledRepeatMode.ONCE && (task.getEndDateMs() == null || task.copy((872415231 & 1) != 0 ? task.id : null, (872415231 & 2) != 0 ? task.label : null, (872415231 & 4) != 0 ? task.timeOfDayHour : 0, (872415231 & 8) != 0 ? task.timeOfDayMinute : 0, (872415231 & 16) != 0 ? task.repeatMode : null, (872415231 & 32) != 0 ? task.customDays : null, (872415231 & 64) != 0 ? task.prompt : null, (872415231 & 128) != 0 ? task.targetMode : null, (872415231 & 256) != 0 ? task.modelId : null, (872415231 & 512) != 0 ? task.modelBinding : null, (872415231 & 1024) != 0 ? task.thinkingLevel : null, (872415231 & 2048) != 0 ? task.prefillToolCall : null, (872415231 & 4096) != 0 ? task.enabled : true, (872415231 & 8192) != 0 ? task.createdAt : 0L, (872415231 & 16384) != 0 ? task.startDateMs : null, (32768 & 872415231) != 0 ? task.endDateMs : null, (872415231 & 65536) != 0 ? task.lastFiredAt : null, (872415231 & 131072) != 0 ? task.lastResultPreview : null, (872415231 & 262144) != 0 ? task.lastResultSessionId : null, (872415231 & 524288) != 0 ? task.runHistory : null, (872415231 & 1048576) != 0 ? task.fireCount : null, (872415231 & 2097152) != 0 ? task.triggerKind : null, (872415231 & 4194304) != 0 ? task.delaySec : null, (872415231 & 8388608) != 0 ? task.intervalSec : null, (872415231 & 16777216) != 0 ? task.maxFires : null, (872415231 & 33554432) != 0 ? task.onCompletionOf : null, (872415231 & 67108864) != 0 ? task.anchorMs : null, (872415231 & 134217728) != 0 ? task.triggeredCount : null, (872415231 & 268435456) != 0 ? task.creatorSessionId : null, (872415231 & 536870912) != 0 ? task.runNowSlotMs : null).nextTriggerMs(now) != null)) {
                    return false;
                }
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String substitute$app_githubDebug(String prompt, String result) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        return StringsKt.replace$default(prompt, ScheduledTask.RESULT_PLACEHOLDER, StringsKt.take(result == null ? "" : result, 8000), false, 4, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0089  */
    /* JADX WARN: Code duplicated, block: B:24:0x014e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x014f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0156 A[LOOP:0: B:18:0x0083->B:27:0x0156, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x014f -> B:26:0x0152). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object onUpstreamFinished(android.content.Context r51, java.lang.String r52, java.lang.String r53, kotlin.coroutines.Continuation<? super kotlin.Unit> r54) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.scheduled.ScheduledCompletionTriggers.onUpstreamFinished(android.content.Context, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
