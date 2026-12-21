package com.mibot.core.cap.web.cdp;

import androidx.exifinterface.media.ExifInterface;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: CdpTransport.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpTransportKt$withStreamDeadline$work$1", f = "CdpTransport.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CdpTransportKt$withStreamDeadline$work$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
    final /* synthetic */ Function1<S, T> $block;
    final /* synthetic */ AtomicBoolean $fired;
    final /* synthetic */ Function0<S> $open;
    final /* synthetic */ AtomicReference<Closeable> $opened;
    final /* synthetic */ long $timeoutMs;
    final /* synthetic */ String $what;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CdpTransportKt$withStreamDeadline$work$1(Function0<? extends S> function0, AtomicReference<Closeable> atomicReference, AtomicBoolean atomicBoolean, String str, long j, Function1<? super S, ? extends T> function1, Continuation<? super CdpTransportKt$withStreamDeadline$work$1> continuation) {
        super(2, continuation);
        this.$open = function0;
        this.$opened = atomicReference;
        this.$fired = atomicBoolean;
        this.$what = str;
        this.$timeoutMs = j;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CdpTransportKt$withStreamDeadline$work$1 cdpTransportKt$withStreamDeadline$work$1 = new CdpTransportKt$withStreamDeadline$work$1(this.$open, this.$opened, this.$fired, this.$what, this.$timeoutMs, this.$block, continuation);
        cdpTransportKt$withStreamDeadline$work$1.L$0 = obj;
        return cdpTransportKt$withStreamDeadline$work$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
        return ((CdpTransportKt$withStreamDeadline$work$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws CdpTimeoutException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Closeable closeable = (Closeable) this.$open.invoke();
                this.$opened.set(closeable);
                if (this.$fired.get()) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        closeable.close();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    throw new CdpTimeoutException(this.$what, this.$timeoutMs);
                }
                return this.$block.invoke((S) closeable);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
