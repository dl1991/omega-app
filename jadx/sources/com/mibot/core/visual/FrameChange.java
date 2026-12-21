package com.mibot.core.visual;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameGrid.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/visual/FrameChange;", "", "whole", "", "region", "<init>", "(DLjava/lang/Double;)V", "getWhole", "()D", "getRegion", "()Ljava/lang/Double;", "Ljava/lang/Double;", "visible", "", "getVisible", "()Z", "large", "getLarge", "component1", "component2", "copy", "(DLjava/lang/Double;)Lcom/mibot/core/visual/FrameChange;", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FrameChange {
    private final Double region;
    private final double whole;

    public static /* synthetic */ FrameChange copy$default(FrameChange frameChange, double d, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = frameChange.whole;
        }
        if ((i & 2) != 0) {
            d2 = frameChange.region;
        }
        return frameChange.copy(d, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getWhole() {
        return this.whole;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getRegion() {
        return this.region;
    }

    public final FrameChange copy(double whole, Double region) {
        return new FrameChange(whole, region);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameChange)) {
            return false;
        }
        FrameChange frameChange = (FrameChange) other;
        return Double.compare(this.whole, frameChange.whole) == 0 && Intrinsics.areEqual((Object) this.region, (Object) frameChange.region);
    }

    public int hashCode() {
        return (Double.hashCode(this.whole) * 31) + (this.region == null ? 0 : this.region.hashCode());
    }

    public String toString() {
        return "FrameChange(whole=" + this.whole + ", region=" + this.region + ")";
    }

    public FrameChange(double whole, Double region) {
        this.whole = whole;
        this.region = region;
    }

    public final Double getRegion() {
        return this.region;
    }

    public final double getWhole() {
        return this.whole;
    }

    public final boolean getVisible() {
        if (this.whole < 0.01d) {
            Double d = this.region;
            if ((d != null ? d.doubleValue() : 0.0d) < 0.15d) {
                return false;
            }
        }
        return true;
    }

    public final boolean getLarge() {
        return this.whole >= 0.25d;
    }
}
