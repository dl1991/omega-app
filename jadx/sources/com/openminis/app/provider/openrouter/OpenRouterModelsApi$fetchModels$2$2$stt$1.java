package com.openminis.app.provider.openrouter;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OpenRouterModelsApi.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.provider.openrouter.OpenRouterModelsApi$fetchModels$2$2$stt$1", f = "OpenRouterModelsApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OpenRouterModelsApi$fetchModels$2$2$stt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OpenRouterModelsApi.ListResult>, Object> {
    final /* synthetic */ String $apiKey;
    final /* synthetic */ String $netTag;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenRouterModelsApi$fetchModels$2$2$stt$1(String str, String str2, Continuation<? super OpenRouterModelsApi$fetchModels$2$2$stt$1> continuation) {
        super(2, continuation);
        this.$apiKey = str;
        this.$netTag = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenRouterModelsApi$fetchModels$2$2$stt$1(this.$apiKey, this.$netTag, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OpenRouterModelsApi.ListResult> continuation) {
        return ((OpenRouterModelsApi$fetchModels$2$2$stt$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return OpenRouterModelsApi.INSTANCE.fetchList("https://openrouter.ai/api/v1/models?output_modalities=transcription", this.$apiKey, this.$netTag);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
