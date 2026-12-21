package com.openminis.app.quota;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/quota/PoolStatus;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/quota/QuotaStatus;", "decidingWindowId", "", "utilization", "Lcom/openminis/app/quota/QuotaUtilization;", "freshness", "Lcom/openminis/app/quota/QuotaFreshness;", "<init>", "(Lcom/openminis/app/quota/QuotaStatus;Ljava/lang/String;Lcom/openminis/app/quota/QuotaUtilization;Lcom/openminis/app/quota/QuotaFreshness;)V", "getStatus", "()Lcom/openminis/app/quota/QuotaStatus;", "getDecidingWindowId", "()Ljava/lang/String;", "getUtilization", "()Lcom/openminis/app/quota/QuotaUtilization;", "getFreshness", "()Lcom/openminis/app/quota/QuotaFreshness;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PoolStatus {
    public static final int $stable = 8;
    private final String decidingWindowId;
    private final QuotaFreshness freshness;
    private final QuotaStatus status;
    private final QuotaUtilization utilization;

    public static /* synthetic */ PoolStatus copy$default(PoolStatus poolStatus, QuotaStatus quotaStatus, String str, QuotaUtilization quotaUtilization, QuotaFreshness quotaFreshness, int i, Object obj) {
        if ((i & 1) != 0) {
            quotaStatus = poolStatus.status;
        }
        if ((i & 2) != 0) {
            str = poolStatus.decidingWindowId;
        }
        if ((i & 4) != 0) {
            quotaUtilization = poolStatus.utilization;
        }
        if ((i & 8) != 0) {
            quotaFreshness = poolStatus.freshness;
        }
        return poolStatus.copy(quotaStatus, str, quotaUtilization, quotaFreshness);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuotaStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDecidingWindowId() {
        return this.decidingWindowId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final QuotaUtilization getUtilization() {
        return this.utilization;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final QuotaFreshness getFreshness() {
        return this.freshness;
    }

    public final PoolStatus copy(QuotaStatus status, String decidingWindowId, QuotaUtilization utilization, QuotaFreshness freshness) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(freshness, "freshness");
        return new PoolStatus(status, decidingWindowId, utilization, freshness);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoolStatus)) {
            return false;
        }
        PoolStatus poolStatus = (PoolStatus) other;
        return this.status == poolStatus.status && Intrinsics.areEqual(this.decidingWindowId, poolStatus.decidingWindowId) && Intrinsics.areEqual(this.utilization, poolStatus.utilization) && this.freshness == poolStatus.freshness;
    }

    public int hashCode() {
        return (((((this.status.hashCode() * 31) + (this.decidingWindowId == null ? 0 : this.decidingWindowId.hashCode())) * 31) + (this.utilization != null ? this.utilization.hashCode() : 0)) * 31) + this.freshness.hashCode();
    }

    public String toString() {
        return "PoolStatus(status=" + this.status + ", decidingWindowId=" + this.decidingWindowId + ", utilization=" + this.utilization + ", freshness=" + this.freshness + ")";
    }

    public PoolStatus(QuotaStatus status, String decidingWindowId, QuotaUtilization utilization, QuotaFreshness freshness) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(freshness, "freshness");
        this.status = status;
        this.decidingWindowId = decidingWindowId;
        this.utilization = utilization;
        this.freshness = freshness;
    }

    public final QuotaStatus getStatus() {
        return this.status;
    }

    public final String getDecidingWindowId() {
        return this.decidingWindowId;
    }

    public final QuotaUtilization getUtilization() {
        return this.utilization;
    }

    public final QuotaFreshness getFreshness() {
        return this.freshness;
    }
}
