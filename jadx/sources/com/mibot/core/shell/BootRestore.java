package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecoveryPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/shell/BootRestore;", "", "<init>", "()V", "MIN_SDK", "", "gate", "Lcom/mibot/core/shell/BootRestore$Gate;", "sdkInt", "consent", "Lcom/mibot/core/shell/RecoveryConsent;", "holdsPermission", "", "Gate", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BootRestore {
    public static final BootRestore INSTANCE = new BootRestore();
    public static final int MIN_SDK = 31;

    private BootRestore() {
    }

    /* JADX INFO: compiled from: RecoveryPolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/shell/BootRestore$Gate;", "", "<init>", "(Ljava/lang/String;I)V", "Act", "Skip", "PermissionMissing", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Gate {
        Act,
        Skip,
        PermissionMissing;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Gate> getEntries() {
            return $ENTRIES;
        }
    }

    public final Gate gate(int sdkInt, RecoveryConsent consent, boolean holdsPermission) {
        Intrinsics.checkNotNullParameter(consent, "consent");
        if (sdkInt < 31 || !consent.isApplied(RecoveryCapability.RestoreAfterReboot)) {
            return Gate.Skip;
        }
        return !holdsPermission ? Gate.PermissionMissing : Gate.Act;
    }
}
