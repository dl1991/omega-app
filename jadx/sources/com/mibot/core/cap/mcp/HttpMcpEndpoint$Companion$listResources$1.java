package com.mibot.core.cap.mcp;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: HttpMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.mcp.HttpMcpEndpoint$Companion", f = "HttpMcpClient.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {336}, m = "listResources", n = {"this", ImagesContract.URL, "headers", ProxyConfig.MATCH_HTTP, "session", "protocolVersion", "ids", "resources", "cursor", "timeoutSec", "pages", "requestId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "J$0"})
final class HttpMcpEndpoint$Companion$listResources$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HttpMcpEndpoint.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpMcpEndpoint$Companion$listResources$1(HttpMcpEndpoint.Companion companion, Continuation<? super HttpMcpEndpoint$Companion$listResources$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.listResources(null, null, 0, null, null, null, null, this);
    }
}
