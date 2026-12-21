package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneSetupFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0015\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\t\u00109\u001a\u00020\fHÆ\u0003J\t\u0010:\u001a\u00020\u0016HÆ\u0003J\u0095\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u0016HÆ\u0001J\u0013\u0010<\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020AHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0011\u0010\u0014\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b.\u0010\"¨\u0006B"}, d2 = {"Lcom/mibot/core/shell/SetupView;", "", "phase", "Lcom/mibot/core/shell/SetupPhase;", "marks", "", "Lcom/mibot/core/shell/SetupStep;", "Lcom/mibot/core/shell/StepMark;", "current", "failure", "Lcom/mibot/core/shell/BuiltinShellStatus$Failed;", "portFound", "", "notifyIssue", "Lcom/mibot/core/shell/PairingNotifyIssue;", "autoRead", "showAppInfo", "suspect", "Lcom/mibot/core/shell/SetupSuspect;", "revisiting", "usbFallback", "restart", "Lcom/mibot/core/shell/HelperRestart;", "<init>", "(Lcom/mibot/core/shell/SetupPhase;Ljava/util/Map;Lcom/mibot/core/shell/SetupStep;Lcom/mibot/core/shell/BuiltinShellStatus$Failed;ZLcom/mibot/core/shell/PairingNotifyIssue;ZZLcom/mibot/core/shell/SetupSuspect;ZZLcom/mibot/core/shell/HelperRestart;)V", "getPhase", "()Lcom/mibot/core/shell/SetupPhase;", "getMarks", "()Ljava/util/Map;", "getCurrent", "()Lcom/mibot/core/shell/SetupStep;", "getFailure", "()Lcom/mibot/core/shell/BuiltinShellStatus$Failed;", "getPortFound", "()Z", "getNotifyIssue", "()Lcom/mibot/core/shell/PairingNotifyIssue;", "getAutoRead", "getShowAppInfo", "getSuspect", "()Lcom/mibot/core/shell/SetupSuspect;", "getRevisiting", "getUsbFallback", "getRestart", "()Lcom/mibot/core/shell/HelperRestart;", "needsNotifications", "getNeedsNotifications", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SetupView {
    private final boolean autoRead;
    private final SetupStep current;
    private final BuiltinShellStatus.Failed failure;
    private final Map<SetupStep, StepMark> marks;
    private final PairingNotifyIssue notifyIssue;
    private final SetupPhase phase;
    private final boolean portFound;
    private final HelperRestart restart;
    private final boolean revisiting;
    private final boolean showAppInfo;
    private final SetupSuspect suspect;
    private final boolean usbFallback;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SetupPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getRevisiting() {
        return this.revisiting;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getUsbFallback() {
        return this.usbFallback;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final HelperRestart getRestart() {
        return this.restart;
    }

    public final Map<SetupStep, StepMark> component2() {
        return this.marks;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SetupStep getCurrent() {
        return this.current;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BuiltinShellStatus.Failed getFailure() {
        return this.failure;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPortFound() {
        return this.portFound;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PairingNotifyIssue getNotifyIssue() {
        return this.notifyIssue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAutoRead() {
        return this.autoRead;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowAppInfo() {
        return this.showAppInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SetupSuspect getSuspect() {
        return this.suspect;
    }

    public final SetupView copy(SetupPhase phase, Map<SetupStep, ? extends StepMark> marks, SetupStep current, BuiltinShellStatus.Failed failure, boolean portFound, PairingNotifyIssue notifyIssue, boolean autoRead, boolean showAppInfo, SetupSuspect suspect, boolean revisiting, boolean usbFallback, HelperRestart restart) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(marks, "marks");
        Intrinsics.checkNotNullParameter(restart, "restart");
        return new SetupView(phase, marks, current, failure, portFound, notifyIssue, autoRead, showAppInfo, suspect, revisiting, usbFallback, restart);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetupView)) {
            return false;
        }
        SetupView setupView = (SetupView) other;
        return this.phase == setupView.phase && Intrinsics.areEqual(this.marks, setupView.marks) && this.current == setupView.current && Intrinsics.areEqual(this.failure, setupView.failure) && this.portFound == setupView.portFound && this.notifyIssue == setupView.notifyIssue && this.autoRead == setupView.autoRead && this.showAppInfo == setupView.showAppInfo && Intrinsics.areEqual(this.suspect, setupView.suspect) && this.revisiting == setupView.revisiting && this.usbFallback == setupView.usbFallback && this.restart == setupView.restart;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.phase.hashCode() * 31) + this.marks.hashCode()) * 31) + (this.current == null ? 0 : this.current.hashCode())) * 31) + (this.failure == null ? 0 : this.failure.hashCode())) * 31) + Boolean.hashCode(this.portFound)) * 31) + (this.notifyIssue == null ? 0 : this.notifyIssue.hashCode())) * 31) + Boolean.hashCode(this.autoRead)) * 31) + Boolean.hashCode(this.showAppInfo)) * 31) + (this.suspect != null ? this.suspect.hashCode() : 0)) * 31) + Boolean.hashCode(this.revisiting)) * 31) + Boolean.hashCode(this.usbFallback)) * 31) + this.restart.hashCode();
    }

    public String toString() {
        return "SetupView(phase=" + this.phase + ", marks=" + this.marks + ", current=" + this.current + ", failure=" + this.failure + ", portFound=" + this.portFound + ", notifyIssue=" + this.notifyIssue + ", autoRead=" + this.autoRead + ", showAppInfo=" + this.showAppInfo + ", suspect=" + this.suspect + ", revisiting=" + this.revisiting + ", usbFallback=" + this.usbFallback + ", restart=" + this.restart + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SetupView(SetupPhase phase, Map<SetupStep, ? extends StepMark> marks, SetupStep current, BuiltinShellStatus.Failed failure, boolean portFound, PairingNotifyIssue notifyIssue, boolean autoRead, boolean showAppInfo, SetupSuspect suspect, boolean revisiting, boolean usbFallback, HelperRestart restart) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(marks, "marks");
        Intrinsics.checkNotNullParameter(restart, "restart");
        this.phase = phase;
        this.marks = marks;
        this.current = current;
        this.failure = failure;
        this.portFound = portFound;
        this.notifyIssue = notifyIssue;
        this.autoRead = autoRead;
        this.showAppInfo = showAppInfo;
        this.suspect = suspect;
        this.revisiting = revisiting;
        this.usbFallback = usbFallback;
        this.restart = restart;
    }

    public /* synthetic */ SetupView(SetupPhase setupPhase, Map map, SetupStep setupStep, BuiltinShellStatus.Failed failed, boolean z, PairingNotifyIssue pairingNotifyIssue, boolean z2, boolean z3, SetupSuspect setupSuspect, boolean z4, boolean z5, HelperRestart helperRestart, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(setupPhase, map, setupStep, (i & 8) != 0 ? null : failed, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : pairingNotifyIssue, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? null : setupSuspect, (i & 512) != 0 ? false : z4, (i & 1024) != 0 ? false : z5, (i & 2048) != 0 ? HelperRestart.None : helperRestart);
    }

    public final SetupPhase getPhase() {
        return this.phase;
    }

    public final Map<SetupStep, StepMark> getMarks() {
        return this.marks;
    }

    public final SetupStep getCurrent() {
        return this.current;
    }

    public final BuiltinShellStatus.Failed getFailure() {
        return this.failure;
    }

    public final boolean getPortFound() {
        return this.portFound;
    }

    public final PairingNotifyIssue getNotifyIssue() {
        return this.notifyIssue;
    }

    public final boolean getAutoRead() {
        return this.autoRead;
    }

    public final boolean getShowAppInfo() {
        return this.showAppInfo;
    }

    public final SetupSuspect getSuspect() {
        return this.suspect;
    }

    public final boolean getRevisiting() {
        return this.revisiting;
    }

    public final boolean getUsbFallback() {
        return this.usbFallback;
    }

    public final HelperRestart getRestart() {
        return this.restart;
    }

    public final boolean getNeedsNotifications() {
        return this.notifyIssue == PairingNotifyIssue.NotificationsOff || this.notifyIssue == PairingNotifyIssue.ChannelOff;
    }
}
