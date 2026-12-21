package com.mibot.cap.sandbox;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RootfsInstaller.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.sandbox.RootfsInstaller$Companion", f = "RootfsInstaller.kt", i = {}, l = {234}, m = "runSelfTest", n = {}, s = {})
final class RootfsInstaller$Companion$runSelfTest$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RootfsInstaller.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RootfsInstaller$Companion$runSelfTest$1(RootfsInstaller.Companion companion, Continuation<? super RootfsInstaller$Companion$runSelfTest$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.runSelfTest(null, this);
    }
}
