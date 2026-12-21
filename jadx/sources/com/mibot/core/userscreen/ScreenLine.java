package com.mibot.core.userscreen;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserScreen.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/userscreen/ScreenLine;", "", "text", "", "x", "", "y", "<init>", "(Ljava/lang/String;II)V", "getText", "()Ljava/lang/String;", "getX", "()I", "getY", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScreenLine {
    private final String text;
    private final int x;
    private final int y;

    public static /* synthetic */ ScreenLine copy$default(ScreenLine screenLine, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = screenLine.text;
        }
        if ((i3 & 2) != 0) {
            i = screenLine.x;
        }
        if ((i3 & 4) != 0) {
            i2 = screenLine.y;
        }
        return screenLine.copy(str, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getY() {
        return this.y;
    }

    public final ScreenLine copy(String text, int x, int y) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new ScreenLine(text, x, y);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenLine)) {
            return false;
        }
        ScreenLine screenLine = (ScreenLine) other;
        return Intrinsics.areEqual(this.text, screenLine.text) && this.x == screenLine.x && this.y == screenLine.y;
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y);
    }

    public String toString() {
        return "ScreenLine(text=" + this.text + ", x=" + this.x + ", y=" + this.y + ")";
    }

    public ScreenLine(String text, int x, int y) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.x = x;
        this.y = y;
    }

    public final String getText() {
        return this.text;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }
}
