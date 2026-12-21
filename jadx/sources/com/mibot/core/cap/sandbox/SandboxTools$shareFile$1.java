package com.mibot.core.cap.sandbox;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.sandbox.SandboxTools", f = "SandboxTools.kt", i = {0, 1}, l = {395, 396}, m = "shareFile$core", n = {"this", "this"}, s = {"L$0", "L$0"})
final class SandboxTools$shareFile$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SandboxTools this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxTools$shareFile$1(SandboxTools sandboxTools, Continuation<? super SandboxTools$shareFile$1> continuation) {
        super(continuation);
        this.this$0 = sandboxTools;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.shareFile$core(null, null, this);
    }
}
