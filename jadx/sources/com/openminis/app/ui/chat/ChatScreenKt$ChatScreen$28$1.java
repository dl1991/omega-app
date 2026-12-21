package com.openminis.app.ui.chat;

import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$28$1", f = "ChatScreen.kt", i = {}, l = {2001}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$28$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $isNearBottom;
    final /* synthetic */ MutableState<Boolean> $isUserDragging$delegate;
    final /* synthetic */ MutableState<Long> $lastInterruptMs$delegate;
    final /* synthetic */ MutableState<String> $lastJumpedUserId$delegate;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$28$1(LazyListState lazyListState, State<Boolean> state, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Long> mutableState3, MutableState<Boolean> mutableState4, Continuation<? super ChatScreenKt$ChatScreen$28$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$isNearBottom = state;
        this.$isUserDragging$delegate = mutableState;
        this.$lastJumpedUserId$delegate = mutableState2;
        this.$lastInterruptMs$delegate = mutableState3;
        this.$userScrolledAway$delegate = mutableState4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$28$1(this.$listState, this.$isNearBottom, this.$isUserDragging$delegate, this.$lastJumpedUserId$delegate, this.$lastInterruptMs$delegate, this.$userScrolledAway$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow interactions = this.$listState.getInteractionSource().getInteractions();
                final State<Boolean> state = this.$isNearBottom;
                final MutableState<Boolean> mutableState = this.$isUserDragging$delegate;
                final MutableState<String> mutableState2 = this.$lastJumpedUserId$delegate;
                final MutableState<Long> mutableState3 = this.$lastInterruptMs$delegate;
                final MutableState<Boolean> mutableState4 = this.$userScrolledAway$delegate;
                this.label = 1;
                if (interactions.collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$28$1.1
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((Interaction) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(Interaction interaction, Continuation<? super Unit> continuation) {
                        if (interaction instanceof DragInteraction.Start) {
                            ChatScreenKt.ChatScreen$lambda$230(mutableState, true);
                            mutableState2.setValue(null);
                        } else if (interaction instanceof DragInteraction.Stop) {
                            ChatScreenKt.ChatScreen$lambda$230(mutableState, false);
                            ChatScreenKt.ChatScreen$lambda$227(mutableState3, System.currentTimeMillis());
                            boolean nowAtBottom = ((Boolean) state.getValue()).booleanValue();
                            boolean newScrolledAway = !nowAtBottom;
                            if (newScrolledAway != ChatScreenKt.ChatScreen$lambda$202(mutableState4)) {
                                ChatScreenKt.ChatScreen$lambda$203(mutableState4, newScrolledAway);
                            }
                        } else if (interaction instanceof DragInteraction.Cancel) {
                            ChatScreenKt.ChatScreen$lambda$230(mutableState, false);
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
}
