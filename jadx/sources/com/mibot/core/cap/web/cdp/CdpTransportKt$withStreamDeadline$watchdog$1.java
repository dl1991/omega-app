package com.mibot.core.cap.web.cdp;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: CdpTransport.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpTransportKt$withStreamDeadline$watchdog$1", f = "CdpTransport.kt", i = {0}, l = {128}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class CdpTransportKt$withStreamDeadline$watchdog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AtomicBoolean $fired;
    final /* synthetic */ AtomicReference<Closeable> $opened;
    final /* synthetic */ long $timeoutMs;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CdpTransportKt$withStreamDeadline$watchdog$1(long j, AtomicBoolean atomicBoolean, AtomicReference<Closeable> atomicReference, Continuation<? super CdpTransportKt$withStreamDeadline$watchdog$1> continuation) {
        super(2, continuation);
        this.$timeoutMs = j;
        this.$fired = atomicBoolean;
        this.$opened = atomicReference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CdpTransportKt$withStreamDeadline$watchdog$1 cdpTransportKt$withStreamDeadline$watchdog$1 = new CdpTransportKt$withStreamDeadline$watchdog$1(this.$timeoutMs, this.$fired, this.$opened, continuation);
        cdpTransportKt$withStreamDeadline$watchdog$1.L$0 = obj;
        return cdpTransportKt$withStreamDeadline$watchdog$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CdpTransportKt$withStreamDeadline$watchdog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                this.L$0 = $this$launch;
                this.label = 1;
                if (DelayKt.delay(this.$timeoutMs, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$fired.set(true);
        Closeable it = this.$opened.get();
        if (it != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                it.close();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }
}
