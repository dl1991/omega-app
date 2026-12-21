package com.openminis.app.sandbox.offload;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechProviderBridge.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/offload/DecodeOutcome;", "", "<init>", "()V", "Ok", "Failed", "Lcom/openminis/app/sandbox/offload/DecodeOutcome$Failed;", "Lcom/openminis/app/sandbox/offload/DecodeOutcome$Ok;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DecodeOutcome {
    public static final int $stable = 0;

    public /* synthetic */ DecodeOutcome(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: SpeechProviderBridge.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/sandbox/offload/DecodeOutcome$Ok;", "Lcom/openminis/app/sandbox/offload/DecodeOutcome;", "wav", "", "seconds", "", "format", "Lcom/openminis/app/sandbox/offload/SpeechAudio$Format;", "decoded", "", "<init>", "([BLjava/lang/Double;Lcom/openminis/app/sandbox/offload/SpeechAudio$Format;Z)V", "getWav", "()[B", "getSeconds", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getFormat", "()Lcom/openminis/app/sandbox/offload/SpeechAudio$Format;", "getDecoded", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Ok extends DecodeOutcome {
        public static final int $stable = 8;
        private final boolean decoded;
        private final SpeechAudio.Format format;
        private final Double seconds;
        private final byte[] wav;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ok(byte[] wav, Double seconds, SpeechAudio.Format format, boolean decoded) {
            super(null);
            Intrinsics.checkNotNullParameter(wav, "wav");
            Intrinsics.checkNotNullParameter(format, "format");
            this.wav = wav;
            this.seconds = seconds;
            this.format = format;
            this.decoded = decoded;
        }

        public final boolean getDecoded() {
            return this.decoded;
        }

        public final SpeechAudio.Format getFormat() {
            return this.format;
        }

        public final Double getSeconds() {
            return this.seconds;
        }

        public final byte[] getWav() {
            return this.wav;
        }
    }

    private DecodeOutcome() {
    }

    /* JADX INFO: compiled from: SpeechProviderBridge.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/offload/DecodeOutcome$Failed;", "Lcom/openminis/app/sandbox/offload/DecodeOutcome;", "code", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMessage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failed extends DecodeOutcome {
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
}
