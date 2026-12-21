package com.openminis.app.ui.sessions;

import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: SessionListViewModel.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\n"}, d2 = {"<anonymous>", "", "", "", Routes.SESSION_LIST, "", "Lcom/openminis/app/data/db/ChatSessionEntity;", "<unused var>", "Lcom/openminis/app/data/db/FolderEntity;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListViewModel$folderMemberCounts$1", f = "SessionListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SessionListViewModel$folderMemberCounts$1 extends SuspendLambda implements Function3<List<? extends ChatSessionEntity>, List<? extends FolderEntity>, Continuation<? super Map<String, ? extends Integer>>, Object> {
    /* synthetic */ Object L$0;
    int label;

    SessionListViewModel$folderMemberCounts$1(Continuation<? super SessionListViewModel$folderMemberCounts$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(List<? extends ChatSessionEntity> list, List<? extends FolderEntity> list2, Continuation<? super Map<String, ? extends Integer>> continuation) {
        return invoke2((List<ChatSessionEntity>) list, (List<FolderEntity>) list2, (Continuation<? super Map<String, Integer>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<ChatSessionEntity> list, List<FolderEntity> list2, Continuation<? super Map<String, Integer>> continuation) {
        SessionListViewModel$folderMemberCounts$1 sessionListViewModel$folderMemberCounts$1 = new SessionListViewModel$folderMemberCounts$1(continuation);
        sessionListViewModel$folderMemberCounts$1.L$0 = list;
        return sessionListViewModel$folderMemberCounts$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Iterable sessions = (List) this.L$0;
                Iterable $this$forEach$iv$iv$iv = sessions;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                    ChatSessionEntity it = (ChatSessionEntity) element$iv$iv;
                    String folderId = it.getFolderId();
                    if (folderId != null) {
                        destination$iv$iv.add(folderId);
                    }
                }
                final Iterable $this$groupingBy$iv = (List) destination$iv$iv;
                return GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.openminis.app.ui.sessions.SessionListViewModel$folderMemberCounts$1$invokeSuspend$$inlined$groupingBy$1
                    @Override // kotlin.collections.Grouping
                    public Iterator<String> sourceIterator() {
                        return $this$groupingBy$iv.iterator();
                    }

                    @Override // kotlin.collections.Grouping
                    public String keyOf(String element) {
                        String it2 = element;
                        return it2;
                    }
                });
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
