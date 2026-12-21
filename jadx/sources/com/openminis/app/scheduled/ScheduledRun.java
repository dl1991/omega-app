package com.openminis.app.scheduled;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledTask.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledRun;", "", "firedAt", "", "sessionId", "", "preview", "ok", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Z)V", "getFiredAt", "()J", "getSessionId", "()Ljava/lang/String;", "getPreview", "getOk", "()Z", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScheduledRun {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long firedAt;
    private final boolean ok;
    private final String preview;
    private final String sessionId;

    public static /* synthetic */ ScheduledRun copy$default(ScheduledRun scheduledRun, long j, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = scheduledRun.firedAt;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = scheduledRun.sessionId;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = scheduledRun.preview;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            z = scheduledRun.ok;
        }
        return scheduledRun.copy(j2, str3, str4, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getFiredAt() {
        return this.firedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getOk() {
        return this.ok;
    }

    public final ScheduledRun copy(long firedAt, String sessionId, String preview, boolean ok) {
        return new ScheduledRun(firedAt, sessionId, preview, ok);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduledRun)) {
            return false;
        }
        ScheduledRun scheduledRun = (ScheduledRun) other;
        return this.firedAt == scheduledRun.firedAt && Intrinsics.areEqual(this.sessionId, scheduledRun.sessionId) && Intrinsics.areEqual(this.preview, scheduledRun.preview) && this.ok == scheduledRun.ok;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.firedAt) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode())) * 31) + (this.preview != null ? this.preview.hashCode() : 0)) * 31) + Boolean.hashCode(this.ok);
    }

    public String toString() {
        return "ScheduledRun(firedAt=" + this.firedAt + ", sessionId=" + this.sessionId + ", preview=" + this.preview + ", ok=" + this.ok + ")";
    }

    public ScheduledRun(long firedAt, String sessionId, String preview, boolean ok) {
        this.firedAt = firedAt;
        this.sessionId = sessionId;
        this.preview = preview;
        this.ok = ok;
    }

    public final long getFiredAt() {
        return this.firedAt;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
        $this$toJson_u24lambda_u240.put("firedAt", this.firedAt);
        if (this.sessionId != null) {
            $this$toJson_u24lambda_u240.put("sessionId", this.sessionId);
        }
        if (this.preview != null) {
            $this$toJson_u24lambda_u240.put("preview", this.preview);
        }
        $this$toJson_u24lambda_u240.put("ok", this.ok);
        return $this$toJson_u24lambda_u240;
    }

    /* JADX INFO: compiled from: ScheduledTask.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledRun$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/scheduled/ScheduledRun;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ScheduledRun fromJson(JSONObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return new ScheduledRun(o.optLong("firedAt"), o.has("sessionId") ? o.optString("sessionId", null) : null, o.has("preview") ? o.optString("preview", null) : null, o.optBoolean("ok", true));
        }
    }
}
