package com.openminis.app.mibot.mail;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013¢\u0006\u0002\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/openminis/app/mibot/mail/ProbeResult;", "", MainScreenWatch.KEY_AT, "", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/mibot/mail/ProbeStatus;", "ms", "detail", "", "<init>", "(JLcom/openminis/app/mibot/mail/ProbeStatus;JLjava/lang/String;)V", "getAt", "()J", "getStatus", "()Lcom/openminis/app/mibot/mail/ProbeStatus;", "getMs", "getDetail", "()Ljava/lang/String;", "toJson", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProbeResult {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long at;
    private final String detail;
    private final long ms;
    private final ProbeStatus status;

    public static /* synthetic */ ProbeResult copy$default(ProbeResult probeResult, long j, ProbeStatus probeStatus, long j2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = probeResult.at;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            probeStatus = probeResult.status;
        }
        ProbeStatus probeStatus2 = probeStatus;
        if ((i & 4) != 0) {
            j2 = probeResult.ms;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            str = probeResult.detail;
        }
        return probeResult.copy(j3, probeStatus2, j4, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProbeStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMs() {
        return this.ms;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    public final ProbeResult copy(long at, ProbeStatus status, long ms, String detail) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new ProbeResult(at, status, ms, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProbeResult)) {
            return false;
        }
        ProbeResult probeResult = (ProbeResult) other;
        return this.at == probeResult.at && this.status == probeResult.status && this.ms == probeResult.ms && Intrinsics.areEqual(this.detail, probeResult.detail);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.at) * 31) + this.status.hashCode()) * 31) + Long.hashCode(this.ms)) * 31) + this.detail.hashCode();
    }

    public String toString() {
        return "ProbeResult(at=" + this.at + ", status=" + this.status + ", ms=" + this.ms + ", detail=" + this.detail + ")";
    }

    public ProbeResult(long at, ProbeStatus status, long ms, String detail) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.at = at;
        this.status = status;
        this.ms = ms;
        this.detail = detail;
    }

    public final long getAt() {
        return this.at;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final long getMs() {
        return this.ms;
    }

    public final ProbeStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/mail/ProbeResult$Companion;", "", "<init>", "()V", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/mibot/mail/ProbeResult;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProbeResult from(JSONObject o) {
            Object objM13175constructorimpl;
            if (o == null) {
                return null;
            }
            long jOptLong = o.optLong(MainScreenWatch.KEY_AT);
            Companion companion = ProbeResult.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                String strOptString = o.optString(NotificationCompat.CATEGORY_STATUS);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(ProbeStatus.valueOf(strOptString));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            ProbeStatus probeStatus = ProbeStatus.ERROR;
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = probeStatus;
            }
            long jOptLong2 = o.optLong("ms");
            String strOptString2 = o.optString("detail");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            return new ProbeResult(jOptLong, (ProbeStatus) objM13175constructorimpl, jOptLong2, strOptString2);
        }
    }

    public final JSONObject toJson() {
        return new JSONObject().put(MainScreenWatch.KEY_AT, this.at).put(NotificationCompat.CATEGORY_STATUS, this.status.name()).put("ms", this.ms).put("detail", this.detail);
    }
}
