package com.mibot.core.guard;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuardRules.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002-.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\nJ\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0018J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0018J\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0018J%\u0010\u001b\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0002\u0010\u001eJ.\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\nJ\u0016\u0010%\u001a\u0004\u0018\u00010&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\bJ\u0018\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/mibot/core/guard/GuardRules;", "", "<init>", "()V", "LOOP_WINDOW", "", "DEFAULT_BUDGET", "repeatLadder", "", "diagnostic", "", "NO_EFFECT_LADDER", "getNO_EFFECT_LADDER", "()Ljava/util/List;", "REREAD_LADDER", "getREREAD_LADDER", "FAILURE_LADDER", "getFAILURE_LADDER", "UNRECOVERABLE_LADDER", "getUNRECOVERABLE_LADDER", "FAILURE_WAYS_OUT", "MAX_CYCLE", "sameStateLadder", "budget", "(Ljava/lang/Integer;)Ljava/util/List;", "cycleLadder", "noNewStateLadder", "lateStop", "divisor", "floor", "(Ljava/lang/Integer;II)I", "climb", "Lcom/mibot/core/guard/GuardRules$Rung;", "count", "ladder", "warnedAt", "canStop", "cycle", "Lcom/mibot/core/guard/GuardRules$Cycle;", "trail", "", "failures", "Lcom/mibot/core/guard/Severity;", "consecutive", "unrecoverable", "Rung", "Cycle", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GuardRules {
    public static final int DEFAULT_BUDGET = 60;
    public static final int FAILURE_WAYS_OUT = 4;
    public static final int LOOP_WINDOW = 16;
    public static final int MAX_CYCLE = 3;
    public static final GuardRules INSTANCE = new GuardRules();
    private static final List<Integer> NO_EFFECT_LADDER = CollectionsKt.listOf((Object[]) new Integer[]{3, 6, 9, 12});
    private static final List<Integer> REREAD_LADDER = CollectionsKt.listOf((Object[]) new Integer[]{5, 8, 12});
    private static final List<Integer> FAILURE_LADDER = CollectionsKt.listOf((Object[]) new Integer[]{2, 4, 8});
    private static final List<Integer> UNRECOVERABLE_LADDER = CollectionsKt.listOf((Object[]) new Integer[]{1, 3});

    private GuardRules() {
    }

    /* JADX INFO: compiled from: GuardRules.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/guard/GuardRules$Rung;", "", "threshold", "", "severity", "Lcom/mibot/core/guard/Severity;", "<init>", "(ILcom/mibot/core/guard/Severity;)V", "getThreshold", "()I", "getSeverity", "()Lcom/mibot/core/guard/Severity;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rung {
        private final Severity severity;
        private final int threshold;

        public static /* synthetic */ Rung copy$default(Rung rung, int i, Severity severity, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = rung.threshold;
            }
            if ((i2 & 2) != 0) {
                severity = rung.severity;
            }
            return rung.copy(i, severity);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getThreshold() {
            return this.threshold;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Severity getSeverity() {
            return this.severity;
        }

        public final Rung copy(int threshold, Severity severity) {
            Intrinsics.checkNotNullParameter(severity, "severity");
            return new Rung(threshold, severity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rung)) {
                return false;
            }
            Rung rung = (Rung) other;
            return this.threshold == rung.threshold && this.severity == rung.severity;
        }

        public int hashCode() {
            return (Integer.hashCode(this.threshold) * 31) + this.severity.hashCode();
        }

        public String toString() {
            return "Rung(threshold=" + this.threshold + ", severity=" + this.severity + ")";
        }

        public Rung(int threshold, Severity severity) {
            Intrinsics.checkNotNullParameter(severity, "severity");
            this.threshold = threshold;
            this.severity = severity;
        }

        public final Severity getSeverity() {
            return this.severity;
        }

        public final int getThreshold() {
            return this.threshold;
        }
    }

    public final List<Integer> repeatLadder(boolean diagnostic) {
        return diagnostic ? CollectionsKt.listOf((Object[]) new Integer[]{6, 9, 15}) : CollectionsKt.listOf((Object[]) new Integer[]{3, 6, 12});
    }

    public final List<Integer> getNO_EFFECT_LADDER() {
        return NO_EFFECT_LADDER;
    }

    public final List<Integer> getREREAD_LADDER() {
        return REREAD_LADDER;
    }

    public final List<Integer> getFAILURE_LADDER() {
        return FAILURE_LADDER;
    }

    public final List<Integer> getUNRECOVERABLE_LADDER() {
        return UNRECOVERABLE_LADDER;
    }

    public final List<Integer> sameStateLadder(Integer budget) {
        return CollectionsKt.listOf((Object[]) new Integer[]{3, 6, Integer.valueOf(lateStop(budget, 4, 10))});
    }

    public final List<Integer> cycleLadder(Integer budget) {
        return CollectionsKt.listOf((Object[]) new Integer[]{2, 4, Integer.valueOf(lateStop(budget, 5, 6))});
    }

    public final List<Integer> noNewStateLadder(Integer budget) {
        return CollectionsKt.listOf((Object[]) new Integer[]{8, 16, Integer.valueOf(lateStop(budget, 2, 24))});
    }

    public final int lateStop(Integer budget, int divisor, int floor) {
        return Math.max(floor, (budget != null ? budget.intValue() : 60) / divisor);
    }

    public final Rung climb(int count, List<Integer> ladder, int warnedAt, boolean canStop) {
        Object element$iv;
        int threshold;
        int it;
        Intrinsics.checkNotNullParameter(ladder, "ladder");
        ListIterator<Integer> listIterator = ladder.listIterator(ladder.size());
        do {
            if (!listIterator.hasPrevious()) {
                element$iv = null;
                break;
            }
            element$iv = listIterator.previous();
            it = ((Number) element$iv).intValue();
        } while (!(count >= it));
        Integer num = (Integer) element$iv;
        if (num == null || (threshold = num.intValue()) <= warnedAt) {
            return null;
        }
        return new Rung(threshold, (threshold == ((Number) CollectionsKt.last((List) ladder)).intValue() && canStop) ? Severity.Stop : Severity.Warn);
    }

    /* JADX INFO: compiled from: GuardRules.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/guard/GuardRules$Cycle;", "", "period", "", "length", "<init>", "(II)V", "getPeriod", "()I", "getLength", "rounds", "getRounds", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cycle {
        private final int length;
        private final int period;

        public static /* synthetic */ Cycle copy$default(Cycle cycle, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = cycle.period;
            }
            if ((i3 & 2) != 0) {
                i2 = cycle.length;
            }
            return cycle.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPeriod() {
            return this.period;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getLength() {
            return this.length;
        }

        public final Cycle copy(int period, int length) {
            return new Cycle(period, length);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cycle)) {
                return false;
            }
            Cycle cycle = (Cycle) other;
            return this.period == cycle.period && this.length == cycle.length;
        }

        public int hashCode() {
            return (Integer.hashCode(this.period) * 31) + Integer.hashCode(this.length);
        }

        public String toString() {
            return "Cycle(period=" + this.period + ", length=" + this.length + ")";
        }

        public Cycle(int period, int length) {
            this.period = period;
            this.length = length;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getPeriod() {
            return this.period;
        }

        public final int getRounds() {
            return this.length / this.period;
        }
    }

    public final Cycle cycle(List<Long> trail) {
        Intrinsics.checkNotNullParameter(trail, "trail");
        Cycle best = null;
        for (int p = 2; p < 4; p++) {
            if (trail.size() >= p + 1 && CollectionsKt.toSet(CollectionsKt.takeLast(trail, p)).size() == p) {
                int len = p;
                int i = trail.size();
                while (true) {
                    i--;
                    if (i - p < 0 || trail.get(i).longValue() != trail.get(i - p).longValue()) {
                        break;
                    }
                    len++;
                }
                if (len > p && (best == null || len > best.getLength())) {
                    best = new Cycle(p, len);
                }
            }
        }
        return best;
    }

    public final Severity failures(int consecutive, int unrecoverable) {
        if (consecutive >= ((Number) CollectionsKt.last((List) FAILURE_LADDER)).intValue() || unrecoverable >= ((Number) CollectionsKt.last((List) UNRECOVERABLE_LADDER)).intValue()) {
            return Severity.Stop;
        }
        if (consecutive >= ((Number) CollectionsKt.first((List) FAILURE_LADDER)).intValue() || unrecoverable >= ((Number) CollectionsKt.first((List) UNRECOVERABLE_LADDER)).intValue()) {
            return Severity.Warn;
        }
        return null;
    }
}
