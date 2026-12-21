package com.openminis.app.ui.chat;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/chat/FlatChatItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends FlatChatItem>>, Object> {
    final /* synthetic */ Ref.ObjectRef<Set<String>> $frozenKeys;
    final /* synthetic */ Set<String> $liveIds;
    final /* synthetic */ List<ChatMessage> $msgs;
    final /* synthetic */ int $splitIdx;
    final /* synthetic */ Map<String, StreamingDelta> $stream;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1(List<ChatMessage> list, Map<String, StreamingDelta> map, int i, Ref.ObjectRef<Set<String>> objectRef, Set<String> set, Continuation<? super ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1> continuation) {
        super(2, continuation);
        this.$msgs = list;
        this.$stream = map;
        this.$splitIdx = i;
        this.$frozenKeys = objectRef;
        this.$liveIds = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1(this.$msgs, this.$stream, this.$splitIdx, this.$frozenKeys, this.$liveIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends FlatChatItem>> continuation) {
        return ((ChatScreenKt$ChatScreen$50$3$2$1$2$4$1$2$liveRows$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return ChatFlatItemsKt.buildFlatChatItems(ChatFlatItemsKt.mergeStreamingOverlay(this.$msgs, this.$stream), null, this.$splitIdx, this.$frozenKeys.element, this.$liveIds);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
