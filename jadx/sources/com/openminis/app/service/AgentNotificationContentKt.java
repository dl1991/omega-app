package com.openminis.app.service;

import androidx.core.app.NotificationCompat;
import com.openminis.app.R;
import com.openminis.app.agent.userask.PendingAsk;
import com.openminis.app.agent.userask.UserAskSettingsSpec;
import com.openminis.app.agent.userask.UserAskState;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.scheduled.ScheduledWait;
import com.openminis.app.ui.chat.ChatToolFormattingKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AgentNotificationContent.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u001a>\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u0000\u001a$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u0003H\u0001\u001a\u001a\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0000\u001a\u001a\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0000\u001a\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a\u001a\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0000\u001aM\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0002\u0010 \u001a\u0018\u0010!\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0000\u001a\u0017\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0002\u0010(\u001a\u0018\u0010)\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u0003H\u0000\u001a7\u0010+\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010,\u001a\u0019\u0010-\u001a\u0004\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0002\u0010(\u001a!\u0010.\u001a\u0004\u0018\u00010\u00142\b\u0010'\u001a\u0004\u0018\u00010\u00142\u0006\u0010/\u001a\u00020\u0003H\u0000¢\u0006\u0002\u00100\u001a\u001a\u00102\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0000\u001a\u001e\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u0001042\b\u00106\u001a\u0004\u0018\u00010\u0005H\u0000\u001a \u00107\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u0014H\u0000\u001a\u0010\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000bH\u0001\"\u000e\u00101\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"resolveAgentPhase", "Lcom/openminis/app/service/AgentPhase;", "isCompleted", "", "toolName", "", "isThinking", "hasActiveSessions", "isScheduledWaiting", "isAwaitingAnswer", "notificationSmallIconFor", "", "phase", "waitHasClock", "toolRowTitle", "toolTitle", "humanizeToolStatus", NotificationCompat.CATEGORY_STATUS, "chipTimerText", "elapsedMs", "", "waitStatusText", "nextRunLabel", "runCounter", "notificationClockFor", "Lcom/openminis/app/service/NotificationClock;", "runStartWallMs", "finishedWallMs", "nextRunWallMs", "nowWallMs", "presenceOnly", "askExpiresWallMs", "(Lcom/openminis/app/service/AgentPhase;JJLjava/lang/Long;JZLjava/lang/Long;)Lcom/openminis/app/service/NotificationClock;", "askingStateFor", "Lcom/openminis/app/service/AskingState;", "asks", "", "Lcom/openminis/app/agent/userask/PendingAsk;", "askChipText", "remainingMs", "(Ljava/lang/Long;)Ljava/lang/String;", "isPresenceOnly", "hasScheduledHold", "clockForPhase", "(Lcom/openminis/app/service/AgentPhase;JJLjava/lang/Long;J)Lcom/openminis/app/service/NotificationClock;", "waitChipText", "waitRefreshDelayMs", "promotedChip", "(Ljava/lang/Long;Z)Ljava/lang/Long;", "WAIT_REFRESH_MARGIN_MS", "withRunCounter", "overlayWaitFor", "Lcom/openminis/app/scheduled/ScheduledWait;", "wait", "capsuleSessionId", "wallClockToElapsedRealtime", "wallMs", "nowElapsedMs", "completedTextResFor", "sessionCount", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgentNotificationContentKt {
    private static final long WAIT_REFRESH_MARGIN_MS = 250;

    /* JADX INFO: compiled from: AgentNotificationContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AgentPhase.values().length];
            try {
                iArr[AgentPhase.WAITING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AgentPhase.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AgentPhase.TOOL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[AgentPhase.THINKING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[AgentPhase.ASKING.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[AgentPhase.GENERATING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[AgentPhase.IDLE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ AgentPhase resolveAgentPhase$default(boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        boolean z6;
        boolean z7;
        if ((i & 16) == 0) {
            z6 = z4;
        } else {
            z6 = false;
        }
        if ((i & 32) == 0) {
            z7 = z5;
        } else {
            z7 = false;
        }
        return resolveAgentPhase(z, str, z2, z3, z6, z7);
    }

    public static final AgentPhase resolveAgentPhase(boolean isCompleted, String toolName, boolean isThinking, boolean hasActiveSessions, boolean isScheduledWaiting, boolean isAwaitingAnswer) {
        if (isAwaitingAnswer) {
            return AgentPhase.ASKING;
        }
        if (isScheduledWaiting && !hasActiveSessions) {
            return AgentPhase.WAITING;
        }
        if (isCompleted) {
            return AgentPhase.COMPLETED;
        }
        if (toolName != null) {
            return AgentPhase.TOOL;
        }
        if (hasActiveSessions) {
            return isThinking ? AgentPhase.THINKING : AgentPhase.GENERATING;
        }
        return AgentPhase.IDLE;
    }

    public static /* synthetic */ int notificationSmallIconFor$default(AgentPhase agentPhase, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return notificationSmallIconFor(agentPhase, str, z);
    }

    public static final int notificationSmallIconFor(AgentPhase phase, String toolName, boolean waitHasClock) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
            case 1:
                return waitHasClock ? R.drawable.ic_notification_scheduled : R.drawable.ic_notification_hourglass;
            case 2:
                return R.drawable.ic_notification_completed;
            case 3:
                return ChatToolFormattingKt.toolIconResFor(toolName);
            case 4:
                return R.drawable.ic_tool_psychology;
            case 5:
                return R.drawable.ic_notification_question;
            case 6:
            case 7:
                return R.drawable.ic_launcher_monochrome;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String toolRowTitle(String toolName, String toolTitle) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        if (toolTitle != null) {
            String str = !StringsKt.isBlank(toolTitle) ? toolTitle : null;
            if (str != null) {
                return str;
            }
        }
        return ChatToolFormattingKt.friendlyToolTitleFor(toolName);
    }

    public static final String humanizeToolStatus(String status, String toolName) {
        Intrinsics.checkNotNullParameter(status, "status");
        return (toolName != null && Intrinsics.areEqual(status, new StringBuilder().append("Running: ").append(toolName).toString())) ? ChatToolFormattingKt.friendlyToolTitleFor(toolName) : status;
    }

    public static final String chipTimerText(long elapsedMs) {
        String str;
        long total = RangesKt.coerceAtLeast(elapsedMs / ((long) 1000), 0L);
        long j = 3600;
        long h = total / j;
        long j2 = 60;
        long m = (total % j) / j2;
        long s = total % j2;
        if (h > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(h), Long.valueOf(m), Long.valueOf(s)}, 3));
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(m), Long.valueOf(s)}, 2));
        }
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String waitStatusText(String nextRunLabel, String runCounter) {
        String it;
        Intrinsics.checkNotNullParameter(nextRunLabel, "nextRunLabel");
        return (runCounter == null || (it = new StringBuilder().append(nextRunLabel).append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(runCounter).toString()) == null) ? nextRunLabel : it;
    }

    public static /* synthetic */ NotificationClock notificationClockFor$default(AgentPhase agentPhase, long j, long j2, Long l, long j3, boolean z, Long l2, int i, Object obj) {
        boolean z2;
        Long l3;
        if ((i & 32) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        if ((i & 64) == 0) {
            l3 = l2;
        } else {
            l3 = null;
        }
        return notificationClockFor(agentPhase, j, j2, l, j3, z2, l3);
    }

    public static final NotificationClock notificationClockFor(AgentPhase phase, long runStartWallMs, long finishedWallMs, Long nextRunWallMs, long nowWallMs, boolean presenceOnly, Long askExpiresWallMs) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        if (presenceOnly) {
            return new NotificationClock(false, nowWallMs, false, false);
        }
        return phase == AgentPhase.ASKING ? clockForPhase(AgentPhase.WAITING, runStartWallMs, finishedWallMs, askExpiresWallMs, nowWallMs) : clockForPhase(phase, runStartWallMs, finishedWallMs, nextRunWallMs, nowWallMs);
    }

    public static final AskingState askingStateFor(Collection<PendingAsk> asks) {
        Intrinsics.checkNotNullParameter(asks, "asks");
        Collection<PendingAsk> $this$filter$iv = asks;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((PendingAsk) element$iv$iv).getState() == UserAskState.PENDING) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final Comparator comparatorNullsLast = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
        PendingAsk it = (PendingAsk) CollectionsKt.minWithOrNull((List) destination$iv$iv, new Comparator() { // from class: com.openminis.app.service.AgentNotificationContentKt$askingStateFor$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                PendingAsk it2 = (PendingAsk) t;
                PendingAsk it3 = (PendingAsk) t2;
                return comparatorNullsLast.compare(it2.getExpiresAtMs(), it3.getExpiresAtMs());
            }
        });
        String str = null;
        if (it == null) {
            return null;
        }
        String t = it.getSessionTitle();
        if (t != null && !StringsKt.isBlank(t)) {
            str = t;
        }
        return new AskingState(str, it.getExpiresAtMs());
    }

    public static final String askChipText(Long remainingMs) {
        if (remainingMs == null) {
            return "?";
        }
        if (remainingMs.longValue() < 3600000) {
            return chipTimerText(RangesKt.coerceAtLeast(remainingMs.longValue(), 0L));
        }
        String strWaitChipText = waitChipText(remainingMs);
        return strWaitChipText == null ? "?" : strWaitChipText;
    }

    public static final boolean isPresenceOnly(AgentPhase phase, boolean hasScheduledHold) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        return phase == AgentPhase.IDLE && !hasScheduledHold;
    }

    private static final NotificationClock clockForPhase(AgentPhase phase, long runStartWallMs, long finishedWallMs, Long nextRunWallMs, long nowWallMs) {
        switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
            case 1:
                if (nextRunWallMs != null && nextRunWallMs.longValue() > nowWallMs) {
                    return new NotificationClock(true, nextRunWallMs.longValue(), true, true);
                }
                return new NotificationClock(false, nowWallMs, false, false);
            case 2:
                return new NotificationClock(true, finishedWallMs, false, false);
            default:
                return new NotificationClock(true, runStartWallMs, true, false);
        }
    }

    public static final String waitChipText(Long remainingMs) {
        if (remainingMs == null || remainingMs.longValue() <= 0) {
            return null;
        }
        long minutes = (remainingMs.longValue() + ((long) 59999)) / ((long) 60000);
        if (minutes < 60) {
            return minutes + "m";
        }
        if (minutes < 1440) {
            long j = 60;
            return (minutes / j) + "h" + (minutes % j) + "m";
        }
        long j2 = UserAskSettingsSpec.MAX_TIMEOUT_MINUTES;
        return (minutes / j2) + "d" + ((minutes % j2) / ((long) 60)) + "h";
    }

    public static final Long waitRefreshDelayMs(Long remainingMs, boolean promotedChip) {
        if (remainingMs == null || remainingMs.longValue() <= 0) {
            return null;
        }
        if (!promotedChip) {
            return Long.valueOf(remainingMs.longValue() + 250);
        }
        long toBoundary = remainingMs.longValue() % ((long) 60000);
        return Long.valueOf((toBoundary == 0 ? 60000L : toBoundary) + 250);
    }

    public static final String withRunCounter(String status, String runCounter) {
        String it;
        Intrinsics.checkNotNullParameter(status, "status");
        return (runCounter == null || (it = new StringBuilder().append(status).append(ScheduledTaskDetailModel.CARD_SEPARATOR).append(runCounter).toString()) == null) ? status : it;
    }

    public static final ScheduledWait overlayWaitFor(ScheduledWait wait, String capsuleSessionId) {
        if (wait != null) {
            if (capsuleSessionId == null || Intrinsics.areEqual(wait.getSessionId(), capsuleSessionId)) {
                return wait;
            }
            return null;
        }
        return null;
    }

    public static final long wallClockToElapsedRealtime(long wallMs, long nowWallMs, long nowElapsedMs) {
        return (wallMs - nowWallMs) + nowElapsedMs;
    }

    public static final int completedTextResFor(int sessionCount) {
        return sessionCount > 0 ? R.string.bg_service_notification_text_completed : R.string.bg_service_notification_text_completed_no_count;
    }
}
