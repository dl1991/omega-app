package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0006J\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006J\u001e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/trigger/TriggerEngine;", "", "store", "Lcom/mibot/core/trigger/TriggerStore;", "scheduleAlarm", "Lkotlin/Function1;", "", "", "isIdle", "Lkotlin/Function0;", "", "idleRetryMs", "dispatch", "Lkotlin/Function2;", "Lcom/mibot/core/trigger/TriggerDefinition;", "Lcom/mibot/core/trigger/TriggerWindow;", "<init>", "(Lcom/mibot/core/trigger/TriggerStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;JLkotlin/jvm/functions/Function2;)V", "rearm", "nowMs", "setEnabled", "id", "", "enabled", "rezone", "fromZone", "toZone", "Ljava/time/ZoneId;", "fire", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TriggerEngine {
    private final Function2<TriggerDefinition, TriggerWindow, Unit> dispatch;
    private final long idleRetryMs;
    private final Function0<Boolean> isIdle;
    private final Function1<Long, Unit> scheduleAlarm;
    private final TriggerStore store;

    /* JADX WARN: Multi-variable type inference failed */
    public TriggerEngine(TriggerStore store, Function1<? super Long, Unit> scheduleAlarm, Function0<Boolean> isIdle, long idleRetryMs, Function2<? super TriggerDefinition, ? super TriggerWindow, Unit> dispatch) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(scheduleAlarm, "scheduleAlarm");
        Intrinsics.checkNotNullParameter(isIdle, "isIdle");
        Intrinsics.checkNotNullParameter(dispatch, "dispatch");
        this.store = store;
        this.scheduleAlarm = scheduleAlarm;
        this.isIdle = isIdle;
        this.idleRetryMs = idleRetryMs;
        this.dispatch = dispatch;
    }

    public /* synthetic */ TriggerEngine(TriggerStore triggerStore, Function1 function1, Function0 function0, long j, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function0 function3;
        long j2;
        if ((i & 4) == 0) {
            function3 = function0;
        } else {
            function3 = new Function0() { // from class: com.mibot.core.trigger.TriggerEngine$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TriggerEngine._init_$lambda$0());
                }
            };
        }
        if ((i & 8) == 0) {
            j2 = j;
        } else {
            j2 = 60000;
        }
        this(triggerStore, function1, function3, j2, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return true;
    }

    public final void rearm(long nowMs) {
        Long l;
        Iterable $this$filter$iv = this.store.windows();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((TriggerWindow) element$iv$iv).getState() == TriggerWindowState.Claimed) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            this.store.mark(((TriggerWindow) element$iv).getKey(), TriggerWindowState.Unknown, "process restarted before dispatch confirmation");
        }
        boolean idle = this.isIdle.invoke().booleanValue();
        List<TriggerWindow> listWindows = this.store.windows();
        List<TriggerWindow> $this$filter$iv2 = listWindows;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            TriggerWindow it = (TriggerWindow) element$iv$iv2;
            if (it.getState() == TriggerWindowState.Claimed || it.getState() == TriggerWindowState.Dispatched || it.getState() == TriggerWindowState.ActionDispatched) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv3.add(((TriggerWindow) item$iv$iv).getTriggerId());
        }
        Set active = CollectionsKt.toSet((List) destination$iv$iv3);
        Function1<Long, Unit> function1 = this.scheduleAlarm;
        Iterable $this$filter$iv3 = this.store.all();
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv3) {
            TriggerDefinition it2 = (TriggerDefinition) element$iv$iv3;
            if (it2.getEnabled() && (active.contains(it2.getId()) || !TriggersKt.slotTaken(it2, listWindows))) {
                destination$iv$iv4.add(element$iv$iv3);
            }
        }
        Iterator it3 = ((List) destination$iv$iv4).iterator();
        if (it3.hasNext()) {
            TriggerDefinition it4 = (TriggerDefinition) it3.next();
            Long lValueOf = Long.valueOf(active.contains(it4.getId()) ? nowMs + this.idleRetryMs : Math.max((!it4.getIdleOnly() || idle) ? nowMs : nowMs + this.idleRetryMs, it4.getNextAtMs()));
            while (it3.hasNext()) {
                TriggerDefinition it5 = (TriggerDefinition) it3.next();
                Long lValueOf2 = Long.valueOf(active.contains(it5.getId()) ? nowMs + this.idleRetryMs : Math.max((!it5.getIdleOnly() || idle) ? nowMs : nowMs + this.idleRetryMs, it5.getNextAtMs()));
                if (lValueOf.compareTo(lValueOf2) > 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        function1.invoke(l);
    }

    public final boolean setEnabled(String id, boolean enabled, long nowMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        TriggerDefinition trigger = this.store.get(id);
        if (trigger == null) {
            return false;
        }
        if (enabled && TriggersKt.slotTaken(trigger, this.store.windows())) {
            return false;
        }
        this.store.upsert(trigger.copy((327679 & 1) != 0 ? trigger.id : null, (327679 & 2) != 0 ? trigger.threadId : null, (327679 & 4) != 0 ? trigger.goal : null, (327679 & 8) != 0 ? trigger.nextAtMs : 0L, (327679 & 16) != 0 ? trigger.intervalMs : null, (327679 & 32) != 0 ? trigger.conditionGoal : null, (327679 & 64) != 0 ? trigger.enabled : enabled, (327679 & 128) != 0 ? trigger.idleOnly : false, (327679 & 256) != 0 ? trigger.lastConditionMet : null, (327679 & 512) != 0 ? trigger.reminderText : null, (327679 & 1024) != 0 ? trigger.calendarTime : null, (327679 & 2048) != 0 ? trigger.calendarZone : null, (327679 & 4096) != 0 ? trigger.calendarDays : null, (327679 & 8192) != 0 ? trigger.notifyWhen : null, (327679 & 16384) != 0 ? trigger.cooldownMs : null, (327679 & 32768) != 0 ? trigger.lastValue : null, (327679 & 65536) != 0 ? trigger.baselineValue : null, (327679 & 131072) != 0 ? trigger.baselineAtMs : null, (327679 & 262144) != 0 ? trigger.lastFiredAtMs : null));
        rearm(nowMs);
        return true;
    }

    public final void rezone(long nowMs, String fromZone, ZoneId toZone) {
        Intrinsics.checkNotNullParameter(fromZone, "fromZone");
        Intrinsics.checkNotNullParameter(toZone, "toZone");
        if (Intrinsics.areEqual(fromZone, toZone.getId())) {
            return;
        }
        Iterable $this$filter$iv = this.store.all();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            TriggerDefinition it = (TriggerDefinition) element$iv$iv;
            if (it.getEnabled() && it.getCalendarTime() != null && Intrinsics.areEqual(it.getCalendarZone(), fromZone)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            TriggerDefinition t = (TriggerDefinition) element$iv;
            TriggerStore triggerStore = this.store;
            String id = toZone.getId();
            String calendarTime = t.getCalendarTime();
            Intrinsics.checkNotNull(calendarTime);
            String id2 = toZone.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            triggerStore.upsert(t.copy((327679 & 1) != 0 ? t.id : null, (327679 & 2) != 0 ? t.threadId : null, (327679 & 4) != 0 ? t.goal : null, (327679 & 8) != 0 ? t.nextAtMs : TriggersKt.nextCalendarAt(calendarTime, id2, t.getCalendarDays(), nowMs), (327679 & 16) != 0 ? t.intervalMs : null, (327679 & 32) != 0 ? t.conditionGoal : null, (327679 & 64) != 0 ? t.enabled : false, (327679 & 128) != 0 ? t.idleOnly : false, (327679 & 256) != 0 ? t.lastConditionMet : null, (327679 & 512) != 0 ? t.reminderText : null, (327679 & 1024) != 0 ? t.calendarTime : null, (327679 & 2048) != 0 ? t.calendarZone : id, (327679 & 4096) != 0 ? t.calendarDays : null, (327679 & 8192) != 0 ? t.notifyWhen : null, (327679 & 16384) != 0 ? t.cooldownMs : null, (327679 & 32768) != 0 ? t.lastValue : null, (327679 & 65536) != 0 ? t.baselineValue : null, (327679 & 131072) != 0 ? t.baselineAtMs : null, (327679 & 262144) != 0 ? t.lastFiredAtMs : null));
        }
        rearm(nowMs);
    }

    public final void fire(long nowMs) {
        final boolean idle = this.isIdle.invoke().booleanValue();
        Iterable $this$forEach$iv = this.store.claimDue(nowMs, new Function1() { // from class: com.mibot.core.trigger.TriggerEngine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TriggerEngine.fire$lambda$9(idle, (TriggerDefinition) obj));
            }
        });
        for (Object element$iv : $this$forEach$iv) {
            TriggerWindow window = (TriggerWindow) element$iv;
            TriggerDefinition trigger = this.store.get(window.getTriggerId());
            if (trigger != null) {
                try {
                    this.dispatch.invoke(trigger, window);
                    TriggerStore.DefaultImpls.mark$default(this.store, window.getKey(), TriggerWindowState.Dispatched, null, 4, null);
                } catch (Exception e) {
                    this.store.mark(window.getKey(), TriggerWindowState.Unknown, Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName());
                }
            }
        }
        rearm(nowMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fire$lambda$9(boolean $idle, TriggerDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.getIdleOnly() || $idle;
    }
}
