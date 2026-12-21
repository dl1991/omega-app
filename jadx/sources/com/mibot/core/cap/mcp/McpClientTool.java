package com.mibot.core.cap.mcp;

import com.mibot.core.action.ActionRisk;
import com.mibot.core.action.Risk;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.shell.RestoreWish;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0096@¢\u0006\u0002\u00104R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020)X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+¨\u00065"}, d2 = {"Lcom/mibot/core/cap/mcp/McpClientTool;", "Lcom/mibot/core/tool/AgentTool;", "capability", "", "endpoint", "Lcom/mibot/core/cap/mcp/McpEndpoint;", "descriptor", "Lcom/mibot/core/cap/mcp/McpToolDescriptor;", "name", "budget", "Lcom/mibot/core/cap/mcp/McpBudget;", "resultStore", "Lcom/mibot/core/cap/mcp/McpResultStore;", "previewChars", "", "trust", "Lcom/mibot/core/cap/mcp/McpTrust;", "<init>", "(Ljava/lang/String;Lcom/mibot/core/cap/mcp/McpEndpoint;Lcom/mibot/core/cap/mcp/McpToolDescriptor;Ljava/lang/String;Lcom/mibot/core/cap/mcp/McpBudget;Lcom/mibot/core/cap/mcp/McpResultStore;ILcom/mibot/core/cap/mcp/McpTrust;)V", "getCapability", "()Ljava/lang/String;", "schema", "Lkotlinx/serialization/json/JsonObject;", "approval", "Lcom/mibot/core/action/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "approvalRisk", "getApprovalRisk", "()Lcom/mibot/core/action/Risk;", "offScreen", "", "getOffScreen", "()Z", "logged", "getLogged", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = RestoreWish.REVIVE, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
final class McpClientTool implements AgentTool {
    private final Risk approval;
    private final Risk approvalRisk;
    private final McpBudget budget;
    private final String capability;
    private final ToolDef def;
    private final McpToolDescriptor descriptor;
    private final McpEndpoint endpoint;
    private final boolean logged;
    private final boolean offScreen;
    private final int previewChars;
    private final McpResultStore resultStore;
    private final com.mibot.core.tool.Risk risk;
    private final JsonObject schema;
    private final Verb verb;

    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActionRisk.values().length];
            try {
                iArr[ActionRisk.Read.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ActionRisk.Change.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0139  */
    public McpClientTool(String capability, McpEndpoint endpoint, McpToolDescriptor descriptor, String name, McpBudget budget, McpResultStore resultStore, int previewChars, McpTrust trust) {
        com.mibot.core.tool.Risk risk;
        String content;
        Intrinsics.checkNotNullParameter(capability, "capability");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(budget, "budget");
        Intrinsics.checkNotNullParameter(trust, "trust");
        this.capability = capability;
        this.endpoint = endpoint;
        this.descriptor = descriptor;
        this.budget = budget;
        this.resultStore = resultStore;
        this.previewChars = previewChars;
        this.schema = this.descriptor.getInputSchema();
        this.approval = McpClientKt.mcpApprovalRisk(this.descriptor.getAnnotations(), trust);
        String description = this.descriptor.getDescription();
        Object obj = this.schema.get("properties");
        Map $this$mapValues$iv = (Map) (obj instanceof JsonObject ? (JsonObject) obj : null);
        $this$mapValues$iv = $this$mapValues$iv == null ? MapsKt.emptyMap() : $this$mapValues$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            JsonObject jsonObject = (JsonElement) ((Map.Entry) element$iv$iv$iv).getValue();
            JsonObject jsonObject2 = jsonObject instanceof JsonObject ? jsonObject : null;
            if (jsonObject2 == null) {
                jsonObject2 = new JsonObject(MapsKt.emptyMap());
            }
            destination$iv$iv.put(key, jsonObject2);
        }
        Object obj2 = this.schema.get("required");
        Iterable iterable = (List) (obj2 instanceof JsonArray ? (JsonArray) obj2 : null);
        Iterable<JsonPrimitive> $this$mapNotNull$iv = iterable == null ? CollectionsKt.emptyList() : iterable;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv2 = new ArrayList();
        for (JsonPrimitive jsonPrimitive : $this$mapNotNull$iv) {
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            JsonPrimitive jsonPrimitive2 = jsonPrimitive instanceof JsonPrimitive ? jsonPrimitive : null;
            if (jsonPrimitive2 != null) {
                JsonPrimitive p = jsonPrimitive2;
                jsonPrimitive2 = p.isString() ? jsonPrimitive2 : null;
                if (jsonPrimitive2 != null) {
                    content = jsonPrimitive2.getContent();
                } else {
                    content = null;
                }
            } else {
                content = null;
            }
            if (content != null) {
                destination$iv$iv2.add(content);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
        }
        this.def = new ToolDef(name, description, destination$iv$iv, (List) destination$iv$iv2);
        this.verb = Verb.Interact;
        switch (WhenMappings.$EnumSwitchMapping$0[this.approval.getLevel().ordinal()]) {
            case RestoreWish.REVIVE /* 1 */:
                risk = com.mibot.core.tool.Risk.Read;
                break;
            case 2:
                risk = com.mibot.core.tool.Risk.Write;
                break;
            default:
                risk = com.mibot.core.tool.Risk.External;
                break;
        }
        this.risk = risk;
        this.approvalRisk = this.approval;
        this.offScreen = true;
        this.logged = getRisk() != com.mibot.core.tool.Risk.Read;
    }

    @Override // com.mibot.core.tool.AgentTool
    public String aimAt(JsonObject o) {
        return AgentTool.DefaultImpls.aimAt(this, o);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Risk approvalRisk(JsonObject args) {
        return AgentTool.DefaultImpls.approvalRisk(this, args);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        return AgentTool.DefaultImpls.available(this, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool
    public ToolDef def(ToolContext ctx) {
        return AgentTool.DefaultImpls.def(this, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public boolean getBatchable() {
        return AgentTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getComposite() {
        return AgentTool.DefaultImpls.getComposite(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return AgentTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getDescription() {
        return AgentTool.DefaultImpls.getDescription(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Entry getEntry() {
        return AgentTool.DefaultImpls.getEntry(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getLabel() {
        return AgentTool.DefaultImpls.getLabel(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getParams() {
        return AgentTool.DefaultImpls.getParams(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getPromptFile() {
        return AgentTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getReportsEffect() {
        return AgentTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public boolean getRoutable() {
        return AgentTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.mibot.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return AgentTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return AgentTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getWideTarget() {
        return AgentTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return AgentTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String logTyped(JsonObject o, ToolExecution r) {
        return AgentTool.DefaultImpls.logTyped(this, o, r);
    }

    @Override // com.mibot.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return AgentTool.DefaultImpls.observations(this, o, r, log);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean offered(ToolContext ctx) {
        return AgentTool.DefaultImpls.offered(this, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getCapability() {
        return this.capability;
    }

    @Override // com.mibot.core.tool.AgentTool
    public ToolDef getDef() {
        return this.def;
    }

    @Override // com.mibot.core.tool.ToolInfo
    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.mibot.core.tool.AgentTool
    public com.mibot.core.tool.Risk getRisk() {
        return this.risk;
    }

    @Override // com.mibot.core.tool.AgentTool
    public Risk getApprovalRisk() {
        return this.approvalRisk;
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getOffScreen() {
        return this.offScreen;
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getLogged() {
        return this.logged;
    }

    @Override // com.mibot.core.tool.AgentTool
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        return McpClientKt.mcpExecution(getCapability(), this.endpoint.getServerId(), this.descriptor.getName(), this.budget, this.descriptor.getEstimatedCostUnits(), this.resultStore, this.previewChars, new AnonymousClass2(a, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.mcp.McpClientTool$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/cap/mcp/McpResult;"}, k = 3, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.mcp.McpClientTool$execute$2", f = "McpClient.kt", i = {}, l = {358}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super McpResult>, Object> {
        final /* synthetic */ Args $a;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Args args, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$a = args;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return McpClientTool.this.new AnonymousClass2(this.$a, continuation);
        }

        public final Object invoke(Continuation<? super McpResult> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objCall = McpClientTool.this.endpoint.call(McpClientTool.this.descriptor.getName(), this.$a.getO(), (Continuation) this);
                    return objCall == coroutine_suspended ? coroutine_suspended : objCall;
                case RestoreWish.REVIVE /* 1 */:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
