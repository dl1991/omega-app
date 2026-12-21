package com.openminis.app.ui.sessions;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$7$1$1", f = "SessionListScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SessionListScreenKt$SessionListScreen$13$1$7$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $groupId;
    final /* synthetic */ Function1<String, Unit> $onNewChatGuarded;
    final /* synthetic */ SessionListViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SessionListScreenKt$SessionListScreen$13$1$7$1$1(SessionListViewModel sessionListViewModel, String str, Function1<? super String, Unit> function1, Continuation<? super SessionListScreenKt$SessionListScreen$13$1$7$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = sessionListViewModel;
        this.$groupId = str;
        this.$onNewChatGuarded = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionListScreenKt$SessionListScreen$13$1$7$1$1(this.$viewModel, this.$groupId, this.$onNewChatGuarded, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SessionListScreenKt$SessionListScreen$13$1$7$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String sessionId = SessionListViewModel.createNewSession$default(this.$viewModel, this.$groupId, null, 2, null);
                if (sessionId != null) {
                    this.$onNewChatGuarded.invoke(sessionId);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
