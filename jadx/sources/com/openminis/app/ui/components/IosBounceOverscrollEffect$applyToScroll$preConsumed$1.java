package com.openminis.app.ui.components;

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

/* JADX INFO: compiled from: IosBounceOverscrollEffect.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.components.IosBounceOverscrollEffect$applyToScroll$preConsumed$1", f = "IosBounceOverscrollEffect.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
final class IosBounceOverscrollEffect$applyToScroll$preConsumed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $correction;
    final /* synthetic */ float $curOffset;
    int label;
    final /* synthetic */ IosBounceOverscrollEffect this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IosBounceOverscrollEffect$applyToScroll$preConsumed$1(IosBounceOverscrollEffect iosBounceOverscrollEffect, float f, float f2, Continuation<? super IosBounceOverscrollEffect$applyToScroll$preConsumed$1> continuation) {
        super(2, continuation);
        this.this$0 = iosBounceOverscrollEffect;
        this.$curOffset = f;
        this.$correction = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IosBounceOverscrollEffect$applyToScroll$preConsumed$1(this.this$0, this.$curOffset, this.$correction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IosBounceOverscrollEffect$applyToScroll$preConsumed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.this$0.offset.snapTo(Boxing.boxFloat(this.$curOffset + this.$correction), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
