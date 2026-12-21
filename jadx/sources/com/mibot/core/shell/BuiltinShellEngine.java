package com.mibot.core.shell;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.adb.AdbConnectionException;
import com.mibot.core.adb.AdbKeyUnreadableException;
import com.mibot.core.adb.AdbPairingException;
import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: BuiltinShellEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 W2\u00020\u0001:\u0001WBm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\b\u00107\u001a\u00020-H\u0002J\b\u00108\u001a\u00020\u0018H\u0002J\b\u00109\u001a\u00020\u0018H\u0002J\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u00020;J\u0006\u0010=\u001a\u00020;J\u0006\u0010>\u001a\u00020;J\u0006\u0010?\u001a\u00020;J\b\u0010@\u001a\u00020\u0018H\u0002J\u000e\u0010A\u001a\u00020-H\u0082@¢\u0006\u0002\u0010BJ\u0010\u0010C\u001a\u00020;2\u0006\u0010D\u001a\u00020\u000eH\u0002J\u000e\u0010E\u001a\u00020;H\u0082@¢\u0006\u0002\u0010BJ\u0010\u0010F\u001a\u00020;2\u0006\u0010G\u001a\u00020HH\u0002J\u0010\u0010I\u001a\u0004\u0018\u00010HH\u0082@¢\u0006\u0002\u0010BJ\u0010\u0010J\u001a\u0004\u0018\u00010HH\u0082@¢\u0006\u0002\u0010BJ\u0014\u0010K\u001a\u00020!2\n\u0010L\u001a\u00060Mj\u0002`NH\u0002J\b\u0010O\u001a\u00020;H\u0016J\b\u0010P\u001a\u00020;H\u0016J \u0010Q\u001a\u00020;2\u0006\u0010R\u001a\u00020!2\b\u0010S\u001a\u0004\u0018\u00010(H\u0096@¢\u0006\u0002\u0010TJ\u000e\u0010U\u001a\u00020;H\u0096@¢\u0006\u0002\u0010BJ\u000e\u0010V\u001a\u00020;H\u0096@¢\u0006\u0002\u0010BR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\"\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010 \u001a\u0004\u0018\u00010!@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00105\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00100¨\u0006X"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellEngine;", "Lcom/mibot/core/shell/BuiltinShellControl;", "platform", "Lcom/mibot/core/shell/BuiltinShellPlatform;", "helper", "Lkotlinx/coroutines/flow/StateFlow;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "io", "Lkotlinx/coroutines/CoroutineDispatcher;", "backoff", "Lcom/mibot/core/shell/Backoff;", "graceMs", "", "handoffTimeoutMs", "discoveryTimeoutMs", "pairingPortTimeoutMs", "autoOn", "Lcom/mibot/core/shell/WirelessDebuggingAutoOn;", "<init>", "(Lcom/mibot/core/shell/BuiltinShellPlatform;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/mibot/core/shell/Backoff;JJJJLcom/mibot/core/shell/WirelessDebuggingAutoOn;)V", "_status", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/core/shell/BuiltinShellStatus;", NotificationCompat.CATEGORY_STATUS, "getStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "_discovery", "Lcom/mibot/core/shell/PairingDiscovery;", "pairingDiscovery", "getPairingDiscovery", "value", "", "lastError", "getLastError", "()Ljava/lang/String;", "launchLock", "Lkotlinx/coroutines/sync/Mutex;", "failures", "", "retryJob", "Lkotlinx/coroutines/Job;", "discoveryJob", "started", "", "paired", "getPaired", "()Z", "restart", "Lcom/mibot/core/shell/HelperRestart;", "getRestart", "()Lcom/mibot/core/shell/HelperRestart;", "rootStart", "getRootStart", "selfStart", "initialStatus", "idleStatus", RootControl.KEY_START, "", "need", "rootChanged", "wirelessDebuggingChanged", "wifiAvailable", "offStatus", "turnOnWirelessDebugging", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "schedule", "delayMs", "launchOnce", "failed", "failure", "Lcom/mibot/core/shell/BuiltinShellFailure;", "attemptRoot", "attempt", "describe", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "startDiscovery", "stopDiscovery", "startPairing", "code", "port", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retry", "unpair", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuiltinShellEngine implements BuiltinShellControl {
    private static final Companion Companion = new Companion(null);
    private static final Set<BuiltinShellFailure> ROOT_ASKABLE = SetsKt.setOf((Object[]) new BuiltinShellFailure[]{BuiltinShellFailure.RootDenied, BuiltinShellFailure.RootNoAnswer, BuiltinShellFailure.RootNoShellUid});
    private final MutableStateFlow<PairingDiscovery> _discovery;
    private final MutableStateFlow<BuiltinShellStatus> _status;
    private final WirelessDebuggingAutoOn autoOn;
    private final Backoff backoff;
    private Job discoveryJob;
    private final long discoveryTimeoutMs;
    private int failures;
    private final long graceMs;
    private final long handoffTimeoutMs;
    private final StateFlow<Object> helper;
    private final CoroutineDispatcher io;
    private volatile String lastError;
    private final Mutex launchLock;
    private final StateFlow<PairingDiscovery> pairingDiscovery;
    private final long pairingPortTimeoutMs;
    private final BuiltinShellPlatform platform;
    private Job retryJob;
    private final CoroutineScope scope;
    private boolean started;
    private final StateFlow<BuiltinShellStatus> status;

    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SuAnswer.values().length];
            try {
                iArr[SuAnswer.Granted.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SuAnswer.Denied.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SuAnswer.NoAnswer.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[SuAnswer.WrongUid.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$attempt$1, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {0, 1}, l = {333, 334}, m = "attempt", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.attempt(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$attemptRoot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {0, 1}, l = {314, 324}, m = "attemptRoot", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C12551 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12551(Continuation<? super C12551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.attemptRoot(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$launchOnce$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {452, 271, 286, 288}, m = "launchOnce", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C12571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12571(Continuation<? super C12571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.launchOnce(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$startPairing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {0, 0, 1}, l = {377, 384, 401}, m = "startPairing", n = {"this", "code", "this"}, s = {"L$0", "L$1", "L$0"})
    static final class C12601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12601(Continuation<? super C12601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.startPairing(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$turnOnWirelessDebugging$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {0}, l = {242}, m = "turnOnWirelessDebugging", n = {"this"}, s = {"L$0"})
    static final class C12611 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12611(Continuation<? super C12611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.turnOnWirelessDebugging(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$unpair$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine", f = "BuiltinShellEngine.kt", i = {0, 0, 1, 1}, l = {453, 430}, m = "unpair", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C12631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12631(Continuation<? super C12631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellEngine.this.unpair(this);
        }
    }

    public BuiltinShellEngine(BuiltinShellPlatform platform, StateFlow<? extends Object> helper, CoroutineScope scope, CoroutineDispatcher io2, Backoff backoff, long graceMs, long handoffTimeoutMs, long discoveryTimeoutMs, long pairingPortTimeoutMs, WirelessDebuggingAutoOn autoOn) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(io2, "io");
        Intrinsics.checkNotNullParameter(backoff, "backoff");
        this.platform = platform;
        this.helper = helper;
        this.scope = scope;
        this.io = io2;
        this.backoff = backoff;
        this.graceMs = graceMs;
        this.handoffTimeoutMs = handoffTimeoutMs;
        this.discoveryTimeoutMs = discoveryTimeoutMs;
        this.pairingPortTimeoutMs = pairingPortTimeoutMs;
        this.autoOn = autoOn;
        this._status = StateFlowKt.MutableStateFlow(initialStatus());
        this.status = FlowKt.asStateFlow(this._status);
        this._discovery = StateFlowKt.MutableStateFlow(PairingDiscovery.Idle.INSTANCE);
        this.pairingDiscovery = FlowKt.asStateFlow(this._discovery);
        this.launchLock = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ BuiltinShellEngine(BuiltinShellPlatform builtinShellPlatform, StateFlow stateFlow, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Backoff backoff, long j, long j2, long j3, long j4, WirelessDebuggingAutoOn wirelessDebuggingAutoOn, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(builtinShellPlatform, stateFlow, coroutineScope, coroutineDispatcher, (i & 16) != 0 ? new Backoff(0L, 0L, 0, 7, null) : backoff, (i & 32) != 0 ? 3000L : j, (i & 64) != 0 ? 15000L : j2, (i & 128) != 0 ? 600000L : j3, (i & 256) != 0 ? 5000L : j4, (i & 512) != 0 ? null : wirelessDebuggingAutoOn);
    }

    @Override // com.mibot.core.shell.BuiltinShellControl
    public StateFlow<BuiltinShellStatus> getStatus() {
        return this.status;
    }

    @Override // com.mibot.core.shell.BuiltinShellControl
    public StateFlow<PairingDiscovery> getPairingDiscovery() {
        return this.pairingDiscovery;
    }

    public final String getLastError() {
        return this.lastError;
    }

    @Override // com.mibot.core.shell.BuiltinShellControl
    public boolean getPaired() {
        return this.platform.paired();
    }

    @Override // com.mibot.core.shell.BuiltinShellControl
    public HelperRestart getRestart() {
        if (this.platform.paired()) {
            return HelperRestart.Wireless;
        }
        return this.platform.usbStarted() ? HelperRestart.UsbCommand : HelperRestart.None;
    }

    @Override // com.mibot.core.shell.BuiltinShellControl
    public boolean getRootStart() {
        return this.platform.rootStart() == RootStart.Ready;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean selfStart() {
        return getRootStart() || this.platform.paired();
    }

    private final BuiltinShellStatus initialStatus() {
        if (this.helper.getValue() != null) {
            return BuiltinShellStatus.Running.INSTANCE;
        }
        if (!selfStart() && !this.platform.usbStarted()) {
            return idleStatus();
        }
        return BuiltinShellStatus.Connecting.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BuiltinShellStatus idleStatus() {
        BuiltinShellFailure it = this.platform.rootStart().getFailure();
        if (it != null) {
            return new BuiltinShellStatus.Failed(it, null, 2, null);
        }
        return this.platform.usbStarted() ? new BuiltinShellStatus.Failed(BuiltinShellFailure.UsbHelperStopped, null, 2, null) : BuiltinShellStatus.NotPaired.INSTANCE;
    }

    public final synchronized void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        Ref.BooleanRef first = new Ref.BooleanRef();
        first.element = true;
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C12591(first, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine$start$1", f = "BuiltinShellEngine.kt", i = {}, l = {TarConstants.PREFIXLEN}, m = "invokeSuspend", n = {}, s = {})
    static final class C12591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $first;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12591(Ref.BooleanRef booleanRef, Continuation<? super C12591> continuation) {
            super(2, continuation);
            this.$first = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellEngine.this.new C12591(this.$first, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow stateFlow = BuiltinShellEngine.this.helper;
                    final BuiltinShellEngine builtinShellEngine = BuiltinShellEngine.this;
                    final Ref.BooleanRef booleanRef = this.$first;
                    this.label = 1;
                    if (stateFlow.collect(new FlowCollector() { // from class: com.mibot.core.shell.BuiltinShellEngine.start.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object h, Continuation<? super Unit> continuation) {
                            if (h == null) {
                                if (!builtinShellEngine.selfStart()) {
                                    if (builtinShellEngine.platform.usbStarted()) {
                                        builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                        builtinShellEngine.schedule(builtinShellEngine.graceMs);
                                    } else {
                                        builtinShellEngine._status.setValue(builtinShellEngine.idleStatus());
                                    }
                                } else {
                                    if (Intrinsics.areEqual(builtinShellEngine._status.getValue(), BuiltinShellStatus.Running.INSTANCE)) {
                                        builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                                    }
                                    builtinShellEngine.schedule(booleanRef.element ? builtinShellEngine.graceMs : builtinShellEngine.backoff.getBaseMs());
                                }
                            } else {
                                BuiltinShellEngine builtinShellEngine2 = builtinShellEngine;
                                BuiltinShellEngine builtinShellEngine3 = builtinShellEngine;
                                synchronized (builtinShellEngine2) {
                                    builtinShellEngine3.failures = 0;
                                    Job job = builtinShellEngine3.retryJob;
                                    if (job != null) {
                                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                        Unit unit = Unit.INSTANCE;
                                    }
                                }
                                WirelessDebuggingAutoOn wirelessDebuggingAutoOn = builtinShellEngine.autoOn;
                                if (wirelessDebuggingAutoOn != null) {
                                    wirelessDebuggingAutoOn.reset();
                                }
                                if (!builtinShellEngine.platform.paired() && builtinShellEngine.platform.rootStart() == RootStart.Off) {
                                    builtinShellEngine.platform.setUsbStarted(true);
                                }
                                builtinShellEngine._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                            }
                            booleanRef.element = false;
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void need() {
        if (this.helper.getValue() != null || !selfStart()) {
            return;
        }
        synchronized (this) {
            Job job = this.retryJob;
            boolean z = false;
            if (job != null && job.isActive()) {
                z = true;
            }
            if (z) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            if (this.launchLock.isLocked()) {
                return;
            }
            schedule(0L);
        }
    }

    public final void rootChanged() {
        if (this.helper.getValue() != null) {
            return;
        }
        synchronized (this) {
            this.failures = 0;
            Job job = this.retryJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                Unit unit = Unit.INSTANCE;
            }
        }
        if (selfStart()) {
            schedule(0L);
        } else {
            this._status.setValue(idleStatus());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final void wirelessDebuggingChanged() {
        boolean z;
        if (this.helper.getValue() != null || !this.platform.paired() || getRootStart()) {
            return;
        }
        WirelessDebuggingAutoOn wirelessDebuggingAutoOn = this.autoOn;
        if (wirelessDebuggingAutoOn != null) {
            z = wirelessDebuggingAutoOn.getWriting();
        }
        if (z) {
            return;
        }
        if (Intrinsics.areEqual((Object) this.platform.wirelessDebugging(), (Object) false)) {
            this._status.setValue(offStatus());
            return;
        }
        WirelessDebuggingAutoOn wirelessDebuggingAutoOn2 = this.autoOn;
        if (wirelessDebuggingAutoOn2 != null) {
            wirelessDebuggingAutoOn2.reset();
        }
        synchronized (this) {
            this.failures = 0;
            Unit unit = Unit.INSTANCE;
        }
        schedule(0L);
    }

    public final void wifiAvailable() {
        WirelessDebuggingAutoOn wirelessDebuggingAutoOn = this.autoOn;
        if (wirelessDebuggingAutoOn != null) {
            wirelessDebuggingAutoOn.reset();
        }
        BuiltinShellStatus s = this._status.getValue();
        boolean off = Intrinsics.areEqual(s, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE) || Intrinsics.areEqual(s, new BuiltinShellStatus.Failed(BuiltinShellFailure.WifiNotAllowed, null, 2, null));
        if (Intrinsics.areEqual(s, new BuiltinShellStatus.Failed(BuiltinShellFailure.NoWifi, null, 2, null)) || (this.autoOn != null && off)) {
            synchronized (this) {
                this.failures = 0;
                Unit unit = Unit.INSTANCE;
            }
            schedule(0L);
        }
    }

    private final BuiltinShellStatus offStatus() {
        StateFlow<AutoOnBlock> blocked;
        WirelessDebuggingAutoOn wirelessDebuggingAutoOn = this.autoOn;
        return ((wirelessDebuggingAutoOn == null || (blocked = wirelessDebuggingAutoOn.getBlocked()) == null) ? null : blocked.getValue()) == AutoOnBlock.NotAllowedHere ? new BuiltinShellStatus.Failed(BuiltinShellFailure.WifiNotAllowed, null, 2, null) : BuiltinShellStatus.WirelessDebuggingOff.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object turnOnWirelessDebugging(Continuation<? super Boolean> continuation) {
        C12611 c12611;
        BuiltinShellEngine builtinShellEngine;
        Object objWithContext;
        BuiltinShellEngine builtinShellEngine2;
        if (continuation instanceof C12611) {
            c12611 = (C12611) continuation;
            if ((c12611.label & Integer.MIN_VALUE) != 0) {
                c12611.label -= Integer.MIN_VALUE;
            } else {
                c12611 = new C12611(continuation);
            }
        } else {
            c12611 = new C12611(continuation);
        }
        C12611 c12612 = c12611;
        Object $result = c12612.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12612.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                builtinShellEngine = this;
                WirelessDebuggingAutoOn auto = builtinShellEngine.autoOn;
                if (auto == null) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    boolBoxBoolean.booleanValue();
                    builtinShellEngine._status.setValue(builtinShellEngine.offStatus());
                    return boolBoxBoolean;
                }
                AutoOnGate g = auto.gate(builtinShellEngine.platform.wifiConnected());
                if (Intrinsics.areEqual(g, AutoOnGate.Act.INSTANCE)) {
                    builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                    CoroutineDispatcher coroutineDispatcher = builtinShellEngine.io;
                    C12622 c12622 = new C12622(auto, null);
                    c12612.L$0 = builtinShellEngine;
                    c12612.label = 1;
                    objWithContext = BuildersKt.withContext(coroutineDispatcher, c12622, c12612);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    builtinShellEngine2 = builtinShellEngine;
                    if (((Boolean) objWithContext).booleanValue()) {
                        return Boxing.boxBoolean(true);
                    }
                    builtinShellEngine = builtinShellEngine2;
                } else if (g instanceof AutoOnGate.Wait) {
                    synchronized (builtinShellEngine) {
                        builtinShellEngine.retryJob = BuildersKt__Builders_commonKt.launch$default(builtinShellEngine.scope, null, null, new BuiltinShellEngine$turnOnWirelessDebugging$3$1(g, builtinShellEngine, null), 3, null);
                        Unit unit = Unit.INSTANCE;
                    }
                } else if (!(g instanceof AutoOnGate.Skip)) {
                    throw new NoWhenBranchMatchedException();
                }
                builtinShellEngine._status.setValue(builtinShellEngine.offStatus());
                return Boxing.boxBoolean(false);
            case 1:
                builtinShellEngine2 = (BuiltinShellEngine) c12612.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                if (((Boolean) objWithContext).booleanValue()) {
                    return Boxing.boxBoolean(true);
                }
                builtinShellEngine = builtinShellEngine2;
                builtinShellEngine._status.setValue(builtinShellEngine.offStatus());
                return Boxing.boxBoolean(false);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$turnOnWirelessDebugging$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine$turnOnWirelessDebugging$2", f = "BuiltinShellEngine.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {})
    static final class C12622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ WirelessDebuggingAutoOn $auto;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12622(WirelessDebuggingAutoOn wirelessDebuggingAutoOn, Continuation<? super C12622> continuation) {
            super(2, continuation);
            this.$auto = wirelessDebuggingAutoOn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12622(this.$auto, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C12622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objTurnOn = this.$auto.turnOn(this);
                    return objTurnOn == coroutine_suspended ? coroutine_suspended : objTurnOn;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$schedule$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine$schedule$1", f = "BuiltinShellEngine.kt", i = {}, l = {261, 262}, m = "invokeSuspend", n = {}, s = {})
    static final class C12581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ BuiltinShellEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12581(long j, BuiltinShellEngine builtinShellEngine, Continuation<? super C12581> continuation) {
            super(2, continuation);
            this.$delayMs = j;
            this.this$0 = builtinShellEngine;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12581(this.$delayMs, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0039 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(this.$delayMs, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 2;
                    if (this.this$0.launchOnce(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    this.label = 2;
                    if (this.this$0.launchOnce(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void schedule(long delayMs) {
        Job job = this.retryJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.retryJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C12581(delayMs, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:33:0x00a1, B:35:0x00a9, B:37:0x00af), top: B:81:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00af A[Catch: all -> 0x016c, TRY_LEAVE, TryCatch #1 {all -> 0x016c, blocks: (B:33:0x00a1, B:35:0x00a9, B:37:0x00af), top: B:81:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc A[Catch: all -> 0x006c, TryCatch #2 {all -> 0x006c, blocks: (B:63:0x0135, B:23:0x0066, B:41:0x00c8, B:43:0x00cc, B:44:0x00d6, B:46:0x00de, B:49:0x00eb, B:51:0x00f3, B:52:0x0101, B:54:0x0112), top: B:83:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6 A[Catch: all -> 0x006c, TryCatch #2 {all -> 0x006c, blocks: (B:63:0x0135, B:23:0x0066, B:41:0x00c8, B:43:0x00cc, B:44:0x00d6, B:46:0x00de, B:49:0x00eb, B:51:0x00f3, B:52:0x0101, B:54:0x0112), top: B:83:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00de A[Catch: all -> 0x006c, TryCatch #2 {all -> 0x006c, blocks: (B:63:0x0135, B:23:0x0066, B:41:0x00c8, B:43:0x00cc, B:44:0x00d6, B:46:0x00de, B:49:0x00eb, B:51:0x00f3, B:52:0x0101, B:54:0x0112), top: B:83:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f3 A[Catch: all -> 0x006c, TryCatch #2 {all -> 0x006c, blocks: (B:63:0x0135, B:23:0x0066, B:41:0x00c8, B:43:0x00cc, B:44:0x00d6, B:46:0x00de, B:49:0x00eb, B:51:0x00f3, B:52:0x0101, B:54:0x0112), top: B:83:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0101 A[Catch: all -> 0x006c, TryCatch #2 {all -> 0x006c, blocks: (B:63:0x0135, B:23:0x0066, B:41:0x00c8, B:43:0x00cc, B:44:0x00d6, B:46:0x00de, B:49:0x00eb, B:51:0x00f3, B:52:0x0101, B:54:0x0112), top: B:83:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0112 A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #2 {all -> 0x006c, blocks: (B:63:0x0135, B:23:0x0066, B:41:0x00c8, B:43:0x00cc, B:44:0x00d6, B:46:0x00de, B:49:0x00eb, B:51:0x00f3, B:52:0x0101, B:54:0x0112), top: B:83:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0129  */
    /* JADX WARN: Code duplicated, block: B:65:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x014a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0154 A[Catch: all -> 0x003e, TryCatch #4 {all -> 0x003e, blocks: (B:13:0x0038, B:67:0x014f, B:69:0x0154, B:72:0x0163, B:70:0x015e), top: B:86:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x015e A[Catch: all -> 0x003e, TryCatch #4 {all -> 0x003e, blocks: (B:13:0x0038, B:67:0x014f, B:69:0x0154, B:72:0x0163, B:70:0x015e), top: B:86:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object launchOnce(Continuation<? super Unit> continuation) throws Throwable {
        C12571 c12571;
        BuiltinShellEngine builtinShellEngine;
        BuiltinShellEngine builtinShellEngine2;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        Throwable th;
        Object $this$withLock_u24default$iv2;
        Object owner$iv2;
        Mutex $this$withLock_u24default$iv3;
        Object objAttemptRoot;
        Object objTurnOnWirelessDebugging;
        BuiltinShellFailure failure;
        Object objAttempt;
        BuiltinShellEngine builtinShellEngine3;
        BuiltinShellFailure failure2;
        if (continuation instanceof C12571) {
            c12571 = (C12571) continuation;
            if ((c12571.label & Integer.MIN_VALUE) != 0) {
                c12571.label -= Integer.MIN_VALUE;
            } else {
                c12571 = new C12571(continuation);
            }
        } else {
            c12571 = new C12571(continuation);
        }
        Object $result = c12571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12571.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex $this$withLock_u24default$iv4 = this.launchLock;
                c12571.L$0 = this;
                c12571.L$1 = $this$withLock_u24default$iv4;
                c12571.label = 1;
                if ($this$withLock_u24default$iv4.lock(null, c12571) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                builtinShellEngine = this;
                builtinShellEngine2 = null;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                owner$iv = null;
                try {
                    if (builtinShellEngine.helper.getValue() != null) {
                        if (builtinShellEngine.getRootStart()) {
                            builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                            c12571.L$0 = builtinShellEngine;
                            c12571.L$1 = $this$withLock_u24default$iv;
                            c12571.label = 2;
                            objAttemptRoot = builtinShellEngine.attemptRoot(c12571);
                            if (objAttemptRoot == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Mutex mutex = $this$withLock_u24default$iv;
                            $this$withLock_u24default$iv2 = owner$iv;
                            owner$iv2 = null;
                            $this$withLock_u24default$iv3 = mutex;
                            failure = (BuiltinShellFailure) objAttemptRoot;
                            if (failure != null) {
                                builtinShellEngine.lastError = null;
                                builtinShellEngine._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                            } else if (!builtinShellEngine.platform.paired()) {
                                builtinShellEngine.failed(failure);
                            }
                            owner$iv = $this$withLock_u24default$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                        } else {
                            Mutex mutex2 = $this$withLock_u24default$iv;
                            $this$withLock_u24default$iv2 = owner$iv;
                            owner$iv2 = null;
                            $this$withLock_u24default$iv3 = mutex2;
                        }
                        if (builtinShellEngine.platform.paired()) {
                            if (Intrinsics.areEqual(builtinShellEngine.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                c12571.L$0 = builtinShellEngine;
                                c12571.L$1 = $this$withLock_u24default$iv3;
                                c12571.label = 3;
                                objTurnOnWirelessDebugging = builtinShellEngine.turnOnWirelessDebugging(c12571);
                                if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                try {
                                    if (((Boolean) objTurnOnWirelessDebugging).booleanValue()) {
                                        owner$iv = $this$withLock_u24default$iv2;
                                        $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                    }
                                } catch (Throwable th2) {
                                    owner$iv = $this$withLock_u24default$iv2;
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                    th = th2;
                                    $this$withLock_u24default$iv.unlock(owner$iv);
                                    throw th;
                                }
                            }
                            builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                            c12571.L$0 = builtinShellEngine;
                            c12571.L$1 = $this$withLock_u24default$iv3;
                            c12571.label = 4;
                            objAttempt = builtinShellEngine.attempt(c12571);
                            if (objAttempt == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            owner$iv = $this$withLock_u24default$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                            builtinShellEngine3 = builtinShellEngine;
                            failure2 = (BuiltinShellFailure) objAttempt;
                            if (failure2 == null) {
                                builtinShellEngine3.lastError = null;
                                builtinShellEngine3._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                            } else {
                                builtinShellEngine3.failed(failure2);
                            }
                        } else {
                            builtinShellEngine._status.setValue(builtinShellEngine.idleStatus());
                            owner$iv = $this$withLock_u24default$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return unit;
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th;
                }
            case 1:
                builtinShellEngine2 = null;
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c12571.L$1;
                BuiltinShellEngine builtinShellEngine4 = (BuiltinShellEngine) c12571.L$0;
                ResultKt.throwOnFailure($result);
                builtinShellEngine = builtinShellEngine4;
                if (builtinShellEngine.helper.getValue() != null) {
                    if (builtinShellEngine.getRootStart()) {
                        builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                        c12571.L$0 = builtinShellEngine;
                        c12571.L$1 = $this$withLock_u24default$iv;
                        c12571.label = 2;
                        objAttemptRoot = builtinShellEngine.attemptRoot(c12571);
                        if (objAttemptRoot == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Mutex mutex3 = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv2 = owner$iv;
                        owner$iv2 = null;
                        $this$withLock_u24default$iv3 = mutex3;
                        failure = (BuiltinShellFailure) objAttemptRoot;
                        if (failure != null) {
                            builtinShellEngine.lastError = null;
                            builtinShellEngine._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                        } else if (!builtinShellEngine.platform.paired()) {
                            builtinShellEngine.failed(failure);
                        }
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    } else {
                        Mutex mutex4 = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv2 = owner$iv;
                        owner$iv2 = null;
                        $this$withLock_u24default$iv3 = mutex4;
                    }
                    if (builtinShellEngine.platform.paired()) {
                        builtinShellEngine._status.setValue(builtinShellEngine.idleStatus());
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    } else {
                        if (Intrinsics.areEqual(builtinShellEngine.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                            c12571.L$0 = builtinShellEngine;
                            c12571.L$1 = $this$withLock_u24default$iv3;
                            c12571.label = 3;
                            objTurnOnWirelessDebugging = builtinShellEngine.turnOnWirelessDebugging(c12571);
                            if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (((Boolean) objTurnOnWirelessDebugging).booleanValue()) {
                                owner$iv = $this$withLock_u24default$iv2;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                            }
                        }
                        builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                        c12571.L$0 = builtinShellEngine;
                        c12571.L$1 = $this$withLock_u24default$iv3;
                        c12571.label = 4;
                        objAttempt = builtinShellEngine.attempt(c12571);
                        if (objAttempt == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                        builtinShellEngine3 = builtinShellEngine;
                        failure2 = (BuiltinShellFailure) objAttempt;
                        if (failure2 == null) {
                            builtinShellEngine3.lastError = null;
                            builtinShellEngine3._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                        } else {
                            builtinShellEngine3.failed(failure2);
                        }
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                $this$withLock_u24default$iv.unlock(owner$iv);
                return unit2;
            case 2:
                builtinShellEngine2 = null;
                owner$iv2 = null;
                $this$withLock_u24default$iv2 = null;
                $this$withLock_u24default$iv3 = (Mutex) c12571.L$1;
                builtinShellEngine = (BuiltinShellEngine) c12571.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objAttemptRoot = $result;
                    failure = (BuiltinShellFailure) objAttemptRoot;
                    if (failure != null) {
                        if (!builtinShellEngine.platform.paired()) {
                            builtinShellEngine.failed(failure);
                        } else if (builtinShellEngine.platform.paired()) {
                            builtinShellEngine._status.setValue(builtinShellEngine.idleStatus());
                            owner$iv = $this$withLock_u24default$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                        } else {
                            if (Intrinsics.areEqual(builtinShellEngine.platform.wirelessDebugging(), Boxing.boxBoolean(false))) {
                                c12571.L$0 = builtinShellEngine;
                                c12571.L$1 = $this$withLock_u24default$iv3;
                                c12571.label = 3;
                                objTurnOnWirelessDebugging = builtinShellEngine.turnOnWirelessDebugging(c12571);
                                if (objTurnOnWirelessDebugging == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (((Boolean) objTurnOnWirelessDebugging).booleanValue()) {
                                    owner$iv = $this$withLock_u24default$iv2;
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                }
                            }
                            builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                            c12571.L$0 = builtinShellEngine;
                            c12571.L$1 = $this$withLock_u24default$iv3;
                            c12571.label = 4;
                            objAttempt = builtinShellEngine.attempt(c12571);
                            if (objAttempt == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            owner$iv = $this$withLock_u24default$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                            builtinShellEngine3 = builtinShellEngine;
                            failure2 = (BuiltinShellFailure) objAttempt;
                            if (failure2 == null) {
                                builtinShellEngine3.lastError = null;
                                builtinShellEngine3._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                            } else {
                                builtinShellEngine3.failed(failure2);
                            }
                        }
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return unit3;
                    }
                    builtinShellEngine.lastError = null;
                    builtinShellEngine._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                    owner$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    Unit unit4 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return unit4;
                } catch (Throwable th4) {
                    owner$iv = null;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    th = th4;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th;
                }
            case 3:
                builtinShellEngine2 = null;
                owner$iv2 = null;
                $this$withLock_u24default$iv = (Mutex) c12571.L$1;
                BuiltinShellEngine builtinShellEngine5 = (BuiltinShellEngine) c12571.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objTurnOnWirelessDebugging = $result;
                    builtinShellEngine = builtinShellEngine5;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv2 = null;
                    if (((Boolean) objTurnOnWirelessDebugging).booleanValue()) {
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    } else {
                        builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                        c12571.L$0 = builtinShellEngine;
                        c12571.L$1 = $this$withLock_u24default$iv3;
                        c12571.label = 4;
                        objAttempt = builtinShellEngine.attempt(c12571);
                        if (objAttempt == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                        builtinShellEngine3 = builtinShellEngine;
                        failure2 = (BuiltinShellFailure) objAttempt;
                        if (failure2 == null) {
                            builtinShellEngine3.lastError = null;
                            builtinShellEngine3._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                        } else {
                            builtinShellEngine3.failed(failure2);
                        }
                    }
                    Unit unit5 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return unit5;
                } catch (Throwable th5) {
                    owner$iv = null;
                    th = th5;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th;
                }
            case 4:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c12571.L$1;
                builtinShellEngine3 = (BuiltinShellEngine) c12571.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objAttempt = $result;
                    failure2 = (BuiltinShellFailure) objAttempt;
                    if (failure2 == null) {
                        builtinShellEngine3.lastError = null;
                        builtinShellEngine3._status.setValue(BuiltinShellStatus.Running.INSTANCE);
                    } else {
                        builtinShellEngine3.failed(failure2);
                    }
                    Unit unit6 = Unit.INSTANCE;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return unit6;
                } catch (Throwable th6) {
                    th = th6;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void failed(BuiltinShellFailure failure) {
        int next;
        Long lDelayAfter;
        this._status.setValue(new BuiltinShellStatus.Failed(failure, null, 2, null));
        synchronized (this) {
            this.failures++;
            next = this.failures;
        }
        if (BuiltinShellFailures.INSTANCE.retryable(failure) && (lDelayAfter = this.backoff.delayAfter(next)) != null) {
            long d = lDelayAfter.longValue();
            synchronized (this) {
                this.retryJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new BuiltinShellEngine$failed$1$1$1(d, this, null), 3, null);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.mibot.core.shell.BuiltinShellEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final Object attemptRoot(Continuation<? super BuiltinShellFailure> continuation) {
        C12551 c12551;
        Object objWithContext;
        SuAnswer suAnswer;
        Object objWithTimeoutOrNull;
        BuiltinShellEngine builtinShellEngine;
        if (continuation instanceof C12551) {
            c12551 = (C12551) continuation;
            if ((c12551.label & Integer.MIN_VALUE) != 0) {
                c12551.label -= Integer.MIN_VALUE;
            } else {
                c12551 = new C12551(continuation);
            }
        } else {
            c12551 = new C12551(continuation);
        }
        Object obj = c12551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        BuiltinShellEngine builtinShellEngine2 = c12551.label;
        try {
            switch (builtinShellEngine2) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    BuiltinShellEngine builtinShellEngine3 = this;
                    CoroutineDispatcher coroutineDispatcher = builtinShellEngine3.io;
                    BuiltinShellEngine$attemptRoot$answer$1 builtinShellEngine$attemptRoot$answer$1 = new BuiltinShellEngine$attemptRoot$answer$1(builtinShellEngine3, null);
                    c12551.L$0 = builtinShellEngine3;
                    c12551.label = 1;
                    objWithContext = BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$attemptRoot$answer$1, c12551);
                    builtinShellEngine2 = builtinShellEngine3;
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    suAnswer = (SuAnswer) objWithContext;
                    if (suAnswer == null) {
                        BuiltinShellFailure builtinShellFailure = BuiltinShellFailure.RootUnavailable;
                        builtinShellEngine2.lastError = "su not found";
                        return builtinShellFailure;
                    }
                    builtinShellEngine2.platform.setRootAnswer(suAnswer);
                    switch (WhenMappings.$EnumSwitchMapping$0[suAnswer.ordinal()]) {
                        case 1:
                            long j = builtinShellEngine2.handoffTimeoutMs;
                            C12562 c12562 = new C12562(null);
                            c12551.L$0 = builtinShellEngine2;
                            c12551.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, c12562, c12551);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            builtinShellEngine = builtinShellEngine2;
                            break;
                        case 2:
                            BuiltinShellFailure builtinShellFailure2 = BuiltinShellFailure.RootDenied;
                            builtinShellEngine2.lastError = "su denied";
                            return builtinShellFailure2;
                        case 3:
                            BuiltinShellFailure builtinShellFailure3 = BuiltinShellFailure.RootNoAnswer;
                            builtinShellEngine2.lastError = "su did not answer";
                            return builtinShellFailure3;
                        case 4:
                            BuiltinShellFailure builtinShellFailure4 = BuiltinShellFailure.RootNoShellUid;
                            builtinShellEngine2.lastError = "su cannot switch to the shell uid";
                            return builtinShellFailure4;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    if (objWithTimeoutOrNull != null) {
                        return null;
                    }
                    BuiltinShellFailure builtinShellFailure5 = BuiltinShellFailure.HelperStartFailed;
                    builtinShellEngine.lastError = "helper handoff timed out (root)";
                    return builtinShellFailure5;
                case 1:
                    BuiltinShellEngine builtinShellEngine4 = (BuiltinShellEngine) c12551.L$0;
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                    builtinShellEngine2 = builtinShellEngine4;
                    suAnswer = (SuAnswer) objWithContext;
                    if (suAnswer == null) {
                        BuiltinShellFailure builtinShellFailure6 = BuiltinShellFailure.RootUnavailable;
                        builtinShellEngine2.lastError = "su not found";
                        return builtinShellFailure6;
                    }
                    builtinShellEngine2.platform.setRootAnswer(suAnswer);
                    switch (WhenMappings.$EnumSwitchMapping$0[suAnswer.ordinal()]) {
                        case 1:
                            long j2 = builtinShellEngine2.handoffTimeoutMs;
                            C12562 c12563 = new C12562(null);
                            c12551.L$0 = builtinShellEngine2;
                            c12551.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j2, c12563, c12551);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            builtinShellEngine = builtinShellEngine2;
                            break;
                        case 2:
                            BuiltinShellFailure builtinShellFailure7 = BuiltinShellFailure.RootDenied;
                            builtinShellEngine2.lastError = "su denied";
                            return builtinShellFailure7;
                        case 3:
                            BuiltinShellFailure builtinShellFailure8 = BuiltinShellFailure.RootNoAnswer;
                            builtinShellEngine2.lastError = "su did not answer";
                            return builtinShellFailure8;
                        case 4:
                            BuiltinShellFailure builtinShellFailure9 = BuiltinShellFailure.RootNoShellUid;
                            builtinShellEngine2.lastError = "su cannot switch to the shell uid";
                            return builtinShellFailure9;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    if (objWithTimeoutOrNull != null) {
                        return null;
                    }
                    BuiltinShellFailure builtinShellFailure10 = BuiltinShellFailure.HelperStartFailed;
                    builtinShellEngine.lastError = "helper handoff timed out (root)";
                    return builtinShellFailure10;
                case 2:
                    BuiltinShellEngine builtinShellEngine5 = (BuiltinShellEngine) c12551.L$0;
                    ResultKt.throwOnFailure(obj);
                    objWithTimeoutOrNull = obj;
                    builtinShellEngine = builtinShellEngine5;
                    if (objWithTimeoutOrNull != null) {
                        return null;
                    }
                    BuiltinShellFailure builtinShellFailure11 = BuiltinShellFailure.HelperStartFailed;
                    builtinShellEngine.lastError = "helper handoff timed out (root)";
                    return builtinShellFailure11;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            builtinShellEngine2.lastError = builtinShellEngine2.describe(e2);
            return BuiltinShellFailure.Unknown;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$attemptRoot$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine$attemptRoot$2", f = "BuiltinShellEngine.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {})
    static final class C12562 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        int label;

        C12562(Continuation<? super C12562> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellEngine.this.new C12562(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C12562) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$attemptRoot$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: BuiltinShellEngine.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine$attemptRoot$2$1", f = "BuiltinShellEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Object, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Object it = this.L$0;
                        return Boxing.boxBoolean(it != null);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objFirst = FlowKt.first(BuiltinShellEngine.this.helper, new AnonymousClass1(null), this);
                    return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$attempt$2, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine$attempt$2", f = "BuiltinShellEngine.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellEngine.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuiltinShellEngine.this.platform.launchHelper(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$attempt$3, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine$attempt$3", f = "BuiltinShellEngine.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellEngine.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.core.shell.BuiltinShellEngine$attempt$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: BuiltinShellEngine.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.core.shell.BuiltinShellEngine$attempt$3$1", f = "BuiltinShellEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Object, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Object it = this.L$0;
                        return Boxing.boxBoolean(it != null);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objFirst = FlowKt.first(BuiltinShellEngine.this.helper, new AnonymousClass1(null), this);
                    return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079 A[Catch: Exception -> 0x0036, AdbKeyUnreadableException -> 0x0038, AdbConnectionException -> 0x003a, CancellationException -> 0x00c7, TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00c7, blocks: (B:13:0x0031, B:34:0x0079, B:22:0x0041, B:28:0x0060, B:25:0x0049), top: B:53:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.mibot.core.shell.BuiltinShellEngine] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.mibot.core.shell.BuiltinShellEngine] */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.mibot.core.shell.BuiltinShellEngine] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.mibot.core.shell.BuiltinShellEngine] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.mibot.core.shell.BuiltinShellEngine] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.mibot.core.shell.BuiltinShellEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    public final Object attempt(Continuation<? super BuiltinShellFailure> continuation) {
        AnonymousClass1 anonymousClass1;
        Exception e;
        ?? r2;
        AdbKeyUnreadableException e2;
        AdbConnectionException e3;
        Object objWithTimeoutOrNull;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r3 = anonymousClass1.label;
        try {
            try {
                switch (r3) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        BuiltinShellEngine builtinShellEngine = this;
                        CoroutineDispatcher coroutineDispatcher = builtinShellEngine.io;
                        AnonymousClass2 anonymousClass2 = builtinShellEngine.new AnonymousClass2(null);
                        anonymousClass1.L$0 = builtinShellEngine;
                        anonymousClass1.label = 1;
                        r3 = builtinShellEngine;
                        if (BuildersKt.withContext(coroutineDispatcher, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        long j = r3.handoffTimeoutMs;
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
                        anonymousClass1.L$0 = r3;
                        anonymousClass1.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass3, anonymousClass1);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r2 = r3;
                        if (objWithTimeoutOrNull != null) {
                            return null;
                        }
                        BuiltinShellFailure builtinShellFailure = BuiltinShellFailure.HelperStartFailed;
                        r2.lastError = "helper handoff timed out";
                        return builtinShellFailure;
                    case 1:
                        BuiltinShellEngine builtinShellEngine2 = (BuiltinShellEngine) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj);
                        r3 = builtinShellEngine2;
                        long j2 = r3.handoffTimeoutMs;
                        AnonymousClass3 anonymousClass4 = new AnonymousClass3(null);
                        anonymousClass1.L$0 = r3;
                        anonymousClass1.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j2, anonymousClass4, anonymousClass1);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r2 = r3;
                        if (objWithTimeoutOrNull != null) {
                            return null;
                        }
                        BuiltinShellFailure builtinShellFailure2 = BuiltinShellFailure.HelperStartFailed;
                        r2.lastError = "helper handoff timed out";
                        return builtinShellFailure2;
                    case 2:
                        r2 = (BuiltinShellEngine) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objWithTimeoutOrNull = obj;
                            r2 = r2;
                            if (objWithTimeoutOrNull != null) {
                                return null;
                            }
                            BuiltinShellFailure builtinShellFailure3 = BuiltinShellFailure.HelperStartFailed;
                            r2.lastError = "helper handoff timed out";
                            return builtinShellFailure3;
                        } catch (AdbConnectionException e4) {
                            e3 = e4;
                            r2.lastError = r2.describe(e3);
                            BuiltinShellFailure builtinShellFailureOfConnection = BuiltinShellFailures.INSTANCE.ofConnection(e3.getReason());
                            return (builtinShellFailureOfConnection != BuiltinShellFailure.ConnectFailed || r2.platform.wifiConnected()) ? builtinShellFailureOfConnection : BuiltinShellFailure.NoWifi;
                        } catch (AdbKeyUnreadableException e5) {
                            e2 = e5;
                            r2.lastError = r2.describe(e2);
                            return BuiltinShellFailure.KeyUnreadable;
                        } catch (Exception e6) {
                            e = e6;
                            r2.lastError = r2.describe(e);
                            return BuiltinShellFailure.Unknown;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e7) {
                throw e7;
            }
        } catch (AdbConnectionException e8) {
            ?? r9 = r3;
            e3 = e8;
            r2 = r9;
        } catch (AdbKeyUnreadableException e9) {
            ?? r10 = r3;
            e2 = e9;
            r2 = r10;
        } catch (Exception e10) {
            ?? r11 = r3;
            e = e10;
            r2 = r11;
        }
    }

    private final String describe(Exception e) {
        String str;
        AdbPairingException.Reason it;
        AdbConnectionException.Reason it2;
        String simpleName = e.getClass().getSimpleName();
        AdbConnectionException adbConnectionException = e instanceof AdbConnectionException ? (AdbConnectionException) e : null;
        String str2 = "";
        if (adbConnectionException == null || (it2 = adbConnectionException.getReason()) == null || (str = "(" + it2 + ")") == null) {
            AdbPairingException adbPairingException = e instanceof AdbPairingException ? (AdbPairingException) e : null;
            str = (adbPairingException == null || (it = adbPairingException.getReason()) == null) ? "" : "(" + it + ")";
        }
        String it3 = e.getMessage();
        if (it3 != null) {
            String it4 = ": " + StringsKt.take(it3, 200);
            if (it4 != null) {
                str2 = it4;
            }
        }
        return simpleName + str + str2;
    }

    @Override // com.mibot.core.shell.BuiltinShellControl
    public void startDiscovery() {
        synchronized (this) {
            Job job = this.discoveryJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this._discovery.setValue(PairingDiscovery.Searching.INSTANCE);
            this.discoveryJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new BuiltinShellEngine$startDiscovery$1$1(this, null), 3, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.mibot.core.shell.BuiltinShellControl
    public void stopDiscovery() {
        synchronized (this) {
            Job job = this.discoveryJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.discoveryJob = null;
            Unit unit = Unit.INSTANCE;
        }
        this._discovery.setValue(PairingDiscovery.Idle.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc A[Catch: Exception -> 0x003d, AdbPairingException -> 0x0040, CancellationException -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #2 {AdbPairingException -> 0x0040, CancellationException -> 0x0043, Exception -> 0x003d, blocks: (B:14:0x0038, B:44:0x00bc), top: B:60:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x0117 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.mibot.core.shell.BuiltinShellEngine] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.mibot.core.shell.BuiltinShellEngine] */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.mibot.core.shell.BuiltinShellEngine] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v6 */
    @Override // com.mibot.core.shell.BuiltinShellControl
    public Object startPairing(String str, Integer num, Continuation<? super Unit> continuation) {
        C12601 c12601;
        BuiltinShellFailure builtinShellFailureOfPairing;
        ?? r11;
        BuiltinShellFailure builtinShellFailure;
        BuiltinShellEngine builtinShellEngine;
        ?? r12;
        BuiltinShellEngine builtinShellEngine2;
        Integer num2;
        Object objWithContext;
        CoroutineDispatcher coroutineDispatcher;
        BuiltinShellEngine$startPairing$failure$1 builtinShellEngine$startPairing$failure$1;
        ?? r13;
        if (continuation instanceof C12601) {
            c12601 = (C12601) continuation;
            if ((c12601.label & Integer.MIN_VALUE) != 0) {
                c12601.label -= Integer.MIN_VALUE;
            } else {
                c12601 = new C12601(continuation);
            }
        } else {
            c12601 = new C12601(continuation);
        }
        Object obj = c12601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12601.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    builtinShellEngine = this;
                    builtinShellEngine._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                    if (num == null) {
                        PairingDiscovery value = builtinShellEngine._discovery.getValue();
                        PairingDiscovery.Found found = value instanceof PairingDiscovery.Found ? (PairingDiscovery.Found) value : null;
                        Integer numBoxInt = found != null ? Boxing.boxInt(found.getPort()) : null;
                        if (numBoxInt == null) {
                            CoroutineDispatcher coroutineDispatcher2 = builtinShellEngine.io;
                            BuiltinShellEngine$startPairing$target$1 builtinShellEngine$startPairing$target$1 = new BuiltinShellEngine$startPairing$target$1(builtinShellEngine, null);
                            c12601.L$0 = builtinShellEngine;
                            c12601.L$1 = str;
                            c12601.label = 1;
                            objWithContext = BuildersKt.withContext(coroutineDispatcher2, builtinShellEngine$startPairing$target$1, c12601);
                            if (objWithContext == coroutine_suspended) {
                                r13 = str;
                                return coroutine_suspended;
                            }
                            r13 = str;
                            Integer num3 = (Integer) objWithContext;
                            r12 = r13;
                            builtinShellEngine2 = builtinShellEngine;
                            num2 = num3;
                        } else {
                            Integer num4 = numBoxInt;
                            r12 = str;
                            builtinShellEngine2 = builtinShellEngine;
                            num2 = num4;
                        }
                    } else {
                        r12 = str;
                        builtinShellEngine2 = builtinShellEngine;
                        num2 = num;
                    }
                    if (num2 == null) {
                        builtinShellEngine2.lastError = "pairing port not found";
                        builtinShellEngine2._status.setValue(new BuiltinShellStatus.Failed(BuiltinShellFailure.PairingWindowClosed, null, 2, null));
                        return Unit.INSTANCE;
                    }
                    coroutineDispatcher = builtinShellEngine2.io;
                    builtinShellEngine$startPairing$failure$1 = new BuiltinShellEngine$startPairing$failure$1(builtinShellEngine2, num2, r12, null);
                    c12601.L$0 = builtinShellEngine2;
                    c12601.L$1 = null;
                    c12601.label = 2;
                    if (BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$startPairing$failure$1, c12601) == coroutine_suspended) {
                        str = builtinShellEngine2;
                        return coroutine_suspended;
                    }
                    str = builtinShellEngine2;
                    builtinShellFailureOfPairing = null;
                    r11 = str;
                    builtinShellFailure = builtinShellFailureOfPairing;
                    if (builtinShellFailure != null) {
                        r11._status.setValue(new BuiltinShellStatus.Failed(builtinShellFailure, null, 2, null));
                        return Unit.INSTANCE;
                    }
                    r11.platform.setPaired(true);
                    r11.stopDiscovery();
                    c12601.L$0 = null;
                    c12601.L$1 = null;
                    c12601.label = 3;
                    if (r11.retry(c12601) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    String str2 = (String) c12601.L$1;
                    BuiltinShellEngine builtinShellEngine3 = (BuiltinShellEngine) c12601.L$0;
                    ResultKt.throwOnFailure(obj);
                    builtinShellEngine = builtinShellEngine3;
                    objWithContext = obj;
                    r13 = str2;
                    r13 = str;
                    Integer num5 = (Integer) objWithContext;
                    r12 = r13;
                    builtinShellEngine2 = builtinShellEngine;
                    num2 = num5;
                    if (num2 == null) {
                        builtinShellEngine2.lastError = "pairing port not found";
                        builtinShellEngine2._status.setValue(new BuiltinShellStatus.Failed(BuiltinShellFailure.PairingWindowClosed, null, 2, null));
                        return Unit.INSTANCE;
                    }
                    coroutineDispatcher = builtinShellEngine2.io;
                    builtinShellEngine$startPairing$failure$1 = new BuiltinShellEngine$startPairing$failure$1(builtinShellEngine2, num2, r12, null);
                    c12601.L$0 = builtinShellEngine2;
                    c12601.L$1 = null;
                    c12601.label = 2;
                    if (BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$startPairing$failure$1, c12601) == coroutine_suspended) {
                        str = builtinShellEngine2;
                        return coroutine_suspended;
                    }
                    str = builtinShellEngine2;
                    builtinShellFailureOfPairing = null;
                    r11 = str;
                    builtinShellFailure = builtinShellFailureOfPairing;
                    if (builtinShellFailure != null) {
                        r11._status.setValue(new BuiltinShellStatus.Failed(builtinShellFailure, null, 2, null));
                        return Unit.INSTANCE;
                    }
                    r11.platform.setPaired(true);
                    r11.stopDiscovery();
                    c12601.L$0 = null;
                    c12601.L$1 = null;
                    c12601.label = 3;
                    if (r11.retry(c12601) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    BuiltinShellEngine builtinShellEngine4 = (BuiltinShellEngine) c12601.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = builtinShellEngine4;
                    str = builtinShellEngine2;
                    builtinShellFailureOfPairing = null;
                    r11 = str;
                    builtinShellFailure = builtinShellFailureOfPairing;
                    if (builtinShellFailure != null) {
                        r11._status.setValue(new BuiltinShellStatus.Failed(builtinShellFailure, null, 2, null));
                        return Unit.INSTANCE;
                    }
                    r11.platform.setPaired(true);
                    r11.stopDiscovery();
                    c12601.L$0 = null;
                    c12601.L$1 = null;
                    c12601.label = 3;
                    if (r11.retry(c12601) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (AdbPairingException e) {
            str.lastError = str.describe(e);
            builtinShellFailureOfPairing = BuiltinShellFailures.INSTANCE.ofPairing(e.getReason());
            r11 = str;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            str.lastError = str.describe(e3);
            builtinShellFailureOfPairing = BuiltinShellFailure.Unknown;
            r11 = str;
        }
    }

    @Override // com.mibot.core.shell.BuiltinShellControl
    public Object retry(Continuation<? super Unit> continuation) {
        synchronized (this) {
            this.failures = 0;
            Job job = this.retryJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                Unit unit = Unit.INSTANCE;
            }
        }
        BuiltinShellStatus s = this._status.getValue();
        if ((s instanceof BuiltinShellStatus.Failed) && ROOT_ASKABLE.contains(((BuiltinShellStatus.Failed) s).getReason())) {
            if (this.platform.requestRootStart()) {
                this._status.setValue(BuiltinShellStatus.Connecting.INSTANCE);
                return Unit.INSTANCE;
            }
            this.platform.setRootAnswer(null);
        }
        WirelessDebuggingAutoOn wirelessDebuggingAutoOn = this.autoOn;
        if (wirelessDebuggingAutoOn != null) {
            wirelessDebuggingAutoOn.reset();
        }
        if (this.helper.getValue() != null) {
            this._status.setValue(BuiltinShellStatus.Running.INSTANCE);
            return Unit.INSTANCE;
        }
        Object objLaunchOnce = launchOnce(continuation);
        return objLaunchOnce == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLaunchOnce : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.shell.BuiltinShellControl
    public Object unpair(Continuation<? super Unit> continuation) throws Throwable {
        C12631 c12631;
        BuiltinShellEngine builtinShellEngine;
        BuiltinShellEngine builtinShellEngine2;
        Mutex $this$withLock_u24default$iv;
        Object $this$withLock_u24default$iv2;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv3;
        Throwable th;
        CoroutineDispatcher coroutineDispatcher;
        BuiltinShellEngine$unpair$3$1 builtinShellEngine$unpair$3$1;
        BuiltinShellEngine builtinShellEngine3;
        if (continuation instanceof C12631) {
            c12631 = (C12631) continuation;
            if ((c12631.label & Integer.MIN_VALUE) != 0) {
                c12631.label -= Integer.MIN_VALUE;
            } else {
                c12631 = new C12631(continuation);
            }
        } else {
            c12631 = new C12631(continuation);
        }
        Object $result = c12631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12631.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                synchronized (this) {
                    Job job = this.retryJob;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        Unit unit = Unit.INSTANCE;
                    }
                    break;
                }
                Mutex $this$withLock_u24default$iv4 = this.launchLock;
                c12631.L$0 = this;
                c12631.L$1 = $this$withLock_u24default$iv4;
                c12631.label = 1;
                if ($this$withLock_u24default$iv4.lock(null, c12631) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                builtinShellEngine = this;
                builtinShellEngine2 = null;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                $this$withLock_u24default$iv2 = null;
                try {
                    coroutineDispatcher = builtinShellEngine.io;
                    builtinShellEngine$unpair$3$1 = new BuiltinShellEngine$unpair$3$1(builtinShellEngine, null);
                    c12631.L$0 = builtinShellEngine;
                    c12631.L$1 = $this$withLock_u24default$iv;
                    c12631.label = 2;
                    if (BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$unpair$3$1, c12631) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    builtinShellEngine3 = builtinShellEngine;
                    builtinShellEngine3.platform.setPaired(false);
                    builtinShellEngine3._status.setValue(BuiltinShellStatus.NotPaired.INSTANCE);
                    Unit unit2 = Unit.INSTANCE;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    owner$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    th = th2;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    throw th;
                }
            case 1:
                builtinShellEngine2 = null;
                $this$withLock_u24default$iv2 = null;
                $this$withLock_u24default$iv = (Mutex) c12631.L$1;
                builtinShellEngine = (BuiltinShellEngine) c12631.L$0;
                ResultKt.throwOnFailure($result);
                coroutineDispatcher = builtinShellEngine.io;
                builtinShellEngine$unpair$3$1 = new BuiltinShellEngine$unpair$3$1(builtinShellEngine, null);
                c12631.L$0 = builtinShellEngine;
                c12631.L$1 = $this$withLock_u24default$iv;
                c12631.label = 2;
                if (BuildersKt.withContext(coroutineDispatcher, builtinShellEngine$unpair$3$1, c12631) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                owner$iv = $this$withLock_u24default$iv2;
                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                builtinShellEngine3 = builtinShellEngine;
                builtinShellEngine3.platform.setPaired(false);
                builtinShellEngine3._status.setValue(BuiltinShellStatus.NotPaired.INSTANCE);
                Unit unit3 = Unit.INSTANCE;
                $this$withLock_u24default$iv3.unlock(owner$iv);
                return Unit.INSTANCE;
            case 2:
                owner$iv = null;
                $this$withLock_u24default$iv3 = (Mutex) c12631.L$1;
                builtinShellEngine3 = (BuiltinShellEngine) c12631.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    builtinShellEngine3.platform.setPaired(false);
                    builtinShellEngine3._status.setValue(BuiltinShellStatus.NotPaired.INSTANCE);
                    Unit unit4 = Unit.INSTANCE;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv3.unlock(owner$iv);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: compiled from: BuiltinShellEngine.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/shell/BuiltinShellEngine$Companion;", "", "<init>", "()V", "ROOT_ASKABLE", "", "Lcom/mibot/core/shell/BuiltinShellFailure;", "getROOT_ASKABLE", "()Ljava/util/Set;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<BuiltinShellFailure> getROOT_ASKABLE() {
            return BuiltinShellEngine.ROOT_ASKABLE;
        }
    }
}
