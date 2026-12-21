package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebPort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/cap/web/EvalJs;", "", "Ok", "Failed", "Lcom/mibot/core/cap/web/EvalJs$Failed;", "Lcom/mibot/core/cap/web/EvalJs$Ok;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EvalJs {

    /* JADX INFO: compiled from: WebPort.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/cap/web/EvalJs$Ok;", "Lcom/mibot/core/cap/web/EvalJs;", "json", "", "truncated", "", "fresh", "<init>", "(Ljava/lang/String;ZZ)V", "getJson", "()Ljava/lang/String;", "getTruncated", "()Z", "getFresh", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ok implements EvalJs {
        private final boolean fresh;
        private final String json;
        private final boolean truncated;

        public static /* synthetic */ Ok copy$default(Ok ok, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ok.json;
            }
            if ((i & 2) != 0) {
                z = ok.truncated;
            }
            if ((i & 4) != 0) {
                z2 = ok.fresh;
            }
            return ok.copy(str, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getJson() {
            return this.json;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getTruncated() {
            return this.truncated;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getFresh() {
            return this.fresh;
        }

        public final Ok copy(String json, boolean truncated, boolean fresh) {
            Intrinsics.checkNotNullParameter(json, "json");
            return new Ok(json, truncated, fresh);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ok)) {
                return false;
            }
            Ok ok = (Ok) other;
            return Intrinsics.areEqual(this.json, ok.json) && this.truncated == ok.truncated && this.fresh == ok.fresh;
        }

        public int hashCode() {
            return (((this.json.hashCode() * 31) + Boolean.hashCode(this.truncated)) * 31) + Boolean.hashCode(this.fresh);
        }

        public String toString() {
            return "Ok(json=" + this.json + ", truncated=" + this.truncated + ", fresh=" + this.fresh + ")";
        }

        public Ok(String json, boolean truncated, boolean fresh) {
            Intrinsics.checkNotNullParameter(json, "json");
            this.json = json;
            this.truncated = truncated;
            this.fresh = fresh;
        }

        public /* synthetic */ Ok(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? false : z2);
        }

        public final boolean getFresh() {
            return this.fresh;
        }

        public final String getJson() {
            return this.json;
        }

        public final boolean getTruncated() {
            return this.truncated;
        }
    }

    /* JADX INFO: compiled from: WebPort.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/cap/web/EvalJs$Failed;", "Lcom/mibot/core/cap/web/EvalJs;", "error", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements EvalJs {
        private final String error;
        private final String message;

        public static /* synthetic */ Failed copy$default(Failed failed, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.error;
            }
            if ((i & 2) != 0) {
                str2 = failed.message;
            }
            return failed.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Failed copy(String error, String message) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Failed(error, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.error, failed.error) && Intrinsics.areEqual(this.message, failed.message);
        }

        public int hashCode() {
            return (this.error.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ", message=" + this.message + ")";
        }

        public Failed(String error, String message) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(message, "message");
            this.error = error;
            this.message = message;
        }

        public final String getError() {
            return this.error;
        }

        public final String getMessage() {
            return this.message;
        }
    }
}
