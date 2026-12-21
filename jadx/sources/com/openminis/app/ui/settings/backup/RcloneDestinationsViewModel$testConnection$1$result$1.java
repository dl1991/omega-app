package com.openminis.app.ui.settings.backup;

import com.openminis.app.backup.remote.RcloneBrowser;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lcom/openminis/app/backup/remote/RcloneBrowser$Entry;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$testConnection$1$result$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RcloneDestinationsViewModel$testConnection$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends RcloneBrowser.Entry>>>, Object> {
    final /* synthetic */ RcloneRemoteStore.Remote $r;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RcloneDestinationsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RcloneDestinationsViewModel$testConnection$1$result$1(RcloneDestinationsViewModel rcloneDestinationsViewModel, RcloneRemoteStore.Remote remote, Continuation<? super RcloneDestinationsViewModel$testConnection$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = rcloneDestinationsViewModel;
        this.$r = remote;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RcloneDestinationsViewModel$testConnection$1$result$1 rcloneDestinationsViewModel$testConnection$1$result$1 = new RcloneDestinationsViewModel$testConnection$1$result$1(this.this$0, this.$r, continuation);
        rcloneDestinationsViewModel$testConnection$1$result$1.L$0 = obj;
        return rcloneDestinationsViewModel$testConnection$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends RcloneBrowser.Entry>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<? extends List<RcloneBrowser.Entry>>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<RcloneBrowser.Entry>>> continuation) {
        return ((RcloneDestinationsViewModel$testConnection$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM13175constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                RcloneDestinationsViewModel rcloneDestinationsViewModel = this.this$0;
                RcloneRemoteStore.Remote remote = this.$r;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    rcloneDestinationsViewModel.store.syncToRclone();
                    objM13175constructorimpl = Result.m13175constructorimpl(RcloneBrowser.INSTANCE.listDirectories(remote, remote.getListRoot()));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m13174boximpl(objM13175constructorimpl);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
