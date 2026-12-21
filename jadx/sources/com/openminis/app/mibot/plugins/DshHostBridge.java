package com.openminis.app.mibot.plugins;

import android.content.Context;
import android.util.Log;
import com.openminis.app.network.NetworkShellEnvironment;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.SpawnSignalMask;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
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
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshHostBridge.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)BU\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u001f\u001a\u00020\bH\u0002J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0006H\u0002J.\u0010\"\u001a\u0004\u0018\u00010\u00012\u0006\u0010#\u001a\u00020\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010%\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001e¨\u0006*"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshHostBridge;", "", "process", "Ljava/lang/Process;", "onNotify", "Lkotlin/Function2;", "", "Lorg/json/JSONObject;", "", "onLog", "Lkotlin/Function1;", "onExit", "", "<init>", "(Ljava/lang/Process;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "writer", "Ljava/io/BufferedWriter;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/CompletableDeferred;", "seq", "Ljava/util/concurrent/atomic/AtomicLong;", "value", "exitCode", "getExitCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "isAlive", "", "()Z", "startReaders", "handleLine", "line", "request", "method", "params", "timeoutMs", "(Ljava/lang/String;Lorg/json/JSONObject;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DshHostBridge {
    private static final String TAG = "DshHost";
    private volatile Integer exitCode;
    private final Function1<Integer, Unit> onExit;
    private final Function1<String, Unit> onLog;
    private final Function2<String, JSONObject, Unit> onNotify;
    private final ConcurrentHashMap<Long, CompletableDeferred<Object>> pending;
    private final Process process;
    private final AtomicLong seq;
    private final BufferedWriter writer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostBridge$request$1, reason: invalid class name */
    /* JADX INFO: compiled from: DshHostBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostBridge", f = "DshHostBridge.kt", i = {0, 0}, l = {79}, m = "request", n = {"this", "id"}, s = {"L$0", "J$0"})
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
            return DshHostBridge.this.request(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostBridge$stop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DshHostBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostBridge", f = "DshHostBridge.kt", i = {0}, l = {84}, m = "stop", n = {"this"}, s = {"L$0"})
    static final class C16201 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16201(Continuation<? super C16201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DshHostBridge.this.stop(this);
        }
    }

    public /* synthetic */ DshHostBridge(Process process, Function2 function2, Function1 function1, Function1 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(process, function2, function1, function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private DshHostBridge(Process process, Function2<? super String, ? super JSONObject, Unit> function2, Function1<? super String, Unit> function1, Function1<? super Integer, Unit> function3) {
        this.process = process;
        this.onNotify = function2;
        this.onLog = function1;
        this.onExit = function3;
        this.writer = new BufferedWriter(new OutputStreamWriter(this.process.getOutputStream(), StandardCharsets.UTF_8));
        this.pending = new ConcurrentHashMap<>();
        this.seq = new AtomicLong(0L);
    }

    public final Integer getExitCode() {
        return this.exitCode;
    }

    public final boolean isAlive() {
        return this.exitCode == null && this.process.isAlive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startReaders() {
        Thread $this$startReaders_u24lambda_u245 = new Thread(new Runnable() { // from class: com.openminis.app.mibot.plugins.DshHostBridge$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                DshHostBridge.startReaders$lambda$4(this.f$0);
            }
        }, "dsh-host-out");
        $this$startReaders_u24lambda_u245.setDaemon(true);
        $this$startReaders_u24lambda_u245.start();
        Thread $this$startReaders_u24lambda_u249 = new Thread(new Runnable() { // from class: com.openminis.app.mibot.plugins.DshHostBridge$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                DshHostBridge.startReaders$lambda$8(this.f$0);
            }
        }, "dsh-host-err");
        $this$startReaders_u24lambda_u249.setDaemon(true);
        $this$startReaders_u24lambda_u249.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReaders$lambda$4(final DshHostBridge this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStream = this$0.process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            Reader inputStreamReader = new InputStreamReader(inputStream, UTF_8);
            TextStreamsKt.forEachLine(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostBridge$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DshHostBridge.startReaders$lambda$4$lambda$1$lambda$0(this.f$0, (String) obj);
                }
            });
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(this$0.process.waitFor()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        int code = ((Number) objM13175constructorimpl).intValue();
        this$0.exitCode = Integer.valueOf(code);
        Iterable iterableValues = this$0.pending.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            CompletableDeferred it = (CompletableDeferred) element$iv;
            it.completeExceptionally(new IllegalStateException("宿主进程已退出（" + code + "）"));
        }
        this$0.pending.clear();
        this$0.onExit.invoke(Integer.valueOf(code));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReaders$lambda$4$lambda$1$lambda$0(DshHostBridge $this_runCatching, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        $this_runCatching.handleLine(line);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startReaders$lambda$8(final DshHostBridge this$0) {
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream errorStream = this$0.process.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            Reader inputStreamReader = new InputStreamReader(errorStream, UTF_8);
            TextStreamsKt.forEachLine(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new Function1() { // from class: com.openminis.app.mibot.plugins.DshHostBridge$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DshHostBridge.startReaders$lambda$8$lambda$7$lambda$6(this.f$0, (String) obj);
                }
            });
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReaders$lambda$8$lambda$7$lambda$6(DshHostBridge $this_runCatching, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $this_runCatching.onLog.invoke("[stderr] " + it);
        return Unit.INSTANCE;
    }

    private final void handleLine(String line) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        String strOptString;
        String t = StringsKt.trim((CharSequence) line).toString();
        if (!StringsKt.startsWith$default(t, "{", false, 2, (Object) null)) {
            if (t.length() > 0) {
                this.onLog.invoke(t);
                return;
            }
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            DshHostBridge dshHostBridge = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(t));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject o = (JSONObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        if (o == null) {
            DshHostBridge $this$handleLine_u24lambda_u2411 = this;
            $this$handleLine_u24lambda_u2411.onLog.invoke(t);
            return;
        }
        if (o.has("id")) {
            String str = "error";
            if ((o.has("result") || o.has("error")) && !o.has("method")) {
                CompletableDeferred<Object> completableDeferredRemove = this.pending.remove(Long.valueOf(o.optLong("id")));
                if (completableDeferredRemove == null) {
                    return;
                }
                if (!o.has("error")) {
                    completableDeferredRemove.complete(o.opt("result"));
                    return;
                }
                JSONObject jSONObjectOptJSONObject = o.optJSONObject("error");
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("message")) != null) {
                    str = strOptString;
                }
                completableDeferredRemove.completeExceptionally(new RuntimeException(str));
                return;
            }
        }
        String m = o.optString("method");
        Intrinsics.checkNotNull(m);
        if (m.length() > 0) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                DshHostBridge $this$handleLine_u24lambda_u2412 = this;
                $this$handleLine_u24lambda_u2412.onNotify.invoke(m, o.optJSONObject("params"));
                objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
            if (it != null) {
                Log.w(TAG, "notify " + m + ": " + it.getMessage());
            }
        }
    }

    public static /* synthetic */ Object request$default(DshHostBridge dshHostBridge, String str, JSONObject jSONObject, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        JSONObject jSONObject2 = jSONObject;
        if ((i & 4) != 0) {
            j = 30000;
        }
        return dshHostBridge.request(str, jSONObject2, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object request(String method, JSONObject params, long timeoutMs, Continuation<Object> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        DshHostBridge dshHostBridge;
        long id;
        long id2;
        Object objWithTimeout;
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
                dshHostBridge = this;
                id = dshHostBridge.seq.incrementAndGet();
                CompletableDeferred<Object> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                dshHostBridge.pending.put(Boxing.boxLong(id), completableDeferredCompletableDeferred$default);
                JSONObject msg = new JSONObject().put("jsonrpc", "2.0").put("id", id).put("method", method);
                if (params != null) {
                    msg.put("params", params);
                }
                try {
                    synchronized (dshHostBridge.writer) {
                        dshHostBridge.writer.write(msg.toString());
                        dshHostBridge.writer.write(StringUtils.LF);
                        dshHostBridge.writer.flush();
                        Unit unit = Unit.INSTANCE;
                    }
                    try {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(completableDeferredCompletableDeferred$default, null);
                        anonymousClass2.L$0 = dshHostBridge;
                        anonymousClass2.J$0 = id;
                        anonymousClass2.label = 1;
                        objWithTimeout = TimeoutKt.withTimeout(timeoutMs, anonymousClass3, anonymousClass2);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        dshHostBridge.pending.remove(Boxing.boxLong(id));
                        return objWithTimeout;
                    } catch (Throwable th) {
                        th = th;
                        id2 = id;
                        dshHostBridge.pending.remove(Boxing.boxLong(id2));
                        throw th;
                    }
                } catch (Exception e) {
                    dshHostBridge.pending.remove(Boxing.boxLong(id));
                    throw e;
                }
            case 1:
                id2 = anonymousClass2.J$0;
                dshHostBridge = (DshHostBridge) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    id = id2;
                    objWithTimeout = $result;
                    dshHostBridge.pending.remove(Boxing.boxLong(id));
                    return objWithTimeout;
                } catch (Throwable th2) {
                    th = th2;
                    dshHostBridge.pending.remove(Boxing.boxLong(id2));
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.plugins.DshHostBridge$request$3, reason: invalid class name */
    /* JADX INFO: compiled from: DshHostBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.plugins.DshHostBridge$request$3", f = "DshHostBridge.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ CompletableDeferred<Object> $d;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(CompletableDeferred<Object> completableDeferred, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$d = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$d, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwait = this.$d.await(this);
                    return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object stop(Continuation<? super Unit> continuation) throws InterruptedException {
        C16201 c16201;
        DshHostBridge dshHostBridge;
        Object objRequest$default;
        int i;
        DshHostBridge $this$stop_u24lambda_u2417;
        DshHostBridge dshHostBridge2;
        Throwable th;
        if (continuation instanceof C16201) {
            c16201 = (C16201) continuation;
            if ((c16201.label & Integer.MIN_VALUE) != 0) {
                c16201.label -= Integer.MIN_VALUE;
            } else {
                c16201 = new C16201(continuation);
            }
        } else {
            c16201 = new C16201(continuation);
        }
        Object $result = c16201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16201.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                dshHostBridge = this;
                if (dshHostBridge.isAlive()) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        DshHostBridge $this$stop_u24lambda_u2415 = dshHostBridge;
                        c16201.L$0 = dshHostBridge;
                        c16201.label = 1;
                        objRequest$default = request$default($this$stop_u24lambda_u2415, "shutdown", null, 4000L, c16201, 2, null);
                        if (objRequest$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Result.m13175constructorimpl(objRequest$default);
                    } catch (Throwable th2) {
                        th = th2;
                        dshHostBridge2 = dshHostBridge;
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                        dshHostBridge = dshHostBridge2;
                    }
                    break;
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    $this$stop_u24lambda_u2417 = dshHostBridge;
                    synchronized ($this$stop_u24lambda_u2417.writer) {
                        $this$stop_u24lambda_u2417.writer.close();
                        Unit unit = Unit.INSTANCE;
                    }
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                for (i = 0; i < 20; i++) {
                    if (dshHostBridge.process.isAlive()) {
                        Thread.sleep(50L);
                    }
                }
                if (dshHostBridge.process.isAlive()) {
                    dshHostBridge.process.destroyForcibly();
                }
                return Unit.INSTANCE;
            case 1:
                dshHostBridge2 = (DshHostBridge) c16201.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    dshHostBridge = dshHostBridge2;
                    objRequest$default = $result;
                    Result.m13175constructorimpl(objRequest$default);
                    break;
                } catch (Throwable th4) {
                    th = th4;
                    Result.Companion companion5 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                    dshHostBridge = dshHostBridge2;
                }
                Result.Companion companion6 = Result.INSTANCE;
                $this$stop_u24lambda_u2417 = dshHostBridge;
                synchronized ($this$stop_u24lambda_u2417.writer) {
                    $this$stop_u24lambda_u2417.writer.close();
                    Unit unit2 = Unit.INSTANCE;
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    while (i < 20) {
                        if (dshHostBridge.process.isAlive()) {
                            Thread.sleep(50L);
                        }
                    }
                    if (dshHostBridge.process.isAlive()) {
                        dshHostBridge.process.destroyForcibly();
                    }
                    return Unit.INSTANCE;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: compiled from: DshHostBridge.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshHostBridge$Companion;", "", "<init>", "()V", "TAG", "", "spawn", "Lcom/openminis/app/mibot/plugins/DshHostBridge;", "ctx", "Landroid/content/Context;", "shellCommand", "onNotify", "Lkotlin/Function2;", "Lorg/json/JSONObject;", "", "onLog", "Lkotlin/Function1;", "onExit", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DshHostBridge spawn(Context ctx, String shellCommand, Function2<? super String, ? super JSONObject, Unit> onNotify, Function1<? super String, Unit> onLog, Function1<? super Integer, Unit> onExit) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(shellCommand, "shellCommand");
            Intrinsics.checkNotNullParameter(onNotify, "onNotify");
            Intrinsics.checkNotNullParameter(onLog, "onLog");
            Intrinsics.checkNotNullParameter(onExit, "onExit");
            if (!PRootKernel.INSTANCE.isBooted()) {
                throw new IllegalStateException("PRootKernel must be booted".toString());
            }
            ProcessBuilder pb = new ProcessBuilder(PRootKernel.INSTANCE.buildProotCommand(shellCommand));
            pb.redirectErrorStream(false);
            Map<String, String> mapEnvironment = pb.environment();
            Intrinsics.checkNotNull(mapEnvironment);
            mapEnvironment.put("PROOT_TMP_DIR", PRootKernel.INSTANCE.getProotTmpDir$app_githubDebug(ctx).getAbsolutePath());
            if (PRootKernel.INSTANCE.getNativeLibDir().length() > 0) {
                mapEnvironment.put("LD_LIBRARY_PATH", PRootKernel.INSTANCE.getNativeLibDir());
            }
            if (PRootKernel.INSTANCE.getProotLoaderPath().length() > 0) {
                mapEnvironment.put("PROOT_LOADER", PRootKernel.INSTANCE.getProotLoaderPath());
            }
            if (PRootKernel.INSTANCE.getProotLoader32Path().length() > 0) {
                mapEnvironment.put("PROOT_LOADER_32", PRootKernel.INSTANCE.getProotLoader32Path());
            }
            for (Map.Entry<String, String> entry : PRootKernel.INSTANCE.getCustomEnvironment().entrySet()) {
                String k = entry.getKey();
                String v = entry.getValue();
                mapEnvironment.put(k, v);
            }
            mapEnvironment.putAll(NetworkShellEnvironment.INSTANCE.proxyVariables());
            Process p = SpawnSignalMask.INSTANCE.start(pb);
            DshHostBridge it = new DshHostBridge(p, onNotify, onLog, onExit, null);
            it.startReaders();
            return it;
        }
    }
}
