package com.openminis.app.speech;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SkippableAsrAttempts.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002)*B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001f\u001a\u00020\u001aH\u0002JF\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u000b2\u0006\u0010#\u001a\u00020\u00132\u001c\u0010$\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0%\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019H\u0086@¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u000fj\b\u0012\u0004\u0012\u00020\u000b`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006+"}, d2 = {"Lcom/openminis/app/speech/SkippableAsrAttempts;", "", "stallThresholdMs", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(JLkotlinx/coroutines/CoroutineScope;)V", "lock", "live", "Ljava/util/LinkedHashMap;", "", "Lcom/openminis/app/speech/SkippableAsrAttempts$Attempt;", "Lkotlin/collections/LinkedHashMap;", "stalledIds", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "_stalled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "stalled", "Lkotlinx/coroutines/flow/StateFlow;", "getStalled", "()Lkotlinx/coroutines/flow/StateFlow;", "log", "Lkotlin/Function1;", "", "getLog", "()Lkotlin/jvm/functions/Function1;", "setLog", "(Lkotlin/jvm/functions/Function1;)V", "publishLocked", "run", "label", "nextEntryId", "canSkip", "operation", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "skipStalled", "", "Skipped", "Attempt", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkippableAsrAttempts {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _stalled;
    private final LinkedHashMap<String, Attempt> live;
    private final Object lock;
    private Function1<? super String, Unit> log;
    private final CoroutineScope scope;
    private final long stallThresholdMs;
    private final StateFlow<Boolean> stalled;
    private final LinkedHashSet<String> stalledIds;

    /* JADX INFO: renamed from: com.openminis.app.speech.SkippableAsrAttempts$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: SkippableAsrAttempts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.SkippableAsrAttempts", f = "SkippableAsrAttempts.kt", i = {0, 0, 0}, l = {95}, m = "run", n = {"this", "id", "attempt"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return SkippableAsrAttempts.this.run(null, null, false, null, this);
        }
    }

    public SkippableAsrAttempts(long stallThresholdMs, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.stallThresholdMs = stallThresholdMs;
        this.scope = scope;
        this.lock = new Object();
        this.live = new LinkedHashMap<>();
        this.stalledIds = new LinkedHashSet<>();
        this._stalled = StateFlowKt.MutableStateFlow(false);
        this.stalled = FlowKt.asStateFlow(this._stalled);
    }

    public /* synthetic */ SkippableAsrAttempts(long j, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())) : coroutineScope);
    }

    /* JADX INFO: compiled from: SkippableAsrAttempts.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/openminis/app/speech/SkippableAsrAttempts$Skipped;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Skipped extends Exception {
        public static final int $stable = 0;

        public Skipped() {
            super("ASR attempt skipped by the user");
        }
    }

    /* JADX INFO: compiled from: SkippableAsrAttempts.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/speech/SkippableAsrAttempts$Attempt;", "", "label", "", "nextEntryId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getNextEntryId", "result", "Lkotlinx/coroutines/CompletableDeferred;", "getResult", "()Lkotlinx/coroutines/CompletableDeferred;", "work", "Lkotlinx/coroutines/Job;", "getWork", "()Lkotlinx/coroutines/Job;", "setWork", "(Lkotlinx/coroutines/Job;)V", "stallTimer", "getStallTimer", "setStallTimer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Attempt {
        private final String label;
        private final String nextEntryId;
        private final CompletableDeferred<String> result;
        private Job stallTimer;
        private Job work;

        public Attempt(String label, String nextEntryId) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.nextEntryId = nextEntryId;
            this.result = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getNextEntryId() {
            return this.nextEntryId;
        }

        public final CompletableDeferred<String> getResult() {
            return this.result;
        }

        public final Job getWork() {
            return this.work;
        }

        public final void setWork(Job job) {
            this.work = job;
        }

        public final Job getStallTimer() {
            return this.stallTimer;
        }

        public final void setStallTimer(Job job) {
            this.stallTimer = job;
        }
    }

    public final StateFlow<Boolean> getStalled() {
        return this.stalled;
    }

    public final Function1<String, Unit> getLog() {
        return this.log;
    }

    public final void setLog(Function1<? super String, Unit> function1) {
        this.log = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishLocked() {
        this._stalled.setValue(Boolean.valueOf(!this.stalledIds.isEmpty()));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8 A[Catch: all -> 0x0100, TryCatch #0 {, blocks: (B:38:0x00eb, B:40:0x00f8, B:41:0x00fb), top: B:74:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:53:0x010e A[Catch: all -> 0x004b, TryCatch #5 {all -> 0x004b, blocks: (B:13:0x0044, B:51:0x0108, B:53:0x010e, B:55:0x0113), top: B:78:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0121  */
    /* JADX WARN: Code duplicated, block: B:64:0x012f A[Catch: all -> 0x0137, TryCatch #2 {, blocks: (B:62:0x0122, B:64:0x012f, B:65:0x0132), top: B:76:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object run(String label, String nextEntryId, boolean canSkip, Function1<? super Continuation<? super String>, ? extends Object> function1, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        SkippableAsrAttempts skippableAsrAttempts;
        String id;
        Attempt attempt;
        String id2;
        Object objAwait;
        Job stallTimer;
        Job work;
        Job stallTimer2;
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
                skippableAsrAttempts = this;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                id = string;
                attempt = new Attempt(label, nextEntryId);
                synchronized (skippableAsrAttempts.lock) {
                    skippableAsrAttempts.live.put(id, attempt);
                    Unit unit = Unit.INSTANCE;
                }
                attempt.setWork(BuildersKt__Builders_commonKt.launch$default(skippableAsrAttempts.scope, null, null, new AnonymousClass3(attempt, function1, null), 3, null));
                if (canSkip) {
                    attempt.setStallTimer(BuildersKt__Builders_commonKt.launch$default(skippableAsrAttempts.scope, null, null, skippableAsrAttempts.new AnonymousClass4(attempt, id, label, null), 3, null));
                }
                try {
                    CompletableDeferred<String> result = attempt.getResult();
                    anonymousClass2.L$0 = skippableAsrAttempts;
                    anonymousClass2.L$1 = id;
                    anonymousClass2.L$2 = attempt;
                    anonymousClass2.label = 1;
                    objAwait = result.await(anonymousClass2);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    stallTimer2 = attempt.getStallTimer();
                    if (stallTimer2 != null) {
                        Job.DefaultImpls.cancel$default(stallTimer2, (CancellationException) null, 1, (Object) null);
                    }
                    synchronized (skippableAsrAttempts.lock) {
                        skippableAsrAttempts.live.remove(id);
                        if (skippableAsrAttempts.stalledIds.remove(id)) {
                            skippableAsrAttempts.publishLocked();
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    return objAwait;
                } catch (CancellationException e) {
                    c = e;
                    id2 = id;
                    work = attempt.getWork();
                    if (work != null) {
                        Job.DefaultImpls.cancel$default(work, (CancellationException) null, 1, (Object) null);
                    }
                    throw c;
                } catch (Throwable th) {
                    c = th;
                    id2 = id;
                    stallTimer = attempt.getStallTimer();
                    if (stallTimer != null) {
                        Job.DefaultImpls.cancel$default(stallTimer, (CancellationException) null, 1, (Object) null);
                    }
                    synchronized (skippableAsrAttempts.lock) {
                        skippableAsrAttempts.live.remove(id2);
                        if (skippableAsrAttempts.stalledIds.remove(id2)) {
                            skippableAsrAttempts.publishLocked();
                        }
                        Unit unit3 = Unit.INSTANCE;
                        throw c;
                    }
                }
            case 1:
                attempt = (Attempt) anonymousClass2.L$2;
                id2 = (String) anonymousClass2.L$1;
                skippableAsrAttempts = (SkippableAsrAttempts) anonymousClass2.L$0;
                try {
                    try {
                        ResultKt.throwOnFailure($result);
                        id = id2;
                        objAwait = $result;
                        stallTimer2 = attempt.getStallTimer();
                        if (stallTimer2 != null) {
                            Job.DefaultImpls.cancel$default(stallTimer2, (CancellationException) null, 1, (Object) null);
                        }
                        synchronized (skippableAsrAttempts.lock) {
                            skippableAsrAttempts.live.remove(id);
                            if (skippableAsrAttempts.stalledIds.remove(id)) {
                                skippableAsrAttempts.publishLocked();
                            }
                            Unit unit4 = Unit.INSTANCE;
                            return objAwait;
                        }
                    } catch (CancellationException e2) {
                        c = e2;
                        work = attempt.getWork();
                        if (work != null) {
                            Job.DefaultImpls.cancel$default(work, (CancellationException) null, 1, (Object) null);
                        }
                        throw c;
                    }
                } catch (Throwable th2) {
                    c = th2;
                    stallTimer = attempt.getStallTimer();
                    if (stallTimer != null) {
                        Job.DefaultImpls.cancel$default(stallTimer, (CancellationException) null, 1, (Object) null);
                    }
                    synchronized (skippableAsrAttempts.lock) {
                        skippableAsrAttempts.live.remove(id2);
                        if (skippableAsrAttempts.stalledIds.remove(id2)) {
                            skippableAsrAttempts.publishLocked();
                        }
                        Unit unit5 = Unit.INSTANCE;
                    }
                    throw c;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.SkippableAsrAttempts$run$3, reason: invalid class name */
    /* JADX INFO: compiled from: SkippableAsrAttempts.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.SkippableAsrAttempts$run$3", f = "SkippableAsrAttempts.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Attempt $attempt;
        final /* synthetic */ Function1<Continuation<? super String>, Object> $operation;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Attempt attempt, Function1<? super Continuation<? super String>, ? extends Object> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$attempt = attempt;
            this.$operation = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$attempt, this.$operation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            CompletableDeferred result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        result = this.$attempt.getResult();
                        Function1<Continuation<? super String>, Object> function1 = this.$operation;
                        this.L$0 = result;
                        this.label = 1;
                        Object objInvoke = function1.invoke(this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objInvoke;
                        break;
                    case 1:
                        CompletableDeferred completableDeferred = (CompletableDeferred) this.L$0;
                        ResultKt.throwOnFailure($result);
                        result = completableDeferred;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    result.complete($result);
                } catch (Throwable th) {
                    t = th;
                    $result = $result;
                    this.$attempt.getResult().completeExceptionally(t);
                }
            } catch (Throwable th2) {
                t = th2;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.SkippableAsrAttempts$run$4, reason: invalid class name */
    /* JADX INFO: compiled from: SkippableAsrAttempts.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.SkippableAsrAttempts$run$4", f = "SkippableAsrAttempts.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Attempt $attempt;
        final /* synthetic */ String $id;
        final /* synthetic */ String $label;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Attempt attempt, String str, String str2, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$attempt = attempt;
            this.$id = str;
            this.$label = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkippableAsrAttempts.this.new AnonymousClass4(this.$attempt, this.$id, this.$label, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(SkippableAsrAttempts.this.stallThresholdMs, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = SkippableAsrAttempts.this.lock;
            Attempt attempt = this.$attempt;
            SkippableAsrAttempts skippableAsrAttempts = SkippableAsrAttempts.this;
            String str = this.$id;
            String str2 = this.$label;
            synchronized (obj) {
                if (attempt.getResult().isActive() && skippableAsrAttempts.live.containsKey(str)) {
                    Function1<String, Unit> log = skippableAsrAttempts.getLog();
                    if (log != null) {
                        log.invoke("ASR stall: " + str2 + " has no result after " + (skippableAsrAttempts.stallThresholdMs / ((long) 1000)) + "s — offering skip");
                    }
                    skippableAsrAttempts.stalledIds.add(str);
                    skippableAsrAttempts.publishLocked();
                }
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    public final List<String> skipStalled() {
        List<Attempt> skipped;
        synchronized (this.lock) {
            int i = 0;
            Iterable $this$mapNotNull$iv = this.stalledIds;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                String it = (String) element$iv$iv$iv;
                int i2 = i;
                Attempt attempt = this.live.get(it);
                if (attempt != null) {
                    destination$iv$iv.add(attempt);
                }
                i = i2;
            }
            skipped = (List) destination$iv$iv;
            this.stalledIds.clear();
            publishLocked();
        }
        for (Attempt attempt2 : skipped) {
            Function1<? super String, Unit> function1 = this.log;
            if (function1 != null) {
                function1.invoke("ASR stall: user skipped " + attempt2.getLabel());
            }
            Job work = attempt2.getWork();
            if (work != null) {
                Job.DefaultImpls.cancel$default(work, (CancellationException) null, 1, (Object) null);
            }
            attempt2.getResult().completeExceptionally(new Skipped());
        }
        List $this$map$iv = skipped;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Attempt it2 = (Attempt) item$iv$iv;
            destination$iv$iv2.add(it2.getNextEntryId());
        }
        return (List) destination$iv$iv2;
    }
}
