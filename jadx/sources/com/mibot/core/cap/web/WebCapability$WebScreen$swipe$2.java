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
@DebugMetadata(c = "com.mibot.core.cap.web.WebCapability$WebScreen$swipe$2", f = "WebCapability.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
final class WebCapability$WebScreen$swipe$2 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
    final /* synthetic */ long $durationMs;
    final /* synthetic */ int $x1;
    final /* synthetic */ int $x2;
    final /* synthetic */ int $y1;
    final /* synthetic */ int $y2;
    int label;
    final /* synthetic */ WebCapability.WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebCapability$WebScreen$swipe$2(WebCapability.WebScreen webScreen, int i, int i2, int i3, int i4, long j, Continuation<? super WebCapability$WebScreen$swipe$2> continuation) {
        super(1, continuation);
        this.this$0 = webScreen;
        this.$x1 = i;
        this.$y1 = i2;
        this.$x2 = i3;
        this.$y2 = i4;
        this.$durationMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebCapability$WebScreen$swipe$2(this.this$0, this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ActionResult> continuation) {
        return ((WebCapability$WebScreen$swipe$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objSwipe = this.this$0.port.swipe(this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, this);
                return objSwipe == coroutine_suspended ? coroutine_suspended : objSwipe;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
