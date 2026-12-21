package com.openminis.app.sandbox.offload;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechProviderBridge.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/offload/CaptureOutcome;", "", "<init>", "()V", "Ok", "Failed", "Cancelled", "Lcom/openminis/app/sandbox/offload/CaptureOutcome$Cancelled;", "Lcom/openminis/app/sandbox/offload/CaptureOutcome$Failed;", "Lcom/openminis/app/sandbox/offload/CaptureOutcome$Ok;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CaptureOutcome {
    public static final int $stable = 0;

    public /* synthetic */ CaptureOutcome(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: SpeechProviderBridge.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/sandbox/offload/CaptureOutcome$Ok;", "Lcom/openminis/app/sandbox/offload/CaptureOutcome;", "wav", "", "seconds", "", "<init>", "([BD)V", "getWav", "()[B", "getSeconds", "()D", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Ok extends CaptureOutcome {
        public static final int $stable = 8;
        private final double seconds;
        private final byte[] wav;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ok(byte[] wav, double seconds) {
            super(null);
            Intrinsics.checkNotNullParameter(wav, "wav");
            this.wav = wav;
            this.seconds = seconds;
        }

        public final double getSeconds() {
            return this.seconds;
        }

        public final byte[] getWav() {
            return this.wav;
        }
    }

    private CaptureOutcome() {
    }

    /* JADX INFO: compiled from: SpeechProviderBridge.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/offload/CaptureOutcome$Failed;", "Lcom/openminis/app/sandbox/offload/CaptureOutcome;", "code", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMessage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failed extends CaptureOutcome {
        public static final int $stable = 0;
        private final String code;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(String code, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = code;
            this.message = message;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: SpeechProviderBridge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/sandbox/offload/CaptureOutcome$Cancelled;", "Lcom/openminis/app/sandbox/offload/CaptureOutcome;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Cancelled extends CaptureOutcome {
        public static final int $stable = 0;
        public static final Cancelled INSTANCE = new Cancelled();

        private Cancelled() {
            super(null);
        }
    }
}
