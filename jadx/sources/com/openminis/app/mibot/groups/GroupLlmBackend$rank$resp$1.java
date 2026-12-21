package com.openminis.app.mibot.groups;

import androidx.core.view.MotionEventCompat;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GroupChats.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/LLMResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.groups.GroupLlmBackend$rank$resp$1", f = "GroupChats.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
final class GroupLlmBackend$rank$resp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LLMResponse>, Object> {
    final /* synthetic */ int $limit;
    final /* synthetic */ List<GroupBot> $members;
    final /* synthetic */ LLMProvider $provider;
    final /* synthetic */ List<GroupMessage> $transcript;
    int label;
    final /* synthetic */ GroupLlmBackend this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GroupLlmBackend$rank$resp$1(LLMProvider lLMProvider, List<GroupBot> list, List<GroupMessage> list2, GroupLlmBackend groupLlmBackend, int i, Continuation<? super GroupLlmBackend$rank$resp$1> continuation) {
        super(2, continuation);
        this.$provider = lLMProvider;
        this.$members = list;
        this.$transcript = list2;
        this.this$0 = groupLlmBackend;
        this.$limit = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupLlmBackend$rank$resp$1(this.$provider, this.$members, this.$transcript, this.this$0, this.$limit, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LLMResponse> continuation) {
        return ((GroupLlmBackend$rank$resp$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objSendMessage$default = LLMProvider.DefaultImpls.sendMessage$default(this.$provider, CollectionsKt.listOf(new LLMMessage(LLMMessage.Role.USER, GroupPrompt.INSTANCE.rankUser(this.$members, this.$transcript, this.this$0.userLabel), null, null, null, null, null, ConfigOffloadHandler.EXIT_TIMEOUT, null)), GroupPrompt.INSTANCE.rankSystem(this.$limit), 120, null, null, null, ThinkingLevel.OFF, this, 56, null);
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
