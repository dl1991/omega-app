package com.openminis.app.sandbox.offload;

import com.openminis.app.data.repository.MessageSearchMatch;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionsOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/data/repository/MessageSearchMatch;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdSearch$matches$1", f = "SessionsOffloadHandler.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
final class SessionsOffloadHandler$cmdSearch$matches$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MessageSearchMatch>>, Object> {
    final /* synthetic */ Long $endMs;
    final /* synthetic */ List<String> $ids;
    final /* synthetic */ List<String> $kws;
    final /* synthetic */ int $limit;
    final /* synthetic */ Long $startMs;
    int label;
    final /* synthetic */ SessionsOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionsOffloadHandler$cmdSearch$matches$1(SessionsOffloadHandler sessionsOffloadHandler, List<String> list, List<String> list2, int i, Long l, Long l2, Continuation<? super SessionsOffloadHandler$cmdSearch$matches$1> continuation) {
        super(2, continuation);
        this.this$0 = sessionsOffloadHandler;
        this.$ids = list;
        this.$kws = list2;
        this.$limit = i;
        this.$startMs = l;
        this.$endMs = l2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionsOffloadHandler$cmdSearch$matches$1(this.this$0, this.$ids, this.$kws, this.$limit, this.$startMs, this.$endMs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MessageSearchMatch>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<MessageSearchMatch>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<MessageSearchMatch>> continuation) {
        return ((SessionsOffloadHandler$cmdSearch$matches$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objSearchMessages = this.this$0.repo.searchMessages(this.$ids, this.$kws, this.$limit, this.$startMs, this.$endMs, this);
                return objSearchMessages == coroutine_suspended ? coroutine_suspended : objSearchMessages;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
