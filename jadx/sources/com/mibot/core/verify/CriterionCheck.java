package com.mibot.core.verify;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Verifier.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/verify/CriterionCheck;", "", "criterion", "", NotificationCompat.CATEGORY_STATUS, "quote", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCriterion", "()Ljava/lang/String;", "getStatus", "getQuote", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CriterionCheck {
    private final String criterion;
    private final String quote;
    private final String status;

    public static /* synthetic */ CriterionCheck copy$default(CriterionCheck criterionCheck, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = criterionCheck.criterion;
        }
        if ((i & 2) != 0) {
            str2 = criterionCheck.status;
        }
        if ((i & 4) != 0) {
            str3 = criterionCheck.quote;
        }
        return criterionCheck.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCriterion() {
        return this.criterion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuote() {
        return this.quote;
    }

    public final CriterionCheck copy(String criterion, String status, String quote) {
        Intrinsics.checkNotNullParameter(criterion, "criterion");
        Intrinsics.checkNotNullParameter(status, "status");
        return new CriterionCheck(criterion, status, quote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CriterionCheck)) {
            return false;
        }
        CriterionCheck criterionCheck = (CriterionCheck) other;
        return Intrinsics.areEqual(this.criterion, criterionCheck.criterion) && Intrinsics.areEqual(this.status, criterionCheck.status) && Intrinsics.areEqual(this.quote, criterionCheck.quote);
    }

    public int hashCode() {
        return (((this.criterion.hashCode() * 31) + this.status.hashCode()) * 31) + (this.quote == null ? 0 : this.quote.hashCode());
    }

    public String toString() {
        return "CriterionCheck(criterion=" + this.criterion + ", status=" + this.status + ", quote=" + this.quote + ")";
    }

    public CriterionCheck(String criterion, String status, String quote) {
        Intrinsics.checkNotNullParameter(criterion, "criterion");
        Intrinsics.checkNotNullParameter(status, "status");
        this.criterion = criterion;
        this.status = status;
        this.quote = quote;
    }

    public final String getCriterion() {
        return this.criterion;
    }

    public final String getQuote() {
        return this.quote;
    }

    public final String getStatus() {
        return this.status;
    }
}
