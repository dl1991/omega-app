package com.openminis.app.service;

import android.os.SystemClock;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SessionConcurrencyManager.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\fJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010!J\u0006\u0010\"\u001a\u00020\u0012J\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0012J\u000e\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00180\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00180\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/service/SessionConcurrencyManager;", "", "<init>", "()V", "MAX_CONCURRENT", "", "value", "maxConcurrent", "getMaxConcurrent", "()I", "debugSetMaxConcurrent", "n", "(Ljava/lang/Integer;)I", "SLOT_WAIT_WARN_MS", "", "_runningSessions", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "runningSessions", "Lkotlinx/coroutines/flow/StateFlow;", "getRunningSessions", "()Lkotlinx/coroutines/flow/StateFlow;", "_suspendedSessions", "", "suspendedSessions", "getSuspendedSessions", "waitQueue", "Ljava/util/LinkedList;", "Lcom/openminis/app/service/SessionConcurrencyManager$Waiter;", "acquireSlot", "", "sessionId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "diagSnapshot", "releaseSlot", "isSuspended", "", "Waiter", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionConcurrencyManager {
    public static final int MAX_CONCURRENT = 6;
    private static final long SLOT_WAIT_WARN_MS = 10000;
    public static final SessionConcurrencyManager INSTANCE = new SessionConcurrencyManager();
    private static volatile int maxConcurrent = 6;
    private static final MutableStateFlow<Set<String>> _runningSessions = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    private static final StateFlow<Set<String>> runningSessions = FlowKt.asStateFlow(_runningSessions);
    private static final MutableStateFlow<List<String>> _suspendedSessions = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final StateFlow<List<String>> suspendedSessions = FlowKt.asStateFlow(_suspendedSessions);
    private static final LinkedList<Waiter> waitQueue = new LinkedList<>();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.service.SessionConcurrencyManager$acquireSlot$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionConcurrencyManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.service.SessionConcurrencyManager", f = "SessionConcurrencyManager.kt", i = {0, 0, 0}, l = {200}, m = "acquireSlot", n = {"sessionId", "watchdog", "waitStartMs"}, s = {"L$0", "L$1", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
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
            return SessionConcurrencyManager.this.acquireSlot(null, this);
        }
    }

    private SessionConcurrencyManager() {
    }

    public final int getMaxConcurrent() {
        return maxConcurrent;
    }

    public final int debugSetMaxConcurrent(Integer n) {
        Waiter waiterPollFirst;
        maxConcurrent = RangesKt.coerceIn(n != null ? n.intValue() : 6, 1, 32);
        while (true) {
            synchronized (this) {
                waiterPollFirst = _runningSessions.getValue().size() < maxConcurrent ? waitQueue.pollFirst() : null;
            }
            if (waiterPollFirst == null) {
                System.out.println((Object) ("[T-loadtest-limits] maxConcurrent=" + maxConcurrent));
                return maxConcurrent;
            }
            Waiter next = waiterPollFirst;
            _suspendedSessions.setValue(CollectionsKt.minus(_suspendedSessions.getValue(), next.getSessionId()));
            _runningSessions.setValue(SetsKt.plus(_runningSessions.getValue(), next.getSessionId()));
            Continuation<Unit> continuation = next.getContinuation();
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m13175constructorimpl(Unit.INSTANCE));
        }
    }

    public final StateFlow<Set<String>> getRunningSessions() {
        return runningSessions;
    }

    public final StateFlow<List<String>> getSuspendedSessions() {
        return suspendedSessions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SessionConcurrencyManager.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/service/SessionConcurrencyManager$Waiter;", "", "sessionId", "", "continuation", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V", "getSessionId", "()Ljava/lang/String;", "getContinuation", "()Lkotlin/coroutines/Continuation;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Waiter {
        private final Continuation<Unit> continuation;
        private final String sessionId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Waiter copy$default(Waiter waiter, String str, Continuation continuation, int i, Object obj) {
            if ((i & 1) != 0) {
                str = waiter.sessionId;
            }
            if ((i & 2) != 0) {
                continuation = waiter.continuation;
            }
            return waiter.copy(str, continuation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final Continuation<Unit> component2() {
            return this.continuation;
        }

        public final Waiter copy(String sessionId, Continuation<? super Unit> continuation) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            return new Waiter(sessionId, continuation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Waiter)) {
                return false;
            }
            Waiter waiter = (Waiter) other;
            return Intrinsics.areEqual(this.sessionId, waiter.sessionId) && Intrinsics.areEqual(this.continuation, waiter.continuation);
        }

        public int hashCode() {
            return (this.sessionId.hashCode() * 31) + this.continuation.hashCode();
        }

        public String toString() {
            return "Waiter(sessionId=" + this.sessionId + ", continuation=" + this.continuation + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Waiter(String sessionId, Continuation<? super Unit> continuation) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            this.sessionId = sessionId;
            this.continuation = continuation;
        }

        public final Continuation<Unit> getContinuation() {
            return this.continuation;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object acquireSlot(String str, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        final String sessionId;
        int i;
        Job watchdog;
        long waitStartMs;
        boolean admitted;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                sessionId = str;
                synchronized (this) {
                    if (_runningSessions.getValue().size() < maxConcurrent) {
                        _runningSessions.setValue(SetsKt.plus(_runningSessions.getValue(), sessionId));
                        i = 1;
                    } else {
                        i = 0;
                    }
                }
                if (i != 0) {
                    System.out.println((Object) ("[T-STALL-DIAG] slot ACQUIRED-fast sid=" + sessionId + " running=" + _runningSessions.getValue().size() + "/" + maxConcurrent + " holders=" + CollectionsKt.joinToString$default(_runningSessions.getValue(), ",", null, null, 0, null, null, 62, null)));
                    return Unit.INSTANCE;
                }
                List holdersAtWait = CollectionsKt.toList(_runningSessions.getValue());
                long waitStartMs2 = SystemClock.elapsedRealtime();
                System.out.println((Object) ("[T-STALL-DIAG] slot WAIT-BEGIN sid=" + sessionId + " running=" + holdersAtWait.size() + "/" + maxConcurrent + " holders=" + CollectionsKt.joinToString$default(holdersAtWait, ",", null, null, 0, null, null, 62, null) + " queueDepth=" + _suspendedSessions.getValue().size()));
                Job watchdog2 = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new SessionConcurrencyManager$acquireSlot$watchdog$1(sessionId, null), 3, null);
                synchronized (this) {
                    _suspendedSessions.setValue(CollectionsKt.plus((Collection<? extends String>) _suspendedSessions.getValue(), sessionId));
                    Unit unit = Unit.INSTANCE;
                }
                try {
                    anonymousClass2.L$0 = sessionId;
                    anonymousClass2.L$1 = watchdog2;
                    anonymousClass2.J$0 = waitStartMs2;
                    anonymousClass2.label = 1;
                    AnonymousClass1 uCont$iv = anonymousClass2;
                    CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                    cancellable$iv.initCancellability();
                    CancellableContinuationImpl cont = cancellable$iv;
                    synchronized (INSTANCE) {
                        if (((Set) _runningSessions.getValue()).size() < INSTANCE.getMaxConcurrent()) {
                            _runningSessions.setValue(SetsKt.plus((Set<? extends String>) _runningSessions.getValue(), sessionId));
                            _suspendedSessions.setValue(CollectionsKt.minus((Iterable<? extends String>) _suspendedSessions.getValue(), sessionId));
                            admitted = true;
                        } else {
                            waitQueue.add(new Waiter(sessionId, cont));
                            admitted = false;
                        }
                    }
                    if (admitted) {
                        Result.Companion companion = Result.INSTANCE;
                        cont.resumeWith(Result.m13175constructorimpl(Unit.INSTANCE));
                    } else {
                        cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.service.SessionConcurrencyManager$acquireSlot$3$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                invoke2(th);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Throwable it) {
                                SessionConcurrencyManager sessionConcurrencyManager = SessionConcurrencyManager.INSTANCE;
                                final String str2 = sessionId;
                                synchronized (sessionConcurrencyManager) {
                                    CollectionsKt.removeAll((List) SessionConcurrencyManager.waitQueue, (Function1) new Function1<SessionConcurrencyManager.Waiter, Boolean>() { // from class: com.openminis.app.service.SessionConcurrencyManager$acquireSlot$3$1$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Boolean invoke(SessionConcurrencyManager.Waiter it2) {
                                            Intrinsics.checkNotNullParameter(it2, "it");
                                            return Boolean.valueOf(Intrinsics.areEqual(it2.getSessionId(), str2));
                                        }
                                    });
                                    SessionConcurrencyManager._suspendedSessions.setValue(CollectionsKt.minus((Iterable<? extends String>) SessionConcurrencyManager._suspendedSessions.getValue(), str2));
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            }
                        });
                    }
                    Object result = cancellable$iv.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(anonymousClass2);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    watchdog = watchdog2;
                    waitStartMs = waitStartMs2;
                    Job.DefaultImpls.cancel$default(watchdog, (CancellationException) null, 1, (Object) null);
                    System.out.println((Object) ("[T-STALL-DIAG] slot WAIT-END sid=" + sessionId + " waitedMs=" + (SystemClock.elapsedRealtime() - waitStartMs)));
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    watchdog = watchdog2;
                    waitStartMs = waitStartMs2;
                    Job.DefaultImpls.cancel$default(watchdog, (CancellationException) null, 1, (Object) null);
                    System.out.println((Object) ("[T-STALL-DIAG] slot WAIT-END sid=" + sessionId + " waitedMs=" + (SystemClock.elapsedRealtime() - waitStartMs)));
                    throw th;
                }
            case 1:
                waitStartMs = anonymousClass2.J$0;
                watchdog = (Job) anonymousClass2.L$1;
                sessionId = (String) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    Job.DefaultImpls.cancel$default(watchdog, (CancellationException) null, 1, (Object) null);
                    System.out.println((Object) ("[T-STALL-DIAG] slot WAIT-END sid=" + sessionId + " waitedMs=" + (SystemClock.elapsedRealtime() - waitStartMs)));
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    Job.DefaultImpls.cancel$default(watchdog, (CancellationException) null, 1, (Object) null);
                    System.out.println((Object) ("[T-STALL-DIAG] slot WAIT-END sid=" + sessionId + " waitedMs=" + (SystemClock.elapsedRealtime() - waitStartMs)));
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final String diagSnapshot() {
        return "running=" + _runningSessions.getValue().size() + "/" + maxConcurrent + " holders=" + CollectionsKt.joinToString$default(_runningSessions.getValue(), ",", null, null, 0, null, null, 62, null) + " suspended=" + CollectionsKt.joinToString$default(_suspendedSessions.getValue(), ",", null, null, 0, null, null, 62, null);
    }

    public final synchronized void releaseSlot(String sessionId) {
        Waiter waiterPollFirst;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        boolean had = _runningSessions.getValue().contains(sessionId);
        _runningSessions.setValue(SetsKt.minus(_runningSessions.getValue(), sessionId));
        System.out.println((Object) ("[T-STALL-DIAG] slot RELEASED sid=" + sessionId + " wasHeld=" + had + " running=" + _runningSessions.getValue().size() + "/" + maxConcurrent + " holders=" + CollectionsKt.joinToString$default(_runningSessions.getValue(), ",", null, null, 0, null, null, 62, null)));
        synchronized (this) {
            try {
                if (_runningSessions.getValue().size() < maxConcurrent) {
                    try {
                        waiterPollFirst = waitQueue.pollFirst();
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } else {
                    waiterPollFirst = null;
                }
                Waiter next = waiterPollFirst;
                if (next != null) {
                    _suspendedSessions.setValue(CollectionsKt.minus(_suspendedSessions.getValue(), next.getSessionId()));
                    _runningSessions.setValue(SetsKt.plus(_runningSessions.getValue(), next.getSessionId()));
                    Continuation<Unit> continuation = next.getContinuation();
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m13175constructorimpl(Unit.INSTANCE));
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final boolean isSuspended(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return _suspendedSessions.getValue().contains(sessionId);
    }
}
