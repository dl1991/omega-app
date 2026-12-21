package com.mibot.core.cap.sandbox;

import com.mibot.core.observation.ObservationKt;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: SandboxPort.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxProcess;", "Ljava/io/Closeable;", "stdin", "Ljava/io/OutputStream;", "getStdin", "()Ljava/io/OutputStream;", "stdout", "Ljava/io/InputStream;", "getStdout", "()Ljava/io/InputStream;", "stderr", "getStderr", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SandboxProcess extends Closeable {
    InputStream getStderr();

    OutputStream getStdin();

    InputStream getStdout();
}
