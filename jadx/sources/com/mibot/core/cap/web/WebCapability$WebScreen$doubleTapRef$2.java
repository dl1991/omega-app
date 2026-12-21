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
@DebugMetadata(c = "com.mibot.core.cap.web.WebCapability$WebScreen$doubleTapRef$2", f = "WebCapability.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
final class WebCapability$WebScreen$doubleTapRef$2 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
    final /* synthetic */ String $ref;
    final /* synthetic */ String $snapshotId;
    int label;
    final /* synthetic */ WebCapability.WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebCapability$WebScreen$doubleTapRef$2(WebCapability.WebScreen webScreen, String str, String str2, Continuation<? super WebCapability$WebScreen$doubleTapRef$2> continuation) {
        super(1, continuation);
        this.this$0 = webScreen;
        this.$ref = str;
        this.$snapshotId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebCapability$WebScreen$doubleTapRef$2(this.this$0, this.$ref, this.$snapshotId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ActionResult> continuation) {
        return ((WebCapability$WebScreen$doubleTapRef$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objDoubleTapRef = this.this$0.port.doubleTapRef(this.$ref, this.$snapshotId, this);
                return objDoubleTapRef == coroutine_suspended ? coroutine_suspended : objDoubleTapRef;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
