package com.openminis.app.service;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentNotificationContent.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/service/AskingState;", "", "sessionTitle", "", "expiresAtMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getSessionTitle", "()Ljava/lang/String;", "getExpiresAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/openminis/app/service/AskingState;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AskingState {
    public static final int $stable = 0;
    private final Long expiresAtMs;
    private final String sessionTitle;

    public static /* synthetic */ AskingState copy$default(AskingState askingState, String str, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = askingState.sessionTitle;
        }
        if ((i & 2) != 0) {
            l = askingState.expiresAtMs;
        }
        return askingState.copy(str, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionTitle() {
        return this.sessionTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final AskingState copy(String sessionTitle, Long expiresAtMs) {
        return new AskingState(sessionTitle, expiresAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AskingState)) {
            return false;
        }
        AskingState askingState = (AskingState) other;
        return Intrinsics.areEqual(this.sessionTitle, askingState.sessionTitle) && Intrinsics.areEqual(this.expiresAtMs, askingState.expiresAtMs);
    }

    public int hashCode() {
        return ((this.sessionTitle == null ? 0 : this.sessionTitle.hashCode()) * 31) + (this.expiresAtMs != null ? this.expiresAtMs.hashCode() : 0);
    }

    public String toString() {
        return "AskingState(sessionTitle=" + this.sessionTitle + ", expiresAtMs=" + this.expiresAtMs + ")";
    }

    public AskingState(String sessionTitle, Long expiresAtMs) {
        this.sessionTitle = sessionTitle;
        this.expiresAtMs = expiresAtMs;
    }

    public final Long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final String getSessionTitle() {
        return this.sessionTitle;
    }
}
