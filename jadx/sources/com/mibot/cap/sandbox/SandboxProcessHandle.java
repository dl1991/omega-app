package com.mibot.cap.sandbox;

import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.cap.sandbox.SandboxProcess;
import com.mibot.core.workspace.SandboxTree;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxProcessHandle;", "Lcom/mibot/core/cap/sandbox/SandboxProcess;", "process", "Ljava/lang/Process;", "lease", "Lcom/mibot/core/workspace/SandboxTree$Lease;", "<init>", "(Ljava/lang/Process;Lcom/mibot/core/workspace/SandboxTree$Lease;)V", "stdin", "Ljava/io/OutputStream;", "getStdin", "()Ljava/io/OutputStream;", "stdout", "Ljava/io/InputStream;", "getStdout", "()Ljava/io/InputStream;", "stderr", "getStderr", AppAfterTask.CLOSE, "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class SandboxProcessHandle implements SandboxProcess {
    private final SandboxTree.Lease lease;
    private final Process process;

    public SandboxProcessHandle(Process process, SandboxTree.Lease lease) {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(lease, "lease");
        this.process = process;
        this.lease = lease;
    }

    @Override // com.mibot.core.cap.sandbox.SandboxProcess
    public OutputStream getStdin() {
        OutputStream outputStream = this.process.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        return outputStream;
    }

    @Override // com.mibot.core.cap.sandbox.SandboxProcess
    public InputStream getStdout() {
        InputStream inputStream = this.process.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return inputStream;
    }

    @Override // com.mibot.core.cap.sandbox.SandboxProcess
    public InputStream getStderr() {
        InputStream errorStream = this.process.getErrorStream();
        Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
        return errorStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            Result.Companion companion = Result.INSTANCE;
            SandboxProcessHandle $this$close_u24lambda_u240 = this;
            $this$close_u24lambda_u240.process.getOutputStream().close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            SandboxProcessHandle $this$close_u24lambda_u241 = this;
            $this$close_u24lambda_u241.process.destroy();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "mika-sandbox-stdio-reaper", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.mibot.cap.sandbox.SandboxProcessHandle$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SandboxProcessHandle.close$lambda$2(this.f$0);
            }
        });
        try {
            Result.Companion companion5 = Result.INSTANCE;
            SandboxProcessHandle $this$close_u24lambda_u243 = this;
            $this$close_u24lambda_u243.process.getInputStream().close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        try {
            Result.Companion companion7 = Result.INSTANCE;
            SandboxProcessHandle $this$close_u24lambda_u244 = this;
            $this$close_u24lambda_u244.process.getErrorStream().close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit close$lambda$2(SandboxProcessHandle this$0) {
        try {
            if (!this$0.process.waitFor(3000L, TimeUnit.MILLISECONDS)) {
                this$0.process.destroyForcibly();
            }
            return Unit.INSTANCE;
        } finally {
            this$0.lease.close();
        }
    }
}
