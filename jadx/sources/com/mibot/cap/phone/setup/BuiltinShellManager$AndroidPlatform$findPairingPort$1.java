package com.mibot.cap.phone.setup;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: BuiltinShellManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform", f = "BuiltinShellManager.kt", i = {0}, l = {390}, m = "findPairingPort", n = {"timeoutMs"}, s = {"J$0"})
final class BuiltinShellManager$AndroidPlatform$findPairingPort$1 extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BuiltinShellManager.AndroidPlatform this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuiltinShellManager$AndroidPlatform$findPairingPort$1(BuiltinShellManager.AndroidPlatform androidPlatform, Continuation<? super BuiltinShellManager$AndroidPlatform$findPairingPort$1> continuation) {
        super(continuation);
        this.this$0 = androidPlatform;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.findPairingPort(0L, this);
    }
}
