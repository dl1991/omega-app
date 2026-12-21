package com.openminis.app.backup;

import coil.util.Utils;
import com.openminis.app.logging.AppLogger;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: BackupBlobStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0007\u0018\u0000 32\u00020\u0001:\u0003123B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003J\"\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u000f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000fJ\"\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u0010*\u001a\u00020\u000f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u000fH\u0002R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016¨\u00064"}, d2 = {"Lcom/openminis/app/backup/BackupBlobStore;", "", "stagingRoot", "Ljava/io/File;", "maxFileBytes", "", "<init>", "(Ljava/io/File;Ljava/lang/Long;)V", "Ljava/lang/Long;", "blobsRoot", "maxFileBytesForManifest", "getMaxFileBytesForManifest", "()Ljava/lang/Long;", "seen", "", "", "_blobIndex", "", "Lcom/openminis/app/backup/BackupBlobIndexEntry;", "blobIndex", "", "getBlobIndex", "()Ljava/util/List;", "value", "totalBytesStored", "getTotalBytesStored", "()J", "", "skippedFiles", "getSkippedFiles", "()I", "skippedBytes", "getSkippedBytes", "skippedPaths", "Lcom/openminis/app/backup/BackupBlobStore$SkippedPath;", "getSkippedPaths", "rehydrateFromFileIndex", "", "fileIndex", "addFile", "Lcom/openminis/app/backup/BackupBlobStore$Outcome;", "file", "logicalPath", "sessionId", "addBytes", "data", "", "blobFile", "digest", "SkippedPath", "Outcome", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupBlobStore {
    private static final String TAG = "Backup";
    private final List<BackupBlobIndexEntry> _blobIndex;
    private final File blobsRoot;
    private final Long maxFileBytes;
    private final Set<String> seen;
    private long skippedBytes;
    private int skippedFiles;
    private final List<SkippedPath> skippedPaths;
    private long totalBytesStored;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public BackupBlobStore(File stagingRoot, Long maxFileBytes) {
        Intrinsics.checkNotNullParameter(stagingRoot, "stagingRoot");
        this.maxFileBytes = maxFileBytes;
        this.blobsRoot = new File(stagingRoot, "blobs");
        this.seen = new LinkedHashSet();
        this._blobIndex = new ArrayList();
        this.skippedPaths = new ArrayList();
    }

    /* JADX INFO: renamed from: getMaxFileBytesForManifest, reason: from getter */
    public final Long getMaxFileBytes() {
        return this.maxFileBytes;
    }

    public final List<BackupBlobIndexEntry> getBlobIndex() {
        return this._blobIndex;
    }

    public final long getTotalBytesStored() {
        return this.totalBytesStored;
    }

    public final int getSkippedFiles() {
        return this.skippedFiles;
    }

    public final long getSkippedBytes() {
        return this.skippedBytes;
    }

    public final List<SkippedPath> getSkippedPaths() {
        return this.skippedPaths;
    }

    /* JADX INFO: compiled from: BackupBlobStore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/backup/BackupBlobStore$SkippedPath;", "", "path", "", "size", "", "<init>", "(Ljava/lang/String;J)V", "getPath", "()Ljava/lang/String;", "getSize", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SkippedPath {
        public static final int $stable = 0;
        private final String path;
        private final long size;

        public static /* synthetic */ SkippedPath copy$default(SkippedPath skippedPath, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = skippedPath.path;
            }
            if ((i & 2) != 0) {
                j = skippedPath.size;
            }
            return skippedPath.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        public final SkippedPath copy(String path, long size) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new SkippedPath(path, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SkippedPath)) {
                return false;
            }
            SkippedPath skippedPath = (SkippedPath) other;
            return Intrinsics.areEqual(this.path, skippedPath.path) && this.size == skippedPath.size;
        }

        public int hashCode() {
            return (this.path.hashCode() * 31) + Long.hashCode(this.size);
        }

        public String toString() {
            return "SkippedPath(path=" + this.path + ", size=" + this.size + ")";
        }

        public SkippedPath(String path, long size) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
            this.size = size;
        }

        public final String getPath() {
            return this.path;
        }

        public final long getSize() {
            return this.size;
        }
    }

    /* JADX INFO: compiled from: BackupBlobStore.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/backup/BackupBlobStore$Outcome;", "", "Stored", "Duplicate", "SkippedTooLarge", "Lcom/openminis/app/backup/BackupBlobStore$Outcome$Duplicate;", "Lcom/openminis/app/backup/BackupBlobStore$Outcome$SkippedTooLarge;", "Lcom/openminis/app/backup/BackupBlobStore$Outcome$Stored;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Outcome {

        /* JADX INFO: compiled from: BackupBlobStore.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/backup/BackupBlobStore$Outcome$Stored;", "Lcom/openminis/app/backup/BackupBlobStore$Outcome;", "sha256", "", "size", "", "<init>", "(Ljava/lang/String;J)V", "getSha256", "()Ljava/lang/String;", "getSize", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Stored implements Outcome {
            public static final int $stable = 0;
            private final String sha256;
            private final long size;

            public static /* synthetic */ Stored copy$default(Stored stored, String str, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = stored.sha256;
                }
                if ((i & 2) != 0) {
                    j = stored.size;
                }
                return stored.copy(str, j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSha256() {
                return this.sha256;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getSize() {
                return this.size;
            }

            public final Stored copy(String sha256, long size) {
                Intrinsics.checkNotNullParameter(sha256, "sha256");
                return new Stored(sha256, size);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Stored)) {
                    return false;
                }
                Stored stored = (Stored) other;
                return Intrinsics.areEqual(this.sha256, stored.sha256) && this.size == stored.size;
            }

            public int hashCode() {
                return (this.sha256.hashCode() * 31) + Long.hashCode(this.size);
            }

            public String toString() {
                return "Stored(sha256=" + this.sha256 + ", size=" + this.size + ")";
            }

            public Stored(String sha256, long size) {
                Intrinsics.checkNotNullParameter(sha256, "sha256");
                this.sha256 = sha256;
                this.size = size;
            }

            public final String getSha256() {
                return this.sha256;
            }

            public final long getSize() {
                return this.size;
            }
        }

        /* JADX INFO: compiled from: BackupBlobStore.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/backup/BackupBlobStore$Outcome$Duplicate;", "Lcom/openminis/app/backup/BackupBlobStore$Outcome;", "sha256", "", "size", "", "<init>", "(Ljava/lang/String;J)V", "getSha256", "()Ljava/lang/String;", "getSize", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Duplicate implements Outcome {
            public static final int $stable = 0;
            private final String sha256;
            private final long size;

            public static /* synthetic */ Duplicate copy$default(Duplicate duplicate, String str, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = duplicate.sha256;
                }
                if ((i & 2) != 0) {
                    j = duplicate.size;
                }
                return duplicate.copy(str, j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSha256() {
                return this.sha256;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getSize() {
                return this.size;
            }

            public final Duplicate copy(String sha256, long size) {
                Intrinsics.checkNotNullParameter(sha256, "sha256");
                return new Duplicate(sha256, size);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Duplicate)) {
                    return false;
                }
                Duplicate duplicate = (Duplicate) other;
                return Intrinsics.areEqual(this.sha256, duplicate.sha256) && this.size == duplicate.size;
            }

            public int hashCode() {
                return (this.sha256.hashCode() * 31) + Long.hashCode(this.size);
            }

            public String toString() {
                return "Duplicate(sha256=" + this.sha256 + ", size=" + this.size + ")";
            }

            public Duplicate(String sha256, long size) {
                Intrinsics.checkNotNullParameter(sha256, "sha256");
                this.sha256 = sha256;
                this.size = size;
            }

            public final String getSha256() {
                return this.sha256;
            }

            public final long getSize() {
                return this.size;
            }
        }

        /* JADX INFO: compiled from: BackupBlobStore.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/backup/BackupBlobStore$Outcome$SkippedTooLarge;", "Lcom/openminis/app/backup/BackupBlobStore$Outcome;", "size", "", "<init>", "(J)V", "getSize", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SkippedTooLarge implements Outcome {
            public static final int $stable = 0;
            private final long size;

            public static /* synthetic */ SkippedTooLarge copy$default(SkippedTooLarge skippedTooLarge, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = skippedTooLarge.size;
                }
                return skippedTooLarge.copy(j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getSize() {
                return this.size;
            }

            public final SkippedTooLarge copy(long size) {
                return new SkippedTooLarge(size);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SkippedTooLarge) && this.size == ((SkippedTooLarge) other).size;
            }

            public int hashCode() {
                return Long.hashCode(this.size);
            }

            public String toString() {
                return "SkippedTooLarge(size=" + this.size + ")";
            }

            public SkippedTooLarge(long size) {
                this.size = size;
            }

            public final long getSize() {
                return this.size;
            }
        }
    }

    public final void rehydrateFromFileIndex(File fileIndex) {
        Object objM13175constructorimpl;
        String sha;
        this = this;
        Intrinsics.checkNotNullParameter(fileIndex, "fileIndex");
        if (fileIndex.exists()) {
            int restored = 0;
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(fileIndex), Charsets.UTF_8);
            Reader $this$useLines$iv = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            BufferedReader bufferedReader = $this$useLines$iv instanceof BufferedReader ? (BufferedReader) $this$useLines$iv : new BufferedReader($this$useLines$iv, 8192);
            try {
                BufferedReader it$iv = bufferedReader;
                for (String line : TextStreamsKt.lineSequence(it$iv)) {
                    if (!StringsKt.isBlank(line)) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            BackupBlobStore backupBlobStore = this;
                            objM13175constructorimpl = Result.m13175constructorimpl((BackupFileIndexEntry) BackupFormat.INSTANCE.getJson().decodeFromString(BackupFileIndexEntry.INSTANCE.serializer(), line));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        BackupFileIndexEntry entry = (BackupFileIndexEntry) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                        if (entry != null && (sha = entry.getSha256()) != null && entry.getSkipped() == null && !Intrinsics.areEqual((Object) entry.isDirectory(), (Object) true) && this.seen.add(sha)) {
                            File blob = this.blobFile(sha);
                            if (blob.exists()) {
                                this.totalBytesStored += entry.getSize();
                                this._blobIndex.add(new BackupBlobIndexEntry(sha, entry.getSize(), entry.getPath(), null, INSTANCE.mimeType(entry.getPath())));
                                restored++;
                            } else {
                                this.seen.remove(sha);
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
                if (restored > 0) {
                    AppLogger.INSTANCE.info(TAG, "[Backup] resume: recovered " + restored + " blob(s) from a previous attempt");
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        }
    }

    public static /* synthetic */ Outcome addFile$default(BackupBlobStore backupBlobStore, File file, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return backupBlobStore.addFile(file, str, str2);
    }

    public final Outcome addFile(File file, String logicalPath, String sessionId) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(logicalPath, "logicalPath");
        long size = file.length();
        if (this.maxFileBytes != null && size > this.maxFileBytes.longValue()) {
            this.skippedFiles++;
            this.skippedBytes += size;
            this.skippedPaths.add(new SkippedPath(logicalPath, size));
            AppLogger.INSTANCE.info(TAG, "[Backup] skip (size cap) " + logicalPath + " size=" + size + " > " + this.maxFileBytes);
            return new Outcome.SkippedTooLarge(size);
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream it = fileInputStream;
            String digest = INSTANCE.sha256(it);
            CloseableKt.closeFinally(fileInputStream, null);
            if (this.seen.contains(digest)) {
                return new Outcome.Duplicate(digest, size);
            }
            File dest = blobFile(digest);
            File parentFile = dest.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (dest.exists()) {
                dest.delete();
            }
            FilesKt.copyTo$default(file, dest, true, 0, 4, null);
            this.seen.add(digest);
            this.totalBytesStored += size;
            this._blobIndex.add(new BackupBlobIndexEntry(digest, size, logicalPath, sessionId, INSTANCE.mimeType(logicalPath)));
            return new Outcome.Stored(digest, size);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ Outcome addBytes$default(BackupBlobStore backupBlobStore, byte[] bArr, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return backupBlobStore.addBytes(bArr, str, str2);
    }

    public final Outcome addBytes(byte[] data, String logicalPath, String sessionId) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(logicalPath, "logicalPath");
        long size = data.length;
        if (this.maxFileBytes != null && size > this.maxFileBytes.longValue()) {
            this.skippedFiles++;
            this.skippedBytes += size;
            this.skippedPaths.add(new SkippedPath(logicalPath, size));
            return new Outcome.SkippedTooLarge(size);
        }
        Companion companion = INSTANCE;
        byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(data);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        String digest = companion.toHex(bArrDigest);
        if (this.seen.contains(digest)) {
            return new Outcome.Duplicate(digest, size);
        }
        File dest = blobFile(digest);
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.writeBytes(dest, data);
        this.seen.add(digest);
        this.totalBytesStored += size;
        this._blobIndex.add(new BackupBlobIndexEntry(digest, size, logicalPath, sessionId, INSTANCE.mimeType(logicalPath)));
        return new Outcome.Stored(digest, size);
    }

    private final File blobFile(String digest) {
        return new File(new File(this.blobsRoot, StringsKt.take(digest, 2)), digest);
    }

    /* JADX INFO: compiled from: BackupBlobStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\f\u001a\u00020\u0005*\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/backup/BackupBlobStore$Companion;", "", "<init>", "()V", "TAG", "", "sha256", "input", "Ljava/io/InputStream;", "sha256OfFile", "file", "Ljava/io/File;", "toHex", "", "mimeType", "path", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String sha256(InputStream input) throws NoSuchAlgorithmException, IOException {
            Intrinsics.checkNotNullParameter(input, "input");
            MessageDigest digest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] buf = new byte[1048576];
            while (true) {
                int n = input.read(buf);
                if (n >= 0) {
                    digest.update(buf, 0, n);
                } else {
                    byte[] bArrDigest = digest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return toHex(bArrDigest);
                }
            }
        }

        public final String sha256OfFile(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            InputStream fileInputStream = new FileInputStream(file);
            BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
            try {
                BufferedInputStream it = bufferedInputStream;
                String strSha256 = BackupBlobStore.INSTANCE.sha256(it);
                CloseableKt.closeFinally(bufferedInputStream, null);
                return strSha256;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedInputStream, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String toHex(byte[] $this$toHex) {
            return ArraysKt.joinToString$default($this$toHex, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.backup.BackupBlobStore$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BackupBlobStore.Companion.toHex$lambda$1(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence toHex$lambda$1(byte it) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:53:0x00bc A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x00c9 A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:65:0x00e3 A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:74:0x0100 A[ORIG_RETURN, RETURN] */
        public final String mimeType(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            String lowerCase = StringsKt.substringAfterLast(path, '.', "").toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase) {
                case "md":
                    return "text/markdown";
                case "gif":
                    return "image/gif";
                case "jpg":
                    return Utils.MIME_TYPE_JPEG;
                case "m4a":
                    return "audio/mp4";
                case "m4v":
                    return "video/mp4";
                case "log":
                    return "text/plain";
                case "mp3":
                    return "audio/mpeg";
                case "mp4":
                    return "video/mp4";
                case "mov":
                    return "video/quicktime";
                case "pdf":
                    return "application/pdf";
                case "png":
                    return "image/png";
                case "txt":
                    return "text/plain";
                case "wav":
                    return "audio/wav";
                case "zip":
                    return "application/zip";
                case "heic":
                    return Utils.MIME_TYPE_HEIC;
                case "jpeg":
                    return Utils.MIME_TYPE_JPEG;
                case "json":
                    return "application/json";
                case "webp":
                    return Utils.MIME_TYPE_WEBP;
                default:
                    return null;
            }
        }
    }
}
