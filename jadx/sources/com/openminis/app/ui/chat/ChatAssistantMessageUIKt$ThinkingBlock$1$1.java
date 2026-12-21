package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatAssistantMessageUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatAssistantMessageUIKt$ThinkingBlock$1$1", f = "ChatAssistantMessageUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatAssistantMessageUIKt$ThinkingBlock$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ boolean $isStreaming;
    final /* synthetic */ MutableState<Boolean> $userIntent$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatAssistantMessageUIKt$ThinkingBlock$1$1(boolean z, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super ChatAssistantMessageUIKt$ThinkingBlock$1$1> continuation) {
        super(2, continuation);
        this.$isStreaming = z;
        this.$userIntent$delegate = mutableState;
        this.$expanded$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatAssistantMessageUIKt$ThinkingBlock$1$1(this.$isStreaming, this.$userIntent$delegate, this.$expanded$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatAssistantMessageUIKt$ThinkingBlock$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (ChatAssistantMessageUIKt.shouldAutoCollapseThinking(this.$isStreaming, ChatAssistantMessageUIKt.ThinkingBlock$lambda$72(this.$userIntent$delegate))) {
                    ChatAssistantMessageUIKt.ThinkingBlock$lambda$70(this.$expanded$delegate, false);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
