package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: BuiltinShellEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003H&J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H&J\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u000e\u0010\u0012\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0005H&J\b\u0010\u0015\u001a\u00020\u0005H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096@¢\u0006\u0002\u0010\u0013J\u0012\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0016¨\u0006 "}, d2 = {"Lcom/mibot/core/shell/BuiltinShellPlatform;", "", "paired", "", "setPaired", "", "wirelessDebugging", "()Ljava/lang/Boolean;", "wifiConnected", "findPairingPort", "", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pair", "port", "code", "", "launchHelper", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopHelper", "forget", "usbStarted", "setUsbStarted", "on", "rootStart", "Lcom/mibot/core/shell/RootStart;", "launchHelperAsRoot", "Lcom/mibot/core/shell/SuAnswer;", "setRootAnswer", "answer", "requestRootStart", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BuiltinShellPlatform {
    Object findPairingPort(long j, Continuation<? super Integer> continuation);

    void forget();

    Object launchHelper(Continuation<? super Unit> continuation);

    Object launchHelperAsRoot(Continuation<? super SuAnswer> continuation);

    void pair(int port, String code);

    boolean paired();

    boolean requestRootStart();

    RootStart rootStart();

    void setPaired(boolean paired);

    void setRootAnswer(SuAnswer answer);

    void setUsbStarted(boolean on);

    void stopHelper();

    boolean usbStarted();

    boolean wifiConnected();

    Boolean wirelessDebugging();

    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static RootStart rootStart(BuiltinShellPlatform $this) {
            return RootStart.Off;
        }

        public static Object launchHelperAsRoot(BuiltinShellPlatform $this, Continuation<? super SuAnswer> continuation) {
            return null;
        }

        public static void setRootAnswer(BuiltinShellPlatform $this, SuAnswer answer) {
        }

        public static boolean requestRootStart(BuiltinShellPlatform $this) {
            return false;
        }
    }
}
