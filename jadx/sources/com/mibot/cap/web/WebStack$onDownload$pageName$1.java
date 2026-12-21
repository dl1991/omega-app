package com.mibot.cap.web;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WebStack.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.web.WebStack$onDownload$pageName$1", f = "WebStack.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
final class WebStack$onDownload$pageName$1 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
    final /* synthetic */ WebTab $tab;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ WebStack this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebStack$onDownload$pageName$1(WebStack webStack, WebTab webTab, String str, Continuation<? super WebStack$onDownload$pageName$1> continuation) {
        super(1, continuation);
        this.this$0 = webStack;
        this.$tab = webTab;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebStack$onDownload$pageName$1(this.this$0, this.$tab, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((WebStack$onDownload$pageName$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objDownloadName$app_githubDebug = this.this$0.getScreen().downloadName$app_githubDebug(this.$tab, this.$url, this);
                return objDownloadName$app_githubDebug == coroutine_suspended ? coroutine_suspended : objDownloadName$app_githubDebug;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
