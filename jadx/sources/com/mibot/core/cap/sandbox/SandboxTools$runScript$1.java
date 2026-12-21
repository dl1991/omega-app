package com.mibot.core.cap.sandbox;

import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.sandbox.SandboxTools", f = "SandboxTools.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {171, 179, 181, 181}, m = "runScript$core", n = {"this", "ws", "callId", "sub", "tools", "args", "path", "skillRel", "rel", "interpreter", Routes.NETWORK, "timeout", "this", "ws", "callId", "sub", "tools", "args", "path", "skillRel", "rel", "interpreter", "timeout", "ws"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0"})
final class SandboxTools$runScript$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SandboxTools this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxTools$runScript$1(SandboxTools sandboxTools, Continuation<? super SandboxTools$runScript$1> continuation) {
        super(continuation);
        this.this$0 = sandboxTools;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.runScript$core(null, null, false, null, null, null, this);
    }
}
