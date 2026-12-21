package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: BuiltinShell.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellFailure;", "", "defaultFix", "Lcom/mibot/core/shell/BuiltinShellFix;", "duringPairing", "", "<init>", "(Ljava/lang/String;ILcom/mibot/core/shell/BuiltinShellFix;Z)V", "getDefaultFix", "()Lcom/mibot/core/shell/BuiltinShellFix;", "getDuringPairing", "()Z", "WrongCode", "PairingWindowClosed", "NoWifi", "WifiNotAllowed", "ConnectFailed", "NotLocal", "AuthorizationRevoked", "KeyUnreadable", "HelperStartFailed", "UsbHelperStopped", "RootDenied", "RootNoAnswer", "RootUnavailable", "RootNoShellUid", "Unknown", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BuiltinShellFailure {
    WrongCode(BuiltinShellFix.RePair, true),
    PairingWindowClosed(BuiltinShellFix.RePair, true),
    NoWifi(BuiltinShellFix.OpenWifi, false),
    WifiNotAllowed(BuiltinShellFix.OpenWirelessDebugging, false),
    ConnectFailed(BuiltinShellFix.Retry, false),
    NotLocal(BuiltinShellFix.Retry, false),
    AuthorizationRevoked(BuiltinShellFix.RePair, false),
    KeyUnreadable(BuiltinShellFix.RePair, false),
    HelperStartFailed(BuiltinShellFix.Retry, false),
    UsbHelperStopped(BuiltinShellFix.RunUsbCommand, false),
    RootDenied(BuiltinShellFix.Retry, false),
    RootNoAnswer(BuiltinShellFix.Retry, false),
    RootUnavailable(BuiltinShellFix.RePair, false),
    RootNoShellUid(BuiltinShellFix.RePair, false),
    Unknown(BuiltinShellFix.Retry, false);

    private final BuiltinShellFix defaultFix;
    private final boolean duringPairing;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    BuiltinShellFailure(BuiltinShellFix defaultFix, boolean duringPairing) {
        this.defaultFix = defaultFix;
        this.duringPairing = duringPairing;
    }

    public final BuiltinShellFix getDefaultFix() {
        return this.defaultFix;
    }

    public final boolean getDuringPairing() {
        return this.duringPairing;
    }

    public static EnumEntries<BuiltinShellFailure> getEntries() {
        return $ENTRIES;
    }
}
