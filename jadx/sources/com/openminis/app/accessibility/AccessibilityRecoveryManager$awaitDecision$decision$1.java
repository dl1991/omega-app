package com.openminis.app.accessibility;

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

/* JADX INFO: compiled from: AccessibilityRecoveryManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/accessibility/AccessibilityRecoveryManager$Decision;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.accessibility.AccessibilityRecoveryManager$awaitDecision$decision$1", f = "AccessibilityRecoveryManager.kt", i = {}, l = {358}, m = "invokeSuspend", n = {}, s = {})
final class AccessibilityRecoveryManager$awaitDecision$decision$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AccessibilityRecoveryManager.Decision>, Object> {
    final /* synthetic */ AccessibilityRecoveryManager.RepairPrompt $prompt;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccessibilityRecoveryManager$awaitDecision$decision$1(AccessibilityRecoveryManager.RepairPrompt repairPrompt, Continuation<? super AccessibilityRecoveryManager$awaitDecision$decision$1> continuation) {
        super(2, continuation);
        this.$prompt = repairPrompt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccessibilityRecoveryManager$awaitDecision$decision$1(this.$prompt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AccessibilityRecoveryManager.Decision> continuation) {
        return ((AccessibilityRecoveryManager$awaitDecision$decision$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AccessibilityRecoveryManager.RepairPrompt repairPrompt = this.$prompt;
                this.L$0 = repairPrompt;
                this.label = 1;
                AccessibilityRecoveryManager$awaitDecision$decision$1 uCont$iv = this;
                CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                cancellable$iv.initCancellability();
                CancellableContinuationImpl cont = cancellable$iv;
                AccessibilityRecoveryManager accessibilityRecoveryManager = AccessibilityRecoveryManager.INSTANCE;
                AccessibilityRecoveryManager.continuation = cont;
                AccessibilityRecoveryManager._pendingPrompt.setValue(repairPrompt);
                cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.accessibility.AccessibilityRecoveryManager$awaitDecision$decision$1$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable it) {
                        AccessibilityRecoveryManager._pendingPrompt.setValue(null);
                        AccessibilityRecoveryManager accessibilityRecoveryManager2 = AccessibilityRecoveryManager.INSTANCE;
                        AccessibilityRecoveryManager.continuation = null;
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
