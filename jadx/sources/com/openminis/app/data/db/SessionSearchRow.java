package com.openminis.app.data.db;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatDao.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/data/db/SessionSearchRow;", "", "session", "Lcom/openminis/app/data/db/ChatSessionEntity;", "hitPartsJson", "", "<init>", "(Lcom/openminis/app/data/db/ChatSessionEntity;Ljava/lang/String;)V", "getSession", "()Lcom/openminis/app/data/db/ChatSessionEntity;", "getHitPartsJson", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SessionSearchRow {
    public static final int $stable = 0;
    private final String hitPartsJson;
    private final ChatSessionEntity session;

    public static /* synthetic */ SessionSearchRow copy$default(SessionSearchRow sessionSearchRow, ChatSessionEntity chatSessionEntity, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            chatSessionEntity = sessionSearchRow.session;
        }
        if ((i & 2) != 0) {
            str = sessionSearchRow.hitPartsJson;
        }
        return sessionSearchRow.copy(chatSessionEntity, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChatSessionEntity getSession() {
        return this.session;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHitPartsJson() {
        return this.hitPartsJson;
    }

    public final SessionSearchRow copy(ChatSessionEntity session, String hitPartsJson) {
        Intrinsics.checkNotNullParameter(session, "session");
        return new SessionSearchRow(session, hitPartsJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionSearchRow)) {
            return false;
        }
        SessionSearchRow sessionSearchRow = (SessionSearchRow) other;
        return Intrinsics.areEqual(this.session, sessionSearchRow.session) && Intrinsics.areEqual(this.hitPartsJson, sessionSearchRow.hitPartsJson);
    }

    public int hashCode() {
        return (this.session.hashCode() * 31) + (this.hitPartsJson == null ? 0 : this.hitPartsJson.hashCode());
    }

    public String toString() {
        return "SessionSearchRow(session=" + this.session + ", hitPartsJson=" + this.hitPartsJson + ")";
    }

    public SessionSearchRow(ChatSessionEntity session, String hitPartsJson) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
        this.hitPartsJson = hitPartsJson;
    }

    public final ChatSessionEntity getSession() {
        return this.session;
    }

    public final String getHitPartsJson() {
        return this.hitPartsJson;
    }
}
