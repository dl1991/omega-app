package com.openminis.app.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.data.repository.ChatRepository", f = "ChatRepository.kt", i = {0}, l = {247}, m = "recentSessionTitlesByFolder$app_githubDebug", n = {"perFolder"}, s = {"I$0"})
final class ChatRepository$recentSessionTitlesByFolder$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatRepository$recentSessionTitlesByFolder$1(ChatRepository chatRepository, Continuation<? super ChatRepository$recentSessionTitlesByFolder$1> continuation) {
        super(continuation);
        this.this$0 = chatRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.recentSessionTitlesByFolder$app_githubDebug(0, this);
    }
}
