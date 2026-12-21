package com.mibot.cap.sandbox;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.workspace.FdStat;
import com.mibot.core.workspace.FdSys;
import com.mibot.core.workspace.FdSysException;
import com.mibot.core.workspace.OpenFd;
import com.mibot.core.workspace.OpenHow;
import com.mibot.core.workspace.WorkspaceFileGate;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: AndroidFdSys.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001<B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J(\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016J \u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"H\u0016J\u001a\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u001a\u0010%\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0'2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010(\u001a\u00020)2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J \u0010*\u001a\u00020)2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000fH\u0016J \u0010-\u001a\u00020)2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000fH\u0016J\u0018\u0010/\u001a\u00020)2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0012H\u0016J\f\u00100\u001a\u00020$*\u000201H\u0002J\"\u00102\u001a\u0002H3\"\u0004\b\u0000\u001032\f\u00104\u001a\b\u0012\u0004\u0012\u0002H305H\u0082\b¢\u0006\u0002\u00106J\u0014\u00107\u001a\u000608j\u0002`92\u0006\u0010:\u001a\u00020;H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006="}, d2 = {"Lcom/mibot/cap/sandbox/AndroidFdSys;", "Lcom/mibot/core/workspace/FdSys;", "<init>", "()V", "gate", "Lcom/mibot/core/workspace/WorkspaceFileGate;", "getGate", "()Lcom/mibot/core/workspace/WorkspaceFileGate;", "gate$delegate", "Lkotlin/Lazy;", "fd", "Lcom/mibot/cap/sandbox/AndroidFdSys$Fd;", "dir", "Lcom/mibot/core/workspace/OpenFd;", MainScreenWatch.KEY_AT, "", HintConstants.AUTOFILL_HINT_NAME, "DIR_FLAGS", "", "NOFOLLOW_CLOEXEC", "getNOFOLLOW_CLOEXEC", "()I", AbstractCircuitBreaker.PROPERTY_NAME, "path", "flags", "mode", "writable", "", "openRoot", "Ljava/io/File;", "openDir", "create", "openFile", "how", "Lcom/mibot/core/workspace/OpenHow;", "lstat", "Lcom/mibot/core/workspace/FdStat;", "readlink", "list", "", "remove", "", "rename", MainScreenWatch.KEY_FROM, "to", "symlink", "target", "chmod", "toFdStat", "Landroid/system/StructStat;", "errno", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "map", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Landroid/system/ErrnoException;", "Fd", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidFdSys implements FdSys {
    private static final int DIR_FLAGS = 0;
    public static final AndroidFdSys INSTANCE = new AndroidFdSys();

    /* JADX INFO: renamed from: gate$delegate, reason: from kotlin metadata */
    private static final Lazy gate = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.sandbox.AndroidFdSys$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AndroidFdSys.gate_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AndroidFdSys.kt */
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

    private AndroidFdSys() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceFileGate gate_delegate$lambda$0() {
        return new WorkspaceFileGate(INSTANCE);
    }

    public final WorkspaceFileGate getGate() {
        return (WorkspaceFileGate) gate.getValue();
    }

    /* JADX INFO: compiled from: AndroidFdSys.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/cap/sandbox/AndroidFdSys$Fd;", "Lcom/mibot/core/workspace/OpenFd;", "pfd", "Landroid/os/ParcelFileDescriptor;", "writable", "", "<init>", "(Landroid/os/ParcelFileDescriptor;Z)V", "getPfd", "()Landroid/os/ParcelFileDescriptor;", "ch", "Ljava/nio/channels/FileChannel;", "proc", "", "getProc", "()Ljava/lang/String;", "realPath", "stat", "Lcom/mibot/core/workspace/FdStat;", "channel", "truncate", "", "size", "", AppAfterTask.CLOSE, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Fd implements OpenFd {
        private FileChannel ch;
        private final ParcelFileDescriptor pfd;
        private final boolean writable;

        public Fd(ParcelFileDescriptor pfd, boolean writable) {
            Intrinsics.checkNotNullParameter(pfd, "pfd");
            this.pfd = pfd;
            this.writable = writable;
        }

        public final ParcelFileDescriptor getPfd() {
            return this.pfd;
        }

        public final String getProc() {
            return "/proc/self/fd/" + this.pfd.getFd();
        }

        @Override // com.mibot.core.workspace.OpenFd
        /* JADX INFO: renamed from: realPath */
        public String getReal() throws Exception {
            AndroidFdSys this_$iv = AndroidFdSys.INSTANCE;
            try {
                String str = Os.readlink(getProc());
                Intrinsics.checkNotNullExpressionValue(str, "errno(...)");
                return str;
            } catch (ErrnoException e$iv) {
                throw this_$iv.map(e$iv);
            }
        }

        @Override // com.mibot.core.workspace.OpenFd
        public FdStat stat() throws Exception {
            AndroidFdSys androidFdSys = AndroidFdSys.INSTANCE;
            AndroidFdSys this_$iv = AndroidFdSys.INSTANCE;
            try {
                StructStat structStatFstat = Os.fstat(this.pfd.getFileDescriptor());
                Intrinsics.checkNotNullExpressionValue(structStatFstat, "errno(...)");
                return androidFdSys.toFdStat(structStatFstat);
            } catch (ErrnoException e$iv) {
                throw this_$iv.map(e$iv);
            }
        }

        @Override // com.mibot.core.workspace.OpenFd
        public FileChannel channel() {
            FileChannel channel = this.ch;
            if (channel == null) {
                channel = this.writable ? new FileOutputStream(this.pfd.getFileDescriptor()).getChannel() : new FileInputStream(this.pfd.getFileDescriptor()).getChannel();
                FileChannel it = channel;
                this.ch = it;
                Intrinsics.checkNotNullExpressionValue(channel, "also(...)");
            }
            return channel;
        }

        @Override // com.mibot.core.workspace.OpenFd
        public void truncate(long size) throws Exception {
            AndroidFdSys this_$iv = AndroidFdSys.INSTANCE;
            try {
                Os.ftruncate(this.pfd.getFileDescriptor(), size);
                Unit unit = Unit.INSTANCE;
            } catch (ErrnoException e$iv) {
                throw this_$iv.map(e$iv);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Unit unit;
            try {
                Result.Companion companion = Result.INSTANCE;
                Fd $this$close_u24lambda_u244 = this;
                FileChannel fileChannel = $this$close_u24lambda_u244.ch;
                if (fileChannel != null) {
                    fileChannel.close();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m13175constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Fd $this$close_u24lambda_u245 = this;
                $this$close_u24lambda_u245.pfd.close();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    private final Fd fd(OpenFd dir) {
        Intrinsics.checkNotNull(dir, "null cannot be cast to non-null type com.mibot.cap.sandbox.AndroidFdSys.Fd");
        return (Fd) dir;
    }

    private final String at(OpenFd dir, String name) {
        return fd(dir).getProc() + "/" + name;
    }

    private final int getNOFOLLOW_CLOEXEC() {
        return OsConstants.O_NOFOLLOW | OsConstants.O_CLOEXEC;
    }

    private final Fd open(String path, int flags, int mode, boolean writable) throws Exception {
        try {
            FileDescriptor raw = Os.open(path, flags, mode);
            try {
                ParcelFileDescriptor parcelFileDescriptorDup = ParcelFileDescriptor.dup(raw);
                Intrinsics.checkNotNullExpressionValue(parcelFileDescriptorDup, "dup(...)");
                Fd fd = new Fd(parcelFileDescriptorDup, writable);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AndroidFdSys androidFdSys = this;
                } catch (Throwable th) {
                }
                return fd;
            } finally {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    Os.close(raw);
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
            }
        } catch (ErrnoException e$iv) {
            throw map(e$iv);
        }
    }

    private final Fd dir(String path) throws Exception {
        Fd d = open(path, OsConstants.O_NONBLOCK | 0 | getNOFOLLOW_CLOEXEC(), 0, false);
        if (d.stat().getKind() != FdStat.Kind.DIR) {
            d.close();
            throw new FdSysException(FdSysException.Kind.NOT_DIR, null, 2, null);
        }
        return d;
    }

    @Override // com.mibot.core.workspace.FdSys
    public OpenFd openRoot(File path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String path2 = path.getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        return dir(path2);
    }

    @Override // com.mibot.core.workspace.FdSys
    public OpenFd openDir(OpenFd dir, String name, boolean create) throws Exception {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        String p = at(dir, name);
        if (create) {
            try {
                Os.mkdir(p, 448);
            } catch (ErrnoException e) {
                if (e.errno != OsConstants.EEXIST) {
                    throw map(e);
                }
            }
        }
        return dir(p);
    }

    @Override // com.mibot.core.workspace.FdSys
    public OpenFd openFile(OpenFd dir, String name, OpenHow how) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(how, "how");
        String p = at(dir, name);
        switch (WhenMappings.$EnumSwitchMapping$0[how.ordinal()]) {
            case 1:
                return open(p, OsConstants.O_RDONLY | OsConstants.O_NONBLOCK | getNOFOLLOW_CLOEXEC(), 0, false);
            case 2:
                return open(p, OsConstants.O_WRONLY | OsConstants.O_CREAT | OsConstants.O_EXCL | getNOFOLLOW_CLOEXEC(), 384, true);
            case 3:
                return open(p, OsConstants.O_WRONLY | OsConstants.O_CREAT | OsConstants.O_NONBLOCK | getNOFOLLOW_CLOEXEC(), 384, true);
            case 4:
                return open(p, OsConstants.O_WRONLY | OsConstants.O_CREAT | OsConstants.O_APPEND | OsConstants.O_NONBLOCK | getNOFOLLOW_CLOEXEC(), 384, true);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.mibot.core.workspace.FdSys
    public FdStat lstat(OpenFd dir, String name) throws Exception {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            StructStat structStatLstat = Os.lstat(at(dir, name));
            Intrinsics.checkNotNullExpressionValue(structStatLstat, "lstat(...)");
            return toFdStat(structStatLstat);
        } catch (ErrnoException e) {
            if (e.errno == OsConstants.ENOENT) {
                return null;
            }
            throw map(e);
        }
    }

    @Override // com.mibot.core.workspace.FdSys
    public String readlink(OpenFd dir, String name) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            return Os.readlink(at(dir, name));
        } catch (ErrnoException e) {
            return null;
        }
    }

    @Override // com.mibot.core.workspace.FdSys
    public List<String> list(OpenFd dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String[] list = new File(fd(dir).getProc()).list();
        List<String> list2 = list != null ? ArraysKt.toList(list) : null;
        return list2 == null ? CollectionsKt.emptyList() : list2;
    }

    @Override // com.mibot.core.workspace.FdSys
    public void remove(OpenFd dir, String name) throws Exception {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Os.remove(INSTANCE.at(dir, name));
            Unit unit = Unit.INSTANCE;
        } catch (ErrnoException e$iv) {
            throw map(e$iv);
        }
    }

    @Override // com.mibot.core.workspace.FdSys
    public void rename(OpenFd dir, String from, String to) throws Exception {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        try {
            Os.rename(INSTANCE.at(dir, from), INSTANCE.at(dir, to));
            Unit unit = Unit.INSTANCE;
        } catch (ErrnoException e$iv) {
            throw map(e$iv);
        }
    }

    @Override // com.mibot.core.workspace.FdSys
    public void symlink(OpenFd dir, String name, String target) throws Exception {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            Os.symlink(target, INSTANCE.at(dir, name));
            Unit unit = Unit.INSTANCE;
        } catch (ErrnoException e$iv) {
            throw map(e$iv);
        }
    }

    @Override // com.mibot.core.workspace.FdSys
    public void chmod(OpenFd fd, int mode) throws Exception {
        Intrinsics.checkNotNullParameter(fd, "fd");
        try {
            Os.fchmod(INSTANCE.fd(fd).getPfd().getFileDescriptor(), mode);
            Unit unit = Unit.INSTANCE;
        } catch (ErrnoException e$iv) {
            throw map(e$iv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FdStat toFdStat(StructStat $this$toFdStat) {
        FdStat.Kind kind;
        if (OsConstants.S_ISREG($this$toFdStat.st_mode)) {
            kind = FdStat.Kind.FILE;
        } else if (OsConstants.S_ISDIR($this$toFdStat.st_mode)) {
            kind = FdStat.Kind.DIR;
        } else {
            kind = OsConstants.S_ISLNK($this$toFdStat.st_mode) ? FdStat.Kind.LINK : FdStat.Kind.OTHER;
        }
        return new FdStat(kind, $this$toFdStat.st_nlink, $this$toFdStat.st_size, $this$toFdStat.st_dev, $this$toFdStat.st_ino);
    }

    private final <T> T errno(Function0<? extends T> block) throws Exception {
        try {
            return block.invoke();
        } catch (ErrnoException e) {
            throw map(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Exception map(ErrnoException e) {
        int i = e.errno;
        if (i == OsConstants.ENOENT) {
            return new FdSysException(FdSysException.Kind.NOT_FOUND, e);
        }
        if (i == OsConstants.ENOTDIR) {
            return new FdSysException(FdSysException.Kind.NOT_DIR, e);
        }
        if (i == OsConstants.EEXIST) {
            return new FdSysException(FdSysException.Kind.EXISTS, e);
        }
        if (i == OsConstants.ELOOP) {
            return new FdSysException(FdSysException.Kind.LINK, e);
        }
        if (i == OsConstants.EISDIR || i == OsConstants.ENXIO) {
            return new FdSysException(FdSysException.Kind.NOT_FILE, e);
        }
        return new IOException(e.getMessage(), e);
    }
}
