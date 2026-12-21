package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.model.Part;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.PendingUploads;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.run.SteerSignalKt;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.SubActions;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSnapshot;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneRun.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ6\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010)J6\u0010*\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020'H\u0082@¢\u0006\u0002\u0010-J0\u0010.\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020%H\u0082@¢\u0006\u0002\u00102J\u001e\u00103\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u00104J2\u00105\u001a\u00020'2\u0006\u0010$\u001a\u00020%2\u0006\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u00010\u00112\u0006\u00109\u001a\u00020\rH\u0002J\u0010\u0010:\u001a\u00020\u00192\u0006\u00108\u001a\u00020\u0011H\u0002J\u0016\u0010;\u001a\u0004\u0018\u00010\u0011*\u00020'2\u0006\u0010<\u001a\u00020\u0011H\u0002J\u001b\u0010=\u001a\u0004\u0018\u00010%*\u00020'2\u0006\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010>J\u001b\u0010?\u001a\u0004\u0018\u00010\r*\u00020'2\u0006\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010@R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006B"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneRun;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "composite", "", "getComposite", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCommands", "select", "Lcom/mibot/core/cap/phone/PhoneRun$Target;", "sub", "Lcom/mibot/core/tool/SubActions;", "index", "", "command", "Lkotlinx/serialization/json/JsonObject;", "editable", "(Lcom/mibot/core/tool/SubActions;Lcom/mibot/core/tool/ToolContext;ILkotlinx/serialization/json/JsonObject;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "name", "args", "(Lcom/mibot/core/tool/SubActions;Lcom/mibot/core/tool/ToolContext;ILjava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitText", "text", "present", "timeoutMs", "(Lcom/mibot/core/tool/ToolContext;Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasText", "(Lcom/mibot/core/tool/ToolContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "row", "op", "ok", "error", "executed", RemoteStatus.FAILED, "string", "key", "integer", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "boolean", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Boolean;", "Target", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class PhoneRun implements PhoneTool {
    private static final ToolDef def;
    public static final PhoneRun INSTANCE = new PhoneRun();
    private static final Verb verb = Verb.PhoneRun;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;
    private static final String label = "连续操作手机";

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneRun$awaitText$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneRun", f = "PhoneRun.kt", i = {0, 0, 0, 0}, l = {193, 195}, m = "awaitText", n = {"ctx", "text", "present", "timeoutMs"}, s = {"L$0", "L$1", "Z$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRun.this.awaitText(null, null, false, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneRun$hasText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneRun", f = "PhoneRun.kt", i = {0}, l = {199}, m = "hasText", n = {"text"}, s = {"L$0"})
    static final class C00041 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00041(Continuation<? super C00041> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRun.this.hasText(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneRun$runCommands$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneRun", f = "PhoneRun.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, 4, 4, 4, 4, 4, 4, 4, 4, 4, AppKnowledgeDrafter.MIN_DONE_ACTIONS, AppKnowledgeDrafter.MIN_DONE_ACTIONS, AppKnowledgeDrafter.MIN_DONE_ACTIONS, AppKnowledgeDrafter.MIN_DONE_ACTIONS, AppKnowledgeDrafter.MIN_DONE_ACTIONS, AppKnowledgeDrafter.MIN_DONE_ACTIONS, AppKnowledgeDrafter.MIN_DONE_ACTIONS, AppKnowledgeDrafter.MIN_DONE_ACTIONS, AppKnowledgeDrafter.MIN_DONE_ACTIONS, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, PendingUploads.MAX_FILES, PendingUploads.MAX_FILES, PendingUploads.MAX_FILES, PendingUploads.MAX_FILES, PendingUploads.MAX_FILES, PendingUploads.MAX_FILES, PendingUploads.MAX_FILES, PendingUploads.MAX_FILES, PendingUploads.MAX_FILES, 10, 10, 10, 10}, l = {69, 77, 80, 99, 106, 108, 111, 116, 127, 131, 146}, m = "runCommands", n = {"this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "command", "op", "index", "this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "op", "index", "this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "command", "op", "index", "this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "op", "index", "this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "op", "index", "this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "op", "index", "this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "op", "index", "this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "op", "index", "this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "op", "index", "this", "ctx", "commands", "sub", "steps", "stop", "finalScreen", "op", "index", "commands", "steps", "stop", "finalScreen"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3"})
    static final class C00051 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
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

        C00051(Continuation<? super C00051> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRun.this.runCommands(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneRun$select$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneRun", f = "PhoneRun.kt", i = {0, 0}, l = {170}, m = "select", n = {"text", "editable"}, s = {"L$0", "Z$0"})
    static final class C00061 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00061(Continuation<? super C00061> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRun.this.select(null, null, 0, null, false, (Continuation) this);
        }
    }

    private PhoneRun() {
    }

    public String aimAt(JsonObject o) {
        return PhoneTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return PhoneTool.DefaultImpls.approvalRisk(this, args);
    }

    public boolean available(ToolContext ctx) {
        return PhoneTool.DefaultImpls.available(this, ctx);
    }

    public ToolDef def(ToolContext ctx) {
        return PhoneTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return PhoneTool.DefaultImpls.getApprovalRisk(this);
    }

    public boolean getBatchable() {
        return PhoneTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.mibot.core.cap.phone.PhoneTool
    public String getCapability() {
        return PhoneTool.DefaultImpls.getCapability(this);
    }

    public Concurrency getConcurrency() {
        return PhoneTool.DefaultImpls.getConcurrency(this);
    }

    public String getDescription() {
        return PhoneTool.DefaultImpls.getDescription(this);
    }

    public Entry getEntry() {
        return PhoneTool.DefaultImpls.getEntry(this);
    }

    public GateTarget getGateTarget() {
        return PhoneTool.DefaultImpls.getGateTarget(this);
    }

    public boolean getLogged() {
        return PhoneTool.DefaultImpls.getLogged(this);
    }

    public String getName() {
        return PhoneTool.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return PhoneTool.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return PhoneTool.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return PhoneTool.DefaultImpls.getPromptFile(this);
    }

    public boolean getReportsEffect() {
        return PhoneTool.DefaultImpls.getReportsEffect(this);
    }

    public boolean getRoutable() {
        return PhoneTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.mibot.core.cap.phone.PhoneTool
    public boolean getSandboxCallable() {
        return PhoneTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getShowsScreenAfter() {
        return PhoneTool.DefaultImpls.getShowsScreenAfter(this);
    }

    public boolean getWideTarget() {
        return PhoneTool.DefaultImpls.getWideTarget(this);
    }

    public boolean getWithScreens() {
        return PhoneTool.DefaultImpls.getWithScreens(this);
    }

    public boolean getYieldsToSteer() {
        return PhoneTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return PhoneTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return PhoneTool.DefaultImpls.logTyped(this, o, r);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return PhoneTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return PhoneTool.DefaultImpls.offered(this, ctx);
    }

    static {
        String olVar = Prompts.INSTANCE.tool("phone_run", new Pair[0]);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "array");
        JsonElementBuildersKt.put(builder$iv, "minItems", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxItems", (Number) 30);
        JsonElementBuildersKt.put(builder$iv, "description", "Ordered commands. Each target is found again on the current screen before acting.");
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "type", "object");
        JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
        JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv4, "type", "string");
        Iterable $this$map$iv = CollectionsKt.listOf(new String[]{"launch", "tap", "type", "clear", "scroll", "swipe", "key", "back", "wait", "assert", "observe"});
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
            $this$map$iv = $this$map$iv;
        }
        builder$iv4.put("enum", new JsonArray((List) destination$iv$iv));
        Unit unit = Unit.INSTANCE;
        builder$iv3.put("op", builder$iv4.build());
        Iterator it = CollectionsKt.listOf(new String[]{"targetText", "resourceId", "role", "text", "packageName", "direction", "whenText", "key"}).iterator();
        while (it.hasNext()) {
            String key = (String) it.next();
            JsonObjectBuilder builder$iv5 = new JsonObjectBuilder();
            Iterator it2 = it;
            JsonElementBuildersKt.put(builder$iv5, "type", "string");
            Unit unit2 = Unit.INSTANCE;
            builder$iv3.put(key, builder$iv5.build());
            it = it2;
        }
        Iterator it3 = CollectionsKt.listOf(new String[]{"x", "y", "amount", "timeoutMs", "startX", "startY", "endX", "endY", "durationMs"}).iterator();
        while (it3.hasNext()) {
            String key2 = (String) it3.next();
            JsonObjectBuilder builder$iv6 = new JsonObjectBuilder();
            Iterator it4 = it3;
            JsonElementBuildersKt.put(builder$iv6, "type", "integer");
            Unit unit3 = Unit.INSTANCE;
            builder$iv3.put(key2, builder$iv6.build());
            it3 = it4;
        }
        JsonObjectBuilder builder$iv7 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv7, "type", "boolean");
        Unit unit4 = Unit.INSTANCE;
        builder$iv3.put("present", builder$iv7.build());
        JsonObjectBuilder builder$iv8 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv8, "type", "boolean");
        Unit unit5 = Unit.INSTANCE;
        builder$iv3.put("pressEnter", builder$iv8.build());
        JsonObjectBuilder builder$iv9 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv9, "type", "boolean");
        Unit unit6 = Unit.INSTANCE;
        builder$iv3.put("cold", builder$iv9.build());
        Unit unit7 = Unit.INSTANCE;
        builder$iv2.put("properties", builder$iv3.build());
        builder$iv2.put("required", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive("op"))));
        JsonElementBuildersKt.put(builder$iv2, "additionalProperties", false);
        Unit unit8 = Unit.INSTANCE;
        builder$iv.put("items", builder$iv2.build());
        Unit unit9 = Unit.INSTANCE;
        def = new ToolDef("phone_run", olVar, MapsKt.mapOf(TuplesKt.to("commands", builder$iv.build())), CollectionsKt.listOf("commands"));
    }

    public Verb getVerb() {
        return verb;
    }

    public Risk getRisk() {
        return risk;
    }

    public boolean getComposite() {
        return composite;
    }

    public String getLabel() {
        return label;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneRun$execute$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;"}, k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneRun$execute$2", f = "PhoneRun.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    static final class C00032 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00032(Args args, ToolContext toolContext, Continuation<? super C00032> continuation) {
            super(1, continuation);
            this.$a = args;
            this.$ctx = toolContext;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C00032(this.$a, this.$ctx, continuation);
        }

        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
        public final Object invokeSuspend(Object $result) throws ArgError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objRunCommands = PhoneRun.INSTANCE.runCommands(this.$a, this.$ctx, (Continuation) this);
                    return objRunCommands == coroutine_suspended ? coroutine_suspended : objRunCommands;
                case RunRecordExport.FORMAT /* 1 */:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        return ScreenContextKt.getSession(ctx).textOnly(new C00032(a, ctx, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:230:0x0e69  */
    /* JADX WARN: Code duplicated, block: B:232:0x0e81  */
    /* JADX WARN: Code duplicated, block: B:233:0x0e89 A[PHI: r0 r2 r4 r6 r9 r14 r43 r44
      0x0e89: PHI (r0v74 int) = (r0v51 int), (r0v78 int) binds: [B:231:0x0e7f, B:108:0x0859] A[DONT_GENERATE, DONT_INLINE]
      0x0e89: PHI (r2v82 java.lang.String) = (r2v33 java.lang.String), (r2v94 java.lang.String) binds: [B:231:0x0e7f, B:108:0x0859] A[DONT_GENERATE, DONT_INLINE]
      0x0e89: PHI (r4v45 int) = (r4v28 int), (r4v47 int) binds: [B:231:0x0e7f, B:108:0x0859] A[DONT_GENERATE, DONT_INLINE]
      0x0e89: PHI (r6v77 java.lang.String) = (r6v31 java.lang.String), (r6v92 java.lang.String) binds: [B:231:0x0e7f, B:108:0x0859] A[DONT_GENERATE, DONT_INLINE]
      0x0e89: PHI (r9v32 java.lang.Object) = (r9v9 java.lang.Object), (r9v39 java.lang.Object) binds: [B:231:0x0e7f, B:108:0x0859] A[DONT_GENERATE, DONT_INLINE]
      0x0e89: PHI (r14v43 java.lang.String) = (r14v16 java.lang.String), (r14v51 java.lang.String) binds: [B:231:0x0e7f, B:108:0x0859] A[DONT_GENERATE, DONT_INLINE]
      0x0e89: PHI (r43v21 java.lang.String) = (r43v10 java.lang.String), (r43v22 java.lang.String) binds: [B:231:0x0e7f, B:108:0x0859] A[DONT_GENERATE, DONT_INLINE]
      0x0e89: PHI (r44v20 java.lang.String) = (r44v9 java.lang.String), (r44v21 java.lang.String) binds: [B:231:0x0e7f, B:108:0x0859] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:235:0x0e97  */
    /* JADX WARN: Code duplicated, block: B:237:0x0e9f  */
    /* JADX WARN: Code duplicated, block: B:238:0x0ea4  */
    /* JADX WARN: Code duplicated, block: B:241:0x0ead  */
    /* JADX WARN: Code duplicated, block: B:242:0x0eaf  */
    /* JADX WARN: Code duplicated, block: B:244:0x0eb7  */
    /* JADX WARN: Code duplicated, block: B:245:0x0ebc  */
    /* JADX WARN: Code duplicated, block: B:247:0x0ec0  */
    /* JADX WARN: Code duplicated, block: B:250:0x0ec6  */
    /* JADX WARN: Code duplicated, block: B:252:0x0ec9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x0ecb  */
    /* JADX WARN: Code duplicated, block: B:254:0x0ece  */
    /* JADX WARN: Code duplicated, block: B:257:0x0efb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:258:0x0efc  */
    /* JADX WARN: Code duplicated, block: B:261:0x0f0d  */
    /* JADX WARN: Code duplicated, block: B:262:0x0f2c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0f42  */
    /* JADX WARN: Code duplicated, block: B:265:0x0f4e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0f98  */
    /* JADX WARN: Code duplicated, block: B:269:0x0fba  */
    /* JADX WARN: Code duplicated, block: B:278:0x105b  */
    /* JADX WARN: Code duplicated, block: B:279:0x105e  */
    /* JADX WARN: Code duplicated, block: B:281:0x1061  */
    /* JADX WARN: Code duplicated, block: B:282:0x1066  */
    /* JADX WARN: Code duplicated, block: B:285:0x106e  */
    /* JADX WARN: Code duplicated, block: B:286:0x1071  */
    /* JADX WARN: Code duplicated, block: B:289:0x10ab  */
    /* JADX WARN: Code duplicated, block: B:290:0x10ae  */
    /* JADX WARN: Code duplicated, block: B:292:0x10b1  */
    /* JADX WARN: Code duplicated, block: B:295:0x10be  */
    /* JADX WARN: Code duplicated, block: B:301:0x10cf  */
    /* JADX WARN: Code duplicated, block: B:304:0x10dd  */
    /* JADX WARN: Code duplicated, block: B:306:0x10e5  */
    /* JADX WARN: Code duplicated, block: B:307:0x10eb  */
    /* JADX WARN: Code duplicated, block: B:309:0x10f3  */
    /* JADX WARN: Code duplicated, block: B:310:0x10f6  */
    /* JADX WARN: Code duplicated, block: B:313:0x10ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:314:0x1101  */
    /* JADX WARN: Code duplicated, block: B:315:0x110a  */
    /* JADX WARN: Code duplicated, block: B:318:0x110e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x1110  */
    /* JADX WARN: Code duplicated, block: B:320:0x1119  */
    /* JADX WARN: Code duplicated, block: B:322:0x111c  */
    /* JADX WARN: Code duplicated, block: B:323:0x1121  */
    /* JADX WARN: Code duplicated, block: B:324:0x114a  */
    /* JADX WARN: Code duplicated, block: B:326:0x115c  */
    /* JADX WARN: Code duplicated, block: B:330:0x11ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x0541  */
    /* JADX WARN: Code duplicated, block: B:44:0x0559  */
    /* JADX WARN: Code duplicated, block: B:45:0x055d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0560  */
    /* JADX WARN: Code duplicated, block: B:49:0x0569  */
    /* JADX WARN: Code duplicated, block: B:51:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:53:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x05e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x0608  */
    /* JADX WARN: Code duplicated, block: B:60:0x063e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0662  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v55, types: [int] */
    /* JADX WARN: Type inference failed for: r11v60 */
    /* JADX WARN: Type inference failed for: r11v63 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:261:0x0f0d -> B:276:0x103b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:274:0x1018 -> B:275:0x1028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object runCommands(com.mibot.core.tool.Args r66, com.mibot.core.tool.ToolContext r67, kotlin.coroutines.Continuation<? super com.mibot.core.tool.ToolExecution> r68) throws com.mibot.core.tool.ArgError {
        /*
            Method dump skipped, instruction units count: 5026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.phone.PhoneRun.runCommands(com.mibot.core.tool.Args, com.mibot.core.tool.ToolContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneRun$Target;", "", "ref", "", "snapshotId", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRef", "()Ljava/lang/String;", "getSnapshotId", "getError", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    private static final /* data */ class Target {
        private final String error;
        private final String ref;
        private final String snapshotId;

        public Target() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Target copy$default(Target target, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = target.ref;
            }
            if ((i & 2) != 0) {
                str2 = target.snapshotId;
            }
            if ((i & 4) != 0) {
                str3 = target.error;
            }
            return target.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRef() {
            return this.ref;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSnapshotId() {
            return this.snapshotId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Target copy(String ref, String snapshotId, String error) {
            return new Target(ref, snapshotId, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Target)) {
                return false;
            }
            Target target = (Target) other;
            return Intrinsics.areEqual(this.ref, target.ref) && Intrinsics.areEqual(this.snapshotId, target.snapshotId) && Intrinsics.areEqual(this.error, target.error);
        }

        public int hashCode() {
            return ((((this.ref == null ? 0 : this.ref.hashCode()) * 31) + (this.snapshotId == null ? 0 : this.snapshotId.hashCode())) * 31) + (this.error != null ? this.error.hashCode() : 0);
        }

        public String toString() {
            return "Target(ref=" + this.ref + ", snapshotId=" + this.snapshotId + ", error=" + this.error + ")";
        }

        public Target(String ref, String snapshotId, String error) {
            this.ref = ref;
            this.snapshotId = snapshotId;
            this.error = error;
        }

        public /* synthetic */ Target(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        public final String getError() {
            return this.error;
        }

        public final String getRef() {
            return this.ref;
        }

        public final String getSnapshotId() {
            return this.snapshotId;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:172:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object select(SubActions subActions, ToolContext toolContext, int i, JsonObject command, boolean editable, Continuation<? super Target> continuation) {
        C00061 c00061;
        JsonObjectBuilder $this$select_u24lambda_u2430;
        Object objRun;
        boolean editable2;
        String text;
        String sid;
        List listEmptyList;
        String contentOrNull;
        boolean z;
        boolean z2;
        if (continuation instanceof C00061) {
            c00061 = (C00061) continuation;
            if ((c00061.label & Integer.MIN_VALUE) != 0) {
                c00061.label -= Integer.MIN_VALUE;
            } else {
                c00061 = new C00061(continuation);
            }
        } else {
            c00061 = new C00061(continuation);
        }
        Object $result = c00061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z3 = false;
        switch (c00061.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String text2 = string(command, "targetText");
                String id = string(command, "resourceId");
                String role = string(command, "role");
                if (text2 == null && id == null && role == null) {
                    if (editable) {
                        return new Target(null, null, null, 7, null);
                    }
                    Integer x = integer(command, "x");
                    Integer y = integer(command, "y");
                    if (x != null && new IntRange(0, 999).contains(x.intValue())) {
                        IntRange intRange = new IntRange(0, 999);
                        if (y != null && intRange.contains(y.intValue())) {
                            z3 = true;
                        }
                        if (z3) {
                            return new Target(null, null, null, 7, null);
                        }
                    }
                    return new Target(null, null, "target_required", 3, null);
                }
                JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                if (text2 != null) {
                    $this$select_u24lambda_u2430 = builder$iv;
                    JsonElementBuildersKt.put($this$select_u24lambda_u2430, "text", text2);
                } else {
                    $this$select_u24lambda_u2430 = builder$iv;
                }
                if (id != null) {
                    JsonElementBuildersKt.put($this$select_u24lambda_u2430, "resourceId", id);
                }
                if (role != null) {
                    JsonElementBuildersKt.put($this$select_u24lambda_u2430, "role", role);
                }
                JsonElementBuildersKt.put($this$select_u24lambda_u2430, "limit", Boxing.boxInt(100));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = builder$iv.build();
                c00061.L$0 = text2;
                c00061.Z$0 = editable;
                c00061.label = 1;
                objRun = run(subActions, toolContext, i, "phone_query", jsonObjectBuild, c00061);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                editable2 = editable;
                text = text2;
                break;
                break;
            case RunRecordExport.FORMAT /* 1 */:
                editable2 = c00061.Z$0;
                text = (String) c00061.L$0;
                ResultKt.throwOnFailure($result);
                objRun = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ToolExecution query = (ToolExecution) objRun;
        if (!Intrinsics.areEqual(query.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
            return new Target(null, null, "query_failed", 3, null);
        }
        if (Intrinsics.areEqual(query.getContent().get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
            return new Target(null, null, "ambiguous_target", 3, null);
        }
        Object obj = query.getContent().get("snapshotId");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (sid = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return new Target(null, null, "no_snapshot", 3, null);
        }
        String refKey = editable2 ? "editRef" : "actionRef";
        Object obj2 = query.getContent().get("matches");
        Iterable iterableEmptyList = (List) (obj2 instanceof JsonArray ? (JsonArray) obj2 : null);
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable<Object> $this$forEach$iv$iv$iv = iterableEmptyList;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
            JsonObject jsonObject = element$iv$iv instanceof JsonObject ? (JsonObject) element$iv$iv : null;
            if (jsonObject != null) {
                destination$iv$iv.add(jsonObject);
            }
        }
        Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
            JsonObject it = (JsonObject) element$iv$iv2;
            JsonElement jsonElement = (JsonElement) it.get(refKey);
            if (jsonElement == null) {
                jsonElement = (JsonElement) it.get("ref");
            }
            if (jsonElement instanceof JsonPrimitive) {
                z = false;
                if (!Intrinsics.areEqual(it.get("enabled"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
                    z2 = true;
                }
                if (z2) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            } else {
                z = false;
            }
            z2 = z;
            if (z2) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        List all = (List) destination$iv$iv2;
        if (text != null) {
            List $this$filterTo$iv$iv2 = all;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filterTo$iv$iv2) {
                Object obj3 = ((JsonObject) element$iv$iv3).get("name");
                JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                if ((jsonPrimitive2 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null || !StringsKt.equals(contentOrNull, text, true)) ? false : true) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
            }
            listEmptyList = (List) destination$iv$iv3;
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List exact = listEmptyList;
        if (!(!exact.isEmpty())) {
            exact = null;
        }
        if (exact != null) {
            all = exact;
        }
        Iterable $this$filterTo$iv$iv3 = all;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv4 : $this$filterTo$iv$iv3) {
            if (Intrinsics.areEqual(((JsonObject) element$iv$iv4).get(editable2 ? "editable" : "clickable"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                destination$iv$iv4.add(element$iv$iv4);
            }
        }
        List preferred = (List) destination$iv$iv4;
        List list = !preferred.isEmpty() ? preferred : null;
        if (list != null) {
            all = list;
        }
        if (all.size() != 1) {
            return new Target(null, null, all.isEmpty() ? "target_not_found" : "ambiguous_target", 3, null);
        }
        JsonElement jsonElement2 = (JsonElement) ((JsonObject) CollectionsKt.single(all)).get(refKey);
        if (jsonElement2 == null) {
            jsonElement2 = (JsonElement) ((JsonObject) CollectionsKt.single(all)).get("ref");
        }
        Intrinsics.checkNotNull(jsonElement2, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
        return new Target(((JsonPrimitive) jsonElement2).getContent(), sid, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object run(SubActions sub, ToolContext ctx, int index, String name, JsonObject args, Continuation<? super ToolExecution> continuation) {
        return sub.run(new Part.ToolCall(ctx.getCallId() + "." + (index + 1) + "." + name, name, args.toString(), (String) null, 8, (DefaultConstructorMarker) null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object awaitText(ToolContext ctx, String text, boolean present, int timeoutMs, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objHasText;
        int timeoutMs2;
        String text2;
        ToolContext toolContext;
        boolean present2;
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
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = text;
                anonymousClass1.Z$0 = present;
                anonymousClass1.I$0 = timeoutMs;
                anonymousClass1.label = 1;
                objHasText = hasText(ctx, text, anonymousClass1);
                if (objHasText == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timeoutMs2 = timeoutMs;
                text2 = text;
                toolContext = ctx;
                present2 = present;
                break;
                break;
            case RunRecordExport.FORMAT /* 1 */:
                int timeoutMs3 = anonymousClass1.I$0;
                present2 = anonymousClass1.Z$0;
                String text3 = (String) anonymousClass1.L$1;
                ToolContext ctx2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                timeoutMs2 = timeoutMs3;
                text2 = text3;
                toolContext = ctx2;
                objHasText = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) objHasText).booleanValue() == present2) {
            return Boxing.boxBoolean(true);
        }
        if (timeoutMs2 == 0) {
            return Boxing.boxBoolean(false);
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(toolContext, present2, text2, timeoutMs2, null);
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        Object objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass2, anonymousClass1);
        if (objWaitOrSteer == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objWaitOrSteer;
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneRun$awaitText$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneRun$awaitText$2", f = "PhoneRun.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ boolean $present;
        final /* synthetic */ String $text;
        final /* synthetic */ int $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ToolContext toolContext, boolean z, String str, int i, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$ctx = toolContext;
            this.$present = z;
            this.$text = str;
            this.$timeoutMs = i;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$ctx, this.$present, this.$text, this.$timeoutMs, continuation);
        }

        public final Object invoke(Continuation<? super Boolean> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ScreenPort screen = ScreenContextKt.getScreen(this.$ctx);
                    String str = this.$present ? "appear" : "disappear";
                    this.label = 1;
                    Object objWaitFor = screen.waitFor(str, this.$text, this.$timeoutMs, (Continuation) this);
                    return objWaitFor == coroutine_suspended ? coroutine_suspended : objWaitFor;
                case RunRecordExport.FORMAT /* 1 */:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object hasText(ToolContext ctx, String text, Continuation<? super Boolean> continuation) {
        C00041 c00041;
        Object objPeek;
        if (continuation instanceof C00041) {
            c00041 = (C00041) continuation;
            if ((c00041.label & Integer.MIN_VALUE) != 0) {
                c00041.label -= Integer.MIN_VALUE;
            } else {
                c00041 = new C00041(continuation);
            }
        } else {
            c00041 = new C00041(continuation);
        }
        Object $result = c00041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00041.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ScreenSession session = ScreenContextKt.getSession(ctx);
                c00041.L$0 = text;
                c00041.label = 1;
                objPeek = session.peek(c00041);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case RunRecordExport.FORMAT /* 1 */:
                String text2 = (String) c00041.L$0;
                ResultKt.throwOnFailure($result);
                text = text2;
                objPeek = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot snapshot = (ScreenSnapshot) objPeek;
        if (snapshot == null) {
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(Intrinsics.areEqual(PhoneAutomationEngine.INSTANCE.find(snapshot, new PhoneAutomationEngine.Query(text, null, null, 6, null), 1).get("total"), JsonElementKt.JsonPrimitive(Boxing.boxInt(0))) ? false : true);
    }

    private final JsonObject row(int index, String op, boolean ok, String error, boolean executed) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "n", Integer.valueOf(index + 1));
        JsonElementBuildersKt.put(builder$iv, "op", op);
        JsonElementBuildersKt.put(builder$iv, "ok", Boolean.valueOf(ok));
        if (!executed) {
            JsonElementBuildersKt.put(builder$iv, "executed", false);
        }
        if (error != null) {
            JsonElementBuildersKt.put(builder$iv, "error", error);
        }
        return builder$iv.build();
    }

    private final ToolExecution failed(String error) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", false);
        JsonElementBuildersKt.put(builder$iv, "error", error);
        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
    }

    private final String string(JsonObject $this$string, String key) {
        String it;
        Object obj = $this$string.get(key);
        JsonPrimitive it2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (it2 == null) {
            return null;
        }
        if (!it2.isString()) {
            it2 = null;
        }
        if (it2 == null || (it = it2.getContent()) == null || StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }

    private final Integer integer(JsonObject $this$integer, String key) {
        Object obj = $this$integer.get(key);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: renamed from: boolean, reason: not valid java name */
    private final Boolean m5boolean(JsonObject $this$boolean, String key) {
        JsonElement jsonElement = (JsonElement) $this$boolean.get(key);
        if (Intrinsics.areEqual(jsonElement, JsonElementKt.JsonPrimitive(true))) {
            return true;
        }
        return Intrinsics.areEqual(jsonElement, JsonElementKt.JsonPrimitive(false)) ? false : null;
    }
}
