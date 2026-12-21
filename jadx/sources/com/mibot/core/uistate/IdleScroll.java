package com.mibot.core.uistate;

import com.mibot.cap.phone.a11y.StillFrameRead;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: IdleScroll.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0003\u000f\u0010\u0011B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/uistate/IdleScroll;", "", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/uistate/IdleScroll$Limits;", "<init>", "(Lkotlin/random/Random;Lcom/mibot/core/uistate/IdleScroll$Limits;)V", "getLimits", "()Lcom/mibot/core/uistate/IdleScroll$Limits;", "plan", "", "Lcom/mibot/core/uistate/IdleScroll$Step;", "waitMs", "", "Limits", "Step", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdleScroll {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final double MIN_STEP = 0.02d;
    private final Limits limits;
    private final Random random;

    public IdleScroll(Random random, Limits limits) {
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.random = random;
        this.limits = limits;
    }

    public /* synthetic */ IdleScroll(Random random, Limits limits, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Limits limits2;
        if ((i & 2) != 0) {
            limits2 = new Limits(0L, null, null, 0.0d, 0.0d, 0.0d, 0L, 0L, 0L, 511, null);
        } else {
            limits2 = limits;
        }
        this(random, limits2);
    }

    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: compiled from: IdleScroll.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003Ji\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006/"}, d2 = {"Lcom/mibot/core/uistate/IdleScroll$Limits;", "", "minWaitMs", "", "count", "Lkotlin/ranges/IntRange;", "stepFraction", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "upChance", "maxTotal", "maxNet", "leadMs", "tailMs", "gapMs", "<init>", "(JLkotlin/ranges/IntRange;Lkotlin/ranges/ClosedFloatingPointRange;DDDJJJ)V", "getMinWaitMs", "()J", "getCount", "()Lkotlin/ranges/IntRange;", "getStepFraction", "()Lkotlin/ranges/ClosedFloatingPointRange;", "getUpChance", "()D", "getMaxTotal", "getMaxNet", "getLeadMs", "getTailMs", "getGapMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Limits {
        private final IntRange count;
        private final long gapMs;
        private final long leadMs;
        private final double maxNet;
        private final double maxTotal;
        private final long minWaitMs;
        private final ClosedFloatingPointRange<Double> stepFraction;
        private final long tailMs;
        private final double upChance;

        public Limits() {
            this(0L, null, null, 0.0d, 0.0d, 0.0d, 0L, 0L, 0L, 511, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getMinWaitMs() {
            return this.minWaitMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final IntRange getCount() {
            return this.count;
        }

        public final ClosedFloatingPointRange<Double> component3() {
            return this.stepFraction;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getUpChance() {
            return this.upChance;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getMaxTotal() {
            return this.maxTotal;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final double getMaxNet() {
            return this.maxNet;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getLeadMs() {
            return this.leadMs;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getTailMs() {
            return this.tailMs;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final long getGapMs() {
            return this.gapMs;
        }

        public final Limits copy(long minWaitMs, IntRange count, ClosedFloatingPointRange<Double> stepFraction, double upChance, double maxTotal, double maxNet, long leadMs, long tailMs, long gapMs) {
            Intrinsics.checkNotNullParameter(count, "count");
            Intrinsics.checkNotNullParameter(stepFraction, "stepFraction");
            return new Limits(minWaitMs, count, stepFraction, upChance, maxTotal, maxNet, leadMs, tailMs, gapMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) other;
            return this.minWaitMs == limits.minWaitMs && Intrinsics.areEqual(this.count, limits.count) && Intrinsics.areEqual(this.stepFraction, limits.stepFraction) && Double.compare(this.upChance, limits.upChance) == 0 && Double.compare(this.maxTotal, limits.maxTotal) == 0 && Double.compare(this.maxNet, limits.maxNet) == 0 && this.leadMs == limits.leadMs && this.tailMs == limits.tailMs && this.gapMs == limits.gapMs;
        }

        public int hashCode() {
            return (((((((((((((((Long.hashCode(this.minWaitMs) * 31) + this.count.hashCode()) * 31) + this.stepFraction.hashCode()) * 31) + Double.hashCode(this.upChance)) * 31) + Double.hashCode(this.maxTotal)) * 31) + Double.hashCode(this.maxNet)) * 31) + Long.hashCode(this.leadMs)) * 31) + Long.hashCode(this.tailMs)) * 31) + Long.hashCode(this.gapMs);
        }

        public String toString() {
            return "Limits(minWaitMs=" + this.minWaitMs + ", count=" + this.count + ", stepFraction=" + this.stepFraction + ", upChance=" + this.upChance + ", maxTotal=" + this.maxTotal + ", maxNet=" + this.maxNet + ", leadMs=" + this.leadMs + ", tailMs=" + this.tailMs + ", gapMs=" + this.gapMs + ")";
        }

        public Limits(long minWaitMs, IntRange count, ClosedFloatingPointRange<Double> stepFraction, double upChance, double maxTotal, double maxNet, long leadMs, long tailMs, long gapMs) {
            Intrinsics.checkNotNullParameter(count, "count");
            Intrinsics.checkNotNullParameter(stepFraction, "stepFraction");
            this.minWaitMs = minWaitMs;
            this.count = count;
            this.stepFraction = stepFraction;
            this.upChance = upChance;
            this.maxTotal = maxTotal;
            this.maxNet = maxNet;
            this.leadMs = leadMs;
            this.tailMs = tailMs;
            this.gapMs = gapMs;
        }

        public /* synthetic */ Limits(long j, IntRange intRange, ClosedFloatingPointRange closedFloatingPointRange, double d, double d2, double d3, long j2, long j3, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 3000L : j, (i & 2) != 0 ? new IntRange(1, 3) : intRange, (i & 4) != 0 ? RangesKt.rangeTo(0.06d, 0.16d) : closedFloatingPointRange, (i & 8) != 0 ? 0.25d : d, (i & 16) != 0 ? 0.45d : d2, (i & 32) != 0 ? 0.3d : d3, (i & 64) != 0 ? 800L : j2, (i & 128) != 0 ? StillFrameRead.STILL_CAP_MS : j3, (i & 256) != 0 ? 700L : j4);
        }

        public final long getMinWaitMs() {
            return this.minWaitMs;
        }

        public final IntRange getCount() {
            return this.count;
        }

        public final ClosedFloatingPointRange<Double> getStepFraction() {
            return this.stepFraction;
        }

        public final double getUpChance() {
            return this.upChance;
        }

        public final double getMaxTotal() {
            return this.maxTotal;
        }

        public final double getMaxNet() {
            return this.maxNet;
        }

        public final long getLeadMs() {
            return this.leadMs;
        }

        public final long getTailMs() {
            return this.tailMs;
        }

        public final long getGapMs() {
            return this.gapMs;
        }
    }

    /* JADX INFO: compiled from: IdleScroll.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/uistate/IdleScroll$Step;", "", "atMs", "", "fraction", "", "<init>", "(JD)V", "getAtMs", "()J", "getFraction", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Step {
        private final long atMs;
        private final double fraction;

        public static /* synthetic */ Step copy$default(Step step, long j, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                j = step.atMs;
            }
            if ((i & 2) != 0) {
                d = step.fraction;
            }
            return step.copy(j, d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAtMs() {
            return this.atMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getFraction() {
            return this.fraction;
        }

        public final Step copy(long atMs, double fraction) {
            return new Step(atMs, fraction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return this.atMs == step.atMs && Double.compare(this.fraction, step.fraction) == 0;
        }

        public int hashCode() {
            return (Long.hashCode(this.atMs) * 31) + Double.hashCode(this.fraction);
        }

        public String toString() {
            return "Step(atMs=" + this.atMs + ", fraction=" + this.fraction + ")";
        }

        public Step(long atMs, double fraction) {
            this.atMs = atMs;
            this.fraction = fraction;
        }

        public final long getAtMs() {
            return this.atMs;
        }

        public final double getFraction() {
            return this.fraction;
        }
    }

    public final List<Step> plan(long waitMs) {
        Limits l = this.limits;
        if (waitMs < l.getMinWaitMs()) {
            return CollectionsKt.emptyList();
        }
        long room = (waitMs - l.getLeadMs()) - l.getTailMs();
        if (room < 0) {
            return CollectionsKt.emptyList();
        }
        int fits = (int) ((room / l.getGapMs()) + 1);
        int n = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(this.random.nextInt(l.getCount().getFirst(), l.getCount().getLast() + 1), fits), 1);
        double total = 0.0d;
        double net = 0.0d;
        List fractions = new ArrayList();
        int i = 0;
        while (i < n) {
            int i2 = i;
            int fits2 = fits;
            double size = this.random.nextDouble(l.getStepFraction().getStart().doubleValue(), l.getStepFraction().getEndInclusive().doubleValue());
            boolean up = i2 > 0 && net > 0.0d && this.random.nextDouble() < l.getUpChance();
            double f = up ? -Math.min(size, net) : Math.min(size, l.getMaxNet() - net);
            if (Math.abs(f) >= 0.02d && total + Math.abs(f) <= l.getMaxTotal()) {
                fractions.add(Double.valueOf(f));
                total += Math.abs(f);
                net += f;
            }
            i++;
            fits = fits2;
        }
        int size2 = fractions.size();
        ArrayList arrayList = new ArrayList(size2);
        int i3 = 0;
        while (i3 < size2) {
            arrayList.add(Long.valueOf(l.getLeadMs() + this.random.nextLong(0L, room + 1)));
            i3++;
            n = n;
            room = room;
        }
        List times = CollectionsKt.toMutableList((Collection) CollectionsKt.sorted(arrayList));
        int size3 = times.size();
        for (int i4 = 1; i4 < size3; i4++) {
            times.set(i4, Long.valueOf(Math.max(((Number) times.get(i4)).longValue(), ((Number) times.get(i4 - 1)).longValue() + l.getGapMs())));
        }
        Iterable $this$mapNotNull$iv = CollectionsKt.getIndices(fractions);
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo = 0;
        Iterator<Integer> it = $this$mapNotNullTo$iv$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            Object obj = times.get(element$iv$iv$iv);
            long it2 = ((Number) obj).longValue();
            Step step = null;
            if ((it2 <= waitMs - l.getTailMs() ? 1 : 0) == 0) {
                obj = null;
            }
            Long l2 = (Long) obj;
            if (l2 != null) {
                long it3 = l2.longValue();
                step = new Step(it3, ((Number) fractions.get(element$iv$iv$iv)).doubleValue());
            }
            if (step != null) {
                destination$iv$iv.add(step);
            }
            l = l;
            times = times;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: IdleScroll.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/uistate/IdleScroll$Companion;", "", "<init>", "()V", "MIN_STEP", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
