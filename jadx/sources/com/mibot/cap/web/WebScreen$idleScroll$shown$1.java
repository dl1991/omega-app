package com.mibot.cap.web;

import android.view.WindowInsets;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.web.WebScreen$idleScroll$shown$1", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WebScreen$idleScroll$shown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ WebTab $tab;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$idleScroll$shown$1(WebTab webTab, Continuation<? super WebScreen$idleScroll$shown$1> continuation) {
        super(2, continuation);
        this.$tab = webTab;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebScreen$idleScroll$shown$1(this.$tab, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((WebScreen$idleScroll$shown$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                WebView v = this.$tab.getView();
                WindowInsets rootWindowInsets = v.getRootWindowInsets();
                boolean ime = rootWindowInsets != null && rootWindowInsets.isVisible(WindowInsets.Type.ime());
                return Boxing.boxBoolean(v.isAttachedToWindow() && v.isShown() && v.getWindowVisibility() == 0 && !ime);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
