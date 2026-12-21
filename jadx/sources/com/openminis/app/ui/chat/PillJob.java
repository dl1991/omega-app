package com.openminis.app.ui.chat;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledPillModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010)\u001a\u00020\u000bHÆ\u0003Jn\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\tHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001cR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001c¨\u00060"}, d2 = {"Lcom/openminis/app/ui/chat/PillJob;", "", "id", "", ChatSearchUnits.TITLE, "nextFireAt", "", "windowStart", "remaining", "", "isFiringNow", "", "runsDone", "runTotal", "repeats", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/Integer;ZILjava/lang/Integer;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getNextFireAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWindowStart", "()J", "getRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getRunsDone", "()I", "getRunTotal", "getRepeats", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/Integer;ZILjava/lang/Integer;Z)Lcom/openminis/app/ui/chat/PillJob;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PillJob {
    public static final int $stable = 0;
    private final String id;
    private final boolean isFiringNow;
    private final Long nextFireAt;
    private final Integer remaining;
    private final boolean repeats;
    private final Integer runTotal;
    private final int runsDone;
    private final String title;
    private final long windowStart;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getNextFireAt() {
        return this.nextFireAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getWindowStart() {
        return this.windowStart;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getRemaining() {
        return this.remaining;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsFiringNow() {
        return this.isFiringNow;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRunsDone() {
        return this.runsDone;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getRunTotal() {
        return this.runTotal;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getRepeats() {
        return this.repeats;
    }

    public final PillJob copy(String id, String title, Long nextFireAt, long windowStart, Integer remaining, boolean isFiringNow, int runsDone, Integer runTotal, boolean repeats) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new PillJob(id, title, nextFireAt, windowStart, remaining, isFiringNow, runsDone, runTotal, repeats);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PillJob)) {
            return false;
        }
        PillJob pillJob = (PillJob) other;
        return Intrinsics.areEqual(this.id, pillJob.id) && Intrinsics.areEqual(this.title, pillJob.title) && Intrinsics.areEqual(this.nextFireAt, pillJob.nextFireAt) && this.windowStart == pillJob.windowStart && Intrinsics.areEqual(this.remaining, pillJob.remaining) && this.isFiringNow == pillJob.isFiringNow && this.runsDone == pillJob.runsDone && Intrinsics.areEqual(this.runTotal, pillJob.runTotal) && this.repeats == pillJob.repeats;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + (this.nextFireAt == null ? 0 : this.nextFireAt.hashCode())) * 31) + Long.hashCode(this.windowStart)) * 31) + (this.remaining == null ? 0 : this.remaining.hashCode())) * 31) + Boolean.hashCode(this.isFiringNow)) * 31) + Integer.hashCode(this.runsDone)) * 31) + (this.runTotal != null ? this.runTotal.hashCode() : 0)) * 31) + Boolean.hashCode(this.repeats);
    }

    public String toString() {
        return "PillJob(id=" + this.id + ", title=" + this.title + ", nextFireAt=" + this.nextFireAt + ", windowStart=" + this.windowStart + ", remaining=" + this.remaining + ", isFiringNow=" + this.isFiringNow + ", runsDone=" + this.runsDone + ", runTotal=" + this.runTotal + ", repeats=" + this.repeats + ")";
    }

    public PillJob(String id, String title, Long nextFireAt, long windowStart, Integer remaining, boolean isFiringNow, int runsDone, Integer runTotal, boolean repeats) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id;
        this.title = title;
        this.nextFireAt = nextFireAt;
        this.windowStart = windowStart;
        this.remaining = remaining;
        this.isFiringNow = isFiringNow;
        this.runsDone = runsDone;
        this.runTotal = runTotal;
        this.repeats = repeats;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getNextFireAt() {
        return this.nextFireAt;
    }

    public final long getWindowStart() {
        return this.windowStart;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final boolean isFiringNow() {
        return this.isFiringNow;
    }

    public final int getRunsDone() {
        return this.runsDone;
    }

    public final Integer getRunTotal() {
        return this.runTotal;
    }

    public final boolean getRepeats() {
        return this.repeats;
    }
}
