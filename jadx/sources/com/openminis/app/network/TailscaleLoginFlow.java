package com.openminis.app.network;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.settings.AesGcmKeyCipher;
import com.openminis.app.logging.AppLogger;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TailscaleLoginFlow.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 92\u00020\u0001:\u0003789B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\n\u0012\u001e\b\u0002\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010/\u001a\u00020\bJ\u000e\u00100\u001a\u00020\bH\u0082@¢\u0006\u0002\u00101J\u0006\u00102\u001a\u00020\bJ\u0006\u00103\u001a\u00020\bJ\u0006\u00104\u001a\u00020\bJ\u0006\u00105\u001a\u00020\bJ\b\u00106\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\"\u0010%\u001a\u0004\u0018\u00010\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u001f0-j\b\u0012\u0004\u0012\u00020\u001f`.X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/openminis/app/network/TailscaleLoginFlow;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "status", "Lkotlin/Function0;", "Lcom/openminis/app/network/TailscaleStatus;", "returnToApp", "", "publish", "Lkotlin/Function1;", "freshLogin", "Lkotlin/coroutines/Continuation;", "urlPollMs", "", "urlTimeoutMs", "loginPollMs", "loginTimeoutMs", "clock", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JJJJLkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function1;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/network/TailscaleLoginFlow$State;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_opens", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "opens", "Lkotlinx/coroutines/flow/SharedFlow;", "getOpens", "()Lkotlinx/coroutines/flow/SharedFlow;", "value", "lastUrl", "getLastUrl", "()Ljava/lang/String;", "job", "Lkotlinx/coroutines/Job;", "leftApp", "", "opened", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "begin", "waitForSignIn", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "browserUnavailable", "appHidden", "appShown", "reset", MainScreenWatch.KEY_NOW, "State", "Reason", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TailscaleLoginFlow {

    @Deprecated
    public static final String TAG = "Network";
    private final MutableSharedFlow<String> _opens;
    private final MutableStateFlow<State> _state;
    private final Function0<Long> clock;
    private final Function1<Continuation<? super Unit>, Object> freshLogin;
    private Job job;
    private volatile String lastUrl;
    private boolean leftApp;
    private final long loginPollMs;
    private final long loginTimeoutMs;
    private final LinkedHashSet<String> opened;
    private final SharedFlow<String> opens;
    private final Function1<TailscaleStatus, Unit> publish;
    private final Function0<Unit> returnToApp;
    private final CoroutineScope scope;
    private final StateFlow<State> state;
    private final Function0<TailscaleStatus> status;
    private final long urlPollMs;
    private final long urlTimeoutMs;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex LOGIN_LINK = new Regex("(login\\.tailscale\\.com/a/)[A-Za-z0-9]+");

    /* JADX INFO: renamed from: com.openminis.app.network.TailscaleLoginFlow$waitForSignIn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.TailscaleLoginFlow", f = "TailscaleLoginFlow.kt", i = {0, 0}, l = {151}, m = "waitForSignIn", n = {"this", "started"}, s = {"L$0", "J$0"})
    static final class C00651 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00651(Continuation<? super C00651> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TailscaleLoginFlow.this.waitForSignIn((Continuation) this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TailscaleLoginFlow(CoroutineScope scope, Function0<TailscaleStatus> function0, Function0<Unit> function1, Function1<? super TailscaleStatus, Unit> function2, Function1<? super Continuation<? super Unit>, ? extends Object> function3, long urlPollMs, long urlTimeoutMs, long loginPollMs, long loginTimeoutMs, Function0<Long> function4) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(function0, "status");
        Intrinsics.checkNotNullParameter(function1, "returnToApp");
        Intrinsics.checkNotNullParameter(function2, "publish");
        Intrinsics.checkNotNullParameter(function3, "freshLogin");
        Intrinsics.checkNotNullParameter(function4, "clock");
        this.scope = scope;
        this.status = function0;
        this.returnToApp = function1;
        this.publish = function2;
        this.freshLogin = function3;
        this.urlPollMs = urlPollMs;
        this.urlTimeoutMs = urlTimeoutMs;
        this.loginPollMs = loginPollMs;
        this.loginTimeoutMs = loginTimeoutMs;
        this.clock = function4;
        this._state = StateFlowKt.MutableStateFlow(State.Idle.INSTANCE);
        this.state = FlowKt.asStateFlow(this._state);
        this._opens = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, (Object) null);
        this.opens = FlowKt.asSharedFlow(this._opens);
        this.opened = new LinkedHashSet<>();
    }

    public /* synthetic */ TailscaleLoginFlow(CoroutineScope coroutineScope, Function0 function0, Function0 function1, Function1 function2, Function1 function3, long j, long j2, long j3, long j4, Function0 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, function0, function1, (i & 8) != 0 ? new Function1() { // from class: com.openminis.app.network.TailscaleLoginFlow$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return TailscaleLoginFlow._init_$lambda$0((TailscaleStatus) obj);
            }
        } : function2, (i & 16) != 0 ? new AnonymousClass2(null) : function3, (i & 32) != 0 ? 400L : j, (i & 64) != 0 ? 20000L : j2, (i & AesGcmKeyCipher.TAG_BITS) != 0 ? 1000L : j3, (i & 256) != 0 ? 600000L : j4, (i & 512) != 0 ? AnonymousClass3.INSTANCE : function4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(TailscaleStatus it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.network.TailscaleLoginFlow$2, reason: invalid class name */
    /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.TailscaleLoginFlow$2", f = "TailscaleLoginFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.network.TailscaleLoginFlow$3, reason: invalid class name */
    /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m307invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/network/TailscaleLoginFlow$State;", "", "Idle", "OpeningPage", "InBrowser", "Failed", "Lcom/openminis/app/network/TailscaleLoginFlow$State$Failed;", "Lcom/openminis/app/network/TailscaleLoginFlow$State$Idle;", "Lcom/openminis/app/network/TailscaleLoginFlow$State$InBrowser;", "Lcom/openminis/app/network/TailscaleLoginFlow$State$OpeningPage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface State {

        /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/network/TailscaleLoginFlow$State$Idle;", "Lcom/openminis/app/network/TailscaleLoginFlow$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Idle implements State {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Idle)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 690419116;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
            }
        }

        /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/network/TailscaleLoginFlow$State$OpeningPage;", "Lcom/openminis/app/network/TailscaleLoginFlow$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OpeningPage implements State {
            public static final int $stable = 0;
            public static final OpeningPage INSTANCE = new OpeningPage();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OpeningPage)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1457305809;
            }

            public String toString() {
                return "OpeningPage";
            }

            private OpeningPage() {
            }
        }

        /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/network/TailscaleLoginFlow$State$InBrowser;", "Lcom/openminis/app/network/TailscaleLoginFlow$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class InBrowser implements State {
            public static final int $stable = 0;
            public static final InBrowser INSTANCE = new InBrowser();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InBrowser)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1425326955;
            }

            public String toString() {
                return "InBrowser";
            }

            private InBrowser() {
            }
        }

        /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/network/TailscaleLoginFlow$State$Failed;", "Lcom/openminis/app/network/TailscaleLoginFlow$State;", "reason", "Lcom/openminis/app/network/TailscaleLoginFlow$Reason;", "<init>", "(Lcom/openminis/app/network/TailscaleLoginFlow$Reason;)V", "getReason", "()Lcom/openminis/app/network/TailscaleLoginFlow$Reason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements State {
            public static final int $stable = 0;
            private final Reason reason;

            public static /* synthetic */ Failed copy$default(Failed failed, Reason reason, int i, Object obj) {
                if ((i & 1) != 0) {
                    reason = failed.reason;
                }
                return failed.copy(reason);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Reason getReason() {
                return this.reason;
            }

            public final Failed copy(Reason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Failed(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && this.reason == ((Failed) other).reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Failed(reason=" + this.reason + ")";
            }

            public Failed(Reason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final Reason getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/network/TailscaleLoginFlow$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "NO_SIGN_IN_PAGE", "NO_BROWSER", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Reason {
        NO_SIGN_IN_PAGE,
        NO_BROWSER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    public final StateFlow<State> getState() {
        return this.state;
    }

    public final SharedFlow<String> getOpens() {
        return this.opens;
    }

    public final String getLastUrl() {
        return this.lastUrl;
    }

    public final synchronized void begin() {
        if (Intrinsics.areEqual(this._state.getValue(), State.OpeningPage.INSTANCE)) {
            return;
        }
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.leftApp = false;
        this._state.setValue(State.OpeningPage.INSTANCE);
        AppLogger.INSTANCE.info(TAG, "[Net][TS] login: requested, waiting for the sign-in page");
        this.job = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C00641(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.network.TailscaleLoginFlow$begin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.TailscaleLoginFlow$begin$1", f = "TailscaleLoginFlow.kt", i = {0, 2, 2}, l = {122, 135, 143}, m = "invokeSuspend", n = {"restarted", "started", "restarted"}, s = {"I$0", "J$0", "I$0"})
    static final class C00641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        long J$0;
        int label;

        C00641(Continuation<? super C00641> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TailscaleLoginFlow.this.new C00641(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0074  */
        /* JADX WARN: Code duplicated, block: B:16:0x007c  */
        /* JADX WARN: Code duplicated, block: B:18:0x0085  */
        /* JADX WARN: Code duplicated, block: B:22:0x0091  */
        /* JADX WARN: Code duplicated, block: B:26:0x0096  */
        /* JADX WARN: Code duplicated, block: B:29:0x009d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f4 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:63:0x01a7  */
        /* JADX WARN: Code duplicated, block: B:65:0x01aa  */
        /* JADX WARN: Code duplicated, block: B:68:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:69:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:72:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:81:0x0054 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x00f2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:0x020c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x0191 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0041 A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:14:0x0074, please report this as an issue */
        public final Object invokeSuspend(Object $result) {
            Object $result2;
            C00641 c00641;
            int i;
            long started;
            TailscaleStatus st;
            String url;
            boolean stale;
            String backendState;
            String str;
            String strReplace;
            LinkedHashSet linkedHashSet;
            TailscaleLoginFlow tailscaleLoginFlow;
            boolean zContains;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    long started2 = TailscaleLoginFlow.this.now();
                    c00641 = this;
                    i = 0;
                    started = started2;
                    while (true) {
                        st = (TailscaleStatus) TailscaleLoginFlow.this.status.invoke();
                        if (st.isLoggedIn()) {
                            AppLogger.INSTANCE.info(TailscaleLoginFlow.TAG, "[Net][TS] login: already signed in");
                            TailscaleLoginFlow.this.publish.invoke(st);
                            TailscaleLoginFlow.this._state.setValue(State.Idle.INSTANCE);
                            return Unit.INSTANCE;
                        }
                        url = st.getAuthURL();
                        if (url != null) {
                            linkedHashSet = TailscaleLoginFlow.this.opened;
                            tailscaleLoginFlow = TailscaleLoginFlow.this;
                            synchronized (linkedHashSet) {
                                zContains = tailscaleLoginFlow.opened.contains(url);
                            }
                            if (zContains) {
                                stale = true;
                            } else {
                                stale = false;
                            }
                        } else {
                            stale = false;
                        }
                        String failed = st.getLoginError();
                        if (i != 0 && (stale || failed != null)) {
                            AppLogger appLogger = AppLogger.INSTANCE;
                            if (failed != null) {
                                strReplace = TailscaleLoginFlow.Companion.getLOGIN_LINK().replace(failed, "$1<redacted>");
                                if (strReplace == null) {
                                    strReplace = "already opened once";
                                }
                            } else {
                                strReplace = "already opened once";
                            }
                            appLogger.info(TailscaleLoginFlow.TAG, "[Net][TS] login: the last sign-in page can no longer complete (" + strReplace + "); restarting the node for a new one");
                            i = 1;
                            Function1 function1 = TailscaleLoginFlow.this.freshLogin;
                            c00641.I$0 = 1;
                            c00641.label = 1;
                            if (function1.invoke(c00641) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            started = TailscaleLoginFlow.this.now();
                        } else {
                            if (url == null && !stale) {
                                LinkedHashSet linkedHashSet2 = TailscaleLoginFlow.this.opened;
                                TailscaleLoginFlow tailscaleLoginFlow2 = TailscaleLoginFlow.this;
                                synchronized (linkedHashSet2) {
                                    tailscaleLoginFlow2.opened.add(url);
                                    if (tailscaleLoginFlow2.opened.size() > 8) {
                                        tailscaleLoginFlow2.opened.remove(CollectionsKt.first(tailscaleLoginFlow2.opened));
                                    }
                                    Unit unit = Unit.INSTANCE;
                                }
                                TailscaleLoginFlow.this.lastUrl = url;
                                AppLogger.INSTANCE.info(TailscaleLoginFlow.TAG, "[Net][TS] login: sign-in page ready after " + (TailscaleLoginFlow.this.now() - started) + "ms, opening the browser");
                                TailscaleLoginFlow.this._state.setValue(State.InBrowser.INSTANCE);
                                TailscaleLoginFlow.this._opens.tryEmit(url);
                                c00641.label = 2;
                                return TailscaleLoginFlow.this.waitForSignIn((Continuation) c00641) == coroutine_suspended ? coroutine_suspended : Unit.INSTANCE;
                            }
                            if (TailscaleLoginFlow.this.now() - started >= TailscaleLoginFlow.this.urlTimeoutMs) {
                                AppLogger appLogger2 = AppLogger.INSTANCE;
                                long j = TailscaleLoginFlow.this.urlTimeoutMs;
                                backendState = st.getBackendState();
                                if (backendState.length() == 0) {
                                    backendState = "none";
                                }
                                if (st.getError() != null) {
                                    str = ", error";
                                } else {
                                    str = "";
                                }
                                appLogger2.warning(TailscaleLoginFlow.TAG, "[Net][TS] login: no sign-in page after " + j + "ms (state=" + ((Object) backendState) + str + ")");
                                TailscaleLoginFlow.this._state.setValue(new State.Failed(Reason.NO_SIGN_IN_PAGE));
                                return Unit.INSTANCE;
                            }
                            c00641.J$0 = started;
                            c00641.I$0 = i;
                            c00641.label = 3;
                            if (DelayKt.delay(TailscaleLoginFlow.this.urlPollMs, (Continuation) c00641) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    break;
                case 1:
                    $result2 = $result;
                    i = this.I$0;
                    ResultKt.throwOnFailure($result2);
                    c00641 = this;
                    started = TailscaleLoginFlow.this.now();
                    while (true) {
                        st = (TailscaleStatus) TailscaleLoginFlow.this.status.invoke();
                        if (st.isLoggedIn()) {
                            AppLogger.INSTANCE.info(TailscaleLoginFlow.TAG, "[Net][TS] login: already signed in");
                            TailscaleLoginFlow.this.publish.invoke(st);
                            TailscaleLoginFlow.this._state.setValue(State.Idle.INSTANCE);
                            return Unit.INSTANCE;
                        }
                        url = st.getAuthURL();
                        if (url != null) {
                            linkedHashSet = TailscaleLoginFlow.this.opened;
                            tailscaleLoginFlow = TailscaleLoginFlow.this;
                            synchronized (linkedHashSet) {
                                zContains = tailscaleLoginFlow.opened.contains(url);
                                if (zContains) {
                                    stale = true;
                                } else {
                                    stale = false;
                                }
                            }
                        } else {
                            stale = false;
                        }
                        String failed2 = st.getLoginError();
                        if (i != 0) {
                        }
                        if (url == null) {
                        }
                        if (TailscaleLoginFlow.this.now() - started >= TailscaleLoginFlow.this.urlTimeoutMs) {
                            AppLogger appLogger3 = AppLogger.INSTANCE;
                            long j2 = TailscaleLoginFlow.this.urlTimeoutMs;
                            backendState = st.getBackendState();
                            if (backendState.length() == 0) {
                                backendState = "none";
                            }
                            if (st.getError() != null) {
                                str = ", error";
                            } else {
                                str = "";
                            }
                            appLogger3.warning(TailscaleLoginFlow.TAG, "[Net][TS] login: no sign-in page after " + j2 + "ms (state=" + ((Object) backendState) + str + ")");
                            TailscaleLoginFlow.this._state.setValue(new State.Failed(Reason.NO_SIGN_IN_PAGE));
                            return Unit.INSTANCE;
                        }
                        c00641.J$0 = started;
                        c00641.I$0 = i;
                        c00641.label = 3;
                        if (DelayKt.delay(TailscaleLoginFlow.this.urlPollMs, (Continuation) c00641) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                case 3:
                    $result2 = $result;
                    i = this.I$0;
                    started = this.J$0;
                    ResultKt.throwOnFailure($result2);
                    c00641 = this;
                    while (true) {
                        st = (TailscaleStatus) TailscaleLoginFlow.this.status.invoke();
                        if (st.isLoggedIn()) {
                            AppLogger.INSTANCE.info(TailscaleLoginFlow.TAG, "[Net][TS] login: already signed in");
                            TailscaleLoginFlow.this.publish.invoke(st);
                            TailscaleLoginFlow.this._state.setValue(State.Idle.INSTANCE);
                            return Unit.INSTANCE;
                        }
                        url = st.getAuthURL();
                        if (url != null) {
                            linkedHashSet = TailscaleLoginFlow.this.opened;
                            tailscaleLoginFlow = TailscaleLoginFlow.this;
                            synchronized (linkedHashSet) {
                                zContains = tailscaleLoginFlow.opened.contains(url);
                                if (zContains) {
                                    stale = true;
                                } else {
                                    stale = false;
                                }
                            }
                        } else {
                            stale = false;
                        }
                        String failed3 = st.getLoginError();
                        if (i != 0) {
                        }
                        if (url == null) {
                        }
                        if (TailscaleLoginFlow.this.now() - started >= TailscaleLoginFlow.this.urlTimeoutMs) {
                            AppLogger appLogger4 = AppLogger.INSTANCE;
                            long j3 = TailscaleLoginFlow.this.urlTimeoutMs;
                            backendState = st.getBackendState();
                            if (backendState.length() == 0) {
                                backendState = "none";
                            }
                            if (st.getError() != null) {
                                str = ", error";
                            } else {
                                str = "";
                            }
                            appLogger4.warning(TailscaleLoginFlow.TAG, "[Net][TS] login: no sign-in page after " + j3 + "ms (state=" + ((Object) backendState) + str + ")");
                            TailscaleLoginFlow.this._state.setValue(new State.Failed(Reason.NO_SIGN_IN_PAGE));
                            return Unit.INSTANCE;
                        }
                        c00641.J$0 = started;
                        c00641.I$0 = i;
                        c00641.label = 3;
                        if (DelayKt.delay(TailscaleLoginFlow.this.urlPollMs, (Continuation) c00641) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0056 -> B:17:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object waitForSignIn(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.network.TailscaleLoginFlow.waitForSignIn(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final synchronized void browserUnavailable() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        AppLogger.INSTANCE.warning(TAG, "[Net][TS] login: no browser could open the sign-in page; offering the link to copy");
        this._state.setValue(new State.Failed(Reason.NO_BROWSER));
    }

    public final void appHidden() {
        if (Intrinsics.areEqual(this._state.getValue(), State.InBrowser.INSTANCE)) {
            this.leftApp = true;
        }
    }

    public final synchronized void appShown() {
        if (Intrinsics.areEqual(this._state.getValue(), State.InBrowser.INSTANCE) && this.leftApp) {
            this.leftApp = false;
            Job job = this.job;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            AppLogger.INSTANCE.info(TAG, "[Net][TS] login: user returned without completing the sign-in");
            this._state.setValue(State.Idle.INSTANCE);
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.network.TailscaleLoginFlow$appShown$1, reason: invalid class name */
    /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.network.TailscaleLoginFlow$appShown$1", f = "TailscaleLoginFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TailscaleLoginFlow.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    TailscaleLoginFlow.this.publish.invoke(TailscaleLoginFlow.this.status.invoke());
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void reset() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this._state.setValue(State.Idle.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long now() {
        return ((Number) this.clock.invoke()).longValue();
    }

    /* JADX INFO: compiled from: TailscaleLoginFlow.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/network/TailscaleLoginFlow$Companion;", "", "<init>", "()V", "TAG", "", "LOGIN_LINK", "Lkotlin/text/Regex;", "getLOGIN_LINK", "()Lkotlin/text/Regex;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getLOGIN_LINK() {
            return TailscaleLoginFlow.LOGIN_LINK;
        }
    }
}
