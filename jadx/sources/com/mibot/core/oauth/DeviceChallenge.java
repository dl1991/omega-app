package com.mibot.core.oauth;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceCode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/oauth/DeviceChallenge;", "", "userCode", "", "verificationUri", "verificationUriComplete", "expiresInSec", "", "intervalSec", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getUserCode", "()Ljava/lang/String;", "getVerificationUri", "getVerificationUriComplete", "getExpiresInSec", "()J", "getIntervalSec", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceChallenge {
    private final long expiresInSec;
    private final long intervalSec;
    private final String userCode;
    private final String verificationUri;
    private final String verificationUriComplete;

    public static /* synthetic */ DeviceChallenge copy$default(DeviceChallenge deviceChallenge, String str, String str2, String str3, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceChallenge.userCode;
        }
        if ((i & 2) != 0) {
            str2 = deviceChallenge.verificationUri;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = deviceChallenge.verificationUriComplete;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = deviceChallenge.expiresInSec;
        }
        long j3 = j;
        if ((i & 16) != 0) {
            j2 = deviceChallenge.intervalSec;
        }
        return deviceChallenge.copy(str, str4, str5, j3, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserCode() {
        return this.userCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVerificationUri() {
        return this.verificationUri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVerificationUriComplete() {
        return this.verificationUriComplete;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExpiresInSec() {
        return this.expiresInSec;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getIntervalSec() {
        return this.intervalSec;
    }

    public final DeviceChallenge copy(String userCode, String verificationUri, String verificationUriComplete, long expiresInSec, long intervalSec) {
        Intrinsics.checkNotNullParameter(userCode, "userCode");
        Intrinsics.checkNotNullParameter(verificationUri, "verificationUri");
        return new DeviceChallenge(userCode, verificationUri, verificationUriComplete, expiresInSec, intervalSec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceChallenge)) {
            return false;
        }
        DeviceChallenge deviceChallenge = (DeviceChallenge) other;
        return Intrinsics.areEqual(this.userCode, deviceChallenge.userCode) && Intrinsics.areEqual(this.verificationUri, deviceChallenge.verificationUri) && Intrinsics.areEqual(this.verificationUriComplete, deviceChallenge.verificationUriComplete) && this.expiresInSec == deviceChallenge.expiresInSec && this.intervalSec == deviceChallenge.intervalSec;
    }

    public int hashCode() {
        return (((((((this.userCode.hashCode() * 31) + this.verificationUri.hashCode()) * 31) + (this.verificationUriComplete == null ? 0 : this.verificationUriComplete.hashCode())) * 31) + Long.hashCode(this.expiresInSec)) * 31) + Long.hashCode(this.intervalSec);
    }

    public String toString() {
        return "DeviceChallenge(userCode=" + this.userCode + ", verificationUri=" + this.verificationUri + ", verificationUriComplete=" + this.verificationUriComplete + ", expiresInSec=" + this.expiresInSec + ", intervalSec=" + this.intervalSec + ")";
    }

    public DeviceChallenge(String userCode, String verificationUri, String verificationUriComplete, long expiresInSec, long intervalSec) {
        Intrinsics.checkNotNullParameter(userCode, "userCode");
        Intrinsics.checkNotNullParameter(verificationUri, "verificationUri");
        this.userCode = userCode;
        this.verificationUri = verificationUri;
        this.verificationUriComplete = verificationUriComplete;
        this.expiresInSec = expiresInSec;
        this.intervalSec = intervalSec;
    }

    public final String getUserCode() {
        return this.userCode;
    }

    public final String getVerificationUri() {
        return this.verificationUri;
    }

    public final String getVerificationUriComplete() {
        return this.verificationUriComplete;
    }

    public final long getExpiresInSec() {
        return this.expiresInSec;
    }

    public final long getIntervalSec() {
        return this.intervalSec;
    }
}
