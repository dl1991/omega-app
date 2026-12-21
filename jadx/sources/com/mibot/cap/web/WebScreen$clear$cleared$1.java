package com.mibot.cap.web;

import com.mibot.core.cap.web.cdp.CdpInputKt;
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
@DebugMetadata(c = "com.mibot.cap.web.WebScreen$clear$cleared$1", f = "WebScreen.kt", i = {0}, l = {1216, 1217}, m = "invokeSuspend", n = {"$this$cdp"}, s = {"L$0"})
final class WebScreen$clear$cleared$1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    WebScreen$clear$cleared$1(Continuation<? super WebScreen$clear$cleared$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebScreen$clear$cleared$1 webScreen$clear$cleared$1 = new WebScreen$clear$cleared$1(continuation);
        webScreen$clear$cleared$1.L$0 = obj;
        return webScreen$clear$cleared$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
        return ((WebScreen$clear$cleared$1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        InputTrack $this$cdp;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$cdp = (InputTrack) this.L$0;
                this.L$0 = $this$cdp;
                this.label = 1;
                if (CdpInputKt.pressCombo($this$cdp, WebScreen.Companion.getSELECT_ALL(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = null;
                this.label = 2;
                if (CdpInputKt.pressCombo($this$cdp, WebScreen.Companion.getBACKSPACE(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                $this$cdp = (InputTrack) this.L$0;
                ResultKt.throwOnFailure($result);
                this.L$0 = null;
                this.label = 2;
                if (CdpInputKt.pressCombo($this$cdp, WebScreen.Companion.getBACKSPACE(), this) == coroutine_suspended) {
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
