package com.openminis.app.sandbox;

import android.content.Context;
import android.util.Log;
import com.mibot.cap.phone.setup.RootControl;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkShellEnvironment;
import com.openminis.app.network.ShellTransparentNet;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TerminalSession.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u0000 C2\u00020\u0001:\u0002CDB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010%\u001a\u00020&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00152\b\b\u0002\u0010*\u001a\u00020\u0015J\u000e\u0010+\u001a\u00020&H\u0082@¢\u0006\u0002\u0010,J\u000e\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020\u000fJ\u000e\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020(J\u0010\u00101\u001a\u00020(2\u0006\u00100\u001a\u00020(H\u0002J\u0010\u00102\u001a\u00020&2\u0006\u00100\u001a\u00020(H\u0007J\u0006\u00103\u001a\u00020&J\u0016\u00104\u001a\u00020&2\u0006\u00105\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u0015J\u0006\u00107\u001a\u00020&J\u0010\u00108\u001a\u00020&2\u0006\u00109\u001a\u00020(H\u0002J\u001c\u0010:\u001a\u00020&2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0<H\u0002J\u0006\u0010=\u001a\u00020&J\u0016\u0010>\u001a\u00020&2\u0006\u0010.\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010?J\u0012\u0010@\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J\u0018\u0010A\u001a\b\u0012\u0004\u0012\u00020(0B2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006E"}, d2 = {"Lcom/openminis/app/sandbox/TerminalSession;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/sandbox/TerminalSession$State;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_outputBytes", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "outputBytes", "Lkotlinx/coroutines/flow/SharedFlow;", "getOutputBytes", "()Lkotlinx/coroutines/flow/SharedFlow;", "_clearVersion", "", "clearVersion", "getClearVersion", "masterFd", "childPid", "readerJob", "Lkotlinx/coroutines/Job;", "useNoSeccomp", "", "sawOutput", "scope", "Lkotlinx/coroutines/CoroutineScope;", "cols", "rows", "isRunning", "()Z", RootControl.KEY_START, "", "sessionId", "", "initialCols", "initialRows", "readLoop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendRawBytes", "bytes", "sendText", "text", "normalizeLineEndings", "sendInput", "sendInterrupt", "setWindowSize", "newCols", "newRows", "stop", "applyTimezone", "tz", "applyEnvMap", "env", "", "clearOutput", "writeInput", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "banner", "buildInteractiveCommand", "", "Companion", "State", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalSession {
    private static final int CHUNK_SIZE = 2048;
    public static final int DEFAULT_COLS = 80;
    public static final int DEFAULT_ROWS = 24;
    private static final int READ_BUFFER_SIZE = 8192;
    private static final String TAG = "TerminalSession";
    private final MutableStateFlow<Integer> _clearVersion;
    private final MutableSharedFlow<byte[]> _outputBytes;
    private final MutableStateFlow<State> _state;
    private int childPid;
    private final StateFlow<Integer> clearVersion;
    private volatile int cols;
    private final Context context;
    private int masterFd;
    private final SharedFlow<byte[]> outputBytes;
    private Job readerJob;
    private volatile int rows;
    private volatile boolean sawOutput;
    private final CoroutineScope scope;
    private final StateFlow<State> state;
    private volatile boolean useNoSeccomp;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final CopyOnWriteArrayList<WeakReference<TerminalSession>> liveSessions = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: com.openminis.app.sandbox.TerminalSession$readLoop$1, reason: invalid class name */
    /* JADX INFO: compiled from: TerminalSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.TerminalSession", f = "TerminalSession.kt", i = {0, 0, 0}, l = {277}, m = "readLoop", n = {"this", "buf", "fd"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TerminalSession.this.readLoop(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.TerminalSession$writeInput$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TerminalSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.TerminalSession", f = "TerminalSession.kt", i = {0, 0, 0}, l = {423}, m = "writeInput", n = {"bytes", "fd", "off"}, s = {"L$0", "I$0", "I$1"})
    static final class C17051 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C17051(Continuation<? super C17051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TerminalSession.this.writeInput(null, this);
        }
    }

    public TerminalSession(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this._state = StateFlowKt.MutableStateFlow(State.IDLE);
        this.state = FlowKt.asStateFlow(this._state);
        this._outputBytes = SharedFlowKt.MutableSharedFlow$default(0, 64, BufferOverflow.DROP_OLDEST, 1, null);
        this.outputBytes = FlowKt.asSharedFlow(this._outputBytes);
        this._clearVersion = StateFlowKt.MutableStateFlow(0);
        this.clearVersion = FlowKt.asStateFlow(this._clearVersion);
        this.masterFd = -1;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.cols = 80;
        this.rows = 24;
    }

    /* JADX INFO: compiled from: TerminalSession.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0002\b\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006J\u001a\u0010\u0017\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/sandbox/TerminalSession$Companion;", "", "<init>", "()V", "terminalEnvironment", "", "", "system", "user", "terminalEnvironment$app_githubDebug", "TAG", "READ_BUFFER_SIZE", "", "CHUNK_SIZE", "DEFAULT_COLS", "DEFAULT_ROWS", "liveSessions", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/lang/ref/WeakReference;", "Lcom/openminis/app/sandbox/TerminalSession;", "broadcastTimezone", "", "tz", "broadcastProxy", "env", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<String, String> terminalEnvironment$app_githubDebug(Map<String, String> system, Map<String, String> user) {
            Intrinsics.checkNotNullParameter(system, "system");
            Intrinsics.checkNotNullParameter(user, "user");
            LinkedHashMap $this$terminalEnvironment_u24lambda_u240 = new LinkedHashMap(system);
            $this$terminalEnvironment_u24lambda_u240.putAll(user);
            return $this$terminalEnvironment_u24lambda_u240;
        }

        public final void broadcastTimezone(String tz) {
            Intrinsics.checkNotNullParameter(tz, "tz");
            List dead = new ArrayList();
            Iterator it = TerminalSession.liveSessions.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                WeakReference ref = (WeakReference) it.next();
                TerminalSession s = (TerminalSession) ref.get();
                if (s == null) {
                    Intrinsics.checkNotNull(ref);
                    dead.add(ref);
                } else if (s.isRunning()) {
                    s.applyTimezone(tz);
                }
            }
            TerminalSession.liveSessions.removeAll(dead);
        }

        public final void broadcastProxy(Map<String, String> env) {
            Intrinsics.checkNotNullParameter(env, "env");
            List dead = new ArrayList();
            Iterator it = TerminalSession.liveSessions.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                WeakReference ref = (WeakReference) it.next();
                TerminalSession s = (TerminalSession) ref.get();
                if (s == null) {
                    Intrinsics.checkNotNull(ref);
                    dead.add(ref);
                } else if (s.isRunning()) {
                    s.applyEnvMap(env);
                }
            }
            TerminalSession.liveSessions.removeAll(dead);
        }
    }

    /* JADX INFO: compiled from: TerminalSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/sandbox/TerminalSession$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "BOOTING", DebugCoroutineInfoImplKt.RUNNING, "STOPPED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        IDLE,
        BOOTING,
        RUNNING,
        STOPPED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    public final StateFlow<State> getState() {
        return this.state;
    }

    public final SharedFlow<byte[]> getOutputBytes() {
        return this.outputBytes;
    }

    public final StateFlow<Integer> getClearVersion() {
        return this.clearVersion;
    }

    public final boolean isRunning() {
        return this._state.getValue() == State.RUNNING;
    }

    public static /* synthetic */ void start$default(TerminalSession terminalSession, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        if ((i3 & 2) != 0) {
            i = 80;
        }
        if ((i3 & 4) != 0) {
            i2 = 24;
        }
        terminalSession.start(str, i, i2);
    }

    public final void start(String sessionId, int initialCols, int initialRows) {
        if (this._state.getValue() == State.RUNNING) {
            return;
        }
        this._state.setValue(State.BOOTING);
        this.cols = initialCols;
        this.rows = initialRows;
        this.sawOutput = false;
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17041(sessionId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.TerminalSession$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TerminalSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.TerminalSession$start$1", f = "TerminalSession.kt", i = {}, l = {144, 197, 208, 209, 260}, m = "invokeSuspend", n = {}, s = {})
    static final class C17041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17041(String str, Continuation<? super C17041> continuation) {
            super(2, continuation);
            this.$sessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TerminalSession.this.new C17041(this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:22:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:24:0x00af A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:30:0x00d0 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f1 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0141 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x0146  */
        /* JADX WARN: Code duplicated, block: B:42:0x0149 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x015c A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0184 A[Catch: all -> 0x003e, LOOP:0: B:47:0x017e->B:49:0x0184, LOOP_END, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x01dd A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:56:0x01fd A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0247 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:61:0x0256 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x02c6 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:8:0x0025, B:70:0x02f0, B:9:0x002a, B:66:0x02d5, B:10:0x0031, B:59:0x0248, B:11:0x0038, B:19:0x0060, B:24:0x00af, B:25:0x00bd, B:30:0x00d0, B:31:0x00de, B:36:0x00f1, B:37:0x00ff, B:39:0x0141, B:42:0x0149, B:43:0x014d, B:45:0x015c, B:46:0x0166, B:47:0x017e, B:49:0x0184, B:50:0x01be, B:52:0x01dd, B:54:0x01e4, B:56:0x01fd, B:61:0x0256, B:63:0x02c6, B:16:0x004c), top: B:78:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x02d4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:68:0x02ee A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v65 */
        /* JADX WARN: Type inference failed for: r3v0, types: [int] */
        /* JADX WARN: Type inference failed for: r3v6 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? r0;
            LinkedHashMap linkedHashMap;
            boolean z;
            boolean z2;
            boolean z3;
            EnvVarRepository envVarRepository;
            Map<String, String> mapEmptyMap;
            ArrayList arrayList;
            File parentFile;
            String absolutePath;
            int[] iArr;
            int iForkExec;
            MutableSharedFlow mutableSharedFlow;
            byte[] bytes;
            TerminalSession terminalSession;
            byte[] bytes2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r3 = this.label;
            try {
                switch (r3) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (PRootKernel.INSTANCE.boot(TerminalSession.this.context, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        List listBuildInteractiveCommand = TerminalSession.this.buildInteractiveCommand(this.$sessionId);
                        String str = (String) CollectionsKt.first(listBuildInteractiveCommand);
                        String[] strArr = (String[]) listBuildInteractiveCommand.toArray(new String[0]);
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("PROOT_TMP_DIR", PRootKernel.INSTANCE.getProotTmpDir$app_githubDebug(TerminalSession.this.context).getAbsolutePath());
                        if (PRootKernel.INSTANCE.getNativeLibDir().length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            linkedHashMap.put("LD_LIBRARY_PATH", PRootKernel.INSTANCE.getNativeLibDir());
                        }
                        if (PRootKernel.INSTANCE.getProotLoaderPath().length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            linkedHashMap.put("PROOT_LOADER", PRootKernel.INSTANCE.getProotLoaderPath());
                        }
                        if (PRootKernel.INSTANCE.getProotLoader32Path().length() > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            linkedHashMap.put("PROOT_LOADER_32", PRootKernel.INSTANCE.getProotLoader32Path());
                        }
                        linkedHashMap.put("TERM", "xterm-256color");
                        linkedHashMap.put("LANG", "C.UTF-8");
                        linkedHashMap.put("LC_ALL", "C.UTF-8");
                        linkedHashMap.put("TZ", PRootKernel.INSTANCE.posixTz());
                        linkedHashMap.putAll(NetworkShellEnvironment.INSTANCE.proxyVariables());
                        Companion companion = TerminalSession.INSTANCE;
                        Map<String, String> customEnvironment = PRootKernel.INSTANCE.getCustomEnvironment();
                        envVarRepository = ExecutionCoordinator.INSTANCE.getEnvVarRepository();
                        if (envVarRepository != null) {
                            mapEmptyMap = envVarRepository.allAsDict();
                        } else {
                            mapEmptyMap = null;
                        }
                        if (mapEmptyMap == null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        linkedHashMap.putAll(companion.terminalEnvironment$app_githubDebug(customEnvironment, mapEmptyMap));
                        if (TerminalSession.this.useNoSeccomp) {
                            linkedHashMap.put(SeccompFallbackPolicy.NO_SECCOMP_ENV, "1");
                        }
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        arrayList = new ArrayList(linkedHashMap2.size());
                        for (Map.Entry entry : linkedHashMap2.entrySet()) {
                            arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
                        }
                        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
                        parentFile = new File(str).getParentFile();
                        if (parentFile != null) {
                            absolutePath = parentFile.getAbsolutePath();
                        } else {
                            absolutePath = null;
                        }
                        iArr = new int[1];
                        iForkExec = PtyBridge.forkExec(str, strArr, strArr2, absolutePath, TerminalSession.this.cols, TerminalSession.this.rows, iArr);
                        if (iForkExec < 0) {
                            Log.e(TerminalSession.TAG, "forkExec failed: errno=" + (-iForkExec));
                            mutableSharedFlow = TerminalSession.this._outputBytes;
                            bytes = ("Failed to start PTY: errno=" + (-iForkExec) + "\r\n").getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            this.label = 2;
                            if (mutableSharedFlow.emit(bytes, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            TerminalSession.this._state.setValue(State.STOPPED);
                            return Unit.INSTANCE;
                        }
                        TerminalSession.this.masterFd = iForkExec;
                        TerminalSession.this.childPid = iArr[0];
                        TerminalSession.this._state.setValue(State.RUNNING);
                        TerminalSession.liveSessions.add(new WeakReference(TerminalSession.this));
                        Log.i(TerminalSession.TAG, "PTY started: fd=" + iForkExec + " pid=" + TerminalSession.this.childPid + " cols=" + TerminalSession.this.cols + " rows=" + TerminalSession.this.rows);
                        if (this.$sessionId != null) {
                            this.label = 3;
                            if (DelayKt.delay(300L, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            terminalSession = TerminalSession.this;
                            bytes2 = "cd /var/minis && clear\n".getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                            this.label = 4;
                            if (terminalSession.writeInput(bytes2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new C02161(this.$sessionId, TerminalSession.this, null), 3, null);
                        TerminalSession.this.readerJob = BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new AnonymousClass2(TerminalSession.this, null), 3, null);
                        BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new AnonymousClass3(TerminalSession.this, System.currentTimeMillis(), this.$sessionId, null), 3, null);
                        return Unit.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        List listBuildInteractiveCommand2 = TerminalSession.this.buildInteractiveCommand(this.$sessionId);
                        String str2 = (String) CollectionsKt.first(listBuildInteractiveCommand2);
                        String[] strArr3 = (String[]) listBuildInteractiveCommand2.toArray(new String[0]);
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("PROOT_TMP_DIR", PRootKernel.INSTANCE.getProotTmpDir$app_githubDebug(TerminalSession.this.context).getAbsolutePath());
                        if (PRootKernel.INSTANCE.getNativeLibDir().length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            linkedHashMap.put("LD_LIBRARY_PATH", PRootKernel.INSTANCE.getNativeLibDir());
                        }
                        if (PRootKernel.INSTANCE.getProotLoaderPath().length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            linkedHashMap.put("PROOT_LOADER", PRootKernel.INSTANCE.getProotLoaderPath());
                        }
                        if (PRootKernel.INSTANCE.getProotLoader32Path().length() > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            linkedHashMap.put("PROOT_LOADER_32", PRootKernel.INSTANCE.getProotLoader32Path());
                        }
                        linkedHashMap.put("TERM", "xterm-256color");
                        linkedHashMap.put("LANG", "C.UTF-8");
                        linkedHashMap.put("LC_ALL", "C.UTF-8");
                        linkedHashMap.put("TZ", PRootKernel.INSTANCE.posixTz());
                        linkedHashMap.putAll(NetworkShellEnvironment.INSTANCE.proxyVariables());
                        Companion companion2 = TerminalSession.INSTANCE;
                        Map<String, String> customEnvironment2 = PRootKernel.INSTANCE.getCustomEnvironment();
                        envVarRepository = ExecutionCoordinator.INSTANCE.getEnvVarRepository();
                        if (envVarRepository != null) {
                            mapEmptyMap = envVarRepository.allAsDict();
                        } else {
                            mapEmptyMap = null;
                        }
                        if (mapEmptyMap == null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        linkedHashMap.putAll(companion2.terminalEnvironment$app_githubDebug(customEnvironment2, mapEmptyMap));
                        if (TerminalSession.this.useNoSeccomp) {
                            linkedHashMap.put(SeccompFallbackPolicy.NO_SECCOMP_ENV, "1");
                        }
                        LinkedHashMap linkedHashMap3 = linkedHashMap;
                        arrayList = new ArrayList(linkedHashMap3.size());
                        while (r13.hasNext()) {
                            arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
                        }
                        String[] strArr4 = (String[]) arrayList.toArray(new String[0]);
                        parentFile = new File(str2).getParentFile();
                        if (parentFile != null) {
                            absolutePath = parentFile.getAbsolutePath();
                        } else {
                            absolutePath = null;
                        }
                        iArr = new int[1];
                        iForkExec = PtyBridge.forkExec(str2, strArr3, strArr4, absolutePath, TerminalSession.this.cols, TerminalSession.this.rows, iArr);
                        if (iForkExec < 0) {
                            Log.e(TerminalSession.TAG, "forkExec failed: errno=" + (-iForkExec));
                            mutableSharedFlow = TerminalSession.this._outputBytes;
                            bytes = ("Failed to start PTY: errno=" + (-iForkExec) + "\r\n").getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            this.label = 2;
                            if (mutableSharedFlow.emit(bytes, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            TerminalSession.this._state.setValue(State.STOPPED);
                            return Unit.INSTANCE;
                        }
                        TerminalSession.this.masterFd = iForkExec;
                        TerminalSession.this.childPid = iArr[0];
                        TerminalSession.this._state.setValue(State.RUNNING);
                        TerminalSession.liveSessions.add(new WeakReference(TerminalSession.this));
                        Log.i(TerminalSession.TAG, "PTY started: fd=" + iForkExec + " pid=" + TerminalSession.this.childPid + " cols=" + TerminalSession.this.cols + " rows=" + TerminalSession.this.rows);
                        if (this.$sessionId != null) {
                            this.label = 3;
                            if (DelayKt.delay(300L, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            terminalSession = TerminalSession.this;
                            bytes2 = "cd /var/minis && clear\n".getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                            this.label = 4;
                            if (terminalSession.writeInput(bytes2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new C02161(this.$sessionId, TerminalSession.this, null), 3, null);
                        TerminalSession.this.readerJob = BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new AnonymousClass2(TerminalSession.this, null), 3, null);
                        BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new AnonymousClass3(TerminalSession.this, System.currentTimeMillis(), this.$sessionId, null), 3, null);
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure(obj);
                        TerminalSession.this._state.setValue(State.STOPPED);
                        return Unit.INSTANCE;
                    case 3:
                        ResultKt.throwOnFailure(obj);
                        terminalSession = TerminalSession.this;
                        bytes2 = "cd /var/minis && clear\n".getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                        this.label = 4;
                        if (terminalSession.writeInput(bytes2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new C02161(this.$sessionId, TerminalSession.this, null), 3, null);
                        TerminalSession.this.readerJob = BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new AnonymousClass2(TerminalSession.this, null), 3, null);
                        BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new AnonymousClass3(TerminalSession.this, System.currentTimeMillis(), this.$sessionId, null), 3, null);
                        return Unit.INSTANCE;
                    case 4:
                        ResultKt.throwOnFailure(obj);
                        BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new C02161(this.$sessionId, TerminalSession.this, null), 3, null);
                        TerminalSession.this.readerJob = BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new AnonymousClass2(TerminalSession.this, null), 3, null);
                        BuildersKt__Builders_commonKt.launch$default(TerminalSession.this.scope, null, null, new AnonymousClass3(TerminalSession.this, System.currentTimeMillis(), this.$sessionId, null), 3, null);
                        return Unit.INSTANCE;
                    case 5:
                        Object obj2 = obj;
                        ResultKt.throwOnFailure(obj2);
                        r0 = obj2;
                        TerminalSession.this._state.setValue(State.STOPPED);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                r0 = r3;
                Log.e(TerminalSession.TAG, "Failed to start PTY session", th);
                MutableSharedFlow mutableSharedFlow2 = TerminalSession.this._outputBytes;
                byte[] bytes3 = ("Error: " + th.getMessage() + "\r\n").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                this.label = 5;
                if (mutableSharedFlow2.emit(bytes3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.sandbox.TerminalSession$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TerminalSession.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.sandbox.TerminalSession$start$1$1", f = "TerminalSession.kt", i = {}, l = {216, 217}, m = "invokeSuspend", n = {}, s = {})
        static final class C02161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $sessionId;
            int label;
            final /* synthetic */ TerminalSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02161(String str, TerminalSession terminalSession, Continuation<? super C02161> continuation) {
                super(2, continuation);
                this.$sessionId = str;
                this.this$0 = terminalSession;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02161(this.$sessionId, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0057 A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                MutableSharedFlow mutableSharedFlow;
                byte[] bytes;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        long j = this.$sessionId != null ? 600L : 300L;
                        this.label = 1;
                        if (DelayKt.delay(j, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableSharedFlow = this.this$0._outputBytes;
                        bytes = this.this$0.banner(this.$sessionId).getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        this.label = 2;
                        if (mutableSharedFlow.emit(bytes, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        mutableSharedFlow = this.this$0._outputBytes;
                        bytes = this.this$0.banner(this.$sessionId).getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        this.label = 2;
                        if (mutableSharedFlow.emit(bytes, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.openminis.app.sandbox.TerminalSession$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: TerminalSession.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.sandbox.TerminalSession$start$1$2", f = "TerminalSession.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ TerminalSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(TerminalSession terminalSession, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = terminalSession;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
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
                        if (this.this$0.readLoop(this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.openminis.app.sandbox.TerminalSession$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: TerminalSession.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.sandbox.TerminalSession$start$1$3", f = "TerminalSession.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $sessionId;
            final /* synthetic */ long $spawnedAt;
            int label;
            final /* synthetic */ TerminalSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(TerminalSession terminalSession, long j, String str, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = terminalSession;
                this.$spawnedAt = j;
                this.$sessionId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$spawnedAt, this.$sessionId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        int status = PtyBridge.waitFor(this.this$0.childPid);
                        Log.i(TerminalSession.TAG, "Child exited: status=" + status);
                        long aliveMs = System.currentTimeMillis() - this.$spawnedAt;
                        if (!SeccompFallbackPolicy.INSTANCE.shouldRetryWithoutSeccomp(status < 0 ? Boxing.boxInt(-status) : null, aliveMs, this.this$0.sawOutput, this.this$0.useNoSeccomp)) {
                            MutableSharedFlow mutableSharedFlow = this.this$0._outputBytes;
                            byte[] bytes = ("\r\n[Process exited: " + status + "]\r\n").getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            this.label = 1;
                            if (mutableSharedFlow.emit(bytes, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            AppLogger.INSTANCE.warning(TerminalSession.TAG, SeccompFallbackPolicy.INSTANCE.retryLogLine(Boxing.boxInt(-status), aliveMs, "interactive terminal"));
                            this.this$0.useNoSeccomp = true;
                            this.this$0.masterFd = -1;
                            this.this$0.childPid = 0;
                            Job job = this.this$0.readerJob;
                            if (job != null) {
                                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            }
                            this.this$0.readerJob = null;
                            this.this$0.start(this.$sessionId, this.this$0.cols, this.this$0.rows);
                            return Unit.INSTANCE;
                        }
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this.this$0._state.setValue(State.STOPPED);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readLoop(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        TerminalSession terminalSession;
        int fd;
        byte[] buf;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int fd2 = this.masterFd;
                terminalSession = this;
                fd = fd2;
                buf = new byte[8192];
                break;
            case 1:
                fd = anonymousClass1.I$0;
                buf = (byte[]) anonymousClass1.L$1;
                terminalSession = (TerminalSession) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (terminalSession._state.getValue() == State.RUNNING) {
            int n = PtyBridge.readBytes(fd, buf, 0, buf.length);
            if (n <= 0) {
                if (n < 0) {
                    Log.d(TAG, "readBytes returned errno=" + (-n));
                }
                return Unit.INSTANCE;
            }
            terminalSession.sawOutput = true;
            MutableSharedFlow<byte[]> mutableSharedFlow = terminalSession._outputBytes;
            byte[] bArrCopyOf = Arrays.copyOf(buf, n);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            anonymousClass1.L$0 = terminalSession;
            anonymousClass1.L$1 = buf;
            anonymousClass1.I$0 = fd;
            anonymousClass1.label = 1;
            if (mutableSharedFlow.emit(bArrCopyOf, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.TerminalSession$sendRawBytes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TerminalSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.TerminalSession$sendRawBytes$1", f = "TerminalSession.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {})
    static final class C17031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $bytes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17031(byte[] bArr, Continuation<? super C17031> continuation) {
            super(2, continuation);
            this.$bytes = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TerminalSession.this.new C17031(this.$bytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (TerminalSession.this.writeInput(this.$bytes, this) == coroutine_suspended) {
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

    public final void sendRawBytes(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (!(bytes.length == 0) && this.masterFd >= 0) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17031(bytes, null), 3, null);
        }
    }

    public final void sendText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return;
        }
        String normalized = normalizeLineEndings(text);
        byte[] bytes = normalized.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sendRawBytes(bytes);
    }

    private final String normalizeLineEndings(String text) {
        if (!StringsKt.contains$default((CharSequence) text, '\n', false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) text, CharUtils.CR, false, 2, (Object) null)) {
            return text;
        }
        StringBuilder sb = new StringBuilder(text.length());
        int i = 0;
        int n = text.length();
        while (i < n) {
            char c = text.charAt(i);
            switch (c) {
                case '\n':
                    sb.append(CharUtils.CR);
                    break;
                case '\r':
                    sb.append(CharUtils.CR);
                    if (i + 1 < n && text.charAt(i + 1) == '\n') {
                        i++;
                    }
                    Unit unit = Unit.INSTANCE;
                    break;
                default:
                    sb.append(c);
                    break;
            }
            i++;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Deprecated(message = "Use sendText / sendRawBytes instead — real TTY doesn't line-buffer.")
    public final void sendInput(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        byte[] bytes = (normalizeLineEndings(text) + StringUtils.CR).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sendRawBytes(bytes);
    }

    public final void sendInterrupt() {
        sendRawBytes(new byte[]{3});
    }

    public final void setWindowSize(int newCols, int newRows) {
        int rc;
        if (newCols <= 0 || newRows <= 0) {
            return;
        }
        this.cols = newCols;
        this.rows = newRows;
        if (this.masterFd < 0 || (rc = PtyBridge.setWindowSize(this.masterFd, newCols, newRows)) >= 0) {
            return;
        }
        Log.w(TAG, "setWindowSize failed: errno=" + (-rc));
    }

    public final void stop() {
        Job job = this.readerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.readerJob = null;
        int fd = this.masterFd;
        int pid = this.childPid;
        this.masterFd = -1;
        this.childPid = 0;
        if (fd >= 0) {
            PtyBridge.closeFd(fd);
        }
        if (pid > 0) {
            PtyBridge.sendSignal(pid, 15);
        }
        if (this._state.getValue() != State.STOPPED) {
            this._state.setValue(State.STOPPED);
        }
        CollectionsKt.removeAll((List) liveSessions, new Function1() { // from class: com.openminis.app.sandbox.TerminalSession$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TerminalSession.stop$lambda$0(this.f$0, (WeakReference) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stop$lambda$0(TerminalSession this$0, WeakReference it) {
        return it.get() == this$0 || it.get() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyTimezone(String tz) {
        if (this.masterFd < 0) {
            return;
        }
        String line = "export TZ='" + StringsKt.replace$default(tz, "'", "'\\''", false, 4, (Object) null) + "'\r";
        byte[] bytes = line.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sendRawBytes(bytes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyEnvMap(Map<String, String> env) {
        if (this.masterFd < 0 || env.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : env.entrySet()) {
            String k = entry.getKey();
            String v = entry.getValue();
            String escaped = StringsKt.replace$default(v, "'", "'\\''", false, 4, (Object) null);
            sb.append("export ").append(k).append("='").append(escaped).append("'\r");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sendRawBytes(bytes);
    }

    public final void clearOutput() {
        this._clearVersion.setValue(Integer.valueOf(this._clearVersion.getValue().intValue() + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object writeInput(byte[] bytes, Continuation<? super Unit> continuation) {
        C17051 c17051;
        int fd;
        int off;
        if (continuation instanceof C17051) {
            c17051 = (C17051) continuation;
            if ((c17051.label & Integer.MIN_VALUE) != 0) {
                c17051.label -= Integer.MIN_VALUE;
            } else {
                c17051 = new C17051(continuation);
            }
        } else {
            c17051 = new C17051(continuation);
        }
        Object $result = c17051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17051.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                fd = this.masterFd;
                if (fd < 0) {
                    return Unit.INSTANCE;
                }
                off = 0;
                break;
            case 1:
                int off2 = c17051.I$1;
                fd = c17051.I$0;
                byte[] bytes2 = (byte[]) c17051.L$0;
                ResultKt.throwOnFailure($result);
                off = off2;
                bytes = bytes2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (off < bytes.length) {
            int take = PtyBridge.writeBytes(fd, bytes, off, Math.min(2048, bytes.length - off));
            if (take < 0) {
                Log.w(TAG, "writeBytes failed: errno=" + (-take));
                return Unit.INSTANCE;
            }
            if (take == 0) {
                Log.w(TAG, "writeBytes returned 0 at off=" + off + " size=" + bytes.length);
                return Unit.INSTANCE;
            }
            off += take;
            int rc = bytes.length;
            if (off < rc) {
                c17051.L$0 = bytes;
                c17051.I$0 = fd;
                c17051.I$1 = off;
                c17051.label = 1;
                if (YieldKt.yield(c17051) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String banner(String sessionId) {
        if (sessionId != null) {
            return "\u001b[2m[Omega] /var/minis/{workspace,attachments,offloads,browser} are this chat's (session " + StringsKt.take(sessionId, 8) + ") — the agent in that chat sees the same files.\u001b[0m\r\n";
        }
        return "\u001b[2m[Omega] Global terminal — not tied to any chat. /var/minis/workspace here is NOT any chat's workspace; open the terminal from a chat's menu to work in its files. Shared: /var/minis/{shared,memory,skills}.\u001b[0m\r\n";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> buildInteractiveCommand(String sessionId) {
        if (!PRootKernel.INSTANCE.isBooted()) {
            throw new IllegalStateException("PRootKernel must be booted".toString());
        }
        RootfsManager rootfsManager = RootfsManager.INSTANCE.getInstance(this.context);
        List cmd = new ArrayList();
        String absolutePath = rootfsManager.getProotBinary().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        cmd.add(absolutePath);
        cmd.add("-0");
        cmd.add("--link2symlink");
        cmd.add("-r");
        String absolutePath2 = rootfsManager.getRootfsDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        cmd.add(absolutePath2);
        cmd.add("-b");
        cmd.add("/dev");
        cmd.add("-b");
        cmd.add("/proc");
        cmd.add("-b");
        cmd.add("/sys");
        cmd.add("-w");
        cmd.add("/root");
        cmd.addAll(SessionMounts.INSTANCE.toProotArgs(SessionMounts.INSTANCE.forContext(this.context, sessionId).getMounts()));
        Set<String> registeredHandlers = NativeOffloadServer.INSTANCE.getRegisteredHandlers();
        if (!registeredHandlers.isEmpty() && NativeOffloadServer.awaitListening$default(NativeOffloadServer.INSTANCE, 0L, 1, null)) {
            cmd.add("--native-offload=" + NativeOffloadServer.INSTANCE.getSocketName() + ":" + CollectionsKt.joinToString$default(registeredHandlers, ",", null, null, 0, null, null, 62, null));
        }
        cmd.add("--fake-netlink");
        cmd.addAll(ShellTransparentNet.INSTANCE.prootArgs(rootfsManager.getProotBinary()));
        cmd.add("/bin/sh");
        cmd.add("-l");
        cmd.add("-i");
        return cmd;
    }
}
