package com.mibot.core.selfcheck;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfCheck.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JI\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/mibot/core/selfcheck/CheckResult;", "", "check", "Lcom/mibot/core/selfcheck/SelfCheck;", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/selfcheck/CheckStatus;", "detail", "", "advice", "Lcom/mibot/core/selfcheck/Advice;", "blockedBy", "durationMs", "", "<init>", "(Lcom/mibot/core/selfcheck/SelfCheck;Lcom/mibot/core/selfcheck/CheckStatus;Ljava/lang/String;Lcom/mibot/core/selfcheck/Advice;Lcom/mibot/core/selfcheck/SelfCheck;J)V", "getCheck", "()Lcom/mibot/core/selfcheck/SelfCheck;", "getStatus", "()Lcom/mibot/core/selfcheck/CheckStatus;", "getDetail", "()Ljava/lang/String;", "getAdvice", "()Lcom/mibot/core/selfcheck/Advice;", "getBlockedBy", "getDurationMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CheckResult {
    private final Advice advice;
    private final SelfCheck blockedBy;
    private final SelfCheck check;
    private final String detail;
    private final long durationMs;
    private final CheckStatus status;

    public static /* synthetic */ CheckResult copy$default(CheckResult checkResult, SelfCheck selfCheck, CheckStatus checkStatus, String str, Advice advice, SelfCheck selfCheck2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            selfCheck = checkResult.check;
        }
        if ((i & 2) != 0) {
            checkStatus = checkResult.status;
        }
        CheckStatus checkStatus2 = checkStatus;
        if ((i & 4) != 0) {
            str = checkResult.detail;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            advice = checkResult.advice;
        }
        Advice advice2 = advice;
        if ((i & 16) != 0) {
            selfCheck2 = checkResult.blockedBy;
        }
        SelfCheck selfCheck3 = selfCheck2;
        if ((i & 32) != 0) {
            j = checkResult.durationMs;
        }
        return checkResult.copy(selfCheck, checkStatus2, str2, advice2, selfCheck3, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SelfCheck getCheck() {
        return this.check;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CheckStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Advice getAdvice() {
        return this.advice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SelfCheck getBlockedBy() {
        return this.blockedBy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    public final CheckResult copy(SelfCheck check, CheckStatus status, String detail, Advice advice, SelfCheck blockedBy, long durationMs) {
        Intrinsics.checkNotNullParameter(check, "check");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new CheckResult(check, status, detail, advice, blockedBy, durationMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckResult)) {
            return false;
        }
        CheckResult checkResult = (CheckResult) other;
        return this.check == checkResult.check && this.status == checkResult.status && Intrinsics.areEqual(this.detail, checkResult.detail) && this.advice == checkResult.advice && this.blockedBy == checkResult.blockedBy && this.durationMs == checkResult.durationMs;
    }

    public int hashCode() {
        return (((((((((this.check.hashCode() * 31) + this.status.hashCode()) * 31) + this.detail.hashCode()) * 31) + (this.advice == null ? 0 : this.advice.hashCode())) * 31) + (this.blockedBy != null ? this.blockedBy.hashCode() : 0)) * 31) + Long.hashCode(this.durationMs);
    }

    public String toString() {
        return "CheckResult(check=" + this.check + ", status=" + this.status + ", detail=" + this.detail + ", advice=" + this.advice + ", blockedBy=" + this.blockedBy + ", durationMs=" + this.durationMs + ")";
    }

    public CheckResult(SelfCheck check, CheckStatus status, String detail, Advice advice, SelfCheck blockedBy, long durationMs) {
        Intrinsics.checkNotNullParameter(check, "check");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.check = check;
        this.status = status;
        this.detail = detail;
        this.advice = advice;
        this.blockedBy = blockedBy;
        this.durationMs = durationMs;
    }

    public /* synthetic */ CheckResult(SelfCheck selfCheck, CheckStatus checkStatus, String str, Advice advice, SelfCheck selfCheck2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(selfCheck, (i & 2) != 0 ? CheckStatus.Pending : checkStatus, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? null : advice, (i & 16) == 0 ? selfCheck2 : null, (i & 32) != 0 ? 0L : j);
    }

    public final SelfCheck getCheck() {
        return this.check;
    }

    public final CheckStatus getStatus() {
        return this.status;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final Advice getAdvice() {
        return this.advice;
    }

    public final SelfCheck getBlockedBy() {
        return this.blockedBy;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }
}
