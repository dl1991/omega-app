package com.openminis.app.mibot.vault;

import android.content.Context;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VaultOffloadHandler.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.vault.VaultOffloadHandler$use$refusal$1", f = "VaultOffloadHandler.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
final class VaultOffloadHandler$use$refusal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $command;
    final /* synthetic */ VaultEntry $e;
    final /* synthetic */ String $purpose;
    int label;
    final /* synthetic */ VaultOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VaultOffloadHandler$use$refusal$1(VaultOffloadHandler vaultOffloadHandler, VaultEntry vaultEntry, String str, String str2, Continuation<? super VaultOffloadHandler$use$refusal$1> continuation) {
        super(2, continuation);
        this.this$0 = vaultOffloadHandler;
        this.$e = vaultEntry;
        this.$purpose = str;
        this.$command = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VaultOffloadHandler$use$refusal$1(this.this$0, this.$e, this.$purpose, this.$command, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((VaultOffloadHandler$use$refusal$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                VaultBroker vaultBroker = VaultBroker.INSTANCE;
                Context context = this.this$0.context;
                VaultEntry vaultEntry = this.$e;
                String str = this.$purpose;
                VaultBroker vaultBroker2 = VaultBroker.INSTANCE;
                String str2 = this.$purpose;
                String str3 = this.$command;
                this.label = 1;
                Object objAuthorize = vaultBroker.authorize(context, vaultEntry, "cli", str, vaultBroker2.isHighRisk(str2 + StringUtils.SPACE + str3), this);
                return objAuthorize == coroutine_suspended ? coroutine_suspended : objAuthorize;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
