package com.openminis.app.config.audit;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.config.readable.ReadableSummary;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigAuditEntry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\"J\t\u00103\u001a\u00020\u000fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u009a\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006?"}, d2 = {"Lcom/openminis/app/config/audit/ConfigAuditEntry;", "", "id", "", MainScreenWatch.KEY_AT, "", "actor", "Lcom/openminis/app/config/audit/ConfigAuditActor;", "sessionId", "scope", "key", "oldValueJSON", "newValueJSON", "confirmedAt", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/config/audit/ConfigAuditStatus;", "revertOf", "caption", "readable", "Lcom/openminis/app/config/readable/ReadableSummary;", "<init>", "(Ljava/lang/String;JLcom/openminis/app/config/audit/ConfigAuditActor;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/openminis/app/config/audit/ConfigAuditStatus;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/config/readable/ReadableSummary;)V", "getId", "()Ljava/lang/String;", "getAt", "()J", "getActor", "()Lcom/openminis/app/config/audit/ConfigAuditActor;", "getSessionId", "getScope", "getKey", "getOldValueJSON", "getNewValueJSON", "getConfirmedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStatus", "()Lcom/openminis/app/config/audit/ConfigAuditStatus;", "getRevertOf", "getCaption", "getReadable", "()Lcom/openminis/app/config/readable/ReadableSummary;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;JLcom/openminis/app/config/audit/ConfigAuditActor;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lcom/openminis/app/config/audit/ConfigAuditStatus;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/config/readable/ReadableSummary;)Lcom/openminis/app/config/audit/ConfigAuditEntry;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConfigAuditEntry {
    public static final int $stable = 8;
    private final ConfigAuditActor actor;
    private final long at;
    private final String caption;
    private final Long confirmedAt;
    private final String id;
    private final String key;
    private final String newValueJSON;
    private final String oldValueJSON;
    private final ReadableSummary readable;
    private final String revertOf;
    private final String scope;
    private final String sessionId;
    private final ConfigAuditStatus status;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ConfigAuditStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRevertOf() {
        return this.revertOf;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ReadableSummary getReadable() {
        return this.readable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ConfigAuditActor getActor() {
        return this.actor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOldValueJSON() {
        return this.oldValueJSON;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNewValueJSON() {
        return this.newValueJSON;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getConfirmedAt() {
        return this.confirmedAt;
    }

    public final ConfigAuditEntry copy(String id, long at, ConfigAuditActor actor, String sessionId, String scope, String key, String oldValueJSON, String newValueJSON, Long confirmedAt, ConfigAuditStatus status, String revertOf, String caption, ReadableSummary readable) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(actor, "actor");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValueJSON, "oldValueJSON");
        Intrinsics.checkNotNullParameter(newValueJSON, "newValueJSON");
        Intrinsics.checkNotNullParameter(status, "status");
        return new ConfigAuditEntry(id, at, actor, sessionId, scope, key, oldValueJSON, newValueJSON, confirmedAt, status, revertOf, caption, readable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigAuditEntry)) {
            return false;
        }
        ConfigAuditEntry configAuditEntry = (ConfigAuditEntry) other;
        return Intrinsics.areEqual(this.id, configAuditEntry.id) && this.at == configAuditEntry.at && this.actor == configAuditEntry.actor && Intrinsics.areEqual(this.sessionId, configAuditEntry.sessionId) && Intrinsics.areEqual(this.scope, configAuditEntry.scope) && Intrinsics.areEqual(this.key, configAuditEntry.key) && Intrinsics.areEqual(this.oldValueJSON, configAuditEntry.oldValueJSON) && Intrinsics.areEqual(this.newValueJSON, configAuditEntry.newValueJSON) && Intrinsics.areEqual(this.confirmedAt, configAuditEntry.confirmedAt) && this.status == configAuditEntry.status && Intrinsics.areEqual(this.revertOf, configAuditEntry.revertOf) && Intrinsics.areEqual(this.caption, configAuditEntry.caption) && Intrinsics.areEqual(this.readable, configAuditEntry.readable);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.id.hashCode() * 31) + Long.hashCode(this.at)) * 31) + this.actor.hashCode()) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode())) * 31) + this.scope.hashCode()) * 31) + this.key.hashCode()) * 31) + this.oldValueJSON.hashCode()) * 31) + this.newValueJSON.hashCode()) * 31) + (this.confirmedAt == null ? 0 : this.confirmedAt.hashCode())) * 31) + this.status.hashCode()) * 31) + (this.revertOf == null ? 0 : this.revertOf.hashCode())) * 31) + (this.caption == null ? 0 : this.caption.hashCode())) * 31) + (this.readable != null ? this.readable.hashCode() : 0);
    }

    public String toString() {
        return "ConfigAuditEntry(id=" + this.id + ", at=" + this.at + ", actor=" + this.actor + ", sessionId=" + this.sessionId + ", scope=" + this.scope + ", key=" + this.key + ", oldValueJSON=" + this.oldValueJSON + ", newValueJSON=" + this.newValueJSON + ", confirmedAt=" + this.confirmedAt + ", status=" + this.status + ", revertOf=" + this.revertOf + ", caption=" + this.caption + ", readable=" + this.readable + ")";
    }

    public ConfigAuditEntry(String id, long at, ConfigAuditActor actor, String sessionId, String scope, String key, String oldValueJSON, String newValueJSON, Long confirmedAt, ConfigAuditStatus status, String revertOf, String caption, ReadableSummary readable) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(actor, "actor");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValueJSON, "oldValueJSON");
        Intrinsics.checkNotNullParameter(newValueJSON, "newValueJSON");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.at = at;
        this.actor = actor;
        this.sessionId = sessionId;
        this.scope = scope;
        this.key = key;
        this.oldValueJSON = oldValueJSON;
        this.newValueJSON = newValueJSON;
        this.confirmedAt = confirmedAt;
        this.status = status;
        this.revertOf = revertOf;
        this.caption = caption;
        this.readable = readable;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ConfigAuditEntry(String str, long j, ConfigAuditActor configAuditActor, String str2, String str3, String str4, String str5, String str6, Long l, ConfigAuditStatus configAuditStatus, String str7, String str8, ReadableSummary readableSummary, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ReadableSummary readableSummary2;
        if ((i & 4096) == 0) {
            readableSummary2 = readableSummary;
        } else {
            readableSummary2 = null;
        }
        this(str, j, configAuditActor, str2, str3, str4, str5, str6, l, configAuditStatus, str7, str8, readableSummary2);
    }

    public final String getId() {
        return this.id;
    }

    public final long getAt() {
        return this.at;
    }

    public final ConfigAuditActor getActor() {
        return this.actor;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getOldValueJSON() {
        return this.oldValueJSON;
    }

    public final String getNewValueJSON() {
        return this.newValueJSON;
    }

    public final Long getConfirmedAt() {
        return this.confirmedAt;
    }

    public final ConfigAuditStatus getStatus() {
        return this.status;
    }

    public final String getRevertOf() {
        return this.revertOf;
    }

    public final String getCaption() {
        return this.caption;
    }

    public final ReadableSummary getReadable() {
        return this.readable;
    }
}
