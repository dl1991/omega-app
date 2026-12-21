package com.mibot.core.selfcheck;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SelfCheck.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/selfcheck/Advice;", "", "<init>", "(Ljava/lang/String;I)V", "PhoneTooOld", "NoWirelessDebugging", "PhoneControlUnavailable", "TurnOnAccessibility", "RestartAccessibility", "AllowNotifications", "AllowBattery", "SetUpPhoneControl", "DisplayFailed", "FocusShared", "LaunchFailed", "OpenedOnMainScreen", "SettingsInUse", "ReadFailed", "BlankFrames", "ActionFailed", "FramesStopped", "MainScreenChanged", "NoWebView", "WebFailed", "SandboxUnsupported", "SandboxNotPrepared", "SandboxFailed", "TimedOut", "Error", "OutOfTime", "Cancelled", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum Advice {
    PhoneTooOld,
    NoWirelessDebugging,
    PhoneControlUnavailable,
    TurnOnAccessibility,
    RestartAccessibility,
    AllowNotifications,
    AllowBattery,
    SetUpPhoneControl,
    DisplayFailed,
    FocusShared,
    LaunchFailed,
    OpenedOnMainScreen,
    SettingsInUse,
    ReadFailed,
    BlankFrames,
    ActionFailed,
    FramesStopped,
    MainScreenChanged,
    NoWebView,
    WebFailed,
    SandboxUnsupported,
    SandboxNotPrepared,
    SandboxFailed,
    TimedOut,
    Error,
    OutOfTime,
    Cancelled;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<Advice> getEntries() {
        return $ENTRIES;
    }
}
