package com.mibot.capsule;

import com.mibot.cap.phone.a11y.OverlayArea;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CapsuleDock.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0014\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0002\u0010\u0018J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006("}, d2 = {"Lcom/mibot/capsule/DockArea;", "", "width", "", "left", "top", "right", "bottom", "edgeLeft", "edgeRight", "<init>", "(IIIIIII)V", "getWidth", "()I", "getLeft", "getTop", "getRight", "getBottom", "getEdgeLeft", "getEdgeRight", "above", "imeTop", "gap", "room", "(Ljava/lang/Integer;II)Lcom/mibot/capsule/DockArea;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DockArea {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int bottom;
    private final int edgeLeft;
    private final int edgeRight;
    private final int left;
    private final int right;
    private final int top;
    private final int width;

    public static /* synthetic */ DockArea copy$default(DockArea dockArea, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i = dockArea.width;
        }
        if ((i8 & 2) != 0) {
            i2 = dockArea.left;
        }
        int i9 = i2;
        if ((i8 & 4) != 0) {
            i3 = dockArea.top;
        }
        int i10 = i3;
        if ((i8 & 8) != 0) {
            i4 = dockArea.right;
        }
        int i11 = i4;
        if ((i8 & 16) != 0) {
            i5 = dockArea.bottom;
        }
        int i12 = i5;
        if ((i8 & 32) != 0) {
            i6 = dockArea.edgeLeft;
        }
        int i13 = i6;
        if ((i8 & 64) != 0) {
            i7 = dockArea.edgeRight;
        }
        return dockArea.copy(i, i9, i10, i11, i12, i13, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRight() {
        return this.right;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getEdgeLeft() {
        return this.edgeLeft;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getEdgeRight() {
        return this.edgeRight;
    }

    public final DockArea copy(int width, int left, int top, int right, int bottom, int edgeLeft, int edgeRight) {
        return new DockArea(width, left, top, right, bottom, edgeLeft, edgeRight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DockArea)) {
            return false;
        }
        DockArea dockArea = (DockArea) other;
        return this.width == dockArea.width && this.left == dockArea.left && this.top == dockArea.top && this.right == dockArea.right && this.bottom == dockArea.bottom && this.edgeLeft == dockArea.edgeLeft && this.edgeRight == dockArea.edgeRight;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.left)) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.right)) * 31) + Integer.hashCode(this.bottom)) * 31) + Integer.hashCode(this.edgeLeft)) * 31) + Integer.hashCode(this.edgeRight);
    }

    public String toString() {
        return "DockArea(width=" + this.width + ", left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ", edgeLeft=" + this.edgeLeft + ", edgeRight=" + this.edgeRight + ")";
    }

    public DockArea(int width, int left, int top, int right, int bottom, int edgeLeft, int edgeRight) {
        this.width = width;
        this.left = left;
        this.top = top;
        this.right = right;
        this.bottom = bottom;
        this.edgeLeft = edgeLeft;
        this.edgeRight = edgeRight;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.top;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getEdgeLeft() {
        return this.edgeLeft;
    }

    public final int getEdgeRight() {
        return this.edgeRight;
    }

    public final DockArea above(Integer imeTop, int gap, int room) {
        return imeTop == null ? this : copy$default(this, 0, 0, 0, 0, RangesKt.coerceAtLeast(Math.min(this.bottom, (imeTop.intValue() - gap) + room), this.top), 0, 0, 111, null);
    }

    /* JADX INFO: compiled from: CapsuleDock.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/mibot/capsule/DockArea$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/capsule/DockArea;", "area", "Lcom/mibot/cap/phone/a11y/OverlayArea;", "margin", "", "gap", "room", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DockArea of(OverlayArea area, int margin, int gap, int room) {
            Intrinsics.checkNotNullParameter(area, "area");
            return new DockArea(area.getWidth(), (area.getInsetLeft() + margin) - room, (area.getInsetTop() + gap) - room, ((area.getWidth() - area.getInsetRight()) - margin) + room, ((area.getHeight() - area.getInsetBottom()) - gap) + room, area.getInsetLeft() - room, (area.getWidth() - area.getInsetRight()) + room);
        }
    }
}
