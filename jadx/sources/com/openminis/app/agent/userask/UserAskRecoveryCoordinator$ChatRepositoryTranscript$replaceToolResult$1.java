package com.openminis.app.agent.userask;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.agent.userask.UserAskRecoveryCoordinator$ChatRepositoryTranscript", f = "UserAskRecoveryCoordinator.kt", i = {0, 0, 0}, l = {227, 229}, m = "replaceToolResult", n = {"this", "toolUseId", "output"}, s = {"L$0", "L$1", "L$2"})
final class UserAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserAskRecoveryCoordinator.ChatRepositoryTranscript this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1(UserAskRecoveryCoordinator.ChatRepositoryTranscript chatRepositoryTranscript, Continuation<? super UserAskRecoveryCoordinator$ChatRepositoryTranscript$replaceToolResult$1> continuation) {
        super(continuation);
        this.this$0 = chatRepositoryTranscript;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.replaceToolResult(null, null, null, this);
    }
}
