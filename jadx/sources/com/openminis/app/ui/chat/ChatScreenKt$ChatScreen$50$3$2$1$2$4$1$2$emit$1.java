package com.openminis.app.ui.chat;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2", f = "ChatScreen.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {4168, 4254}, m = "emit", n = {"this", "msgs", "stream", "liveIds", "tickStartNs", "splitIdx", "frozenReused", "tBuildStart", "wasEmptyPre", "this", "msgs", "stream", "tickStartNs", "frozenReused"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "I$1", "J$1", "Z$0", "L$0", "L$1", "L$2", "J$0", "I$0"})
final class ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChatScreenKt$ChatScreen$50$3$2$1$2$4$1.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1(ChatScreenKt$ChatScreen$50$3$2$1$2$4$1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Pair<? extends List<ChatMessage>, ? extends Map<String, StreamingDelta>>) null, (Continuation<? super Unit>) this);
    }
}
