package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel", f = "ChatViewModel.kt", i = {}, l = {1350}, m = "awaitSessionLoaded$app_githubDebug", n = {}, s = {})
final class ChatViewModel$awaitSessionLoaded$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$awaitSessionLoaded$1(ChatViewModel chatViewModel, Continuation<? super ChatViewModel$awaitSessionLoaded$1> continuation) {
        super(continuation);
        this.this$0 = chatViewModel;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitSessionLoaded$app_githubDebug(0L, (Continuation) this);
    }
}
