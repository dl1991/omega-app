package com.openminis.app.diagnostics;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.data.model.VoiceRole;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: HangDetector.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0000¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0000¢\u0006\u0004\b&\u0010'J;\u00106\u001a\u0004\u0018\u00010\u00052\u0006\u00107\u001a\u00020\u00072\u0006\u00104\u001a\u0002052\f\u00108\u001a\b\u0012\u0004\u0012\u000205092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020509H\u0000¢\u0006\u0002\b;J-\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u000205H\u0000¢\u0006\u0002\bBJ\b\u00108\u001a\u000205H\u0002J\b\u0010C\u001a\u00020\u001cH\u0002J\u000e\u0010D\u001a\u00020\u001c2\u0006\u0010E\u001a\u000203J\u0006\u0010F\u001a\u00020\u001cJ\u000e\u0010G\u001a\u0002052\u0006\u0010E\u001a\u000203J\u000e\u0010H\u001a\u00020\u001c2\u0006\u0010E\u001a\u000203J\u000e\u0010I\u001a\u00020\u000b2\u0006\u0010E\u001a\u000203J\b\u0010J\u001a\u00020\u001cH\u0002J\b\u0010K\u001a\u00020\u001cH\u0002J \u0010L\u001a\u00020\u001c2\u0006\u0010M\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u000bH\u0002J\u0010\u0010P\u001a\u00020\u001c2\u0006\u0010N\u001a\u00020\u0007H\u0002J\u0013\u0010Q\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0002\u0010RJ\u001d\u0010S\u001a\u0002052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0000¢\u0006\u0004\bT\u0010UJ\b\u0010V\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/openminis/app/diagnostics/HangDetector;", "", "<init>", "()V", "TAG", "", "HEARTBEAT_INTERVAL_MS", "", "HANG_THRESHOLD_MS", "MID_HANG_RESAMPLE_MS", "HANG_LIMIT_FOR_BREAKER", "", "MAX_PLAUSIBLE_GAP_MS", "PEER_THREAD_LIMIT", "PEER_STACK_DEPTH", "RESET_AFTER_QUIET_MS", "PREFS_NAME", "KEY_HANG_COUNT", "KEY_LAST_HANG_AT", "STALL_LOG_DIR", "STALL_LOG_PREFIX", "STALL_STACK_DEPTH", "APP_FRAME_PREFIX", "value", "currentScreen", "getCurrentScreen", "()Ljava/lang/String;", "noteScreen", "", "route", "firstAppFrame", "stack", "", "Ljava/lang/StackTraceElement;", "firstAppFrame$app_githubDebug", "([Ljava/lang/StackTraceElement;)Ljava/lang/String;", "attributionFields", "screen", "attributionFields$app_githubDebug", "(Ljava/lang/String;[Ljava/lang/StackTraceElement;)Ljava/lang/String;", "DATE_FORMAT", "Ljava/text/SimpleDateFormat;", "TIMESTAMP_FORMAT", "mainHandler", "Landroid/os/Handler;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lastHeartbeatAt", "Ljava/util/concurrent/atomic/AtomicLong;", "lastLogAt", "appContext", "Landroid/content/Context;", "backgrounded", "", "notAHangReason", "sinceMs", "visibleNow", "Lkotlin/Function0;", "mainIdle", "notAHangReason$app_githubDebug", "WATCHDOG_SUSPENDED_MS", "judgedGapMs", MainScreenWatch.KEY_NOW, "lastHeartbeat", "resumedAt", "hangActive", "judgedGapMs$app_githubDebug", "observeProcessLifecycle", RootControl.KEY_START, "context", "markHealthyTick", "shouldForceHomeOnLaunch", "resetHangCount", "currentHangCount", "scheduleHeartbeat", "watchLoop", "writeStallSample", "label", "durationMs", "escalation", "recordHang", "mainThreadStack", "()[Ljava/lang/StackTraceElement;", "isIdleMainStack", "isIdleMainStack$app_githubDebug", "([Ljava/lang/StackTraceElement;)Z", "writePeerThreads", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HangDetector {
    public static final String APP_FRAME_PREFIX = "com.openminis.app.";
    private static final int HANG_LIMIT_FOR_BREAKER = 3;
    private static final long HANG_THRESHOLD_MS = 3000;
    private static final long HEARTBEAT_INTERVAL_MS = 1000;
    private static final String KEY_HANG_COUNT = "hang_count";
    private static final String KEY_LAST_HANG_AT = "last_hang_at_ms";
    private static final long MAX_PLAUSIBLE_GAP_MS = 300000;
    private static final long MID_HANG_RESAMPLE_MS = 3000;
    private static final int PEER_STACK_DEPTH = 30;
    private static final int PEER_THREAD_LIMIT = 16;
    private static final String PREFS_NAME = "hang_detector_prefs";
    private static final long RESET_AFTER_QUIET_MS = 10000;
    private static final String STALL_LOG_DIR = "logs";
    private static final String STALL_LOG_PREFIX = "stall-";
    public static final int STALL_STACK_DEPTH = 120;
    private static final String TAG = "HangDetector";
    public static final long WATCHDOG_SUSPENDED_MS = 5000;
    private static Context appContext;
    private static volatile boolean backgrounded;
    public static final HangDetector INSTANCE = new HangDetector();
    private static volatile String currentScreen = "unknown";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private static final SimpleDateFormat TIMESTAMP_FORMAT = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    private static final AtomicBoolean started = new AtomicBoolean(false);
    private static final AtomicLong lastHeartbeatAt = new AtomicLong(0);
    private static final AtomicLong lastLogAt = new AtomicLong(0);
    public static final int $stable = 8;

    private HangDetector() {
    }

    public final String getCurrentScreen() {
        return currentScreen;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    public final void noteScreen(String route) {
        String str;
        if (route == null) {
            str = "unknown";
        } else {
            str = !StringsKt.isBlank(route) ? route : null;
            if (str == null) {
                str = "unknown";
            }
        }
        currentScreen = str;
    }

    public final String firstAppFrame$app_githubDebug(StackTraceElement[] stack) {
        StackTraceElement stackTraceElement;
        Intrinsics.checkNotNullParameter(stack, "stack");
        int length = stack.length;
        int i = 0;
        while (true) {
            if (i < length) {
                stackTraceElement = stack[i];
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                if (StringsKt.startsWith$default(className, APP_FRAME_PREFIX, false, 2, (Object) null)) {
                    break;
                }
                i++;
            } else {
                stackTraceElement = null;
                break;
            }
        }
        if (stackTraceElement == null) {
            return null;
        }
        StackTraceElement frame = stackTraceElement;
        String className2 = frame.getClassName();
        Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
        return StringsKt.removePrefix(className2, (CharSequence) APP_FRAME_PREFIX) + "." + frame.getMethodName() + ":" + frame.getLineNumber();
    }

    public final String attributionFields$app_githubDebug(String screen, StackTraceElement[] stack) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(stack, "stack");
        String strFirstAppFrame$app_githubDebug = firstAppFrame$app_githubDebug(stack);
        if (strFirstAppFrame$app_githubDebug == null) {
            strFirstAppFrame$app_githubDebug = VoiceRole.NONE;
        }
        return " screen=" + screen + " appFrame=" + strFirstAppFrame$app_githubDebug;
    }

    public final String notAHangReason$app_githubDebug(long sinceMs, boolean backgrounded2, Function0<Boolean> visibleNow, Function0<Boolean> mainIdle) {
        Intrinsics.checkNotNullParameter(visibleNow, "visibleNow");
        Intrinsics.checkNotNullParameter(mainIdle, "mainIdle");
        if (backgrounded2 && !visibleNow.invoke().booleanValue()) {
            return "app in the background (not visible)";
        }
        if (sinceMs > 300000) {
            return "gap beyond 300000ms (process frozen/suspended)";
        }
        if (mainIdle.invoke().booleanValue()) {
            return "main thread idle in the looper";
        }
        return null;
    }

    public final long judgedGapMs$app_githubDebug(long now, long lastHeartbeat, long resumedAt, boolean hangActive) {
        return hangActive ? now - lastHeartbeat : now - Math.max(lastHeartbeat, resumedAt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean visibleNow() {
        try {
            ActivityManager.RunningAppProcessInfo info = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(info);
            return info.importance == 100 || info.importance == 200;
        } catch (Throwable th) {
            return false;
        }
    }

    private final void observeProcessLifecycle() {
        mainHandler.post(new Runnable() { // from class: com.openminis.app.diagnostics.HangDetector$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                HangDetector.observeProcessLifecycle$lambda$5();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeProcessLifecycle$lambda$5() {
        Object objM13175constructorimpl;
        final HangDetector $this$observeProcessLifecycle_u24lambda_u245_u24lambda_u243 = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            Lifecycle lifecycle = ProcessLifecycleOwner.INSTANCE.get().getLifecycle();
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.openminis.app.diagnostics.HangDetector$$ExternalSyntheticLambda3
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    HangDetector.observeProcessLifecycle$lambda$5$lambda$3$lambda$2(this.f$0, lifecycleOwner, event);
                }
            });
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            System.out.println((Object) ("[T-HANG-DIAG] HangDetector lifecycle observer failed: " + it.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeProcessLifecycle$lambda$5$lambda$3$lambda$2(HangDetector $this_runCatching, LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "<unused var>");
        boolean fg = source.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED);
        if (fg && backgrounded) {
            lastHeartbeatAt.set(SystemClock.uptimeMillis());
        }
        if (backgrounded == (!fg)) {
            return;
        }
        backgrounded = !fg;
        System.out.println((Object) ("[T-HANG-DIAG] HangDetector " + (fg ? "foreground - watching" : "background - gaps not counted")));
    }

    public final void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (started.compareAndSet(false, true)) {
            appContext = context.getApplicationContext();
            lastHeartbeatAt.set(SystemClock.uptimeMillis());
            scheduleHeartbeat();
            observeProcessLifecycle();
            ThreadsKt.thread((21 & 1) != 0, (21 & 2) != 0 ? false : false, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "HangDetector-watch", (21 & 16) != 0 ? -1 : 0, new Function0() { // from class: com.openminis.app.diagnostics.HangDetector$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HangDetector.start$lambda$6();
                }
            });
            System.out.println((Object) "[T-HANG-DIAG] HangDetector started: threshold=3000ms interval=1000ms limit=3");
            Log.i(TAG, "[T-HANG-DIAG] HangDetector started: threshold=3000ms interval=1000ms limit=3");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$6() {
        INSTANCE.watchLoop();
        return Unit.INSTANCE;
    }

    public final void markHealthyTick() {
        Context ctx = appContext;
        if (ctx == null) {
            return;
        }
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS_NAME, 0);
        if (prefs.getInt(KEY_HANG_COUNT, 0) == 0) {
            return;
        }
        long lastHangAt = prefs.getLong(KEY_LAST_HANG_AT, 0L);
        if (lastHangAt <= 0 || System.currentTimeMillis() - lastHangAt >= 10000) {
            prefs.edit().putInt(KEY_HANG_COUNT, 0).putLong(KEY_LAST_HANG_AT, 0L).apply();
            Log.i(TAG, "hang count reset after quiet period");
        }
    }

    public final boolean shouldForceHomeOnLaunch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        return prefs.getInt(KEY_HANG_COUNT, 0) >= 3;
    }

    public final void resetHangCount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putInt(KEY_HANG_COUNT, 0).putLong(KEY_LAST_HANG_AT, 0L).apply();
    }

    public final int currentHangCount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS_NAME, 0).getInt(KEY_HANG_COUNT, 0);
    }

    private final void scheduleHeartbeat() {
        mainHandler.postDelayed(new Runnable() { // from class: com.openminis.app.diagnostics.HangDetector$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                HangDetector.scheduleHeartbeat$lambda$7();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleHeartbeat$lambda$7() {
        lastHeartbeatAt.set(SystemClock.uptimeMillis());
        INSTANCE.scheduleHeartbeat();
    }

    private final void watchLoop() {
        System.out.println((Object) "[T-HANG-DIAG] HangDetector watchLoop entered");
        long lastTickAt = SystemClock.uptimeMillis();
        long episodePeakSinceMs = 0;
        boolean skipLogged = false;
        boolean hangActive = false;
        long tickGap = 0;
        int escalation = 0;
        long ticks = 0;
        long lastTickAt2 = lastTickAt;
        long resumedAt = 0;
        while (true) {
            try {
                Thread.sleep(500L);
                long ticks2 = 1 + tickGap;
                boolean bg = backgrounded;
                long now = SystemClock.uptimeMillis();
                long lastSampleAt = ticks;
                long lastSampleAt2 = now - lastTickAt2;
                lastTickAt2 = now;
                if (lastSampleAt2 <= 5000) {
                    resumedAt = resumedAt;
                } else {
                    System.out.println((Object) ("[T-HANG-DIAG] HangDetector watchdog was suspended " + lastSampleAt2 + "ms (process frozen) - that time is not a hang"));
                    resumedAt = now;
                }
                tickGap = ticks2;
                long since = judgedGapMs$app_githubDebug(now, lastHeartbeatAt.get(), resumedAt, hangActive);
                if (tickGap % 30 == 0) {
                    System.out.println((Object) ("[T-HANG-DIAG] HangDetector tick=" + tickGap + " sinceHeartbeat=" + since + "ms"));
                }
                if (since < 3000) {
                    skipLogged = false;
                    if (hangActive) {
                        writeStallSample("post-recovery", episodePeakSinceMs, escalation);
                        System.out.println((Object) ("[T-HANG-DIAG] hang episode ENDED peak=" + episodePeakSinceMs + "ms midHangSamples=" + (escalation + 1)));
                        hangActive = false;
                    }
                    ticks = lastSampleAt;
                } else if (hangActive) {
                    episodePeakSinceMs = Math.max(episodePeakSinceMs, since);
                    if (now - lastSampleAt >= 3000) {
                        escalation++;
                        writeStallSample("mid-hang", since, escalation);
                        ticks = now;
                    } else {
                        ticks = lastSampleAt;
                    }
                } else {
                    String notAHang = notAHangReason$app_githubDebug(since, bg, new HangDetector$watchLoop$notAHang$1(this), new Function0() { // from class: com.openminis.app.diagnostics.HangDetector$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(HangDetector.watchLoop$lambda$8());
                        }
                    });
                    if (notAHang != null) {
                        if (!skipLogged) {
                            System.out.println((Object) ("[T-HANG-DIAG] heartbeat gap " + since + "ms NOT counted: " + notAHang));
                            skipLogged = true;
                        }
                        ticks = lastSampleAt;
                    } else {
                        hangActive = true;
                        escalation = 0;
                        episodePeakSinceMs = since;
                        lastLogAt.set(now);
                        recordHang(since);
                        ticks = now;
                    }
                }
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean watchLoop$lambda$8() {
        return INSTANCE.isIdleMainStack$app_githubDebug(INSTANCE.mainThreadStack());
    }

    private final void writeStallSample(String label, long durationMs, int escalation) {
        StackTraceElement[] stackTrace;
        Throwable th;
        Context ctx = appContext;
        if (ctx == null) {
            return;
        }
        try {
            stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        } catch (Throwable th2) {
            stackTrace = new StackTraceElement[0];
        }
        StackTraceElement[] mainStack = stackTrace;
        String ts = TIMESTAMP_FORMAT.format(new Date());
        String date = DATE_FORMAT.format(new Date());
        StringBuilder builder = new StringBuilder();
        builder.append("===== HANG @ " + ts + " (duration ~" + durationMs + "ms) sample=" + label + " escalation=" + escalation + " =====\n");
        builder.append("thread: main screen=" + currentScreen + StringUtils.LF);
        Intrinsics.checkNotNull(mainStack);
        for (StackTraceElement frame : ArraysKt.take(mainStack, 120)) {
            builder.append("  at " + frame + StringUtils.LF);
        }
        builder.append(StringUtils.LF);
        String top5 = CollectionsKt.joinToString$default(ArraysKt.take(mainStack, 5), " <- ", null, null, 0, null, new Function1() { // from class: com.openminis.app.diagnostics.HangDetector$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HangDetector.writeStallSample$lambda$9((StackTraceElement) obj);
            }
        }, 30, null);
        String renderFields = ContentDiag.INSTANCE.currentRenderLogFields();
        String attribution = attributionFields$app_githubDebug(currentScreen, mainStack);
        System.out.println((Object) ("[T-HANG-DIAG][JankDiag] sample=" + label + " escalation=" + escalation + " duration=" + durationMs + "ms top5: " + top5 + renderFields + attribution));
        try {
            File it = new File(ctx.getFilesDir(), "logs");
            it.mkdirs();
            File file = new File(it, STALL_LOG_PREFIX + date + ".log");
            FileWriter it2 = new FileWriter(file, true);
            try {
                try {
                    it2.write(builder.toString());
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(it2, null);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(it2, th);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable t) {
            String msg = "[T-HANG-DIAG] FAILED to write stall log: " + t.getClass().getSimpleName() + ": " + t.getMessage();
            System.out.println((Object) msg);
            Log.w(TAG, msg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence writeStallSample$lambda$9(StackTraceElement it) {
        String className = it.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        return StringsKt.substringAfterLast$default(className, '.', (String) null, 2, (Object) null) + "." + it.getMethodName() + ":" + it.getLineNumber();
    }

    private final void recordHang(long durationMs) {
        Context ctx = appContext;
        if (ctx == null) {
            return;
        }
        writeStallSample("mid-hang", durationMs, 0);
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS_NAME, 0);
        int newCount = prefs.getInt(KEY_HANG_COUNT, 0) + 1;
        prefs.edit().putInt(KEY_HANG_COUNT, newCount).putLong(KEY_LAST_HANG_AT, System.currentTimeMillis()).apply();
        writePeerThreads();
        String tail = "hang detected duration=" + durationMs + "ms count=" + newCount + " launchBreaker=" + (newCount >= 3);
        System.out.println((Object) ("[T-HANG-DIAG] " + tail));
        Log.w(TAG, tail);
    }

    private final StackTraceElement[] mainThreadStack() {
        try {
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            Intrinsics.checkNotNull(stackTrace);
            return stackTrace;
        } catch (Throwable th) {
            return new StackTraceElement[0];
        }
    }

    public final boolean isIdleMainStack$app_githubDebug(StackTraceElement[] stack) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        StackTraceElement top = (StackTraceElement) ArraysKt.firstOrNull(stack);
        return top != null && Intrinsics.areEqual(top.getClassName(), "android.os.MessageQueue") && Intrinsics.areEqual(top.getMethodName(), "nativePollOnce");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    private final void writePeerThreads() {
        Iterable $this$filter$iv;
        Thread main;
        int $i$f$filter;
        Iterable $this$filterTo$iv$iv;
        int $i$f$filterTo;
        int $i$f$filterTo2;
        int i;
        boolean z;
        Context ctx = appContext;
        if (ctx == null) {
            return;
        }
        try {
            Thread thread = Looper.getMainLooper().getThread();
            Intrinsics.checkNotNullExpressionValue(thread, "getThread(...)");
            Thread main2 = thread;
            Iterable $this$filter$iv2 = Thread.getAllStackTraces().entrySet();
            int $i$f$filter2 = 0;
            Collection destination$iv$iv = new ArrayList();
            Iterable $this$filterTo$iv$iv2 = $this$filter$iv2;
            int $i$f$filterTo3 = 0;
            for (Object element$iv$iv : $this$filterTo$iv$iv2) {
                Map.Entry entry = (Map.Entry) element$iv$iv;
                Thread t = (Thread) entry.getKey();
                StackTraceElement[] st = (StackTraceElement[]) entry.getValue();
                if (t != main2) {
                    Intrinsics.checkNotNull(st);
                    if (st.length == 0) {
                        $this$filter$iv = $this$filter$iv2;
                        main = main2;
                        $i$f$filter = $i$f$filter2;
                        $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                        $i$f$filterTo = $i$f$filterTo3;
                        $i$f$filterTo2 = 0;
                    } else {
                        if (t.getState() != Thread.State.BLOCKED) {
                            int length = st.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    $this$filter$iv = $this$filter$iv2;
                                    main = main2;
                                    $i$f$filter = $i$f$filter2;
                                    $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                                    $i$f$filterTo = $i$f$filterTo3;
                                    $i$f$filterTo2 = 0;
                                    z = false;
                                    break;
                                }
                                $this$filter$iv = $this$filter$iv2;
                                String className = st[i2].getClassName();
                                main = main2;
                                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                                $i$f$filter = $i$f$filter2;
                                $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                                $i$f$filterTo = $i$f$filterTo3;
                                $i$f$filterTo2 = 0;
                                if (StringsKt.startsWith$default(className, APP_FRAME_PREFIX, false, 2, (Object) null)) {
                                    z = true;
                                    break;
                                }
                                i2++;
                                $i$f$filterTo3 = $i$f$filterTo;
                                $this$filter$iv2 = $this$filter$iv;
                                main2 = main;
                                $i$f$filter2 = $i$f$filter;
                                $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                            }
                            if (z) {
                            }
                        } else {
                            $this$filter$iv = $this$filter$iv2;
                            main = main2;
                            $i$f$filter = $i$f$filter2;
                            $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                            $i$f$filterTo = $i$f$filterTo3;
                        }
                        i = 1;
                    }
                    i = $i$f$filterTo2;
                } else {
                    $this$filter$iv = $this$filter$iv2;
                    main = main2;
                    $i$f$filter = $i$f$filter2;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                    $i$f$filterTo = $i$f$filterTo3;
                    $i$f$filterTo2 = 0;
                    i = $i$f$filterTo2;
                }
                if (i != 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $i$f$filterTo3 = $i$f$filterTo;
                $this$filter$iv2 = $this$filter$iv;
                main2 = main;
                $i$f$filter2 = $i$f$filter;
                $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
            }
            Iterable $this$sortedBy$iv = (List) destination$iv$iv;
            List<Map.Entry> peers = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.diagnostics.HangDetector$writePeerThreads$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    Thread t4 = (Thread) ((Map.Entry) t2).getKey();
                    Integer numValueOf = Integer.valueOf(t4.getState() == Thread.State.BLOCKED ? 0 : 1);
                    Thread t5 = (Thread) ((Map.Entry) t3).getKey();
                    return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(t5.getState() != Thread.State.BLOCKED ? 1 : 0));
                }
            }), 16);
            StringBuilder b = new StringBuilder("---- other app threads (" + peers.size() + ") ----\n");
            for (Map.Entry entry2 : peers) {
                Thread t2 = (Thread) entry2.getKey();
                StackTraceElement[] st2 = (StackTraceElement[]) entry2.getValue();
                b.append("thread: " + t2.getName() + " state=" + t2.getState() + StringUtils.LF);
                Intrinsics.checkNotNull(st2);
                for (StackTraceElement frame : ArraysKt.take(st2, 30)) {
                    b.append("  at " + frame + StringUtils.LF);
                }
            }
            b.append(StringUtils.LF);
            File it = new File(ctx.getFilesDir(), "logs");
            it.mkdirs();
            FileWriter it2 = new FileWriter(new File(it, STALL_LOG_PREFIX + DATE_FORMAT.format(new Date()) + ".log"), true);
            try {
                it2.write(b.toString());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(it2, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(it2, th);
                    throw th2;
                }
            }
        } catch (Throwable t3) {
            System.out.println((Object) ("[T-HANG-DIAG] peer thread dump failed: " + t3.getClass().getSimpleName() + ": " + t3.getMessage()));
        }
    }
}
