package com.openminis.app.ui.chat;

import com.openminis.app.agent.shell.OnDemandBash;
import com.openminis.app.sandbox.ExecutionCoordinator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatViewModel$executeShellCommand$executor$1 implements OnDemandBash.Executor {
    final /* synthetic */ String $dispatchSessionId;
    final /* synthetic */ long $stopEpoch;
    final /* synthetic */ ChatViewModel this$0;

    ChatViewModel$executeShellCommand$executor$1(String str, ChatViewModel chatViewModel, long j) {
        this.$dispatchSessionId = str;
        this.this$0 = chatViewModel;
        this.$stopEpoch = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.openminis.app.agent.shell.OnDemandBash.Executor
    public final Object run(String c, long t, Continuation<? super Integer> continuation) {
        ChatViewModel$executeShellCommand$executor$1$run$1 chatViewModel$executeShellCommand$executor$1$run$1;
        Object objExecute;
        if (continuation instanceof ChatViewModel$executeShellCommand$executor$1$run$1) {
            chatViewModel$executeShellCommand$executor$1$run$1 = (ChatViewModel$executeShellCommand$executor$1$run$1) continuation;
            if ((chatViewModel$executeShellCommand$executor$1$run$1.label & Integer.MIN_VALUE) != 0) {
                chatViewModel$executeShellCommand$executor$1$run$1.label -= Integer.MIN_VALUE;
            } else {
                chatViewModel$executeShellCommand$executor$1$run$1 = new ChatViewModel$executeShellCommand$executor$1$run$1(this, continuation);
            }
        } else {
            chatViewModel$executeShellCommand$executor$1$run$1 = new ChatViewModel$executeShellCommand$executor$1$run$1(this, continuation);
        }
        Object $result = chatViewModel$executeShellCommand$executor$1$run$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (chatViewModel$executeShellCommand$executor$1$run$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ExecutionCoordinator executionCoordinator = ExecutionCoordinator.INSTANCE;
                String str = this.$dispatchSessionId;
                String fsSessionId$app_githubDebug = this.this$0.getFsSessionId$app_githubDebug();
                Long lBoxLong = Boxing.boxLong(this.$stopEpoch);
                chatViewModel$executeShellCommand$executor$1$run$1.label = 1;
                objExecute = executionCoordinator.execute(str, c, (8 & 4) != 0 ? 600000L : t, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : fsSessionId$app_githubDebug, (8 & 32) != 0 ? null : lBoxLong, chatViewModel$executeShellCommand$executor$1$run$1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objExecute = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxInt(((ExecutionCoordinator.CommandResult) objExecute).getExitCode());
    }
}
