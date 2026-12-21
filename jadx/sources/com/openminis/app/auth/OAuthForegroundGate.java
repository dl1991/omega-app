package com.openminis.app.auth;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OAuthForegroundGate.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\u0016\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u001cR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000e\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/auth/OAuthForegroundGate;", "", "<init>", "()V", "_phase", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/auth/OAuthForegroundGate$Phase;", "phase", "Lkotlinx/coroutines/flow/StateFlow;", "getPhase", "()Lkotlinx/coroutines/flow/StateFlow;", "begin", "", "end", "MAX_WAIT_MS", "", "isForeground", "", "state", "Landroidx/lifecycle/Lifecycle$State;", "isForeground$app_githubDebug", "awaitForeground", "tag", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitStarted", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/lifecycle/Lifecycle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Phase", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OAuthForegroundGate {
    public static final long MAX_WAIT_MS = 300000;
    public static final OAuthForegroundGate INSTANCE = new OAuthForegroundGate();
    private static final MutableStateFlow<Phase> _phase = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<Phase> phase = FlowKt.asStateFlow(_phase);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.auth.OAuthForegroundGate$awaitForeground$1, reason: invalid class name */
    /* JADX INFO: compiled from: OAuthForegroundGate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.auth.OAuthForegroundGate", f = "OAuthForegroundGate.kt", i = {0, 0, 0, 1, 1}, l = {89, 98}, m = "awaitForeground", n = {"this", "tag", "lifecycle", "tag", "started"}, s = {"L$0", "L$1", "L$2", "L$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OAuthForegroundGate.this.awaitForeground(null, this);
        }
    }

    private OAuthForegroundGate() {
    }

    /* JADX INFO: compiled from: OAuthForegroundGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/auth/OAuthForegroundGate$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "AWAITING_BROWSER", "COMPLETING", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Phase {
        AWAITING_BROWSER,
        COMPLETING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }
    }

    public final StateFlow<Phase> getPhase() {
        return phase;
    }

    public final void begin() {
        _phase.setValue(Phase.AWAITING_BROWSER);
    }

    public final void end() {
        _phase.setValue(null);
    }

    public final boolean isForeground$app_githubDebug(Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return state.isAtLeast(Lifecycle.State.STARTED);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008b  */
    /* JADX WARN: Code duplicated, block: B:21:0x008e  */
    /* JADX WARN: Code duplicated, block: B:23:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitForeground(String tag, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        OAuthForegroundGate oAuthForegroundGate;
        Lifecycle lifecycle;
        Object objWithContext;
        Lifecycle.State state;
        long started;
        Object objWithTimeoutOrNull;
        Object obj;
        long started2;
        Unit arrived;
        long waited;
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
                oAuthForegroundGate = this;
                _phase.setValue(Phase.COMPLETING);
                lifecycle = ProcessLifecycleOwner.INSTANCE.get().getLifecycle();
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                OAuthForegroundGate$awaitForeground$state$1 oAuthForegroundGate$awaitForeground$state$1 = new OAuthForegroundGate$awaitForeground$state$1(lifecycle, null);
                anonymousClass1.L$0 = oAuthForegroundGate;
                anonymousClass1.L$1 = tag;
                anonymousClass1.L$2 = lifecycle;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(immediate, oAuthForegroundGate$awaitForeground$state$1, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                state = (Lifecycle.State) objWithContext;
                if (oAuthForegroundGate.isForeground$app_githubDebug(state)) {
                    return Unit.INSTANCE;
                }
                AppLogger.INSTANCE.info(tag, "[OAuth] callback arrived with the app in the background (" + state + ") — holding the token exchange until Omega is foreground (background network is blocked)");
                started = System.currentTimeMillis();
                OAuthForegroundGate$awaitForeground$arrived$1 oAuthForegroundGate$awaitForeground$arrived$1 = new OAuthForegroundGate$awaitForeground$arrived$1(lifecycle, null);
                anonymousClass1.L$0 = tag;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.J$0 = started;
                anonymousClass1.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(300000L, oAuthForegroundGate$awaitForeground$arrived$1, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithTimeoutOrNull;
                started2 = started;
                arrived = (Unit) obj;
                waited = System.currentTimeMillis() - started2;
                if (arrived == null) {
                    AppLogger.INSTANCE.warning(tag, "[OAuth] still background after " + waited + "ms — attempting the exchange anyway");
                } else {
                    AppLogger.INSTANCE.info(tag, "[OAuth] foreground after " + waited + "ms — exchanging");
                }
                return Unit.INSTANCE;
            case 1:
                Lifecycle lifecycle2 = (Lifecycle) anonymousClass1.L$2;
                String tag2 = (String) anonymousClass1.L$1;
                oAuthForegroundGate = (OAuthForegroundGate) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                lifecycle = lifecycle2;
                tag = tag2;
                state = (Lifecycle.State) objWithContext;
                if (oAuthForegroundGate.isForeground$app_githubDebug(state)) {
                    return Unit.INSTANCE;
                }
                AppLogger.INSTANCE.info(tag, "[OAuth] callback arrived with the app in the background (" + state + ") — holding the token exchange until Omega is foreground (background network is blocked)");
                started = System.currentTimeMillis();
                OAuthForegroundGate$awaitForeground$arrived$1 oAuthForegroundGate$awaitForeground$arrived$2 = new OAuthForegroundGate$awaitForeground$arrived$1(lifecycle, null);
                anonymousClass1.L$0 = tag;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.J$0 = started;
                anonymousClass1.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(300000L, oAuthForegroundGate$awaitForeground$arrived$2, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithTimeoutOrNull;
                started2 = started;
                arrived = (Unit) obj;
                waited = System.currentTimeMillis() - started2;
                if (arrived == null) {
                    AppLogger.INSTANCE.warning(tag, "[OAuth] still background after " + waited + "ms — attempting the exchange anyway");
                } else {
                    AppLogger.INSTANCE.info(tag, "[OAuth] foreground after " + waited + "ms — exchanging");
                }
                return Unit.INSTANCE;
            case 2:
                started2 = anonymousClass1.J$0;
                tag = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                arrived = (Unit) obj;
                waited = System.currentTimeMillis() - started2;
                if (arrived == null) {
                    AppLogger.INSTANCE.warning(tag, "[OAuth] still background after " + waited + "ms — attempting the exchange anyway");
                } else {
                    AppLogger.INSTANCE.info(tag, "[OAuth] foreground after " + waited + "ms — exchanging");
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.openminis.app.auth.OAuthForegroundGate$awaitStarted$2$observer$1] */
    public final Object awaitStarted(final Lifecycle lifecycle, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl cont = cancellable$iv;
        if (INSTANCE.isForeground$app_githubDebug(lifecycle.getState())) {
            Result.Companion companion = Result.INSTANCE;
            cont.resumeWith(Result.m13175constructorimpl(Unit.INSTANCE));
        } else {
            final ?? r6 = new LifecycleEventObserver() { // from class: com.openminis.app.auth.OAuthForegroundGate$awaitStarted$2$observer$1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (OAuthForegroundGate.INSTANCE.isForeground$app_githubDebug(lifecycle.getState()) && cont.isActive()) {
                        lifecycle.removeObserver(this);
                        CancellableContinuation<Unit> cancellableContinuation = cont;
                        Result.Companion companion2 = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m13175constructorimpl(Unit.INSTANCE));
                    }
                }
            };
            lifecycle.addObserver((LifecycleObserver) r6);
            cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.auth.OAuthForegroundGate$awaitStarted$2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable it) {
                    Handler handler = new Handler(Looper.getMainLooper());
                    final Lifecycle lifecycle2 = lifecycle;
                    final OAuthForegroundGate$awaitStarted$2$observer$1 oAuthForegroundGate$awaitStarted$2$observer$1 = r6;
                    handler.post(new Runnable() { // from class: com.openminis.app.auth.OAuthForegroundGate$awaitStarted$2$1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            lifecycle2.removeObserver(oAuthForegroundGate$awaitStarted$2$observer$1);
                        }
                    });
                }
            });
        }
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }
}
