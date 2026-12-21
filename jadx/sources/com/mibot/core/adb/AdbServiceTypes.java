package com.mibot.core.adb;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: AdbPairing.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/adb/AdbServiceTypes;", "", "<init>", "()V", "PAIRING", "", "CONNECT", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbServiceTypes {
    public static final String CONNECT = "_adb-tls-connect._tcp";
    public static final AdbServiceTypes INSTANCE = new AdbServiceTypes();
    public static final String PAIRING = "_adb-tls-pairing._tcp";

    private AdbServiceTypes() {
    }
}
