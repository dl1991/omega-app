package com.openminis.app.network;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: NetworkAlertCenter.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class NetworkAlertCenter$resetForTest$2 extends FunctionReferenceImpl implements Function0<Long> {
    public static final NetworkAlertCenter$resetForTest$2 INSTANCE = new NetworkAlertCenter$resetForTest$2();

    NetworkAlertCenter$resetForTest$2() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(System.currentTimeMillis());
    }
}
