package com.openminis.app.sandbox.offload;

import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.provider.LLMProvider;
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
@DebugMetadata(c = "com.openminis.app.sandbox.offload.ModelUseOffloadHandler$cmdRun$response$1", f = "ModelUseOffloadHandler.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, s = {})
final class ModelUseOffloadHandler$cmdRun$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LLMResponse>, Object> {
    final /* synthetic */ List<LLMMessage.ImagePart> $imageParts;
    final /* synthetic */ int $maxTokens;
    final /* synthetic */ List<LLMMessage> $messages;
    final /* synthetic */ LLMProvider $provider;
    final /* synthetic */ String $systemPrompt;
    final /* synthetic */ Double $temperature;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelUseOffloadHandler$cmdRun$response$1(LLMProvider lLMProvider, List<LLMMessage> list, String str, int i, Double d, List<LLMMessage.ImagePart> list2, Continuation<? super ModelUseOffloadHandler$cmdRun$response$1> continuation) {
        super(2, continuation);
        this.$provider = lLMProvider;
        this.$messages = list;
        this.$systemPrompt = str;
        this.$maxTokens = i;
        this.$temperature = d;
        this.$imageParts = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelUseOffloadHandler$cmdRun$response$1(this.$provider, this.$messages, this.$systemPrompt, this.$maxTokens, this.$temperature, this.$imageParts, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LLMResponse> continuation) {
        return ((ModelUseOffloadHandler$cmdRun$response$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objSendMessage$default = LLMProvider.DefaultImpls.sendMessage$default(this.$provider, this.$messages, this.$systemPrompt, this.$maxTokens, this.$temperature, this.$imageParts, null, null, this, 96, null);
                if (objSendMessage$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSendMessage$default;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
