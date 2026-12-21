package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\f"}, d2 = {"Lcom/mibot/core/shell/RecoveryCapability;", "", "<init>", "(Ljava/lang/String;I)V", "Accessibility", "BatteryWhitelist", "RestoreAfterReboot", "AutoWirelessDebugging", "writesSecureSettings", "", "getWritesSecureSettings", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum RecoveryCapability {
    Accessibility,
    BatteryWhitelist,
    RestoreAfterReboot,
    AutoWirelessDebugging;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public final boolean getWritesSecureSettings() {
        return this == RestoreAfterReboot || this == AutoWirelessDebugging;
    }

    public static EnumEntries<RecoveryCapability> getEntries() {
        return $ENTRIES;
    }
}
