package com.openminis.app.ui.sandbox;

import androidx.autofill.HintConstants;
import com.openminis.app.sandbox.SessionMounts;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: FileBrowserDeletePolicy.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0006J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/sandbox/FileBrowserDeletePolicy;", "", "<init>", "()V", "PSEUDO_FS_MOUNT_POINTS", "", "", "FIXED_MOUNT_POINTS", "", "getFIXED_MOUNT_POINTS", "()Ljava/util/Set;", "action", "Lcom/openminis/app/ui/sandbox/FileBrowserDeletePolicy$Action;", "linuxPath", "isSymlink", "", "isMountPoint", "rowLinuxPath", "dirLinuxPath", HintConstants.AUTOFILL_HINT_NAME, "delete", "file", "Ljava/io/File;", "deleteTreeNoFollow", "root", "Ljava/nio/file/Path;", "Action", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileBrowserDeletePolicy {
    public static final int $stable;
    private static final Set<String> FIXED_MOUNT_POINTS;
    public static final FileBrowserDeletePolicy INSTANCE = new FileBrowserDeletePolicy();
    private static final List<String> PSEUDO_FS_MOUNT_POINTS = CollectionsKt.listOf((Object[]) new String[]{"/dev", "/proc", "/sys"});

    private FileBrowserDeletePolicy() {
    }

    /* JADX INFO: compiled from: FileBrowserDeletePolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/sandbox/FileBrowserDeletePolicy$Action;", "", "<init>", "(Ljava/lang/String;I)V", "DELETE_ITEM", "DELETE_LINK_ONLY", "REFUSE_MOUNT_POINT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Action {
        DELETE_ITEM,
        DELETE_LINK_ONLY,
        REFUSE_MOUNT_POINT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    static {
        List<String> list = PSEUDO_FS_MOUNT_POINTS;
        Iterable $this$map$iv = SessionMounts.INSTANCE.getGLOBAL_SUBDIRS();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add("/var/minis/" + it);
        }
        List listPlus = CollectionsKt.plus((Collection) list, destination$iv$iv);
        Iterable $this$map$iv2 = SessionMounts.INSTANCE.getSESSION_SUBDIRS();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String it2 = (String) item$iv$iv2;
            destination$iv$iv2.add("/var/minis/" + it2);
        }
        FIXED_MOUNT_POINTS = CollectionsKt.toSet(CollectionsKt.plus((Collection) listPlus, destination$iv$iv2));
        $stable = 8;
    }

    public final Set<String> getFIXED_MOUNT_POINTS() {
        return FIXED_MOUNT_POINTS;
    }

    public final Action action(String linuxPath, boolean isSymlink) {
        if (linuxPath == null || !isMountPoint(linuxPath)) {
            return isSymlink ? Action.DELETE_LINK_ONLY : Action.DELETE_ITEM;
        }
        return Action.REFUSE_MOUNT_POINT;
    }

    public final boolean isMountPoint(String linuxPath) {
        Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) linuxPath, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List parts = (List) destination$iv$iv;
        if (FIXED_MOUNT_POINTS.contains("/" + CollectionsKt.joinToString$default(parts, "/", null, null, 0, null, null, 62, null))) {
            return true;
        }
        return parts.size() == 4 && Intrinsics.areEqual(parts.get(0), "var") && Intrinsics.areEqual(parts.get(1), "minis") && Intrinsics.areEqual(parts.get(2), "mounts");
    }

    public final String rowLinuxPath(String dirLinuxPath, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (dirLinuxPath == null) {
            return null;
        }
        String it = StringsKt.trimEnd(dirLinuxPath, IOUtils.DIR_SEPARATOR_UNIX) + "/" + name;
        return it;
    }

    public final boolean delete(File file, Action action) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action != Action.REFUSE_MOUNT_POINT)) {
            throw new IllegalArgumentException("mount points are not deleted".toString());
        }
        Path path = file.toPath();
        if (action == Action.DELETE_LINK_ONLY || Files.isSymbolicLink(path)) {
            Files.deleteIfExists(path);
            return !Files.exists(path, LinkOption.NOFOLLOW_LINKS);
        }
        Intrinsics.checkNotNull(path);
        return deleteTreeNoFollow(path);
    }

    private final boolean deleteTreeNoFollow(Path root) {
        if (!Files.exists(root, LinkOption.NOFOLLOW_LINKS)) {
            return true;
        }
        try {
            Files.walkFileTree(root, new SimpleFileVisitor<Path>() { // from class: com.openminis.app.ui.sandbox.FileBrowserDeletePolicy.deleteTreeNoFollow.1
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
        return true ^ Files.exists(root, LinkOption.NOFOLLOW_LINKS);
    }
}
