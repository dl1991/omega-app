package com.openminis.app.data.db;

import com.mibot.core.uistate.InterfacesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatDao.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/data/db/MessageHeadRow;", "", "id", "", InterfacesKt.DESCRIBED_ROLE, "partsJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getRole", "getPartsJson", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MessageHeadRow {
    public static final int $stable = 0;
    private final String id;
    private final String partsJson;
    private final String role;

    public static /* synthetic */ MessageHeadRow copy$default(MessageHeadRow messageHeadRow, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = messageHeadRow.id;
        }
        if ((i & 2) != 0) {
            str2 = messageHeadRow.role;
        }
        if ((i & 4) != 0) {
            str3 = messageHeadRow.partsJson;
        }
        return messageHeadRow.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPartsJson() {
        return this.partsJson;
    }

    public final MessageHeadRow copy(String id, String role, String partsJson) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        return new MessageHeadRow(id, role, partsJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageHeadRow)) {
            return false;
        }
        MessageHeadRow messageHeadRow = (MessageHeadRow) other;
        return Intrinsics.areEqual(this.id, messageHeadRow.id) && Intrinsics.areEqual(this.role, messageHeadRow.role) && Intrinsics.areEqual(this.partsJson, messageHeadRow.partsJson);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.role.hashCode()) * 31) + this.partsJson.hashCode();
    }

    public String toString() {
        return "MessageHeadRow(id=" + this.id + ", role=" + this.role + ", partsJson=" + this.partsJson + ")";
    }

    public MessageHeadRow(String id, String role, String partsJson) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        this.id = id;
        this.role = role;
        this.partsJson = partsJson;
    }

    public final String getId() {
        return this.id;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getPartsJson() {
        return this.partsJson;
    }
}
