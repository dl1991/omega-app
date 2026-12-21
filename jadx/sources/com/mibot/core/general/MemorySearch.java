package com.mibot.core.general;

import com.mibot.core.memory.MemoryIndex;
import com.mibot.core.memory.MemoryItem;
import com.mibot.core.memory.MemoryStore;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: MemoryTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001cJ&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lcom/mibot/core/general/MemorySearch;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "concurrency", "Lcom/mibot/core/tool/Concurrency;", "getConcurrency", "()Lcom/mibot/core/tool/Concurrency;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observations", "", "Lcom/mibot/core/observation/Observation;", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "log", "Lcom/mibot/core/tool/EvidenceLog;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemorySearch implements AgentTool {
    public static final MemorySearch INSTANCE = new MemorySearch();
    private static final Verb verb = Verb.MemorySearch;
    private static final Risk risk = Risk.Read;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;
    private static final ToolDef def = new ToolDef("memory_search", Prompts.INSTANCE.tool("memory_search", new Pair[0]), MapsKt.mapOf(TuplesKt.to("query", ToolDefKt.str$default("Words to look for, 1-100 characters.", (List) null, 2, (Object) null))), CollectionsKt.listOf("query"));

    private MemorySearch() {
    }

    public String aimAt(JsonObject o) {
        return AgentTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return AgentTool.DefaultImpls.approvalRisk(this, args);
    }

    public ToolDef def(ToolContext ctx) {
        return AgentTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return AgentTool.DefaultImpls.getApprovalRisk(this);
    }

    public boolean getBatchable() {
        return AgentTool.DefaultImpls.getBatchable(this);
    }

    public String getCapability() {
        return AgentTool.DefaultImpls.getCapability(this);
    }

    public boolean getComposite() {
        return AgentTool.DefaultImpls.getComposite(this);
    }

    public String getDescription() {
        return AgentTool.DefaultImpls.getDescription(this);
    }

    public Entry getEntry() {
        return AgentTool.DefaultImpls.getEntry(this);
    }

    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
    }

    public String getLabel() {
        return AgentTool.DefaultImpls.getLabel(this);
    }

    public boolean getLogged() {
        return AgentTool.DefaultImpls.getLogged(this);
    }

    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return AgentTool.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return AgentTool.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return AgentTool.DefaultImpls.getPromptFile(this);
    }

    public boolean getReportsEffect() {
        return AgentTool.DefaultImpls.getReportsEffect(this);
    }

    public boolean getRoutable() {
        return AgentTool.DefaultImpls.getRoutable(this);
    }

    public boolean getSandboxCallable() {
        return AgentTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getShowsScreenAfter() {
        return AgentTool.DefaultImpls.getShowsScreenAfter(this);
    }

    public boolean getWideTarget() {
        return AgentTool.DefaultImpls.getWideTarget(this);
    }

    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return AgentTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return AgentTool.DefaultImpls.logTyped(this, o, r);
    }

    public boolean offered(ToolContext ctx) {
        return AgentTool.DefaultImpls.offered(this, ctx);
    }

    public Verb getVerb() {
        return verb;
    }

    public Risk getRisk() {
        return risk;
    }

    public Concurrency getConcurrency() {
        return concurrency;
    }

    public ToolDef getDef() {
        return def;
    }

    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return MemoryToolsKt.memoryOn(ctx);
    }

    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        String q = Args.str$default(a, "query", 0, 100, 2, (Object) null);
        Intrinsics.checkNotNull(q);
        MemoryStore memory = ctx.getConfig().getMemory();
        Intrinsics.checkNotNull(memory);
        final List found = MemoryIndex.search$default(new MemoryIndex((List) memory.getItems().getValue()), q, 8, false, 4, (Object) null);
        List $this$map$iv = found;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            MemoryItem m = (MemoryItem) ((Pair) item$iv$iv).component1();
            destination$iv$iv.add(m.getId());
        }
        ctx.noteMemorySearch((List) destination$iv$iv);
        return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.MemorySearch$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return MemorySearch.execute$lambda$3(found, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(List $found, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        List $this$map$iv = $found;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            MemoryItem m = (MemoryItem) ((Pair) item$iv$iv).component1();
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "id", m.getId());
            JsonElementBuildersKt.put(builder$iv, "kind", m.getKind().name());
            JsonElementBuildersKt.put(builder$iv, "content", m.getContent());
            destination$iv$iv.add(builder$iv.build());
        }
        $this$ok.put("memories", new JsonArray((List) destination$iv$iv));
        return Unit.INSTANCE;
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(true))) {
            return CollectionsKt.emptyList();
        }
        Object obj = r.getContent().get("memories");
        Observation observation = null;
        JsonArray list = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (list != null) {
            JsonArray it = list;
            if (((Collection) it).isEmpty()) {
                list = null;
            }
            if (list != null) {
                observation = new Observation(ObsKind.UserSaid, CollectionsKt.joinToString$default((Iterable) list, "\n", "记忆检索「" + EvidenceLogKt.argStr(o, "query") + "」:\n", (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.general.MemorySearch$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj2) {
                        return MemorySearch.observations$lambda$6$lambda$5((JsonElement) obj2);
                    }
                }, 28, (Object) null), "memory", (Place) null, (String) null, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4088, (DefaultConstructorMarker) null);
            }
        }
        return CollectionsKt.listOfNotNull(observation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence observations$lambda$6$lambda$5(JsonElement m) {
        Intrinsics.checkNotNullParameter(m, "m");
        JsonObject jsonObject = m instanceof JsonObject ? (JsonObject) m : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("content") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (contentOrNull == null) {
            contentOrNull = "";
        }
        return contentOrNull;
    }
}
