package com.mibot.core.agent;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.verify.AnswerSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskState.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\u0082\u0001\u0007\f\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/agent/TaskState;", "", "Terminal", "Idle", "Running", "Held", "WaitingTakeover", "WaitingInput", "WaitingConfirmation", "Succeeded", "Failed", "Cancelled", "Lcom/mibot/core/agent/TaskState$Held;", "Lcom/mibot/core/agent/TaskState$Idle;", "Lcom/mibot/core/agent/TaskState$Running;", "Lcom/mibot/core/agent/TaskState$Terminal;", "Lcom/mibot/core/agent/TaskState$WaitingConfirmation;", "Lcom/mibot/core/agent/TaskState$WaitingInput;", "Lcom/mibot/core/agent/TaskState$WaitingTakeover;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TaskState {

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/mibot/core/agent/TaskState$Terminal;", "Lcom/mibot/core/agent/TaskState;", "Lcom/mibot/core/agent/TaskState$Cancelled;", "Lcom/mibot/core/agent/TaskState$Failed;", "Lcom/mibot/core/agent/TaskState$Succeeded;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Terminal extends TaskState {
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/agent/TaskState$Idle;", "Lcom/mibot/core/agent/TaskState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Idle implements TaskState {
        public static final Idle INSTANCE = new Idle();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2012867006;
        }

        public String toString() {
            return "Idle";
        }

        private Idle() {
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/mibot/core/agent/TaskState$Running;", "Lcom/mibot/core/agent/TaskState;", "step", "", AppsAfterTask.KEY_NOTE, "", "tool", NotificationCompat.CATEGORY_PROGRESS, "Lcom/mibot/core/agent/RunProgress;", HelperHandoff.KEY_REASON, "narration", "preview", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/mibot/core/agent/RunProgress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStep", "()I", "getNote", "()Ljava/lang/String;", "getTool", "getProgress", "()Lcom/mibot/core/agent/RunProgress;", "getReason", "getNarration", "getPreview", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Running implements TaskState {
        private final String narration;
        private final String note;
        private final String preview;
        private final RunProgress progress;
        private final String reason;
        private final int step;
        private final String tool;

        public static /* synthetic */ Running copy$default(Running running, int i, String str, String str2, RunProgress runProgress, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = running.step;
            }
            if ((i2 & 2) != 0) {
                str = running.note;
            }
            String str6 = str;
            if ((i2 & 4) != 0) {
                str2 = running.tool;
            }
            String str7 = str2;
            if ((i2 & 8) != 0) {
                runProgress = running.progress;
            }
            RunProgress runProgress2 = runProgress;
            if ((i2 & 16) != 0) {
                str3 = running.reason;
            }
            String str8 = str3;
            if ((i2 & 32) != 0) {
                str4 = running.narration;
            }
            String str9 = str4;
            if ((i2 & 64) != 0) {
                str5 = running.preview;
            }
            return running.copy(i, str6, str7, runProgress2, str8, str9, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTool() {
            return this.tool;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final RunProgress getProgress() {
            return this.progress;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getNarration() {
            return this.narration;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getPreview() {
            return this.preview;
        }

        public final Running copy(int step, String note, String tool, RunProgress progress, String reason, String narration, String preview) {
            Intrinsics.checkNotNullParameter(note, "note");
            return new Running(step, note, tool, progress, reason, narration, preview);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Running)) {
                return false;
            }
            Running running = (Running) other;
            return this.step == running.step && Intrinsics.areEqual(this.note, running.note) && Intrinsics.areEqual(this.tool, running.tool) && Intrinsics.areEqual(this.progress, running.progress) && Intrinsics.areEqual(this.reason, running.reason) && Intrinsics.areEqual(this.narration, running.narration) && Intrinsics.areEqual(this.preview, running.preview);
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.step) * 31) + this.note.hashCode()) * 31) + (this.tool == null ? 0 : this.tool.hashCode())) * 31) + (this.progress == null ? 0 : this.progress.hashCode())) * 31) + (this.reason == null ? 0 : this.reason.hashCode())) * 31) + (this.narration == null ? 0 : this.narration.hashCode())) * 31) + (this.preview != null ? this.preview.hashCode() : 0);
        }

        public String toString() {
            return "Running(step=" + this.step + ", note=" + this.note + ", tool=" + this.tool + ", progress=" + this.progress + ", reason=" + this.reason + ", narration=" + this.narration + ", preview=" + this.preview + ")";
        }

        public Running(int step, String note, String tool, RunProgress progress, String reason, String narration, String preview) {
            Intrinsics.checkNotNullParameter(note, "note");
            this.step = step;
            this.note = note;
            this.tool = tool;
            this.progress = progress;
            this.reason = reason;
            this.narration = narration;
            this.preview = preview;
        }

        public /* synthetic */ Running(int i, String str, String str2, RunProgress runProgress, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : runProgress, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5);
        }

        public final String getNote() {
            return this.note;
        }

        public final RunProgress getProgress() {
            return this.progress;
        }

        public final String getReason() {
            return this.reason;
        }

        public final int getStep() {
            return this.step;
        }

        public final String getTool() {
            return this.tool;
        }

        public final String getNarration() {
            return this.narration;
        }

        public final String getPreview() {
            return this.preview;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/agent/TaskState$Held;", "Lcom/mibot/core/agent/TaskState;", HelperHandoff.KEY_REASON, "Lcom/mibot/core/agent/GateReason;", "<init>", "(Lcom/mibot/core/agent/GateReason;)V", "getReason", "()Lcom/mibot/core/agent/GateReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Held implements TaskState {
        private final GateReason reason;

        public static /* synthetic */ Held copy$default(Held held, GateReason gateReason, int i, Object obj) {
            if ((i & 1) != 0) {
                gateReason = held.reason;
            }
            return held.copy(gateReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GateReason getReason() {
            return this.reason;
        }

        public final Held copy(GateReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Held(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Held) && Intrinsics.areEqual(this.reason, ((Held) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Held(reason=" + this.reason + ")";
        }

        public Held(GateReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final GateReason getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/agent/TaskState$WaitingTakeover;", "Lcom/mibot/core/agent/TaskState;", HelperHandoff.KEY_REASON, "", "message", "item", "amount", "address", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getMessage", "getItem", "getAmount", "getAddress", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WaitingTakeover implements TaskState {
        private final String address;
        private final String amount;
        private final String item;
        private final String message;
        private final String reason;

        public static /* synthetic */ WaitingTakeover copy$default(WaitingTakeover waitingTakeover, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = waitingTakeover.reason;
            }
            if ((i & 2) != 0) {
                str2 = waitingTakeover.message;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = waitingTakeover.item;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = waitingTakeover.amount;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = waitingTakeover.address;
            }
            return waitingTakeover.copy(str, str6, str7, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        public final WaitingTakeover copy(String reason, String message, String item, String amount, String address) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            return new WaitingTakeover(reason, message, item, amount, address);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaitingTakeover)) {
                return false;
            }
            WaitingTakeover waitingTakeover = (WaitingTakeover) other;
            return Intrinsics.areEqual(this.reason, waitingTakeover.reason) && Intrinsics.areEqual(this.message, waitingTakeover.message) && Intrinsics.areEqual(this.item, waitingTakeover.item) && Intrinsics.areEqual(this.amount, waitingTakeover.amount) && Intrinsics.areEqual(this.address, waitingTakeover.address);
        }

        public int hashCode() {
            return (((((((this.reason.hashCode() * 31) + this.message.hashCode()) * 31) + (this.item == null ? 0 : this.item.hashCode())) * 31) + (this.amount == null ? 0 : this.amount.hashCode())) * 31) + (this.address != null ? this.address.hashCode() : 0);
        }

        public String toString() {
            return "WaitingTakeover(reason=" + this.reason + ", message=" + this.message + ", item=" + this.item + ", amount=" + this.amount + ", address=" + this.address + ")";
        }

        public WaitingTakeover(String reason, String message, String item, String amount, String address) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(message, "message");
            this.reason = reason;
            this.message = message;
            this.item = item;
            this.amount = amount;
            this.address = address;
        }

        public /* synthetic */ WaitingTakeover(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getAddress() {
            return this.address;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final String getItem() {
            return this.item;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/agent/TaskState$WaitingInput;", "Lcom/mibot/core/agent/TaskState;", PageDialog.PROMPT, "", "options", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPrompt", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WaitingInput implements TaskState {
        private final List<String> options;
        private final String prompt;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WaitingInput copy$default(WaitingInput waitingInput, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = waitingInput.prompt;
            }
            if ((i & 2) != 0) {
                list = waitingInput.options;
            }
            return waitingInput.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrompt() {
            return this.prompt;
        }

        public final List<String> component2() {
            return this.options;
        }

        public final WaitingInput copy(String prompt, List<String> options) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            return new WaitingInput(prompt, options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaitingInput)) {
                return false;
            }
            WaitingInput waitingInput = (WaitingInput) other;
            return Intrinsics.areEqual(this.prompt, waitingInput.prompt) && Intrinsics.areEqual(this.options, waitingInput.options);
        }

        public int hashCode() {
            return (this.prompt.hashCode() * 31) + (this.options == null ? 0 : this.options.hashCode());
        }

        public String toString() {
            return "WaitingInput(prompt=" + this.prompt + ", options=" + this.options + ")";
        }

        public WaitingInput(String prompt, List<String> list) {
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            this.prompt = prompt;
            this.options = list;
        }

        public /* synthetic */ WaitingInput(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : list);
        }

        public final List<String> getOptions() {
            return this.options;
        }

        public final String getPrompt() {
            return this.prompt;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/agent/TaskState$WaitingConfirmation;", "Lcom/mibot/core/agent/TaskState;", "request", "Lcom/mibot/core/gate/ConfirmationRequest;", "<init>", "(Lcom/mibot/core/gate/ConfirmationRequest;)V", "getRequest", "()Lcom/mibot/core/gate/ConfirmationRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class WaitingConfirmation implements TaskState {
        private final ConfirmationRequest request;

        public static /* synthetic */ WaitingConfirmation copy$default(WaitingConfirmation waitingConfirmation, ConfirmationRequest confirmationRequest, int i, Object obj) {
            if ((i & 1) != 0) {
                confirmationRequest = waitingConfirmation.request;
            }
            return waitingConfirmation.copy(confirmationRequest);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConfirmationRequest getRequest() {
            return this.request;
        }

        public final WaitingConfirmation copy(ConfirmationRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return new WaitingConfirmation(request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WaitingConfirmation) && Intrinsics.areEqual(this.request, ((WaitingConfirmation) other).request);
        }

        public int hashCode() {
            return this.request.hashCode();
        }

        public String toString() {
            return "WaitingConfirmation(request=" + this.request + ")";
        }

        public WaitingConfirmation(ConfirmationRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.request = request;
        }

        public final ConfirmationRequest getRequest() {
            return this.request;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0017\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011¨\u0006&"}, d2 = {"Lcom/mibot/core/agent/TaskState$Succeeded;", "Lcom/mibot/core/agent/TaskState$Terminal;", "answer", "", "verified", "", AppsAfterTask.KEY_NOTE, "sources", "", "Lcom/mibot/core/verify/AnswerSource;", "unconfirmed", "reviewed", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Z)V", "getAnswer", "()Ljava/lang/String;", "getVerified", "()Z", "getNote", "getSources", "()Ljava/util/List;", "getUnconfirmed", "getReviewed", "doubtful", "getDoubtful", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Succeeded implements Terminal {
        private final String answer;
        private final String note;
        private final boolean reviewed;
        private final List<AnswerSource> sources;
        private final List<String> unconfirmed;
        private final boolean verified;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Succeeded copy$default(Succeeded succeeded, String str, boolean z, String str2, List list, List list2, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = succeeded.answer;
            }
            if ((i & 2) != 0) {
                z = succeeded.verified;
            }
            boolean z3 = z;
            if ((i & 4) != 0) {
                str2 = succeeded.note;
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                list = succeeded.sources;
            }
            List list3 = list;
            if ((i & 16) != 0) {
                list2 = succeeded.unconfirmed;
            }
            List list4 = list2;
            if ((i & 32) != 0) {
                z2 = succeeded.reviewed;
            }
            return succeeded.copy(str, z3, str3, list3, list4, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAnswer() {
            return this.answer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getVerified() {
            return this.verified;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final List<AnswerSource> component4() {
            return this.sources;
        }

        public final List<String> component5() {
            return this.unconfirmed;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getReviewed() {
            return this.reviewed;
        }

        public final Succeeded copy(String answer, boolean verified, String note, List<AnswerSource> sources, List<String> unconfirmed, boolean reviewed) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
            return new Succeeded(answer, verified, note, sources, unconfirmed, reviewed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Succeeded)) {
                return false;
            }
            Succeeded succeeded = (Succeeded) other;
            return Intrinsics.areEqual(this.answer, succeeded.answer) && this.verified == succeeded.verified && Intrinsics.areEqual(this.note, succeeded.note) && Intrinsics.areEqual(this.sources, succeeded.sources) && Intrinsics.areEqual(this.unconfirmed, succeeded.unconfirmed) && this.reviewed == succeeded.reviewed;
        }

        public int hashCode() {
            return (((((((((this.answer.hashCode() * 31) + Boolean.hashCode(this.verified)) * 31) + (this.note == null ? 0 : this.note.hashCode())) * 31) + this.sources.hashCode()) * 31) + this.unconfirmed.hashCode()) * 31) + Boolean.hashCode(this.reviewed);
        }

        public String toString() {
            return "Succeeded(answer=" + this.answer + ", verified=" + this.verified + ", note=" + this.note + ", sources=" + this.sources + ", unconfirmed=" + this.unconfirmed + ", reviewed=" + this.reviewed + ")";
        }

        public Succeeded(String answer, boolean verified, String note, List<AnswerSource> sources, List<String> unconfirmed, boolean reviewed) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
            this.answer = answer;
            this.verified = verified;
            this.note = note;
            this.sources = sources;
            this.unconfirmed = unconfirmed;
            this.reviewed = reviewed;
        }

        public /* synthetic */ Succeeded(String str, boolean z, String str2, List list, List list2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? CollectionsKt.emptyList() : list2, (i & 32) == 0 ? z2 : true);
        }

        public final String getAnswer() {
            return this.answer;
        }

        public final String getNote() {
            return this.note;
        }

        public final boolean getVerified() {
            return this.verified;
        }

        public final List<AnswerSource> getSources() {
            return this.sources;
        }

        public final List<String> getUnconfirmed() {
            return this.unconfirmed;
        }

        public final boolean getReviewed() {
            return this.reviewed;
        }

        public final boolean getDoubtful() {
            return this.reviewed && !this.verified;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/agent/TaskState$Failed;", "Lcom/mibot/core/agent/TaskState$Terminal;", HelperHandoff.KEY_REASON, "", "kind", "Lcom/mibot/core/agent/FailKind;", "<init>", "(Ljava/lang/String;Lcom/mibot/core/agent/FailKind;)V", "getReason", "()Ljava/lang/String;", "getKind", "()Lcom/mibot/core/agent/FailKind;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements Terminal {
        private final FailKind kind;
        private final String reason;

        public static /* synthetic */ Failed copy$default(Failed failed, String str, FailKind failKind, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.reason;
            }
            if ((i & 2) != 0) {
                failKind = failed.kind;
            }
            return failed.copy(str, failKind);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FailKind getKind() {
            return this.kind;
        }

        public final Failed copy(String reason, FailKind kind) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new Failed(reason, kind);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.reason, failed.reason) && this.kind == failed.kind;
        }

        public int hashCode() {
            return (this.reason.hashCode() * 31) + this.kind.hashCode();
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ", kind=" + this.kind + ")";
        }

        public Failed(String reason, FailKind kind) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.reason = reason;
            this.kind = kind;
        }

        public final FailKind getKind() {
            return this.kind;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: TaskState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/agent/TaskState$Cancelled;", "Lcom/mibot/core/agent/TaskState$Terminal;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cancelled implements Terminal {
        public static final Cancelled INSTANCE = new Cancelled();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cancelled)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 871309735;
        }

        public String toString() {
            return "Cancelled";
        }

        private Cancelled() {
        }
    }
}
