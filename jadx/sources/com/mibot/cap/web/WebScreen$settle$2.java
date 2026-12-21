package com.mibot.cap.web;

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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "cap", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.web.WebScreen$settle$2", f = "WebScreen.kt", i = {}, l = {1287}, m = "invokeSuspend", n = {}, s = {})
final class WebScreen$settle$2 extends SuspendLambda implements Function2<Long, Continuation<? super Boolean>, Object> {
    final /* synthetic */ WebTab $tab;
    /* synthetic */ long J$0;
    int label;
    final /* synthetic */ WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$settle$2(WebScreen webScreen, WebTab webTab, Continuation<? super WebScreen$settle$2> continuation) {
        super(2, continuation);
        this.this$0 = webScreen;
        this.$tab = webTab;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebScreen$settle$2 webScreen$settle$2 = new WebScreen$settle$2(this.this$0, this.$tab, continuation);
        webScreen$settle$2.J$0 = ((Number) obj).longValue();
        return webScreen$settle$2;
    }

    public final Object invoke(long j, Continuation<? super Boolean> continuation) {
        return ((WebScreen$settle$2) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Boolean> continuation) {
        return invoke(l.longValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long cap = this.J$0;
                this.label = 1;
                Object objAwaitQuiet = this.this$0.awaitQuiet(this.$tab, 500L, cap, this);
                return objAwaitQuiet == coroutine_suspended ? coroutine_suspended : objAwaitQuiet;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
