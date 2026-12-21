package com.openminis.app.ui.settings.backup;

import com.openminis.app.backup.BackupCategory;
import com.openminis.app.backup.BackupImporter;
import java.io.File;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BackupViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/backup/BackupImporter$Report;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$startRestore$1$report$1", f = "BackupViewModel.kt", i = {}, l = {835}, m = "invokeSuspend", n = {}, s = {})
final class BackupViewModel$startRestore$1$report$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BackupImporter.Report>, Object> {
    final /* synthetic */ Set<BackupCategory> $cats;
    final /* synthetic */ String $passphrase;
    final /* synthetic */ BackupViewModel.PendingRestore $pending;
    int label;
    final /* synthetic */ BackupViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BackupViewModel$startRestore$1$report$1(BackupViewModel backupViewModel, BackupViewModel.PendingRestore pendingRestore, Set<? extends BackupCategory> set, String str, Continuation<? super BackupViewModel$startRestore$1$report$1> continuation) {
        super(2, continuation);
        this.this$0 = backupViewModel;
        this.$pending = pendingRestore;
        this.$cats = set;
        this.$passphrase = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupViewModel$startRestore$1$report$1(this.this$0, this.$pending, this.$cats, this.$passphrase, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BackupImporter.Report> continuation) {
        return ((BackupViewModel$startRestore$1$report$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                BackupImporter backupImporter = new BackupImporter(this.this$0.getApplication(), this.this$0.getDb());
                File extractedRoot = this.$pending.getExtractedRoot();
                BackupImporter.Options options = new BackupImporter.Options(this.$cats, false, this.$passphrase, 2, null);
                final BackupViewModel backupViewModel = this.this$0;
                Function1<? super String, Unit> function1 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupViewModel$startRestore$1$report$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackupViewModel$startRestore$1$report$1.invokeSuspend$lambda$0(backupViewModel, (String) obj);
                    }
                };
                final BackupViewModel backupViewModel2 = this.this$0;
                this.label = 1;
                Object objM9486import = backupImporter.m9486import(extractedRoot, options, function1, new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupViewModel$startRestore$1$report$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackupViewModel$startRestore$1$report$1.invokeSuspend$lambda$1(backupViewModel2, (BackupImporter.Progress) obj);
                    }
                }, this);
                if (objM9486import == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objM9486import;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(BackupViewModel this$0, String line) {
        this$0._statusText.setValue(line);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(BackupViewModel this$0, BackupImporter.Progress p) {
        this$0._restoreProgress.setValue(p);
        this$0._restoreEtaSeconds.setValue(this$0.restoreEta.update(p.getCategoryKey(), p.getDone(), p.getTotal()));
        return Unit.INSTANCE;
    }
}
