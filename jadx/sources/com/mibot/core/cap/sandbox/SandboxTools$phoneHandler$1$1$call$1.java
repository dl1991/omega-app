package com.mibot.core.cap.sandbox;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.sandbox.SandboxTools$phoneHandler$1$1", f = "SandboxTools.kt", i = {}, l = {198}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
final class SandboxTools$phoneHandler$1$1$call$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SandboxTools$phoneHandler$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxTools$phoneHandler$1$1$call$1(SandboxTools$phoneHandler$1$1 sandboxTools$phoneHandler$1$1, Continuation<? super SandboxTools$phoneHandler$1$1$call$1> continuation) {
        super(continuation);
        this.this$0 = sandboxTools$phoneHandler$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.call(null, null, this);
    }
}
