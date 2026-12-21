package com.openminis.app.mikova.selfhost;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfHostConfig.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/mikova/selfhost/SelfHostTestResult;", "", "ok", "", "message", "", "latencyMs", "", "<init>", "(ZLjava/lang/String;J)V", "getOk", "()Z", "getMessage", "()Ljava/lang/String;", "getLatencyMs", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfHostTestResult {
    public static final int $stable = 0;
    private final long latencyMs;
    private final String message;
    private final boolean ok;

    public static /* synthetic */ SelfHostTestResult copy$default(SelfHostTestResult selfHostTestResult, boolean z, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = selfHostTestResult.ok;
        }
        if ((i & 2) != 0) {
            str = selfHostTestResult.message;
        }
        if ((i & 4) != 0) {
            j = selfHostTestResult.latencyMs;
        }
        return selfHostTestResult.copy(z, str, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getLatencyMs() {
        return this.latencyMs;
    }

    public final SelfHostTestResult copy(boolean ok, String message, long latencyMs) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new SelfHostTestResult(ok, message, latencyMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfHostTestResult)) {
            return false;
        }
        SelfHostTestResult selfHostTestResult = (SelfHostTestResult) other;
        return this.ok == selfHostTestResult.ok && Intrinsics.areEqual(this.message, selfHostTestResult.message) && this.latencyMs == selfHostTestResult.latencyMs;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.ok) * 31) + this.message.hashCode()) * 31) + Long.hashCode(this.latencyMs);
    }

    public String toString() {
        return "SelfHostTestResult(ok=" + this.ok + ", message=" + this.message + ", latencyMs=" + this.latencyMs + ")";
    }

    public SelfHostTestResult(boolean ok, String message, long latencyMs) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.ok = ok;
        this.message = message;
        this.latencyMs = latencyMs;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final String getMessage() {
        return this.message;
    }

    public final long getLatencyMs() {
        return this.latencyMs;
    }
}
