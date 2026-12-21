package com.mibot.capsule;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleDock.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/capsule/CapsuleDock;", "", "side", "Lcom/mibot/capsule/DockSide;", "fraction", "", "<init>", "(Lcom/mibot/capsule/DockSide;F)V", "getSide", "()Lcom/mibot/capsule/DockSide;", "getFraction", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CapsuleDock {
    public static final int $stable = 0;
    private final float fraction;
    private final DockSide side;

    /* JADX WARN: Multi-variable type inference failed */
    public CapsuleDock() {
        this(null, 0.0f, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CapsuleDock copy$default(CapsuleDock capsuleDock, DockSide dockSide, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            dockSide = capsuleDock.side;
        }
        if ((i & 2) != 0) {
            f = capsuleDock.fraction;
        }
        return capsuleDock.copy(dockSide, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DockSide getSide() {
        return this.side;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getFraction() {
        return this.fraction;
    }

    public final CapsuleDock copy(DockSide side, float fraction) {
        Intrinsics.checkNotNullParameter(side, "side");
        return new CapsuleDock(side, fraction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapsuleDock)) {
            return false;
        }
        CapsuleDock capsuleDock = (CapsuleDock) other;
        return this.side == capsuleDock.side && Float.compare(this.fraction, capsuleDock.fraction) == 0;
    }

    public int hashCode() {
        return (this.side.hashCode() * 31) + Float.hashCode(this.fraction);
    }

    public String toString() {
        return "CapsuleDock(side=" + this.side + ", fraction=" + this.fraction + ")";
    }

    public CapsuleDock(DockSide side, float fraction) {
        Intrinsics.checkNotNullParameter(side, "side");
        this.side = side;
        this.fraction = fraction;
    }

    public /* synthetic */ CapsuleDock(DockSide dockSide, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DockSide.Right : dockSide, (i & 2) != 0 ? 0.0f : f);
    }

    public final float getFraction() {
        return this.fraction;
    }

    public final DockSide getSide() {
        return this.side;
    }
}
