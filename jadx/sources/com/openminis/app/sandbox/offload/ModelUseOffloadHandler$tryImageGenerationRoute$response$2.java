package com.openminis.app.sandbox.offload;

import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.provider.openai.OpenAIProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelUseOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/LLMResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.ModelUseOffloadHandler$tryImageGenerationRoute$response$2", f = "ModelUseOffloadHandler.kt", i = {}, l = {1205}, m = "invokeSuspend", n = {}, s = {})
final class ModelUseOffloadHandler$tryImageGenerationRoute$response$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LLMResponse>, Object> {
    final /* synthetic */ ModelUseOffloadHandler.ImageGenConfig $cfg;
    final /* synthetic */ List<LLMMessage.ImagePart> $inputImages;
    final /* synthetic */ OpenAIProvider $openAI;
    final /* synthetic */ String $prompt;
    int label;
    final /* synthetic */ ModelUseOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelUseOffloadHandler$tryImageGenerationRoute$response$2(ModelUseOffloadHandler modelUseOffloadHandler, OpenAIProvider openAIProvider, String str, List<LLMMessage.ImagePart> list, ModelUseOffloadHandler.ImageGenConfig imageGenConfig, Continuation<? super ModelUseOffloadHandler$tryImageGenerationRoute$response$2> continuation) {
        super(2, continuation);
        this.this$0 = modelUseOffloadHandler;
        this.$openAI = openAIProvider;
        this.$prompt = str;
        this.$inputImages = list;
        this.$cfg = imageGenConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelUseOffloadHandler$tryImageGenerationRoute$response$2(this.this$0, this.$openAI, this.$prompt, this.$inputImages, this.$cfg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LLMResponse> continuation) {
        return ((ModelUseOffloadHandler$tryImageGenerationRoute$response$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objGenOrEdit = this.this$0.genOrEdit(this.$openAI, this.$prompt, this.$inputImages, this.$cfg, this);
                if (objGenOrEdit == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objGenOrEdit;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
