package com.openminis.app.usage;

import com.google.android.gms.actions.SearchIntents;
import com.openminis.app.ui.navigation.Routes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageReport.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\t\u00106\u001a\u00020\u000eHÆ\u0003J\t\u00107\u001a\u00020\u000eHÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010+J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014HÆ\u0003J\u009a\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014HÆ\u0001¢\u0006\u0002\u0010=J\u0013\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020\u000eHÖ\u0001J\t\u0010B\u001a\u00020CHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.¨\u0006D"}, d2 = {"Lcom/openminis/app/usage/UsageReport;", "", SearchIntents.EXTRA_QUERY, "Lcom/openminis/app/usage/UsageQuery;", "rangeStartMs", "", "rangeEndMs", "granularity", "Lcom/openminis/app/usage/UsageGranularity;", "skipped", "Lcom/openminis/app/usage/UsageSkipped;", "totals", "Lcom/openminis/app/usage/UsageTotals;", "activeDays", "", Routes.SESSION_LIST, "calendarDays", "dailyAvg", "", "series", "", "Lcom/openminis/app/usage/UsageBucket;", "groups", "Lcom/openminis/app/usage/UsageGroup;", "<init>", "(Lcom/openminis/app/usage/UsageQuery;Ljava/lang/Long;Ljava/lang/Long;Lcom/openminis/app/usage/UsageGranularity;Lcom/openminis/app/usage/UsageSkipped;Lcom/openminis/app/usage/UsageTotals;IIILjava/lang/Double;Ljava/util/List;Ljava/util/List;)V", "getQuery", "()Lcom/openminis/app/usage/UsageQuery;", "getRangeStartMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRangeEndMs", "getGranularity", "()Lcom/openminis/app/usage/UsageGranularity;", "getSkipped", "()Lcom/openminis/app/usage/UsageSkipped;", "getTotals", "()Lcom/openminis/app/usage/UsageTotals;", "getActiveDays", "()I", "getSessions", "getCalendarDays", "getDailyAvg", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getSeries", "()Ljava/util/List;", "getGroups", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Lcom/openminis/app/usage/UsageQuery;Ljava/lang/Long;Ljava/lang/Long;Lcom/openminis/app/usage/UsageGranularity;Lcom/openminis/app/usage/UsageSkipped;Lcom/openminis/app/usage/UsageTotals;IIILjava/lang/Double;Ljava/util/List;Ljava/util/List;)Lcom/openminis/app/usage/UsageReport;", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageReport {
    public static final int $stable = 8;
    private final int activeDays;
    private final int calendarDays;
    private final Double dailyAvg;
    private final UsageGranularity granularity;
    private final List<UsageGroup> groups;
    private final UsageQuery query;
    private final Long rangeEndMs;
    private final Long rangeStartMs;
    private final List<UsageBucket> series;
    private final int sessions;
    private final UsageSkipped skipped;
    private final UsageTotals totals;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UsageQuery getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getDailyAvg() {
        return this.dailyAvg;
    }

    public final List<UsageBucket> component11() {
        return this.series;
    }

    public final List<UsageGroup> component12() {
        return this.groups;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getRangeStartMs() {
        return this.rangeStartMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getRangeEndMs() {
        return this.rangeEndMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UsageGranularity getGranularity() {
        return this.granularity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UsageSkipped getSkipped() {
        return this.skipped;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final UsageTotals getTotals() {
        return this.totals;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getActiveDays() {
        return this.activeDays;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSessions() {
        return this.sessions;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getCalendarDays() {
        return this.calendarDays;
    }

    public final UsageReport copy(UsageQuery query, Long rangeStartMs, Long rangeEndMs, UsageGranularity granularity, UsageSkipped skipped, UsageTotals totals, int activeDays, int sessions, int calendarDays, Double dailyAvg, List<UsageBucket> series, List<UsageGroup> groups) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(skipped, "skipped");
        Intrinsics.checkNotNullParameter(totals, "totals");
        Intrinsics.checkNotNullParameter(series, "series");
        Intrinsics.checkNotNullParameter(groups, "groups");
        return new UsageReport(query, rangeStartMs, rangeEndMs, granularity, skipped, totals, activeDays, sessions, calendarDays, dailyAvg, series, groups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageReport)) {
            return false;
        }
        UsageReport usageReport = (UsageReport) other;
        return Intrinsics.areEqual(this.query, usageReport.query) && Intrinsics.areEqual(this.rangeStartMs, usageReport.rangeStartMs) && Intrinsics.areEqual(this.rangeEndMs, usageReport.rangeEndMs) && this.granularity == usageReport.granularity && Intrinsics.areEqual(this.skipped, usageReport.skipped) && Intrinsics.areEqual(this.totals, usageReport.totals) && this.activeDays == usageReport.activeDays && this.sessions == usageReport.sessions && this.calendarDays == usageReport.calendarDays && Intrinsics.areEqual((Object) this.dailyAvg, (Object) usageReport.dailyAvg) && Intrinsics.areEqual(this.series, usageReport.series) && Intrinsics.areEqual(this.groups, usageReport.groups);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.query.hashCode() * 31) + (this.rangeStartMs == null ? 0 : this.rangeStartMs.hashCode())) * 31) + (this.rangeEndMs == null ? 0 : this.rangeEndMs.hashCode())) * 31) + (this.granularity == null ? 0 : this.granularity.hashCode())) * 31) + this.skipped.hashCode()) * 31) + this.totals.hashCode()) * 31) + Integer.hashCode(this.activeDays)) * 31) + Integer.hashCode(this.sessions)) * 31) + Integer.hashCode(this.calendarDays)) * 31) + (this.dailyAvg != null ? this.dailyAvg.hashCode() : 0)) * 31) + this.series.hashCode()) * 31) + this.groups.hashCode();
    }

    public String toString() {
        return "UsageReport(query=" + this.query + ", rangeStartMs=" + this.rangeStartMs + ", rangeEndMs=" + this.rangeEndMs + ", granularity=" + this.granularity + ", skipped=" + this.skipped + ", totals=" + this.totals + ", activeDays=" + this.activeDays + ", sessions=" + this.sessions + ", calendarDays=" + this.calendarDays + ", dailyAvg=" + this.dailyAvg + ", series=" + this.series + ", groups=" + this.groups + ")";
    }

    public UsageReport(UsageQuery query, Long rangeStartMs, Long rangeEndMs, UsageGranularity granularity, UsageSkipped skipped, UsageTotals totals, int activeDays, int sessions, int calendarDays, Double dailyAvg, List<UsageBucket> series, List<UsageGroup> groups) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(skipped, "skipped");
        Intrinsics.checkNotNullParameter(totals, "totals");
        Intrinsics.checkNotNullParameter(series, "series");
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.query = query;
        this.rangeStartMs = rangeStartMs;
        this.rangeEndMs = rangeEndMs;
        this.granularity = granularity;
        this.skipped = skipped;
        this.totals = totals;
        this.activeDays = activeDays;
        this.sessions = sessions;
        this.calendarDays = calendarDays;
        this.dailyAvg = dailyAvg;
        this.series = series;
        this.groups = groups;
    }

    public final UsageQuery getQuery() {
        return this.query;
    }

    public final Long getRangeStartMs() {
        return this.rangeStartMs;
    }

    public final Long getRangeEndMs() {
        return this.rangeEndMs;
    }

    public final UsageGranularity getGranularity() {
        return this.granularity;
    }

    public final UsageSkipped getSkipped() {
        return this.skipped;
    }

    public final UsageTotals getTotals() {
        return this.totals;
    }

    public final int getActiveDays() {
        return this.activeDays;
    }

    public final int getSessions() {
        return this.sessions;
    }

    public final int getCalendarDays() {
        return this.calendarDays;
    }

    public final Double getDailyAvg() {
        return this.dailyAvg;
    }

    public final List<UsageBucket> getSeries() {
        return this.series;
    }

    public final List<UsageGroup> getGroups() {
        return this.groups;
    }
}
