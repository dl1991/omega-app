package com.openminis.app.quota;

import androidx.exifinterface.media.ExifInterface;
import com.openminis.app.agent.userask.UserAskDeferred;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: QuotaPersistence.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u0004\b\u0001\u0010\u00032\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ4\u0010\u0010\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u00002\u001c\u0010\u0011\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\b\u001a*\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\n0\tj\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/quota/QuotaSingleFlight;", "K", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "inFlight", "Ljava/util/HashMap;", "Lkotlinx/coroutines/Deferred;", "Lkotlin/collections/HashMap;", "isRunning", "", "key", "(Ljava/lang/Object;)Z", "run", "operation", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuotaSingleFlight<K, V> {
    public static final int $stable = 8;
    private final HashMap<K, Deferred<V>> inFlight;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: com.openminis.app.quota.QuotaSingleFlight$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuotaPersistence.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.quota.QuotaSingleFlight", f = "QuotaPersistence.kt", i = {0, 0, 0}, l = {84}, m = "run", n = {"this", "key", UserAskDeferred.STATUS}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ QuotaSingleFlight<K, V> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(QuotaSingleFlight<K, V> quotaSingleFlight, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = quotaSingleFlight;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.run(null, null, this);
        }
    }

    public QuotaSingleFlight(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.inFlight = new HashMap<>();
    }

    public final boolean isRunning(K key) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.inFlight) {
            zContainsKey = this.inFlight.containsKey(key);
        }
        return zContainsKey;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v6, types: [kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object run(K k, Function1<? super Continuation<? super V>, ? extends Object> function1, Continuation<? super V> continuation) {
        AnonymousClass1 anonymousClass1;
        QuotaSingleFlight<K, V> quotaSingleFlight;
        Object obj;
        Deferred<V> deferredAsync$default;
        Object objAwait;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj2 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r5 = anonymousClass2.label;
        try {
            switch (r5) {
                case 0:
                    ResultKt.throwOnFailure(obj2);
                    quotaSingleFlight = this;
                    obj = k;
                    synchronized (quotaSingleFlight.inFlight) {
                        deferredAsync$default = quotaSingleFlight.inFlight.get(obj);
                        if (deferredAsync$default == null) {
                            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(quotaSingleFlight.scope, null, CoroutineStart.LAZY, new QuotaSingleFlight$run$deferred$1$1(function1, null), 1, null);
                            quotaSingleFlight.inFlight.put(obj, deferredAsync$default);
                        }
                        break;
                    }
                    Deferred<V> deferred = deferredAsync$default;
                    deferred.start();
                    anonymousClass2.L$0 = quotaSingleFlight;
                    anonymousClass2.L$1 = obj;
                    anonymousClass2.L$2 = deferred;
                    anonymousClass2.label = 1;
                    objAwait = deferred.await(anonymousClass2);
                    r5 = deferred;
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    Deferred deferred2 = (Deferred) anonymousClass2.L$2;
                    obj = anonymousClass2.L$1;
                    quotaSingleFlight = (QuotaSingleFlight) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj2);
                    objAwait = obj2;
                    r5 = deferred2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            synchronized (quotaSingleFlight.inFlight) {
                if (quotaSingleFlight.inFlight.get(obj) == r5 && r5.isCompleted()) {
                    quotaSingleFlight.inFlight.remove(obj);
                }
                Unit unit = Unit.INSTANCE;
            }
            return objAwait;
        } catch (Throwable th) {
            synchronized (quotaSingleFlight.inFlight) {
                if (quotaSingleFlight.inFlight.get(obj) == r5 && r5.isCompleted()) {
                    quotaSingleFlight.inFlight.remove(obj);
                }
                Unit unit2 = Unit.INSTANCE;
                throw th;
            }
        }
    }
}
