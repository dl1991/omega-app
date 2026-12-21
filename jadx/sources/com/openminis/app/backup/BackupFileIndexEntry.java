package com.openminis.app.backup;

import com.mibot.cap.web.BlobChunks;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002/0BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019JP\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u000eHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\t\u0010\u0019¨\u00061"}, d2 = {"Lcom/openminis/app/backup/BackupFileIndexEntry;", "", "path", "", "size", "", "sha256", "category", "skipped", "isDirectory", "", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPath", "()Ljava/lang/String;", "getSize", "()J", "getSha256", "getCategory", "getSkipped", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/openminis/app/backup/BackupFileIndexEntry;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Companion", "$serializer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class BackupFileIndexEntry {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String category;
    private final Boolean isDirectory;
    private final String path;
    private final String sha256;
    private final long size;
    private final String skipped;

    public static /* synthetic */ BackupFileIndexEntry copy$default(BackupFileIndexEntry backupFileIndexEntry, String str, long j, String str2, String str3, String str4, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = backupFileIndexEntry.path;
        }
        if ((i & 2) != 0) {
            j = backupFileIndexEntry.size;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            str2 = backupFileIndexEntry.sha256;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = backupFileIndexEntry.category;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = backupFileIndexEntry.skipped;
        }
        String str7 = str4;
        if ((i & 32) != 0) {
            bool = backupFileIndexEntry.isDirectory;
        }
        return backupFileIndexEntry.copy(str, j2, str5, str6, str7, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSkipped() {
        return this.skipped;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsDirectory() {
        return this.isDirectory;
    }

    public final BackupFileIndexEntry copy(String path, long size, String sha256, String category, String skipped, Boolean isDirectory) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(category, "category");
        return new BackupFileIndexEntry(path, size, sha256, category, skipped, isDirectory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupFileIndexEntry)) {
            return false;
        }
        BackupFileIndexEntry backupFileIndexEntry = (BackupFileIndexEntry) other;
        return Intrinsics.areEqual(this.path, backupFileIndexEntry.path) && this.size == backupFileIndexEntry.size && Intrinsics.areEqual(this.sha256, backupFileIndexEntry.sha256) && Intrinsics.areEqual(this.category, backupFileIndexEntry.category) && Intrinsics.areEqual(this.skipped, backupFileIndexEntry.skipped) && Intrinsics.areEqual(this.isDirectory, backupFileIndexEntry.isDirectory);
    }

    public int hashCode() {
        return (((((((((this.path.hashCode() * 31) + Long.hashCode(this.size)) * 31) + (this.sha256 == null ? 0 : this.sha256.hashCode())) * 31) + this.category.hashCode()) * 31) + (this.skipped == null ? 0 : this.skipped.hashCode())) * 31) + (this.isDirectory != null ? this.isDirectory.hashCode() : 0);
    }

    public String toString() {
        return "BackupFileIndexEntry(path=" + this.path + ", size=" + this.size + ", sha256=" + this.sha256 + ", category=" + this.category + ", skipped=" + this.skipped + ", isDirectory=" + this.isDirectory + ")";
    }

    public /* synthetic */ BackupFileIndexEntry(int seen0, String path, long size, String sha256, String category, String skipped, Boolean isDirectory, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (seen0 & 1)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 1, BackupFileIndexEntry$$serializer.INSTANCE.getDescriptor());
        }
        this.path = path;
        if ((seen0 & 2) == 0) {
            this.size = 0L;
        } else {
            this.size = size;
        }
        if ((seen0 & 4) == 0) {
            this.sha256 = null;
        } else {
            this.sha256 = sha256;
        }
        if ((seen0 & 8) == 0) {
            this.category = "";
        } else {
            this.category = category;
        }
        if ((seen0 & 16) == 0) {
            this.skipped = null;
        } else {
            this.skipped = skipped;
        }
        if ((seen0 & 32) == 0) {
            this.isDirectory = null;
        } else {
            this.isDirectory = isDirectory;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(BackupFileIndexEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.path);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.size != 0) {
            output.encodeLongElement(serialDesc, 1, self.size);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.sha256 != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.sha256);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.category, "")) {
            output.encodeStringElement(serialDesc, 3, self.category);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.skipped != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.skipped);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isDirectory != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, BooleanSerializer.INSTANCE, self.isDirectory);
        }
    }

    public BackupFileIndexEntry(String path, long size, String sha256, String category, String skipped, Boolean isDirectory) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(category, "category");
        this.path = path;
        this.size = size;
        this.sha256 = sha256;
        this.category = category;
        this.skipped = skipped;
        this.isDirectory = isDirectory;
    }

    public /* synthetic */ BackupFileIndexEntry(String str, long j, String str2, String str3, String str4, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) == 0 ? bool : null);
    }

    public final String getPath() {
        return this.path;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getSha256() {
        return this.sha256;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getSkipped() {
        return this.skipped;
    }

    public final Boolean isDirectory() {
        return this.isDirectory;
    }

    /* JADX INFO: compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/backup/BackupFileIndexEntry$Companion;", "", "<init>", "()V", "file", "Lcom/openminis/app/backup/BackupFileIndexEntry;", "path", "", "size", "", "sha256", "category", "Lcom/openminis/app/backup/BackupCategory;", "sizeSkipped", BlobChunks.UNREADABLE, "directory", "serializer", "Lkotlinx/serialization/KSerializer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<BackupFileIndexEntry> serializer() {
            return BackupFileIndexEntry$$serializer.INSTANCE;
        }

        public final BackupFileIndexEntry file(String path, long size, String sha256, BackupCategory category) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            Intrinsics.checkNotNullParameter(category, "category");
            return new BackupFileIndexEntry(path, size, sha256, category.getKey(), (String) null, (Boolean) null, 48, (DefaultConstructorMarker) null);
        }

        public final BackupFileIndexEntry sizeSkipped(String path, long size, BackupCategory category) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(category, "category");
            return new BackupFileIndexEntry(path, size, (String) null, category.getKey(), "size", (Boolean) null, 32, (DefaultConstructorMarker) null);
        }

        public final BackupFileIndexEntry unreadable(String path, long size, BackupCategory category) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(category, "category");
            return new BackupFileIndexEntry(path, size, (String) null, category.getKey(), BlobChunks.UNREADABLE, (Boolean) null, 32, (DefaultConstructorMarker) null);
        }

        public final BackupFileIndexEntry directory(String path, BackupCategory category) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(category, "category");
            return new BackupFileIndexEntry(path, 0L, (String) null, category.getKey(), (String) null, (Boolean) true, 16, (DefaultConstructorMarker) null);
        }
    }
}
