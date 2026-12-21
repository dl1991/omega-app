package com.mibot.core.cap.web;

import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkLedger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\b\u0086\b\u0018\u00002\u00020\u0001:\u0001AB\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\t\u00104\u001a\u00020\rHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u000bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¦\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\r2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\bHÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0018¨\u0006B"}, d2 = {"Lcom/mibot/core/cap/web/CapturedResponse;", "", "id", "", ImagesContract.URL, "method", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, NotificationCompat.CATEGORY_STATUS, "", "mime", "size", "", "fromCache", "", "state", "Lcom/mibot/core/cap/web/CapturedResponse$State;", "error", "startedMs", ChatSearchUnits.BODY, "bodyTruncated", "bodyNote", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;ZLcom/mibot/core/cap/web/CapturedResponse$State;Ljava/lang/String;JLjava/lang/String;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getUrl", "getMethod", "getType", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMime", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFromCache", "()Z", "getState", "()Lcom/mibot/core/cap/web/CapturedResponse$State;", "getError", "getStartedMs", "()J", "getBody", "getBodyTruncated", "getBodyNote", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;ZLcom/mibot/core/cap/web/CapturedResponse$State;Ljava/lang/String;JLjava/lang/String;ZLjava/lang/String;)Lcom/mibot/core/cap/web/CapturedResponse;", "equals", "other", "hashCode", "toString", "State", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CapturedResponse {
    private final String body;
    private final String bodyNote;
    private final boolean bodyTruncated;
    private final String error;
    private final boolean fromCache;
    private final String id;
    private final String method;
    private final String mime;
    private final Long size;
    private final long startedMs;
    private final State state;
    private final Integer status;
    private final String type;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getStartedMs() {
        return this.startedMs;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getBodyTruncated() {
        return this.bodyTruncated;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getBodyNote() {
        return this.bodyNote;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getFromCache() {
        return this.fromCache;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final State getState() {
        return this.state;
    }

    public final CapturedResponse copy(String id, String url, String method, String type, Integer status, String mime, Long size, boolean fromCache, State state, String error, long startedMs, String body, boolean bodyTruncated, String bodyNote) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        return new CapturedResponse(id, url, method, type, status, mime, size, fromCache, state, error, startedMs, body, bodyTruncated, bodyNote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapturedResponse)) {
            return false;
        }
        CapturedResponse capturedResponse = (CapturedResponse) other;
        return Intrinsics.areEqual(this.id, capturedResponse.id) && Intrinsics.areEqual(this.url, capturedResponse.url) && Intrinsics.areEqual(this.method, capturedResponse.method) && Intrinsics.areEqual(this.type, capturedResponse.type) && Intrinsics.areEqual(this.status, capturedResponse.status) && Intrinsics.areEqual(this.mime, capturedResponse.mime) && Intrinsics.areEqual(this.size, capturedResponse.size) && this.fromCache == capturedResponse.fromCache && this.state == capturedResponse.state && Intrinsics.areEqual(this.error, capturedResponse.error) && this.startedMs == capturedResponse.startedMs && Intrinsics.areEqual(this.body, capturedResponse.body) && this.bodyTruncated == capturedResponse.bodyTruncated && Intrinsics.areEqual(this.bodyNote, capturedResponse.bodyNote);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.id.hashCode() * 31) + this.url.hashCode()) * 31) + this.method.hashCode()) * 31) + this.type.hashCode()) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.mime == null ? 0 : this.mime.hashCode())) * 31) + (this.size == null ? 0 : this.size.hashCode())) * 31) + Boolean.hashCode(this.fromCache)) * 31) + this.state.hashCode()) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + Long.hashCode(this.startedMs)) * 31) + (this.body == null ? 0 : this.body.hashCode())) * 31) + Boolean.hashCode(this.bodyTruncated)) * 31) + (this.bodyNote != null ? this.bodyNote.hashCode() : 0);
    }

    public String toString() {
        return "CapturedResponse(id=" + this.id + ", url=" + this.url + ", method=" + this.method + ", type=" + this.type + ", status=" + this.status + ", mime=" + this.mime + ", size=" + this.size + ", fromCache=" + this.fromCache + ", state=" + this.state + ", error=" + this.error + ", startedMs=" + this.startedMs + ", body=" + this.body + ", bodyTruncated=" + this.bodyTruncated + ", bodyNote=" + this.bodyNote + ")";
    }

    public CapturedResponse(String id, String url, String method, String type, Integer status, String mime, Long size, boolean fromCache, State state, String error, long startedMs, String body, boolean bodyTruncated, String bodyNote) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = id;
        this.url = url;
        this.method = method;
        this.type = type;
        this.status = status;
        this.mime = mime;
        this.size = size;
        this.fromCache = fromCache;
        this.state = state;
        this.error = error;
        this.startedMs = startedMs;
        this.body = body;
        this.bodyTruncated = bodyTruncated;
        this.bodyNote = bodyNote;
    }

    public /* synthetic */ CapturedResponse(String str, String str2, String str3, String str4, Integer num, String str5, Long l, boolean z, State state, String str6, long j, String str7, boolean z2, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, num, str5, l, z, state, str6, j, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? false : z2, (i & 8192) != 0 ? null : str8);
    }

    public final String getId() {
        return this.id;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getType() {
        return this.type;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getMime() {
        return this.mime;
    }

    public final Long getSize() {
        return this.size;
    }

    public final boolean getFromCache() {
        return this.fromCache;
    }

    public final State getState() {
        return this.state;
    }

    public final String getError() {
        return this.error;
    }

    public final long getStartedMs() {
        return this.startedMs;
    }

    public final String getBody() {
        return this.body;
    }

    public final boolean getBodyTruncated() {
        return this.bodyTruncated;
    }

    public final String getBodyNote() {
        return this.bodyNote;
    }

    /* JADX INFO: compiled from: NetworkLedger.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/cap/web/CapturedResponse$State;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "PENDING", "DONE", "FAILED", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        PENDING("pending"),
        DONE("done"),
        FAILED("failed");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        State(String wire) {
            this.wire = wire;
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final String getWire() {
            return this.wire;
        }
    }
}
