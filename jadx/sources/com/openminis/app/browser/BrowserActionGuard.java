package com.openminis.app.browser;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: BrowserActionGuard.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000eJt\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\b\b\u0000\u0010\u0011*\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u001c\u0010\u001a\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0086@¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/browser/BrowserActionGuard;", "", "<init>", "()V", "JS_EVAL_TIMEOUT_MS", "", "ACTION_DEAD_TIMEOUT_MS", "WEDGE_SUSPECT_MS", "TAB_SERIAL_WAIT_TIMEOUT_MS", "lockWithin", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "waitMs", "(Lkotlinx/coroutines/sync/Mutex;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runGuarded", "Lcom/openminis/app/browser/BrowserActionGuard$Outcome;", ExifInterface.GPS_DIRECTION_TRUE, "deadlineMs", "suspectMs", "clock", "Lkotlin/Function0;", "onSuspect", "Lkotlin/Function1;", "", "", "block", "Lkotlin/coroutines/Continuation;", "(JJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Outcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserActionGuard {
    public static final int $stable = 0;
    public static final long ACTION_DEAD_TIMEOUT_MS = 75000;
    public static final BrowserActionGuard INSTANCE = new BrowserActionGuard();
    public static final long JS_EVAL_TIMEOUT_MS = 15000;
    public static final long TAB_SERIAL_WAIT_TIMEOUT_MS = 60000;
    public static final long WEDGE_SUSPECT_MS = 30000;

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserActionGuard$lockWithin$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserActionGuard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserActionGuard", f = "BrowserActionGuard.kt", i = {}, l = {72}, m = "lockWithin", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserActionGuard.this.lockWithin(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserActionGuard$runGuarded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserActionGuard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserActionGuard", f = "BrowserActionGuard.kt", i = {0, 0, 0, 0, 0}, l = {91}, m = "runGuarded", n = {"clock", "onSuspect", "deadlineMs", "suspectMs", "startedAt"}, s = {"L$0", "L$1", "J$0", "J$1", "J$2"})
    static final class C14361<T> extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14361(Continuation<? super C14361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrowserActionGuard.this.runGuarded(0L, 0L, null, null, null, this);
        }
    }

    private BrowserActionGuard() {
    }

    /* JADX INFO: compiled from: BrowserActionGuard.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/browser/BrowserActionGuard$Outcome;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "Done", "DeadlineExceeded", "Wedged", "Lcom/openminis/app/browser/BrowserActionGuard$Outcome$DeadlineExceeded;", "Lcom/openminis/app/browser/BrowserActionGuard$Outcome$Done;", "Lcom/openminis/app/browser/BrowserActionGuard$Outcome$Wedged;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Outcome<T> {
        public static final int $stable = 0;

        public /* synthetic */ Outcome(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: BrowserActionGuard.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/browser/BrowserActionGuard$Outcome$Done;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/openminis/app/browser/BrowserActionGuard$Outcome;", "value", "<init>", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/openminis/app/browser/BrowserActionGuard$Outcome$Done;", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Done<T> extends Outcome<T> {
            public static final int $stable = 0;
            private final T value;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Done copy$default(Done done, Object obj, int i, Object obj2) {
                if ((i & 1) != 0) {
                    obj = done.value;
                }
                return done.copy(obj);
            }

            public final T component1() {
                return this.value;
            }

            public final Done<T> copy(T value) {
                return new Done<>(value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Done) && Intrinsics.areEqual(this.value, ((Done) other).value);
            }

            public int hashCode() {
                if (this.value == null) {
                    return 0;
                }
                return this.value.hashCode();
            }

            public String toString() {
                return "Done(value=" + this.value + ")";
            }

            public Done(T t) {
                super(null);
                this.value = t;
            }

            public final T getValue() {
                return this.value;
            }
        }

        private Outcome() {
        }

        /* JADX INFO: compiled from: BrowserActionGuard.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/browser/BrowserActionGuard$Outcome$DeadlineExceeded;", "Lcom/openminis/app/browser/BrowserActionGuard$Outcome;", "", "elapsedMs", "", "<init>", "(J)V", "getElapsedMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class DeadlineExceeded extends Outcome {
            public static final int $stable = 0;
            private final long elapsedMs;

            public static /* synthetic */ DeadlineExceeded copy$default(DeadlineExceeded deadlineExceeded, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = deadlineExceeded.elapsedMs;
                }
                return deadlineExceeded.copy(j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getElapsedMs() {
                return this.elapsedMs;
            }

            public final DeadlineExceeded copy(long elapsedMs) {
                return new DeadlineExceeded(elapsedMs);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeadlineExceeded) && this.elapsedMs == ((DeadlineExceeded) other).elapsedMs;
            }

            public int hashCode() {
                return Long.hashCode(this.elapsedMs);
            }

            public String toString() {
                return "DeadlineExceeded(elapsedMs=" + this.elapsedMs + ")";
            }

            public DeadlineExceeded(long elapsedMs) {
                super(null);
                this.elapsedMs = elapsedMs;
            }

            public final long getElapsedMs() {
                return this.elapsedMs;
            }
        }

        /* JADX INFO: compiled from: BrowserActionGuard.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/browser/BrowserActionGuard$Outcome$Wedged;", "Lcom/openminis/app/browser/BrowserActionGuard$Outcome;", "", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Wedged extends Outcome {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Wedged copy$default(Wedged wedged, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = wedged.message;
                }
                return wedged.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Wedged copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Wedged(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Wedged) && Intrinsics.areEqual(this.message, ((Wedged) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Wedged(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Wedged(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.browser.BrowserActionGuard$lockWithin$2, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserActionGuard.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.browser.BrowserActionGuard$lockWithin$2", f = "BrowserActionGuard.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Mutex $mutex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Mutex mutex, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mutex = mutex;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$mutex, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (Mutex.DefaultImpls.lock$default(this.$mutex, null, this, 1, null) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object lockWithin(Mutex mutex, long waitMs, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(mutex, null);
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(waitMs, anonymousClass2, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(objWithTimeoutOrNull != null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0084 A[Catch: CancellationException -> 0x0048, WebViewWedgedException -> 0x00f1, TRY_ENTER, TryCatch #0 {WebViewWedgedException -> 0x00f1, blocks: (B:13:0x0043, B:24:0x0084, B:25:0x008c, B:18:0x0063), top: B:39:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x008c A[Catch: CancellationException -> 0x0048, WebViewWedgedException -> 0x00f1, TRY_LEAVE, TryCatch #0 {WebViewWedgedException -> 0x00f1, blocks: (B:13:0x0043, B:24:0x0084, B:25:0x008c, B:18:0x0063), top: B:39:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final <T> Object runGuarded(long j, long j2, Function0<Long> function0, Function1<? super String, Unit> function1, Function1<? super Continuation<? super T>, ? extends Object> function2, Continuation<? super Outcome<? extends T>> continuation) {
        C14361 c14361;
        Function1<? super String, Unit> function3;
        long deadlineMs;
        long suspectMs;
        Function0<Long> function4;
        long startedAt;
        Object value;
        long elapsed;
        if (continuation instanceof C14361) {
            c14361 = (C14361) continuation;
            if ((c14361.label & Integer.MIN_VALUE) != 0) {
                c14361.label -= Integer.MIN_VALUE;
            } else {
                c14361 = new C14361(continuation);
            }
        } else {
            c14361 = new C14361(continuation);
        }
        C14361 c14362 = c14361;
        Object $result = c14362.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c14362.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    function3 = function1;
                    deadlineMs = j;
                    suspectMs = j2;
                    function4 = function0;
                    long startedAt2 = function4.invoke().longValue();
                    try {
                        BrowserActionGuard$runGuarded$value$1 browserActionGuard$runGuarded$value$1 = new BrowserActionGuard$runGuarded$value$1(function2, null);
                        c14362.L$0 = function4;
                        c14362.L$1 = function3;
                        c14362.J$0 = deadlineMs;
                        c14362.J$1 = suspectMs;
                        c14362.J$2 = startedAt2;
                        c14362.label = 1;
                        Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(deadlineMs, browserActionGuard$runGuarded$value$1, c14362);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        value = objWithTimeoutOrNull;
                        startedAt = startedAt2;
                        if (value != null) {
                            return new Outcome.Done(value);
                        }
                        Object value2 = function4.invoke();
                        long elapsed2 = ((Number) value2).longValue() - startedAt;
                        function3.invoke("action exceeded " + (deadlineMs / ((long) 1000)) + "s deadline");
                        return new Outcome.DeadlineExceeded(elapsed2);
                    } catch (CancellationException e) {
                        e = e;
                        startedAt = startedAt2;
                        elapsed = function4.invoke().longValue() - startedAt;
                        if (elapsed >= suspectMs) {
                            function3.invoke("cancelled after " + elapsed + "ms");
                        }
                        throw e;
                    }
                case 1:
                    startedAt = c14362.J$2;
                    suspectMs = c14362.J$1;
                    deadlineMs = c14362.J$0;
                    function3 = (Function1) c14362.L$1;
                    function4 = (Function0) c14362.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        value = $result;
                        if (value != null) {
                            return new Outcome.Done(value);
                        }
                        Object value3 = function4.invoke();
                        long elapsed3 = ((Number) value3).longValue() - startedAt;
                        function3.invoke("action exceeded " + (deadlineMs / ((long) 1000)) + "s deadline");
                        return new Outcome.DeadlineExceeded(elapsed3);
                    } catch (CancellationException e2) {
                        e = e2;
                        elapsed = function4.invoke().longValue() - startedAt;
                        if (elapsed >= suspectMs) {
                            function3.invoke("cancelled after " + elapsed + "ms");
                        }
                        throw e;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (WebViewWedgedException e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "browser tab stopped responding";
            }
            return new Outcome.Wedged(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long runGuarded$lambda$0() {
        return System.nanoTime() / 1000000;
    }
}
