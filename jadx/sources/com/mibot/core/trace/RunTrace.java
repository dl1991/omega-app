package com.mibot.core.trace;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.InferenceProtocol;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import com.mibot.core.record.RunSink;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.Verb;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import io.opentelemetry.proto.trace.v1.Span;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okio.ByteString;

/* JADX INFO: compiled from: RunTrace.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001gB\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0014H\u0002J\u001a\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00142\b\b\u0002\u0010+\u001a\u00020\u000eH\u0002Jn\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u001d2\u0016\u00100\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0006\u0012\u0004\u0018\u000102012\b\u00103\u001a\u0004\u0018\u00010\u001a2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u001e2\u001c\u00106\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020-07\u0012\u0006\u0012\u0004\u0018\u00010801H\u0080@¢\u0006\u0004\b9\u0010:JG\u0010;\u001a\u0004\u0018\u00010\u00142\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u001e2\b\b\u0002\u0010@\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020CH\u0000¢\u0006\u0002\bDJ0\u0010E\u001a\u0004\u0018\u00010\u00142\u0006\u0010<\u001a\u00020=2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u001e2\u0006\u0010@\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u001aH\u0002J\u001d\u0010H\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0005H\u0000¢\u0006\u0002\bJJQ\u0010+\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00142\u0006\u0010K\u001a\u00020\u001a2\b\u0010L\u001a\u0004\u0018\u00010\u00052\b\u0010M\u001a\u0004\u0018\u00010\u00052\b\u0010N\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010O\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010PH\u0000¢\u0006\u0004\bR\u0010SJ-\u0010T\u001a\u00020(2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u000eH\u0000¢\u0006\u0002\bWJ*\u0010X\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u001a2\b\u0010V\u001a\u0004\u0018\u00010\u001a2\u0006\u0010@\u001a\u00020\u000eH\u0002J\u0010\u0010Y\u001a\u00020(2\u0006\u0010Z\u001a\u00020[H\u0016J(\u0010\\\u001a\u00020\u00142\u0006\u0010U\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010]\u001a\u00020^2\u0006\u0010@\u001a\u00020\u000eH\u0002J3\u0010_\u001a\u00020(2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\ba\u0010bJ\u0014\u0010c\u001a\u00020\u001a2\n\u0010Z\u001a\u00060\u000bj\u0002`\fH\u0002J.\u0010d\u001a\u0004\u0018\u0001He\"\u0004\b\u0000\u0010e2\b\u0010.\u001a\u0004\u0018\u00010\u000e2\f\u00106\u001a\b\u0012\u0004\u0012\u0002He0PH\u0082\b¢\u0006\u0002\u0010fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0004\u0012\u00020\u00140\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u001b\u001a \u0012\u0004\u0012\u00020\u001d\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00190\u001e0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/mibot/core/trace/RunTrace;", "Lcom/mibot/core/record/RunSink;", "archive", "Lcom/mibot/core/trace/TraceArchive;", "byteLimit", "", "<init>", "(Lcom/mibot/core/trace/TraceArchive;I)V", "getArchive$core", "()Lcom/mibot/core/trace/TraceArchive;", "writeFailure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failedWriteStep", "", "Ljava/lang/Long;", "wallStart", "tickStart", "nowNanos", "root", "Lcom/mibot/core/trace/LocalSpan;", "pending", "", "toolSpans", "", "Lkotlin/Pair;", "", "previous", "Ljava/util/IdentityHashMap;", "Lcom/mibot/core/model/ChatModel;", "", "attempts", "toolsOpened", "", "outcome", "count", "bytes", "truncated", "recording", "checkpoint", "", "span", "seal", "end", "modelCall", "Lcom/mibot/core/model/ModelReply;", "step", "model", "verb", "Lkotlin/Function1;", "Lcom/mibot/core/tool/Verb;", "change", "messages", "Lcom/mibot/core/model/Message;", "block", "Lkotlin/coroutines/Continuation;", "", "modelCall$core", "(ILcom/mibot/core/model/ChatModel;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "begin", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/trace/TraceCall;", ChatSearchUnits.BODY, "Lkotlinx/serialization/json/JsonObject;", RootControl.KEY_START, "provider", "protocol", "Lcom/mibot/core/model/InferenceProtocol;", "begin$core", "beginPrepared", "blocks", "Lcom/mibot/core/trace/RequestBlock;", "httpStatus", "code", "httpStatus$core", NotificationCompat.CATEGORY_STATUS, "input", "cached", "output", "replyText", "Lkotlin/Function0;", "Lcom/mibot/core/trace/CapturedReply;", "end$core", "(Lcom/mibot/core/trace/LocalSpan;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "toolStarted", HintConstants.AUTOFILL_HINT_NAME, "callId", "toolStarted$core", "tool", NotificationCompat.CATEGORY_EVENT, "e", "Lcom/mibot/core/record/RunEvent;", "child", "kind", "Lio/opentelemetry/proto/trace/v1/Span$SpanKind;", RunFacts.LEGACY_FINISH, HelperHandoff.KEY_REASON, "finish$core", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "failureReason", "record", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/Long;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "SpanLimitReached", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunTrace implements RunSink {
    private final TraceArchive archive;
    private final Map<Integer, Long> attempts;
    private final int byteLimit;
    private int bytes;
    private int count;
    private Long failedWriteStep;
    private String outcome;
    private final Set<LocalSpan> pending;
    private final IdentityHashMap<ChatModel, List<Pair<String, String>>> previous;
    private volatile boolean recording;
    private final LocalSpan root;
    private final long tickStart;
    private final Map<Pair<Integer, String>, LocalSpan> toolSpans;
    private boolean toolsOpened;
    private boolean truncated;
    private final long wallStart;
    private Exception writeFailure;

    /* JADX INFO: compiled from: RunTrace.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/mibot/core/trace/RunTrace$SpanLimitReached;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class SpanLimitReached extends Exception {
    }

    public RunTrace(TraceArchive archive, int byteLimit) {
        Intrinsics.checkNotNullParameter(archive, "archive");
        this.archive = archive;
        this.byteLimit = byteLimit;
        this.wallStart = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.tickStart = System.nanoTime();
        this.root = new LocalSpan(LocalSpan.INSTANCE.randomId(16), "invoke_agent Omega", null, null, null, nowNanos(), 28, null).setAttribute("gen_ai.operation.name", "invoke_agent").setAttribute("mika.status", RcloneChunkedUpload.PARTIAL_SUFFIX).setAttribute("mika.trace.format_version", 2L);
        this.pending = new LinkedHashSet();
        this.toolSpans = new LinkedHashMap();
        this.previous = new IdentityHashMap<>();
        this.attempts = new LinkedHashMap();
        this.recording = true;
        checkpoint(this.root);
    }

    /* JADX INFO: renamed from: getArchive$core, reason: from getter */
    public final TraceArchive getArchive() {
        return this.archive;
    }

    @Override // com.mibot.core.record.RunSink
    public void media(int mediaId, byte[] png) {
        RunSink.DefaultImpls.media(this, mediaId, png);
    }

    private final long nowNanos() {
        return this.wallStart + (System.nanoTime() - this.tickStart);
    }

    private final void checkpoint(LocalSpan span) {
        this.archive.store$core(LocalSpan.snapshot$default(span, 0L, 1, null));
    }

    static /* synthetic */ void seal$default(RunTrace runTrace, LocalSpan localSpan, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = runTrace.nowNanos();
        }
        runTrace.seal(localSpan, j);
    }

    private final void seal(LocalSpan span, long end) {
        try {
            this.archive.store$core(span.snapshot(end));
        } catch (Exception e) {
            if (this.writeFailure == null) {
                this.writeFailure = e;
                this.failedWriteStep = span.getStep();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.mibot.core.model.ModelReply] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final Object modelCall$core(int step, ChatModel model, Function1<? super String, ? extends Verb> function1, String change, List<Message> list, Function1<? super Continuation<? super ModelReply>, ? extends Object> function2, Continuation<? super ModelReply> continuation) {
        RunTrace$modelCall$1 runTrace$modelCall$1;
        TraceCall scope;
        Ref.ObjectRef reply;
        Object objWithContext;
        Ref.ObjectRef reply2;
        if (continuation instanceof RunTrace$modelCall$1) {
            runTrace$modelCall$1 = (RunTrace$modelCall$1) continuation;
            if ((runTrace$modelCall$1.label & Integer.MIN_VALUE) != 0) {
                runTrace$modelCall$1.label -= Integer.MIN_VALUE;
            } else {
                runTrace$modelCall$1 = new RunTrace$modelCall$1(this, continuation);
            }
        } else {
            runTrace$modelCall$1 = new RunTrace$modelCall$1(this, continuation);
        }
        RunTrace$modelCall$1 runTrace$modelCall$2 = runTrace$modelCall$1;
        Object $result = runTrace$modelCall$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Ref.ObjectRef objectRef = runTrace$modelCall$2.label;
        try {
            switch (objectRef) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!this.recording) {
                        runTrace$modelCall$2.label = 1;
                        Object objInvoke = function2.invoke(runTrace$modelCall$2);
                        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                    }
                    scope = new TraceCall(this, step, model, function1, change, list);
                    Ref.ObjectRef reply3 = new Ref.ObjectRef();
                    Ref.ObjectRef status = new Ref.ObjectRef();
                    status.element = "error";
                    try {
                        RunTrace$modelCall$2 runTrace$modelCall$3 = new RunTrace$modelCall$2(function2, null);
                        runTrace$modelCall$2.L$0 = scope;
                        runTrace$modelCall$2.L$1 = reply3;
                        runTrace$modelCall$2.L$2 = status;
                        runTrace$modelCall$2.label = 2;
                        objWithContext = BuildersKt.withContext(scope, runTrace$modelCall$3, runTrace$modelCall$2);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        reply2 = reply3;
                        reply = status;
                        reply2.element = (ModelReply) objWithContext;
                        reply.element = "ok";
                        scope.finish((String) reply.element, (ModelReply) reply2.element);
                        return objWithContext;
                    } catch (CancellationException e) {
                        e = e;
                        reply = status;
                        reply.element = RemoteStatus.CANCELLED;
                        throw e;
                    } catch (Throwable th) {
                        e = th;
                        objectRef = status;
                        scope.finish((String) objectRef.element, (ModelReply) reply3.element);
                        throw e;
                    }
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                case 2:
                    reply = (Ref.ObjectRef) runTrace$modelCall$2.L$2;
                    reply2 = (Ref.ObjectRef) runTrace$modelCall$2.L$1;
                    scope = (TraceCall) runTrace$modelCall$2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objWithContext = $result;
                        reply2.element = (ModelReply) objWithContext;
                        reply.element = "ok";
                        scope.finish((String) reply.element, (ModelReply) reply2.element);
                        return objWithContext;
                    } catch (CancellationException e2) {
                        e = e2;
                        reply.element = RemoteStatus.CANCELLED;
                        throw e;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            e = th2;
        }
    }

    public static /* synthetic */ LocalSpan begin$core$default(RunTrace runTrace, TraceCall traceCall, JsonObject jsonObject, List list, long j, String str, InferenceProtocol inferenceProtocol, int i, Object obj) {
        long jCurrentTimeMillis;
        if ((i & 8) == 0) {
            jCurrentTimeMillis = j;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return runTrace.begin$core(traceCall, jsonObject, list, jCurrentTimeMillis, str, inferenceProtocol);
    }

    public final LocalSpan begin$core(TraceCall call, JsonObject body, List<Message> messages, long start, String provider, InferenceProtocol protocol) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        if (!this.recording) {
            return null;
        }
        try {
            return beginPrepared(call, TracePayload.INSTANCE.blocks(body, messages, call.getVerb(), protocol), start, provider);
        } catch (Exception e) {
            finish$core("capture_error", Long.valueOf(call.getStep()), "request");
            return null;
        } catch (StackOverflowError e2) {
            finish$core("capture_error", Long.valueOf(call.getStep()), "request");
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x03f8 A[Catch: all -> 0x040c, TryCatch #7 {, blocks: (B:4:0x0005, B:7:0x001a, B:9:0x001e, B:12:0x002a, B:13:0x002c, B:15:0x0057, B:17:0x006e, B:23:0x007e, B:27:0x00cb, B:32:0x0102, B:33:0x0107, B:34:0x0122, B:36:0x0128, B:37:0x0147, B:85:0x02bb, B:86:0x02ca, B:88:0x02d0, B:92:0x0308, B:94:0x031e, B:96:0x0331, B:130:0x03f0, B:132:0x03f8, B:135:0x03ff, B:137:0x0405, B:104:0x036f, B:107:0x0376, B:112:0x037c, B:116:0x039a, B:127:0x03dd, B:91:0x0307, B:117:0x03ae, B:55:0x01ca, B:57:0x01d0, B:60:0x01dc, B:62:0x01e2, B:63:0x0203, B:65:0x0209, B:66:0x022a, B:68:0x0244, B:70:0x024c, B:82:0x0291, B:84:0x02b1, B:73:0x0259, B:74:0x025d, B:76:0x0263, B:40:0x0160, B:41:0x0179, B:43:0x017f, B:48:0x01ab, B:50:0x01af, B:51:0x01b4), top: B:154:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:135:0x03ff A[Catch: all -> 0x040c, TryCatch #7 {, blocks: (B:4:0x0005, B:7:0x001a, B:9:0x001e, B:12:0x002a, B:13:0x002c, B:15:0x0057, B:17:0x006e, B:23:0x007e, B:27:0x00cb, B:32:0x0102, B:33:0x0107, B:34:0x0122, B:36:0x0128, B:37:0x0147, B:85:0x02bb, B:86:0x02ca, B:88:0x02d0, B:92:0x0308, B:94:0x031e, B:96:0x0331, B:130:0x03f0, B:132:0x03f8, B:135:0x03ff, B:137:0x0405, B:104:0x036f, B:107:0x0376, B:112:0x037c, B:116:0x039a, B:127:0x03dd, B:91:0x0307, B:117:0x03ae, B:55:0x01ca, B:57:0x01d0, B:60:0x01dc, B:62:0x01e2, B:63:0x0203, B:65:0x0209, B:66:0x022a, B:68:0x0244, B:70:0x024c, B:82:0x0291, B:84:0x02b1, B:73:0x0259, B:74:0x025d, B:76:0x0263, B:40:0x0160, B:41:0x0179, B:43:0x017f, B:48:0x01ab, B:50:0x01af, B:51:0x01b4), top: B:154:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0404  */
    /* JADX WARN: Multi-variable type inference failed */
    private final synchronized LocalSpan beginPrepared(TraceCall call, List<RequestBlock> blocks, long start, String provider) {
        LocalSpan localSpanChild;
        Long l;
        Long l2;
        LocalSpan localSpan;
        Exception exc;
        TraceDiskFull traceDiskFull;
        String block;
        TraceDiskFull traceDiskFull2;
        long jLongValue;
        Object next;
        int iIntValue;
        String path;
        boolean z;
        LocalSpan localSpan2;
        Long lValueOf = Long.valueOf(call.getStep());
        localSpanChild = null;
        if (this.recording) {
            if (this.writeFailure != null) {
                finish$core$default(this, null, null, null, 7, null);
            } else {
                try {
                    try {
                        try {
                            l = lValueOf;
                            try {
                                try {
                                    localSpanChild = child("chat " + TracePayload.INSTANCE.label(call.getModel().getName()), call.getStep(), Span.SpanKind.SPAN_KIND_CLIENT, start);
                                    Long l3 = this.attempts.get(Integer.valueOf(call.getStep()));
                                    if (l3 != null) {
                                        try {
                                            jLongValue = l3.longValue();
                                        } catch (Exception e) {
                                            exc = e;
                                            l2 = l;
                                            localSpan = null;
                                        }
                                    } else {
                                        jLongValue = 0;
                                    }
                                    long j = jLongValue + 1;
                                    this.attempts.put(Integer.valueOf(call.getStep()), Long.valueOf(j));
                                    localSpanChild.setAttribute("gen_ai.operation.name", "chat").setAttribute("gen_ai.request.model", TracePayload.INSTANCE.label(call.getModel().getName())).setAttribute("mika.attempt", j).setAttribute("mika.request.captured", true);
                                    localSpanChild.setAttribute("gen_ai.provider.name", provider);
                                    String[] strArr = new String[2];
                                    String str = "tools_opened";
                                    if (!this.toolsOpened) {
                                        str = null;
                                    }
                                    strArr[0] = str;
                                    strArr[1] = call.takeChange();
                                    String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ",", null, null, 0, null, null, 62, null);
                                    if (strJoinToString$default.length() > 0) {
                                        localSpanChild.setAttribute("mika.context.change", strJoinToString$default);
                                    }
                                    this.toolsOpened = false;
                                    List<RequestBlock> list = blocks;
                                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                    for (RequestBlock requestBlock : list) {
                                        arrayList.add(TuplesKt.to(requestBlock.getPath(), requestBlock.getDigest()));
                                        j = j;
                                    }
                                    ArrayList arrayList2 = arrayList;
                                    List<Pair<String, String>> listPut = this.previous.put(call.getModel(), arrayList2);
                                    if (listPut == null) {
                                        iIntValue = 0;
                                    } else {
                                        Iterator<Integer> it = RangesKt.until(0, Math.min(listPut.size(), blocks.size())).iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it.next();
                                            int iIntValue2 = ((Number) next).intValue();
                                            String str2 = strJoinToString$default;
                                            if (!Intrinsics.areEqual(listPut.get(iIntValue2), arrayList2.get(iIntValue2))) {
                                                break;
                                            }
                                            strJoinToString$default = str2;
                                        }
                                        Integer num = (Integer) next;
                                        iIntValue = num != null ? num.intValue() : Math.min(listPut.size(), blocks.size());
                                    }
                                    if (listPut == null) {
                                        path = "first";
                                    } else if (iIntValue == blocks.size() && iIntValue == listPut.size()) {
                                        path = "same";
                                    } else if (iIntValue == listPut.size()) {
                                        path = "append " + blocks.get(iIntValue).getPath();
                                    } else if (iIntValue == blocks.size()) {
                                        path = "removed " + ((Object) listPut.get(iIntValue).getFirst());
                                    } else {
                                        if (!Intrinsics.areEqual(listPut.get(iIntValue).getFirst(), blocks.get(iIntValue).getPath())) {
                                            ArrayList arrayList3 = arrayList2;
                                            if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                                                z = true;
                                            } else {
                                                Iterator it2 = arrayList3.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        z = true;
                                                        break;
                                                    }
                                                    ArrayList arrayList4 = arrayList2;
                                                    ArrayList arrayList5 = arrayList3;
                                                    if (Intrinsics.areEqual(((Pair) it2.next()).getFirst(), listPut.get(iIntValue).getFirst())) {
                                                        z = false;
                                                        break;
                                                    }
                                                    arrayList2 = arrayList4;
                                                    arrayList3 = arrayList5;
                                                }
                                            }
                                            if (z) {
                                                path = "removed " + ((Object) listPut.get(iIntValue).getFirst());
                                            }
                                        }
                                        path = blocks.get(iIntValue).getPath();
                                    }
                                    String str3 = path;
                                    localSpanChild.setAttribute("mika.context.first_changed_block", str3);
                                    ArrayList arrayList6 = new ArrayList();
                                    Iterator<RequestBlock> it3 = blocks.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            this.bytes += this.archive.writeBody$core(localSpanChild.getId(), arrayList6);
                                            checkpoint(localSpanChild);
                                            break;
                                        }
                                        RequestBlock next2 = it3.next();
                                        byte[] bytes = next2.getText().getBytes(Charsets.UTF_8);
                                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                        String strHex = ByteString.Companion.of$default(ByteString.INSTANCE, bytes, 0, 0, 3, null).sha256().hex();
                                        String str4 = str3;
                                        List<Pair<String, String>> list2 = listPut;
                                        if (this.bytes + (this.archive.hasBlock$core(strHex) ? 0 : bytes.length) + ((arrayList6.size() + 1) * 192) > this.byteLimit) {
                                            try {
                                                localSpanChild.setAttribute("mika.status", "truncated");
                                                localSpan2 = null;
                                                arrayList6.add(new BodyPart(next2.getPath(), null, true, "run_body_limit"));
                                                this.bytes += this.archive.writeBody$core(localSpanChild.getId(), arrayList6);
                                                checkpoint(localSpanChild);
                                                finish$core("run_body_limit", Long.valueOf(call.getStep()), next2.getPath());
                                                localSpanChild = null;
                                                break;
                                            } catch (Exception e2) {
                                                e = e2;
                                                localSpan2 = null;
                                                exc = e;
                                                localSpan = localSpan2;
                                                l2 = l;
                                                String strFailureReason = failureReason(exc);
                                                if (exc instanceof TraceDiskFull) {
                                                    traceDiskFull2 = (TraceDiskFull) exc;
                                                } else {
                                                    traceDiskFull = localSpan;
                                                }
                                                if (traceDiskFull != 0) {
                                                    traceDiskFull = traceDiskFull2;
                                                    block = traceDiskFull.getBlock();
                                                } else {
                                                    traceDiskFull = traceDiskFull2;
                                                    block = localSpan;
                                                }
                                                finish$core(strFailureReason, l2, block);
                                                localSpanChild = localSpan;
                                            } catch (StackOverflowError e3) {
                                                e = e3;
                                                finish$core$default(this, "capture_error", l, null, 4, null);
                                                localSpanChild = null;
                                            }
                                        } else {
                                            int i = iIntValue;
                                            localSpan2 = null;
                                            if (next2.getTruncation() != null) {
                                                try {
                                                    this.truncated = true;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                }
                                            }
                                            this.bytes += this.archive.putBlock$core(strHex, bytes, next2.getPath());
                                            arrayList6.add(new BodyPart(next2.getPath(), strHex, next2.getTruncation() != null, next2.getTruncation()));
                                            str3 = str4;
                                            iIntValue = i;
                                            listPut = list2;
                                        }
                                        e = e4;
                                        exc = e;
                                        localSpan = localSpan2;
                                        l2 = l;
                                        String strFailureReason2 = failureReason(exc);
                                        if (exc instanceof TraceDiskFull) {
                                            traceDiskFull2 = (TraceDiskFull) exc;
                                        } else {
                                            traceDiskFull = localSpan;
                                        }
                                        if (traceDiskFull != 0) {
                                            traceDiskFull = traceDiskFull2;
                                            block = traceDiskFull.getBlock();
                                        } else {
                                            traceDiskFull = traceDiskFull2;
                                            block = localSpan;
                                        }
                                        finish$core(strFailureReason2, l2, block);
                                        localSpanChild = localSpan;
                                    }
                                } catch (Exception e5) {
                                    exc = e5;
                                    l2 = l;
                                    localSpan = null;
                                }
                            } catch (StackOverflowError e6) {
                                e = e6;
                            }
                        } catch (Exception e7) {
                            exc = e7;
                            l2 = lValueOf;
                            localSpan = null;
                        }
                    } catch (Exception e8) {
                        l2 = lValueOf;
                        localSpan = null;
                        exc = e8;
                    }
                } catch (StackOverflowError e9) {
                    l = lValueOf;
                }
            }
        }
        return localSpanChild;
    }

    public final synchronized void httpStatus$core(LocalSpan span, int code) {
        Intrinsics.checkNotNullParameter(span, "span");
        if (this.pending.contains(span)) {
            span.setAttribute("http.response.status_code", code);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void end$core$default(RunTrace runTrace, LocalSpan localSpan, String str, Integer num, Integer num2, Integer num3, Function0 function0, int i, Object obj) {
        Function0 function1;
        if ((i & 32) == 0) {
            function1 = function0;
        } else {
            function1 = null;
        }
        runTrace.end$core(localSpan, str, num, num2, num3, function1);
    }

    public final synchronized void end$core(LocalSpan span, String status, Integer input, Integer cached, Integer output, Function0<CapturedReply> replyText) {
        byte[] saved;
        Intrinsics.checkNotNullParameter(status, "status");
        if (span != null && this.recording && this.pending.contains(span)) {
            Long step$iv = span.getStep();
            if (this.recording) {
                if (this.writeFailure != null) {
                    finish$core$default(this, null, null, null, 7, null);
                } else {
                    if (input != null) {
                        try {
                            int it = input.intValue();
                            span.setAttribute("gen_ai.usage.input_tokens", it);
                        } catch (Exception e$iv) {
                            String strFailureReason = failureReason(e$iv);
                            TraceDiskFull traceDiskFull = e$iv instanceof TraceDiskFull ? (TraceDiskFull) e$iv : null;
                            finish$core(strFailureReason, step$iv, traceDiskFull != null ? traceDiskFull.getBlock() : null);
                        } catch (StackOverflowError e) {
                            finish$core$default(this, "capture_error", step$iv, null, 4, null);
                        }
                    }
                    if (cached != null) {
                        int it2 = cached.intValue();
                        span.setAttribute("gen_ai.usage.cache_read.input_tokens", it2);
                    }
                    if (output != null) {
                        int it3 = output.intValue();
                        span.setAttribute("gen_ai.usage.output_tokens", it3);
                    }
                    if (replyText != null) {
                        CapturedReply reply = replyText.invoke();
                        byte[] data = reply.getText().getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(data, "getBytes(...)");
                        boolean fits = this.bytes + data.length <= this.byteLimit;
                        String reason = fits ? reply.getTruncation() : "run_body_limit";
                        if (reason != null) {
                            this.truncated = true;
                            span.setAttribute("mika.trace.reply_truncation", reason);
                        }
                        if (fits) {
                            saved = data;
                        } else {
                            saved = "[truncated]".getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(saved, "getBytes(...)");
                        }
                        this.archive.writeReply$core(span.getId(), saved);
                        this.bytes += saved.length;
                    }
                    span.setAttribute("mika.status", status);
                    if (Intrinsics.areEqual(status, "error")) {
                        span.error();
                    }
                    this.pending.remove(span);
                    seal$default(this, span, 0L, 2, null);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    public final synchronized void toolStarted$core(int step, String name, String callId, long start) {
        try {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(callId, "callId");
            Long step$iv = Long.valueOf(step);
            if (this.recording) {
                if (this.writeFailure != null) {
                    finish$core$default(this, null, null, null, 7, null);
                } else {
                    try {
                        try {
                            LocalSpan span = tool(step, name, callId, start);
                            this.toolSpans.put(TuplesKt.to(Integer.valueOf(step), callId), span);
                            checkpoint(span);
                            Unit unit = Unit.INSTANCE;
                        } catch (Exception e$iv) {
                            String strFailureReason = failureReason(e$iv);
                            TraceDiskFull traceDiskFull = e$iv instanceof TraceDiskFull ? (TraceDiskFull) e$iv : null;
                            finish$core(strFailureReason, step$iv, traceDiskFull != null ? traceDiskFull.getBlock() : null);
                        }
                    } catch (StackOverflowError e) {
                        finish$core$default(this, "capture_error", step$iv, null, 4, null);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final LocalSpan tool(int step, String name, String callId, long start) throws SpanLimitReached {
        String safeName = TracePayload.INSTANCE.label(name);
        LocalSpan $this$tool_u24lambda_u2412 = child("execute_tool " + safeName, step, Span.SpanKind.SPAN_KIND_INTERNAL, start);
        $this$tool_u24lambda_u2412.setAttribute("gen_ai.operation.name", "execute_tool");
        $this$tool_u24lambda_u2412.setAttribute("gen_ai.tool.name", safeName);
        if (callId != null) {
            $this$tool_u24lambda_u2412.setAttribute("gen_ai.tool.call.id", TracePayload.INSTANCE.label(callId));
        }
        return $this$tool_u24lambda_u2412;
    }

    @Override // com.mibot.core.record.RunSink
    public synchronized void event(RunEvent e) {
        LocalSpan olVar;
        Object objM13175constructorimpl;
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(e, "e");
        RunEvent.ToolResult toolResult = e instanceof RunEvent.ToolResult ? (RunEvent.ToolResult) e : null;
        Long step$iv = toolResult != null ? Long.valueOf(toolResult.getStep()) : null;
        if (this.recording) {
            if (this.writeFailure != null) {
                finish$core$default(this, null, null, null, 7, null);
            } else {
                try {
                    try {
                        boolean z = true;
                        if (e instanceof RunEvent.ToolResult) {
                            if (Intrinsics.areEqual(((RunEvent.ToolResult) e).getSource(), "model")) {
                                String it = ((RunEvent.ToolResult) e).getCallId();
                                if (it == null || (olVar = this.toolSpans.remove(TuplesKt.to(Integer.valueOf(((RunEvent.ToolResult) e).getStep()), it))) == null) {
                                    olVar = tool(((RunEvent.ToolResult) e).getStep(), ((RunEvent.ToolResult) e).getTool(), ((RunEvent.ToolResult) e).getCallId(), ((RunEvent.ToolResult) e).getAtMs() - ((RunEvent.ToolResult) e).getDurationMs());
                                }
                                LocalSpan span = olVar;
                                span.setAttribute("mika.tool.duration_ms", ((RunEvent.ToolResult) e).getDurationMs());
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    RunTrace runTrace = this;
                                    JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(((RunEvent.ToolResult) e).getResultJson())).get((Object) "ok");
                                    objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf((jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? false : Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) false)));
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    objM13175constructorimpl = false;
                                }
                                if (!((Boolean) objM13175constructorimpl).booleanValue() && !new Regex("^\\{\\s*\"ok\"\\s*:\\s*false\\b").containsMatchIn(((RunEvent.ToolResult) e).getResultJson())) {
                                    z = false;
                                }
                                boolean failed = z;
                                span.setAttribute("mika.status", failed ? "error" : "ok");
                                if (failed) {
                                    span.error();
                                }
                                seal(span, TimeUnit.MILLISECONDS.toNanos(((RunEvent.ToolResult) e).getAtMs()));
                                this.pending.remove(span);
                            }
                        } else if (e instanceof RunEvent.State) {
                            if (Intrinsics.areEqual(((RunEvent.State) e).getName(), "tools_opened")) {
                                this.toolsOpened = true;
                            }
                        } else if (e instanceof RunEvent.TaskEnded) {
                            this.outcome = ((RunEvent.TaskEnded) e).getOutcome();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Exception e$iv) {
                        String strFailureReason = failureReason(e$iv);
                        TraceDiskFull traceDiskFull = e$iv instanceof TraceDiskFull ? (TraceDiskFull) e$iv : null;
                        finish$core(strFailureReason, step$iv, traceDiskFull != null ? traceDiskFull.getBlock() : null);
                    }
                } catch (StackOverflowError e2) {
                    finish$core$default(this, "capture_error", step$iv, null, 4, null);
                }
            }
        }
    }

    private final LocalSpan child(String name, int step, Span.SpanKind kind, long start) throws SpanLimitReached {
        if (this.count >= 1024) {
            throw new SpanLimitReached();
        }
        this.count++;
        LocalSpan it = new LocalSpan(this.root.getTraceId(), name, this.root, kind, Long.valueOf(step), TimeUnit.MILLISECONDS.toNanos(start)).setAttribute("mika.step.index", step).setAttribute("mika.sequence", this.count).setAttribute("mika.status", RcloneChunkedUpload.PARTIAL_SUFFIX);
        this.pending.add(it);
        return it;
    }

    public static /* synthetic */ void finish$core$default(RunTrace runTrace, String str, Long l, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        runTrace.finish$core(str, l, str2);
    }

    public final synchronized void finish$core(String reason, Long step, String block) {
        String stop;
        String state;
        if (this.recording) {
            this.recording = false;
            boolean interrupted = this.pending.isEmpty() ? false : true;
            Iterable $this$forEach$iv = this.pending;
            for (Object element$iv : $this$forEach$iv) {
                LocalSpan it = (LocalSpan) element$iv;
                seal$default(this, it, 0L, 2, null);
            }
            this.pending.clear();
            this.toolSpans.clear();
            this.previous.clear();
            Exception failure = this.writeFailure;
            String it2 = null;
            if (reason != null) {
                stop = reason;
            } else if (failure != null) {
                stop = failureReason(failure);
            } else if (Intrinsics.areEqual(this.outcome, RemoteStatus.CANCELLED)) {
                stop = "run_cancelled";
            } else if (interrupted) {
                stop = "unfinished_spans";
            } else {
                stop = this.outcome == null ? "missing_run_outcome" : null;
            }
            if (stop != null || this.truncated) {
                state = RcloneChunkedUpload.PARTIAL_SUFFIX;
            } else {
                state = this.outcome;
                Intrinsics.checkNotNull(state);
            }
            if (stop != null) {
                String it3 = stop;
                this.root.setAttribute("mika.trace.stop_reason", it3);
            }
            Long l = step == null ? this.failedWriteStep : step;
            if (l != null) {
                long it4 = l.longValue();
                this.root.setAttribute("mika.trace.stopped_step", it4);
            }
            if (block == null) {
                TraceDiskFull traceDiskFull = failure instanceof TraceDiskFull ? (TraceDiskFull) failure : null;
                if (traceDiskFull != null) {
                    it2 = traceDiskFull.getBlock();
                }
            } else {
                it2 = block;
            }
            if (it2 != null) {
                this.root.setAttribute("mika.trace.stopped_block", it2);
            }
            String it5 = this.outcome;
            if (it5 != null) {
                this.root.setAttribute("mika.run.outcome", it5);
            }
            this.root.setAttribute("mika.status", state);
            if (Intrinsics.areEqual(state, "failed") || Intrinsics.areEqual(state, "error")) {
                this.root.error();
            }
            seal$default(this, this.root, 0L, 2, null);
        }
    }

    private final String failureReason(Exception e) {
        if (e instanceof SpanLimitReached) {
            return "span_limit";
        }
        if (e instanceof TraceDiskFull) {
            return "storage_limit";
        }
        return e instanceof IOException ? "write_error" : "capture_error";
    }

    private final <T> T record(Long step, Function0<? extends T> block) {
        if (!this.recording) {
            return null;
        }
        if (this.writeFailure != null) {
            finish$core$default(this, null, null, null, 7, null);
            return null;
        }
        try {
            return block.invoke();
        } catch (Exception e) {
            String strFailureReason = failureReason(e);
            TraceDiskFull traceDiskFull = e instanceof TraceDiskFull ? (TraceDiskFull) e : null;
            finish$core(strFailureReason, step, traceDiskFull != null ? traceDiskFull.getBlock() : null);
            return null;
        } catch (StackOverflowError e2) {
            finish$core$default(this, "capture_error", step, null, 4, null);
            return null;
        }
    }
}
