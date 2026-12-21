package com.mibot.core.cap.phone;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.UiStates;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WheelMath.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 '2\u00020\u0001:\u0002&'B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ6\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2\u0006\u0010!\u001a\u00020\u00052\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050 2\b\b\u0002\u0010#\u001a\u00020\u0005J&\u0010$\u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/mibot/core/cap/phone/WheelDrags;", "", "target", "", "rowHeight", "", "maxMoves", "maxStill", "<init>", "(Ljava/lang/String;III)V", "value", "itemHeight", "getItemHeight", "()I", "numeric", "Ljava/lang/Integer;", "started", "", "increasingForward", "directionKnown", "modulus", "last", "lastDrag", "Lcom/mibot/core/cap/phone/WheelDrags$Step$Drag;", "lastScanning", "scanForward", "scanReversed", "moves", "still", HelperHandoff.KEY_NEXT, "Lcom/mibot/core/cap/phone/WheelDrags$Step;", "items", "", UiStates.SELECTED, "centers", "dragged", "atEnd", "forward", "Step", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WheelDrags {

    @Deprecated
    public static final double BOOST = 0.6d;
    private static final Companion Companion = new Companion(null);
    private boolean directionKnown;
    private boolean increasingForward;
    private int itemHeight;
    private String last;
    private Step.Drag lastDrag;
    private boolean lastScanning;
    private final int maxMoves;
    private final int maxStill;
    private Integer modulus;
    private int moves;
    private final Integer numeric;
    private boolean scanForward;
    private boolean scanReversed;
    private boolean started;
    private int still;
    private final String target;

    /* JADX INFO: compiled from: WheelMath.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/cap/phone/WheelDrags$Step;", "", "Done", "Drag", "Stop", "Lcom/mibot/core/cap/phone/WheelDrags$Step$Done;", "Lcom/mibot/core/cap/phone/WheelDrags$Step$Drag;", "Lcom/mibot/core/cap/phone/WheelDrags$Step$Stop;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Step {

        /* JADX INFO: compiled from: WheelMath.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/phone/WheelDrags$Step$Done;", "Lcom/mibot/core/cap/phone/WheelDrags$Step;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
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
                return 1939118485;
            }

            public String toString() {
                return "Done";
            }

            private Done() {
            }
        }

        /* JADX INFO: compiled from: WheelMath.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/cap/phone/WheelDrags$Step$Drag;", "Lcom/mibot/core/cap/phone/WheelDrags$Step;", "steps", "", "boost", "", "slow", "", "<init>", "(IDZ)V", "getSteps", "()I", "getBoost", "()D", "getSlow", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Drag implements Step {
            private final double boost;
            private final boolean slow;
            private final int steps;

            public static /* synthetic */ Drag copy$default(Drag drag, int i, double d, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = drag.steps;
                }
                if ((i2 & 2) != 0) {
                    d = drag.boost;
                }
                if ((i2 & 4) != 0) {
                    z = drag.slow;
                }
                return drag.copy(i, d, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getSteps() {
                return this.steps;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final double getBoost() {
                return this.boost;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getSlow() {
                return this.slow;
            }

            public final Drag copy(int steps, double boost, boolean slow) {
                return new Drag(steps, boost, slow);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Drag)) {
                    return false;
                }
                Drag drag = (Drag) other;
                return this.steps == drag.steps && Double.compare(this.boost, drag.boost) == 0 && this.slow == drag.slow;
            }

            public int hashCode() {
                return (((Integer.hashCode(this.steps) * 31) + Double.hashCode(this.boost)) * 31) + Boolean.hashCode(this.slow);
            }

            public String toString() {
                return "Drag(steps=" + this.steps + ", boost=" + this.boost + ", slow=" + this.slow + ")";
            }

            public Drag(int steps, double boost, boolean slow) {
                this.steps = steps;
                this.boost = boost;
                this.slow = slow;
            }

            public final double getBoost() {
                return this.boost;
            }

            public final boolean getSlow() {
                return this.slow;
            }

            public final int getSteps() {
                return this.steps;
            }
        }

        /* JADX INFO: compiled from: WheelMath.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/cap/phone/WheelDrags$Step$Stop;", "Lcom/mibot/core/cap/phone/WheelDrags$Step;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    public WheelDrags(String target, int rowHeight, int maxMoves, int maxStill) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.target = target;
        this.maxMoves = maxMoves;
        this.maxStill = maxStill;
        this.itemHeight = RangesKt.coerceAtLeast(rowHeight, 1);
        this.numeric = WheelMath.INSTANCE.numericTarget(this.target);
        this.increasingForward = true;
        this.scanForward = true;
    }

    public /* synthetic */ WheelDrags(String str, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i4 & 4) != 0 ? 5 : i2, (i4 & 8) != 0 ? 3 : i3);
    }

    public final int getItemHeight() {
        return this.itemHeight;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Step next$default(WheelDrags wheelDrags, List list, int i, List list2, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return wheelDrags.next(list, i, list2, i2);
    }

    public final Step next(List<String> items, int selected, List<Integer> centers, int dragged) {
        int steps;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(centers, "centers");
        String current = (String) CollectionsKt.getOrNull(items, selected);
        if (WheelMath.INSTANCE.matches(current, this.target)) {
            return Step.Done.INSTANCE;
        }
        if (items.isEmpty()) {
            return new Step.Stop("unknown_value");
        }
        if (!this.started) {
            this.started = true;
            Integer numItemHeight = WheelMath.INSTANCE.itemHeight(centers);
            if (numItemHeight != null) {
                this.itemHeight = numItemHeight.intValue();
            }
        }
        Integer numModulus = WheelMath.INSTANCE.modulus(items);
        if (numModulus != null) {
            this.modulus = Integer.valueOf(numModulus.intValue());
        }
        Step.Drag prev = this.lastDrag;
        if (prev != null) {
            if (Intrinsics.areEqual(current, this.last)) {
                if (!atEnd(items, selected, prev.getSteps() > 0)) {
                    this.still++;
                } else {
                    if (!this.lastScanning || this.scanReversed) {
                        return new Step.Stop("at_end");
                    }
                    this.scanReversed = true;
                    this.scanForward = !this.scanForward;
                }
            } else {
                this.still = 0;
                this.moves++;
                Integer moved = WheelMath.INSTANCE.moved(this.last, current, this.modulus);
                if (moved != null && moved.intValue() != 0) {
                    if (!this.directionKnown && this.numeric != null) {
                        this.directionKnown = true;
                        if ((moved.intValue() > 0) != (dragged > 0)) {
                            this.increasingForward = false;
                        }
                    }
                    Integer numCalibrated = WheelMath.INSTANCE.calibrated(dragged, moved.intValue());
                    if (numCalibrated != null) {
                        this.itemHeight = numCalibrated.intValue();
                    }
                }
            }
        }
        if (this.still >= this.maxStill) {
            return new Step.Stop("not_moving");
        }
        if (this.moves >= this.maxMoves) {
            return new Step.Stop("not_reached");
        }
        Integer planned = WheelMath.INSTANCE.stepsTo(items, selected, this.target, this.increasingForward, this.modulus);
        if (planned != null && planned.intValue() == 0) {
            return new Step.Stop("not_reached");
        }
        this.lastScanning = planned == null;
        if (planned != null) {
            steps = planned.intValue();
        } else {
            steps = RangesKt.coerceAtLeast(items.size() - 1, 1) * (this.scanForward ? 1 : -1);
        }
        this.last = current;
        double d = 1.0d;
        if (Math.abs(steps) <= 1) {
            d = 1.0d + (((double) this.still) * 0.6d);
        }
        double boost = d;
        Step.Drag it = new Step.Drag(steps, boost, this.still % 2 == 0);
        this.lastDrag = it;
        return it;
    }

    private final boolean atEnd(List<String> items, int selected, boolean forward) {
        if (this.modulus == null && items.size() >= 2) {
            if (selected >= 0 && selected < items.size()) {
                if (forward) {
                    if (selected != CollectionsKt.getLastIndex(items)) {
                        return false;
                    }
                } else if (selected != 0) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: WheelMath.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/cap/phone/WheelDrags$Companion;", "", "<init>", "()V", "BOOST", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
