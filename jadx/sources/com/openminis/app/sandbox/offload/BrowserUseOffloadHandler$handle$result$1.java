package com.openminis.app.sandbox.offload;

import com.openminis.app.browser.BrowserActionInput;
import com.openminis.app.browser.BrowserActionResult;
import com.openminis.app.browser.BrowserTabPool;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: BrowserUseOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/BrowserActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.BrowserUseOffloadHandler$handle$result$1", f = "BrowserUseOffloadHandler.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
final class BrowserUseOffloadHandler$handle$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BrowserActionResult>, Object> {
    final /* synthetic */ BrowserActionInput $input;
    final /* synthetic */ BrowserTabPool $pool;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserUseOffloadHandler$handle$result$1(BrowserTabPool browserTabPool, BrowserActionInput browserActionInput, Continuation<? super BrowserUseOffloadHandler$handle$result$1> continuation) {
        super(2, continuation);
        this.$pool = browserTabPool;
        this.$input = browserActionInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserUseOffloadHandler$handle$result$1(this.$pool, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BrowserActionResult> continuation) {
        return ((BrowserUseOffloadHandler$handle$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.BrowserUseOffloadHandler$handle$result$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserUseOffloadHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/BrowserActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.offload.BrowserUseOffloadHandler$handle$result$1$1", f = "BrowserUseOffloadHandler.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BrowserActionResult>, Object> {
        final /* synthetic */ BrowserActionInput $input;
        final /* synthetic */ BrowserTabPool $pool;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BrowserTabPool browserTabPool, BrowserActionInput browserActionInput, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pool = browserTabPool;
            this.$input = browserActionInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pool, this.$input, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BrowserActionResult> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objExecute$default = BrowserTabPool.execute$default(this.$pool, this.$input, true, null, this, 4, null);
                    if (objExecute$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objExecute$default;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objWithTimeout = TimeoutKt.withTimeout(90000L, new AnonymousClass1(this.$pool, this.$input, null), this);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithTimeout;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
