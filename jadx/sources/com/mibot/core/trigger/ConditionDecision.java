package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConditionCheck.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/trigger/ConditionDecision;", "", "fire", "", HelperHandoff.KEY_REASON, "", HelperHandoff.KEY_NEXT, "Lcom/mibot/core/trigger/TriggerDefinition;", "<init>", "(ZLjava/lang/String;Lcom/mibot/core/trigger/TriggerDefinition;)V", "getFire", "()Z", "getReason", "()Ljava/lang/String;", "getNext", "()Lcom/mibot/core/trigger/TriggerDefinition;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConditionDecision {
    private final boolean fire;
    private final TriggerDefinition next;
    private final String reason;

    public static /* synthetic */ ConditionDecision copy$default(ConditionDecision conditionDecision, boolean z, String str, TriggerDefinition triggerDefinition, int i, Object obj) {
        if ((i & 1) != 0) {
            z = conditionDecision.fire;
        }
        if ((i & 2) != 0) {
            str = conditionDecision.reason;
        }
        if ((i & 4) != 0) {
            triggerDefinition = conditionDecision.next;
        }
        return conditionDecision.copy(z, str, triggerDefinition);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFire() {
        return this.fire;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TriggerDefinition getNext() {
        return this.next;
    }

    public final ConditionDecision copy(boolean fire, String reason, TriggerDefinition next) {
        Intrinsics.checkNotNullParameter(next, "next");
        return new ConditionDecision(fire, reason, next);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConditionDecision)) {
            return false;
        }
        ConditionDecision conditionDecision = (ConditionDecision) other;
        return this.fire == conditionDecision.fire && Intrinsics.areEqual(this.reason, conditionDecision.reason) && Intrinsics.areEqual(this.next, conditionDecision.next);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.fire) * 31) + (this.reason == null ? 0 : this.reason.hashCode())) * 31) + this.next.hashCode();
    }

    public String toString() {
        return "ConditionDecision(fire=" + this.fire + ", reason=" + this.reason + ", next=" + this.next + ")";
    }

    public ConditionDecision(boolean fire, String reason, TriggerDefinition next) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.fire = fire;
        this.reason = reason;
        this.next = next;
    }

    public final boolean getFire() {
        return this.fire;
    }

    public final TriggerDefinition getNext() {
        return this.next;
    }

    public final String getReason() {
        return this.reason;
    }
}
