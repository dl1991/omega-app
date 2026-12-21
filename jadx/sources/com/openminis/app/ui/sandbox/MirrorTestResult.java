package com.openminis.app.ui.sandbox;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J0\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/sandbox/MirrorTestResult;", "", "mirror", "Lcom/openminis/app/ui/sandbox/MirrorEntry;", "latencyMs", "", "error", "", "<init>", "(Lcom/openminis/app/ui/sandbox/MirrorEntry;Ljava/lang/Integer;Ljava/lang/String;)V", "getMirror", "()Lcom/openminis/app/ui/sandbox/MirrorEntry;", "getLatencyMs", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getError", "()Ljava/lang/String;", "isSuccess", "", "()Z", "component1", "component2", "component3", "copy", "(Lcom/openminis/app/ui/sandbox/MirrorEntry;Ljava/lang/Integer;Ljava/lang/String;)Lcom/openminis/app/ui/sandbox/MirrorTestResult;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MirrorTestResult {
    public static final int $stable = 0;
    private final String error;
    private final Integer latencyMs;
    private final MirrorEntry mirror;

    public static /* synthetic */ MirrorTestResult copy$default(MirrorTestResult mirrorTestResult, MirrorEntry mirrorEntry, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            mirrorEntry = mirrorTestResult.mirror;
        }
        if ((i & 2) != 0) {
            num = mirrorTestResult.latencyMs;
        }
        if ((i & 4) != 0) {
            str = mirrorTestResult.error;
        }
        return mirrorTestResult.copy(mirrorEntry, num, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MirrorEntry getMirror() {
        return this.mirror;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getLatencyMs() {
        return this.latencyMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final MirrorTestResult copy(MirrorEntry mirror, Integer latencyMs, String error) {
        Intrinsics.checkNotNullParameter(mirror, "mirror");
        return new MirrorTestResult(mirror, latencyMs, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MirrorTestResult)) {
            return false;
        }
        MirrorTestResult mirrorTestResult = (MirrorTestResult) other;
        return Intrinsics.areEqual(this.mirror, mirrorTestResult.mirror) && Intrinsics.areEqual(this.latencyMs, mirrorTestResult.latencyMs) && Intrinsics.areEqual(this.error, mirrorTestResult.error);
    }

    public int hashCode() {
        return (((this.mirror.hashCode() * 31) + (this.latencyMs == null ? 0 : this.latencyMs.hashCode())) * 31) + (this.error != null ? this.error.hashCode() : 0);
    }

    public String toString() {
        return "MirrorTestResult(mirror=" + this.mirror + ", latencyMs=" + this.latencyMs + ", error=" + this.error + ")";
    }

    public MirrorTestResult(MirrorEntry mirror, Integer latencyMs, String error) {
        Intrinsics.checkNotNullParameter(mirror, "mirror");
        this.mirror = mirror;
        this.latencyMs = latencyMs;
        this.error = error;
    }

    public /* synthetic */ MirrorTestResult(MirrorEntry mirrorEntry, Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mirrorEntry, num, (i & 4) != 0 ? null : str);
    }

    public final MirrorEntry getMirror() {
        return this.mirror;
    }

    public final Integer getLatencyMs() {
        return this.latencyMs;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean isSuccess() {
        return this.latencyMs != null;
    }
}
