package com.openminis.app.data.db;

import com.mibot.cap.phone.shell.ShellService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompactMarkerEntity.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u0084\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0007HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017¨\u00064"}, d2 = {"Lcom/openminis/app/data/db/CompactMarkerEntity;", "", "id", "", "sessionId", ShellService.KEY_COPY_SUMMARY, "firstKeptSortOrder", "", "compactedCount", "createdAt", "", "uiBoundarySortOrder", "boundaryMessageId", "firstKeptMessageId", "lastCompactedMessageId", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getSessionId", "getSummary", "getFirstKeptSortOrder", "()I", "getCompactedCount", "getCreatedAt", "()J", "getUiBoundarySortOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBoundaryMessageId", "getFirstKeptMessageId", "getLastCompactedMessageId", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/openminis/app/data/db/CompactMarkerEntity;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CompactMarkerEntity {
    public static final int $stable = 0;
    private final String boundaryMessageId;
    private final int compactedCount;
    private final long createdAt;
    private final String firstKeptMessageId;
    private final int firstKeptSortOrder;
    private final String id;
    private final String lastCompactedMessageId;
    private final String sessionId;
    private final String summary;
    private final Integer uiBoundarySortOrder;
    private final int version;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLastCompactedMessageId() {
        return this.lastCompactedMessageId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFirstKeptSortOrder() {
        return this.firstKeptSortOrder;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCompactedCount() {
        return this.compactedCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getUiBoundarySortOrder() {
        return this.uiBoundarySortOrder;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBoundaryMessageId() {
        return this.boundaryMessageId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFirstKeptMessageId() {
        return this.firstKeptMessageId;
    }

    public final CompactMarkerEntity copy(String id, String sessionId, String summary, int firstKeptSortOrder, int compactedCount, long createdAt, Integer uiBoundarySortOrder, String boundaryMessageId, String firstKeptMessageId, String lastCompactedMessageId, int version) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(summary, "summary");
        return new CompactMarkerEntity(id, sessionId, summary, firstKeptSortOrder, compactedCount, createdAt, uiBoundarySortOrder, boundaryMessageId, firstKeptMessageId, lastCompactedMessageId, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompactMarkerEntity)) {
            return false;
        }
        CompactMarkerEntity compactMarkerEntity = (CompactMarkerEntity) other;
        return Intrinsics.areEqual(this.id, compactMarkerEntity.id) && Intrinsics.areEqual(this.sessionId, compactMarkerEntity.sessionId) && Intrinsics.areEqual(this.summary, compactMarkerEntity.summary) && this.firstKeptSortOrder == compactMarkerEntity.firstKeptSortOrder && this.compactedCount == compactMarkerEntity.compactedCount && this.createdAt == compactMarkerEntity.createdAt && Intrinsics.areEqual(this.uiBoundarySortOrder, compactMarkerEntity.uiBoundarySortOrder) && Intrinsics.areEqual(this.boundaryMessageId, compactMarkerEntity.boundaryMessageId) && Intrinsics.areEqual(this.firstKeptMessageId, compactMarkerEntity.firstKeptMessageId) && Intrinsics.areEqual(this.lastCompactedMessageId, compactMarkerEntity.lastCompactedMessageId) && this.version == compactMarkerEntity.version;
    }

    public int hashCode() {
        return (((((((((((((((((((this.id.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.summary.hashCode()) * 31) + Integer.hashCode(this.firstKeptSortOrder)) * 31) + Integer.hashCode(this.compactedCount)) * 31) + Long.hashCode(this.createdAt)) * 31) + (this.uiBoundarySortOrder == null ? 0 : this.uiBoundarySortOrder.hashCode())) * 31) + (this.boundaryMessageId == null ? 0 : this.boundaryMessageId.hashCode())) * 31) + (this.firstKeptMessageId == null ? 0 : this.firstKeptMessageId.hashCode())) * 31) + (this.lastCompactedMessageId != null ? this.lastCompactedMessageId.hashCode() : 0)) * 31) + Integer.hashCode(this.version);
    }

    public String toString() {
        return "CompactMarkerEntity(id=" + this.id + ", sessionId=" + this.sessionId + ", summary=" + this.summary + ", firstKeptSortOrder=" + this.firstKeptSortOrder + ", compactedCount=" + this.compactedCount + ", createdAt=" + this.createdAt + ", uiBoundarySortOrder=" + this.uiBoundarySortOrder + ", boundaryMessageId=" + this.boundaryMessageId + ", firstKeptMessageId=" + this.firstKeptMessageId + ", lastCompactedMessageId=" + this.lastCompactedMessageId + ", version=" + this.version + ")";
    }

    public CompactMarkerEntity(String id, String sessionId, String summary, int firstKeptSortOrder, int compactedCount, long createdAt, Integer uiBoundarySortOrder, String boundaryMessageId, String firstKeptMessageId, String lastCompactedMessageId, int version) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.id = id;
        this.sessionId = sessionId;
        this.summary = summary;
        this.firstKeptSortOrder = firstKeptSortOrder;
        this.compactedCount = compactedCount;
        this.createdAt = createdAt;
        this.uiBoundarySortOrder = uiBoundarySortOrder;
        this.boundaryMessageId = boundaryMessageId;
        this.firstKeptMessageId = firstKeptMessageId;
        this.lastCompactedMessageId = lastCompactedMessageId;
        this.version = version;
    }

    public /* synthetic */ CompactMarkerEntity(String str, String str2, String str3, int i, int i2, long j, Integer num, String str4, String str5, String str6, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, i2, j, (i4 & 64) != 0 ? null : num, (i4 & 128) != 0 ? null : str4, (i4 & 256) != 0 ? null : str5, (i4 & 512) != 0 ? null : str6, (i4 & 1024) != 0 ? 1 : i3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final int getFirstKeptSortOrder() {
        return this.firstKeptSortOrder;
    }

    public final int getCompactedCount() {
        return this.compactedCount;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Integer getUiBoundarySortOrder() {
        return this.uiBoundarySortOrder;
    }

    public final String getBoundaryMessageId() {
        return this.boundaryMessageId;
    }

    public final String getFirstKeptMessageId() {
        return this.firstKeptMessageId;
    }

    public final String getLastCompactedMessageId() {
        return this.lastCompactedMessageId;
    }

    public final int getVersion() {
        return this.version;
    }
}
