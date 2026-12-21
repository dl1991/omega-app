package com.mibot.core.cap.web;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: WebCapability.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.WebCapability$WebScreen", f = "WebCapability.kt", i = {0}, l = {135, 139}, m = "paced", n = {"action"}, s = {"L$0"})
final class WebCapability$WebScreen$paced$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebCapability.WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebCapability$WebScreen$paced$1(WebCapability.WebScreen webScreen, Continuation<? super WebCapability$WebScreen$paced$1> continuation) {
        super(continuation);
        this.this$0 = webScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.paced(false, null, this);
    }
}
