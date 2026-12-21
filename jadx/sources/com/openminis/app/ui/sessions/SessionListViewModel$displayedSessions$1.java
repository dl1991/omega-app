package com.openminis.app.ui.sessions;

import com.openminis.app.data.db.ChatSessionEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SessionListViewModel.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/data/db/ChatSessionEntity;", "all", "results", "q", "", "active", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$displayedSessions$1", f = "SessionListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SessionListViewModel$displayedSessions$1 extends SuspendLambda implements Function5<List<? extends ChatSessionEntity>, List<? extends ChatSessionEntity>, String, Boolean, Continuation<? super List<? extends ChatSessionEntity>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ boolean Z$0;
    int label;

    SessionListViewModel$displayedSessions$1(Continuation<? super SessionListViewModel$displayedSessions$1> continuation) {
        super(5, continuation);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Object invoke(List<? extends ChatSessionEntity> list, List<? extends ChatSessionEntity> list2, String str, Boolean bool, Continuation<? super List<? extends ChatSessionEntity>> continuation) {
        return invoke((List<ChatSessionEntity>) list, (List<ChatSessionEntity>) list2, str, bool.booleanValue(), (Continuation<? super List<ChatSessionEntity>>) continuation);
    }

    public final Object invoke(List<ChatSessionEntity> list, List<ChatSessionEntity> list2, String str, boolean z, Continuation<? super List<ChatSessionEntity>> continuation) {
        SessionListViewModel$displayedSessions$1 sessionListViewModel$displayedSessions$1 = new SessionListViewModel$displayedSessions$1(continuation);
        sessionListViewModel$displayedSessions$1.L$0 = list;
        sessionListViewModel$displayedSessions$1.L$1 = list2;
        sessionListViewModel$displayedSessions$1.L$2 = str;
        sessionListViewModel$displayedSessions$1.Z$0 = z;
        return sessionListViewModel$displayedSessions$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                List all = (List) this.L$0;
                List results = (List) this.L$1;
                String q = (String) this.L$2;
                boolean active = this.Z$0;
                if (active) {
                    return !StringsKt.isBlank(q) ? results : all;
                }
                return all;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
