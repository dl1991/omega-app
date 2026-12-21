package com.mibot.core.selfcheck;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfCheck.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/selfcheck/CheckOutcome;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/selfcheck/CheckStatus;", "detail", "", "advice", "Lcom/mibot/core/selfcheck/Advice;", "<init>", "(Lcom/mibot/core/selfcheck/CheckStatus;Ljava/lang/String;Lcom/mibot/core/selfcheck/Advice;)V", "getStatus", "()Lcom/mibot/core/selfcheck/CheckStatus;", "getDetail", "()Ljava/lang/String;", "getAdvice", "()Lcom/mibot/core/selfcheck/Advice;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CheckOutcome {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Advice advice;
    private final String detail;
    private final CheckStatus status;

    public static /* synthetic */ CheckOutcome copy$default(CheckOutcome checkOutcome, CheckStatus checkStatus, String str, Advice advice, int i, Object obj) {
        if ((i & 1) != 0) {
            checkStatus = checkOutcome.status;
        }
        if ((i & 2) != 0) {
            str = checkOutcome.detail;
        }
        if ((i & 4) != 0) {
            advice = checkOutcome.advice;
        }
        return checkOutcome.copy(checkStatus, str, advice);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CheckStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Advice getAdvice() {
        return this.advice;
    }

    public final CheckOutcome copy(CheckStatus status, String detail, Advice advice) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new CheckOutcome(status, detail, advice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckOutcome)) {
            return false;
        }
        CheckOutcome checkOutcome = (CheckOutcome) other;
        return this.status == checkOutcome.status && Intrinsics.areEqual(this.detail, checkOutcome.detail) && this.advice == checkOutcome.advice;
    }

    public int hashCode() {
        return (((this.status.hashCode() * 31) + this.detail.hashCode()) * 31) + (this.advice == null ? 0 : this.advice.hashCode());
    }

    public String toString() {
        return "CheckOutcome(status=" + this.status + ", detail=" + this.detail + ", advice=" + this.advice + ")";
    }

    /* JADX INFO: compiled from: SelfCheck.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u001a\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\r"}, d2 = {"Lcom/mibot/core/selfcheck/CheckOutcome$Companion;", "", "<init>", "()V", "pass", "Lcom/mibot/core/selfcheck/CheckOutcome;", "detail", "", RcloneChunkedUpload.PARTIAL_SUFFIX, "advice", "Lcom/mibot/core/selfcheck/Advice;", "fail", "skipped", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CheckOutcome pass(String detail) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new CheckOutcome(CheckStatus.Pass, detail, null, 4, null);
        }

        public final CheckOutcome partial(String detail, Advice advice) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            Intrinsics.checkNotNullParameter(advice, "advice");
            return new CheckOutcome(CheckStatus.Partial, detail, advice);
        }

        public final CheckOutcome fail(String detail, Advice advice) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            Intrinsics.checkNotNullParameter(advice, "advice");
            return new CheckOutcome(CheckStatus.Fail, detail, advice);
        }

        public static /* synthetic */ CheckOutcome skipped$default(Companion companion, String str, Advice advice, int i, Object obj) {
            if ((i & 2) != 0) {
                advice = null;
            }
            return companion.skipped(str, advice);
        }

        public final CheckOutcome skipped(String detail, Advice advice) {
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new CheckOutcome(CheckStatus.Skipped, detail, advice);
        }
    }

    public CheckOutcome(CheckStatus status, String detail, Advice advice) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.status = status;
        this.detail = detail;
        this.advice = advice;
    }

    public /* synthetic */ CheckOutcome(CheckStatus checkStatus, String str, Advice advice, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(checkStatus, str, (i & 4) != 0 ? null : advice);
    }

    public final Advice getAdvice() {
        return this.advice;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final CheckStatus getStatus() {
        return this.status;
    }
}
