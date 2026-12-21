package com.openminis.app.backup;

import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BackupRestoreFiles.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\t2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0011J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/backup/BackupRestoreFiles;", "", "<init>", "()V", "TAG", "", "restore", "Lcom/openminis/app/backup/BackupRestoreFiles$Result;", "packageRoot", "Ljava/io/File;", "fileIndex", "", "Lcom/openminis/app/backup/BackupFileIndexEntry;", "category", "Lcom/openminis/app/backup/BackupCategory;", "containmentRoot", "destinationFor", "Lkotlin/Function1;", "writeViaStagedSwap", "", "blob", "dest", "logicalPath", "isContained", "candidate", "root", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupRestoreFiles {
    public static final int $stable = 0;
    public static final BackupRestoreFiles INSTANCE = new BackupRestoreFiles();
    private static final String TAG = "Restore";

    private BackupRestoreFiles() {
    }

    /* JADX INFO: compiled from: BackupRestoreFiles.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006)"}, d2 = {"Lcom/openminis/app/backup/BackupRestoreFiles$Result;", "", "written", "", "bytes", "", "missingBlobs", "sizeSkippedInPackage", "notDownloadedInPackage", "rejectedPaths", "<init>", "(IJIIII)V", "getWritten", "()I", "setWritten", "(I)V", "getBytes", "()J", "setBytes", "(J)V", "getMissingBlobs", "setMissingBlobs", "getSizeSkippedInPackage", "setSizeSkippedInPackage", "getNotDownloadedInPackage", "setNotDownloadedInPackage", "getRejectedPaths", "setRejectedPaths", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private long bytes;
        private int missingBlobs;
        private int notDownloadedInPackage;
        private int rejectedPaths;
        private int sizeSkippedInPackage;
        private int written;

        public Result() {
            this(0, 0L, 0, 0, 0, 0, 63, null);
        }

        public static /* synthetic */ Result copy$default(Result result, int i, long j, int i2, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i = result.written;
            }
            if ((i6 & 2) != 0) {
                j = result.bytes;
            }
            long j2 = j;
            if ((i6 & 4) != 0) {
                i2 = result.missingBlobs;
            }
            int i7 = i2;
            if ((i6 & 8) != 0) {
                i3 = result.sizeSkippedInPackage;
            }
            int i8 = i3;
            if ((i6 & 16) != 0) {
                i4 = result.notDownloadedInPackage;
            }
            int i9 = i4;
            if ((i6 & 32) != 0) {
                i5 = result.rejectedPaths;
            }
            return result.copy(i, j2, i7, i8, i9, i5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWritten() {
            return this.written;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getBytes() {
            return this.bytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMissingBlobs() {
            return this.missingBlobs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSizeSkippedInPackage() {
            return this.sizeSkippedInPackage;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getNotDownloadedInPackage() {
            return this.notDownloadedInPackage;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getRejectedPaths() {
            return this.rejectedPaths;
        }

        public final Result copy(int written, long bytes, int missingBlobs, int sizeSkippedInPackage, int notDownloadedInPackage, int rejectedPaths) {
            return new Result(written, bytes, missingBlobs, sizeSkippedInPackage, notDownloadedInPackage, rejectedPaths);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.written == result.written && this.bytes == result.bytes && this.missingBlobs == result.missingBlobs && this.sizeSkippedInPackage == result.sizeSkippedInPackage && this.notDownloadedInPackage == result.notDownloadedInPackage && this.rejectedPaths == result.rejectedPaths;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.written) * 31) + Long.hashCode(this.bytes)) * 31) + Integer.hashCode(this.missingBlobs)) * 31) + Integer.hashCode(this.sizeSkippedInPackage)) * 31) + Integer.hashCode(this.notDownloadedInPackage)) * 31) + Integer.hashCode(this.rejectedPaths);
        }

        public String toString() {
            return "Result(written=" + this.written + ", bytes=" + this.bytes + ", missingBlobs=" + this.missingBlobs + ", sizeSkippedInPackage=" + this.sizeSkippedInPackage + ", notDownloadedInPackage=" + this.notDownloadedInPackage + ", rejectedPaths=" + this.rejectedPaths + ")";
        }

        public Result(int written, long bytes, int missingBlobs, int sizeSkippedInPackage, int notDownloadedInPackage, int rejectedPaths) {
            this.written = written;
            this.bytes = bytes;
            this.missingBlobs = missingBlobs;
            this.sizeSkippedInPackage = sizeSkippedInPackage;
            this.notDownloadedInPackage = notDownloadedInPackage;
            this.rejectedPaths = rejectedPaths;
        }

        public /* synthetic */ Result(int i, long j, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0L : j, (i6 & 4) != 0 ? 0 : i2, (i6 & 8) != 0 ? 0 : i3, (i6 & 16) != 0 ? 0 : i4, (i6 & 32) != 0 ? 0 : i5);
        }

        public final int getWritten() {
            return this.written;
        }

        public final void setWritten(int i) {
            this.written = i;
        }

        public final long getBytes() {
            return this.bytes;
        }

        public final void setBytes(long j) {
            this.bytes = j;
        }

        public final int getMissingBlobs() {
            return this.missingBlobs;
        }

        public final void setMissingBlobs(int i) {
            this.missingBlobs = i;
        }

        public final int getSizeSkippedInPackage() {
            return this.sizeSkippedInPackage;
        }

        public final void setSizeSkippedInPackage(int i) {
            this.sizeSkippedInPackage = i;
        }

        public final int getNotDownloadedInPackage() {
            return this.notDownloadedInPackage;
        }

        public final void setNotDownloadedInPackage(int i) {
            this.notDownloadedInPackage = i;
        }

        public final int getRejectedPaths() {
            return this.rejectedPaths;
        }

        public final void setRejectedPaths(int i) {
            this.rejectedPaths = i;
        }
    }

    public final Result restore(File packageRoot, List<BackupFileIndexEntry> fileIndex, BackupCategory category, File containmentRoot, Function1<? super String, ? extends File> destinationFor) {
        File packageRoot2 = packageRoot;
        Function1<? super String, ? extends File> destinationFor2 = destinationFor;
        Intrinsics.checkNotNullParameter(packageRoot2, "packageRoot");
        Intrinsics.checkNotNullParameter(fileIndex, "fileIndex");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(containmentRoot, "containmentRoot");
        Intrinsics.checkNotNullParameter(destinationFor2, "destinationFor");
        Result result = new Result(0, 0L, 0, 0, 0, 0, 63, null);
        File root = containmentRoot.getCanonicalFile();
        for (BackupFileIndexEntry entry : fileIndex) {
            if (!Intrinsics.areEqual(entry.getCategory(), category.getKey())) {
                packageRoot2 = packageRoot;
                destinationFor2 = destinationFor;
            } else if (entry.getSkipped() != null) {
                String skipped = entry.getSkipped();
                if (Intrinsics.areEqual(skipped, "size")) {
                    result.setSizeSkippedInPackage(result.getSizeSkippedInPackage() + 1);
                } else if (Intrinsics.areEqual(skipped, "not_downloaded")) {
                    result.setNotDownloadedInPackage(result.getNotDownloadedInPackage() + 1);
                } else {
                    result.setSizeSkippedInPackage(result.getSizeSkippedInPackage() + 1);
                }
            } else {
                File dest = destinationFor2.invoke(entry.getPath());
                if (dest != null) {
                    Intrinsics.checkNotNull(root);
                    if (!isContained(dest, root)) {
                        AppLogger.INSTANCE.error(TAG, "[Restore] REJECTED path escaping its category root: " + entry.getPath());
                        result.setRejectedPaths(result.getRejectedPaths() + 1);
                    } else if (Intrinsics.areEqual((Object) entry.isDirectory(), (Object) true)) {
                        dest.mkdirs();
                    } else {
                        String sha = entry.getSha256();
                        if (sha != null) {
                            File blob = new File(new File(new File(packageRoot2, "blobs"), StringsKt.take(sha, 2)), sha);
                            if (!blob.isFile()) {
                                AppLogger.INSTANCE.info(TAG, "[Restore] index references a blob not in the package: " + entry.getPath() + " sha=" + StringsKt.take(sha, 12));
                                result.setMissingBlobs(result.getMissingBlobs() + 1);
                                packageRoot2 = packageRoot;
                                destinationFor2 = destinationFor;
                            } else {
                                File parentFile = dest.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                if (!writeViaStagedSwap(blob, dest, entry.getPath())) {
                                    packageRoot2 = packageRoot;
                                    destinationFor2 = destinationFor;
                                } else {
                                    result.setWritten(result.getWritten() + 1);
                                    result.setBytes(result.getBytes() + entry.getSize());
                                    packageRoot2 = packageRoot;
                                    destinationFor2 = destinationFor;
                                }
                            }
                        }
                    }
                }
            }
        }
        return result;
    }

    private final boolean writeViaStagedSwap(File blob, File dest, String logicalPath) {
        File staged = new File(dest.getParentFile(), ".restore-" + UUID.randomUUID() + ".tmp");
        try {
            FilesKt.copyTo$default(blob, staged, true, 0, 4, null);
            if (!staged.renameTo(dest)) {
                if (dest.exists() && !dest.delete()) {
                    throw new BackupException("cannot replace " + logicalPath, null, 2, null);
                }
                if (!staged.renameTo(dest)) {
                    throw new BackupException("cannot finalise " + logicalPath, null, 2, null);
                }
            }
            return true;
        } catch (Exception e) {
            AppLogger.INSTANCE.error(TAG, "[Restore] failed to write " + logicalPath + ": " + e.getMessage());
            staged.delete();
            return false;
        }
    }

    private final boolean isContained(File candidate, File root) {
        Object objM13175constructorimpl;
        File target;
        File canonicalFile;
        boolean z;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            BackupRestoreFiles backupRestoreFiles = this;
            String rootPath = root.getCanonicalPath();
            if (!candidate.exists()) {
                File parentFile = candidate.getParentFile();
                if (parentFile != null && (canonicalFile = parentFile.getCanonicalFile()) != null) {
                    target = new File(canonicalFile, candidate.getName());
                }
                return false;
            }
            target = candidate.getCanonicalFile();
            String path = target.getPath();
            if (!Intrinsics.areEqual(path, rootPath)) {
                Intrinsics.checkNotNull(path);
                z = StringsKt.startsWith$default(path, new StringBuilder().append(rootPath).append(File.separator).toString(), false, 2, (Object) null);
            }
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM13175constructorimpl = kotlin.Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }
}
