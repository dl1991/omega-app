package com.openminis.app.speech.correction;

import android.util.Log;
import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.LLMError;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.chat.ChatViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: CorrectionFallback.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003234B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013J&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0018J@\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H 0\u001f\"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00020\n2\u001c\u0010\"\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H 0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010#H\u0082@¢\u0006\u0002\u0010%J|\u0010&\u001a\u0014\u0012\u0004\u0012\u0002H \u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070'\"\u0004\b\u0000\u0010 2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\b\b\u0002\u0010)\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\n2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\t2\"\u0010,\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H 0$\u0012\u0006\u0012\u0004\u0018\u00010\u00010-H\u0086@¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u00065"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionFallback;", "", "<init>", "()V", "TAG", "", "MAX_ATTEMPTS", "", "SAME_MODEL_RETRY_DELAYS_MS", "", "", "getSAME_MODEL_RETRY_DELAYS_MS", "()Ljava/util/List;", "order", "Lcom/openminis/app/speech/correction/CorrectionModel;", "sub", "Lcom/openminis/app/data/model/ModelEntry;", "primary", "subStrategy", "Lcom/openminis/app/data/model/FallbackStrategy;", "primaryStrategy", "decide", "Lcom/openminis/app/speech/correction/CorrectionFallback$Action;", "error", "", "strategy", "retriesSoFar", "maxRetries", "routeClass", "t", "bounded", "Lcom/openminis/app/speech/correction/CorrectionFallback$Call;", "R", "budgetMs", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lkotlin/Triple;", "models", "maxAttempts", "callBudgetMs", "retryDelaysMs", "attempt", "Lkotlin/Function2;", "(Ljava/util/List;IJLjava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "log", "", "line", "Action", "Attempt", "Call", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CorrectionFallback {
    public static final int $stable;
    public static final CorrectionFallback INSTANCE = new CorrectionFallback();
    public static final int MAX_ATTEMPTS = 3;
    private static final List<Long> SAME_MODEL_RETRY_DELAYS_MS;
    private static final String TAG = "CorrectionFallback";

    /* JADX INFO: compiled from: CorrectionFallback.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.RETRY_SAME.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Action.NEXT_MODEL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Action.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.CorrectionFallback$bounded$1, reason: invalid class name */
    /* JADX INFO: compiled from: CorrectionFallback.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.CorrectionFallback", f = "CorrectionFallback.kt", i = {0}, l = {ConfigOffloadHandler.EXIT_USER_REJECTED}, m = "bounded", n = {"work"}, s = {"L$0"})
    static final class AnonymousClass1<R> extends ContinuationImpl {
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
            return CorrectionFallback.this.bounded(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.CorrectionFallback$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CorrectionFallback.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.CorrectionFallback", f = "CorrectionFallback.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {168, 200}, m = "run", n = {"this", "retryDelaysMs", "attempt", "tries", "failures", "model", "n", "id", "callBudgetMs", "index", "more", "retries", "this", "retryDelaysMs", "attempt", "tries", "failures", "model", "n", "id", "callBudgetMs", "index", "more", "retries"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "J$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "J$0", "I$1", "I$2", "I$3"})
    static final class C17351<R> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C17351(Continuation<? super C17351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CorrectionFallback.this.run(null, 0, 0L, null, null, this);
        }
    }

    private CorrectionFallback() {
    }

    public final List<Long> getSAME_MODEL_RETRY_DELAYS_MS() {
        return SAME_MODEL_RETRY_DELAYS_MS;
    }

    static {
        int[] $this$map$iv = ChatViewModel.INSTANCE.getAUTO_RETRY_DELAYS_SEC$app_githubDebug();
        Collection destination$iv$iv = new ArrayList($this$map$iv.length);
        for (int item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(Long.valueOf(((long) item$iv$iv) * 1000));
        }
        SAME_MODEL_RETRY_DELAYS_MS = (List) destination$iv$iv;
        $stable = 8;
    }

    public static /* synthetic */ List order$default(CorrectionFallback correctionFallback, List list, List list2, FallbackStrategy fallbackStrategy, FallbackStrategy fallbackStrategy2, int i, Object obj) {
        if ((i & 4) != 0) {
            fallbackStrategy = FallbackStrategy.f142default;
        }
        if ((i & 8) != 0) {
            fallbackStrategy2 = FallbackStrategy.f142default;
        }
        return correctionFallback.order(list, list2, fallbackStrategy, fallbackStrategy2);
    }

    public final List<CorrectionModel> order(List<ModelEntry> sub, List<ModelEntry> primary, FallbackStrategy subStrategy, FallbackStrategy primaryStrategy) {
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(subStrategy, "subStrategy");
        Intrinsics.checkNotNullParameter(primaryStrategy, "primaryStrategy");
        HashSet seen = new HashSet();
        List out = new ArrayList();
        for (ModelEntry e : sub) {
            if (seen.add(e.getId())) {
                out.add(new CorrectionModel(e, "sub", subStrategy));
            }
        }
        for (ModelEntry e2 : primary) {
            if (seen.add(e2.getId())) {
                out.add(new CorrectionModel(e2, "primary", primaryStrategy));
            }
        }
        return out;
    }

    /* JADX INFO: compiled from: CorrectionFallback.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionFallback$Action;", "", "<init>", "(Ljava/lang/String;I)V", "RETRY_SAME", "NEXT_MODEL", "STOP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Action {
        RETRY_SAME,
        NEXT_MODEL,
        STOP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x004d  */
    public final Action decide(Throwable error, FallbackStrategy strategy, int retriesSoFar, int maxRetries) {
        boolean worthSwitching;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (strategy == FallbackStrategy.always) {
            return Action.NEXT_MODEL;
        }
        LLMError err = error instanceof LLMError ? (LLMError) error : null;
        if (((err instanceof LLMError.NetworkError) || (err instanceof LLMError.TransientError)) && retriesSoFar < maxRetries) {
            return Action.RETRY_SAME;
        }
        if (!(err instanceof LLMError.RateLimited)) {
            if (!(err != null && err.isHttpServerError())) {
                worthSwitching = err != null && err.isFallbackable();
            }
        }
        return worthSwitching ? Action.NEXT_MODEL : Action.STOP;
    }

    public final String routeClass(Throwable t) {
        Intrinsics.checkNotNullParameter(t, "t");
        LLMError err = t instanceof LLMError ? (LLMError) t : null;
        if (err == null) {
            return "other";
        }
        if (err.isFallbackable() || err.isHttpServerError()) {
            return "fallbackable";
        }
        return err.isRetryable() ? "retryable" : "other";
    }

    /* JADX INFO: compiled from: CorrectionFallback.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionFallback$Attempt;", "", "model", "Lcom/openminis/app/speech/correction/CorrectionModel;", "error", "", "<init>", "(Lcom/openminis/app/speech/correction/CorrectionModel;Ljava/lang/Throwable;)V", "getModel", "()Lcom/openminis/app/speech/correction/CorrectionModel;", "getError", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Attempt {
        public static final int $stable = 8;
        private final Throwable error;
        private final CorrectionModel model;

        public static /* synthetic */ Attempt copy$default(Attempt attempt, CorrectionModel correctionModel, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                correctionModel = attempt.model;
            }
            if ((i & 2) != 0) {
                th = attempt.error;
            }
            return attempt.copy(correctionModel, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CorrectionModel getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final Attempt copy(CorrectionModel model, Throwable error) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(error, "error");
            return new Attempt(model, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attempt)) {
                return false;
            }
            Attempt attempt = (Attempt) other;
            return Intrinsics.areEqual(this.model, attempt.model) && Intrinsics.areEqual(this.error, attempt.error);
        }

        public int hashCode() {
            return (this.model.hashCode() * 31) + this.error.hashCode();
        }

        public String toString() {
            return "Attempt(model=" + this.model + ", error=" + this.error + ")";
        }

        public Attempt(CorrectionModel model, Throwable error) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(error, "error");
            this.model = model;
            this.error = error;
        }

        public final Throwable getError() {
            return this.error;
        }

        public final CorrectionModel getModel() {
            return this.model;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CorrectionFallback.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionFallback$Call;", "R", "", "<init>", "()V", "Answered", "Failed", "TimedOut", "Lcom/openminis/app/speech/correction/CorrectionFallback$Call$Answered;", "Lcom/openminis/app/speech/correction/CorrectionFallback$Call$Failed;", "Lcom/openminis/app/speech/correction/CorrectionFallback$Call$TimedOut;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static abstract class Call<R> {
        public /* synthetic */ Call(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: CorrectionFallback.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionFallback$Call$Answered;", "R", "Lcom/openminis/app/speech/correction/CorrectionFallback$Call;", "value", "<init>", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Answered<R> extends Call<R> {
            public static final int $stable = 0;
            private final R value;

            public Answered(R r) {
                super(null);
                this.value = r;
            }

            public final R getValue() {
                return this.value;
            }
        }

        private Call() {
        }

        /* JADX INFO: compiled from: CorrectionFallback.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionFallback$Call$Failed;", "Lcom/openminis/app/speech/correction/CorrectionFallback$Call;", "", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failed extends Call {
            public static final int $stable = 8;
            private final Throwable error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(Throwable error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final Throwable getError() {
                return this.error;
            }
        }

        /* JADX INFO: compiled from: CorrectionFallback.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionFallback$Call$TimedOut;", "Lcom/openminis/app/speech/correction/CorrectionFallback$Call;", "", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class TimedOut extends Call {
            public static final int $stable = 0;
            public static final TimedOut INSTANCE = new TimedOut();

            private TimedOut() {
                super(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x007c A[Catch: CancellationException -> 0x0089, TryCatch #1 {CancellationException -> 0x0089, blocks: (B:21:0x0077, B:23:0x007c, B:25:0x0084, B:18:0x0065), top: B:33:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0084 A[Catch: CancellationException -> 0x0089, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0089, blocks: (B:21:0x0077, B:23:0x007c, B:25:0x0084, B:18:0x0065), top: B:33:0x0065 }] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final <R> Object bounded(long budgetMs, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super Call<? extends R>> continuation) {
        AnonymousClass1 anonymousClass1;
        Deferred work;
        Object objWithTimeoutOrNull;
        Deferred work2;
        CancellationException e;
        Call call;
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
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                work = BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new CorrectionFallback$bounded$work$1(function1, null), 3, null);
                try {
                    CorrectionFallback$bounded$call$1 correctionFallback$bounded$call$1 = new CorrectionFallback$bounded$call$1(work, null);
                    anonymousClass2.L$0 = work;
                    anonymousClass2.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(budgetMs, correctionFallback$bounded$call$1, anonymousClass2);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    call = (Call) objWithTimeoutOrNull;
                    if (call == null) {
                        Job.DefaultImpls.cancel$default((Job) work, (CancellationException) null, 1, (Object) null);
                    }
                    if (call == null) {
                        return Call.TimedOut.INSTANCE;
                    }
                    return call;
                } catch (CancellationException e2) {
                    e = e2;
                    work2 = work;
                    Job.DefaultImpls.cancel$default((Job) work2, (CancellationException) null, 1, (Object) null);
                    throw e;
                }
            case 1:
                work2 = (Deferred) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    work = work2;
                    objWithTimeoutOrNull = $result;
                    call = (Call) objWithTimeoutOrNull;
                    if (call == null) {
                        Job.DefaultImpls.cancel$default((Job) work, (CancellationException) null, 1, (Object) null);
                    }
                    if (call == null) {
                        return Call.TimedOut.INSTANCE;
                    }
                    return call;
                } catch (CancellationException e3) {
                    e = e3;
                    Job.DefaultImpls.cancel$default((Job) work2, (CancellationException) null, 1, (Object) null);
                    throw e;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:27:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:30:0x0233 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0234  */
    /* JADX WARN: Code duplicated, block: B:34:0x0256 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0258  */
    /* JADX WARN: Code duplicated, block: B:38:0x029b  */
    /* JADX WARN: Code duplicated, block: B:40:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:47:0x0302  */
    /* JADX WARN: Code duplicated, block: B:49:0x0314  */
    /* JADX WARN: Code duplicated, block: B:51:0x0327  */
    /* JADX WARN: Code duplicated, block: B:52:0x0349  */
    /* JADX WARN: Code duplicated, block: B:54:0x0351  */
    /* JADX WARN: Code duplicated, block: B:55:0x036f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0372  */
    /* JADX WARN: Code duplicated, block: B:60:0x038f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0398  */
    /* JADX WARN: Code duplicated, block: B:70:0x043a  */
    /* JADX WARN: Code duplicated, block: B:72:0x047d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x047e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x047e -> B:74:0x049a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final <R> java.lang.Object run(java.util.List<com.openminis.app.speech.correction.CorrectionModel> r28, int r29, long r30, java.util.List<java.lang.Long> r32, kotlin.jvm.functions.Function2<? super com.openminis.app.speech.correction.CorrectionModel, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r33, kotlin.coroutines.Continuation<? super kotlin.Triple<? extends R, com.openminis.app.speech.correction.CorrectionModel, java.lang.Integer>> r34) {
        /*
            Method dump skipped, instruction units count: 1264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.speech.correction.CorrectionFallback.run(java.util.List, int, long, java.util.List, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void log(String line) {
        Log.i(TAG, line);
    }
}
