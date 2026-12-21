package com.openminis.app.data.repository;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jm\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006+"}, d2 = {"Lcom/openminis/app/data/repository/SessionMeta;", "", "id", "", ChatSearchUnits.TITLE, "preview", "source", "startedAt", "", "lastActive", "messageCount", "", "folderId", "category", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getPreview", "getSource", "getStartedAt", "()J", "getLastActive", "getMessageCount", "()I", "getFolderId", "getCategory", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SessionMeta {
    public static final int $stable = 0;
    private final String category;
    private final String folderId;
    private final String id;
    private final long lastActive;
    private final int messageCount;
    private final String preview;
    private final String source;
    private final long startedAt;
    private final String title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getStartedAt() {
        return this.startedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getLastActive() {
        return this.lastActive;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMessageCount() {
        return this.messageCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFolderId() {
        return this.folderId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    public final SessionMeta copy(String id, String title, String preview, String source, long startedAt, long lastActive, int messageCount, String folderId, String category) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new SessionMeta(id, title, preview, source, startedAt, lastActive, messageCount, folderId, category);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionMeta)) {
            return false;
        }
        SessionMeta sessionMeta = (SessionMeta) other;
        return Intrinsics.areEqual(this.id, sessionMeta.id) && Intrinsics.areEqual(this.title, sessionMeta.title) && Intrinsics.areEqual(this.preview, sessionMeta.preview) && Intrinsics.areEqual(this.source, sessionMeta.source) && this.startedAt == sessionMeta.startedAt && this.lastActive == sessionMeta.lastActive && this.messageCount == sessionMeta.messageCount && Intrinsics.areEqual(this.folderId, sessionMeta.folderId) && Intrinsics.areEqual(this.category, sessionMeta.category);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.preview == null ? 0 : this.preview.hashCode())) * 31) + (this.source == null ? 0 : this.source.hashCode())) * 31) + Long.hashCode(this.startedAt)) * 31) + Long.hashCode(this.lastActive)) * 31) + Integer.hashCode(this.messageCount)) * 31) + (this.folderId == null ? 0 : this.folderId.hashCode())) * 31) + (this.category != null ? this.category.hashCode() : 0);
    }

    public String toString() {
        return "SessionMeta(id=" + this.id + ", title=" + this.title + ", preview=" + this.preview + ", source=" + this.source + ", startedAt=" + this.startedAt + ", lastActive=" + this.lastActive + ", messageCount=" + this.messageCount + ", folderId=" + this.folderId + ", category=" + this.category + ")";
    }

    public SessionMeta(String id, String title, String preview, String source, long startedAt, long lastActive, int messageCount, String folderId, String category) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.title = title;
        this.preview = preview;
        this.source = source;
        this.startedAt = startedAt;
        this.lastActive = lastActive;
        this.messageCount = messageCount;
        this.folderId = folderId;
        this.category = category;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SessionMeta(String str, String str2, String str3, String str4, long j, long j2, int i, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        if ((i2 & 128) == 0) {
            str7 = str5;
        } else {
            str7 = null;
        }
        if ((i2 & 256) == 0) {
            str8 = str6;
        } else {
            str8 = null;
        }
        this(str, str2, str3, str4, j, j2, i, str7, str8);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getSource() {
        return this.source;
    }

    public final long getStartedAt() {
        return this.startedAt;
    }

    public final long getLastActive() {
        return this.lastActive;
    }

    public final int getMessageCount() {
        return this.messageCount;
    }

    public final String getFolderId() {
        return this.folderId;
    }

    public final String getCategory() {
        return this.category;
    }
}
