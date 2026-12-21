package com.openminis.app.backup;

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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\fHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006,"}, d2 = {"Lcom/openminis/app/backup/BackupBlobIndexEntry;", "", "sha256", "", "size", "", "path", "sessionId", "mime", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSha256", "()Ljava/lang/String;", "getSize", "()J", "getPath", "getSessionId", "getMime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class BackupBlobIndexEntry {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String mime;
    private final String path;
    private final String sessionId;
    private final String sha256;
    private final long size;

    public static /* synthetic */ BackupBlobIndexEntry copy$default(BackupBlobIndexEntry backupBlobIndexEntry, String str, long j, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = backupBlobIndexEntry.sha256;
        }
        if ((i & 2) != 0) {
            j = backupBlobIndexEntry.size;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            str2 = backupBlobIndexEntry.path;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = backupBlobIndexEntry.sessionId;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = backupBlobIndexEntry.mime;
        }
        return backupBlobIndexEntry.copy(str, j2, str5, str6, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    public final BackupBlobIndexEntry copy(String sha256, long size, String path, String sessionId, String mime) {
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(path, "path");
        return new BackupBlobIndexEntry(sha256, size, path, sessionId, mime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupBlobIndexEntry)) {
            return false;
        }
        BackupBlobIndexEntry backupBlobIndexEntry = (BackupBlobIndexEntry) other;
        return Intrinsics.areEqual(this.sha256, backupBlobIndexEntry.sha256) && this.size == backupBlobIndexEntry.size && Intrinsics.areEqual(this.path, backupBlobIndexEntry.path) && Intrinsics.areEqual(this.sessionId, backupBlobIndexEntry.sessionId) && Intrinsics.areEqual(this.mime, backupBlobIndexEntry.mime);
    }

    public int hashCode() {
        return (((((((this.sha256.hashCode() * 31) + Long.hashCode(this.size)) * 31) + this.path.hashCode()) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode())) * 31) + (this.mime != null ? this.mime.hashCode() : 0);
    }

    public String toString() {
        return "BackupBlobIndexEntry(sha256=" + this.sha256 + ", size=" + this.size + ", path=" + this.path + ", sessionId=" + this.sessionId + ", mime=" + this.mime + ")";
    }

    /* JADX INFO: compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupBlobIndexEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupBlobIndexEntry;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BackupBlobIndexEntry> serializer() {
            return BackupBlobIndexEntry$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BackupBlobIndexEntry(int seen0, String sha256, long size, String path, String sessionId, String mime, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (seen0 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, BackupBlobIndexEntry$$serializer.INSTANCE.getDescriptor());
        }
        this.sha256 = sha256;
        this.size = size;
        this.path = path;
        if ((seen0 & 8) == 0) {
            this.sessionId = null;
        } else {
            this.sessionId = sessionId;
        }
        if ((seen0 & 16) == 0) {
            this.mime = null;
        } else {
            this.mime = mime;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(BackupBlobIndexEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.sha256);
        output.encodeLongElement(serialDesc, 1, self.size);
        output.encodeStringElement(serialDesc, 2, self.path);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.sessionId != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.sessionId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.mime != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.mime);
        }
    }

    public BackupBlobIndexEntry(String sha256, long size, String path, String sessionId, String mime) {
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(path, "path");
        this.sha256 = sha256;
        this.size = size;
        this.path = path;
        this.sessionId = sessionId;
        this.mime = mime;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BackupBlobIndexEntry(String str, long j, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        if ((i & 8) == 0) {
            str5 = str3;
        } else {
            str5 = null;
        }
        if ((i & 16) == 0) {
            str6 = str4;
        } else {
            str6 = null;
        }
        this(str, j, str2, str5, str6);
    }

    public final String getSha256() {
        return this.sha256;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getMime() {
        return this.mime;
    }
}
