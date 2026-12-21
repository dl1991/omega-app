package com.mibot.core.shell;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneSetupFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010!J\t\u0010<\u001a\u00020\u0006HÆ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u000bHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0017HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u001aHÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003JÌ\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010MJ\u0013\u0010N\u001a\u00020\u00032\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020QHÖ\u0001J\t\u0010R\u001a\u00020SHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001fR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u001f¨\u0006T"}, d2 = {"Lcom/mibot/core/shell/SetupInputs;", "", "developerOptions", "", "wirelessDebugging", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/shell/BuiltinShellStatus;", "discovery", "Lcom/mibot/core/shell/PairingDiscovery;", "notificationsAllowed", "pairingChannel", "Lcom/mibot/core/shell/PairingChannelHealth;", "repair", "usbDebugging", "accessibility", "accessibilitySkipped", "restrictedSettings", "confirmed", "", "Lcom/mibot/core/shell/SetupStep;", "revisit", "wirelessMissing", "stalledMs", "", "usbAsked", "restart", "Lcom/mibot/core/shell/HelperRestart;", "developerSettingsMissing", "<init>", "(ZLjava/lang/Boolean;Lcom/mibot/core/shell/BuiltinShellStatus;Lcom/mibot/core/shell/PairingDiscovery;ZLcom/mibot/core/shell/PairingChannelHealth;ZZZZZLjava/util/Set;Lcom/mibot/core/shell/SetupStep;ZJZLcom/mibot/core/shell/HelperRestart;Z)V", "getDeveloperOptions", "()Z", "getWirelessDebugging", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatus", "()Lcom/mibot/core/shell/BuiltinShellStatus;", "getDiscovery", "()Lcom/mibot/core/shell/PairingDiscovery;", "getNotificationsAllowed", "getPairingChannel", "()Lcom/mibot/core/shell/PairingChannelHealth;", "getRepair", "getUsbDebugging", "getAccessibility", "getAccessibilitySkipped", "getRestrictedSettings", "getConfirmed", "()Ljava/util/Set;", "getRevisit", "()Lcom/mibot/core/shell/SetupStep;", "getWirelessMissing", "getStalledMs", "()J", "getUsbAsked", "getRestart", "()Lcom/mibot/core/shell/HelperRestart;", "getDeveloperSettingsMissing", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(ZLjava/lang/Boolean;Lcom/mibot/core/shell/BuiltinShellStatus;Lcom/mibot/core/shell/PairingDiscovery;ZLcom/mibot/core/shell/PairingChannelHealth;ZZZZZLjava/util/Set;Lcom/mibot/core/shell/SetupStep;ZJZLcom/mibot/core/shell/HelperRestart;Z)Lcom/mibot/core/shell/SetupInputs;", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SetupInputs {
    private final boolean accessibility;
    private final boolean accessibilitySkipped;
    private final Set<SetupStep> confirmed;
    private final boolean developerOptions;
    private final boolean developerSettingsMissing;
    private final PairingDiscovery discovery;
    private final boolean notificationsAllowed;
    private final PairingChannelHealth pairingChannel;
    private final boolean repair;
    private final HelperRestart restart;
    private final boolean restrictedSettings;
    private final SetupStep revisit;
    private final long stalledMs;
    private final BuiltinShellStatus status;
    private final boolean usbAsked;
    private final boolean usbDebugging;
    private final Boolean wirelessDebugging;
    private final boolean wirelessMissing;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDeveloperOptions() {
        return this.developerOptions;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getAccessibilitySkipped() {
        return this.accessibilitySkipped;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getRestrictedSettings() {
        return this.restrictedSettings;
    }

    public final Set<SetupStep> component12() {
        return this.confirmed;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final SetupStep getRevisit() {
        return this.revisit;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getWirelessMissing() {
        return this.wirelessMissing;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final long getStalledMs() {
        return this.stalledMs;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getUsbAsked() {
        return this.usbAsked;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final HelperRestart getRestart() {
        return this.restart;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getDeveloperSettingsMissing() {
        return this.developerSettingsMissing;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getWirelessDebugging() {
        return this.wirelessDebugging;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BuiltinShellStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PairingDiscovery getDiscovery() {
        return this.discovery;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getNotificationsAllowed() {
        return this.notificationsAllowed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PairingChannelHealth getPairingChannel() {
        return this.pairingChannel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getRepair() {
        return this.repair;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getUsbDebugging() {
        return this.usbDebugging;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getAccessibility() {
        return this.accessibility;
    }

    public final SetupInputs copy(boolean developerOptions, Boolean wirelessDebugging, BuiltinShellStatus status, PairingDiscovery discovery, boolean notificationsAllowed, PairingChannelHealth pairingChannel, boolean repair, boolean usbDebugging, boolean accessibility, boolean accessibilitySkipped, boolean restrictedSettings, Set<? extends SetupStep> confirmed, SetupStep revisit, boolean wirelessMissing, long stalledMs, boolean usbAsked, HelperRestart restart, boolean developerSettingsMissing) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(discovery, "discovery");
        Intrinsics.checkNotNullParameter(pairingChannel, "pairingChannel");
        Intrinsics.checkNotNullParameter(confirmed, "confirmed");
        Intrinsics.checkNotNullParameter(restart, "restart");
        return new SetupInputs(developerOptions, wirelessDebugging, status, discovery, notificationsAllowed, pairingChannel, repair, usbDebugging, accessibility, accessibilitySkipped, restrictedSettings, confirmed, revisit, wirelessMissing, stalledMs, usbAsked, restart, developerSettingsMissing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetupInputs)) {
            return false;
        }
        SetupInputs setupInputs = (SetupInputs) other;
        return this.developerOptions == setupInputs.developerOptions && Intrinsics.areEqual(this.wirelessDebugging, setupInputs.wirelessDebugging) && Intrinsics.areEqual(this.status, setupInputs.status) && Intrinsics.areEqual(this.discovery, setupInputs.discovery) && this.notificationsAllowed == setupInputs.notificationsAllowed && this.pairingChannel == setupInputs.pairingChannel && this.repair == setupInputs.repair && this.usbDebugging == setupInputs.usbDebugging && this.accessibility == setupInputs.accessibility && this.accessibilitySkipped == setupInputs.accessibilitySkipped && this.restrictedSettings == setupInputs.restrictedSettings && Intrinsics.areEqual(this.confirmed, setupInputs.confirmed) && this.revisit == setupInputs.revisit && this.wirelessMissing == setupInputs.wirelessMissing && this.stalledMs == setupInputs.stalledMs && this.usbAsked == setupInputs.usbAsked && this.restart == setupInputs.restart && this.developerSettingsMissing == setupInputs.developerSettingsMissing;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((Boolean.hashCode(this.developerOptions) * 31) + (this.wirelessDebugging == null ? 0 : this.wirelessDebugging.hashCode())) * 31) + this.status.hashCode()) * 31) + this.discovery.hashCode()) * 31) + Boolean.hashCode(this.notificationsAllowed)) * 31) + this.pairingChannel.hashCode()) * 31) + Boolean.hashCode(this.repair)) * 31) + Boolean.hashCode(this.usbDebugging)) * 31) + Boolean.hashCode(this.accessibility)) * 31) + Boolean.hashCode(this.accessibilitySkipped)) * 31) + Boolean.hashCode(this.restrictedSettings)) * 31) + this.confirmed.hashCode()) * 31) + (this.revisit != null ? this.revisit.hashCode() : 0)) * 31) + Boolean.hashCode(this.wirelessMissing)) * 31) + Long.hashCode(this.stalledMs)) * 31) + Boolean.hashCode(this.usbAsked)) * 31) + this.restart.hashCode()) * 31) + Boolean.hashCode(this.developerSettingsMissing);
    }

    public String toString() {
        return "SetupInputs(developerOptions=" + this.developerOptions + ", wirelessDebugging=" + this.wirelessDebugging + ", status=" + this.status + ", discovery=" + this.discovery + ", notificationsAllowed=" + this.notificationsAllowed + ", pairingChannel=" + this.pairingChannel + ", repair=" + this.repair + ", usbDebugging=" + this.usbDebugging + ", accessibility=" + this.accessibility + ", accessibilitySkipped=" + this.accessibilitySkipped + ", restrictedSettings=" + this.restrictedSettings + ", confirmed=" + this.confirmed + ", revisit=" + this.revisit + ", wirelessMissing=" + this.wirelessMissing + ", stalledMs=" + this.stalledMs + ", usbAsked=" + this.usbAsked + ", restart=" + this.restart + ", developerSettingsMissing=" + this.developerSettingsMissing + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SetupInputs(boolean developerOptions, Boolean wirelessDebugging, BuiltinShellStatus status, PairingDiscovery discovery, boolean notificationsAllowed, PairingChannelHealth pairingChannel, boolean repair, boolean usbDebugging, boolean accessibility, boolean accessibilitySkipped, boolean restrictedSettings, Set<? extends SetupStep> confirmed, SetupStep revisit, boolean wirelessMissing, long stalledMs, boolean usbAsked, HelperRestart restart, boolean developerSettingsMissing) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(discovery, "discovery");
        Intrinsics.checkNotNullParameter(pairingChannel, "pairingChannel");
        Intrinsics.checkNotNullParameter(confirmed, "confirmed");
        Intrinsics.checkNotNullParameter(restart, "restart");
        this.developerOptions = developerOptions;
        this.wirelessDebugging = wirelessDebugging;
        this.status = status;
        this.discovery = discovery;
        this.notificationsAllowed = notificationsAllowed;
        this.pairingChannel = pairingChannel;
        this.repair = repair;
        this.usbDebugging = usbDebugging;
        this.accessibility = accessibility;
        this.accessibilitySkipped = accessibilitySkipped;
        this.restrictedSettings = restrictedSettings;
        this.confirmed = confirmed;
        this.revisit = revisit;
        this.wirelessMissing = wirelessMissing;
        this.stalledMs = stalledMs;
        this.usbAsked = usbAsked;
        this.restart = restart;
        this.developerSettingsMissing = developerSettingsMissing;
    }

    public /* synthetic */ SetupInputs(boolean z, Boolean bool, BuiltinShellStatus builtinShellStatus, PairingDiscovery pairingDiscovery, boolean z2, PairingChannelHealth pairingChannelHealth, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Set set, SetupStep setupStep, boolean z8, long j, boolean z9, HelperRestart helperRestart, boolean z10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, bool, builtinShellStatus, (i & 8) != 0 ? PairingDiscovery.Idle.INSTANCE : pairingDiscovery, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? PairingChannelHealth.Ready : pairingChannelHealth, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? true : z4, (i & 256) != 0 ? true : z5, (i & 512) != 0 ? false : z6, (i & 1024) != 0 ? false : z7, (i & 2048) != 0 ? SetsKt.emptySet() : set, (i & 4096) != 0 ? null : setupStep, (i & 8192) != 0 ? false : z8, (i & 16384) != 0 ? 0L : j, (32768 & i) != 0 ? false : z9, (65536 & i) != 0 ? HelperRestart.None : helperRestart, (i & 131072) != 0 ? false : z10);
    }

    public final boolean getDeveloperOptions() {
        return this.developerOptions;
    }

    public final Boolean getWirelessDebugging() {
        return this.wirelessDebugging;
    }

    public final BuiltinShellStatus getStatus() {
        return this.status;
    }

    public final PairingDiscovery getDiscovery() {
        return this.discovery;
    }

    public final boolean getNotificationsAllowed() {
        return this.notificationsAllowed;
    }

    public final PairingChannelHealth getPairingChannel() {
        return this.pairingChannel;
    }

    public final boolean getRepair() {
        return this.repair;
    }

    public final boolean getUsbDebugging() {
        return this.usbDebugging;
    }

    public final boolean getAccessibility() {
        return this.accessibility;
    }

    public final boolean getAccessibilitySkipped() {
        return this.accessibilitySkipped;
    }

    public final boolean getRestrictedSettings() {
        return this.restrictedSettings;
    }

    public final Set<SetupStep> getConfirmed() {
        return this.confirmed;
    }

    public final SetupStep getRevisit() {
        return this.revisit;
    }

    public final boolean getWirelessMissing() {
        return this.wirelessMissing;
    }

    public final long getStalledMs() {
        return this.stalledMs;
    }

    public final boolean getUsbAsked() {
        return this.usbAsked;
    }

    public final HelperRestart getRestart() {
        return this.restart;
    }

    public final boolean getDeveloperSettingsMissing() {
        return this.developerSettingsMissing;
    }
}
