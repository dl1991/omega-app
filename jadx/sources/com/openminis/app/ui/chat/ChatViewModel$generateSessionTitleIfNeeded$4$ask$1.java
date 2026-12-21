package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$generateSessionTitleIfNeeded$4", f = "ChatViewModel.kt", i = {0, 0}, l = {17042}, m = "invokeSuspend$ask", n = {"this$0", "provider"}, s = {"L$0", "L$1"})
final class ChatViewModel$generateSessionTitleIfNeeded$4$ask$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    ChatViewModel$generateSessionTitleIfNeeded$4$ask$1(Continuation<? super ChatViewModel$generateSessionTitleIfNeeded$4$ask$1> continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ChatViewModel.C00784.invokeSuspend$ask(null, null, null, null, (Continuation) this);
    }
}
