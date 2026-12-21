package com.mibot.core.cap.web.cdp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpInputKt", f = "CdpInput.kt", i = {}, l = {431}, m = "selectOptionAt$current", n = {}, s = {})
final class CdpInputKt$selectOptionAt$current$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    CdpInputKt$selectOptionAt$current$1(Continuation<? super CdpInputKt$selectOptionAt$current$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CdpInputKt.selectOptionAt$current(null, null, 0, this);
    }
}
