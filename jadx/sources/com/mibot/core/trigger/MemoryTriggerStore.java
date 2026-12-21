package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\tJ\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0013\u0010\u0016\u001a\r\u0012\t\u0012\u00070\t¢\u0006\u0002\b\u00180\u0017H\u0016J\u0013\u0010\u0019\u001a\r\u0012\t\u0012\u00070\f¢\u0006\u0002\b\u00180\u0017H\u0016J*\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u001eH\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\"\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010&\u001a\u00020\u000fH\u0016R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/mibot/core/trigger/MemoryTriggerStore;", "Lcom/mibot/core/trigger/TriggerStore;", "initial", "Lcom/mibot/core/trigger/TriggerSnapshot;", "<init>", "(Lcom/mibot/core/trigger/TriggerSnapshot;)V", "triggers", "Ljava/util/LinkedHashMap;", "", "Lcom/mibot/core/trigger/TriggerDefinition;", "Lkotlin/collections/LinkedHashMap;", "ledger", "Lcom/mibot/core/trigger/TriggerWindow;", "snapshot", "upsert", "", "trigger", "edit", "", "remove", "id", "get", "all", "", "Lkotlin/jvm/internal/EnhancedNullability;", "windows", "claimDue", "nowMs", "", "eligible", "Lkotlin/Function1;", "claimNow", "mark", "key", "state", "Lcom/mibot/core/trigger/TriggerWindowState;", HelperHandoff.KEY_REASON, "pruneCompleted", "retireDeliveredOneShots", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryTriggerStore implements TriggerStore {
    private final LinkedHashMap<String, TriggerWindow> ledger;
    private final LinkedHashMap<String, TriggerDefinition> triggers;

    /* JADX WARN: Multi-variable type inference failed */
    public MemoryTriggerStore() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MemoryTriggerStore(TriggerSnapshot initial) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        this.triggers = new LinkedHashMap<>();
        this.ledger = new LinkedHashMap<>();
        Iterable $this$forEach$iv = initial.getTriggers();
        for (Object element$iv : $this$forEach$iv) {
            TriggerDefinition it = (TriggerDefinition) element$iv;
            this.triggers.put(it.getId(), it);
        }
        Iterable $this$forEach$iv2 = initial.getWindows();
        for (Object element$iv2 : $this$forEach$iv2) {
            TriggerWindow it2 = (TriggerWindow) element$iv2;
            this.ledger.put(it2.getKey(), it2);
        }
    }

    public /* synthetic */ MemoryTriggerStore(TriggerSnapshot triggerSnapshot, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TriggerSnapshot(CollectionsKt.emptyList(), CollectionsKt.emptyList()) : triggerSnapshot);
    }

    public final synchronized TriggerSnapshot snapshot() {
        List list;
        Collection<TriggerWindow> collectionValues;
        Collection<TriggerDefinition> collectionValues2 = this.triggers.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        list = CollectionsKt.toList(collectionValues2);
        collectionValues = this.ledger.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return new TriggerSnapshot(list, CollectionsKt.toList(collectionValues));
    }

    @Override // com.mibot.core.trigger.TriggerStore
    public synchronized void upsert(TriggerDefinition trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.triggers.put(trigger.getId(), trigger);
    }

    public final synchronized boolean edit(TriggerDefinition trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        TriggerDefinition previous = this.triggers.get(trigger.getId());
        if (previous == null) {
            return false;
        }
        if (previous.getConditionGoal() != null) {
            Iterable iterableValues = this.ledger.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable $this$filter$iv = iterableValues;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                TriggerWindow it = (TriggerWindow) element$iv$iv;
                if (Intrinsics.areEqual(it.getTriggerId(), trigger.getId()) && (it.getState() == TriggerWindowState.Claimed || it.getState() == TriggerWindowState.Dispatched)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$forEach$iv = (List) destination$iv$iv;
            for (Object element$iv : $this$forEach$iv) {
                mark(((TriggerWindow) element$iv).getKey(), TriggerWindowState.Skipped, ConditionCheckKt.CONDITION_PLAN_EDITED);
            }
        }
        this.triggers.put(trigger.getId(), ConditionCheckKt.withConditionHistoryFrom(trigger, previous));
        return true;
    }

    @Override // com.mibot.core.trigger.TriggerStore
    public synchronized void remove(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.triggers.remove(id);
        Set<Map.Entry<String, TriggerWindow>> setEntrySet = this.ledger.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.mibot.core.trigger.MemoryTriggerStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MemoryTriggerStore.remove$lambda$4(id, (Map.Entry) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean remove$lambda$4(String $id, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(((TriggerWindow) it.getValue()).getTriggerId(), $id);
    }

    @Override // com.mibot.core.trigger.TriggerStore
    public synchronized TriggerDefinition get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.triggers.get(id);
    }

    @Override // com.mibot.core.trigger.TriggerStore
    public synchronized List<TriggerDefinition> all() {
        Collection<TriggerDefinition> collectionValues;
        collectionValues = this.triggers.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    @Override // com.mibot.core.trigger.TriggerStore
    public synchronized List<TriggerWindow> windows() {
        Collection<TriggerWindow> collectionValues;
        collectionValues = this.ledger.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011b A[Catch: all -> 0x0289, TryCatch #0 {, blocks: (B:4:0x0007, B:5:0x0027, B:7:0x002d, B:9:0x003d, B:11:0x0045, B:17:0x0053, B:18:0x0057, B:19:0x0072, B:21:0x0078, B:22:0x0088, B:23:0x00ae, B:25:0x00b4, B:27:0x00c2, B:29:0x00cc, B:31:0x00d4, B:33:0x0101, B:39:0x011b, B:41:0x0127, B:42:0x0150, B:44:0x0156, B:48:0x0178, B:50:0x01bb, B:54:0x026e, B:52:0x01fe, B:53:0x023d, B:47:0x016d, B:55:0x027e), top: B:61:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x011e A[SYNTHETIC] */
    @Override // com.mibot.core.trigger.TriggerStore
    public synchronized List<TriggerWindow> claimDue(long nowMs, Function1<? super TriggerDefinition, Boolean> eligible) {
        Collection destination$iv$iv;
        TriggerDefinition triggerDefinitionCopy;
        Iterable $this$filter$iv;
        int $i$f$filter;
        Iterable $this$filterTo$iv$iv;
        boolean z;
        Intrinsics.checkNotNullParameter(eligible, "eligible");
        Iterable $this$filter$iv2 = this.ledger.values();
        Intrinsics.checkNotNullExpressionValue($this$filter$iv2, "<get-values>(...)");
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            TriggerWindow it = (TriggerWindow) element$iv$iv;
            if (it.getState() == TriggerWindowState.Claimed || it.getState() == TriggerWindowState.Dispatched || it.getState() == TriggerWindowState.ActionDispatched) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv3.add(((TriggerWindow) item$iv$iv).getTriggerId());
        }
        Set active = CollectionsKt.toSet((List) destination$iv$iv3);
        Iterable iterableValues = this.triggers.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv3 = iterableValues;
        int $i$f$filter2 = 0;
        Collection destination$iv$iv4 = new ArrayList();
        Iterable $this$filterTo$iv$iv2 = $this$filter$iv3;
        for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
            TriggerDefinition it2 = (TriggerDefinition) element$iv$iv2;
            if (!it2.getEnabled() || active.contains(it2.getId()) || it2.getNextAtMs() > nowMs) {
                $this$filter$iv = $this$filter$iv3;
                $i$f$filter = $i$f$filter2;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
            } else {
                $this$filter$iv = $this$filter$iv3;
                $i$f$filter = $i$f$filter2;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                if (this.ledger.get(it2.getId() + ":" + it2.getNextAtMs()) == null) {
                    Intrinsics.checkNotNull(it2);
                    z = eligible.invoke(it2).booleanValue();
                }
                if (z) {
                    destination$iv$iv4.add(element$iv$iv2);
                }
                $this$filter$iv3 = $this$filter$iv;
                $i$f$filter2 = $i$f$filter;
                $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
            }
            if (z) {
                destination$iv$iv4.add(element$iv$iv2);
            }
            $this$filter$iv3 = $this$filter$iv;
            $i$f$filter2 = $i$f$filter;
            $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
        }
        Iterable due = (List) destination$iv$iv4;
        Iterable $this$map$iv2 = due;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            TriggerDefinition t = (TriggerDefinition) item$iv$iv2;
            Long interval = t.getIntervalMs();
            long missed = interval == null ? 0L : (nowMs - t.getNextAtMs()) / interval.longValue();
            Collection destination$iv$iv5 = destination$iv$iv;
            Iterable $this$map$iv3 = $this$map$iv2;
            Set active2 = active;
            TriggerWindow window = new TriggerWindow(t.getId(), t.getNextAtMs(), nowMs, missed, (TriggerWindowState) null, (String) null, 48, (DefaultConstructorMarker) null);
            this.ledger.put(window.getKey(), window);
            LinkedHashMap<String, TriggerDefinition> linkedHashMap = this.triggers;
            String id = t.getId();
            if (t.getCalendarTime() != null) {
                String calendarTime = t.getCalendarTime();
                String calendarZone = t.getCalendarZone();
                Intrinsics.checkNotNull(calendarZone);
                triggerDefinitionCopy = t.copy((327679 & 1) != 0 ? t.id : null, (327679 & 2) != 0 ? t.threadId : null, (327679 & 4) != 0 ? t.goal : null, (327679 & 8) != 0 ? t.nextAtMs : TriggersKt.nextCalendarAt(calendarTime, calendarZone, t.getCalendarDays(), nowMs), (327679 & 16) != 0 ? t.intervalMs : null, (327679 & 32) != 0 ? t.conditionGoal : null, (327679 & 64) != 0 ? t.enabled : false, (327679 & 128) != 0 ? t.idleOnly : false, (327679 & 256) != 0 ? t.lastConditionMet : null, (327679 & 512) != 0 ? t.reminderText : null, (327679 & 1024) != 0 ? t.calendarTime : null, (327679 & 2048) != 0 ? t.calendarZone : null, (327679 & 4096) != 0 ? t.calendarDays : null, (327679 & 8192) != 0 ? t.notifyWhen : null, (327679 & 16384) != 0 ? t.cooldownMs : null, (327679 & 32768) != 0 ? t.lastValue : null, (327679 & 65536) != 0 ? t.baselineValue : null, (327679 & 131072) != 0 ? t.baselineAtMs : null, (327679 & 262144) != 0 ? t.lastFiredAtMs : null);
            } else {
                triggerDefinitionCopy = interval != null ? t.copy((327679 & 1) != 0 ? t.id : null, (327679 & 2) != 0 ? t.threadId : null, (327679 & 4) != 0 ? t.goal : null, (327679 & 8) != 0 ? t.nextAtMs : t.getNextAtMs() + ((missed + 1) * interval.longValue()), (327679 & 16) != 0 ? t.intervalMs : null, (327679 & 32) != 0 ? t.conditionGoal : null, (327679 & 64) != 0 ? t.enabled : false, (327679 & 128) != 0 ? t.idleOnly : false, (327679 & 256) != 0 ? t.lastConditionMet : null, (327679 & 512) != 0 ? t.reminderText : null, (327679 & 1024) != 0 ? t.calendarTime : null, (327679 & 2048) != 0 ? t.calendarZone : null, (327679 & 4096) != 0 ? t.calendarDays : null, (327679 & 8192) != 0 ? t.notifyWhen : null, (327679 & 16384) != 0 ? t.cooldownMs : null, (327679 & 32768) != 0 ? t.lastValue : null, (327679 & 65536) != 0 ? t.baselineValue : null, (327679 & 131072) != 0 ? t.baselineAtMs : null, (327679 & 262144) != 0 ? t.lastFiredAtMs : null) : t.copy((327679 & 1) != 0 ? t.id : null, (327679 & 2) != 0 ? t.threadId : null, (327679 & 4) != 0 ? t.goal : null, (327679 & 8) != 0 ? t.nextAtMs : 0L, (327679 & 16) != 0 ? t.intervalMs : null, (327679 & 32) != 0 ? t.conditionGoal : null, (327679 & 64) != 0 ? t.enabled : false, (327679 & 128) != 0 ? t.idleOnly : false, (327679 & 256) != 0 ? t.lastConditionMet : null, (327679 & 512) != 0 ? t.reminderText : null, (327679 & 1024) != 0 ? t.calendarTime : null, (327679 & 2048) != 0 ? t.calendarZone : null, (327679 & 4096) != 0 ? t.calendarDays : null, (327679 & 8192) != 0 ? t.notifyWhen : null, (327679 & 16384) != 0 ? t.cooldownMs : null, (327679 & 32768) != 0 ? t.lastValue : null, (327679 & 65536) != 0 ? t.baselineValue : null, (327679 & 131072) != 0 ? t.baselineAtMs : null, (327679 & 262144) != 0 ? t.lastFiredAtMs : null);
            }
            linkedHashMap.put(id, triggerDefinitionCopy);
            destination$iv$iv5.add(window);
            destination$iv$iv = destination$iv$iv5;
            $this$map$iv2 = $this$map$iv3;
            active = active2;
        }
        return (List) destination$iv$iv;
    }

    @Override // com.mibot.core.trigger.TriggerStore
    public synchronized TriggerWindow claimNow(String id, long nowMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.triggers.get(id) != null) {
            Iterable iterableValues = this.ledger.values();
            Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
            Iterable<TriggerWindow> $this$any$iv = iterableValues;
            boolean z = false;
            if (!((Collection) $this$any$iv).isEmpty()) {
                for (TriggerWindow it : $this$any$iv) {
                    if (Intrinsics.areEqual(it.getTriggerId(), id) && SetsKt.setOf((Object[]) new TriggerWindowState[]{TriggerWindowState.Claimed, TriggerWindowState.Dispatched, TriggerWindowState.ActionDispatched}).contains(it.getState())) {
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                Sequence $this$first$iv = SequencesKt.generateSequence(Long.valueOf(nowMs), (Function1<? super Long, ? extends Long>) new Function1() { // from class: com.mibot.core.trigger.MemoryTriggerStore$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MemoryTriggerStore.claimNow$lambda$10(((Long) obj).longValue());
                    }
                });
                for (Object element$iv : $this$first$iv) {
                    if (!this.ledger.containsKey(id + ":" + ((Number) element$iv).longValue())) {
                        long at = ((Number) element$iv).longValue();
                        TriggerWindow it2 = new TriggerWindow(id, at, nowMs, 0L, (TriggerWindowState) null, (String) null, 56, (DefaultConstructorMarker) null);
                        this.ledger.put(it2.getKey(), it2);
                        return it2;
                    }
                }
                throw new NoSuchElementException("Sequence contains no element matching the predicate.");
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long claimNow$lambda$10(long it) {
        return Long.valueOf(1 + it);
    }

    @Override // com.mibot.core.trigger.TriggerStore
    public synchronized boolean mark(String key, TriggerWindowState state, String reason) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(state, "state");
        TriggerWindow old = this.ledger.get(key);
        if (old == null) {
            return false;
        }
        if (old.getState() != TriggerWindowState.Delivered && old.getState() != TriggerWindowState.Skipped && old.getState() != TriggerWindowState.Failed) {
            this.ledger.put(key, old.copy((15 & 1) != 0 ? old.triggerId : null, (15 & 2) != 0 ? old.dueAtMs : 0L, (15 & 4) != 0 ? old.claimedAtMs : 0L, (15 & 8) != 0 ? old.missedIntervals : 0L, (15 & 16) != 0 ? old.state : state, (15 & 32) != 0 ? old.reason : reason));
            if (state == TriggerWindowState.Delivered || state == TriggerWindowState.Skipped || state == TriggerWindowState.Failed || state == TriggerWindowState.Unknown) {
                pruneCompleted(old.getTriggerId());
            }
            return true;
        }
        return false;
    }

    private final void pruneCompleted(String id) {
        Iterable iterableValues = this.ledger.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            TriggerWindow it = (TriggerWindow) element$iv$iv;
            boolean z = false;
            if (Intrinsics.areEqual(it.getTriggerId(), id) && SetsKt.setOf((Object[]) new TriggerWindowState[]{TriggerWindowState.Delivered, TriggerWindowState.Skipped, TriggerWindowState.Failed, TriggerWindowState.Unknown}).contains(it.getState())) {
                z = true;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        Iterable $this$forEach$iv = CollectionsKt.drop(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.trigger.MemoryTriggerStore$pruneCompleted$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                TriggerWindow it2 = (TriggerWindow) t2;
                TriggerWindow it3 = (TriggerWindow) t;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getDueAtMs()), Long.valueOf(it3.getDueAtMs()));
            }
        }), 100);
        for (Object element$iv : $this$forEach$iv) {
            this.ledger.remove(((TriggerWindow) element$iv).getKey());
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    @Override // com.mibot.core.trigger.TriggerStore
    public synchronized void retireDeliveredOneShots() {
        boolean z;
        boolean z2;
        Iterable iterableValues = this.triggers.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$filter$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            TriggerDefinition it = (TriggerDefinition) element$iv$iv;
            if (it.getIntervalMs() == null && it.getCalendarTime() == null) {
                Iterable iterableValues2 = this.ledger.values();
                Intrinsics.checkNotNullExpressionValue(iterableValues2, "<get-values>(...)");
                Iterable $this$any$iv = iterableValues2;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv = it2.next();
                        TriggerWindow w = (TriggerWindow) element$iv;
                        if (Intrinsics.areEqual(w.getTriggerId(), it.getId()) && w.getDueAtMs() == it.getNextAtMs() && w.getState() == TriggerWindowState.Delivered) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add(((TriggerDefinition) item$iv$iv).getId());
        }
        Iterable retired = (List) destination$iv$iv2;
        Iterable $this$forEach$iv = retired;
        for (Object element$iv2 : $this$forEach$iv) {
            final String id = (String) element$iv2;
            this.triggers.remove(id);
            Set<Map.Entry<String, TriggerWindow>> setEntrySet = this.ledger.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.mibot.core.trigger.MemoryTriggerStore$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MemoryTriggerStore.retireDeliveredOneShots$lambda$20$lambda$19(id, (Map.Entry) obj));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean retireDeliveredOneShots$lambda$20$lambda$19(String $id, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(((TriggerWindow) it.getValue()).getTriggerId(), $id);
    }
}
