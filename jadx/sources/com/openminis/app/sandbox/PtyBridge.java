package com.openminis.app.sandbox;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: PtyBridge.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0087 ¢\u0006\u0002\u0010\u0010J)\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0087 J)\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0087 J!\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0087 J\u0011\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0087 J\u0019\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0087 J\u0011\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0087 J\t\u0010\u001e\u001a\u00020\u0005H\u0087 J\t\u0010\u001f\u001a\u00020\u0005H\u0087 ¨\u0006 "}, d2 = {"Lcom/openminis/app/sandbox/PtyBridge;", "", "<init>", "()V", "forkExec", "", "cmd", "", "argv", "", "envp", "cwd", "cols", "rows", "outPid", "", "(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;II[I)I", "readBytes", "fd", "buf", "", "off", "len", "writeBytes", "setWindowSize", "closeFd", "sendSignal", HelperHandoff.KEY_PID, "sig", "waitFor", "unblockSigpipe", "blockSigpipe", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PtyBridge {
    public static final int $stable = 0;
    public static final PtyBridge INSTANCE = new PtyBridge();

    @JvmStatic
    public static final native int blockSigpipe();

    @JvmStatic
    public static final native int closeFd(int fd);

    @JvmStatic
    public static final native int forkExec(String cmd, String[] argv, String[] envp, String cwd, int cols, int rows, int[] outPid);

    @JvmStatic
    public static final native int readBytes(int fd, byte[] buf, int off, int len);

    @JvmStatic
    public static final native int sendSignal(int pid, int sig);

    @JvmStatic
    public static final native int setWindowSize(int fd, int cols, int rows);

    @JvmStatic
    public static final native int unblockSigpipe();

    @JvmStatic
    public static final native int waitFor(int pid);

    @JvmStatic
    public static final native int writeBytes(int fd, byte[] buf, int off, int len);

    private PtyBridge() {
    }

    static {
        System.loadLibrary("pty_bridge");
    }
}
