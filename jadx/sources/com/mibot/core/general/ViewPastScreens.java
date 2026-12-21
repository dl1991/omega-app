package com.mibot.core.general;

import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.visual.Recall;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ViewPastScreens.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/general/ViewPastScreens;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "withScreens", "", "getWithScreens", "()Z", "concurrency", "Lcom/mibot/core/tool/Concurrency;", "getConcurrency", "()Lcom/mibot/core/tool/Concurrency;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewPastScreens implements AgentTool {
    private static final ToolDef def;
    public static final ViewPastScreens INSTANCE = new ViewPastScreens();
    private static final Verb verb = Verb.ViewPastScreens;
    private static final Risk risk = Risk.Read;
    private static final boolean withScreens = true;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;

    private ViewPastScreens() {
    }

    public String aimAt(JsonObject o) {
        return AgentTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return AgentTool.DefaultImpls.approvalRisk(this, args);
    }

    public boolean available(ToolContext ctx) {
        return AgentTool.DefaultImpls.available(this, ctx);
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

    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return AgentTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return AgentTool.DefaultImpls.logTyped(this, o, r);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return AgentTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return AgentTool.DefaultImpls.offered(this, ctx);
    }

    static {
        String olVar = Prompts.INSTANCE.tool("view_past_screens", new Pair[]{TuplesKt.to("keep", 20)});
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "array");
        JsonElementBuildersKt.put(builder$iv, "description", "1-5 screenshotIds from earlier screen reads.");
        JsonElementBuildersKt.put(builder$iv, "minItems", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxItems", (Number) 5);
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "type", "integer");
        JsonElementBuildersKt.put(builder$iv2, "minimum", (Number) 1);
        Unit unit = Unit.INSTANCE;
        builder$iv.put("items", builder$iv2.build());
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("view_past_screens", olVar, MapsKt.mapOf(TuplesKt.to("ids", builder$iv.build())), CollectionsKt.listOf("ids"));
    }

    public Verb getVerb() {
        return verb;
    }

    public Risk getRisk() {
        return risk;
    }

    public boolean getWithScreens() {
        return withScreens;
    }

    public Concurrency getConcurrency() {
        return concurrency;
    }

    public ToolDef getDef() {
        return def;
    }

    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        List ids;
        boolean z;
        Object element$iv;
        Recall it;
        List listIntList = a.intList("ids", 1, 5);
        Intrinsics.checkNotNull(listIntList);
        List ids2 = CollectionsKt.distinct(listIntList);
        List images = new ArrayList();
        List imageIds = new ArrayList();
        Iterable recalls = ctx.getShots().getRecalls();
        List $this$mapNotNull$iv = ids2;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            int id = ((Number) element$iv$iv$iv).intValue();
            Iterable $this$firstOrNull$iv = recalls;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (Recall) element$iv;
            } while (!(it.getId() == id));
            Recall recall = (Recall) element$iv;
            if (recall != null) {
                destination$iv$iv.add(recall);
            }
        }
        Iterable found = (List) destination$iv$iv;
        List $this$filter$iv = ids2;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            int id2 = ((Number) element$iv$iv).intValue();
            Iterable $this$none$iv = found;
            if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                ids = ids2;
                z = true;
            } else {
                Iterator it3 = $this$none$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        ids = ids2;
                        z = true;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    Recall it4 = (Recall) element$iv2;
                    ids = ids2;
                    if (it4.getId() == id2) {
                        z = false;
                        break;
                    }
                    ids2 = ids;
                }
            }
            if (z) {
                destination$iv$iv2.add(element$iv$iv);
            }
            ids2 = ids;
        }
        List missing = (List) destination$iv$iv2;
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(missing.isEmpty()));
        Iterable $this$map$iv = found;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Recall r = (Recall) item$iv$iv;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            Iterable found2 = found;
            JsonElementBuildersKt.put(builder$iv2, "id", Boxing.boxInt(r.getId()));
            JsonElementBuildersKt.put(builder$iv2, "step", Boxing.boxInt(r.getStep()));
            JsonElementBuildersKt.put(builder$iv2, "app", r.getApp());
            if (r.getPng() != null) {
                images.add(r.getPng());
                imageIds.add(Boxing.boxInt(r.getId()));
                JsonElementBuildersKt.put(builder$iv2, "imageAttached", Boxing.boxBoolean(true));
            } else {
                JsonElementBuildersKt.put(builder$iv2, "elementsText", r.getElementsText());
            }
            destination$iv$iv3.add(builder$iv2.build());
            $i$f$buildJsonObject = $i$f$buildJsonObject;
            found = found2;
        }
        builder$iv.put("screenshots", new JsonArray((List) destination$iv$iv3));
        if (!missing.isEmpty()) {
            List $this$map$iv2 = missing;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                Number p0 = (Number) item$iv$iv2;
                destination$iv$iv4.add(JsonElementKt.JsonPrimitive(p0));
            }
            builder$iv.put("missing", new JsonArray((List) destination$iv$iv4));
            JsonElementBuildersKt.put(builder$iv, "error", "screenshot_not_found");
            JsonElementBuildersKt.put(builder$iv, "message", Feedback.INSTANCE.format("recall_not_found", new Pair[]{TuplesKt.to("keep", Boxing.boxInt(20))}));
            JsonElementBuildersKt.put(builder$iv, "recoverable", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(builder$iv, "counts_as_failure", Boxing.boxBoolean(false));
        }
        JsonObject content = builder$iv.build();
        return new ToolExecution(content, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, images, (JsonObject) null, (JsonArray) null, imageIds, (List) null, (Place) null, 0L, 3806, (DefaultConstructorMarker) null);
    }
}
