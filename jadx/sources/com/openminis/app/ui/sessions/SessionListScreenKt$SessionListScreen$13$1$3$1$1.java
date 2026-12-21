package com.openminis.app.ui.sessions;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.openminis.app.R;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.share.SessionExporter;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$3$1$1", f = "SessionListScreen.kt", i = {}, l = {1541}, m = "invokeSuspend", n = {}, s = {})
final class SessionListScreenKt$SessionListScreen$13$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChatRepository $chatRepository;
    final /* synthetic */ Context $context;
    final /* synthetic */ SessionExporter.Format $format;
    final /* synthetic */ MutableState<Pair<Integer, Integer>> $multiExportProgress$delegate;
    final /* synthetic */ MutableState<SessionExporter.Result> $multiExportResult$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ List<ChatSessionEntity> $targets;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionListScreenKt$SessionListScreen$13$1$3$1$1(Context context, List<ChatSessionEntity> list, ChatRepository chatRepository, SessionExporter.Format format, CoroutineScope coroutineScope, MutableState<Pair<Integer, Integer>> mutableState, MutableState<SessionExporter.Result> mutableState2, Continuation<? super SessionListScreenKt$SessionListScreen$13$1$3$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$targets = list;
        this.$chatRepository = chatRepository;
        this.$format = format;
        this.$scope = coroutineScope;
        this.$multiExportProgress$delegate = mutableState;
        this.$multiExportResult$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionListScreenKt$SessionListScreen$13$1$3$1$1(this.$context, this.$targets, this.$chatRepository, this.$format, this.$scope, this.$multiExportProgress$delegate, this.$multiExportResult$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10, types: [com.openminis.app.share.SessionExporter$Result] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    public final Object invokeSuspend(Object obj) {
        ?? r13;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure((Object) obj);
                        SessionExporter sessionExporter = SessionExporter.INSTANCE;
                        Context context = this.$context;
                        List<ChatSessionEntity> list = this.$targets;
                        ChatRepository chatRepository = this.$chatRepository;
                        SessionExporter.Format format = this.$format;
                        final CoroutineScope coroutineScope = this.$scope;
                        final MutableState<Pair<Integer, Integer>> mutableState = this.$multiExportProgress$delegate;
                        this.label = 1;
                        Object objExportToZip = sessionExporter.exportToZip(context, list, chatRepository, format, new Function2() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$13$1$3$1$1$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj2, Object obj3) {
                                return SessionListScreenKt$SessionListScreen$13$1$3$1$1.invokeSuspend$lambda$0(coroutineScope, mutableState, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                            }
                        }, (Continuation) this);
                        if (objExportToZip == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r13 = objExportToZip;
                        break;
                    case 1:
                        ResultKt.throwOnFailure((Object) obj);
                        r13 = obj;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    obj = (SessionExporter.Result) r13;
                    if (obj.getSessionCount() > 1) {
                        this.$multiExportResult$delegate.setValue(obj);
                    } else {
                        SessionListScreenKt.shareSessionExport(this.$context, obj);
                    }
                    SessionListScreenKt.SessionListScreen$lambda$82(this.$multiExportProgress$delegate, null);
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    obj = obj;
                    Toast.makeText(this.$context, this.$context.getString(R.string.export_progress_failed), 1).show();
                    SessionListScreenKt.SessionListScreen$lambda$82(this.$multiExportProgress$delegate, null);
                }
            } catch (Throwable th2) {
                SessionListScreenKt.SessionListScreen$lambda$82(this.$multiExportProgress$delegate, null);
                throw th2;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th3) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(CoroutineScope $scope, MutableState $multiExportProgress$delegate, int done, int total) {
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new SessionListScreenKt$SessionListScreen$13$1$3$1$1$result$1$1(done, total, $multiExportProgress$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
