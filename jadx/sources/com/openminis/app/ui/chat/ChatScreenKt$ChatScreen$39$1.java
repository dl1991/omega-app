package com.openminis.app.ui.chat;

import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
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

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$39$1", f = "ChatScreen.kt", i = {}, l = {2652}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$39$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<String> $error$delegate;
    final /* synthetic */ SnackbarHostState $snackbarHostState;
    final /* synthetic */ ChatViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$39$1(State<String> state, SnackbarHostState snackbarHostState, ChatViewModel chatViewModel, Continuation<? super ChatScreenKt$ChatScreen$39$1> continuation) {
        super(2, continuation);
        this.$error$delegate = state;
        this.$snackbarHostState = snackbarHostState;
        this.$viewModel = chatViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatScreenKt$ChatScreen$39$1(this.$error$delegate, this.$snackbarHostState, this.$viewModel, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        ChatViewModel chatViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String it = ChatScreenKt.ChatScreen$lambda$42(this.$error$delegate);
                if (it != null) {
                    SnackbarHostState snackbarHostState = this.$snackbarHostState;
                    chatViewModel = this.$viewModel;
                    this.L$0 = chatViewModel;
                    this.label = 1;
                    if (SnackbarHostState.showSnackbar$default(snackbarHostState, it, (String) null, false, (SnackbarDuration) null, this, 14, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    chatViewModel.clearError();
                }
                return Unit.INSTANCE;
            case SendReturnMode.PREF_SEND /* 1 */:
                chatViewModel = (ChatViewModel) this.L$0;
                ResultKt.throwOnFailure($result);
                chatViewModel.clearError();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
