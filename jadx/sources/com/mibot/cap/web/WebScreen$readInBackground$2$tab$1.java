package com.mibot.cap.web;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/cap/web/WebTab;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.web.WebScreen$readInBackground$2$tab$1", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WebScreen$readInBackground$2$tab$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebTab>, Object> {
    final /* synthetic */ WebTabPool $pool;
    final /* synthetic */ String $task;
    int label;
    final /* synthetic */ WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$readInBackground$2$tab$1(WebTabPool webTabPool, String str, WebScreen webScreen, Continuation<? super WebScreen$readInBackground$2$tab$1> continuation) {
        super(2, continuation);
        this.$pool = webTabPool;
        this.$task = str;
        this.this$0 = webScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebScreen$readInBackground$2$tab$1(this.$pool, this.$task, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WebTab> continuation) {
        return ((WebScreen$readInBackground$2$tab$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return this.$pool.openBackground(this.$task, this.this$0.host.getWidth(), this.this$0.host.getHeight());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
