package com.openminis.app.ui.chat;

import com.openminis.app.data.model.LLMStreamChunk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$runAgentLoopBody$12", f = "ChatViewModel.kt", i = {2, 2, 2, 3, 3, 3}, l = {11997, 12112, 12158, 12162, 12181, 12243, 12277, 12328}, m = "emit", n = {"this", "chunk", "toolUseId", "this", "chunk", "toolUseId"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
final class ChatViewModel$runAgentLoopBody$12$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatViewModel.AnonymousClass12<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatViewModel$runAgentLoopBody$12$emit$1(ChatViewModel.AnonymousClass12<? super T> anonymousClass12, Continuation<? super ChatViewModel$runAgentLoopBody$12$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass12;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((LLMStreamChunk) null, (Continuation<? super Unit>) this);
    }
}
