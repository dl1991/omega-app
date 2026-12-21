package com.mibot.cap.web;

import com.mibot.cap.web.cdp.NetworkTracker;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class WebScreen$settle$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    WebScreen$settle$3(Object obj) {
        super(0, obj, NetworkTracker.class, "actionBusy", "actionBusy()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((NetworkTracker) this.receiver).actionBusy());
    }
}
