package com.openminis.app.data.session;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FileTreeWalk;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: OrphanedSessionFiles.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0004\u0015\u0016\u0017\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007JD\u0010\u000b\u001a\u00020\f2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/session/OrphanedSessionFiles;", "", Routes.STORAGE, "Lcom/openminis/app/data/session/SessionStorage;", "<init>", "(Lcom/openminis/app/data/session/SessionStorage;)V", "listFolders", "", "", "", "Ljava/io/File;", "scan", "Lcom/openminis/app/data/session/OrphanedSessionFiles$Scan;", "listed", "knownIds", "", "inUse", "nowMs", "", "delete", "Lcom/openminis/app/data/session/OrphanedSessionFiles$Result;", "Folder", "Scan", "Result", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrphanedSessionFiles {
    public static final long MIN_AGE_MS = 3600000;
    private final SessionStorage storage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex UUID_RE = new Regex("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    public OrphanedSessionFiles(SessionStorage storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.storage = storage;
    }

    /* JADX INFO: compiled from: OrphanedSessionFiles.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J>\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/openminis/app/data/session/OrphanedSessionFiles$Folder;", "", "id", "", "dirs", "", "Ljava/io/File;", "size", "", "newestModifiedMs", "<init>", "(Ljava/lang/String;Ljava/util/List;JLjava/lang/Long;)V", "getId", "()Ljava/lang/String;", "getDirs", "()Ljava/util/List;", "getSize", "()J", "getNewestModifiedMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/util/List;JLjava/lang/Long;)Lcom/openminis/app/data/session/OrphanedSessionFiles$Folder;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Folder {
        public static final int $stable = 8;
        private final List<File> dirs;
        private final String id;
        private final Long newestModifiedMs;
        private final long size;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Folder copy$default(Folder folder, String str, List list, long j, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = folder.id;
            }
            if ((i & 2) != 0) {
                list = folder.dirs;
            }
            List list2 = list;
            if ((i & 4) != 0) {
                j = folder.size;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                l = folder.newestModifiedMs;
            }
            return folder.copy(str, list2, j2, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final List<File> component2() {
            return this.dirs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getNewestModifiedMs() {
            return this.newestModifiedMs;
        }

        public final Folder copy(String id, List<? extends File> dirs, long size, Long newestModifiedMs) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(dirs, "dirs");
            return new Folder(id, dirs, size, newestModifiedMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Folder)) {
                return false;
            }
            Folder folder = (Folder) other;
            return Intrinsics.areEqual(this.id, folder.id) && Intrinsics.areEqual(this.dirs, folder.dirs) && this.size == folder.size && Intrinsics.areEqual(this.newestModifiedMs, folder.newestModifiedMs);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.dirs.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + (this.newestModifiedMs == null ? 0 : this.newestModifiedMs.hashCode());
        }

        public String toString() {
            return "Folder(id=" + this.id + ", dirs=" + this.dirs + ", size=" + this.size + ", newestModifiedMs=" + this.newestModifiedMs + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Folder(String id, List<? extends File> dirs, long size, Long newestModifiedMs) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(dirs, "dirs");
            this.id = id;
            this.dirs = dirs;
            this.size = size;
            this.newestModifiedMs = newestModifiedMs;
        }

        public final List<File> getDirs() {
            return this.dirs;
        }

        public final String getId() {
            return this.id;
        }

        public final Long getNewestModifiedMs() {
            return this.newestModifiedMs;
        }

        public final long getSize() {
            return this.size;
        }
    }

    /* JADX INFO: compiled from: OrphanedSessionFiles.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/data/session/OrphanedSessionFiles$Scan;", "", "removable", "", "Lcom/openminis/app/data/session/OrphanedSessionFiles$Folder;", AppsAfterTask.KEY_KEPT, "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getRemovable", "()Ljava/util/List;", "getKept", "removableBytes", "", "getRemovableBytes", "()J", "keptBytes", "getKeptBytes", "totalBytes", "getTotalBytes", "isEmpty", "", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Scan {
        public static final int $stable = 8;
        private final List<Folder> kept;
        private final List<Folder> removable;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Scan copy$default(Scan scan, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = scan.removable;
            }
            if ((i & 2) != 0) {
                list2 = scan.kept;
            }
            return scan.copy(list, list2);
        }

        public final List<Folder> component1() {
            return this.removable;
        }

        public final List<Folder> component2() {
            return this.kept;
        }

        public final Scan copy(List<Folder> removable, List<Folder> kept) {
            Intrinsics.checkNotNullParameter(removable, "removable");
            Intrinsics.checkNotNullParameter(kept, "kept");
            return new Scan(removable, kept);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scan)) {
                return false;
            }
            Scan scan = (Scan) other;
            return Intrinsics.areEqual(this.removable, scan.removable) && Intrinsics.areEqual(this.kept, scan.kept);
        }

        public int hashCode() {
            return (this.removable.hashCode() * 31) + this.kept.hashCode();
        }

        public String toString() {
            return "Scan(removable=" + this.removable + ", kept=" + this.kept + ")";
        }

        public Scan(List<Folder> removable, List<Folder> kept) {
            Intrinsics.checkNotNullParameter(removable, "removable");
            Intrinsics.checkNotNullParameter(kept, "kept");
            this.removable = removable;
            this.kept = kept;
        }

        public final List<Folder> getKept() {
            return this.kept;
        }

        public final List<Folder> getRemovable() {
            return this.removable;
        }

        public final long getRemovableBytes() {
            long size = 0;
            for (Folder it : this.removable) {
                size += it.getSize();
            }
            return size;
        }

        public final long getKeptBytes() {
            long size = 0;
            for (Folder it : this.kept) {
                size += it.getSize();
            }
            return size;
        }

        public final long getTotalBytes() {
            return getRemovableBytes() + getKeptBytes();
        }

        public final boolean isEmpty() {
            return this.removable.isEmpty() && this.kept.isEmpty();
        }
    }

    /* JADX INFO: compiled from: OrphanedSessionFiles.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/data/session/OrphanedSessionFiles$Result;", "", "removedCount", "", "freedBytes", "", "keptBytes", "failedPaths", "", "", "<init>", "(IJJLjava/util/List;)V", "getRemovedCount", "()I", "getFreedBytes", "()J", "getKeptBytes", "getFailedPaths", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final List<String> failedPaths;
        private final long freedBytes;
        private final long keptBytes;
        private final int removedCount;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, int i, long j, long j2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = result.removedCount;
            }
            if ((i2 & 2) != 0) {
                j = result.freedBytes;
            }
            long j3 = j;
            if ((i2 & 4) != 0) {
                j2 = result.keptBytes;
            }
            long j4 = j2;
            if ((i2 & 8) != 0) {
                list = result.failedPaths;
            }
            return result.copy(i, j3, j4, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRemovedCount() {
            return this.removedCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getFreedBytes() {
            return this.freedBytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getKeptBytes() {
            return this.keptBytes;
        }

        public final List<String> component4() {
            return this.failedPaths;
        }

        public final Result copy(int removedCount, long freedBytes, long keptBytes, List<String> failedPaths) {
            Intrinsics.checkNotNullParameter(failedPaths, "failedPaths");
            return new Result(removedCount, freedBytes, keptBytes, failedPaths);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.removedCount == result.removedCount && this.freedBytes == result.freedBytes && this.keptBytes == result.keptBytes && Intrinsics.areEqual(this.failedPaths, result.failedPaths);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.removedCount) * 31) + Long.hashCode(this.freedBytes)) * 31) + Long.hashCode(this.keptBytes)) * 31) + this.failedPaths.hashCode();
        }

        public String toString() {
            return "Result(removedCount=" + this.removedCount + ", freedBytes=" + this.freedBytes + ", keptBytes=" + this.keptBytes + ", failedPaths=" + this.failedPaths + ")";
        }

        public Result(int removedCount, long freedBytes, long keptBytes, List<String> failedPaths) {
            Intrinsics.checkNotNullParameter(failedPaths, "failedPaths");
            this.removedCount = removedCount;
            this.freedBytes = freedBytes;
            this.keptBytes = keptBytes;
            this.failedPaths = failedPaths;
        }

        public final List<String> getFailedPaths() {
            return this.failedPaths;
        }

        public final long getFreedBytes() {
            return this.freedBytes;
        }

        public final long getKeptBytes() {
            return this.keptBytes;
        }

        public final int getRemovedCount() {
            return this.removedCount;
        }
    }

    public final Map<String, List<File>> listFolders() {
        Iterable $this$forEach$iv;
        String str;
        int $i$f$forEach;
        String str2;
        Iterator it;
        Object answer$iv;
        Object answer$iv2;
        Map out = new LinkedHashMap();
        File[] fileArrListFiles = this.storage.getSessionsRoot().listFiles();
        String str3 = "getName(...)";
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                Companion companion = INSTANCE;
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (companion.isUuid(name)) {
                    Companion companion2 = INSTANCE;
                    Intrinsics.checkNotNull(file);
                    if (companion2.isRealDir(file)) {
                        Map $this$getOrPut$iv = out;
                        String name2 = file.getName();
                        Object value$iv = $this$getOrPut$iv.get(name2);
                        if (value$iv == null) {
                            answer$iv2 = new ArrayList();
                            $this$getOrPut$iv.put(name2, answer$iv2);
                        } else {
                            answer$iv2 = value$iv;
                        }
                        ((List) answer$iv2).add(file);
                    }
                }
            }
        }
        File[] fileArrListFiles2 = this.storage.getMediaRoot().listFiles();
        if (fileArrListFiles2 != null) {
            Collection destination$iv$iv = new ArrayList();
            for (File file2 : fileArrListFiles2) {
                Companion companion3 = INSTANCE;
                Intrinsics.checkNotNull(file2);
                if (companion3.isRealDir(file2)) {
                    destination$iv$iv.add(file2);
                }
            }
            Iterable<File> $this$forEach$iv2 = (List) destination$iv$iv;
            int $i$f$forEach2 = 0;
            for (File y : $this$forEach$iv2) {
                File[] fileArrListFiles3 = y.listFiles();
                if (fileArrListFiles3 != null) {
                    Collection destination$iv$iv2 = new ArrayList();
                    int length = fileArrListFiles3.length;
                    int i = 0;
                    while (i < length) {
                        File file3 = fileArrListFiles3[i];
                        Iterable $this$forEach$iv3 = $this$forEach$iv2;
                        Companion companion4 = INSTANCE;
                        Intrinsics.checkNotNull(file3);
                        int $i$f$forEach3 = $i$f$forEach2;
                        if (companion4.isRealDir(file3)) {
                            destination$iv$iv2.add(file3);
                        }
                        i++;
                        $this$forEach$iv2 = $this$forEach$iv3;
                        $i$f$forEach2 = $i$f$forEach3;
                    }
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    Iterable $this$forEach$iv4 = (List) destination$iv$iv2;
                    int $i$f$forEach4 = 0;
                    Iterator it2 = $this$forEach$iv4.iterator();
                    while (it2.hasNext()) {
                        Object element$iv = it2.next();
                        File m = (File) element$iv;
                        File[] fileArrListFiles4 = m.listFiles();
                        if (fileArrListFiles4 != null) {
                            Collection destination$iv$iv3 = new ArrayList();
                            int length2 = fileArrListFiles4.length;
                            int $i$f$forEach5 = 0;
                            while ($i$f$forEach5 < length2) {
                                int i2 = length2;
                                File file4 = fileArrListFiles4[$i$f$forEach5];
                                Iterator it3 = it2;
                                Companion companion5 = INSTANCE;
                                Intrinsics.checkNotNull(file4);
                                Object element$iv2 = element$iv;
                                if (companion5.isRealDir(file4)) {
                                    destination$iv$iv3.add(file4);
                                }
                                $i$f$forEach5++;
                                length2 = i2;
                                it2 = it3;
                                element$iv = element$iv2;
                            }
                            it = it2;
                            Iterable $this$forEach$iv5 = (List) destination$iv$iv3;
                            int $i$f$forEach6 = 0;
                            Iterator it4 = $this$forEach$iv5.iterator();
                            while (it4.hasNext()) {
                                Object element$iv3 = it4.next();
                                File day = (File) element$iv3;
                                File[] fileArrListFiles5 = day.listFiles();
                                if (fileArrListFiles5 != null) {
                                    int length3 = fileArrListFiles5.length;
                                    int $i$f$forEach7 = 0;
                                    while ($i$f$forEach7 < length3) {
                                        File file5 = fileArrListFiles5[$i$f$forEach7];
                                        int i3 = length3;
                                        Companion companion6 = INSTANCE;
                                        Iterator it5 = it4;
                                        String name3 = file5.getName();
                                        Intrinsics.checkNotNullExpressionValue(name3, str3);
                                        if (companion6.isUuid(name3)) {
                                            Companion companion7 = INSTANCE;
                                            Intrinsics.checkNotNull(file5);
                                            if (companion7.isRealDir(file5)) {
                                                Map $this$getOrPut$iv2 = out;
                                                String name4 = file5.getName();
                                                Object value$iv2 = $this$getOrPut$iv2.get(name4);
                                                if (value$iv2 == null) {
                                                    answer$iv = new ArrayList();
                                                    $this$getOrPut$iv2.put(name4, answer$iv);
                                                } else {
                                                    answer$iv = value$iv2;
                                                }
                                                ((List) answer$iv).add(file5);
                                            } else {
                                                element$iv3 = element$iv3;
                                            }
                                        } else {
                                            element$iv3 = element$iv3;
                                        }
                                        $i$f$forEach7++;
                                        str3 = str3;
                                        length3 = i3;
                                        it4 = it5;
                                        element$iv3 = element$iv3;
                                    }
                                }
                                $this$forEach$iv5 = $this$forEach$iv5;
                                $i$f$forEach6 = $i$f$forEach6;
                                str3 = str3;
                                it4 = it4;
                            }
                            str2 = str3;
                        } else {
                            str2 = str3;
                            it = it2;
                        }
                        $this$forEach$iv4 = $this$forEach$iv4;
                        $i$f$forEach4 = $i$f$forEach4;
                        str3 = str2;
                        it2 = it;
                    }
                    str = str3;
                } else {
                    $this$forEach$iv = $this$forEach$iv2;
                    str = str3;
                    $i$f$forEach = $i$f$forEach2;
                }
                $this$forEach$iv2 = $this$forEach$iv;
                $i$f$forEach2 = $i$f$forEach;
                str3 = str;
            }
        }
        return out;
    }

    public final Scan scan(Map<String, ? extends List<? extends File>> listed, Set<String> knownIds, Set<String> inUse, long nowMs) {
        Intrinsics.checkNotNullParameter(listed, "listed");
        Intrinsics.checkNotNullParameter(knownIds, "knownIds");
        Intrinsics.checkNotNullParameter(inUse, "inUse");
        Set<String> $this$mapTo$iv = knownIds;
        Collection destination$iv = new HashSet();
        for (Object item$iv : $this$mapTo$iv) {
            String it = (String) item$iv;
            String lowerCase = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv.add(lowerCase);
        }
        HashSet known = (HashSet) destination$iv;
        Set<String> $this$mapTo$iv2 = inUse;
        Collection destination$iv2 = new HashSet();
        for (Object item$iv2 : $this$mapTo$iv2) {
            String it2 = (String) item$iv2;
            String lowerCase2 = it2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            destination$iv2.add(lowerCase2);
        }
        HashSet busy = (HashSet) destination$iv2;
        ArrayList removable = new ArrayList();
        ArrayList kept = new ArrayList();
        for (Map.Entry<String, ? extends List<? extends File>> entry : listed.entrySet()) {
            String id = entry.getKey();
            Iterable iterable = (List) entry.getValue();
            String lowerCase3 = id.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (!known.contains(lowerCase3)) {
                String lowerCase4 = id.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                if (!busy.contains(lowerCase4)) {
                    Iterable $this$filter$iv = iterable;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        File it3 = (File) element$iv$iv;
                        if (it3.exists()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    List<File> present = (List) destination$iv$iv;
                    if (!present.isEmpty()) {
                        Long newest = INSTANCE.newestModified(present);
                        long jDirectorySize = 0;
                        for (File it4 : present) {
                            jDirectorySize += SessionStorage.INSTANCE.directorySize(it4);
                        }
                        Folder folder = new Folder(id, present, jDirectorySize, newest);
                        if (newest == null || nowMs - newest.longValue() < 3600000) {
                            kept.add(folder);
                        } else {
                            removable.add(folder);
                        }
                    }
                }
            }
        }
        return new Scan(removable, kept);
    }

    public final Result delete(Scan scan) {
        Intrinsics.checkNotNullParameter(scan, "scan");
        long freed = 0;
        int removed = 0;
        ArrayList failed = new ArrayList();
        for (Folder f : scan.getRemovable()) {
            SessionStorage.DeleteResult r = this.storage.deleteFilesDetailed(f.getId());
            freed += r.getFreed();
            if (r.isComplete()) {
                removed++;
            } else {
                CollectionsKt.addAll(failed, r.getFailedPaths());
            }
        }
        return new Result(removed, freed, scan.getKeptBytes(), failed);
    }

    /* JADX INFO: compiled from: OrphanedSessionFiles.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/data/session/OrphanedSessionFiles$Companion;", "", "<init>", "()V", "MIN_AGE_MS", "", "UUID_RE", "Lkotlin/text/Regex;", "isUuid", "", HintConstants.AUTOFILL_HINT_NAME, "", "isRealDir", "f", "Ljava/io/File;", "newestModified", "dirs", "", "(Ljava/util/List;)Ljava/lang/Long;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isUuid(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return OrphanedSessionFiles.UUID_RE.matches(name);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isRealDir(File f) {
            try {
                return Files.isDirectory(f.toPath(), LinkOption.NOFOLLOW_LINKS);
            } catch (Exception e) {
                return false;
            }
        }

        public final Long newestModified(List<? extends File> dirs) {
            Intrinsics.checkNotNullParameter(dirs, "dirs");
            long newest = 0;
            Iterator<? extends File> it = dirs.iterator();
            while (true) {
                if (it.hasNext()) {
                    final File d = it.next();
                    FileTreeWalk seq = FilesKt.walkTopDown(d).onEnter(new Function1() { // from class: com.openminis.app.data.session.OrphanedSessionFiles$Companion$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(OrphanedSessionFiles.Companion.newestModified$lambda$0(d, (File) obj));
                        }
                    });
                    for (File f : seq) {
                        try {
                            long t = Files.getLastModifiedTime(f.toPath(), LinkOption.NOFOLLOW_LINKS).toMillis();
                            if (t <= 0) {
                                return null;
                            }
                            if (t > newest) {
                                newest = t;
                            }
                        } catch (Exception e) {
                            return null;
                        }
                    }
                } else {
                    Long lValueOf = Long.valueOf(newest);
                    long it2 = lValueOf.longValue();
                    if (it2 > 0) {
                        return lValueOf;
                    }
                    return null;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean newestModified$lambda$0(File $d, File it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Intrinsics.areEqual(it, $d) || !Files.isSymbolicLink(it.toPath());
        }
    }
}
