package com.mibot.core.model;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.model.ModelCatalog", f = "ModelCatalog.kt", i = {0}, l = {306}, m = "fetch-gIAlu-s", n = {"this"}, s = {"L$0"})
final class ModelCatalog$fetch$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ModelCatalog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelCatalog$fetch$1(ModelCatalog modelCatalog, Continuation<? super ModelCatalog$fetch$1> continuation) {
        super(continuation);
        this.this$0 = modelCatalog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8780fetchgIAlus = this.this$0.m8780fetchgIAlus(null, this);
        return objM8780fetchgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8780fetchgIAlus : Result.m13174boximpl(objM8780fetchgIAlus);
    }
}
