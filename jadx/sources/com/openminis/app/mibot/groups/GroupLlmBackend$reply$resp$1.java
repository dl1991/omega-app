package com.openminis.app.mibot.groups;

import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.ThinkingLevel;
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

/* JADX INFO: compiled from: GroupChats.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/LLMResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.groups.GroupLlmBackend$reply$resp$1", f = "GroupChats.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
final class GroupLlmBackend$reply$resp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LLMResponse>, Object> {
    final /* synthetic */ ThinkingLevel $level;
    final /* synthetic */ List<LLMMessage> $messages;
    final /* synthetic */ LLMProvider $provider;
    final /* synthetic */ String $system;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GroupLlmBackend$reply$resp$1(LLMProvider lLMProvider, List<LLMMessage> list, String str, ThinkingLevel thinkingLevel, Continuation<? super GroupLlmBackend$reply$resp$1> continuation) {
        super(2, continuation);
        this.$provider = lLMProvider;
        this.$messages = list;
        this.$system = str;
        this.$level = thinkingLevel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupLlmBackend$reply$resp$1(this.$provider, this.$messages, this.$system, this.$level, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LLMResponse> continuation) {
        return ((GroupLlmBackend$reply$resp$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                LLMProvider lLMProvider = this.$provider;
                List<LLMMessage> list = this.$messages;
                String str = this.$system;
                int i = this.$level == ThinkingLevel.OFF ? 1200 : 4096;
                this.label = 1;
                Object objSendMessage$default = LLMProvider.DefaultImpls.sendMessage$default(lLMProvider, list, str, i, null, null, null, this.$level, this, 56, null);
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
