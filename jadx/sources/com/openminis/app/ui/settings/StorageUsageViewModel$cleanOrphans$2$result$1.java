package com.openminis.app.ui.settings;

import com.openminis.app.data.session.OrphanedSessionFiles;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StorageUsageViewModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/session/OrphanedSessionFiles$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.StorageUsageViewModel$cleanOrphans$2$result$1", f = "StorageUsageViewModel.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {})
final class StorageUsageViewModel$cleanOrphans$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OrphanedSessionFiles.Result>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ StorageUsageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StorageUsageViewModel$cleanOrphans$2$result$1(StorageUsageViewModel storageUsageViewModel, Continuation<? super StorageUsageViewModel$cleanOrphans$2$result$1> continuation) {
        super(2, continuation);
        this.this$0 = storageUsageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StorageUsageViewModel$cleanOrphans$2$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OrphanedSessionFiles.Result> continuation) {
        return ((StorageUsageViewModel$cleanOrphans$2$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        OrphanedSessionFiles orphanedSessionFiles;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                orphanedSessionFiles = this.this$0.orphans;
                this.L$0 = orphanedSessionFiles;
                this.label = 1;
                Object objScanOrphans = this.this$0.scanOrphans(this);
                if (objScanOrphans == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objScanOrphans;
                break;
            case 1:
                OrphanedSessionFiles orphanedSessionFiles2 = (OrphanedSessionFiles) this.L$0;
                ResultKt.throwOnFailure($result);
                orphanedSessionFiles = orphanedSessionFiles2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return orphanedSessionFiles.delete((OrphanedSessionFiles.Scan) $result);
    }
}
