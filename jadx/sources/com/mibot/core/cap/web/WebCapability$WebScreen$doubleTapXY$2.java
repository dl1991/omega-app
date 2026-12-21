package com.mibot.core.cap.web;

import com.mibot.core.uistate.ActionResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WebCapability.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.WebCapability$WebScreen$doubleTapXY$2", f = "WebCapability.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
final class WebCapability$WebScreen$doubleTapXY$2 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
    final /* synthetic */ int $x;
    final /* synthetic */ int $y;
    int label;
    final /* synthetic */ WebCapability.WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebCapability$WebScreen$doubleTapXY$2(WebCapability.WebScreen webScreen, int i, int i2, Continuation<? super WebCapability$WebScreen$doubleTapXY$2> continuation) {
        super(1, continuation);
        this.this$0 = webScreen;
        this.$x = i;
        this.$y = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebCapability$WebScreen$doubleTapXY$2(this.this$0, this.$x, this.$y, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ActionResult> continuation) {
        return ((WebCapability$WebScreen$doubleTapXY$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objDoubleTapXY = this.this$0.port.doubleTapXY(this.$x, this.$y, this);
                return objDoubleTapXY == coroutine_suspended ? coroutine_suspended : objDoubleTapXY;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
