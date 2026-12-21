package com.openminis.app.mibot.plugins;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DshHost.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostManager", f = "DshHost.kt", i = {}, l = {414}, m = "stop-0E7RQCE", n = {}, s = {})
final class DshHostManager$stop$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DshHostManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DshHostManager$stop$1(DshHostManager dshHostManager, Continuation<? super DshHostManager$stop$1> continuation) {
        super(continuation);
        this.this$0 = dshHostManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM9958stop0E7RQCE = this.this$0.m9958stop0E7RQCE(null, null, this);
        return objM9958stop0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM9958stop0E7RQCE : Result.m13174boximpl(objM9958stop0E7RQCE);
    }
}
