package com.openminis.app.scheduled;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.ContextOffload;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\tDEFGHIJKLB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007J \u0010\r\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J(\u0010\u0013\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J'\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u0017J0\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000f\u001a\u00020\u0007Jz\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 26\u0010!\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u001c0\"2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c0(2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001c0(J\u000e\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u0011JS\u0010-\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u00072!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\u001c0(J\u001a\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u000205042\u0006\u00106\u001a\u00020\u0011J\u000e\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011J\u000e\u00109\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ \u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u0005040\u00192\u0006\u0010<\u001a\u00020\u0011J\u0018\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0018\u0010A\u001a\u00020\u001c2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel;", "", "<init>", "()V", "REMAINING_WALK_CAP", "", "isFireRunning", "", MainScreenWatch.KEY_TASK, "Lcom/openminis/app/scheduled/ScheduledTask;", "marker", "Lcom/openminis/app/scheduled/ScheduledTaskMarker;", "hostStreaming", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Status;", "fireRunning", MainScreenWatch.KEY_NOW, "", "windowEnded", NotificationCompat.CATEGORY_PROGRESS, "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Progress;", "countFires", "currentIndex", "(Lcom/openminis/app/scheduled/ScheduledTask;Lcom/openminis/app/scheduled/ScheduledTaskMarker;Z)Ljava/lang/Integer;", "history", "", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$FireRow;", "hostSessionId", "", "WEEK_ORDER", "triggerText", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$TriggerPhrases;", "formatTime", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "hour", "minute", "upstreamName", "Lkotlin/Function1;", "formatDate", "formatDuration", "sec", "CARD_SEPARATOR", "cardSubline", RemoteStatus.CANCELLED, "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$CardPhrases;", "live", "relative", "atMs", "relativeUnit", "Lkotlin/Pair;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$RelativeUnit;", "seconds", "nextTickMs", "waitMs", "isLastFire", "durationParts", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$DurationUnit;", "totalSeconds", "delivery", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery;", "mode", "Lcom/openminis/app/scheduled/ScheduledTargetMode;", "cleanPrompt", "LEADING_NOTE", "Lkotlin/text/Regex;", "Status", "FireState", "FireRow", "Progress", "TriggerPhrases", "CardPhrases", "RelativeUnit", "DurationUnit", "Delivery", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledTaskDetailModel {
    public static final String CARD_SEPARATOR = " · ";
    private static final int REMAINING_WALK_CAP = 1000;
    public static final ScheduledTaskDetailModel INSTANCE = new ScheduledTaskDetailModel();
    private static final List<Integer> WEEK_ORDER = CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 4, 5, 6, 7, 1});
    private static final Regex LEADING_NOTE = new Regex("^\\[(?:Scheduled task\\b|This task's first step already ran\\b)[^\\]]*]");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ScheduledTriggerKind.values().length];
            try {
                iArr[ScheduledTriggerKind.AFTER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScheduledTriggerKind.INTERVAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScheduledTriggerKind.ON_COMPLETION.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ScheduledTriggerKind.CALENDAR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ScheduledRepeatMode.values().length];
            try {
                iArr2[ScheduledRepeatMode.ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ScheduledRepeatMode.DAILY.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[ScheduledRepeatMode.WEEKDAYS.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[ScheduledRepeatMode.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ScheduledTaskDetailModel() {
    }

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Status;", "", "<init>", "(Ljava/lang/String;I)V", DebugCoroutineInfoImplKt.RUNNING, "WAITING", "COMPLETED", "FAILED", "DISABLED", "DELETED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Status {
        RUNNING,
        WAITING,
        COMPLETED,
        FAILED,
        DISABLED,
        DELETED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$FireState;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "FAILED", DebugCoroutineInfoImplKt.RUNNING, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum FireState {
        OK,
        FAILED,
        RUNNING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<FireState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003JS\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019¨\u0006'"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$FireRow;", "", "index", "", "firedAt", "", "sessionId", "", "state", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$FireState;", "preview", "isCurrent", "", "inOtherSession", "<init>", "(IJLjava/lang/String;Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$FireState;Ljava/lang/String;ZZ)V", "getIndex", "()I", "getFiredAt", "()J", "getSessionId", "()Ljava/lang/String;", "getState", "()Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$FireState;", "getPreview", "()Z", "getInOtherSession", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FireRow {
        public static final int $stable = 0;
        private final long firedAt;
        private final boolean inOtherSession;
        private final int index;
        private final boolean isCurrent;
        private final String preview;
        private final String sessionId;
        private final FireState state;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getFiredAt() {
            return this.firedAt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final FireState getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPreview() {
            return this.preview;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsCurrent() {
            return this.isCurrent;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getInOtherSession() {
            return this.inOtherSession;
        }

        public final FireRow copy(int index, long firedAt, String sessionId, FireState state, String preview, boolean isCurrent, boolean inOtherSession) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new FireRow(index, firedAt, sessionId, state, preview, isCurrent, inOtherSession);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FireRow)) {
                return false;
            }
            FireRow fireRow = (FireRow) other;
            return this.index == fireRow.index && this.firedAt == fireRow.firedAt && Intrinsics.areEqual(this.sessionId, fireRow.sessionId) && this.state == fireRow.state && Intrinsics.areEqual(this.preview, fireRow.preview) && this.isCurrent == fireRow.isCurrent && this.inOtherSession == fireRow.inOtherSession;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.index) * 31) + Long.hashCode(this.firedAt)) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode())) * 31) + this.state.hashCode()) * 31) + (this.preview != null ? this.preview.hashCode() : 0)) * 31) + Boolean.hashCode(this.isCurrent)) * 31) + Boolean.hashCode(this.inOtherSession);
        }

        public String toString() {
            return "FireRow(index=" + this.index + ", firedAt=" + this.firedAt + ", sessionId=" + this.sessionId + ", state=" + this.state + ", preview=" + this.preview + ", isCurrent=" + this.isCurrent + ", inOtherSession=" + this.inOtherSession + ")";
        }

        public FireRow(int index, long firedAt, String sessionId, FireState state, String preview, boolean isCurrent, boolean inOtherSession) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.index = index;
            this.firedAt = firedAt;
            this.sessionId = sessionId;
            this.state = state;
            this.preview = preview;
            this.isCurrent = isCurrent;
            this.inOtherSession = inOtherSession;
        }

        public final int getIndex() {
            return this.index;
        }

        public final long getFiredAt() {
            return this.firedAt;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final FireState getState() {
            return this.state;
        }

        public final String getPreview() {
            return this.preview;
        }

        public final boolean isCurrent() {
            return this.isCurrent;
        }

        public final boolean getInOtherSession() {
            return this.inOtherSession;
        }
    }

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JH\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Progress;", "", "currentIndex", "", "total", "remaining", "nextFireAt", "", "firesSoFar", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;I)V", "getCurrentIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotal", "getRemaining", "getNextFireAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFiresSoFar", "()I", "visible", "", "getVisible", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;I)Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Progress;", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Progress {
        public static final int $stable = 0;
        private final Integer currentIndex;
        private final int firesSoFar;
        private final Long nextFireAt;
        private final Integer remaining;
        private final Integer total;

        public static /* synthetic */ Progress copy$default(Progress progress, Integer num, Integer num2, Integer num3, Long l, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = progress.currentIndex;
            }
            if ((i2 & 2) != 0) {
                num2 = progress.total;
            }
            Integer num4 = num2;
            if ((i2 & 4) != 0) {
                num3 = progress.remaining;
            }
            Integer num5 = num3;
            if ((i2 & 8) != 0) {
                l = progress.nextFireAt;
            }
            Long l2 = l;
            if ((i2 & 16) != 0) {
                i = progress.firesSoFar;
            }
            return progress.copy(num, num4, num5, l2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getCurrentIndex() {
            return this.currentIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getRemaining() {
            return this.remaining;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getNextFireAt() {
            return this.nextFireAt;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getFiresSoFar() {
            return this.firesSoFar;
        }

        public final Progress copy(Integer currentIndex, Integer total, Integer remaining, Long nextFireAt, int firesSoFar) {
            return new Progress(currentIndex, total, remaining, nextFireAt, firesSoFar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Progress)) {
                return false;
            }
            Progress progress = (Progress) other;
            return Intrinsics.areEqual(this.currentIndex, progress.currentIndex) && Intrinsics.areEqual(this.total, progress.total) && Intrinsics.areEqual(this.remaining, progress.remaining) && Intrinsics.areEqual(this.nextFireAt, progress.nextFireAt) && this.firesSoFar == progress.firesSoFar;
        }

        public int hashCode() {
            return ((((((((this.currentIndex == null ? 0 : this.currentIndex.hashCode()) * 31) + (this.total == null ? 0 : this.total.hashCode())) * 31) + (this.remaining == null ? 0 : this.remaining.hashCode())) * 31) + (this.nextFireAt != null ? this.nextFireAt.hashCode() : 0)) * 31) + Integer.hashCode(this.firesSoFar);
        }

        public String toString() {
            return "Progress(currentIndex=" + this.currentIndex + ", total=" + this.total + ", remaining=" + this.remaining + ", nextFireAt=" + this.nextFireAt + ", firesSoFar=" + this.firesSoFar + ")";
        }

        public Progress(Integer currentIndex, Integer total, Integer remaining, Long nextFireAt, int firesSoFar) {
            this.currentIndex = currentIndex;
            this.total = total;
            this.remaining = remaining;
            this.nextFireAt = nextFireAt;
            this.firesSoFar = firesSoFar;
        }

        public final Integer getCurrentIndex() {
            return this.currentIndex;
        }

        public final Integer getTotal() {
            return this.total;
        }

        public final Integer getRemaining() {
            return this.remaining;
        }

        public final Long getNextFireAt() {
            return this.nextFireAt;
        }

        public final int getFiresSoFar() {
            return this.firesSoFar;
        }

        public final boolean getVisible() {
            return (this.currentIndex == null && this.total == null) ? false : true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    public final boolean isFireRunning(ScheduledTask task, ScheduledTaskMarker marker, boolean hostStreaming) {
        boolean recorded;
        Iterable runHistory;
        boolean z;
        Intrinsics.checkNotNullParameter(marker, "marker");
        Long firedAtMs = marker.getFiredAtMs();
        if (firedAtMs == null) {
            return false;
        }
        long firedAt = firedAtMs.longValue();
        if (task == null || (runHistory = task.getRunHistory()) == null) {
            recorded = false;
        } else {
            Iterable $this$any$iv = runHistory;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        ScheduledRun it2 = (ScheduledRun) element$iv;
                        if (it2.getFiredAt() == firedAt) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                recorded = true;
            } else {
                recorded = false;
            }
        }
        return !recorded && hostStreaming;
    }

    public final Status status(ScheduledTask task, boolean fireRunning, long now) {
        if (task == null) {
            return Status.DELETED;
        }
        if (fireRunning) {
            return Status.RUNNING;
        }
        Long next = task.nextTriggerMs(now);
        if (task.isOneShot()) {
            boolean waiting = next != null || task.getTriggerKind() == ScheduledTriggerKind.ON_COMPLETION;
            if (task.getEnabled() && waiting) {
                return Status.WAITING;
            }
            ScheduledRun last = (ScheduledRun) CollectionsKt.firstOrNull((List) task.getRunHistory());
            if (last == null) {
                return Status.DISABLED;
            }
            return last.getOk() ? Status.COMPLETED : Status.FAILED;
        }
        boolean waiting2 = task.getEnabled();
        if (waiting2) {
            return next != null ? Status.WAITING : Status.COMPLETED;
        }
        return windowEnded(task, now) ? Status.COMPLETED : Status.DISABLED;
    }

    private final boolean windowEnded(ScheduledTask task, long now) {
        Integer remainingFires = task.getRemainingFires();
        return (remainingFires != null && remainingFires.intValue() == 0) || (task.getEndDateMs() != null && task.copy((872415231 & 1) != 0 ? task.id : null, (872415231 & 2) != 0 ? task.label : null, (872415231 & 4) != 0 ? task.timeOfDayHour : 0, (872415231 & 8) != 0 ? task.timeOfDayMinute : 0, (872415231 & 16) != 0 ? task.repeatMode : null, (872415231 & 32) != 0 ? task.customDays : null, (872415231 & 64) != 0 ? task.prompt : null, (872415231 & 128) != 0 ? task.targetMode : null, (872415231 & 256) != 0 ? task.modelId : null, (872415231 & 512) != 0 ? task.modelBinding : null, (872415231 & 1024) != 0 ? task.thinkingLevel : null, (872415231 & 2048) != 0 ? task.prefillToolCall : null, (872415231 & 4096) != 0 ? task.enabled : true, (872415231 & 8192) != 0 ? task.createdAt : 0L, (872415231 & 16384) != 0 ? task.startDateMs : null, (32768 & 872415231) != 0 ? task.endDateMs : null, (872415231 & 65536) != 0 ? task.lastFiredAt : null, (872415231 & 131072) != 0 ? task.lastResultPreview : null, (872415231 & 262144) != 0 ? task.lastResultSessionId : null, (872415231 & 524288) != 0 ? task.runHistory : null, (872415231 & 1048576) != 0 ? task.fireCount : null, (872415231 & 2097152) != 0 ? task.triggerKind : null, (872415231 & 4194304) != 0 ? task.delaySec : null, (872415231 & 8388608) != 0 ? task.intervalSec : null, (872415231 & 16777216) != 0 ? task.maxFires : null, (872415231 & 33554432) != 0 ? task.onCompletionOf : null, (872415231 & 67108864) != 0 ? task.anchorMs : null, (872415231 & 134217728) != 0 ? task.triggeredCount : null, (872415231 & 268435456) != 0 ? task.creatorSessionId : null, (872415231 & 536870912) != 0 ? task.runNowSlotMs : null).nextTriggerMs(now) == null);
    }

    public final Progress progress(ScheduledTask task, ScheduledTaskMarker marker, boolean fireRunning, long now) {
        Integer numValueOf;
        Integer num;
        Intrinsics.checkNotNullParameter(marker, "marker");
        if (task == null) {
            return new Progress(null, null, null, null, 0);
        }
        int firesSoFar = task.getFiresSoFar();
        Long lNextTriggerMs = task.getEnabled() ? task.nextTriggerMs(now) : null;
        boolean z = true;
        if (task.getTriggerKind() == ScheduledTriggerKind.ON_COMPLETION) {
            numValueOf = Integer.valueOf(task.getEnabled() ? 1 : 0);
        } else if (lNextTriggerMs == null) {
            numValueOf = 0;
        } else if (task.isOneShot()) {
            numValueOf = 1;
        } else if (task.getTriggerKind() == ScheduledTriggerKind.INTERVAL) {
            numValueOf = task.getRemainingFires();
        } else {
            numValueOf = task.getEndDateMs() == null ? null : Integer.valueOf(countFires(task, now));
        }
        if (numValueOf != null) {
            Integer numValueOf2 = Integer.valueOf(firesSoFar + (fireRunning ? 1 : 0) + numValueOf.intValue());
            numValueOf2.intValue();
            if (!task.isOneShot() && task.getEndDateMs() == null && (task.getTriggerKind() != ScheduledTriggerKind.INTERVAL || task.getMaxFires() == null)) {
                z = false;
            }
            num = z ? numValueOf2 : null;
        } else {
            num = null;
        }
        return new Progress(currentIndex(task, marker, fireRunning), num, numValueOf, lNextTriggerMs, firesSoFar);
    }

    private final int countFires(ScheduledTask task, long now) {
        int n = 0;
        Long lNextTriggerMs = task.nextTriggerMs(now);
        if (lNextTriggerMs == null) {
            return 0;
        }
        long t = lNextTriggerMs.longValue();
        while (n < 1000) {
            n++;
            Long lNextTriggerMs2 = task.nextTriggerMs(60000 + t);
            if (lNextTriggerMs2 == null) {
                break;
            }
            t = lNextTriggerMs2.longValue();
        }
        return n;
    }

    private final Integer currentIndex(ScheduledTask task, ScheduledTaskMarker marker, boolean fireRunning) {
        Long firedAtMs = marker.getFiredAtMs();
        if (firedAtMs == null) {
            return null;
        }
        long firedAt = firedAtMs.longValue();
        int index$iv = 0;
        Iterator<ScheduledRun> it = task.getRunHistory().iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                ScheduledRun it2 = (ScheduledRun) item$iv;
                if (it2.getFiredAt() == firedAt) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int pos = index$iv;
        if (pos >= 0) {
            return Integer.valueOf(task.getFiresSoFar() - pos);
        }
        if (fireRunning) {
            return Integer.valueOf(task.getFiresSoFar() + 1);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    public final List<FireRow> history(ScheduledTask task, ScheduledTaskMarker marker, String hostSessionId, boolean fireRunning) {
        List<ScheduledRun> listEmptyList;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(marker, "marker");
        if (task == null || (listEmptyList = task.getRunHistory()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<ScheduledRun> list = listEmptyList;
        int fired = task != null ? task.getFiresSoFar() : list.size();
        List<ScheduledRun> $this$mapIndexed$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ScheduledRun run = (ScheduledRun) item$iv$iv;
            int i = fired - index$iv$iv;
            long firedAt = run.getFiredAt();
            String sessionId = run.getSessionId();
            FireState fireState = run.getOk() ? FireState.OK : FireState.FAILED;
            String preview = run.getPreview();
            if (marker.getFiredAtMs() != null) {
                long firedAt2 = run.getFiredAt();
                Long firedAtMs = marker.getFiredAtMs();
                if (firedAtMs != null && firedAt2 == firedAtMs.longValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            destination$iv$iv.add(new FireRow(i, firedAt, sessionId, fireState, preview, z2, (run.getSessionId() == null || hostSessionId == null || Intrinsics.areEqual(run.getSessionId(), hostSessionId)) ? false : true));
            index$iv$iv = index$iv$iv2;
        }
        List rows = (List) destination$iv$iv;
        Long runningAt = marker.getFiredAtMs();
        if (fireRunning && runningAt != null) {
            List $this$any$iv = rows;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    FireRow it2 = (FireRow) element$iv;
                    if (runningAt != null && it2.getFiredAt() == runningAt.longValue()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                FireRow live = new FireRow(fired + 1, runningAt.longValue(), hostSessionId, FireState.RUNNING, null, true, false);
                return CollectionsKt.plus((Collection) CollectionsKt.listOf(live), (Iterable) rows);
            }
        }
        return rows;
    }

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0087\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00063"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$TriggerPhrases;", "", "once", "", "daily", "weekdays", "weekly", "daySeparator", "dayNames", "", MainScreenWatch.KEY_FROM, "until", "window", "interval", "intervalCount", "onCompletion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOnce", "()Ljava/lang/String;", "getDaily", "getWeekdays", "getWeekly", "getDaySeparator", "getDayNames", "()Ljava/util/List;", "getFrom", "getUntil", "getWindow", "getInterval", "getIntervalCount", "getOnCompletion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TriggerPhrases {
        public static final int $stable = 8;
        private final String daily;
        private final List<String> dayNames;
        private final String daySeparator;
        private final String from;
        private final String interval;
        private final String intervalCount;
        private final String onCompletion;
        private final String once;
        private final String until;
        private final String weekdays;
        private final String weekly;
        private final String window;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOnce() {
            return this.once;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getInterval() {
            return this.interval;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getIntervalCount() {
            return this.intervalCount;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getOnCompletion() {
            return this.onCompletion;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDaily() {
            return this.daily;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getWeekdays() {
            return this.weekdays;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getWeekly() {
            return this.weekly;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDaySeparator() {
            return this.daySeparator;
        }

        public final List<String> component6() {
            return this.dayNames;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getUntil() {
            return this.until;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getWindow() {
            return this.window;
        }

        public final TriggerPhrases copy(String once, String daily, String weekdays, String weekly, String daySeparator, List<String> dayNames, String from, String until, String window, String interval, String intervalCount, String onCompletion) {
            Intrinsics.checkNotNullParameter(once, "once");
            Intrinsics.checkNotNullParameter(daily, "daily");
            Intrinsics.checkNotNullParameter(weekdays, "weekdays");
            Intrinsics.checkNotNullParameter(weekly, "weekly");
            Intrinsics.checkNotNullParameter(daySeparator, "daySeparator");
            Intrinsics.checkNotNullParameter(dayNames, "dayNames");
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(until, "until");
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(interval, "interval");
            Intrinsics.checkNotNullParameter(intervalCount, "intervalCount");
            Intrinsics.checkNotNullParameter(onCompletion, "onCompletion");
            return new TriggerPhrases(once, daily, weekdays, weekly, daySeparator, dayNames, from, until, window, interval, intervalCount, onCompletion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TriggerPhrases)) {
                return false;
            }
            TriggerPhrases triggerPhrases = (TriggerPhrases) other;
            return Intrinsics.areEqual(this.once, triggerPhrases.once) && Intrinsics.areEqual(this.daily, triggerPhrases.daily) && Intrinsics.areEqual(this.weekdays, triggerPhrases.weekdays) && Intrinsics.areEqual(this.weekly, triggerPhrases.weekly) && Intrinsics.areEqual(this.daySeparator, triggerPhrases.daySeparator) && Intrinsics.areEqual(this.dayNames, triggerPhrases.dayNames) && Intrinsics.areEqual(this.from, triggerPhrases.from) && Intrinsics.areEqual(this.until, triggerPhrases.until) && Intrinsics.areEqual(this.window, triggerPhrases.window) && Intrinsics.areEqual(this.interval, triggerPhrases.interval) && Intrinsics.areEqual(this.intervalCount, triggerPhrases.intervalCount) && Intrinsics.areEqual(this.onCompletion, triggerPhrases.onCompletion);
        }

        public int hashCode() {
            return (((((((((((((((((((((this.once.hashCode() * 31) + this.daily.hashCode()) * 31) + this.weekdays.hashCode()) * 31) + this.weekly.hashCode()) * 31) + this.daySeparator.hashCode()) * 31) + this.dayNames.hashCode()) * 31) + this.from.hashCode()) * 31) + this.until.hashCode()) * 31) + this.window.hashCode()) * 31) + this.interval.hashCode()) * 31) + this.intervalCount.hashCode()) * 31) + this.onCompletion.hashCode();
        }

        public String toString() {
            return "TriggerPhrases(once=" + this.once + ", daily=" + this.daily + ", weekdays=" + this.weekdays + ", weekly=" + this.weekly + ", daySeparator=" + this.daySeparator + ", dayNames=" + this.dayNames + ", from=" + this.from + ", until=" + this.until + ", window=" + this.window + ", interval=" + this.interval + ", intervalCount=" + this.intervalCount + ", onCompletion=" + this.onCompletion + ")";
        }

        public TriggerPhrases(String once, String daily, String weekdays, String weekly, String daySeparator, List<String> dayNames, String from, String until, String window, String interval, String intervalCount, String onCompletion) {
            Intrinsics.checkNotNullParameter(once, "once");
            Intrinsics.checkNotNullParameter(daily, "daily");
            Intrinsics.checkNotNullParameter(weekdays, "weekdays");
            Intrinsics.checkNotNullParameter(weekly, "weekly");
            Intrinsics.checkNotNullParameter(daySeparator, "daySeparator");
            Intrinsics.checkNotNullParameter(dayNames, "dayNames");
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(until, "until");
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(interval, "interval");
            Intrinsics.checkNotNullParameter(intervalCount, "intervalCount");
            Intrinsics.checkNotNullParameter(onCompletion, "onCompletion");
            this.once = once;
            this.daily = daily;
            this.weekdays = weekdays;
            this.weekly = weekly;
            this.daySeparator = daySeparator;
            this.dayNames = dayNames;
            this.from = from;
            this.until = until;
            this.window = window;
            this.interval = interval;
            this.intervalCount = intervalCount;
            this.onCompletion = onCompletion;
        }

        public /* synthetic */ TriggerPhrases(String str, String str2, String str3, String str4, String str5, List list, String str6, String str7, String str8, String str9, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, list, str6, str7, str8, (i & 512) != 0 ? "Every %1$s" : str9, (i & 1024) != 0 ? "Every %1$s · %2$d times" : str10, (i & 2048) != 0 ? "When “%1$s” finishes" : str11);
        }

        public final String getOnce() {
            return this.once;
        }

        public final String getDaily() {
            return this.daily;
        }

        public final String getWeekdays() {
            return this.weekdays;
        }

        public final String getWeekly() {
            return this.weekly;
        }

        public final String getDaySeparator() {
            return this.daySeparator;
        }

        public final List<String> getDayNames() {
            return this.dayNames;
        }

        public final String getFrom() {
            return this.from;
        }

        public final String getUntil() {
            return this.until;
        }

        public final String getWindow() {
            return this.window;
        }

        public final String getInterval() {
            return this.interval;
        }

        public final String getIntervalCount() {
            return this.intervalCount;
        }

        public final String getOnCompletion() {
            return this.onCompletion;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String triggerText$default(ScheduledTaskDetailModel scheduledTaskDetailModel, ScheduledTask scheduledTask, TriggerPhrases triggerPhrases, Function2 function2, Function1 function1, Function1 function3, int i, Object obj) {
        Function1 function4;
        if ((i & 8) == 0) {
            function4 = function1;
        } else {
            function4 = new Function1() { // from class: com.openminis.app.scheduled.ScheduledTaskDetailModel.triggerText.1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            };
        }
        return scheduledTaskDetailModel.triggerText(scheduledTask, triggerPhrases, function2, function4, function3);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0137  */
    public final String triggerText(ScheduledTask task, final TriggerPhrases p, Function2<? super Integer, ? super Integer, String> formatTime, Function1<? super String, String> upstreamName, Function1<? super Long, String> formatDate) {
        String at;
        String str;
        String window;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(formatTime, "formatTime");
        Intrinsics.checkNotNullParameter(upstreamName, "upstreamName");
        Intrinsics.checkNotNullParameter(formatDate, "formatDate");
        switch (WhenMappings.$EnumSwitchMapping$0[task.getTriggerKind().ordinal()]) {
            case 1:
                Long anchorMs = task.getAnchorMs();
                long jLongValue = anchorMs != null ? anchorMs.longValue() : task.getCreatedAt();
                Long delaySec = task.getDelaySec();
                long at2 = jLongValue + ((delaySec != null ? delaySec.longValue() : 0L) * ((long) 1000));
                Calendar cal = Calendar.getInstance();
                cal.setTimeInMillis(at2);
                String str2 = String.format(p.getOnce(), Arrays.copyOf(new Object[]{((Object) formatDate.invoke(Long.valueOf(at2))) + StringUtils.SPACE + ((Object) formatTime.invoke(Integer.valueOf(cal.get(11)), Integer.valueOf(cal.get(12))))}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            case 2:
                Long intervalSec = task.getIntervalSec();
                String every = formatDuration(intervalSec != null ? intervalSec.longValue() : 0L);
                Integer maxFires = task.getMaxFires();
                if (maxFires != null) {
                    int it = maxFires.intValue();
                    String str3 = String.format(p.getIntervalCount(), Arrays.copyOf(new Object[]{every, Integer.valueOf(it)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    if (str3 != null) {
                        return str3;
                    }
                }
                String str4 = String.format(p.getInterval(), Arrays.copyOf(new Object[]{every}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                return str4;
            case 3:
                String of = task.getOnCompletionOf();
                if (of == null) {
                    of = "";
                }
                String onCompletion = p.getOnCompletion();
                String strInvoke = upstreamName.invoke(of);
                if (strInvoke == null) {
                    strInvoke = StringsKt.take(of, 8);
                }
                String str5 = String.format(onCompletion, Arrays.copyOf(new Object[]{strInvoke}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                return str5;
            case 4:
                String time = formatTime.invoke(Integer.valueOf(task.getTimeOfDayHour()), Integer.valueOf(task.getTimeOfDayMinute()));
                switch (WhenMappings.$EnumSwitchMapping$1[task.getRepeatMode().ordinal()]) {
                    case 1:
                        Long startDateMs = task.getStartDateMs();
                        if (startDateMs != null) {
                            long it2 = startDateMs.longValue();
                            at = ((Object) formatDate.invoke(Long.valueOf(it2))) + StringUtils.SPACE + time;
                            if (at == null) {
                                at = time;
                            }
                        } else {
                            at = time;
                        }
                        str = String.format(p.getOnce(), Arrays.copyOf(new Object[]{at}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        break;
                    case 2:
                        str = String.format(p.getDaily(), Arrays.copyOf(new Object[]{time}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        break;
                    case 3:
                        str = String.format(p.getWeekdays(), Arrays.copyOf(new Object[]{time}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        break;
                    case 4:
                        Iterable $this$filter$iv = WEEK_ORDER;
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            int it3 = ((Number) element$iv$iv).intValue();
                            if (task.getCustomDays().contains(Integer.valueOf(it3))) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        String days = CollectionsKt.joinToString$default((List) destination$iv$iv, p.getDaySeparator(), null, null, 0, null, new Function1() { // from class: com.openminis.app.scheduled.ScheduledTaskDetailModel$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ScheduledTaskDetailModel.triggerText$lambda$10(p, ((Integer) obj).intValue());
                            }
                        }, 30, null);
                        str = String.format(p.getWeekly(), Arrays.copyOf(new Object[]{days, time}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                String at3 = str;
                if (task.getRepeatMode() == ScheduledRepeatMode.ONCE) {
                    return at3;
                }
                Long start = task.getStartDateMs();
                Long end = task.getEndDateMs();
                if (start != null && end != null) {
                    window = String.format(p.getWindow(), Arrays.copyOf(new Object[]{formatDate.invoke(start), formatDate.invoke(end)}, 2));
                    Intrinsics.checkNotNullExpressionValue(window, "format(...)");
                } else if (end != null) {
                    window = String.format(p.getUntil(), Arrays.copyOf(new Object[]{formatDate.invoke(end)}, 1));
                    Intrinsics.checkNotNullExpressionValue(window, "format(...)");
                } else if (start != null) {
                    window = String.format(p.getFrom(), Arrays.copyOf(new Object[]{formatDate.invoke(start)}, 1));
                    Intrinsics.checkNotNullExpressionValue(window, "format(...)");
                } else {
                    window = null;
                }
                return window == null ? at3 : at3 + CARD_SEPARATOR + window;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence triggerText$lambda$10(TriggerPhrases $p, int it) {
        return $p.getDayNames().get(it - 1);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    public final String formatDuration(long sec) {
        if (sec <= 0) {
            return "0s";
        }
        long j = 3600;
        long h = sec / j;
        long j2 = 60;
        long m = (sec % j) / j2;
        long s = sec % j2;
        StringBuilder $this$formatDuration_u24lambda_u2411 = new StringBuilder();
        if (h > 0) {
            $this$formatDuration_u24lambda_u2411.append(h + "h");
        }
        if (m > 0) {
            $this$formatDuration_u24lambda_u2411.append(m + "m");
        }
        if (s > 0) {
            $this$formatDuration_u24lambda_u2411.append(s + "s");
        } else {
            if ($this$formatDuration_u24lambda_u2411.length() == 0) {
                $this$formatDuration_u24lambda_u2411.append(s + "s");
            }
        }
        return $this$formatDuration_u24lambda_u2411.toString();
    }

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$CardPhrases;", "", "run", "", "left", HelperHandoff.KEY_NEXT, "complete", RemoteStatus.CANCELLED, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRun", "()Ljava/lang/String;", "getLeft", "getNext", "getComplete", "getCancelled", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CardPhrases {
        public static final int $stable = 0;
        private final String cancelled;
        private final String complete;
        private final String left;
        private final String next;
        private final String run;

        public static /* synthetic */ CardPhrases copy$default(CardPhrases cardPhrases, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cardPhrases.run;
            }
            if ((i & 2) != 0) {
                str2 = cardPhrases.left;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = cardPhrases.next;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = cardPhrases.complete;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = cardPhrases.cancelled;
            }
            return cardPhrases.copy(str, str6, str7, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRun() {
            return this.run;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNext() {
            return this.next;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getComplete() {
            return this.complete;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCancelled() {
            return this.cancelled;
        }

        public final CardPhrases copy(String run, String left, String next, String complete, String cancelled) {
            Intrinsics.checkNotNullParameter(run, "run");
            Intrinsics.checkNotNullParameter(left, "left");
            Intrinsics.checkNotNullParameter(next, "next");
            Intrinsics.checkNotNullParameter(complete, "complete");
            Intrinsics.checkNotNullParameter(cancelled, "cancelled");
            return new CardPhrases(run, left, next, complete, cancelled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardPhrases)) {
                return false;
            }
            CardPhrases cardPhrases = (CardPhrases) other;
            return Intrinsics.areEqual(this.run, cardPhrases.run) && Intrinsics.areEqual(this.left, cardPhrases.left) && Intrinsics.areEqual(this.next, cardPhrases.next) && Intrinsics.areEqual(this.complete, cardPhrases.complete) && Intrinsics.areEqual(this.cancelled, cardPhrases.cancelled);
        }

        public int hashCode() {
            return (((((((this.run.hashCode() * 31) + this.left.hashCode()) * 31) + this.next.hashCode()) * 31) + this.complete.hashCode()) * 31) + this.cancelled.hashCode();
        }

        public String toString() {
            return "CardPhrases(run=" + this.run + ", left=" + this.left + ", next=" + this.next + ", complete=" + this.complete + ", cancelled=" + this.cancelled + ")";
        }

        public CardPhrases(String run, String left, String next, String complete, String cancelled) {
            Intrinsics.checkNotNullParameter(run, "run");
            Intrinsics.checkNotNullParameter(left, "left");
            Intrinsics.checkNotNullParameter(next, "next");
            Intrinsics.checkNotNullParameter(complete, "complete");
            Intrinsics.checkNotNullParameter(cancelled, "cancelled");
            this.run = run;
            this.left = left;
            this.next = next;
            this.complete = complete;
            this.cancelled = cancelled;
        }

        public final String getRun() {
            return this.run;
        }

        public final String getLeft() {
            return this.left;
        }

        public final String getNext() {
            return this.next;
        }

        public final String getComplete() {
            return this.complete;
        }

        public final String getCancelled() {
            return this.cancelled;
        }
    }

    public static /* synthetic */ String cardSubline$default(ScheduledTaskDetailModel scheduledTaskDetailModel, ScheduledTaskMarker scheduledTaskMarker, boolean z, long j, CardPhrases cardPhrases, boolean z2, Function1 function1, int i, Object obj) {
        boolean z3;
        if ((i & 16) == 0) {
            z3 = z2;
        } else {
            z3 = true;
        }
        return scheduledTaskDetailModel.cardSubline(scheduledTaskMarker, z, j, cardPhrases, z3, function1);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a0  */
    public final String cardSubline(ScheduledTaskMarker marker, boolean cancelled, long now, CardPhrases p, boolean live, Function1<? super Long, String> relative) {
        String cancelled2;
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(relative, "relative");
        List parts = new ArrayList();
        Integer fireIndex = marker.getFireIndex();
        Object obj = null;
        if (fireIndex != null) {
            if ((fireIndex.intValue() > 0 ? 1 : 0) == 0) {
                fireIndex = null;
            }
            if (fireIndex != null) {
                String str = String.format(p.getRun(), Arrays.copyOf(new Object[]{Integer.valueOf(fireIndex.intValue())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                parts.add(str);
            }
        }
        Integer remaining = marker.getRemaining();
        if (remaining != null) {
            String str2 = String.format(p.getLeft(), Arrays.copyOf(new Object[]{Integer.valueOf(remaining.intValue())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            parts.add(str2);
        }
        Long next = marker.getNextFireAtMs();
        if (next == null) {
            next = null;
        } else if (!(next.longValue() > now)) {
            next = null;
        }
        if (cancelled) {
            parts.add(p.getCancelled());
        } else if (next != null) {
            List list = parts;
            if (live) {
                cancelled2 = String.format(p.getNext(), Arrays.copyOf(new Object[]{relative.invoke(next)}, 1));
                Intrinsics.checkNotNullExpressionValue(cancelled2, "format(...)");
            } else {
                cancelled2 = p.getCancelled();
            }
            list.add(cancelled2);
        } else if (isLastFire(marker)) {
            parts.add(p.getComplete());
        }
        String it = marker.getTriggerLabel();
        if (it != null) {
            if (!(it.length() > 0)) {
                it = null;
            }
            if (it != null) {
                parts.add(it);
            }
        }
        if (parts.isEmpty()) {
            Sequence $this$firstOrNull$iv = SequencesKt.map(StringsKt.lineSequence(marker.getPrompt()), new Function1() { // from class: com.openminis.app.scheduled.ScheduledTaskDetailModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ScheduledTaskDetailModel.cardSubline$lambda$18((String) obj2);
                }
            });
            for (Object element$iv : $this$firstOrNull$iv) {
                if (((String) element$iv).length() > 0) {
                    obj = element$iv;
                    break;
                }
            }
            String it2 = (String) obj;
            if (it2 != null) {
                parts.add(it2);
            }
        }
        return CollectionsKt.joinToString$default(parts, CARD_SEPARATOR, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cardSubline$lambda$18(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it).toString();
    }

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$RelativeUnit;", "", "<init>", "(Ljava/lang/String;I)V", "SECOND", "MINUTE", "HOUR", "DAY", "WEEK", "MONTH", "YEAR", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum RelativeUnit {
        SECOND,
        MINUTE,
        HOUR,
        DAY,
        WEEK,
        MONTH,
        YEAR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<RelativeUnit> getEntries() {
            return $ENTRIES;
        }
    }

    public final Pair<Long, RelativeUnit> relativeUnit(long seconds) {
        long s = RangesKt.coerceAtLeast(seconds, 0L);
        if (s < 60) {
            return TuplesKt.to(Long.valueOf(s), RelativeUnit.SECOND);
        }
        if (s < 3600) {
            return TuplesKt.to(Long.valueOf(s / ((long) 60)), RelativeUnit.MINUTE);
        }
        if (s < 86400) {
            return TuplesKt.to(Long.valueOf(s / ((long) 3600)), RelativeUnit.HOUR);
        }
        if (s < 604800) {
            return TuplesKt.to(Long.valueOf(s / ((long) 86400)), RelativeUnit.DAY);
        }
        if (s < 2592000) {
            return TuplesKt.to(Long.valueOf(s / ((long) 604800)), RelativeUnit.WEEK);
        }
        return s < 31536000 ? TuplesKt.to(Long.valueOf(s / ((long) 2592000)), RelativeUnit.MONTH) : TuplesKt.to(Long.valueOf(s / ((long) 31536000)), RelativeUnit.YEAR);
    }

    public final long nextTickMs(long waitMs) {
        if (waitMs <= 60000) {
            return 1 + waitMs;
        }
        long it = waitMs % 60000;
        return 1 + (it != 0 ? it : 60000L);
    }

    public final boolean isLastFire(ScheduledTaskMarker marker) {
        Integer remaining;
        Intrinsics.checkNotNullParameter(marker, "marker");
        return marker.getNextFireAtMs() == null || ((remaining = marker.getRemaining()) != null && remaining.intValue() == 0);
    }

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$DurationUnit;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "HOUR", "MINUTE", "SECOND", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum DurationUnit {
        DAY,
        HOUR,
        MINUTE,
        SECOND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<DurationUnit> getEntries() {
            return $ENTRIES;
        }
    }

    public final List<Pair<DurationUnit, Integer>> durationParts(long totalSeconds) {
        long s = RangesKt.coerceAtLeast(totalSeconds, 0L);
        long j = 86400;
        long j2 = 3600;
        long j3 = 60;
        List units = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(DurationUnit.DAY, Long.valueOf(s / j)), TuplesKt.to(DurationUnit.HOUR, Long.valueOf((s % j) / j2)), TuplesKt.to(DurationUnit.MINUTE, Long.valueOf((s % j2) / j3)), TuplesKt.to(DurationUnit.SECOND, Long.valueOf(s % j3))});
        int index$iv = 0;
        Iterator it = units.iterator();
        while (true) {
            if (!it.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it.next();
            Pair it2 = (Pair) item$iv;
            if (((Number) it2.getSecond()).longValue() > 0) {
                break;
            }
            index$iv++;
        }
        int first = index$iv;
        if (first < 0) {
            return CollectionsKt.listOf(TuplesKt.to(DurationUnit.SECOND, 0));
        }
        Iterable $this$filterIndexed$iv = units.subList(first, Math.min(first + 2, units.size()));
        Collection destination$iv$iv = new ArrayList();
        int index$iv$iv = 0;
        for (Object item$iv$iv$iv : $this$filterIndexed$iv) {
            int index$iv$iv$iv = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int i = index$iv$iv;
            long n = ((Number) ((Pair) item$iv$iv$iv).component2()).longValue();
            if (i == 0 || n > 0) {
                destination$iv$iv.add(item$iv$iv$iv);
            }
            index$iv$iv = index$iv$iv$iv;
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            DurationUnit u = (DurationUnit) pair.component1();
            Iterable $this$map$iv2 = $this$map$iv;
            long n2 = ((Number) pair.component2()).longValue();
            destination$iv$iv2.add(TuplesKt.to(u, Integer.valueOf((int) n2)));
            $this$map$iv = $this$map$iv2;
            $i$f$map = $i$f$map;
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery;", "", "<init>", "()V", "NewSession", "ThisChat", "OtherChat", "Rerun", "ChildOfThisChat", "ChildOfOtherChat", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$ChildOfOtherChat;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$ChildOfThisChat;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$NewSession;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$OtherChat;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$Rerun;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$ThisChat;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Delivery {
        public static final int $stable = 0;

        public /* synthetic */ Delivery(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$NewSession;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NewSession extends Delivery {
            public static final int $stable = 0;
            public static final NewSession INSTANCE = new NewSession();

            private NewSession() {
                super(null);
            }
        }

        private Delivery() {
        }

        /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$ThisChat;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ThisChat extends Delivery {
            public static final int $stable = 0;
            public static final ThisChat INSTANCE = new ThisChat();

            private ThisChat() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$OtherChat;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OtherChat extends Delivery {
            public static final int $stable = 0;
            private final String sessionId;

            public static /* synthetic */ OtherChat copy$default(OtherChat otherChat, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = otherChat.sessionId;
                }
                return otherChat.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            public final OtherChat copy(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return new OtherChat(sessionId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OtherChat) && Intrinsics.areEqual(this.sessionId, ((OtherChat) other).sessionId);
            }

            public int hashCode() {
                return this.sessionId.hashCode();
            }

            public String toString() {
                return "OtherChat(sessionId=" + this.sessionId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OtherChat(String sessionId) {
                super(null);
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                this.sessionId = sessionId;
            }

            public final String getSessionId() {
                return this.sessionId;
            }
        }

        /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$Rerun;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery;", "sessionId", "", "inThisChat", "", "<init>", "(Ljava/lang/String;Z)V", "getSessionId", "()Ljava/lang/String;", "getInThisChat", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Rerun extends Delivery {
            public static final int $stable = 0;
            private final boolean inThisChat;
            private final String sessionId;

            public static /* synthetic */ Rerun copy$default(Rerun rerun, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = rerun.sessionId;
                }
                if ((i & 2) != 0) {
                    z = rerun.inThisChat;
                }
                return rerun.copy(str, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getInThisChat() {
                return this.inThisChat;
            }

            public final Rerun copy(String sessionId, boolean inThisChat) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return new Rerun(sessionId, inThisChat);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Rerun)) {
                    return false;
                }
                Rerun rerun = (Rerun) other;
                return Intrinsics.areEqual(this.sessionId, rerun.sessionId) && this.inThisChat == rerun.inThisChat;
            }

            public int hashCode() {
                return (this.sessionId.hashCode() * 31) + Boolean.hashCode(this.inThisChat);
            }

            public String toString() {
                return "Rerun(sessionId=" + this.sessionId + ", inThisChat=" + this.inThisChat + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Rerun(String sessionId, boolean inThisChat) {
                super(null);
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                this.sessionId = sessionId;
                this.inThisChat = inThisChat;
            }

            public final boolean getInThisChat() {
                return this.inThisChat;
            }

            public final String getSessionId() {
                return this.sessionId;
            }
        }

        /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$ChildOfThisChat;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ChildOfThisChat extends Delivery {
            public static final int $stable = 0;
            public static final ChildOfThisChat INSTANCE = new ChildOfThisChat();

            private ChildOfThisChat() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: ScheduledTaskDetailModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery$ChildOfOtherChat;", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Delivery;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ChildOfOtherChat extends Delivery {
            public static final int $stable = 0;
            private final String sessionId;

            public static /* synthetic */ ChildOfOtherChat copy$default(ChildOfOtherChat childOfOtherChat, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = childOfOtherChat.sessionId;
                }
                return childOfOtherChat.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            public final ChildOfOtherChat copy(String sessionId) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return new ChildOfOtherChat(sessionId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ChildOfOtherChat) && Intrinsics.areEqual(this.sessionId, ((ChildOfOtherChat) other).sessionId);
            }

            public int hashCode() {
                return this.sessionId.hashCode();
            }

            public String toString() {
                return "ChildOfOtherChat(sessionId=" + this.sessionId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ChildOfOtherChat(String sessionId) {
                super(null);
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                this.sessionId = sessionId;
            }

            public final String getSessionId() {
                return this.sessionId;
            }
        }
    }

    public final Delivery delivery(ScheduledTargetMode mode, String hostSessionId) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (Intrinsics.areEqual(mode, ScheduledTargetMode.NewSession.INSTANCE)) {
            return Delivery.NewSession.INSTANCE;
        }
        if (mode instanceof ScheduledTargetMode.AppendToSession) {
            return Intrinsics.areEqual(((ScheduledTargetMode.AppendToSession) mode).getSessionId(), hostSessionId) ? Delivery.ThisChat.INSTANCE : new Delivery.OtherChat(((ScheduledTargetMode.AppendToSession) mode).getSessionId());
        }
        if (mode instanceof ScheduledTargetMode.RerunMessage) {
            return new Delivery.Rerun(((ScheduledTargetMode.RerunMessage) mode).getSessionId(), Intrinsics.areEqual(((ScheduledTargetMode.RerunMessage) mode).getSessionId(), hostSessionId));
        }
        if (!(mode instanceof ScheduledTargetMode.ChildOfCurrent)) {
            throw new NoWhenBranchMatchedException();
        }
        return Intrinsics.areEqual(((ScheduledTargetMode.ChildOfCurrent) mode).getSessionId(), hostSessionId) ? Delivery.ChildOfThisChat.INSTANCE : new Delivery.ChildOfOtherChat(((ScheduledTargetMode.ChildOfCurrent) mode).getSessionId());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public final String cleanPrompt(ScheduledTask task, ScheduledTaskMarker marker) {
        String raw;
        String string;
        Intrinsics.checkNotNullParameter(marker, "marker");
        if (task == null || (raw = task.getPrompt()) == null) {
            raw = marker.getPrompt();
        } else {
            if (StringsKt.isBlank(raw)) {
                raw = null;
            }
            if (raw == null) {
                raw = marker.getPrompt();
            }
        }
        String s = StringsKt.trimStart((CharSequence) raw).toString();
        while (true) {
            if (StringsKt.startsWith$default(s, ContextOffload.SYSTEM_REMINDER_OPEN, false, 2, (Object) null) && StringsKt.contains$default((CharSequence) s, (CharSequence) "</system-reminder>", false, 2, (Object) null)) {
                string = StringsKt.trimStart((CharSequence) StringsKt.substringAfter$default(s, "</system-reminder>", (String) null, 2, (Object) null)).toString();
            } else {
                if (!LEADING_NOTE.containsMatchIn(s)) {
                    return StringsKt.trimEnd((CharSequence) s).toString();
                }
                string = StringsKt.trimStart((CharSequence) LEADING_NOTE.replaceFirst(s, "")).toString();
            }
            s = string;
        }
    }
}
