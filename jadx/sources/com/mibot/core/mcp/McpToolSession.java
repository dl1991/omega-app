package com.mibot.core.mcp;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.action.ActionExecutor;
import com.mibot.core.action.ActionOutcome;
import com.mibot.core.action.ActionOutcomeKt;
import com.mibot.core.action.ActionRecorder;
import com.mibot.core.action.ApprovalSettings;
import com.mibot.core.action.Origin;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.guard.OperationGuards;
import com.mibot.core.model.Part;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunEvent;
import com.mibot.core.run.RunEventBus;
import com.mibot.core.run.RunPhase;
import com.mibot.core.run.RunSpec;
import com.mibot.core.run.RunStore;
import com.mibot.core.run.StoredRun;
import com.mibot.core.tool.ToolDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: McpServer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020!0 J\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020(H\u0086@¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\u001dH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/mibot/core/mcp/McpToolSession;", "", "spec", "Lcom/mibot/core/run/RunSpec;", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "store", "Lcom/mibot/core/run/RunStore;", "approvals", "Lcom/mibot/core/action/ApprovalSettings;", "clock", "Lkotlin/Function0;", "", "<init>", "(Lcom/mibot/core/run/RunSpec;Lcom/mibot/core/tool/ToolDispatcher;Lcom/mibot/core/run/RunStore;Lcom/mibot/core/action/ApprovalSettings;Lkotlin/jvm/functions/Function0;)V", "getSpec", "()Lcom/mibot/core/run/RunSpec;", "events", "Lcom/mibot/core/run/RunEventBus;", "getEvents", "()Lcom/mibot/core/run/RunEventBus;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "step", "", AppsAfterTask.KEY_CLOSED, "", "offered", "", "", "executor", "Lcom/mibot/core/action/ActionExecutor;", "", "Lcom/mibot/core/model/ToolSpec;", NotificationCompat.CATEGORY_CALL, "Lkotlinx/serialization/json/JsonObject;", HintConstants.AUTOFILL_HINT_NAME, "argumentsJson", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "error", "code", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpToolSession {
    private final Function0<Long> clock;
    private boolean closed;
    private final RunEventBus events;
    private final ActionExecutor executor;
    private final Mutex lock;
    private final Set<String> offered;
    private final RunSpec spec;
    private int step;
    private final RunStore store;
    private final ToolDispatcher tools;

    /* JADX INFO: renamed from: com.mibot.core.mcp.McpToolSession$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpServer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.mcp.McpToolSession", f = "McpServer.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {106, 64}, m = NotificationCompat.CATEGORY_CALL, n = {"this", HintConstants.AUTOFILL_HINT_NAME, "argumentsJson", "$this$withLock_u24default$iv", "this", HintConstants.AUTOFILL_HINT_NAME, "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpToolSession.this.call(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.mcp.McpToolSession$close$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpServer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.mcp.McpToolSession", f = "McpServer.kt", i = {0, 0}, l = {106}, m = AppAfterTask.CLOSE, n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class C12261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12261(Continuation<? super C12261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpToolSession.this.close(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public McpToolSession(RunSpec spec, ToolDispatcher tools, RunStore store, ApprovalSettings approvals, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(approvals, "approvals");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.spec = spec;
        this.tools = tools;
        this.store = store;
        this.clock = clock;
        this.events = new RunEventBus();
        int i = 1;
        Integer num = null;
        Object[] objArr = 0;
        this.lock = MutexKt.Mutex$default(false, 1, null);
        List<ToolSpec> listDefinitions = this.tools.definitions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDefinitions, 10));
        Iterator<T> it = listDefinitions.iterator();
        while (it.hasNext()) {
            arrayList.add(((ToolSpec) it.next()).getName());
        }
        this.offered = CollectionsKt.toSet(arrayList);
        this.executor = new ActionExecutor(this.tools, new OperationGuards(num, i, objArr == true ? 1 : 0), null, new McpToolSession$executor$1(null), new ActionRecorder(this.events, this.clock, null, 4, null), this.tools.offScreenGuard(), approvals, this.spec.getProvenance(), null, true, null, 1280, null);
        this.store.save(new StoredRun(this.spec.m8835getIdEeC5jE(), this.spec.getThreadId(), this.spec.getGoal(), RunPhase.Running.INSTANCE, null, null, true, null, null, null, null, null, null, null, 16304, null));
        this.events.event(new RunEvent.State(this.clock.invoke().longValue(), "mcp_session_started", this.spec.m8835getIdEeC5jE()));
    }

    public final RunSpec getSpec() {
        return this.spec;
    }

    public final RunEventBus getEvents() {
        return this.events;
    }

    public final List<ToolSpec> tools() {
        return this.tools.definitions();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009c A[Catch: all -> 0x0173, TryCatch #1 {all -> 0x0173, blocks: (B:23:0x0098, B:25:0x009c, B:26:0x00a4, B:28:0x00ac, B:29:0x00b4), top: B:45:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a4 A[Catch: all -> 0x0173, TryCatch #1 {all -> 0x0173, blocks: (B:23:0x0098, B:25:0x009c, B:26:0x00a4, B:28:0x00ac, B:29:0x00b4), top: B:45:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac A[Catch: all -> 0x0173, TryCatch #1 {all -> 0x0173, blocks: (B:23:0x0098, B:25:0x009c, B:26:0x00a4, B:28:0x00ac, B:29:0x00b4), top: B:45:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[Catch: all -> 0x0173, TRY_LEAVE, TryCatch #1 {all -> 0x0173, blocks: (B:23:0x0098, B:25:0x009c, B:26:0x00a4, B:28:0x00ac, B:29:0x00b4), top: B:45:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object call(String name, String argumentsJson, Continuation<? super JsonObject> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex $this$withLock_u24default$iv;
        String argumentsJson2;
        Object owner$iv;
        int $i$f$withLock;
        McpToolSession mcpToolSession;
        String name2;
        Object owner$iv2;
        Mutex $this$withLock_u24default$iv2;
        McpToolSession mcpToolSession2;
        String name3;
        Object objRun$default;
        String name4;
        McpToolSession mcpToolSession3;
        int i;
        JsonObject jsonObjectError;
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
                Mutex $this$withLock_u24default$iv3 = this.lock;
                anonymousClass2.L$0 = this;
                anonymousClass2.L$1 = name;
                anonymousClass2.L$2 = argumentsJson;
                anonymousClass2.L$3 = $this$withLock_u24default$iv3;
                anonymousClass2.label = 1;
                if ($this$withLock_u24default$iv3.lock(null, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                argumentsJson2 = argumentsJson;
                owner$iv = null;
                $i$f$withLock = 0;
                mcpToolSession = this;
                name2 = name;
                try {
                    if (mcpToolSession.closed) {
                        jsonObjectError = mcpToolSession.error("session_closed");
                    } else if (mcpToolSession.offered.contains(name2)) {
                        mcpToolSession.step++;
                        ActionExecutor actionExecutor = mcpToolSession.executor;
                        Part.ToolCall toolCall = new Part.ToolCall("mcp_" + mcpToolSession.step, name2, argumentsJson2, (String) null, 8, (DefaultConstructorMarker) null);
                        Origin.McpTool mcpTool = new Origin.McpTool(mcpToolSession.step);
                        anonymousClass2.L$0 = mcpToolSession;
                        anonymousClass2.L$1 = name2;
                        anonymousClass2.L$2 = $this$withLock_u24default$iv;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.label = 2;
                        mcpToolSession2 = mcpToolSession;
                        name3 = name2;
                        objRun$default = ActionExecutor.run$default(actionExecutor, toolCall, mcpTool, null, anonymousClass2, 4, null);
                        if (objRun$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        name4 = name3;
                        mcpToolSession3 = mcpToolSession2;
                        i = 0;
                        try {
                            ActionOutcome outcome = (ActionOutcome) objRun$default;
                            JsonObject content = ActionOutcomeKt.execution(outcome).getContent();
                            mcpToolSession3.events.event(new RunEvent.ToolResult(mcpToolSession3.clock.invoke().longValue(), mcpToolSession3.step, name4, content.toString(), (Boolean) null, (Integer) null, 0L, 0L, (String) null, "mcp_" + mcpToolSession3.step, 384, (DefaultConstructorMarker) null));
                            owner$iv = owner$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                            jsonObjectError = content;
                        } catch (Throwable th) {
                            th = th;
                            $this$withLock_u24default$iv2.unlock(owner$iv2);
                            throw th;
                        }
                    } else {
                        jsonObjectError = mcpToolSession.error("unknown_tool");
                    }
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return jsonObjectError;
                } catch (Throwable th2) {
                    th = th2;
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            case 1:
                Mutex $this$withLock_u24default$iv4 = (Mutex) anonymousClass2.L$3;
                String argumentsJson3 = (String) anonymousClass2.L$2;
                String name5 = (String) anonymousClass2.L$1;
                McpToolSession mcpToolSession4 = (McpToolSession) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                $i$f$withLock = 0;
                owner$iv = null;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                argumentsJson2 = argumentsJson3;
                name2 = name5;
                mcpToolSession = mcpToolSession4;
                if (mcpToolSession.closed) {
                    jsonObjectError = mcpToolSession.error("session_closed");
                } else if (mcpToolSession.offered.contains(name2)) {
                    jsonObjectError = mcpToolSession.error("unknown_tool");
                } else {
                    mcpToolSession.step++;
                    ActionExecutor actionExecutor2 = mcpToolSession.executor;
                    Part.ToolCall toolCall2 = new Part.ToolCall("mcp_" + mcpToolSession.step, name2, argumentsJson2, (String) null, 8, (DefaultConstructorMarker) null);
                    Origin.McpTool mcpTool2 = new Origin.McpTool(mcpToolSession.step);
                    anonymousClass2.L$0 = mcpToolSession;
                    anonymousClass2.L$1 = name2;
                    anonymousClass2.L$2 = $this$withLock_u24default$iv;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.label = 2;
                    mcpToolSession2 = mcpToolSession;
                    name3 = name2;
                    objRun$default = ActionExecutor.run$default(actionExecutor2, toolCall2, mcpTool2, null, anonymousClass2, 4, null);
                    if (objRun$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    name4 = name3;
                    mcpToolSession3 = mcpToolSession2;
                    i = 0;
                    ActionOutcome outcome2 = (ActionOutcome) objRun$default;
                    JsonObject content2 = ActionOutcomeKt.execution(outcome2).getContent();
                    mcpToolSession3.events.event(new RunEvent.ToolResult(mcpToolSession3.clock.invoke().longValue(), mcpToolSession3.step, name4, content2.toString(), (Boolean) null, (Integer) null, 0L, 0L, (String) null, "mcp_" + mcpToolSession3.step, 384, (DefaultConstructorMarker) null));
                    owner$iv = owner$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    jsonObjectError = content2;
                }
                $this$withLock_u24default$iv.unlock(owner$iv);
                return jsonObjectError;
            case 2:
                i = 0;
                owner$iv2 = null;
                $this$withLock_u24default$iv2 = (Mutex) anonymousClass2.L$2;
                name4 = (String) anonymousClass2.L$1;
                mcpToolSession3 = (McpToolSession) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $i$f$withLock = 0;
                    objRun$default = $result;
                    ActionOutcome outcome3 = (ActionOutcome) objRun$default;
                    JsonObject content3 = ActionOutcomeKt.execution(outcome3).getContent();
                    mcpToolSession3.events.event(new RunEvent.ToolResult(mcpToolSession3.clock.invoke().longValue(), mcpToolSession3.step, name4, content3.toString(), (Boolean) null, (Integer) null, 0L, 0L, (String) null, "mcp_" + mcpToolSession3.step, 384, (DefaultConstructorMarker) null));
                    owner$iv = owner$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    jsonObjectError = content3;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return jsonObjectError;
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object close(Continuation<? super Unit> continuation) {
        C12261 c12261;
        McpToolSession mcpToolSession;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        if (continuation instanceof C12261) {
            c12261 = (C12261) continuation;
            if ((c12261.label & Integer.MIN_VALUE) != 0) {
                c12261.label -= Integer.MIN_VALUE;
            } else {
                c12261 = new C12261(continuation);
            }
        } else {
            c12261 = new C12261(continuation);
        }
        C12261 c12262 = c12261;
        Object $result = c12262.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12262.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                mcpToolSession = this;
                $this$withLock_u24default$iv = mcpToolSession.lock;
                owner$iv = null;
                c12262.L$0 = mcpToolSession;
                c12262.L$1 = $this$withLock_u24default$iv;
                c12262.label = 1;
                if ($this$withLock_u24default$iv.lock(null, c12262) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c12262.L$1;
                mcpToolSession = (McpToolSession) c12262.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            if (!mcpToolSession.closed) {
                mcpToolSession.closed = true;
                StoredRun it = mcpToolSession.store.mo8822getLN6NqYw(mcpToolSession.spec.m8835getIdEeC5jE());
                if (it != null) {
                    mcpToolSession.store.save(it.m8839copygVqJj3Q((16375 & 1) != 0 ? it.id : null, (16375 & 2) != 0 ? it.threadId : null, (16375 & 4) != 0 ? it.goal : null, (16375 & 8) != 0 ? it.phase : RunPhase.Ended.INSTANCE, (16375 & 16) != 0 ? it.reply : null, (16375 & 32) != 0 ? it.deliveryId : null, (16375 & 64) != 0 ? it.roundInProgress : false, (16375 & 128) != 0 ? it.triggerWindowKey : null, (16375 & 256) != 0 ? it.runSucceeded : null, (16375 & 512) != 0 ? it.channelPeer : null, (16375 & 1024) != 0 ? it.channelMessageId : null, (16375 & 2048) != 0 ? it.userText : null, (16375 & 4096) != 0 ? it.followUpId : null, (16375 & 8192) != 0 ? it.recordId : null));
                }
                mcpToolSession.events.event(new RunEvent.State(mcpToolSession.clock.invoke().longValue(), "mcp_session_ended", mcpToolSession.spec.m8835getIdEeC5jE()));
            }
            Unit unit = Unit.INSTANCE;
            $this$withLock_u24default$iv.unlock(owner$iv);
            return unit;
        } catch (Throwable th) {
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th;
        }
    }

    private final JsonObject error(String code) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", code);
        return builder$iv.build();
    }
}
