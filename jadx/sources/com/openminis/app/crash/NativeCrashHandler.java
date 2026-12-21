package com.openminis.app.crash;

import android.util.Log;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NativeCrashHandler.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0011\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0082 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/crash/NativeCrashHandler;", "", "<init>", "()V", "TAG", "", "installed", "", "install", "", "logsDir", "Ljava/io/File;", "nativeInstall", "logDir", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeCrashHandler {
    private static final String TAG = "NativeCrashHandler";
    private static volatile boolean installed;
    public static final NativeCrashHandler INSTANCE = new NativeCrashHandler();
    public static final int $stable = 8;

    private final native void nativeInstall(String logDir);

    private NativeCrashHandler() {
    }

    public final void install(File logsDir) {
        Intrinsics.checkNotNullParameter(logsDir, "logsDir");
        if (installed) {
            return;
        }
        synchronized (this) {
            if (installed) {
                return;
            }
            try {
                System.loadLibrary("minis_crash_handler");
                try {
                    logsDir.mkdirs();
                    NativeCrashHandler nativeCrashHandler = INSTANCE;
                    String absolutePath = logsDir.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    nativeCrashHandler.nativeInstall(absolutePath);
                    installed = true;
                    Log.i(TAG, "installed; dir=" + logsDir.getAbsolutePath());
                } catch (Throwable t) {
                    Log.w(TAG, "nativeInstall failed: " + t.getMessage());
                }
            } catch (Throwable t2) {
                Log.w(TAG, "loadLibrary failed: " + t2.getMessage());
            }
        }
    }
}
