package com.openminis.app.ui.sessions;

import androidx.compose.runtime.MutableState;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.sandbox.ContainerDns;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$SessionEditSheet$2$1", f = "SessionListScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SessionListScreenKt$SessionEditSheet$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChatSessionEntity $liveSession;
    final /* synthetic */ MutableState<String> $selectedCategory$delegate;
    final /* synthetic */ MutableState<String> $title$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionListScreenKt$SessionEditSheet$2$1(ChatSessionEntity chatSessionEntity, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super SessionListScreenKt$SessionEditSheet$2$1> continuation) {
        super(2, continuation);
        this.$liveSession = chatSessionEntity;
        this.$title$delegate = mutableState;
        this.$selectedCategory$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionListScreenKt$SessionEditSheet$2$1(this.$liveSession, this.$title$delegate, this.$selectedCategory$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String it = this.$liveSession.getTitle();
                if (it != null) {
                    SessionListScreenKt.SessionEditSheet$lambda$347(this.$title$delegate, it);
                }
                this.$selectedCategory$delegate.setValue(this.$liveSession.getCategory());
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
