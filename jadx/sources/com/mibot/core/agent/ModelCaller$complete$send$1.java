package com.mibot.core.agent;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ModelCaller.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.ModelCaller", f = "ModelCaller.kt", i = {2}, l = {191, 192, 193}, m = "complete$send", n = {"$onText"}, s = {"L$0"})
final class ModelCaller$complete$send$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    ModelCaller$complete$send$1(Continuation<? super ModelCaller$complete$send$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ModelCaller.complete$send(null, null, null, null, null, this);
    }
}
