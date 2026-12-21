package com.mibot.core.cap.web.cdp;

import com.mibot.core.cap.web.EvalJs;
import com.mibot.core.cap.web.ReadScriptProtocol;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ReadScriptRunner.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u001bH\u0002J\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020 H\u0082@¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001eJ\u0010\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0014H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006'"}, d2 = {"Lcom/mibot/core/cap/web/cdp/ReadScriptRunner;", "", "session", "Lcom/mibot/core/cap/web/cdp/CdpSession;", "sessionId", "", "<init>", "(Lcom/mibot/core/cap/web/cdp/CdpSession;Ljava/lang/String;)V", "getSession", "()Lcom/mibot/core/cap/web/cdp/CdpSession;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "worldName", "context", "", "Ljava/lang/Integer;", "run", "Lcom/mibot/core/cap/web/EvalJs;", "code", "args", "Lkotlinx/serialization/json/JsonObject;", "timeoutMs", "", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gone", "", "outcome", "Lkotlinx/coroutines/CompletableDeferred;", "stop", "ctx", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureWorld", "Lcom/mibot/core/cap/web/cdp/ReadScriptRunner$World;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probe", "exceptionText", "details", "World", "Companion", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadScriptRunner {

    @Deprecated
    public static final String BLOCKED_NAVIGATION = "blocked_navigation";

    @Deprecated
    public static final String BLOCKED_NETWORK = "blocked_network";

    @Deprecated
    public static final String NAVIGATED = "navigated";

    @Deprecated
    public static final long STEP_TIMEOUT_MS = 3000;

    @Deprecated
    public static final String TIMEOUT = "timeout";
    private volatile Integer context;
    private final Mutex lock;
    private final CdpSession session;
    private final String sessionId;
    private final String worldName;
    private static final Companion Companion = new Companion(null);
    private static final Regex CONTEXT_GONE = new Regex("context|destroyed|Inspected target navigated", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.ReadScriptRunner$ensureWorld$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner", f = "ReadScriptRunner.kt", i = {0, 1, 2, 3, 3, 3, 4, 4, 5, 5, 5, 6, 6, 6}, l = {141, 142, 143, 146, 148, 154, 158}, m = "ensureWorld", n = {"this", "this", "this", "this", "frameId", "c", "this", "frameId", "this", "frameId", "ctx", "this", "frameId", "ctx"}, s = {"L$0", "L$0", "L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadScriptRunner.this.ensureWorld((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.ReadScriptRunner$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner", f = "ReadScriptRunner.kt", i = {}, l = {165}, m = "probe", n = {}, s = {})
    static final class C00141 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00141(Continuation<? super C00141> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadScriptRunner.this.probe(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.ReadScriptRunner$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner", f = "ReadScriptRunner.kt", i = {0, 0, 0, 0, 0, 1}, l = {195, 43}, m = "run", n = {"this", "code", "args", "$this$withLock_u24default$iv", "timeoutMs", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0"})
    static final class C00151 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00151(Continuation<? super C00151> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadScriptRunner.this.run(null, null, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.cdp.ReadScriptRunner$stop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.cdp.ReadScriptRunner", f = "ReadScriptRunner.kt", i = {0}, l = {127, 134}, m = "stop", n = {"this"}, s = {"L$0"})
    static final class C00161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00161(Continuation<? super C00161> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadScriptRunner.this.stop(0, (Continuation) this);
        }
    }

    public ReadScriptRunner(CdpSession session, String sessionId) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
        this.sessionId = sessionId;
        this.lock = MutexKt.Mutex$default(false, 1, (Object) null);
        this.worldName = "mika-read-" + UUID.randomUUID();
    }

    public /* synthetic */ ReadScriptRunner(CdpSession cdpSession, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, (i & 2) != 0 ? null : str);
    }

    public final CdpSession getSession() {
        return this.session;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/cap/web/cdp/ReadScriptRunner$World;", "", "frameId", "", "context", "", "origin", "fresh", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getFrameId", "()Ljava/lang/String;", "getContext", "()I", "getOrigin", "getFresh", "()Z", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class World {
        private final int context;
        private final String frameId;
        private final boolean fresh;
        private final String origin;

        public World(String frameId, int context, String origin, boolean fresh) {
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            this.frameId = frameId;
            this.context = context;
            this.origin = origin;
            this.fresh = fresh;
        }

        public final int getContext() {
            return this.context;
        }

        public final String getFrameId() {
            return this.frameId;
        }

        public final boolean getFresh() {
            return this.fresh;
        }

        public final String getOrigin() {
            return this.origin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object run(String code, JsonObject args, long timeoutMs, Continuation<? super EvalJs> continuation) throws Throwable {
        C00151 c00151;
        long timeoutMs2;
        Object owner$iv;
        JsonObject args2;
        String code2;
        ReadScriptRunner readScriptRunner;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        Object owner$iv2;
        Mutex $this$withLock_u24default$iv3;
        Object owner$iv3;
        if (continuation instanceof C00151) {
            c00151 = (C00151) continuation;
            if ((c00151.label & Integer.MIN_VALUE) != 0) {
                c00151.label -= Integer.MIN_VALUE;
            } else {
                c00151 = new C00151(continuation);
            }
        } else {
            c00151 = new C00151(continuation);
        }
        C00151 c00152 = c00151;
        Object $result = c00152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00152.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex $this$withLock_u24default$iv4 = this.lock;
                c00152.L$0 = this;
                c00152.L$1 = code;
                c00152.L$2 = args;
                c00152.L$3 = $this$withLock_u24default$iv4;
                c00152.J$0 = timeoutMs;
                c00152.label = 1;
                if ($this$withLock_u24default$iv4.lock((Object) null, c00152) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timeoutMs2 = timeoutMs;
                owner$iv = null;
                args2 = args;
                code2 = code;
                readScriptRunner = this;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                try {
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    try {
                        ReadScriptRunner$run$2$1 readScriptRunner$run$2$1 = new ReadScriptRunner$run$2$1(readScriptRunner, timeoutMs2, code2, args2, null);
                        c00152.L$0 = $this$withLock_u24default$iv3;
                        c00152.L$1 = null;
                        c00152.L$2 = null;
                        c00152.L$3 = null;
                        c00152.label = 2;
                        owner$iv3 = CoroutineScopeKt.coroutineScope(readScriptRunner$run$2$1, c00152);
                        if (owner$iv3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                        try {
                            EvalJs evalJs = (EvalJs) owner$iv3;
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return evalJs;
                        } catch (Throwable th) {
                            th = th;
                            owner$iv2 = owner$iv;
                            $this$withLock_u24default$iv2.unlock(owner$iv2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    owner$iv2 = owner$iv;
                }
                break;
            case 1:
                long timeoutMs3 = c00152.J$0;
                Mutex $this$withLock_u24default$iv5 = (Mutex) c00152.L$3;
                JsonObject args3 = (JsonObject) c00152.L$2;
                String code3 = (String) c00152.L$1;
                ReadScriptRunner readScriptRunner2 = (ReadScriptRunner) c00152.L$0;
                ResultKt.throwOnFailure($result);
                timeoutMs2 = timeoutMs3;
                owner$iv = null;
                args2 = args3;
                code2 = code3;
                readScriptRunner = readScriptRunner2;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv5;
                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                ReadScriptRunner$run$2$1 readScriptRunner$run$2$2 = new ReadScriptRunner$run$2$1(readScriptRunner, timeoutMs2, code2, args2, null);
                c00152.L$0 = $this$withLock_u24default$iv3;
                c00152.L$1 = null;
                c00152.L$2 = null;
                c00152.L$3 = null;
                c00152.label = 2;
                owner$iv3 = CoroutineScopeKt.coroutineScope(readScriptRunner$run$2$2, c00152);
                if (owner$iv3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                EvalJs evalJs2 = (EvalJs) owner$iv3;
                $this$withLock_u24default$iv2.unlock(owner$iv);
                return evalJs2;
            case 2:
                owner$iv2 = null;
                $this$withLock_u24default$iv2 = (Mutex) c00152.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    owner$iv = null;
                    owner$iv3 = $result;
                    EvalJs evalJs3 = (EvalJs) owner$iv3;
                    $this$withLock_u24default$iv2.unlock(owner$iv);
                    return evalJs3;
                } catch (Throwable th4) {
                    th = th4;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gone(CompletableDeferred<EvalJs> outcome) {
        this.context = null;
        outcome.complete(new EvalJs.Failed(NAVIGATED, "the page loaded a new document while the script ran, so the script stopped and its state is gone; read the new page"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x0089 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #3 {all -> 0x0034, blocks: (B:13:0x002e, B:42:0x00ae, B:38:0x0089), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object stop(int ctx, Continuation<? super Unit> continuation) {
        C00161 c00161;
        ReadScriptRunner readScriptRunner;
        boolean answeredStop;
        Object objSend;
        if (continuation instanceof C00161) {
            c00161 = (C00161) continuation;
            if ((c00161.label & Integer.MIN_VALUE) != 0) {
                c00161.label -= Integer.MIN_VALUE;
            } else {
                c00161 = new C00161(continuation);
            }
        } else {
            c00161 = new C00161(continuation);
        }
        Object $result = c00161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        try {
            switch (c00161.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    try {
                        CdpSession cdpSession = this.session;
                        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "expression", "globalThis.__mikaReadStop && globalThis.__mikaReadStop()");
                        JsonElementBuildersKt.put(builder$iv, "contextId", Boxing.boxInt(ctx));
                        Unit unit = Unit.INSTANCE;
                        JsonObject jsonObjectBuild = builder$iv.build();
                        String str = this.sessionId;
                        c00161.L$0 = this;
                        c00161.label = 1;
                        if (cdpSession.send("Runtime.evaluate", jsonObjectBuild, str, STEP_TIMEOUT_MS, c00161) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        readScriptRunner = this;
                        answeredStop = z;
                        if (!answeredStop) {
                            Result.Companion companion = Result.Companion;
                            ReadScriptRunner $this$stop_u24lambda_u242 = readScriptRunner;
                            CdpSession cdpSession2 = $this$stop_u24lambda_u242.session;
                            JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                            String str2 = $this$stop_u24lambda_u242.sessionId;
                            c00161.L$0 = null;
                            c00161.label = 2;
                            objSend = cdpSession2.send("Runtime.terminateExecution", jsonObject, str2, STEP_TIMEOUT_MS, c00161);
                            if (objSend == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Result.constructor-impl((JsonObject) objSend);
                            break;
                        }
                        return Unit.INSTANCE;
                    } catch (CdpTimeoutException e) {
                        readScriptRunner = this;
                        z = false;
                    } catch (Exception e2) {
                        readScriptRunner = this;
                    }
                    break;
                case 1:
                    readScriptRunner = (ReadScriptRunner) c00161.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        break;
                    } catch (CdpTimeoutException e3) {
                        z = false;
                    } catch (Exception e4) {
                    }
                    answeredStop = z;
                    if (!answeredStop) {
                        Result.Companion companion2 = Result.Companion;
                        ReadScriptRunner $this$stop_u24lambda_u243 = readScriptRunner;
                        CdpSession cdpSession3 = $this$stop_u24lambda_u243.session;
                        JsonObject jsonObject2 = new JsonObject(MapsKt.emptyMap());
                        String str3 = $this$stop_u24lambda_u243.sessionId;
                        c00161.L$0 = null;
                        c00161.label = 2;
                        objSend = cdpSession3.send("Runtime.terminateExecution", jsonObject2, str3, STEP_TIMEOUT_MS, c00161);
                        if (objSend == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Result.constructor-impl((JsonObject) objSend);
                        break;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    objSend = $result;
                    Result.constructor-impl((JsonObject) objSend);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:31:0x0103  */
    /* JADX WARN: Code duplicated, block: B:50:0x0154  */
    /* JADX WARN: Code duplicated, block: B:52:0x015c  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x0219  */
    /* JADX WARN: Code duplicated, block: B:70:0x021d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0220  */
    /* JADX WARN: Code duplicated, block: B:74:0x022f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0234  */
    /* JADX WARN: Code duplicated, block: B:79:0x0240  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0253  */
    public final Object ensureWorld(Continuation<? super World> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ReadScriptRunner readScriptRunner;
        CdpSession cdpSession;
        JsonObject jsonObject;
        String str;
        Object objSend;
        ReadScriptRunner readScriptRunner2;
        JsonElement jsonElement;
        JsonObject jsonObject2;
        JsonElement jsonElement2;
        JsonObject jsonObject3;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitive;
        String content;
        String frameId;
        String frameId2;
        ReadScriptRunner readScriptRunner3;
        int c;
        Object objProbe;
        ReadScriptRunner readScriptRunner4;
        Object objSend2;
        String origin;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitive2;
        Integer intOrNull;
        int ctx;
        Object objSend3;
        ReadScriptRunner readScriptRunner5;
        String frameId3;
        Object obj;
        JsonObject jsonObject4;
        Object objProbe2;
        String origin2;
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
                readScriptRunner = this;
                CdpSession cdpSession2 = readScriptRunner.session;
                JsonObject jsonObject5 = new JsonObject(MapsKt.emptyMap());
                String str2 = readScriptRunner.sessionId;
                anonymousClass1.L$0 = readScriptRunner;
                anonymousClass1.label = 1;
                if (cdpSession2.send("Page.enable", jsonObject5, str2, STEP_TIMEOUT_MS, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cdpSession = readScriptRunner.session;
                jsonObject = new JsonObject(MapsKt.emptyMap());
                str = readScriptRunner.sessionId;
                anonymousClass1.L$0 = readScriptRunner;
                anonymousClass1.label = 2;
                if (cdpSession.send("Network.enable", jsonObject, str, STEP_TIMEOUT_MS, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                CdpSession cdpSession3 = readScriptRunner.session;
                JsonObject jsonObject6 = new JsonObject(MapsKt.emptyMap());
                String str3 = readScriptRunner.sessionId;
                anonymousClass1.L$0 = readScriptRunner;
                anonymousClass1.label = 3;
                objSend = cdpSession3.send("Page.getFrameTree", jsonObject6, str3, STEP_TIMEOUT_MS, anonymousClass1);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                readScriptRunner2 = readScriptRunner;
                jsonElement = (JsonElement) ((JsonObject) objSend).get("frameTree");
                if (jsonElement != null || (jsonObject2 = JsonElementKt.getJsonObject(jsonElement)) == null || (jsonElement2 = (JsonElement) jsonObject2.get("frame")) == null || (jsonObject3 = JsonElementKt.getJsonObject(jsonElement2)) == null || (jsonElement3 = (JsonElement) jsonObject3.get("id")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (content = jsonPrimitive.getContent()) == null) {
                    throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
                }
                frameId = content;
                Integer num = readScriptRunner2.context;
                if (num != null) {
                    c = num.intValue();
                    anonymousClass1.L$0 = readScriptRunner2;
                    anonymousClass1.L$1 = frameId;
                    anonymousClass1.I$0 = c;
                    anonymousClass1.label = 4;
                    objProbe = readScriptRunner2.probe(c, anonymousClass1);
                    if (objProbe == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    origin = (String) objProbe;
                    if (origin != null) {
                        return new World(frameId, c, origin, false);
                    }
                    frameId2 = frameId;
                    readScriptRunner3 = readScriptRunner2;
                } else {
                    frameId2 = frameId;
                    readScriptRunner3 = readScriptRunner2;
                }
                readScriptRunner3.context = null;
                CdpSession cdpSession4 = readScriptRunner3.session;
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "frameId", frameId2);
                JsonElementBuildersKt.put(builder$iv, "worldName", readScriptRunner3.worldName);
                JsonElementBuildersKt.put(builder$iv, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                String str4 = readScriptRunner3.sessionId;
                anonymousClass1.L$0 = readScriptRunner3;
                anonymousClass1.L$1 = frameId2;
                anonymousClass1.label = 5;
                readScriptRunner4 = readScriptRunner3;
                objSend2 = cdpSession4.send("Page.createIsolatedWorld", jsonObjectBuild, str4, STEP_TIMEOUT_MS, anonymousClass1);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonElement4 = (JsonElement) ((JsonObject) objSend2).get("executionContextId");
                if (jsonElement4 != null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) {
                    throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
                }
                ctx = intOrNull.intValue();
                CdpSession cdpSession5 = readScriptRunner4.session;
                JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv2, "expression", ReadScriptProtocol.INSTANCE.getPRELUDE());
                JsonElementBuildersKt.put(builder$iv2, "contextId", Boxing.boxInt(ctx));
                JsonElementBuildersKt.put(builder$iv2, "returnByValue", Boxing.boxBoolean(true));
                Unit unit2 = Unit.INSTANCE;
                JsonObject jsonObjectBuild2 = builder$iv2.build();
                String str5 = readScriptRunner4.sessionId;
                anonymousClass1.L$0 = readScriptRunner4;
                anonymousClass1.L$1 = frameId2;
                anonymousClass1.I$0 = ctx;
                anonymousClass1.label = 6;
                objSend3 = cdpSession5.send("Runtime.evaluate", jsonObjectBuild2, str5, STEP_TIMEOUT_MS, anonymousClass1);
                if (objSend3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                readScriptRunner5 = readScriptRunner4;
                frameId3 = frameId2;
                JsonObject r = (JsonObject) objSend3;
                obj = r.get("exceptionDetails");
                if (obj instanceof JsonObject) {
                    jsonObject4 = (JsonObject) obj;
                } else {
                    jsonObject4 = null;
                }
                if (jsonObject4 == null) {
                    JsonObject it = jsonObject4;
                    throw new CdpException(0, readScriptRunner5.exceptionText(it), "Runtime.evaluate", null, 8, null);
                }
                anonymousClass1.L$0 = readScriptRunner5;
                anonymousClass1.L$1 = frameId3;
                anonymousClass1.I$0 = ctx;
                anonymousClass1.label = 7;
                objProbe2 = readScriptRunner5.probe(ctx, anonymousClass1);
                if (objProbe2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                origin2 = (String) objProbe2;
                if (origin2 == null) {
                    throw new CdpException(0, "the read world did not start", "Runtime.evaluate", null, 8, null);
                }
                readScriptRunner5.context = Boxing.boxInt(ctx);
                return new World(frameId3, ctx, origin2, true);
            case 1:
                ReadScriptRunner readScriptRunner6 = (ReadScriptRunner) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                readScriptRunner = readScriptRunner6;
                cdpSession = readScriptRunner.session;
                jsonObject = new JsonObject(MapsKt.emptyMap());
                str = readScriptRunner.sessionId;
                anonymousClass1.L$0 = readScriptRunner;
                anonymousClass1.label = 2;
                if (cdpSession.send("Network.enable", jsonObject, str, STEP_TIMEOUT_MS, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                CdpSession cdpSession6 = readScriptRunner.session;
                JsonObject jsonObject7 = new JsonObject(MapsKt.emptyMap());
                String str6 = readScriptRunner.sessionId;
                anonymousClass1.L$0 = readScriptRunner;
                anonymousClass1.label = 3;
                objSend = cdpSession6.send("Page.getFrameTree", jsonObject7, str6, STEP_TIMEOUT_MS, anonymousClass1);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                readScriptRunner2 = readScriptRunner;
                jsonElement = (JsonElement) ((JsonObject) objSend).get("frameTree");
                if (jsonElement != null) {
                    break;
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
            case 2:
                ReadScriptRunner readScriptRunner7 = (ReadScriptRunner) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                readScriptRunner = readScriptRunner7;
                CdpSession cdpSession7 = readScriptRunner.session;
                JsonObject jsonObject8 = new JsonObject(MapsKt.emptyMap());
                String str7 = readScriptRunner.sessionId;
                anonymousClass1.L$0 = readScriptRunner;
                anonymousClass1.label = 3;
                objSend = cdpSession7.send("Page.getFrameTree", jsonObject8, str7, STEP_TIMEOUT_MS, anonymousClass1);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                readScriptRunner2 = readScriptRunner;
                jsonElement = (JsonElement) ((JsonObject) objSend).get("frameTree");
                if (jsonElement != null) {
                    break;
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
            case 3:
                ReadScriptRunner readScriptRunner8 = (ReadScriptRunner) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                readScriptRunner2 = readScriptRunner8;
                objSend = $result;
                jsonElement = (JsonElement) ((JsonObject) objSend).get("frameTree");
                if (jsonElement != null) {
                    break;
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
            case 4:
                c = anonymousClass1.I$0;
                frameId = (String) anonymousClass1.L$1;
                readScriptRunner2 = (ReadScriptRunner) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objProbe = $result;
                origin = (String) objProbe;
                if (origin != null) {
                    return new World(frameId, c, origin, false);
                }
                frameId2 = frameId;
                readScriptRunner3 = readScriptRunner2;
                readScriptRunner3.context = null;
                CdpSession cdpSession8 = readScriptRunner3.session;
                JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv3, "frameId", frameId2);
                JsonElementBuildersKt.put(builder$iv3, "worldName", readScriptRunner3.worldName);
                JsonElementBuildersKt.put(builder$iv3, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit3 = Unit.INSTANCE;
                JsonObject jsonObjectBuild3 = builder$iv3.build();
                String str8 = readScriptRunner3.sessionId;
                anonymousClass1.L$0 = readScriptRunner3;
                anonymousClass1.L$1 = frameId2;
                anonymousClass1.label = 5;
                readScriptRunner4 = readScriptRunner3;
                objSend2 = cdpSession8.send("Page.createIsolatedWorld", jsonObjectBuild3, str8, STEP_TIMEOUT_MS, anonymousClass1);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonElement4 = (JsonElement) ((JsonObject) objSend2).get("executionContextId");
                if (jsonElement4 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
            case 5:
                String frameId4 = (String) anonymousClass1.L$1;
                ReadScriptRunner readScriptRunner9 = (ReadScriptRunner) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                frameId2 = frameId4;
                readScriptRunner4 = readScriptRunner9;
                objSend2 = $result;
                jsonElement4 = (JsonElement) ((JsonObject) objSend2).get("executionContextId");
                if (jsonElement4 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
            case 6:
                int ctx2 = anonymousClass1.I$0;
                frameId3 = (String) anonymousClass1.L$1;
                readScriptRunner5 = (ReadScriptRunner) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ctx = ctx2;
                objSend3 = $result;
                JsonObject r2 = (JsonObject) objSend3;
                obj = r2.get("exceptionDetails");
                if (obj instanceof JsonObject) {
                    jsonObject4 = (JsonObject) obj;
                } else {
                    jsonObject4 = null;
                }
                if (jsonObject4 == null) {
                    JsonObject it2 = jsonObject4;
                    throw new CdpException(0, readScriptRunner5.exceptionText(it2), "Runtime.evaluate", null, 8, null);
                }
                anonymousClass1.L$0 = readScriptRunner5;
                anonymousClass1.L$1 = frameId3;
                anonymousClass1.I$0 = ctx;
                anonymousClass1.label = 7;
                objProbe2 = readScriptRunner5.probe(ctx, anonymousClass1);
                if (objProbe2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                origin2 = (String) objProbe2;
                if (origin2 == null) {
                    throw new CdpException(0, "the read world did not start", "Runtime.evaluate", null, 8, null);
                }
                readScriptRunner5.context = Boxing.boxInt(ctx);
                return new World(frameId3, ctx, origin2, true);
            case 7:
                int ctx3 = anonymousClass1.I$0;
                frameId3 = (String) anonymousClass1.L$1;
                readScriptRunner5 = (ReadScriptRunner) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ctx = ctx3;
                objProbe2 = $result;
                origin2 = (String) objProbe2;
                if (origin2 == null) {
                    throw new CdpException(0, "the read world did not start", "Runtime.evaluate", null, 8, null);
                }
                readScriptRunner5.context = Boxing.boxInt(ctx);
                return new World(frameId3, ctx, origin2, true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object probe(int ctx, Continuation<? super String> continuation) throws Throwable {
        C00141 c00141;
        Object objSend;
        if (continuation instanceof C00141) {
            c00141 = (C00141) continuation;
            if ((c00141.label & Integer.MIN_VALUE) != 0) {
                c00141.label -= Integer.MIN_VALUE;
            } else {
                c00141 = new C00141(continuation);
            }
        } else {
            c00141 = new C00141(continuation);
        }
        C00141 c00142 = c00141;
        Object $result = c00142.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00142.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CdpSession cdpSession = this.session;
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "expression", "typeof globalThis.__mikaReadRun === 'function' ? String(location.origin) : null");
                    JsonElementBuildersKt.put(builder$iv, "contextId", Boxing.boxInt(ctx));
                    JsonElementBuildersKt.put(builder$iv, "returnByValue", Boxing.boxBoolean(true));
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = builder$iv.build();
                    String str = this.sessionId;
                    c00142.label = 1;
                    objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuild, str, STEP_TIMEOUT_MS, c00142);
                    if (objSend == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objSend = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            JsonObject r = (JsonObject) objSend;
            Object obj = r.get("result");
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("value") : null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive != null) {
                JsonPrimitive it = jsonPrimitive;
                if (!it.isString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    return jsonPrimitive.getContent();
                }
            }
            return null;
        } catch (CdpException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String exceptionText(JsonObject details) {
        Sequence sequenceLineSequence;
        String it;
        Object obj = details.get("exception");
        JsonObject exception = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = exception != null ? (JsonElement) exception.get("description") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        String description = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        Object obj2 = details.get("text");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String text = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        if (description != null && (sequenceLineSequence = StringsKt.lineSequence(description)) != null && (it = (String) SequencesKt.firstOrNull(sequenceLineSequence)) != null) {
            String str = StringsKt.isBlank(it) ? null : it;
            if (str != null) {
                return str;
            }
        }
        return text == null ? "script failed" : text;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/cap/web/cdp/ReadScriptRunner$Companion;", "", "<init>", "()V", "STEP_TIMEOUT_MS", "", "TIMEOUT", "", "NAVIGATED", "BLOCKED_NETWORK", "BLOCKED_NAVIGATION", "CONTEXT_GONE", "Lkotlin/text/Regex;", "getCONTEXT_GONE", "()Lkotlin/text/Regex;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getCONTEXT_GONE() {
            return ReadScriptRunner.CONTEXT_GONE;
        }
    }
}
