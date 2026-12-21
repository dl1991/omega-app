package com.mibot.core.oauth;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XaiAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/oauth/XaiEndpoints;", "", "deviceUrl", "", "tokenUrl", "userinfoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceUrl", "()Ljava/lang/String;", "getTokenUrl", "getUserinfoUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class XaiEndpoints {
    private final String deviceUrl;
    private final String tokenUrl;
    private final String userinfoUrl;

    public static /* synthetic */ XaiEndpoints copy$default(XaiEndpoints xaiEndpoints, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xaiEndpoints.deviceUrl;
        }
        if ((i & 2) != 0) {
            str2 = xaiEndpoints.tokenUrl;
        }
        if ((i & 4) != 0) {
            str3 = xaiEndpoints.userinfoUrl;
        }
        return xaiEndpoints.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceUrl() {
        return this.deviceUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTokenUrl() {
        return this.tokenUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserinfoUrl() {
        return this.userinfoUrl;
    }

    public final XaiEndpoints copy(String deviceUrl, String tokenUrl, String userinfoUrl) {
        Intrinsics.checkNotNullParameter(deviceUrl, "deviceUrl");
        Intrinsics.checkNotNullParameter(tokenUrl, "tokenUrl");
        return new XaiEndpoints(deviceUrl, tokenUrl, userinfoUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XaiEndpoints)) {
            return false;
        }
        XaiEndpoints xaiEndpoints = (XaiEndpoints) other;
        return Intrinsics.areEqual(this.deviceUrl, xaiEndpoints.deviceUrl) && Intrinsics.areEqual(this.tokenUrl, xaiEndpoints.tokenUrl) && Intrinsics.areEqual(this.userinfoUrl, xaiEndpoints.userinfoUrl);
    }

    public int hashCode() {
        return (((this.deviceUrl.hashCode() * 31) + this.tokenUrl.hashCode()) * 31) + (this.userinfoUrl == null ? 0 : this.userinfoUrl.hashCode());
    }

    public String toString() {
        return "XaiEndpoints(deviceUrl=" + this.deviceUrl + ", tokenUrl=" + this.tokenUrl + ", userinfoUrl=" + this.userinfoUrl + ")";
    }

    public XaiEndpoints(String deviceUrl, String tokenUrl, String userinfoUrl) {
        Intrinsics.checkNotNullParameter(deviceUrl, "deviceUrl");
        Intrinsics.checkNotNullParameter(tokenUrl, "tokenUrl");
        this.deviceUrl = deviceUrl;
        this.tokenUrl = tokenUrl;
        this.userinfoUrl = userinfoUrl;
    }

    public final String getDeviceUrl() {
        return this.deviceUrl;
    }

    public final String getTokenUrl() {
        return this.tokenUrl;
    }

    public final String getUserinfoUrl() {
        return this.userinfoUrl;
    }
}
