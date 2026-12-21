package com.openminis.app.browser;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserUseManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager$screenshot$bitmap$1", f = "BrowserUseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BrowserUseManager$screenshot$bitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.IntRef $savedH;
    final /* synthetic */ Ref.IntRef $savedW;
    int label;
    final /* synthetic */ BrowserUseManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserUseManager$screenshot$bitmap$1(BrowserUseManager browserUseManager, Ref.IntRef intRef, Ref.IntRef intRef2, Continuation<? super BrowserUseManager$screenshot$bitmap$1> continuation) {
        super(2, continuation);
        this.this$0 = browserUseManager;
        this.$savedW = intRef;
        this.$savedH = intRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserUseManager$screenshot$bitmap$1(this.this$0, this.$savedW, this.$savedH, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserUseManager$screenshot$bitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.this$0.applyViewport(this.$savedW.element, this.$savedH.element);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
