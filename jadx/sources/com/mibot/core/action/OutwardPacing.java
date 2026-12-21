package com.mibot.core.action;

import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.net.UrlHost;
import com.mibot.core.observation.ObservationKt;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OutwardPacing.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0003\u001c\u001d\u001eB\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u0012H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/action/OutwardPacing;", "", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/action/OutwardPacing$Limits;", "<init>", "(Lkotlin/random/Random;Lcom/mibot/core/action/OutwardPacing$Limits;)V", "getLimits", "()Lcom/mibot/core/action/OutwardPacing$Limits;", "done", "Lkotlin/collections/ArrayDeque;", "Lcom/mibot/core/action/OutwardPacing$Done;", "paced", "", "getPaced", "()Z", "waitBefore", "", KnowledgeIndex.SITE, "", "nowMs", "noteDone", "", "gapAfter", "n", "", "prune", "Limits", "Done", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OutwardPacing {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final OutwardPacing Off = new OutwardPacing(0 == true ? 1 : 0, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    private final ArrayDeque<Done> done;
    private final Limits limits;
    private final Random random;

    public OutwardPacing(Random random, Limits limits) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.random = random;
        this.limits = limits;
        this.done = new ArrayDeque<>();
    }

    public /* synthetic */ OutwardPacing(Random random, Limits limits, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            limits = new Limits(null, null, 0L, 0L, 15, null);
        }
        this(random, limits);
    }

    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: compiled from: OutwardPacing.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/action/OutwardPacing$Limits;", "", "firstGapMs", "Lkotlin/ranges/LongRange;", "perActionMs", "Lkotlin/Pair;", "", "maxGapMs", "windowMs", "<init>", "(Lkotlin/ranges/LongRange;Lkotlin/Pair;JJ)V", "getFirstGapMs", "()Lkotlin/ranges/LongRange;", "getPerActionMs", "()Lkotlin/Pair;", "getMaxGapMs", "()J", "getWindowMs", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Limits {
        private final LongRange firstGapMs;
        private final long maxGapMs;
        private final Pair<Long, Long> perActionMs;
        private final long windowMs;

        public Limits() {
            this(null, null, 0L, 0L, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Limits copy$default(Limits limits, LongRange longRange, Pair pair, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                longRange = limits.firstGapMs;
            }
            if ((i & 2) != 0) {
                pair = limits.perActionMs;
            }
            Pair pair2 = pair;
            if ((i & 4) != 0) {
                j = limits.maxGapMs;
            }
            long j3 = j;
            if ((i & 8) != 0) {
                j2 = limits.windowMs;
            }
            return limits.copy(longRange, pair2, j3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LongRange getFirstGapMs() {
            return this.firstGapMs;
        }

        public final Pair<Long, Long> component2() {
            return this.perActionMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getMaxGapMs() {
            return this.maxGapMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getWindowMs() {
            return this.windowMs;
        }

        public final Limits copy(LongRange firstGapMs, Pair<Long, Long> perActionMs, long maxGapMs, long windowMs) {
            Intrinsics.checkNotNullParameter(firstGapMs, "firstGapMs");
            Intrinsics.checkNotNullParameter(perActionMs, "perActionMs");
            return new Limits(firstGapMs, perActionMs, maxGapMs, windowMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) other;
            return Intrinsics.areEqual(this.firstGapMs, limits.firstGapMs) && Intrinsics.areEqual(this.perActionMs, limits.perActionMs) && this.maxGapMs == limits.maxGapMs && this.windowMs == limits.windowMs;
        }

        public int hashCode() {
            return (((((this.firstGapMs.hashCode() * 31) + this.perActionMs.hashCode()) * 31) + Long.hashCode(this.maxGapMs)) * 31) + Long.hashCode(this.windowMs);
        }

        public String toString() {
            return "Limits(firstGapMs=" + this.firstGapMs + ", perActionMs=" + this.perActionMs + ", maxGapMs=" + this.maxGapMs + ", windowMs=" + this.windowMs + ")";
        }

        public Limits(LongRange firstGapMs, Pair<Long, Long> perActionMs, long maxGapMs, long windowMs) {
            Intrinsics.checkNotNullParameter(firstGapMs, "firstGapMs");
            Intrinsics.checkNotNullParameter(perActionMs, "perActionMs");
            this.firstGapMs = firstGapMs;
            this.perActionMs = perActionMs;
            this.maxGapMs = maxGapMs;
            this.windowMs = windowMs;
        }

        public /* synthetic */ Limits(LongRange longRange, Pair pair, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LongRange(8000L, 20000L) : longRange, (i & 2) != 0 ? TuplesKt.to(500L, 1000L) : pair, (i & 4) != 0 ? 30000L : j, (i & 8) != 0 ? 1800000L : j2);
        }

        public final LongRange getFirstGapMs() {
            return this.firstGapMs;
        }

        public final Pair<Long, Long> getPerActionMs() {
            return this.perActionMs;
        }

        public final long getMaxGapMs() {
            return this.maxGapMs;
        }

        public final long getWindowMs() {
            return this.windowMs;
        }
    }

    /* JADX INFO: compiled from: OutwardPacing.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/action/OutwardPacing$Done;", "", KnowledgeIndex.SITE, "", "atMs", "", "gapMs", "<init>", "(Ljava/lang/String;JJ)V", "getSite", "()Ljava/lang/String;", "getAtMs", "()J", "getGapMs", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Done {
        private final long atMs;
        private final long gapMs;
        private final String site;

        public Done(String site, long atMs, long gapMs) {
            Intrinsics.checkNotNullParameter(site, "site");
            this.site = site;
            this.atMs = atMs;
            this.gapMs = gapMs;
        }

        public final long getAtMs() {
            return this.atMs;
        }

        public final long getGapMs() {
            return this.gapMs;
        }

        public final String getSite() {
            return this.site;
        }
    }

    public final boolean getPaced() {
        return this.random != null;
    }

    public final synchronized long waitBefore(String site, long nowMs) {
        Object element$iv;
        Done it;
        Intrinsics.checkNotNullParameter(site, "site");
        if (this.random == null) {
            return 0L;
        }
        prune(nowMs);
        List $this$lastOrNull$iv = this.done;
        ListIterator<Done> listIterator = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
        do {
            if (listIterator.hasPrevious()) {
                element$iv = listIterator.previous();
                it = (Done) element$iv;
            } else {
                element$iv = null;
                break;
            }
        } while (!Intrinsics.areEqual(it.getSite(), site));
        Done last = (Done) element$iv;
        if (last == null) {
            return 0L;
        }
        return RangesKt.coerceIn(last.getGapMs() - (nowMs - last.getAtMs()), 0L, this.limits.getMaxGapMs());
    }

    public final synchronized void noteDone(String site, long nowMs) {
        int count$iv;
        Intrinsics.checkNotNullParameter(site, "site");
        if (this.random == null) {
            return;
        }
        prune(nowMs);
        Iterable $this$count$iv = this.done;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Done it = (Done) element$iv;
                if (Intrinsics.areEqual(it.getSite(), site) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int count = count$iv + 1;
        this.done.addLast(new Done(site, nowMs, gapAfter(count)));
    }

    private final long gapAfter(int n) {
        Random r = this.random;
        if (r == null) {
            return 0L;
        }
        long extra = n - 1;
        long lo = RangesKt.coerceAtMost(this.limits.getFirstGapMs().getFirst() + (this.limits.getPerActionMs().getFirst().longValue() * extra), this.limits.getMaxGapMs());
        long hi = RangesKt.coerceAtMost(this.limits.getFirstGapMs().getLast() + (this.limits.getPerActionMs().getSecond().longValue() * extra), this.limits.getMaxGapMs());
        return lo >= hi ? hi : r.nextLong(lo, 1 + hi);
    }

    private final void prune(long nowMs) {
        while (!this.done.isEmpty() && nowMs - this.done.first().getAtMs() > this.limits.getWindowMs()) {
            this.done.removeFirst();
        }
    }

    /* JADX INFO: compiled from: OutwardPacing.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/action/OutwardPacing$Companion;", "", "<init>", "()V", "Off", "Lcom/mibot/core/action/OutwardPacing;", "getOff", "()Lcom/mibot/core/action/OutwardPacing;", "human", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/action/OutwardPacing$Limits;", "siteOf", "", "packageName", WebToolKt.WEB, "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OutwardPacing getOff() {
            return OutwardPacing.Off;
        }

        public static /* synthetic */ OutwardPacing human$default(Companion companion, Random random, Limits limits, int i, Object obj) {
            if ((i & 1) != 0) {
                random = Random.INSTANCE;
            }
            if ((i & 2) != 0) {
                limits = new Limits(null, null, 0L, 0L, 15, null);
            }
            return companion.human(random, limits);
        }

        public final OutwardPacing human(Random random, Limits limits) {
            Intrinsics.checkNotNullParameter(random, "random");
            Intrinsics.checkNotNullParameter(limits, "limits");
            return new OutwardPacing(random, limits);
        }

        public final String siteOf(String packageName, boolean web) {
            String strRegistrable;
            if (packageName != null) {
                String it = packageName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(it, "toLowerCase(...)");
                if (it != null) {
                    if (StringsKt.isBlank(it)) {
                        it = null;
                    }
                    if (it != null) {
                        String p = it;
                        return (!web || (strRegistrable = UrlHost.INSTANCE.registrable(p)) == null) ? p : strRegistrable;
                    }
                }
            }
            return null;
        }
    }
}
