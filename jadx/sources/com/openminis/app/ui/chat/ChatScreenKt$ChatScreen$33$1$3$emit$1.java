package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1$3", f = "ChatScreen.kt", i = {}, l = {2268, 2316, 2324}, m = "emit", n = {}, s = {})
final class ChatScreenKt$ChatScreen$33$1$3$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatScreenKt$ChatScreen$33$1.AnonymousClass3<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$33$1$3$emit$1(ChatScreenKt$ChatScreen$33$1.AnonymousClass3<? super T> anonymousClass3, Continuation<? super ChatScreenKt$ChatScreen$33$1$3$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass3;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((ScrollFollowKey) null, (Continuation<? super Unit>) this);
    }
}
