package com.openminis.app.auth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: KimiOAuthManager.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.auth.KimiOAuthManager$Companion", f = "KimiOAuthManager.kt", i = {0, 0}, l = {72}, m = "login", n = {"instanceId", "providerRepository"}, s = {"L$0", "L$1"})
final class KimiOAuthManager$Companion$login$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ KimiOAuthManager.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KimiOAuthManager$Companion$login$1(KimiOAuthManager.Companion companion, Continuation<? super KimiOAuthManager$Companion$login$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.login(null, null, null, null, this);
    }
}
