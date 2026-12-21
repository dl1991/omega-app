package com.mibot.cap.phone.a11y;

import androidx.exifinterface.media.ExifInterface;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: InjectedGestures.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H\u0086@¢\u0006\u0002\u0010\u0011R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/phone/a11y/InjectedGestures;", "", "isolate", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "depth", "", "isolated", "getIsolated", "()Z", "passThrough", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InjectedGestures {
    public static final int $stable = 8;
    private int depth;
    private final Function1<Boolean, Unit> isolate;

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.InjectedGestures$passThrough$1, reason: invalid class name */
    /* JADX INFO: compiled from: InjectedGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.InjectedGestures", f = "InjectedGestures.kt", i = {0, 0, 0, 1, 1, 3}, l = {16, 22, 29, 29}, m = "passThrough", n = {"this", "block", "entered", "this", "entered", "failure"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InjectedGestures.this.passThrough(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InjectedGestures(Function1<? super Boolean, Unit> isolate) {
        Intrinsics.checkNotNullParameter(isolate, "isolate");
        this.isolate = isolate;
    }

    public final boolean getIsolated() {
        return this.depth > 0;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0130  */
    /* JADX WARN: Code duplicated, block: B:71:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:85:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final <T> Object passThrough(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        InjectedGestures injectedGestures;
        Ref.BooleanRef entered;
        Throwable failure;
        Function1<? super Continuation<? super T>, ? extends Object> function2;
        Function1 block;
        InjectedGestures injectedGestures2;
        Object objWithContext;
        Ref.BooleanRef entered2;
        Function1 function3;
        Object obj;
        Throwable failure2;
        Throwable failure3;
        CoroutineContext coroutineContextPlus;
        AnonymousClass4 anonymousClass4;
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
                injectedGestures = this;
                entered = new Ref.BooleanRef();
                try {
                    MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                    AnonymousClass2 anonymousClass2 = injectedGestures.new AnonymousClass2(entered, null);
                    anonymousClass1.L$0 = injectedGestures;
                    anonymousClass1.L$1 = function1;
                    anonymousClass1.L$2 = entered;
                    anonymousClass1.label = 1;
                    if (BuildersKt.withContext(immediate, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function2 = function1;
                    block = null;
                    injectedGestures2 = injectedGestures;
                    NonCancellable nonCancellable = NonCancellable.INSTANCE;
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(function2, null);
                    anonymousClass1.L$0 = injectedGestures2;
                    anonymousClass1.L$1 = entered;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    objWithContext = BuildersKt.withContext(nonCancellable, anonymousClass3, anonymousClass1);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    entered2 = entered;
                    function3 = block;
                    obj = objWithContext;
                    if (entered2.element) {
                        try {
                            coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getMain().getImmediate());
                            anonymousClass4 = injectedGestures2.new AnonymousClass4(null);
                            anonymousClass1.L$0 = obj;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.label = 3;
                            if (BuildersKt.withContext(coroutineContextPlus, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable restoration) {
                            throw restoration;
                        }
                    }
                    return obj;
                } catch (Throwable th) {
                    failure = th;
                    Throwable failure4 = failure;
                    try {
                        throw failure;
                    } catch (Throwable t) {
                        if (!entered.element) {
                            throw t;
                        }
                        try {
                            CoroutineContext coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getMain().getImmediate());
                            AnonymousClass4 anonymousClass5 = injectedGestures.new AnonymousClass4(null);
                            anonymousClass1.L$0 = failure4;
                            anonymousClass1.L$1 = t;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 4;
                            if (BuildersKt.withContext(coroutineContextPlus2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            failure3 = t;
                        } catch (Throwable th2) {
                            restoration = th2;
                            failure2 = failure4;
                            failure3 = t;
                            if (failure2 != null) {
                                throw restoration;
                            }
                            if (failure2 != restoration) {
                                ExceptionsKt.addSuppressed(failure2, restoration);
                            }
                            throw failure3;
                        }
                    }
                }
                break;
            case 1:
                block = null;
                entered = (Ref.BooleanRef) anonymousClass1.L$2;
                function2 = (Function1) anonymousClass1.L$1;
                injectedGestures2 = (InjectedGestures) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                    AnonymousClass3 anonymousClass6 = new AnonymousClass3(function2, null);
                    anonymousClass1.L$0 = injectedGestures2;
                    anonymousClass1.L$1 = entered;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    objWithContext = BuildersKt.withContext(nonCancellable2, anonymousClass6, anonymousClass1);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    entered2 = entered;
                    function3 = block;
                    obj = objWithContext;
                    if (entered2.element) {
                        coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getMain().getImmediate());
                        anonymousClass4 = injectedGestures2.new AnonymousClass4(null);
                        anonymousClass1.L$0 = obj;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 3;
                        if (BuildersKt.withContext(coroutineContextPlus, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return obj;
                } catch (Throwable th3) {
                    InjectedGestures injectedGestures3 = injectedGestures2;
                    failure = th3;
                    injectedGestures = injectedGestures3;
                    Throwable failure5 = failure;
                    throw failure;
                }
            case 2:
                entered = (Ref.BooleanRef) anonymousClass1.L$1;
                injectedGestures = (InjectedGestures) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    injectedGestures2 = injectedGestures;
                    entered2 = entered;
                    function3 = null;
                    obj = $result;
                    if (entered2.element) {
                        coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getMain().getImmediate());
                        anonymousClass4 = injectedGestures2.new AnonymousClass4(null);
                        anonymousClass1.L$0 = obj;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 3;
                        if (BuildersKt.withContext(coroutineContextPlus, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return obj;
                } catch (Throwable th4) {
                    failure = th4;
                    Throwable failure6 = failure;
                    throw failure;
                }
            case 3:
                obj = anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                return obj;
            case 4:
                failure3 = (Throwable) anonymousClass1.L$1;
                failure2 = (Throwable) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    throw failure3;
                } catch (Throwable th5) {
                    restoration = th5;
                    if (failure2 != null) {
                        throw restoration;
                    }
                    if (failure2 != restoration) {
                        ExceptionsKt.addSuppressed(failure2, restoration);
                    }
                    throw failure3;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.InjectedGestures$passThrough$2, reason: invalid class name */
    /* JADX INFO: compiled from: InjectedGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.InjectedGestures$passThrough$2", f = "InjectedGestures.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $entered;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entered = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InjectedGestures.this.new AnonymousClass2(this.$entered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    InjectedGestures.this.depth++;
                    this.$entered.element = true;
                    if (InjectedGestures.this.depth == 1) {
                        InjectedGestures.this.isolate.invoke(Boxing.boxBoolean(true));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.InjectedGestures$passThrough$3, reason: invalid class name */
    /* JADX INFO: compiled from: InjectedGestures.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.InjectedGestures$passThrough$3", f = "InjectedGestures.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Function1<Continuation<? super T>, Object> function1 = this.$block;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.InjectedGestures$passThrough$4, reason: invalid class name */
    /* JADX INFO: compiled from: InjectedGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.InjectedGestures$passThrough$4", f = "InjectedGestures.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InjectedGestures.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    InjectedGestures.this.depth = RangesKt.coerceAtLeast(InjectedGestures.this.depth - 1, 0);
                    if (InjectedGestures.this.depth == 0) {
                        InjectedGestures.this.isolate.invoke(Boxing.boxBoolean(false));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
