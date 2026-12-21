package com.openminis.app.quota;

import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/quota/QuotaUtilization;", "", "percent", "Ljava/math/BigDecimal;", "basis", "Lcom/openminis/app/quota/QuotaUtilization$Basis;", "<init>", "(Ljava/math/BigDecimal;Lcom/openminis/app/quota/QuotaUtilization$Basis;)V", "getPercent", "()Ljava/math/BigDecimal;", "getBasis", "()Lcom/openminis/app/quota/QuotaUtilization$Basis;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Basis", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuotaUtilization {
    public static final int $stable = 8;
    private final Basis basis;
    private final BigDecimal percent;

    public static /* synthetic */ QuotaUtilization copy$default(QuotaUtilization quotaUtilization, BigDecimal bigDecimal, Basis basis, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = quotaUtilization.percent;
        }
        if ((i & 2) != 0) {
            basis = quotaUtilization.basis;
        }
        return quotaUtilization.copy(bigDecimal, basis);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BigDecimal getPercent() {
        return this.percent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Basis getBasis() {
        return this.basis;
    }

    public final QuotaUtilization copy(BigDecimal percent, Basis basis) {
        Intrinsics.checkNotNullParameter(percent, "percent");
        Intrinsics.checkNotNullParameter(basis, "basis");
        return new QuotaUtilization(percent, basis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaUtilization)) {
            return false;
        }
        QuotaUtilization quotaUtilization = (QuotaUtilization) other;
        return Intrinsics.areEqual(this.percent, quotaUtilization.percent) && this.basis == quotaUtilization.basis;
    }

    public int hashCode() {
        return (this.percent.hashCode() * 31) + this.basis.hashCode();
    }

    public String toString() {
        return "QuotaUtilization(percent=" + this.percent + ", basis=" + this.basis + ")";
    }

    public QuotaUtilization(BigDecimal percent, Basis basis) {
        Intrinsics.checkNotNullParameter(percent, "percent");
        Intrinsics.checkNotNullParameter(basis, "basis");
        this.percent = percent;
        this.basis = basis;
    }

    public final BigDecimal getPercent() {
        return this.percent;
    }

    public final Basis getBasis() {
        return this.basis;
    }

    /* JADX INFO: compiled from: QuotaModels.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/quota/QuotaUtilization$Basis;", "", "<init>", "(Ljava/lang/String;I)V", "reported", "reportedComplement", "computed", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Basis {
        reported,
        reportedComplement,
        computed;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Basis> getEntries() {
            return $ENTRIES;
        }
    }
}
