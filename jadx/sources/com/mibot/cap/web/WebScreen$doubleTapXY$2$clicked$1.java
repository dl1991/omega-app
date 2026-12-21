package com.mibot.cap.web;

import com.mibot.core.cap.web.cdp.CdpDoubleClickKt;
import com.mibot.core.cap.web.cdp.CdpGeometry;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.web.WebScreen$doubleTapXY$2$clicked$1", f = "WebScreen.kt", i = {0}, l = {453, 454}, m = "invokeSuspend", n = {"$this$cdp"}, s = {"L$0"})
final class WebScreen$doubleTapXY$2$clicked$1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
    final /* synthetic */ WebTab $tab;
    final /* synthetic */ int $x;
    final /* synthetic */ int $y;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$doubleTapXY$2$clicked$1(WebScreen webScreen, WebTab webTab, int i, int i2, Continuation<? super WebScreen$doubleTapXY$2$clicked$1> continuation) {
        super(2, continuation);
        this.this$0 = webScreen;
        this.$tab = webTab;
        this.$x = i;
        this.$y = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebScreen$doubleTapXY$2$clicked$1 webScreen$doubleTapXY$2$clicked$1 = new WebScreen$doubleTapXY$2$clicked$1(this.this$0, this.$tab, this.$x, this.$y, continuation);
        webScreen$doubleTapXY$2$clicked$1.L$0 = obj;
        return webScreen$doubleTapXY$2$clicked$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
        return ((WebScreen$doubleTapXY$2$clicked$1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x006d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object $result2;
        InputTrack $this$cdp;
        Object objCssScale;
        double k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $result2 = $result;
                $this$cdp = (InputTrack) this.L$0;
                this.L$0 = $this$cdp;
                this.label = 1;
                objCssScale = this.this$0.cssScale($this$cdp, this.$tab, this);
                if (objCssScale == coroutine_suspended) {
                    return coroutine_suspended;
                }
                k = ((Number) objCssScale).doubleValue();
                this.L$0 = null;
                this.label = 2;
                if (CdpDoubleClickKt.mouseDoubleClick($this$cdp, CdpGeometry.INSTANCE.toCss(this.$x, k), CdpGeometry.INSTANCE.toCss(this.$y, k), (4 & 4) != 0 ? 120L : 0L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                $result2 = $result;
                $this$cdp = (InputTrack) this.L$0;
                ResultKt.throwOnFailure($result2);
                objCssScale = $result2;
                k = ((Number) objCssScale).doubleValue();
                this.L$0 = null;
                this.label = 2;
                if (CdpDoubleClickKt.mouseDoubleClick($this$cdp, CdpGeometry.INSTANCE.toCss(this.$x, k), CdpGeometry.INSTANCE.toCss(this.$y, k), (4 & 4) != 0 ? 120L : 0L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
