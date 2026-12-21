package com.openminis.app.ui.chat;

import androidx.compose.runtime.MutableState;
import com.openminis.app.data.db.ChatSessionEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$1$1$2$1$1$1", f = "ChatScreen.kt", i = {}, l = {3092}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$50$1$2$1$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<ChatSessionEntity> $editingSession$delegate;
    final /* synthetic */ ChatViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$50$1$2$1$1$2$1$1$1(ChatViewModel chatViewModel, MutableState<ChatSessionEntity> mutableState, Continuation<? super ChatScreenKt$ChatScreen$50$1$2$1$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = chatViewModel;
        this.$editingSession$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$50$1$2$1$1$2$1$1$1(this.$viewModel, this.$editingSession$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        MutableState<ChatSessionEntity> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mutableState = this.$editingSession$delegate;
                this.L$0 = mutableState;
                this.label = 1;
                Object objLoadSessionEntity = this.$viewModel.loadSessionEntity((Continuation) this);
                if (objLoadSessionEntity == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objLoadSessionEntity;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                MutableState<ChatSessionEntity> mutableState2 = (MutableState) this.L$0;
                ResultKt.throwOnFailure($result);
                mutableState = mutableState2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ChatScreenKt.ChatScreen$lambda$268(mutableState, (ChatSessionEntity) $result);
        return Unit.INSTANCE;
    }
}
