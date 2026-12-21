package com.openminis.app.offload;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OffloadPermissionManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/offload/OffloadPermissionManager$AndroidPermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.offload.OffloadPermissionManager$requestAndroidPermission$timed$1", f = "OffloadPermissionManager.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {})
final class OffloadPermissionManager$requestAndroidPermission$timed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult>, Object> {
    final /* synthetic */ List<String> $permissions;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OffloadPermissionManager$requestAndroidPermission$timed$1(List<String> list, Continuation<? super OffloadPermissionManager$requestAndroidPermission$timed$1> continuation) {
        super(2, continuation);
        this.$permissions = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OffloadPermissionManager$requestAndroidPermission$timed$1(this.$permissions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OffloadPermissionManager.AndroidPermissionResult> continuation) {
        return ((OffloadPermissionManager$requestAndroidPermission$timed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                List<String> list = this.$permissions;
                this.L$0 = list;
                this.label = 1;
                OffloadPermissionManager$requestAndroidPermission$timed$1 uCont$iv = this;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                CancellableContinuationImpl cont = cancellable$iv;
                OffloadPermissionManager offloadPermissionManager = OffloadPermissionManager.INSTANCE;
                OffloadPermissionManager.androidPermissionContinuation = cont;
                OffloadPermissionManager._pendingAndroidPermission.setValue(new OffloadPermissionManager.AndroidPermissionRequest(list));
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.offload.OffloadPermissionManager$requestAndroidPermission$timed$1$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        OffloadPermissionManager._pendingAndroidPermission.setValue(null);
                        OffloadPermissionManager offloadPermissionManager2 = OffloadPermissionManager.INSTANCE;
                        OffloadPermissionManager.androidPermissionContinuation = null;
                    }
                });
                Object result = cancellable$iv.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return result;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
