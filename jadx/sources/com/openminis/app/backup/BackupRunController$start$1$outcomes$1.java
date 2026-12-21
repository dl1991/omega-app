package com.openminis.app.backup;

import android.content.Context;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: BackupRunController.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.backup.BackupRunController$start$1$outcomes$1", f = "BackupRunController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BackupRunController$start$1$outcomes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends BackupHistory.DestinationOutcome>>, Object> {
    final /* synthetic */ Context $app;
    final /* synthetic */ ThrottledWriter $historyWriter;
    final /* synthetic */ List<BackupHistory.LogEntry> $log;
    final /* synthetic */ BackupExporter.Summary $summary;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupRunController$start$1$outcomes$1(Context context, BackupExporter.Summary summary, ThrottledWriter throttledWriter, List<BackupHistory.LogEntry> list, Continuation<? super BackupRunController$start$1$outcomes$1> continuation) {
        super(2, continuation);
        this.$app = context;
        this.$summary = summary;
        this.$historyWriter = throttledWriter;
        this.$log = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BackupRunController$start$1$outcomes$1 backupRunController$start$1$outcomes$1 = new BackupRunController$start$1$outcomes$1(this.$app, this.$summary, this.$historyWriter, this.$log, continuation);
        backupRunController$start$1$outcomes$1.L$0 = obj;
        return backupRunController$start$1$outcomes$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends BackupHistory.DestinationOutcome>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<BackupHistory.DestinationOutcome>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<BackupHistory.DestinationOutcome>> continuation) {
        return ((BackupRunController$start$1$outcomes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                final Job job = (Job) $this$withContext.getCoroutineContext().get(Job.INSTANCE);
                BackupRunController backupRunController = BackupRunController.INSTANCE;
                Context context = this.$app;
                Intrinsics.checkNotNull(context);
                File packageFile = this.$summary.getPackageFile();
                String backupId = this.$summary.getBackupId();
                Function0 function0 = new Function0() { // from class: com.openminis.app.backup.BackupRunController$start$1$outcomes$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(BackupRunController$start$1$outcomes$1.invokeSuspend$lambda$0(job));
                    }
                };
                final ThrottledWriter throttledWriter = this.$historyWriter;
                final List<BackupHistory.LogEntry> list = this.$log;
                return backupRunController.deliverToDestinations(context, packageFile, backupId, function0, new Function2() { // from class: com.openminis.app.backup.BackupRunController$start$1$outcomes$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return BackupRunController$start$1$outcomes$1.invokeSuspend$lambda$1(throttledWriter, list, (String) obj2, ((Boolean) obj3).booleanValue());
                    }
                });
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(Job $job) {
        return ($job == null || $job.isActive()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(ThrottledWriter $historyWriter, List $log, String line, boolean z) {
        BackupRunController.start$progress($historyWriter, $log, line, z);
        return Unit.INSTANCE;
    }
}
