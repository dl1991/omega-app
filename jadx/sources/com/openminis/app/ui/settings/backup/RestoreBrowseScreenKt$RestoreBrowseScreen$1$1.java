package com.openminis.app.ui.settings.backup;

import com.openminis.app.backup.remote.RcloneRemoteStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RestoreBrowseScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$RestoreBrowseScreen$1$1", f = "RestoreBrowseScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RestoreBrowseScreenKt$RestoreBrowseScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RcloneRemoteStore.Remote $remote;
    final /* synthetic */ BackupViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RestoreBrowseScreenKt$RestoreBrowseScreen$1$1(BackupViewModel backupViewModel, RcloneRemoteStore.Remote remote, Continuation<? super RestoreBrowseScreenKt$RestoreBrowseScreen$1$1> continuation) {
        super(2, continuation);
        this.$vm = backupViewModel;
        this.$remote = remote;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RestoreBrowseScreenKt$RestoreBrowseScreen$1$1(this.$vm, this.$remote, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RestoreBrowseScreenKt$RestoreBrowseScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                BackupViewModel.browseDestination$default(this.$vm, this.$remote, null, 2, null);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
