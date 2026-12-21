package com.openminis.app.ui.sessions;

import android.database.sqlite.SQLiteException;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.logging.AppLogger;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionListViewModel.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/data/repository/ChatRepository$SessionSearchResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$4$3$hits$1", f = "SessionListViewModel.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
final class SessionListViewModel$4$3$hits$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ChatRepository.SessionSearchResult>>, Object> {
    final /* synthetic */ String $q;
    int label;
    final /* synthetic */ SessionListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionListViewModel$4$3$hits$1(SessionListViewModel sessionListViewModel, String str, Continuation<? super SessionListViewModel$4$3$hits$1> continuation) {
        super(2, continuation);
        this.this$0 = sessionListViewModel;
        this.$q = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionListViewModel$4$3$hits$1(this.this$0, this.$q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ChatRepository.SessionSearchResult>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<ChatRepository.SessionSearchResult>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ChatRepository.SessionSearchResult>> continuation) {
        return ((SessionListViewModel$4$3$hits$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objSearchSessionsWithHits = this.this$0.chatRepository.searchSessionsWithHits(this.$q, this);
                    if (objSearchSessionsWithHits == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objSearchSessionsWithHits;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = (List) $result;
                return $result;
            } catch (SQLiteException e) {
                e = e;
                $result = $result;
                AppLogger.INSTANCE.error("SessionList", "[Search] query failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                return CollectionsKt.emptyList();
            }
        } catch (SQLiteException e2) {
            e = e2;
        }
    }
}
