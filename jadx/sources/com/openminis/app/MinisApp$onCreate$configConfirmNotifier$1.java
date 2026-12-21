package com.openminis.app;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MinisApp.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MinisApp$onCreate$configConfirmNotifier$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    MinisApp$onCreate$configConfirmNotifier$1(Object obj) {
        super(0, obj, MinisApp.class, "isAppForeground", "isAppForeground()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((MinisApp) this.receiver).isAppForeground());
    }
}
