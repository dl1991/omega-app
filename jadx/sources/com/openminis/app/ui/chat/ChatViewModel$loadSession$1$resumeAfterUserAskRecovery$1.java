package com.openminis.app.ui.chat;

import com.openminis.app.agent.userask.UserAskRecoveryCoordinator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$loadSession$1$resumeAfterUserAskRecovery$1", f = "ChatViewModel.kt", i = {}, l = {6549}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$loadSession$1$resumeAfterUserAskRecovery$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$loadSession$1$resumeAfterUserAskRecovery$1(ChatViewModel chatViewModel, Continuation<? super ChatViewModel$loadSession$1$resumeAfterUserAskRecovery$1> continuation) {
        super(2, continuation);
        this.this$0 = chatViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$loadSession$1$resumeAfterUserAskRecovery$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRestoreForSession$default = UserAskRecoveryCoordinator.restoreForSession$default(UserAskRecoveryCoordinator.INSTANCE, this.this$0.getSessionId(), 0L, (Continuation) this, 2, null);
                if (objRestoreForSession$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objRestoreForSession$default;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
