package com.mibot.cap.web.cdp;

import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.cap.web.cdp.CdpStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevtoolsTransport.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/mibot/cap/web/cdp/FdStream;", "Lcom/mibot/core/cap/web/cdp/CdpStream;", "pfd", "Landroid/os/ParcelFileDescriptor;", "<init>", "(Landroid/os/ParcelFileDescriptor;)V", "input", "Ljava/io/InputStream;", "getInput", "()Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "getOutput", "()Ljava/io/OutputStream;", AppAfterTask.CLOSE, "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class FdStream implements CdpStream {
    private final InputStream input;
    private final OutputStream output;
    private final ParcelFileDescriptor pfd;

    public FdStream(ParcelFileDescriptor pfd) {
        Intrinsics.checkNotNullParameter(pfd, "pfd");
        this.pfd = pfd;
        this.input = new FileInputStream(this.pfd.getFileDescriptor());
        this.output = new FileOutputStream(this.pfd.getFileDescriptor());
    }

    @Override // com.mibot.core.cap.web.cdp.CdpStream
    public InputStream getInput() {
        return this.input;
    }

    @Override // com.mibot.core.cap.web.cdp.CdpStream
    public OutputStream getOutput() {
        return this.output;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            Result.Companion companion = Result.INSTANCE;
            FdStream $this$close_u24lambda_u240 = this;
            Os.shutdown($this$close_u24lambda_u240.pfd.getFileDescriptor(), OsConstants.SHUT_RDWR);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        this.pfd.close();
    }
}
