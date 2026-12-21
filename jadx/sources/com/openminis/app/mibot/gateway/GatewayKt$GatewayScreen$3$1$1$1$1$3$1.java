package com.openminis.app.mibot.gateway;

import android.content.Context;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Gateway.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.gateway.GatewayKt$GatewayScreen$3$1$1$1$1$3$1", f = "Gateway.kt", i = {}, l = {404}, m = "invokeSuspend", n = {}, s = {})
final class GatewayKt$GatewayScreen$3$1$1$1$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ ProviderInstance $inst;
    final /* synthetic */ ProviderRepository $repo;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GatewayKt$GatewayScreen$3$1$1$1$1$3$1(Context context, ProviderRepository providerRepository, ProviderInstance providerInstance, Continuation<? super GatewayKt$GatewayScreen$3$1$1$1$1$3$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$repo = providerRepository;
        this.$inst = providerInstance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GatewayKt$GatewayScreen$3$1$1$1$1$3$1 gatewayKt$GatewayScreen$3$1$1$1$1$3$1 = new GatewayKt$GatewayScreen$3$1$1$1$1$3$1(this.$ctx, this.$repo, this.$inst, continuation);
        gatewayKt$GatewayScreen$3$1$1$1$1$3$1.L$0 = obj;
        return gatewayKt$GatewayScreen$3$1$1$1$1$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GatewayKt$GatewayScreen$3$1$1$1$1$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Context context = this.$ctx;
                    ProviderRepository providerRepository = this.$repo;
                    ProviderInstance providerInstance = this.$inst;
                    Result.Companion companion = Result.INSTANCE;
                    GatewayProbe gatewayProbe = GatewayProbe.INSTANCE;
                    this.label = 1;
                    Object objRepair = gatewayProbe.repair(context, providerRepository, providerInstance, this);
                    if (objRepair == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRepair;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Boxing.boxBoolean(((Boolean) $result).booleanValue());
                Result.m13175constructorimpl($result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return Unit.INSTANCE;
    }
}
