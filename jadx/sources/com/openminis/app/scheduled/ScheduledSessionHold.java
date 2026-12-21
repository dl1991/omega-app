package com.openminis.app.scheduled;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ScheduledSessionHold.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u00014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\tJ+\u0010\u000e\u001a\u0004\u0018\u00010\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0002\u0010\u0011Ju\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\u0004\b\u0000\u0010\u0015\"\u0004\b\u0001\u0010\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u00132\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u0002H\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100\u000b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u00020\t0\u000b2\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002H\u00140\u001aH\u0000¢\u0006\u0002\b\u001bJ\u0016\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ@\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\tJF\u0010\n\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005J\u000e\u0010-\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005J\u001a\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001e0\u00132\u0006\u0010/\u001a\u000200JN\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tJ\u0010\u00103\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007R \u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&0\"0%X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&0\"0'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u00065"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledSessionHold;", "", "<init>", "()V", "heldSession", "", MainScreenWatch.KEY_TASK, "Lcom/openminis/app/scheduled/ScheduledTask;", MainScreenWatch.KEY_NOW, "", "upstreamUnfinished", "Lkotlin/Function1;", "", "leadMs", "nextWindowStart", "tasks", "", "(Ljava/util/List;JJ)Ljava/lang/Long;", "windowed", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.GPS_DIRECTION_TRUE, "I", "inputs", "tasksOf", "leadOf", "derive", "Lkotlin/Function2;", "windowed$app_githubDebug", "isLive", "heldSessions", "", "id", "runningTaskIds", "jobs", "", "Lcom/openminis/app/agent/jobs/AgentJob;", "_runningRuns", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lkotlinx/coroutines/flow/StateFlow;", "getRunningTaskIds", "()Lkotlinx/coroutines/flow/StateFlow;", "beginRun", "", "taskId", "endRun", "observe", "context", "Landroid/content/Context;", "heldNow", "runningIds", "runHold", "Inputs", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledSessionHold {
    public static final ScheduledSessionHold INSTANCE = new ScheduledSessionHold();
    private static final MutableStateFlow<Map<String, Integer>> _runningRuns = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final StateFlow<Map<String, Integer>> runningTaskIds = FlowKt.asStateFlow(_runningRuns);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ScheduledSessionHold.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScheduledTriggerKind.values().length];
            try {
                iArr[ScheduledTriggerKind.ON_COMPLETION.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ScheduledSessionHold() {
    }

    public static /* synthetic */ String heldSession$default(ScheduledSessionHold scheduledSessionHold, ScheduledTask scheduledTask, long j, Function1 function1, long j2, int i, Object obj) {
        long j3;
        if ((i & 8) == 0) {
            j3 = j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        return scheduledSessionHold.heldSession(scheduledTask, j, function1, j3);
    }

    public final String heldSession(ScheduledTask task, long now, Function1<? super String, Boolean> upstreamUnfinished, long leadMs) {
        String creator;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(upstreamUnfinished, "upstreamUnfinished");
        if (!task.getEnabled() || leadMs <= 0) {
            return null;
        }
        ScheduledTargetMode targetMode = task.getTargetMode();
        ScheduledTargetMode.AppendToSession target = targetMode instanceof ScheduledTargetMode.AppendToSession ? (ScheduledTargetMode.AppendToSession) targetMode : null;
        if (target == null || (creator = task.getCreatorSessionId()) == null || !Intrinsics.areEqual(target.getSessionId(), creator)) {
            return null;
        }
        if (WhenMappings.$EnumSwitchMapping$0[task.getTriggerKind().ordinal()] == 1) {
            String upstream = task.getOnCompletionOf();
            if (upstream == null || !upstreamUnfinished.invoke(upstream).booleanValue()) {
                return null;
            }
        } else {
            Long lNextTriggerMs = task.nextTriggerMs(now);
            if (lNextTriggerMs == null) {
                return null;
            }
            long next = lNextTriggerMs.longValue();
            if (next - now > leadMs) {
                return null;
            }
        }
        return creator;
    }

    public final Long nextWindowStart(List<ScheduledTask> tasks, final long now, final long leadMs) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        if (leadMs <= 0 || leadMs == Long.MAX_VALUE) {
            return null;
        }
        return (Long) SequencesKt.minOrNull(SequencesKt.filter(SequencesKt.map(SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(tasks), new Function1() { // from class: com.openminis.app.scheduled.ScheduledSessionHold$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScheduledSessionHold.nextWindowStart$lambda$0((ScheduledTask) obj));
            }
        }), new Function1() { // from class: com.openminis.app.scheduled.ScheduledSessionHold$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledSessionHold.nextWindowStart$lambda$1(now, (ScheduledTask) obj);
            }
        }), new Function1() { // from class: com.openminis.app.scheduled.ScheduledSessionHold$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(ScheduledSessionHold.nextWindowStart$lambda$2(leadMs, ((Long) obj).longValue()));
            }
        }), new Function1() { // from class: com.openminis.app.scheduled.ScheduledSessionHold$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScheduledSessionHold.nextWindowStart$lambda$3(now, ((Long) obj).longValue()));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean nextWindowStart$lambda$0(ScheduledTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (!it.getEnabled() || it.getTriggerKind() == ScheduledTriggerKind.ON_COMPLETION || INSTANCE.runHold(it) == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long nextWindowStart$lambda$1(long $now, ScheduledTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.nextTriggerMs($now);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long nextWindowStart$lambda$2(long $leadMs, long it) {
        return it - $leadMs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean nextWindowStart$lambda$3(long $now, long it) {
        return it > $now;
    }

    public final <I, T> Flow<T> windowed$app_githubDebug(Flow<? extends I> inputs, Function1<? super I, ? extends List<ScheduledTask>> tasksOf, Function1<? super I, Long> leadOf, Function2<? super I, ? super Long, ? extends T> derive) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(tasksOf, "tasksOf");
        Intrinsics.checkNotNullParameter(leadOf, "leadOf");
        Intrinsics.checkNotNullParameter(derive, "derive");
        return FlowKt.transformLatest(inputs, new ScheduledSessionHold$windowed$$inlined$flatMapLatest$1(null, derive, tasksOf, leadOf));
    }

    public final boolean isLive(ScheduledTask task, long now) {
        Intrinsics.checkNotNullParameter(task, "task");
        return task.getEnabled() && (task.getTriggerKind() == ScheduledTriggerKind.ON_COMPLETION || task.nextTriggerMs(now) != null);
    }

    public static /* synthetic */ Set heldSessions$default(ScheduledSessionHold scheduledSessionHold, List list, long j, Function1 function1, long j2, int i, Object obj) {
        long j3;
        if ((i & 8) == 0) {
            j3 = j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        return scheduledSessionHold.heldSessions(list, j, function1, j3);
    }

    public final Set<String> heldSessions(List<ScheduledTask> tasks, long now, Function1<? super String, Boolean> upstreamUnfinished, long leadMs) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(upstreamUnfinished, "upstreamUnfinished");
        List<ScheduledTask> $this$mapNotNullTo$iv = tasks;
        Collection destination$iv = new LinkedHashSet();
        for (Object element$iv$iv : $this$mapNotNullTo$iv) {
            ScheduledTask it = (ScheduledTask) element$iv$iv;
            String strHeldSession = INSTANCE.heldSession(it, now, upstreamUnfinished, leadMs);
            if (strHeldSession != null) {
                destination$iv.add(strHeldSession);
            }
        }
        return (Set) destination$iv;
    }

    public final boolean upstreamUnfinished(String id, List<ScheduledTask> tasks, Set<String> runningTaskIds2, Map<String, AgentJob> jobs, long now) {
        Object element$iv;
        ScheduledTask it;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(runningTaskIds2, "runningTaskIds");
        Intrinsics.checkNotNullParameter(jobs, "jobs");
        if (runningTaskIds2.contains(id)) {
            return true;
        }
        List<ScheduledTask> $this$firstOrNull$iv = tasks;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ScheduledTask) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), id));
        ScheduledTask t = (ScheduledTask) element$iv;
        if (t != null) {
            if (t.getEnabled()) {
                return t.getTriggerKind() == ScheduledTriggerKind.ON_COMPLETION || t.nextTriggerMs(now) != null;
            }
            return false;
        }
        AgentJob agentJob = jobs.get(id);
        return agentJob != null && agentJob.isActive();
    }

    public final StateFlow<Map<String, Integer>> getRunningTaskIds() {
        return runningTaskIds;
    }

    public final void beginRun(String taskId) {
        Map<String, Integer> value;
        Map<String, Integer> map;
        Integer num;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        MutableStateFlow<Map<String, Integer>> mutableStateFlow = _runningRuns;
        do {
            value = mutableStateFlow.getValue();
            map = value;
            num = map.get(taskId);
        } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(map, TuplesKt.to(taskId, Integer.valueOf((num != null ? num.intValue() : 0) + 1)))));
    }

    public final void endRun(String taskId) {
        Map<String, Integer> value;
        Map<String, Integer> map;
        int n;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        MutableStateFlow<Map<String, Integer>> mutableStateFlow = _runningRuns;
        do {
            value = mutableStateFlow.getValue();
            map = value;
            Integer num = map.get(taskId);
            n = (num != null ? num.intValue() : 0) - 1;
        } while (!mutableStateFlow.compareAndSet(value, n > 0 ? MapsKt.plus(map, TuplesKt.to(taskId, Integer.valueOf(n))) : MapsKt.minus(map, taskId)));
    }

    public final Flow<Set<String>> observe(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Flow<List<ScheduledTask>> flowObserve = new ScheduledTaskStore(applicationContext).observe();
        MutableStateFlow<Map<String, Integer>> mutableStateFlow = _runningRuns;
        StateFlow<Map<String, AgentJob>> jobs = AgentJobRegistry.INSTANCE.getJobs();
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        return FlowKt.distinctUntilChanged(windowed$app_githubDebug(FlowKt.combine(flowObserve, mutableStateFlow, jobs, new BackgroundSettingsRepository(applicationContext2).getScheduledCountdownLead(), new AnonymousClass1(null)), new Function1() { // from class: com.openminis.app.scheduled.ScheduledSessionHold$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduledSessionHold.observe$lambda$10((ScheduledSessionHold.Inputs) obj);
            }
        }, new Function1() { // from class: com.openminis.app.scheduled.ScheduledSessionHold$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(ScheduledSessionHold.observe$lambda$11((ScheduledSessionHold.Inputs) obj));
            }
        }, new Function2() { // from class: com.openminis.app.scheduled.ScheduledSessionHold$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ScheduledSessionHold.observe$lambda$12((ScheduledSessionHold.Inputs) obj, ((Long) obj2).longValue());
            }
        }));
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledSessionHold$observe$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledSessionHold.kt */
    @Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u000b\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/scheduled/ScheduledSessionHold$Inputs;", "tasks", "", "Lcom/openminis/app/scheduled/ScheduledTask;", "running", "", "", "", "jobs", "Lcom/openminis/app/agent/jobs/AgentJob;", "lead"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledSessionHold$observe$1", f = "ScheduledSessionHold.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function5<List<? extends ScheduledTask>, Map<String, ? extends Integer>, Map<String, ? extends AgentJob>, Integer, Continuation<? super Inputs>, Object> {
        /* synthetic */ int I$0;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(5, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Object invoke(List<? extends ScheduledTask> list, Map<String, ? extends Integer> map, Map<String, ? extends AgentJob> map2, Integer num, Continuation<? super Inputs> continuation) {
            return invoke((List<ScheduledTask>) list, (Map<String, Integer>) map, (Map<String, AgentJob>) map2, num.intValue(), continuation);
        }

        public final Object invoke(List<ScheduledTask> list, Map<String, Integer> map, Map<String, AgentJob> map2, int i, Continuation<? super Inputs> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = map;
            anonymousClass1.L$2 = map2;
            anonymousClass1.I$0 = i;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List tasks = (List) this.L$0;
                    Map running = (Map) this.L$1;
                    Map jobs = (Map) this.L$2;
                    int lead = this.I$0;
                    return new Inputs(tasks, running.keySet(), jobs, BackgroundSettingsRepository.INSTANCE.scheduledCountdownLeadMs(lead));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observe$lambda$10(Inputs it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTasks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long observe$lambda$11(Inputs it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLeadMs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set observe$lambda$12(Inputs i, long now) {
        Intrinsics.checkNotNullParameter(i, "i");
        return INSTANCE.heldNow(i.getTasks(), i.getRunningIds(), i.getJobs(), now, i.getLeadMs());
    }

    /* JADX INFO: compiled from: ScheduledSessionHold.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\fHÆ\u0003JI\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/openminis/app/scheduled/ScheduledSessionHold$Inputs;", "", "tasks", "", "Lcom/openminis/app/scheduled/ScheduledTask;", "runningIds", "", "", "jobs", "", "Lcom/openminis/app/agent/jobs/AgentJob;", "leadMs", "", "<init>", "(Ljava/util/List;Ljava/util/Set;Ljava/util/Map;J)V", "getTasks", "()Ljava/util/List;", "getRunningIds", "()Ljava/util/Set;", "getJobs", "()Ljava/util/Map;", "getLeadMs", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Inputs {
        public static final int $stable = 8;
        private final Map<String, AgentJob> jobs;
        private final long leadMs;
        private final Set<String> runningIds;
        private final List<ScheduledTask> tasks;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Inputs copy$default(Inputs inputs, List list, Set set, Map map, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                list = inputs.tasks;
            }
            if ((i & 2) != 0) {
                set = inputs.runningIds;
            }
            Set set2 = set;
            if ((i & 4) != 0) {
                map = inputs.jobs;
            }
            Map map2 = map;
            if ((i & 8) != 0) {
                j = inputs.leadMs;
            }
            return inputs.copy(list, set2, map2, j);
        }

        public final List<ScheduledTask> component1() {
            return this.tasks;
        }

        public final Set<String> component2() {
            return this.runningIds;
        }

        public final Map<String, AgentJob> component3() {
            return this.jobs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getLeadMs() {
            return this.leadMs;
        }

        public final Inputs copy(List<ScheduledTask> tasks, Set<String> runningIds, Map<String, AgentJob> jobs, long leadMs) {
            Intrinsics.checkNotNullParameter(tasks, "tasks");
            Intrinsics.checkNotNullParameter(runningIds, "runningIds");
            Intrinsics.checkNotNullParameter(jobs, "jobs");
            return new Inputs(tasks, runningIds, jobs, leadMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Inputs)) {
                return false;
            }
            Inputs inputs = (Inputs) other;
            return Intrinsics.areEqual(this.tasks, inputs.tasks) && Intrinsics.areEqual(this.runningIds, inputs.runningIds) && Intrinsics.areEqual(this.jobs, inputs.jobs) && this.leadMs == inputs.leadMs;
        }

        public int hashCode() {
            return (((((this.tasks.hashCode() * 31) + this.runningIds.hashCode()) * 31) + this.jobs.hashCode()) * 31) + Long.hashCode(this.leadMs);
        }

        public String toString() {
            return "Inputs(tasks=" + this.tasks + ", runningIds=" + this.runningIds + ", jobs=" + this.jobs + ", leadMs=" + this.leadMs + ")";
        }

        public Inputs(List<ScheduledTask> tasks, Set<String> runningIds, Map<String, AgentJob> jobs, long leadMs) {
            Intrinsics.checkNotNullParameter(tasks, "tasks");
            Intrinsics.checkNotNullParameter(runningIds, "runningIds");
            Intrinsics.checkNotNullParameter(jobs, "jobs");
            this.tasks = tasks;
            this.runningIds = runningIds;
            this.jobs = jobs;
            this.leadMs = leadMs;
        }

        public final List<ScheduledTask> getTasks() {
            return this.tasks;
        }

        public final Set<String> getRunningIds() {
            return this.runningIds;
        }

        public final Map<String, AgentJob> getJobs() {
            return this.jobs;
        }

        public final long getLeadMs() {
            return this.leadMs;
        }
    }

    public static /* synthetic */ Set heldNow$default(ScheduledSessionHold scheduledSessionHold, List list, Set set, Map map, long j, long j2, int i, Object obj) {
        long j3;
        if ((i & 16) == 0) {
            j3 = j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        return scheduledSessionHold.heldNow(list, set, map, j, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean heldNow$lambda$13(List $tasks, Set $runningIds, Map $jobs, long $now, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.upstreamUnfinished(it, $tasks, $runningIds, $jobs, $now);
    }

    public final Set<String> heldNow(final List<ScheduledTask> tasks, final Set<String> runningIds, final Map<String, AgentJob> jobs, final long now, long leadMs) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(runningIds, "runningIds");
        Intrinsics.checkNotNullParameter(jobs, "jobs");
        Set<String> setHeldSessions = heldSessions(tasks, now, new Function1() { // from class: com.openminis.app.scheduled.ScheduledSessionHold$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScheduledSessionHold.heldNow$lambda$13(tasks, runningIds, jobs, now, (String) obj));
            }
        }, leadMs);
        List<ScheduledTask> $this$filter$iv = tasks;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ScheduledTask it = (ScheduledTask) element$iv$iv;
            if (runningIds.contains(it.getId())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ScheduledTask p0 = (ScheduledTask) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            String strRunHold = runHold(p0);
            if (strRunHold != null) {
                destination$iv$iv2.add(strRunHold);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
        }
        return SetsKt.plus((Set) setHeldSessions, destination$iv$iv2);
    }

    public final String runHold(ScheduledTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ScheduledTargetMode targetMode = task.getTargetMode();
        ScheduledTargetMode.AppendToSession target = targetMode instanceof ScheduledTargetMode.AppendToSession ? (ScheduledTargetMode.AppendToSession) targetMode : null;
        if (target == null) {
            return null;
        }
        String it = target.getSessionId();
        if (Intrinsics.areEqual(it, task.getCreatorSessionId())) {
            return it;
        }
        return null;
    }
}
