package com.openminis.app.diagnostics;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Debug;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.util.Printer;
import android.view.Display;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.autofill.HintConstants;
import androidx.core.content.ContextCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.AppBuildInfo;
import com.openminis.app.BuildConfig;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.sandbox.NativeOffloadServer;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import okhttp3.internal.connection.RealConnection;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: JankDiag.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000Õ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\b\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t*\u0003djs\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u008e\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u0014J\u0006\u0010G\u001a\u00020EJ\u0010\u0010H\u001a\u00020E2\b\u0010I\u001a\u0004\u0018\u00010\u0005J\u000e\u0010J\u001a\u00020E2\u0006\u0010K\u001a\u00020\u0005J\u000e\u0010L\u001a\u00020E2\u0006\u0010K\u001a\u00020\u0005J\b\u0010M\u001a\u00020EH\u0002J\u000e\u0010N\u001a\u00020E2\u0006\u0010O\u001a\u00020\u0016J\u000e\u0010P\u001a\u00020E2\u0006\u0010Q\u001a\u00020\tJ\u0006\u0010R\u001a\u00020EJ\u0006\u0010S\u001a\u00020EJ\u0016\u0010T\u001a\u00020E2\u0006\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020WJ\u000e\u0010X\u001a\u00020E2\u0006\u0010Y\u001a\u00020\u0005J\u0016\u0010Z\u001a\u00020E2\u0006\u0010Y\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u0005J&\u0010\\\u001a\u00020E2\u0006\u0010Y\u001a\u00020\u00052\u0006\u0010]\u001a\u00020\t2\u0006\u0010^\u001a\u00020\t2\u0006\u0010_\u001a\u00020\u0007J\u0006\u0010`\u001a\u00020EJ\u0006\u0010a\u001a\u00020EJ\b\u0010b\u001a\u00020EH\u0002J(\u0010f\u001a\u00020E2\u0006\u0010g\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0016H\u0002J\u0010\u0010m\u001a\u00020E2\u0006\u0010n\u001a\u00020oH\u0002J\b\u0010q\u001a\u00020EH\u0002J\b\u0010u\u001a\u00020EH\u0002J\b\u0010|\u001a\u00020}H\u0002J\u001a\u0010~\u001a\u00020E2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\u0007\u0010\u0081\u0001\u001a\u00020}H\u0002J\t\u0010\u0082\u0001\u001a\u000208H\u0002J\u0012\u0010\u0083\u0001\u001a\u00020\u00072\u0007\u0010\u0084\u0001\u001a\u00020\u0005H\u0002J\f\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0002J\t\u0010\u0087\u0001\u001a\u00020\u0005H\u0002J\t\u0010\u0088\u0001\u001a\u00020EH\u0002J\u0012\u0010\u0089\u0001\u001a\u00020E2\u0007\u0010\u008a\u0001\u001a\u00020\u0005H\u0002J\u0012\u0010\u008b\u0001\u001a\u00020E2\u0007\u0010\u008a\u0001\u001a\u00020\u0005H\u0002J\t\u0010\u008c\u0001\u001a\u00020EH\u0002J\t\u0010\u008d\u0001\u001a\u00020EH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R*\u00103\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000504j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005`5X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010A\u001a\u001e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020C04j\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020C`5X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u00020dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010eR\u0010\u0010i\u001a\u00020jX\u0082\u0004¢\u0006\u0004\n\u0002\u0010kR\u000e\u0010l\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010r\u001a\u00020sX\u0082\u0004¢\u0006\u0004\n\u0002\u0010tR\u000e\u0010v\u001a\u00020wX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020yX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010z\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010{\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008f\u0001"}, d2 = {"Lcom/openminis/app/diagnostics/JankDiag;", "", "<init>", "()V", "TAG", "", "WINDOW_MS", "", "HEARTBEAT_EVERY", "", "STALL_MS", "STACK_EVERY_MS", "TRANSITION_MS", "WATCH_MS", "BACKGROUND_RES_EVERY", "thread", "Landroid/os/HandlerThread;", "bg", "Landroid/os/Handler;", KnowledgeIndex.APP, "Landroid/app/Application;", "started", "", "screen", "routeLabel", "overlayLabel", "streaming", "resumed", "Ljava/util/concurrent/atomic/AtomicInteger;", "msgStartNs", "msgSeq", "Ljava/util/concurrent/atomic/AtomicLong;", "mainBusyNs", "longestMsgNs", "streamChunks", "streamPublishes", "streamChars", "newestRecomposes", "cancelStartNs", "window", "Lcom/openminis/app/diagnostics/JankFrameWindow;", "beat", "transition", "transitionLabel", "transitionEndsNs", "parse", "Lcom/openminis/app/diagnostics/JankMsSamples;", "windows", "windowHadStreaming", "lastStackAtNs", "sampledSeq", "sampledStacks", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "suppressedStalls", "lastGc", "", "lastCpuMs", "pendingCancel", "Lkotlin/Pair;", "displayChanges", "lastDisplayLine", "displayReportPending", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/openminis/app/diagnostics/JankDiag$OpenTimeline;", "frameListeners", "Landroid/view/Window;", "Landroid/view/Window$OnFrameMetricsAvailableListener;", RootControl.KEY_START, "", "application", "onLoggingStarted", "setScreen", "route", "enterScreen", "label", "leaveScreen", "applyScreen", "setStreaming", "active", "onStreamChunk", "totalChars", "onStreamPublish", "onNewestRowRecompose", "onStreamParse", "fragLen", "ms", "", "beginOpen", "sessionId", "openStage", "stage", "openStable", "messages", "rows", "prewarmMs", "onCancelStreamStart", "onCancelStreamEnd", "installLooperMonitor", "watchdog", "com/openminis/app/diagnostics/JankDiag$watchdog$1", "Lcom/openminis/app/diagnostics/JankDiag$watchdog$1;", "reportStall", "seq", "durationNs", "lifecycle", "com/openminis/app/diagnostics/JankDiag$lifecycle$1", "Lcom/openminis/app/diagnostics/JankDiag$lifecycle$1;", "stageBuf", "onFrame", "m", "Landroid/view/FrameMetrics;", "vsyncPeriodNs", "reportTransition", "tick", "com/openminis/app/diagnostics/JankDiag$tick$1", "Lcom/openminis/app/diagnostics/JankDiag$tick$1;", "summarize", "alertGate", "Lcom/openminis/app/diagnostics/ResourceWatermark$AlertGate;", "clock", "Ljava/text/SimpleDateFormat;", "lastBreakdown", "lastMapsBreakdown", "resources", "Lcom/openminis/app/diagnostics/ResourceWatermark$Sample;", "heartbeat", "log", "Lcom/openminis/app/logging/AppLogger$Stats;", "res", "gcStats", "stat", "key", "display", "Landroid/view/Display;", "currentRefresh", "banner", "reportDisplay", "why", "reportPower", "reportCompileState", "registerSystemListeners", "OpenTimeline", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JankDiag {
    private static final int BACKGROUND_RES_EVERY = 10;
    private static final int HEARTBEAT_EVERY = 6;
    private static final long STACK_EVERY_MS = 10000;
    private static final long STALL_MS = 100;
    private static final long TRANSITION_MS = 1500;
    private static final long WATCH_MS = 50;
    private static final long WINDOW_MS = 5000;
    private static Application app;
    private static final JankFrameWindow beat;
    private static Handler bg;
    private static volatile long cancelStartNs;
    private static int displayChanges;
    private static boolean displayReportPending;
    private static String lastBreakdown;
    private static long lastCpuMs;
    private static String lastMapsBreakdown;
    private static long lastStackAtNs;
    private static volatile long longestMsgNs;
    private static volatile long msgStartNs;
    private static volatile String overlayLabel;
    private static Pair<Long, Long> pendingCancel;
    private static volatile boolean started;
    private static volatile int streamChars;
    private static volatile boolean streaming;
    private static int suppressedStalls;
    private static final JankFrameWindow transition;
    private static long transitionEndsNs;
    private static String transitionLabel;
    private static final JankFrameWindow window;
    private static boolean windowHadStreaming;
    private static int windows;
    public static final JankDiag INSTANCE = new JankDiag();
    private static final String TAG = "JankDiag";
    private static final HandlerThread thread = new HandlerThread(TAG, 10);
    private static volatile String screen = RootControl.KEY_START;
    private static volatile String routeLabel = RootControl.KEY_START;
    private static final AtomicInteger resumed = new AtomicInteger(0);
    private static final AtomicLong msgSeq = new AtomicLong(0);
    private static final AtomicLong mainBusyNs = new AtomicLong(0);
    private static final AtomicInteger streamChunks = new AtomicInteger(0);
    private static final AtomicInteger streamPublishes = new AtomicInteger(0);
    private static final AtomicInteger newestRecomposes = new AtomicInteger(0);
    private static final JankMsSamples parse = new JankMsSamples(0, 1, null);
    private static long sampledSeq = -1;
    private static final HashMap<Long, String> sampledStacks = new HashMap<>();
    private static long[] lastGc = new long[4];
    private static String lastDisplayLine = "";
    private static final OpenTimeline open = new OpenTimeline();
    private static final HashMap<Window, Window.OnFrameMetricsAvailableListener> frameListeners = new HashMap<>();
    private static final JankDiag$watchdog$1 watchdog = new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$watchdog$1
        @Override // java.lang.Runnable
        public void run() {
            long start = JankDiag.msgStartNs;
            long now = System.nanoTime();
            long seq = JankDiag.msgSeq.get();
            Handler handler = null;
            if (start != 0 && now - start > 100000000 && seq != JankDiag.sampledSeq && now - JankDiag.lastStackAtNs > RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                JankDiag jankDiag = JankDiag.INSTANCE;
                JankDiag.sampledSeq = seq;
                JankDiag jankDiag2 = JankDiag.INSTANCE;
                JankDiag.lastStackAtNs = now;
                HashMap map = JankDiag.sampledStacks;
                Long lValueOf = Long.valueOf(seq);
                StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                map.put(lValueOf, JankDiagStatsKt.jankStackLine$default(stackTrace, 0, 2, null));
            }
            Handler handler2 = JankDiag.bg;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
            } else {
                handler = handler2;
            }
            handler.postDelayed(this, JankDiag.resumed.get() > 0 ? 50L : 1000L);
        }
    };
    private static final JankDiag$lifecycle$1 lifecycle = new JankDiag$lifecycle$1();
    private static final long[] stageBuf = new long[JankFrameWindow.Stage.getEntries().size()];
    private static volatile long vsyncPeriodNs = 16666666;
    private static final JankDiag$tick$1 tick = new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$tick$1
        @Override // java.lang.Runnable
        public void run() {
            try {
                JankDiag.INSTANCE.summarize();
            } catch (Throwable t) {
                AppLogger.INSTANCE.warning("JankDiag", "[JankDiag] summary failed: " + t.getMessage());
            }
            Handler handler = JankDiag.bg;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler = null;
            }
            handler.postDelayed(this, 5000L);
        }
    };
    private static final ResourceWatermark.AlertGate alertGate = new ResourceWatermark.AlertGate(0, 0, 0, 7, null);
    private static final SimpleDateFormat clock = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    public static final int $stable = 8;

    private JankDiag() {
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [com.openminis.app.diagnostics.JankDiag$watchdog$1] */
    /* JADX WARN: Type inference failed for: r0v26, types: [com.openminis.app.diagnostics.JankDiag$tick$1] */
    static {
        int i = 0;
        int i2 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        window = new JankFrameWindow(i, i2, defaultConstructorMarker);
        beat = new JankFrameWindow(i, i2, defaultConstructorMarker);
        transition = new JankFrameWindow(i, i2, defaultConstructorMarker);
    }

    public final void start(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (started) {
            return;
        }
        started = true;
        app = application;
        thread.start();
        bg = new Handler(thread.getLooper());
        installLooperMonitor();
        application.registerActivityLifecycleCallbacks(lifecycle);
        Handler handler = bg;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bg");
            handler = null;
        }
        handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                JankDiag.start$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0() {
        INSTANCE.banner();
        ResourceWatermark resourceWatermark = ResourceWatermark.INSTANCE;
        Application application = app;
        Handler handler = null;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            application = null;
        }
        File filesDir = application.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        ResourceWatermark.pruneWatermarks$default(resourceWatermark, filesDir, Process.myPid(), 0, 4, null);
        INSTANCE.registerSystemListeners();
        Handler handler2 = bg;
        if (handler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bg");
            handler2 = null;
        }
        handler2.postDelayed(tick, 5000L);
        Handler handler3 = bg;
        if (handler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bg");
        } else {
            handler = handler3;
        }
        handler.postDelayed(watchdog, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLoggingStarted$lambda$1() {
        INSTANCE.banner();
    }

    public final void onLoggingStarted() {
        if (started) {
            Handler handler = bg;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler = null;
            }
            handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    JankDiag.onLoggingStarted$lambda$1();
                }
            });
        }
    }

    public final void setScreen(String route) {
        routeLabel = JankDiagStatsKt.jankScreenLabel(route);
        applyScreen();
    }

    public final void enterScreen(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        overlayLabel = label;
        applyScreen();
    }

    public final void leaveScreen(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (Intrinsics.areEqual(overlayLabel, label)) {
            overlayLabel = null;
        }
        applyScreen();
    }

    private final void applyScreen() {
        final String label = overlayLabel;
        if (label == null) {
            label = routeLabel;
        }
        final String from = screen;
        if (Intrinsics.areEqual(label, from)) {
            return;
        }
        screen = label;
        if (started) {
            final long now = System.nanoTime();
            Handler handler = bg;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler = null;
            }
            handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    JankDiag.applyScreen$lambda$3(from, label, now);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyScreen$lambda$3(String $from, String $label, long $now) {
        AppLogger.INSTANCE.info(TAG, "[JankDiag] route " + $from + " -> " + $label + " streaming=" + streaming);
        transition.reset();
        transitionLabel = $from + "->" + $label;
        transitionEndsNs = 1500000000 + $now;
        Handler handler = bg;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bg");
            handler = null;
        }
        handler.postDelayed(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                JankDiag.applyScreen$lambda$3$lambda$2();
            }
        }, 1650L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyScreen$lambda$3$lambda$2() {
        INSTANCE.reportTransition();
    }

    public final void setStreaming(boolean active) {
        streaming = active;
    }

    public final void onStreamChunk(int totalChars) {
        streamChunks.incrementAndGet();
        streamChars = totalChars;
    }

    public final void onStreamPublish() {
        streamPublishes.incrementAndGet();
    }

    public final void onNewestRowRecompose() {
        newestRecomposes.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStreamParse$lambda$4(double $ms, int $fragLen) {
        parse.add($ms);
        streamChars = Math.max(streamChars, $fragLen);
    }

    public final void onStreamParse(final int fragLen, final double ms) {
        if (started) {
            Handler handler = bg;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler = null;
            }
            handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    JankDiag.onStreamParse$lambda$4(ms, fragLen);
                }
            });
        }
    }

    public final void beginOpen(final String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (started) {
            final long t = System.nanoTime();
            final long busy = mainBusyNs.get();
            longestMsgNs = 0L;
            Handler handler = bg;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler = null;
            }
            handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    JankDiag.beginOpen$lambda$5(sessionId, t, busy);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginOpen$lambda$5(String $sessionId, long $t, long $busy) {
        open.begin($sessionId, $t, $busy);
    }

    public final void openStage(final String sessionId, final String stage) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (started) {
            final long t = System.nanoTime();
            Handler handler = bg;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler = null;
            }
            handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    JankDiag.openStage$lambda$6(sessionId, stage, t);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openStage$lambda$6(String $sessionId, String $stage, long $t) {
        open.stage($sessionId, $stage, $t);
    }

    public final void openStable(final String sessionId, final int messages, final int rows, final long prewarmMs) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (started) {
            final long t = System.nanoTime();
            final long busy = mainBusyNs.get();
            final long longest = longestMsgNs;
            Handler handler = bg;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler = null;
            }
            handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    JankDiag.openStable$lambda$8(sessionId, t, busy, longest, messages, rows, prewarmMs);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openStable$lambda$8(String $sessionId, long $t, long $busy, long $longest, int $messages, int $rows, long $prewarmMs) {
        String it = open.stable($sessionId, $t, $busy, $longest, $messages, $rows, $prewarmMs);
        if (it != null) {
            AppLogger.INSTANCE.info(TAG, it);
        }
    }

    public final void onCancelStreamStart() {
        cancelStartNs = System.nanoTime();
    }

    public final void onCancelStreamEnd() {
        final long start = cancelStartNs;
        if (!started || start == 0) {
            return;
        }
        final long end = System.nanoTime();
        Handler handler = bg;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bg");
            handler = null;
        }
        handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                JankDiag.onCancelStreamEnd$lambda$9(start, end);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCancelStreamEnd$lambda$9(long $start, long $end) {
        pendingCancel = TuplesKt.to(Long.valueOf($start), Long.valueOf($end));
    }

    private final void installLooperMonitor() {
        Looper.getMainLooper().setMessageLogging(new Printer() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda6
            @Override // android.util.Printer
            public final void println(String str) {
                JankDiag.installLooperMonitor$lambda$11(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installLooperMonitor$lambda$11(String line) {
        Intrinsics.checkNotNull(line);
        Handler handler = null;
        if (!StringsKt.startsWith$default(line, ">>>>>", false, 2, (Object) null)) {
            if (StringsKt.startsWith$default(line, "<<<<<", false, 2, (Object) null)) {
                long start = msgStartNs;
                msgStartNs = 0L;
                if (start != 0) {
                    final long d = System.nanoTime() - start;
                    mainBusyNs.addAndGet(d);
                    if (d > longestMsgNs) {
                        longestMsgNs = d;
                    }
                    if (d > 100000000) {
                        final long seq = msgSeq.get();
                        final String label = screen;
                        final boolean s = streaming;
                        Handler handler2 = bg;
                        if (handler2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bg");
                        } else {
                            handler = handler2;
                        }
                        handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda4
                            @Override // java.lang.Runnable
                            public final void run() {
                                JankDiag.installLooperMonitor$lambda$11$lambda$10(seq, d, label, s);
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        msgSeq.incrementAndGet();
        msgStartNs = System.nanoTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installLooperMonitor$lambda$11$lambda$10(long $seq, long $d, String $label, boolean $s) {
        INSTANCE.reportStall($seq, $d, $label, $s);
    }

    private final void reportStall(long seq, long durationNs, String label, boolean streaming2) {
        String it;
        String stack = sampledStacks.remove(Long.valueOf(seq));
        if (stack == null && durationNs < 1000000000) {
            suppressedStalls++;
            return;
        }
        AppLogger appLogger = AppLogger.INSTANCE;
        long j = durationNs / ((long) DurationKt.NANOS_IN_MILLIS);
        if (stack == null || (it = " stack=" + stack) == null) {
            it = " stack=(not sampled)";
        }
        appLogger.info(TAG, "[JankDiag] mainStall ms=" + j + " screen=" + label + " streaming=" + streaming2 + it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFrame(FrameMetrics m) {
        if (m.getMetric(9) == 1) {
            return;
        }
        EnumEntries<JankFrameWindow.Stage> entries = JankFrameWindow.Stage.getEntries();
        stageBuf[entries.indexOf(JankFrameWindow.Stage.TOTAL)] = m.getMetric(8);
        stageBuf[entries.indexOf(JankFrameWindow.Stage.INPUT)] = m.getMetric(1);
        stageBuf[entries.indexOf(JankFrameWindow.Stage.ANIMATION)] = m.getMetric(2);
        stageBuf[entries.indexOf(JankFrameWindow.Stage.LAYOUT_MEASURE)] = m.getMetric(3);
        stageBuf[entries.indexOf(JankFrameWindow.Stage.DRAW)] = m.getMetric(4);
        stageBuf[entries.indexOf(JankFrameWindow.Stage.SYNC)] = m.getMetric(5);
        stageBuf[entries.indexOf(JankFrameWindow.Stage.COMMAND_ISSUE)] = m.getMetric(6);
        stageBuf[entries.indexOf(JankFrameWindow.Stage.SWAP)] = m.getMetric(7);
        stageBuf[entries.indexOf(JankFrameWindow.Stage.GPU)] = Build.VERSION.SDK_INT >= 31 ? m.getMetric(12) : 0L;
        long deadline = Build.VERSION.SDK_INT >= 31 ? m.getMetric(13) : vsyncPeriodNs;
        long vsync = m.getMetric(10);
        window.add(stageBuf, deadline, vsync);
        beat.add(stageBuf, deadline, vsync);
        if (transitionLabel != null) {
            if (1 <= vsync && vsync <= transitionEndsNs) {
                transition.add(stageBuf, deadline, vsync);
            }
        }
        if (streaming) {
            windowHadStreaming = true;
        }
        Pair<Long, Long> pair = pendingCancel;
        if (pair != null) {
            long start = pair.component1().longValue();
            long end = pair.component2().longValue();
            if (vsync >= start) {
                pendingCancel = null;
                long frameDone = stageBuf[0] + vsync;
                AppLogger appLogger = AppLogger.INSTANCE;
                long j = DurationKt.NANOS_IN_MILLIS;
                appLogger.info(TAG, "[JankDiag] stop cancelStreamMs=" + ((end - start) / j) + " tapToNextFrameMs=" + ((frameDone - start) / j) + " screen=" + screen);
            }
        }
    }

    private final void reportTransition() {
        String label = transitionLabel;
        if (label != null && System.nanoTime() >= transitionEndsNs) {
            if (transition.getSize() > 0) {
                AppLogger.INSTANCE.info(TAG, "[JankDiag] transition " + label + StringUtils.SPACE + transition.summary());
            }
            transitionLabel = null;
            transition.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to calculate best type for var: r2v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: double
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: double
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v2 ??, new type: double
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v2 ??, new type: double
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v3 ??, new type: double
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: double
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final void summarize() {
        /*
            Method dump skipped, instruction units count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.diagnostics.JankDiag.summarize():void");
    }

    private final ResourceWatermark.Sample resources() {
        Application application = null;
        ResourceWatermark.Sample s = ResourceWatermark.sample$default(ResourceWatermark.INSTANCE, null, 1, null);
        long now = System.currentTimeMillis();
        try {
            if (alertGate.shouldReport(s, now)) {
                try {
                    List names = ResourceWatermark.threadNames$default(ResourceWatermark.INSTANCE, null, 1, null);
                    String top = ResourceWatermark.breakdown$default(ResourceWatermark.INSTANCE, names, 0, 2, null);
                    String offload = NativeOffloadServer.INSTANCE.inFlightSummary();
                    lastBreakdown = clock.format(new Date(now)) + " listed=" + names.size() + StringUtils.SPACE + top + " offloadInFlight=" + offload;
                    AppLogger.INSTANCE.warning(TAG, "[JankDiag] threadsByName " + s.fields() + " listed=" + names.size() + " (alert at threads>400 or maps>30000) top=" + top + " offloadInFlight=" + offload);
                    if (s.getMaps() <= 30000) {
                        application = null;
                    } else {
                        application = null;
                        String maps = ResourceWatermark.mapsBreakdown$default(ResourceWatermark.INSTANCE, null, 0, 3, null);
                        lastMapsBreakdown = clock.format(new Date(now)) + StringUtils.SPACE + maps;
                        AppLogger.INSTANCE.warning(TAG, "[JankDiag] mapsByName " + s.fields() + " top=" + maps);
                    }
                } catch (Throwable th) {
                    t = th;
                    AppLogger.INSTANCE.warning(TAG, "[JankDiag] resource sample failed: " + t.getClass().getSimpleName());
                    return s;
                }
            }
            long uptimeS = (SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime()) / ((long) 1000);
            ResourceWatermark resourceWatermark = ResourceWatermark.INSTANCE;
            Application application2 = app;
            if (application2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            } else {
                application = application2;
            }
            File filesDir = application.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            int iMyPid = Process.myPid();
            String str = clock.format(new Date(now));
            String str2 = screen;
            boolean z = resumed.get() > 0;
            String strFields = s.fields();
            String str3 = lastBreakdown;
            if (str3 == null) {
                str3 = "(not taken: below threshold)";
            }
            String str4 = lastMapsBreakdown;
            try {
                resourceWatermark.writeWatermark(filesDir, iMyPid, "sampled=" + str + " uptimeS=" + uptimeS + " screen=" + str2 + " foreground=" + z + StringUtils.SPACE + strFields + "\nthreadsByName=" + str3 + "\nmapsByName=" + (str4 != null ? str4 : "(not taken: below threshold)") + StringUtils.LF);
            } catch (Throwable th2) {
                t = th2;
                AppLogger.INSTANCE.warning(TAG, "[JankDiag] resource sample failed: " + t.getClass().getSimpleName());
            }
        } catch (Throwable th3) {
            t = th3;
        }
        return s;
    }

    private final void heartbeat(AppLogger.Stats log, ResourceWatermark.Sample res) {
        long[] gc = gcStats();
        long[] d = new long[4];
        for (int i = 0; i < 4; i++) {
            d[i] = gc[i] - lastGc[i];
        }
        lastGc = gc;
        long cpu = Process.getElapsedCpuTime();
        long cpuDelta = cpu - lastCpuMs;
        lastCpuMs = cpu;
        Runtime rt = Runtime.getRuntime();
        long j = 1048576;
        long usedMb = (rt.totalMemory() - rt.freeMemory()) / j;
        Application application = app;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            application = null;
        }
        PowerManager pm = (PowerManager) application.getSystemService(PowerManager.class);
        int currentThermalStatus = -1;
        if (Build.VERSION.SDK_INT >= 29 && pm != null) {
            currentThermalStatus = pm.getCurrentThermalStatus();
        }
        int thermal = currentThermalStatus;
        AppLogger.INSTANCE.info(TAG, "[JankDiag] tick 30s screen=" + screen + StringUtils.SPACE + beat.summary() + " gc+=" + d[0] + " gcMs+=" + d[1] + " blockingGc+=" + d[2] + " blockingGcMs+=" + d[3] + " heapMB=" + usedMb + "/" + (rt.maxMemory() / j) + " cpuMs+=" + cpuDelta + StringUtils.SPACE + res.fields() + " stallsUnsampled=" + suppressedStalls + " thermal=" + thermal + " powerSave=" + (pm != null ? Boolean.valueOf(pm.isPowerSaveMode()) : null) + " refresh=" + currentRefresh());
        suppressedStalls = 0;
        beat.reset();
    }

    private final long[] gcStats() {
        return new long[]{stat("art.gc.gc-count"), stat("art.gc.gc-time"), stat("art.gc.blocking-gc-count"), stat("art.gc.blocking-gc-time")};
    }

    private final long stat(String key) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JankDiag jankDiag = this;
            String runtimeStat = Debug.getRuntimeStat(key);
            objM13175constructorimpl = Result.m13175constructorimpl(Long.valueOf(runtimeStat != null ? Long.parseLong(runtimeStat) : -1L));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1L;
        }
        return ((Number) objM13175constructorimpl).longValue();
    }

    private final Display display() {
        Application application = app;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            application = null;
        }
        DisplayManager displayManager = (DisplayManager) application.getSystemService(DisplayManager.class);
        if (displayManager != null) {
            return displayManager.getDisplay(0);
        }
        return null;
    }

    private final String currentRefresh() {
        Display it = display();
        if (it != null) {
            String str = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(it.getRefreshRate())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            if (str != null) {
                return str;
            }
        }
        return "?";
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    private final void banner() {
        Object objM13175constructorimpl;
        long longVersionCode;
        Long lValueOf;
        Object objM13175constructorimpl2;
        String soc;
        String installerPackageName;
        Application application = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            JankDiag jankDiag = this;
            Application application2 = app;
            if (application2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                application2 = null;
            }
            PackageManager packageManager = application2.getPackageManager();
            Application application3 = app;
            if (application3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                application3 = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(packageManager.getPackageInfo(application3.getPackageName(), 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        PackageInfo info = (PackageInfo) objM13175constructorimpl;
        if (Build.VERSION.SDK_INT >= 28) {
            if (info != null) {
                longVersionCode = info.getLongVersionCode();
                lValueOf = Long.valueOf(longVersionCode);
            } else {
                lValueOf = null;
            }
        } else if (info != null) {
            longVersionCode = info.versionCode;
            lValueOf = Long.valueOf(longVersionCode);
        } else {
            lValueOf = null;
        }
        Long code = lValueOf;
        Application application4 = app;
        if (application4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            application4 = null;
        }
        boolean debuggable = (application4.getApplicationInfo().flags & 2) != 0;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            JankDiag jankDiag2 = this;
            if (Build.VERSION.SDK_INT >= 30) {
                Application application5 = app;
                if (application5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                    application5 = null;
                }
                PackageManager packageManager2 = application5.getPackageManager();
                Application application6 = app;
                if (application6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                    application6 = null;
                }
                installerPackageName = packageManager2.getInstallSourceInfo(application6.getPackageName()).getInstallingPackageName();
            } else {
                Application application7 = app;
                if (application7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                    application7 = null;
                }
                PackageManager packageManager3 = application7.getPackageManager();
                Application application8 = app;
                if (application8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                    application8 = null;
                }
                installerPackageName = packageManager3.getInstallerPackageName(application8.getPackageName());
            }
            objM13175constructorimpl2 = Result.m13175constructorimpl(installerPackageName);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        String installer = (String) objM13175constructorimpl2;
        AppLogger appLogger = AppLogger.INSTANCE;
        AppBuildInfo appBuildInfo = AppBuildInfo.INSTANCE;
        Application application9 = app;
        if (application9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            application9 = null;
        }
        String strCommit = appBuildInfo.commit(application9);
        String str = info != null ? info.versionName : null;
        AppBuildInfo appBuildInfo2 = AppBuildInfo.INSTANCE;
        Application application10 = app;
        if (application10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
        } else {
            application = application10;
        }
        appLogger.info(TAG, "[JankDiag] build=" + strCommit + " version=" + str + "(" + code + ") built=" + appBuildInfo2.buildDate(application) + " debuggable=" + debuggable + " installer=" + installer);
        if (Build.VERSION.SDK_INT >= 31) {
            soc = Build.SOC_MANUFACTURER + "/" + Build.SOC_MODEL;
        } else {
            soc = Build.HARDWARE;
        }
        AppLogger.INSTANCE.info(TAG, "[JankDiag] device mfr=" + Build.MANUFACTURER + " model=" + Build.MODEL + " product=" + Build.PRODUCT + " soc=" + soc + " android=" + Build.VERSION.RELEASE + " sdk=" + Build.VERSION.SDK_INT + " rom=" + Build.DISPLAY + " cores=" + Runtime.getRuntime().availableProcessors());
        reportDisplay(RootControl.KEY_START);
        reportPower(RootControl.KEY_START);
        reportCompileState();
    }

    private final void reportDisplay(String why) {
        Display d = display();
        if (d == null) {
            return;
        }
        Display.Mode mode = d.getMode();
        vsyncPeriodNs = (long) (1.0E9d / ((double) d.getRefreshRate()));
        Display.Mode[] supportedModes = d.getSupportedModes();
        Intrinsics.checkNotNullExpressionValue(supportedModes, "getSupportedModes(...)");
        String supported = ArraysKt.joinToString$default(supportedModes, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JankDiag.reportDisplay$lambda$18((Display.Mode) obj);
            }
        }, 30, (Object) null);
        int modeId = mode.getModeId();
        int physicalWidth = mode.getPhysicalWidth();
        int physicalHeight = mode.getPhysicalHeight();
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(mode.getRefreshRate())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(d.getRefreshRate())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String line = "mode=" + modeId + ":" + physicalWidth + "x" + physicalHeight + "@" + str + " refresh=" + str2 + " supported=[" + supported + "]";
        if (Intrinsics.areEqual(why, RootControl.KEY_START) || !Intrinsics.areEqual(line, lastDisplayLine)) {
            lastDisplayLine = line;
            AppLogger.INSTANCE.info(TAG, "[JankDiag] display (" + why + ") " + line);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence reportDisplay$lambda$18(Display.Mode it) {
        int modeId = it.getModeId();
        int physicalWidth = it.getPhysicalWidth();
        int physicalHeight = it.getPhysicalHeight();
        String str = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(it.getRefreshRate())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return modeId + ":" + physicalWidth + "x" + physicalHeight + "@" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void reportPower(String why) {
        Object objM13175constructorimpl;
        Application application = app;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            application = null;
        }
        PowerManager pm = (PowerManager) application.getSystemService(PowerManager.class);
        if (pm == null) {
            return;
        }
        Application application2 = app;
        if (application2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            application2 = null;
        }
        BatteryManager battery = (BatteryManager) application2.getSystemService(BatteryManager.class);
        int level = battery != null ? battery.getIntProperty(4) : -1;
        Boolean charging = battery != null ? Boolean.valueOf(battery.isCharging()) : null;
        int thermal = Build.VERSION.SDK_INT >= 29 ? pm.getCurrentThermalStatus() : -1;
        Object obj = "?";
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Result.Companion companion = Result.INSTANCE;
                JankDiag jankDiag = this;
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(pm.getThermalHeadroom(10))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(str);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            obj = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? "?" : objM13175constructorimpl);
        }
        AppLogger.INSTANCE.info(TAG, "[JankDiag] power (" + why + ") saveMode=" + pm.isPowerSaveMode() + " battery=" + level + "% charging=" + charging + " thermal=" + thermal + " headroom10s=" + ((String) obj) + " sustainedPerfSupported=" + pm.isSustainedPerformanceModeSupported() + " idle=" + Boolean.valueOf(pm.isDeviceIdleMode()));
    }

    private final void reportCompileState() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JankDiag jankDiag = this;
            Application application = app;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                application = null;
            }
            ProfileVerifier.CompilationStatus status = ProfileVerifier.writeProfileVerification(application);
            Intrinsics.checkNotNullExpressionValue(status, "writeProfileVerification(...)");
            AppLogger.INSTANCE.info(TAG, "[JankDiag] art profileResult=" + (status.getProfileInstallResultCode() & 65535) + " profileError=" + (status.getProfileInstallResultCode() >> 16) + " compiledWithProfile=" + status.isCompiledWithProfile() + " profileEnqueued=" + status.hasProfileEnqueuedForCompilation());
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.info(TAG, "[JankDiag] art status unavailable: " + it.getClass().getSimpleName());
        }
    }

    private final void registerSystemListeners() {
        Handler handler;
        Unit unit;
        Application application = app;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            application = null;
        }
        DisplayManager displayManager = (DisplayManager) application.getSystemService(DisplayManager.class);
        if (displayManager != null) {
            DisplayManager.DisplayListener displayListener = new DisplayManager.DisplayListener() { // from class: com.openminis.app.diagnostics.JankDiag.registerSystemListeners.1
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayChanged(int displayId) {
                    if (displayId == 0) {
                        int i = JankDiag.displayChanges;
                        JankDiag jankDiag = JankDiag.INSTANCE;
                        JankDiag.displayChanges = i + 1;
                        JankDiag jankDiag2 = JankDiag.INSTANCE;
                        JankDiag.displayReportPending = true;
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayAdded(int displayId) {
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayRemoved(int displayId) {
                }
            };
            Handler handler2 = bg;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler2 = null;
            }
            displayManager.registerDisplayListener(displayListener, handler2);
        }
        Application application2 = app;
        if (application2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
            application2 = null;
        }
        PowerManager pm = (PowerManager) application2.getSystemService(PowerManager.class);
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                Result.Companion companion = Result.INSTANCE;
                JankDiag jankDiag = this;
                if (pm != null) {
                    Application application3 = app;
                    if (application3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                        application3 = null;
                    }
                    pm.addThermalStatusListener(application3.getMainExecutor(), new PowerManager.OnThermalStatusChangedListener() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda1
                        @Override // android.os.PowerManager.OnThermalStatusChangedListener
                        public final void onThermalStatusChanged(int i) {
                            JankDiag.registerSystemListeners$lambda$24$lambda$23(i);
                        }
                    });
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m13175constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            final JankDiag $this$registerSystemListeners_u24lambda_u2425 = this;
            Application application4 = app;
            if (application4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(KnowledgeIndex.APP);
                application4 = null;
            }
            Application application5 = application4;
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.openminis.app.diagnostics.JankDiag$registerSystemListeners$3$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    this.$this_runCatching.reportPower("changed");
                }
            };
            IntentFilter intentFilter = new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED");
            Handler handler3 = bg;
            if (handler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler = null;
            } else {
                handler = handler3;
            }
            Result.m13175constructorimpl(ContextCompat.registerReceiver(application5, broadcastReceiver, intentFilter, null, handler, 4));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerSystemListeners$lambda$24$lambda$23(final int status) {
        Handler handler = bg;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bg");
            handler = null;
        }
        handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                JankDiag.registerSystemListeners$lambda$24$lambda$23$lambda$22(status);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerSystemListeners$lambda$24$lambda$23$lambda$22(int $status) {
        AppLogger.INSTANCE.info(TAG, "[JankDiag] thermal changed status=" + $status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JankDiag.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007J\u001e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007J@\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\nj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/diagnostics/JankDiag$OpenTimeline;", "", "<init>", "()V", "session", "", "clickNs", "", "busyAtClick", "stages", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "begin", "", "sessionId", "t", "busy", "stage", HintConstants.AUTOFILL_HINT_NAME, BuildConfig.UPDATE_CHANNEL, "longestNs", "messages", "", "rows", "prewarmMs", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class OpenTimeline {
        private long busyAtClick;
        private long clickNs;
        private String session;
        private final LinkedHashMap<String, Long> stages = new LinkedHashMap<>();

        public final void begin(String sessionId, long t, long busy) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.session = sessionId;
            this.clickNs = t;
            this.busyAtClick = busy;
            this.stages.clear();
        }

        public final void stage(String sessionId, String name, long t) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(name, "name");
            if (!Intrinsics.areEqual(this.session, sessionId)) {
                this.session = sessionId;
                this.clickNs = 0L;
                this.stages.clear();
            }
            this.stages.putIfAbsent(name, Long.valueOf(t));
        }

        public final String stable(String sessionId, long t, long busy, long longestNs, int messages, int rows, long prewarmMs) {
            final long base;
            String str;
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            if (!Intrinsics.areEqual(this.session, sessionId)) {
                return null;
            }
            if (this.clickNs != 0) {
                base = this.clickNs;
            } else {
                Collection<Long> collectionValues = this.stages.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Long l = (Long) CollectionsKt.firstOrNull(collectionValues);
                if (l == null) {
                    return null;
                }
                base = l.longValue();
            }
            Set<Map.Entry<String, Long>> setEntrySet = this.stages.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            String parts = CollectionsKt.joinToString$default(setEntrySet, StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.openminis.app.diagnostics.JankDiag$OpenTimeline$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JankDiag.OpenTimeline.stable$lambda$0(base, (Map.Entry) obj);
                }
            }, 30, null);
            String strTake = StringsKt.take(sessionId, 8);
            boolean z = this.clickNs != 0;
            long j = DurationKt.NANOS_IN_MILLIS;
            long j2 = (t - base) / j;
            if (this.clickNs != 0) {
                str = "mainBusyMs=" + ((busy - this.busyAtClick) / j) + StringUtils.SPACE;
            } else {
                str = "";
            }
            String line = "[JankDiag] open session=" + strTake + " click=" + z + " msgs=" + messages + " rows=" + rows + " prewarmMs=" + prewarmMs + StringUtils.SPACE + parts + " stable=+" + j2 + StringUtils.SPACE + str + "longestMainMsgMs=" + (longestNs / j);
            this.session = null;
            return line;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence stable$lambda$0(long $base, Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "<destruct>");
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            String k = (String) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            Long v = (Long) value;
            return k + "=+" + ((v.longValue() - $base) / ((long) DurationKt.NANOS_IN_MILLIS));
        }
    }
}
