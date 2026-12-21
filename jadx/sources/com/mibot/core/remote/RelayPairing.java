package com.mibot.core.remote;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.mibot.module.ModuleCapability;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RelayGateway.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/mibot/core/remote/RelayPairing;", "", ModuleCapability.GATEWAY, "", "deviceToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGateway", "()Ljava/lang/String;", "getDeviceToken", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelayPairing {
    private final String deviceToken;
    private final String gateway;

    public RelayPairing(String gateway, String deviceToken) {
        Intrinsics.checkNotNullParameter(gateway, "gateway");
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        this.gateway = gateway;
        this.deviceToken = deviceToken;
    }

    public final String getDeviceToken() {
        return this.deviceToken;
    }

    public final String getGateway() {
        return this.gateway;
    }
}
