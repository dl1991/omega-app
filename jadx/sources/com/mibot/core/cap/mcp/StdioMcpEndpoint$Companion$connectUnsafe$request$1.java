package com.mibot.core.cap.mcp;

import com.openminis.app.agent.userask.UserAskDeferred;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.mcp.StdioMcpEndpoint$Companion", f = "StdioMcpClient.kt", i = {0, 0, 0, 0, 0, 1, 1, 1}, l = {201, 207}, m = "connectUnsafe$request", n = {"pending", "method", UserAskDeferred.STATUS, "$timeoutSec", "id", "pending", "method", "id"}, s = {"L$0", "L$1", "L$2", "I$0", "J$0", "L$0", "L$1", "J$0"})
final class StdioMcpEndpoint$Companion$connectUnsafe$request$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    StdioMcpEndpoint$Companion$connectUnsafe$request$1(Continuation<? super StdioMcpEndpoint$Companion$connectUnsafe$request$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return StdioMcpEndpoint.Companion.connectUnsafe$request(null, null, 0, null, null, null, this);
    }
}
