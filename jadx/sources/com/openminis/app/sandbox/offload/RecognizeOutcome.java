package com.openminis.app.sandbox.offload;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechSystem.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "", "<init>", "()V", "recognizer", "", "getRecognizer", "()Ljava/lang/String;", "Success", "Failure", "Timeout", "CreationFailed", "Cancelled", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Cancelled;", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome$CreationFailed;", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Failure;", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Success;", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Timeout;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class RecognizeOutcome {
    public static final int $stable = 0;

    public /* synthetic */ RecognizeOutcome(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getRecognizer();

    private RecognizeOutcome() {
    }

    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Success;", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "texts", "", "", "confidences", "", "recognizer", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getTexts", "()Ljava/util/List;", "getConfidences", "getRecognizer", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success extends RecognizeOutcome {
        public static final int $stable = 8;
        private final List<Float> confidences;
        private final String recognizer;
        private final List<String> texts;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, List list2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = success.texts;
            }
            if ((i & 2) != 0) {
                list2 = success.confidences;
            }
            if ((i & 4) != 0) {
                str = success.recognizer;
            }
            return success.copy(list, list2, str);
        }

        public final List<String> component1() {
            return this.texts;
        }

        public final List<Float> component2() {
            return this.confidences;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRecognizer() {
            return this.recognizer;
        }

        public final Success copy(List<String> texts, List<Float> confidences, String recognizer) {
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            return new Success(texts, confidences, recognizer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.texts, success.texts) && Intrinsics.areEqual(this.confidences, success.confidences) && Intrinsics.areEqual(this.recognizer, success.recognizer);
        }

        public int hashCode() {
            return (((this.texts.hashCode() * 31) + (this.confidences == null ? 0 : this.confidences.hashCode())) * 31) + this.recognizer.hashCode();
        }

        public String toString() {
            return "Success(texts=" + this.texts + ", confidences=" + this.confidences + ", recognizer=" + this.recognizer + ")";
        }

        public final List<String> getTexts() {
            return this.texts;
        }

        public final List<Float> getConfidences() {
            return this.confidences;
        }

        @Override // com.openminis.app.sandbox.offload.RecognizeOutcome
        public String getRecognizer() {
            return this.recognizer;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<String> texts, List<Float> list, String recognizer) {
            super(null);
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            this.texts = texts;
            this.confidences = list;
            this.recognizer = recognizer;
        }
    }

    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Failure;", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "code", "", "recognizer", "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "getRecognizer", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failure extends RecognizeOutcome {
        public static final int $stable = 0;
        private final int code;
        private final String recognizer;

        public static /* synthetic */ Failure copy$default(Failure failure, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = failure.code;
            }
            if ((i2 & 2) != 0) {
                str = failure.recognizer;
            }
            return failure.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRecognizer() {
            return this.recognizer;
        }

        public final Failure copy(int code, String recognizer) {
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            return new Failure(code, recognizer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return this.code == failure.code && Intrinsics.areEqual(this.recognizer, failure.recognizer);
        }

        public int hashCode() {
            return (Integer.hashCode(this.code) * 31) + this.recognizer.hashCode();
        }

        public String toString() {
            return "Failure(code=" + this.code + ", recognizer=" + this.recognizer + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(int code, String recognizer) {
            super(null);
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            this.code = code;
            this.recognizer = recognizer;
        }

        public final int getCode() {
            return this.code;
        }

        @Override // com.openminis.app.sandbox.offload.RecognizeOutcome
        public String getRecognizer() {
            return this.recognizer;
        }
    }

    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Timeout;", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "seconds", "", "recognizer", "", "<init>", "(JLjava/lang/String;)V", "getSeconds", "()J", "getRecognizer", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Timeout extends RecognizeOutcome {
        public static final int $stable = 0;
        private final String recognizer;
        private final long seconds;

        public static /* synthetic */ Timeout copy$default(Timeout timeout, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = timeout.seconds;
            }
            if ((i & 2) != 0) {
                str = timeout.recognizer;
            }
            return timeout.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSeconds() {
            return this.seconds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRecognizer() {
            return this.recognizer;
        }

        public final Timeout copy(long seconds, String recognizer) {
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            return new Timeout(seconds, recognizer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Timeout)) {
                return false;
            }
            Timeout timeout = (Timeout) other;
            return this.seconds == timeout.seconds && Intrinsics.areEqual(this.recognizer, timeout.recognizer);
        }

        public int hashCode() {
            return (Long.hashCode(this.seconds) * 31) + this.recognizer.hashCode();
        }

        public String toString() {
            return "Timeout(seconds=" + this.seconds + ", recognizer=" + this.recognizer + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Timeout(long seconds, String recognizer) {
            super(null);
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            this.seconds = seconds;
            this.recognizer = recognizer;
        }

        @Override // com.openminis.app.sandbox.offload.RecognizeOutcome
        public String getRecognizer() {
            return this.recognizer;
        }

        public final long getSeconds() {
            return this.seconds;
        }
    }

    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/sandbox/offload/RecognizeOutcome$CreationFailed;", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "message", "", "recognizer", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getRecognizer", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CreationFailed extends RecognizeOutcome {
        public static final int $stable = 0;
        private final String message;
        private final String recognizer;

        public static /* synthetic */ CreationFailed copy$default(CreationFailed creationFailed, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = creationFailed.message;
            }
            if ((i & 2) != 0) {
                str2 = creationFailed.recognizer;
            }
            return creationFailed.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRecognizer() {
            return this.recognizer;
        }

        public final CreationFailed copy(String message, String recognizer) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            return new CreationFailed(message, recognizer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreationFailed)) {
                return false;
            }
            CreationFailed creationFailed = (CreationFailed) other;
            return Intrinsics.areEqual(this.message, creationFailed.message) && Intrinsics.areEqual(this.recognizer, creationFailed.recognizer);
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.recognizer.hashCode();
        }

        public String toString() {
            return "CreationFailed(message=" + this.message + ", recognizer=" + this.recognizer + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreationFailed(String message, String recognizer) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            this.message = message;
            this.recognizer = recognizer;
        }

        public final String getMessage() {
            return this.message;
        }

        @Override // com.openminis.app.sandbox.offload.RecognizeOutcome
        public String getRecognizer() {
            return this.recognizer;
        }
    }

    /* JADX INFO: compiled from: SpeechSystem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/sandbox/offload/RecognizeOutcome$Cancelled;", "Lcom/openminis/app/sandbox/offload/RecognizeOutcome;", "recognizer", "", "<init>", "(Ljava/lang/String;)V", "getRecognizer", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cancelled extends RecognizeOutcome {
        public static final int $stable = 0;
        private final String recognizer;

        public static /* synthetic */ Cancelled copy$default(Cancelled cancelled, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cancelled.recognizer;
            }
            return cancelled.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRecognizer() {
            return this.recognizer;
        }

        public final Cancelled copy(String recognizer) {
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            return new Cancelled(recognizer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cancelled) && Intrinsics.areEqual(this.recognizer, ((Cancelled) other).recognizer);
        }

        public int hashCode() {
            return this.recognizer.hashCode();
        }

        public String toString() {
            return "Cancelled(recognizer=" + this.recognizer + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cancelled(String recognizer) {
            super(null);
            Intrinsics.checkNotNullParameter(recognizer, "recognizer");
            this.recognizer = recognizer;
        }

        @Override // com.openminis.app.sandbox.offload.RecognizeOutcome
        public String getRecognizer() {
            return this.recognizer;
        }
    }
}
