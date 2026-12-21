package com.openminis.app;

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

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "t"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.MainActivity$applyCiExtras$11$1$1", f = "MainActivity.kt", i = {}, l = {924}, m = "invokeSuspend", n = {}, s = {})
final class MainActivity$applyCiExtras$11$1$1 extends SuspendLambda implements Function2<String, Continuation<? super String>, Object> {
    final /* synthetic */ ChatRepository $repo;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$applyCiExtras$11$1$1(ChatRepository chatRepository, Continuation<? super MainActivity$applyCiExtras$11$1$1> continuation) {
        super(2, continuation);
        this.$repo = chatRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivity$applyCiExtras$11$1$1 mainActivity$applyCiExtras$11$1$1 = new MainActivity$applyCiExtras$11$1$1(this.$repo, continuation);
        mainActivity$applyCiExtras$11$1$1.L$0 = obj;
        return mainActivity$applyCiExtras$11$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super String> continuation) {
        return ((MainActivity$applyCiExtras$11$1$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String t = (String) this.L$0;
                this.label = 1;
                Object objCreateSession = this.$repo.createSession("demo", (26 & 2) != 0 ? null : t, (26 & 4) != 0, (26 & 8) != 0 ? null : null, (26 & 16) != 0 ? null : null, this);
                if (objCreateSession == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objCreateSession;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((ChatSessionEntity) $result).getId();
    }
}
