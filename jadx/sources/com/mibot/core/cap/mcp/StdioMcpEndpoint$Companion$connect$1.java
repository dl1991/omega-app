package com.mibot.core.cap.mcp;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.mcp.StdioMcpEndpoint$Companion", f = "StdioMcpClient.kt", i = {}, l = {161}, m = "connect-tZkwj4A", n = {}, s = {})
final class StdioMcpEndpoint$Companion$connect$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StdioMcpEndpoint.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StdioMcpEndpoint$Companion$connect$1(StdioMcpEndpoint.Companion companion, Continuation<? super StdioMcpEndpoint$Companion$connect$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8683connecttZkwj4A = this.this$0.m8683connecttZkwj4A(null, null, null, null, 0, null, null, null, this);
        return objM8683connecttZkwj4A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8683connecttZkwj4A : Result.m13174boximpl(objM8683connecttZkwj4A);
    }
}
