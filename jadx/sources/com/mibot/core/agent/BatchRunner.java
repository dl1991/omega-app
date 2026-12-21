package com.mibot.core.agent;

import com.mibot.core.action.ActionExecutor;
import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.guard.OperationGuards;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Until;
import com.mibot.core.tool.UntilOutcome;
import com.mibot.core.trace.TraceStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BatchRunner.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes14.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ;2\u00020\u0001:\u0002:;B\u0088\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012W\b\u0002\u0010\b\u001aQ\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\t\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018J.\u0010\"\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010$\u001a\u00020\u00132\b\b\u0002\u0010\r\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&JV\u0010'\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00102\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010\u000e2\u0006\u0010$\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020%2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0010H\u0002J(\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J)\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00132\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020007¢\u0006\u0002\b9H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R]\u0010\b\u001aQ\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006<"}, d2 = {"Lcom/mibot/core/agent/BatchRunner;", "", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "guards", "Lcom/mibot/core/guard/OperationGuards;", "executor", "Lcom/mibot/core/action/ActionExecutor;", "noteVerdicts", "Lkotlin/Function3;", "Lcom/mibot/core/agent/BatchStep;", "Lkotlin/ParameterName;", "name", "step", "Lcom/mibot/core/tool/ToolExecution;", "exec", "", "Lcom/mibot/core/guard/GuardVerdict;", "verdicts", "", "steerWaiting", "Lkotlin/Function0;", "", "<init>", "(Lcom/mibot/core/tool/ToolDispatcher;Lcom/mibot/core/guard/OperationGuards;Lcom/mibot/core/action/ActionExecutor;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", "", "getVerdicts", "()Ljava/util/List;", "advice", "value", "", "waitedMs", "getWaitedMs", "()J", "run", "steps", "callId", "", "(Ljava/util/List;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finish", "done", "Lkotlinx/serialization/json/JsonElement;", "stop", "Lcom/mibot/core/agent/BatchRunner$Stop;", "last", "seen", "Lcom/mibot/core/observation/Observation;", "note", "", "s", "v", "entry", "Lkotlinx/serialization/json/JsonObject;", "tool", "b", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlin/ExtensionFunctionType;", "Stop", "Companion", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BatchRunner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String NEW_MESSAGE = "skipped_for_new_message";
    private String advice;
    private final ActionExecutor executor;
    private final OperationGuards guards;
    private final Function3<BatchStep, ToolExecution, List<GuardVerdict>, String> noteVerdicts;
    private final Function0<Boolean> steerWaiting;
    private final ToolDispatcher tools;
    private final List<GuardVerdict> verdicts;
    private long waitedMs;

    /* JADX INFO: renamed from: com.mibot.core.agent.BatchRunner$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BatchRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.BatchRunner", f = "BatchRunner.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {TraceStore.DEFAULT_LIMIT_MIB, 101, 152}, m = "run", n = {"this", "steps", "callId", "entries", "last", "seen", "s", "step", "i", "this", "steps", "callId", "entries", "last", "seen", "s", "step", "i", "this", "steps", "callId", "entries", "last", "seen", "s", "exec", "all", "c", "hard", "step", "i", "review"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$2", "I$3"})
    static final class C00201 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00201(Continuation<? super C00201> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BatchRunner.this.run(null, null, 0, (Continuation) this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BatchRunner(ToolDispatcher tools, OperationGuards guards, ActionExecutor executor, Function3<? super BatchStep, ? super ToolExecution, ? super List<GuardVerdict>, String> function3, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(guards, "guards");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(function3, "noteVerdicts");
        Intrinsics.checkNotNullParameter(function0, "steerWaiting");
        this.tools = tools;
        this.guards = guards;
        this.executor = executor;
        this.noteVerdicts = function3;
        this.steerWaiting = function0;
        this.verdicts = new ArrayList();
    }

    public /* synthetic */ BatchRunner(ToolDispatcher toolDispatcher, OperationGuards operationGuards, ActionExecutor actionExecutor, Function3 function3, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function3 function4;
        Function0 function1;
        if ((i & 8) == 0) {
            function4 = function3;
        } else {
            function4 = new Function3() { // from class: com.mibot.core.agent.BatchRunner.1
                public final Void invoke(BatchStep batchStep, ToolExecution toolExecution, List<GuardVerdict> list) {
                    Intrinsics.checkNotNullParameter(batchStep, "<unused var>");
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    return null;
                }
            };
        }
        if ((i & 16) == 0) {
            function1 = function0;
        } else {
            function1 = new Function0() { // from class: com.mibot.core.agent.BatchRunner$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return Boolean.valueOf(BatchRunner._init_$lambda$0());
                }
            };
        }
        this(toolDispatcher, operationGuards, actionExecutor, function4, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX INFO: compiled from: BatchRunner.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/agent/BatchRunner$Stop;", "", "index", "", "reason", "", "entry", "Lkotlinx/serialization/json/JsonObject;", "executed", "", "extra", "rest", "", "Lkotlinx/serialization/json/JsonElement;", "<init>", "(ILjava/lang/String;Lkotlinx/serialization/json/JsonObject;ZLkotlinx/serialization/json/JsonObject;Ljava/util/List;)V", "getIndex", "()I", "getReason", "()Ljava/lang/String;", "getEntry", "()Lkotlinx/serialization/json/JsonObject;", "getExecuted", "()Z", "getExtra", "getRest", "()Ljava/util/List;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Stop {
        private final JsonObject entry;
        private final boolean executed;
        private final JsonObject extra;
        private final int index;
        private final String reason;
        private final List<JsonElement> rest;

        public Stop(int index, String reason, JsonObject entry, boolean executed, JsonObject extra, List<? extends JsonElement> list) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(extra, "extra");
            Intrinsics.checkNotNullParameter(list, "rest");
            this.index = index;
            this.reason = reason;
            this.entry = entry;
            this.executed = executed;
            this.extra = extra;
            this.rest = list;
        }

        public /* synthetic */ Stop(int i, String str, JsonObject jsonObject, boolean z, JsonObject jsonObject2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            JsonObject jsonObject3;
            List listEmptyList;
            if ((i2 & 16) == 0) {
                jsonObject3 = jsonObject2;
            } else {
                jsonObject3 = new JsonObject(MapsKt.emptyMap());
            }
            if ((i2 & 32) == 0) {
                listEmptyList = list;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            this(i, str, jsonObject, z, jsonObject3, listEmptyList);
        }

        public final JsonObject getEntry() {
            return this.entry;
        }

        public final boolean getExecuted() {
            return this.executed;
        }

        public final JsonObject getExtra() {
            return this.extra;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getReason() {
            return this.reason;
        }

        public final List<JsonElement> getRest() {
            return this.rest;
        }
    }

    public final List<GuardVerdict> getVerdicts() {
        return this.verdicts;
    }

    public final long getWaitedMs() {
        return this.waitedMs;
    }

    public static /* synthetic */ Object run$default(BatchRunner batchRunner, List list, String str, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return batchRunner.run(list, str, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0472  */
    /* JADX WARN: Code duplicated, block: B:104:0x0484  */
    /* JADX WARN: Code duplicated, block: B:105:0x0486  */
    /* JADX WARN: Code duplicated, block: B:114:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:115:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:116:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:119:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:121:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:122:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:123:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:127:0x052d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x052f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0535  */
    /* JADX WARN: Code duplicated, block: B:132:0x053c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0593  */
    /* JADX WARN: Code duplicated, block: B:141:0x05d6 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0141  */
    /* JADX WARN: Code duplicated, block: B:20:0x0152  */
    /* JADX WARN: Code duplicated, block: B:24:0x0172  */
    /* JADX WARN: Code duplicated, block: B:26:0x01a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:29:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x025a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x025b  */
    /* JADX WARN: Code duplicated, block: B:36:0x027f  */
    /* JADX WARN: Code duplicated, block: B:38:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x0300  */
    /* JADX WARN: Code duplicated, block: B:42:0x0303  */
    /* JADX WARN: Code duplicated, block: B:45:0x031f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0327  */
    /* JADX WARN: Code duplicated, block: B:48:0x032b  */
    /* JADX WARN: Code duplicated, block: B:50:0x032e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0334  */
    /* JADX WARN: Code duplicated, block: B:53:0x0337  */
    /* JADX WARN: Code duplicated, block: B:55:0x0349  */
    /* JADX WARN: Code duplicated, block: B:56:0x034c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0355  */
    /* JADX WARN: Code duplicated, block: B:61:0x035d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0360  */
    /* JADX WARN: Code duplicated, block: B:64:0x0368  */
    /* JADX WARN: Code duplicated, block: B:65:0x036b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0373 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:83:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:85:0x03c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:92:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:94:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0428 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x0429  */
    /* JADX WARN: Code duplicated, block: B:99:0x0454  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x0429 -> B:98:0x043a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0454 -> B:100:0x0470). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(java.util.List<com.mibot.core.agent.BatchStep> r43, java.lang.String r44, int r45, kotlin.coroutines.Continuation<? super com.mibot.core.tool.ToolExecution> r46) {
        /*
            Method dump skipped, instruction units count: 1844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.agent.BatchRunner.run(java.util.List, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Stop run$skipFrom(List<BatchStep> list, BatchRunner this$0, int i) {
        Iterable $this$map$iv = CollectionsKt.drop(list, i);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            BatchStep it = (BatchStep) item$iv$iv;
            destination$iv$iv.add(this$0.entry(it.getTool(), new Function1() { // from class: com.mibot.core.agent.BatchRunner$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return BatchRunner.run$skipFrom$lambda$2$lambda$1((JsonObjectBuilder) obj);
                }
            }));
        }
        List skipped = (List) destination$iv$iv;
        return new Stop(i, NEW_MESSAGE, (JsonObject) CollectionsKt.first(skipped), false, null, CollectionsKt.drop(skipped, 1), 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$skipFrom$lambda$2$lambda$1(JsonObjectBuilder $this$entry) {
        Intrinsics.checkNotNullParameter($this$entry, "$this$entry");
        JsonElementBuildersKt.put($this$entry, "ok", false);
        JsonElementBuildersKt.put($this$entry, "error", NEW_MESSAGE);
        JsonElementBuildersKt.put($this$entry, "executed", false);
        return Unit.INSTANCE;
    }

    private static final Stop run$notRun(int i, BatchRunner this$0, BatchStep s, final List<GuardVerdict> list, final String reason, JsonObject extra, final String message) {
        return new Stop(i, reason, this$0.entry(s.getTool(), new Function1() { // from class: com.mibot.core.agent.BatchRunner$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return BatchRunner.run$notRun$lambda$5(reason, message, list, (JsonObjectBuilder) obj);
            }
        }), false, extra, null, 32, null);
    }

    static /* synthetic */ Stop run$notRun$default(int i, BatchRunner batchRunner, BatchStep batchStep, List list, String str, JsonObject jsonObject, String str2, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        JsonObject jsonObject2 = jsonObject;
        if ((i2 & 64) != 0) {
            str2 = null;
        }
        return run$notRun(i, batchRunner, batchStep, list, str, jsonObject2, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$notRun$lambda$5(String $reason, String $message, List $before, JsonObjectBuilder $this$entry) {
        Intrinsics.checkNotNullParameter($this$entry, "$this$entry");
        JsonElementBuildersKt.put($this$entry, "ok", false);
        JsonElementBuildersKt.put($this$entry, "error", $reason);
        JsonElementBuildersKt.put($this$entry, "executed", false);
        if ($message != null) {
            JsonElementBuildersKt.put($this$entry, "message", $message);
        }
        if (!$before.isEmpty()) {
            List $this$map$iv = $before;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                GuardVerdict it = (GuardVerdict) item$iv$iv;
                destination$iv$iv.add(it.toJson());
            }
            $this$entry.put("guard", new JsonArray((List) destination$iv$iv));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$27(String $reason, ToolExecution $exec, JsonObject $c, UntilOutcome $waited, BatchStep $s, List $all, JsonObjectBuilder $this$entry) {
        Until it;
        Intrinsics.checkNotNullParameter($this$entry, "$this$entry");
        JsonElementBuildersKt.put($this$entry, "ok", Boolean.valueOf($reason == null));
        Boolean changed = $exec.getChanged();
        if (changed != null) {
            JsonElementBuildersKt.put($this$entry, "changed", Boolean.valueOf(changed.booleanValue()));
        }
        String it2 = BatchRunnerKt.effectKind($c);
        if (it2 != null) {
            JsonElementBuildersKt.put($this$entry, "effect", it2);
        }
        Object obj = $c.get("verification");
        JsonPrimitive it3 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (it3 != null) {
            $this$entry.put("verification", (JsonElement) it3);
        }
        if ($reason != null) {
            JsonElementBuildersKt.put($this$entry, "error", $reason);
        }
        if ($waited != null && !$waited.getMet() && (it = $s.getUntil()) != null) {
            Map $this$forEach$iv = INSTANCE.untilFields(it);
            for (Map.Entry element$iv : $this$forEach$iv.entrySet()) {
                String k = (String) element$iv.getKey();
                JsonElement v = (JsonElement) element$iv.getValue();
                $this$entry.put(k, v);
            }
        }
        if ($waited != null) {
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "met", Boolean.valueOf($waited.getMet()));
            String it4 = $waited.getStopped();
            if (it4 != null) {
                JsonElementBuildersKt.put(builder$iv, "stopped", it4);
            }
            JsonElementBuildersKt.put(builder$iv, "waited_ms", Long.valueOf($waited.getWaitedMs()));
            Unit unit = Unit.INSTANCE;
            $this$entry.put("wait", builder$iv.build());
        }
        Object obj2 = $c.get("app_switched");
        JsonPrimitive it5 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (it5 != null) {
            $this$entry.put("app_switched", (JsonElement) it5);
        }
        Object obj3 = $c.get("opened");
        JsonObject it6 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        if (it6 != null) {
            $this$entry.put("opened", (JsonElement) it6);
            Object obj4 = $c.get("hint");
            JsonPrimitive h = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
            if (h != null) {
                $this$entry.put("hint", (JsonElement) h);
            }
        }
        Object obj5 = $c.get("chooser");
        JsonObject it7 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
        if (it7 != null) {
            $this$entry.put("chooser", (JsonElement) it7);
        }
        Object obj6 = $c.get("limitReached");
        JsonPrimitive it8 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
        if (it8 != null) {
            $this$entry.put("limitReached", (JsonElement) it8);
            Object obj7 = $c.get("hint");
            JsonPrimitive h2 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
            if (h2 != null) {
                $this$entry.put("hint", (JsonElement) h2);
            }
        }
        if (!$all.isEmpty()) {
            List $this$map$iv = $all;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(((GuardVerdict) item$iv$iv).toJson());
            }
            $this$entry.put("guard", new JsonArray((List) destination$iv$iv));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$28(JsonObjectBuilder $this$entry) {
        Intrinsics.checkNotNullParameter($this$entry, "$this$entry");
        JsonElementBuildersKt.put($this$entry, "ok", false);
        JsonElementBuildersKt.put($this$entry, "error", "guard_stopped");
        JsonElementBuildersKt.put($this$entry, "executed", false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x036b  */
    private final ToolExecution finish(List<BatchStep> steps, List<? extends JsonElement> done, Stop stop, ToolExecution last, String callId, int step, List<Observation> seen) {
        String reason;
        StringBuilder sbAppend;
        String detail;
        String what;
        byte[] bArr;
        byte[] image;
        JsonObject content;
        int completed = stop != null ? stop.getIndex() : steps.size();
        this.executor.getRecorder().event((RunEvent) new RunEvent.Batch(this.executor.getRecorder().now(), completed, steps.size(), stop != null, stop != null ? stop.getReason() : null));
        JsonElement screen = (last == null || (content = last.getContent()) == null) ? null : (JsonElement) content.get("screen");
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        int i = 0;
        JsonElementBuildersKt.put(builder$iv, "ok", Boolean.valueOf(stop == null));
        String reason2 = stop != null ? stop.getReason() : null;
        if (reason2 == null) {
            Unit unit = Unit.INSTANCE;
        } else if (Intrinsics.areEqual(reason2, "confirmation_required")) {
            JsonElementBuildersKt.put(builder$iv, "error", "confirmation_required");
            Map $this$forEach$iv = stop.getExtra();
            for (Map.Entry element$iv : $this$forEach$iv.entrySet()) {
                int $i$f$buildJsonObject2 = $i$f$buildJsonObject;
                String k = (String) element$iv.getKey();
                int i2 = i;
                JsonElement v = (JsonElement) element$iv.getValue();
                builder$iv.put(k, v);
                $i$f$buildJsonObject = $i$f$buildJsonObject2;
                i = i2;
            }
            JsonPrimitive jsonPrimitive = (JsonElement) stop.getExtra().get("matched");
            if (jsonPrimitive != null) {
                Intrinsics.checkNotNull(jsonPrimitive, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
                what = jsonPrimitive.getContent();
            } else {
                what = null;
            }
            JsonElementBuildersKt.put(builder$iv, "message", "Step " + (stop.getIndex() + 1) + " of " + steps.size() + " spends money (" + what + "). It was not run, and the steps after it were not run either. Payment steps never go in do_steps: " + (this.executor.getConfirms() ? "follow the step's message (request_confirmation, or hand_to_user for a payment), then do that step on its own as a single tool call." : "do it on its own as a single tool call, not as part of a batch."));
            JsonElementBuildersKt.put(builder$iv, "counts_as_failure", false);
        } else if (Intrinsics.areEqual(reason2, NEW_MESSAGE)) {
            JsonElementBuildersKt.put(builder$iv, "error", "batch_stopped");
            JsonElementBuildersKt.put(builder$iv, "reason", NEW_MESSAGE);
            JsonElementBuildersKt.put(builder$iv, "message", (stop.getExecuted() ? "Step " + (stop.getIndex() + 1) + " of " + steps.size() + " was run, but waiting for its condition was cut short" : "Steps " + (stop.getIndex() + 1) + "-" + steps.size() + " of " + steps.size() + " were skipped") + " to handle a new message from the user. Read the message first, then decide what to do next.");
            JsonElementBuildersKt.put(builder$iv, "counts_as_failure", false);
        } else {
            JsonElementBuildersKt.put(builder$iv, "error", "batch_stopped");
            JsonElementBuildersKt.put(builder$iv, "reason", stop.getReason());
            String n = "Step " + (stop.getIndex() + 1) + " of " + steps.size();
            if (BatchRunnerKt.appAccessDenied(stop.getReason())) {
                Object obj = stop.getEntry().get("message");
                JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive2 == null || (detail = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                    detail = "Step " + (stop.getIndex() + 1) + " of " + steps.size() + " was not run (" + stop.getReason() + ").";
                }
                JsonElementBuildersKt.put(builder$iv, "message", detail + " The remaining steps in this batch were not run.");
                JsonElementBuildersKt.put(builder$iv, "retryable", false);
            } else {
                if (stop.getExecuted()) {
                    reason = stop.getReason();
                    sbAppend = new StringBuilder().append(n).append(" was run but did not pass its check (");
                } else {
                    reason = stop.getReason();
                    sbAppend = new StringBuilder().append(n).append(" was not run (");
                }
                JsonElementBuildersKt.put(builder$iv, "message", sbAppend.append(reason).append(")").toString() + "; the steps after it were not run. Check the screen, then continue one step at a time or with a new batch.");
            }
        }
        String n2 = this.advice;
        if (n2 != null) {
            JsonElementBuildersKt.put(builder$iv, "advice", n2);
        }
        JsonElementBuildersKt.put(builder$iv, "completed", Integer.valueOf(completed));
        JsonElementBuildersKt.put(builder$iv, "total", Integer.valueOf(steps.size()));
        List listPlus = CollectionsKt.plus(done, CollectionsKt.listOfNotNull(stop != null ? stop.getEntry() : null));
        List<JsonElement> rest = stop != null ? stop.getRest() : null;
        if (rest == null) {
            rest = CollectionsKt.emptyList();
        }
        builder$iv.put("steps", new JsonArray(CollectionsKt.plus(listPlus, rest)));
        if (screen != null) {
            JsonElement it = screen;
            builder$iv.put("screen", it);
        }
        if (stop != null) {
            JsonElementBuildersKt.put(builder$iv, "recoverable", true);
        }
        JsonObject content2 = builder$iv.build();
        Boolean changed = last != null ? last.getChanged() : null;
        if (this.executor.getRecorder().getSavesScreens()) {
            bArr = null;
        } else {
            if (last == null || (image = last.getFrame()) == null) {
                if (last != null) {
                    image = last.getImage();
                } else {
                    bArr = null;
                }
            }
            bArr = image;
        }
        JsonArray screenElements = last != null ? last.getScreenElements() : null;
        List images = last != null ? last.getImages() : null;
        if (images == null) {
            images = CollectionsKt.emptyList();
        }
        List list = images;
        List imageIds = last != null ? last.getImageIds() : null;
        if (imageIds == null) {
            imageIds = CollectionsKt.emptyList();
        }
        return new ToolExecution(content2, (byte[]) null, changed, (Outcome) null, bArr, list, (JsonObject) null, screenElements, imageIds, seen, last != null ? last.getPlace() : null, 0L, 2122, (DefaultConstructorMarker) null);
    }

    private final void note(BatchStep s, ToolExecution exec, List<GuardVerdict> v) {
        CollectionsKt.addAll(this.verdicts, v);
        String it = (String) this.noteVerdicts.invoke(s, exec, v);
        if (it != null) {
            this.advice = it;
        }
    }

    private final JsonObject entry(String tool, Function1<? super JsonObjectBuilder, Unit> b) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "tool", tool);
        b.invoke(builder$iv);
        return builder$iv.build();
    }

    /* JADX INFO: compiled from: BatchRunner.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0006\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0012\u001a\u0004\u0018\u00010\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0015J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0014\u0010\u0017\u001a\u00020\u00182\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/agent/BatchRunner$Companion;", "", "<init>", "()V", "NEW_MESSAGE", "", "parse", "Lkotlin/Pair;", "", "Lcom/mibot/core/agent/BatchStep;", "argsJson", "available", "", "batchable", "untilFields", "Lkotlinx/serialization/json/JsonObject;", "u", "Lcom/mibot/core/tool/Until;", "mixedSurface", "steps", "surfaceOf", "Lkotlin/Function1;", "redactArgs", "spec", "Lcom/mibot/core/model/ToolSpec;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:169:0x03a0  */
        /* JADX WARN: Code duplicated, block: B:171:0x03a4  */
        /* JADX WARN: Code duplicated, block: B:256:0x047c A[SYNTHETIC] */
        public final Pair<List<BatchStep>, String> parse(String argsJson, Set<String> available, List<String> batchable) {
            JsonObject o;
            Object element$iv;
            int n;
            JsonObject o2;
            Object element$iv2;
            JsonObject jsonObject;
            Boolean booleanOrNull;
            boolean zBooleanValue;
            Double doubleOrNull;
            JsonObject args;
            Double d;
            boolean z;
            Double dValueOf;
            boolean z2;
            String it;
            String str;
            String it2;
            Set<String> set = available;
            List<String> list = batchable;
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            Intrinsics.checkNotNullParameter(set, "available");
            Intrinsics.checkNotNullParameter(list, "batchable");
            JsonObject jsonObject2 = null;
            try {
                Json.Default r0 = Json.Default;
                String str2 = argsJson;
                if (StringsKt.isBlank(str2)) {
                    str2 = "{}";
                }
                JsonElement toJsonElement = r0.parseToJsonElement(str2);
                o = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            } catch (SerializationException e) {
                o = null;
            }
            if (o == null) {
                return TuplesKt.to((Object) null, "arguments: must be a JSON object");
            }
            Iterable $this$firstOrNull$iv = o.keySet();
            Iterator it3 = $this$firstOrNull$iv.iterator();
            do {
                if (!it3.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it3.next();
                it2 = (String) element$iv;
            } while (!((Intrinsics.areEqual(it2, "steps") || Intrinsics.areEqual(it2, "reason")) ? false : true));
            String it4 = (String) element$iv;
            if (it4 != null) {
                return TuplesKt.to((Object) null, it4 + ": unknown argument for do_steps");
            }
            Object obj = o.get("steps");
            JsonArray arr = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (arr == null) {
                return TuplesKt.to((Object) null, "steps: required, an array of 1-20 steps");
            }
            int size = arr.size();
            if (!(1 <= size && size < 21)) {
                return TuplesKt.to((Object) null, "steps: must have 1-20 items");
            }
            Iterable $this$mapIndexed$iv = (Iterable) arr;
            int $i$f$mapIndexed = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
            Iterable $this$mapIndexedTo$iv$iv = $this$mapIndexed$iv;
            int $i$f$mapIndexedTo = 0;
            int index$iv$iv = 0;
            Iterator it5 = $this$mapIndexedTo$iv$iv.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    List out = (List) destination$iv$iv;
                    return TuplesKt.to(out, jsonObject2);
                }
                Object item$iv$iv = it5.next();
                int index$iv$iv2 = index$iv$iv + 1;
                if (index$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonObject jsonObject3 = (JsonElement) item$iv$iv;
                n = index$iv$iv + 1;
                JsonObject s = jsonObject3 instanceof JsonObject ? jsonObject3 : jsonObject2;
                if (s == null) {
                    return TuplesKt.to((Object) null, "steps[" + n + "]: must be an object with tool, args and optional expect");
                }
                Iterable $this$firstOrNull$iv2 = s.keySet();
                Iterator it6 = $this$firstOrNull$iv2.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        o2 = o;
                        element$iv2 = null;
                        break;
                    }
                    element$iv2 = it6.next();
                    o2 = o;
                    if (!BatchRunnerKt.STEP_FIELDS.contains((String) element$iv2)) {
                        break;
                    }
                    o = o2;
                }
                String it7 = (String) element$iv2;
                if (it7 != null) {
                    return TuplesKt.to((Object) null, "steps[" + n + "]." + it7 + ": unknown field");
                }
                JsonArray arr2 = arr;
                Object obj2 = s.get("tool");
                JsonPrimitive it8 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                if (it8 == null) {
                    break;
                }
                if (!it8.isString()) {
                    it8 = null;
                }
                if (it8 == null) {
                    break;
                }
                String tool = it8.getContent();
                if (tool != null) {
                    if (list.contains(tool) && set.contains(tool)) {
                        JsonObject jsonObject4 = (JsonElement) s.get("args");
                        if (jsonObject4 == null) {
                            jsonObject = new JsonObject(MapsKt.emptyMap());
                        } else {
                            if (!(jsonObject4 instanceof JsonObject)) {
                                return TuplesKt.to((Object) null, "steps[" + n + "].args: must be an object");
                            }
                            jsonObject = jsonObject4;
                        }
                        JsonObject args2 = jsonObject;
                        Iterable $this$mapIndexedTo$iv$iv2 = $this$mapIndexedTo$iv$iv;
                        Iterable $this$associateWith$iv = CollectionsKt.listOf(new String[]{"expect", "expect_gone", "expect_app"});
                        int $i$f$mapIndexedTo2 = $i$f$mapIndexedTo;
                        Iterator it9 = it5;
                        Map result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
                        Iterable $this$associateWithTo$iv$iv = $this$associateWith$iv;
                        int $i$f$associateWithTo = 0;
                        for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
                            Iterable $this$associateWith$iv2 = $this$associateWith$iv;
                            Iterable $this$associateWithTo$iv$iv2 = $this$associateWithTo$iv$iv;
                            Map map = result$iv;
                            int $i$f$associateWithTo2 = $i$f$associateWithTo;
                            String k = (String) element$iv$iv;
                            JsonPrimitive it10 = (JsonElement) s.get(k);
                            if (it10 != null) {
                                if (!(it10 instanceof JsonPrimitive)) {
                                    return TuplesKt.to((Object) null, "steps[" + n + "]." + k + ": must be a string");
                                }
                                JsonPrimitive jsonPrimitive = it10.isString() ? it10 : null;
                                if (jsonPrimitive != null && (it = jsonPrimitive.getContent()) != null) {
                                    if (StringsKt.isBlank(it)) {
                                        it = null;
                                    }
                                    if (it == null) {
                                    }
                                }
                                return TuplesKt.to((Object) null, "steps[" + n + "]." + k + ": must be a non-blank string");
                            }
                            it = null;
                            if (it != null) {
                                String str3 = it;
                                if (it.length() > 200) {
                                    return TuplesKt.to((Object) null, "steps[" + n + "]." + k + ": must be at most 200 characters");
                                }
                                str = str3;
                            } else {
                                str = null;
                            }
                            map.put(element$iv$iv, str);
                            $this$associateWith$iv = $this$associateWith$iv2;
                            $this$associateWithTo$iv$iv = $this$associateWithTo$iv$iv2;
                            $i$f$associateWithTo = $i$f$associateWithTo2;
                        }
                        Map texts = result$iv;
                        JsonPrimitive it11 = (JsonElement) s.get("wait_stable");
                        if (it11 == null) {
                            zBooleanValue = false;
                        } else {
                            if (!(it11 instanceof JsonPrimitive)) {
                                return TuplesKt.to((Object) null, "steps[" + n + "].wait_stable: must be true or false");
                            }
                            JsonPrimitive jsonPrimitive2 = !it11.isString() ? it11 : null;
                            if (jsonPrimitive2 == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive2)) == null) {
                                return TuplesKt.to((Object) null, "steps[" + n + "].wait_stable: must be true or false");
                            }
                            zBooleanValue = booleanOrNull.booleanValue();
                        }
                        boolean stable = zBooleanValue;
                        JsonPrimitive it12 = (JsonElement) s.get("timeout_s");
                        if (it12 != null) {
                            if (!(it12 instanceof JsonPrimitive)) {
                                return TuplesKt.to((Object) null, "steps[" + n + "].timeout_s: must be a number of seconds, 1-20");
                            }
                            JsonPrimitive jsonPrimitive3 = !it12.isString() ? it12 : null;
                            if (jsonPrimitive3 != null && (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive3)) != null) {
                                double it13 = doubleOrNull.doubleValue();
                                if (1.0d <= it13) {
                                    args = args2;
                                    d = doubleOrNull;
                                    z = it13 <= 20;
                                    if (!z) {
                                        d = null;
                                    }
                                    if (d != null) {
                                        dValueOf = Double.valueOf(d.doubleValue());
                                    }
                                } else {
                                    args = args2;
                                    d = doubleOrNull;
                                }
                                if (!z) {
                                    d = null;
                                }
                                if (d != null) {
                                    dValueOf = Double.valueOf(d.doubleValue());
                                }
                            }
                            return TuplesKt.to((Object) null, "steps[" + n + "].timeout_s: must be a number of seconds, 1-20");
                        }
                        args = args2;
                        dValueOf = null;
                        Double seconds = dValueOf;
                        Iterable $this$any$iv = texts.values();
                        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                            Iterator it14 = $this$any$iv.iterator();
                            while (true) {
                                if (!it14.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                Object element$iv3 = it14.next();
                                if (((String) element$iv3) != null) {
                                    z2 = true;
                                    break;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        boolean waits = z2 || stable;
                        if (seconds != null && !waits) {
                            return TuplesKt.to((Object) null, "steps[" + n + "].timeout_s: only goes with expect, expect_gone, expect_app or wait_stable");
                        }
                        Until until = waits ? new Until((String) texts.get("expect"), (String) texts.get("expect_gone"), (String) texts.get("expect_app"), stable, seconds != null ? (long) (((double) 1000) * seconds.doubleValue()) : 8000L) : null;
                        destination$iv$iv.add(new BatchStep(tool, args.toString(), until));
                        set = available;
                        list = batchable;
                        index$iv$iv = index$iv$iv2;
                        it5 = it9;
                        arr = arr2;
                        $this$mapIndexed$iv = $this$mapIndexed$iv;
                        $i$f$mapIndexed = $i$f$mapIndexed;
                        o = o2;
                        $this$mapIndexedTo$iv$iv = $this$mapIndexedTo$iv$iv2;
                        $i$f$mapIndexedTo = $i$f$mapIndexedTo2;
                        jsonObject2 = null;
                    }
                    List<String> $this$filter$iv = batchable;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filter$iv) {
                        if (available.contains((String) element$iv$iv2)) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    return TuplesKt.to((Object) null, "steps[" + n + "].tool: " + tool + " cannot be batched; only " + CollectionsKt.joinToString$default((List) destination$iv$iv2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                }
                return TuplesKt.to((Object) null, "steps[" + n + "].tool: required");
            }
            return TuplesKt.to((Object) null, "steps[" + n + "].tool: required");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JsonObject untilFields(Until u) {
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            String it = u.getAppears();
            if (it != null) {
                JsonElementBuildersKt.put(builder$iv, "expect", it);
            }
            String it2 = u.getGone();
            if (it2 != null) {
                JsonElementBuildersKt.put(builder$iv, "expect_gone", it2);
            }
            String it3 = u.getPlace();
            if (it3 != null) {
                JsonElementBuildersKt.put(builder$iv, "expect_app", it3);
            }
            if (u.getStable()) {
                JsonElementBuildersKt.put(builder$iv, "wait_stable", true);
            }
            JsonElementBuildersKt.put(builder$iv, "timeout_s", Double.valueOf(u.getTimeoutMs() / 1000.0d));
            return builder$iv.build();
        }

        public final String mixedSurface(List<BatchStep> steps, Function1<? super String, String> surfaceOf) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            Intrinsics.checkNotNullParameter(surfaceOf, "surfaceOf");
            List<BatchStep> $this$mapNotNull$iv = steps;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                BatchStep it = (BatchStep) element$iv$iv$iv;
                String str = (String) surfaceOf.invoke(it.getTool());
                if (str != null) {
                    destination$iv$iv.add(str);
                }
            }
            List surfaces = CollectionsKt.distinct((List) destination$iv$iv);
            if (surfaces.size() < 2) {
                return null;
            }
            return Feedback.INSTANCE.format("batch.mixed_surface", new Pair[]{TuplesKt.to("surfaces", CollectionsKt.joinToString$default(surfaces, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null))});
        }

        public final String redactArgs(String argsJson) {
            JsonObject o;
            JsonArray steps;
            JsonObject jsonObject;
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            try {
                JsonObject toJsonElement = Json.Default.parseToJsonElement(argsJson);
                o = toJsonElement instanceof JsonObject ? toJsonElement : null;
            } catch (SerializationException e) {
                o = null;
            }
            if (o == null) {
                return Redactor.INSTANCE.text(argsJson);
            }
            Object obj = o.get("steps");
            JsonArray steps2 = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (steps2 == null) {
                return Redactor.INSTANCE.text(argsJson);
            }
            Iterable $this$map$iv = (Iterable) steps2;
            int $i$f$map = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                JsonObject jsonObject2 = (JsonElement) item$iv$iv;
                JsonObject so = jsonObject2 instanceof JsonObject ? jsonObject2 : null;
                if (so == null) {
                    steps = steps2;
                    $this$map$iv = $this$map$iv;
                    $i$f$map = $i$f$map;
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                } else {
                    Object obj2 = so.get("args");
                    JsonObject a = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                    if (a != null) {
                        steps = steps2;
                        if (((Map) a).containsKey("text")) {
                            $this$map$iv = $this$map$iv;
                            $i$f$map = $i$f$map;
                            $this$mapTo$iv$iv = $this$mapTo$iv$iv;
                            jsonObject = new JsonObject(MapsKt.plus((Map) so, TuplesKt.to("args", new JsonObject(MapsKt.plus((Map) a, TuplesKt.to("text", JsonElementKt.JsonPrimitive("***")))))));
                        }
                        jsonObject2 = (JsonElement) jsonObject;
                    } else {
                        steps = steps2;
                    }
                    jsonObject = jsonObject2;
                    jsonObject2 = (JsonElement) jsonObject;
                }
                destination$iv$iv.add(jsonObject2);
                steps2 = steps;
                $this$map$iv = $this$map$iv;
                $i$f$map = $i$f$map;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            JsonArray masked = new JsonArray((List) destination$iv$iv);
            return Redactor.INSTANCE.text(new JsonObject(MapsKt.plus((Map) o, TuplesKt.to("steps", masked))).toString());
        }

        public final ToolSpec spec(List<String> batchable) {
            Intrinsics.checkNotNullParameter(batchable, "batchable");
            String olVar = Prompts.INSTANCE.tool(BatchRunnerKt.DO_STEPS_TOOL, new Pair[0]);
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "type", "object");
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv3, "type", "array");
            JsonElementBuildersKt.put(builder$iv3, "minItems", (Number) 1);
            JsonElementBuildersKt.put(builder$iv3, "maxItems", (Number) 20);
            JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv4, "type", "object");
            JsonObjectBuilder builder$iv5 = new JsonObjectBuilder();
            JsonObjectBuilder builder$iv6 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv6, "type", "string");
            List<String> $this$map$iv = batchable;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            builder$iv6.put("enum", new JsonArray((List) destination$iv$iv));
            Unit unit = Unit.INSTANCE;
            builder$iv5.put("tool", builder$iv6.build());
            JsonObjectBuilder builder$iv7 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv7, "type", "object");
            JsonElementBuildersKt.put(builder$iv7, "description", "The arguments that tool takes on its own.");
            Unit unit2 = Unit.INSTANCE;
            builder$iv5.put("args", builder$iv7.build());
            JsonObjectBuilder builder$iv8 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv8, "type", "string");
            JsonElementBuildersKt.put(builder$iv8, "maxLength", (Number) 200);
            JsonElementBuildersKt.put(builder$iv8, "description", "Optional: after this step, wait until an element's name contains this text. Text already on screen before the step also matches, so pick text the step brings up.");
            Unit unit3 = Unit.INSTANCE;
            builder$iv5.put("expect", builder$iv8.build());
            JsonObjectBuilder builder$iv9 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv9, "type", "string");
            JsonElementBuildersKt.put(builder$iv9, "maxLength", (Number) 200);
            JsonElementBuildersKt.put(builder$iv9, "description", "Optional: wait until no element's name contains this text (a loading or progress label).");
            Unit unit4 = Unit.INSTANCE;
            builder$iv5.put("expect_gone", builder$iv9.build());
            JsonObjectBuilder builder$iv10 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv10, "type", "string");
            JsonElementBuildersKt.put(builder$iv10, "maxLength", (Number) 200);
            JsonElementBuildersKt.put(builder$iv10, "description", "Optional: wait until the app in front (package name) or the page address contains this.");
            Unit unit5 = Unit.INSTANCE;
            builder$iv5.put("expect_app", builder$iv10.build());
            JsonObjectBuilder builder$iv11 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv11, "type", "boolean");
            JsonElementBuildersKt.put(builder$iv11, "description", "Optional: wait until the screen stops changing.");
            Unit unit6 = Unit.INSTANCE;
            builder$iv5.put("wait_stable", builder$iv11.build());
            JsonObjectBuilder builder$iv12 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv12, "type", "number");
            JsonElementBuildersKt.put(builder$iv12, "minimum", (Number) 1);
            JsonElementBuildersKt.put(builder$iv12, "maximum", (Number) 20L);
            JsonElementBuildersKt.put(builder$iv12, "description", "Optional: longest wait for this step's conditions, in seconds (default 8).");
            Unit unit7 = Unit.INSTANCE;
            builder$iv5.put("timeout_s", builder$iv12.build());
            Unit unit8 = Unit.INSTANCE;
            builder$iv4.put("properties", builder$iv5.build());
            builder$iv4.put("required", new JsonArray(CollectionsKt.listOf(new JsonPrimitive[]{JsonElementKt.JsonPrimitive("tool"), JsonElementKt.JsonPrimitive("args")})));
            JsonElementBuildersKt.put(builder$iv4, "additionalProperties", false);
            Unit unit9 = Unit.INSTANCE;
            builder$iv3.put("items", builder$iv4.build());
            Unit unit10 = Unit.INSTANCE;
            builder$iv2.put("steps", builder$iv3.build());
            JsonObjectBuilder builder$iv13 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv13, "type", "string");
            JsonElementBuildersKt.put(builder$iv13, "description", "Optional short note on why you are calling this, in the user's language; shown to the user as the step label.");
            Unit unit11 = Unit.INSTANCE;
            builder$iv2.put("reason", builder$iv13.build());
            Unit unit12 = Unit.INSTANCE;
            builder$iv.put("properties", builder$iv2.build());
            builder$iv.put("required", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive("steps"))));
            JsonElementBuildersKt.put(builder$iv, "additionalProperties", false);
            Unit unit13 = Unit.INSTANCE;
            return new ToolSpec(BatchRunnerKt.DO_STEPS_TOOL, olVar, builder$iv.build().toString());
        }
    }
}
