package com.openminis.app.ui.chat;

import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.openminis.app.diagnostics.StreamJitterProbe;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1", f = "ChatScreen.kt", i = {}, l = {2241}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$33$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Integer> $avgItemSize;
    final /* synthetic */ MutableState<Float> $followLastDistPx$delegate;
    final /* synthetic */ MutableState<Long> $followLastGrowMs$delegate;
    final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$33$1(ChatViewModel chatViewModel, State<? extends List<ChatMessage>> state, LazyListState lazyListState, State<Integer> state2, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<Boolean> mutableState, MutableState<Long> mutableState2, MutableState<Float> mutableState3, MutableState<Long> mutableState4, Continuation<? super ChatScreenKt$ChatScreen$33$1> continuation) {
        super(2, continuation);
        this.$viewModel = chatViewModel;
        this.$messages$delegate = state;
        this.$listState = lazyListState;
        this.$avgItemSize = state2;
        this.$tracedScrollToItem = function4;
        this.$userScrolledAway$delegate = mutableState;
        this.$lastInterruptMs$delegate = mutableState2;
        this.$followLastDistPx$delegate = mutableState3;
        this.$followLastGrowMs$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatScreenKt$ChatScreen$33$1 chatScreenKt$ChatScreen$33$1 = new ChatScreenKt$ChatScreen$33$1(this.$viewModel, this.$messages$delegate, this.$listState, this.$avgItemSize, this.$tracedScrollToItem, this.$userScrolledAway$delegate, this.$lastInterruptMs$delegate, this.$followLastDistPx$delegate, this.$followLastGrowMs$delegate, continuation);
        chatScreenKt$ChatScreen$33$1.L$0 = obj;
        return chatScreenKt$ChatScreen$33$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$33$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$LaunchedEffect = (CoroutineScope) this.L$0;
                final State<List<ChatMessage>> state = this.$messages$delegate;
                this.label = 1;
                if (FlowKt.sample(FlowKt.conflate(FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.combine(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.access$ChatScreen$lambda$28(state);
                    }
                }), this.$viewModel.getStreamingById(), new AnonymousClass2(null))))), 120L).collect(new AnonymousClass3(this.$viewModel, this.$listState, this.$avgItemSize, this.$tracedScrollToItem, $this$LaunchedEffect, this.$userScrolledAway$delegate, this.$lastInterruptMs$delegate, this.$followLastDistPx$delegate, this.$followLastGrowMs$delegate), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/chat/ScrollFollowKey;", "msgs", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "stream", "", "", "Lcom/openminis/app/ui/chat/StreamingDelta;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1$2", f = "ChatScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<List<? extends ChatMessage>, Map<String, ? extends StreamingDelta>, Continuation<? super ScrollFollowKey>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(List<? extends ChatMessage> list, Map<String, ? extends StreamingDelta> map, Continuation<? super ScrollFollowKey> continuation) {
            return invoke2((List<ChatMessage>) list, (Map<String, StreamingDelta>) map, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<ChatMessage> list, Map<String, StreamingDelta> map, Continuation<? super ScrollFollowKey> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = list;
            anonymousClass2.L$1 = map;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0058  */
        /* JADX WARN: Code duplicated, block: B:22:0x0067  */
        /* JADX WARN: Code duplicated, block: B:28:0x0080 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x009e  */
        /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:42:0x007a A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object element$iv;
            ChatMessage chatMessage;
            long growth;
            long blockSig;
            ToolBlockStatus toolStatus;
            long jOrdinal;
            ListIterator<ChatMessage> listIterator;
            Object element$iv2;
            ChatMessage it;
            ChatMessage it2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List<ChatMessage> list = (List) this.L$0;
                    Map stream = (Map) this.L$1;
                    List<ChatMessage> listStreamingOverlaySubset = stream.isEmpty() ? list : ChatFlatItemsKt.streamingOverlaySubset(list, stream);
                    List<ChatMessage> list2 = listStreamingOverlaySubset;
                    ListIterator<ChatMessage> listIterator2 = listStreamingOverlaySubset.listIterator(listStreamingOverlaySubset.size());
                    do {
                        if (listIterator2.hasPrevious()) {
                            element$iv = listIterator2.previous();
                            it2 = (ChatMessage) element$iv;
                        } else {
                            element$iv = null;
                        }
                        chatMessage = (ChatMessage) element$iv;
                        if (chatMessage == null) {
                            listIterator = list.listIterator(list.size());
                            do {
                                if (listIterator.hasPrevious()) {
                                    element$iv2 = listIterator.previous();
                                    it = (ChatMessage) element$iv2;
                                } else {
                                    element$iv2 = null;
                                }
                                chatMessage = (ChatMessage) element$iv2;
                                if (chatMessage == null) {
                                    return null;
                                }
                            } while (!Intrinsics.areEqual(it.getRole(), "assistant"));
                            chatMessage = (ChatMessage) element$iv2;
                            if (chatMessage == null) {
                                return null;
                            }
                        }
                        ChatMessage m = chatMessage;
                        growth = m.getContent().length();
                        blockSig = 1469598103934665603L;
                        for (AssistantBlock b : m.getToolBlocks()) {
                            growth += (long) b.getContent().length();
                            long blockSig2 = (((blockSig ^ ((long) b.getId().hashCode())) * 1099511628211L) ^ ((long) b.getKind().hashCode())) * 1099511628211L;
                            toolStatus = b.getToolStatus();
                            if (toolStatus != null) {
                                jOrdinal = toolStatus.ordinal();
                            } else {
                                jOrdinal = -1;
                            }
                            blockSig = (((blockSig2 ^ jOrdinal) * 1099511628211L) ^ ((long) b.getContent().length())) * 1099511628211L;
                        }
                        return new ScrollFollowKey(CollectionsKt.getLastIndex(list2), growth, m.getToolBlocks().size(), m.isAwaitingModelResponse(), blockSig);
                    } while (!Intrinsics.areEqual(it2.getRole(), "assistant"));
                    chatMessage = (ChatMessage) element$iv;
                    if (chatMessage == null) {
                        listIterator = list.listIterator(list.size());
                        do {
                            if (listIterator.hasPrevious()) {
                                element$iv2 = listIterator.previous();
                                it = (ChatMessage) element$iv2;
                            } else {
                                element$iv2 = null;
                            }
                            chatMessage = (ChatMessage) element$iv2;
                            if (chatMessage == null) {
                                return null;
                            }
                        } while (!Intrinsics.areEqual(it.getRole(), "assistant"));
                        chatMessage = (ChatMessage) element$iv2;
                        if (chatMessage == null) {
                            return null;
                        }
                    }
                    ChatMessage m2 = chatMessage;
                    growth = m2.getContent().length();
                    blockSig = 1469598103934665603L;
                    while (r8.hasNext()) {
                        growth += (long) b.getContent().length();
                        long blockSig3 = (((blockSig ^ ((long) b.getId().hashCode())) * 1099511628211L) ^ ((long) b.getKind().hashCode())) * 1099511628211L;
                        toolStatus = b.getToolStatus();
                        if (toolStatus != null) {
                            jOrdinal = toolStatus.ordinal();
                        } else {
                            jOrdinal = -1;
                        }
                        blockSig = (((blockSig3 ^ jOrdinal) * 1099511628211L) ^ ((long) b.getContent().length())) * 1099511628211L;
                    }
                    return new ScrollFollowKey(CollectionsKt.getLastIndex(list2), growth, m2.getToolBlocks().size(), m2.isAwaitingModelResponse(), blockSig);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$33$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3<T> implements FlowCollector {
        final /* synthetic */ CoroutineScope $$this$LaunchedEffect;
        final /* synthetic */ State<Integer> $avgItemSize;
        final /* synthetic */ MutableState<Float> $followLastDistPx$delegate;
        final /* synthetic */ MutableState<Long> $followLastGrowMs$delegate;
        final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
        final /* synthetic */ LazyListState $listState;
        final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
        final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
        final /* synthetic */ ChatViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(ChatViewModel chatViewModel, LazyListState lazyListState, State<Integer> state, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<Long> mutableState2, MutableState<Float> mutableState3, MutableState<Long> mutableState4) {
            this.$viewModel = chatViewModel;
            this.$listState = lazyListState;
            this.$avgItemSize = state;
            this.$tracedScrollToItem = function4;
            this.$$this$LaunchedEffect = coroutineScope;
            this.$userScrolledAway$delegate = mutableState;
            this.$lastInterruptMs$delegate = mutableState2;
            this.$followLastDistPx$delegate = mutableState3;
            this.$followLastGrowMs$delegate = mutableState4;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object emit(ScrollFollowKey scrollFollowKey, Continuation<? super Unit> continuation) {
            ChatScreenKt$ChatScreen$33$1$3$emit$1 chatScreenKt$ChatScreen$33$1$3$emit$1;
            if (continuation instanceof ChatScreenKt$ChatScreen$33$1$3$emit$1) {
                chatScreenKt$ChatScreen$33$1$3$emit$1 = (ChatScreenKt$ChatScreen$33$1$3$emit$1) continuation;
                if ((chatScreenKt$ChatScreen$33$1$3$emit$1.label & Integer.MIN_VALUE) != 0) {
                    chatScreenKt$ChatScreen$33$1$3$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    chatScreenKt$ChatScreen$33$1$3$emit$1 = new ChatScreenKt$ChatScreen$33$1$3$emit$1(this, continuation);
                }
            } else {
                chatScreenKt$ChatScreen$33$1$3$emit$1 = new ChatScreenKt$ChatScreen$33$1$3$emit$1(this, continuation);
            }
            Object $result = chatScreenKt$ChatScreen$33$1$3$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (chatScreenKt$ChatScreen$33$1$3$emit$1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        if (this.$viewModel.isStreaming().getValue().booleanValue() && !ChatScreenKt.ChatScreen$lambda$202(this.$userScrolledAway$delegate) && !this.$listState.isScrollInProgress()) {
                            long sinceInterrupt = System.currentTimeMillis() - ChatScreenKt.ChatScreen$lambda$226(this.$lastInterruptMs$delegate);
                            if (sinceInterrupt < 1000) {
                                return Unit.INSTANCE;
                            }
                            if (this.$listState.getFirstVisibleItemIndex() != 0 || this.$listState.getFirstVisibleItemScrollOffset() != 0) {
                                if (this.$avgItemSize.getValue().intValue() <= 0) {
                                    Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = this.$tracedScrollToItem;
                                    Integer numBoxInt = Boxing.boxInt(0);
                                    Integer numBoxInt2 = Boxing.boxInt(0);
                                    chatScreenKt$ChatScreen$33$1$3$emit$1.label = 1;
                                    if (function4.invoke("LE(streaming-content)cold", numBoxInt, numBoxInt2, chatScreenKt$ChatScreen$33$1$3$emit$1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
                                }
                                float distNow = (this.$listState.getFirstVisibleItemIndex() * this.$avgItemSize.getValue().intValue()) + this.$listState.getFirstVisibleItemScrollOffset();
                                long nowMs = System.currentTimeMillis();
                                if (StreamFollowDeadband.INSTANCE.shouldSuppress(distNow, ChatScreenKt.ChatScreen$lambda$85(this.$followLastDistPx$delegate), nowMs - ChatScreenKt.ChatScreen$lambda$88(this.$followLastGrowMs$delegate))) {
                                    return Unit.INSTANCE;
                                }
                                if (distNow > ChatScreenKt.ChatScreen$lambda$85(this.$followLastDistPx$delegate)) {
                                    ChatScreenKt.ChatScreen$lambda$89(this.$followLastGrowMs$delegate, nowMs);
                                }
                                ChatScreenKt.ChatScreen$lambda$86(this.$followLastDistPx$delegate, distNow);
                                if (Intrinsics.areEqual(StreamJitterProbe.experiment("glide"), "snap")) {
                                    Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function5 = this.$tracedScrollToItem;
                                    Integer numBoxInt3 = Boxing.boxInt(0);
                                    Integer numBoxInt4 = Boxing.boxInt(0);
                                    chatScreenKt$ChatScreen$33$1$3$emit$1.label = 2;
                                    if (function5.invoke("LE(streaming-content)exp-snap", numBoxInt3, numBoxInt4, chatScreenKt$ChatScreen$33$1$3$emit$1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
                                }
                                float avg = RangesKt.coerceAtLeast(this.$avgItemSize.getValue().intValue(), 1.0f);
                                float stepCeil = RangesKt.coerceIn(0.4f * avg, 28.0f, 80.0f);
                                LazyListState lazyListState = this.$listState;
                                Result.Companion companion = Result.INSTANCE;
                                ChatScreenKt$ChatScreen$33$1$3$1$1 chatScreenKt$ChatScreen$33$1$3$1$1 = new ChatScreenKt$ChatScreen$33$1$3$1$1(lazyListState, avg, stepCeil, null);
                                chatScreenKt$ChatScreen$33$1$3$emit$1.label = 3;
                                if (ScrollableState.scroll$default(lazyListState, null, chatScreenKt$ChatScreen$33$1$3$1$1, chatScreenKt$ChatScreen$33$1$3$emit$1, 1, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 3:
                        ResultKt.throwOnFailure($result);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
            return emit((ScrollFollowKey) value, (Continuation<? super Unit>) $completion);
        }
    }
}
