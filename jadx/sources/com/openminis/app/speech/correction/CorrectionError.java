package com.openminis.app.speech.correction;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CorrectionStrategy.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0004\u0007\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "NoModelAvailable", "EmptyResponse", "ModelTimedOut", "AllModelsFailed", "Lcom/openminis/app/speech/correction/CorrectionError$AllModelsFailed;", "Lcom/openminis/app/speech/correction/CorrectionError$EmptyResponse;", "Lcom/openminis/app/speech/correction/CorrectionError$ModelTimedOut;", "Lcom/openminis/app/speech/correction/CorrectionError$NoModelAvailable;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CorrectionError extends Exception {
    public static final int $stable = 0;

    public /* synthetic */ CorrectionError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionError$NoModelAvailable;", "Lcom/openminis/app/speech/correction/CorrectionError;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NoModelAvailable extends CorrectionError {
        public static final int $stable = 0;
        public static final NoModelAvailable INSTANCE = new NoModelAvailable();

        private NoModelAvailable() {
            super("no correction model configured", null);
        }
    }

    private CorrectionError(String message) {
        super(message);
    }

    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionError$EmptyResponse;", "Lcom/openminis/app/speech/correction/CorrectionError;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EmptyResponse extends CorrectionError {
        public static final int $stable = 0;
        public static final EmptyResponse INSTANCE = new EmptyResponse();

        private EmptyResponse() {
            super("model returned nothing usable", null);
        }
    }

    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionError$ModelTimedOut;", "Lcom/openminis/app/speech/correction/CorrectionError;", "budgetMs", "", "<init>", "(J)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ModelTimedOut extends CorrectionError {
        public static final int $stable = 0;

        public ModelTimedOut(long budgetMs) {
            super("timed out after " + budgetMs + "ms", null);
        }
    }

    /* JADX INFO: compiled from: CorrectionStrategy.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/speech/correction/CorrectionError$AllModelsFailed;", "Lcom/openminis/app/speech/correction/CorrectionError;", "attempts", "", "Lcom/openminis/app/speech/correction/CorrectionFallback$Attempt;", "<init>", "(Ljava/util/List;)V", "getAttempts", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AllModelsFailed extends CorrectionError {
        public static final int $stable = 8;
        private final List<CorrectionFallback.Attempt> attempts;

        /* JADX WARN: Illegal instructions before constructor call */
        public AllModelsFailed(List<CorrectionFallback.Attempt> attempts) {
            Throwable error;
            String message;
            Intrinsics.checkNotNullParameter(attempts, "attempts");
            CorrectionFallback.Attempt attempt = (CorrectionFallback.Attempt) CollectionsKt.lastOrNull((List) attempts);
            super((attempt == null || (error = attempt.getError()) == null || (message = error.getMessage()) == null) ? "every correction model failed" : message, null);
            this.attempts = attempts;
        }

        public final List<CorrectionFallback.Attempt> getAttempts() {
            return this.attempts;
        }
    }
}
