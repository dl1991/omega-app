package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RootAccess.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/shell/RootStart;", "", "<init>", "(Ljava/lang/String;I)V", "Off", "Ready", "Gone", "Denied", "NoAnswer", "NoShellUid", "failure", "Lcom/mibot/core/shell/BuiltinShellFailure;", "getFailure", "()Lcom/mibot/core/shell/BuiltinShellFailure;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum RootStart {
    Off,
    Ready,
    Gone,
    Denied,
    NoAnswer,
    NoShellUid;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: RootAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RootStart.values().length];
            try {
                iArr[RootStart.Off.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RootStart.Ready.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RootStart.Gone.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[RootStart.Denied.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[RootStart.NoAnswer.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[RootStart.NoShellUid.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final BuiltinShellFailure getFailure() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
                return null;
            case 3:
                return BuiltinShellFailure.RootUnavailable;
            case 4:
                return BuiltinShellFailure.RootDenied;
            case 5:
                return BuiltinShellFailure.RootNoAnswer;
            case 6:
                return BuiltinShellFailure.RootNoShellUid;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: RootAccess.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/shell/RootStart$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/shell/RootStart;", "enabled", "", "suPresent", "last", "Lcom/mibot/core/shell/SuAnswer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RootStart of(boolean enabled, boolean suPresent, SuAnswer last) {
            if (!enabled || last == null) {
                return RootStart.Off;
            }
            if (!suPresent) {
                return RootStart.Gone;
            }
            if (last == SuAnswer.Denied) {
                return RootStart.Denied;
            }
            if (last == SuAnswer.NoAnswer) {
                return RootStart.NoAnswer;
            }
            return last == SuAnswer.WrongUid ? RootStart.NoShellUid : RootStart.Ready;
        }
    }

    public static EnumEntries<RootStart> getEntries() {
        return $ENTRIES;
    }
}
