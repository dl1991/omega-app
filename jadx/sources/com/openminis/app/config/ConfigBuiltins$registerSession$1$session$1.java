package com.openminis.app.config;

import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ConfigBuiltins.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/db/ChatSessionEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.config.ConfigBuiltins$registerSession$1$session$1", f = "ConfigBuiltins.kt", i = {}, l = {410}, m = "invokeSuspend", n = {}, s = {})
final class ConfigBuiltins$registerSession$1$session$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChatSessionEntity>, Object> {
    final /* synthetic */ ChatRepository $chatRepo;
    final /* synthetic */ String $sid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConfigBuiltins$registerSession$1$session$1(ChatRepository chatRepository, String str, Continuation<? super ConfigBuiltins$registerSession$1$session$1> continuation) {
        super(2, continuation);
        this.$chatRepo = chatRepository;
        this.$sid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfigBuiltins$registerSession$1$session$1(this.$chatRepo, this.$sid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChatSessionEntity> continuation) {
        return ((ConfigBuiltins$registerSession$1$session$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object session = this.$chatRepo.getDao().getSession(this.$sid, this);
                return session == coroutine_suspended ? coroutine_suspended : session;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
