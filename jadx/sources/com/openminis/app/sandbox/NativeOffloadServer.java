package com.openminis.app.sandbox;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.autofill.HintConstants;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.mibot.module.ModuleCapability;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlin.time.DurationKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: NativeOffload.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001_B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0017J\u0010\u00108\u001a\u0004\u0018\u00010\u001f2\u0006\u00109\u001a\u00020\u0005J\u0016\u0010:\u001a\u00020;2\u0006\u00109\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u001fJ\u000e\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u000203J\u0010\u0010?\u001a\u0002002\b\b\u0002\u0010@\u001a\u00020\rJ\u0012\u0010A\u001a\u0004\u0018\u00010*2\u0006\u0010B\u001a\u00020\bH\u0002J\u0010\u0010C\u001a\u00020;2\u0006\u0010D\u001a\u00020*H\u0002J\b\u0010E\u001a\u00020;H\u0002J\u0010\u0010F\u001a\u00020;2\u0006\u0010D\u001a\u00020*H\u0002J\u0010\u0010G\u001a\u00020;2\u0006\u0010H\u001a\u000200H\u0002J\u0006\u0010I\u001a\u00020;J\u0010\u0010J\u001a\u00020;2\u0006\u0010D\u001a\u00020*H\u0002J\u0010\u0010K\u001a\u00020;2\u0006\u0010L\u001a\u00020MH\u0002J\u0006\u0010N\u001a\u00020\u0005J\u0010\u0010P\u001a\u00020;2\u0006\u0010L\u001a\u00020MH\u0002J\u0012\u0010Q\u001a\u0004\u0018\u00010R2\u0006\u0010S\u001a\u00020TH\u0002J \u0010U\u001a\u00020\u00052\u0006\u0010V\u001a\u00020W2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010X\u001a\u00020YH\u0002J\f\u0010Z\u001a\u00020\b*\u00020TH\u0002J\f\u0010[\u001a\u00020\u0005*\u00020TH\u0002J\u0014\u0010\\\u001a\u00020;*\u00020W2\u0006\u0010]\u001a\u00020\bH\u0002J\u0014\u0010^\u001a\u00020;*\u00020W2\u0006\u0010D\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u00020%X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010/\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b/\u00101R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u0005058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u000e\u0010O\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/openminis/app/sandbox/NativeOffloadServer;", "", "<init>", "()V", "TAG", "", "SOCKET_NAME_PREFIX", "MAGIC_REQ", "", "MAGIC_RSP", "VERSION", "REPLY_PREFIX", "REPLY_TTL_MS", "", "SWEEP_EVERY_N_REPLIES", "socketName", "getSocketName", "()Ljava/lang/String;", "socketName$delegate", "Lkotlin/Lazy;", "socketNameFor", HelperHandoff.KEY_UID, HelperHandoff.KEY_PID, "socketNameFor$app_githubDebug", "RETRY_DELAYS_MS", "", "RETRY_STEADY_MS", "AWAIT_LISTENING_MS", "AWAIT_WINDOW_MS", "handlers", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "counter", "Ljava/util/concurrent/atomic/AtomicLong;", "MAX_CONCURRENT_CALLS", "EXIT_BUSY", "inFlight", "Lcom/openminis/app/sandbox/OffloadInFlight;", "getInFlight$app_githubDebug", "()Lcom/openminis/app/sandbox/OffloadInFlight;", "lastBusyLogMs", "serverSocket", "Landroid/net/LocalServerSocket;", "acceptThread", "Ljava/lang/Thread;", "retryThread", "degradedSinceMs", "isListening", "", "()Z", "rootfsTmpDir", "Ljava/io/File;", "registeredHandlers", "", "getRegisteredHandlers", "()Ljava/util/Set;", "handlerFor", HintConstants.AUTOFILL_HINT_NAME, ModuleCapability.REGISTER, "", "handler", RootControl.KEY_START, "rootfsDir", "awaitListening", "timeoutMs", "tryBind", "attempt", "setCloseOnExec", "s", "retryBindLoop", "onBound", "sweepStaleReplies", "all", "stop", "runAcceptLoop", "rejectBusy", "client", "Landroid/net/LocalSocket;", "inFlightSummary", "loggedPeerUid", "handleClient", "readRequest", "Lcom/openminis/app/sandbox/NativeOffloadServer$WireRequest;", "input", "Ljava/io/DataInputStream;", "writeReply", "output", "Ljava/io/DataOutputStream;", "result", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "readLEInt", "readLEString", "writeLEInt", "v", "writeLEString", "WireRequest", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeOffloadServer {
    public static final long AWAIT_LISTENING_MS = 2000;
    private static final long AWAIT_WINDOW_MS = 5000;
    public static final int EXIT_BUSY = 75;
    private static final int MAGIC_REQ = 1179012942;
    private static final int MAGIC_RSP = 1380339534;
    public static final int MAX_CONCURRENT_CALLS = 128;
    private static final String REPLY_PREFIX = ".native-offload-";
    private static final long REPLY_TTL_MS = 600000;
    private static final long RETRY_STEADY_MS = 30000;
    private static final String SOCKET_NAME_PREFIX = "native-offload";
    private static final long SWEEP_EVERY_N_REPLIES = 50;
    private static final String TAG = "NativeOffloadServer";
    private static final int VERSION = 1;
    private static Thread acceptThread;
    private static volatile long degradedSinceMs;
    private static volatile boolean loggedPeerUid;
    private static volatile Thread retryThread;
    private static volatile File rootfsTmpDir;
    private static volatile LocalServerSocket serverSocket;
    public static final NativeOffloadServer INSTANCE = new NativeOffloadServer();

    /* JADX INFO: renamed from: socketName$delegate, reason: from kotlin metadata */
    private static final Lazy socketName = LazyKt.lazy(new Function0() { // from class: com.openminis.app.sandbox.NativeOffloadServer$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NativeOffloadServer.socketName_delegate$lambda$0();
        }
    });
    private static final long[] RETRY_DELAYS_MS = {50, 100, 200, 400, 800, 2000, 5000, 10000};
    private static final ConcurrentHashMap<String, NativeOffloadHandler> handlers = new ConcurrentHashMap<>();
    private static final AtomicLong counter = new AtomicLong(0);
    private static final OffloadInFlight inFlight = new OffloadInFlight(null, 1, 0 == true ? 1 : 0);
    private static final AtomicLong lastBusyLogMs = new AtomicLong(0);
    public static final int $stable = 8;

    private NativeOffloadServer() {
    }

    public final String getSocketName() {
        return (String) socketName.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String socketName_delegate$lambda$0() {
        return INSTANCE.socketNameFor$app_githubDebug(Process.myUid(), Process.myPid());
    }

    public final String socketNameFor$app_githubDebug(int uid, int pid) {
        return "native-offload-" + uid + "-" + pid;
    }

    public final OffloadInFlight getInFlight$app_githubDebug() {
        return inFlight;
    }

    public final boolean isListening() {
        return serverSocket != null;
    }

    public final Set<String> getRegisteredHandlers() {
        Set<String> setKeySet = handlers.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return CollectionsKt.toSet(setKeySet);
    }

    public final NativeOffloadHandler handlerFor(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return handlers.get(name);
    }

    public final void register(String name, NativeOffloadHandler handler) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!(name.length() > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        handlers.put(name, handler);
        Log.d(TAG, "register '" + name + "' (total=" + handlers.size() + ")");
    }

    public final synchronized void start(File rootfsDir) {
        Intrinsics.checkNotNullParameter(rootfsDir, "rootfsDir");
        rootfsTmpDir = new File(rootfsDir, "tmp");
        if (serverSocket == null && retryThread == null) {
            LocalServerSocket s = tryBind(1);
            if (s != null) {
                onBound(s);
                return;
            }
            degradedSinceMs = SystemClock.uptimeMillis();
            Log.w(TAG, "native offload unavailable: '" + getSocketName() + "' is held by another process; offload CLIs report unavailable, retrying the bind in the background");
            retryThread = ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "native-offload-rebind", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.openminis.app.sandbox.NativeOffloadServer$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NativeOffloadServer.start$lambda$1();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$1() {
        INSTANCE.retryBindLoop();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean awaitListening$default(NativeOffloadServer nativeOffloadServer, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 2000;
        }
        return nativeOffloadServer.awaitListening(j);
    }

    public final boolean awaitListening(long timeoutMs) {
        if (serverSocket != null) {
            return true;
        }
        if (retryThread == null) {
            return false;
        }
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null && mainLooper.isCurrentThread()) {
            return false;
        }
        long sinceFail = SystemClock.uptimeMillis() - degradedSinceMs;
        if (sinceFail > 5000) {
            return false;
        }
        long deadline = System.currentTimeMillis() + Math.min(timeoutMs, 5000 - sinceFail);
        while (serverSocket == null && retryThread != null && System.currentTimeMillis() < deadline) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
            }
        }
        return serverSocket != null;
    }

    private final LocalServerSocket tryBind(int attempt) {
        try {
            return new LocalServerSocket(getSocketName());
        } catch (IOException e) {
            if (attempt <= RETRY_DELAYS_MS.length + 1 || attempt % 10 == 0) {
                Log.w(TAG, "bind '" + getSocketName() + "' attempt " + attempt + " failed: " + e.getMessage());
            }
            return null;
        }
    }

    private final void setCloseOnExec(LocalServerSocket s) {
        if (!NativeOffloadKt.canSetCloseOnExec(Build.VERSION.SDK_INT)) {
            Log.i(TAG, "FD_CLOEXEC on the offload socket skipped below API 30");
            return;
        }
        try {
            Os.fcntlInt(s.getFileDescriptor(), OsConstants.F_SETFD, OsConstants.FD_CLOEXEC);
        } catch (Throwable t) {
            Log.w(TAG, "FD_CLOEXEC on the offload socket failed: " + t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }

    private final void retryBindLoop() {
        LocalServerSocket s;
        int attempt = 1;
        do {
            long[] jArr = RETRY_DELAYS_MS;
            int i = attempt - 1;
            boolean z = false;
            if (i >= 0 && i < jArr.length) {
                z = true;
            }
            long delay = z ? jArr[i] : 30000L;
            try {
                Thread.sleep(delay);
                attempt++;
                s = tryBind(attempt);
            } catch (InterruptedException e) {
                return;
            }
        } while (s == null);
        synchronized (this) {
            retryThread = null;
            degradedSinceMs = 0L;
            INSTANCE.onBound(s);
            Unit unit = Unit.INSTANCE;
        }
        Log.i(TAG, "native offload recovered after " + attempt + " bind attempts");
    }

    private final void onBound(final LocalServerSocket s) {
        setCloseOnExec(s);
        serverSocket = s;
        acceptThread = ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "native-offload-accept", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.openminis.app.sandbox.NativeOffloadServer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NativeOffloadServer.onBound$lambda$4(s);
            }
        });
        String socketName2 = getSocketName();
        Set<String> setKeySet = handlers.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List listSorted = CollectionsKt.sorted(setKeySet);
        File file = rootfsTmpDir;
        Log.i(TAG, "listening on abstract socket '" + socketName2 + "' handlers=" + listSorted + " tmpDir=" + (file != null ? file.getAbsolutePath() : null));
        sweepStaleReplies(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBound$lambda$4(LocalServerSocket $s) {
        INSTANCE.runAcceptLoop($s);
        return Unit.INSTANCE;
    }

    private final void sweepStaleReplies(boolean all) {
        File dir = rootfsTmpDir;
        if (dir == null) {
            return;
        }
        try {
            long cutoff = System.currentTimeMillis() - 600000;
            int removed = 0;
            long bytes = 0;
            File[] fileArrListFiles = dir.listFiles(new FileFilter() { // from class: com.openminis.app.sandbox.NativeOffloadServer$$ExternalSyntheticLambda3
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return NativeOffloadServer.sweepStaleReplies$lambda$5(file);
                }
            });
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (all || file.lastModified() <= cutoff) {
                        long len = file.length();
                        if (file.delete()) {
                            removed++;
                            bytes += len;
                        }
                    }
                }
            }
            if (removed > 0) {
                Log.i(TAG, "swept " + removed + " stale reply file(s), freed " + (bytes / ((long) 1024)) + "KB (all=" + all + ")");
            }
        } catch (Exception e) {
            Log.w(TAG, "sweepStaleReplies failed: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sweepStaleReplies$lambda$5(File f) {
        if (!f.isFile()) {
            return false;
        }
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.startsWith$default(name, REPLY_PREFIX, false, 2, (Object) null);
    }

    public final synchronized void stop() {
        Thread thread = retryThread;
        if (thread != null) {
            thread.interrupt();
        }
        retryThread = null;
        try {
            LocalServerSocket localServerSocket = serverSocket;
            if (localServerSocket != null) {
                localServerSocket.close();
            }
        } catch (Exception e) {
        }
        serverSocket = null;
        acceptThread = null;
    }

    private final void runAcceptLoop(LocalServerSocket s) {
        while (true) {
            try {
                final LocalSocket client = s.accept();
                Log.d(TAG, "accepted client from proot extension");
                if (!inFlight.tryAdmit(128)) {
                    Intrinsics.checkNotNull(client);
                    rejectBusy(client);
                } else {
                    try {
                        ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : OffloadInFlight.INSTANCE.getWORKER_THREAD_NAME(), (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.openminis.app.sandbox.NativeOffloadServer$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NativeOffloadServer.runAcceptLoop$lambda$7(client);
                            }
                        });
                    } catch (Throwable t) {
                        inFlight.release();
                        Log.w(TAG, "could not start an offload worker: " + t);
                        try {
                            client.close();
                        } catch (Exception e) {
                        }
                    }
                }
            } catch (Exception e2) {
                Log.i(TAG, "accept loop terminated: " + e2.getMessage());
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runAcceptLoop$lambda$7(LocalSocket $client) {
        try {
            try {
                NativeOffloadServer nativeOffloadServer = INSTANCE;
                Intrinsics.checkNotNull($client);
                nativeOffloadServer.handleClient($client);
                inFlight.release();
                try {
                    $client.close();
                } catch (Exception e) {
                }
            } catch (Exception e2) {
                Log.w(TAG, "worker error: " + e2.getMessage(), e2);
                inFlight.release();
                try {
                    $client.close();
                } catch (Exception e3) {
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            inFlight.release();
            try {
                $client.close();
            } catch (Exception e4) {
            }
            throw th;
        }
    }

    private final void rejectBusy(LocalSocket client) {
        int peerUid;
        String busy = inFlight.summary();
        long now = System.currentTimeMillis();
        long last = lastBusyLogMs.get();
        if (now - last > 60000 && lastBusyLogMs.compareAndSet(last, now)) {
            Log.w(TAG, "[GH453] refusing offload call: 128 calls in flight (" + busy + ")");
        }
        try {
            client.setSoTimeout(2000);
            try {
                peerUid = client.getPeerCredentials().getUid();
            } catch (Exception e) {
                peerUid = -1;
            }
            if (!PeerCheck.INSTANCE.allowed(peerUid, Process.myUid())) {
                try {
                    return;
                } catch (Exception e2) {
                    return;
                }
            }
            WireRequest request = readRequest(new DataInputStream(client.getInputStream()));
            if (request == null) {
            } else {
                writeReply(new DataOutputStream(client.getOutputStream()), request.getPid(), new NativeOffloadResult(75, "native_offload: busy - 128 offload calls are still running (" + busy + "). Try again when some finish.\n"));
            }
        } catch (Exception e3) {
            Log.w(TAG, "busy reply failed: " + e3.getMessage());
        } finally {
            try {
                client.close();
            } catch (Exception e4) {
            }
        }
    }

    public final String inFlightSummary() {
        return inFlight.summary();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0230  */
    /* JADX WARN: Code duplicated, block: B:65:0x029c  */
    private final void handleClient(LocalSocket client) throws Throwable {
        int uid;
        NativeOffloadHandler handler;
        String name;
        NativeOffloadResult result;
        String str;
        try {
            uid = client.getPeerCredentials().getUid();
        } catch (Exception e) {
            uid = -1;
        }
        int peerUid = uid;
        if (!PeerCheck.INSTANCE.allowed(peerUid, Process.myUid())) {
            Log.w(TAG, "refused offload client uid=" + peerUid + " (expected " + Process.myUid() + ")");
            return;
        }
        if (!loggedPeerUid) {
            loggedPeerUid = true;
            Log.i(TAG, "offload client uid=" + peerUid + " accepted (app uid)");
        }
        WireRequest request = readRequest(new DataInputStream(client.getInputStream()));
        if (request == null) {
            return;
        }
        DataOutputStream output = new DataOutputStream(client.getOutputStream());
        int pid = request.getPid();
        List<String> argv = request.getArgv();
        Map<String, String> env = request.getEnv();
        String cwd = request.getCwd();
        String str2 = (String) CollectionsKt.firstOrNull((List) argv);
        if (str2 == null) {
            str2 = "";
        }
        String name2 = StringsKt.substringAfterLast$default(str2, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        Log.d(TAG, "recv pid=" + pid + " name='" + name2 + "' argc=" + argv.size() + " argv=" + argv + " cwd=" + cwd + " envc=" + env.size());
        long t0 = System.nanoTime();
        NativeOffloadHandler handler2 = handlers.get(name2);
        if (handler2 != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                NativeOffloadServer nativeOffloadServer = this;
                Thread.currentThread().setName(OffloadInFlight.INSTANCE.workerThreadName(name2));
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            inFlight.begin(name2);
        }
        try {
            if (handler2 == null) {
                Log.w(TAG, "no handler registered for '" + name2 + "' (known=" + handlers.keySet() + ")");
                result = new NativeOffloadResult(127, "native_offload: no handler for '" + name2 + "'\n");
                handler = handler2;
                name = name2;
            } else {
                try {
                    String it = env.get("MINIS_CHAT_SESSION_ID");
                    if (it != null) {
                        try {
                            if (it.length() > 0) {
                                str = it;
                            } else {
                                str = null;
                            }
                            handler = handler2;
                            name = name2;
                            try {
                                try {
                                    result = handler.handle(new NativeOffloadRequest(pid, argv, env, cwd, str));
                                } catch (Exception e2) {
                                    e = e2;
                                    Log.w(TAG, "handler '" + name + "' threw: " + e.getMessage(), e);
                                    result = new NativeOffloadResult(1, "native_offload: " + e.getMessage() + StringUtils.LF);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (handler != null) {
                                    inFlight.end();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            handler = handler2;
                            name = name2;
                            Log.w(TAG, "handler '" + name + "' threw: " + e.getMessage(), e);
                            result = new NativeOffloadResult(1, "native_offload: " + e.getMessage() + StringUtils.LF);
                            if (handler != null) {
                                inFlight.end();
                            }
                            long elapsedMs = (System.nanoTime() - t0) / ((long) DurationKt.NANOS_IN_MILLIS);
                            String tmpGuest = writeReply(output, pid, result);
                            Log.d(TAG, "reply name='" + name + "' exit=" + result.getExitCode() + " outBytes=" + result.getOutput().length() + " tmpGuest=" + tmpGuest + " elapsed=" + elapsedMs + "ms");
                        }
                    } else {
                        str = null;
                        handler = handler2;
                        name = name2;
                        result = handler.handle(new NativeOffloadRequest(pid, argv, env, cwd, str));
                    }
                } catch (Exception e4) {
                    e = e4;
                    handler = handler2;
                    name = name2;
                } catch (Throwable th3) {
                    th = th3;
                    handler = handler2;
                    if (handler != null) {
                        inFlight.end();
                    }
                    throw th;
                }
            }
            if (handler != null) {
                inFlight.end();
            }
            long elapsedMs2 = (System.nanoTime() - t0) / ((long) DurationKt.NANOS_IN_MILLIS);
            String tmpGuest2 = writeReply(output, pid, result);
            Log.d(TAG, "reply name='" + name + "' exit=" + result.getExitCode() + " outBytes=" + result.getOutput().length() + " tmpGuest=" + tmpGuest2 + " elapsed=" + elapsedMs2 + "ms");
        } catch (Throwable th4) {
            th = th4;
            handler = handler2;
        }
    }

    /* JADX INFO: compiled from: NativeOffload.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/sandbox/NativeOffloadServer$WireRequest;", "", HelperHandoff.KEY_PID, "", "argv", "", "", "env", "", "cwd", "<init>", "(ILjava/util/List;Ljava/util/Map;Ljava/lang/String;)V", "getPid", "()I", "getArgv", "()Ljava/util/List;", "getEnv", "()Ljava/util/Map;", "getCwd", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class WireRequest {
        private final List<String> argv;
        private final String cwd;
        private final Map<String, String> env;
        private final int pid;

        public WireRequest(int pid, List<String> argv, Map<String, String> env, String cwd) {
            Intrinsics.checkNotNullParameter(argv, "argv");
            Intrinsics.checkNotNullParameter(env, "env");
            Intrinsics.checkNotNullParameter(cwd, "cwd");
            this.pid = pid;
            this.argv = argv;
            this.env = env;
            this.cwd = cwd;
        }

        public final List<String> getArgv() {
            return this.argv;
        }

        public final String getCwd() {
            return this.cwd;
        }

        public final Map<String, String> getEnv() {
            return this.env;
        }

        public final int getPid() {
            return this.pid;
        }
    }

    private final WireRequest readRequest(DataInputStream input) throws IOException {
        DataInputStream dataInputStream = input;
        int magic = readLEInt(input);
        if (magic != MAGIC_REQ) {
            Log.w(TAG, "bad magic: 0x" + UStringsKt.m14508toStringV7xB4Y4(UInt.m13270constructorimpl(magic), 16));
            return null;
        }
        int version = readLEInt(input);
        if (version != 1) {
            Log.w(TAG, "unsupported version " + version);
            return null;
        }
        int pid = readLEInt(input);
        int argc = readLEInt(input);
        if (argc < 0 || argc > 256) {
            throw new IllegalStateException("bad argc=" + argc);
        }
        ArrayList argv = new ArrayList(argc);
        int i = 0;
        for (int i2 = 0; i2 < argc; i2++) {
            argv.add(INSTANCE.readLEString(dataInputStream));
        }
        int envc = readLEInt(input);
        if (envc < 0 || envc > 4096) {
            throw new IllegalStateException("bad envc=" + envc);
        }
        LinkedHashMap env = new LinkedHashMap(envc);
        int i3 = 0;
        while (i3 < envc) {
            String s = INSTANCE.readLEString(dataInputStream);
            int eq = StringsKt.indexOf$default((CharSequence) s, '=', 0, false, 6, (Object) null);
            if (eq >= 0) {
                String strSubstring = s.substring(i, eq);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = s.substring(eq + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                env.put(strSubstring, strSubstring2);
            } else {
                env.put(s, "");
            }
            i3++;
            dataInputStream = input;
            i = 0;
        }
        String cwd = readLEString(input);
        return new WireRequest(pid, argv, env, cwd);
    }

    private final String writeReply(DataOutputStream output, int pid, NativeOffloadResult result) throws IOException {
        File tmpDir = rootfsTmpDir;
        if (tmpDir == null) {
            throw new IllegalStateException("server not started");
        }
        tmpDir.mkdirs();
        long seq = counter.incrementAndGet();
        File tmpHost = new File(tmpDir, REPLY_PREFIX + pid + "-" + seq);
        FilesKt.writeText$default(tmpHost, result.getOutput(), null, 2, null);
        String tmpGuest = "/tmp/" + tmpHost.getName();
        if (seq % 50 == 0) {
            sweepStaleReplies(false);
        }
        writeLEInt(output, MAGIC_RSP);
        writeLEInt(output, result.getExitCode());
        writeLEString(output, tmpGuest);
        output.flush();
        return tmpGuest;
    }

    private final int readLEInt(DataInputStream $this$readLEInt) throws IOException {
        byte[] buf = new byte[4];
        $this$readLEInt.readFully(buf);
        return ByteBuffer.wrap(buf).order(ByteOrder.LITTLE_ENDIAN).getInt();
    }

    private final String readLEString(DataInputStream $this$readLEString) throws IOException {
        int len = readLEInt($this$readLEString);
        if (len < 0 || len > 1048576) {
            throw new IllegalStateException("bad string len " + len);
        }
        if (len == 0) {
            return "";
        }
        byte[] buf = new byte[len];
        $this$readLEString.readFully(buf);
        return new String(buf, Charsets.UTF_8);
    }

    private final void writeLEInt(DataOutputStream $this$writeLEInt, int v) {
        byte[] buf = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(v).array();
        $this$writeLEInt.write(buf);
    }

    private final void writeLEString(DataOutputStream $this$writeLEString, String s) {
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        writeLEInt($this$writeLEString, bytes.length);
        if (!(bytes.length == 0)) {
            $this$writeLEString.write(bytes);
        }
    }
}
