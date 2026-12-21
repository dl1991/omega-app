package com.mibot.cap.web.cdp;

import com.mibot.core.cap.web.PageScriptProtocol;
import com.mibot.core.cap.web.ScriptBridge;
import com.mibot.core.cap.web.ScriptCall;
import com.mibot.core.cap.web.ScriptRun;
import com.mibot.core.cap.web.cdp.CdpCommandsKt;
import com.mibot.core.cap.web.cdp.CdpEvent;
import com.mibot.core.cap.web.cdp.CdpException;
import com.mibot.core.cap.web.cdp.CdpSession;
import com.mibot.core.cap.web.cdp.CdpTimeoutException;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PageScriptRunner.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002()B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012 \b\u0002\u0010\u0006\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u0004\u0018\u00010\u0005*\u00020\u00162\u0006\u0010$\u001a\u00020\u0005H\u0002J\u001b\u0010%\u001a\u0004\u0018\u00010\u0018*\u00020\u00162\u0006\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010&J\f\u0010'\u001a\u00020\u0005*\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0006\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006*"}, d2 = {"Lcom/mibot/cap/web/cdp/PageScriptRunner;", "", "session", "Lcom/mibot/core/cap/web/cdp/CdpSession;", "sessionId", "", "preflight", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/mibot/core/cap/web/ScriptRun$Failed;", "<init>", "(Lcom/mibot/core/cap/web/cdp/CdpSession;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "run", "Lcom/mibot/core/cap/web/ScriptRun;", "code", "timeoutMs", "", "bridge", "Lcom/mibot/core/cap/web/ScriptBridge;", "(Ljava/lang/String;JLcom/mibot/core/cap/web/ScriptBridge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPage", "Lkotlinx/serialization/json/JsonObject;", "ctx", "", "spec", "(ILkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUp", "Lcom/mibot/cap/web/cdp/PageScriptRunner$Worlds;", "world", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "install", "", "source", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "str", "k", "int", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "requestUrl", "Worlds", "Companion", "app_githubDebug"}, k = VoiceCorrectionDb.SCHEMA_VERSION, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class PageScriptRunner {

    @Deprecated
    public static final String BLOCKED_NAVIGATION = "blocked_navigation";

    @Deprecated
    public static final String BLOCKED_NETWORK = "blocked_network";

    @Deprecated
    public static final int READ_RESULT_MAX_CHARS = 200000;

    @Deprecated
    public static final long STEP_TIMEOUT_MS = 3000;

    @Deprecated
    public static final long TICK_MS = 100;
    private final Function1<Continuation<? super ScriptRun.Failed>, Object> preflight;
    private final CdpSession session;
    private final String sessionId;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex CONTEXT_GONE = new Regex("context|destroyed|Inspected target navigated", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$install$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner", f = "PageScriptRunner.kt", i = {}, l = {240}, m = "install", n = {}, s = {})
    static final class C00171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00171(Continuation<? super C00171> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScriptRunner.this.install(0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$readPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner", f = "PageScriptRunner.kt", i = {}, l = {200}, m = "readPage", n = {}, s = {})
    static final class C00181 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00181(Continuation<? super C00181> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScriptRunner.this.readPage(0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$setUp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner", f = "PageScriptRunner.kt", i = {0, 0, VoiceCorrectionDb.SCHEMA_VERSION, VoiceCorrectionDb.SCHEMA_VERSION, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 6, 6, 6}, l = {217, 218, 219, 222, 228, 229, 234}, m = "setUp", n = {"this", "world", "this", "world", "this", "world", "this", "world", "frameId", "this", "world", "frameId", "ctx", "this", "frameId", "ctx", "frameId", "ctx", "readerCtx"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "I$0", "I$1"})
    static final class C00191 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00191(Continuation<? super C00191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScriptRunner.this.setUp(null, (Continuation) this);
        }
    }

    public PageScriptRunner(CdpSession session, String sessionId, Function1<? super Continuation<? super ScriptRun.Failed>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(function1, "preflight");
        this.session = session;
        this.sessionId = sessionId;
        this.preflight = function1;
    }

    public /* synthetic */ PageScriptRunner(CdpSession cdpSession, String str, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, (i & 2) != 0 ? null : str, (i & 4) != 0 ? new AnonymousClass1(null) : anonymousClass1);
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0001\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner$1", f = "PageScriptRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        public final Object invoke(Continuation continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return null;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/web/ScriptRun;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner$run$2", f = "PageScriptRunner.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, VoiceCorrectionDb.SCHEMA_VERSION, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 6}, l = {90, 178, 178, 174, 266, 178, 178}, m = "invokeSuspend", n = {"$this$coroutineScope", "outcome", "calls", "busy", "context", "gone", "mainFrame", "reader", "$this$coroutineScope", "$this$coroutineScope", "$this$coroutineScope", "busy", "context", "gone", "$this$coroutineScope", "context", "gone", "result", "$this$withLock_u24default$iv", "$this$coroutineScope", "$this$coroutineScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScriptRun>, Object> {
        final /* synthetic */ ScriptBridge $bridge;
        final /* synthetic */ String $code;
        final /* synthetic */ long $timeoutMs;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ScriptBridge scriptBridge, String str, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bridge = scriptBridge;
            this.$code = str;
            this.$timeoutMs = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = PageScriptRunner.this.new AnonymousClass2(this.$bridge, this.$code, this.$timeoutMs, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScriptRun> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x03e1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:101:0x03e2  */
        /* JADX WARN: Code duplicated, block: B:43:0x025b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x025c  */
        /* JADX WARN: Code duplicated, block: B:47:0x027d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:48:0x027e  */
        /* JADX WARN: Code duplicated, block: B:54:0x02b2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:55:0x02b3  */
        /* JADX WARN: Code duplicated, block: B:83:0x0347 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:84:0x0348  */
        /* JADX WARN: Code duplicated, block: B:92:0x03a7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:93:0x03a8  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 6, insn: 0x03b6: MOVE (r0 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:97:0x03b4 */
        /* JADX WARN: Type inference failed for: r13v0 */
        /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r13v11 */
        /* JADX WARN: Type inference failed for: r13v13 */
        /* JADX WARN: Type inference failed for: r13v17 */
        /* JADX WARN: Type inference failed for: r13v18 */
        /* JADX WARN: Type inference failed for: r13v19 */
        /* JADX WARN: Type inference failed for: r13v20 */
        /* JADX WARN: Type inference failed for: r13v21 */
        /* JADX WARN: Type inference failed for: r13v22 */
        /* JADX WARN: Type inference failed for: r13v6 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4, types: [kotlinx.coroutines.CoroutineScope] */
        /* JADX WARN: Type inference failed for: r3v46 */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r13;
            Throwable th;
            AtomicInteger atomicInteger;
            AtomicBoolean atomicBoolean;
            CancellationException cancellationException;
            Throwable th2;
            ?? r3;
            Object obj2;
            AtomicInteger atomicInteger2;
            CompletableDeferred completableDeferred;
            CoroutineScope coroutineScope;
            CoroutineScope coroutineScope2;
            Mutex mutex;
            AtomicInteger atomicInteger3;
            CoroutineScope coroutineScope3;
            AtomicBoolean atomicBoolean2;
            Channel channel;
            Object obj3;
            AtomicReference atomicReference;
            ScriptRun.Failed failed;
            CancellationException cancellationException2;
            ScriptRun.Failed failed2;
            ScriptRun.Failed failed3;
            CancellationException cancellationException3;
            ScriptRun.Failed failed4;
            AtomicBoolean atomicBoolean3;
            AtomicInteger atomicInteger4;
            CoroutineScope coroutineScope4;
            AtomicBoolean atomicBoolean4;
            CoroutineScope coroutineScope5;
            Object objAwait;
            CoroutineScope coroutineScope6;
            Object obj4;
            Mutex mutex2;
            CoroutineScope coroutineScope7;
            CoroutineScope coroutineScope8;
            ScriptRun scriptRun;
            Mutex mutex3;
            Object obj5;
            CoroutineScope coroutineScope9;
            CancellationException cancellationException4;
            ScriptRun scriptRun2;
            CoroutineScope coroutineScope10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        obj2 = obj;
                        CoroutineScope coroutineScope11 = (CoroutineScope) this.L$0;
                        String str = "mika-script-" + UUID.randomUUID();
                        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                        Channel channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
                        Mutex mutexMutex$default = MutexKt.Mutex$default(false, 1, (Object) null);
                        AtomicInteger atomicInteger5 = new AtomicInteger(-1);
                        AtomicBoolean atomicBoolean5 = new AtomicBoolean(false);
                        AtomicReference atomicReference2 = new AtomicReference(null);
                        AtomicInteger atomicInteger6 = new AtomicInteger(-1);
                        atomicInteger2 = atomicInteger5;
                        completableDeferred = completableDeferredCompletableDeferred$default;
                        BuildersKt.launch$default(coroutineScope11, (CoroutineContext) null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(PageScriptRunner.this, atomicInteger5, atomicBoolean5, atomicReference2, completableDeferredCompletableDeferred$default, mutexMutex$default, null), 1, (Object) null);
                        try {
                            this.L$0 = coroutineScope11;
                            this.L$1 = completableDeferred;
                            this.L$2 = channelChannel$default;
                            mutex = mutexMutex$default;
                            this.L$3 = mutex;
                            this.L$4 = atomicInteger2;
                            this.L$5 = atomicBoolean5;
                            this.L$6 = atomicReference2;
                            this.L$7 = atomicInteger6;
                            this.label = 1;
                            Object up = PageScriptRunner.this.setUp(str, (Continuation) this);
                            if (up == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            atomicInteger3 = atomicInteger6;
                            coroutineScope3 = coroutineScope11;
                            atomicBoolean2 = atomicBoolean5;
                            channel = channelChannel$default;
                            obj3 = obj2;
                            obj2 = up;
                            atomicReference = atomicReference2;
                            try {
                                try {
                                    Worlds worlds = (Worlds) obj2;
                                    atomicReference.set(worlds.getFrameId());
                                    atomicInteger3.set(worlds.getReader());
                                    atomicInteger2.set(worlds.getScript());
                                    int script = worlds.getScript();
                                    CompletableDeferred completableDeferred2 = completableDeferred;
                                    BuildersKt.launch$default(coroutineScope3, (CoroutineContext) null, (CoroutineStart) null, new C00022(completableDeferred, PageScriptRunner.this, this.$bridge, channel, script, null), 3, (Object) null);
                                    BuildersKt.launch$default(coroutineScope3, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(completableDeferred2, PageScriptRunner.this, atomicBoolean2, this.$code, script, null), 3, (Object) null);
                                    BuildersKt.launch$default(coroutineScope3, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(channel, mutex, completableDeferred2, PageScriptRunner.this, this.$bridge, atomicBoolean2, atomicInteger3, script, null), 3, (Object) null);
                                    atomicBoolean3 = atomicBoolean2;
                                    atomicInteger4 = atomicInteger2;
                                    coroutineScope4 = coroutineScope3;
                                    try {
                                        atomicBoolean4 = atomicBoolean3;
                                        try {
                                            BuildersKt.launch$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass5(this.$timeoutMs, mutex, completableDeferred2, null), 3, (Object) null);
                                            Continuation continuation = (Continuation) this;
                                            coroutineScope5 = coroutineScope4;
                                            try {
                                                this.L$0 = coroutineScope5;
                                                this.L$1 = mutex;
                                                this.L$2 = atomicInteger4;
                                                this.L$3 = atomicBoolean4;
                                                this.L$4 = null;
                                                this.L$5 = null;
                                                this.L$6 = null;
                                                this.L$7 = null;
                                                this.label = 4;
                                                objAwait = completableDeferred2.await(continuation);
                                                if (objAwait == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                atomicInteger = atomicInteger4;
                                                coroutineScope6 = coroutineScope5;
                                                obj4 = objAwait;
                                                mutex2 = mutex;
                                                try {
                                                    scriptRun = (ScriptRun) obj4;
                                                    mutex3 = mutex2;
                                                    this.L$0 = coroutineScope6;
                                                    this.L$1 = atomicInteger;
                                                    this.L$2 = atomicBoolean4;
                                                    this.L$3 = scriptRun;
                                                    this.L$4 = mutex3;
                                                    this.label = 5;
                                                    if (mutex3.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    obj4 = obj3;
                                                    atomicBoolean = atomicBoolean4;
                                                    obj5 = null;
                                                    coroutineScope9 = coroutineScope6;
                                                    try {
                                                        Unit unit = Unit.INSTANCE;
                                                        mutex3.unlock(obj5);
                                                        cancellationException4 = null;
                                                        this.L$0 = coroutineScope9;
                                                        this.L$1 = scriptRun;
                                                        this.L$2 = null;
                                                        this.L$3 = null;
                                                        this.L$4 = null;
                                                        this.label = 6;
                                                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        scriptRun2 = scriptRun;
                                                        coroutineScope10 = coroutineScope9;
                                                        JobKt.cancelChildren$default(coroutineScope10.getCoroutineContext(), cancellationException4, 1, cancellationException4);
                                                        return scriptRun2;
                                                    } catch (Throwable th3) {
                                                        mutex3.unlock(obj5);
                                                        throw th3;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    r13 = coroutineScope6;
                                                    atomicBoolean = atomicBoolean4;
                                                    cancellationException = null;
                                                    this.L$0 = r13;
                                                    this.L$1 = th;
                                                    this.L$2 = null;
                                                    this.L$3 = null;
                                                    this.L$4 = null;
                                                    this.L$5 = null;
                                                    this.L$6 = null;
                                                    this.L$7 = null;
                                                    this.label = 7;
                                                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    th2 = th;
                                                    r3 = r13;
                                                    JobKt.cancelChildren$default(r3.getCoroutineContext(), cancellationException, 1, cancellationException);
                                                    throw th2;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                atomicInteger = atomicInteger4;
                                                atomicBoolean = atomicBoolean4;
                                                r13 = coroutineScope5;
                                                cancellationException = null;
                                                this.L$0 = r13;
                                                this.L$1 = th;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.L$4 = null;
                                                this.L$5 = null;
                                                this.L$6 = null;
                                                this.L$7 = null;
                                                this.label = 7;
                                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                th2 = th;
                                                r3 = r13;
                                                JobKt.cancelChildren$default(r3.getCoroutineContext(), cancellationException, 1, cancellationException);
                                                throw th2;
                                            }
                                        } catch (Throwable th6) {
                                            r13 = coroutineScope4;
                                            th = th6;
                                            atomicInteger = atomicInteger4;
                                            atomicBoolean = atomicBoolean4;
                                        }
                                    } catch (Throwable th7) {
                                        r13 = coroutineScope4;
                                        th = th7;
                                        atomicInteger = atomicInteger4;
                                        atomicBoolean = atomicBoolean3;
                                    }
                                } catch (Throwable th8) {
                                    r13 = coroutineScope3;
                                    th = th8;
                                    atomicInteger = atomicInteger2;
                                    atomicBoolean = atomicBoolean2;
                                }
                            } catch (CdpTimeoutException e) {
                                atomicInteger = atomicInteger2;
                                obj2 = obj3;
                                coroutineScope = coroutineScope3;
                                atomicBoolean = atomicBoolean2;
                                failed3 = new ScriptRun.Failed("devtools_unavailable", "the page did not answer in time", (Integer) null, 4, (DefaultConstructorMarker) null);
                                cancellationException3 = null;
                                this.L$0 = coroutineScope;
                                this.L$1 = failed3;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.label = 3;
                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                failed4 = failed3;
                                coroutineScope8 = coroutineScope;
                                JobKt.cancelChildren$default(coroutineScope8.getCoroutineContext(), cancellationException3, 1, cancellationException3);
                                return failed4;
                            } catch (CdpException e2) {
                                e = e2;
                                atomicInteger = atomicInteger2;
                                obj2 = obj3;
                                coroutineScope2 = coroutineScope3;
                                atomicBoolean = atomicBoolean2;
                                failed = new ScriptRun.Failed("devtools_unavailable", "could not prepare the page for scripts: " + e.getErrorMessage(), (Integer) null, 4, (DefaultConstructorMarker) null);
                                cancellationException2 = null;
                                this.L$0 = coroutineScope2;
                                this.L$1 = failed;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.label = 2;
                                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                failed2 = failed;
                                coroutineScope7 = coroutineScope2;
                                JobKt.cancelChildren$default(coroutineScope7.getCoroutineContext(), cancellationException2, 1, cancellationException2);
                                return failed2;
                            }
                        } catch (CdpException e3) {
                            e = e3;
                            atomicBoolean = atomicBoolean5;
                            atomicInteger = atomicInteger2;
                            coroutineScope2 = coroutineScope11;
                            failed = new ScriptRun.Failed("devtools_unavailable", "could not prepare the page for scripts: " + e.getErrorMessage(), (Integer) null, 4, (DefaultConstructorMarker) null);
                            cancellationException2 = null;
                            this.L$0 = coroutineScope2;
                            this.L$1 = failed;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 2;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            failed2 = failed;
                            coroutineScope7 = coroutineScope2;
                            JobKt.cancelChildren$default(coroutineScope7.getCoroutineContext(), cancellationException2, 1, cancellationException2);
                            return failed2;
                        } catch (CdpTimeoutException e4) {
                            atomicBoolean = atomicBoolean5;
                            atomicInteger = atomicInteger2;
                            coroutineScope = coroutineScope11;
                            failed3 = new ScriptRun.Failed("devtools_unavailable", "the page did not answer in time", (Integer) null, 4, (DefaultConstructorMarker) null);
                            cancellationException3 = null;
                            this.L$0 = coroutineScope;
                            this.L$1 = failed3;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 3;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            failed4 = failed3;
                            coroutineScope8 = coroutineScope;
                            JobKt.cancelChildren$default(coroutineScope8.getCoroutineContext(), cancellationException3, 1, cancellationException3);
                            return failed4;
                        } catch (Throwable th9) {
                            atomicBoolean = atomicBoolean5;
                            atomicInteger = atomicInteger2;
                            th = th9;
                            r13 = coroutineScope11;
                            cancellationException = null;
                            this.L$0 = r13;
                            this.L$1 = th;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            th2 = th;
                            r3 = r13;
                            JobKt.cancelChildren$default(r3.getCoroutineContext(), cancellationException, 1, cancellationException);
                            throw th2;
                        }
                        break;
                    case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                        obj2 = obj;
                        atomicInteger3 = (AtomicInteger) this.L$7;
                        atomicReference = (AtomicReference) this.L$6;
                        atomicBoolean = (AtomicBoolean) this.L$5;
                        atomicInteger = (AtomicInteger) this.L$4;
                        Mutex mutex4 = (Mutex) this.L$3;
                        Channel channel2 = (Channel) this.L$2;
                        CompletableDeferred completableDeferred3 = (CompletableDeferred) this.L$1;
                        CoroutineScope coroutineScope12 = (CoroutineScope) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            channel = channel2;
                            atomicBoolean2 = atomicBoolean;
                            atomicInteger2 = atomicInteger;
                            completableDeferred = completableDeferred3;
                            obj3 = obj2;
                            mutex = mutex4;
                            coroutineScope3 = coroutineScope12;
                            Worlds worlds2 = (Worlds) obj2;
                            atomicReference.set(worlds2.getFrameId());
                            atomicInteger3.set(worlds2.getReader());
                            atomicInteger2.set(worlds2.getScript());
                            int script2 = worlds2.getScript();
                            CompletableDeferred completableDeferred4 = completableDeferred;
                            BuildersKt.launch$default(coroutineScope3, (CoroutineContext) null, (CoroutineStart) null, new C00022(completableDeferred, PageScriptRunner.this, this.$bridge, channel, script2, null), 3, (Object) null);
                            BuildersKt.launch$default(coroutineScope3, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(completableDeferred4, PageScriptRunner.this, atomicBoolean2, this.$code, script2, null), 3, (Object) null);
                            BuildersKt.launch$default(coroutineScope3, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(channel, mutex, completableDeferred4, PageScriptRunner.this, this.$bridge, atomicBoolean2, atomicInteger3, script2, null), 3, (Object) null);
                            atomicBoolean3 = atomicBoolean2;
                            atomicInteger4 = atomicInteger2;
                            coroutineScope4 = coroutineScope3;
                            atomicBoolean4 = atomicBoolean3;
                            BuildersKt.launch$default(coroutineScope4, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass5(this.$timeoutMs, mutex, completableDeferred4, null), 3, (Object) null);
                            Continuation continuation2 = (Continuation) this;
                            coroutineScope5 = coroutineScope4;
                            this.L$0 = coroutineScope5;
                            this.L$1 = mutex;
                            this.L$2 = atomicInteger4;
                            this.L$3 = atomicBoolean4;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 4;
                            objAwait = completableDeferred4.await(continuation2);
                            if (objAwait == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            atomicInteger = atomicInteger4;
                            coroutineScope6 = coroutineScope5;
                            obj4 = objAwait;
                            mutex2 = mutex;
                            scriptRun = (ScriptRun) obj4;
                            mutex3 = mutex2;
                            this.L$0 = coroutineScope6;
                            this.L$1 = atomicInteger;
                            this.L$2 = atomicBoolean4;
                            this.L$3 = scriptRun;
                            this.L$4 = mutex3;
                            this.label = 5;
                            if (mutex3.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj4 = obj3;
                            atomicBoolean = atomicBoolean4;
                            obj5 = null;
                            coroutineScope9 = coroutineScope6;
                            Unit unit2 = Unit.INSTANCE;
                            mutex3.unlock(obj5);
                            cancellationException4 = null;
                            this.L$0 = coroutineScope9;
                            this.L$1 = scriptRun;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            scriptRun2 = scriptRun;
                            coroutineScope10 = coroutineScope9;
                            JobKt.cancelChildren$default(coroutineScope10.getCoroutineContext(), cancellationException4, 1, cancellationException4);
                            return scriptRun2;
                        } catch (CdpException e5) {
                            e = e5;
                            coroutineScope2 = coroutineScope12;
                            failed = new ScriptRun.Failed("devtools_unavailable", "could not prepare the page for scripts: " + e.getErrorMessage(), (Integer) null, 4, (DefaultConstructorMarker) null);
                            cancellationException2 = null;
                            this.L$0 = coroutineScope2;
                            this.L$1 = failed;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 2;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            failed2 = failed;
                            coroutineScope7 = coroutineScope2;
                            JobKt.cancelChildren$default(coroutineScope7.getCoroutineContext(), cancellationException2, 1, cancellationException2);
                            return failed2;
                        } catch (CdpTimeoutException e6) {
                            coroutineScope = coroutineScope12;
                            failed3 = new ScriptRun.Failed("devtools_unavailable", "the page did not answer in time", (Integer) null, 4, (DefaultConstructorMarker) null);
                            cancellationException3 = null;
                            this.L$0 = coroutineScope;
                            this.L$1 = failed3;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 3;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            failed4 = failed3;
                            coroutineScope8 = coroutineScope;
                            JobKt.cancelChildren$default(coroutineScope8.getCoroutineContext(), cancellationException3, 1, cancellationException3);
                            return failed4;
                        } catch (Throwable th10) {
                            th = th10;
                            r13 = coroutineScope12;
                            cancellationException = null;
                            this.L$0 = r13;
                            this.L$1 = th;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            th2 = th;
                            r3 = r13;
                            JobKt.cancelChildren$default(r3.getCoroutineContext(), cancellationException, 1, cancellationException);
                            throw th2;
                        }
                    case 2:
                        failed2 = (ScriptRun.Failed) this.L$1;
                        CoroutineScope coroutineScope13 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        cancellationException2 = null;
                        coroutineScope7 = coroutineScope13;
                        JobKt.cancelChildren$default(coroutineScope7.getCoroutineContext(), cancellationException2, 1, cancellationException2);
                        return failed2;
                    case 3:
                        failed4 = (ScriptRun.Failed) this.L$1;
                        CoroutineScope coroutineScope14 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        cancellationException3 = null;
                        coroutineScope8 = coroutineScope14;
                        JobKt.cancelChildren$default(coroutineScope8.getCoroutineContext(), cancellationException3, 1, cancellationException3);
                        return failed4;
                    case 4:
                        obj4 = obj;
                        atomicBoolean = (AtomicBoolean) this.L$3;
                        atomicInteger = (AtomicInteger) this.L$2;
                        mutex2 = (Mutex) this.L$1;
                        coroutineScope9 = (CoroutineScope) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj4);
                            atomicBoolean4 = atomicBoolean;
                            obj3 = obj4;
                            coroutineScope6 = coroutineScope9;
                            scriptRun = (ScriptRun) obj4;
                            mutex3 = mutex2;
                            this.L$0 = coroutineScope6;
                            this.L$1 = atomicInteger;
                            this.L$2 = atomicBoolean4;
                            this.L$3 = scriptRun;
                            this.L$4 = mutex3;
                            this.label = 5;
                            if (mutex3.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj4 = obj3;
                            atomicBoolean = atomicBoolean4;
                            obj5 = null;
                            coroutineScope9 = coroutineScope6;
                            Unit unit3 = Unit.INSTANCE;
                            mutex3.unlock(obj5);
                            cancellationException4 = null;
                            this.L$0 = coroutineScope9;
                            this.L$1 = scriptRun;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            scriptRun2 = scriptRun;
                            coroutineScope10 = coroutineScope9;
                            JobKt.cancelChildren$default(coroutineScope10.getCoroutineContext(), cancellationException4, 1, cancellationException4);
                            return scriptRun2;
                        } catch (Throwable th11) {
                            th = th11;
                            r13 = coroutineScope9;
                            cancellationException = null;
                            this.L$0 = r13;
                            this.L$1 = th;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            th2 = th;
                            r3 = r13;
                            JobKt.cancelChildren$default(r3.getCoroutineContext(), cancellationException, 1, cancellationException);
                            throw th2;
                        }
                    case 5:
                        obj4 = obj;
                        mutex3 = (Mutex) this.L$4;
                        ScriptRun scriptRun3 = (ScriptRun) this.L$3;
                        atomicBoolean = (AtomicBoolean) this.L$2;
                        atomicInteger = (AtomicInteger) this.L$1;
                        CoroutineScope coroutineScope15 = (CoroutineScope) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj4);
                            obj5 = null;
                            scriptRun = scriptRun3;
                            coroutineScope9 = coroutineScope15;
                            Unit unit4 = Unit.INSTANCE;
                            mutex3.unlock(obj5);
                            cancellationException4 = null;
                            this.L$0 = coroutineScope9;
                            this.L$1 = scriptRun;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            scriptRun2 = scriptRun;
                            coroutineScope10 = coroutineScope9;
                            JobKt.cancelChildren$default(coroutineScope10.getCoroutineContext(), cancellationException4, 1, cancellationException4);
                            return scriptRun2;
                        } catch (Throwable th12) {
                            th = th12;
                            r13 = coroutineScope15;
                            cancellationException = null;
                            this.L$0 = r13;
                            this.L$1 = th;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 7;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass7(atomicInteger, atomicBoolean, PageScriptRunner.this, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            th2 = th;
                            r3 = r13;
                            JobKt.cancelChildren$default(r3.getCoroutineContext(), cancellationException, 1, cancellationException);
                            throw th2;
                        }
                    case 6:
                        scriptRun2 = (ScriptRun) this.L$1;
                        CoroutineScope coroutineScope16 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        cancellationException4 = null;
                        coroutineScope10 = coroutineScope16;
                        JobKt.cancelChildren$default(coroutineScope10.getCoroutineContext(), cancellationException4, 1, cancellationException4);
                        return scriptRun2;
                    case 7:
                        th2 = (Throwable) this.L$1;
                        CoroutineScope coroutineScope17 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        cancellationException = null;
                        r3 = coroutineScope17;
                        JobKt.cancelChildren$default(r3.getCoroutineContext(), cancellationException, 1, cancellationException);
                        throw th2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th13) {
                r13 = 6;
                th = th13;
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$run$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner$run$2$1", f = "PageScriptRunner.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Mutex $busy;
            final /* synthetic */ AtomicInteger $context;
            final /* synthetic */ AtomicBoolean $gone;
            final /* synthetic */ AtomicReference<String> $mainFrame;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PageScriptRunner pageScriptRunner, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, AtomicReference<String> atomicReference, CompletableDeferred<ScriptRun> completableDeferred, Mutex mutex, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = pageScriptRunner;
                this.$context = atomicInteger;
                this.$gone = atomicBoolean;
                this.$mainFrame = atomicReference;
                this.$outcome = completableDeferred;
                this.$busy = mutex;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.this$0, this.$context, this.$gone, this.$mainFrame, this.$outcome, this.$busy, continuation);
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
                        SharedFlow events = this.this$0.session.getEvents();
                        final PageScriptRunner pageScriptRunner = this.this$0;
                        final AtomicInteger atomicInteger = this.$context;
                        final AtomicBoolean atomicBoolean = this.$gone;
                        final AtomicReference<String> atomicReference = this.$mainFrame;
                        final CompletableDeferred<ScriptRun> completableDeferred = this.$outcome;
                        final Mutex mutex = this.$busy;
                        this.label = 1;
                        if (events.collect(new FlowCollector() { // from class: com.mibot.cap.web.cdp.PageScriptRunner.run.2.1.1
                            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                                return emit((CdpEvent) value, (Continuation<? super Unit>) $completion);
                            }

                            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                            public final Object emit(CdpEvent e, Continuation<? super Unit> continuation) {
                                if (!Intrinsics.areEqual(e.getSessionId(), pageScriptRunner.sessionId)) {
                                    return Unit.INSTANCE;
                                }
                                JsonObject p = e.getParams();
                                String method = e.getMethod();
                                switch (method.hashCode()) {
                                    case -1350344282:
                                        if (method.equals("Runtime.executionContextsCleared")) {
                                            atomicBoolean.set(true);
                                        }
                                        break;
                                    case -494332091:
                                        if (method.equals("Page.frameNavigated") && CdpCommandsKt.mainFrameNavigated(p, atomicReference.get())) {
                                            atomicBoolean.set(true);
                                        }
                                        break;
                                    case 47120636:
                                        if (method.equals("Network.requestWillBeSent") && atomicInteger.get() >= 0 && PageScriptProtocol.INSTANCE.requestFromScript(p)) {
                                            completableDeferred.complete(new ScriptRun.Failed(PageScriptRunner.BLOCKED_NETWORK, "the script sent a network request (" + pageScriptRunner.requestUrl(p) + "); scripts may only read the page", (Integer) null, 4, (DefaultConstructorMarker) null));
                                        }
                                        break;
                                    case 355197908:
                                        if (method.equals("Page.frameRequestedNavigation")) {
                                            String frame = atomicReference.get();
                                            if (frame == null) {
                                                return Unit.INSTANCE;
                                            }
                                            if (atomicInteger.get() >= 0 && !completableDeferred.isCompleted() && PageScriptProtocol.INSTANCE.navigationOutsideAction(p, frame, mutex.isLocked())) {
                                                BuildersKt.launch$default($this$launch, (CoroutineContext) null, (CoroutineStart) null, new C00011(pageScriptRunner, null), 3, (Object) null);
                                                CompletableDeferred<ScriptRun> completableDeferred2 = completableDeferred;
                                                String str = pageScriptRunner.str(p, "url");
                                                if (str == null) {
                                                    str = "";
                                                }
                                                completableDeferred2.complete(new ScriptRun.Failed(PageScriptRunner.BLOCKED_NAVIGATION, "the page tried to navigate to " + str + " while no mika action was running; it was stopped. Use mika.navigate or mika.tap to move between pages", (Integer) null, 4, (DefaultConstructorMarker) null));
                                            }
                                        }
                                        break;
                                    case 1628648876:
                                        if (method.equals("Runtime.executionContextDestroyed")) {
                                            Integer numM0int = pageScriptRunner.m0int(p, "executionContextId");
                                            int i = atomicInteger.get();
                                            if (numM0int != null && numM0int.intValue() == i) {
                                                atomicBoolean.set(true);
                                            }
                                        }
                                        break;
                                }
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$run$2$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: PageScriptRunner.kt */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
                            @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner$run$2$1$1$1", f = "PageScriptRunner.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
                            static final class C00011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                private /* synthetic */ Object L$0;
                                int label;
                                final /* synthetic */ PageScriptRunner this$0;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C00011(PageScriptRunner pageScriptRunner, Continuation<? super C00011> continuation) {
                                    super(2, continuation);
                                    this.this$0 = pageScriptRunner;
                                }

                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    Continuation<Unit> c00011 = new C00011(this.this$0, continuation);
                                    c00011.L$0 = obj;
                                    return c00011;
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
                                                PageScriptRunner pageScriptRunner = this.this$0;
                                                Result.Companion companion = Result.Companion;
                                                CdpSession cdpSession = pageScriptRunner.session;
                                                JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                                                String str = pageScriptRunner.sessionId;
                                                this.label = 1;
                                                Object objSend = cdpSession.send("Page.stopLoading", jsonObject, str, PageScriptRunner.STEP_TIMEOUT_MS, this);
                                                if (objSend == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                $result = objSend;
                                                break;
                                            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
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
                    case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$run$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner$run$2$2", f = "PageScriptRunner.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
        static final class C00022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ScriptBridge $bridge;
            final /* synthetic */ Channel<ScriptCall> $calls;
            final /* synthetic */ int $contextId;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00022(CompletableDeferred<ScriptRun> completableDeferred, PageScriptRunner pageScriptRunner, ScriptBridge scriptBridge, Channel<ScriptCall> channel, int i, Continuation<? super C00022> continuation) {
                super(2, continuation);
                this.$outcome = completableDeferred;
                this.this$0 = pageScriptRunner;
                this.$bridge = scriptBridge;
                this.$calls = channel;
                this.$contextId = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00022(this.$outcome, this.this$0, this.$bridge, this.$calls, this.$contextId, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0085 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:18:0x0086  */
            /* JADX WARN: Code duplicated, block: B:22:0x0099  */
            /* JADX WARN: Code duplicated, block: B:23:0x009c  */
            /* JADX WARN: Code duplicated, block: B:25:0x009f  */
            /* JADX WARN: Code duplicated, block: B:26:0x00a8  */
            /* JADX WARN: Code duplicated, block: B:29:0x00ad  */
            /* JADX WARN: Code duplicated, block: B:30:0x00b0  */
            /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
            /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
            /* JADX WARN: Code duplicated, block: B:36:0x00be  */
            /* JADX WARN: Code duplicated, block: B:62:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00f8 -> B:13:0x0025). Please report as a decompilation issue!!! */
            public final Object invokeSuspend(Object $result) {
                C00022 c00022;
                Object obj;
                Object $result2;
                Object obj2;
                JsonObject jsonObject;
                JsonElement jsonElement;
                JsonPrimitive jsonPrimitive;
                JsonPrimitive jsonPrimitive2;
                String payload;
                Object $result3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        C00022 c00023 = this;
                        if (!c00023.$outcome.isCompleted()) {
                            try {
                                CdpSession cdpSession = c00023.this$0.session;
                                int i = c00023.$contextId;
                                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(builder$iv, "expression", "globalThis.__mikaTake()");
                                JsonElementBuildersKt.put(builder$iv, "contextId", Boxing.boxInt(i));
                                JsonElementBuildersKt.put(builder$iv, "awaitPromise", Boxing.boxBoolean(true));
                                JsonElementBuildersKt.put(builder$iv, "returnByValue", Boxing.boxBoolean(true));
                                Unit unit = Unit.INSTANCE;
                                c00023.label = 1;
                                Object objSend = cdpSession.send("Runtime.evaluate", builder$iv.build(), c00023.this$0.sessionId, Long.MAX_VALUE, (Continuation) c00023);
                                if (objSend == $result3) {
                                    return $result3;
                                }
                                try {
                                    Object obj3 = $result3;
                                    $result2 = $result;
                                    $result = objSend;
                                    c00022 = c00023;
                                    obj = obj3;
                                    JsonObject r = (JsonObject) $result;
                                    obj2 = r.get("result");
                                    if (obj2 instanceof JsonObject) {
                                        jsonObject = (JsonObject) obj2;
                                    } else {
                                        jsonObject = null;
                                    }
                                    if (jsonObject != null) {
                                        jsonElement = (JsonElement) jsonObject.get("value");
                                    } else {
                                        jsonElement = null;
                                    }
                                    if (jsonElement instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) jsonElement;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        JsonPrimitive it = jsonPrimitive;
                                        jsonPrimitive2 = it.isString() ? jsonPrimitive : null;
                                        if (jsonPrimitive2 == null && (payload = jsonPrimitive2.getContent()) != null) {
                                            ScriptCall call = PageScriptProtocol.INSTANCE.parseCall(payload);
                                            if (call != null) {
                                                if (Intrinsics.areEqual(call.getOp(), "log")) {
                                                    String p0 = c00022.this$0.str(call.getArgs(), "text");
                                                    if (p0 != null) {
                                                        c00022.$bridge.log(p0);
                                                    }
                                                } else {
                                                    ChannelResult.box-impl(c00022.$calls.trySend-JP2dKIU(call));
                                                }
                                            }
                                            $result = $result2;
                                            $result3 = obj;
                                            c00023 = c00022;
                                            if (!c00023.$outcome.isCompleted()) {
                                                CdpSession cdpSession2 = c00023.this$0.session;
                                                int i2 = c00023.$contextId;
                                                JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                                                JsonElementBuildersKt.put(builder$iv2, "expression", "globalThis.__mikaTake()");
                                                JsonElementBuildersKt.put(builder$iv2, "contextId", Boxing.boxInt(i2));
                                                JsonElementBuildersKt.put(builder$iv2, "awaitPromise", Boxing.boxBoolean(true));
                                                JsonElementBuildersKt.put(builder$iv2, "returnByValue", Boxing.boxBoolean(true));
                                                Unit unit2 = Unit.INSTANCE;
                                                c00023.label = 1;
                                                Object objSend2 = cdpSession2.send("Runtime.evaluate", builder$iv2.build(), c00023.this$0.sessionId, Long.MAX_VALUE, (Continuation) c00023);
                                                if (objSend2 == $result3) {
                                                    return $result3;
                                                }
                                                Object obj4 = $result3;
                                                $result2 = $result;
                                                $result = objSend2;
                                                c00022 = c00023;
                                                obj = obj4;
                                                JsonObject r2 = (JsonObject) $result;
                                                obj2 = r2.get("result");
                                                if (obj2 instanceof JsonObject) {
                                                    jsonObject = (JsonObject) obj2;
                                                } else {
                                                    jsonObject = null;
                                                }
                                                if (jsonObject != null) {
                                                    jsonElement = (JsonElement) jsonObject.get("value");
                                                } else {
                                                    jsonElement = null;
                                                }
                                                if (jsonElement instanceof JsonPrimitive) {
                                                    jsonPrimitive = (JsonPrimitive) jsonElement;
                                                } else {
                                                    jsonPrimitive = null;
                                                }
                                                if (jsonPrimitive != null) {
                                                    JsonPrimitive it2 = jsonPrimitive;
                                                    if (it2.isString()) {
                                                    }
                                                    if (jsonPrimitive2 == null) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (CancellationException e) {
                                    throw e;
                                } catch (Exception e2) {
                                }
                            } catch (CancellationException e3) {
                                throw e3;
                            } catch (Exception e4) {
                            }
                        }
                        return Unit.INSTANCE;
                    case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                        try {
                            ResultKt.throwOnFailure($result);
                            c00022 = this;
                            obj = $result3;
                            $result2 = $result;
                            JsonObject r3 = (JsonObject) $result;
                            obj2 = r3.get("result");
                            if (obj2 instanceof JsonObject) {
                                jsonObject = (JsonObject) obj2;
                            } else {
                                jsonObject = null;
                            }
                            if (jsonObject != null) {
                                jsonElement = (JsonElement) jsonObject.get("value");
                            } else {
                                jsonElement = null;
                            }
                            if (jsonElement instanceof JsonPrimitive) {
                                jsonPrimitive = (JsonPrimitive) jsonElement;
                            } else {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null) {
                                JsonPrimitive it3 = jsonPrimitive;
                                if (it3.isString()) {
                                }
                                if (jsonPrimitive2 == null) {
                                }
                            }
                            break;
                        } catch (CancellationException e5) {
                            throw e5;
                        } catch (Exception e6) {
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$run$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner$run$2$3", f = "PageScriptRunner.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $code;
            final /* synthetic */ int $contextId;
            final /* synthetic */ AtomicBoolean $gone;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(CompletableDeferred<ScriptRun> completableDeferred, PageScriptRunner pageScriptRunner, AtomicBoolean atomicBoolean, String str, int i, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$outcome = completableDeferred;
                this.this$0 = pageScriptRunner;
                this.$gone = atomicBoolean;
                this.$code = str;
                this.$contextId = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$outcome, this.this$0, this.$gone, this.$code, this.$contextId, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r14v1 */
            /* JADX WARN: Type inference failed for: r14v17 */
            /* JADX WARN: Type inference failed for: r14v2 */
            /* JADX WARN: Type inference failed for: r14v4 */
            /* JADX WARN: Type inference failed for: r14v5 */
            /* JADX WARN: Type inference failed for: r14v7 */
            /* JADX WARN: Type inference failed for: r14v8, types: [kotlinx.serialization.json.JsonObject] */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v10 */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v13 */
            /* JADX WARN: Type inference failed for: r1v14 */
            /* JADX WARN: Type inference failed for: r1v2 */
            /* JADX WARN: Type inference failed for: r1v3, types: [kotlinx.coroutines.CompletableDeferred] */
            /* JADX WARN: Type inference failed for: r1v5 */
            /* JADX WARN: Type inference failed for: r1v6 */
            /* JADX WARN: Type inference failed for: r1v9 */
            public final Object invokeSuspend(Object obj) {
                ScriptRun scriptRun;
                ?? r1;
                ?? r14;
                CompletableDeferred<ScriptRun> completableDeferred;
                JsonPrimitive jsonPrimitive;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ?? r2 = this.label;
                try {
                    switch (r2) {
                        case 0:
                            ResultKt.throwOnFailure((Object) obj);
                            CompletableDeferred<ScriptRun> completableDeferred2 = this.$outcome;
                            CdpSession cdpSession = this.this$0.session;
                            String str = this.$code;
                            int i = this.$contextId;
                            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(jsonObjectBuilder, "expression", PageScriptProtocol.INSTANCE.run(str));
                            JsonElementBuildersKt.put(jsonObjectBuilder, "contextId", Boxing.boxInt(i));
                            JsonElementBuildersKt.put(jsonObjectBuilder, "awaitPromise", Boxing.boxBoolean(true));
                            JsonElementBuildersKt.put(jsonObjectBuilder, "returnByValue", Boxing.boxBoolean(true));
                            Unit unit = Unit.INSTANCE;
                            this.L$0 = completableDeferred2;
                            this.L$1 = completableDeferred2;
                            this.label = 1;
                            Object objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuilder.build(), this.this$0.sessionId, Long.MAX_VALUE, (Continuation) this);
                            if (objSend == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r14 = objSend;
                            completableDeferred = completableDeferred2;
                            r2 = completableDeferred2;
                            break;
                        case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                            CompletableDeferred completableDeferred3 = (CompletableDeferred) this.L$1;
                            CompletableDeferred<ScriptRun> completableDeferred4 = (CompletableDeferred) this.L$0;
                            ResultKt.throwOnFailure((Object) obj);
                            completableDeferred = completableDeferred4;
                            r2 = completableDeferred3;
                            r14 = obj;
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        obj = (JsonObject) r14;
                        Object obj2 = obj.get("exceptionDetails");
                        String content = null;
                        JsonObject jsonObject = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                        if (this.$gone.get()) {
                            scriptRun = (ScriptRun) ScriptRun.Navigated.INSTANCE;
                            r1 = r2;
                        } else if (jsonObject != null) {
                            Pair pairError = PageScriptProtocol.INSTANCE.error(jsonObject);
                            scriptRun = (ScriptRun) new ScriptRun.Failed("script_error", (String) pairError.component1(), (Integer) pairError.component2());
                            r1 = r2;
                        } else {
                            Object obj3 = obj.get("result");
                            JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                            if (jsonObject2 != null && (jsonPrimitive = (JsonElement) jsonObject2.get("value")) != null) {
                                JsonPrimitive jsonPrimitive2 = jsonPrimitive instanceof JsonPrimitive ? jsonPrimitive : null;
                                if (jsonPrimitive2 != null) {
                                    if (!jsonPrimitive2.isString()) {
                                        jsonPrimitive2 = null;
                                    }
                                    if (jsonPrimitive2 != null) {
                                        content = jsonPrimitive2.getContent();
                                    }
                                }
                            }
                            scriptRun = (ScriptRun) new ScriptRun.Done(content);
                            r1 = r2;
                        }
                    } catch (CdpException e) {
                        r2 = completableDeferred;
                        e = e;
                        obj = obj;
                        scriptRun = (this.$gone.get() || PageScriptRunner.Companion.getCONTEXT_GONE().containsMatchIn(e.getErrorMessage())) ? ScriptRun.Navigated.INSTANCE : (ScriptRun) new ScriptRun.Failed("script_error", e.getErrorMessage(), (Integer) null, 4, (DefaultConstructorMarker) null);
                        r1 = r2;
                    }
                } catch (CdpException e2) {
                    e = e2;
                }
                r1.complete(scriptRun);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$run$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner$run$2$4", f = "PageScriptRunner.kt", i = {VoiceCorrectionDb.SCHEMA_VERSION, VoiceCorrectionDb.SCHEMA_VERSION, 2, 2, 3, 3, 4, 4, 4, 5}, l = {136, 265, 139, 141, 141, 148}, m = "invokeSuspend", n = {"c", "$this$withLock_u24default$iv", "c", "$this$withLock_u24default$iv", "c", "$this$withLock_u24default$iv", "c", "$this$withLock_u24default$iv", "r", "$this$withLock_u24default$iv"}, s = {"L$1", "L$2", "L$1", "L$2", "L$1", "L$2", "L$1", "L$2", "L$6", "L$1"})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ScriptBridge $bridge;
            final /* synthetic */ Mutex $busy;
            final /* synthetic */ Channel<ScriptCall> $calls;
            final /* synthetic */ int $contextId;
            final /* synthetic */ AtomicBoolean $gone;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            final /* synthetic */ AtomicInteger $reader;
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(Channel<ScriptCall> channel, Mutex mutex, CompletableDeferred<ScriptRun> completableDeferred, PageScriptRunner pageScriptRunner, ScriptBridge scriptBridge, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, int i, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$calls = channel;
                this.$busy = mutex;
                this.$outcome = completableDeferred;
                this.this$0 = pageScriptRunner;
                this.$bridge = scriptBridge;
                this.$gone = atomicBoolean;
                this.$reader = atomicInteger;
                this.$contextId = i;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$calls, this.$busy, this.$outcome, this.this$0, this.$bridge, this.$gone, this.$reader, this.$contextId, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:177:0x0483  */
            /* JADX WARN: Code duplicated, block: B:178:0x0485  */
            /* JADX WARN: Code duplicated, block: B:37:0x015f A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:38:0x0160  */
            /* JADX WARN: Code duplicated, block: B:41:0x016c  */
            /* JADX WARN: Code duplicated, block: B:43:0x01a3 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:44:0x01a4  */
            /* JADX WARN: Code duplicated, block: B:48:0x01b6  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x0338 -> B:115:0x033f). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x03cd -> B:146:0x03fd). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:145:0x03f5 -> B:146:0x03fd). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:174:0x0476 -> B:175:0x0479). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x01b6 -> B:175:0x0479). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x01f8 -> B:175:0x0479). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x02c6 -> B:175:0x0479). Please report as a decompilation issue!!! */
            /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
                java.lang.StackOverflowError
                	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
                	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r24) {
                /*
                    Method dump skipped, instruction units count: 1200
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.cdp.PageScriptRunner.AnonymousClass2.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$run$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner$run$2$5", f = "PageScriptRunner.kt", i = {0}, l = {168}, m = "invokeSuspend", n = {"left"}, s = {"J$0"})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Mutex $busy;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            final /* synthetic */ long $timeoutMs;
            long J$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(long j, Mutex mutex, CompletableDeferred<ScriptRun> completableDeferred, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.$timeoutMs = j;
                this.$busy = mutex;
                this.$outcome = completableDeferred;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.$timeoutMs, this.$busy, this.$outcome, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0026  */
            /* JADX WARN: Code duplicated, block: B:12:0x0034 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:15:0x003d  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0032 -> B:13:0x0035). Please report as a decompilation issue!!! */
            /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
                java.lang.StackOverflowError
                	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
                	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    r12 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r12.label
                    r2 = 100
                    switch(r1) {
                        case 0: goto L1a;
                        case 1: goto L13;
                        default: goto Lb;
                    }
                Lb:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r0)
                    throw r13
                L13:
                    long r4 = r12.J$0
                    kotlin.ResultKt.throwOnFailure(r13)
                    r1 = r12
                    goto L35
                L1a:
                    kotlin.ResultKt.throwOnFailure(r13)
                    long r4 = r12.$timeoutMs
                    r1 = r12
                L20:
                    r6 = 0
                    int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                    if (r6 <= 0) goto L3f
                    r6 = r1
                    kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                    r1.J$0 = r4
                    r7 = 1
                    r1.label = r7
                    java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r2, r6)
                    if (r6 != r0) goto L35
                    return r0
                L35:
                    kotlinx.coroutines.sync.Mutex r6 = r1.$busy
                    boolean r6 = r6.isLocked()
                    if (r6 != 0) goto L20
                    long r4 = r4 - r2
                    goto L20
                L3f:
                    kotlinx.coroutines.CompletableDeferred<com.mibot.core.cap.web.ScriptRun> r0 = r1.$outcome
                    com.mibot.core.cap.web.ScriptRun$Failed r2 = new com.mibot.core.cap.web.ScriptRun$Failed
                    long r6 = r1.$timeoutMs
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                    r3.<init>()
                    java.lang.String r8 = "the script did not finish within "
                    java.lang.StringBuilder r3 = r3.append(r8)
                    java.lang.StringBuilder r3 = r3.append(r6)
                    java.lang.String r6 = " ms"
                    java.lang.StringBuilder r3 = r3.append(r6)
                    java.lang.String r8 = r3.toString()
                    r10 = 4
                    r11 = 0
                    java.lang.String r7 = "timeout"
                    r9 = 0
                    r6 = r2
                    r6.<init>(r7, r8, r9, r10, r11)
                    r0.complete(r2)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.cdp.PageScriptRunner.AnonymousClass2.AnonymousClass5.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.cdp.PageScriptRunner$run$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.cdp.PageScriptRunner$run$2$7", f = "PageScriptRunner.kt", i = {0}, l = {181, 189}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
        static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AtomicInteger $context;
            final /* synthetic */ AtomicBoolean $gone;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, PageScriptRunner pageScriptRunner, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.$context = atomicInteger;
                this.$gone = atomicBoolean;
                this.this$0 = pageScriptRunner;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass7 = new AnonymousClass7(this.$context, this.$gone, this.this$0, continuation);
                anonymousClass7.L$0 = obj;
                return anonymousClass7;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:30:0x008d  */
            /* JADX WARN: Code duplicated, block: B:33:0x00b4 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
            public final Object invokeSuspend(Object $result) {
                Object objSend;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                boolean ended = true;
                try {
                    try {
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                                if (this.$context.get() >= 0 && !this.$gone.get()) {
                                    CdpSession cdpSession = this.this$0.session;
                                    AtomicInteger atomicInteger = this.$context;
                                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                                    JsonElementBuildersKt.put(builder$iv, "expression", "globalThis.__mikaEnd && globalThis.__mikaEnd()");
                                    JsonElementBuildersKt.put(builder$iv, "contextId", Boxing.boxInt(atomicInteger.get()));
                                    Unit unit = Unit.INSTANCE;
                                    this.L$0 = $this$withContext;
                                    this.label = 1;
                                    if (cdpSession.send("Runtime.evaluate", builder$iv.build(), this.this$0.sessionId, PageScriptRunner.STEP_TIMEOUT_MS, (Continuation) this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    if (!ended) {
                                        PageScriptRunner pageScriptRunner = this.this$0;
                                        Result.Companion companion = Result.Companion;
                                        CdpSession cdpSession2 = pageScriptRunner.session;
                                        JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                                        String str = pageScriptRunner.sessionId;
                                        this.L$0 = null;
                                        this.label = 2;
                                        objSend = cdpSession2.send("Runtime.terminateExecution", jsonObject, str, PageScriptRunner.STEP_TIMEOUT_MS, this);
                                        if (objSend == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        $result = objSend;
                                        try {
                                            Result.constructor-impl((JsonObject) $result);
                                        } catch (Throwable th) {
                                            th = th;
                                            Result.Companion companion2 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                                ResultKt.throwOnFailure($result);
                                if (!ended) {
                                    PageScriptRunner pageScriptRunner2 = this.this$0;
                                    Result.Companion companion3 = Result.Companion;
                                    CdpSession cdpSession3 = pageScriptRunner2.session;
                                    JsonObject jsonObject2 = new JsonObject(MapsKt.emptyMap());
                                    String str2 = pageScriptRunner2.sessionId;
                                    this.L$0 = null;
                                    this.label = 2;
                                    objSend = cdpSession3.send("Runtime.terminateExecution", jsonObject2, str2, PageScriptRunner.STEP_TIMEOUT_MS, this);
                                    if (objSend == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $result = objSend;
                                    Result.constructor-impl((JsonObject) $result);
                                }
                                return Unit.INSTANCE;
                            case 2:
                                ResultKt.throwOnFailure($result);
                                Result.constructor-impl((JsonObject) $result);
                                return Unit.INSTANCE;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion4 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                        return Unit.INSTANCE;
                    }
                } catch (Exception e) {
                } catch (CdpTimeoutException e2) {
                    ended = false;
                }
            }
        }
    }

    public final Object run(String code, long timeoutMs, ScriptBridge bridge, Continuation<? super ScriptRun> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(bridge, code, timeoutMs, null), continuation);
    }

    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/mibot/cap/web/cdp/PageScriptRunner$Worlds;", "", "frameId", "", "script", "", "reader", "<init>", "(Ljava/lang/String;II)V", "getFrameId", "()Ljava/lang/String;", "getScript", "()I", "getReader", "app_githubDebug"}, k = VoiceCorrectionDb.SCHEMA_VERSION, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    private static final class Worlds {
        private final String frameId;
        private final int reader;
        private final int script;

        public Worlds(String frameId, int script, int reader) {
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            this.frameId = frameId;
            this.script = script;
            this.reader = reader;
        }

        public final String getFrameId() {
            return this.frameId;
        }

        public final int getReader() {
            return this.reader;
        }

        public final int getScript() {
            return this.script;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readPage(int ctx, JsonObject spec, Continuation<? super JsonObject> continuation) {
        C00181 c00181;
        Object objSend;
        if (continuation instanceof C00181) {
            c00181 = (C00181) continuation;
            if ((c00181.label & Integer.MIN_VALUE) != 0) {
                c00181.label -= Integer.MIN_VALUE;
            } else {
                c00181 = new C00181(continuation);
            }
        } else {
            c00181 = new C00181(continuation);
        }
        Object $result = c00181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00181.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CdpSession cdpSession = this.session;
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "expression", PageScriptProtocol.INSTANCE.read(spec));
                JsonElementBuildersKt.put(builder$iv, "contextId", Boxing.boxInt(ctx));
                JsonElementBuildersKt.put(builder$iv, "returnByValue", Boxing.boxBoolean(true));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                String str = this.sessionId;
                c00181.label = 1;
                objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuild, str, STEP_TIMEOUT_MS, c00181);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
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
        JsonObject v = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (r.get("exceptionDetails") != null || v == null) {
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(builder$iv2, ChatSearchUnits.ERROR, "read_failed");
            JsonElementBuildersKt.put(builder$iv2, "message", "the page could not be read");
            return builder$iv2.build();
        }
        if (v.toString().length() <= 200000) {
            return v;
        }
        JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv3, "ok", Boxing.boxBoolean(false));
        JsonElementBuildersKt.put(builder$iv3, ChatSearchUnits.ERROR, "too_large");
        JsonElementBuildersKt.put(builder$iv3, "message", "the result is too large; ask for fewer items (limit), fewer fields or a smaller maxChars");
        return builder$iv3.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.cap.web.cdp.CdpException */
    /* JADX WARN: Code duplicated, block: B:25:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0117  */
    /* JADX WARN: Code duplicated, block: B:29:0x013c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x013d  */
    /* JADX WARN: Code duplicated, block: B:33:0x014c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0259 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x025a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0268  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02be A[ADDED_TO_REGION, REMOVE] */
    public final Object setUp(String world, Continuation<? super Worlds> continuation) throws CdpException {
        C00191 c00191;
        String world2;
        PageScriptRunner pageScriptRunner;
        CdpSession cdpSession;
        JsonObject jsonObject;
        String str;
        PageScriptRunner pageScriptRunner2;
        PageScriptRunner pageScriptRunner3;
        PageScriptRunner pageScriptRunner4;
        Object objSend;
        PageScriptRunner pageScriptRunner5;
        JsonElement jsonElement;
        JsonObject jsonObject2;
        JsonElement jsonElement2;
        JsonObject jsonObject3;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitive;
        String frameId;
        Object objSend2;
        String world3;
        PageScriptRunner pageScriptRunner6;
        String str2;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitive2;
        Integer intOrNull;
        String frameId2;
        PageScriptRunner pageScriptRunner7;
        String world4;
        int ctx;
        PageScriptRunner pageScriptRunner8;
        String frameId3;
        Object objSend3;
        PageScriptRunner pageScriptRunner9;
        int ctx2;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitive3;
        Integer intOrNull2;
        int readerCtx;
        String frameId4;
        if (continuation instanceof C00191) {
            c00191 = (C00191) continuation;
            if ((c00191.label & Integer.MIN_VALUE) != 0) {
                c00191.label -= Integer.MIN_VALUE;
            } else {
                c00191 = new C00191(continuation);
            }
        } else {
            c00191 = new C00191(continuation);
        }
        Object $result = c00191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str3 = "frameId";
        String str4 = "executionContextId";
        switch (c00191.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CdpSession cdpSession2 = this.session;
                JsonObject jsonObject4 = new JsonObject(MapsKt.emptyMap());
                String str5 = this.sessionId;
                c00191.L$0 = this;
                c00191.L$1 = world;
                c00191.label = 1;
                world2 = world;
                if (cdpSession2.send("Page.enable", jsonObject4, str5, STEP_TIMEOUT_MS, c00191) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScriptRunner = this;
                cdpSession = pageScriptRunner.session;
                jsonObject = new JsonObject(MapsKt.emptyMap());
                str = pageScriptRunner.sessionId;
                c00191.L$0 = pageScriptRunner;
                c00191.L$1 = world2;
                c00191.label = 2;
                pageScriptRunner2 = pageScriptRunner;
                if (cdpSession.send("Network.enable", jsonObject, str, STEP_TIMEOUT_MS, c00191) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScriptRunner3 = pageScriptRunner2;
                CdpSession cdpSession3 = pageScriptRunner3.session;
                JsonObject jsonObject5 = new JsonObject(MapsKt.emptyMap());
                String str6 = pageScriptRunner3.sessionId;
                c00191.L$0 = pageScriptRunner3;
                c00191.L$1 = world2;
                c00191.label = 3;
                pageScriptRunner4 = pageScriptRunner3;
                objSend = cdpSession3.send("Page.getFrameTree", jsonObject5, str6, STEP_TIMEOUT_MS, c00191);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScriptRunner5 = pageScriptRunner4;
                jsonElement = (JsonElement) ((JsonObject) objSend).get("frameTree");
                if (jsonElement != null || (jsonObject2 = JsonElementKt.getJsonObject(jsonElement)) == null || (jsonElement2 = (JsonElement) jsonObject2.get("frame")) == null || (jsonObject3 = JsonElementKt.getJsonObject(jsonElement2)) == null || (jsonElement3 = (JsonElement) jsonObject3.get("id")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (frameId = jsonPrimitive.getContent()) == null) {
                    throw new CdpException(0, "no main frame", "Page.getFrameTree", (String) null, 8, (DefaultConstructorMarker) null);
                }
                CdpSession cdpSession4 = pageScriptRunner5.session;
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, str3, frameId);
                JsonElementBuildersKt.put(builder$iv, "worldName", world2);
                JsonElementBuildersKt.put(builder$iv, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                String str7 = pageScriptRunner5.sessionId;
                c00191.L$0 = pageScriptRunner5;
                c00191.L$1 = world2;
                c00191.L$2 = frameId;
                c00191.label = 4;
                PageScriptRunner pageScriptRunner10 = pageScriptRunner5;
                objSend2 = cdpSession4.send("Page.createIsolatedWorld", jsonObjectBuild, str7, STEP_TIMEOUT_MS, c00191);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                world3 = frameId;
                pageScriptRunner6 = pageScriptRunner10;
                str2 = str4;
                jsonElement4 = (JsonElement) ((JsonObject) objSend2).get(str2);
                if (jsonElement4 != null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) {
                    throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", (String) null, 8, (DefaultConstructorMarker) null);
                }
                int ctx3 = intOrNull.intValue();
                String prelude = PageScriptProtocol.INSTANCE.getPRELUDE();
                c00191.L$0 = pageScriptRunner6;
                c00191.L$1 = world2;
                c00191.L$2 = world3;
                c00191.I$0 = ctx3;
                c00191.label = 5;
                if (pageScriptRunner6.install(ctx3, prelude, c00191) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                frameId2 = world3;
                pageScriptRunner7 = pageScriptRunner6;
                world4 = world2;
                ctx = ctx3;
                CdpSession cdpSession5 = pageScriptRunner7.session;
                JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv2, str3, frameId2);
                JsonElementBuildersKt.put(builder$iv2, "worldName", "mika-reader-" + StringsKt.removePrefix(world4, "mika-script-"));
                JsonElementBuildersKt.put(builder$iv2, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit2 = Unit.INSTANCE;
                JsonObject jsonObjectBuild2 = builder$iv2.build();
                String str8 = pageScriptRunner7.sessionId;
                c00191.L$0 = pageScriptRunner7;
                c00191.L$1 = frameId2;
                c00191.L$2 = null;
                c00191.I$0 = ctx;
                c00191.label = 6;
                pageScriptRunner8 = pageScriptRunner7;
                frameId3 = frameId2;
                objSend3 = cdpSession5.send("Page.createIsolatedWorld", jsonObjectBuild2, str8, STEP_TIMEOUT_MS, c00191);
                if (objSend3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScriptRunner9 = pageScriptRunner8;
                ctx2 = ctx;
                jsonElement5 = (JsonElement) ((JsonObject) objSend3).get(str2);
                if (jsonElement5 != null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null || (intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive3)) == null) {
                    throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", (String) null, 8, (DefaultConstructorMarker) null);
                }
                readerCtx = intOrNull2.intValue();
                String reader = PageScriptProtocol.INSTANCE.getREADER();
                c00191.L$0 = frameId3;
                c00191.L$1 = null;
                c00191.I$0 = ctx2;
                c00191.I$1 = readerCtx;
                c00191.label = 7;
                if (pageScriptRunner9.install(readerCtx, reader, c00191) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                frameId4 = frameId3;
                return new Worlds(frameId4, ctx2, readerCtx);
            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                String world5 = (String) c00191.L$1;
                PageScriptRunner pageScriptRunner11 = (PageScriptRunner) c00191.L$0;
                ResultKt.throwOnFailure($result);
                world2 = world5;
                pageScriptRunner = pageScriptRunner11;
                cdpSession = pageScriptRunner.session;
                jsonObject = new JsonObject(MapsKt.emptyMap());
                str = pageScriptRunner.sessionId;
                c00191.L$0 = pageScriptRunner;
                c00191.L$1 = world2;
                c00191.label = 2;
                pageScriptRunner2 = pageScriptRunner;
                if (cdpSession.send("Network.enable", jsonObject, str, STEP_TIMEOUT_MS, c00191) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScriptRunner3 = pageScriptRunner2;
                CdpSession cdpSession6 = pageScriptRunner3.session;
                JsonObject jsonObject6 = new JsonObject(MapsKt.emptyMap());
                String str9 = pageScriptRunner3.sessionId;
                c00191.L$0 = pageScriptRunner3;
                c00191.L$1 = world2;
                c00191.label = 3;
                pageScriptRunner4 = pageScriptRunner3;
                objSend = cdpSession6.send("Page.getFrameTree", jsonObject6, str9, STEP_TIMEOUT_MS, c00191);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScriptRunner5 = pageScriptRunner4;
                jsonElement = (JsonElement) ((JsonObject) objSend).get("frameTree");
                if (jsonElement != null) {
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", (String) null, 8, (DefaultConstructorMarker) null);
            case 2:
                String world6 = (String) c00191.L$1;
                PageScriptRunner pageScriptRunner12 = (PageScriptRunner) c00191.L$0;
                ResultKt.throwOnFailure($result);
                world2 = world6;
                str4 = "executionContextId";
                str3 = "frameId";
                pageScriptRunner3 = pageScriptRunner12;
                CdpSession cdpSession7 = pageScriptRunner3.session;
                JsonObject jsonObject7 = new JsonObject(MapsKt.emptyMap());
                String str10 = pageScriptRunner3.sessionId;
                c00191.L$0 = pageScriptRunner3;
                c00191.L$1 = world2;
                c00191.label = 3;
                pageScriptRunner4 = pageScriptRunner3;
                objSend = cdpSession7.send("Page.getFrameTree", jsonObject7, str10, STEP_TIMEOUT_MS, c00191);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScriptRunner5 = pageScriptRunner4;
                jsonElement = (JsonElement) ((JsonObject) objSend).get("frameTree");
                if (jsonElement != null) {
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", (String) null, 8, (DefaultConstructorMarker) null);
            case 3:
                String world7 = (String) c00191.L$1;
                PageScriptRunner pageScriptRunner13 = (PageScriptRunner) c00191.L$0;
                ResultKt.throwOnFailure($result);
                world2 = world7;
                str4 = "executionContextId";
                str3 = "frameId";
                objSend = $result;
                pageScriptRunner5 = pageScriptRunner13;
                jsonElement = (JsonElement) ((JsonObject) objSend).get("frameTree");
                if (jsonElement != null) {
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", (String) null, 8, (DefaultConstructorMarker) null);
            case 4:
                String frameId5 = (String) c00191.L$2;
                String world8 = (String) c00191.L$1;
                pageScriptRunner6 = (PageScriptRunner) c00191.L$0;
                ResultKt.throwOnFailure($result);
                world2 = world8;
                str4 = "executionContextId";
                str3 = "frameId";
                world3 = frameId5;
                objSend2 = $result;
                str2 = str4;
                jsonElement4 = (JsonElement) ((JsonObject) objSend2).get(str2);
                if (jsonElement4 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", (String) null, 8, (DefaultConstructorMarker) null);
            case 5:
                int ctx4 = c00191.I$0;
                String frameId6 = (String) c00191.L$2;
                world4 = (String) c00191.L$1;
                PageScriptRunner pageScriptRunner14 = (PageScriptRunner) c00191.L$0;
                ResultKt.throwOnFailure($result);
                ctx = ctx4;
                str2 = "executionContextId";
                str3 = "frameId";
                frameId2 = frameId6;
                pageScriptRunner7 = pageScriptRunner14;
                CdpSession cdpSession8 = pageScriptRunner7.session;
                JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv3, str3, frameId2);
                JsonElementBuildersKt.put(builder$iv3, "worldName", "mika-reader-" + StringsKt.removePrefix(world4, "mika-script-"));
                JsonElementBuildersKt.put(builder$iv3, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit3 = Unit.INSTANCE;
                JsonObject jsonObjectBuild3 = builder$iv3.build();
                String str11 = pageScriptRunner7.sessionId;
                c00191.L$0 = pageScriptRunner7;
                c00191.L$1 = frameId2;
                c00191.L$2 = null;
                c00191.I$0 = ctx;
                c00191.label = 6;
                pageScriptRunner8 = pageScriptRunner7;
                frameId3 = frameId2;
                objSend3 = cdpSession8.send("Page.createIsolatedWorld", jsonObjectBuild3, str11, STEP_TIMEOUT_MS, c00191);
                if (objSend3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScriptRunner9 = pageScriptRunner8;
                ctx2 = ctx;
                jsonElement5 = (JsonElement) ((JsonObject) objSend3).get(str2);
                if (jsonElement5 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", (String) null, 8, (DefaultConstructorMarker) null);
            case 6:
                int readerCtx2 = c00191.I$0;
                String frameId7 = (String) c00191.L$1;
                pageScriptRunner9 = (PageScriptRunner) c00191.L$0;
                ResultKt.throwOnFailure($result);
                frameId3 = frameId7;
                str2 = "executionContextId";
                ctx2 = readerCtx2;
                objSend3 = $result;
                jsonElement5 = (JsonElement) ((JsonObject) objSend3).get(str2);
                if (jsonElement5 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", (String) null, 8, (DefaultConstructorMarker) null);
            case 7:
                readerCtx = c00191.I$1;
                ctx2 = c00191.I$0;
                frameId4 = (String) c00191.L$0;
                ResultKt.throwOnFailure($result);
                return new Worlds(frameId4, ctx2, readerCtx);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.cap.web.cdp.CdpException */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object install(int ctx, String source, Continuation<? super Unit> continuation) throws CdpException {
        C00171 c00171;
        Object objSend;
        if (continuation instanceof C00171) {
            c00171 = (C00171) continuation;
            if ((c00171.label & Integer.MIN_VALUE) != 0) {
                c00171.label -= Integer.MIN_VALUE;
            } else {
                c00171 = new C00171(continuation);
            }
        } else {
            c00171 = new C00171(continuation);
        }
        Object $result = c00171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00171.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CdpSession cdpSession = this.session;
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                JsonElementBuildersKt.put(builder$iv, "expression", source);
                JsonElementBuildersKt.put(builder$iv, "contextId", Boxing.boxInt(ctx));
                JsonElementBuildersKt.put(builder$iv, "returnByValue", Boxing.boxBoolean(true));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                String str = this.sessionId;
                c00171.label = 1;
                objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuild, str, STEP_TIMEOUT_MS, c00171);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case VoiceCorrectionDb.SCHEMA_VERSION /* 1 */:
                ResultKt.throwOnFailure($result);
                objSend = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonObject r = (JsonObject) objSend;
        Object obj = r.get("exceptionDetails");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject != null) {
            JsonObject it = jsonObject;
            throw new CdpException(0, (String) PageScriptProtocol.INSTANCE.error(it).getFirst(), "Runtime.evaluate", (String) null, 8, (DefaultConstructorMarker) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String str(JsonObject $this$str, String k) {
        Object obj = $this$str.get(k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: int, reason: not valid java name */
    public final Integer m0int(JsonObject $this$int, String k) {
        Object obj = $this$int.get(k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String requestUrl(JsonObject $this$requestUrl) {
        String contentOrNull;
        Object obj = $this$requestUrl.get("request");
        String strTake = null;
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("url") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            strTake = StringsKt.take(contentOrNull, 200);
        }
        return strTake == null ? "" : strTake;
    }

    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mibot/cap/web/cdp/PageScriptRunner$Companion;", "", "<init>", "()V", "STEP_TIMEOUT_MS", "", "TICK_MS", "READ_RESULT_MAX_CHARS", "", "BLOCKED_NETWORK", "", "BLOCKED_NAVIGATION", "CONTEXT_GONE", "Lkotlin/text/Regex;", "getCONTEXT_GONE", "()Lkotlin/text/Regex;", "app_githubDebug"}, k = VoiceCorrectionDb.SCHEMA_VERSION, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getCONTEXT_GONE() {
            return PageScriptRunner.CONTEXT_GONE;
        }
    }
}
