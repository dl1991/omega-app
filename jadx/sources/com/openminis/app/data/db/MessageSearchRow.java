package com.openminis.app.data.db;

import com.mibot.core.uistate.InterfacesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatDao.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/data/db/MessageSearchRow;", "", "sessionId", "", "id", InterfacesKt.DESCRIBED_ROLE, "createdAt", "", "partsJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getId", "getRole", "getCreatedAt", "()J", "getPartsJson", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MessageSearchRow {
    public static final int $stable = 0;
    private final long createdAt;
    private final String id;
    private final String partsJson;
    private final String role;
    private final String sessionId;

    public static /* synthetic */ MessageSearchRow copy$default(MessageSearchRow messageSearchRow, String str, String str2, String str3, long j, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = messageSearchRow.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = messageSearchRow.id;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = messageSearchRow.role;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            j = messageSearchRow.createdAt;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            str4 = messageSearchRow.partsJson;
        }
        return messageSearchRow.copy(str, str5, str6, j2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPartsJson() {
        return this.partsJson;
    }

    public final MessageSearchRow copy(String sessionId, String id, String role, long createdAt, String partsJson) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        return new MessageSearchRow(sessionId, id, role, createdAt, partsJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageSearchRow)) {
            return false;
        }
        MessageSearchRow messageSearchRow = (MessageSearchRow) other;
        return Intrinsics.areEqual(this.sessionId, messageSearchRow.sessionId) && Intrinsics.areEqual(this.id, messageSearchRow.id) && Intrinsics.areEqual(this.role, messageSearchRow.role) && this.createdAt == messageSearchRow.createdAt && Intrinsics.areEqual(this.partsJson, messageSearchRow.partsJson);
    }

    public int hashCode() {
        return (((((((this.sessionId.hashCode() * 31) + this.id.hashCode()) * 31) + this.role.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + this.partsJson.hashCode();
    }

    public String toString() {
        return "MessageSearchRow(sessionId=" + this.sessionId + ", id=" + this.id + ", role=" + this.role + ", createdAt=" + this.createdAt + ", partsJson=" + this.partsJson + ")";
    }

    public MessageSearchRow(String sessionId, String id, String role, long createdAt, String partsJson) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        this.sessionId = sessionId;
        this.id = id;
        this.role = role;
        this.createdAt = createdAt;
        this.partsJson = partsJson;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getRole() {
        return this.role;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getPartsJson() {
        return this.partsJson;
    }
}
