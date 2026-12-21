package com.mibot.cap.phone.display;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: LazyDisplay.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0016\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010\u0017R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR&\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/phone/display/LazyDisplay;", ExifInterface.GPS_DIRECTION_TRUE, "", "width", "", "height", "create", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "<init>", "(IILkotlin/jvm/functions/Function1;)V", "getWidth", "()I", "getHeight", "Lkotlin/jvm/functions/Function1;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "made", "Ljava/lang/Object;", "current", "getCurrent", "()Ljava/lang/Object;", "get", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LazyDisplay<T> {
    public static final int $stable = 8;
    private final Function1<Continuation<? super T>, Object> create;
    private final int height;
    private final Mutex lock;
    private volatile T made;
    private final int width;

    /* JADX INFO: renamed from: com.mibot.cap.phone.display.LazyDisplay$get$1, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDisplay.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.display.LazyDisplay", f = "LazyDisplay.kt", i = {0, 0, 1, 1}, l = {29, 19}, m = "get", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ LazyDisplay<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LazyDisplay<T> lazyDisplay, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = lazyDisplay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.get(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LazyDisplay(int width, int height, Function1<? super Continuation<? super T>, ? extends Object> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        this.width = width;
        this.height = height;
        this.create = create;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final T getCurrent() {
        return this.made;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #0 {all -> 0x0097, blocks: (B:25:0x0070, B:27:0x0074), top: B:41:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object get(Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        LazyDisplay<T> lazyDisplay;
        LazyDisplay lazyDisplay2;
        Mutex mutex;
        Object obj2;
        Throwable th;
        T t;
        Object obj3;
        Object objInvoke;
        LazyDisplay lazyDisplay3;
        int i;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object obj4 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj4);
                obj = this.made;
                if (obj == null) {
                    Mutex mutex2 = this.lock;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = mutex2;
                    anonymousClass1.label = 1;
                    if (mutex2.lock(null, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyDisplay = this;
                    lazyDisplay2 = null;
                    mutex = mutex2;
                    obj2 = null;
                    try {
                        t = lazyDisplay.made;
                        if (t == null) {
                            Function1<Continuation<? super T>, Object> function1 = lazyDisplay.create;
                            anonymousClass1.L$0 = lazyDisplay;
                            anonymousClass1.L$1 = mutex;
                            anonymousClass1.label = 2;
                            objInvoke = function1.invoke(anonymousClass1);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            lazyDisplay3 = lazyDisplay2;
                            i = 0;
                            lazyDisplay.made = (T) objInvoke;
                            obj3 = obj2;
                            obj = objInvoke;
                        } else {
                            obj3 = obj2;
                            obj = t;
                        }
                        mutex.unlock(obj3);
                    } catch (Throwable th2) {
                        th = th2;
                        mutex.unlock(obj2);
                        throw th;
                    }
                }
                return obj;
            case 1:
                lazyDisplay2 = null;
                obj2 = null;
                mutex = (Mutex) anonymousClass1.L$1;
                lazyDisplay = (LazyDisplay) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj4);
                t = lazyDisplay.made;
                if (t == null) {
                    Function1<Continuation<? super T>, Object> function2 = lazyDisplay.create;
                    anonymousClass1.L$0 = lazyDisplay;
                    anonymousClass1.L$1 = mutex;
                    anonymousClass1.label = 2;
                    objInvoke = function2.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lazyDisplay3 = lazyDisplay2;
                    i = 0;
                    lazyDisplay.made = (T) objInvoke;
                    obj3 = obj2;
                    obj = objInvoke;
                } else {
                    obj3 = obj2;
                    obj = t;
                }
                mutex.unlock(obj3);
                return obj;
            case 2:
                lazyDisplay3 = null;
                i = 0;
                obj2 = null;
                mutex = (Mutex) anonymousClass1.L$1;
                lazyDisplay = (LazyDisplay) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj4);
                    objInvoke = obj4;
                    lazyDisplay.made = (T) objInvoke;
                    obj3 = obj2;
                    obj = objInvoke;
                    mutex.unlock(obj3);
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    mutex.unlock(obj2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
