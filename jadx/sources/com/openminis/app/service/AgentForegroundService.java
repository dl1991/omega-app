package com.openminis.app.service;

import android.R;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.openminis.app.MinisApp;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.agent.userask.UserAskCenter;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.crash.CrashFrequencyDetector;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.scheduled.ScheduledFiring;
import com.openminis.app.scheduled.ScheduledWait;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: AgentForegroundService.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 H2\u00020\u0001:\u0002HIB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\"\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u001d\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0014H\u0016J\b\u0010#\u001a\u00020\u0014H\u0002J\n\u0010$\u001a\u0004\u0018\u00010%H\u0002J\b\u0010&\u001a\u00020\u0014H\u0002J\u0010\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\u0014H\u0002J\b\u0010+\u001a\u00020\u0014H\u0002J\b\u0010,\u001a\u00020\u0011H\u0002J\n\u0010-\u001a\u0004\u0018\u00010.H\u0002J\b\u0010/\u001a\u00020\u0011H\u0002J\b\u00100\u001a\u00020\u0014H\u0002J\b\u00101\u001a\u00020\u0014H\u0002J\b\u00102\u001a\u00020\u0014H\u0002J\b\u00103\u001a\u00020\u0014H\u0002J\b\u00105\u001a\u00020\u0014H\u0002J\b\u00106\u001a\u00020\u0014H\u0002J\u0018\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00162\u0006\u0010:\u001a\u00020;H\u0002JP\u0010<\u001a\u0002082\u0006\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020;2\u0006\u0010@\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u00112\u0006\u0010B\u001a\u00020\u00112\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020FH\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0018\u00010\u0007R\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/openminis/app/service/AgentForegroundService;", "Landroid/app/Service;", "<init>", "()V", "startTimeMs", "", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "overlayController", "Lcom/openminis/app/service/ToolOverlayController;", "overlayScope", "Lkotlinx/coroutines/CoroutineScope;", "chipTickerJob", "Lkotlinx/coroutines/Job;", "lingerJob", "hasCompletionPending", "", "wasBusy", "onCreate", "", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "onBind", "Landroid/os/IBinder;", "onTaskRemoved", "rootIntent", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "startAskingObserver", "askingNow", "Lcom/openminis/app/service/AskingState;", "startOverlayObserver", "applyOverlayState", "state", "Lcom/openminis/app/service/AgentForegroundService$OverlayState;", "hideOverlay", "ensureChipTicker", "presenceOnlyNow", "waitingNow", "Lcom/openminis/app/scheduled/ScheduledWait;", "isPromotedChipActive", "refreshOngoingNotification", "acquireWakeLock", "releaseWakeLock", "createNotificationChannel", "overlayNudgePosted", "clearOverlayPermissionNudge", "maybePostOverlayPermissionNudge", "buildNotification", "Landroid/app/Notification;", "sessionCount", "toolStatus", "", "buildPromotedNotification", "titleText", "collapsedText", "shortCritical", "smallIcon", "isToolRunning", "isCompleted", "clock", "Lcom/openminis/app/service/NotificationClock;", "contentIntent", "Landroid/app/PendingIntent;", "stopIntent", "Companion", "OverlayState", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class AgentForegroundService extends Service {
    private static final String ACTION_STOP = "com.openminis.app.STOP_AGENT_SERVICE";
    private static final String CHANNEL_ID = "agent_status";
    private static final String CHANNEL_NAME = "Agent Status";
    private static final long CHIP_TICK_MS = 1000;
    private static final long COMPLETION_LINGER_TIMEOUT_MS = 300000;
    private static final String EXTRA_REQUEST_PROMOTED_ONGOING = "android.requestPromotedOngoing";
    private static final String EXTRA_SESSION_COUNT = "session_count";
    private static final String EXTRA_TOOL_STATUS = "tool_status";
    private static final int NOTIFICATION_ID = 9001;
    private static final String OVERLAY_NUDGE_CHANNEL_ID = "overlay_permission_nudge";
    private static final int OVERLAY_NUDGE_NOTIFICATION_ID = 9002;
    private static final String TAG = "AgentForegroundService";
    private static volatile boolean isAlive;
    private Job chipTickerJob;
    private boolean hasCompletionPending;
    private Job lingerJob;
    private ToolOverlayController overlayController;
    private boolean overlayNudgePosted;
    private final CoroutineScope overlayScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
    private long startTimeMs;
    private PowerManager.WakeLock wakeLock;
    private boolean wasBusy;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final AtomicInteger onStartCommandCalls = new AtomicInteger(0);
    private static final long processStartElapsedMs = SystemClock.elapsedRealtime();

    /* JADX INFO: compiled from: AgentForegroundService.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AgentPhase.values().length];
            try {
                iArr[AgentPhase.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AgentPhase.TOOL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AgentPhase.THINKING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[AgentPhase.GENERATING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[AgentPhase.IDLE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[AgentPhase.WAITING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[AgentPhase.ASKING.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: AgentForegroundService.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0012J\u001f\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0017J\u001e\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\tJ\u000e\u0010(\u001a\u00020)2\u0006\u0010$\u001a\u00020%R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006*"}, d2 = {"Lcom/openminis/app/service/AgentForegroundService$Companion;", "", "<init>", "()V", "onStartCommandCalls", "Ljava/util/concurrent/atomic/AtomicInteger;", "processStartElapsedMs", "", "TAG", "", "CHANNEL_ID", "CHANNEL_NAME", "NOTIFICATION_ID", "", "elapsedRealtimeToWallClock", "instantElapsedMs", "nowElapsedMs", "nowWallMs", "elapsedRealtimeToWallClock$app_githubDebug", "startHasNothingToRun", "", "action", "shouldRun", "startHasNothingToRun$app_githubDebug", "OVERLAY_NUDGE_CHANNEL_ID", "OVERLAY_NUDGE_NOTIFICATION_ID", "COMPLETION_LINGER_TIMEOUT_MS", "EXTRA_SESSION_COUNT", "EXTRA_TOOL_STATUS", "CHIP_TICK_MS", "EXTRA_REQUEST_PROMOTED_ONGOING", "ACTION_STOP", "value", "isAlive", "()Z", "startService", "context", "Landroid/content/Context;", "sessionCount", "toolStatus", "stopService", "", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long elapsedRealtimeToWallClock$app_githubDebug(long instantElapsedMs, long nowElapsedMs, long nowWallMs) {
            return nowWallMs - (nowElapsedMs - instantElapsedMs);
        }

        public final boolean startHasNothingToRun$app_githubDebug(String action, boolean shouldRun) {
            return (Intrinsics.areEqual(action, AgentForegroundService.ACTION_STOP) || shouldRun) ? false : true;
        }

        public final boolean isAlive() {
            return AgentForegroundService.isAlive;
        }

        public final boolean startService(Context context, int sessionCount, String toolStatus) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(toolStatus, "toolStatus");
            Intent intent = new Intent(context, (Class<?>) AgentForegroundService.class);
            intent.putExtra(AgentForegroundService.EXTRA_SESSION_COUNT, sessionCount);
            intent.putExtra(AgentForegroundService.EXTRA_TOOL_STATUS, toolStatus);
            try {
                context.startForegroundService(intent);
                return true;
            } catch (IllegalStateException e) {
                String kind = (Build.VERSION.SDK_INT < 31 || !(e instanceof ForegroundServiceStartNotAllowedException)) ? e.getClass().getSimpleName() : "ForegroundServiceStartNotAllowedException";
                AppLogger.INSTANCE.warning(AgentForegroundService.TAG, "start refused (" + kind + "): " + e.getMessage() + " - the run continues without the foreground service; retried when the app comes to the foreground");
                return false;
            }
        }

        public final void stopService(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AgentForegroundService.class);
            context.stopService(intent);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        isAlive = true;
        if (CrashFrequencyDetector.isSafeMode()) {
            Log.w(TAG, "safe-mode ON — skipping overlay/wake-lock bring-up");
            createNotificationChannel();
            return;
        }
        createNotificationChannel();
        this.startTimeMs = SystemClock.elapsedRealtime();
        acquireWakeLock();
        startOverlayObserver();
        startAskingObserver();
        Log.d(TAG, "Service created");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) throws NoWhenBranchMatchedException {
        String toolStatus;
        int call = onStartCommandCalls.incrementAndGet();
        Set active = (Set) SessionActivityTracker.INSTANCE.getActiveSessions().getValue();
        System.out.println((Object) ("[T-STALL-DIAG] FGS onStartCommand#" + call + " pid=" + Process.myPid() + " revival=" + (intent == null) + " flags=" + flags + " startId=" + startId + " activeSessions=" + active.size() + "[" + CollectionsKt.joinToString$default(active, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "] processAliveMs=" + (SystemClock.elapsedRealtime() - processStartElapsedMs) + " slots=" + SessionConcurrencyManager.INSTANCE.diagSnapshot()));
        if (CrashFrequencyDetector.isSafeMode()) {
            try {
                Notification stub = new NotificationCompat.Builder(this, CHANNEL_ID).setColor(-6587409).setContentTitle("Omega").setSmallIcon(R.drawable.stat_sys_warning).setOngoing(false).build();
                Intrinsics.checkNotNullExpressionValue(stub, "build(...)");
                if (Build.VERSION.SDK_INT >= 29) {
                    startForeground(NOTIFICATION_ID, stub, 2);
                } else {
                    startForeground(NOTIFICATION_ID, stub);
                }
                stopForeground(1);
            } catch (Throwable t) {
                Log.w(TAG, "safe-mode stub startForeground failed: " + t.getMessage());
            }
            stopSelf();
            return 2;
        }
        if (INSTANCE.startHasNothingToRun$app_githubDebug(intent != null ? intent.getAction() : null, SessionActivityTracker.INSTANCE.shouldRunServiceNow())) {
            Log.d(TAG, "start with nothing to run — satisfying the FG contract, then stopping");
            try {
                Notification stub2 = buildNotification(0, "Idle");
                if (Build.VERSION.SDK_INT >= 29) {
                    startForeground(NOTIFICATION_ID, stub2, 2);
                } else {
                    startForeground(NOTIFICATION_ID, stub2);
                }
                stopForeground(1);
            } catch (Throwable t2) {
                Log.w(TAG, "FG-contract stub failed: " + t2.getMessage());
            }
            stopSelf();
            return 2;
        }
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_STOP)) {
            SessionActivityTracker.INSTANCE.stopAllByUser();
            stopSelf();
            return 2;
        }
        int sessionCount = intent != null ? intent.getIntExtra(EXTRA_SESSION_COUNT, 0) : SessionActivityTracker.INSTANCE.sessionCountForNotification$app_githubDebug();
        if (intent == null || (toolStatus = intent.getStringExtra(EXTRA_TOOL_STATUS)) == null) {
            toolStatus = SessionActivityTracker.INSTANCE.statusForNotification$app_githubDebug();
        }
        Notification notification = buildNotification(sessionCount, toolStatus);
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(NOTIFICATION_ID, notification, 2);
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }
        ensureChipTicker();
        return 1;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) throws NoWhenBranchMatchedException {
        super.onTaskRemoved(rootIntent);
        Set activeAtRemoval = (Set) SessionActivityTracker.INSTANCE.getActiveSessions().getValue();
        System.out.println((Object) ("[T-STALL-DIAG] FGS onTaskRemoved pid=" + Process.myPid() + " activeSessions=" + activeAtRemoval.size() + "[" + CollectionsKt.joinToString$default(activeAtRemoval, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "] scheduled=" + ((Set) SessionActivityTracker.INSTANCE.getScheduledSessions().getValue()).size() + " decision=" + ((activeAtRemoval.isEmpty() && ((Set) SessionActivityTracker.INSTANCE.getScheduledSessions().getValue()).isEmpty()) ? "stopSelf" : "KEEP-ALIVE") + " slots=" + SessionConcurrencyManager.INSTANCE.diagSnapshot()));
        SessionActivityTracker.INSTANCE.clearPresence();
        if (((Set) SessionActivityTracker.INSTANCE.getActiveSessions().getValue()).isEmpty() && ((Set) SessionActivityTracker.INSTANCE.getScheduledSessions().getValue()).isEmpty()) {
            Log.d(TAG, "onTaskRemoved with no active or scheduled sessions, stopping self");
            stopSelf();
            return;
        }
        Log.d(TAG, "onTaskRemoved with " + ((Set) SessionActivityTracker.INSTANCE.getActiveSessions().getValue()).size() + " active session(s) — keeping service alive");
        Notification notification = buildNotification(SessionActivityTracker.INSTANCE.sessionCountForNotification$app_githubDebug(), SessionActivityTracker.INSTANCE.statusForNotification$app_githubDebug());
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(NOTIFICATION_ID, notification, 2);
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ToolOverlayController toolOverlayController = this.overlayController;
        if (toolOverlayController != null) {
            toolOverlayController.onConfigurationChanged();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        isAlive = false;
        releaseWakeLock();
        try {
            ToolOverlayController toolOverlayController = this.overlayController;
            if (toolOverlayController != null) {
                toolOverlayController.hide();
            }
        } catch (Throwable th) {
        }
        this.overlayController = null;
        CoroutineScopeKt.cancel$default(this.overlayScope, (CancellationException) null, 1, (Object) null);
        super.onDestroy();
        Log.d(TAG, "Service destroyed");
    }

    /* JADX INFO: renamed from: com.openminis.app.service.AgentForegroundService$startAskingObserver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentForegroundService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.service.AgentForegroundService$startAskingObserver$1", f = "AgentForegroundService.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, s = {})
    static final class C00391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00391(Continuation<? super C00391> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AgentForegroundService.this.new C00391(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final Flow $this$map$iv = UserAskCenter.INSTANCE.getAsks();
                    Flow flowDrop = FlowKt.drop(FlowKt.distinctUntilChanged(new Flow<AskingState>() { // from class: com.openminis.app.service.AgentForegroundService$startAskingObserver$1$invokeSuspend$$inlined$map$1

                        /* JADX INFO: renamed from: com.openminis.app.service.AgentForegroundService$startAskingObserver$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.openminis.app.service.AgentForegroundService$startAskingObserver$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                            @DebugMetadata(c = "com.openminis.app.service.AgentForegroundService$startAskingObserver$1$invokeSuspend$$inlined$map$1$2", f = "AgentForegroundService.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, (Continuation) this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.$this_unsafeFlow = flowCollector;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                            public final Object emit(Object value, Continuation $completion) {
                                AnonymousClass1 anonymousClass1;
                                if ($completion instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) $completion;
                                    if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label -= Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1($completion);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1($completion);
                                }
                                Object $result = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (anonymousClass1.label) {
                                    case 0:
                                        ResultKt.throwOnFailure($result);
                                        FlowCollector flowCollector = this.$this_unsafeFlow;
                                        Map it = (Map) value;
                                        AskingState askingStateAskingStateFor = AgentNotificationContentKt.askingStateFor(it.values());
                                        anonymousClass1.label = 1;
                                        if (flowCollector.emit(askingStateAskingStateFor, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        break;
                                    case SendReturnMode.PREF_SEND /* 1 */:
                                        ResultKt.throwOnFailure($result);
                                        break;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        public Object collect(FlowCollector collector, Continuation $completion) {
                            Object objCollect = $this$map$iv.collect(new AnonymousClass2(collector), $completion);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    }), 1);
                    final AgentForegroundService agentForegroundService = AgentForegroundService.this;
                    this.label = 1;
                    if (flowDrop.collect(new FlowCollector() { // from class: com.openminis.app.service.AgentForegroundService.startAskingObserver.1.2
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((AskingState) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(AskingState it, Continuation<? super Unit> continuation) {
                            agentForegroundService.refreshOngoingNotification();
                            agentForegroundService.ensureChipTicker();
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case SendReturnMode.PREF_SEND /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    private final void startAskingObserver() {
        BuildersKt.launch$default(this.overlayScope, (CoroutineContext) null, (CoroutineStart) null, new C00391(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AskingState askingNow() {
        return AgentNotificationContentKt.askingStateFor(((Map) UserAskCenter.INSTANCE.getAsks().getValue()).values());
    }

    private final void startOverlayObserver() {
        MinisApp applicationContext = getApplicationContext();
        MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
        if (app == null) {
            return;
        }
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        ToolOverlayController $this$startOverlayObserver_u24lambda_u241 = new ToolOverlayController(applicationContext2);
        $this$startOverlayObserver_u24lambda_u241.setOnDismissByUser(new Function0() { // from class: com.openminis.app.service.AgentForegroundService$$ExternalSyntheticLambda0
            public final Object invoke() {
                return AgentForegroundService.startOverlayObserver$lambda$1$lambda$0(this.f$0);
            }
        });
        this.overlayController = $this$startOverlayObserver_u24lambda_u241;
        BackgroundSettingsRepository backgroundRepo = app.getBackgroundSettingsRepository();
        BuildersKt.launch$default(this.overlayScope, (CoroutineContext) null, (CoroutineStart) null, new C00402(app, backgroundRepo, this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startOverlayObserver$lambda$1$lambda$0(AgentForegroundService this$0) {
        this$0.hasCompletionPending = false;
        SessionActivityTracker.INSTANCE.dismissOverlay();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.service.AgentForegroundService$startOverlayObserver$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentForegroundService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.service.AgentForegroundService$startOverlayObserver$2", f = "AgentForegroundService.kt", i = {}, l = {603}, m = "invokeSuspend", n = {}, s = {})
    static final class C00402 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MinisApp $app;
        final /* synthetic */ BackgroundSettingsRepository $backgroundRepo;
        int label;
        final /* synthetic */ AgentForegroundService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00402(MinisApp minisApp, BackgroundSettingsRepository backgroundSettingsRepository, AgentForegroundService agentForegroundService, Continuation<? super C00402> continuation) {
            super(2, continuation);
            this.$app = minisApp;
            this.$backgroundRepo = backgroundSettingsRepository;
            this.this$0 = agentForegroundService;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00402(this.$app, this.$backgroundRepo, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final Flow[] flows$iv = {this.$app.isAppForegroundFlow(), SessionActivityTracker.INSTANCE.getCurrentToolName(), SessionActivityTracker.INSTANCE.getCurrentToolStatus(), SessionActivityTracker.INSTANCE.isToolRunning(), this.$backgroundRepo.getBackgroundOverlayEnabled(), SessionActivityTracker.INSTANCE.getLastToolOutcome(), SessionActivityTracker.INSTANCE.getLastReplyExcerpt(), SessionActivityTracker.INSTANCE.getCurrentSessionId(), SessionActivityTracker.INSTANCE.getCurrentToolTitle(), SessionActivityTracker.INSTANCE.getCameraSuppressActive(), SessionActivityTracker.INSTANCE.getLastToolName(), SessionActivityTracker.INSTANCE.getLastToolTitle(), SessionActivityTracker.INSTANCE.getLastToolStatus(), SessionActivityTracker.INSTANCE.getActiveSessions(), this.$backgroundRepo.getDynamicIslandEnabled(), SoulStore.INSTANCE.getCachedMetadata(), SessionActivityTracker.INSTANCE.isThinking(), SessionActivityTracker.INSTANCE.getScheduledWait()};
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<OverlayState>() { // from class: com.openminis.app.service.AgentForegroundService$startOverlayObserver$2$invokeSuspend$$inlined$combine$1
                        public Object collect(FlowCollector collector, Continuation $completion) {
                            Flow[] flowArr = flows$iv;
                            final Flow[] flowArr2 = flows$iv;
                            Object objCombineInternal = CombineKt.combineInternal(collector, flowArr, new Function0<Object[]>() { // from class: com.openminis.app.service.AgentForegroundService$startOverlayObserver$2$invokeSuspend$$inlined$combine$1.2
                                public final Object[] invoke() {
                                    return new Object[flowArr2.length];
                                }
                            }, new AnonymousClass3(null), $completion);
                            return objCombineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.openminis.app.service.AgentForegroundService$startOverlayObserver$2$invokeSuspend$$inlined$combine$1$3, reason: invalid class name */
                        /* JADX INFO: compiled from: Zip.kt */
                        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                        @DebugMetadata(c = "com.openminis.app.service.AgentForegroundService$startOverlayObserver$2$invokeSuspend$$inlined$combine$1$3", f = "AgentForegroundService.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
                        public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super AgentForegroundService.OverlayState>, Object[], Continuation<? super Unit>, Object> {
                            private /* synthetic */ Object L$0;
                            /* synthetic */ Object L$1;
                            int label;

                            public AnonymousClass3(Continuation continuation) {
                                super(3, continuation);
                            }

                            public final Object invoke(FlowCollector<? super AgentForegroundService.OverlayState> flowCollector, Object[] objArr, Continuation<? super Unit> continuation) {
                                AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                                anonymousClass3.L$0 = flowCollector;
                                anonymousClass3.L$1 = objArr;
                                return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                            }

                            public final Object invokeSuspend(Object $completion) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure($completion);
                                        FlowCollector flowCollector = (FlowCollector) this.L$0;
                                        Object[] values = (Object[]) this.L$1;
                                        Object obj = values[13];
                                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                                        Set activeSessions = (Set) obj;
                                        Object obj2 = values[0];
                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                        String str = (String) values[1];
                                        Object obj3 = values[2];
                                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                        String str2 = (String) obj3;
                                        Object obj4 = values[3];
                                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                                        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                                        Object obj5 = values[4];
                                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                                        boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
                                        Object obj6 = values[5];
                                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.openminis.app.service.ToolOutcome");
                                        ToolOutcome toolOutcome = (ToolOutcome) obj6;
                                        String str3 = (String) values[6];
                                        String str4 = (String) values[7];
                                        String str5 = (String) values[8];
                                        Object obj7 = values[9];
                                        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                                        boolean zBooleanValue4 = ((Boolean) obj7).booleanValue();
                                        String str6 = (String) values[10];
                                        String str7 = (String) values[11];
                                        String str8 = (String) values[12];
                                        boolean z = !activeSessions.isEmpty();
                                        Object obj8 = values[14];
                                        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                                        boolean zBooleanValue5 = ((Boolean) obj8).booleanValue();
                                        Object obj9 = values[15];
                                        Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type com.openminis.app.agent.SoulMetadata");
                                        SoulMetadata it = (SoulMetadata) obj9;
                                        Pair pair = TuplesKt.to(it.getName(), it.getIcon());
                                        Object obj10 = values[16];
                                        Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                                        this.label = 1;
                                        if (flowCollector.emit(new AgentForegroundService.OverlayState(zBooleanValue, str, str2, zBooleanValue2, zBooleanValue3, toolOutcome, str3, str4, str5, zBooleanValue4, str6, str7, str8, z, zBooleanValue5, pair, ((Boolean) obj10).booleanValue(), (ScheduledWait) values[17]), (Continuation) this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        break;
                                    case SendReturnMode.PREF_SEND /* 1 */:
                                        ResultKt.throwOnFailure($completion);
                                        break;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Object $result = Unit.INSTANCE;
                                return $result;
                            }
                        }
                    });
                    final AgentForegroundService agentForegroundService = this.this$0;
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(new FlowCollector() { // from class: com.openminis.app.service.AgentForegroundService.startOverlayObserver.2.2
                        public final Object emit(OverlayState state, Continuation<? super Unit> continuation) {
                            agentForegroundService.applyOverlayState(state);
                            return Unit.INSTANCE;
                        }

                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((OverlayState) value, (Continuation<? super Unit>) $completion);
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case SendReturnMode.PREF_SEND /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AgentForegroundService.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u0015\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0018HÆ\u0003JÙ\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÆ\u0001J\u0013\u0010B\u001a\u00020\u00032\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u001bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006G"}, d2 = {"Lcom/openminis/app/service/AgentForegroundService$OverlayState;", "", "isForeground", "", "toolName", "", "toolStatus", "isRunning", "enabled", "lastOutcome", "Lcom/openminis/app/service/ToolOutcome;", "lastReplyExcerpt", "currentSessionId", "toolTitle", "cameraSuppress", "lastToolName", "lastToolTitle", "lastToolStatus", "hasActiveStream", "dynamicIslandEnabled", "soulIdentity", "Lkotlin/Pair;", "isThinking", "scheduledWait", "Lcom/openminis/app/scheduled/ScheduledWait;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ZZLcom/openminis/app/service/ToolOutcome;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/Pair;ZLcom/openminis/app/scheduled/ScheduledWait;)V", "()Z", "getToolName", "()Ljava/lang/String;", "getToolStatus", "getEnabled", "getLastOutcome", "()Lcom/openminis/app/service/ToolOutcome;", "getLastReplyExcerpt", "getCurrentSessionId", "getToolTitle", "getCameraSuppress", "getLastToolName", "getLastToolTitle", "getLastToolStatus", "getHasActiveStream", "getDynamicIslandEnabled", "getSoulIdentity", "()Lkotlin/Pair;", "getScheduledWait", "()Lcom/openminis/app/scheduled/ScheduledWait;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final /* data */ class OverlayState {
        private final boolean cameraSuppress;
        private final String currentSessionId;
        private final boolean dynamicIslandEnabled;
        private final boolean enabled;
        private final boolean hasActiveStream;
        private final boolean isForeground;
        private final boolean isRunning;
        private final boolean isThinking;
        private final ToolOutcome lastOutcome;
        private final String lastReplyExcerpt;
        private final String lastToolName;
        private final String lastToolStatus;
        private final String lastToolTitle;
        private final ScheduledWait scheduledWait;
        private final Pair<String, String> soulIdentity;
        private final String toolName;
        private final String toolStatus;
        private final String toolTitle;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsForeground() {
            return this.isForeground;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getCameraSuppress() {
            return this.cameraSuppress;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getLastToolName() {
            return this.lastToolName;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getLastToolTitle() {
            return this.lastToolTitle;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getLastToolStatus() {
            return this.lastToolStatus;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final boolean getHasActiveStream() {
            return this.hasActiveStream;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final boolean getDynamicIslandEnabled() {
            return this.dynamicIslandEnabled;
        }

        public final Pair<String, String> component16() {
            return this.soulIdentity;
        }

        /* JADX INFO: renamed from: component17, reason: from getter */
        public final boolean getIsThinking() {
            return this.isThinking;
        }

        /* JADX INFO: renamed from: component18, reason: from getter */
        public final ScheduledWait getScheduledWait() {
            return this.scheduledWait;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getToolName() {
            return this.toolName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getToolStatus() {
            return this.toolStatus;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsRunning() {
            return this.isRunning;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final ToolOutcome getLastOutcome() {
            return this.lastOutcome;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getLastReplyExcerpt() {
            return this.lastReplyExcerpt;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCurrentSessionId() {
            return this.currentSessionId;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getToolTitle() {
            return this.toolTitle;
        }

        public final OverlayState copy(boolean isForeground, String toolName, String toolStatus, boolean isRunning, boolean enabled, ToolOutcome lastOutcome, String lastReplyExcerpt, String currentSessionId, String toolTitle, boolean cameraSuppress, String lastToolName, String lastToolTitle, String lastToolStatus, boolean hasActiveStream, boolean dynamicIslandEnabled, Pair<String, String> soulIdentity, boolean isThinking, ScheduledWait scheduledWait) {
            Intrinsics.checkNotNullParameter(toolStatus, "toolStatus");
            Intrinsics.checkNotNullParameter(lastOutcome, "lastOutcome");
            Intrinsics.checkNotNullParameter(soulIdentity, "soulIdentity");
            return new OverlayState(isForeground, toolName, toolStatus, isRunning, enabled, lastOutcome, lastReplyExcerpt, currentSessionId, toolTitle, cameraSuppress, lastToolName, lastToolTitle, lastToolStatus, hasActiveStream, dynamicIslandEnabled, soulIdentity, isThinking, scheduledWait);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OverlayState)) {
                return false;
            }
            OverlayState overlayState = (OverlayState) other;
            return this.isForeground == overlayState.isForeground && Intrinsics.areEqual(this.toolName, overlayState.toolName) && Intrinsics.areEqual(this.toolStatus, overlayState.toolStatus) && this.isRunning == overlayState.isRunning && this.enabled == overlayState.enabled && this.lastOutcome == overlayState.lastOutcome && Intrinsics.areEqual(this.lastReplyExcerpt, overlayState.lastReplyExcerpt) && Intrinsics.areEqual(this.currentSessionId, overlayState.currentSessionId) && Intrinsics.areEqual(this.toolTitle, overlayState.toolTitle) && this.cameraSuppress == overlayState.cameraSuppress && Intrinsics.areEqual(this.lastToolName, overlayState.lastToolName) && Intrinsics.areEqual(this.lastToolTitle, overlayState.lastToolTitle) && Intrinsics.areEqual(this.lastToolStatus, overlayState.lastToolStatus) && this.hasActiveStream == overlayState.hasActiveStream && this.dynamicIslandEnabled == overlayState.dynamicIslandEnabled && Intrinsics.areEqual(this.soulIdentity, overlayState.soulIdentity) && this.isThinking == overlayState.isThinking && Intrinsics.areEqual(this.scheduledWait, overlayState.scheduledWait);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((Boolean.hashCode(this.isForeground) * 31) + (this.toolName == null ? 0 : this.toolName.hashCode())) * 31) + this.toolStatus.hashCode()) * 31) + Boolean.hashCode(this.isRunning)) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.lastOutcome.hashCode()) * 31) + (this.lastReplyExcerpt == null ? 0 : this.lastReplyExcerpt.hashCode())) * 31) + (this.currentSessionId == null ? 0 : this.currentSessionId.hashCode())) * 31) + (this.toolTitle == null ? 0 : this.toolTitle.hashCode())) * 31) + Boolean.hashCode(this.cameraSuppress)) * 31) + (this.lastToolName == null ? 0 : this.lastToolName.hashCode())) * 31) + (this.lastToolTitle == null ? 0 : this.lastToolTitle.hashCode())) * 31) + (this.lastToolStatus == null ? 0 : this.lastToolStatus.hashCode())) * 31) + Boolean.hashCode(this.hasActiveStream)) * 31) + Boolean.hashCode(this.dynamicIslandEnabled)) * 31) + this.soulIdentity.hashCode()) * 31) + Boolean.hashCode(this.isThinking)) * 31) + (this.scheduledWait != null ? this.scheduledWait.hashCode() : 0);
        }

        public String toString() {
            return "OverlayState(isForeground=" + this.isForeground + ", toolName=" + this.toolName + ", toolStatus=" + this.toolStatus + ", isRunning=" + this.isRunning + ", enabled=" + this.enabled + ", lastOutcome=" + this.lastOutcome + ", lastReplyExcerpt=" + this.lastReplyExcerpt + ", currentSessionId=" + this.currentSessionId + ", toolTitle=" + this.toolTitle + ", cameraSuppress=" + this.cameraSuppress + ", lastToolName=" + this.lastToolName + ", lastToolTitle=" + this.lastToolTitle + ", lastToolStatus=" + this.lastToolStatus + ", hasActiveStream=" + this.hasActiveStream + ", dynamicIslandEnabled=" + this.dynamicIslandEnabled + ", soulIdentity=" + this.soulIdentity + ", isThinking=" + this.isThinking + ", scheduledWait=" + this.scheduledWait + ")";
        }

        public OverlayState(boolean isForeground, String toolName, String toolStatus, boolean isRunning, boolean enabled, ToolOutcome lastOutcome, String lastReplyExcerpt, String currentSessionId, String toolTitle, boolean cameraSuppress, String lastToolName, String lastToolTitle, String lastToolStatus, boolean hasActiveStream, boolean dynamicIslandEnabled, Pair<String, String> pair, boolean isThinking, ScheduledWait scheduledWait) {
            Intrinsics.checkNotNullParameter(toolStatus, "toolStatus");
            Intrinsics.checkNotNullParameter(lastOutcome, "lastOutcome");
            Intrinsics.checkNotNullParameter(pair, "soulIdentity");
            this.isForeground = isForeground;
            this.toolName = toolName;
            this.toolStatus = toolStatus;
            this.isRunning = isRunning;
            this.enabled = enabled;
            this.lastOutcome = lastOutcome;
            this.lastReplyExcerpt = lastReplyExcerpt;
            this.currentSessionId = currentSessionId;
            this.toolTitle = toolTitle;
            this.cameraSuppress = cameraSuppress;
            this.lastToolName = lastToolName;
            this.lastToolTitle = lastToolTitle;
            this.lastToolStatus = lastToolStatus;
            this.hasActiveStream = hasActiveStream;
            this.dynamicIslandEnabled = dynamicIslandEnabled;
            this.soulIdentity = pair;
            this.isThinking = isThinking;
            this.scheduledWait = scheduledWait;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ OverlayState(boolean z, String str, String str2, boolean z2, boolean z3, ToolOutcome toolOutcome, String str3, String str4, String str5, boolean z4, String str6, String str7, String str8, boolean z5, boolean z6, Pair pair, boolean z7, ScheduledWait scheduledWait, int i, DefaultConstructorMarker defaultConstructorMarker) {
            ScheduledWait scheduledWait2;
            if ((i & 131072) == 0) {
                scheduledWait2 = scheduledWait;
            } else {
                scheduledWait2 = null;
            }
            this(z, str, str2, z2, z3, toolOutcome, str3, str4, str5, z4, str6, str7, str8, z5, z6, pair, z7, scheduledWait2);
        }

        public final boolean isForeground() {
            return this.isForeground;
        }

        public final String getToolName() {
            return this.toolName;
        }

        public final String getToolStatus() {
            return this.toolStatus;
        }

        public final boolean isRunning() {
            return this.isRunning;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final ToolOutcome getLastOutcome() {
            return this.lastOutcome;
        }

        public final String getLastReplyExcerpt() {
            return this.lastReplyExcerpt;
        }

        public final String getCurrentSessionId() {
            return this.currentSessionId;
        }

        public final String getToolTitle() {
            return this.toolTitle;
        }

        public final boolean getCameraSuppress() {
            return this.cameraSuppress;
        }

        public final String getLastToolName() {
            return this.lastToolName;
        }

        public final String getLastToolTitle() {
            return this.lastToolTitle;
        }

        public final String getLastToolStatus() {
            return this.lastToolStatus;
        }

        public final boolean getHasActiveStream() {
            return this.hasActiveStream;
        }

        public final boolean getDynamicIslandEnabled() {
            return this.dynamicIslandEnabled;
        }

        public final Pair<String, String> getSoulIdentity() {
            return this.soulIdentity;
        }

        public final boolean isThinking() {
            return this.isThinking;
        }

        public final ScheduledWait getScheduledWait() {
            return this.scheduledWait;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyOverlayState(OverlayState state) {
        Job job;
        String effectiveStatus;
        SessionActivityTracker.OverlayTask overlayTask;
        Job job2;
        String chatTitle;
        Long lValueOf;
        SessionActivityTracker.OverlayTask overlayTask2;
        SessionActivityTracker.OverlayTask overlayTask3;
        Job job3;
        ToolOverlayController controller = this.overlayController;
        if (controller == null) {
            return;
        }
        boolean hasPerm = controller.hasOverlayPermission();
        boolean z = true;
        if (DynamicIslandSupport.INSTANCE.isDynamicIslandActive(this, state.getDynamicIslandEnabled())) {
            hideOverlay();
            Job job4 = this.lingerJob;
            if (job4 != null) {
                Job.DefaultImpls.cancel$default(job4, (CancellationException) null, 1, (Object) null);
            }
            this.lingerJob = null;
            this.hasCompletionPending = false;
            if (!state.getHasActiveStream() && !state.isRunning()) {
                z = false;
            }
            boolean stillWorking = z;
            if (!stillWorking) {
                SessionActivityTracker.INSTANCE.setOverlayCompletionPending(false);
            }
            this.wasBusy = stillWorking;
            if (!((Collection) SessionActivityTracker.INSTANCE.getActiveSessions().getValue()).isEmpty()) {
                refreshOngoingNotification();
            }
            Log.d(TAG, "applyOverlayState: dynamic-island active — overlay suppressed (dynamicIslandEnabled=" + state.getDynamicIslandEnabled() + ")");
            return;
        }
        boolean isBusy = state.getHasActiveStream() || state.isRunning();
        if (this.wasBusy && !isBusy && !state.isForeground() && state.getEnabled() && hasPerm && !state.getCameraSuppress()) {
            this.hasCompletionPending = true;
            SessionActivityTracker.INSTANCE.setOverlayCompletionPending(true);
        }
        this.wasBusy = isBusy;
        boolean shouldShow = state.getEnabled() && hasPerm && !state.isForeground() && !state.getCameraSuppress() && (isBusy || this.hasCompletionPending);
        Log.d(TAG, "applyOverlayState fg=" + state.isForeground() + " enabled=" + state.getEnabled() + " perm=" + hasPerm + " streaming=" + state.getHasActiveStream() + " toolRunning=" + state.isRunning() + " cameraSuppress=" + state.getCameraSuppress() + " completionPending=" + this.hasCompletionPending + " toolName=" + state.getToolName() + " toolTitle=" + state.getToolTitle() + " shouldShow=" + shouldShow + " shown=" + controller.getIsShown());
        if (state.getEnabled() && !hasPerm && isBusy && !state.isForeground()) {
            maybePostOverlayPermissionNudge();
        } else if (hasPerm) {
            clearOverlayPermissionNudge();
        }
        if (state.isForeground() || !state.getEnabled() || !hasPerm || state.getCameraSuppress()) {
            if (state.isForeground()) {
                this.hasCompletionPending = false;
                SessionActivityTracker.INSTANCE.setOverlayCompletionPending(false);
            }
            Job job5 = this.lingerJob;
            if (job5 != null) {
                job = null;
                Job.DefaultImpls.cancel$default(job5, (CancellationException) null, 1, (Object) null);
            } else {
                job = null;
            }
            this.lingerJob = job;
            hideOverlay();
            return;
        }
        if (shouldShow) {
            if (isBusy) {
                Job job6 = this.lingerJob;
                if (job6 != null) {
                    job3 = null;
                    Job.DefaultImpls.cancel$default(job6, (CancellationException) null, 1, (Object) null);
                } else {
                    job3 = null;
                }
                this.lingerJob = job3;
            }
            boolean stillWorkingThisTurn = state.isRunning() || state.isThinking() || state.getHasActiveStream();
            String toolName = state.getToolName();
            String effectiveToolName = (toolName != null || ((toolName = state.getLastToolName()) != null && stillWorkingThisTurn)) ? toolName : null;
            String toolTitle = state.getToolTitle();
            String effectiveToolTitle = (toolTitle != null || ((toolTitle = state.getLastToolTitle()) != null && stillWorkingThisTurn)) ? toolTitle : null;
            if (!StringsKt.equals(state.getToolStatus(), "Idle", true)) {
                effectiveStatus = state.getToolStatus();
            } else {
                String lastToolStatus = state.getLastToolStatus();
                if (lastToolStatus == null) {
                    lastToolStatus = state.getToolStatus();
                }
                effectiveStatus = lastToolStatus;
            }
            Triple<SessionActivityTracker.OverlayTask, Integer, Integer> tripleFocusedTaskSlot = SessionActivityTracker.INSTANCE.focusedTaskSlot();
            if (isBusy) {
                ToolOverlayController.show$default(controller, effectiveToolName, effectiveStatus, true, ToolOutcome.Unknown, null, state.getCurrentSessionId(), effectiveToolTitle, state.isRunning(), state.isThinking(), (tripleFocusedTaskSlot == null || (overlayTask3 = (SessionActivityTracker.OverlayTask) tripleFocusedTaskSlot.getFirst()) == null) ? null : overlayTask3.getTitle(), tripleFocusedTaskSlot != null ? ((Number) tripleFocusedTaskSlot.getSecond()).intValue() : 0, tripleFocusedTaskSlot != null ? ((Number) tripleFocusedTaskSlot.getThird()).intValue() : 0, null, 4096, null);
                return;
            }
            if (AgentNotificationContentKt.overlayWaitFor(state.getScheduledWait(), state.getCurrentSessionId()) != null) {
                ScheduledWait wait = AgentNotificationContentKt.overlayWaitFor(state.getScheduledWait(), state.getCurrentSessionId());
                Intrinsics.checkNotNull(wait);
                Job job7 = this.lingerJob;
                if (job7 != null) {
                    job2 = null;
                    Job.DefaultImpls.cancel$default(job7, (CancellationException) null, 1, (Object) null);
                } else {
                    job2 = null;
                }
                this.lingerJob = job2;
                ToolOutcome toolOutcome = ToolOutcome.Unknown;
                String currentSessionId = state.getCurrentSessionId();
                if (currentSessionId == null) {
                    currentSessionId = wait.getSessionId();
                }
                String str = currentSessionId;
                if (tripleFocusedTaskSlot == null || (overlayTask2 = (SessionActivityTracker.OverlayTask) tripleFocusedTaskSlot.getFirst()) == null || (chatTitle = overlayTask2.getTitle()) == null) {
                    chatTitle = wait.getChatTitle();
                }
                String str2 = chatTitle;
                int iIntValue = tripleFocusedTaskSlot != null ? ((Number) tripleFocusedTaskSlot.getSecond()).intValue() : 0;
                int iIntValue2 = tripleFocusedTaskSlot != null ? ((Number) tripleFocusedTaskSlot.getThird()).intValue() : 0;
                String string = getString(com.openminis.app.R.string.scheduled_detail_next_run);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strWaitStatusText = AgentNotificationContentKt.waitStatusText(string, wait.getRunCounter());
                Long nextRunMs = wait.getNextRunMs();
                if (nextRunMs != null) {
                    long it = nextRunMs.longValue();
                    lValueOf = Long.valueOf(AgentNotificationContentKt.wallClockToElapsedRealtime(it, System.currentTimeMillis(), SystemClock.elapsedRealtime()));
                } else {
                    lValueOf = null;
                }
                ToolOverlayController.show$default(controller, null, "", false, toolOutcome, null, str, null, false, false, str2, iIntValue, iIntValue2, new ToolOverlayController.Waiting(strWaitStatusText, lValueOf), 384, null);
                return;
            }
            if (this.lingerJob == null) {
                this.lingerJob = BuildersKt.launch$default(this.overlayScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
            }
            ToolOverlayController.show$default(controller, effectiveToolName, effectiveStatus, false, state.getLastOutcome(), state.getLastReplyExcerpt(), state.getCurrentSessionId(), effectiveToolTitle, false, false, (tripleFocusedTaskSlot == null || (overlayTask = (SessionActivityTracker.OverlayTask) tripleFocusedTaskSlot.getFirst()) == null) ? null : overlayTask.getTitle(), tripleFocusedTaskSlot != null ? ((Number) tripleFocusedTaskSlot.getSecond()).intValue() : 0, tripleFocusedTaskSlot != null ? ((Number) tripleFocusedTaskSlot.getThird()).intValue() : 0, null, 4480, null);
            return;
        }
        hideOverlay();
    }

    /* JADX INFO: renamed from: com.openminis.app.service.AgentForegroundService$applyOverlayState$2, reason: invalid class name */
    /* JADX INFO: compiled from: AgentForegroundService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.service.AgentForegroundService$applyOverlayState$2", f = "AgentForegroundService.kt", i = {}, l = {919}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AgentForegroundService.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(300000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case SendReturnMode.PREF_SEND /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Log.d(AgentForegroundService.TAG, "completion linger expired — releasing overlay keep-alive");
            AgentForegroundService.this.hasCompletionPending = false;
            AgentForegroundService.this.lingerJob = null;
            SessionActivityTracker.INSTANCE.setOverlayCompletionPending(false);
            AgentForegroundService.this.hideOverlay();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideOverlay() {
        ToolOverlayController it = this.overlayController;
        if (it != null && it.getIsShown()) {
            it.hide();
        }
        SessionActivityTracker.INSTANCE.dropFinishedOverlayTasks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensureChipTicker() {
        Job job = this.chipTickerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.chipTickerJob = null;
        if (isPromotedChipActive() || waitingNow() != null) {
            this.chipTickerJob = BuildersKt.launch$default(this.overlayScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.service.AgentForegroundService$ensureChipTicker$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentForegroundService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.service.AgentForegroundService$ensureChipTicker$1", f = "AgentForegroundService.kt", i = {}, l = {1028}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AgentForegroundService.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0050  */
        /* JADX WARN: Code duplicated, block: B:20:0x0058  */
        /* JADX WARN: Code duplicated, block: B:22:0x0060  */
        /* JADX WARN: Code duplicated, block: B:29:0x0078 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x0081  */
        /* JADX WARN: Code duplicated, block: B:34:0x0089  */
        /* JADX WARN: Code duplicated, block: B:36:0x0091  */
        /* JADX WARN: Code duplicated, block: B:37:0x0097  */
        /* JADX WARN: Code duplicated, block: B:39:0x009f  */
        /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0076 -> B:30:0x0079). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 214
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.service.AgentForegroundService.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean presenceOnlyNow() {
        Set active = (Set) SessionActivityTracker.INSTANCE.getActiveSessions().getValue();
        ScheduledWait scheduledWait = (ScheduledWait) SessionActivityTracker.INSTANCE.getScheduledWait().getValue();
        if (scheduledWait == null || !active.isEmpty()) {
            scheduledWait = null;
        }
        AgentPhase phase = AgentNotificationContentKt.resolveAgentPhase(scheduledWait == null && SessionActivityTracker.INSTANCE.getLastTaskFinishedAtMs().getValue() != null && active.isEmpty(), (String) SessionActivityTracker.INSTANCE.getCurrentToolName().getValue(), ((Boolean) SessionActivityTracker.INSTANCE.isThinking().getValue()).booleanValue(), !active.isEmpty(), scheduledWait != null, askingNow() != null);
        return AgentNotificationContentKt.isPresenceOnly(phase, true ^ ((Collection) SessionActivityTracker.INSTANCE.getScheduledSessions().getValue()).isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScheduledWait waitingNow() {
        ScheduledWait scheduledWait = (ScheduledWait) SessionActivityTracker.INSTANCE.getScheduledWait().getValue();
        if (scheduledWait == null || !((Set) SessionActivityTracker.INSTANCE.getActiveSessions().getValue()).isEmpty()) {
            return null;
        }
        return scheduledWait;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPromotedChipActive() {
        BackgroundSettingsRepository backgroundSettingsRepository;
        StateFlow dynamicIslandEnabled;
        boolean z = false;
        if (Build.VERSION.SDK_INT < 36 || presenceOnlyNow()) {
            return false;
        }
        MinisApp applicationContext = getApplicationContext();
        MinisApp minisApp = null;
        MinisApp minisApp2 = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp2 != null) {
            MinisApp it = minisApp2;
            if (it.subsystemsReady()) {
                minisApp = minisApp2;
            }
        }
        MinisApp minisApp3 = minisApp;
        if (minisApp3 != null && (backgroundSettingsRepository = minisApp3.getBackgroundSettingsRepository()) != null && (dynamicIslandEnabled = backgroundSettingsRepository.getDynamicIslandEnabled()) != null && ((Boolean) dynamicIslandEnabled.getValue()).booleanValue()) {
            z = true;
        }
        boolean userEnabled = z;
        return DynamicIslandSupport.INSTANCE.isDynamicIslandActive(this, userEnabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshOngoingNotification() {
        try {
            Notification notification = buildNotification(SessionActivityTracker.INSTANCE.sessionCountForNotification$app_githubDebug(), SessionActivityTracker.INSTANCE.statusForNotification$app_githubDebug());
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.notify(NOTIFICATION_ID, notification);
            }
        } catch (Throwable t) {
            Log.w(TAG, "refreshOngoingNotification failed: " + t.getMessage());
        }
    }

    private final void acquireWakeLock() {
        if (this.wakeLock != null) {
            return;
        }
        try {
            Object systemService = getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager pm = (PowerManager) systemService;
            PowerManager.WakeLock $this$acquireWakeLock_u24lambda_u249 = pm.newWakeLock(1, "minis:inference");
            $this$acquireWakeLock_u24lambda_u249.setReferenceCounted(false);
            $this$acquireWakeLock_u24lambda_u249.acquire();
            this.wakeLock = $this$acquireWakeLock_u24lambda_u249;
            Log.d(TAG, "WakeLock acquired (PARTIAL_WAKE_LOCK)");
        } catch (Exception e) {
            Log.w(TAG, "WakeLock acquire failed: " + e.getMessage());
        }
    }

    private final void releaseWakeLock() {
        try {
            try {
                PowerManager.WakeLock it = this.wakeLock;
                if (it != null && it.isHeld()) {
                    it.release();
                    Log.d(TAG, "WakeLock released");
                }
            } catch (Exception e) {
                Log.w(TAG, "WakeLock release failed: " + e.getMessage());
            }
        } finally {
            this.wakeLock = null;
        }
    }

    private final void createNotificationChannel() {
        NotificationChannel channel = new NotificationChannel(CHANNEL_ID, getString(com.openminis.app.R.string.bg_service_channel_name), 2);
        channel.setDescription(getString(com.openminis.app.R.string.bg_service_channel_description));
        channel.setShowBadge(false);
        NotificationChannel nudgeChannel = new NotificationChannel(OVERLAY_NUDGE_CHANNEL_ID, getString(com.openminis.app.R.string.bg_overlay_nudge_channel_name), 3);
        nudgeChannel.setDescription(getString(com.openminis.app.R.string.bg_overlay_nudge_channel_description));
        nudgeChannel.setShowBadge(true);
        NotificationManager manager = (NotificationManager) getSystemService(NotificationManager.class);
        manager.createNotificationChannel(channel);
        manager.createNotificationChannel(nudgeChannel);
    }

    private final void clearOverlayPermissionNudge() {
        if (this.overlayNudgePosted) {
            this.overlayNudgePosted = false;
            try {
                NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    notificationManager.cancel(OVERLAY_NUDGE_NOTIFICATION_ID);
                }
                Log.d(TAG, "overlay permission nudge cleared (SAW now granted)");
            } catch (Throwable e) {
                Log.w(TAG, "overlay permission nudge cancel failed: " + e.getMessage());
            }
        }
    }

    private final void maybePostOverlayPermissionNudge() {
        if (this.overlayNudgePosted) {
            return;
        }
        this.overlayNudgePosted = true;
        try {
            Intent mgrIntent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName()));
            mgrIntent.addFlags(268435456);
            PendingIntent pi = PendingIntent.getActivity(this, 2, mgrIntent, 201326592);
            Notification notif = new NotificationCompat.Builder(this, OVERLAY_NUDGE_CHANNEL_ID).setColor(-6587409).setSmallIcon(R.drawable.ic_dialog_info).setContentTitle(getString(com.openminis.app.R.string.bg_overlay_nudge_title)).setContentText(getString(com.openminis.app.R.string.bg_overlay_nudge_body)).setStyle(new NotificationCompat.BigTextStyle().bigText(getString(com.openminis.app.R.string.bg_overlay_nudge_body))).setContentIntent(pi).setAutoCancel(true).setPriority(0).setCategory("recommendation").build();
            Intrinsics.checkNotNullExpressionValue(notif, "build(...)");
            NotificationManager mgr = (NotificationManager) getSystemService(NotificationManager.class);
            if (mgr != null) {
                mgr.notify(OVERLAY_NUDGE_NOTIFICATION_ID, notif);
            }
            Log.d(TAG, "overlay permission nudge posted (SAW not granted but toggle is ON)");
        } catch (Throwable e) {
            Log.w(TAG, "overlay permission nudge failed: " + e.getMessage(), e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x033b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0348  */
    /* JADX WARN: Code duplicated, block: B:105:0x035e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0365  */
    /* JADX WARN: Code duplicated, block: B:109:0x036b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0372  */
    /* JADX WARN: Code duplicated, block: B:113:0x038d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0393  */
    /* JADX WARN: Code duplicated, block: B:118:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:120:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:124:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:127:0x03cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:129:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:131:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:132:0x03db A[PHI: r0
      0x03db: PHI (r0v43 java.lang.String) = (r0v42 java.lang.String), (r0v45 java.lang.String) binds: [B:126:0x03cb, B:130:0x03d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:135:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:136:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:138:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:140:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:141:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:150:0x0417  */
    /* JADX WARN: Code duplicated, block: B:160:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:161:0x050d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0511  */
    /* JADX WARN: Code duplicated, block: B:87:0x0298  */
    /* JADX WARN: Code duplicated, block: B:89:0x029e  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:92:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:95:0x02db  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:97:0x0304  */
    /* JADX WARN: Code duplicated, block: B:98:0x0320  */
    /* JADX WARN: Code duplicated, block: B:99:0x0337  */
    private final Notification buildNotification(int sessionCount, String toolStatus) throws NoWhenBranchMatchedException {
        long jElapsedRealtime;
        String it;
        String toolTitle;
        String toolTitle2;
        String firingCounter;
        String string;
        String runCounter;
        String collapsedText;
        Long nextRunMs;
        Long expiresAtMs;
        NotificationClock clock;
        Long lValueOf;
        String strWaitChipText;
        String shortCritical;
        Long nextRunMs2;
        Long lValueOf2;
        Long expiresAtMs2;
        MinisApp applicationContext;
        MinisApp minisApp;
        MinisApp minisApp2;
        boolean z;
        boolean dynamicIslandOn;
        NotificationCompat.Builder builder;
        BackgroundSettingsRepository backgroundSettingsRepository;
        StateFlow dynamicIslandEnabled;
        MinisApp it2;
        ScheduledFiring scheduledFiring;
        String sessionTitle;
        Long finishedAtMs = (Long) SessionActivityTracker.INSTANCE.getLastTaskFinishedAtMs().getValue();
        ScheduledWait scheduledWait = (ScheduledWait) SessionActivityTracker.INSTANCE.getScheduledWait().getValue();
        if (scheduledWait == null || !((Set) SessionActivityTracker.INSTANCE.getActiveSessions().getValue()).isEmpty()) {
            scheduledWait = null;
        }
        ScheduledWait scheduledWait2 = scheduledWait;
        AskingState asking = askingNow();
        boolean isCompleted = scheduledWait2 == null && asking == null && finishedAtMs != null && ((Set) SessionActivityTracker.INSTANCE.getActiveSessions().getValue()).isEmpty();
        if (isCompleted) {
            Intrinsics.checkNotNull(finishedAtMs);
            jElapsedRealtime = finishedAtMs.longValue();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        long endMs = jElapsedRealtime;
        Long l = (Long) SessionActivityTracker.INSTANCE.getCurrentRunStartedAtMs().getValue();
        long anchorMs = l != null ? l.longValue() : this.startTimeMs;
        long elapsedMs = RangesKt.coerceAtLeast(endMs - anchorMs, 0L);
        String timeString = AgentNotificationContentKt.chipTimerText(elapsedMs);
        long nowElapsedMs = SystemClock.elapsedRealtime();
        long nowWallMs = System.currentTimeMillis();
        long runStartWallMs = INSTANCE.elapsedRealtimeToWallClock$app_githubDebug(anchorMs, nowElapsedMs, nowWallMs);
        long finishedWallMs = INSTANCE.elapsedRealtimeToWallClock$app_githubDebug(endMs, nowElapsedMs, nowWallMs);
        Intent $this$buildNotification_u24lambda_u2415 = new Intent(this, Class.forName("com.openminis.app.MainActivity"));
        $this$buildNotification_u24lambda_u2415.setFlags(603979776);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, $this$buildNotification_u24lambda_u2415, 201326592);
        Intent $this$buildNotification_u24lambda_u2416 = new Intent(this, (Class<?>) AgentForegroundService.class);
        $this$buildNotification_u24lambda_u2416.setAction(ACTION_STOP);
        PendingIntent stopPendingIntent = PendingIntent.getService(this, 1, $this$buildNotification_u24lambda_u2416, 201326592);
        String sessionLabel = getResources().getQuantityString(com.openminis.app.R.plurals.bg_service_sessions, sessionCount, Integer.valueOf(sessionCount));
        Intrinsics.checkNotNullExpressionValue(sessionLabel, "getQuantityString(...)");
        String toolName = (String) SessionActivityTracker.INSTANCE.getCurrentToolName().getValue();
        String toolTitle3 = (String) SessionActivityTracker.INSTANCE.getCurrentToolTitle().getValue();
        boolean isToolRunning = ((Boolean) SessionActivityTracker.INSTANCE.isToolRunning().getValue()).booleanValue() && askingNow() == null;
        boolean hasActiveSessions = !((Collection) SessionActivityTracker.INSTANCE.getActiveSessions().getValue()).isEmpty();
        AgentPhase phase = AgentNotificationContentKt.resolveAgentPhase(isCompleted, toolName, ((Boolean) SessionActivityTracker.INSTANCE.isThinking().getValue()).booleanValue(), hasActiveSessions, scheduledWait2 != null, asking != null);
        boolean presenceOnly = AgentNotificationContentKt.isPresenceOnly(phase, !((Collection) SessionActivityTracker.INSTANCE.getScheduledSessions().getValue()).isEmpty());
        int smallIcon = AgentNotificationContentKt.notificationSmallIconFor(phase, toolName, (scheduledWait2 != null ? scheduledWait2.getNextRunMs() : null) != null);
        String name = ((SoulMetadata) SoulStore.INSTANCE.getCachedMetadata().getValue()).getName();
        if (StringsKt.isBlank(name)) {
            name = SoulMetadata.Companion.getDEFAULT().getName();
        }
        String soulName = name;
        switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                it = getString(com.openminis.app.R.string.bg_service_notification_title_completed);
                break;
            case 2:
                Intrinsics.checkNotNull(toolName);
                it = AgentNotificationContentKt.toolRowTitle(toolName, toolTitle3);
                break;
            case 3:
            case 4:
                it = soulName;
                break;
            case 5:
                it = getString(com.openminis.app.R.string.bg_service_notification_title);
                break;
            case 6:
                if (scheduledWait2 == null || (it = scheduledWait2.getChatTitle()) == null) {
                    if (scheduledWait2 == null || (it = scheduledWait2.getLabel()) == null || StringsKt.isBlank(it)) {
                        it = null;
                    }
                    if (it == null) {
                        it = getString(com.openminis.app.R.string.notif_scheduled_waiting);
                        Intrinsics.checkNotNullExpressionValue(it, "getString(...)");
                    }
                }
                break;
            case 7:
                if (asking == null || (sessionTitle = asking.getSessionTitle()) == null) {
                    it = getString(com.openminis.app.R.string.user_ask_needs_answer);
                    Intrinsics.checkNotNullExpressionValue(it, "getString(...)");
                } else {
                    it = sessionTitle;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(it);
        String titleText = it;
        ScheduledFiring it3 = (ScheduledFiring) SessionActivityTracker.INSTANCE.getScheduledFiring().getValue();
        if (it3 != null) {
            toolTitle = toolTitle3;
            if (!((Set) SessionActivityTracker.INSTANCE.getActiveSessions().getValue()).contains(it3.getSessionId())) {
                scheduledFiring = null;
            }
            if (scheduledFiring != null) {
                scheduledFiring = it3;
                toolTitle2 = scheduledFiring.getRunCounter();
            }
            firingCounter = toolTitle2;
            switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
                case SendReturnMode.PREF_SEND /* 1 */:
                    if (sessionCount > 0) {
                        string = getString(AgentNotificationContentKt.completedTextResFor(sessionCount), new Object[]{timeString});
                    } else {
                        string = getString(AgentNotificationContentKt.completedTextResFor(sessionCount), new Object[]{sessionLabel, timeString});
                    }
                    break;
                case 2:
                    string = getString(com.openminis.app.R.string.bg_service_notification_text_running, new Object[]{sessionLabel, AgentNotificationContentKt.withRunCounter(AgentNotificationContentKt.humanizeToolStatus(toolStatus, toolName), firingCounter)});
                    break;
                case 3:
                    int i = com.openminis.app.R.string.bg_service_notification_text_running;
                    String string2 = getString(com.openminis.app.R.string.overlay_thinking);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    string = getString(i, new Object[]{sessionLabel, AgentNotificationContentKt.withRunCounter(string2, firingCounter)});
                    break;
                case 4:
                    int i2 = com.openminis.app.R.string.bg_service_notification_text_running;
                    String string3 = getString(com.openminis.app.R.string.overlay_streaming);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    string = getString(i2, new Object[]{sessionLabel, AgentNotificationContentKt.withRunCounter(string3, firingCounter)});
                    break;
                case 5:
                    string = getString(com.openminis.app.R.string.bg_service_notification_text_running, new Object[]{sessionLabel, toolStatus});
                    break;
                case 6:
                    int i3 = com.openminis.app.R.string.bg_service_notification_text_running;
                    String string4 = getString(com.openminis.app.R.string.scheduled_detail_next_run);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    if (scheduledWait2 != null) {
                        runCounter = scheduledWait2.getRunCounter();
                    } else {
                        runCounter = null;
                    }
                    string = getString(i3, new Object[]{sessionLabel, AgentNotificationContentKt.waitStatusText(string4, runCounter)});
                    break;
                case 7:
                    string = getString(com.openminis.app.R.string.bg_service_notification_text_running, new Object[]{sessionLabel, getString(com.openminis.app.R.string.user_ask_waiting)});
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNull(string);
            collapsedText = string;
            if (scheduledWait2 != null) {
                nextRunMs = scheduledWait2.getNextRunMs();
            } else {
                nextRunMs = null;
            }
            if (asking != null) {
                expiresAtMs = asking.getExpiresAtMs();
            } else {
                expiresAtMs = null;
            }
            clock = AgentNotificationContentKt.notificationClockFor(phase, runStartWallMs, finishedWallMs, nextRunMs, nowWallMs, presenceOnly, expiresAtMs);
            switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
                case 6:
                    if (scheduledWait2 != null || (nextRunMs2 = scheduledWait2.getNextRunMs()) == null) {
                        lValueOf = null;
                    } else {
                        long it4 = nextRunMs2.longValue();
                        lValueOf = Long.valueOf(it4 - nowWallMs);
                    }
                    strWaitChipText = AgentNotificationContentKt.waitChipText(lValueOf);
                    if (strWaitChipText != null) {
                        if (scheduledWait2 != null) {
                            strWaitChipText = scheduledWait2.getRunCounter();
                        } else {
                            strWaitChipText = null;
                        }
                        if (strWaitChipText == null) {
                            shortCritical = strWaitChipText;
                        } else {
                            shortCritical = ToolTextTail.ELLIPSIS;
                        }
                    } else {
                        shortCritical = strWaitChipText;
                    }
                    break;
                case 7:
                    if (asking != null || (expiresAtMs2 = asking.getExpiresAtMs()) == null) {
                        lValueOf2 = null;
                    } else {
                        long it5 = expiresAtMs2.longValue();
                        lValueOf2 = Long.valueOf(it5 - nowWallMs);
                    }
                    shortCritical = AgentNotificationContentKt.askChipText(lValueOf2);
                    break;
                default:
                    shortCritical = AgentNotificationContentKt.chipTimerText(elapsedMs);
                    break;
            }
            applicationContext = getApplicationContext();
            if (applicationContext instanceof MinisApp) {
                minisApp = applicationContext;
            } else {
                minisApp = null;
            }
            if (minisApp != null) {
                it2 = minisApp;
                if (it2.subsystemsReady()) {
                    minisApp2 = minisApp;
                } else {
                    minisApp2 = null;
                }
            } else {
                minisApp2 = null;
            }
            if (minisApp2 != null || (backgroundSettingsRepository = minisApp2.getBackgroundSettingsRepository()) == null || (dynamicIslandEnabled = backgroundSettingsRepository.getDynamicIslandEnabled()) == null || !((Boolean) dynamicIslandEnabled.getValue()).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            boolean dynamicIslandUserEnabled = z;
            dynamicIslandOn = DynamicIslandSupport.INSTANCE.isDynamicIslandActive(this, dynamicIslandUserEnabled);
            if (!dynamicIslandOn && !presenceOnly && Build.VERSION.SDK_INT >= 36) {
                Intrinsics.checkNotNull(pendingIntent);
                Intrinsics.checkNotNull(stopPendingIntent);
                return buildPromotedNotification(titleText, collapsedText, shortCritical, smallIcon, isToolRunning, isCompleted, clock, pendingIntent, stopPendingIntent);
            }
            builder = new NotificationCompat.Builder(this, CHANNEL_ID).setColor(-6587409).setSmallIcon(smallIcon).setContentTitle(titleText).setContentText(collapsedText).setStyle(new NotificationCompat.BigTextStyle().bigText(collapsedText)).setOngoing(true).setShowWhen(clock.getShowWhen()).setWhen(clock.getWhenMs()).setUsesChronometer(clock.getUsesChronometer()).setChronometerCountDown(clock.getCountDown()).setOnlyAlertOnce(true).setContentIntent(pendingIntent).setPriority(-1).setCategory("service");
            Intrinsics.checkNotNullExpressionValue(builder, "setCategory(...)");
            if (!isCompleted) {
                builder.addAction(R.drawable.ic_menu_close_clear_cancel, getString(com.openminis.app.R.string.bg_service_stop_action), stopPendingIntent);
            }
            if (isToolRunning) {
                builder.setProgress(0, 0, true);
            }
            Notification notificationBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            return notificationBuild;
        }
        toolTitle = toolTitle3;
        scheduledFiring = it3;
        toolTitle2 = null;
        firingCounter = toolTitle2;
        switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                if (sessionCount > 0) {
                    string = getString(AgentNotificationContentKt.completedTextResFor(sessionCount), new Object[]{timeString});
                } else {
                    string = getString(AgentNotificationContentKt.completedTextResFor(sessionCount), new Object[]{sessionLabel, timeString});
                }
                break;
            case 2:
                string = getString(com.openminis.app.R.string.bg_service_notification_text_running, new Object[]{sessionLabel, AgentNotificationContentKt.withRunCounter(AgentNotificationContentKt.humanizeToolStatus(toolStatus, toolName), firingCounter)});
                break;
            case 3:
                int i4 = com.openminis.app.R.string.bg_service_notification_text_running;
                String string5 = getString(com.openminis.app.R.string.overlay_thinking);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                string = getString(i4, new Object[]{sessionLabel, AgentNotificationContentKt.withRunCounter(string5, firingCounter)});
                break;
            case 4:
                int i5 = com.openminis.app.R.string.bg_service_notification_text_running;
                String string6 = getString(com.openminis.app.R.string.overlay_streaming);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                string = getString(i5, new Object[]{sessionLabel, AgentNotificationContentKt.withRunCounter(string6, firingCounter)});
                break;
            case 5:
                string = getString(com.openminis.app.R.string.bg_service_notification_text_running, new Object[]{sessionLabel, toolStatus});
                break;
            case 6:
                int i6 = com.openminis.app.R.string.bg_service_notification_text_running;
                String string7 = getString(com.openminis.app.R.string.scheduled_detail_next_run);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                if (scheduledWait2 != null) {
                    runCounter = scheduledWait2.getRunCounter();
                } else {
                    runCounter = null;
                }
                string = getString(i6, new Object[]{sessionLabel, AgentNotificationContentKt.waitStatusText(string7, runCounter)});
                break;
            case 7:
                string = getString(com.openminis.app.R.string.bg_service_notification_text_running, new Object[]{sessionLabel, getString(com.openminis.app.R.string.user_ask_waiting)});
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(string);
        collapsedText = string;
        if (scheduledWait2 != null) {
            nextRunMs = scheduledWait2.getNextRunMs();
        } else {
            nextRunMs = null;
        }
        if (asking != null) {
            expiresAtMs = asking.getExpiresAtMs();
        } else {
            expiresAtMs = null;
        }
        clock = AgentNotificationContentKt.notificationClockFor(phase, runStartWallMs, finishedWallMs, nextRunMs, nowWallMs, presenceOnly, expiresAtMs);
        switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
            case 6:
                if (scheduledWait2 != null) {
                    lValueOf = null;
                } else {
                    lValueOf = null;
                }
                strWaitChipText = AgentNotificationContentKt.waitChipText(lValueOf);
                if (strWaitChipText != null) {
                    if (scheduledWait2 != null) {
                        strWaitChipText = scheduledWait2.getRunCounter();
                    } else {
                        strWaitChipText = null;
                    }
                    if (strWaitChipText == null) {
                        shortCritical = strWaitChipText;
                    } else {
                        shortCritical = ToolTextTail.ELLIPSIS;
                    }
                } else {
                    shortCritical = strWaitChipText;
                }
                break;
            case 7:
                if (asking != null) {
                    lValueOf2 = null;
                } else {
                    lValueOf2 = null;
                }
                shortCritical = AgentNotificationContentKt.askChipText(lValueOf2);
                break;
            default:
                shortCritical = AgentNotificationContentKt.chipTimerText(elapsedMs);
                break;
        }
        applicationContext = getApplicationContext();
        if (applicationContext instanceof MinisApp) {
            minisApp = applicationContext;
        } else {
            minisApp = null;
        }
        if (minisApp != null) {
            it2 = minisApp;
            if (it2.subsystemsReady()) {
                minisApp2 = minisApp;
            } else {
                minisApp2 = null;
            }
        } else {
            minisApp2 = null;
        }
        if (minisApp2 != null) {
            z = false;
        } else {
            z = false;
        }
        boolean dynamicIslandUserEnabled2 = z;
        dynamicIslandOn = DynamicIslandSupport.INSTANCE.isDynamicIslandActive(this, dynamicIslandUserEnabled2);
        if (!dynamicIslandOn) {
        }
        builder = new NotificationCompat.Builder(this, CHANNEL_ID).setColor(-6587409).setSmallIcon(smallIcon).setContentTitle(titleText).setContentText(collapsedText).setStyle(new NotificationCompat.BigTextStyle().bigText(collapsedText)).setOngoing(true).setShowWhen(clock.getShowWhen()).setWhen(clock.getWhenMs()).setUsesChronometer(clock.getUsesChronometer()).setChronometerCountDown(clock.getCountDown()).setOnlyAlertOnce(true).setContentIntent(pendingIntent).setPriority(-1).setCategory("service");
        Intrinsics.checkNotNullExpressionValue(builder, "setCategory(...)");
        if (!isCompleted) {
            builder.addAction(R.drawable.ic_menu_close_clear_cancel, getString(com.openminis.app.R.string.bg_service_stop_action), stopPendingIntent);
        }
        if (isToolRunning) {
            builder.setProgress(0, 0, true);
        }
        Notification notificationBuild2 = builder.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild2, "build(...)");
        return notificationBuild2;
    }

    private final Notification buildPromotedNotification(String titleText, String collapsedText, String shortCritical, int smallIcon, boolean isToolRunning, boolean isCompleted, NotificationClock clock, PendingIntent contentIntent, PendingIntent stopIntent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Notification.ProgressStyle progressTrackerIcon = new Notification.ProgressStyle().addProgressSegment(new Notification.ProgressStyle.Segment(100)).setStyledByProgress(false).setProgressTrackerIcon((Icon) null);
        if (!isToolRunning || isCompleted) {
            z = false;
        } else {
            z = true;
        }
        Notification.Style progress = progressTrackerIcon.setProgressIndeterminate(z).setProgress(isCompleted ? 100 : 0);
        Intrinsics.checkNotNullExpressionValue(progress, "setProgress(...)");
        Notification.Builder builder = new Notification.Builder(this, CHANNEL_ID).setColor(-6587409).setSmallIcon(smallIcon).setContentTitle(titleText).setContentText(collapsedText).setStyle(progress).setOngoing(true).setShowWhen(clock.getShowWhen()).setWhen(clock.getWhenMs()).setUsesChronometer(clock.getUsesChronometer()).setChronometerCountDown(clock.getCountDown()).setOnlyAlertOnce(true).setContentIntent(contentIntent).setColorized(false);
        Intrinsics.checkNotNullExpressionValue(builder, "setColorized(...)");
        builder.setShortCriticalText(shortCritical);
        if (!isCompleted) {
            builder.addAction(new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.ic_menu_close_clear_cancel), getString(com.openminis.app.R.string.bg_service_stop_action), stopIntent).build());
        }
        Bundle $this$buildPromotedNotification_u24lambda_u2423 = new Bundle();
        $this$buildPromotedNotification_u24lambda_u2423.putBoolean(EXTRA_REQUEST_PROMOTED_ONGOING, true);
        builder.addExtras($this$buildPromotedNotification_u24lambda_u2423);
        Notification notification = builder.build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        if (notification.hasPromotableCharacteristics()) {
            Log.d(TAG, "promoted notification OK — hasPromotableCharacteristics=true");
        } else {
            int flags = notification.flags;
            boolean z5 = notification.extras.getBoolean(EXTRA_REQUEST_PROMOTED_ONGOING);
            if ((flags & 2) == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            CharSequence charSequence = notification.extras.getCharSequence("android.title");
            if (charSequence != null && charSequence.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            boolean z6 = !z3;
            if (notification.getSmallIcon() == null) {
                z4 = false;
            } else {
                z4 = true;
            }
            Log.w(TAG, "promoted notification lacks promotable characteristics — diag: requestPromotedOngoing=" + z5 + " FLAG_ONGOING_EVENT=" + z2 + " hasTitle=" + z6 + " smallIcon=" + z4 + " isGroupSummary=" + ((flags & 512) != 0) + " styleTemplate=" + notification.extras.getString("android.template"));
        }
        return notification;
    }
}
