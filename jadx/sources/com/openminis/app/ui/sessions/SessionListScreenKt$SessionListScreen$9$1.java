package com.openminis.app.ui.sessions;

import androidx.compose.runtime.State;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.sandbox.ContainerDns;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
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
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$9$1", f = "SessionListScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SessionListScreenKt$SessionListScreen$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Map<String, Integer>> $folderPages$delegate;
    final /* synthetic */ Pair<List<FolderGroupBlock>, List<ChatSessionEntity>> $folderPartition;
    final /* synthetic */ boolean $searchResultsActive;
    final /* synthetic */ SessionListViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SessionListScreenKt$SessionListScreen$9$1(boolean z, Pair<? extends List<FolderGroupBlock>, ? extends List<ChatSessionEntity>> pair, SessionListViewModel sessionListViewModel, State<? extends Map<String, Integer>> state, Continuation<? super SessionListScreenKt$SessionListScreen$9$1> continuation) {
        super(2, continuation);
        this.$searchResultsActive = z;
        this.$folderPartition = pair;
        this.$viewModel = sessionListViewModel;
        this.$folderPages$delegate = state;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionListScreenKt$SessionListScreen$9$1(this.$searchResultsActive, this.$folderPartition, this.$viewModel, this.$folderPages$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (this.$searchResultsActive) {
                    return Unit.INSTANCE;
                }
                for (FolderGroupBlock b : (List) this.$folderPartition.getFirst()) {
                    if (!b.isCollapsed()) {
                        int pagesShown = b.getPagesShown();
                        Integer num = (Integer) SessionListScreenKt.SessionListScreen$lambda$112(this.$folderPages$delegate).get(b.getFolder().getId());
                        if (pagesShown > (num != null ? num.intValue() : 1)) {
                            this.$viewModel.keepFolderPages(b.getFolder().getId(), b.getPagesShown());
                        }
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
