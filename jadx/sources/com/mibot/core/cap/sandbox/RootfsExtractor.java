package com.mibot.core.cap.sandbox;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermission;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream;
import org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RootfsExtractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005J*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J \u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0017H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0014H\u0002J\u0018\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"H\u0002J \u0010#\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\"H\u0002J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020)0+2\u0006\u0010,\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R \u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)0(0'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/mibot/core/cap/sandbox/RootfsExtractor;", "", "<init>", "()V", "MAX_SKIPPED_NAMES", "", "extract", "Lcom/mibot/core/cap/sandbox/ExtractReport;", "tarGz", "Ljava/io/InputStream;", "dest", "Ljava/io/File;", "maxBytes", "", "maxEntries", "extractTar", "input", "deleteTree", "", "linkTarget", "Ljava/nio/file/Path;", MainScreenWatch.KEY_AT, "linkName", "", "relativeName", HintConstants.AUTOFILL_HINT_NAME, "resolveInside", "root", "rel", "original", "prepareParent", "target", "removeIfLinkOrFile", "dirOk", "", "setMode", "tarMode", "isDir", "permBits", "", "Lkotlin/Pair;", "Ljava/nio/file/attribute/PosixFilePermission;", "toPerms", "", "mode", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootfsExtractor {
    public static final int MAX_SKIPPED_NAMES = 1000;
    public static final RootfsExtractor INSTANCE = new RootfsExtractor();
    private static final List<Pair<Integer, PosixFilePermission>> permBits = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(256, PosixFilePermission.OWNER_READ), TuplesKt.to(128, PosixFilePermission.OWNER_WRITE), TuplesKt.to(64, PosixFilePermission.OWNER_EXECUTE), TuplesKt.to(32, PosixFilePermission.GROUP_READ), TuplesKt.to(16, PosixFilePermission.GROUP_WRITE), TuplesKt.to(8, PosixFilePermission.GROUP_EXECUTE), TuplesKt.to(4, PosixFilePermission.OTHERS_READ), TuplesKt.to(2, PosixFilePermission.OTHERS_WRITE), TuplesKt.to(1, PosixFilePermission.OTHERS_EXECUTE)});

    private RootfsExtractor() {
    }

    public static /* synthetic */ ExtractReport extract$default(RootfsExtractor rootfsExtractor, InputStream inputStream, File file, long j, int i, int i2, Object obj) {
        long j2;
        int i3;
        if ((i2 & 4) == 0) {
            j2 = j;
        } else {
            j2 = 1073741824;
        }
        if ((i2 & 8) == 0) {
            i3 = i;
        } else {
            i3 = 200000;
        }
        return rootfsExtractor.extract(inputStream, file, j2, i3);
    }

    public final ExtractReport extract(InputStream tarGz, File dest, long maxBytes, int maxEntries) {
        Intrinsics.checkNotNullParameter(tarGz, "tarGz");
        Intrinsics.checkNotNullParameter(dest, "dest");
        return extractTar(new GzipCompressorInputStream((InputStream) new BufferedInputStream(tarGz), true), dest, maxBytes, maxEntries);
    }

    public static /* synthetic */ ExtractReport extractTar$default(RootfsExtractor rootfsExtractor, InputStream inputStream, File file, long j, int i, int i2, Object obj) {
        long j2;
        int i3;
        if ((i2 & 4) == 0) {
            j2 = j;
        } else {
            j2 = 1073741824;
        }
        if ((i2 & 8) == 0) {
            i3 = i;
        } else {
            i3 = 200000;
        }
        return rootfsExtractor.extractTar(inputStream, file, j2, i3);
    }

    public final ExtractReport extractTar(InputStream input, File dest, long maxBytes, int maxEntries) throws IOException {
        Throwable th;
        String str;
        int dirs;
        int entries;
        int dirs2;
        Throwable th2;
        String str2 = "getName(...)";
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Path root = dest.toPath().toAbsolutePath().normalize();
        Files.createDirectories(root, new FileAttribute[0]);
        int files = 0;
        int dirs3 = 0;
        int symlinks = 0;
        int hardlinks = 0;
        List skipped = new ArrayList();
        Ref.IntRef skippedTotal = new Ref.IntRef();
        Ref.LongRef bytes = new Ref.LongRef();
        TarArchiveInputStream tarArchiveInputStream = new TarArchiveInputStream(new BufferedInputStream(input));
        try {
            TarArchiveInputStream tar = tarArchiveInputStream;
            int i = 0;
            int entries2 = 0;
            while (true) {
                try {
                    TarArchiveEntry entry = tar.getNextEntry();
                    if (entry == null) {
                        try {
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(tarArchiveInputStream, null);
                            return new ExtractReport(files, dirs3, symlinks, hardlinks, skipped, skippedTotal.element);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        skippedTotal = skippedTotal;
                        int entries3 = entries2 + 1;
                        if (entries3 > maxEntries) {
                            throw new UnsafeArchiveException("archive has more than " + maxEntries + " entries");
                        }
                        try {
                            RootfsExtractor rootfsExtractor = INSTANCE;
                            String name = entry.getName();
                            Intrinsics.checkNotNullExpressionValue(name, str2);
                            String rel = rootfsExtractor.relativeName(name);
                            i = i;
                            if (rel.length() == 0) {
                                str = str2;
                                root = root;
                                dirs = dirs3;
                                symlinks = symlinks;
                                hardlinks = hardlinks;
                                entries = entries3;
                                dirs2 = 0;
                            } else {
                                RootfsExtractor rootfsExtractor2 = INSTANCE;
                                Intrinsics.checkNotNull(root);
                                String name2 = entry.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, str2);
                                Path target = rootfsExtractor2.resolveInside(root, rel, name2);
                                if (entry.isDirectory()) {
                                    try {
                                        String str3 = str2;
                                        INSTANCE.removeIfLinkOrFile(target, true);
                                        Files.createDirectories(target, new FileAttribute[0]);
                                        try {
                                            INSTANCE.setMode(target, entry.getMode(), true);
                                            dirs3++;
                                            str2 = str3;
                                            entries2 = entries3;
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                } else {
                                    str = str2;
                                    entries = entries3;
                                    try {
                                        if (entry.isSymbolicLink()) {
                                            INSTANCE.prepareParent(target);
                                            INSTANCE.removeIfLinkOrFile(target, false);
                                            RootfsExtractor rootfsExtractor3 = INSTANCE;
                                            String linkName = entry.getLinkName();
                                            Intrinsics.checkNotNullExpressionValue(linkName, "getLinkName(...)");
                                            Files.createSymbolicLink(target, rootfsExtractor3.linkTarget(target, linkName), new FileAttribute[0]);
                                            symlinks++;
                                            str2 = str;
                                            entries2 = entries;
                                        } else if (entry.isLink()) {
                                            try {
                                                RootfsExtractor rootfsExtractor4 = INSTANCE;
                                                String linkName2 = entry.getLinkName();
                                                Intrinsics.checkNotNullExpressionValue(linkName2, "getLinkName(...)");
                                                String linkRel = rootfsExtractor4.relativeName(linkName2);
                                                RootfsExtractor rootfsExtractor5 = INSTANCE;
                                                dirs = dirs3;
                                                try {
                                                    String linkName3 = entry.getLinkName();
                                                    Intrinsics.checkNotNullExpressionValue(linkName3, "getLinkName(...)");
                                                    Path source = rootfsExtractor5.resolveInside(root, linkRel, linkName3);
                                                    if ((linkRel.length() == 0) || !Files.exists(source, LinkOption.NOFOLLOW_LINKS)) {
                                                        extractTar$skip(skippedTotal, skipped, rel);
                                                        root = root;
                                                        symlinks = symlinks;
                                                        hardlinks = hardlinks;
                                                        dirs2 = 0;
                                                    } else if (Files.isDirectory(source, LinkOption.NOFOLLOW_LINKS)) {
                                                        extractTar$skip(skippedTotal, skipped, rel);
                                                        root = root;
                                                        symlinks = symlinks;
                                                        hardlinks = hardlinks;
                                                        dirs2 = 0;
                                                    } else {
                                                        BasicFileAttributes attrs = Files.readAttributes(source, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                                                        if (attrs.isRegularFile()) {
                                                            extractTar$addBytes(bytes, maxBytes, attrs.size(), rel);
                                                        }
                                                        INSTANCE.prepareParent(target);
                                                        INSTANCE.removeIfLinkOrFile(target, false);
                                                        Files.copy(source, target, LinkOption.NOFOLLOW_LINKS, StandardCopyOption.COPY_ATTRIBUTES);
                                                        hardlinks++;
                                                        str2 = str;
                                                        entries2 = entries;
                                                        dirs3 = dirs;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                            }
                                        } else {
                                            dirs = dirs3;
                                            try {
                                                if (entry.isCharacterDevice() || entry.isBlockDevice()) {
                                                    dirs2 = 0;
                                                    try {
                                                        extractTar$skip(skippedTotal, skipped, rel);
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                    }
                                                } else if (entry.isFIFO()) {
                                                    dirs2 = 0;
                                                    extractTar$skip(skippedTotal, skipped, rel);
                                                } else if (entry.isFile()) {
                                                    extractTar$addBytes(bytes, maxBytes, entry.getSize(), rel);
                                                    INSTANCE.prepareParent(target);
                                                    INSTANCE.removeIfLinkOrFile(target, false);
                                                    OutputStream outputStreamNewOutputStream = Files.newOutputStream(target, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
                                                    try {
                                                        OutputStream it = outputStreamNewOutputStream;
                                                        TarArchiveInputStream tarArchiveInputStream2 = tar;
                                                        Intrinsics.checkNotNull(it);
                                                        Path root2 = root;
                                                        symlinks = symlinks;
                                                        hardlinks = hardlinks;
                                                        try {
                                                            ByteStreamsKt.copyTo$default(tarArchiveInputStream2, it, 0, 2, null);
                                                            CloseableKt.closeFinally(outputStreamNewOutputStream, null);
                                                            INSTANCE.setMode(target, entry.getMode(), false);
                                                            files++;
                                                            symlinks = symlinks;
                                                            root = root2;
                                                            hardlinks = hardlinks;
                                                            str2 = str;
                                                            entries2 = entries;
                                                            dirs3 = dirs;
                                                        } catch (Throwable th9) {
                                                            th2 = th9;
                                                            try {
                                                                throw th2;
                                                            } catch (Throwable th10) {
                                                                CloseableKt.closeFinally(outputStreamNewOutputStream, th2);
                                                                throw th10;
                                                            }
                                                        }
                                                    } catch (Throwable th11) {
                                                        symlinks = symlinks;
                                                        hardlinks = hardlinks;
                                                        th2 = th11;
                                                    }
                                                } else {
                                                    root = root;
                                                    symlinks = symlinks;
                                                    hardlinks = hardlinks;
                                                    dirs2 = 0;
                                                    extractTar$skip(skippedTotal, skipped, rel);
                                                }
                                            } catch (Throwable th12) {
                                                th = th12;
                                            }
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                    }
                                }
                            }
                            symlinks = symlinks;
                            root = root;
                            hardlinks = hardlinks;
                            str2 = str;
                            entries2 = entries;
                            dirs3 = dirs;
                        } catch (Throwable th14) {
                            th = th14;
                        }
                    }
                } catch (Throwable th15) {
                    th = th15;
                }
                try {
                    throw th;
                } catch (Throwable th16) {
                    CloseableKt.closeFinally(tarArchiveInputStream, th);
                    throw th16;
                }
            }
        } catch (Throwable th17) {
            th = th17;
        }
    }

    private static final void extractTar$skip(Ref.IntRef skippedTotal, List<String> list, String name) {
        skippedTotal.element++;
        if (list.size() < 1000) {
            list.add(name);
        }
    }

    private static final void extractTar$addBytes(Ref.LongRef bytes, long $maxBytes, long n, String name) throws UnsafeArchiveException {
        bytes.element += n;
        if (bytes.element > $maxBytes) {
            throw new UnsafeArchiveException("archive exceeds " + $maxBytes + " bytes at: " + name);
        }
    }

    public final void deleteTree(File dest) throws IOException {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Path root = dest.toPath();
        if (Files.exists(root, LinkOption.NOFOLLOW_LINKS)) {
            Files.walkFileTree(root, new SimpleFileVisitor<Path>() { // from class: com.mibot.core.cap.sandbox.RootfsExtractor.deleteTree.1
                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(dir, LinkOption.NOFOLLOW_LINKS);
                    Intrinsics.checkNotNullExpressionValue(posixFilePermissions, "getPosixFilePermissions(...)");
                    Set perms = CollectionsKt.toMutableSet(posixFilePermissions);
                    CollectionsKt.addAll(perms, CollectionsKt.listOf((Object[]) new PosixFilePermission[]{PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE}));
                    Files.setPosixFilePermissions(dir, perms);
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    Files.delete(file);
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    if (exc != null) {
                        throw exc;
                    }
                    Files.delete(dir);
                    return FileVisitResult.CONTINUE;
                }
            });
        }
    }

    private final Path linkTarget(Path at, String linkName) throws UnsafeArchiveException {
        try {
            Path path = at.getFileSystem().getPath(linkName, new String[0]);
            Intrinsics.checkNotNull(path);
            return path;
        } catch (InvalidPathException e) {
            throw new UnsafeArchiveException("invalid symlink target: " + e.getMessage());
        }
    }

    private final String relativeName(String name) throws UnsafeArchiveException {
        if (StringsKt.startsWith$default(name, "/", false, 2, (Object) null)) {
            throw new UnsafeArchiveException("absolute path in archive: " + name);
        }
        String n = name;
        while (StringsKt.startsWith$default(n, "./", false, 2, (Object) null)) {
            String strSubstring = n.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            n = strSubstring;
        }
        if (Intrinsics.areEqual(n, ".")) {
            n = "";
        }
        return StringsKt.trimEnd(n, IOUtils.DIR_SEPARATOR_UNIX);
    }

    private final Path resolveInside(Path root, String rel, String original) throws UnsafeArchiveException {
        try {
            Path p = root.resolve(rel).normalize();
            if (!p.startsWith(root)) {
                throw new UnsafeArchiveException("path escapes destination: " + original);
            }
            Path cur = root;
            Path pathRelativize = root.relativize(p);
            Intrinsics.checkNotNullExpressionValue(pathRelativize, "relativize(...)");
            for (Path part : CollectionsKt.dropLast(CollectionsKt.toList(pathRelativize), 1)) {
                cur = cur.resolve(part);
                if (Files.isSymbolicLink(cur)) {
                    throw new UnsafeArchiveException("path goes through a symlink: " + original);
                }
            }
            Intrinsics.checkNotNull(p);
            return p;
        } catch (InvalidPathException e) {
            throw new UnsafeArchiveException("invalid path in archive: " + e.getMessage());
        }
    }

    private final void prepareParent(Path target) throws IOException {
        Path it = target.getParent();
        if (it != null) {
            Files.createDirectories(it, new FileAttribute[0]);
        }
    }

    private final void removeIfLinkOrFile(Path target, boolean dirOk) throws IOException {
        if (Files.isSymbolicLink(target)) {
            Files.delete(target);
            return;
        }
        if (Files.isDirectory(target, LinkOption.NOFOLLOW_LINKS)) {
            if (!dirOk) {
                Files.delete(target);
            }
        } else if (Files.exists(target, LinkOption.NOFOLLOW_LINKS)) {
            Files.delete(target);
        }
    }

    private final void setMode(Path target, int tarMode, boolean isDir) throws IOException {
        int m = (tarMode & 511) | 384;
        if (isDir) {
            m |= 64;
        }
        Files.setPosixFilePermissions(target, toPerms(m));
    }

    private final Set<PosixFilePermission> toPerms(int mode) {
        Iterable $this$filter$iv = permBits;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            int bit = ((Number) ((Pair) element$iv$iv).component1()).intValue();
            if ((mode & bit) != 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$mapTo$iv = (List) destination$iv$iv;
        Collection destination$iv = (Set) new LinkedHashSet();
        for (Object item$iv : $this$mapTo$iv) {
            Pair it = (Pair) item$iv;
            destination$iv.add((PosixFilePermission) it.getSecond());
        }
        return (Set) destination$iv;
    }
}
