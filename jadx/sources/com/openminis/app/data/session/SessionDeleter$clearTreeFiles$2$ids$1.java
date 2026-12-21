package com.openminis.app.data.session;

import com.openminis.app.data.repository.ChatRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SessionDeleter.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.data.session.SessionDeleter$clearTreeFiles$2$ids$1", f = "SessionDeleter.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
final class SessionDeleter$clearTreeFiles$2$ids$1 extends SuspendLambda implements Function2<String, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ ChatRepository $repo;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionDeleter$clearTreeFiles$2$ids$1(ChatRepository chatRepository, Continuation<? super SessionDeleter$clearTreeFiles$2$ids$1> continuation) {
        super(2, continuation);
        this.$repo = chatRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SessionDeleter$clearTreeFiles$2$ids$1 sessionDeleter$clearTreeFiles$2$ids$1 = new SessionDeleter$clearTreeFiles$2$ids$1(this.$repo, continuation);
        sessionDeleter$clearTreeFiles$2$ids$1.L$0 = obj;
        return sessionDeleter$clearTreeFiles$2$ids$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(String str, Continuation<? super List<? extends String>> continuation) {
        return invoke2(str, (Continuation<? super List<String>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(String str, Continuation<? super List<String>> continuation) {
        return ((SessionDeleter$clearTreeFiles$2$ids$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String it = (String) this.L$0;
                this.label = 1;
                Object objChildSessionIds = this.$repo.getDao().childSessionIds(it, this);
                return objChildSessionIds == coroutine_suspended ? coroutine_suspended : objChildSessionIds;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
