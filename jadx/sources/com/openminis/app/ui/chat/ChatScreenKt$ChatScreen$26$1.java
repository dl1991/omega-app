package com.openminis.app.ui.chat;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.openminis.app.logging.AppLogger;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$26$1", f = "ChatScreen.kt", i = {}, l = {1867}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$26$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $contentOverflows;
    final /* synthetic */ State<Boolean> $isNearBottom;
    final /* synthetic */ MutableState<String> $lastJumpedUserId$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$26$1(State<Boolean> state, State<Boolean> state2, LazyListState lazyListState, State<? extends List<ChatMessage>> state3, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super ChatScreenKt$ChatScreen$26$1> continuation) {
        super(2, continuation);
        this.$isNearBottom = state;
        this.$contentOverflows = state2;
        this.$listState = lazyListState;
        this.$messages$delegate = state3;
        this.$userScrolledAway$delegate = mutableState;
        this.$lastJumpedUserId$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$26$1(this.$isNearBottom, this.$contentOverflows, this.$listState, this.$messages$delegate, this.$userScrolledAway$delegate, this.$lastJumpedUserId$delegate, continuation);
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
                final State<Boolean> state2 = this.$contentOverflows;
                final LazyListState lazyListState = this.$listState;
                final State<List<ChatMessage>> state3 = this.$messages$delegate;
                final MutableState<Boolean> mutableState = this.$userScrolledAway$delegate;
                final MutableState<String> mutableState2 = this.$lastJumpedUserId$delegate;
                this.label = 1;
                if (SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$26$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$26$1.invokeSuspend$lambda$0(state, state2, lazyListState, state3, mutableState, mutableState2);
                    }
                }).collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$26$1.2
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((String) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(String it, Continuation<? super Unit> continuation) {
                        AppLogger.INSTANCE.debug("ScrollFAB2", it);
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
    public static final String invokeSuspend$lambda$0(State $isNearBottom, State $contentOverflows, LazyListState $listState, State $messages$delegate, MutableState $userScrolledAway$delegate, MutableState $lastJumpedUserId$delegate) {
        boolean up = (((Boolean) $isNearBottom.getValue()).booleanValue() || ChatScreenKt.ChatScreen$lambda$28($messages$delegate).isEmpty()) ? false : true;
        boolean down = ChatScreenKt.ChatScreen$lambda$202($userScrolledAway$delegate) && ((Boolean) $contentOverflows.getValue()).booleanValue() && !ChatScreenKt.ChatScreen$lambda$28($messages$delegate).isEmpty();
        Object value = $isNearBottom.getValue();
        String strChatScreen$lambda$208 = ChatScreenKt.ChatScreen$lambda$208($lastJumpedUserId$delegate);
        return "FABs up=" + up + " down=" + down + " | nearBottom=" + value + " lastJumped=" + (strChatScreen$lambda$208 != null ? StringsKt.take(strChatScreen$lambda$208, 8) : null) + " scrolledAway=" + ChatScreenKt.ChatScreen$lambda$202($userScrolledAway$delegate) + " overflow=" + $contentOverflows.getValue() + " canFwd=" + $listState.getCanScrollForward() + " canBwd=" + $listState.getCanScrollBackward();
    }
}
