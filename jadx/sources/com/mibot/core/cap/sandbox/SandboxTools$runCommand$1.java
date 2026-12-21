package com.mibot.core.cap.sandbox;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.sandbox.SandboxTools", f = "SandboxTools.kt", i = {0}, l = {152, 152}, m = "runCommand$core", n = {"ws"}, s = {"L$0"})
final class SandboxTools$runCommand$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SandboxTools this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxTools$runCommand$1(SandboxTools sandboxTools, Continuation<? super SandboxTools$runCommand$1> continuation) {
        super(continuation);
        this.this$0 = sandboxTools;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.runCommand$core(null, null, null, null, null, this);
    }
}
