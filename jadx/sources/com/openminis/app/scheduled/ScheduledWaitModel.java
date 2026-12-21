package com.openminis.app.scheduled;

import android.content.Context;
import com.mibot.cap.web.WebDownloads;
import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ScheduledWait.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J$\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011J\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J<\u0010\u0017\u001a\u0004\u0018\u00010\u00182\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001e0\u001dJ\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00132\u0006\u0010\u0014\u001a\u00020\u0015¨\u0006 "}, d2 = {"Lcom/openminis/app/scheduled/ScheduledWaitModel;", "", "<init>", "()V", "nextRunNumber", "", "task", "Lcom/openminis/app/scheduled/ScheduledTask;", "(Lcom/openminis/app/scheduled/ScheduledTask;)Ljava/lang/Integer;", "runningRunNumber", "runningCounter", "", "firing", "Lcom/openminis/app/scheduled/ScheduledFiring;", "tasks", "", "runningIds", "", "observeFiring", "Lkotlinx/coroutines/flow/Flow;", "context", "Landroid/content/Context;", "runCounter", "pick", "Lcom/openminis/app/scheduled/ScheduledWait;", "now", "", "leadMs", "upstreamUnfinished", "Lkotlin/Function1;", "", "observe", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledWaitModel {
    public static final int $stable = 0;
    public static final ScheduledWaitModel INSTANCE = new ScheduledWaitModel();

    private ScheduledWaitModel() {
    }

    public final Integer nextRunNumber(ScheduledTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.getTriggerKind() == ScheduledTriggerKind.INTERVAL) {
            Integer triggeredCount = task.getTriggeredCount();
            int n = (triggeredCount != null ? triggeredCount.intValue() : 0) + 1;
            Integer maxFires = task.getMaxFires();
            if (maxFires != null) {
                int it = maxFires.intValue();
                n = Math.min(n, it);
            }
            return Integer.valueOf(n);
        }
        if (!task.isCalendar() || task.getRepeatMode() == ScheduledRepeatMode.ONCE) {
            return null;
        }
        return Integer.valueOf(task.getFiresSoFar() + 1);
    }

    public final Integer runningRunNumber(ScheduledTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.getTriggerKind() == ScheduledTriggerKind.INTERVAL) {
            Integer triggeredCount = task.getTriggeredCount();
            int n = Math.max(1, triggeredCount != null ? triggeredCount.intValue() : 0);
            Integer maxFires = task.getMaxFires();
            if (maxFires != null) {
                int it = maxFires.intValue();
                n = Math.min(n, it);
            }
            return Integer.valueOf(n);
        }
        if (!task.isCalendar() || task.getRepeatMode() == ScheduledRepeatMode.ONCE) {
            return null;
        }
        return Integer.valueOf(task.getFiresSoFar() + 1);
    }

    public final String runningCounter(ScheduledTask task) {
        StringBuilder sb;
        StringBuilder sbAppend;
        Intrinsics.checkNotNullParameter(task, "task");
        Integer numRunningRunNumber = runningRunNumber(task);
        if (numRunningRunNumber == null) {
            return null;
        }
        int n = numRunningRunNumber.intValue();
        Integer total = task.getTriggerKind() == ScheduledTriggerKind.INTERVAL ? task.getMaxFires() : null;
        if (total != null) {
            sb = new StringBuilder();
            sbAppend = sb.append(n).append("/").append(total);
        } else {
            sb = new StringBuilder();
            sbAppend = sb.append("#").append(n);
        }
        return sbAppend.toString();
    }

    public final ScheduledFiring firing(List<ScheduledTask> tasks, final Set<String> runningIds) {
        Object minElem$iv;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(runningIds, "runningIds");
        Sequence $this$minByOrNull$iv = SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(tasks), new Function1() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScheduledWaitModel.firing$lambda$3(runningIds, (ScheduledTask) obj));
            }
        }), new Function1() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return ScheduledWaitModel.firing$lambda$4((ScheduledTask) obj);
            }
        });
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                ScheduledFiring it = (ScheduledFiring) minElem$iv;
                Comparable minValue$iv = it.getTaskId();
                do {
                    Object e$iv = iterator$iv.next();
                    ScheduledFiring it2 = (ScheduledFiring) e$iv;
                    String taskId = it2.getTaskId();
                    if (minValue$iv.compareTo(taskId) > 0) {
                        minElem$iv = e$iv;
                        minValue$iv = taskId;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        return (ScheduledFiring) minElem$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean firing$lambda$3(Set $runningIds, ScheduledTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $runningIds.contains(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledFiring firing$lambda$4(ScheduledTask t) {
        String counter;
        Intrinsics.checkNotNullParameter(t, "t");
        String sid = ScheduledSessionHold.INSTANCE.runHold(t);
        if (sid == null || (counter = INSTANCE.runningCounter(t)) == null) {
            return null;
        }
        return new ScheduledFiring(sid, t.getId(), counter);
    }

    public final Flow<ScheduledFiring> observeFiring(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return FlowKt.distinctUntilChanged(FlowKt.combine(new ScheduledTaskStore(applicationContext).observe(), ScheduledSessionHold.INSTANCE.getRunningTaskIds(), new C01611(null)));
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledWaitModel$observeFiring$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledWait.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/scheduled/ScheduledFiring;", "tasks", "", "Lcom/openminis/app/scheduled/ScheduledTask;", WebDownloads.RUNNING, "", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledWaitModel$observeFiring$1", f = "ScheduledWait.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01611 extends SuspendLambda implements Function3<List<? extends ScheduledTask>, Map<String, ? extends Integer>, Continuation<? super ScheduledFiring>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C01611(Continuation<? super C01611> continuation) {
            super(3, continuation);
        }

        public final Object invoke(List<ScheduledTask> list, Map<String, Integer> map, Continuation<? super ScheduledFiring> continuation) {
            C01611 c01611 = new C01611(continuation);
            c01611.L$0 = list;
            c01611.L$1 = map;
            return c01611.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List<ScheduledTask> list = (List) this.L$0;
                    Map running = (Map) this.L$1;
                    return ScheduledWaitModel.INSTANCE.firing(list, running.keySet());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final String runCounter(ScheduledTask task) {
        StringBuilder sb;
        StringBuilder sbAppend;
        Intrinsics.checkNotNullParameter(task, "task");
        Integer numNextRunNumber = nextRunNumber(task);
        if (numNextRunNumber == null) {
            return null;
        }
        int n = numNextRunNumber.intValue();
        Integer total = task.getTriggerKind() == ScheduledTriggerKind.INTERVAL ? task.getMaxFires() : null;
        if (total != null) {
            sb = new StringBuilder();
            sbAppend = sb.append(n).append("/").append(total);
        } else {
            sb = new StringBuilder();
            sbAppend = sb.append("#").append(n);
        }
        return sbAppend.toString();
    }

    public static /* synthetic */ ScheduledWait pick$default(ScheduledWaitModel scheduledWaitModel, List list, long j, long j2, Function1 function1, int i, Object obj) {
        long j3;
        if ((i & 4) == 0) {
            j3 = j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        return scheduledWaitModel.pick(list, j, j3, function1);
    }

    public final ScheduledWait pick(List<ScheduledTask> tasks, long now, long leadMs, Function1<? super String, Boolean> upstreamUnfinished) {
        Triple triple;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(upstreamUnfinished, "upstreamUnfinished");
        Collection destination$iv$iv = new ArrayList();
        Iterator it = tasks.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it.next();
            ScheduledTask t = (ScheduledTask) element$iv$iv$iv;
            String sid = ScheduledSessionHold.INSTANCE.heldSession(t, now, upstreamUnfinished, leadMs);
            Pair pair = sid != null ? TuplesKt.to(t, sid) : null;
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
        }
        List held = (List) destination$iv$iv;
        if (held.isEmpty()) {
            return null;
        }
        List $this$mapNotNull$iv = held;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv2 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo = 0;
        for (Object element$iv$iv$iv2 : $this$mapNotNullTo$iv$iv) {
            Pair pair2 = (Pair) element$iv$iv$iv2;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            ScheduledTask t2 = (ScheduledTask) pair2.component1();
            String sid2 = (String) pair2.component2();
            Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            int $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            Long lNextTriggerMs = t2.nextTriggerMs(now);
            if (lNextTriggerMs != null) {
                long it2 = lNextTriggerMs.longValue();
                triple = new Triple(t2, sid2, Long.valueOf(it2));
            } else {
                triple = null;
            }
            if (triple != null) {
                destination$iv$iv2.add(triple);
            }
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
            $i$f$mapNotNull = $i$f$mapNotNull;
        }
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$pick$$inlined$compareBy$1
            @Override // java.util.Comparator
            public final int compare(T t3, T t4) {
                Triple it3 = (Triple) t3;
                Comparable comparable = (Comparable) it3.getThird();
                Triple it4 = (Triple) t4;
                return ComparisonsKt.compareValues(comparable, (Comparable) it4.getThird());
            }
        };
        Triple timed = (Triple) CollectionsKt.minWithOrNull((List) destination$iv$iv2, new Comparator() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$pick$$inlined$thenBy$1
            @Override // java.util.Comparator
            public final int compare(T t3, T t4) {
                int previousCompare = comparator.compare(t3, t4);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it3 = (Triple) t3;
                String id = ((ScheduledTask) it3.getFirst()).getId();
                Triple it4 = (Triple) t4;
                return ComparisonsKt.compareValues(id, ((ScheduledTask) it4.getFirst()).getId());
            }
        });
        if (timed != null) {
            ScheduledTask t3 = (ScheduledTask) timed.component1();
            String sid3 = (String) timed.component2();
            long next = ((Number) timed.component3()).longValue();
            return new ScheduledWait(sid3, t3.getId(), t3.getLabel(), Long.valueOf(next), runCounter(t3), null, 32, null);
        }
        final Comparator comparator2 = new Comparator() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$pick$$inlined$compareBy$2
            @Override // java.util.Comparator
            public final int compare(T t4, T t5) {
                Pair it3 = (Pair) t4;
                String label = ((ScheduledTask) it3.getFirst()).getLabel();
                Pair it4 = (Pair) t5;
                return ComparisonsKt.compareValues(label, ((ScheduledTask) it4.getFirst()).getLabel());
            }
        };
        Pair pair3 = (Pair) CollectionsKt.minWithOrThrow(held, new Comparator() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$pick$$inlined$thenBy$2
            @Override // java.util.Comparator
            public final int compare(T t4, T t5) {
                int previousCompare = comparator2.compare(t4, t5);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Pair it3 = (Pair) t4;
                String id = ((ScheduledTask) it3.getFirst()).getId();
                Pair it4 = (Pair) t5;
                return ComparisonsKt.compareValues(id, ((ScheduledTask) it4.getFirst()).getId());
            }
        });
        ScheduledTask t4 = (ScheduledTask) pair3.component1();
        String sid4 = (String) pair3.component2();
        return new ScheduledWait(sid4, t4.getId(), t4.getLabel(), null, runCounter(t4), null, 32, null);
    }

    public final Flow<ScheduledWait> observe(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ScheduledSessionHold scheduledSessionHold = ScheduledSessionHold.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Flow<List<ScheduledTask>> flowObserve = new ScheduledTaskStore(applicationContext).observe();
        Flow runningTaskIds = ScheduledSessionHold.INSTANCE.getRunningTaskIds();
        Flow jobs = AgentJobRegistry.INSTANCE.getJobs();
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        return FlowKt.distinctUntilChanged(scheduledSessionHold.windowed$app_githubDebug(FlowKt.combine(flowObserve, runningTaskIds, jobs, new BackgroundSettingsRepository(applicationContext2).getScheduledCountdownLead(), new AnonymousClass1(null)), new Function1() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return ScheduledWaitModel.observe$lambda$15((ScheduledSessionHold.Inputs) obj);
            }
        }, new Function1() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return Long.valueOf(ScheduledWaitModel.observe$lambda$16((ScheduledSessionHold.Inputs) obj));
            }
        }, new Function2() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$$ExternalSyntheticLambda5
            public final Object invoke(Object obj, Object obj2) {
                return ScheduledWaitModel.observe$lambda$18((ScheduledSessionHold.Inputs) obj, ((Long) obj2).longValue());
            }
        }));
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledWaitModel$observe$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledWait.kt */
    @Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u000b\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/scheduled/ScheduledSessionHold$Inputs;", "tasks", "", "Lcom/openminis/app/scheduled/ScheduledTask;", WebDownloads.RUNNING, "", "", "", "jobs", "Lcom/openminis/app/agent/jobs/AgentJob;", "lead"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledWaitModel$observe$1", f = "ScheduledWait.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function5<List<? extends ScheduledTask>, Map<String, ? extends Integer>, Map<String, ? extends AgentJob>, Integer, Continuation<? super ScheduledSessionHold.Inputs>, Object> {
        /* synthetic */ int I$0;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(5, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return invoke((List<ScheduledTask>) obj, (Map<String, Integer>) obj2, (Map<String, AgentJob>) obj3, ((Number) obj4).intValue(), (Continuation<? super ScheduledSessionHold.Inputs>) obj5);
        }

        public final Object invoke(List<ScheduledTask> list, Map<String, Integer> map, Map<String, AgentJob> map2, int i, Continuation<? super ScheduledSessionHold.Inputs> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = map;
            anonymousClass1.L$2 = map2;
            anonymousClass1.I$0 = i;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List tasks = (List) this.L$0;
                    Map running = (Map) this.L$1;
                    Map jobs = (Map) this.L$2;
                    int lead = this.I$0;
                    return new ScheduledSessionHold.Inputs(tasks, running.keySet(), jobs, BackgroundSettingsRepository.Companion.scheduledCountdownLeadMs(lead));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List observe$lambda$15(ScheduledSessionHold.Inputs it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTasks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long observe$lambda$16(ScheduledSessionHold.Inputs it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLeadMs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledWait observe$lambda$18(final ScheduledSessionHold.Inputs i, final long now) {
        Intrinsics.checkNotNullParameter(i, "i");
        return INSTANCE.pick(i.getTasks(), now, i.getLeadMs(), new Function1() { // from class: com.openminis.app.scheduled.ScheduledWaitModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScheduledWaitModel.observe$lambda$18$lambda$17(i, now, (String) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean observe$lambda$18$lambda$17(ScheduledSessionHold.Inputs $i, long $now, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ScheduledSessionHold.INSTANCE.upstreamUnfinished(it, $i.getTasks(), $i.getRunningIds(), $i.getJobs(), $now);
    }
}
