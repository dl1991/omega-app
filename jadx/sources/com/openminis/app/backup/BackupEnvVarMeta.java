package com.openminis.app.backup;

import com.mibot.cap.phone.shell.AppsAfterTask;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBI\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\rHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006/"}, d2 = {"Lcom/openminis/app/backup/BackupEnvVarMeta;", "", "id", "", "key", AppsAfterTask.KEY_NOTE, "createdAt", "", "enabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getKey", "getNote", "getCreatedAt$annotations", "()V", "getCreatedAt", "()J", "getEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class BackupEnvVarMeta {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long createdAt;
    private final boolean enabled;
    private final String id;
    private final String key;
    private final String note;

    public static /* synthetic */ BackupEnvVarMeta copy$default(BackupEnvVarMeta backupEnvVarMeta, String str, String str2, String str3, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = backupEnvVarMeta.id;
        }
        if ((i & 2) != 0) {
            str2 = backupEnvVarMeta.key;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = backupEnvVarMeta.note;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            j = backupEnvVarMeta.createdAt;
        }
        long j2 = j;
        if ((i & 16) != 0) {
            z = backupEnvVarMeta.enabled;
        }
        return backupEnvVarMeta.copy(str, str4, str5, j2, z);
    }

    @Serializable(with = Iso8601MillisSerializer.class)
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final BackupEnvVarMeta copy(String id, String key, String note, long createdAt, boolean enabled) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(note, "note");
        return new BackupEnvVarMeta(id, key, note, createdAt, enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupEnvVarMeta)) {
            return false;
        }
        BackupEnvVarMeta backupEnvVarMeta = (BackupEnvVarMeta) other;
        return Intrinsics.areEqual(this.id, backupEnvVarMeta.id) && Intrinsics.areEqual(this.key, backupEnvVarMeta.key) && Intrinsics.areEqual(this.note, backupEnvVarMeta.note) && this.createdAt == backupEnvVarMeta.createdAt && this.enabled == backupEnvVarMeta.enabled;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.key.hashCode()) * 31) + this.note.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Boolean.hashCode(this.enabled);
    }

    public String toString() {
        return "BackupEnvVarMeta(id=" + this.id + ", key=" + this.key + ", note=" + this.note + ", createdAt=" + this.createdAt + ", enabled=" + this.enabled + ")";
    }

    /* JADX INFO: compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupEnvVarMeta$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupEnvVarMeta;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BackupEnvVarMeta> serializer() {
            return BackupEnvVarMeta$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BackupEnvVarMeta(int seen0, String id, String key, String note, long createdAt, boolean enabled, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (seen0 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, BackupEnvVarMeta$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.key = key;
        if ((seen0 & 4) == 0) {
            this.note = "";
        } else {
            this.note = note;
        }
        if ((seen0 & 8) == 0) {
            this.createdAt = 0L;
        } else {
            this.createdAt = createdAt;
        }
        if ((seen0 & 16) == 0) {
            this.enabled = true;
        } else {
            this.enabled = enabled;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(BackupEnvVarMeta self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.key);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.note, "")) {
            output.encodeStringElement(serialDesc, 2, self.note);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.createdAt != 0) {
            output.encodeSerializableElement(serialDesc, 3, Iso8601MillisSerializer.INSTANCE, Long.valueOf(self.createdAt));
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !self.enabled) {
            output.encodeBooleanElement(serialDesc, 4, self.enabled);
        }
    }

    public BackupEnvVarMeta(String id, String key, String note, long createdAt, boolean enabled) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(note, "note");
        this.id = id;
        this.key = key;
        this.note = note;
        this.createdAt = createdAt;
        this.enabled = enabled;
    }

    public /* synthetic */ BackupEnvVarMeta(String str, String str2, String str3, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? true : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getNote() {
        return this.note;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }
}
