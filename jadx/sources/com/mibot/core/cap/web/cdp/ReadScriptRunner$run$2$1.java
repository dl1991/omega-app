package com.mibot.core.cap.web.cdp;

import com.mibot.core.cap.web.EvalJs;
import com.mibot.core.cap.web.ReadScriptProtocol;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ReadScriptRunner.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/EvalJs;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1", f = "ReadScriptRunner.kt", i = {0, 0, 0, 0, 0, 1, 2, 3, 3, 3, 3, 4, 5}, l = {74, 111, 111, 107, 111, 111}, m = "invokeSuspend", n = {"$this$coroutineScope", "outcome", "running", "answered", "world", "$this$coroutineScope", "$this$coroutineScope", "$this$coroutineScope", "running", "answered", "world", "$this$coroutineScope", "$this$coroutineScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$0"})
final class ReadScriptRunner$run$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EvalJs>, Object> {
    final /* synthetic */ JsonObject $args;
    final /* synthetic */ String $code;
    final /* synthetic */ long $timeoutMs;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ ReadScriptRunner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadScriptRunner$run$2$1(ReadScriptRunner readScriptRunner, long j, String str, JsonObject jsonObject, Continuation<? super ReadScriptRunner$run$2$1> continuation) {
        super(2, continuation);
        this.this$0 = readScriptRunner;
        this.$timeoutMs = j;
        this.$code = str;
        this.$args = jsonObject;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> readScriptRunner$run$2$1 = new ReadScriptRunner$run$2$1(this.this$0, this.$timeoutMs, this.$code, this.$args, continuation);
        readScriptRunner$run$2$1.L$0 = obj;
        return readScriptRunner$run$2$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EvalJs> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0185  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x0240 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0241  */
    /* JADX WARN: Code duplicated, block: B:78:0x0282 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0283  */
    /* JADX WARN: Code duplicated, block: B:92:0x02ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x02cb  */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0290: MOVE (r0 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:83:0x028f */
    public final Object invokeSuspend(Object $result) throws Throwable {
        CdpConnectionClosedException cdpConnectionClosedException;
        Ref.ObjectRef world;
        CoroutineScope $this$coroutineScope;
        AtomicBoolean running;
        AtomicBoolean answered;
        ReadScriptRunner.World w;
        CancellationException cancellationException;
        Throwable th;
        CoroutineScope $this$coroutineScope2;
        Object $result2;
        CompletableDeferred outcome;
        Ref.ObjectRef world2;
        CoroutineScope $this$coroutineScope3;
        CoroutineScope $this$coroutineScope4;
        Object $result3;
        EvalJs.Failed failed;
        ReadScriptRunner.World w2;
        CancellationException cancellationException2;
        EvalJs.Failed failed2;
        CoroutineScope $this$coroutineScope5;
        EvalJs.Failed failed3;
        ReadScriptRunner.World w3;
        CancellationException cancellationException3;
        EvalJs.Failed failed4;
        CoroutineScope $this$coroutineScope6;
        CoroutineScope $this$coroutineScope7;
        Object objAwait;
        Object obj;
        Object $result4;
        EvalJs evalJs;
        ReadScriptRunner.World w4;
        CancellationException cancellationException4;
        EvalJs evalJs2;
        CoroutineScope $this$coroutineScope8;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    $this$coroutineScope = (CoroutineScope) this.L$0;
                    outcome = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                    AtomicBoolean running2 = new AtomicBoolean(false);
                    AtomicBoolean answered2 = new AtomicBoolean(false);
                    Ref.ObjectRef world3 = new Ref.ObjectRef();
                    world2 = world3;
                    BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this.this$0, world3, outcome, running2, null), 1, (Object) null);
                    try {
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = outcome;
                        this.L$2 = running2;
                        this.L$3 = answered2;
                        this.L$4 = world2;
                        this.label = 1;
                        Object objEnsureWorld = this.this$0.ensureWorld((Continuation) this);
                        if (objEnsureWorld == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        running = running2;
                        $this$coroutineScope4 = $this$coroutineScope;
                        answered = answered2;
                        $result3 = $result2;
                        $result2 = objEnsureWorld;
                        try {
                            try {
                                ReadScriptRunner.World w5 = (ReadScriptRunner.World) $result2;
                                world2.element = w5;
                                running.set(true);
                                $this$coroutineScope7 = $this$coroutineScope4;
                                try {
                                    BuildersKt.launch$default($this$coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this.this$0, this.$timeoutMs, outcome, answered, w5, this.$code, this.$args, null), 3, (Object) null);
                                    BuildersKt.launch$default($this$coroutineScope7, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this.$timeoutMs, outcome, null), 3, (Object) null);
                                    Continuation continuation = (Continuation) this;
                                    $this$coroutineScope = $this$coroutineScope7;
                                    try {
                                        this.L$0 = $this$coroutineScope;
                                        this.L$1 = running;
                                        this.L$2 = answered;
                                        this.L$3 = world2;
                                        this.L$4 = null;
                                        this.label = 4;
                                        objAwait = outcome.await(continuation);
                                        if (objAwait == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        obj = objAwait;
                                        world = world2;
                                        $result4 = $result3;
                                        try {
                                            evalJs = (EvalJs) obj;
                                            running.set(false);
                                            w4 = (ReadScriptRunner.World) world.element;
                                            cancellationException4 = null;
                                            this.L$0 = $this$coroutineScope;
                                            this.L$1 = evalJs;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.label = 5;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w4, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            evalJs2 = evalJs;
                                            $this$coroutineScope8 = $this$coroutineScope;
                                            JobKt.cancelChildren$default($this$coroutineScope8.getCoroutineContext(), cancellationException4, 1, cancellationException4);
                                            return evalJs2;
                                        } catch (Throwable th2) {
                                            cdpConnectionClosedException = th2;
                                            running.set(false);
                                            w = (ReadScriptRunner.World) world.element;
                                            cancellationException = null;
                                            this.L$0 = $this$coroutineScope;
                                            this.L$1 = cdpConnectionClosedException;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.label = 6;
                                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            th = cdpConnectionClosedException;
                                            $this$coroutineScope2 = $this$coroutineScope;
                                            JobKt.cancelChildren$default($this$coroutineScope2.getCoroutineContext(), cancellationException, 1, cancellationException);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        cdpConnectionClosedException = th3;
                                        world = world2;
                                        running.set(false);
                                        w = (ReadScriptRunner.World) world.element;
                                        cancellationException = null;
                                        this.L$0 = $this$coroutineScope;
                                        this.L$1 = cdpConnectionClosedException;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.label = 6;
                                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        th = cdpConnectionClosedException;
                                        $this$coroutineScope2 = $this$coroutineScope;
                                        JobKt.cancelChildren$default($this$coroutineScope2.getCoroutineContext(), cancellationException, 1, cancellationException);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    $this$coroutineScope = $this$coroutineScope7;
                                    cdpConnectionClosedException = th4;
                                    world = world2;
                                }
                            } catch (Throwable th5) {
                                $this$coroutineScope = $this$coroutineScope4;
                                cdpConnectionClosedException = th5;
                                world = world2;
                            }
                        } catch (CdpConnectionClosedException e) {
                            e = e;
                            $result2 = $result3;
                            $this$coroutineScope3 = $this$coroutineScope4;
                            try {
                                throw e;
                            } catch (Throwable e2) {
                                cdpConnectionClosedException = e2;
                                $this$coroutineScope = $this$coroutineScope3;
                                world = world2;
                                running.set(false);
                                w = (ReadScriptRunner.World) world.element;
                                cancellationException = null;
                                this.L$0 = $this$coroutineScope;
                                this.L$1 = cdpConnectionClosedException;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.label = 6;
                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                th = cdpConnectionClosedException;
                                $this$coroutineScope2 = $this$coroutineScope;
                                JobKt.cancelChildren$default($this$coroutineScope2.getCoroutineContext(), cancellationException, 1, cancellationException);
                                throw th;
                            }
                        } catch (CdpException e3) {
                            e = e3;
                            $this$coroutineScope = $this$coroutineScope4;
                            $result2 = $result3;
                            failed3 = new EvalJs.Failed("devtools_unavailable", "could not prepare the page for read scripts: " + e.getErrorMessage());
                            running.set(false);
                            w3 = (ReadScriptRunner.World) world2.element;
                            cancellationException3 = null;
                            this.L$0 = $this$coroutineScope;
                            this.L$1 = failed3;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 3;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w3, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            failed4 = failed3;
                            $this$coroutineScope6 = $this$coroutineScope;
                            JobKt.cancelChildren$default($this$coroutineScope6.getCoroutineContext(), cancellationException3, 1, cancellationException3);
                            return failed4;
                        } catch (CdpTimeoutException e4) {
                            $this$coroutineScope = $this$coroutineScope4;
                            $result2 = $result3;
                            failed = new EvalJs.Failed("devtools_unavailable", "the page did not answer in time");
                            running.set(false);
                            w2 = (ReadScriptRunner.World) world2.element;
                            cancellationException2 = null;
                            this.L$0 = $this$coroutineScope;
                            this.L$1 = failed;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 2;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w2, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            failed2 = failed;
                            $this$coroutineScope5 = $this$coroutineScope;
                            JobKt.cancelChildren$default($this$coroutineScope5.getCoroutineContext(), cancellationException2, 1, cancellationException2);
                            return failed2;
                        }
                    } catch (CdpConnectionClosedException e5) {
                        e = e5;
                        answered = answered2;
                        $this$coroutineScope3 = $this$coroutineScope;
                        running = running2;
                        throw e;
                    } catch (CdpException e6) {
                        e = e6;
                        answered = answered2;
                        running = running2;
                        failed3 = new EvalJs.Failed("devtools_unavailable", "could not prepare the page for read scripts: " + e.getErrorMessage());
                        running.set(false);
                        w3 = (ReadScriptRunner.World) world2.element;
                        cancellationException3 = null;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = failed3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 3;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w3, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        failed4 = failed3;
                        $this$coroutineScope6 = $this$coroutineScope;
                        JobKt.cancelChildren$default($this$coroutineScope6.getCoroutineContext(), cancellationException3, 1, cancellationException3);
                        return failed4;
                    } catch (CdpTimeoutException e7) {
                        answered = answered2;
                        running = running2;
                        failed = new EvalJs.Failed("devtools_unavailable", "the page did not answer in time");
                        running.set(false);
                        w2 = (ReadScriptRunner.World) world2.element;
                        cancellationException2 = null;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = failed;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w2, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        failed2 = failed;
                        $this$coroutineScope5 = $this$coroutineScope;
                        JobKt.cancelChildren$default($this$coroutineScope5.getCoroutineContext(), cancellationException2, 1, cancellationException2);
                        return failed2;
                    } catch (Throwable th6) {
                        cdpConnectionClosedException = th6;
                        answered = answered2;
                        running = running2;
                        world = world2;
                        running.set(false);
                        w = (ReadScriptRunner.World) world.element;
                        cancellationException = null;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = cdpConnectionClosedException;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 6;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        th = cdpConnectionClosedException;
                        $this$coroutineScope2 = $this$coroutineScope;
                        JobKt.cancelChildren$default($this$coroutineScope2.getCoroutineContext(), cancellationException, 1, cancellationException);
                        throw th;
                    }
                    break;
                case 1:
                    $result2 = $result;
                    Ref.ObjectRef world4 = (Ref.ObjectRef) this.L$4;
                    AtomicBoolean answered3 = (AtomicBoolean) this.L$3;
                    AtomicBoolean running3 = (AtomicBoolean) this.L$2;
                    outcome = (CompletableDeferred) this.L$1;
                    $this$coroutineScope3 = (CoroutineScope) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result2);
                        $result3 = $result2;
                        world2 = world4;
                        answered = answered3;
                        running = running3;
                        $this$coroutineScope4 = $this$coroutineScope3;
                        ReadScriptRunner.World w6 = (ReadScriptRunner.World) $result2;
                        world2.element = w6;
                        running.set(true);
                        $this$coroutineScope7 = $this$coroutineScope4;
                        BuildersKt.launch$default($this$coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this.this$0, this.$timeoutMs, outcome, answered, w6, this.$code, this.$args, null), 3, (Object) null);
                        BuildersKt.launch$default($this$coroutineScope7, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this.$timeoutMs, outcome, null), 3, (Object) null);
                        Continuation continuation2 = (Continuation) this;
                        $this$coroutineScope = $this$coroutineScope7;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = running;
                        this.L$2 = answered;
                        this.L$3 = world2;
                        this.L$4 = null;
                        this.label = 4;
                        objAwait = outcome.await(continuation2);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objAwait;
                        world = world2;
                        $result4 = $result3;
                        evalJs = (EvalJs) obj;
                        running.set(false);
                        w4 = (ReadScriptRunner.World) world.element;
                        cancellationException4 = null;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = evalJs;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 5;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w4, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        evalJs2 = evalJs;
                        $this$coroutineScope8 = $this$coroutineScope;
                        JobKt.cancelChildren$default($this$coroutineScope8.getCoroutineContext(), cancellationException4, 1, cancellationException4);
                        return evalJs2;
                    } catch (CdpConnectionClosedException e8) {
                        e = e8;
                        world2 = world4;
                        answered = answered3;
                        running = running3;
                        throw e;
                    } catch (CdpException e9) {
                        e = e9;
                        world2 = world4;
                        answered = answered3;
                        running = running3;
                        $this$coroutineScope = $this$coroutineScope3;
                        failed3 = new EvalJs.Failed("devtools_unavailable", "could not prepare the page for read scripts: " + e.getErrorMessage());
                        running.set(false);
                        w3 = (ReadScriptRunner.World) world2.element;
                        cancellationException3 = null;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = failed3;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 3;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w3, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        failed4 = failed3;
                        $this$coroutineScope6 = $this$coroutineScope;
                        JobKt.cancelChildren$default($this$coroutineScope6.getCoroutineContext(), cancellationException3, 1, cancellationException3);
                        return failed4;
                    } catch (CdpTimeoutException e10) {
                        world2 = world4;
                        answered = answered3;
                        running = running3;
                        $this$coroutineScope = $this$coroutineScope3;
                        failed = new EvalJs.Failed("devtools_unavailable", "the page did not answer in time");
                        running.set(false);
                        w2 = (ReadScriptRunner.World) world2.element;
                        cancellationException2 = null;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = failed;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w2, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        failed2 = failed;
                        $this$coroutineScope5 = $this$coroutineScope;
                        JobKt.cancelChildren$default($this$coroutineScope5.getCoroutineContext(), cancellationException2, 1, cancellationException2);
                        return failed2;
                    } catch (Throwable th7) {
                        cdpConnectionClosedException = th7;
                        world = world4;
                        answered = answered3;
                        running = running3;
                        $this$coroutineScope = $this$coroutineScope3;
                        running.set(false);
                        w = (ReadScriptRunner.World) world.element;
                        cancellationException = null;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = cdpConnectionClosedException;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 6;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        th = cdpConnectionClosedException;
                        $this$coroutineScope2 = $this$coroutineScope;
                        JobKt.cancelChildren$default($this$coroutineScope2.getCoroutineContext(), cancellationException, 1, cancellationException);
                        throw th;
                    }
                case 2:
                    failed2 = (EvalJs.Failed) this.L$1;
                    $this$coroutineScope5 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    cancellationException2 = null;
                    JobKt.cancelChildren$default($this$coroutineScope5.getCoroutineContext(), cancellationException2, 1, cancellationException2);
                    return failed2;
                case 3:
                    failed4 = (EvalJs.Failed) this.L$1;
                    $this$coroutineScope6 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    cancellationException3 = null;
                    JobKt.cancelChildren$default($this$coroutineScope6.getCoroutineContext(), cancellationException3, 1, cancellationException3);
                    return failed4;
                case 4:
                    $result4 = $result;
                    world = (Ref.ObjectRef) this.L$3;
                    answered = (AtomicBoolean) this.L$2;
                    running = (AtomicBoolean) this.L$1;
                    CoroutineScope $this$coroutineScope9 = (CoroutineScope) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result4);
                        obj = $result4;
                        $this$coroutineScope = $this$coroutineScope9;
                        evalJs = (EvalJs) obj;
                        running.set(false);
                        w4 = (ReadScriptRunner.World) world.element;
                        cancellationException4 = null;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = evalJs;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 5;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w4, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        evalJs2 = evalJs;
                        $this$coroutineScope8 = $this$coroutineScope;
                        JobKt.cancelChildren$default($this$coroutineScope8.getCoroutineContext(), cancellationException4, 1, cancellationException4);
                        return evalJs2;
                    } catch (Throwable th8) {
                        $this$coroutineScope = $this$coroutineScope9;
                        cdpConnectionClosedException = th8;
                        running.set(false);
                        w = (ReadScriptRunner.World) world.element;
                        cancellationException = null;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = cdpConnectionClosedException;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 6;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(w, answered, this.this$0, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        th = cdpConnectionClosedException;
                        $this$coroutineScope2 = $this$coroutineScope;
                        JobKt.cancelChildren$default($this$coroutineScope2.getCoroutineContext(), cancellationException, 1, cancellationException);
                        throw th;
                    }
                case 5:
                    evalJs2 = (EvalJs) this.L$1;
                    $this$coroutineScope8 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    cancellationException4 = null;
                    JobKt.cancelChildren$default($this$coroutineScope8.getCoroutineContext(), cancellationException4, 1, cancellationException4);
                    return evalJs2;
                case 6:
                    th = (Throwable) this.L$1;
                    $this$coroutineScope2 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    cancellationException = null;
                    JobKt.cancelChildren$default($this$coroutineScope2.getCoroutineContext(), cancellationException, 1, cancellationException);
                    throw th;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th9) {
            cdpConnectionClosedException = th9;
            world = null;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$1", f = "ReadScriptRunner.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<EvalJs> $outcome;
        final /* synthetic */ AtomicBoolean $running;
        final /* synthetic */ Ref.ObjectRef<ReadScriptRunner.World> $world;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ReadScriptRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ReadScriptRunner readScriptRunner, Ref.ObjectRef<ReadScriptRunner.World> objectRef, CompletableDeferred<EvalJs> completableDeferred, AtomicBoolean atomicBoolean, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = readScriptRunner;
            this.$world = objectRef;
            this.$outcome = completableDeferred;
            this.$running = atomicBoolean;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.this$0, this.$world, this.$outcome, this.$running, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    SharedFlow<CdpEvent> events = this.this$0.getSession().getEvents();
                    final ReadScriptRunner readScriptRunner = this.this$0;
                    final Ref.ObjectRef<ReadScriptRunner.World> objectRef = this.$world;
                    final CompletableDeferred<EvalJs> completableDeferred = this.$outcome;
                    final AtomicBoolean atomicBoolean = this.$running;
                    this.label = 1;
                    if (events.collect(new FlowCollector() { // from class: com.mibot.core.cap.web.cdp.ReadScriptRunner.run.2.1.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((CdpEvent) value, (Continuation<? super Unit>) $completion);
                        }

                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                        public final Object emit(CdpEvent e, Continuation<? super Unit> continuation) {
                            ReadScriptRunner.World w;
                            String it;
                            JsonPrimitive contentOrNull;
                            if (Intrinsics.areEqual(e.getSessionId(), readScriptRunner.sessionId) && (w = (ReadScriptRunner.World) objectRef.element) != null) {
                                JsonObject p = e.getParams();
                                String method = e.getMethod();
                                switch (method.hashCode()) {
                                    case -1350344282:
                                        if (method.equals("Runtime.executionContextsCleared")) {
                                            readScriptRunner.gone(completableDeferred);
                                        }
                                        break;
                                    case -494332091:
                                        if (method.equals("Page.frameNavigated") && CdpCommandsKt.mainFrameNavigated(p, w.getFrameId())) {
                                            readScriptRunner.gone(completableDeferred);
                                        }
                                        break;
                                    case 47120636:
                                        if (method.equals("Network.requestWillBeSent") && atomicBoolean.get() && (it = ReadScriptProtocol.INSTANCE.requestViolation(p)) != null) {
                                            completableDeferred.complete(new EvalJs.Failed(ReadScriptRunner.BLOCKED_NETWORK, it));
                                        }
                                        break;
                                    case 355197908:
                                        if (method.equals("Page.frameRequestedNavigation") && atomicBoolean.get()) {
                                            Object obj = p.get("frameId");
                                            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                                            if (Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, w.getFrameId())) {
                                                BuildersKt.launch$default($this$launch, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(readScriptRunner, null), 3, (Object) null);
                                                CompletableDeferred<EvalJs> completableDeferred2 = completableDeferred;
                                                Object obj2 = p.get("url");
                                                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                                                contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                                                if (contentOrNull == null) {
                                                    contentOrNull = "";
                                                }
                                                completableDeferred2.complete(new EvalJs.Failed(ReadScriptRunner.BLOCKED_NAVIGATION, "the page tried to navigate to " + StringsKt.take(contentOrNull, 200) + " while the read script ran; it was stopped. Read scripts cannot navigate: use web_navigate or web_tap"));
                                            }
                                        }
                                        break;
                                    case 1628648876:
                                        if (method.equals("Runtime.executionContextDestroyed")) {
                                            Object obj3 = p.get("executionContextId");
                                            contentOrNull = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                            boolean z = false;
                                            if (contentOrNull != null) {
                                                Integer intOrNull = JsonElementKt.getIntOrNull(contentOrNull);
                                                int context = w.getContext();
                                                if (intOrNull != null && intOrNull.intValue() == context) {
                                                    z = true;
                                                }
                                            }
                                            if (z) {
                                                readScriptRunner.gone(completableDeferred);
                                            }
                                        }
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$1$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: ReadScriptRunner.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$1$1$2", f = "ReadScriptRunner.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
                        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            private /* synthetic */ Object L$0;
                            int label;
                            final /* synthetic */ ReadScriptRunner this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass2(ReadScriptRunner readScriptRunner, Continuation<? super AnonymousClass2> continuation) {
                                super(2, continuation);
                                this.this$0 = readScriptRunner;
                            }

                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                                anonymousClass2.L$0 = obj;
                                return anonymousClass2;
                            }

                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                            }

                            public final Object invokeSuspend(Object $result) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                try {
                                    switch (this.label) {
                                        case 0:
                                            ResultKt.throwOnFailure($result);
                                            ReadScriptRunner readScriptRunner = this.this$0;
                                            Result.Companion companion = Result.Companion;
                                            CdpSession session = readScriptRunner.getSession();
                                            JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                                            String str = readScriptRunner.sessionId;
                                            this.label = 1;
                                            Object objSend = session.send("Page.stopLoading", jsonObject, str, ReadScriptRunner.STEP_TIMEOUT_MS, this);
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
                                        Result.constructor-impl($result);
                                    } catch (Throwable th) {
                                        th = th;
                                        $result = $result;
                                        Result.Companion companion2 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }, (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$2", f = "ReadScriptRunner.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AtomicBoolean $answered;
        final /* synthetic */ JsonObject $args;
        final /* synthetic */ String $code;
        final /* synthetic */ CompletableDeferred<EvalJs> $outcome;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ ReadScriptRunner.World $w;
        int label;
        final /* synthetic */ ReadScriptRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ReadScriptRunner readScriptRunner, long j, CompletableDeferred<EvalJs> completableDeferred, AtomicBoolean atomicBoolean, ReadScriptRunner.World world, String str, JsonObject jsonObject, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = readScriptRunner;
            this.$timeoutMs = j;
            this.$outcome = completableDeferred;
            this.$answered = atomicBoolean;
            this.$w = world;
            this.$code = str;
            this.$args = jsonObject;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$timeoutMs, this.$outcome, this.$answered, this.$w, this.$code, this.$args, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws Throwable {
            Object $result2;
            Object $result3;
            EvalJs evalJsResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CdpSession session = this.this$0.getSession();
                        String str = this.$code;
                        JsonObject jsonObject = this.$args;
                        ReadScriptRunner.World world = this.$w;
                        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "expression", ReadScriptProtocol.INSTANCE.run(str, jsonObject, 20001));
                        JsonElementBuildersKt.put(builder$iv, "contextId", Boxing.boxInt(world.getContext()));
                        JsonElementBuildersKt.put(builder$iv, "awaitPromise", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(builder$iv, "returnByValue", Boxing.boxBoolean(true));
                        Unit unit = Unit.INSTANCE;
                        this.label = 1;
                        Object objSend = session.send("Runtime.evaluate", builder$iv.build(), this.this$0.sessionId, ReadScriptRunner.STEP_TIMEOUT_MS + this.$timeoutMs, (Continuation) this);
                        if (objSend == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        $result3 = objSend;
                        break;
                        break;
                    case 1:
                        $result3 = $result;
                        ResultKt.throwOnFailure($result3);
                        $result2 = $result3;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    JsonObject r = (JsonObject) $result3;
                    this.$answered.set(true);
                    Object obj = r.get("exceptionDetails");
                    JsonObject details = obj instanceof JsonObject ? (JsonObject) obj : null;
                    CompletableDeferred<EvalJs> completableDeferred = this.$outcome;
                    if (details != null) {
                        evalJsResult = (EvalJs) new EvalJs.Failed("script_error", this.this$0.exceptionText(details));
                    } else {
                        ReadScriptProtocol readScriptProtocol = ReadScriptProtocol.INSTANCE;
                        Object obj2 = r.get("result");
                        JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                        JsonElement jsonElement = jsonObject2 != null ? (JsonElement) jsonObject2.get("value") : null;
                        evalJsResult = readScriptProtocol.result(jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null, this.$w.getFresh());
                    }
                    completableDeferred.complete(evalJsResult);
                    return Unit.INSTANCE;
                } catch (CdpConnectionClosedException e) {
                    e = e;
                    this.$outcome.completeExceptionally(e);
                    return Unit.INSTANCE;
                } catch (CdpException e2) {
                    e = e2;
                    if (ReadScriptRunner.Companion.getCONTEXT_GONE().containsMatchIn(e.getErrorMessage())) {
                        this.this$0.gone(this.$outcome);
                    } else {
                        Boxing.boxBoolean(this.$outcome.complete(new EvalJs.Failed("script_error", e.getErrorMessage())));
                    }
                    return Unit.INSTANCE;
                } catch (CdpTimeoutException e3) {
                    this.$outcome.complete(new EvalJs.Failed(ReadScriptRunner.TIMEOUT, "the script did not finish within " + this.$timeoutMs + " ms"));
                    return Unit.INSTANCE;
                }
            } catch (CdpConnectionClosedException e4) {
                e = e4;
            } catch (CdpException e5) {
                e = e5;
            } catch (CdpTimeoutException e6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$3", f = "ReadScriptRunner.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<EvalJs> $outcome;
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(long j, CompletableDeferred<EvalJs> completableDeferred, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
            this.$outcome = completableDeferred;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$timeoutMs, this.$outcome, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(this.$timeoutMs, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.$outcome.complete(new EvalJs.Failed(ReadScriptRunner.TIMEOUT, "the script did not finish within " + this.$timeoutMs + " ms"));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner$run$2$1$4", f = "ReadScriptRunner.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AtomicBoolean $answered;
        final /* synthetic */ ReadScriptRunner.World $w;
        int label;
        final /* synthetic */ ReadScriptRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(ReadScriptRunner.World world, AtomicBoolean atomicBoolean, ReadScriptRunner readScriptRunner, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$w = world;
            this.$answered = atomicBoolean;
            this.this$0 = readScriptRunner;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$w, this.$answered, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.$w != null && !this.$answered.get()) {
                        Integer num = this.this$0.context;
                        int context = this.$w.getContext();
                        if (num != null && num.intValue() == context) {
                            this.label = 1;
                            if (this.this$0.stop(this.$w.getContext(), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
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
}
