package com.openminis.app.config.confirm;

import com.openminis.app.logging.AppLogger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ConfigConfirmationGate.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001;B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020\u00112\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100J\u0006\u00102\u001a\u00020\u0011J\u0016\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00105J\u001e\u00106\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00052\u0006\u00107\u001a\u00020#H\u0082@¢\u0006\u0002\u00108J\u0006\u00109\u001a\u00020\u0011J\u0010\u0010:\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0015j\b\u0012\u0004\u0012\u00020\u0005`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010 \u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0!j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"`$X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010%\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&0!j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020&`$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/openminis/app/config/confirm/ConfigConfirmationGate;", "", "<init>", "()V", "TAG", "", "TIMEOUT_MS", "", "backgroundNotifier", "Lkotlin/Function1;", "Lcom/openminis/app/config/confirm/PendingConfigChange;", "", "getBackgroundNotifier", "()Lkotlin/jvm/functions/Function1;", "setBackgroundNotifier", "(Lkotlin/jvm/functions/Function1;)V", "cancelNotification", "", "getCancelNotification", "setCancelNotification", "notifiedIds", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "_pending", "Lkotlinx/coroutines/flow/MutableStateFlow;", "pending", "Lkotlinx/coroutines/flow/StateFlow;", "getPending", "()Lkotlinx/coroutines/flow/StateFlow;", "queue", "Lkotlin/collections/ArrayDeque;", "Lcom/openminis/app/config/confirm/ConfigConfirmationGate$QueuedRequest;", "awaiters", "Ljava/util/HashMap;", "Lkotlin/coroutines/Continuation;", "Lcom/openminis/app/config/confirm/ConfirmOutcome;", "Lkotlin/collections/HashMap;", "timeouts", "Lkotlinx/coroutines/Job;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "requestConfirmation", "change", "(Lcom/openminis/app/config/confirm/PendingConfigChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userApprove", "items", "", "Lcom/openminis/app/config/confirm/PendingConfigChangeItem;", "userReject", "timeout", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolve", "outcome", "(Ljava/lang/String;Lcom/openminis/app/config/confirm/ConfirmOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyPending", "notifyIfBackgrounded", "QueuedRequest", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigConfirmationGate {
    private static final String TAG = "ConfigConfirmGate";
    public static final long TIMEOUT_MS = 120000;
    private static volatile Function1<? super PendingConfigChange, Boolean> backgroundNotifier;
    private static volatile Function1<? super String, Unit> cancelNotification;
    public static final ConfigConfirmationGate INSTANCE = new ConfigConfirmationGate();
    private static final HashSet<String> notifiedIds = new HashSet<>();
    private static final MutableStateFlow<PendingConfigChange> _pending = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<PendingConfigChange> pending = FlowKt.asStateFlow(_pending);
    private static final ArrayDeque<QueuedRequest> queue = new ArrayDeque<>();
    private static final HashMap<String, Continuation<ConfirmOutcome>> awaiters = new HashMap<>();
    private static final HashMap<String, Job> timeouts = new HashMap<>();
    private static final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.config.confirm.ConfigConfirmationGate$resolve$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigConfirmationGate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.config.confirm.ConfigConfirmationGate", f = "ConfigConfirmationGate.kt", i = {0, 0, 0, 0, 0, 0}, l = {193}, m = "resolve", n = {"id", "outcome", "cont", "advance", "advancedTo", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C14951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C14951(Continuation<? super C14951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfigConfirmationGate.this.resolve(null, null, this);
        }
    }

    private ConfigConfirmationGate() {
    }

    public final Function1<PendingConfigChange, Boolean> getBackgroundNotifier() {
        return backgroundNotifier;
    }

    public final void setBackgroundNotifier(Function1<? super PendingConfigChange, Boolean> function1) {
        backgroundNotifier = function1;
    }

    public final Function1<String, Unit> getCancelNotification() {
        return cancelNotification;
    }

    public final void setCancelNotification(Function1<? super String, Unit> function1) {
        cancelNotification = function1;
    }

    public final StateFlow<PendingConfigChange> getPending() {
        return pending;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ConfigConfirmationGate.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/config/confirm/ConfigConfirmationGate$QueuedRequest;", "", "change", "Lcom/openminis/app/config/confirm/PendingConfigChange;", "cont", "Lkotlin/coroutines/Continuation;", "Lcom/openminis/app/config/confirm/ConfirmOutcome;", "<init>", "(Lcom/openminis/app/config/confirm/PendingConfigChange;Lkotlin/coroutines/Continuation;)V", "getChange", "()Lcom/openminis/app/config/confirm/PendingConfigChange;", "getCont", "()Lkotlin/coroutines/Continuation;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class QueuedRequest {
        private final PendingConfigChange change;
        private final Continuation<ConfirmOutcome> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueuedRequest copy$default(QueuedRequest queuedRequest, PendingConfigChange pendingConfigChange, Continuation continuation, int i, Object obj) {
            if ((i & 1) != 0) {
                pendingConfigChange = queuedRequest.change;
            }
            if ((i & 2) != 0) {
                continuation = queuedRequest.cont;
            }
            return queuedRequest.copy(pendingConfigChange, continuation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PendingConfigChange getChange() {
            return this.change;
        }

        public final Continuation<ConfirmOutcome> component2() {
            return this.cont;
        }

        public final QueuedRequest copy(PendingConfigChange change, Continuation<? super ConfirmOutcome> cont) {
            Intrinsics.checkNotNullParameter(change, "change");
            Intrinsics.checkNotNullParameter(cont, "cont");
            return new QueuedRequest(change, cont);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueuedRequest)) {
                return false;
            }
            QueuedRequest queuedRequest = (QueuedRequest) other;
            return Intrinsics.areEqual(this.change, queuedRequest.change) && Intrinsics.areEqual(this.cont, queuedRequest.cont);
        }

        public int hashCode() {
            return (this.change.hashCode() * 31) + this.cont.hashCode();
        }

        public String toString() {
            return "QueuedRequest(change=" + this.change + ", cont=" + this.cont + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public QueuedRequest(PendingConfigChange change, Continuation<? super ConfirmOutcome> cont) {
            Intrinsics.checkNotNullParameter(change, "change");
            Intrinsics.checkNotNullParameter(cont, "cont");
            this.change = change;
            this.cont = cont;
        }

        public final PendingConfigChange getChange() {
            return this.change;
        }

        public final Continuation<ConfirmOutcome> getCont() {
            return this.cont;
        }
    }

    public final Object requestConfirmation(PendingConfigChange change, Continuation<? super ConfirmOutcome> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        SafeContinuation cont = safeContinuation;
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ConfigConfirmationGate$requestConfirmation$2$1(change, cont, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: renamed from: com.openminis.app.config.confirm.ConfigConfirmationGate$userApprove$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigConfirmationGate.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.config.confirm.ConfigConfirmationGate$userApprove$1", f = "ConfigConfirmationGate.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    static final class C14961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PendingConfigChange $current;
        final /* synthetic */ List<PendingConfigChangeItem> $items;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14961(PendingConfigChange pendingConfigChange, List<PendingConfigChangeItem> list, Continuation<? super C14961> continuation) {
            super(2, continuation);
            this.$current = pendingConfigChange;
            this.$items = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14961(this.$current, this.$items, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ConfigConfirmationGate.INSTANCE.resolve(this.$current.getId(), new ConfirmOutcome.Approved(this.$items), this) == coroutine_suspended) {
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

    public final void userApprove(List<PendingConfigChangeItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        PendingConfigChange current = _pending.getValue();
        if (current == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C14961(current, items, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.config.confirm.ConfigConfirmationGate$userReject$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConfigConfirmationGate.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.config.confirm.ConfigConfirmationGate$userReject$1", f = "ConfigConfirmationGate.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
    static final class C14971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PendingConfigChange $current;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14971(PendingConfigChange pendingConfigChange, Continuation<? super C14971> continuation) {
            super(2, continuation);
            this.$current = pendingConfigChange;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14971(this.$current, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ConfigConfirmationGate.INSTANCE.resolve(this.$current.getId(), ConfirmOutcome.Rejected.INSTANCE, this) == coroutine_suspended) {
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

    public final void userReject() {
        PendingConfigChange current = _pending.getValue();
        if (current == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C14971(current, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object timeout(String id, Continuation<? super Unit> continuation) {
        if (awaiters.get(id) == null) {
            return Unit.INSTANCE;
        }
        AppLogger.INSTANCE.info(TAG, "timeout for change " + id);
        Object objResolve = resolve(id, ConfirmOutcome.TimedOut.INSTANCE, continuation);
        return objResolve == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objResolve : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Object] */
    public final Object resolve(String str, ConfirmOutcome confirmOutcome, Continuation<? super Unit> continuation) {
        C14951 c14951;
        ConfirmOutcome confirmOutcome2;
        String str2;
        Ref.ObjectRef objectRef;
        Ref.BooleanRef booleanRef;
        Ref.ObjectRef objectRef2;
        Object obj;
        Mutex mutex2;
        if (continuation instanceof C14951) {
            c14951 = (C14951) continuation;
            if ((c14951.label & Integer.MIN_VALUE) != 0) {
                c14951.label -= Integer.MIN_VALUE;
            } else {
                c14951 = new C14951(continuation);
            }
        } else {
            c14951 = new C14951(continuation);
        }
        Object obj2 = c14951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14951.label) {
            case 0:
                ResultKt.throwOnFailure(obj2);
                confirmOutcome2 = confirmOutcome;
                str2 = str;
                objectRef = new Ref.ObjectRef();
                booleanRef = new Ref.BooleanRef();
                objectRef2 = new Ref.ObjectRef();
                Mutex mutex3 = mutex;
                obj = null;
                c14951.L$0 = str2;
                c14951.L$1 = confirmOutcome2;
                c14951.L$2 = objectRef;
                c14951.L$3 = booleanRef;
                c14951.L$4 = objectRef2;
                c14951.L$5 = mutex3;
                c14951.label = 1;
                if (mutex3.lock(null, c14951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex3;
                break;
                break;
            case 1:
                obj = null;
                mutex2 = (Mutex) c14951.L$5;
                objectRef2 = (Ref.ObjectRef) c14951.L$4;
                booleanRef = (Ref.BooleanRef) c14951.L$3;
                objectRef = (Ref.ObjectRef) c14951.L$2;
                confirmOutcome2 = (ConfirmOutcome) c14951.L$1;
                str2 = (String) c14951.L$0;
                ResultKt.throwOnFailure(obj2);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            objectRef.element = awaiters.remove(str2);
            Job jobRemove = timeouts.remove(str2);
            if (jobRemove != null) {
                Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
            }
            notifiedIds.remove(str2);
            PendingConfigChange value = _pending.getValue();
            booleanRef.element = Intrinsics.areEqual(value != null ? value.getId() : null, str2);
            if (booleanRef.element) {
                QueuedRequest queuedRequestRemoveFirstOrNull = queue.removeFirstOrNull();
                _pending.setValue(queuedRequestRemoveFirstOrNull != null ? queuedRequestRemoveFirstOrNull.getChange() : null);
                objectRef2.element = queuedRequestRemoveFirstOrNull != null ? queuedRequestRemoveFirstOrNull.getChange() : 0;
            }
            Unit unit = Unit.INSTANCE;
            mutex2.unlock(obj);
            Function1<? super String, Unit> function1 = cancelNotification;
            if (function1 != null) {
                function1.invoke(str2);
            }
            PendingConfigChange pendingConfigChange = (PendingConfigChange) objectRef2.element;
            if (pendingConfigChange != null) {
                INSTANCE.notifyIfBackgrounded(pendingConfigChange);
            }
            Continuation continuation2 = (Continuation) objectRef.element;
            if (continuation2 != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m13175constructorimpl(confirmOutcome2));
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex2.unlock(obj);
            throw th;
        }
    }

    public final void notifyPending() {
        PendingConfigChange it = _pending.getValue();
        if (it != null) {
            INSTANCE.notifyIfBackgrounded(it);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.config.confirm.ConfigConfirmationGate$notifyIfBackgrounded$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigConfirmationGate.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.config.confirm.ConfigConfirmationGate$notifyIfBackgrounded$1", f = "ConfigConfirmationGate.kt", i = {0}, l = {193}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PendingConfigChange $change;
        final /* synthetic */ Function1<PendingConfigChange, Boolean> $notifier;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(PendingConfigChange pendingConfigChange, Function1<? super PendingConfigChange, Boolean> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$change = pendingConfigChange;
            this.$notifier = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$change, this.$notifier, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Mutex $this$withLock_u24default$iv;
            PendingConfigChange pendingConfigChange;
            Function1<PendingConfigChange, Boolean> function1;
            Object owner$iv;
            Mutex $this$withLock_u24default$iv2;
            Object owner$iv2;
            Unit unit;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv = ConfigConfirmationGate.mutex;
                    pendingConfigChange = this.$change;
                    function1 = this.$notifier;
                    owner$iv = null;
                    this.L$0 = $this$withLock_u24default$iv;
                    this.L$1 = pendingConfigChange;
                    this.L$2 = function1;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    function1 = (Function1) this.L$2;
                    pendingConfigChange = (PendingConfigChange) this.L$1;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    owner$iv = null;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                if (ConfigConfirmationGate.notifiedIds.contains(pendingConfigChange.getId())) {
                    unit = Unit.INSTANCE;
                } else {
                    PendingConfigChange pendingConfigChange2 = (PendingConfigChange) ConfigConfirmationGate._pending.getValue();
                    if (Intrinsics.areEqual(pendingConfigChange2 != null ? pendingConfigChange2.getId() : null, pendingConfigChange.getId())) {
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        Object owner$iv3 = owner$iv;
                        try {
                            if (function1.invoke(pendingConfigChange).booleanValue()) {
                                ConfigConfirmationGate.notifiedIds.add(pendingConfigChange.getId());
                            }
                            Unit unit2 = Unit.INSTANCE;
                            $this$withLock_u24default$iv2.unlock(owner$iv3);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            owner$iv2 = owner$iv3;
                            $this$withLock_u24default$iv2.unlock(owner$iv2);
                            throw th;
                        }
                    }
                    unit = Unit.INSTANCE;
                }
                $this$withLock_u24default$iv.unlock(owner$iv);
                return unit;
            } catch (Throwable th2) {
                th = th2;
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                owner$iv2 = owner$iv;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyIfBackgrounded(PendingConfigChange change) {
        Function1<? super PendingConfigChange, Boolean> function1 = backgroundNotifier;
        if (function1 == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(change, function1, null), 3, null);
    }
}
