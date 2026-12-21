package com.openminis.app.ui.settings.backup;

import com.openminis.app.backup.BackupHistory;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$rename$1$updated$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RcloneDestinationsViewModel$rename$1$updated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RcloneRemoteStore.Remote>, Object> {
    final /* synthetic */ String $name;
    final /* synthetic */ String $newName;
    int label;
    final /* synthetic */ RcloneDestinationsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RcloneDestinationsViewModel$rename$1$updated$1(RcloneDestinationsViewModel rcloneDestinationsViewModel, String str, String str2, Continuation<? super RcloneDestinationsViewModel$rename$1$updated$1> continuation) {
        super(2, continuation);
        this.this$0 = rcloneDestinationsViewModel;
        this.$name = str;
        this.$newName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RcloneDestinationsViewModel$rename$1$updated$1(this.this$0, this.$name, this.$newName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RcloneRemoteStore.Remote> continuation) {
        return ((RcloneDestinationsViewModel$rename$1$updated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws RcloneRemoteStore.StoreException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                RcloneRemoteStore.Remote r = this.this$0.store.update(this.$name, (122 & 2) != 0 ? null : this.$newName, (122 & 4) != 0 ? null : null, (122 & 8) != 0 ? null : null, (122 & 16) != 0 ? RcloneRemoteStore.SecretEdit.Keep.INSTANCE : null, (122 & 32) != 0 ? null : null, (122 & 64) == 0 ? null : null);
                if (!Intrinsics.areEqual(r.getName(), this.$name)) {
                    BackupHistory.INSTANCE.get(this.this$0.getApplication()).renameDestination(this.$name, r.getName());
                    if (!RcloneRemoteStore.INSTANCE.isLocalFolder(r.getBackend())) {
                        this.this$0.store.dropRcloneSection(this.$name);
                        this.this$0.store.syncToRclone();
                    }
                }
                return r;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
