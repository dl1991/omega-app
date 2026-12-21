package com.openminis.app.browser;

import android.webkit.ValueCallback;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserUseManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.browser.BrowserUseManager$readCssScrollOffset$raw$1", f = "BrowserUseManager.kt", i = {}, l = {1103}, m = "invokeSuspend", n = {}, s = {})
final class BrowserUseManager$readCssScrollOffset$raw$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    int label;
    final /* synthetic */ BrowserUseManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserUseManager$readCssScrollOffset$raw$1(BrowserUseManager browserUseManager, Continuation<? super BrowserUseManager$readCssScrollOffset$raw$1> continuation) {
        super(2, continuation);
        this.this$0 = browserUseManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserUseManager$readCssScrollOffset$raw$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BrowserUseManager$readCssScrollOffset$raw$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final CompletableDeferred d = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                this.this$0.getWebView().evaluateJavascript("(function(){return (window.scrollX||window.pageXOffset||0)+','+(window.scrollY||window.pageYOffset||0);})()", new ValueCallback() { // from class: com.openminis.app.browser.BrowserUseManager$readCssScrollOffset$raw$1$$ExternalSyntheticLambda0
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        BrowserUseManager$readCssScrollOffset$raw$1.invokeSuspend$lambda$0(d, (String) obj);
                    }
                });
                this.label = 1;
                Object objAwait = d.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAwait;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(CompletableDeferred $d, String v) {
        if ($d.isCompleted()) {
            return;
        }
        $d.complete(v == null ? "" : v);
    }
}
