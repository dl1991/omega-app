package com.openminis.app.mibot.vault;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VaultCheckin.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.vault.VaultCheckin$Worker", f = "VaultCheckin.kt", i = {0}, l = {94}, m = "doWork", n = {"this"}, s = {"L$0"})
final class VaultCheckin$Worker$doWork$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VaultCheckin.Worker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VaultCheckin$Worker$doWork$1(VaultCheckin.Worker worker, Continuation<? super VaultCheckin$Worker$doWork$1> continuation) {
        super(continuation);
        this.this$0 = worker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.doWork(this);
    }
}
