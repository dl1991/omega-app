package com.openminis.app.browser;

import android.os.SystemClock;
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
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: HeadlessRenderHost.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.browser.HeadlessRenderHost$captureOnMain$settled$1", f = "HeadlessRenderHost.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
final class HeadlessRenderHost$captureOnMain$settled$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ long $start;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HeadlessRenderHost$captureOnMain$settled$1(long j, Continuation<? super HeadlessRenderHost$captureOnMain$settled$1> continuation) {
        super(2, continuation);
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HeadlessRenderHost$captureOnMain$settled$1(this.$start, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((HeadlessRenderHost$captureOnMain$settled$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            if (HeadlessRenderHost.frameCount >= this.$start + ((long) 2) && SystemClock.elapsedRealtime() - HeadlessRenderHost.lastFrameAt >= 150) {
                return Boxing.boxBoolean(true);
            }
            this.label = 1;
        } while (DelayKt.delay(8L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
