package com.mibot.core.cap.web;

import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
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
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSnapshot;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ \u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J&\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/mibot/core/cap/web/Tabs;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "logged", "", "getLogged", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "observations", "", "Lcom/mibot/core/observation/Observation;", "log", "Lcom/mibot/core/tool/EvidenceLog;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class Tabs implements WebTool {
    public static final Tabs INSTANCE = new Tabs();
    private static final Verb verb = Verb.Tabs;
    private static final String label = "切换网页标签";
    private static final Risk risk = Risk.Write;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("web_tabs", Prompts.INSTANCE.tool("web_tabs", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("action", ToolDefKt.str("What to do.", CollectionsKt.listOf(new String[]{"list", "switch", "close"}))), TuplesKt.to("tabId", ToolDefKt.str$default("Tab to switch to or close; required for switch and close.", (List) null, 2, (Object) null))}), CollectionsKt.listOf("action"));

    /* JADX INFO: renamed from: com.mibot.core.cap.web.Tabs$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.Tabs", f = "Navigation.kt", i = {1, 1, 2, 2}, l = {133, 142, 150}, m = "execute", n = {"ctx", "id", "ctx", "id"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Tabs.this.execute(null, null, (Continuation) this);
        }
    }

    private Tabs() {
    }

    public String aimAt(JsonObject o) {
        return WebTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return WebTool.DefaultImpls.approvalRisk(this, args);
    }

    @Override // com.mibot.core.cap.web.WebTool
    public boolean available(ToolContext ctx) {
        return WebTool.DefaultImpls.available(this, ctx);
    }

    public ToolDef def(ToolContext ctx) {
        return WebTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return WebTool.DefaultImpls.getApprovalRisk(this);
    }

    public boolean getBatchable() {
        return WebTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.mibot.core.cap.web.WebTool
    public String getCapability() {
        return WebTool.DefaultImpls.getCapability(this);
    }

    public boolean getComposite() {
        return WebTool.DefaultImpls.getComposite(this);
    }

    public Concurrency getConcurrency() {
        return WebTool.DefaultImpls.getConcurrency(this);
    }

    public String getDescription() {
        return WebTool.DefaultImpls.getDescription(this);
    }

    public Entry getEntry() {
        return WebTool.DefaultImpls.getEntry(this);
    }

    public GateTarget getGateTarget() {
        return WebTool.DefaultImpls.getGateTarget(this);
    }

    public String getName() {
        return WebTool.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return WebTool.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return WebTool.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return WebTool.DefaultImpls.getPromptFile(this);
    }

    public boolean getReportsEffect() {
        return WebTool.DefaultImpls.getReportsEffect(this);
    }

    public boolean getRoutable() {
        return WebTool.DefaultImpls.getRoutable(this);
    }

    public boolean getSandboxCallable() {
        return WebTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getShowsScreenAfter() {
        return WebTool.DefaultImpls.getShowsScreenAfter(this);
    }

    public boolean getWideTarget() {
        return WebTool.DefaultImpls.getWideTarget(this);
    }

    public boolean getWithScreens() {
        return WebTool.DefaultImpls.getWithScreens(this);
    }

    public boolean getYieldsToSteer() {
        return WebTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return WebTool.DefaultImpls.logTyped(this, o, r);
    }

    public boolean offered(ToolContext ctx) {
        return WebTool.DefaultImpls.offered(this, ctx);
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

    public boolean getLogged() {
        return logged;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0142  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Object execute(Args a, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        ToolContext ctx;
        Object objSwitchTab;
        String id;
        Object objTabs;
        Object objCloseTab;
        final String id2;
        final TabInfo t;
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
        try {
            switch (anonymousClass2.label) {
                case SPAN_FLAGS_DO_NOT_USE_VALUE:
                    ResultKt.throwOnFailure($result);
                    ctx = toolContext;
                    String action = Args.str$default(a, "action", 0, 0, 6, (Object) null);
                    Intrinsics.checkNotNull(action);
                    String id3 = Args.str$default(a, "tabId", 0, 200, 2, (Object) null);
                    WebPort w = WebCapabilityKt.getWeb(ctx);
                    Intrinsics.checkNotNull(w);
                    switch (action.hashCode()) {
                        case -889473228:
                            if (action.equals("switch")) {
                                if (id3 == null) {
                                    throw new ArgError("tabId", "required for switch");
                                }
                                anonymousClass2.L$0 = ctx;
                                anonymousClass2.L$1 = id3;
                                anonymousClass2.label = 2;
                                objSwitchTab = w.switchTab(id3, anonymousClass2);
                                if (objSwitchTab == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                id = id3;
                                t = (TabInfo) objSwitchTab;
                                if (t == null) {
                                    return ToolResultsKt.fail$default("tab_not_found", Feedback.INSTANCE.format("tab_not_found", new Pair[]{TuplesKt.to("id", id)}), false, 4, (Object) null);
                                }
                                ScreenContextKt.getSession(ctx).setLastSnapshot((ScreenSnapshot) null);
                                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Tabs$$ExternalSyntheticLambda1
                                    public final Object invoke(Object obj) {
                                        return Tabs.execute$lambda$3(t, (JsonObjectBuilder) obj);
                                    }
                                });
                            }
                            throw new ArgError("action", "must be list, switch or close");
                        case 3322014:
                            if (action.equals("list")) {
                                anonymousClass2.label = 1;
                                objTabs = w.tabs(anonymousClass2);
                                if (objTabs == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                final List all = (List) objTabs;
                                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Tabs$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return Tabs.execute$lambda$2(all, (JsonObjectBuilder) obj);
                                    }
                                });
                            }
                            throw new ArgError("action", "must be list, switch or close");
                        case 94756344:
                            if (action.equals("close")) {
                                if (id3 == null) {
                                    throw new ArgError("tabId", "required for close");
                                }
                                anonymousClass2.L$0 = ctx;
                                anonymousClass2.L$1 = id3;
                                anonymousClass2.label = 3;
                                objCloseTab = w.closeTab(id3, anonymousClass2);
                                if (objCloseTab == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                id2 = id3;
                                if (!((Boolean) objCloseTab).booleanValue()) {
                                    return ToolResultsKt.fail$default("tab_not_found", Feedback.INSTANCE.format("tab_not_found", new Pair[]{TuplesKt.to("id", id2)}), false, 4, (Object) null);
                                }
                                ScreenContextKt.getSession(ctx).setLastSnapshot((ScreenSnapshot) null);
                                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Tabs$$ExternalSyntheticLambda2
                                    public final Object invoke(Object obj) {
                                        return Tabs.execute$lambda$4(id2, (JsonObjectBuilder) obj);
                                    }
                                });
                            }
                            throw new ArgError("action", "must be list, switch or close");
                        default:
                            throw new ArgError("action", "must be list, switch or close");
                    }
                case 1:
                    ResultKt.throwOnFailure($result);
                    objTabs = $result;
                    final List all2 = (List) objTabs;
                    return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Tabs$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return Tabs.execute$lambda$2(all2, (JsonObjectBuilder) obj);
                        }
                    });
                case 2:
                    id = (String) anonymousClass2.L$1;
                    ctx = (ToolContext) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objSwitchTab = $result;
                    t = (TabInfo) objSwitchTab;
                    if (t == null) {
                        return ToolResultsKt.fail$default("tab_not_found", Feedback.INSTANCE.format("tab_not_found", new Pair[]{TuplesKt.to("id", id)}), false, 4, (Object) null);
                    }
                    ScreenContextKt.getSession(ctx).setLastSnapshot((ScreenSnapshot) null);
                    return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Tabs$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return Tabs.execute$lambda$3(t, (JsonObjectBuilder) obj);
                        }
                    });
                case 3:
                    id2 = (String) anonymousClass2.L$1;
                    ctx = (ToolContext) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objCloseTab = $result;
                    if (!((Boolean) objCloseTab).booleanValue()) {
                        return ToolResultsKt.fail$default("tab_not_found", Feedback.INSTANCE.format("tab_not_found", new Pair[]{TuplesKt.to("id", id2)}), false, 4, (Object) null);
                    }
                    ScreenContextKt.getSession(ctx).setLastSnapshot((ScreenSnapshot) null);
                    return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Tabs$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return Tabs.execute$lambda$4(id2, (JsonObjectBuilder) obj);
                        }
                    });
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (WebTabHandedOver e) {
            return ToolResultsKt.failCode("handed_over");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$2(List $all, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        List $this$map$iv = $all;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            TabInfo t = (TabInfo) item$iv$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "tabId", t.getTabId());
            JsonElementBuildersKt.put(builder$iv, "title", t.getTitle());
            JsonElementBuildersKt.put(builder$iv, "url", t.getUrl());
            JsonElementBuildersKt.put(builder$iv, "current", Boolean.valueOf(t.getCurrent()));
            destination$iv$iv.add(builder$iv.build());
        }
        $this$ok.put("tabs", new JsonArray((List) destination$iv$iv));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(TabInfo $t, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "tabId", $t.getTabId());
        JsonElementBuildersKt.put($this$ok, "title", $t.getTitle());
        JsonElementBuildersKt.put($this$ok, "url", $t.getUrl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$4(String $id, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "closed", $id);
        return Unit.INSTANCE;
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{EvidenceLogKt.argStr(o, "action"), EvidenceLogKt.argStr(o, "tabId")}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        List listListOf;
        String str;
        String title;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(true))) {
            return CollectionsKt.emptyList();
        }
        Object obj = r.getContent().get("tabs");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : (Iterable) jsonArray) {
                JsonObject jsonObject = (JsonElement) element$iv$iv$iv;
                JsonObject jsonObject2 = jsonObject instanceof JsonObject ? jsonObject : null;
                if (jsonObject2 != null) {
                    destination$iv$iv.add(jsonObject2);
                }
            }
            listListOf = (List) destination$iv$iv;
        } else {
            listListOf = CollectionsKt.listOf(r.getContent());
        }
        List tabs = listListOf;
        List $this$mapNotNull$iv = tabs;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv2 : $this$mapNotNull$iv) {
            JsonObject t = (JsonObject) element$iv$iv$iv2;
            List tabs2 = tabs;
            Object obj2 = t.get("title");
            JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive == null || (title = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                str = null;
            } else {
                Object obj3 = t.get("tabId");
                JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                Object obj4 = t.get("url");
                JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                $this$mapNotNull$iv = $this$mapNotNull$iv;
                str = "标签 " + contentOrNull + ":网址 " + (jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null) + ",网页标题「" + title + "」";
            }
            if (str != null) {
                destination$iv$iv2.add(str);
            }
            tabs = tabs2;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        List it = (List) destination$iv$iv2;
        if (it.isEmpty()) {
            it = null;
        }
        return CollectionsKt.listOfNotNull(it != null ? NavigationKt.webFact(CollectionsKt.joinToString$default(it, "\n", INSTANCE.getName() + ":\n", (CharSequence) null, 0, (CharSequence) null, (Function1) null, 60, (Object) null)) : null);
    }
}
