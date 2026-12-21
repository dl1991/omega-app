package com.mibot.core.workspace;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: WorkspaceFileGate.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 @2\u00020\u0001:\u0001@B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bJ\"\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u001e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J4\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\"\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ(\u0010\u001c\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u0016J\u001e\u0010 \u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bJ\u0016\u0010\"\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ(\u0010#\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0016H\u0002J2\u0010'\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0010H\u0002J&\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020$2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010.\u001a\u00020\u0010H\u0002JK\u0010/\u001a\u0002H0\"\u0004\b\u0000\u001002\u0006\u0010\b\u001a\u00020\t2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010.\u001a\u00020\u00102\u0018\u00101\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u0002H002H\u0002¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020$2\u0006\u0010\b\u001a\u00020\tH\u0002J \u00105\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020)H\u0002J(\u00106\u001a\u0002072\u0006\u00108\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J\u0018\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0010H\u0002J\b\u0010>\u001a\u00020:H\u0002J\b\u0010?\u001a\u00020:H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/mibot/core/workspace/WorkspaceFileGate;", "", NotificationCompat.CATEGORY_SYSTEM, "Lcom/mibot/core/workspace/FdSys;", "<init>", "(Lcom/mibot/core/workspace/FdSys;)V", "openRead", "Lcom/mibot/core/workspace/GatedFile;", "root", "Ljava/io/File;", "rel", "", "under", "createNew", "openWrite", "append", "", "createNumbered", "Lkotlin/Pair;", "dir", HintConstants.AUTOFILL_HINT_NAME, "max", "", "delete", "", "mkdirs", "list", "", "replace", "bytes", "", "mode", "symlink", "target", "deleteTree", "removeEntry", "Lcom/mibot/core/workspace/OpenFd;", "rootReal", "depth", AbstractCircuitBreaker.PROPERTY_NAME, "how", "Lcom/mibot/core/workspace/OpenHow;", "createDirs", "walk", "rootFd", "segs", "create", "anchored", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function2;", "(Ljava/io/File;Ljava/util/List;ZLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "openRoot", "file", "verify", "Lcom/mibot/core/workspace/FdStat;", "f", "map", "Lcom/mibot/core/workspace/SandboxError;", "e", "Lcom/mibot/core/workspace/FdSysException;", "dirStep", "outside", "notAFile", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkspaceFileGate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String FILE_EXISTS = "file_exists";
    public static final String FILE_NOT_FOUND = "file_not_found";
    public static final String LINKED_FILE = "linked_file";
    private static final int MAX_DEPTH = 256;
    public static final String NOT_A_FILE = "not_a_file";
    public static final String OUTSIDE = "path_outside_workspace";
    private final FdSys sys;

    /* JADX INFO: compiled from: WorkspaceFileGate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FdSysException.Kind.values().length];
            try {
                iArr[FdSysException.Kind.NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FdSysException.Kind.EXISTS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[FdSysException.Kind.NOT_DIR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[FdSysException.Kind.LINK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[FdSysException.Kind.NOT_FILE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WorkspaceFileGate(FdSys sys) {
        Intrinsics.checkNotNullParameter(sys, "sys");
        this.sys = sys;
    }

    public static /* synthetic */ GatedFile openRead$default(WorkspaceFileGate workspaceFileGate, File file, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return workspaceFileGate.openRead(file, str, str2);
    }

    public final GatedFile openRead(File root, String rel, String under) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rel, "rel");
        return open(root, rel, under, OpenHow.READ, false);
    }

    public static /* synthetic */ GatedFile createNew$default(WorkspaceFileGate workspaceFileGate, File file, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return workspaceFileGate.createNew(file, str, str2);
    }

    public final GatedFile createNew(File root, String rel, String under) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rel, "rel");
        return open(root, rel, under, OpenHow.CREATE_NEW, true);
    }

    public final GatedFile openWrite(File root, String rel, boolean append) throws Exception {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rel, "rel");
        GatedFile g = open(root, rel, null, append ? OpenHow.APPEND : OpenHow.WRITE, true);
        if (!append) {
            try {
                g.truncate$core();
            } catch (IOException e) {
                g.close();
                throw e;
            }
        }
        return g;
    }

    public static /* synthetic */ Pair createNumbered$default(WorkspaceFileGate workspaceFileGate, File file, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 999;
        }
        return workspaceFileGate.createNumbered(file, str, str2, i);
    }

    public final Pair<String, GatedFile> createNumbered(File root, String dir, String name, int max) throws SandboxError {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(name, "name");
        int n = 1;
        String str = FILE_EXISTS;
        if (1 <= max) {
            while (true) {
                String candidate = INSTANCE.numbered(name, n);
                try {
                    return TuplesKt.to(candidate, createNew(root, dir + "/" + candidate, dir));
                } catch (SandboxError e) {
                    if (Intrinsics.areEqual(e.getCode(), str)) {
                        if (n != max) {
                            n++;
                        }
                    } else {
                        throw e;
                    }
                }
            }
        }
        throw new SandboxError(str, "Too many files with this name.", true);
    }

    public static /* synthetic */ void delete$default(WorkspaceFileGate workspaceFileGate, File file, String str, String str2, int i, Object obj) throws Exception {
        if ((i & 4) != 0) {
            str2 = null;
        }
        workspaceFileGate.delete(file, str, str2);
    }

    public final void delete(File root, String rel, String under) throws Exception {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rel, "rel");
        GatedFile gatedFileOpen = open(root, rel, under, OpenHow.READ, false);
        try {
            GatedFile it = gatedFileOpen;
            it.delete();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(gatedFileOpen, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(gatedFileOpen, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mkdirs$lambda$1(String str, OpenFd openFd) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(openFd, "<unused var>");
        return Unit.INSTANCE;
    }

    public final void mkdirs(File root, String rel) throws SandboxError {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rel, "rel");
        anchored(root, INSTANCE.segments(rel), true, new Function2() { // from class: com.mibot.core.workspace.WorkspaceFileGate$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WorkspaceFileGate.mkdirs$lambda$1((String) obj, (OpenFd) obj2);
            }
        });
    }

    public final List<String> list(File root, String rel) throws SandboxError {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rel, "rel");
        try {
            return (List) anchored(root, INSTANCE.segments(rel), false, new Function2() { // from class: com.mibot.core.workspace.WorkspaceFileGate$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkspaceFileGate.list$lambda$2(this.f$0, (String) obj, (OpenFd) obj2);
                }
            });
        } catch (SandboxError e) {
            if (Intrinsics.areEqual(e.getCode(), FILE_NOT_FOUND)) {
                return CollectionsKt.emptyList();
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List list$lambda$2(WorkspaceFileGate this$0, String str, OpenFd d) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(d, "d");
        return this$0.sys.list(d);
    }

    public static /* synthetic */ void replace$default(WorkspaceFileGate workspaceFileGate, File file, String str, byte[] bArr, int i, int i2, Object obj) throws SandboxError {
        if ((i2 & 8) != 0) {
            i = UnixStat.DEFAULT_FILE_PERM;
        }
        workspaceFileGate.replace(file, str, bArr, i);
    }

    public final void replace(File root, String rel, final byte[] bytes, final int mode) throws SandboxError {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rel, "rel");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        final List<String> listSegments = INSTANCE.segments(rel);
        if (listSegments.isEmpty()) {
            throw outside();
        }
        anchored(root, CollectionsKt.dropLast(listSegments, 1), true, new Function2() { // from class: com.mibot.core.workspace.WorkspaceFileGate$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WorkspaceFileGate.replace$lambda$5(this.f$0, listSegments, bytes, mode, (String) obj, (OpenFd) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit replace$lambda$5(WorkspaceFileGate this$0, List $segs, byte[] $bytes, int $mode, String rootReal, OpenFd dir) throws Exception {
        Intrinsics.checkNotNullParameter(rootReal, "rootReal");
        Intrinsics.checkNotNullParameter(dir, "dir");
        String tmp = ".mika-new-" + UUID.randomUUID();
        OpenFd f = this$0.file(dir, tmp, OpenHow.CREATE_NEW);
        try {
            OpenFd openFd = f;
            try {
                OpenFd it = openFd;
                this$0.verify(it, rootReal, dir, tmp);
                ByteBuffer buf = ByteBuffer.wrap($bytes);
                while (buf.hasRemaining()) {
                    it.channel().write(buf);
                }
                this$0.sys.chmod(it, $mode);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(openFd, null);
                this$0.sys.rename(dir, tmp, (String) CollectionsKt.last($segs));
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(openFd, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            try {
                Result.Companion companion = Result.INSTANCE;
                this$0.sys.remove(dir, tmp);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            throw e;
        }
    }

    public final void symlink(File root, String rel, final String target) throws SandboxError {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rel, "rel");
        Intrinsics.checkNotNullParameter(target, "target");
        final List<String> listSegments = INSTANCE.segments(rel);
        if (listSegments.isEmpty()) {
            throw outside();
        }
        anchored(root, CollectionsKt.dropLast(listSegments, 1), true, new Function2() { // from class: com.mibot.core.workspace.WorkspaceFileGate$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WorkspaceFileGate.symlink$lambda$7(this.f$0, listSegments, target, (String) obj, (OpenFd) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit symlink$lambda$7(WorkspaceFileGate this$0, List $segs, String $target, String str, OpenFd dir) throws Exception {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (Intrinsics.areEqual(this$0.sys.readlink(dir, (String) CollectionsKt.last($segs)), $target)) {
            return Unit.INSTANCE;
        }
        String tmp = ".mika-link-" + UUID.randomUUID();
        this$0.sys.symlink(dir, tmp, $target);
        try {
            this$0.sys.rename(dir, tmp, (String) CollectionsKt.last($segs));
            return Unit.INSTANCE;
        } catch (Exception e) {
            try {
                Result.Companion companion = Result.INSTANCE;
                this$0.sys.remove(dir, tmp);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            throw e;
        }
    }

    public final void deleteTree(File root, String rel) throws SandboxError {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(rel, "rel");
        final List<String> listSegments = INSTANCE.segments(rel);
        if (listSegments.isEmpty()) {
            throw outside();
        }
        try {
            anchored(root, CollectionsKt.dropLast(listSegments, 1), false, new Function2() { // from class: com.mibot.core.workspace.WorkspaceFileGate$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkspaceFileGate.deleteTree$lambda$8(this.f$0, listSegments, (String) obj, (OpenFd) obj2);
                }
            });
        } catch (SandboxError e) {
            if (!Intrinsics.areEqual(e.getCode(), FILE_NOT_FOUND)) {
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteTree$lambda$8(WorkspaceFileGate this$0, List $segs, String rootReal, OpenFd dir) throws IOException {
        Intrinsics.checkNotNullParameter(rootReal, "rootReal");
        Intrinsics.checkNotNullParameter(dir, "dir");
        this$0.removeEntry(dir, (String) CollectionsKt.last($segs), rootReal, 0);
        return Unit.INSTANCE;
    }

    private final void removeEntry(OpenFd dir, String name, String rootReal, int depth) throws IOException {
        OpenFd sub;
        FdStat st = this.sys.lstat(dir, name);
        if (st == null) {
            return;
        }
        if (st.getKind() == FdStat.Kind.DIR) {
            if (depth > 256) {
                throw new IOException("directory tree too deep to delete");
            }
            try {
                sub = this.sys.openDir(dir, name, false);
            } catch (FdSysException e) {
                sub = null;
            }
            if (sub != null) {
                OpenFd openFd = sub;
                try {
                    OpenFd it = openFd;
                    if (!INSTANCE.inside$core(it.realPath(), rootReal)) {
                        CloseableKt.closeFinally(openFd, null);
                        return;
                    }
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        WorkspaceFileGate $this$removeEntry_u24lambda_u2410_u24lambda_u249 = this;
                        $this$removeEntry_u24lambda_u2410_u24lambda_u249.sys.chmod(it, 448);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    for (String child : this.sys.list(it)) {
                        removeEntry(it, child, rootReal, depth + 1);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(openFd, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(openFd, th2);
                        throw th3;
                    }
                }
            }
        }
        try {
            this.sys.remove(dir, name);
        } catch (FdSysException e2) {
            if (e2.getKind() != FdSysException.Kind.NOT_FOUND) {
                throw e2;
            }
        }
    }

    private final GatedFile open(File root, String rel, String under, OpenHow how, boolean createDirs) throws Exception {
        List<String> listSegments = INSTANCE.segments(rel);
        if (listSegments.isEmpty()) {
            throw notAFile();
        }
        if (under != null && !Intrinsics.areEqual(CollectionsKt.dropLast(listSegments, 1), INSTANCE.segments(under))) {
            throw outside();
        }
        OpenFd rootFd = openRoot(root);
        try {
            String rootReal = rootFd.realPath();
            try {
                OpenFd dir = walk(rootFd, CollectionsKt.dropLast(listSegments, 1), createDirs);
                if (dir != rootFd) {
                    rootFd.close();
                }
                if (under != null) {
                    try {
                        if (!Intrinsics.areEqual(dir.realPath(), StringsKt.trimEnd(rootReal, IOUtils.DIR_SEPARATOR_UNIX) + "/" + CollectionsKt.joinToString$default(INSTANCE.segments(under), "/", null, null, 0, null, null, 62, null))) {
                            throw outside();
                        }
                    } catch (Exception e) {
                        e = e;
                        dir.close();
                        throw e;
                    }
                }
                try {
                    OpenFd f = file(dir, (String) CollectionsKt.last((List) listSegments), how);
                    try {
                        return new GatedFile(this.sys, dir, f, (String) CollectionsKt.last((List) listSegments), verify(f, rootReal, dir, (String) CollectionsKt.last((List) listSegments)));
                    } catch (Exception e2) {
                        f.close();
                        throw e2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    dir.close();
                    throw e;
                }
            } catch (Exception e4) {
                e = e4;
                rootFd.close();
                throw e;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    private final OpenFd walk(OpenFd rootFd, List<String> segs, boolean create) throws SandboxError {
        OpenFd cur = rootFd;
        for (String s : segs) {
            try {
                OpenFd next = this.sys.openDir(cur, s, create);
                if (cur != rootFd) {
                    cur.close();
                }
                cur = next;
            } catch (FdSysException e) {
                if (cur != rootFd) {
                    cur.close();
                }
                throw map(e, true);
            }
        }
        return cur;
    }

    private final <T> T anchored(File root, List<String> segs, boolean create, Function2<? super String, ? super OpenFd, ? extends T> block) throws SandboxError {
        OpenFd rootFd = openRoot(root);
        try {
            String rootReal = rootFd.realPath();
            OpenFd dir = walk(rootFd, segs, create);
            try {
                if (!INSTANCE.inside$core(dir.realPath(), rootReal) && dir != rootFd) {
                    throw outside();
                }
                T tInvoke = block.invoke(rootReal, dir);
                if (dir != rootFd) {
                    dir.close();
                }
                rootFd.close();
                return tInvoke;
            } catch (Throwable th) {
                if (dir != rootFd) {
                    dir.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            rootFd.close();
            throw th2;
        }
    }

    private final OpenFd openRoot(File root) throws SandboxError {
        try {
            return this.sys.openRoot(root);
        } catch (FdSysException e) {
            throw map(e, true);
        }
    }

    private final OpenFd file(OpenFd dir, String name, OpenHow how) throws SandboxError {
        try {
            return this.sys.openFile(dir, name, how);
        } catch (FdSysException e) {
            throw map(e, false);
        }
    }

    private final FdStat verify(OpenFd f, String rootReal, OpenFd dir, String name) throws SandboxError {
        String real = f.realPath();
        if (!INSTANCE.inside$core(real, rootReal) || !Intrinsics.areEqual(real, StringsKt.trimEnd(dir.realPath(), IOUtils.DIR_SEPARATOR_UNIX) + "/" + name)) {
            throw outside();
        }
        FdStat st = f.stat();
        if (st.getKind() != FdStat.Kind.FILE) {
            throw notAFile();
        }
        if (st.getNlink() != 1) {
            throw new SandboxError(LINKED_FILE, "The file has more than one hard link, so Omega does not use it; copy it (cp) and use the copy.", true);
        }
        return st;
    }

    private final SandboxError map(FdSysException e, boolean dirStep) {
        switch (WhenMappings.$EnumSwitchMapping$0[e.getKind().ordinal()]) {
            case 1:
                return new SandboxError(FILE_NOT_FOUND, "The file does not exist.", true);
            case 2:
                return new SandboxError(FILE_EXISTS, "A file with this name already exists.", true);
            case 3:
                return new SandboxError(FILE_NOT_FOUND, "A folder on this path is not a folder.", true);
            case 4:
                return dirStep ? new SandboxError(NOT_A_FILE, "A folder on this path is a link; Omega's file tools do not follow links. Use the real path.", true) : notAFile();
            case 5:
                return notAFile();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final SandboxError outside() {
        return new SandboxError(OUTSIDE, "The file is outside the allowed folder.", true);
    }

    private final SandboxError notAFile() {
        return new SandboxError(NOT_A_FILE, "Not a regular file (a directory, link or special file).", true);
    }

    /* JADX INFO: compiled from: WorkspaceFileGate.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bJ\u001d\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/workspace/WorkspaceFileGate$Companion;", "", "<init>", "()V", "FILE_NOT_FOUND", "", "FILE_EXISTS", "NOT_A_FILE", "LINKED_FILE", "OUTSIDE", "MAX_DEPTH", "", "segments", "", "rel", "numbered", HintConstants.AUTOFILL_HINT_NAME, "n", "inside", "", "path", "root", "inside$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> segments(String rel) throws SandboxError {
            Intrinsics.checkNotNullParameter(rel, "rel");
            if (StringsKt.contains$default((CharSequence) rel, (char) 0, false, 2, (Object) null)) {
                throw new SandboxError(WorkspaceFileGate.OUTSIDE, "The path is not allowed.", true);
            }
            Iterable $this$filter$iv = StringsKt.split$default((CharSequence) rel, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if ((it.length() > 0) && !Intrinsics.areEqual(it, ".")) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$onEach$iv = (List) destination$iv$iv;
            for (Object element$iv : $this$onEach$iv) {
                if (Intrinsics.areEqual((String) element$iv, "..")) {
                    throw new SandboxError(WorkspaceFileGate.OUTSIDE, "The path is not allowed.", true);
                }
            }
            return (List) $this$onEach$iv;
        }

        public final String numbered(String name, int n) {
            StringBuilder sbAppend;
            Intrinsics.checkNotNullParameter(name, "name");
            if (n <= 1) {
                return name;
            }
            int dot = StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null);
            if (dot > 0) {
                String strSubstring = name.substring(0, dot);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = name.substring(dot);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sbAppend = new StringBuilder().append(strSubstring).append(" (").append(n).append(")").append(strSubstring2);
            } else {
                sbAppend = new StringBuilder().append(name).append(" (").append(n).append(")");
            }
            return sbAppend.toString();
        }

        public final boolean inside$core(String path, String root) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(root, "root");
            return Intrinsics.areEqual(path, root) || StringsKt.startsWith$default(path, new StringBuilder().append(StringsKt.trimEnd(root, IOUtils.DIR_SEPARATOR_UNIX)).append("/").toString(), false, 2, (Object) null);
        }
    }
}
