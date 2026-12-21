package com.openminis.app.quota;

import java.math.BigDecimal;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuotaModels.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012 \b\u0002\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J!\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006HÆ\u0003J?\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032 \b\u0002\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR)\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/quota/QuotaThresholds;", "", "lowPercent", "Ljava/math/BigDecimal;", "exhaustedPercent", "lowBalance", "", "Lcom/openminis/app/quota/QuotaSubjectID;", "", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/util/Map;)V", "getLowPercent", "()Ljava/math/BigDecimal;", "getExhaustedPercent", "getLowBalance", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QuotaThresholds {
    public static final int $stable = 8;
    private final BigDecimal exhaustedPercent;
    private final Map<QuotaSubjectID, Map<String, BigDecimal>> lowBalance;
    private final BigDecimal lowPercent;

    public QuotaThresholds() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuotaThresholds copy$default(QuotaThresholds quotaThresholds, BigDecimal bigDecimal, BigDecimal bigDecimal2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = quotaThresholds.lowPercent;
        }
        if ((i & 2) != 0) {
            bigDecimal2 = quotaThresholds.exhaustedPercent;
        }
        if ((i & 4) != 0) {
            map = quotaThresholds.lowBalance;
        }
        return quotaThresholds.copy(bigDecimal, bigDecimal2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BigDecimal getLowPercent() {
        return this.lowPercent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BigDecimal getExhaustedPercent() {
        return this.exhaustedPercent;
    }

    public final Map<QuotaSubjectID, Map<String, BigDecimal>> component3() {
        return this.lowBalance;
    }

    public final QuotaThresholds copy(BigDecimal lowPercent, BigDecimal exhaustedPercent, Map<QuotaSubjectID, ? extends Map<String, ? extends BigDecimal>> lowBalance) {
        Intrinsics.checkNotNullParameter(lowPercent, "lowPercent");
        Intrinsics.checkNotNullParameter(exhaustedPercent, "exhaustedPercent");
        Intrinsics.checkNotNullParameter(lowBalance, "lowBalance");
        return new QuotaThresholds(lowPercent, exhaustedPercent, lowBalance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaThresholds)) {
            return false;
        }
        QuotaThresholds quotaThresholds = (QuotaThresholds) other;
        return Intrinsics.areEqual(this.lowPercent, quotaThresholds.lowPercent) && Intrinsics.areEqual(this.exhaustedPercent, quotaThresholds.exhaustedPercent) && Intrinsics.areEqual(this.lowBalance, quotaThresholds.lowBalance);
    }

    public int hashCode() {
        return (((this.lowPercent.hashCode() * 31) + this.exhaustedPercent.hashCode()) * 31) + this.lowBalance.hashCode();
    }

    public String toString() {
        return "QuotaThresholds(lowPercent=" + this.lowPercent + ", exhaustedPercent=" + this.exhaustedPercent + ", lowBalance=" + this.lowBalance + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QuotaThresholds(BigDecimal lowPercent, BigDecimal exhaustedPercent, Map<QuotaSubjectID, ? extends Map<String, ? extends BigDecimal>> lowBalance) {
        Intrinsics.checkNotNullParameter(lowPercent, "lowPercent");
        Intrinsics.checkNotNullParameter(exhaustedPercent, "exhaustedPercent");
        Intrinsics.checkNotNullParameter(lowBalance, "lowBalance");
        this.lowPercent = lowPercent;
        this.exhaustedPercent = exhaustedPercent;
        this.lowBalance = lowBalance;
    }

    public /* synthetic */ QuotaThresholds(BigDecimal bigDecimal, BigDecimal bigDecimal2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new BigDecimal(80) : bigDecimal, (i & 2) != 0 ? new BigDecimal(100) : bigDecimal2, (i & 4) != 0 ? MapsKt.emptyMap() : map);
    }

    public final BigDecimal getLowPercent() {
        return this.lowPercent;
    }

    public final BigDecimal getExhaustedPercent() {
        return this.exhaustedPercent;
    }

    public final Map<QuotaSubjectID, Map<String, BigDecimal>> getLowBalance() {
        return this.lowBalance;
    }
}
