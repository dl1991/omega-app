package com.mibot.core.resource;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: ResourceScope.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u00110\u00102\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\f0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/resource/ResourceScope;", "", "<init>", "()V", "lock", "entries", "Ljava/util/ArrayList;", "Lcom/mibot/core/resource/ResourceScope$Entry;", "Lkotlin/collections/ArrayList;", AppsAfterTask.KEY_CLOSED, "", "acquire", ExifInterface.GPS_DIRECTION_TRUE, "context", "Lkotlin/coroutines/CoroutineContext;", "release", "Lkotlin/Function1;", "", "create", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Entry", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResourceScope {
    private boolean closed;
    private final Object lock = new Object();
    private final ArrayList<Entry> entries = new ArrayList<>();

    /* JADX INFO: renamed from: com.mibot.core.resource.ResourceScope$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: ResourceScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.resource.ResourceScope", f = "ResourceScope.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = AppAfterTask.CLOSE, n = {"this", "failure"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return ResourceScope.this.close(this);
        }
    }

    /* JADX INFO: compiled from: ResourceScope.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mibot/core/resource/ResourceScope$Entry;", "", "context", "Lkotlin/coroutines/CoroutineContext;", "release", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;)V", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getRelease", "()Lkotlin/jvm/functions/Function0;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Entry {
        private final CoroutineContext context;
        private final Function0<Unit> release;

        public Entry(CoroutineContext context, Function0<Unit> release) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(release, "release");
            this.context = context;
            this.release = release;
        }

        public final CoroutineContext getContext() {
            return this.context;
        }

        public final Function0<Unit> getRelease() {
            return this.release;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.mibot.core.resource.ResourceScope$acquire$2, reason: invalid class name */
    /* JADX INFO: compiled from: ResourceScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.resource.ResourceScope$acquire$2", f = "ResourceScope.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ CoroutineContext $context;
        final /* synthetic */ Function1<Continuation<? super T>, Object> $create;
        final /* synthetic */ Function1<T, Unit> $release;
        int label;
        final /* synthetic */ ResourceScope this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super T>, ? extends Object> function1, ResourceScope resourceScope, Function1<? super T, Unit> function2, CoroutineContext coroutineContext, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$create = function1;
            this.this$0 = resourceScope;
            this.$release = function2;
            this.$context = coroutineContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$create, this.this$0, this.$release, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(final Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super T>, Object> function1 = this.$create;
                    this.label = 1;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objInvoke;
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = this.this$0.lock;
            ResourceScope resourceScope = this.this$0;
            CoroutineContext coroutineContext = this.$context;
            final Function1<T, Unit> function2 = this.$release;
            synchronized (obj2) {
                if (!resourceScope.closed) {
                    resourceScope.entries.add(new Entry(coroutineContext, new Function0() { // from class: com.mibot.core.resource.ResourceScope$acquire$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ResourceScope.AnonymousClass2.invokeSuspend$lambda$1$lambda$0(function2, obj);
                        }
                    }));
                }
                z = true ^ resourceScope.closed;
            }
            if (!z) {
                this.$release.invoke((T) obj);
                throw new IllegalStateException("resource scope already closed");
            }
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(Function1 $release, Object $made) {
            $release.invoke($made);
            return Unit.INSTANCE;
        }
    }

    public final <T> Object acquire(CoroutineContext context, Function1<? super T, Unit> function1, Function1<? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return BuildersKt.withContext(context, new AnonymousClass2(function2, this, function1, context, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:23:0x006b->B:50:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a2 -> B:23:0x006b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a6 -> B:23:0x006b). Please report as a decompilation issue!!! */
    public final Object close(Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        List todo;
        Ref.ObjectRef failure;
        ResourceScope resourceScope;
        Iterator it;
        Throwable it2;
        CoroutineContext coroutineContextPlus;
        C12512 c12512;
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
                synchronized (this.lock) {
                    this.closed = true;
                    todo = CollectionsKt.toList(CollectionsKt.asReversedMutable(this.entries));
                    this.entries.clear();
                }
                Ref.ObjectRef failure2 = new Ref.ObjectRef();
                failure = failure2;
                resourceScope = this;
                it = todo.iterator();
                while (it.hasNext()) {
                    Entry e = (Entry) it.next();
                    coroutineContextPlus = e.getContext().plus(NonCancellable.INSTANCE);
                    c12512 = new C12512(e, null);
                    anonymousClass1.L$0 = resourceScope;
                    anonymousClass1.L$1 = failure;
                    anonymousClass1.L$2 = it;
                    anonymousClass1.label = 1;
                    if (BuildersKt.withContext(coroutineContextPlus, c12512, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                it2 = (Throwable) failure.element;
                if (it2 == null) {
                    throw it2;
                }
                return Unit.INSTANCE;
            case 1:
                it = (Iterator) anonymousClass1.L$2;
                failure = (Ref.ObjectRef) anonymousClass1.L$1;
                resourceScope = (ResourceScope) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                } catch (Throwable th) {
                    Throwable th2 = (Throwable) failure.element;
                    if (th2 != null) {
                        ExceptionsKt.addSuppressed(th2, th);
                    } else {
                        failure.element = th;
                    }
                }
                while (it.hasNext()) {
                    Entry e2 = (Entry) it.next();
                    coroutineContextPlus = e2.getContext().plus(NonCancellable.INSTANCE);
                    c12512 = new C12512(e2, null);
                    anonymousClass1.L$0 = resourceScope;
                    anonymousClass1.L$1 = failure;
                    anonymousClass1.L$2 = it;
                    anonymousClass1.label = 1;
                    if (BuildersKt.withContext(coroutineContextPlus, c12512, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                it2 = (Throwable) failure.element;
                if (it2 == null) {
                    throw it2;
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.resource.ResourceScope$close$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ResourceScope.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.resource.ResourceScope$close$2", f = "ResourceScope.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C12512 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Entry $e;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12512(Entry entry, Continuation<? super C12512> continuation) {
            super(2, continuation);
            this.$e = entry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12512(this.$e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12512) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$e.getRelease().invoke();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
