package com.mibot.core.oauth;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceCode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/oauth/DeviceGrant;", "", "challenge", "Lcom/mibot/core/oauth/DeviceChallenge;", "deviceCode", "", "<init>", "(Lcom/mibot/core/oauth/DeviceChallenge;Ljava/lang/String;)V", "getChallenge", "()Lcom/mibot/core/oauth/DeviceChallenge;", "getDeviceCode$core", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceGrant {
    private final DeviceChallenge challenge;
    private final String deviceCode;

    public DeviceGrant(DeviceChallenge challenge, String deviceCode) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(deviceCode, "deviceCode");
        this.challenge = challenge;
        this.deviceCode = deviceCode;
    }

    public final DeviceChallenge getChallenge() {
        return this.challenge;
    }

    /* JADX INFO: renamed from: getDeviceCode$core, reason: from getter */
    public final String getDeviceCode() {
        return this.deviceCode;
    }
}
