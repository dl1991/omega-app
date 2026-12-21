package com.openminis.app.ui.settings.backup;

import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BackupViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemoteEntry;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$browseDestination$1$entries$1", f = "BackupViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BackupViewModel$browseDestination$1$entries$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RcloneChunkedUpload.RemoteEntry>>, Object> {
    final /* synthetic */ String $path;
    final /* synthetic */ RcloneRemoteStore.Remote $remote;
    int label;
    final /* synthetic */ BackupViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupViewModel$browseDestination$1$entries$1(BackupViewModel backupViewModel, RcloneRemoteStore.Remote remote, String str, Continuation<? super BackupViewModel$browseDestination$1$entries$1> continuation) {
        super(2, continuation);
        this.this$0 = backupViewModel;
        this.$remote = remote;
        this.$path = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupViewModel$browseDestination$1$entries$1(this.this$0, this.$remote, this.$path, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RcloneChunkedUpload.RemoteEntry>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<RcloneChunkedUpload.RemoteEntry>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<RcloneChunkedUpload.RemoteEntry>> continuation) {
        return ((BackupViewModel$browseDestination$1$entries$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                RcloneRemoteStore store = new RcloneRemoteStore(this.this$0.getApplication());
                store.syncToRclone();
                return new RcloneChunkedUpload(this.this$0.getApplication()).listDirectory(this.$remote, this.$path);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
