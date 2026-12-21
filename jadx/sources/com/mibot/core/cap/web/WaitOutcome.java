package com.mibot.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebPort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/web/WaitOutcome;", "", "met", "", "waitedMs", "", ImagesContract.URL, "", "<init>", "(ZJLjava/lang/String;)V", "getMet", "()Z", "getWaitedMs", "()J", "getUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WaitOutcome {
    private final boolean met;
    private final String url;
    private final long waitedMs;

    public static /* synthetic */ WaitOutcome copy$default(WaitOutcome waitOutcome, boolean z, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = waitOutcome.met;
        }
        if ((i & 2) != 0) {
            j = waitOutcome.waitedMs;
        }
        if ((i & 4) != 0) {
            str = waitOutcome.url;
        }
        return waitOutcome.copy(z, j, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getMet() {
        return this.met;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getWaitedMs() {
        return this.waitedMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final WaitOutcome copy(boolean met, long waitedMs, String url) {
        return new WaitOutcome(met, waitedMs, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitOutcome)) {
            return false;
        }
        WaitOutcome waitOutcome = (WaitOutcome) other;
        return this.met == waitOutcome.met && this.waitedMs == waitOutcome.waitedMs && Intrinsics.areEqual(this.url, waitOutcome.url);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.met) * 31) + Long.hashCode(this.waitedMs)) * 31) + (this.url == null ? 0 : this.url.hashCode());
    }

    public String toString() {
        return "WaitOutcome(met=" + this.met + ", waitedMs=" + this.waitedMs + ", url=" + this.url + ")";
    }

    public WaitOutcome(boolean met, long waitedMs, String url) {
        this.met = met;
        this.waitedMs = waitedMs;
        this.url = url;
    }

    public final boolean getMet() {
        return this.met;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getWaitedMs() {
        return this.waitedMs;
    }
}
