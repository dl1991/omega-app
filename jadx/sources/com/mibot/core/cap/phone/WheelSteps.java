package com.mibot.core.cap.phone;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WheelMath.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001!B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001dJ\"\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mibot/core/cap/phone/WheelSteps;", "", "target", "", "cap", "", "burst", "<init>", "(Ljava/lang/String;II)V", "value", "actions", "getActions", "()I", "numeric", "Ljava/lang/Integer;", "increasingForward", "", "calibrated", "modulus", "last", "lastAct", "Lcom/mibot/core/cap/phone/WheelSteps$Step$Act;", "reversals", "scanForward", "scanReversed", HelperHandoff.KEY_NEXT, "Lcom/mibot/core/cap/phone/WheelSteps$Step;", "current", "visible", "", "act", "forward", "count", "Step", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WheelSteps {
    private int actions;
    private final int burst;
    private boolean calibrated;
    private final int cap;
    private boolean increasingForward;
    private String last;
    private Step.Act lastAct;
    private Integer modulus;
    private final Integer numeric;
    private int reversals;
    private boolean scanForward;
    private boolean scanReversed;
    private final String target;

    /* JADX INFO: compiled from: WheelMath.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/cap/phone/WheelSteps$Step;", "", "Done", "Act", "Stop", "Lcom/mibot/core/cap/phone/WheelSteps$Step$Act;", "Lcom/mibot/core/cap/phone/WheelSteps$Step$Done;", "Lcom/mibot/core/cap/phone/WheelSteps$Step$Stop;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Step {

        /* JADX INFO: compiled from: WheelMath.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/phone/WheelSteps$Step$Done;", "Lcom/mibot/core/cap/phone/WheelSteps$Step;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Done implements Step {
            public static final Done INSTANCE = new Done();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Done)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 2054574333;
            }

            public String toString() {
                return "Done";
            }

            private Done() {
            }
        }

        /* JADX INFO: compiled from: WheelMath.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/cap/phone/WheelSteps$Step$Act;", "Lcom/mibot/core/cap/phone/WheelSteps$Step;", "forward", "", "count", "", "<init>", "(ZI)V", "getForward", "()Z", "getCount", "()I", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Act implements Step {
            private final int count;
            private final boolean forward;

            public static /* synthetic */ Act copy$default(Act act, boolean z, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    z = act.forward;
                }
                if ((i2 & 2) != 0) {
                    i = act.count;
                }
                return act.copy(z, i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getForward() {
                return this.forward;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            public final Act copy(boolean forward, int count) {
                return new Act(forward, count);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Act)) {
                    return false;
                }
                Act act = (Act) other;
                return this.forward == act.forward && this.count == act.count;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.forward) * 31) + Integer.hashCode(this.count);
            }

            public String toString() {
                return "Act(forward=" + this.forward + ", count=" + this.count + ")";
            }

            public Act(boolean forward, int count) {
                this.forward = forward;
                this.count = count;
            }

            public final int getCount() {
                return this.count;
            }

            public final boolean getForward() {
                return this.forward;
            }
        }

        /* JADX INFO: compiled from: WheelMath.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/phone/WheelSteps$Step$Stop;", "Lcom/mibot/core/cap/phone/WheelSteps$Step;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Stop implements Step {
            private final String reason;

            public static /* synthetic */ Stop copy$default(Stop stop, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = stop.reason;
                }
                return stop.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Stop copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Stop(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Stop) && Intrinsics.areEqual(this.reason, ((Stop) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Stop(reason=" + this.reason + ")";
            }

            public Stop(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    public WheelSteps(String target, int cap, int burst) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.target = target;
        this.cap = cap;
        this.burst = burst;
        this.numeric = WheelMath.INSTANCE.numericTarget(this.target);
        this.increasingForward = true;
        this.scanForward = true;
    }

    public /* synthetic */ WheelSteps(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 80 : i, (i3 & 4) != 0 ? 5 : i2);
    }

    public final int getActions() {
        return this.actions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Step next$default(WheelSteps wheelSteps, String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return wheelSteps.next(str, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Step next(String current, List<String> visible) {
        int i;
        Intrinsics.checkNotNullParameter(visible, "visible");
        if (WheelMath.INSTANCE.matches(current, this.target)) {
            return Step.Done.INSTANCE;
        }
        if (current == null) {
            return new Step.Stop("unknown_value");
        }
        Integer numModulus = WheelMath.INSTANCE.modulus(visible);
        if (numModulus != null) {
            this.modulus = Integer.valueOf(numModulus.intValue());
        }
        Step.Act act = this.lastAct;
        boolean z = false;
        Object[] objArr = act != null && Intrinsics.areEqual(current, this.last);
        if (this.actions >= this.cap) {
            return new Step.Stop("cap");
        }
        if (this.numeric != null && WheelMath.INSTANCE.number(current) != null) {
            if (act != null) {
                if (objArr == true) {
                    return new Step.Stop(this.modulus != null ? "not_moving" : "at_end");
                }
                Integer numMoved = WheelMath.INSTANCE.moved(this.last, current, this.modulus);
                if (!this.calibrated && numMoved != null && numMoved.intValue() != 0) {
                    this.calibrated = true;
                    if ((numMoved.intValue() > 0) != act.getForward()) {
                        this.increasingForward = false;
                    }
                }
            }
            WheelMath wheelMath = WheelMath.INSTANCE;
            Integer numNumber = WheelMath.INSTANCE.number(current);
            Intrinsics.checkNotNull(numNumber);
            int iDistance = wheelMath.distance(numNumber.intValue(), this.numeric.intValue(), this.modulus);
            if (!this.increasingForward) {
                iDistance = -iDistance;
            }
            boolean z2 = iDistance > 0;
            if (act != null && z2 != act.getForward()) {
                z = true;
            }
            if (z) {
                this.reversals++;
                if (this.reversals > 3) {
                    return new Step.Stop("overshoot");
                }
            }
            return act(z2, RangesKt.coerceAtMost(z ? 1 : Math.min(Math.abs(iDistance), this.burst), this.cap - this.actions), current);
        }
        int i2 = 0;
        Iterator<String> it = visible.iterator();
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), current)) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        int i3 = i2;
        int i4 = 0;
        Iterator<String> it2 = visible.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (WheelMath.INSTANCE.matches(it2.next(), this.target)) {
                    i = i4;
                    break;
                }
                i4++;
            } else {
                i = -1;
                break;
            }
        }
        int i5 = i;
        if (i3 >= 0 && i5 >= 0) {
            return act(i5 > i3, Math.min(Math.abs(i5 - i3), Math.min(this.burst, this.cap - this.actions)), current);
        }
        if (objArr != false) {
            if (this.scanReversed) {
                return new Step.Stop("at_end");
            }
            this.scanReversed = true;
            this.scanForward = !this.scanForward;
        }
        return act(this.scanForward, 1, current);
    }

    private final Step act(boolean forward, int count, String current) {
        Step.Act a = new Step.Act(forward, RangesKt.coerceAtLeast(count, 1));
        this.last = current;
        this.lastAct = a;
        this.actions += a.getCount();
        return a;
    }
}
