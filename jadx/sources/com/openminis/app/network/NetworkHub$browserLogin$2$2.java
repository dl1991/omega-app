package com.openminis.app.network;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: NetworkHub.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class NetworkHub$browserLogin$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    NetworkHub$browserLogin$2$2(Object obj) {
        super(0, obj, NetworkHub.class, "bringAppForward", "bringAppForward$app_githubDebug()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((NetworkHub) this.receiver).bringAppForward$app_githubDebug();
    }
}
