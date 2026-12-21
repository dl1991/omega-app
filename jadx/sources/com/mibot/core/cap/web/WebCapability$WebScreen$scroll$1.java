package com.mibot.core.cap.web;

import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: WebCapability.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.WebCapability$WebScreen", f = "WebCapability.kt", i = {1, 1, 1, 2, 2, 2, 3, 3}, l = {ConfigOffloadHandler.EXIT_USER_REJECTED, 127, 128, 129, 129}, m = "scroll", n = {"this", "ref", "snapshotId", "this", "ref", "snapshotId", "this", "mark"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
final class WebCapability$WebScreen$scroll$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebCapability.WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebCapability$WebScreen$scroll$1(WebCapability.WebScreen webScreen, Continuation<? super WebCapability$WebScreen$scroll$1> continuation) {
        super(continuation);
        this.this$0 = webScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.scroll(null, null, false, this);
    }
}
