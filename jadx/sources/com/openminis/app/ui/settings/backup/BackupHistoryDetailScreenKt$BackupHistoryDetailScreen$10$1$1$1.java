package com.openminis.app.ui.settings.backup;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableState;
import com.openminis.app.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: BackupHistoryDetailScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$10$1$1$1", f = "BackupHistoryDetailScreen.kt", i = {}, l = {StatusLine.HTTP_PERM_REDIRECT}, m = "invokeSuspend", n = {}, s = {})
final class BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$10$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super BackupViewModel.DeleteWithFilesResult>, Object> $action;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<List<String>> $deleteFailure$delegate;
    final /* synthetic */ MutableState<Boolean> $deletingFiles$delegate;
    final /* synthetic */ Function0<Unit> $onRemoved;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$10$1$1$1(Function1<? super Continuation<? super BackupViewModel.DeleteWithFilesResult>, ? extends Object> function1, Context context, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<List<String>> mutableState2, Continuation<? super BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$10$1$1$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$context = context;
        this.$onRemoved = function0;
        this.$deletingFiles$delegate = mutableState;
        this.$deleteFailure$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$10$1$1$1(this.$action, this.$context, this.$onRemoved, this.$deletingFiles$delegate, this.$deleteFailure$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackupHistoryDetailScreenKt$BackupHistoryDetailScreen$10$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Function1<Continuation<? super BackupViewModel.DeleteWithFilesResult>, Object> function1 = this.$action;
                this.label = 1;
                Object objInvoke = function1.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objInvoke;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BackupViewModel.DeleteWithFilesResult result = (BackupViewModel.DeleteWithFilesResult) $result;
        BackupHistoryDetailScreenKt.BackupHistoryDetailScreen$lambda$15(this.$deletingFiles$delegate, false);
        if (result instanceof BackupViewModel.DeleteWithFilesResult.Success) {
            Context context = this.$context;
            Context context2 = this.$context;
            if (((BackupViewModel.DeleteWithFilesResult.Success) result).getDestinations() > 0) {
                i = R.string.backup_delete_files_success;
            } else {
                i = R.string.backup_delete_files_success_none;
            }
            Toast.makeText(context, context2.getString(i), 1).show();
            this.$onRemoved.invoke();
        } else {
            if (!(result instanceof BackupViewModel.DeleteWithFilesResult.Failed)) {
                throw new NoWhenBranchMatchedException();
            }
            this.$deleteFailure$delegate.setValue(((BackupViewModel.DeleteWithFilesResult.Failed) result).getFailures());
        }
        return Unit.INSTANCE;
    }
}
