package com.openminis.app.usage;

import java.time.DayOfWeek;
import java.time.ZoneId;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fHÆ\u0003Je\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fHÆ\u0001J\u0013\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"¨\u00063"}, d2 = {"Lcom/openminis/app/usage/UsageQuery;", "", "range", "Lcom/openminis/app/usage/UsageRange;", "zone", "Ljava/time/ZoneId;", "nowMs", "", "groupBy", "Lcom/openminis/app/usage/UsageGroupBy;", "exactModelId", "", "firstWeekday", "Ljava/time/DayOfWeek;", "liveInstances", "", "Lcom/openminis/app/usage/LiveInstance;", "liveModels", "Lcom/openminis/app/usage/LiveModel;", "<init>", "(Lcom/openminis/app/usage/UsageRange;Ljava/time/ZoneId;JLcom/openminis/app/usage/UsageGroupBy;ZLjava/time/DayOfWeek;Ljava/util/List;Ljava/util/List;)V", "getRange", "()Lcom/openminis/app/usage/UsageRange;", "getZone", "()Ljava/time/ZoneId;", "getNowMs", "()J", "getGroupBy", "()Lcom/openminis/app/usage/UsageGroupBy;", "getExactModelId", "()Z", "getFirstWeekday", "()Ljava/time/DayOfWeek;", "getLiveInstances", "()Ljava/util/List;", "getLiveModels", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageQuery {
    public static final int $stable = 8;
    private final boolean exactModelId;
    private final DayOfWeek firstWeekday;
    private final UsageGroupBy groupBy;
    private final List<LiveInstance> liveInstances;
    private final List<LiveModel> liveModels;
    private final long nowMs;
    private final UsageRange range;
    private final ZoneId zone;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UsageRange getRange() {
        return this.range;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ZoneId getZone() {
        return this.zone;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getNowMs() {
        return this.nowMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UsageGroupBy getGroupBy() {
        return this.groupBy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getExactModelId() {
        return this.exactModelId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DayOfWeek getFirstWeekday() {
        return this.firstWeekday;
    }

    public final List<LiveInstance> component7() {
        return this.liveInstances;
    }

    public final List<LiveModel> component8() {
        return this.liveModels;
    }

    public final UsageQuery copy(UsageRange range, ZoneId zone, long nowMs, UsageGroupBy groupBy, boolean exactModelId, DayOfWeek firstWeekday, List<LiveInstance> liveInstances, List<LiveModel> liveModels) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(groupBy, "groupBy");
        Intrinsics.checkNotNullParameter(firstWeekday, "firstWeekday");
        Intrinsics.checkNotNullParameter(liveInstances, "liveInstances");
        Intrinsics.checkNotNullParameter(liveModels, "liveModels");
        return new UsageQuery(range, zone, nowMs, groupBy, exactModelId, firstWeekday, liveInstances, liveModels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageQuery)) {
            return false;
        }
        UsageQuery usageQuery = (UsageQuery) other;
        return this.range == usageQuery.range && Intrinsics.areEqual(this.zone, usageQuery.zone) && this.nowMs == usageQuery.nowMs && this.groupBy == usageQuery.groupBy && this.exactModelId == usageQuery.exactModelId && this.firstWeekday == usageQuery.firstWeekday && Intrinsics.areEqual(this.liveInstances, usageQuery.liveInstances) && Intrinsics.areEqual(this.liveModels, usageQuery.liveModels);
    }

    public int hashCode() {
        return (((((((((((((this.range.hashCode() * 31) + this.zone.hashCode()) * 31) + Long.hashCode(this.nowMs)) * 31) + this.groupBy.hashCode()) * 31) + Boolean.hashCode(this.exactModelId)) * 31) + this.firstWeekday.hashCode()) * 31) + this.liveInstances.hashCode()) * 31) + this.liveModels.hashCode();
    }

    public String toString() {
        return "UsageQuery(range=" + this.range + ", zone=" + this.zone + ", nowMs=" + this.nowMs + ", groupBy=" + this.groupBy + ", exactModelId=" + this.exactModelId + ", firstWeekday=" + this.firstWeekday + ", liveInstances=" + this.liveInstances + ", liveModels=" + this.liveModels + ")";
    }

    public UsageQuery(UsageRange range, ZoneId zone, long nowMs, UsageGroupBy groupBy, boolean exactModelId, DayOfWeek firstWeekday, List<LiveInstance> liveInstances, List<LiveModel> liveModels) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(groupBy, "groupBy");
        Intrinsics.checkNotNullParameter(firstWeekday, "firstWeekday");
        Intrinsics.checkNotNullParameter(liveInstances, "liveInstances");
        Intrinsics.checkNotNullParameter(liveModels, "liveModels");
        this.range = range;
        this.zone = zone;
        this.nowMs = nowMs;
        this.groupBy = groupBy;
        this.exactModelId = exactModelId;
        this.firstWeekday = firstWeekday;
        this.liveInstances = liveInstances;
        this.liveModels = liveModels;
    }

    public /* synthetic */ UsageQuery(UsageRange usageRange, ZoneId zoneId, long j, UsageGroupBy usageGroupBy, boolean z, DayOfWeek dayOfWeek, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(usageRange, zoneId, j, (i & 8) != 0 ? UsageGroupBy.PROVIDER : usageGroupBy, (i & 16) != 0 ? false : z, (i & 32) != 0 ? DayOfWeek.MONDAY : dayOfWeek, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final UsageRange getRange() {
        return this.range;
    }

    public final ZoneId getZone() {
        return this.zone;
    }

    public final long getNowMs() {
        return this.nowMs;
    }

    public final UsageGroupBy getGroupBy() {
        return this.groupBy;
    }

    public final boolean getExactModelId() {
        return this.exactModelId;
    }

    public final DayOfWeek getFirstWeekday() {
        return this.firstWeekday;
    }

    public final List<LiveInstance> getLiveInstances() {
        return this.liveInstances;
    }

    public final List<LiveModel> getLiveModels() {
        return this.liveModels;
    }
}
