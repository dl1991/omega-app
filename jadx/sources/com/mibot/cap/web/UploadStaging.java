package com.mibot.cap.web;

import com.mibot.core.workspace.GatedFile;
import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.SandboxPaths;
import com.mibot.core.workspace.WorkspaceFileGate;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: UploadStaging.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\u001e\u001fB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0012J \u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/cap/web/UploadStaging;", "", "root", "Ljava/io/File;", "gate", "Lcom/mibot/core/workspace/WorkspaceFileGate;", "maxFileBytes", "", "maxTotalBytes", "<init>", "(Ljava/io/File;Lcom/mibot/core/workspace/WorkspaceFileGate;JJ)V", "stage", "Lcom/mibot/cap/web/UploadStaging$Result;", "workspaceDir", "paths", "", "", "delete", "", "staged", "Lcom/mibot/cap/web/UploadStaging$Staged;", "clear", "refuse", "dir", "error", "path", "codeOf", "e", "Lcom/mibot/core/workspace/SandboxError;", "Staged", "Result", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UploadStaging {
    public static final String DIR = "webupload";
    public static final String FILE_TOO_LARGE = "file_too_large";
    private final WorkspaceFileGate gate;
    private final long maxFileBytes;
    private final long maxTotalBytes;
    private final File root;
    public static final int $stable = 8;

    public UploadStaging(File root, WorkspaceFileGate gate, long maxFileBytes, long maxTotalBytes) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(gate, "gate");
        this.root = root;
        this.gate = gate;
        this.maxFileBytes = maxFileBytes;
        this.maxTotalBytes = maxTotalBytes;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UploadStaging(File file, WorkspaceFileGate workspaceFileGate, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j3;
        long j4;
        if ((i & 4) == 0) {
            j3 = j;
        } else {
            j3 = 104857600;
        }
        if ((i & 8) == 0) {
            j4 = j2;
        } else {
            j4 = 209715200;
        }
        this(file, workspaceFileGate, j3, j4);
    }

    /* JADX INFO: compiled from: UploadStaging.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/UploadStaging$Staged;", "", "dir", "Ljava/io/File;", "files", "", "<init>", "(Ljava/io/File;Ljava/util/List;)V", "getDir", "()Ljava/io/File;", "getFiles", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Staged {
        public static final int $stable = 8;
        private final File dir;
        private final List<File> files;

        /* JADX WARN: Multi-variable type inference failed */
        public Staged(File dir, List<? extends File> files) {
            Intrinsics.checkNotNullParameter(dir, "dir");
            Intrinsics.checkNotNullParameter(files, "files");
            this.dir = dir;
            this.files = files;
        }

        public final File getDir() {
            return this.dir;
        }

        public final List<File> getFiles() {
            return this.files;
        }
    }

    /* JADX INFO: compiled from: UploadStaging.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/web/UploadStaging$Result;", "", "Ok", "Refused", "Lcom/mibot/cap/web/UploadStaging$Result$Ok;", "Lcom/mibot/cap/web/UploadStaging$Result$Refused;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Result {

        /* JADX INFO: compiled from: UploadStaging.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/web/UploadStaging$Result$Ok;", "Lcom/mibot/cap/web/UploadStaging$Result;", "staged", "Lcom/mibot/cap/web/UploadStaging$Staged;", "<init>", "(Lcom/mibot/cap/web/UploadStaging$Staged;)V", "getStaged", "()Lcom/mibot/cap/web/UploadStaging$Staged;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements Result {
            public static final int $stable = 8;
            private final Staged staged;

            public Ok(Staged staged) {
                Intrinsics.checkNotNullParameter(staged, "staged");
                this.staged = staged;
            }

            public final Staged getStaged() {
                return this.staged;
            }
        }

        /* JADX INFO: compiled from: UploadStaging.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/mibot/cap/web/UploadStaging$Result$Refused;", "Lcom/mibot/cap/web/UploadStaging$Result;", "error", "", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getPath", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Refused implements Result {
            public static final int $stable = 0;
            private final String error;
            private final String path;

            public Refused(String error, String path) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(path, "path");
                this.error = error;
                this.path = path;
            }

            public final String getError() {
                return this.error;
            }

            public final String getPath() {
                return this.path;
            }
        }
    }

    public final Result stage(File workspaceDir, List<String> paths) throws Exception {
        long total;
        String strRemovePrefix;
        String rel;
        Throwable th;
        Throwable th2;
        Throwable th3;
        Intrinsics.checkNotNullParameter(workspaceDir, "workspaceDir");
        Intrinsics.checkNotNullParameter(paths, "paths");
        File dir = new File(this.root, UUID.randomUUID().toString());
        List out = new ArrayList();
        try {
            Iterator it = paths.iterator();
            char c = 0;
            long total2 = 0;
            int i = 0;
            while (it.hasNext()) {
                try {
                    int i2 = i;
                    int i3 = i + 1;
                    String p = (String) it.next();
                    String p0 = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, p, null, 2, null);
                    try {
                        if (p0 != null) {
                            if (!SandboxPaths.INSTANCE.isWritable(p0)) {
                                p0 = null;
                            }
                            if (p0 != null && (strRemovePrefix = StringsKt.removePrefix(p0, (CharSequence) SandboxPaths.WORKSPACE)) != null) {
                                try {
                                    char[] cArr = new char[1];
                                    cArr[c] = IOUtils.DIR_SEPARATOR_UNIX;
                                    String it2 = StringsKt.trimStart(strRemovePrefix, cArr);
                                    if (it2 != null) {
                                        String rel2 = (it2.length() <= 0 ? c : (char) 1) != 0 ? it2 : null;
                                        if (rel2 != null) {
                                            try {
                                                try {
                                                    GatedFile g = WorkspaceFileGate.openRead$default(this.gate, workspaceDir, rel2, null, 4, null);
                                                    GatedFile gatedFile = g;
                                                    try {
                                                        GatedFile it3 = gatedFile;
                                                        total = total2;
                                                        try {
                                                            if (g.getSize() <= this.maxFileBytes) {
                                                                if (total + g.getSize() > this.maxTotalBytes) {
                                                                    th2 = null;
                                                                } else {
                                                                    File $this$stage_u24lambda_u243_u24lambda_u241 = new File(dir, String.valueOf(i2));
                                                                    $this$stage_u24lambda_u243_u24lambda_u241.mkdirs();
                                                                    File target = new File($this$stage_u24lambda_u243_u24lambda_u241, g.getName());
                                                                    Ref.LongRef copied = new Ref.LongRef();
                                                                    FileOutputStream fileOutputStream = new FileOutputStream(target);
                                                                    try {
                                                                        FileOutputStream o = fileOutputStream;
                                                                        InputStream input = g.input();
                                                                        byte[] buf = new byte[65536];
                                                                        while (true) {
                                                                            Iterator it4 = it;
                                                                            InputStream input2 = input;
                                                                            int n = input2.read(buf);
                                                                            input = input2;
                                                                            if (n >= 0) {
                                                                                GatedFile g2 = g;
                                                                                try {
                                                                                    String rel3 = rel2;
                                                                                    GatedFile it5 = it3;
                                                                                    try {
                                                                                        copied.element += (long) n;
                                                                                        if (copied.element <= this.maxFileBytes) {
                                                                                            try {
                                                                                                if (total + copied.element <= this.maxTotalBytes) {
                                                                                                    FileOutputStream o2 = o;
                                                                                                    o2.write(buf, 0, n);
                                                                                                    o = o2;
                                                                                                    it = it4;
                                                                                                    g = g2;
                                                                                                    rel2 = rel3;
                                                                                                    it3 = it5;
                                                                                                }
                                                                                            } catch (Throwable th4) {
                                                                                                th3 = th4;
                                                                                            }
                                                                                        }
                                                                                        Result resultRefuse = refuse(dir, FILE_TOO_LARGE, p);
                                                                                        CloseableKt.closeFinally(fileOutputStream, null);
                                                                                        CloseableKt.closeFinally(gatedFile, null);
                                                                                        return resultRefuse;
                                                                                    } catch (Throwable th5) {
                                                                                        th3 = th5;
                                                                                    }
                                                                                } catch (Throwable th6) {
                                                                                    th3 = th6;
                                                                                }
                                                                            } else {
                                                                                try {
                                                                                    Unit unit = Unit.INSTANCE;
                                                                                    try {
                                                                                        CloseableKt.closeFinally(fileOutputStream, null);
                                                                                        total2 = total + copied.element;
                                                                                        try {
                                                                                            out.add(target);
                                                                                            Unit unit2 = Unit.INSTANCE;
                                                                                            try {
                                                                                                CloseableKt.closeFinally(gatedFile, null);
                                                                                                c = 0;
                                                                                                i = i3;
                                                                                                it = it4;
                                                                                            } catch (Exception e) {
                                                                                                e = e;
                                                                                            }
                                                                                        } catch (Throwable th7) {
                                                                                            th = th7;
                                                                                            total = total2;
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Throwable th8) {
                                                                                        th = th8;
                                                                                    }
                                                                                } catch (Throwable th9) {
                                                                                    th3 = th9;
                                                                                    throw th3;
                                                                                }
                                                                            }
                                                                            th3 = th9;
                                                                            try {
                                                                                throw th3;
                                                                            } catch (Throwable th10) {
                                                                                CloseableKt.closeFinally(fileOutputStream, th3);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th11) {
                                                                        th3 = th11;
                                                                    }
                                                                }
                                                                try {
                                                                    throw th;
                                                                } catch (Throwable th12) {
                                                                    CloseableKt.closeFinally(gatedFile, th);
                                                                    throw th12;
                                                                }
                                                            }
                                                            th2 = null;
                                                            Result resultRefuse2 = refuse(dir, FILE_TOO_LARGE, p);
                                                            CloseableKt.closeFinally(gatedFile, th2);
                                                            return resultRefuse2;
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                        }
                                                    } catch (Throwable th14) {
                                                        total = total2;
                                                        th = th14;
                                                    }
                                                } catch (SandboxError e2) {
                                                    e = e2;
                                                    rel = p;
                                                    return refuse(dir, codeOf(e), rel);
                                                }
                                            } catch (SandboxError e3) {
                                                e = e3;
                                                rel = p;
                                            }
                                        }
                                        FilesKt.deleteRecursively(dir);
                                        throw e;
                                    }
                                    return refuse(dir, WorkspaceFileGate.OUTSIDE, p);
                                } catch (Exception e4) {
                                    e = e4;
                                    total = total2;
                                }
                            }
                        }
                        return refuse(dir, WorkspaceFileGate.OUTSIDE, p);
                    } catch (Exception e5) {
                        e = e5;
                    }
                } catch (Exception e6) {
                    e = e6;
                }
            }
            return new Result.Ok(new Staged(dir, out));
        } catch (Exception e7) {
            e = e7;
        }
    }

    public final void delete(Staged staged) {
        Intrinsics.checkNotNullParameter(staged, "staged");
        FilesKt.deleteRecursively(staged.getDir());
    }

    public final void clear() {
        FilesKt.deleteRecursively(this.root);
    }

    private final Result refuse(File dir, String error, String path) {
        FilesKt.deleteRecursively(dir);
        return new Result.Refused(error, path);
    }

    private final String codeOf(SandboxError e) {
        String code = e.getCode();
        if (Intrinsics.areEqual(code, WorkspaceFileGate.OUTSIDE)) {
            return WorkspaceFileGate.OUTSIDE;
        }
        if (Intrinsics.areEqual(code, WorkspaceFileGate.LINKED_FILE)) {
            return WorkspaceFileGate.LINKED_FILE;
        }
        return WorkspaceFileGate.FILE_NOT_FOUND;
    }
}
