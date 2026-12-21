package com.openminis.app.ui.settings;

import android.content.Context;
import android.content.res.Resources;
import android.text.format.Formatter;
import android.widget.Toast;
import androidx.compose.runtime.State;
import com.openminis.app.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StorageManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$4$1", f = "StorageManagementScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StorageManagementScreenKt$StorageManagementScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ State<StorageUsageViewModel.BatchResult> $result$delegate;
    final /* synthetic */ StorageUsageViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    StorageManagementScreenKt$StorageManagementScreen$4$1(Context context, StorageUsageViewModel storageUsageViewModel, State<? extends StorageUsageViewModel.BatchResult> state, Continuation<? super StorageManagementScreenKt$StorageManagementScreen$4$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$vm = storageUsageViewModel;
        this.$result$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StorageManagementScreenKt$StorageManagementScreen$4$1(this.$context, this.$vm, this.$result$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StorageManagementScreenKt$StorageManagementScreen$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String quantityString;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                StorageUsageViewModel.BatchResult r = StorageManagementScreenKt.StorageManagementScreen$lambda$8(this.$result$delegate);
                if (r == null) {
                    return Unit.INSTANCE;
                }
                Resources resources = this.$context.getResources();
                if (r instanceof StorageUsageViewModel.BatchResult.Cleared) {
                    quantityString = resources.getQuantityString(R.plurals.storage_batch_clear_result, ((StorageUsageViewModel.BatchResult.Cleared) r).getSessions(), Boxing.boxInt(((StorageUsageViewModel.BatchResult.Cleared) r).getSessions()), Formatter.formatFileSize(this.$context, ((StorageUsageViewModel.BatchResult.Cleared) r).getFreed()));
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    if (!((StorageUsageViewModel.BatchResult.Cleared) r).getFailedPaths().isEmpty()) {
                        quantityString = quantityString + StringUtils.LF + this.$context.getString(R.string.storage_clear_partial_failure, Boxing.boxInt(((StorageUsageViewModel.BatchResult.Cleared) r).getFailedPaths().size()), CollectionsKt.first((List) ((StorageUsageViewModel.BatchResult.Cleared) r).getFailedPaths()));
                    }
                } else {
                    if (!(r instanceof StorageUsageViewModel.BatchResult.Deleted)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    quantityString = resources.getQuantityString(R.plurals.storage_batch_delete_result, ((StorageUsageViewModel.BatchResult.Deleted) r).getSessions(), Boxing.boxInt(((StorageUsageViewModel.BatchResult.Deleted) r).getSessions()), Formatter.formatFileSize(this.$context, ((StorageUsageViewModel.BatchResult.Deleted) r).getFreed()));
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                }
                String message = quantityString;
                Toast.makeText(this.$context, message, 1).show();
                this.$vm.consumeResult();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
