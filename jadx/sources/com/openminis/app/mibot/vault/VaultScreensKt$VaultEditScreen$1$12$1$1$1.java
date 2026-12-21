package com.openminis.app.mibot.vault;

import android.content.Context;
import android.widget.Toast;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VaultScreens.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$12$1$1$1", f = "VaultScreens.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
final class VaultScreensKt$VaultEditScreen$1$12$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ VaultEntry $e;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VaultScreensKt$VaultEditScreen$1$12$1$1$1(Context context, VaultEntry vaultEntry, Continuation<? super VaultScreensKt$VaultEditScreen$1$12$1$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$e = vaultEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VaultScreensKt$VaultEditScreen$1$12$1$1$1(this.$ctx, this.$e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VaultScreensKt$VaultEditScreen$1$12$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRefreshStatus = VaultSites.INSTANCE.refreshStatus(this.$ctx, this.$e, "user", this);
                if (objRefreshStatus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRefreshStatus;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String r = (String) $result;
        Toast.makeText(this.$ctx, r, 0).show();
        return Unit.INSTANCE;
    }
}
