package com.mibot.core.cap.web.cdp;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: CdpSession.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/cap/web/cdp/CdpEvent;", "", "method", "", "params", "Lkotlinx/serialization/json/JsonObject;", "sessionId", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)V", "getMethod", "()Ljava/lang/String;", "getParams", "()Lkotlinx/serialization/json/JsonObject;", "getSessionId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CdpEvent {
    private final String method;
    private final JsonObject params;
    private final String sessionId;

    public static /* synthetic */ CdpEvent copy$default(CdpEvent cdpEvent, String str, JsonObject jsonObject, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cdpEvent.method;
        }
        if ((i & 2) != 0) {
            jsonObject = cdpEvent.params;
        }
        if ((i & 4) != 0) {
            str2 = cdpEvent.sessionId;
        }
        return cdpEvent.copy(str, jsonObject, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getParams() {
        return this.params;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final CdpEvent copy(String method, JsonObject params, String sessionId) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        return new CdpEvent(method, params, sessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdpEvent)) {
            return false;
        }
        CdpEvent cdpEvent = (CdpEvent) other;
        return Intrinsics.areEqual(this.method, cdpEvent.method) && Intrinsics.areEqual(this.params, cdpEvent.params) && Intrinsics.areEqual(this.sessionId, cdpEvent.sessionId);
    }

    public int hashCode() {
        return (((this.method.hashCode() * 31) + this.params.hashCode()) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode());
    }

    public String toString() {
        return "CdpEvent(method=" + this.method + ", params=" + this.params + ", sessionId=" + this.sessionId + ")";
    }

    public CdpEvent(String method, JsonObject params, String sessionId) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        this.method = method;
        this.params = params;
        this.sessionId = sessionId;
    }

    public /* synthetic */ CdpEvent(String str, JsonObject jsonObject, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jsonObject, (i & 4) != 0 ? null : str2);
    }

    public final String getMethod() {
        return this.method;
    }

    public final JsonObject getParams() {
        return this.params;
    }

    public final String getSessionId() {
        return this.sessionId;
    }
}
