package com.mibot.core.general;

import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolsKt;
import com.mibot.core.tool.Verb;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: OutcomeTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/general/EndNotDone;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EndNotDone implements AgentTool {
    public static final EndNotDone INSTANCE = new EndNotDone();
    private static final Verb verb = Verb.EndNotDone;
    private static final String label = "说明没办成的原因";
    private static final Risk risk = Risk.Read;
    private static final ToolDef def = new ToolDef("end_not_done", Prompts.INSTANCE.tool("end_not_done", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("message", ToolDefKt.str$default("The concrete blocker, what was and was not completed, and the screen's current state.", (List) null, 2, (Object) null)), TuplesKt.to("subtype", ToolDefKt.str("Failure kind (default interaction_failed).", ToolsKt.getFAILURE_SUBTYPES())), TuplesKt.to("recoverable", ToolDefKt.bool("Whether a retry could still succeed (default false)."))}), CollectionsKt.listOf("message"));

    private EndNotDone() {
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

    public Concurrency getConcurrency() {
        return AgentTool.DefaultImpls.getConcurrency(this);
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

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return AgentTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return AgentTool.DefaultImpls.offered(this, ctx);
    }

    public Verb getVerb() {
        return verb;
    }

    public String getLabel() {
        return label;
    }

    public Risk getRisk() {
        return risk;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        String m = Args.str$default(a, "message", 0, 8000, 2, (Object) null);
        Intrinsics.checkNotNull(m);
        String st = Args.str$default(a, "subtype", 0, 0, 6, (Object) null);
        if (st == null) {
            st = "interaction_failed";
        }
        if (!ToolsKt.getFAILURE_SUBTYPES().contains(st)) {
            throw new ArgError("subtype", "must be one of " + CollectionsKt.joinToString$default(ToolsKt.getFAILURE_SUBTYPES(), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        boolean rec = a.bool("recoverable", false);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
        JsonElementBuildersKt.put(builder$iv, "reported", Boxing.boxBoolean(true));
        JsonElementBuildersKt.put(builder$iv, "subtype", st);
        JsonElementBuildersKt.put(builder$iv, "recoverable", Boxing.boxBoolean(rec));
        JsonElementBuildersKt.put(builder$iv, "counts_as_failure", Boxing.boxBoolean(false));
        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, new Outcome.Failure(m, st, rec), (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4086, (DefaultConstructorMarker) null);
    }
}
