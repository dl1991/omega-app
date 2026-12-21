package com.openminis.app.browser;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: BrowserTabPool.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/BrowserActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.browser.BrowserTabPool$runAcquiredAction$outcome$2", f = "BrowserTabPool.kt", i = {}, l = {886}, m = "invokeSuspend", n = {}, s = {})
final class BrowserTabPool$runAcquiredAction$outcome$2 extends SuspendLambda implements Function1<Continuation<? super BrowserActionResult>, Object> {
    final /* synthetic */ BrowserActionInput $input;
    final /* synthetic */ BrowserTabPool.Tab $tab;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserTabPool$runAcquiredAction$outcome$2(BrowserTabPool.Tab tab, BrowserActionInput browserActionInput, Continuation<? super BrowserTabPool$runAcquiredAction$outcome$2> continuation) {
        super(1, continuation);
        this.$tab = tab;
        this.$input = browserActionInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BrowserTabPool$runAcquiredAction$outcome$2(this.$tab, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BrowserActionResult> continuation) {
        return ((BrowserTabPool$runAcquiredAction$outcome$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objExecute = this.$tab.getManager().execute(this.$input, this);
                return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
