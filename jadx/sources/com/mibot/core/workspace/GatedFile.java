package com.mibot.core.workspace;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.observation.ObservationKt;
import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkspaceFileGate.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001cJ\u0006\u0010#\u001a\u00020\u0012J\r\u0010$\u001a\u00020!H\u0000¢\u0006\u0002\b%J\u0006\u0010&\u001a\u00020!J\b\u0010'\u001a\u00020!H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/mibot/core/workspace/GatedFile;", "Ljava/io/Closeable;", NotificationCompat.CATEGORY_SYSTEM, "Lcom/mibot/core/workspace/FdSys;", "dir", "Lcom/mibot/core/workspace/OpenFd;", "fd", HintConstants.AUTOFILL_HINT_NAME, "", "stat", "Lcom/mibot/core/workspace/FdStat;", "<init>", "(Lcom/mibot/core/workspace/FdSys;Lcom/mibot/core/workspace/OpenFd;Lcom/mibot/core/workspace/OpenFd;Ljava/lang/String;Lcom/mibot/core/workspace/FdStat;)V", "getName", "()Ljava/lang/String;", "getStat", "()Lcom/mibot/core/workspace/FdStat;", "size", "", "getSize", "()J", "channel", "Ljava/nio/channels/FileChannel;", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "read", "", "offset", "len", "", "write", "", "bytes", "currentSize", "truncate", "truncate$core", "delete", AppAfterTask.CLOSE, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GatedFile implements Closeable {
    private final OpenFd dir;
    private final OpenFd fd;
    private final String name;
    private final FdStat stat;
    private final FdSys sys;

    public GatedFile(FdSys sys, OpenFd dir, OpenFd fd, String name, FdStat stat) {
        Intrinsics.checkNotNullParameter(sys, "sys");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(fd, "fd");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(stat, "stat");
        this.sys = sys;
        this.dir = dir;
        this.fd = fd;
        this.name = name;
        this.stat = stat;
    }

    public final String getName() {
        return this.name;
    }

    public final FdStat getStat() {
        return this.stat;
    }

    public final long getSize() {
        return this.stat.getSize();
    }

    public final FileChannel channel() {
        return this.fd.channel();
    }

    public final InputStream input() {
        return new FilterInputStream(Channels.newInputStream(this.fd.channel())) { // from class: com.mibot.core.workspace.GatedFile.input.1
            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        };
    }

    public final OutputStream output() {
        return new FilterOutputStream(Channels.newOutputStream(this.fd.channel())) { // from class: com.mibot.core.workspace.GatedFile.output.1
            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] b, int off, int len) throws IOException {
                Intrinsics.checkNotNullParameter(b, "b");
                this.out.write(b, off, len);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                flush();
            }
        };
    }

    public final byte[] read(long offset, int len) {
        int n;
        ByteBuffer buf = ByteBuffer.allocate(len);
        long pos = offset;
        while (buf.hasRemaining() && (n = this.fd.channel().read(buf, pos)) >= 0) {
            pos += (long) n;
        }
        byte[] bArrArray = buf.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        byte[] bArrCopyOf = Arrays.copyOf(bArrArray, buf.position());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final void write(byte[] bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        ByteBuffer buf = ByteBuffer.wrap(bytes);
        while (buf.hasRemaining()) {
            this.fd.channel().write(buf);
        }
    }

    public final long currentSize() {
        return this.fd.channel().size();
    }

    public final void truncate$core() {
        this.fd.truncate(0L);
    }

    public final void delete() throws FdSysException {
        FdStat now = this.sys.lstat(this.dir, this.name);
        if (now == null || now.getDev() != this.stat.getDev() || now.getIno() != this.stat.getIno() || now.getKind() != FdStat.Kind.FILE) {
            return;
        }
        try {
            this.sys.remove(this.dir, this.name);
        } catch (FdSysException e) {
            if (e.getKind() != FdSysException.Kind.NOT_FOUND) {
                throw e;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            Result.Companion companion = Result.INSTANCE;
            GatedFile $this$close_u24lambda_u240 = this;
            $this$close_u24lambda_u240.fd.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            GatedFile $this$close_u24lambda_u241 = this;
            $this$close_u24lambda_u241.dir.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
