package com.openminis.app.mibot.vault;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VaultOffloadHandler.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/mibot/vault/VaultSites$CheckinResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.vault.VaultOffloadHandler$checkin$r$1", f = "VaultOffloadHandler.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
final class VaultOffloadHandler$checkin$r$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VaultSites.CheckinResult>, Object> {
    final /* synthetic */ VaultEntry $e;
    int label;
    final /* synthetic */ VaultOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VaultOffloadHandler$checkin$r$1(VaultOffloadHandler vaultOffloadHandler, VaultEntry vaultEntry, Continuation<? super VaultOffloadHandler$checkin$r$1> continuation) {
        super(2, continuation);
        this.this$0 = vaultOffloadHandler;
        this.$e = vaultEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VaultOffloadHandler$checkin$r$1(this.this$0, this.$e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VaultSites.CheckinResult> continuation) {
        return ((VaultOffloadHandler$checkin$r$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objCheckin = VaultSites.INSTANCE.checkin(this.this$0.context, this.$e, "cli", this);
                return objCheckin == coroutine_suspended ? coroutine_suspended : objCheckin;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
