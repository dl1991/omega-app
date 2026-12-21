package com.mibot.cap.web;

import com.mibot.core.cap.web.cdp.InputTrack;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.web.WebScreen$cssPoint$k$1", f = "WebScreen.kt", i = {}, l = {1384}, m = "invokeSuspend", n = {}, s = {})
final class WebScreen$cssPoint$k$1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Double>, Object> {
    final /* synthetic */ WebTab $tab;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$cssPoint$k$1(WebScreen webScreen, WebTab webTab, Continuation<? super WebScreen$cssPoint$k$1> continuation) {
        super(2, continuation);
        this.this$0 = webScreen;
        this.$tab = webTab;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebScreen$cssPoint$k$1 webScreen$cssPoint$k$1 = new WebScreen$cssPoint$k$1(this.this$0, this.$tab, continuation);
        webScreen$cssPoint$k$1.L$0 = obj;
        return webScreen$cssPoint$k$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InputTrack inputTrack, Continuation<? super Double> continuation) {
        return ((WebScreen$cssPoint$k$1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                InputTrack $this$input = (InputTrack) this.L$0;
                this.label = 1;
                Object objCssScale = this.this$0.cssScale($this$input, this.$tab, this);
                return objCssScale == coroutine_suspended ? coroutine_suspended : objCssScale;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
