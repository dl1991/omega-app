package com.mibot.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/mibot/cap/phone/a11y/OverlayArea;", "", "width", "", "height", "insetLeft", "insetTop", "insetRight", "insetBottom", "<init>", "(IIIIII)V", "getWidth", "()I", "getHeight", "getInsetLeft", "getInsetTop", "getInsetRight", "getInsetBottom", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OverlayArea {
    public static final int $stable = 0;
    private final int height;
    private final int insetBottom;
    private final int insetLeft;
    private final int insetRight;
    private final int insetTop;
    private final int width;

    public static /* synthetic */ OverlayArea copy$default(OverlayArea overlayArea, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = overlayArea.width;
        }
        if ((i7 & 2) != 0) {
            i2 = overlayArea.height;
        }
        int i8 = i2;
        if ((i7 & 4) != 0) {
            i3 = overlayArea.insetLeft;
        }
        int i9 = i3;
        if ((i7 & 8) != 0) {
            i4 = overlayArea.insetTop;
        }
        int i10 = i4;
        if ((i7 & 16) != 0) {
            i5 = overlayArea.insetRight;
        }
        int i11 = i5;
        if ((i7 & 32) != 0) {
            i6 = overlayArea.insetBottom;
        }
        return overlayArea.copy(i, i8, i9, i10, i11, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getInsetLeft() {
        return this.insetLeft;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getInsetTop() {
        return this.insetTop;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getInsetRight() {
        return this.insetRight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getInsetBottom() {
        return this.insetBottom;
    }

    public final OverlayArea copy(int width, int height, int insetLeft, int insetTop, int insetRight, int insetBottom) {
        return new OverlayArea(width, height, insetLeft, insetTop, insetRight, insetBottom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayArea)) {
            return false;
        }
        OverlayArea overlayArea = (OverlayArea) other;
        return this.width == overlayArea.width && this.height == overlayArea.height && this.insetLeft == overlayArea.insetLeft && this.insetTop == overlayArea.insetTop && this.insetRight == overlayArea.insetRight && this.insetBottom == overlayArea.insetBottom;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.insetLeft)) * 31) + Integer.hashCode(this.insetTop)) * 31) + Integer.hashCode(this.insetRight)) * 31) + Integer.hashCode(this.insetBottom);
    }

    public String toString() {
        return "OverlayArea(width=" + this.width + ", height=" + this.height + ", insetLeft=" + this.insetLeft + ", insetTop=" + this.insetTop + ", insetRight=" + this.insetRight + ", insetBottom=" + this.insetBottom + ")";
    }

    public OverlayArea(int width, int height, int insetLeft, int insetTop, int insetRight, int insetBottom) {
        this.width = width;
        this.height = height;
        this.insetLeft = insetLeft;
        this.insetTop = insetTop;
        this.insetRight = insetRight;
        this.insetBottom = insetBottom;
    }

    public /* synthetic */ OverlayArea(int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? 0 : i6);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getInsetBottom() {
        return this.insetBottom;
    }

    public final int getInsetLeft() {
        return this.insetLeft;
    }

    public final int getInsetRight() {
        return this.insetRight;
    }

    public final int getInsetTop() {
        return this.insetTop;
    }
}
