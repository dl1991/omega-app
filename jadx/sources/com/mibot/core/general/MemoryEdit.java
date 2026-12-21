package com.mibot.core.general;

import com.mibot.core.memory.Change;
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
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: MemoryTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mibot/core/general/MemoryEdit;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "quotesExactId", "quote", "", "id", "UPDATE_REQUEST", "Lkotlin/text/Regex;", "DELETE_REQUEST", "UPDATE_NEGATION", "DELETE_NEGATION", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryEdit implements AgentTool {
    private static final Regex DELETE_NEGATION;
    private static final Regex DELETE_REQUEST;
    private static final Regex UPDATE_NEGATION;
    private static final Regex UPDATE_REQUEST;
    private static final ToolDef def;
    public static final MemoryEdit INSTANCE = new MemoryEdit();
    private static final Verb verb = Verb.MemoryEdit;
    private static final Risk risk = Risk.Read;

    private MemoryEdit() {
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
        String olVar = Prompts.INSTANCE.tool("memory_edit", new Pair[0]);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "array");
        JsonElementBuildersKt.put(builder$iv, "description", "For update: optional replacement search words, up to 8.");
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "type", "string");
        Unit unit = Unit.INSTANCE;
        builder$iv.put("items", builder$iv2.build());
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("memory_edit", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("op", ToolDefKt.str("update = replace content and optionally keywords; delete = forget the entry.", CollectionsKt.listOf(new String[]{"update", "delete"}))), TuplesKt.to("id", ToolDefKt.str$default("Exact stable id returned by memory_search. Never guess an id or choose between multiple plausible entries.", (List) null, 2, (Object) null)), TuplesKt.to("content", ToolDefKt.str$default("For update: the replacement sentence, at most 200 characters.", (List) null, 2, (Object) null)), TuplesKt.to("quote", ToolDefKt.str$default("The current user message explicitly requesting this update or deletion.", (List) null, 2, (Object) null)), TuplesKt.to("keywords", builder$iv.build())}), CollectionsKt.listOf(new String[]{"op", "id", "quote"}));
        UPDATE_REQUEST = new Regex("修改|改成|改为|更新|更正|改掉|编辑|\\b(?:update|change|edit|correct)\\b", RegexOption.IGNORE_CASE);
        DELETE_REQUEST = new Regex("删除|删掉|删了|忘掉|忘记|别记|不要记|取消记忆|\\b(?:delete|forget|remove)\\b", RegexOption.IGNORE_CASE);
        UPDATE_NEGATION = new Regex("(?:不|别|无需|无须|不用|不必|不要|不能|不准|禁止)\\s*(?:要|用|再|去)?\\s*(?:修改|改成|改为|更新|更正|改掉|编辑)|\\b(?:do\\s+not|don't|dont|never|no\\s+need\\s+to)\\s+(?:update|change|edit|correct)\\b", RegexOption.IGNORE_CASE);
        DELETE_NEGATION = new Regex("(?:不|别|无需|无须|不用|不必|不要|不能|不准|禁止)\\s*(?:要|用|再|去)?\\s*(?:删(?:除|掉|了)?|忘掉|忘记)|\\b(?:do\\s+not|don't|dont|never)\\s+(?:delete|forget|remove)\\b", RegexOption.IGNORE_CASE);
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
    /* JADX WARN: Code duplicated, block: B:35:0x00f6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError, MemoryRejected {
        Pair pair;
        boolean requested;
        Object changed;
        RunProvenance provenance;
        RunOrigin origin;
        boolean z;
        boolean z2;
        final String op = Args.str$default(a, "op", 0, 0, 6, (Object) null);
        Intrinsics.checkNotNull(op);
        final String id = Args.str$default(a, "id", 0, ScreenSessionKt.MAX_ELEMENTS, 2, (Object) null);
        Intrinsics.checkNotNull(id);
        String quote = Args.str$default(a, "quote", 0, 1000, 2, (Object) null);
        Intrinsics.checkNotNull(quote);
        String content = Args.str$default(a, "content", 0, ScreenSessionKt.MAX_ELEMENTS, 2, (Object) null);
        List keywords = a.strList("keywords", 0, 8, 30);
        if (Intrinsics.areEqual(op, "update") && content == null) {
            throw new ArgError("content", "required for update");
        }
        UserUtterances utterances = ctx.getConfig().getUtterances();
        Intrinsics.checkNotNull(utterances);
        List messages = utterances.matchingCurrentMessages$core(quote);
        if (messages.isEmpty()) {
            return ToolResultsKt.fail("quote_not_from_user", Feedback.INSTANCE.get("memory.edit_quote_not_from_user"), false);
        }
        if (Intrinsics.areEqual(op, "update")) {
            pair = TuplesKt.to(UPDATE_REQUEST, UPDATE_NEGATION);
        } else {
            if (!Intrinsics.areEqual(op, "delete")) {
                throw new ArgError("op", "must be update or delete");
            }
            pair = TuplesKt.to(DELETE_REQUEST, DELETE_NEGATION);
        }
        Regex request = (Regex) pair.component1();
        Regex negation = (Regex) pair.component2();
        if (request.containsMatchIn(quote)) {
            List $this$none$iv = messages;
            if (!($this$none$iv instanceof Collection) || !$this$none$iv.isEmpty()) {
                Iterator it = $this$none$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Object element$iv = it.next();
                    Iterable $this$none$iv2 = $this$none$iv;
                    if (negation.containsMatchIn((CharSequence) element$iv)) {
                        z2 = false;
                        break;
                    }
                    $this$none$iv = $this$none$iv2;
                }
            } else {
                z2 = true;
            }
            if (z2) {
                requested = true;
            } else {
                requested = false;
            }
        } else {
            requested = false;
        }
        if (!requested) {
            return ToolResultsKt.fail("edit_not_requested", Feedback.INSTANCE.get("memory.edit_not_requested"), false);
        }
        List candidates = ctx.memorySearchCandidates();
        if (candidates == null || !candidates.contains(id)) {
            return ToolResultsKt.fail("not_found", Feedback.INSTANCE.get("memory.not_found"), true);
        }
        if (candidates.size() > 1 && !quotesExactId(quote, id)) {
            return ToolResultsKt.fail("ambiguous_target", Feedback.INSTANCE.get("memory.ambiguous_target"), false);
        }
        if (Intrinsics.areEqual(op, "update")) {
            Intrinsics.checkNotNull(content);
            Iterable $this$any$iv = CollectionsKt.plus(CollectionsKt.listOf(content), keywords == null ? CollectionsKt.emptyList() : keywords);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it2.next();
                    Iterable $this$any$iv2 = $this$any$iv;
                    String it3 = (String) element$iv2;
                    if (!utterances.unsupportedSpecifics(it3, quote).isEmpty()) {
                        z = true;
                        break;
                    }
                    $this$any$iv = $this$any$iv2;
                }
            } else {
                z = false;
            }
            if (z) {
                return ToolResultsKt.fail("content_not_from_user", Feedback.INSTANCE.get("memory.content_not_from_user"), false);
            }
        }
        MemoryStore store = ctx.getConfig().getMemory();
        Intrinsics.checkNotNull(store);
        if (Intrinsics.areEqual(op, "update")) {
            Intrinsics.checkNotNull(content);
            String string = StringsKt.trim(quote).toString();
            String conversationId = ctx.getConfig().getConversationId();
            long jLongValue = ((Number) store.getClock().invoke()).longValue();
            RunSpec runSpec = ctx.getConfig().getRunSpec();
            changed = store.update-BWLJW6A(id, content, keywords, new MemorySource("user_said", string, conversationId, jLongValue, (runSpec == null || (provenance = runSpec.getProvenance()) == null || (origin = provenance.getOrigin()) == null) ? null : origin.name()));
        } else {
            if (!Intrinsics.areEqual(op, "delete")) {
                throw new ArgError("op", "must be update or delete");
            }
            changed = store.forget-IoAF18A(id);
        }
        Change p0 = (Change) (Result.isFailure-impl(changed) ? null : changed);
        if (p0 != null) {
            ctx.noteSaved(p0);
        }
        MemoryRejected memoryRejected = Result.exceptionOrNull-impl(changed);
        if (memoryRejected == null) {
            final Change c = (Change) changed;
            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.MemoryEdit$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return MemoryEdit.execute$lambda$5$lambda$4(op, id, c, (JsonObjectBuilder) obj);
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
            case 929498319:
                if (code.equals("duplicate_id")) {
                    return ToolResultsKt.fail("ambiguous_target", Feedback.INSTANCE.get("memory.ambiguous_target"), false);
                }
                throw memoryRejected;
            case 1615526678:
                if (code.equals("not_found")) {
                    return ToolResultsKt.fail("not_found", Feedback.INSTANCE.get("memory.not_found"), true);
                }
                throw memoryRejected;
            default:
                throw memoryRejected;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$5$lambda$4(String $op, String $id, Change $c, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "op", $op);
        JsonElementBuildersKt.put($this$ok, "id", $id);
        if ($c instanceof Change.Updated) {
            JsonElementBuildersKt.put($this$ok, "kind", ((Change.Updated) $c).getItem().getKind().name());
            JsonElementBuildersKt.put($this$ok, "status", ((Change.Updated) $c).getItem().getStatus().name());
        } else if ($c instanceof Change.Forgot) {
            JsonElementBuildersKt.put($this$ok, "deleted", true);
        } else {
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final boolean quotesExactId(String quote, String id) {
        return new Regex("(?<![A-Za-z0-9_-])" + Regex.Companion.escape(id) + "(?![A-Za-z0-9_-])").containsMatchIn(quote);
    }
}
