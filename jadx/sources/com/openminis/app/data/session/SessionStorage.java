package com.openminis.app.data.session;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: SessionStorage.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0016J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0003H\u0002J\u000e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\""}, d2 = {"Lcom/openminis/app/data/session/SessionStorage;", "", "filesDir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "sessionsRoot", "getSessionsRoot", "()Ljava/io/File;", "mediaRoot", "getMediaRoot", "sessionDir", "sessionId", "", "mediaDirs", "", "minisSize", "", "mediaSize", "mediaSizesBySession", "", "sessionIds", "", "deleteFiles", "deleteFilesDetailed", "Lcom/openminis/app/data/session/SessionStorage$DeleteResult;", "restoreWritable", "", "root", "deleteTreeNoFollow", "", "hasFiles", "DeleteResult", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionStorage {
    public static final String MEDIA_DIR = "media";
    public static final String SESSIONS_DIR = "minis-sessions";
    private final File filesDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SessionStorage(File filesDir) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        this.filesDir = filesDir;
    }

    public final File getSessionsRoot() {
        return new File(this.filesDir, SESSIONS_DIR);
    }

    public final File getMediaRoot() {
        return new File(this.filesDir, MEDIA_DIR);
    }

    public final File sessionDir(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new File(getSessionsRoot(), sessionId);
    }

    public final List<File> mediaDirs(final String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return !getMediaRoot().exists() ? CollectionsKt.emptyList() : SequencesKt.toList(SequencesKt.filter(FilesKt.walkTopDown(getMediaRoot()), new Function1() { // from class: com.openminis.app.data.session.SessionStorage$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SessionStorage.mediaDirs$lambda$0(sessionId, this, (File) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mediaDirs$lambda$0(String $sessionId, SessionStorage this$0, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isDirectory() && Intrinsics.areEqual(it.getName(), $sessionId) && !Intrinsics.areEqual(it, this$0.getMediaRoot());
    }

    public final long minisSize(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return INSTANCE.directorySize(sessionDir(sessionId));
    }

    public final long mediaSize(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        long jDirectorySize = 0;
        for (File it : mediaDirs(sessionId)) {
            jDirectorySize += INSTANCE.directorySize(it);
        }
        return jDirectorySize;
    }

    public final Map<String, Long> mediaSizesBySession(Set<String> sessionIds) {
        File parentFile;
        String sid;
        Intrinsics.checkNotNullParameter(sessionIds, "sessionIds");
        if (!getMediaRoot().exists()) {
            return MapsKt.emptyMap();
        }
        Map sizes = new LinkedHashMap();
        Sequence $this$forEach$iv = FilesKt.walkTopDown(getMediaRoot());
        for (Object element$iv : $this$forEach$iv) {
            File file = (File) element$iv;
            if (file.isFile() && (parentFile = file.getParentFile()) != null && (sid = parentFile.getName()) != null && sessionIds.contains(sid)) {
                Long l = (Long) sizes.get(sid);
                sizes.put(sid, Long.valueOf((l != null ? l.longValue() : 0L) + file.length()));
            }
        }
        return sizes;
    }

    /* JADX INFO: compiled from: SessionStorage.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/data/session/SessionStorage$DeleteResult;", "", "freed", "", "failedPaths", "", "", "<init>", "(JLjava/util/List;)V", "getFreed", "()J", "getFailedPaths", "()Ljava/util/List;", "isComplete", "", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeleteResult {
        public static final int $stable = 8;
        private final List<String> failedPaths;
        private final long freed;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DeleteResult copy$default(DeleteResult deleteResult, long j, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                j = deleteResult.freed;
            }
            if ((i & 2) != 0) {
                list = deleteResult.failedPaths;
            }
            return deleteResult.copy(j, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getFreed() {
            return this.freed;
        }

        public final List<String> component2() {
            return this.failedPaths;
        }

        public final DeleteResult copy(long freed, List<String> failedPaths) {
            Intrinsics.checkNotNullParameter(failedPaths, "failedPaths");
            return new DeleteResult(freed, failedPaths);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeleteResult)) {
                return false;
            }
            DeleteResult deleteResult = (DeleteResult) other;
            return this.freed == deleteResult.freed && Intrinsics.areEqual(this.failedPaths, deleteResult.failedPaths);
        }

        public int hashCode() {
            return (Long.hashCode(this.freed) * 31) + this.failedPaths.hashCode();
        }

        public String toString() {
            return "DeleteResult(freed=" + this.freed + ", failedPaths=" + this.failedPaths + ")";
        }

        public DeleteResult(long freed, List<String> failedPaths) {
            Intrinsics.checkNotNullParameter(failedPaths, "failedPaths");
            this.freed = freed;
            this.failedPaths = failedPaths;
        }

        public final List<String> getFailedPaths() {
            return this.failedPaths;
        }

        public final long getFreed() {
            return this.freed;
        }

        public final boolean isComplete() {
            return this.failedPaths.isEmpty();
        }
    }

    public final long deleteFiles(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return deleteFilesDetailed(sessionId).getFreed();
    }

    public final DeleteResult deleteFilesDetailed(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Ref.LongRef freed = new Ref.LongRef();
        List failed = new ArrayList();
        deleteFilesDetailed$wipe(this, freed, failed, sessionDir(sessionId));
        for (File m : mediaDirs(sessionId)) {
            deleteFilesDetailed$wipe(this, freed, failed, m);
        }
        return new DeleteResult(freed.element, failed);
    }

    private static final void deleteFilesDetailed$wipe(SessionStorage this$0, Ref.LongRef freed, List<String> list, File target) {
        if (target.exists()) {
            long size = INSTANCE.directorySize(target);
            this$0.restoreWritable(target);
            if (this$0.deleteTreeNoFollow(target) && !target.exists()) {
                freed.element += size;
            } else {
                list.add(target.getAbsolutePath());
                freed.element += size - INSTANCE.directorySize(target);
            }
        }
    }

    private final void restoreWritable(File root) {
        try {
            Files.walkFileTree(root.toPath(), new SimpleFileVisitor<Path>() { // from class: com.openminis.app.data.session.SessionStorage.restoreWritable.1
                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    File f = dir.toFile();
                    if (!f.canWrite()) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            C15441 c15441 = this;
                            Result.m13175constructorimpl(Boolean.valueOf(f.setWritable(true, true)));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    if (!attrs.isSymbolicLink()) {
                        File f = file.toFile();
                        if (!f.canWrite()) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                C15441 c15441 = this;
                                Result.m13175constructorimpl(Boolean.valueOf(f.setWritable(true, true)));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFileFailed(Path file, IOException exc) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(exc, "exc");
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (Exception e) {
        }
    }

    private final boolean deleteTreeNoFollow(File root) {
        Path rootPath = root.toPath();
        if (!Files.exists(rootPath, LinkOption.NOFOLLOW_LINKS)) {
            return true;
        }
        try {
            Files.walkFileTree(rootPath, new SimpleFileVisitor<Path>() { // from class: com.openminis.app.data.session.SessionStorage.deleteTreeNoFollow.1
                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AnonymousClass1 anonymousClass1 = this;
                        Files.delete(file);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFileFailed(Path file, IOException exc) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(exc, "exc");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AnonymousClass1 anonymousClass1 = this;
                        Files.delete(file);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult postVisitDirectory(Path dir, IOException exc) {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AnonymousClass1 anonymousClass1 = this;
                        Files.delete(dir);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (Exception e) {
        }
        return true ^ Files.exists(rootPath, LinkOption.NOFOLLOW_LINKS);
    }

    public final boolean hasFiles(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return sessionDir(sessionId).exists() || !mediaDirs(sessionId).isEmpty();
    }

    /* JADX INFO: compiled from: SessionStorage.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/data/session/SessionStorage$Companion;", "", "<init>", "()V", "SESSIONS_DIR", "", "MEDIA_DIR", "directorySize", "", "dir", "Ljava/io/File;", "isSymlink", "", "f", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long directorySize(File dir) {
            Intrinsics.checkNotNullParameter(dir, "dir");
            if (!dir.exists()) {
                return 0L;
            }
            long total = 0;
            Sequence $this$forEach$iv = FilesKt.walkTopDown(dir).onEnter(new Function1() { // from class: com.openminis.app.data.session.SessionStorage$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SessionStorage.Companion.directorySize$lambda$0((File) obj));
                }
            });
            for (Object element$iv : $this$forEach$iv) {
                File f = (File) element$iv;
                if (!SessionStorage.INSTANCE.isSymlink(f) && f.isFile()) {
                    total += f.length();
                }
            }
            return total;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean directorySize$lambda$0(File it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return !SessionStorage.INSTANCE.isSymlink(it);
        }

        private final boolean isSymlink(File f) {
            try {
                return Files.isSymbolicLink(f.toPath());
            } catch (Exception e) {
                return false;
            }
        }
    }
}
