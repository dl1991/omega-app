package com.openminis.app.mibot.vault;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.openminis.app.data.db.FolderEntity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VaultScreens.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.vault.VaultScreensKt$VaultEditScreen$1$12$2$1$1", f = "VaultScreens.kt", i = {0}, l = {220}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class VaultScreensKt$VaultEditScreen$1$12$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ VaultEntry $e;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VaultScreensKt$VaultEditScreen$1$12$2$1$1(Context context, VaultEntry vaultEntry, Continuation<? super VaultScreensKt$VaultEditScreen$1$12$2$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$e = vaultEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VaultScreensKt$VaultEditScreen$1$12$2$1$1 vaultScreensKt$VaultEditScreen$1$12$2$1$1 = new VaultScreensKt$VaultEditScreen$1$12$2$1$1(this.$ctx, this.$e, continuation);
        vaultScreensKt$VaultEditScreen$1$12$2$1$1.L$0 = obj;
        return vaultScreensKt$VaultEditScreen$1$12$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VaultScreensKt$VaultEditScreen$1$12$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                this.L$0 = $this$launch;
                this.label = 1;
                Object objCheckin = VaultSites.INSTANCE.checkin(this.$ctx, this.$e, "user", this);
                if (objCheckin == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objCheckin;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        VaultSites.CheckinResult r = (VaultSites.CheckinResult) $result;
        Toast.makeText(this.$ctx, r.getMessage(), 0).show();
        if (Intrinsics.areEqual(r.getState(), FolderEntity.ORIGIN_MANUAL) && r.getUrl() != null) {
            Context context = this.$ctx;
            try {
                Result.Companion companion = Result.INSTANCE;
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(r.getUrl())).addFlags(268435456));
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }
}
