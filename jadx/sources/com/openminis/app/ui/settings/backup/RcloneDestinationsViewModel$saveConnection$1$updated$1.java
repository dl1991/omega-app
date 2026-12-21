package com.openminis.app.ui.settings.backup;

import com.openminis.app.backup.remote.RcloneRemoteStore;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$saveConnection$1$updated$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RcloneDestinationsViewModel$saveConnection$1$updated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RcloneRemoteStore.Remote>, Object> {
    final /* synthetic */ boolean $allowInsecureTLS;
    final /* synthetic */ String $name;
    final /* synthetic */ RcloneRemoteStore.SecretEdit $secret;
    final /* synthetic */ Map<String, String> $values;
    int label;
    final /* synthetic */ RcloneDestinationsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RcloneDestinationsViewModel$saveConnection$1$updated$1(RcloneDestinationsViewModel rcloneDestinationsViewModel, String str, Map<String, String> map, RcloneRemoteStore.SecretEdit secretEdit, boolean z, Continuation<? super RcloneDestinationsViewModel$saveConnection$1$updated$1> continuation) {
        super(2, continuation);
        this.this$0 = rcloneDestinationsViewModel;
        this.$name = str;
        this.$values = map;
        this.$secret = secretEdit;
        this.$allowInsecureTLS = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RcloneDestinationsViewModel$saveConnection$1$updated$1(this.this$0, this.$name, this.$values, this.$secret, this.$allowInsecureTLS, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RcloneRemoteStore.Remote> continuation) {
        return ((RcloneDestinationsViewModel$saveConnection$1$updated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws RcloneRemoteStore.StoreException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                RcloneRemoteStore rcloneRemoteStore = this.this$0.store;
                String str = this.$name;
                Map<String, String> map = this.$values;
                RcloneRemoteStore.SecretEdit secretEdit = this.$secret;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$allowInsecureTLS);
                final RcloneDestinationsViewModel rcloneDestinationsViewModel = this.this$0;
                RcloneRemoteStore.Remote r = rcloneRemoteStore.update(str, (122 & 2) != 0 ? null : null, (122 & 4) != 0 ? null : null, (122 & 8) != 0 ? null : map, (122 & 16) != 0 ? RcloneRemoteStore.SecretEdit.Keep.INSTANCE : secretEdit, (122 & 32) != 0 ? null : boolBoxBoolean, (122 & 64) == 0 ? new Function2() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$saveConnection$1$updated$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return RcloneDestinationsViewModel$saveConnection$1$updated$1.invokeSuspend$lambda$0(rcloneDestinationsViewModel, (RcloneRemoteStore.Remote) obj2, (String) obj3);
                    }
                } : null);
                this.this$0.store.syncToRclone();
                return r;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(RcloneDestinationsViewModel this$0, RcloneRemoteStore.Remote candidate, String candidateSecret) throws RcloneDestinationsViewModel.ProbeFailed {
        try {
            this$0.store.probeConnection(candidate, candidateSecret);
            return Unit.INSTANCE;
        } catch (Exception e) {
            throw new RcloneDestinationsViewModel.ProbeFailed(e);
        }
    }
}
