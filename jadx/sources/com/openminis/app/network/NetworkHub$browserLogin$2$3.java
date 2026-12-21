package com.openminis.app.network;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkHub.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class NetworkHub$browserLogin$2$3 extends FunctionReferenceImpl implements Function1<TailscaleStatus, Unit> {
    NetworkHub$browserLogin$2$3(Object obj) {
        super(1, obj, NetworkHub.class, "publishStatus", "publishStatus(Lcom/openminis/app/network/TailscaleStatus;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TailscaleStatus tailscaleStatus) {
        invoke2(tailscaleStatus);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TailscaleStatus p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((NetworkHub) this.receiver).publishStatus(p0);
    }
}
