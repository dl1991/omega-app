package com.openminis.app.auth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CopilotOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.auth.CopilotOAuthManager$Companion", f = "CopilotOAuthManager.kt", i = {0, 0, 0, 1, 1, 2, 2}, l = {62, 64, 76}, m = "login", n = {"instanceId", "onDeviceCode", "mgr", "instanceId", "mgr", "instanceId", "githubToken"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
final class CopilotOAuthManager$Companion$login$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CopilotOAuthManager.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CopilotOAuthManager$Companion$login$1(CopilotOAuthManager.Companion companion, Continuation<? super CopilotOAuthManager$Companion$login$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.login(null, null, null, this);
    }
}
