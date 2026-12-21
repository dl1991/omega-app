package com.mibot.core.shell;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BuiltinShell.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0015H&J\"\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bH¦@¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u001eR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/mibot/core/shell/BuiltinShellControl;", "", NotificationCompat.CATEGORY_STATUS, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/mibot/core/shell/BuiltinShellStatus;", "getStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "pairingDiscovery", "Lcom/mibot/core/shell/PairingDiscovery;", "getPairingDiscovery", "paired", "", "getPaired", "()Z", "restart", "Lcom/mibot/core/shell/HelperRestart;", "getRestart", "()Lcom/mibot/core/shell/HelperRestart;", "rootStart", "getRootStart", "startDiscovery", "", "stopDiscovery", "startPairing", "code", "", "port", "", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retry", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unpair", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BuiltinShellControl {
    boolean getPaired();

    StateFlow<PairingDiscovery> getPairingDiscovery();

    HelperRestart getRestart();

    boolean getRootStart();

    StateFlow<BuiltinShellStatus> getStatus();

    Object retry(Continuation<? super Unit> continuation);

    void startDiscovery();

    Object startPairing(String str, Integer num, Continuation<? super Unit> continuation);

    void stopDiscovery();

    Object unpair(Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: BuiltinShell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getPaired(BuiltinShellControl $this) {
            return !Intrinsics.areEqual($this.getStatus().getValue(), BuiltinShellStatus.NotPaired.INSTANCE);
        }

        public static HelperRestart getRestart(BuiltinShellControl $this) {
            if (Intrinsics.areEqual($this.getStatus().getValue(), new BuiltinShellStatus.Failed(BuiltinShellFailure.UsbHelperStopped, null, 2, null))) {
                return HelperRestart.UsbCommand;
            }
            return $this.getPaired() ? HelperRestart.Wireless : HelperRestart.None;
        }

        public static boolean getRootStart(BuiltinShellControl $this) {
            return false;
        }

        public static /* synthetic */ Object startPairing$default(BuiltinShellControl builtinShellControl, String str, Integer num, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPairing");
            }
            if ((i & 2) != 0) {
                num = null;
            }
            return builtinShellControl.startPairing(str, num, continuation);
        }
    }
}
