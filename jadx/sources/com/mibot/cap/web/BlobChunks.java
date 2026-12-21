package com.mibot.cap.web;

import com.mibot.core.eval.RunFacts;
import com.openminis.app.provider.StopReasons;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlobChunks.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00060\nj\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/mibot/cap/web/BlobChunks;", "", "declared", "", "maxBytes", "", "chunk", "<init>", "(IJI)V", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", StopReasons.REFUSAL, "", "received", "getReceived", "()I", "complete", "", "getComplete", "()Z", "add", "part", RunFacts.LEGACY_FINISH, "Lcom/mibot/cap/web/BlobChunks$Outcome;", "Outcome", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlobChunks {
    public static final int CHUNK = 1048576;
    public static final String UNREADABLE = "unreadable";
    private final int chunk;
    private final int declared;
    private final long maxBytes;
    private final StringBuilder sb;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BlobChunks.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/web/BlobChunks$Outcome;", "", "Ok", "Failed", "Lcom/mibot/cap/web/BlobChunks$Outcome$Failed;", "Lcom/mibot/cap/web/BlobChunks$Outcome$Ok;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Outcome {

        /* JADX INFO: compiled from: BlobChunks.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/web/BlobChunks$Outcome$Ok;", "Lcom/mibot/cap/web/BlobChunks$Outcome;", "bytes", "", "<init>", "([B)V", "getBytes", "()[B", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements Outcome {
            public static final int $stable = 8;
            private final byte[] bytes;

            public Ok(byte[] bytes) {
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                this.bytes = bytes;
            }

            public final byte[] getBytes() {
                return this.bytes;
            }
        }

        /* JADX INFO: compiled from: BlobChunks.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/web/BlobChunks$Outcome$Failed;", "Lcom/mibot/cap/web/BlobChunks$Outcome;", "error", "", "<init>", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failed implements Outcome {
            public static final int $stable = 0;
            private final String error;

            public Failed(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final String getError() {
                return this.error;
            }
        }
    }

    public BlobChunks(int declared, long maxBytes, int chunk) {
        this.declared = declared;
        this.maxBytes = maxBytes;
        this.chunk = chunk;
        this.sb = new StringBuilder();
    }

    public /* synthetic */ BlobChunks(int i, long j, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, (i3 & 4) != 0 ? 1048576 : i2);
    }

    public final String refusal() {
        if (this.declared < 0) {
            return UNREADABLE;
        }
        if (this.declared > INSTANCE.maxBase64(this.maxBytes)) {
            return WebDownloads.TOO_LARGE;
        }
        return null;
    }

    public final int getReceived() {
        return this.sb.length();
    }

    public final boolean getComplete() {
        return this.sb.length() >= this.declared;
    }

    public final String add(String part) {
        Intrinsics.checkNotNullParameter(part, "part");
        if (part.length() > this.chunk || ((long) this.sb.length()) + ((long) part.length()) > this.declared) {
            return UNREADABLE;
        }
        this.sb.append(part);
        return null;
    }

    public final Outcome finish() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            BlobChunks $this$finish_u24lambda_u240 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Base64.getDecoder().decode($this$finish_u24lambda_u240.sb.toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        byte[] bytes = (byte[]) objM13175constructorimpl;
        if (bytes == null) {
            return new Outcome.Failed(UNREADABLE);
        }
        return ((long) bytes.length) > this.maxBytes ? new Outcome.Failed(WebDownloads.TOO_LARGE) : new Outcome.Ok(bytes);
    }

    /* JADX INFO: compiled from: BlobChunks.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mibot/cap/web/BlobChunks$Companion;", "", "<init>", "()V", "CHUNK", "", "UNREADABLE", "", "maxBase64", "", "maxBytes", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long maxBase64(long maxBytes) {
            return ((((long) 4) * maxBytes) / ((long) 3)) + ((long) 8);
        }
    }
}
