package com.openminis.app.ui.chat;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperUi.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/HelperPhase;", "", "<init>", "()V", "Starting", "Queued", "NeverStarted", "Running", "Finished", "Lcom/openminis/app/ui/chat/HelperPhase$Finished;", "Lcom/openminis/app/ui/chat/HelperPhase$NeverStarted;", "Lcom/openminis/app/ui/chat/HelperPhase$Queued;", "Lcom/openminis/app/ui/chat/HelperPhase$Running;", "Lcom/openminis/app/ui/chat/HelperPhase$Starting;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HelperPhase {
    public static final int $stable = 0;

    public /* synthetic */ HelperPhase(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: HelperUi.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/chat/HelperPhase$Starting;", "Lcom/openminis/app/ui/chat/HelperPhase;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Starting extends HelperPhase {
        public static final int $stable = 0;
        public static final Starting INSTANCE = new Starting();

        private Starting() {
            super(null);
        }
    }

    private HelperPhase() {
    }

    /* JADX INFO: compiled from: HelperUi.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/HelperPhase$Queued;", "Lcom/openminis/app/ui/chat/HelperPhase;", "behind", "", "<init>", "(I)V", "getBehind", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Queued extends HelperPhase {
        public static final int $stable = 0;
        private final int behind;

        public static /* synthetic */ Queued copy$default(Queued queued, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = queued.behind;
            }
            return queued.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBehind() {
            return this.behind;
        }

        public final Queued copy(int behind) {
            return new Queued(behind);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Queued) && this.behind == ((Queued) other).behind;
        }

        public int hashCode() {
            return Integer.hashCode(this.behind);
        }

        public String toString() {
            return "Queued(behind=" + this.behind + ")";
        }

        public Queued(int behind) {
            super(null);
            this.behind = behind;
        }

        public final int getBehind() {
            return this.behind;
        }
    }

    /* JADX INFO: compiled from: HelperUi.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/chat/HelperPhase$NeverStarted;", "Lcom/openminis/app/ui/chat/HelperPhase;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NeverStarted extends HelperPhase {
        public static final int $stable = 0;
        public static final NeverStarted INSTANCE = new NeverStarted();

        private NeverStarted() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HelperUi.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/HelperPhase$Running;", "Lcom/openminis/app/ui/chat/HelperPhase;", "tool", "", MainScreenWatch.KEY_ACTIVITY, "clock", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTool", "()Ljava/lang/String;", "getActivity", "getClock", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Running extends HelperPhase {
        public static final int $stable = 0;
        private final String activity;
        private final String clock;
        private final String tool;

        public static /* synthetic */ Running copy$default(Running running, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = running.tool;
            }
            if ((i & 2) != 0) {
                str2 = running.activity;
            }
            if ((i & 4) != 0) {
                str3 = running.clock;
            }
            return running.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTool() {
            return this.tool;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getActivity() {
            return this.activity;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getClock() {
            return this.clock;
        }

        public final Running copy(String tool, String activity, String clock) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(clock, "clock");
            return new Running(tool, activity, clock);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Running)) {
                return false;
            }
            Running running = (Running) other;
            return Intrinsics.areEqual(this.tool, running.tool) && Intrinsics.areEqual(this.activity, running.activity) && Intrinsics.areEqual(this.clock, running.clock);
        }

        public int hashCode() {
            return ((((this.tool == null ? 0 : this.tool.hashCode()) * 31) + this.activity.hashCode()) * 31) + this.clock.hashCode();
        }

        public String toString() {
            return "Running(tool=" + this.tool + ", activity=" + this.activity + ", clock=" + this.clock + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Running(String tool, String activity, String clock) {
            super(null);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(clock, "clock");
            this.tool = tool;
            this.activity = activity;
            this.clock = clock;
        }

        public final String getActivity() {
            return this.activity;
        }

        public final String getClock() {
            return this.clock;
        }

        public final String getTool() {
            return this.tool;
        }
    }

    /* JADX INFO: compiled from: HelperUi.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J \u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\n2\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020\u0007HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016¨\u0006;"}, d2 = {"Lcom/openminis/app/ui/chat/HelperPhase$Finished;", "Lcom/openminis/app/ui/chat/HelperPhase;", NotificationCompat.CATEGORY_STATUS, "", "tier", "model", "elapsedSeconds", "", ShellService.KEY_COPY_SUMMARY, "escalation", "", Routes.BACKGROUND, "childSessionId", "modelGroupUnavailable", "modelOrigin", "modelGroupName", "errorKind", "Lcom/openminis/app/agent/jobs/HelperRunner$ErrorKind;", "errorDetail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/openminis/app/agent/jobs/HelperRunner$ErrorKind;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getTier", "getModel", "getElapsedSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSummary", "getEscalation", "()Z", "getBackground", "getChildSessionId", "getModelGroupUnavailable", "getModelOrigin", "getModelGroupName", "getErrorKind", "()Lcom/openminis/app/agent/jobs/HelperRunner$ErrorKind;", "getErrorDetail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/openminis/app/agent/jobs/HelperRunner$ErrorKind;Ljava/lang/String;)Lcom/openminis/app/ui/chat/HelperPhase$Finished;", "equals", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Finished extends HelperPhase {
        public static final int $stable = 0;
        private final boolean background;
        private final String childSessionId;
        private final Integer elapsedSeconds;
        private final String errorDetail;
        private final HelperRunner.ErrorKind errorKind;
        private final boolean escalation;
        private final String model;
        private final String modelGroupName;
        private final boolean modelGroupUnavailable;
        private final String modelOrigin;
        private final String status;
        private final String summary;
        private final String tier;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getModelOrigin() {
            return this.modelOrigin;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getModelGroupName() {
            return this.modelGroupName;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final HelperRunner.ErrorKind getErrorKind() {
            return this.errorKind;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getErrorDetail() {
            return this.errorDetail;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTier() {
            return this.tier;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getElapsedSeconds() {
            return this.elapsedSeconds;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getEscalation() {
            return this.escalation;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getBackground() {
            return this.background;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getChildSessionId() {
            return this.childSessionId;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getModelGroupUnavailable() {
            return this.modelGroupUnavailable;
        }

        public final Finished copy(String status, String tier, String model, Integer elapsedSeconds, String summary, boolean escalation, boolean background, String childSessionId, boolean modelGroupUnavailable, String modelOrigin, String modelGroupName, HelperRunner.ErrorKind errorKind, String errorDetail) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(summary, "summary");
            return new Finished(status, tier, model, elapsedSeconds, summary, escalation, background, childSessionId, modelGroupUnavailable, modelOrigin, modelGroupName, errorKind, errorDetail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Finished)) {
                return false;
            }
            Finished finished = (Finished) other;
            return Intrinsics.areEqual(this.status, finished.status) && Intrinsics.areEqual(this.tier, finished.tier) && Intrinsics.areEqual(this.model, finished.model) && Intrinsics.areEqual(this.elapsedSeconds, finished.elapsedSeconds) && Intrinsics.areEqual(this.summary, finished.summary) && this.escalation == finished.escalation && this.background == finished.background && Intrinsics.areEqual(this.childSessionId, finished.childSessionId) && this.modelGroupUnavailable == finished.modelGroupUnavailable && Intrinsics.areEqual(this.modelOrigin, finished.modelOrigin) && Intrinsics.areEqual(this.modelGroupName, finished.modelGroupName) && this.errorKind == finished.errorKind && Intrinsics.areEqual(this.errorDetail, finished.errorDetail);
        }

        public int hashCode() {
            return (((((((((((((((((((((((this.status.hashCode() * 31) + (this.tier == null ? 0 : this.tier.hashCode())) * 31) + (this.model == null ? 0 : this.model.hashCode())) * 31) + (this.elapsedSeconds == null ? 0 : this.elapsedSeconds.hashCode())) * 31) + this.summary.hashCode()) * 31) + Boolean.hashCode(this.escalation)) * 31) + Boolean.hashCode(this.background)) * 31) + (this.childSessionId == null ? 0 : this.childSessionId.hashCode())) * 31) + Boolean.hashCode(this.modelGroupUnavailable)) * 31) + (this.modelOrigin == null ? 0 : this.modelOrigin.hashCode())) * 31) + (this.modelGroupName == null ? 0 : this.modelGroupName.hashCode())) * 31) + (this.errorKind == null ? 0 : this.errorKind.hashCode())) * 31) + (this.errorDetail != null ? this.errorDetail.hashCode() : 0);
        }

        public String toString() {
            return "Finished(status=" + this.status + ", tier=" + this.tier + ", model=" + this.model + ", elapsedSeconds=" + this.elapsedSeconds + ", summary=" + this.summary + ", escalation=" + this.escalation + ", background=" + this.background + ", childSessionId=" + this.childSessionId + ", modelGroupUnavailable=" + this.modelGroupUnavailable + ", modelOrigin=" + this.modelOrigin + ", modelGroupName=" + this.modelGroupName + ", errorKind=" + this.errorKind + ", errorDetail=" + this.errorDetail + ")";
        }

        public /* synthetic */ Finished(String str, String str2, String str3, Integer num, String str4, boolean z, boolean z2, String str5, boolean z3, String str6, String str7, HelperRunner.ErrorKind errorKind, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, num, str4, z, z2, str5, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : errorKind, (i & 4096) != 0 ? null : str8);
        }

        public final Integer getElapsedSeconds() {
            return this.elapsedSeconds;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getTier() {
            return this.tier;
        }

        public final boolean getBackground() {
            return this.background;
        }

        public final String getChildSessionId() {
            return this.childSessionId;
        }

        public final boolean getEscalation() {
            return this.escalation;
        }

        public final String getSummary() {
            return this.summary;
        }

        public final boolean getModelGroupUnavailable() {
            return this.modelGroupUnavailable;
        }

        public final String getModelOrigin() {
            return this.modelOrigin;
        }

        public final String getModelGroupName() {
            return this.modelGroupName;
        }

        public final HelperRunner.ErrorKind getErrorKind() {
            return this.errorKind;
        }

        public final String getErrorDetail() {
            return this.errorDetail;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Finished(String status, String tier, String model, Integer elapsedSeconds, String summary, boolean escalation, boolean background, String childSessionId, boolean modelGroupUnavailable, String modelOrigin, String modelGroupName, HelperRunner.ErrorKind errorKind, String errorDetail) {
            super(null);
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(summary, "summary");
            this.status = status;
            this.tier = tier;
            this.model = model;
            this.elapsedSeconds = elapsedSeconds;
            this.summary = summary;
            this.escalation = escalation;
            this.background = background;
            this.childSessionId = childSessionId;
            this.modelGroupUnavailable = modelGroupUnavailable;
            this.modelOrigin = modelOrigin;
            this.modelGroupName = modelGroupName;
            this.errorKind = errorKind;
            this.errorDetail = errorDetail;
        }
    }
}
