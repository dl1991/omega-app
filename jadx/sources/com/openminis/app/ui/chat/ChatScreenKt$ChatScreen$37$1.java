package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$37$1", f = "ChatScreen.kt", i = {}, l = {2583}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$37$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $isNearBottom;
    final /* synthetic */ MutableState<Long> $lastStreamEndMs$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$37$1(State<Boolean> state, LazyListState lazyListState, ChatViewModel chatViewModel, MutableState<Long> mutableState, MutableState<Boolean> mutableState2, Continuation<? super ChatScreenKt$ChatScreen$37$1> continuation) {
        super(2, continuation);
        this.$isNearBottom = state;
        this.$listState = lazyListState;
        this.$viewModel = chatViewModel;
        this.$lastStreamEndMs$delegate = mutableState;
        this.$userScrolledAway$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$37$1(this.$isNearBottom, this.$listState, this.$viewModel, this.$lastStreamEndMs$delegate, this.$userScrolledAway$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final State<Boolean> state = this.$isNearBottom;
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$37$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return Boolean.valueOf(ChatScreenKt$ChatScreen$37$1.invokeSuspend$lambda$0(state));
                    }
                }));
                final LazyListState lazyListState = this.$listState;
                final ChatViewModel chatViewModel = this.$viewModel;
                final MutableState<Long> mutableState = this.$lastStreamEndMs$delegate;
                final MutableState<Boolean> mutableState2 = this.$userScrolledAway$delegate;
                this.label = 1;
                if (flowDistinctUntilChanged.collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$37$1.2
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit(((Boolean) value).booleanValue(), (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(boolean nearBottom, Continuation<? super Unit> continuation) {
                        int firstIdx = lazyListState.getFirstVisibleItemIndex();
                        long sinceStreamEnd = System.currentTimeMillis() - ChatScreenKt.ChatScreen$lambda$82(mutableState);
                        boolean streamingDrift = ((Boolean) chatViewModel.isStreaming().getValue()).booleanValue() || (ChatScreenKt.ChatScreen$lambda$82(mutableState) > 0 && sinceStreamEnd <= 1500);
                        if (!nearBottom && !ChatScreenKt.ChatScreen$lambda$202(mutableState2) && !streamingDrift) {
                            ChatScreenKt.ChatScreen$lambda$203(mutableState2, true);
                            AppLogger.INSTANCE.debug("ScrollFollow", "userScrolledAway ARMED inProgress=" + lazyListState.isScrollInProgress() + " firstIdx=" + firstIdx + " streaming=" + chatViewModel.isStreaming().getValue());
                        } else if (!nearBottom && streamingDrift) {
                            String why = ((Boolean) chatViewModel.isStreaming().getValue()).booleanValue() ? "streaming content growth" : "stream-end reflow (+" + sinceStreamEnd + "ms)";
                            AppLogger.INSTANCE.debug("ScrollFollow", "arm SUPPRESSED (" + why + ") firstIdx=" + firstIdx);
                        }
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(State $isNearBottom) {
        return ((Boolean) $isNearBottom.getValue()).booleanValue();
    }
}
