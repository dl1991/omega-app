package com.mibot.core.eval;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: EvalReport.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/eval/Prices;", "", "inputPerM", "", "outputPerM", "cachedPerM", "<init>", "(DDD)V", "getInputPerM", "()D", "getOutputPerM", "getCachedPerM", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Prices {
    private final double cachedPerM;
    private final double inputPerM;
    private final double outputPerM;

    public static /* synthetic */ Prices copy$default(Prices prices, double d, double d2, double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = prices.inputPerM;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = prices.outputPerM;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            d3 = prices.cachedPerM;
        }
        return prices.copy(d4, d5, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getInputPerM() {
        return this.inputPerM;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getOutputPerM() {
        return this.outputPerM;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getCachedPerM() {
        return this.cachedPerM;
    }

    public final Prices copy(double inputPerM, double outputPerM, double cachedPerM) {
        return new Prices(inputPerM, outputPerM, cachedPerM);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Prices)) {
            return false;
        }
        Prices prices = (Prices) other;
        return Double.compare(this.inputPerM, prices.inputPerM) == 0 && Double.compare(this.outputPerM, prices.outputPerM) == 0 && Double.compare(this.cachedPerM, prices.cachedPerM) == 0;
    }

    public int hashCode() {
        return (((Double.hashCode(this.inputPerM) * 31) + Double.hashCode(this.outputPerM)) * 31) + Double.hashCode(this.cachedPerM);
    }

    public String toString() {
        return "Prices(inputPerM=" + this.inputPerM + ", outputPerM=" + this.outputPerM + ", cachedPerM=" + this.cachedPerM + ")";
    }

    public Prices(double inputPerM, double outputPerM, double cachedPerM) {
        this.inputPerM = inputPerM;
        this.outputPerM = outputPerM;
        this.cachedPerM = cachedPerM;
    }

    public final double getCachedPerM() {
        return this.cachedPerM;
    }

    public final double getInputPerM() {
        return this.inputPerM;
    }

    public final double getOutputPerM() {
        return this.outputPerM;
    }
}
