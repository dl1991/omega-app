package com.openminis.app.provider.openai;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: OpenAIProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.provider.openai.OpenAIProvider", f = "OpenAIProvider.kt", i = {0, 0, 0, 0}, l = {3010}, m = "buildRequest$app_githubDebug", n = {"this", "bodyStr", "routingHint", "promptCacheKey"}, s = {"L$0", "L$1", "L$2", "L$3"})
final class OpenAIProvider$buildRequest$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OpenAIProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenAIProvider$buildRequest$1(OpenAIProvider openAIProvider, Continuation<? super OpenAIProvider$buildRequest$1> continuation) {
        super(continuation);
        this.this$0 = openAIProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.buildRequest$app_githubDebug(null, null, null, this);
    }
}
