package com.openminis.app.backup;

import android.content.Context;
import com.openminis.app.data.db.AppDatabase;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BackupRunController.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/backup/BackupExporter$Summary;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.backup.BackupRunController$start$1$summary$1", f = "BackupRunController.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
final class BackupRunController$start$1$summary$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BackupExporter.Summary>, Object> {
    final /* synthetic */ Context $app;
    final /* synthetic */ Set<BackupCategory> $cats;
    final /* synthetic */ ThrottledWriter $historyWriter;
    final /* synthetic */ List<BackupHistory.LogEntry> $log;
    final /* synthetic */ BackupRunController.Request $request;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BackupRunController$start$1$summary$1(Context context, Set<? extends BackupCategory> set, BackupRunController.Request request, ThrottledWriter throttledWriter, List<BackupHistory.LogEntry> list, Continuation<? super BackupRunController$start$1$summary$1> continuation) {
        super(2, continuation);
        this.$app = context;
        this.$cats = set;
        this.$request = request;
        this.$historyWriter = throttledWriter;
        this.$log = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupRunController$start$1$summary$1(this.$app, this.$cats, this.$request, this.$historyWriter, this.$log, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BackupExporter.Summary> continuation) {
        return ((BackupRunController$start$1$summary$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Context context = this.$app;
                Intrinsics.checkNotNull(context);
                AppDatabase.Companion companion = AppDatabase.INSTANCE;
                Context context2 = this.$app;
                Intrinsics.checkNotNull(context2);
                BackupExporter backupExporter = new BackupExporter(context, companion.getInstance(context2));
                BackupExporter.Options options = new BackupExporter.Options(this.$cats, this.$request.getMaxFileBytes(), true, this.$request.getPassphrase(), 0L, 16, null);
                final ThrottledWriter throttledWriter = this.$historyWriter;
                final List<BackupHistory.LogEntry> list = this.$log;
                this.label = 1;
                Object objExport = backupExporter.export(options, new Function1() { // from class: com.openminis.app.backup.BackupRunController$start$1$summary$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackupRunController$start$1$summary$1.invokeSuspend$lambda$0(throttledWriter, list, (String) obj);
                    }
                }, this);
                if (objExport == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objExport;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(ThrottledWriter $historyWriter, List $log, String line) {
        BackupRunController.start$progress$default($historyWriter, $log, line, false, 8, null);
        return Unit.INSTANCE;
    }
}
