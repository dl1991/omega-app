package com.openminis.app.ui.chat;

import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.provider.LLMProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/chat/ChatViewModel$TitleGenResult;", "entry", "Lcom/openminis/app/data/model/ModelEntry;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$generateSessionTitleIfNeeded$4$parsed$2", f = "ChatViewModel.kt", i = {}, l = {17103, 17105}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$generateSessionTitleIfNeeded$4$parsed$2 extends SuspendLambda implements Function2<ModelEntry, Continuation<? super ChatViewModel.TitleGenResult>, Object> {
    final /* synthetic */ String $effectiveSystemPrompt;
    final /* synthetic */ String $prompt;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$generateSessionTitleIfNeeded$4$parsed$2(ChatViewModel chatViewModel, String str, String str2, Continuation<? super ChatViewModel$generateSessionTitleIfNeeded$4$parsed$2> continuation) {
        super(2, continuation);
        this.this$0 = chatViewModel;
        this.$prompt = str;
        this.$effectiveSystemPrompt = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> chatViewModel$generateSessionTitleIfNeeded$4$parsed$2 = new ChatViewModel$generateSessionTitleIfNeeded$4$parsed$2(this.this$0, this.$prompt, this.$effectiveSystemPrompt, continuation);
        chatViewModel$generateSessionTitleIfNeeded$4$parsed$2.L$0 = obj;
        return chatViewModel$generateSessionTitleIfNeeded$4$parsed$2;
    }

    public final Object invoke(ModelEntry modelEntry, Continuation<? super ChatViewModel.TitleGenResult> continuation) {
        return create(modelEntry, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ModelEntry entry = (ModelEntry) this.L$0;
                this.label = 1;
                Object objProviderFor = TitleCandidates.INSTANCE.providerFor(this.this$0.providerRepository, this.this$0.getContext(), entry, this.this$0.getActiveSessionId$app_githubDebug(), (Continuation) this);
                if (objProviderFor == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objProviderFor;
                break;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LLMProvider p = (LLMProvider) $result;
        if (p == null) {
            return null;
        }
        this.label = 2;
        Object objInvokeSuspend$ask = ChatViewModel.C00784.invokeSuspend$ask(this.this$0, this.$prompt, this.$effectiveSystemPrompt, p, (Continuation) this);
        if (objInvokeSuspend$ask == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objInvokeSuspend$ask;
    }
}
