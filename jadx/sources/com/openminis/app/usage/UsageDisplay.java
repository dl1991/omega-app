package com.openminis.app.usage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UsageDisplay.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0015\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/usage/UsageDisplay;", "", "<init>", "()V", "TOP_N", "", "tokens", "", "n", "", "percent", "ratio", "", "(Ljava/lang/Double;)Ljava/lang/String;", "share", "part", "total", "(JJ)Ljava/lang/Double;", "isUnknown", "", "g", "Lcom/openminis/app/usage/UsageGroup;", "fold", "Lcom/openminis/app/usage/UsageDisplay$Folded;", "groups", "", "limit", "Folded", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageDisplay {
    public static final int $stable = 0;
    public static final UsageDisplay INSTANCE = new UsageDisplay();
    public static final int TOP_N = 8;

    private UsageDisplay() {
    }

    public final String tokens(long n) {
        Pair pair;
        String text;
        if (n < 1000) {
            return String.valueOf(RangesKt.coerceAtLeast(n, 0L));
        }
        if (n < 999950) {
            pair = TuplesKt.to(Double.valueOf(n / 1000.0d), "k");
        } else {
            pair = n < 999950000 ? TuplesKt.to(Double.valueOf(n / 1000000.0d), "M") : TuplesKt.to(Double.valueOf(n / 1.0E9d), "B");
        }
        double value = ((Number) pair.component1()).doubleValue();
        String unit = (String) pair.component2();
        long tenths = MathKt.roundToLong(((double) 10) * value);
        long j = 10;
        if (tenths % j == 0) {
            text = String.valueOf(tenths / j);
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            text = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(tenths / 10.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(text, "format(...)");
        }
        return text + unit;
    }

    public final String percent(Double ratio) {
        if (ratio == null || Double.isNaN(ratio.doubleValue())) {
            return "—";
        }
        if (ratio.doubleValue() > 0.0d && ratio.doubleValue() < 0.005d) {
            return "<1%";
        }
        return MathKt.roundToLong(ratio.doubleValue() * ((double) 100)) + "%";
    }

    public final Double share(long part, long total) {
        if (total > 0) {
            return Double.valueOf(part / total);
        }
        return null;
    }

    public final boolean isUnknown(UsageGroup g) {
        Intrinsics.checkNotNullParameter(g, "g");
        return Intrinsics.areEqual(g.getKey(), "unknown") || Intrinsics.areEqual(g.getKey(), "");
    }

    /* JADX INFO: compiled from: UsageDisplay.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/usage/UsageDisplay$Folded;", "", "top", "", "Lcom/openminis/app/usage/UsageGroup;", "rest", "unknown", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/openminis/app/usage/UsageGroup;)V", "getTop", "()Ljava/util/List;", "getRest", "getUnknown", "()Lcom/openminis/app/usage/UsageGroup;", "restTotal", "", "getRestTotal", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Folded {
        public static final int $stable = 8;
        private final List<UsageGroup> rest;
        private final List<UsageGroup> top;
        private final UsageGroup unknown;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Folded copy$default(Folded folded, List list, List list2, UsageGroup usageGroup, int i, Object obj) {
            if ((i & 1) != 0) {
                list = folded.top;
            }
            if ((i & 2) != 0) {
                list2 = folded.rest;
            }
            if ((i & 4) != 0) {
                usageGroup = folded.unknown;
            }
            return folded.copy(list, list2, usageGroup);
        }

        public final List<UsageGroup> component1() {
            return this.top;
        }

        public final List<UsageGroup> component2() {
            return this.rest;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UsageGroup getUnknown() {
            return this.unknown;
        }

        public final Folded copy(List<UsageGroup> top, List<UsageGroup> rest, UsageGroup unknown) {
            Intrinsics.checkNotNullParameter(top, "top");
            Intrinsics.checkNotNullParameter(rest, "rest");
            return new Folded(top, rest, unknown);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Folded)) {
                return false;
            }
            Folded folded = (Folded) other;
            return Intrinsics.areEqual(this.top, folded.top) && Intrinsics.areEqual(this.rest, folded.rest) && Intrinsics.areEqual(this.unknown, folded.unknown);
        }

        public int hashCode() {
            return (((this.top.hashCode() * 31) + this.rest.hashCode()) * 31) + (this.unknown == null ? 0 : this.unknown.hashCode());
        }

        public String toString() {
            return "Folded(top=" + this.top + ", rest=" + this.rest + ", unknown=" + this.unknown + ")";
        }

        public Folded(List<UsageGroup> top, List<UsageGroup> rest, UsageGroup unknown) {
            Intrinsics.checkNotNullParameter(top, "top");
            Intrinsics.checkNotNullParameter(rest, "rest");
            this.top = top;
            this.rest = rest;
            this.unknown = unknown;
        }

        public final List<UsageGroup> getTop() {
            return this.top;
        }

        public final List<UsageGroup> getRest() {
            return this.rest;
        }

        public final UsageGroup getUnknown() {
            return this.unknown;
        }

        public final long getRestTotal() {
            long total = 0;
            for (UsageGroup it : this.rest) {
                total += it.getTokens().getTotal();
            }
            return total;
        }
    }

    public static /* synthetic */ Folded fold$default(UsageDisplay usageDisplay, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        return usageDisplay.fold(list, i);
    }

    public final Folded fold(List<UsageGroup> groups, int limit) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(groups, "groups");
        List<UsageGroup> $this$filterNot$iv = groups;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            UsageGroup p0 = (UsageGroup) element$iv$iv;
            if (!isUnknown(p0)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List known = (List) destination$iv$iv;
        int cut = known.size() == limit + 1 ? known.size() : limit;
        List listTake = CollectionsKt.take(known, cut);
        List listDrop = CollectionsKt.drop(known, cut);
        List<UsageGroup> $this$firstOrNull$iv = groups;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            UsageGroup p1 = (UsageGroup) element$iv;
            if (isUnknown(p1)) {
                return new Folded(listTake, listDrop, (UsageGroup) element$iv);
            }
        }
        element$iv = null;
        return new Folded(listTake, listDrop, (UsageGroup) element$iv);
    }
}
