package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$36$1", f = "ChatScreen.kt", i = {}, l = {2458}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$36$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $isNearBottom;
    final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$36$1(LazyListState lazyListState, State<Boolean> state, ChatViewModel chatViewModel, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<Boolean> mutableState, MutableState<Long> mutableState2, Continuation<? super ChatScreenKt$ChatScreen$36$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$isNearBottom = state;
        this.$viewModel = chatViewModel;
        this.$tracedScrollToItem = function4;
        this.$userScrolledAway$delegate = mutableState;
        this.$lastInterruptMs$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$36$1(this.$listState, this.$isNearBottom, this.$viewModel, this.$tracedScrollToItem, this.$userScrolledAway$delegate, this.$lastInterruptMs$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$36$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final LazyListState lazyListState = this.$listState;
                this.label = 1;
                if (FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$36$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(lazyListState.isScrollInProgress());
                    }
                })).collect(new AnonymousClass2(this.$isNearBottom, this.$viewModel, this.$tracedScrollToItem, this.$userScrolledAway$delegate, this.$lastInterruptMs$delegate), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$36$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2<T> implements FlowCollector {
        final /* synthetic */ State<Boolean> $isNearBottom;
        final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
        final /* synthetic */ Function4<String, Integer, Integer, Continuation<? super Unit>, Object> $tracedScrollToItem;
        final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
        final /* synthetic */ ChatViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(State<Boolean> state, ChatViewModel chatViewModel, Function4<? super String, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<Boolean> mutableState, MutableState<Long> mutableState2) {
            this.$isNearBottom = state;
            this.$viewModel = chatViewModel;
            this.$tracedScrollToItem = function4;
            this.$userScrolledAway$delegate = mutableState;
            this.$lastInterruptMs$delegate = mutableState2;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
            return emit(((Boolean) value).booleanValue(), (Continuation<? super Unit>) $completion);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
            ChatScreenKt$ChatScreen$36$1$2$emit$1 chatScreenKt$ChatScreen$36$1$2$emit$1;
            AnonymousClass2<T> anonymousClass2;
            boolean inProgress;
            boolean inProgress2;
            if (continuation instanceof ChatScreenKt$ChatScreen$36$1$2$emit$1) {
                chatScreenKt$ChatScreen$36$1$2$emit$1 = (ChatScreenKt$ChatScreen$36$1$2$emit$1) continuation;
                if ((chatScreenKt$ChatScreen$36$1$2$emit$1.label & Integer.MIN_VALUE) != 0) {
                    chatScreenKt$ChatScreen$36$1$2$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    chatScreenKt$ChatScreen$36$1$2$emit$1 = new ChatScreenKt$ChatScreen$36$1$2$emit$1(this, continuation);
                }
            } else {
                chatScreenKt$ChatScreen$36$1$2$emit$1 = new ChatScreenKt$ChatScreen$36$1$2$emit$1(this, continuation);
            }
            Object $result = chatScreenKt$ChatScreen$36$1$2$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (chatScreenKt$ChatScreen$36$1$2$emit$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    anonymousClass2 = this;
                    inProgress = z;
                    if (SettleAfterInteractionGate.INSTANCE.shouldSettle(inProgress, ChatScreenKt.ChatScreen$lambda$202(anonymousClass2.$userScrolledAway$delegate), anonymousClass2.$isNearBottom.getValue().booleanValue(), anonymousClass2.$viewModel.isStreaming().getValue().booleanValue(), System.currentTimeMillis() - ChatScreenKt.ChatScreen$lambda$226(anonymousClass2.$lastInterruptMs$delegate))) {
                        Function4<String, Integer, Integer, Continuation<? super Unit>, Object> function4 = anonymousClass2.$tracedScrollToItem;
                        Integer numBoxInt = Boxing.boxInt(0);
                        Integer numBoxInt2 = Boxing.boxInt(0);
                        chatScreenKt$ChatScreen$36$1$2$emit$1.L$0 = anonymousClass2;
                        chatScreenKt$ChatScreen$36$1$2$emit$1.Z$0 = inProgress;
                        chatScreenKt$ChatScreen$36$1$2$emit$1.label = 1;
                        if (function4.invoke("settle-after-interaction", numBoxInt, numBoxInt2, chatScreenKt$ChatScreen$36$1$2$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        inProgress2 = inProgress;
                        inProgress = inProgress2;
                    }
                    if (!inProgress && !anonymousClass2.$isNearBottom.getValue().booleanValue() && !ChatScreenKt.ChatScreen$lambda$202(anonymousClass2.$userScrolledAway$delegate)) {
                        ChatScreenKt.ChatScreen$lambda$203(anonymousClass2.$userScrolledAway$delegate, true);
                    }
                    return Unit.INSTANCE;
                case 1:
                    inProgress2 = chatScreenKt$ChatScreen$36$1$2$emit$1.Z$0;
                    anonymousClass2 = (AnonymousClass2) chatScreenKt$ChatScreen$36$1$2$emit$1.L$0;
                    ResultKt.throwOnFailure($result);
                    inProgress = inProgress2;
                    if (!inProgress) {
                        ChatScreenKt.ChatScreen$lambda$203(anonymousClass2.$userScrolledAway$delegate, true);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
