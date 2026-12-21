package com.openminis.app.ui.chat.share;

import kotlin.Metadata;

/* JADX INFO: compiled from: ChatSharePreviewControls.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/share/SegmentFrame;", "", "x", "", "width", "height", "<init>", "(FFF)V", "getX", "()F", "getWidth", "getHeight", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class SegmentFrame {
    private final float height;
    private final float width;
    private final float x;

    public static /* synthetic */ SegmentFrame copy$default(SegmentFrame segmentFrame, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            f = segmentFrame.x;
        }
        if ((i & 2) != 0) {
            f2 = segmentFrame.width;
        }
        if ((i & 4) != 0) {
            f3 = segmentFrame.height;
        }
        return segmentFrame.copy(f, f2, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    public final SegmentFrame copy(float x, float width, float height) {
        return new SegmentFrame(x, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentFrame)) {
            return false;
        }
        SegmentFrame segmentFrame = (SegmentFrame) other;
        return Float.compare(this.x, segmentFrame.x) == 0 && Float.compare(this.width, segmentFrame.width) == 0 && Float.compare(this.height, segmentFrame.height) == 0;
    }

    public int hashCode() {
        return (((Float.hashCode(this.x) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height);
    }

    public String toString() {
        return "SegmentFrame(x=" + this.x + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public SegmentFrame(float x, float width, float height) {
        this.x = x;
        this.width = width;
        this.height = height;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }
}
