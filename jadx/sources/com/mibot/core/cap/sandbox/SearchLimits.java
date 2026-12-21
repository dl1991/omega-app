package com.mibot.core.cap.sandbox;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.crash.TombstoneSummary;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/cap/sandbox/SearchLimits;", "", "maxFiles", "", "maxBytes", "", "timeMs", "<init>", "(IJJ)V", "getMaxFiles", "()I", "getMaxBytes", "()J", "getTimeMs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SearchLimits {
    private final long maxBytes;
    private final int maxFiles;
    private final long timeMs;

    public SearchLimits() {
        this(0, 0L, 0L, 7, null);
    }

    public static /* synthetic */ SearchLimits copy$default(SearchLimits searchLimits, int i, long j, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = searchLimits.maxFiles;
        }
        if ((i2 & 2) != 0) {
            j = searchLimits.maxBytes;
        }
        long j3 = j;
        if ((i2 & 4) != 0) {
            j2 = searchLimits.timeMs;
        }
        return searchLimits.copy(i, j3, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxFiles() {
        return this.maxFiles;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getMaxBytes() {
        return this.maxBytes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTimeMs() {
        return this.timeMs;
    }

    public final SearchLimits copy(int maxFiles, long maxBytes, long timeMs) {
        return new SearchLimits(maxFiles, maxBytes, timeMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLimits)) {
            return false;
        }
        SearchLimits searchLimits = (SearchLimits) other;
        return this.maxFiles == searchLimits.maxFiles && this.maxBytes == searchLimits.maxBytes && this.timeMs == searchLimits.timeMs;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.maxFiles) * 31) + Long.hashCode(this.maxBytes)) * 31) + Long.hashCode(this.timeMs);
    }

    public String toString() {
        return "SearchLimits(maxFiles=" + this.maxFiles + ", maxBytes=" + this.maxBytes + ", timeMs=" + this.timeMs + ")";
    }

    public SearchLimits(int maxFiles, long maxBytes, long timeMs) {
        this.maxFiles = maxFiles;
        this.maxBytes = maxBytes;
        this.timeMs = timeMs;
    }

    public /* synthetic */ SearchLimits(int i, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 5000 : i, (i2 & 2) != 0 ? TombstoneSummary.MAX_TOTAL_BYTES : j, (i2 & 4) != 0 ? 10000L : j2);
    }

    public final long getMaxBytes() {
        return this.maxBytes;
    }

    public final int getMaxFiles() {
        return this.maxFiles;
    }

    public final long getTimeMs() {
        return this.timeMs;
    }
}
