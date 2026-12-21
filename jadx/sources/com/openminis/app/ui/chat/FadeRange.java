package com.openminis.app.ui.chat;

import com.mibot.cap.phone.setup.RootControl;
import kotlin.Metadata;

/* JADX INFO: compiled from: StreamingFade.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/FadeRange;", "", RootControl.KEY_START, "", "end", "staggerMs", "", "<init>", "(IIJ)V", "getStart", "()I", "getEnd", "getStaggerMs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class FadeRange {
    private final int end;
    private final long staggerMs;
    private final int start;

    public static /* synthetic */ FadeRange copy$default(FadeRange fadeRange, int i, int i2, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = fadeRange.start;
        }
        if ((i3 & 2) != 0) {
            i2 = fadeRange.end;
        }
        if ((i3 & 4) != 0) {
            j = fadeRange.staggerMs;
        }
        return fadeRange.copy(i, i2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getStaggerMs() {
        return this.staggerMs;
    }

    public final FadeRange copy(int start, int end, long staggerMs) {
        return new FadeRange(start, end, staggerMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FadeRange)) {
            return false;
        }
        FadeRange fadeRange = (FadeRange) other;
        return this.start == fadeRange.start && this.end == fadeRange.end && this.staggerMs == fadeRange.staggerMs;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + Long.hashCode(this.staggerMs);
    }

    public String toString() {
        return "FadeRange(start=" + this.start + ", end=" + this.end + ", staggerMs=" + this.staggerMs + ")";
    }

    public FadeRange(int start, int end, long staggerMs) {
        this.start = start;
        this.end = end;
        this.staggerMs = staggerMs;
    }

    public final int getStart() {
        return this.start;
    }

    public final int getEnd() {
        return this.end;
    }

    public final long getStaggerMs() {
        return this.staggerMs;
    }
}
