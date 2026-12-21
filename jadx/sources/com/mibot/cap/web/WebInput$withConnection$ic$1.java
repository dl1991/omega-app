package com.mibot.cap.web;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WebInput.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroid/view/inputmethod/InputConnection;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.web.WebInput$withConnection$ic$1", f = "WebInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WebInput$withConnection$ic$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InputConnection>, Object> {
    int label;
    final /* synthetic */ WebInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebInput$withConnection$ic$1(WebInput webInput, Continuation<? super WebInput$withConnection$ic$1> continuation) {
        super(2, continuation);
        this.this$0 = webInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebInput$withConnection$ic$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InputConnection> continuation) {
        return ((WebInput$withConnection$ic$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (!this.this$0.getView().hasFocus()) {
                    this.this$0.getView().requestFocus();
                }
                return this.this$0.getView().onCreateInputConnection(new EditorInfo());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
