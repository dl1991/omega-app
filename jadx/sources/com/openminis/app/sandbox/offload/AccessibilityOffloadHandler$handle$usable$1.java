package com.openminis.app.sandbox.offload;

import com.openminis.app.accessibility.AccessibilityRecoveryManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AccessibilityOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.AccessibilityOffloadHandler$handle$usable$1", f = "AccessibilityOffloadHandler.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
final class AccessibilityOffloadHandler$handle$usable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ AccessibilityOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccessibilityOffloadHandler$handle$usable$1(AccessibilityOffloadHandler accessibilityOffloadHandler, Continuation<? super AccessibilityOffloadHandler$handle$usable$1> continuation) {
        super(2, continuation);
        this.this$0 = accessibilityOffloadHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccessibilityOffloadHandler$handle$usable$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((AccessibilityOffloadHandler$handle$usable$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objEnsureGrantOrPrompt = AccessibilityRecoveryManager.INSTANCE.ensureGrantOrPrompt(this.this$0.context, this);
                if (objEnsureGrantOrPrompt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objEnsureGrantOrPrompt;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
