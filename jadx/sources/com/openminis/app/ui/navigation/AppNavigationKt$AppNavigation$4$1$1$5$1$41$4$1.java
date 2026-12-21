package com.openminis.app.ui.navigation;

import com.openminis.app.ui.settings.backup.BackupViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$4$1$1$5$1$41$4$1", f = "AppNavigation.kt", i = {}, l = {895}, m = "invokeSuspend", n = {}, s = {})
final class AppNavigationKt$AppNavigation$4$1$1$5$1$41$4$1 extends SuspendLambda implements Function1<Continuation<? super BackupViewModel.DeleteWithFilesResult>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ BackupViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigationKt$AppNavigation$4$1$1$5$1$41$4$1(BackupViewModel backupViewModel, String str, Continuation<? super AppNavigationKt$AppNavigation$4$1$1$5$1$41$4$1> continuation) {
        super(1, continuation);
        this.$vm = backupViewModel;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AppNavigationKt$AppNavigation$4$1$1$5$1$41$4$1(this.$vm, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BackupViewModel.DeleteWithFilesResult> continuation) {
        return ((AppNavigationKt$AppNavigation$4$1$1$5$1$41$4$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRemoveHistoryRecordWithFiles = this.$vm.removeHistoryRecordWithFiles(this.$id, this);
                return objRemoveHistoryRecordWithFiles == coroutine_suspended ? coroutine_suspended : objRemoveHistoryRecordWithFiles;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
