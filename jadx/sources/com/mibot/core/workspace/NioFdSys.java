package com.mibot.core.workspace;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: FdSys.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010 \u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0014H\u0016J \u0010#\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0014H\u0016J\u0018\u0010%\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'H\u0016¨\u0006)"}, d2 = {"Lcom/mibot/core/workspace/NioFdSys;", "Lcom/mibot/core/workspace/FdSys;", "<init>", "()V", "fd", "Lcom/mibot/core/workspace/NioFdSys$Fd;", "dir", "Lcom/mibot/core/workspace/OpenFd;", "attrs", "Ljava/nio/file/attribute/BasicFileAttributes;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Ljava/nio/file/Path;", "statOf", "Lcom/mibot/core/workspace/FdStat;", "dirAt", "openRoot", "path", "Ljava/io/File;", "openDir", HintConstants.AUTOFILL_HINT_NAME, "", "create", "", "openFile", "how", "Lcom/mibot/core/workspace/OpenHow;", "lstat", "readlink", "list", "", "remove", "", "rename", MainScreenWatch.KEY_FROM, "to", "symlink", "target", "chmod", "mode", "", "Fd", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NioFdSys implements FdSys {
    public static final NioFdSys INSTANCE = new NioFdSys();

    /* JADX INFO: compiled from: FdSys.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OpenHow.values().length];
            try {
                iArr[OpenHow.READ.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OpenHow.CREATE_NEW.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OpenHow.WRITE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[OpenHow.APPEND.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: FdSys.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/workspace/NioFdSys$Fd;", "Lcom/mibot/core/workspace/OpenFd;", "path", "Ljava/nio/file/Path;", "ch", "Ljava/nio/channels/FileChannel;", "<init>", "(Ljava/nio/file/Path;Ljava/nio/channels/FileChannel;)V", "getPath", "()Ljava/nio/file/Path;", "real", "", "realPath", "stat", "Lcom/mibot/core/workspace/FdStat;", "channel", "truncate", "", "size", "", AppAfterTask.CLOSE, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Fd implements OpenFd {
        private final FileChannel ch;
        private final Path path;
        private final String real;

        public Fd(Path path, FileChannel ch) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
            this.ch = ch;
            this.real = this.path.toRealPath(new LinkOption[0]).toString();
        }

        public final Path getPath() {
            return this.path;
        }

        @Override // com.mibot.core.workspace.OpenFd
        /* JADX INFO: renamed from: realPath, reason: from getter */
        public String getReal() {
            return this.real;
        }

        @Override // com.mibot.core.workspace.OpenFd
        public FdStat stat() throws FdSysException {
            FdStat fdStatStatOf = NioFdSys.INSTANCE.statOf(this.path);
            if (fdStatStatOf != null) {
                return fdStatStatOf;
            }
            throw new FdSysException(FdSysException.Kind.NOT_FOUND, null, 2, null);
        }

        @Override // com.mibot.core.workspace.OpenFd
        public FileChannel channel() throws FdSysException {
            FileChannel fileChannel = this.ch;
            if (fileChannel != null) {
                return fileChannel;
            }
            throw new FdSysException(FdSysException.Kind.NOT_FILE, null, 2, null);
        }

        @Override // com.mibot.core.workspace.OpenFd
        public void truncate(long size) throws IOException {
            channel().truncate(size);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            FileChannel fileChannel = this.ch;
            if (fileChannel != null) {
                fileChannel.close();
            }
        }
    }

    private NioFdSys() {
    }

    private final Fd fd(OpenFd dir) {
        Intrinsics.checkNotNull(dir, "null cannot be cast to non-null type com.mibot.core.workspace.NioFdSys.Fd");
        return (Fd) dir;
    }

    private final BasicFileAttributes attrs(Path p) {
        try {
            return Files.readAttributes(p, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
        } catch (IOException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FdStat statOf(Path p) {
        FdStat.Kind kind;
        try {
            Map<String, Object> attributes = Files.readAttributes(p, "unix:mode,nlink,size,dev,ino", LinkOption.NOFOLLOW_LINKS);
            Object obj = attributes.get("mode");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int mode = ((Integer) obj).intValue() & 61440;
            switch (mode) {
                case 16384:
                    kind = FdStat.Kind.DIR;
                    break;
                case 32768:
                    kind = FdStat.Kind.FILE;
                    break;
                case 40960:
                    kind = FdStat.Kind.LINK;
                    break;
                default:
                    kind = FdStat.Kind.OTHER;
                    break;
            }
            FdStat.Kind kind2 = kind;
            Object obj2 = attributes.get("nlink");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Number");
            long jLongValue = ((Number) obj2).longValue();
            Object obj3 = attributes.get("size");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Number");
            long jLongValue2 = ((Number) obj3).longValue();
            Object obj4 = attributes.get("dev");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Number");
            long jLongValue3 = ((Number) obj4).longValue();
            Object obj5 = attributes.get("ino");
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Number");
            return new FdStat(kind2, jLongValue, jLongValue2, jLongValue3, ((Number) obj5).longValue());
        } catch (IOException e) {
            return null;
        }
    }

    private final Fd dirAt(Path p) throws FdSysException {
        BasicFileAttributes a = attrs(p);
        if (a == null) {
            throw new FdSysException(FdSysException.Kind.NOT_FOUND, null, 2, null);
        }
        if (a.isSymbolicLink()) {
            throw new FdSysException(FdSysException.Kind.LINK, null, 2, null);
        }
        if (!a.isDirectory()) {
            throw new FdSysException(FdSysException.Kind.NOT_DIR, null, 2, null);
        }
        return new Fd(p, null);
    }

    @Override // com.mibot.core.workspace.FdSys
    public OpenFd openRoot(File path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Path absolutePath = path.toPath().toAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "toAbsolutePath(...)");
        return dirAt(absolutePath);
    }

    @Override // com.mibot.core.workspace.FdSys
    public OpenFd openDir(OpenFd dir, String name, boolean create) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        Path p = fd(dir).getPath().resolve(name);
        if (create) {
            Intrinsics.checkNotNull(p);
            if (attrs(p) == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    NioFdSys nioFdSys = this;
                    Result.m13175constructorimpl(Files.createDirectory(p, new FileAttribute[0]));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        Intrinsics.checkNotNull(p);
        return dirAt(p);
    }

    @Override // com.mibot.core.workspace.FdSys
    public OpenFd openFile(OpenFd dir, String name, OpenHow how) throws IOException {
        Set opts;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(how, "how");
        Path p = fd(dir).getPath().resolve(name);
        Intrinsics.checkNotNull(p);
        BasicFileAttributes a = attrs(p);
        if (a != null && a.isSymbolicLink()) {
            throw new FdSysException(how == OpenHow.CREATE_NEW ? FdSysException.Kind.EXISTS : FdSysException.Kind.LINK, null, 2, null);
        }
        if (a != null && !a.isRegularFile()) {
            throw new FdSysException(how == OpenHow.CREATE_NEW ? FdSysException.Kind.EXISTS : FdSysException.Kind.NOT_FILE, null, 2, null);
        }
        switch (WhenMappings.$EnumSwitchMapping$0[how.ordinal()]) {
            case 1:
                opts = SetsKt.setOf(StandardOpenOption.READ);
                break;
            case 2:
                opts = SetsKt.setOf((Object[]) new StandardOpenOption[]{StandardOpenOption.WRITE, StandardOpenOption.CREATE_NEW});
                break;
            case 3:
                opts = SetsKt.setOf((Object[]) new StandardOpenOption[]{StandardOpenOption.WRITE, StandardOpenOption.CREATE});
                break;
            case 4:
                opts = SetsKt.setOf((Object[]) new StandardOpenOption[]{StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.APPEND});
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        try {
            FileChannel ch = FileChannel.open(p, SetsKt.plus((Set<? extends LinkOption>) opts, LinkOption.NOFOLLOW_LINKS), new FileAttribute[0]);
            return new Fd(p, ch);
        } catch (FileAlreadyExistsException e) {
            throw new FdSysException(FdSysException.Kind.EXISTS, e);
        } catch (NoSuchFileException e2) {
            throw new FdSysException(FdSysException.Kind.NOT_FOUND, e2);
        }
    }

    @Override // com.mibot.core.workspace.FdSys
    public FdStat lstat(OpenFd dir, String name) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        Path pathResolve = fd(dir).getPath().resolve(name);
        Intrinsics.checkNotNullExpressionValue(pathResolve, "resolve(...)");
        return statOf(pathResolve);
    }

    @Override // com.mibot.core.workspace.FdSys
    public String readlink(OpenFd dir, String name) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            NioFdSys $this$readlink_u24lambda_u241 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Files.readSymbolicLink($this$readlink_u24lambda_u241.fd(dir).getPath().resolve(name)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (String) objM13175constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String list$lambda$4$lambda$2(Path it) {
        return it.getFileName().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String list$lambda$4$lambda$3(Function1 $tmp0, Object p0) {
        return (String) $tmp0.invoke(p0);
    }

    @Override // com.mibot.core.workspace.FdSys
    public List<String> list(OpenFd dir) throws Exception {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Stream<Path> list = Files.list(fd(dir).getPath());
        try {
            final Function1 function1 = new Function1() { // from class: com.mibot.core.workspace.NioFdSys$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NioFdSys.list$lambda$4$lambda$2((Path) obj);
                }
            };
            List<String> list2 = list.map(new Function() { // from class: com.mibot.core.workspace.NioFdSys$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return NioFdSys.list$lambda$4$lambda$3(function1, obj);
                }
            }).toList();
            AutoCloseableKt.closeFinally(list, null);
            Intrinsics.checkNotNullExpressionValue(list2, "use(...)");
            return list2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(list, th);
                throw th2;
            }
        }
    }

    @Override // com.mibot.core.workspace.FdSys
    public void remove(OpenFd dir, String name) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Files.delete(fd(dir).getPath().resolve(name));
        } catch (NoSuchFileException e) {
            throw new FdSysException(FdSysException.Kind.NOT_FOUND, e);
        }
    }

    @Override // com.mibot.core.workspace.FdSys
    public void rename(OpenFd dir, String from, String to) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Path d = fd(dir).getPath();
        Files.move(d.resolve(from), d.resolve(to), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
    }

    @Override // com.mibot.core.workspace.FdSys
    public void symlink(OpenFd dir, String name, String target) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(target, "target");
        Files.createSymbolicLink(fd(dir).getPath().resolve(name), Paths.get(target, new String[0]), new FileAttribute[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence chmod$lambda$5(int $mode, int i) {
        return ((1 << (8 - i)) & $mode) != 0 ? String.valueOf("rwx".charAt(i % 3)) : "-";
    }

    @Override // com.mibot.core.workspace.FdSys
    public void chmod(OpenFd fd, final int mode) throws IOException {
        Intrinsics.checkNotNullParameter(fd, "fd");
        Files.setPosixFilePermissions(fd(fd).getPath(), PosixFilePermissions.fromString(CollectionsKt.joinToString$default(new IntRange(0, 8), "", null, null, 0, null, new Function1() { // from class: com.mibot.core.workspace.NioFdSys$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NioFdSys.chmod$lambda$5(mode, ((Integer) obj).intValue());
            }
        }, 30, null)));
    }
}
