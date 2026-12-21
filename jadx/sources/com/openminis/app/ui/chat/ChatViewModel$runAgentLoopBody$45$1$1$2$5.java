package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$runAgentLoopBody$45$1$1$2$5", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$runAgentLoopBody$45$1$1$2$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<String> $accumulatedText;
    final /* synthetic */ List<AssistantBlock> $allToolBlocks;
    final /* synthetic */ Ref.ObjectRef<String> $assistantId;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$runAgentLoopBody$45$1$1$2$5(ChatViewModel chatViewModel, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, List<AssistantBlock> list, Continuation<? super ChatViewModel$runAgentLoopBody$45$1$1$2$5> continuation) {
        super(2, continuation);
        this.this$0 = chatViewModel;
        this.$assistantId = objectRef;
        this.$accumulatedText = objectRef2;
        this.$allToolBlocks = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$runAgentLoopBody$45$1$1$2$5(this.this$0, this.$assistantId, this.$accumulatedText, this.$allToolBlocks, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ChatViewModel chatViewModel = this.this$0;
                String str = (String) this.$assistantId.element;
                String str2 = (String) this.$accumulatedText.element;
                List<AssistantBlock> list = this.$allToolBlocks;
                Intrinsics.checkNotNull(list);
                ChatViewModel.updateAssistantMessage$default(chatViewModel, str, str2, true, list, false, 16, null);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
