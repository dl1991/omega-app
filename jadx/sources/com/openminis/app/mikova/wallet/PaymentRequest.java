package com.openminis.app.mikova.wallet;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentRequestCard.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/mikova/wallet/PaymentRequest;", "", "amountCents", "", "purpose", "", MainScreenWatch.KEY_FROM, "runId", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmountCents", "()J", "getPurpose", "()Ljava/lang/String;", "getFrom", "getRunId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaymentRequest {
    public static final int $stable = 0;
    private final long amountCents;
    private final String from;
    private final String purpose;
    private final String runId;

    public static /* synthetic */ PaymentRequest copy$default(PaymentRequest paymentRequest, long j, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = paymentRequest.amountCents;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = paymentRequest.purpose;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = paymentRequest.from;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = paymentRequest.runId;
        }
        return paymentRequest.copy(j2, str4, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAmountCents() {
        return this.amountCents;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    public final PaymentRequest copy(long amountCents, String purpose, String from, String runId) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(from, "from");
        return new PaymentRequest(amountCents, purpose, from, runId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentRequest)) {
            return false;
        }
        PaymentRequest paymentRequest = (PaymentRequest) other;
        return this.amountCents == paymentRequest.amountCents && Intrinsics.areEqual(this.purpose, paymentRequest.purpose) && Intrinsics.areEqual(this.from, paymentRequest.from) && Intrinsics.areEqual(this.runId, paymentRequest.runId);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.amountCents) * 31) + this.purpose.hashCode()) * 31) + this.from.hashCode()) * 31) + (this.runId == null ? 0 : this.runId.hashCode());
    }

    public String toString() {
        return "PaymentRequest(amountCents=" + this.amountCents + ", purpose=" + this.purpose + ", from=" + this.from + ", runId=" + this.runId + ")";
    }

    public PaymentRequest(long amountCents, String purpose, String from, String runId) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(from, "from");
        this.amountCents = amountCents;
        this.purpose = purpose;
        this.from = from;
        this.runId = runId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PaymentRequest(long j, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        if ((i & 8) == 0) {
            str4 = str3;
        } else {
            str4 = null;
        }
        this(j, str, str2, str4);
    }

    public final long getAmountCents() {
        return this.amountCents;
    }

    public final String getPurpose() {
        return this.purpose;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getRunId() {
        return this.runId;
    }
}
