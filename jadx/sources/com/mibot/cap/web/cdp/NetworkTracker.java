package com.mibot.cap.web.cdp;

import android.util.Log;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.web.WebTab;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.cap.web.CapturedResponse;
import com.mibot.core.cap.web.NetworkLedger;
import com.mibot.core.cap.web.cdp.CdpEvent;
import com.mibot.core.cap.web.cdp.CdpSession;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: NetworkTracker.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0014\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\u0010J\u0016\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u001eJ(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u0010J\u0018\u0010&\u001a\u0004\u0018\u00010!2\u0006\u0010'\u001a\u00020#H\u0086@¢\u0006\u0002\u0010(J\u0006\u0010)\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013¨\u0006+"}, d2 = {"Lcom/mibot/cap/web/cdp/NetworkTracker;", "", "session", "Lcom/mibot/core/cap/web/cdp/CdpSession;", "clock", "Lkotlin/Function0;", "", "<init>", "(Lcom/mibot/core/cap/web/cdp/CdpSession;Lkotlin/jvm/functions/Function0;)V", "ledger", "Lcom/mibot/core/cap/web/NetworkLedger;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "bodyLock", "Lkotlinx/coroutines/sync/Mutex;", "value", "", "enabled", "getEnabled", "()Z", RootControl.KEY_START, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "alive", "getAlive", "markAction", "", "idle", "actionBusy", "awaitIdle", "capMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "", "Lcom/mibot/core/cap/web/CapturedResponse;", "urlContains", "", "method", "sinceLastAction", "get", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkTracker {
    private static final long CALL_TIMEOUT_MS = 3000;
    private static final String NETWORK = "Network.";
    private static final long POLL_MS = 100;
    private static final String TAG = "MikaNetTrack";
    private final Mutex bodyLock;
    private final Function0<Long> clock;
    private volatile boolean enabled;
    private final NetworkLedger ledger;
    private final CoroutineScope scope;
    private final CdpSession session;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final WeakHashMap<WebTab, NetworkTracker> trackers = new WeakHashMap<>();
    private static final Mutex creating = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.NetworkTracker$awaitIdle$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.NetworkTracker", f = "NetworkTracker.kt", i = {0, 0}, l = {87}, m = "awaitIdle", n = {"this", "deadline"}, s = {"L$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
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
            return NetworkTracker.this.awaitIdle(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.NetworkTracker$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.NetworkTracker", f = "NetworkTracker.kt", i = {0, 0, 0, 1, 1, 1}, l = {169, 99}, m = "get", n = {"this", "id", "$this$withLock_u24default$iv", "this", "id", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C10971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C10971(Continuation<? super C10971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkTracker.this.get(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.NetworkTracker$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.NetworkTracker", f = "NetworkTracker.kt", i = {0}, l = {52}, m = RootControl.KEY_START, n = {"this"}, s = {"L$0"})
    static final class C10981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C10981(Continuation<? super C10981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkTracker.this.start(this);
        }
    }

    public /* synthetic */ NetworkTracker(CdpSession cdpSession, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, function0);
    }

    private NetworkTracker(CdpSession session, Function0<Long> function0) {
        this.session = session;
        this.clock = function0;
        this.ledger = new NetworkLedger(0L, 0L, 0, 0, 0, 31, null);
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.bodyLock = MutexKt.Mutex$default(false, 1, null);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.NetworkTracker$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.NetworkTracker$start$2", f = "NetworkTracker.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkTracker.this.new AnonymousClass2(continuation);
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
                    SharedFlow<CdpEvent> events = NetworkTracker.this.session.getEvents();
                    final NetworkTracker networkTracker = NetworkTracker.this;
                    this.label = 1;
                    if (events.collect(new FlowCollector() { // from class: com.mibot.cap.web.cdp.NetworkTracker.start.2.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((CdpEvent) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(CdpEvent e, Continuation<? super Unit> continuation) {
                            if (StringsKt.startsWith$default(e.getMethod(), NetworkTracker.NETWORK, false, 2, (Object) null)) {
                                NetworkLedger networkLedger = networkTracker.ledger;
                                NetworkTracker networkTracker2 = networkTracker;
                                synchronized (networkLedger) {
                                    networkTracker2.ledger.onEvent(e.getMethod(), e.getParams(), ((Number) networkTracker2.clock.invoke()).longValue(), e.getSessionId());
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0104  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object start(Continuation<? super Boolean> continuation) {
        C10981 c10981;
        NetworkTracker networkTracker;
        NetworkTracker networkTracker2;
        NetworkTracker networkTracker3;
        boolean z;
        if (continuation instanceof C10981) {
            c10981 = (C10981) continuation;
            if ((c10981.label & Integer.MIN_VALUE) != 0) {
                c10981.label -= Integer.MIN_VALUE;
            } else {
                c10981 = new C10981(continuation);
            }
        } else {
            c10981 = new C10981(continuation);
        }
        C10981 c10982 = c10981;
        Object $result = c10982.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c10982.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(null), 1, null);
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(null), 3, null);
                    try {
                        CdpSession cdpSession = this.session;
                        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "maxResourceBufferSize", Boxing.boxInt(this.ledger.getMaxBodyBytes()));
                        JsonElementBuildersKt.put(builder$iv, "maxTotalBufferSize", Boxing.boxInt(this.ledger.getMaxTotalBodyBytes() * 2));
                        Unit unit = Unit.INSTANCE;
                        JsonObject jsonObjectBuild = builder$iv.build();
                        c10982.L$0 = this;
                        c10982.L$1 = this;
                        c10982.L$2 = this;
                        c10982.label = 1;
                        try {
                            if (cdpSession.send("Network.enable", (4 & 2) != 0 ? CdpSession.EMPTY : jsonObjectBuild, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : 3000L, c10982) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            networkTracker3 = this;
                            networkTracker2 = networkTracker3;
                            z = true;
                            networkTracker3.enabled = z;
                            if (!networkTracker2.enabled) {
                                CoroutineScopeKt.cancel$default(networkTracker2.scope, null, 1, null);
                            }
                            return Boxing.boxBoolean(networkTracker2.enabled);
                        } catch (Exception e) {
                            e = e;
                            networkTracker = this;
                            networkTracker2 = networkTracker;
                            Log.w(TAG, "Network.enable failed: " + e.getMessage());
                            z = false;
                            networkTracker3 = networkTracker;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        networkTracker = this;
                        networkTracker2 = networkTracker;
                    }
                    break;
                case 1:
                    networkTracker3 = (NetworkTracker) c10982.L$2;
                    networkTracker = (NetworkTracker) c10982.L$1;
                    networkTracker2 = (NetworkTracker) c10982.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        z = true;
                        break;
                    } catch (Exception e3) {
                        e = e3;
                        Log.w(TAG, "Network.enable failed: " + e.getMessage());
                        z = false;
                        networkTracker3 = networkTracker;
                    }
                    networkTracker3.enabled = z;
                    if (!networkTracker2.enabled) {
                        CoroutineScopeKt.cancel$default(networkTracker2.scope, null, 1, null);
                    }
                    return Boxing.boxBoolean(networkTracker2.enabled);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.NetworkTracker$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.NetworkTracker$start$3", f = "NetworkTracker.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkTracker.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.cdp.NetworkTracker$start$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: NetworkTracker.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.cdp.NetworkTracker$start$3$1", f = "NetworkTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        boolean it = this.Z$0;
                        return Boxing.boxBoolean(it);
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
                    if (FlowKt.first(NetworkTracker.this.session.getClosed(), new AnonymousClass1(null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            NetworkTracker.this.close();
            return Unit.INSTANCE;
        }
    }

    public final boolean getAlive() {
        return this.enabled && !this.session.getClosed().getValue().booleanValue();
    }

    public final void markAction() {
        synchronized (this.ledger) {
            this.ledger.markAction();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean idle() {
        boolean zIsIdle;
        synchronized (this.ledger) {
            zIsIdle = this.ledger.isIdle(this.clock.invoke().longValue());
        }
        return zIsIdle;
    }

    public final boolean actionBusy() {
        boolean zActionBusy;
        if (getAlive()) {
            synchronized (this.ledger) {
                zActionBusy = this.ledger.actionBusy(this.clock.invoke().longValue());
            }
            if (zActionBusy) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitIdle(long capMs, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        NetworkTracker networkTracker;
        long deadline;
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
                networkTracker = this;
                deadline = networkTracker.clock.invoke().longValue() + capMs;
                break;
            case 1:
                deadline = anonymousClass1.J$0;
                networkTracker = (NetworkTracker) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (networkTracker.getAlive() && !networkTracker.idle()) {
            if (networkTracker.clock.invoke().longValue() >= deadline) {
                return Boxing.boxBoolean(false);
            }
            anonymousClass1.L$0 = networkTracker;
            anonymousClass1.J$0 = deadline;
            anonymousClass1.label = 1;
            if (DelayKt.delay(100L, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxBoolean(true);
    }

    public final List<CapturedResponse> list(String urlContains, String method, boolean sinceLastAction) {
        List<CapturedResponse> list;
        synchronized (this.ledger) {
            list = this.ledger.list(urlContains, method, sinceLastAction);
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7 A[Catch: all -> 0x013b, Exception -> 0x013f, CancellationException -> 0x0142, TryCatch #11 {CancellationException -> 0x0142, Exception -> 0x013f, all -> 0x013b, blocks: (B:42:0x00e9, B:44:0x00f7, B:47:0x00fd, B:49:0x0103, B:51:0x010d, B:54:0x0113, B:60:0x0120, B:61:0x0122, B:67:0x012f, B:70:0x0132, B:71:0x0133), top: B:120:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fd A[Catch: all -> 0x013b, Exception -> 0x013f, CancellationException -> 0x0142, TryCatch #11 {CancellationException -> 0x0142, Exception -> 0x013f, all -> 0x013b, blocks: (B:42:0x00e9, B:44:0x00f7, B:47:0x00fd, B:49:0x0103, B:51:0x010d, B:54:0x0113, B:60:0x0120, B:61:0x0122, B:67:0x012f, B:70:0x0132, B:71:0x0133), top: B:120:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d A[Catch: all -> 0x013b, Exception -> 0x013f, CancellationException -> 0x0142, TryCatch #11 {CancellationException -> 0x0142, Exception -> 0x013f, all -> 0x013b, blocks: (B:42:0x00e9, B:44:0x00f7, B:47:0x00fd, B:49:0x0103, B:51:0x010d, B:54:0x0113, B:60:0x0120, B:61:0x0122, B:67:0x012f, B:70:0x0132, B:71:0x0133), top: B:120:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0113 A[Catch: all -> 0x013b, Exception -> 0x013f, CancellationException -> 0x0142, TryCatch #11 {CancellationException -> 0x0142, Exception -> 0x013f, all -> 0x013b, blocks: (B:42:0x00e9, B:44:0x00f7, B:47:0x00fd, B:49:0x0103, B:51:0x010d, B:54:0x0113, B:60:0x0120, B:61:0x0122, B:67:0x012f, B:70:0x0132, B:71:0x0133), top: B:120:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0120 A[Catch: all -> 0x013b, Exception -> 0x013f, CancellationException -> 0x0142, TryCatch #11 {CancellationException -> 0x0142, Exception -> 0x013f, all -> 0x013b, blocks: (B:42:0x00e9, B:44:0x00f7, B:47:0x00fd, B:49:0x0103, B:51:0x010d, B:54:0x0113, B:60:0x0120, B:61:0x0122, B:67:0x012f, B:70:0x0132, B:71:0x0133), top: B:120:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x0128  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x0199  */
    public final Object get(String id, Continuation<? super CapturedResponse> continuation) throws Throwable {
        C10971 c10971;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        String id2;
        Mutex $this$withLock_u24default$iv2;
        Object owner$iv2;
        int $i$f$withLock;
        NetworkTracker networkTracker;
        NetworkLedger.BodyFetch fetch;
        NetworkTracker networkTracker2;
        String id3;
        NetworkTracker networkTracker3;
        String id4;
        int i;
        Object objSend;
        Object obj;
        JsonPrimitive jsonPrimitive;
        String body;
        JsonPrimitive jsonPrimitive2;
        boolean z;
        boolean b64;
        boolean z2;
        if (continuation instanceof C10971) {
            c10971 = (C10971) continuation;
            if ((c10971.label & Integer.MIN_VALUE) != 0) {
                c10971.label -= Integer.MIN_VALUE;
            } else {
                c10971 = new C10971(continuation);
            }
        } else {
            c10971 = new C10971(continuation);
        }
        C10971 c10972 = c10971;
        Object $result = c10972.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c10972.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex $this$withLock_u24default$iv3 = this.bodyLock;
                    c10972.L$0 = this;
                    c10972.L$1 = id;
                    c10972.L$2 = $this$withLock_u24default$iv3;
                    c10972.label = 1;
                    if ($this$withLock_u24default$iv3.lock(null, c10972) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    id2 = id;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                    owner$iv2 = null;
                    $i$f$withLock = 0;
                    networkTracker = this;
                    try {
                        synchronized (networkTracker.ledger) {
                            fetch = networkTracker.ledger.bodyToFetch(id2);
                        }
                        if (fetch == null && networkTracker.getAlive()) {
                            try {
                                try {
                                    CdpSession cdpSession = networkTracker.session;
                                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                                    JsonElementBuildersKt.put(builder$iv, "requestId", fetch.getRequestId());
                                    Unit unit = Unit.INSTANCE;
                                    JsonObject jsonObjectBuild = builder$iv.build();
                                    String sessionId = fetch.getSessionId();
                                    c10972.L$0 = networkTracker;
                                    c10972.L$1 = id2;
                                    c10972.L$2 = $this$withLock_u24default$iv2;
                                    c10972.label = 2;
                                    NetworkTracker networkTracker4 = networkTracker;
                                    String id5 = id2;
                                    try {
                                        objSend = cdpSession.send("Network.getResponseBody", jsonObjectBuild, sessionId, 3000L, c10972);
                                        if (objSend == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        networkTracker3 = networkTracker4;
                                        id4 = id5;
                                        owner$iv = owner$iv2;
                                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                        i = 0;
                                        try {
                                            JsonObject r = (JsonObject) objSend;
                                            obj = r.get((Object) ChatSearchUnits.BODY);
                                            if (obj instanceof JsonPrimitive) {
                                                jsonPrimitive = (JsonPrimitive) obj;
                                            } else {
                                                jsonPrimitive = null;
                                            }
                                            if (jsonPrimitive != null) {
                                                body = jsonPrimitive.getContent();
                                            } else {
                                                body = null;
                                            }
                                            Object obj2 = r.get((Object) "base64Encoded");
                                            jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                                            if (jsonPrimitive2 != null) {
                                                z2 = JsonElementKt.getBoolean(jsonPrimitive2);
                                                z = true;
                                                if (z2) {
                                                    b64 = true;
                                                }
                                                if (body != null) {
                                                    synchronized (networkTracker3.ledger) {
                                                        networkTracker3.ledger.putBody(id4, body, b64 ? z : false);
                                                        Unit unit2 = Unit.INSTANCE;
                                                    }
                                                }
                                                id3 = id4;
                                                networkTracker2 = networkTracker3;
                                            } else {
                                                z = true;
                                            }
                                            b64 = false;
                                            if (body != null) {
                                                synchronized (networkTracker3.ledger) {
                                                    networkTracker3.ledger.putBody(id4, body, b64 ? z : false);
                                                    Unit unit3 = Unit.INSTANCE;
                                                }
                                            }
                                            id3 = id4;
                                            networkTracker2 = networkTracker3;
                                        } catch (CancellationException e) {
                                            throw e;
                                        } catch (Exception e2) {
                                            e = e2;
                                            Boxing.boxInt(Log.i(TAG, "getResponseBody " + id4 + " failed: " + e.getMessage()));
                                            id3 = id4;
                                            networkTracker2 = networkTracker3;
                                        } catch (Throwable th) {
                                            th = th;
                                            $this$withLock_u24default$iv.unlock(owner$iv);
                                            throw th;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        networkTracker3 = networkTracker4;
                                        id4 = id5;
                                        owner$iv = owner$iv2;
                                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                        i = 0;
                                        Boxing.boxInt(Log.i(TAG, "getResponseBody " + id4 + " failed: " + e.getMessage()));
                                        id3 = id4;
                                        networkTracker2 = networkTracker3;
                                        synchronized (networkTracker2.ledger) {
                                            CapturedResponse capturedResponse = networkTracker2.ledger.get(id3);
                                            $this$withLock_u24default$iv.unlock(owner$iv);
                                            return capturedResponse;
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    networkTracker3 = networkTracker;
                                    id4 = id2;
                                    owner$iv = owner$iv2;
                                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                    i = 0;
                                }
                            } catch (CancellationException e5) {
                                throw e5;
                            }
                        } else {
                            networkTracker2 = networkTracker;
                            id3 = id2;
                            owner$iv = owner$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        }
                        synchronized (networkTracker2.ledger) {
                            CapturedResponse capturedResponse2 = networkTracker2.ledger.get(id3);
                        }
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return capturedResponse2;
                    } catch (Throwable th2) {
                        th = th2;
                        owner$iv = owner$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        throw th;
                    }
                case 1:
                    Mutex $this$withLock_u24default$iv4 = (Mutex) c10972.L$2;
                    String id6 = (String) c10972.L$1;
                    networkTracker = (NetworkTracker) c10972.L$0;
                    ResultKt.throwOnFailure($result);
                    $i$f$withLock = 0;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv4;
                    id2 = id6;
                    synchronized (networkTracker.ledger) {
                        fetch = networkTracker.ledger.bodyToFetch(id2);
                        if (fetch == null) {
                            break;
                        }
                        networkTracker2 = networkTracker;
                        id3 = id2;
                        owner$iv = owner$iv2;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        synchronized (networkTracker2.ledger) {
                            CapturedResponse capturedResponse3 = networkTracker2.ledger.get(id3);
                            $this$withLock_u24default$iv.unlock(owner$iv);
                            return capturedResponse3;
                        }
                    }
                case 2:
                    i = 0;
                    owner$iv = null;
                    Mutex $this$withLock_u24default$iv5 = (Mutex) c10972.L$2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv5;
                    id4 = (String) c10972.L$1;
                    networkTracker3 = (NetworkTracker) c10972.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        $i$f$withLock = 0;
                        objSend = $result;
                        JsonObject r2 = (JsonObject) objSend;
                        obj = r2.get((Object) ChatSearchUnits.BODY);
                        if (obj instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            body = jsonPrimitive.getContent();
                        } else {
                            body = null;
                        }
                        Object obj3 = r2.get((Object) "base64Encoded");
                        if (obj3 instanceof JsonPrimitive) {
                        }
                        if (jsonPrimitive2 != null) {
                            z2 = JsonElementKt.getBoolean(jsonPrimitive2);
                            z = true;
                            if (z2) {
                                b64 = true;
                            }
                            if (body != null) {
                                synchronized (networkTracker3.ledger) {
                                    networkTracker3.ledger.putBody(id4, body, b64 ? z : false);
                                    Unit unit4 = Unit.INSTANCE;
                                }
                            }
                            id3 = id4;
                            networkTracker2 = networkTracker3;
                            synchronized (networkTracker2.ledger) {
                                CapturedResponse capturedResponse4 = networkTracker2.ledger.get(id3);
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                return capturedResponse4;
                            }
                        }
                        z = true;
                        b64 = false;
                        if (body != null) {
                            synchronized (networkTracker3.ledger) {
                                networkTracker3.ledger.putBody(id4, body, b64 ? z : false);
                                Unit unit5 = Unit.INSTANCE;
                            }
                        }
                        id3 = id4;
                        networkTracker2 = networkTracker3;
                    } catch (CancellationException e6) {
                        throw e6;
                    } catch (Exception e7) {
                        e = e7;
                        Boxing.boxInt(Log.i(TAG, "getResponseBody " + id4 + " failed: " + e.getMessage()));
                        id3 = id4;
                        networkTracker2 = networkTracker3;
                        synchronized (networkTracker2.ledger) {
                            CapturedResponse capturedResponse5 = networkTracker2.ledger.get(id3);
                            $this$withLock_u24default$iv.unlock(owner$iv);
                            return capturedResponse5;
                        }
                    }
                    synchronized (networkTracker2.ledger) {
                        CapturedResponse capturedResponse6 = networkTracker2.ledger.get(id3);
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return capturedResponse6;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th3) {
            th = th3;
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th;
        }
    }

    public final void close() {
        if (CoroutineScopeKt.isActive(this.scope)) {
            CdpSession s = this.session;
            if (this.enabled && !s.getClosed().getValue().booleanValue()) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C10961(s, null), 3, null);
            }
            this.enabled = false;
            CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.NetworkTracker$close$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.NetworkTracker$close$1", f = "NetworkTracker.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class C10961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CdpSession $s;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10961(CdpSession cdpSession, Continuation<? super C10961> continuation) {
            super(2, continuation);
            this.$s = cdpSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C10961 c10961 = new C10961(this.$s, continuation);
            c10961.L$0 = obj;
            return c10961;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CdpSession cdpSession = this.$s;
                        Result.Companion companion = Result.INSTANCE;
                        this.label = 1;
                        Object objSend = cdpSession.send("Network.disable", (4 & 2) != 0 ? CdpSession.EMPTY : null, (4 & 4) != 0 ? null : null, (4 & 8) != 0 ? 30000L : 3000L, this);
                        if (objSend == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objSend;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = (JsonObject) $result;
                    Result.m13175constructorimpl($result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/cap/web/cdp/NetworkTracker$Companion;", "", "<init>", "()V", "TAG", "", "NETWORK", "POLL_MS", "", "CALL_TIMEOUT_MS", "trackers", "Ljava/util/WeakHashMap;", "Lcom/mibot/cap/web/WebTab;", "Lcom/mibot/cap/web/cdp/NetworkTracker;", "creating", "Lkotlinx/coroutines/sync/Mutex;", "of", "tab", "clock", "Lkotlin/Function0;", "(Lcom/mibot/cap/web/WebTab;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:31:0x00ab, B:32:0x00af, B:35:0x00bb, B:37:0x00be, B:39:0x00c6, B:48:0x00db, B:49:0x00df, B:52:0x00eb, B:54:0x00ee, B:55:0x00f1, B:78:0x013d, B:79:0x013e, B:81:0x0140, B:82:0x0141, B:51:0x00e1, B:34:0x00b1), top: B:91:0x00ab, inners: #4, #6 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:50:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:54:0x00ee A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:31:0x00ab, B:32:0x00af, B:35:0x00bb, B:37:0x00be, B:39:0x00c6, B:48:0x00db, B:49:0x00df, B:52:0x00eb, B:54:0x00ee, B:55:0x00f1, B:78:0x013d, B:79:0x013e, B:81:0x0140, B:82:0x0141, B:51:0x00e1, B:34:0x00b1), top: B:91:0x00ab, inners: #4, #6 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0109 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:60:0x0112  */
        /* JADX WARN: Code duplicated, block: B:61:0x0114  */
        /* JADX WARN: Code duplicated, block: B:64:0x011a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        public final Object of(WebTab tab, Function0<Long> function0, Continuation<? super NetworkTracker> continuation) throws Throwable {
            NetworkTracker$Companion$of$1 networkTracker$Companion$of$1;
            Function0<Long> function1;
            CdpSession session;
            Mutex $this$withLock_u24default$iv;
            WebTab tab2;
            Mutex $this$withLock_u24default$iv2;
            Mutex owner$iv;
            Mutex $this$withLock_u24default$iv3;
            NetworkTracker it;
            NetworkTracker networkTracker;
            NetworkTracker t;
            Object objStart;
            boolean z;
            Object owner$iv2;
            Mutex owner$iv3;
            if (continuation instanceof NetworkTracker$Companion$of$1) {
                networkTracker$Companion$of$1 = (NetworkTracker$Companion$of$1) continuation;
                if ((networkTracker$Companion$of$1.label & Integer.MIN_VALUE) != 0) {
                    networkTracker$Companion$of$1.label -= Integer.MIN_VALUE;
                } else {
                    networkTracker$Companion$of$1 = new NetworkTracker$Companion$of$1(this, continuation);
                }
            } else {
                networkTracker$Companion$of$1 = new NetworkTracker$Companion$of$1(this, continuation);
            }
            NetworkTracker$Companion$of$1 networkTracker$Companion$of$2 = networkTracker$Companion$of$1;
            Object $result = networkTracker$Companion$of$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (networkTracker$Companion$of$2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    function1 = function0;
                    if (tab.getDestroyed() || tab.getCrashed()) {
                        release(tab);
                        return null;
                    }
                    CdpSession cdpSessionSession = tab.getDevtools().session(tab);
                    if (cdpSessionSession == null) {
                        return null;
                    }
                    session = cdpSessionSession;
                    Mutex $this$withLock_u24default$iv4 = NetworkTracker.creating;
                    networkTracker$Companion$of$2.L$0 = tab;
                    networkTracker$Companion$of$2.L$1 = function1;
                    networkTracker$Companion$of$2.L$2 = session;
                    networkTracker$Companion$of$2.L$3 = $this$withLock_u24default$iv4;
                    networkTracker$Companion$of$2.label = 1;
                    if ($this$withLock_u24default$iv4.lock(null, networkTracker$Companion$of$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                    tab2 = tab;
                    $this$withLock_u24default$iv2 = null;
                    try {
                        synchronized (NetworkTracker.trackers) {
                            it = (NetworkTracker) NetworkTracker.trackers.get(tab2);
                        }
                        try {
                            if (it != null) {
                                if (it.session == session || !it.getAlive()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    it = null;
                                }
                                if (it != null) {
                                    owner$iv2 = it;
                                }
                                $this$withLock_u24default$iv.unlock($this$withLock_u24default$iv2);
                                return owner$iv2;
                            }
                            if (((Boolean) objStart).booleanValue()) {
                                owner$iv3 = $this$withLock_u24default$iv2;
                                try {
                                    synchronized (NetworkTracker.trackers) {
                                        NetworkTracker.trackers.put(tab2, t);
                                        Unit unit = Unit.INSTANCE;
                                    }
                                    $this$withLock_u24default$iv2 = owner$iv3;
                                    owner$iv2 = t;
                                } catch (Throwable th) {
                                    th = th;
                                    owner$iv = owner$iv3;
                                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                                    $this$withLock_u24default$iv3.unlock(owner$iv);
                                    throw th;
                                }
                            } else {
                                owner$iv2 = null;
                            }
                            $this$withLock_u24default$iv.unlock($this$withLock_u24default$iv2);
                            return owner$iv2;
                        } catch (Throwable th2) {
                            th = th2;
                            owner$iv = $this$withLock_u24default$iv2;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        }
                        synchronized (NetworkTracker.trackers) {
                            networkTracker = (NetworkTracker) NetworkTracker.trackers.remove(tab2);
                        }
                        if (networkTracker != null) {
                            networkTracker.close();
                        }
                        t = new NetworkTracker(session, function1, null);
                        networkTracker$Companion$of$2.L$0 = tab2;
                        networkTracker$Companion$of$2.L$1 = $this$withLock_u24default$iv;
                        networkTracker$Companion$of$2.L$2 = t;
                        networkTracker$Companion$of$2.L$3 = null;
                        networkTracker$Companion$of$2.label = 2;
                        objStart = t.start(networkTracker$Companion$of$2);
                        if (objStart == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        owner$iv = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv3.unlock(owner$iv);
                        throw th;
                    }
                    break;
                case 1:
                    $this$withLock_u24default$iv2 = null;
                    $this$withLock_u24default$iv = (Mutex) networkTracker$Companion$of$2.L$3;
                    session = (CdpSession) networkTracker$Companion$of$2.L$2;
                    function1 = (Function0) networkTracker$Companion$of$2.L$1;
                    tab2 = (WebTab) networkTracker$Companion$of$2.L$0;
                    ResultKt.throwOnFailure($result);
                    synchronized (NetworkTracker.trackers) {
                        it = (NetworkTracker) NetworkTracker.trackers.get(tab2);
                        if (it != null) {
                            if (it.session == session) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                it = null;
                            }
                            if (it != null) {
                                owner$iv2 = it;
                            }
                            $this$withLock_u24default$iv.unlock($this$withLock_u24default$iv2);
                            return owner$iv2;
                        }
                        synchronized (NetworkTracker.trackers) {
                            networkTracker = (NetworkTracker) NetworkTracker.trackers.remove(tab2);
                            if (networkTracker != null) {
                                networkTracker.close();
                            }
                            t = new NetworkTracker(session, function1, null);
                            networkTracker$Companion$of$2.L$0 = tab2;
                            networkTracker$Companion$of$2.L$1 = $this$withLock_u24default$iv;
                            networkTracker$Companion$of$2.L$2 = t;
                            networkTracker$Companion$of$2.L$3 = null;
                            networkTracker$Companion$of$2.label = 2;
                            objStart = t.start(networkTracker$Companion$of$2);
                            if (objStart == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (((Boolean) objStart).booleanValue()) {
                                owner$iv2 = null;
                            } else {
                                owner$iv3 = $this$withLock_u24default$iv2;
                                synchronized (NetworkTracker.trackers) {
                                    NetworkTracker.trackers.put(tab2, t);
                                    Unit unit2 = Unit.INSTANCE;
                                    $this$withLock_u24default$iv2 = owner$iv3;
                                    owner$iv2 = t;
                                }
                            }
                            $this$withLock_u24default$iv.unlock($this$withLock_u24default$iv2);
                            return owner$iv2;
                        }
                    }
                case 2:
                    t = (NetworkTracker) networkTracker$Companion$of$2.L$2;
                    $this$withLock_u24default$iv3 = (Mutex) networkTracker$Companion$of$2.L$1;
                    WebTab tab3 = (WebTab) networkTracker$Companion$of$2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        tab2 = tab3;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                        $this$withLock_u24default$iv2 = null;
                        objStart = $result;
                        if (((Boolean) objStart).booleanValue()) {
                            owner$iv2 = null;
                        } else {
                            owner$iv3 = $this$withLock_u24default$iv2;
                            synchronized (NetworkTracker.trackers) {
                                NetworkTracker.trackers.put(tab2, t);
                                Unit unit3 = Unit.INSTANCE;
                                $this$withLock_u24default$iv2 = owner$iv3;
                                owner$iv2 = t;
                            }
                        }
                        $this$withLock_u24default$iv.unlock($this$withLock_u24default$iv2);
                        return owner$iv2;
                    } catch (Throwable th4) {
                        th = th4;
                        owner$iv = null;
                        $this$withLock_u24default$iv3.unlock(owner$iv);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final void release(WebTab tab) {
            NetworkTracker networkTracker;
            Intrinsics.checkNotNullParameter(tab, "tab");
            synchronized (NetworkTracker.trackers) {
                networkTracker = (NetworkTracker) NetworkTracker.trackers.remove(tab);
            }
            if (networkTracker != null) {
                networkTracker.close();
            }
        }
    }
}
