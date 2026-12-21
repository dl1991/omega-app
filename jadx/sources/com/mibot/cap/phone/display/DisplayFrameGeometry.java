package com.mibot.cap.phone.display;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: DisplayFrameGeometry.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J'\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\""}, d2 = {"Lcom/mibot/cap/phone/display/DisplayFrameGeometry;", "", "bufferWidth", "", "bufferHeight", "rotation", "<init>", "(III)V", "getBufferWidth", "()I", "getBufferHeight", "getRotation", "sideways", "", "getSideways", "()Z", "width", "getWidth", "height", "getHeight", "previewWidth", "shortSide", "previewSize", "Lkotlin/Pair;", "maxWidth", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DisplayFrameGeometry {
    public static final int $stable = 0;
    private final int bufferHeight;
    private final int bufferWidth;
    private final int rotation;

    public static /* synthetic */ DisplayFrameGeometry copy$default(DisplayFrameGeometry displayFrameGeometry, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = displayFrameGeometry.bufferWidth;
        }
        if ((i4 & 2) != 0) {
            i2 = displayFrameGeometry.bufferHeight;
        }
        if ((i4 & 4) != 0) {
            i3 = displayFrameGeometry.rotation;
        }
        return displayFrameGeometry.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBufferWidth() {
        return this.bufferWidth;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBufferHeight() {
        return this.bufferHeight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRotation() {
        return this.rotation;
    }

    public final DisplayFrameGeometry copy(int bufferWidth, int bufferHeight, int rotation) {
        return new DisplayFrameGeometry(bufferWidth, bufferHeight, rotation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayFrameGeometry)) {
            return false;
        }
        DisplayFrameGeometry displayFrameGeometry = (DisplayFrameGeometry) other;
        return this.bufferWidth == displayFrameGeometry.bufferWidth && this.bufferHeight == displayFrameGeometry.bufferHeight && this.rotation == displayFrameGeometry.rotation;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.bufferWidth) * 31) + Integer.hashCode(this.bufferHeight)) * 31) + Integer.hashCode(this.rotation);
    }

    public String toString() {
        return "DisplayFrameGeometry(bufferWidth=" + this.bufferWidth + ", bufferHeight=" + this.bufferHeight + ", rotation=" + this.rotation + ")";
    }

    public DisplayFrameGeometry(int bufferWidth, int bufferHeight, int rotation) {
        this.bufferWidth = bufferWidth;
        this.bufferHeight = bufferHeight;
        this.rotation = rotation;
    }

    public final int getBufferHeight() {
        return this.bufferHeight;
    }

    public final int getBufferWidth() {
        return this.bufferWidth;
    }

    public final int getRotation() {
        return this.rotation;
    }

    private final boolean getSideways() {
        return this.rotation == 1 || this.rotation == 3;
    }

    public final int getWidth() {
        return getSideways() ? this.bufferHeight : this.bufferWidth;
    }

    public final int getHeight() {
        return getSideways() ? this.bufferWidth : this.bufferHeight;
    }

    public final int previewWidth(int shortSide) {
        return getWidth() > getHeight() ? Math.max(1, (int) ((((long) getWidth()) * ((long) shortSide)) / ((long) getHeight()))) : shortSide;
    }

    public final Pair<Integer, Integer> previewSize(int maxWidth) {
        int w = Math.min(maxWidth, getWidth());
        return TuplesKt.to(Integer.valueOf(w), Integer.valueOf(Math.max(1, (int) ((((long) getHeight()) * ((long) w)) / ((long) getWidth())))));
    }
}
