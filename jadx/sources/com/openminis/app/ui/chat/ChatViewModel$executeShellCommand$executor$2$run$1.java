package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$executeShellCommand$executor$2", f = "ChatViewModel.kt", i = {}, l = {15675}, m = "run", n = {}, s = {})
final class ChatViewModel$executeShellCommand$executor$2$run$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatViewModel$executeShellCommand$executor$2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$executeShellCommand$executor$2$run$1(ChatViewModel$executeShellCommand$executor$2 chatViewModel$executeShellCommand$executor$2, Continuation<? super ChatViewModel$executeShellCommand$executor$2$run$1> continuation) {
        super(continuation);
        this.this$0 = chatViewModel$executeShellCommand$executor$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.run(null, 0L, this);
    }
}
