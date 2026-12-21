package com.mibot.core.cap.sandbox;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SandboxCapability.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.sandbox.SandboxCapability$scripts$1", f = "SandboxCapability.kt", i = {}, l = {66}, m = "ready", n = {}, s = {})
final class SandboxCapability$scripts$1$ready$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SandboxCapability$scripts$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxCapability$scripts$1$ready$1(SandboxCapability$scripts$1 sandboxCapability$scripts$1, Continuation<? super SandboxCapability$scripts$1$ready$1> continuation) {
        super(continuation);
        this.this$0 = sandboxCapability$scripts$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ready(this);
    }
}
