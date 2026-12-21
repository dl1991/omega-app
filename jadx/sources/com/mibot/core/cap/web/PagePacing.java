package com.mibot.core.cap.web;

import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.net.UrlHost;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.uistate.PlacePace;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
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

/* JADX INFO: compiled from: PagePacing.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 12\u00020\u0001:\u0003/01B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0011J\u000e\u0010\"\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010#\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020 J\u000e\u0010$\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u0011J\u0006\u0010&\u001a\u00020%J\u0018\u0010'\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u001cJ\u000e\u0010(\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u0011J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0005H\u0002J\u0010\u0010-\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0015j\b\u0012\u0004\u0012\u00020\u0011`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u00062"}, d2 = {"Lcom/mibot/core/cap/web/PagePacing;", "", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/web/PagePacing$Limits;", "careful", "<init>", "(Lkotlin/random/Random;Lcom/mibot/core/cap/web/PagePacing$Limits;Lcom/mibot/core/cap/web/PagePacing$Limits;)V", "getLimits", "()Lcom/mibot/core/cap/web/PagePacing$Limits;", "getCareful", "loads", "Lkotlin/collections/ArrayDeque;", "Lcom/mibot/core/cap/web/PagePacing$Load;", "pages", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "outward", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "paced", "", "getPaced", "()Z", "noteLoad", "", KnowledgeIndex.SITE, "nowMs", "pace", "Lcom/mibot/core/uistate/PlacePace;", "pagesOn", "capFor", "capReached", "outwardDone", "", "userAnswered", "waitBefore", "served", "limitsFor", "dwellFor", "n", "l", "prune", "key", "Limits", "Load", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PagePacing {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final PagePacing Off = new PagePacing(null, null, null, 6, null);
    private final Limits careful;
    private final Limits limits;
    private final ArrayDeque<Load> loads;
    private final HashSet<String> outward;
    private final HashMap<String, Integer> pages;
    private final Random random;

    public PagePacing(Random random, Limits limits, Limits careful) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        Intrinsics.checkNotNullParameter(careful, "careful");
        this.random = random;
        this.limits = limits;
        this.careful = careful;
        this.loads = new ArrayDeque<>();
        this.pages = new HashMap<>();
        this.outward = new HashSet<>();
    }

    public /* synthetic */ PagePacing(Random random, Limits limits, Limits limits2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            limits = new Limits(null, null, 0L, 0L, 0, 31, null);
        }
        this(random, limits, (i & 4) != 0 ? Limits.INSTANCE.getCAREFUL() : limits2);
    }

    public final Limits getCareful() {
        return this.careful;
    }

    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: compiled from: PagePacing.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/mibot/core/cap/web/PagePacing$Limits;", "", "firstDwellMs", "Lkotlin/ranges/LongRange;", "perPageMs", "Lkotlin/Pair;", "", "maxDwellMs", "windowMs", "pageCap", "", "<init>", "(Lkotlin/ranges/LongRange;Lkotlin/Pair;JJI)V", "getFirstDwellMs", "()Lkotlin/ranges/LongRange;", "getPerPageMs", "()Lkotlin/Pair;", "getMaxDwellMs", "()J", "getWindowMs", "getPageCap", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Limits {
        private final LongRange firstDwellMs;
        private final long maxDwellMs;
        private final int pageCap;
        private final Pair<Long, Long> perPageMs;
        private final long windowMs;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Limits CAREFUL = new Limits(new LongRange(10000, 16000), TuplesKt.to(600L, 1000L), 30000, 0, 12, 8, null);

        public Limits() {
            this(null, null, 0L, 0L, 0, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Limits copy$default(Limits limits, LongRange longRange, Pair pair, long j, long j2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                longRange = limits.firstDwellMs;
            }
            if ((i2 & 2) != 0) {
                pair = limits.perPageMs;
            }
            Pair pair2 = pair;
            if ((i2 & 4) != 0) {
                j = limits.maxDwellMs;
            }
            long j3 = j;
            if ((i2 & 8) != 0) {
                j2 = limits.windowMs;
            }
            long j4 = j2;
            if ((i2 & 16) != 0) {
                i = limits.pageCap;
            }
            return limits.copy(longRange, pair2, j3, j4, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LongRange getFirstDwellMs() {
            return this.firstDwellMs;
        }

        public final Pair<Long, Long> component2() {
            return this.perPageMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getMaxDwellMs() {
            return this.maxDwellMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getWindowMs() {
            return this.windowMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getPageCap() {
            return this.pageCap;
        }

        public final Limits copy(LongRange firstDwellMs, Pair<Long, Long> perPageMs, long maxDwellMs, long windowMs, int pageCap) {
            Intrinsics.checkNotNullParameter(firstDwellMs, "firstDwellMs");
            Intrinsics.checkNotNullParameter(perPageMs, "perPageMs");
            return new Limits(firstDwellMs, perPageMs, maxDwellMs, windowMs, pageCap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) other;
            return Intrinsics.areEqual(this.firstDwellMs, limits.firstDwellMs) && Intrinsics.areEqual(this.perPageMs, limits.perPageMs) && this.maxDwellMs == limits.maxDwellMs && this.windowMs == limits.windowMs && this.pageCap == limits.pageCap;
        }

        public int hashCode() {
            return (((((((this.firstDwellMs.hashCode() * 31) + this.perPageMs.hashCode()) * 31) + Long.hashCode(this.maxDwellMs)) * 31) + Long.hashCode(this.windowMs)) * 31) + Integer.hashCode(this.pageCap);
        }

        public String toString() {
            return "Limits(firstDwellMs=" + this.firstDwellMs + ", perPageMs=" + this.perPageMs + ", maxDwellMs=" + this.maxDwellMs + ", windowMs=" + this.windowMs + ", pageCap=" + this.pageCap + ")";
        }

        public Limits(LongRange firstDwellMs, Pair<Long, Long> perPageMs, long maxDwellMs, long windowMs, int pageCap) {
            Intrinsics.checkNotNullParameter(firstDwellMs, "firstDwellMs");
            Intrinsics.checkNotNullParameter(perPageMs, "perPageMs");
            this.firstDwellMs = firstDwellMs;
            this.perPageMs = perPageMs;
            this.maxDwellMs = maxDwellMs;
            this.windowMs = windowMs;
            this.pageCap = pageCap;
        }

        public /* synthetic */ Limits(LongRange longRange, Pair pair, long j, long j2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? new LongRange(4000L, 7000L) : longRange, (i2 & 2) != 0 ? TuplesKt.to(600L, 1000L) : pair, (i2 & 4) != 0 ? 12000L : j, (i2 & 8) != 0 ? 600000L : j2, (i2 & 16) != 0 ? 20 : i);
        }

        public final LongRange getFirstDwellMs() {
            return this.firstDwellMs;
        }

        public final Pair<Long, Long> getPerPageMs() {
            return this.perPageMs;
        }

        public final long getMaxDwellMs() {
            return this.maxDwellMs;
        }

        public final long getWindowMs() {
            return this.windowMs;
        }

        public final int getPageCap() {
            return this.pageCap;
        }

        /* JADX INFO: compiled from: PagePacing.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/cap/web/PagePacing$Limits$Companion;", "", "<init>", "()V", "CAREFUL", "Lcom/mibot/core/cap/web/PagePacing$Limits;", "getCAREFUL", "()Lcom/mibot/core/cap/web/PagePacing$Limits;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Limits getCAREFUL() {
                return Limits.CAREFUL;
            }
        }
    }

    /* JADX INFO: compiled from: PagePacing.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000e\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/cap/web/PagePacing$Load;", "", KnowledgeIndex.SITE, "", "atMs", "", "dwellMs", "limits", "Lcom/mibot/core/cap/web/PagePacing$Limits;", "<init>", "(Ljava/lang/String;JJLcom/mibot/core/cap/web/PagePacing$Limits;)V", "getSite", "()Ljava/lang/String;", "getAtMs", "()J", "getDwellMs", "setDwellMs", "(J)V", "getLimits", "()Lcom/mibot/core/cap/web/PagePacing$Limits;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Load {
        private final long atMs;
        private long dwellMs;
        private final Limits limits;
        private final String site;

        public Load(String site, long atMs, long dwellMs, Limits limits) {
            Intrinsics.checkNotNullParameter(site, "site");
            Intrinsics.checkNotNullParameter(limits, "limits");
            this.site = site;
            this.atMs = atMs;
            this.dwellMs = dwellMs;
            this.limits = limits;
        }

        public final long getAtMs() {
            return this.atMs;
        }

        public final long getDwellMs() {
            return this.dwellMs;
        }

        public final Limits getLimits() {
            return this.limits;
        }

        public final String getSite() {
            return this.site;
        }

        public final void setDwellMs(long j) {
            this.dwellMs = j;
        }
    }

    public final boolean getPaced() {
        return this.random != null;
    }

    public static /* synthetic */ long noteLoad$default(PagePacing pagePacing, String str, long j, PlacePace placePace, int i, Object obj) {
        if ((i & 4) != 0) {
            placePace = PlacePace.NORMAL;
        }
        return pagePacing.noteLoad(str, j, placePace);
    }

    public final synchronized long noteLoad(String site, long nowMs, PlacePace pace) {
        int count$iv;
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(pace, "pace");
        if (this.random == null) {
            return 0L;
        }
        String key = key(site);
        if (key == null) {
            return 0L;
        }
        prune(nowMs);
        Limits l = limitsFor(pace);
        Iterable $this$count$iv = this.loads;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Load it = (Load) element$iv;
                if (Intrinsics.areEqual(it.getSite(), key)) {
                    count$iv++;
                    if (count$iv < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        int seen = count$iv;
        long dwell = seen == 0 ? 0L : dwellFor(seen + 1, l);
        this.loads.addLast(new Load(key, nowMs, dwell, l));
        HashMap<String, Integer> map = this.pages;
        Integer num = this.pages.get(key);
        map.put(key, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        return dwell;
    }

    public final synchronized int pagesOn(String site) {
        String it;
        Integer num;
        Intrinsics.checkNotNullParameter(site, "site");
        it = key(site);
        return (it == null || (num = this.pages.get(it)) == null) ? 0 : num.intValue();
    }

    public final int capFor(PlacePace pace) {
        Intrinsics.checkNotNullParameter(pace, "pace");
        return limitsFor(pace).getPageCap();
    }

    public static /* synthetic */ boolean capReached$default(PagePacing pagePacing, String str, PlacePace placePace, int i, Object obj) {
        if ((i & 2) != 0) {
            placePace = PlacePace.NORMAL;
        }
        return pagePacing.capReached(str, placePace);
    }

    public final synchronized boolean capReached(String site, PlacePace pace) {
        boolean z;
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(pace, "pace");
        z = false;
        if (this.random != null) {
            String it = key(site);
            boolean z2 = it != null && this.outward.contains(it);
            if (!z2 && pagesOn(site) >= capFor(pace)) {
                z = true;
            }
        }
        return z;
    }

    public final synchronized void outwardDone(String site) {
        Intrinsics.checkNotNullParameter(site, "site");
        String p0 = key(site);
        if (p0 != null) {
            this.outward.add(p0);
        }
    }

    public final synchronized void userAnswered() {
        this.pages.clear();
    }

    public final synchronized long waitBefore(String site, long nowMs) {
        String key;
        if (this.random == null) {
            return 0L;
        }
        if (site != null && (key = key(site)) != null) {
            Load last = this.loads.lastOrNull();
            if (last == null) {
                return 0L;
            }
            if (Intrinsics.areEqual(last.getSite(), key)) {
                return RangesKt.coerceIn(last.getDwellMs() - (nowMs - last.getAtMs()), 0L, last.getLimits().getMaxDwellMs());
            }
            return 0L;
        }
        return 0L;
    }

    public final synchronized void served(String site) {
        Intrinsics.checkNotNullParameter(site, "site");
        String key = key(site);
        if (key == null) {
            return;
        }
        Load it = this.loads.lastOrNull();
        if (it != null) {
            if (!Intrinsics.areEqual(it.getSite(), key)) {
                it = null;
            }
            if (it != null) {
                it.setDwellMs(0L);
            }
        }
    }

    private final Limits limitsFor(PlacePace pace) {
        return pace == PlacePace.CAREFUL ? this.careful : this.limits;
    }

    private final long dwellFor(int n, Limits l) {
        Random r = this.random;
        if (r == null) {
            return 0L;
        }
        long extra = n - 2;
        long lo = RangesKt.coerceAtMost(l.getFirstDwellMs().getFirst() + (l.getPerPageMs().getFirst().longValue() * extra), l.getMaxDwellMs());
        long hi = RangesKt.coerceAtMost(l.getFirstDwellMs().getLast() + (l.getPerPageMs().getSecond().longValue() * extra), l.getMaxDwellMs());
        return lo >= hi ? hi : r.nextLong(lo, 1 + hi);
    }

    private final void prune(long nowMs) {
        while (!this.loads.isEmpty() && nowMs - this.loads.first().getAtMs() > this.limits.getWindowMs()) {
            this.loads.removeFirst();
        }
    }

    private final String key(String site) {
        String host = UrlHost.INSTANCE.of(StringsKt.contains$default((CharSequence) site, (CharSequence) "://", false, 2, (Object) null) ? site : "https://" + site);
        if (host == null) {
            return null;
        }
        String strRegistrable = UrlHost.INSTANCE.registrable(host);
        return strRegistrable == null ? host : strRegistrable;
    }

    /* JADX INFO: compiled from: PagePacing.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/cap/web/PagePacing$Companion;", "", "<init>", "()V", "Off", "Lcom/mibot/core/cap/web/PagePacing;", "getOff", "()Lcom/mibot/core/cap/web/PagePacing;", "human", "random", "Lkotlin/random/Random;", "limits", "Lcom/mibot/core/cap/web/PagePacing$Limits;", "careful", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PagePacing getOff() {
            return PagePacing.Off;
        }

        public static /* synthetic */ PagePacing human$default(Companion companion, Random random, Limits limits, Limits limits2, int i, Object obj) {
            if ((i & 1) != 0) {
                random = Random.INSTANCE;
            }
            if ((i & 2) != 0) {
                limits = new Limits(null, null, 0L, 0L, 0, 31, null);
            }
            if ((i & 4) != 0) {
                limits2 = Limits.INSTANCE.getCAREFUL();
            }
            return companion.human(random, limits, limits2);
        }

        public final PagePacing human(Random random, Limits limits, Limits careful) {
            Intrinsics.checkNotNullParameter(random, "random");
            Intrinsics.checkNotNullParameter(limits, "limits");
            Intrinsics.checkNotNullParameter(careful, "careful");
            return new PagePacing(random, limits, careful);
        }
    }
}
