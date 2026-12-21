package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Until.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/mibot/core/tool/Until;", "", "appears", "", "gone", "place", BuildConfig.UPDATE_CHANNEL, "", "timeoutMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getAppears", "()Ljava/lang/String;", "getGone", "getPlace", "getStable", "()Z", "getTimeoutMs", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Until {
    public static final long DEFAULT_MS = 8000;
    public static final long MAX_MS = 20000;
    private final String appears;
    private final String gone;
    private final String place;
    private final boolean stable;
    private final long timeoutMs;

    public Until() {
        this(null, null, null, false, 0L, 31, null);
    }

    public static /* synthetic */ Until copy$default(Until until, String str, String str2, String str3, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = until.appears;
        }
        if ((i & 2) != 0) {
            str2 = until.gone;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = until.place;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            z = until.stable;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            j = until.timeoutMs;
        }
        return until.copy(str, str4, str5, z2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppears() {
        return this.appears;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGone() {
        return this.gone;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlace() {
        return this.place;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getStable() {
        return this.stable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final Until copy(String appears, String gone, String place, boolean stable, long timeoutMs) {
        return new Until(appears, gone, place, stable, timeoutMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Until)) {
            return false;
        }
        Until until = (Until) other;
        return Intrinsics.areEqual(this.appears, until.appears) && Intrinsics.areEqual(this.gone, until.gone) && Intrinsics.areEqual(this.place, until.place) && this.stable == until.stable && this.timeoutMs == until.timeoutMs;
    }

    public int hashCode() {
        return ((((((((this.appears == null ? 0 : this.appears.hashCode()) * 31) + (this.gone == null ? 0 : this.gone.hashCode())) * 31) + (this.place != null ? this.place.hashCode() : 0)) * 31) + Boolean.hashCode(this.stable)) * 31) + Long.hashCode(this.timeoutMs);
    }

    public String toString() {
        return "Until(appears=" + this.appears + ", gone=" + this.gone + ", place=" + this.place + ", stable=" + this.stable + ", timeoutMs=" + this.timeoutMs + ")";
    }

    public Until(String appears, String gone, String place, boolean stable, long timeoutMs) {
        this.appears = appears;
        this.gone = gone;
        this.place = place;
        this.stable = stable;
        this.timeoutMs = timeoutMs;
    }

    public /* synthetic */ Until(String str, String str2, String str3, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) == 0 ? str3 : null, (i & 8) != 0 ? false : z, (i & 16) != 0 ? 8000L : j);
    }

    public final String getAppears() {
        return this.appears;
    }

    public final String getGone() {
        return this.gone;
    }

    public final String getPlace() {
        return this.place;
    }

    public final boolean getStable() {
        return this.stable;
    }

    public final long getTimeoutMs() {
        return this.timeoutMs;
    }
}
