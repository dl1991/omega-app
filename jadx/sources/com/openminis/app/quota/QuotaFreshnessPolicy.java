package com.openminis.app.quota;

import com.mibot.cap.phone.shell.MainScreenWatch;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaRules.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0003J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/quota/QuotaFreshnessPolicy;", "", "activeFreshMs", "", "activeAmountsStaleMs", "activeWindowStaleMs", "<init>", "(JJJ)V", "getActiveFreshMs", "()J", "getActiveAmountsStaleMs", "getActiveWindowStaleMs", "freshnessOfAmounts", "Lcom/openminis/app/quota/QuotaFreshness;", "pool", "Lcom/openminis/app/quota/QuotaPool;", MainScreenWatch.KEY_NOW, "freshness", "window", "Lcom/openminis/app/quota/QuotaWindow;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuotaFreshnessPolicy {
    public static final int $stable = 0;
    private final long activeAmountsStaleMs;
    private final long activeFreshMs;
    private final long activeWindowStaleMs;

    public QuotaFreshnessPolicy() {
        this(0L, 0L, 0L, 7, null);
    }

    public static /* synthetic */ QuotaFreshnessPolicy copy$default(QuotaFreshnessPolicy quotaFreshnessPolicy, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = quotaFreshnessPolicy.activeFreshMs;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = quotaFreshnessPolicy.activeAmountsStaleMs;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = quotaFreshnessPolicy.activeWindowStaleMs;
        }
        return quotaFreshnessPolicy.copy(j4, j5, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getActiveFreshMs() {
        return this.activeFreshMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getActiveAmountsStaleMs() {
        return this.activeAmountsStaleMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getActiveWindowStaleMs() {
        return this.activeWindowStaleMs;
    }

    public final QuotaFreshnessPolicy copy(long activeFreshMs, long activeAmountsStaleMs, long activeWindowStaleMs) {
        return new QuotaFreshnessPolicy(activeFreshMs, activeAmountsStaleMs, activeWindowStaleMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaFreshnessPolicy)) {
            return false;
        }
        QuotaFreshnessPolicy quotaFreshnessPolicy = (QuotaFreshnessPolicy) other;
        return this.activeFreshMs == quotaFreshnessPolicy.activeFreshMs && this.activeAmountsStaleMs == quotaFreshnessPolicy.activeAmountsStaleMs && this.activeWindowStaleMs == quotaFreshnessPolicy.activeWindowStaleMs;
    }

    public int hashCode() {
        return (((Long.hashCode(this.activeFreshMs) * 31) + Long.hashCode(this.activeAmountsStaleMs)) * 31) + Long.hashCode(this.activeWindowStaleMs);
    }

    public String toString() {
        return "QuotaFreshnessPolicy(activeFreshMs=" + this.activeFreshMs + ", activeAmountsStaleMs=" + this.activeAmountsStaleMs + ", activeWindowStaleMs=" + this.activeWindowStaleMs + ")";
    }

    public QuotaFreshnessPolicy(long activeFreshMs, long activeAmountsStaleMs, long activeWindowStaleMs) {
        this.activeFreshMs = activeFreshMs;
        this.activeAmountsStaleMs = activeAmountsStaleMs;
        this.activeWindowStaleMs = activeWindowStaleMs;
    }

    public /* synthetic */ QuotaFreshnessPolicy(long j, long j2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 900000L : j, (i & 2) != 0 ? 21600000L : j2, (i & 4) != 0 ? 3600000L : j3);
    }

    public final long getActiveFreshMs() {
        return this.activeFreshMs;
    }

    public final long getActiveAmountsStaleMs() {
        return this.activeAmountsStaleMs;
    }

    public final long getActiveWindowStaleMs() {
        return this.activeWindowStaleMs;
    }

    public final QuotaFreshness freshnessOfAmounts(QuotaPool pool, long now) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        long age = now - pool.getObservedAt();
        if (age < this.activeFreshMs) {
            return QuotaFreshness.fresh;
        }
        return age <= this.activeAmountsStaleMs ? QuotaFreshness.stale : QuotaFreshness.expired;
    }

    public final QuotaFreshness freshness(QuotaWindow window, long now) {
        Intrinsics.checkNotNullParameter(window, "window");
        Long resetsAt = window.getResetsAt();
        if (resetsAt != null) {
            long it = resetsAt.longValue();
            if (it <= now) {
                return QuotaFreshness.expired;
            }
        }
        long it2 = window.getObservedAt();
        long age = now - it2;
        if (age < this.activeFreshMs) {
            return QuotaFreshness.fresh;
        }
        return age <= this.activeWindowStaleMs ? QuotaFreshness.stale : QuotaFreshness.expired;
    }

    public final QuotaFreshness freshness(QuotaPool pool, long now) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        List parts = new ArrayList();
        if (pool.getAmounts() != null || pool.getWindows().isEmpty()) {
            parts.add(freshnessOfAmounts(pool, now));
        }
        Iterable $this$mapTo$iv = pool.getWindows();
        for (Object item$iv : $this$mapTo$iv) {
            QuotaWindow it = (QuotaWindow) item$iv;
            parts.add(freshness(it, now));
        }
        if (parts.contains(QuotaFreshness.fresh)) {
            return QuotaFreshness.fresh;
        }
        return parts.contains(QuotaFreshness.stale) ? QuotaFreshness.stale : QuotaFreshness.expired;
    }
}
