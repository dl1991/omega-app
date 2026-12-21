package com.openminis.app.ui.chat;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ChatAssistantMessageUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1", f = "ChatAssistantMessageUI.kt", i = {}, l = {1314}, m = "invokeSuspend", n = {}, s = {})
final class ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScrollState $scrollState;
    final /* synthetic */ State<Boolean> $userDragging$delegate;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1(ScrollState scrollState, State<Boolean> state, MutableState<Boolean> mutableState, Continuation<? super ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1> continuation) {
        super(2, continuation);
        this.$scrollState = scrollState;
        this.$userDragging$delegate = state;
        this.$userScrolledAway$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1(this.$scrollState, this.$userDragging$delegate, this.$userScrolledAway$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final ScrollState scrollState = this.$scrollState;
                final State<Boolean> state = this.$userDragging$delegate;
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1.invokeSuspend$lambda$0(scrollState, state);
                    }
                });
                final MutableState<Boolean> mutableState = this.$userScrolledAway$delegate;
                this.label = 1;
                if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((Triple<Integer, Integer, Boolean>) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(Triple<Integer, Integer, Boolean> triple, Continuation<? super Unit> continuation) {
                        int v = triple.component1().intValue();
                        int max = triple.component2().intValue();
                        boolean dragging = triple.component3().booleanValue();
                        int gap = RangesKt.coerceAtLeast(max - v, 0);
                        if (dragging && gap > 4) {
                            ChatAssistantMessageUIKt$ThinkingBlock$2$5.invoke$lambda$3(mutableState, true);
                        } else if (gap <= 4) {
                            ChatAssistantMessageUIKt$ThinkingBlock$2$5.invoke$lambda$3(mutableState, false);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Triple invokeSuspend$lambda$0(ScrollState $scrollState, State $userDragging$delegate) {
        return new Triple(Integer.valueOf($scrollState.getValue()), Integer.valueOf($scrollState.getMaxValue()), Boolean.valueOf(ChatAssistantMessageUIKt$ThinkingBlock$2$5.invoke$lambda$4($userDragging$delegate)));
    }
}
