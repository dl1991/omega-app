package com.mibot.core.cap.web.cdp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CdpSession.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpSession$Companion", f = "CdpSession.kt", i = {0}, l = {202}, m = "connect", n = {"eventBuffer"}, s = {"I$0"})
final class CdpSession$Companion$connect$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CdpSession.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CdpSession$Companion$connect$1(CdpSession.Companion companion, Continuation<? super CdpSession$Companion$connect$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.connect(null, null, null, null, 0, 0, 0L, this);
    }
}
