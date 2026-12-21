package com.mibot.core.cap.mcp;

import androidx.webkit.ProxyConfig;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;

/* JADX INFO: compiled from: HttpMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion", f = "HttpMcpClient.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {222, 244, BZip2Constants.MAX_ALPHA_SIZE, 279, 288}, m = "connect-tZkwj4A", n = {"serverId", ProxyConfig.MATCH_HTTP, "headers", "protocolVersion", "$this$connect_tZkwj4A_u24lambda_u2417", "ids", "parsed", "timeoutSec", "initId", "serverId", ProxyConfig.MATCH_HTTP, "headers", "$this$connect_tZkwj4A_u24lambda_u2417", "ids", "parsed", "initResult", "negotiated", "session", "serverName", "instructions", "timeoutSec", "serverId", ProxyConfig.MATCH_HTTP, "headers", "$this$connect_tZkwj4A_u24lambda_u2417", "ids", "parsed", "initResult", "negotiated", "session", "serverName", "instructions", "tools", "cursor", "timeoutSec", "pages", "requestId", "serverId", ProxyConfig.MATCH_HTTP, "headers", "$this$connect_tZkwj4A_u24lambda_u2417", "ids", "parsed", "negotiated", "session", "serverName", "instructions", "tools", "caps", "timeoutSec", "serverId", ProxyConfig.MATCH_HTTP, "headers", "ids", "parsed", "negotiated", "session", "serverName", "instructions", "tools", "resources", "timeoutSec"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
final class HttpMcpEndpoint$Companion$connect$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HttpMcpEndpoint.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpMcpEndpoint$Companion$connect$1(HttpMcpEndpoint.Companion companion, Continuation<? super HttpMcpEndpoint$Companion$connect$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8673connecttZkwj4A = this.this$0.m8673connecttZkwj4A(null, null, null, null, 0, null, null, null, this);
        return objM8673connecttZkwj4A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8673connecttZkwj4A : Result.m13174boximpl(objM8673connecttZkwj4A);
    }
}
