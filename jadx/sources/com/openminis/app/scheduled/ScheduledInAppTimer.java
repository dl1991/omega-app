package com.openminis.app.scheduled;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.service.AgentForegroundService;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ScheduledInAppTimer.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ$\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0082@¢\u0006\u0002\u0010\u0015J3\u0010\u0016\u001a\u0004\u0018\u00010\u00172\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0000¢\u0006\u0002\b\u001bJ\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/scheduled/ScheduledInAppTimer;", "", "<init>", "()V", "TAG", "", "SLEEP_STEP_MS", "", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "job", "Lkotlinx/coroutines/Job;", RootControl.KEY_START, "", "context", "Landroid/content/Context;", "fireAsDue", KnowledgeIndex.APP, "tasks", "", "Lcom/openminis/app/scheduled/ScheduledTask;", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextDue", "Lcom/openminis/app/scheduled/ScheduledInAppTimer$Due;", MainScreenWatch.KEY_NOW, "tried", "", "nextDue$app_githubDebug", "sleepUntil", MainScreenWatch.KEY_AT, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canFire", "", "Due", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledInAppTimer {
    private static final long SLEEP_STEP_MS = 30000;
    private static final String TAG = "SchedInAppTimer";
    private static volatile Job job;
    public static final ScheduledInAppTimer INSTANCE = new ScheduledInAppTimer();
    private static final AtomicBoolean started = new AtomicBoolean(false);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledInAppTimer$fireAsDue$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledInAppTimer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledInAppTimer", f = "ScheduledInAppTimer.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {77, 84}, m = "fireAsDue", n = {"this", KnowledgeIndex.APP, "tasks", "tried", "due", "this", KnowledgeIndex.APP, "tasks", "tried", "due"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScheduledInAppTimer.this.fireAsDue(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledInAppTimer$sleepUntil$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledInAppTimer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledInAppTimer", f = "ScheduledInAppTimer.kt", i = {0}, l = {111}, m = "sleepUntil", n = {MainScreenWatch.KEY_AT}, s = {"J$0"})
    static final class C17151 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C17151(Continuation<? super C17151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScheduledInAppTimer.this.sleepUntil(0L, this);
        }
    }

    private ScheduledInAppTimer() {
    }

    public final void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (started.compareAndSet(false, true)) {
            Context app = context.getApplicationContext();
            job = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new C17161(app, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledInAppTimer$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledInAppTimer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledInAppTimer$start$1", f = "ScheduledInAppTimer.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    static final class C17161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17161(Context context, Continuation<? super C17161> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17161(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Context context = this.$app;
                    Intrinsics.checkNotNull(context);
                    this.label = 1;
                    if (FlowKt.collectLatest(new ScheduledTaskStore(context).observe(), new C02181(this.$app, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledInAppTimer$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScheduledInAppTimer.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "tasks", "", "Lcom/openminis/app/scheduled/ScheduledTask;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledInAppTimer$start$1$1", f = "ScheduledInAppTimer.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
        static final class C02181 extends SuspendLambda implements Function2<List<? extends ScheduledTask>, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $app;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02181(Context context, Continuation<? super C02181> continuation) {
                super(2, continuation);
                this.$app = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02181 c02181 = new C02181(this.$app, continuation);
                c02181.L$0 = obj;
                return c02181;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(List<? extends ScheduledTask> list, Continuation<? super Unit> continuation) {
                return invoke2((List<ScheduledTask>) list, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<ScheduledTask> list, Continuation<? super Unit> continuation) {
                return ((C02181) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        List tasks = (List) this.L$0;
                        ScheduledInAppTimer scheduledInAppTimer = ScheduledInAppTimer.INSTANCE;
                        Context context = this.$app;
                        Intrinsics.checkNotNull(context);
                        this.label = 1;
                        if (scheduledInAppTimer.fireAsDue(context, tasks, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0095  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    /* JADX WARN: Code duplicated, block: B:21:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:25:0x0105  */
    /* JADX WARN: Code duplicated, block: B:26:0x012e  */
    /* JADX WARN: Code duplicated, block: B:28:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0150  */
    /* JADX WARN: Code duplicated, block: B:32:0x0179  */
    /* JADX WARN: Code duplicated, block: B:33:0x017b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0105 -> B:15:0x0087). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0150 -> B:30:0x0155). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fireAsDue(android.content.Context r20, java.util.List<com.openminis.app.scheduled.ScheduledTask> r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.scheduled.ScheduledInAppTimer.fireAsDue(android.content.Context, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: ScheduledInAppTimer.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledInAppTimer$Due;", "", MainScreenWatch.KEY_TASK, "Lcom/openminis/app/scheduled/ScheduledTask;", MainScreenWatch.KEY_AT, "", "runKey", "", "<init>", "(Lcom/openminis/app/scheduled/ScheduledTask;JLjava/lang/String;)V", "getTask", "()Lcom/openminis/app/scheduled/ScheduledTask;", "getAt", "()J", "getRunKey", "()Ljava/lang/String;", "tryKey", "getTryKey", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Due {
        public static final int $stable = 8;
        private final long at;
        private final String runKey;
        private final ScheduledTask task;

        public static /* synthetic */ Due copy$default(Due due, ScheduledTask scheduledTask, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                scheduledTask = due.task;
            }
            if ((i & 2) != 0) {
                j = due.at;
            }
            if ((i & 4) != 0) {
                str = due.runKey;
            }
            return due.copy(scheduledTask, j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScheduledTask getTask() {
            return this.task;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRunKey() {
            return this.runKey;
        }

        public final Due copy(ScheduledTask task, long at, String runKey) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(runKey, "runKey");
            return new Due(task, at, runKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Due)) {
                return false;
            }
            Due due = (Due) other;
            return Intrinsics.areEqual(this.task, due.task) && this.at == due.at && Intrinsics.areEqual(this.runKey, due.runKey);
        }

        public int hashCode() {
            return (((this.task.hashCode() * 31) + Long.hashCode(this.at)) * 31) + this.runKey.hashCode();
        }

        public String toString() {
            return "Due(task=" + this.task + ", at=" + this.at + ", runKey=" + this.runKey + ")";
        }

        public Due(ScheduledTask task, long at, String runKey) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(runKey, "runKey");
            this.task = task;
            this.at = at;
            this.runKey = runKey;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getRunKey() {
            return this.runKey;
        }

        public final ScheduledTask getTask() {
            return this.task;
        }

        public final String getTryKey() {
            return this.task.getId() + "|" + this.runKey;
        }
    }

    public final Due nextDue$app_githubDebug(List<ScheduledTask> tasks, final long now, final Set<String> tried) {
        Object minElem$iv;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(tried, "tried");
        Sequence $this$minByOrNull$iv = SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(tasks), new Function1() { // from class: com.openminis.app.scheduled.ScheduledInAppTimer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScheduledInAppTimer.nextDue$lambda$0((ScheduledTask) obj));
            }
        }), new Function1() { // from class: com.openminis.app.scheduled.ScheduledInAppTimer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledInAppTimer.nextDue$lambda$2(now, tried, (ScheduledTask) obj);
            }
        });
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Due it = (Due) minElem$iv;
                long minValue$iv = it.getAt();
                do {
                    Object e$iv = iterator$iv.next();
                    Due it2 = (Due) e$iv;
                    long v$iv = it2.getAt();
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        return (Due) minElem$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean nextDue$lambda$0(ScheduledTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEnabled() && it.getTriggerKind() != ScheduledTriggerKind.ON_COMPLETION;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Due nextDue$lambda$2(long $now, Set $tried, ScheduledTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        Long lNextTriggerMs = t.nextTriggerMs($now);
        if (lNextTriggerMs == null) {
            return null;
        }
        long at = lNextTriggerMs.longValue();
        String key = ScheduledTaskManager.INSTANCE.pendingRunKey$app_githubDebug(t, $now);
        if (key == null) {
            return null;
        }
        Due it = new Due(t, at, key);
        if ($tried.contains(it.getTryKey())) {
            return null;
        }
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object sleepUntil(long at, Continuation<? super Unit> continuation) {
        C17151 c17151;
        long jMin;
        if (continuation instanceof C17151) {
            c17151 = (C17151) continuation;
            if ((c17151.label & Integer.MIN_VALUE) != 0) {
                c17151.label -= Integer.MIN_VALUE;
            } else {
                c17151 = new C17151(continuation);
            }
        } else {
            c17151 = new C17151(continuation);
        }
        Object $result = c17151.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17151.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                at = c17151.J$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            long remaining = at - System.currentTimeMillis();
            if (remaining <= 0) {
                return Unit.INSTANCE;
            }
            jMin = Math.min(remaining, 30000L);
            c17151.J$0 = at;
            c17151.label = 1;
        } while (DelayKt.delay(jMin, c17151) != coroutine_suspended);
        return coroutine_suspended;
    }

    private final boolean canFire() {
        Object objM13175constructorimpl;
        if (!AgentForegroundService.INSTANCE.isAlive()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ScheduledInAppTimer scheduledInAppTimer = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(ProcessLifecycleOwner.INSTANCE.get().getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            if (!((Boolean) objM13175constructorimpl).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
