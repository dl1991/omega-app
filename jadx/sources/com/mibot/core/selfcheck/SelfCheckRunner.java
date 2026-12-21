package com.mibot.core.selfcheck;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.cdp.DesktopProfile;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.remote.RemoteStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SelfCheckRunner.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0011\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/mibot/core/selfcheck/SelfCheckRunner;", "", "port", "Lcom/mibot/core/selfcheck/SelfCheckPort;", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "budgetMs", "<init>", "(Lcom/mibot/core/selfcheck/SelfCheckPort;Lkotlin/jvm/functions/Function0;J)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/core/selfcheck/SelfCheckState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "run", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "step", "", "c", "Lcom/mibot/core/selfcheck/SelfCheck;", RootControl.KEY_START, "(Lcom/mibot/core/selfcheck/SelfCheck;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device", "Lcom/mibot/core/selfcheck/CheckOutcome;", "set", "r", "Lcom/mibot/core/selfcheck/CheckResult;", RunFacts.LEGACY_FINISH, "phase", "Lcom/mibot/core/selfcheck/SelfCheckState$Phase;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfCheckRunner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long TOTAL_BUDGET_MS = 90000;
    private final MutableStateFlow<SelfCheckState> _state;
    private final long budgetMs;
    private final Function0<Long> now;
    private final SelfCheckPort port;
    private final StateFlow<SelfCheckState> state;

    /* JADX INFO: renamed from: com.mibot.core.selfcheck.SelfCheckRunner$device$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.selfcheck.SelfCheckRunner", f = "SelfCheckRunner.kt", i = {0}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "device", n = {"this"}, s = {"L$0"})
    static final class C12521 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12521(Continuation<? super C12521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelfCheckRunner.this.device(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.selfcheck.SelfCheckRunner$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.selfcheck.SelfCheckRunner", f = "SelfCheckRunner.kt", i = {0, 0, 1}, l = {44, 50, 50}, m = "run", n = {"this", RootControl.KEY_START, "this"}, s = {"L$0", "J$0", "L$0"})
    static final class C12531 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12531(Continuation<? super C12531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelfCheckRunner.this.run(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.selfcheck.SelfCheckRunner$step$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.selfcheck.SelfCheckRunner", f = "SelfCheckRunner.kt", i = {0, 0, 0, 0, 0}, l = {70}, m = "step", n = {"this", "c", RootControl.KEY_START, "t0", "limit"}, s = {"L$0", "L$1", "J$0", "J$1", "J$2"})
    static final class C12541 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12541(Continuation<? super C12541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelfCheckRunner.this.step(null, 0L, this);
        }
    }

    public SelfCheckRunner(SelfCheckPort port, Function0<Long> now, long budgetMs) {
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(now, "now");
        this.port = port;
        this.now = now;
        this.budgetMs = budgetMs;
        this._state = StateFlowKt.MutableStateFlow(new SelfCheckState(null, null, null, 0L, 15, null));
        this.state = FlowKt.asStateFlow(this._state);
    }

    public /* synthetic */ SelfCheckRunner(SelfCheckPort selfCheckPort, AnonymousClass1 anonymousClass1, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(selfCheckPort, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 4) != 0 ? 90000L : j);
    }

    /* JADX INFO: renamed from: com.mibot.core.selfcheck.SelfCheckRunner$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final StateFlow<SelfCheckState> getState() {
        return this.state;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008b A[Catch: CancellationException -> 0x00ca, all -> 0x00d6, TryCatch #0 {all -> 0x00d6, blocks: (B:19:0x0085, B:21:0x008b, B:25:0x00a2, B:37:0x00cf, B:38:0x00d5), top: B:44:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00de: INVOKE 
      (r7v0 ?? I:com.mibot.core.selfcheck.SelfCheckRunner$run$2)
      (r9 I:com.mibot.core.selfcheck.SelfCheckRunner A[D('this' com.mibot.core.selfcheck.SelfCheckRunner)])
      (r8 I:kotlin.coroutines.Continuation)
     DIRECT call: com.mibot.core.selfcheck.SelfCheckRunner.run.2.<init>(com.mibot.core.selfcheck.SelfCheckRunner, kotlin.coroutines.Continuation):void A[MD:(com.mibot.core.selfcheck.SelfCheckRunner, kotlin.coroutines.Continuation<? super com.mibot.core.selfcheck.SelfCheckRunner$run$2>):void (m)], block:B:40:0x00d7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.mibot.core.selfcheck.SelfCheckRunner] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x009e -> B:24:0x00a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(kotlin.coroutines.Continuation<? super com.mibot.core.selfcheck.SelfCheckState> r21) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.selfcheck.SelfCheckRunner.run(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.mibot.core.selfcheck.SelfCheckRunner$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.selfcheck.SelfCheckRunner$run$2", f = "SelfCheckRunner.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SelfCheckRunner.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objM13175constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        SelfCheckRunner selfCheckRunner = SelfCheckRunner.this;
                        Result.Companion companion = Result.INSTANCE;
                        SelfCheckPort selfCheckPort = selfCheckRunner.port;
                        this.label = 1;
                        if (selfCheckPort.release(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m13174boximpl(objM13175constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:37:0x0115  */
    /* JADX WARN: Code duplicated, block: B:39:0x0130  */
    /* JADX WARN: Code duplicated, block: B:42:0x0179 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object step(SelfCheck selfCheck, long j, Continuation<? super Unit> continuation) {
        C12541 c12541;
        CheckOutcome outcome;
        SelfCheckRunner selfCheckRunner;
        long start;
        SelfCheck c;
        Object element$iv;
        SelfCheck blocker;
        long left;
        long t0;
        long limit;
        Object objWithTimeoutOrNull;
        SelfCheck it;
        if (continuation instanceof C12541) {
            c12541 = (C12541) continuation;
            if ((c12541.label & Integer.MIN_VALUE) != 0) {
                c12541.label -= Integer.MIN_VALUE;
            } else {
                c12541 = new C12541(continuation);
            }
        } else {
            c12541 = new C12541(continuation);
        }
        C12541 c12542 = c12541;
        Object $result = c12542.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12542.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    selfCheckRunner = this;
                    start = j;
                    c = selfCheck;
                    List<CheckResult> results = selfCheckRunner._state.getValue().getResults();
                    Iterable $this$firstOrNull$iv = c.getNeeds();
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (it2.hasNext()) {
                            element$iv = it2.next();
                            it = (SelfCheck) element$iv;
                        } else {
                            element$iv = null;
                        }
                        blocker = (SelfCheck) element$iv;
                        if (blocker != null) {
                            CheckStatus checkStatus = CheckStatus.Skipped;
                            String key = blocker.getKey();
                            String lowerCase = results.get(blocker.ordinal()).getStatus().name().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            selfCheckRunner.set(new CheckResult(c, checkStatus, "needs " + key + " (" + lowerCase + ")", null, blocker, 0L, 40, null));
                            return Unit.INSTANCE;
                        }
                        left = selfCheckRunner.budgetMs - (selfCheckRunner.now.invoke().longValue() - start);
                        if (left <= 0) {
                            selfCheckRunner.set(new CheckResult(c, CheckStatus.Skipped, "out of time", Advice.OutOfTime, null, 0L, 48, null));
                            return Unit.INSTANCE;
                        }
                        selfCheckRunner.set(new CheckResult(c, CheckStatus.Running, null, null, null, 0L, 60, null));
                        t0 = selfCheckRunner.now.invoke().longValue();
                        limit = Math.min(c.getTimeoutMs(), left);
                        SelfCheckRunner$step$outcome$1 selfCheckRunner$step$outcome$1 = new SelfCheckRunner$step$outcome$1(c, selfCheckRunner, null);
                        c12542.L$0 = selfCheckRunner;
                        c12542.L$1 = c;
                        c12542.J$0 = start;
                        c12542.J$1 = t0;
                        c12542.J$2 = limit;
                        c12542.label = 1;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(limit, selfCheckRunner$step$outcome$1, c12542);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } while (!(!results.get(it.ordinal()).getStatus().getPassed()));
                    blocker = (SelfCheck) element$iv;
                    if (blocker != null) {
                        CheckStatus checkStatus2 = CheckStatus.Skipped;
                        String key2 = blocker.getKey();
                        String lowerCase2 = results.get(blocker.ordinal()).getStatus().name().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        selfCheckRunner.set(new CheckResult(c, checkStatus2, "needs " + key2 + " (" + lowerCase2 + ")", null, blocker, 0L, 40, null));
                        return Unit.INSTANCE;
                    }
                    left = selfCheckRunner.budgetMs - (selfCheckRunner.now.invoke().longValue() - start);
                    if (left <= 0) {
                        selfCheckRunner.set(new CheckResult(c, CheckStatus.Skipped, "out of time", Advice.OutOfTime, null, 0L, 48, null));
                        return Unit.INSTANCE;
                    }
                    selfCheckRunner.set(new CheckResult(c, CheckStatus.Running, null, null, null, 0L, 60, null));
                    t0 = selfCheckRunner.now.invoke().longValue();
                    limit = Math.min(c.getTimeoutMs(), left);
                    SelfCheckRunner$step$outcome$1 selfCheckRunner$step$outcome$2 = new SelfCheckRunner$step$outcome$1(c, selfCheckRunner, null);
                    c12542.L$0 = selfCheckRunner;
                    c12542.L$1 = c;
                    c12542.J$0 = start;
                    c12542.J$1 = t0;
                    c12542.J$2 = limit;
                    c12542.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(limit, selfCheckRunner$step$outcome$2, c12542);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    limit = c12542.J$2;
                    t0 = c12542.J$1;
                    start = c12542.J$0;
                    c = (SelfCheck) c12542.L$1;
                    selfCheckRunner = (SelfCheckRunner) c12542.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithTimeoutOrNull = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            outcome = (CheckOutcome) objWithTimeoutOrNull;
            if (outcome == null) {
                outcome = CheckOutcome.INSTANCE.fail("timed out after " + INSTANCE.seconds(limit) + " s", Advice.TimedOut);
            }
        } catch (TimeoutCancellationException e) {
            outcome = CheckOutcome.INSTANCE.fail("timed out inside the check", Advice.TimedOut);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            outcome = CheckOutcome.INSTANCE.fail("error: " + e3.getClass().getSimpleName(), Advice.Error);
        }
        selfCheckRunner.set(new CheckResult(c, outcome.getStatus(), outcome.getDetail(), outcome.getAdvice(), null, selfCheckRunner.now.invoke().longValue() - t0, 16, null));
        selfCheckRunner._state.setValue(SelfCheckState.copy$default(selfCheckRunner._state.getValue(), null, null, null, selfCheckRunner.now.invoke().longValue() - start, 7, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object device(Continuation<? super CheckOutcome> continuation) {
        C12521 c12521;
        Object objFacts;
        SelfCheckRunner selfCheckRunner;
        if (continuation instanceof C12521) {
            c12521 = (C12521) continuation;
            if ((c12521.label & Integer.MIN_VALUE) != 0) {
                c12521.label -= Integer.MIN_VALUE;
            } else {
                c12521 = new C12521(continuation);
            }
        } else {
            c12521 = new C12521(continuation);
        }
        Object $result = c12521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12521.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                SelfCheckPort selfCheckPort = this.port;
                c12521.L$0 = this;
                c12521.label = 1;
                objFacts = selfCheckPort.facts(c12521);
                if (objFacts == coroutine_suspended) {
                    return coroutine_suspended;
                }
                selfCheckRunner = this;
                break;
                break;
            case 1:
                selfCheckRunner = (SelfCheckRunner) c12521.L$0;
                ResultKt.throwOnFailure($result);
                objFacts = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DeviceFacts f = (DeviceFacts) objFacts;
        selfCheckRunner._state.setValue(SelfCheckState.copy$default(selfCheckRunner._state.getValue(), null, null, f, 0L, 11, null));
        return INSTANCE.judgeDevice(f);
    }

    private final void set(CheckResult r) {
        SelfCheckState s = this._state.getValue();
        MutableStateFlow<SelfCheckState> mutableStateFlow = this._state;
        Iterable $this$map$iv = s.getResults();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CheckResult it = (CheckResult) item$iv$iv;
            if (it.getCheck() == r.getCheck()) {
                it = r;
            }
            destination$iv$iv.add(it);
        }
        mutableStateFlow.setValue(SelfCheckState.copy$default(s, null, (List) destination$iv$iv, null, 0L, 13, null));
    }

    private final void finish(SelfCheckState.Phase phase, long start) {
        SelfCheckState s = this._state.getValue();
        MutableStateFlow<SelfCheckState> mutableStateFlow = this._state;
        long jLongValue = this.now.invoke().longValue() - start;
        Iterable $this$map$iv = s.getResults();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CheckResult it = (CheckResult) item$iv$iv;
            if (!it.getStatus().getFinal()) {
                it = new CheckResult(it.getCheck(), CheckStatus.Skipped, RemoteStatus.CANCELLED, Advice.Cancelled, null, 0L, 48, null);
            }
            destination$iv$iv.add(it);
        }
        mutableStateFlow.setValue(SelfCheckState.copy$default(s, phase, (List) destination$iv$iv, null, jLongValue, 4, null));
    }

    /* JADX INFO: compiled from: SelfCheckRunner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/selfcheck/SelfCheckRunner$Companion;", "", "<init>", "()V", "TOTAL_BUDGET_MS", "", "seconds", "ms", "judgeDevice", "Lcom/mibot/core/selfcheck/CheckOutcome;", "f", "Lcom/mibot/core/selfcheck/DeviceFacts;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long seconds(long ms) {
            return (((long) 999) + ms) / ((long) 1000);
        }

        public final CheckOutcome judgeDevice(DeviceFacts f) {
            String str;
            Intrinsics.checkNotNullParameter(f, "f");
            String androidRelease = f.getAndroidRelease();
            int sdk = f.getSdk();
            String str2 = (String) CollectionsKt.firstOrNull((List) f.getAbis());
            if (str2 == null) {
                str2 = "unknown ABI";
            }
            Boolean wirelessDebugging = f.getWirelessDebugging();
            if (Intrinsics.areEqual((Object) wirelessDebugging, (Object) true)) {
                str = "present";
            } else if (Intrinsics.areEqual((Object) wirelessDebugging, (Object) false)) {
                str = "missing";
            } else {
                if (wirelessDebugging != null) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "unknown";
            }
            String detail = "Android " + androidRelease + " (SDK " + sdk + "), " + str2 + ", wireless debugging " + str;
            if (f.getSdk() < 31) {
                return CheckOutcome.INSTANCE.fail(detail + "; phone control needs Android 12+", Advice.PhoneTooOld);
            }
            if (f.getPhoneControlUnavailable()) {
                return CheckOutcome.INSTANCE.fail(detail + ", developer options page missing; phone control unavailable in this environment", Advice.PhoneControlUnavailable);
            }
            return Intrinsics.areEqual((Object) f.getWirelessDebugging(), (Object) false) ? CheckOutcome.INSTANCE.partial(detail, Advice.NoWirelessDebugging) : CheckOutcome.INSTANCE.pass(detail);
        }
    }
}
