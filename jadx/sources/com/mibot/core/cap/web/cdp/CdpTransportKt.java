package com.mibot.core.cap.web.cdp;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: CdpTransport.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aZ\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0005\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00040\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00030\u000fH\u0080@¢\u0006\u0002\u0010\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"deadlines", "Lkotlinx/coroutines/CoroutineScope;", "withStreamDeadline", ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LATITUDE_SOUTH, "Ljava/io/Closeable;", "timeoutMs", "", "what", "", AbstractCircuitBreaker.PROPERTY_NAME, "Lkotlin/Function0;", "closeOnCancel", "", "block", "Lkotlin/Function1;", "(JLjava/lang/String;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CdpTransportKt {
    private static final CoroutineScope deadlines = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.CdpTransportKt$withStreamDeadline$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpTransport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.CdpTransportKt", f = "CdpTransport.kt", i = {0, 0, 0, 0, 0}, l = {135}, m = "withStreamDeadline", n = {"what", "fired", "opened", "timeoutMs", "closeOnCancel"}, s = {"L$0", "L$1", "L$2", "J$0", "Z$0"})
    static final class AnonymousClass1<S extends Closeable, T> extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpTransportKt.withStreamDeadline(0L, null, null, false, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <S extends Closeable, T> Object withStreamDeadline(long j, String str, Function0<? extends S> function0, boolean z, Function1<? super S, ? extends T> function1, Continuation<? super T> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        Closeable closeable;
        Object objM13175constructorimpl;
        long j2;
        String str2;
        AtomicBoolean atomicBoolean;
        AtomicReference atomicReference;
        Object objAwait;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            switch (i) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    j2 = j;
                    str2 = str;
                    boolean z2 = z;
                    atomicBoolean = new AtomicBoolean(false);
                    atomicReference = new AtomicReference(null);
                    Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(deadlines, null, null, new CdpTransportKt$withStreamDeadline$work$1(function0, atomicReference, atomicBoolean, str2, j2, function1, null), 3, null);
                    final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(deadlines, null, null, new CdpTransportKt$withStreamDeadline$watchdog$1(j2, atomicBoolean, atomicReference, null), 3, null);
                    deferredAsync$default.invokeOnCompletion(new Function1() { // from class: com.mibot.core.cap.web.cdp.CdpTransportKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return CdpTransportKt.withStreamDeadline$lambda$0(jobLaunch$default, (Throwable) obj2);
                        }
                    });
                    anonymousClass2.L$0 = str2;
                    anonymousClass2.L$1 = atomicBoolean;
                    anonymousClass2.L$2 = atomicReference;
                    anonymousClass2.J$0 = j2;
                    anonymousClass2.Z$0 = z2;
                    anonymousClass2.label = 1;
                    objAwait = deferredAsync$default.await(anonymousClass2);
                    i = z2;
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    boolean z3 = anonymousClass2.Z$0;
                    j2 = anonymousClass2.J$0;
                    atomicReference = (AtomicReference) anonymousClass2.L$2;
                    atomicBoolean = (AtomicBoolean) anonymousClass2.L$1;
                    str2 = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    i = z3;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return objAwait;
        } catch (IOException e) {
            if (!atomicBoolean.get() || (e instanceof CdpTimeoutException)) {
                throw e;
            }
            throw new CdpTimeoutException(str2, j2);
        } catch (CancellationException e2) {
            if (i != 0 && (closeable = (Closeable) atomicReference.get()) != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    closeable.close();
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Result.m13174boximpl(objM13175constructorimpl);
                throw e2;
            }
            throw e2;
        }
    }

    public static /* synthetic */ Object withStreamDeadline$default(long j, String str, Function0 function0, boolean z, Function1 function1, Continuation continuation, int i, Object obj) {
        boolean z2;
        if ((i & 8) == 0) {
            z2 = z;
        } else {
            z2 = true;
        }
        return withStreamDeadline(j, str, function0, z2, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit withStreamDeadline$lambda$0(Job $watchdog, Throwable it) {
        Job.DefaultImpls.cancel$default($watchdog, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }
}
