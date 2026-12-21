package com.mibot.core.shell;

import com.mibot.core.adb.AdbConnectionException;
import com.mibot.core.adb.AdbPairingException;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuiltinShellEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellFailures;", "", "<init>", "()V", "ofPairing", "Lcom/mibot/core/shell/BuiltinShellFailure;", HelperHandoff.KEY_REASON, "Lcom/mibot/core/adb/AdbPairingException$Reason;", "ofConnection", "Lcom/mibot/core/adb/AdbConnectionException$Reason;", "retryable", "", "f", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuiltinShellFailures {
    public static final BuiltinShellFailures INSTANCE = new BuiltinShellFailures();

    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AdbPairingException.Reason.values().length];
            try {
                iArr[AdbPairingException.Reason.WRONG_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AdbPairingException.Reason.CONNECT_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AdbPairingException.Reason.TLS_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[AdbPairingException.Reason.PROTOCOL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[AdbPairingException.Reason.NOT_LOCAL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AdbConnectionException.Reason.values().length];
            try {
                iArr2[AdbConnectionException.Reason.UNAUTHORIZED.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[AdbConnectionException.Reason.NOT_LOCAL.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[AdbConnectionException.Reason.CONNECT_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[AdbConnectionException.Reason.TLS_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[AdbConnectionException.Reason.PROTOCOL.ordinal()] = 5;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private BuiltinShellFailures() {
    }

    public final BuiltinShellFailure ofPairing(AdbPairingException.Reason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (WhenMappings.$EnumSwitchMapping$0[reason.ordinal()]) {
            case 1:
                return BuiltinShellFailure.WrongCode;
            case 2:
                return BuiltinShellFailure.PairingWindowClosed;
            case 3:
            case 4:
                return BuiltinShellFailure.Unknown;
            case 5:
                return BuiltinShellFailure.NotLocal;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final BuiltinShellFailure ofConnection(AdbConnectionException.Reason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (WhenMappings.$EnumSwitchMapping$1[reason.ordinal()]) {
            case 1:
                return BuiltinShellFailure.AuthorizationRevoked;
            case 2:
                return BuiltinShellFailure.NotLocal;
            case 3:
            case 4:
            case 5:
                return BuiltinShellFailure.ConnectFailed;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean retryable(BuiltinShellFailure f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f == BuiltinShellFailure.ConnectFailed || f == BuiltinShellFailure.HelperStartFailed || f == BuiltinShellFailure.Unknown;
    }
}
