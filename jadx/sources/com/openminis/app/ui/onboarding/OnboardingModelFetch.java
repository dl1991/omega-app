package com.openminis.app.ui.onboarding;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: OnboardingModelFetch.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052$\u0010\f\u001a \b\u0001\u0012\u0004\u0012\u0002H\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/onboarding/OnboardingModelFetch;", "", "<init>", "()V", "TIMEOUT_MS", "", "run", "Lcom/openminis/app/ui/onboarding/OnboardingModelFetch$Result;", ExifInterface.GPS_DIRECTION_TRUE, "targets", "", "timeoutMs", "fetch", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/util/List;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnboardingModelFetch {
    public static final int $stable = 0;
    public static final OnboardingModelFetch INSTANCE = new OnboardingModelFetch();
    public static final long TIMEOUT_MS = 20000;

    /* JADX INFO: renamed from: com.openminis.app.ui.onboarding.OnboardingModelFetch$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingModelFetch.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.onboarding.OnboardingModelFetch", f = "OnboardingModelFetch.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "run", n = {"errors"}, s = {"L$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardingModelFetch.this.run(null, 0L, null, this);
        }
    }

    private OnboardingModelFetch() {
    }

    /* JADX INFO: compiled from: OnboardingModelFetch.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/onboarding/OnboardingModelFetch$Result;", "", "errors", "", "", "timedOut", "", "<init>", "(Ljava/util/List;Z)V", "getErrors", "()Ljava/util/List;", "getTimedOut", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final List<String> errors;
        private final boolean timedOut;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.errors;
            }
            if ((i & 2) != 0) {
                z = result.timedOut;
            }
            return result.copy(list, z);
        }

        public final List<String> component1() {
            return this.errors;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getTimedOut() {
            return this.timedOut;
        }

        public final Result copy(List<String> errors, boolean timedOut) {
            Intrinsics.checkNotNullParameter(errors, "errors");
            return new Result(errors, timedOut);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.errors, result.errors) && this.timedOut == result.timedOut;
        }

        public int hashCode() {
            return (this.errors.hashCode() * 31) + Boolean.hashCode(this.timedOut);
        }

        public String toString() {
            return "Result(errors=" + this.errors + ", timedOut=" + this.timedOut + ")";
        }

        public Result(List<String> errors, boolean timedOut) {
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.errors = errors;
            this.timedOut = timedOut;
        }

        public final List<String> getErrors() {
            return this.errors;
        }

        public final boolean getTimedOut() {
            return this.timedOut;
        }
    }

    public static /* synthetic */ Object run$default(OnboardingModelFetch onboardingModelFetch, List list, long j, Function2 function2, Continuation continuation, int i, Object obj) {
        long j2;
        if ((i & 2) == 0) {
            j2 = j;
        } else {
            j2 = 20000;
        }
        return onboardingModelFetch.run(list, j2, function2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object run(List<? extends T> list, long timeoutMs, Function2<? super T, ? super Continuation<? super String>, ? extends Object> function2, Continuation<? super Result> continuation) {
        AnonymousClass1 anonymousClass1;
        List errors;
        Object objWithTimeoutOrNull;
        List list2;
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
                errors = Collections.synchronizedList(new ArrayList());
                OnboardingModelFetch$run$finished$1 onboardingModelFetch$run$finished$1 = new OnboardingModelFetch$run$finished$1(list, function2, errors, null);
                anonymousClass1.L$0 = errors;
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(timeoutMs, onboardingModelFetch$run$finished$1, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                List errors2 = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                errors = errors2;
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Boolean finished = (Boolean) objWithTimeoutOrNull;
        Intrinsics.checkNotNull(errors);
        synchronized (errors) {
            list2 = CollectionsKt.toList(errors);
        }
        return new Result(list2, finished == null);
    }
}
