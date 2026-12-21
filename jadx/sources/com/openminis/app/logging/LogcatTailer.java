package com.openminis.app.logging;

import android.os.Process;
import android.util.Log;
import com.mibot.cap.phone.setup.RootControl;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LogcatTailer.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/logging/LogcatTailer;", "", "minPriority", "", "sink", "Lkotlin/Function1;", "", "", "<init>", "(CLkotlin/jvm/functions/Function1;)V", "process", "Ljava/lang/Process;", "thread", "Ljava/lang/Thread;", "stopping", "", RootControl.KEY_START, "stop", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LogcatTailer {
    public static final int $stable = 8;
    private final char minPriority;
    private Process process;
    private final Function1<String, Unit> sink;
    private volatile boolean stopping;
    private Thread thread;

    /* JADX WARN: Multi-variable type inference failed */
    public LogcatTailer(char minPriority, Function1<? super String, Unit> sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.minPriority = minPriority;
        this.sink = sink;
    }

    public /* synthetic */ LogcatTailer(char c, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 'V' : c, function1);
    }

    public final synchronized void start() {
        if (this.process != null) {
            return;
        }
        this.stopping = false;
        try {
            String pid = String.valueOf(Process.myPid());
            ProcessBuilder pb = new ProcessBuilder("logcat", "-v", "time", "-T", "1", "--pid=" + pid, "View:S", "ViewRootImpl:S", "BLASTBufferQueue_Java:S", "*:" + this.minPriority).redirectErrorStream(true);
            Process p = pb.start();
            this.process = p;
            final BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream(), Charsets.UTF_8));
            Thread $this$start_u24lambda_u242 = new Thread(new Runnable() { // from class: com.openminis.app.logging.LogcatTailer$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LogcatTailer.start$lambda$1(reader, this);
                }
            }, "LogcatTailer");
            $this$start_u24lambda_u242.setDaemon(true);
            $this$start_u24lambda_u242.start();
            this.thread = $this$start_u24lambda_u242;
        } catch (Exception e) {
            Log.w("LogcatTailer", "Failed to spawn logcat: " + e.getMessage());
            this.process = null;
            this.thread = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1(BufferedReader $reader, LogcatTailer this$0) {
        while (true) {
            try {
                String it = $reader.readLine();
                if (it == null || this$0.stopping) {
                    break;
                } else if (it != null && !StringsKt.startsWith$default(it, "---------", false, 2, (Object) null)) {
                    this$0.sink.invoke(it);
                }
            } catch (Throwable th) {
                try {
                    $reader.close();
                    return;
                } catch (Throwable th2) {
                    return;
                }
            }
        }
        try {
            $reader.close();
        } catch (Throwable th3) {
        }
    }

    public final synchronized void stop() {
        this.stopping = true;
        try {
            Process process = this.process;
            if (process != null) {
                process.destroy();
            }
        } catch (Throwable th) {
        }
        this.process = null;
        this.thread = null;
    }
}
