package com.mibot.core.agent;

import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.action.ConfirmDecision;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelError;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.model.StreamingChatModel;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.model.Usage;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.CallJsonKt;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.trace.RunTrace;
import com.mibot.core.uistate.PageDialog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelCaller.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 ]2\u00020\u0001:\u0001]Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\n \u001d*\u0004\u0018\u00010\u001b0\u001b2\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u001fJ\u000e\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020$J \u00107\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020/2\u0006\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010:J.\u0010;\u001a\u0002042\f\u0010<\u001a\b\u0012\u0004\u0012\u00020/0=2\u0006\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020AH\u0002J\u000e\u0010G\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u0003Jr\u0010H\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\u0003012\f\u0010J\u001a\b\u0012\u0004\u0012\u00020/0=2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020L0=2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u0002042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\r2\u0016\b\u0002\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010RJ\u0010\u0010S\u001a\u00020\u00142\u0006\u0010T\u001a\u00020UH\u0002JT\u0010V\u001a\u00020I2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020/0=2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020L0=2\u0006\u0010O\u001a\u0002042\b\b\u0002\u0010>\u001a\u00020\u00032\u0016\b\u0002\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010WJ$\u0010X\u001a\b\u0012\u0004\u0012\u00020/0=2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020/0=2\u0006\u0010Y\u001a\u00020\u0003H\u0002JZ\u0010Z\u001a\u00020I2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020/0=2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020L0=2\u0006\u0010>\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u000b2\u0006\u0010O\u001a\u0002042\u0016\b\u0002\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0082@¢\u0006\u0002\u0010\\R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020!0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R&\u00100\u001a\u001a\u0012\u0004\u0012\u00020/\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000202010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002040\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010B\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0011\u0010E\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bF\u0010D¨\u0006^"}, d2 = {"Lcom/mibot/core/agent/ModelCaller;", "", "model", "Lcom/mibot/core/model/ChatModel;", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "router", "Lcom/mibot/core/agent/ModelRouter;", "flags", "Lcom/mibot/core/agent/SpeedFlags;", "retry", "Lcom/mibot/core/agent/RetryPolicy;", "emit", "Lkotlin/Function1;", "Lcom/mibot/core/record/RunEvent;", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "autonomous", "", "trace", "Lcom/mibot/core/trace/RunTrace;", "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/tool/ToolDispatcher;Lcom/mibot/core/agent/ModelRouter;Lcom/mibot/core/agent/SpeedFlags;Lcom/mibot/core/agent/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLcom/mibot/core/trace/RunTrace;)V", "compressors", "Ljava/util/IdentityHashMap;", "Lcom/mibot/core/agent/ContextCompressor;", "compressorFor", "kotlin.jvm.PlatformType", "m", "(Lcom/mibot/core/model/ChatModel;)Lcom/mibot/core/agent/ContextCompressor;", "compactions", "Lcom/mibot/core/agent/CompactionState;", "taskRetryWaitMs", "systemPrompt", "", "getSystemPrompt", "()Ljava/lang/String;", "setSystemPrompt", "(Ljava/lang/String;)V", "value", "lastRetryWaitMs", "getLastRetryWaitMs", "()J", "lightReplies", "", "Lcom/mibot/core/model/Message;", "anchors", "Lkotlin/Pair;", "Lcom/mibot/core/agent/UsageMeter$Anchor;", "lastOverhead", "", "reset", PageDialog.PROMPT, "noteReply", "used", "usage", "Lcom/mibot/core/model/Usage;", "requestTokens", "messages", "", "using", "overhead", "scale", "", "routing", "getRouting", "()Z", "recordRoles", "getRecordRoles", "roleOf", "routed", "Lcom/mibot/core/model/ModelReply;", "history", "specs", "Lcom/mibot/core/model/ToolSpec;", "track", "Lcom/mibot/core/agent/StepTrack;", "step", "restarted", "onText", "(Ljava/util/List;Ljava/util/List;Lcom/mibot/core/agent/StepTrack;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsMain", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/model/Part$ToolCall;", "ask", "(Ljava/util/List;Ljava/util/List;ILcom/mibot/core/model/ChatModel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "viewFor", "to", "complete", "policy", "(Ljava/util/List;Ljava/util/List;Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/agent/RetryPolicy;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelCaller {
    public static final String ROLE_LIGHT = "light";
    public static final String ROLE_LIGHT_REJECTED = "light_rejected";
    public static final String ROLE_MAIN = "main";
    private final IdentityHashMap<Message, Pair<ChatModel, UsageMeter.Anchor>> anchors;
    private final boolean autonomous;
    private final IdentityHashMap<ChatModel, CompactionState> compactions;
    private final IdentityHashMap<ChatModel, ContextCompressor> compressors;
    private final Function1<RunEvent, Unit> emit;
    private final SpeedFlags flags;
    private final IdentityHashMap<ChatModel, Integer> lastOverhead;
    private long lastRetryWaitMs;
    private final Set<Message> lightReplies;
    private final ChatModel model;
    private final Function0<Long> now;
    private final RetryPolicy retry;
    private final ModelRouter router;
    private String systemPrompt;
    private long taskRetryWaitMs;
    private final ToolDispatcher tools;
    private final RunTrace trace;

    /* JADX INFO: renamed from: com.mibot.core.agent.ModelCaller$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelCaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.ModelCaller", f = "ModelCaller.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {197, 204, 227}, m = "complete", n = {"this", "history", "specs", "using", "policy", "onText", "compressor", "compaction", "sent", "step", "retries", "began", "overhead", "contextTokens", "overflowRetried", "overflowRewrote", "this", "history", "specs", "using", "policy", "onText", "compressor", "compaction", "sent", "step", "retries", "began", "overhead", "contextTokens", "overflowRetried", "overflowRewrote", "this", "history", "specs", "using", "policy", "onText", "compressor", "compaction", "step", "retries", "began", "overhead", "contextTokens", "overflowRetried", "overflowRewrote"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "J$0", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "J$0", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "J$0", "I$2", "I$3", "I$4", "I$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCaller.this.complete(null, null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.ModelCaller$routed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.ModelCaller", f = "ModelCaller.kt", i = {0, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3}, l = {LocationRequestCompat.QUALITY_LOW_POWER, 106, 110, 133}, m = "routed", n = {"this", "this", "this", "history", "specs", "restarted", "onText", "r", "picked", "step", "asked", "this"}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "J$0", "L$0"})
    static final class C11421 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C11421(Continuation<? super C11421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCaller.this.routed(null, null, null, 0, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModelCaller(ChatModel model, ToolDispatcher tools, ModelRouter router, SpeedFlags flags, RetryPolicy retry, Function1<? super RunEvent, Unit> emit, Function0<Long> now, boolean autonomous, RunTrace trace) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(retry, "retry");
        Intrinsics.checkNotNullParameter(emit, "emit");
        Intrinsics.checkNotNullParameter(now, "now");
        this.model = model;
        this.tools = tools;
        this.router = router;
        this.flags = flags;
        this.retry = retry;
        this.emit = emit;
        this.now = now;
        this.autonomous = autonomous;
        this.trace = trace;
        this.compressors = new IdentityHashMap<>();
        this.compactions = new IdentityHashMap<>();
        this.systemPrompt = "";
        Set<Message> setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        this.lightReplies = setNewSetFromMap;
        this.anchors = new IdentityHashMap<>();
        this.lastOverhead = new IdentityHashMap<>();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ModelCaller(ChatModel chatModel, ToolDispatcher toolDispatcher, ModelRouter modelRouter, SpeedFlags speedFlags, RetryPolicy retryPolicy, Function1 function1, Function0 function0, boolean z, RunTrace runTrace, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        RunTrace runTrace2;
        if ((i & 128) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        if ((i & 256) == 0) {
            runTrace2 = runTrace;
        } else {
            runTrace2 = null;
        }
        this(chatModel, toolDispatcher, modelRouter, speedFlags, retryPolicy, function1, function0, z2, runTrace2);
    }

    private final ContextCompressor compressorFor(ChatModel m) {
        ContextCompressor contextCompressor;
        Map $this$getOrPut$iv = this.compressors;
        ContextCompressor contextCompressor2 = $this$getOrPut$iv.get(m);
        if (contextCompressor2 == null) {
            contextCompressor = new ContextCompressor(this.tools.getIndex(), 0, this.flags.getStructuredCompaction(), this.tools.getInlineScreen(), m.getCapabilities().getCompactionTriggerTokens(), 2, null);
            $this$getOrPut$iv.put(m, contextCompressor);
        } else {
            contextCompressor = contextCompressor2;
        }
        return contextCompressor;
    }

    public final String getSystemPrompt() {
        return this.systemPrompt;
    }

    public final void setSystemPrompt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.systemPrompt = str;
    }

    public final long getLastRetryWaitMs() {
        return this.lastRetryWaitMs;
    }

    public final void reset(String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        this.systemPrompt = prompt;
        this.compactions.clear();
        this.taskRetryWaitMs = 0L;
        Iterable iterableValues = this.compressors.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            ContextCompressor it = (ContextCompressor) element$iv;
            it.forget();
        }
        this.lightReplies.clear();
        this.anchors.clear();
        this.lastOverhead.clear();
    }

    public final void noteReply(Message m, ChatModel used, Usage usage) {
        Intrinsics.checkNotNullParameter(m, "m");
        Intrinsics.checkNotNullParameter(used, "used");
        ModelRouter modelRouter = this.router;
        boolean z = false;
        if (modelRouter != null && modelRouter.isLight(used)) {
            z = true;
        }
        if (z) {
            this.lightReplies.add(m);
        }
        Integer overhead = this.lastOverhead.get(used);
        if (usage == null || overhead == null) {
            return;
        }
        this.anchors.put(m, TuplesKt.to(used, new UsageMeter.Anchor(usage, overhead.intValue())));
    }

    private final int requestTokens(List<Message> messages, final ChatModel using, int overhead, double scale) {
        return UsageMeter.INSTANCE.of(messages, overhead, scale, new Function1() { // from class: com.mibot.core.agent.ModelCaller$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelCaller.requestTokens$lambda$3(this.f$0, using, (Message) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageMeter.Anchor requestTokens$lambda$3(ModelCaller this$0, ChatModel $using, Message m) {
        Intrinsics.checkNotNullParameter(m, "m");
        Pair<ChatModel, UsageMeter.Anchor> pair = this$0.anchors.get(m);
        if (pair == null) {
            return null;
        }
        if (!(pair.getFirst() == $using)) {
            pair = null;
        }
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    private final boolean getRouting() {
        if (!this.flags.getLightSteps()) {
            return false;
        }
        ModelRouter modelRouter = this.router;
        return modelRouter != null && modelRouter.getActive();
    }

    public final boolean getRecordRoles() {
        return this.flags.getLightSteps() && this.router != null;
    }

    public final String roleOf(ChatModel m) {
        Intrinsics.checkNotNullParameter(m, "m");
        ModelRouter modelRouter = this.router;
        boolean z = false;
        if (modelRouter != null && modelRouter.isLight(m)) {
            z = true;
        }
        return z ? ROLE_LIGHT : "main";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object routed$default(ModelCaller modelCaller, List list, List list2, StepTrack stepTrack, int i, Function1 function1, Function1 function2, Continuation continuation, int i2, Object obj) {
        Function1 function3;
        if ((i2 & 32) == 0) {
            function3 = function2;
        } else {
            function3 = null;
        }
        return modelCaller.routed(list, list2, stepTrack, i, function1, function3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:127:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:137:0x0302  */
    /* JADX WARN: Code duplicated, block: B:140:0x0306  */
    /* JADX WARN: Code duplicated, block: B:146:0x0318  */
    /* JADX WARN: Code duplicated, block: B:158:0x0374  */
    /* JADX WARN: Code duplicated, block: B:160:0x0377  */
    /* JADX WARN: Code duplicated, block: B:163:0x0397  */
    /* JADX WARN: Code duplicated, block: B:164:0x039e  */
    /* JADX WARN: Code duplicated, block: B:166:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:169:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:174:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:179:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:182:0x0403  */
    /* JADX WARN: Code duplicated, block: B:185:0x043f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0445 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x0447  */
    /* JADX WARN: Code duplicated, block: B:189:0x044a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0456  */
    /* JADX WARN: Code duplicated, block: B:195:0x0488 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:98:0x028a  */
    public final Object routed(List<Message> list, List<ToolSpec> list2, StepTrack stepTrack, int step, Function1<? super Long, Unit> function1, Function1<? super String, Unit> function2, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
        C11421 c11421;
        ModelCaller modelCaller;
        boolean z;
        boolean z2;
        ModelCaller modelCaller2;
        ModelReply modelReply;
        ChatModel picked;
        int step2;
        ModelRouter r;
        Function1<? super String, Unit> function3;
        Function1<? super Long, Unit> function4;
        List<ToolSpec> list3;
        List<Message> list4;
        long asked;
        Object objComplete;
        Object obj;
        ModelCaller modelCaller3;
        ModelReply modelReply2;
        int step3;
        Function1<? super String, Unit> function5;
        ModelCaller modelCaller4;
        ModelReply light;
        Part.ToolCall toolCall;
        Part.ToolCall first;
        String string;
        String name;
        String strArgs;
        Integer numBoxInt;
        Integer numBoxInt2;
        Integer numBoxInt3;
        String name2;
        Object objAsk$default;
        Usage usage;
        Usage usage2;
        Usage usage3;
        Iterable parts;
        Iterable parts2;
        if (continuation instanceof C11421) {
            c11421 = (C11421) continuation;
            if ((c11421.label & Integer.MIN_VALUE) != 0) {
                c11421.label -= Integer.MIN_VALUE;
            } else {
                c11421 = new C11421(continuation);
            }
        } else {
            c11421 = new C11421(continuation);
        }
        C11421 c11422 = c11421;
        Object $result = c11422.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11422.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ModelRouter r2 = this.router;
                    if (r2 != null) {
                        if (!getRouting()) {
                            r2 = null;
                        }
                        if (r2 != null) {
                            List<Message> $this$any$iv = list;
                            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                                z = false;
                            } else {
                                Iterator it = $this$any$iv.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object element$iv = it.next();
                                        Message m = (Message) element$iv;
                                        Iterable $this$any$iv2 = m.getParts();
                                        if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                                            z2 = false;
                                        } else {
                                            Iterator it2 = $this$any$iv2.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    Object element$iv2 = it2.next();
                                                    Part it3 = (Part) element$iv2;
                                                    if (it3 instanceof Part.Image) {
                                                        z2 = true;
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                            }
                                        }
                                        if (z2) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            ChatModel picked2 = r2.pick(stepTrack.context(step, z));
                            if (!r2.isLight(picked2)) {
                                c11422.L$0 = this;
                                c11422.label = 2;
                                Object objAsk$default2 = ask$default(this, list, list2, step, null, function2, c11422, 8, null);
                                if (objAsk$default2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = objAsk$default2;
                                modelCaller3 = this;
                                return TuplesKt.to(obj, modelCaller3.model);
                            }
                            ModelRouter r3 = r2;
                            modelCaller2 = this;
                            long asked2 = modelCaller2.now.invoke().longValue();
                            try {
                                try {
                                    List<Message> listViewFor = modelCaller2.viewFor(list, picked2);
                                    RetryPolicy none = RetryPolicy.INSTANCE.getNONE();
                                    c11422.L$0 = modelCaller2;
                                    c11422.L$1 = list;
                                    try {
                                        c11422.L$2 = list2;
                                        try {
                                            c11422.L$3 = function1;
                                            try {
                                                c11422.L$4 = function2;
                                                c11422.L$5 = r3;
                                                c11422.L$6 = picked2;
                                                try {
                                                    c11422.I$0 = step;
                                                    c11422.J$0 = asked2;
                                                    c11422.label = 3;
                                                    modelReply = null;
                                                    try {
                                                        objComplete = modelCaller2.complete(listViewFor, list2, picked2, none, step, function2, c11422);
                                                        if (objComplete == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        picked = picked2;
                                                        step2 = step;
                                                        r = r3;
                                                        function3 = function2;
                                                        function4 = function1;
                                                        list3 = list2;
                                                        list4 = list;
                                                        asked = asked2;
                                                        try {
                                                            modelReply2 = (ModelReply) objComplete;
                                                            step3 = step2;
                                                            function5 = function3;
                                                            modelCaller4 = modelCaller2;
                                                        } catch (Exception e) {
                                                            e = e;
                                                            if (e instanceof ModelError.Auth) {
                                                                r.disable();
                                                            } else {
                                                                r.disable();
                                                            }
                                                            modelReply2 = modelReply;
                                                            step3 = step2;
                                                            function5 = function3;
                                                            modelCaller4 = modelCaller2;
                                                        }
                                                        light = modelReply2;
                                                        if (light != null || (parts2 = light.getParts()) == null) {
                                                            toolCall = null;
                                                        } else {
                                                            Iterable $this$filterIsInstanceTo$iv$iv = parts2;
                                                            Collection destination$iv$iv = new ArrayList();
                                                            for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                                                                if (element$iv$iv instanceof Part.ToolCall) {
                                                                    destination$iv$iv.add(element$iv$iv);
                                                                }
                                                            }
                                                            toolCall = (Part.ToolCall) CollectionsKt.firstOrNull((List) destination$iv$iv);
                                                        }
                                                        first = toolCall;
                                                        if (first == null && !modelCaller4.needsMain(first)) {
                                                            return TuplesKt.to(light, picked);
                                                        }
                                                        r.noteTrouble();
                                                        if (light != null || (parts = light.getParts()) == null) {
                                                            string = null;
                                                        } else {
                                                            Iterable $this$filterIsInstanceTo$iv$iv2 = parts;
                                                            int $i$f$filterIsInstance = 0;
                                                            Collection destination$iv$iv2 = new ArrayList();
                                                            for (Object element$iv$iv2 : $this$filterIsInstanceTo$iv$iv2) {
                                                                int $i$f$filterIsInstance2 = $i$f$filterIsInstance;
                                                                if (element$iv$iv2 instanceof Part.Text) {
                                                                    destination$iv$iv2.add(element$iv$iv2);
                                                                }
                                                                $i$f$filterIsInstance = $i$f$filterIsInstance2;
                                                            }
                                                            String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.agent.ModelCaller$$ExternalSyntheticLambda3
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj2) {
                                                                    return ModelCaller.routed$lambda$7((Part.Text) obj2);
                                                                }
                                                            }, 30, null);
                                                            if (strJoinToString$default != null) {
                                                                string = StringsKt.trim((CharSequence) strJoinToString$default).toString();
                                                            } else {
                                                                string = null;
                                                            }
                                                        }
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        String text = string;
                                                        Function1<RunEvent, Unit> function6 = modelCaller4.emit;
                                                        long jLongValue = modelCaller4.now.invoke().longValue();
                                                        String strClip = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(text));
                                                        if (first != null) {
                                                            name = first.getName();
                                                        } else {
                                                            name = null;
                                                        }
                                                        if (first != null) {
                                                            strArgs = Redactor.INSTANCE.args(modelCaller4.tools.verb(first.getName()), first.getArgsJson(), true);
                                                        } else {
                                                            strArgs = null;
                                                        }
                                                        if (light != null || (usage3 = light.getUsage()) == null) {
                                                            numBoxInt = null;
                                                        } else {
                                                            numBoxInt = Boxing.boxInt(usage3.getInputTokens());
                                                        }
                                                        if (light != null || (usage2 = light.getUsage()) == null) {
                                                            numBoxInt2 = null;
                                                        } else {
                                                            numBoxInt2 = Boxing.boxInt(usage2.getOutputTokens());
                                                        }
                                                        if (light != null || (usage = light.getUsage()) == null) {
                                                            numBoxInt3 = null;
                                                        } else {
                                                            numBoxInt3 = Boxing.boxInt(usage.getCachedInputTokens());
                                                        }
                                                        function6.invoke(new RunEvent.ModelReply(jLongValue, step3, strClip, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, modelCaller4.now.invoke().longValue() - asked, picked.getName(), ROLE_LIGHT_REJECTED, 0L, (Long) null, 6144, (DefaultConstructorMarker) null));
                                                        Function1<RunEvent, Unit> function7 = modelCaller4.emit;
                                                        long jLongValue2 = modelCaller4.now.invoke().longValue();
                                                        if (first != null || (name2 = first.getName()) == null) {
                                                            if (light == null) {
                                                                name2 = "light_error";
                                                            } else {
                                                                name2 = "no_tool";
                                                            }
                                                        }
                                                        function7.invoke(new RunEvent.State(jLongValue2, "light_to_main", name2));
                                                        if (function5 != null) {
                                                            function5.invoke("");
                                                        }
                                                        function4.invoke(modelCaller4.now.invoke());
                                                        c11422.L$0 = modelCaller4;
                                                        c11422.L$1 = null;
                                                        c11422.L$2 = null;
                                                        c11422.L$3 = null;
                                                        c11422.L$4 = null;
                                                        c11422.L$5 = null;
                                                        c11422.L$6 = null;
                                                        c11422.label = 4;
                                                        objAsk$default = ask$default(modelCaller4, list4, list3, step3, null, function5, c11422, 8, null);
                                                        if (objAsk$default == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        return TuplesKt.to(objAsk$default, modelCaller4.model);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        picked = picked2;
                                                        step2 = step;
                                                        r = r3;
                                                        function3 = function2;
                                                        function4 = function1;
                                                        list3 = list2;
                                                        list4 = list;
                                                        asked = asked2;
                                                        if ((e instanceof ModelError.Auth) || (e instanceof ModelError.QuotaExceeded) || (e instanceof ModelError.ModelNotFound) || (e instanceof ModelError.ModelNotAvailable) || (e instanceof ModelError.ToolsUnsupported) || (e instanceof ModelError.ChatGptLimitReached) || (e instanceof ModelError.ChatGptNotEligible) || (e instanceof ModelError.SignInExpired) || (e instanceof ModelError.AccountPlanNotAllowed)) {
                                                            r.disable();
                                                        } else if (e instanceof ModelError.Server) {
                                                            int status = ((ModelError.Server) e).getStatus();
                                                            if (400 <= status && status < 500) {
                                                                r.disable();
                                                            }
                                                        }
                                                        modelReply2 = modelReply;
                                                        step3 = step2;
                                                        function5 = function3;
                                                        modelCaller4 = modelCaller2;
                                                        light = modelReply2;
                                                        if (light != null) {
                                                            toolCall = null;
                                                        } else {
                                                            toolCall = null;
                                                        }
                                                        first = toolCall;
                                                        if (first == null) {
                                                        }
                                                        r.noteTrouble();
                                                        if (light != null) {
                                                            string = null;
                                                        } else {
                                                            string = null;
                                                        }
                                                        if (string == null) {
                                                            string = "";
                                                        }
                                                        String text2 = string;
                                                        Function1<RunEvent, Unit> function8 = modelCaller4.emit;
                                                        long jLongValue3 = modelCaller4.now.invoke().longValue();
                                                        String strClip2 = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(text2));
                                                        if (first != null) {
                                                            name = first.getName();
                                                        } else {
                                                            name = null;
                                                        }
                                                        if (first != null) {
                                                            strArgs = Redactor.INSTANCE.args(modelCaller4.tools.verb(first.getName()), first.getArgsJson(), true);
                                                        } else {
                                                            strArgs = null;
                                                        }
                                                        if (light != null) {
                                                            numBoxInt = null;
                                                        } else {
                                                            numBoxInt = null;
                                                        }
                                                        if (light != null) {
                                                            numBoxInt2 = null;
                                                        } else {
                                                            numBoxInt2 = null;
                                                        }
                                                        if (light != null) {
                                                            numBoxInt3 = null;
                                                        } else {
                                                            numBoxInt3 = null;
                                                        }
                                                        function8.invoke(new RunEvent.ModelReply(jLongValue3, step3, strClip2, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, modelCaller4.now.invoke().longValue() - asked, picked.getName(), ROLE_LIGHT_REJECTED, 0L, (Long) null, 6144, (DefaultConstructorMarker) null));
                                                        Function1<RunEvent, Unit> function9 = modelCaller4.emit;
                                                        long jLongValue4 = modelCaller4.now.invoke().longValue();
                                                        if (first != null) {
                                                            if (light == null) {
                                                                name2 = "light_error";
                                                            } else {
                                                                name2 = "no_tool";
                                                            }
                                                        } else if (light == null) {
                                                            name2 = "light_error";
                                                        } else {
                                                            name2 = "no_tool";
                                                        }
                                                        function9.invoke(new RunEvent.State(jLongValue4, "light_to_main", name2));
                                                        if (function5 != null) {
                                                            function5.invoke("");
                                                        }
                                                        function4.invoke(modelCaller4.now.invoke());
                                                        c11422.L$0 = modelCaller4;
                                                        c11422.L$1 = null;
                                                        c11422.L$2 = null;
                                                        c11422.L$3 = null;
                                                        c11422.L$4 = null;
                                                        c11422.L$5 = null;
                                                        c11422.L$6 = null;
                                                        c11422.label = 4;
                                                        objAsk$default = ask$default(modelCaller4, list4, list3, step3, null, function5, c11422, 8, null);
                                                        if (objAsk$default == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        return TuplesKt.to(objAsk$default, modelCaller4.model);
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    modelReply = null;
                                                    picked = picked2;
                                                    step2 = step;
                                                    r = r3;
                                                    function3 = function2;
                                                    function4 = function1;
                                                    list3 = list2;
                                                    list4 = list;
                                                    asked = asked2;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                modelReply = null;
                                                picked = picked2;
                                                step2 = step;
                                                r = r3;
                                                function3 = function2;
                                                function4 = function1;
                                                list3 = list2;
                                                list4 = list;
                                                asked = asked2;
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            modelReply = null;
                                            picked = picked2;
                                            step2 = step;
                                            r = r3;
                                            function3 = function2;
                                            function4 = function1;
                                            list3 = list2;
                                            list4 = list;
                                            asked = asked2;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        modelReply = null;
                                        picked = picked2;
                                        step2 = step;
                                        r = r3;
                                        function3 = function2;
                                        function4 = function1;
                                        list3 = list2;
                                        list4 = list;
                                        asked = asked2;
                                    }
                                } catch (CancellationException e7) {
                                    throw e7;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                modelReply = null;
                                picked = picked2;
                                step2 = step;
                                r = r3;
                                function3 = function2;
                                function4 = function1;
                                list3 = list2;
                                list4 = list;
                                asked = asked2;
                            }
                        }
                    }
                    c11422.L$0 = this;
                    c11422.label = 1;
                    Object objAsk$default3 = ask$default(this, list, list2, step, null, function2, c11422, 8, null);
                    if (objAsk$default3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAsk$default3;
                    modelCaller = this;
                    return TuplesKt.to($result, modelCaller.model);
                case 1:
                    modelCaller = (ModelCaller) c11422.L$0;
                    ResultKt.throwOnFailure($result);
                    return TuplesKt.to($result, modelCaller.model);
                case 2:
                    modelCaller3 = (ModelCaller) c11422.L$0;
                    ResultKt.throwOnFailure($result);
                    obj = $result;
                    return TuplesKt.to(obj, modelCaller3.model);
                case 3:
                    asked = c11422.J$0;
                    step2 = c11422.I$0;
                    picked = (ChatModel) c11422.L$6;
                    r = (ModelRouter) c11422.L$5;
                    function3 = (Function1) c11422.L$4;
                    function4 = (Function1) c11422.L$3;
                    list3 = (List) c11422.L$2;
                    list4 = (List) c11422.L$1;
                    ModelCaller modelCaller5 = (ModelCaller) c11422.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objComplete = $result;
                        modelCaller2 = modelCaller5;
                        modelReply = null;
                        modelReply2 = (ModelReply) objComplete;
                        step3 = step2;
                        function5 = function3;
                        modelCaller4 = modelCaller2;
                    } catch (Exception e9) {
                        e = e9;
                        modelCaller2 = modelCaller5;
                        modelReply = null;
                        if (e instanceof ModelError.Auth) {
                            r.disable();
                        } else {
                            r.disable();
                        }
                        modelReply2 = modelReply;
                        step3 = step2;
                        function5 = function3;
                        modelCaller4 = modelCaller2;
                        light = modelReply2;
                        if (light != null) {
                            toolCall = null;
                        } else {
                            toolCall = null;
                        }
                        first = toolCall;
                        if (first == null) {
                            break;
                        }
                        r.noteTrouble();
                        if (light != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            string = "";
                        }
                        String text3 = string;
                        Function1<RunEvent, Unit> function10 = modelCaller4.emit;
                        long jLongValue5 = modelCaller4.now.invoke().longValue();
                        String strClip3 = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(text3));
                        if (first != null) {
                            name = first.getName();
                        } else {
                            name = null;
                        }
                        if (first != null) {
                            strArgs = Redactor.INSTANCE.args(modelCaller4.tools.verb(first.getName()), first.getArgsJson(), true);
                        } else {
                            strArgs = null;
                        }
                        if (light != null) {
                            numBoxInt = null;
                        } else {
                            numBoxInt = null;
                        }
                        if (light != null) {
                            numBoxInt2 = null;
                        } else {
                            numBoxInt2 = null;
                        }
                        if (light != null) {
                            numBoxInt3 = null;
                        } else {
                            numBoxInt3 = null;
                        }
                        function10.invoke(new RunEvent.ModelReply(jLongValue5, step3, strClip3, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, modelCaller4.now.invoke().longValue() - asked, picked.getName(), ROLE_LIGHT_REJECTED, 0L, (Long) null, 6144, (DefaultConstructorMarker) null));
                        Function1<RunEvent, Unit> function11 = modelCaller4.emit;
                        long jLongValue6 = modelCaller4.now.invoke().longValue();
                        if (first != null) {
                            if (light == null) {
                                name2 = "light_error";
                            } else {
                                name2 = "no_tool";
                            }
                        } else if (light == null) {
                            name2 = "light_error";
                        } else {
                            name2 = "no_tool";
                        }
                        function11.invoke(new RunEvent.State(jLongValue6, "light_to_main", name2));
                        if (function5 != null) {
                            function5.invoke("");
                        }
                        function4.invoke(modelCaller4.now.invoke());
                        c11422.L$0 = modelCaller4;
                        c11422.L$1 = null;
                        c11422.L$2 = null;
                        c11422.L$3 = null;
                        c11422.L$4 = null;
                        c11422.L$5 = null;
                        c11422.L$6 = null;
                        c11422.label = 4;
                        objAsk$default = ask$default(modelCaller4, list4, list3, step3, null, function5, c11422, 8, null);
                        if (objAsk$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return TuplesKt.to(objAsk$default, modelCaller4.model);
                    }
                    light = modelReply2;
                    if (light != null) {
                        toolCall = null;
                    } else {
                        toolCall = null;
                    }
                    first = toolCall;
                    if (first == null) {
                        break;
                    }
                    r.noteTrouble();
                    if (light != null) {
                        string = null;
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        string = "";
                    }
                    String text4 = string;
                    Function1<RunEvent, Unit> function12 = modelCaller4.emit;
                    long jLongValue7 = modelCaller4.now.invoke().longValue();
                    String strClip4 = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(text4));
                    if (first != null) {
                        name = first.getName();
                    } else {
                        name = null;
                    }
                    if (first != null) {
                        strArgs = Redactor.INSTANCE.args(modelCaller4.tools.verb(first.getName()), first.getArgsJson(), true);
                    } else {
                        strArgs = null;
                    }
                    if (light != null) {
                        numBoxInt = null;
                    } else {
                        numBoxInt = null;
                    }
                    if (light != null) {
                        numBoxInt2 = null;
                    } else {
                        numBoxInt2 = null;
                    }
                    if (light != null) {
                        numBoxInt3 = null;
                    } else {
                        numBoxInt3 = null;
                    }
                    function12.invoke(new RunEvent.ModelReply(jLongValue7, step3, strClip4, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, modelCaller4.now.invoke().longValue() - asked, picked.getName(), ROLE_LIGHT_REJECTED, 0L, (Long) null, 6144, (DefaultConstructorMarker) null));
                    Function1<RunEvent, Unit> function13 = modelCaller4.emit;
                    long jLongValue8 = modelCaller4.now.invoke().longValue();
                    if (first != null) {
                        if (light == null) {
                            name2 = "light_error";
                        } else {
                            name2 = "no_tool";
                        }
                    } else if (light == null) {
                        name2 = "light_error";
                    } else {
                        name2 = "no_tool";
                    }
                    function13.invoke(new RunEvent.State(jLongValue8, "light_to_main", name2));
                    if (function5 != null) {
                        function5.invoke("");
                    }
                    function4.invoke(modelCaller4.now.invoke());
                    c11422.L$0 = modelCaller4;
                    c11422.L$1 = null;
                    c11422.L$2 = null;
                    c11422.L$3 = null;
                    c11422.L$4 = null;
                    c11422.L$5 = null;
                    c11422.L$6 = null;
                    c11422.label = 4;
                    objAsk$default = ask$default(modelCaller4, list4, list3, step3, null, function5, c11422, 8, null);
                    if (objAsk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return TuplesKt.to(objAsk$default, modelCaller4.model);
                case 4:
                    modelCaller4 = (ModelCaller) c11422.L$0;
                    ResultKt.throwOnFailure($result);
                    objAsk$default = $result;
                    return TuplesKt.to(objAsk$default, modelCaller4.model);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e10) {
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence routed$lambda$7(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final boolean needsMain(Part.ToolCall call) {
        return ModelRouter.INSTANCE.mainOnly(call.getName(), this.tools.verb(call.getName())) || (!this.autonomous && ConfirmDecision.INSTANCE.mayBeIrreversible(this.tools, call.getName(), CallJsonKt.parseArgs(call.getArgsJson())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object ask$default(ModelCaller modelCaller, List list, List list2, int i, ChatModel chatModel, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            chatModel = modelCaller.model;
        }
        ChatModel chatModel2 = chatModel;
        if ((i2 & 16) != 0) {
            function1 = null;
        }
        return modelCaller.ask(list, list2, i, chatModel2, function1, continuation);
    }

    public final Object ask(List<Message> list, List<ToolSpec> list2, int step, ChatModel using, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) {
        return complete(viewFor(list, using), list2, using, this.retry, step, function1, continuation);
    }

    private final List<Message> viewFor(List<Message> history, ChatModel to) {
        Message m;
        ModelCaller modelCaller = this;
        ModelRouter modelRouter = modelCaller.router;
        boolean z = true;
        boolean toLight = modelRouter != null && modelRouter.isLight(to);
        if (!toLight && modelCaller.lightReplies.isEmpty()) {
            return history;
        }
        List<Message> $this$map$iv = history;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Message m2 = (Message) item$iv$iv;
            boolean foreign = (m2.getRole() != Role.Assistant || modelCaller.lightReplies.contains(m2) == toLight) ? false : z;
            if (foreign) {
                Iterable $this$none$iv = m2.getParts();
                if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                    Iterator it = $this$none$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        Object element$iv = it.next();
                        Part it2 = (Part) element$iv;
                        if ((it2 instanceof Part.Thinking) || ((it2 instanceof Part.ToolCall) && ((Part.ToolCall) it2).getOpaque() != null)) {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z) {
                    Iterable $this$mapNotNull$iv = m2.getParts();
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        Part p = (Part) element$iv$iv$iv;
                        boolean toLight2 = toLight;
                        Part.ToolCall toolCallCopy$default = p instanceof Part.Thinking ? null : (!(p instanceof Part.ToolCall) || ((Part.ToolCall) p).getOpaque() == null) ? p : Part.ToolCall.copy$default((Part.ToolCall) p, null, null, null, null, 7, null);
                        if (toolCallCopy$default != null) {
                            destination$iv$iv2.add(toolCallCopy$default);
                        }
                        toLight = toLight2;
                    }
                    toLight = toLight;
                    m = Message.copy$default(m2, null, (List) destination$iv$iv2, null, 5, null);
                }
                destination$iv$iv.add(m);
                z = true;
                modelCaller = this;
                toLight = toLight;
            }
            m = m2;
            destination$iv$iv.add(m);
            z = true;
            modelCaller = this;
            toLight = toLight;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x0670  */
    /* JADX WARN: Code duplicated, block: B:125:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:130:0x070b A[Catch: ModelError -> 0x0748, ContextTooLong -> 0x0764, TRY_LEAVE, TryCatch #35 {ContextTooLong -> 0x0764, ModelError -> 0x0748, blocks: (B:128:0x06ff, B:130:0x070b), top: B:289:0x06ff }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0745  */
    /* JADX WARN: Code duplicated, block: B:145:0x0783  */
    /* JADX WARN: Code duplicated, block: B:160:0x0814 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:161:0x0815  */
    /* JADX WARN: Code duplicated, block: B:169:0x085a A[Catch: ModelError -> 0x08bb, ContextTooLong -> 0x08bf, TRY_LEAVE, TryCatch #34 {ContextTooLong -> 0x08bf, ModelError -> 0x08bb, blocks: (B:167:0x084d, B:169:0x085a), top: B:291:0x084d }] */
    /* JADX WARN: Code duplicated, block: B:177:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:255:0x067c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x039f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0349 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x06ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:37:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:38:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x030b  */
    /* JADX WARN: Code duplicated, block: B:42:0x032e  */
    /* JADX WARN: Code duplicated, block: B:71:0x03ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0169: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('step' int)]) = (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('overhead' int)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x018b: MOVE (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('step' int)]) = (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('overhead' int)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0163: MOVE (r34 I:??[long, double]) = (r11 I:??[long, double] A[D('began' long)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x018c: MOVE (r10 I:??[long, double] A[D('overhead' int)]) = (r11 I:??[long, double] A[D('began' long)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0144: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$result' java.lang.Object)]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('retries' int)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0166: MOVE (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('overflowRetried' boolean)]) = (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('step' int)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x018a: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('contextTokens' int)]) = (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('step' int)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0152: MOVE (r6 I:??[OBJECT, ARRAY] A[D('overflowRewrote' boolean)]) = (r15 I:??[OBJECT, ARRAY] A[D('compaction' com.mibot.core.agent.CompactionState)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0159: MOVE (r33 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('compressor' com.mibot.core.agent.ContextCompressor)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x016f: MOVE (r2 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('compressor' com.mibot.core.agent.ContextCompressor)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x014e: MOVE (r0 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY] A[D('onText' kotlin.jvm.functions.Function1)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0185: MOVE (r32 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY] A[D('onText' kotlin.jvm.functions.Function1)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x015d: MOVE (r1 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY] A[D('policy' com.mibot.core.agent.RetryPolicy)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0171: MOVE (r37 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY] A[D('policy' com.mibot.core.agent.RetryPolicy)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0153: MOVE (r15 I:??[OBJECT, ARRAY] A[D('compaction' com.mibot.core.agent.CompactionState)]) = (r20 I:??[OBJECT, ARRAY] A[D('using' com.mibot.core.model.ChatModel)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x017f: MOVE (r4 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]) = (r20 I:??[OBJECT, ARRAY] A[D('using' com.mibot.core.model.ChatModel)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x014a: MOVE (r32 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY] A[D('specs' java.util.List)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0179: MOVE (r7 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY] A[D('specs' java.util.List)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0157: MOVE (r5 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY] A[D('history' java.util.List)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0183: MOVE (r5 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY] A[D('history' java.util.List)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x0145: MOVE (r2 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY] A[D('this' com.mibot.core.agent.ModelCaller)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x017b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY] A[D('this' com.mibot.core.agent.ModelCaller)]), block:B:22:0x016f */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0150: MOVE (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('onText' kotlin.jvm.functions.Function1)]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('overflowRewrote' boolean)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0165: MOVE (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('overflowRetried' boolean)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0149: MOVE (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('retries' int)]) = (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('contextTokens' int)]), block:B:20:0x0142 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0189: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('contextTokens' int)]), block:B:22:0x016f */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:232:0x0d13 -> B:31:0x025f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:249:0x0da8 -> B:31:0x025f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:267:0x039f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object complete(java.util.List<com.mibot.core.model.Message> r37, java.util.List<com.mibot.core.model.ToolSpec> r38, com.mibot.core.model.ChatModel r39, com.mibot.core.agent.RetryPolicy r40, int r41, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r42, kotlin.coroutines.Continuation<? super com.mibot.core.model.ModelReply> r43) throws com.mibot.core.model.ModelError {
        /*
            Method dump skipped, instruction units count: 3528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.agent.ModelCaller.complete(java.util.List, java.util.List, com.mibot.core.model.ChatModel, com.mibot.core.agent.RetryPolicy, int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object complete$default(ModelCaller modelCaller, List list, List list2, ChatModel chatModel, RetryPolicy retryPolicy, int i, Function1 function1, Continuation continuation, int i2, Object obj) {
        Function1 function2;
        if ((i2 & 32) == 0) {
            function2 = function1;
        } else {
            function2 = null;
        }
        return modelCaller.complete(list, list2, chatModel, retryPolicy, i, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object complete$send(Function1<? super String, Unit> function1, ChatModel $using, ModelCaller this$0, Compressed sent, List<ToolSpec> list, Continuation<? super ModelReply> continuation) {
        ModelCaller$complete$send$1 modelCaller$complete$send$1;
        Function1<? super String, Unit> function2;
        Object objComplete;
        if (continuation instanceof ModelCaller$complete$send$1) {
            modelCaller$complete$send$1 = (ModelCaller$complete$send$1) continuation;
            if ((modelCaller$complete$send$1.label & Integer.MIN_VALUE) != 0) {
                modelCaller$complete$send$1.label -= Integer.MIN_VALUE;
            } else {
                modelCaller$complete$send$1 = new ModelCaller$complete$send$1(continuation);
            }
        } else {
            modelCaller$complete$send$1 = new ModelCaller$complete$send$1(continuation);
        }
        Object $result = modelCaller$complete$send$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (modelCaller$complete$send$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                function2 = function1;
                if (function2 == null) {
                    String str = this$0.systemPrompt;
                    List<Message> messages = sent.getMessages();
                    modelCaller$complete$send$1.label = 1;
                    Object objComplete2 = $using.complete(str, messages, list, modelCaller$complete$send$1);
                    return objComplete2 == coroutine_suspended ? coroutine_suspended : objComplete2;
                }
                if ($using instanceof StreamingChatModel) {
                    String str2 = this$0.systemPrompt;
                    List<Message> messages2 = sent.getMessages();
                    modelCaller$complete$send$1.label = 2;
                    Object objCompleteStreaming = ((StreamingChatModel) $using).completeStreaming(str2, messages2, list, function2, modelCaller$complete$send$1);
                    return objCompleteStreaming == coroutine_suspended ? coroutine_suspended : objCompleteStreaming;
                }
                String str3 = this$0.systemPrompt;
                List<Message> messages3 = sent.getMessages();
                modelCaller$complete$send$1.L$0 = function2;
                modelCaller$complete$send$1.label = 3;
                objComplete = $using.complete(str3, messages3, list, modelCaller$complete$send$1);
                if (objComplete == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            case 3:
                Function1<? super String, Unit> function3 = (Function1) modelCaller$complete$send$1.L$0;
                ResultKt.throwOnFailure($result);
                function2 = function3;
                objComplete = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ModelReply result = (ModelReply) objComplete;
        Iterable $this$filterIsInstanceTo$iv$iv = result.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
            if (element$iv$iv instanceof Part.Text) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.agent.ModelCaller$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelCaller.complete$send$lambda$14$lambda$13((Part.Text) obj);
            }
        }, 30, null);
        if (!(p0.length() > 0)) {
            p0 = null;
        }
        if (p0 != null) {
            function2.invoke(p0);
        }
        return (ModelReply) objComplete;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence complete$send$lambda$14$lambda$13(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
