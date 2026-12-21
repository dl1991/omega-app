package com.openminis.app.ui.quota;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.openminis.app.quota.QuotaRefreshResult;
import com.openminis.app.quota.QuotaStore;
import com.openminis.app.sandbox.ContainerDns;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProviderQuotaSection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.quota.ProviderQuotaSectionKt$QuotaDetailSheet$refresh$1", f = "ProviderQuotaSection.kt", i = {}, l = {335}, m = "invokeSuspend", n = {}, s = {})
final class ProviderQuotaSectionKt$QuotaDetailSheet$refresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $blockedMessage$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $instanceId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderQuotaSectionKt$QuotaDetailSheet$refresh$1(String str, Context context, MutableState<String> mutableState, Continuation<? super ProviderQuotaSectionKt$QuotaDetailSheet$refresh$1> continuation) {
        super(2, continuation);
        this.$instanceId = str;
        this.$context = context;
        this.$blockedMessage$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProviderQuotaSectionKt$QuotaDetailSheet$refresh$1(this.$instanceId, this.$context, this.$blockedMessage$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objRefresh$default = QuotaStore.refresh$default(QuotaStore.INSTANCE, this.$instanceId, true, "detailSheet", false, (Continuation) this, 8, (Object) null);
                if (objRefresh$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objRefresh$default;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        QuotaRefreshResult r = (QuotaRefreshResult) $result;
        this.$blockedMessage$delegate.setValue(QuotaText.INSTANCE.blocked(this.$context, r));
        return Unit.INSTANCE;
    }
}
