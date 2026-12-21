package com.openminis.app.ui.chat;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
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

/* JADX INFO: compiled from: ChatAssistantMessageUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatAssistantMessageUIKt$ThinkingBlock$2$5$2$1", f = "ChatAssistantMessageUI.kt", i = {}, l = {1339}, m = "invokeSuspend", n = {}, s = {})
final class ChatAssistantMessageUIKt$ThinkingBlock$2$5$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isStreaming;
    final /* synthetic */ ScrollState $scrollState;
    final /* synthetic */ MutableState<Boolean> $userScrolledAway$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatAssistantMessageUIKt$ThinkingBlock$2$5$2$1(boolean z, ScrollState scrollState, MutableState<Boolean> mutableState, Continuation<? super ChatAssistantMessageUIKt$ThinkingBlock$2$5$2$1> continuation) {
        super(2, continuation);
        this.$isStreaming = z;
        this.$scrollState = scrollState;
        this.$userScrolledAway$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatAssistantMessageUIKt$ThinkingBlock$2$5$2$1(this.$isStreaming, this.$scrollState, this.$userScrolledAway$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatAssistantMessageUIKt$ThinkingBlock$2$5$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$isStreaming) {
                    return Unit.INSTANCE;
                }
                final ScrollState scrollState = this.$scrollState;
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$ThinkingBlock$2$5$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(scrollState.getMaxValue());
                    }
                });
                final ScrollState scrollState2 = this.$scrollState;
                final MutableState<Boolean> mutableState = this.$userScrolledAway$delegate;
                this.label = 1;
                if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$ThinkingBlock$2$5$2$1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit(((Number) value).intValue(), (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(int max, Continuation<? super Unit> continuation) {
                        Object objScrollTo;
                        return (!ChatAssistantMessageUIKt$ThinkingBlock$2$5.invoke$lambda$2(mutableState) && (objScrollTo = scrollState2.scrollTo(max, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objScrollTo : Unit.INSTANCE;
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
}
