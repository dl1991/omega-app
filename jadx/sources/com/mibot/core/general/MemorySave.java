package com.mibot.core.general;

import com.mibot.core.memory.Change;
import com.mibot.core.memory.MemoryKind;
import com.mibot.core.memory.MemoryRejected;
import com.mibot.core.memory.MemorySource;
import com.mibot.core.memory.MemoryStore;
import com.mibot.core.memory.UserUtterances;
import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.run.RunOrigin;
import com.mibot.core.run.RunProvenance;
import com.mibot.core.run.RunSpec;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenSessionKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: MemoryTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/general/MemorySave;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemorySave implements AgentTool {
    private static final ToolDef def;
    public static final MemorySave INSTANCE = new MemorySave();
    private static final Verb verb = Verb.MemorySave;
    private static final Risk risk = Risk.Read;

    private MemorySave() {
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

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return AgentTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return AgentTool.DefaultImpls.offered(this, ctx);
    }

    static {
        String olVar = Prompts.INSTANCE.tool("memory_save", new Pair[0]);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "array");
        JsonElementBuildersKt.put(builder$iv, "description", "Optional, up to 8 search words incl. synonyms.");
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "type", "string");
        Unit unit = Unit.INSTANCE;
        builder$iv.put("items", builder$iv2.build());
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("memory_save", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("kind", ToolDefKt.str("fact = about the user, preference = what the user likes, procedure = how the user wants a kind of task done.", CollectionsKt.listOf(new String[]{"fact", "preference", "procedure"}))), TuplesKt.to("content", ToolDefKt.str$default("One sentence in the third person, at most 200 characters, e.g. 用户点外卖不要香菜.", (List) null, 2, (Object) null)), TuplesKt.to("quote", ToolDefKt.str$default("The user's exact words this is based on.", (List) null, 2, (Object) null)), TuplesKt.to("keywords", builder$iv.build())}), CollectionsKt.listOf(new String[]{"kind", "content", "quote"}));
    }

    public Verb getVerb() {
        return verb;
    }

    public Risk getRisk() {
        return risk;
    }

    public ToolDef getDef() {
        return def;
    }

    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return MemoryToolsKt.memoryOn(ctx);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.memory.MemoryRejected */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError, MemoryRejected {
        Object next;
        boolean z;
        RunProvenance provenance;
        RunOrigin origin;
        MemoryKind it;
        String k = Args.str$default(a, "kind", 0, 0, 6, (Object) null);
        Intrinsics.checkNotNull(k);
        Iterator it2 = MemoryKind.getEntries().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (MemoryKind) next;
        } while (!Intrinsics.areEqual(it.name(), k));
        MemoryKind kind = (MemoryKind) next;
        if (kind == null) {
            throw new ArgError("kind", "must be fact, preference or procedure");
        }
        String content = Args.str$default(a, "content", 0, ScreenSessionKt.MAX_ELEMENTS, 2, (Object) null);
        Intrinsics.checkNotNull(content);
        String quote = Args.str$default(a, "quote", 0, 1000, 2, (Object) null);
        Intrinsics.checkNotNull(quote);
        List keywords = a.strList("keywords", 0, 8, 30);
        if (keywords == null) {
            keywords = CollectionsKt.emptyList();
        }
        UserUtterances utterances = ctx.getConfig().getUtterances();
        Intrinsics.checkNotNull(utterances);
        if (!utterances.containsMemoryQuote(quote)) {
            return ToolResultsKt.fail("quote_not_from_user", Feedback.INSTANCE.get("memory.quote_not_from_user"), false);
        }
        Iterable $this$any$iv = CollectionsKt.plus(CollectionsKt.listOf(content), keywords);
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it3 = $this$any$iv.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it3.next();
                String it4 = (String) element$iv;
                if (!utterances.unsupportedMemorySpecifics(it4, quote).isEmpty()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return ToolResultsKt.fail("content_not_from_user", Feedback.INSTANCE.get("memory.content_not_from_user"), false);
        }
        MemoryStore store = ctx.getConfig().getMemory();
        Intrinsics.checkNotNull(store);
        String string = StringsKt.trim(quote).toString();
        String conversationId = ctx.getConfig().getConversationId();
        long jLongValue = ((Number) store.getClock().invoke()).longValue();
        RunSpec runSpec = ctx.getConfig().getRunSpec();
        Object added = store.add-BWLJW6A(kind, content, keywords, new MemorySource("user_said", string, conversationId, jLongValue, (runSpec == null || (provenance = runSpec.getProvenance()) == null || (origin = provenance.getOrigin()) == null) ? null : origin.name()));
        Change change = (Change.Added) (Result.isFailure-impl(added) ? null : added);
        if (change != null) {
            Change p0 = change;
            ctx.noteSaved(p0);
        }
        MemoryRejected memoryRejected = Result.exceptionOrNull-impl(added);
        if (memoryRejected == null) {
            final Change.Added c = (Change.Added) added;
            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.MemorySave$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return MemorySave.execute$lambda$6$lambda$5(c, (JsonObjectBuilder) obj);
                }
            });
        }
        MemoryRejected memoryRejected2 = memoryRejected instanceof MemoryRejected ? memoryRejected : null;
        String code = memoryRejected2 != null ? memoryRejected2.getCode() : null;
        if (code == null) {
            throw memoryRejected;
        }
        switch (code.hashCode()) {
            case -994872697:
                if (code.equals("too_long")) {
                    throw new ArgError("content", "must be 1-200 characters");
                }
                throw memoryRejected;
            case -665462704:
                if (code.equals("unavailable")) {
                    return ToolResultsKt.fail("memory_unavailable", Feedback.INSTANCE.get("memory.unavailable"), false);
                }
                throw memoryRejected;
            case 465391254:
                if (code.equals("sensitive")) {
                    return ToolResultsKt.fail("sensitive", Feedback.INSTANCE.get("memory.sensitive"), false);
                }
                throw memoryRejected;
            case 1418401549:
                if (code.equals("memory_full")) {
                    return ToolResultsKt.fail("memory_full", Feedback.INSTANCE.get("memory.full"), false);
                }
                throw memoryRejected;
            default:
                throw memoryRejected;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$6$lambda$5(Change.Added $c, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "id", $c.getItem().getId());
        JsonElementBuildersKt.put($this$ok, "kind", $c.getItem().getKind().name());
        JsonElementBuildersKt.put($this$ok, "status", $c.getItem().getStatus().name());
        return Unit.INSTANCE;
    }
}
