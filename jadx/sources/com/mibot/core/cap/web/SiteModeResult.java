package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebPort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/cap/web/SiteModeResult;", "", "host", "", "mobile", "", "reloaded", "<init>", "(Ljava/lang/String;ZZ)V", "getHost", "()Ljava/lang/String;", "getMobile", "()Z", "getReloaded", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SiteModeResult {
    private final String host;
    private final boolean mobile;
    private final boolean reloaded;

    public static /* synthetic */ SiteModeResult copy$default(SiteModeResult siteModeResult, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = siteModeResult.host;
        }
        if ((i & 2) != 0) {
            z = siteModeResult.mobile;
        }
        if ((i & 4) != 0) {
            z2 = siteModeResult.reloaded;
        }
        return siteModeResult.copy(str, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getMobile() {
        return this.mobile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getReloaded() {
        return this.reloaded;
    }

    public final SiteModeResult copy(String host, boolean mobile, boolean reloaded) {
        Intrinsics.checkNotNullParameter(host, "host");
        return new SiteModeResult(host, mobile, reloaded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SiteModeResult)) {
            return false;
        }
        SiteModeResult siteModeResult = (SiteModeResult) other;
        return Intrinsics.areEqual(this.host, siteModeResult.host) && this.mobile == siteModeResult.mobile && this.reloaded == siteModeResult.reloaded;
    }

    public int hashCode() {
        return (((this.host.hashCode() * 31) + Boolean.hashCode(this.mobile)) * 31) + Boolean.hashCode(this.reloaded);
    }

    public String toString() {
        return "SiteModeResult(host=" + this.host + ", mobile=" + this.mobile + ", reloaded=" + this.reloaded + ")";
    }

    public SiteModeResult(String host, boolean mobile, boolean reloaded) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.mobile = mobile;
        this.reloaded = reloaded;
    }

    public final String getHost() {
        return this.host;
    }

    public final boolean getMobile() {
        return this.mobile;
    }

    public final boolean getReloaded() {
        return this.reloaded;
    }
}
