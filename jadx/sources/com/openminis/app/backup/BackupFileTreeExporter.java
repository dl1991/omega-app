package com.openminis.app.backup;

import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: BackupFileTreeExporter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012J4\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/backup/BackupFileTreeExporter;", "", "blobStore", "Lcom/openminis/app/backup/BackupBlobStore;", "fileIndex", "Lcom/openminis/app/backup/BackupFileIndexWriter;", "snapshotAtMillis", "", "isCancelled", "Lkotlin/Function0;", "", "<init>", "(Lcom/openminis/app/backup/BackupBlobStore;Lcom/openminis/app/backup/BackupFileIndexWriter;JLkotlin/jvm/functions/Function0;)V", "export", "Lcom/openminis/app/backup/BackupFileTreeExporter$Result;", "root", "Ljava/io/File;", "logicalPrefix", "", "category", "Lcom/openminis/app/backup/BackupCategory;", "sessionId", "addFile", "Lcom/openminis/app/backup/BackupBlobStore$Outcome;", "file", "logicalPath", "result", "isBackupArtifact", "rel", "Result", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupFileTreeExporter {
    public static final String BACKUPS_DIR_NAME = "Backups";
    public static final int CANCEL_CHECK_EVERY = 32;
    private static final String TAG = "Backup";
    private final BackupBlobStore blobStore;
    private final BackupFileIndexWriter fileIndex;
    private final Function0<Boolean> isCancelled;
    private final long snapshotAtMillis;
    public static final int $stable = 8;

    public BackupFileTreeExporter(BackupBlobStore blobStore, BackupFileIndexWriter fileIndex, long snapshotAtMillis, Function0<Boolean> isCancelled) {
        Intrinsics.checkNotNullParameter(blobStore, "blobStore");
        Intrinsics.checkNotNullParameter(fileIndex, "fileIndex");
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        this.blobStore = blobStore;
        this.fileIndex = fileIndex;
        this.snapshotAtMillis = snapshotAtMillis;
        this.isCancelled = isCancelled;
    }

    public /* synthetic */ BackupFileTreeExporter(BackupBlobStore backupBlobStore, BackupFileIndexWriter backupFileIndexWriter, long j, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2;
        Function0 function1;
        if ((i & 4) == 0) {
            j2 = j;
        } else {
            j2 = Long.MAX_VALUE;
        }
        if ((i & 8) == 0) {
            function1 = function0;
        } else {
            function1 = new Function0() { // from class: com.openminis.app.backup.BackupFileTreeExporter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(BackupFileTreeExporter._init_$lambda$0());
                }
            };
        }
        this(backupBlobStore, backupFileIndexWriter, j2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX INFO: compiled from: BackupFileTreeExporter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006%"}, d2 = {"Lcom/openminis/app/backup/BackupFileTreeExporter$Result;", "", "filesIncluded", "", "filesSkipped", "bytesIncluded", "", "directories", "filesAfterSnapshot", "<init>", "(IIJII)V", "getFilesIncluded", "()I", "setFilesIncluded", "(I)V", "getFilesSkipped", "setFilesSkipped", "getBytesIncluded", "()J", "setBytesIncluded", "(J)V", "getDirectories", "setDirectories", "getFilesAfterSnapshot", "setFilesAfterSnapshot", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private long bytesIncluded;
        private int directories;
        private int filesAfterSnapshot;
        private int filesIncluded;
        private int filesSkipped;

        public Result() {
            this(0, 0, 0L, 0, 0, 31, null);
        }

        public static /* synthetic */ Result copy$default(Result result, int i, int i2, long j, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = result.filesIncluded;
            }
            if ((i5 & 2) != 0) {
                i2 = result.filesSkipped;
            }
            int i6 = i2;
            if ((i5 & 4) != 0) {
                j = result.bytesIncluded;
            }
            long j2 = j;
            if ((i5 & 8) != 0) {
                i3 = result.directories;
            }
            int i7 = i3;
            if ((i5 & 16) != 0) {
                i4 = result.filesAfterSnapshot;
            }
            return result.copy(i, i6, j2, i7, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFilesIncluded() {
            return this.filesIncluded;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getFilesSkipped() {
            return this.filesSkipped;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getBytesIncluded() {
            return this.bytesIncluded;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getDirectories() {
            return this.directories;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getFilesAfterSnapshot() {
            return this.filesAfterSnapshot;
        }

        public final Result copy(int filesIncluded, int filesSkipped, long bytesIncluded, int directories, int filesAfterSnapshot) {
            return new Result(filesIncluded, filesSkipped, bytesIncluded, directories, filesAfterSnapshot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.filesIncluded == result.filesIncluded && this.filesSkipped == result.filesSkipped && this.bytesIncluded == result.bytesIncluded && this.directories == result.directories && this.filesAfterSnapshot == result.filesAfterSnapshot;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.filesIncluded) * 31) + Integer.hashCode(this.filesSkipped)) * 31) + Long.hashCode(this.bytesIncluded)) * 31) + Integer.hashCode(this.directories)) * 31) + Integer.hashCode(this.filesAfterSnapshot);
        }

        public String toString() {
            return "Result(filesIncluded=" + this.filesIncluded + ", filesSkipped=" + this.filesSkipped + ", bytesIncluded=" + this.bytesIncluded + ", directories=" + this.directories + ", filesAfterSnapshot=" + this.filesAfterSnapshot + ")";
        }

        public Result(int filesIncluded, int filesSkipped, long bytesIncluded, int directories, int filesAfterSnapshot) {
            this.filesIncluded = filesIncluded;
            this.filesSkipped = filesSkipped;
            this.bytesIncluded = bytesIncluded;
            this.directories = directories;
            this.filesAfterSnapshot = filesAfterSnapshot;
        }

        public /* synthetic */ Result(int i, int i2, long j, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0L : j, (i5 & 8) != 0 ? 0 : i3, (i5 & 16) != 0 ? 0 : i4);
        }

        public final int getFilesIncluded() {
            return this.filesIncluded;
        }

        public final void setFilesIncluded(int i) {
            this.filesIncluded = i;
        }

        public final int getFilesSkipped() {
            return this.filesSkipped;
        }

        public final void setFilesSkipped(int i) {
            this.filesSkipped = i;
        }

        public final long getBytesIncluded() {
            return this.bytesIncluded;
        }

        public final void setBytesIncluded(long j) {
            this.bytesIncluded = j;
        }

        public final int getDirectories() {
            return this.directories;
        }

        public final void setDirectories(int i) {
            this.directories = i;
        }

        public final int getFilesAfterSnapshot() {
            return this.filesAfterSnapshot;
        }

        public final void setFilesAfterSnapshot(int i) {
            this.filesAfterSnapshot = i;
        }
    }

    public static /* synthetic */ Result export$default(BackupFileTreeExporter backupFileTreeExporter, File file, String str, BackupCategory backupCategory, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        return backupFileTreeExporter.export(file, str, backupCategory, str2);
    }

    public final Result export(File root, String logicalPrefix, BackupCategory category, String sessionId) throws IOException {
        String logicalPrefix2 = logicalPrefix;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(logicalPrefix2, "logicalPrefix");
        Intrinsics.checkNotNullParameter(category, "category");
        Result result = new Result(0, 0, 0L, 0, 0, 31, null);
        if (!root.exists() || !root.isDirectory()) {
            return result;
        }
        File base = root.getCanonicalFile();
        int scanned = 0;
        Intrinsics.checkNotNull(base);
        for (File entry : FilesKt.walkTopDown(base)) {
            int scanned2 = scanned + 1;
            if (scanned2 % 32 == 0 && this.isCancelled.invoke().booleanValue()) {
                throw new CancellationException("Backup stopped");
            }
            if (!Intrinsics.areEqual(entry, base)) {
                String path = FilesKt.relativeTo(entry, base).getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                String rel = StringsKt.replace$default(path, File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null);
                boolean z = false;
                if (rel.length() == 0) {
                    continue;
                } else {
                    String logicalPath = logicalPrefix2 + "/" + rel;
                    if (isBackupArtifact(rel)) {
                        continue;
                    } else if (entry.isDirectory()) {
                        File[] fileArrListFiles = entry.listFiles();
                        if (fileArrListFiles != null) {
                            if (fileArrListFiles.length == 0) {
                                z = true;
                            }
                        }
                        if (z) {
                            this.fileIndex.write(BackupFileIndexEntry.INSTANCE.directory(logicalPath, category));
                            result.setDirectories(result.getDirectories() + 1);
                        }
                    } else if (entry.isFile()) {
                        long modified = entry.lastModified();
                        if (modified > 0 && modified > this.snapshotAtMillis) {
                            result.setFilesAfterSnapshot(result.getFilesAfterSnapshot() + 1);
                        } else {
                            BackupBlobStore.Outcome outcome = addFile(entry, logicalPath, sessionId, category, result);
                            if (outcome instanceof BackupBlobStore.Outcome.Stored) {
                                this.fileIndex.write(BackupFileIndexEntry.INSTANCE.file(logicalPath, ((BackupBlobStore.Outcome.Stored) outcome).getSize(), ((BackupBlobStore.Outcome.Stored) outcome).getSha256(), category));
                                result.setFilesIncluded(result.getFilesIncluded() + 1);
                                result.setBytesIncluded(result.getBytesIncluded() + ((BackupBlobStore.Outcome.Stored) outcome).getSize());
                            } else if (outcome instanceof BackupBlobStore.Outcome.Duplicate) {
                                this.fileIndex.write(BackupFileIndexEntry.INSTANCE.file(logicalPath, ((BackupBlobStore.Outcome.Duplicate) outcome).getSize(), ((BackupBlobStore.Outcome.Duplicate) outcome).getSha256(), category));
                                result.setFilesIncluded(result.getFilesIncluded() + 1);
                            } else if (!(outcome instanceof BackupBlobStore.Outcome.SkippedTooLarge)) {
                                if (outcome != null) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                this.fileIndex.write(BackupFileIndexEntry.INSTANCE.unreadable(logicalPath, entry.length(), category));
                                result.setFilesSkipped(result.getFilesSkipped() + 1);
                            } else {
                                this.fileIndex.write(BackupFileIndexEntry.INSTANCE.sizeSkipped(logicalPath, ((BackupBlobStore.Outcome.SkippedTooLarge) outcome).getSize(), category));
                                result.setFilesSkipped(result.getFilesSkipped() + 1);
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            logicalPrefix2 = logicalPrefix;
            scanned = scanned2;
        }
        return result;
    }

    private final BackupBlobStore.Outcome addFile(File file, String logicalPath, String sessionId, BackupCategory category, Result result) {
        try {
            return this.blobStore.addFile(file, logicalPath, sessionId);
        } catch (Exception e) {
            AppLogger.INSTANCE.error(TAG, "[Backup] unreadable file " + logicalPath + ": " + e.getMessage());
            return null;
        }
    }

    private final boolean isBackupArtifact(String rel) {
        if (StringsKt.endsWith$default(rel, ".minisbak", false, 2, (Object) null)) {
            return true;
        }
        return Intrinsics.areEqual(StringsKt.substringBefore$default(rel, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), BACKUPS_DIR_NAME);
    }
}
