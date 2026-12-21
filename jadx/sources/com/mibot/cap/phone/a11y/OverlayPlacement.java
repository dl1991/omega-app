package com.mibot.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/phone/a11y/OverlayPlacement;", "", "gravity", "", "x", "y", "<init>", "(III)V", "getGravity", "()I", "getX", "getY", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OverlayPlacement {
    public static final int $stable = 0;
    private final int gravity;
    private final int x;
    private final int y;

    public static /* synthetic */ OverlayPlacement copy$default(OverlayPlacement overlayPlacement, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = overlayPlacement.gravity;
        }
        if ((i4 & 2) != 0) {
            i2 = overlayPlacement.x;
        }
        if ((i4 & 4) != 0) {
            i3 = overlayPlacement.y;
        }
        return overlayPlacement.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGravity() {
        return this.gravity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getY() {
        return this.y;
    }

    public final OverlayPlacement copy(int gravity, int x, int y) {
        return new OverlayPlacement(gravity, x, y);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayPlacement)) {
            return false;
        }
        OverlayPlacement overlayPlacement = (OverlayPlacement) other;
        return this.gravity == overlayPlacement.gravity && this.x == overlayPlacement.x && this.y == overlayPlacement.y;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.gravity) * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y);
    }

    public String toString() {
        return "OverlayPlacement(gravity=" + this.gravity + ", x=" + this.x + ", y=" + this.y + ")";
    }

    public OverlayPlacement(int gravity, int x, int y) {
        this.gravity = gravity;
        this.x = x;
        this.y = y;
    }

    public /* synthetic */ OverlayPlacement(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }
}
