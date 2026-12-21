package com.mibot.core.general;

import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.search.WebSearch;
import com.mibot.core.search.WebSearchHit;
import com.mibot.core.search.WebSearchResult;
import com.mibot.core.tool.AgentTool;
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
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: WebSearchTool.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010#R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006$"}, d2 = {"Lcom/mibot/core/general/WebSearchTool;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "offScreen", "", "getOffScreen", "()Z", "concurrency", "Lcom/mibot/core/tool/Concurrency;", "getConcurrency", "()Lcom/mibot/core/tool/Concurrency;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSearchTool implements AgentTool {
    public static final WebSearchTool INSTANCE = new WebSearchTool();
    private static final Verb verb = Verb.WebSearch;
    private static final String label = "搜索网页";
    private static final Risk risk = Risk.Read;
    private static final boolean offScreen = true;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;
    private static final ToolDef def = new ToolDef("web_search", Prompts.INSTANCE.tool("web_search", new Pair[]{TuplesKt.to("maxCount", 10)}), MapsKt.mapOf(new Pair[]{TuplesKt.to("query", ToolDefKt.str$default("Words to search for, 1-500 characters.", (List) null, 2, (Object) null)), TuplesKt.to("count", ToolDefKt.int("Optional result count, 1-10 (default 5).", 1, 10))}), CollectionsKt.listOf("query"));

    /* JADX INFO: renamed from: com.mibot.core.general.WebSearchTool$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebSearchTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.general.WebSearchTool", f = "WebSearchTool.kt", i = {0}, l = {46}, m = "execute", n = {"query"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSearchTool.this.execute(null, null, (Continuation) this);
        }
    }

    private WebSearchTool() {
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

    public boolean getLogged() {
        return AgentTool.DefaultImpls.getLogged(this);
    }

    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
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

    public boolean getOffScreen() {
        return offScreen;
    }

    public Concurrency getConcurrency() {
        return concurrency;
    }

    public ToolDef getDef() {
        return def;
    }

    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getConfig().getWebSearch() != null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Object objSearch;
        String query;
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
                String query2 = Args.str$default(a, "query", 0, 500, 2, (Object) null);
                Intrinsics.checkNotNull(query2);
                Integer numInt = a.int("count", 1, 10);
                int count = RangesKt.coerceIn(numInt != null ? numInt.intValue() : 5, 1, 10);
                WebSearch webSearch = ctx.getConfig().getWebSearch();
                if (webSearch == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                anonymousClass1.L$0 = query2;
                anonymousClass1.label = 1;
                objSearch = webSearch.search(query2, count, anonymousClass1);
                if (objSearch == coroutine_suspended) {
                    return coroutine_suspended;
                }
                query = query2;
                break;
                break;
            case 1:
                query = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objSearch = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        WebSearchResult.Success success = (WebSearchResult) objSearch;
        if (!(success instanceof WebSearchResult.Success)) {
            if (!(success instanceof WebSearchResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(builder$iv, "error", ((WebSearchResult.Failure) success).getCode());
            JsonElementBuildersKt.put(builder$iv, "message", ((WebSearchResult.Failure) success).getMessage());
            JsonElementBuildersKt.put(builder$iv, "fallback", "Use the browser tools to perform this search instead.");
            Long retryAfterSeconds = ((WebSearchResult.Failure) success).getRetryAfterSeconds();
            if (retryAfterSeconds != null) {
                JsonElementBuildersKt.put(builder$iv, "retryAfterSeconds", Boxing.boxLong(retryAfterSeconds.longValue()));
            }
            return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
        }
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "ok", Boxing.boxBoolean(true));
        Iterable $this$map$iv = success.getHits();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            WebSearchHit hit = (WebSearchHit) item$iv$iv;
            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv3, "title", Untrusted.INSTANCE.wrap(hit.getTitle()));
            JsonElementBuildersKt.put(builder$iv3, "url", Untrusted.INSTANCE.wrap(hit.getUrl()));
            JsonElementBuildersKt.put(builder$iv3, "snippet", Untrusted.INSTANCE.wrap(hit.getSnippet()));
            destination$iv$iv.add(builder$iv3.build());
        }
        builder$iv2.put("results", new JsonArray((List) destination$iv$iv));
        if (success.getHits().isEmpty()) {
            JsonElementBuildersKt.put(builder$iv2, "hint", "No results. Try a different query or use the browser tools to search.");
        }
        JsonObject jsonObjectBuild = builder$iv2.build();
        Iterable $this$map$iv2 = success.getHits();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            WebSearchHit hit2 = (WebSearchHit) item$iv$iv2;
            destination$iv$iv2.add(new Observation(ObsKind.Read, hit2.getTitle() + "\n" + hit2.getSnippet(), "web_search", Place.Companion.page(hit2.getUrl()), hit2.getTitle(), (List) null, Trust.Untrusted, (String) null, (InputHints) null, 0, 0L, 0, SpawnAgent.DEFAULT_RESULT_CHARS, (DefaultConstructorMarker) null));
        }
        List it = (List) destination$iv$iv2;
        if (!(!it.isEmpty())) {
            it = null;
        }
        return new ToolExecution(jsonObjectBuild, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, it == null ? CollectionsKt.listOf(new Observation(ObsKind.Read, "No web search results for: " + query, "web_search", (Place) null, (String) null, (List) null, Trust.Trusted, (String) null, (InputHints) null, 0, 0L, 0, 4024, (DefaultConstructorMarker) null)) : it, (Place) null, 0L, 3582, (DefaultConstructorMarker) null);
    }
}
