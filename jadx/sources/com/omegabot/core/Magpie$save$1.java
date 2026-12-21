package com.omegabot.core;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Magpie.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.core.Magpie", f = "Magpie.kt", i = {}, l = {59}, m = "save-BWLJW6A", n = {}, s = {})
final class Magpie$save$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Magpie this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Magpie$save$1(Magpie magpie, Continuation<? super Magpie$save$1> continuation) {
        super(continuation);
        this.this$0 = magpie;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM9028saveBWLJW6A = this.this$0.m9028saveBWLJW6A(null, null, null, this);
        return objM9028saveBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM9028saveBWLJW6A : Result.m13174boximpl(objM9028saveBWLJW6A);
    }
}
