package com.mibot.core.cap.web.cdp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.cdp.InputTrack", f = "CdpInput.kt", i = {}, l = {143}, m = "release$quiet", n = {}, s = {})
final class InputTrack$release$quiet$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    InputTrack$release$quiet$1(Continuation<? super InputTrack$release$quiet$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return InputTrack.release$quiet(null, null, null, this);
    }
}
