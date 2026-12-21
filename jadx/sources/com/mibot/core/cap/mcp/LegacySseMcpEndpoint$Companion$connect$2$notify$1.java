package com.mibot.core.cap.mcp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: LegacySseMcpClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.mcp.LegacySseMcpEndpoint$Companion", f = "LegacySseMcpClient.kt", i = {}, l = {204}, m = "connect_tZkwj4A$lambda$11$notify", n = {}, s = {})
final class LegacySseMcpEndpoint$Companion$connect$2$notify$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    LegacySseMcpEndpoint$Companion$connect$2$notify$1(Continuation<? super LegacySseMcpEndpoint$Companion$connect$2$notify$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LegacySseMcpEndpoint.Companion.connect_tZkwj4A$lambda$11$notify(null, null, null, 0, null, this);
    }
}
