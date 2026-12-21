package com.mibot.core.cap.web;

import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.WebInfo;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: WebScriptTool.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/cap/web/WebScriptTool;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "composite", "", "getComposite", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class WebScriptTool implements WebTool {
    private static final ToolDef def;
    public static final WebScriptTool INSTANCE = new WebScriptTool();
    private static final Verb verb = Verb.Script;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;

    /* JADX INFO: renamed from: com.mibot.core.cap.web.WebScriptTool$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebScriptTool.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.WebScriptTool", f = "WebScriptTool.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, l = {50}, m = "execute", n = {"ctx", "calls"}, s = {"L$0", "L$1"})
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
            return WebScriptTool.this.execute(null, null, (Continuation) this);
        }
    }

    private WebScriptTool() {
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

    public String getLabel() {
        return WebTool.DefaultImpls.getLabel(this);
    }

    public boolean getLogged() {
        return WebTool.DefaultImpls.getLogged(this);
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

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return WebTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return WebTool.DefaultImpls.logTyped(this, o, r);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return WebTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return WebTool.DefaultImpls.offered(this, ctx);
    }

    static {
        String olVar = Prompts.INSTANCE.tool("web_script", new Pair[]{TuplesKt.to("max_actions", 20), TuplesKt.to("max_reads", 40), TuplesKt.to("max_seconds", 60)});
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "string");
        JsonElementBuildersKt.put(builder$iv, "minLength", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxLength", Integer.valueOf(BrowserScriptKt.SCRIPT_CODE_MAX_CHARS));
        JsonElementBuildersKt.put(builder$iv, "description", "Body of an async function, e.g. `const s = await mika.snapshot(); return s.elements.filter(e => e.role === 'link').map(e => e.name);`");
        Unit unit = Unit.INSTANCE;
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "type", "integer");
        JsonElementBuildersKt.put(builder$iv2, "minimum", Integer.valueOf(AttachedPage.MAX_URL));
        JsonElementBuildersKt.put(builder$iv2, "maximum", (Number) 60000);
        JsonElementBuildersKt.put(builder$iv2, "description", "Time limit for the whole script, 1000-60000 ms (default 30000).");
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("web_script", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("code", builder$iv.build()), TuplesKt.to("timeoutMs", builder$iv2.build())}), CollectionsKt.listOf("code"));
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

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0161  */
    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:73:0x017b  */
    /* JADX WARN: Code duplicated, block: B:75:0x017e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0186  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0192  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:98:0x0206  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        ScriptCalls calls;
        ToolContext ctx2;
        ScriptCalls calls2;
        Object objRunScript;
        ScriptRun failed;
        String message;
        JsonObject content;
        Object obj;
        Observation observationWebRead$default;
        JsonPrimitive jsonPrimitive;
        String it;
        boolean z;
        JsonObject shown;
        ScreenSnapshot lastSnapshot;
        String url;
        ScreenSnapshot lastSnapshot2;
        String url2;
        WebInfo web;
        WebInfo web2;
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
        switch (anonymousClass2.label) {
            case SPAN_FLAGS_DO_NOT_USE_VALUE:
                ResultKt.throwOnFailure($result);
                String code = Args.str$default(a, "code", 0, BrowserScriptKt.SCRIPT_CODE_MAX_CHARS, 2, (Object) null);
                Intrinsics.checkNotNull(code);
                String it2 = PageScriptProtocol.INSTANCE.codeProblem(code);
                if (it2 != null) {
                    throw new ArgError("code", it2);
                }
                Integer numInt = a.int("timeoutMs", AttachedPage.MAX_URL, 60000);
                long timeoutMs = numInt != null ? numInt.intValue() : 30000;
                calls = new ScriptCalls(ctx.getCallId(), ctx.getSub(), ctx.getTools());
                try {
                    WebPort web3 = WebCapabilityKt.getWeb(ctx);
                    Intrinsics.checkNotNull(web3);
                    anonymousClass2.L$0 = ctx;
                    anonymousClass2.L$1 = calls;
                    anonymousClass2.label = 1;
                    objRunScript = web3.runScript(code, timeoutMs, calls, anonymousClass2);
                    if (objRunScript == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ctx2 = ctx;
                    try {
                        failed = (ScriptRun) objRunScript;
                        break;
                    } catch (ScriptAbort e) {
                        e = e;
                        calls2 = calls;
                        String error = e.getError();
                        message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        ScriptRun.Failed failed2 = new ScriptRun.Failed(error, message, null, 4, null);
                        calls = calls2;
                        failed = failed2;
                    } catch (WebDialogOpen e2) {
                        calls2 = calls;
                        calls = calls2;
                        failed = new ScriptRun.Failed(WebPortKt.DIALOG_OPEN, (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), WebPortKt.DIALOG_OPEN), null, 4, null);
                    } catch (WebTabCrashed e3) {
                        calls2 = calls;
                        calls = calls2;
                        failed = new ScriptRun.Failed("tab_crashed", (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), "tab_crashed"), null, 4, null);
                    } catch (WebTabHandedOver e4) {
                        calls2 = calls;
                        calls = calls2;
                        failed = new ScriptRun.Failed("handed_over", (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), "handed_over"), null, 4, null);
                    }
                    ScriptRun run = failed;
                    content = calls.content(run);
                    obj = content.get("result");
                    observationWebRead$default = null;
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null || (it = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                        it = null;
                    } else {
                        if (!(!Intrinsics.areEqual(it, "null"))) {
                            it = null;
                        }
                    }
                    if (it != null) {
                        String it3 = it;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot != null || (web2 = lastSnapshot.getWeb()) == null || (url = web2.getUrl()) == null) {
                            url = "当前网页";
                        }
                        String str = "页面脚本的结果(" + url + ")\n" + it3;
                        lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot2 != null || (web = lastSnapshot2.getWeb()) == null) {
                            url2 = null;
                        } else {
                            url2 = web.getUrl();
                        }
                        observationWebRead$default = PageReadsKt.webRead$default(str, url2, null, 4, null);
                    }
                    Observation seen = observationWebRead$default;
                    if (it == null) {
                        shown = content;
                    } else {
                        Map mapPlus = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                        if (!Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))) || it.length() > 19975) {
                            z = true;
                        } else {
                            z = false;
                        }
                        shown = new JsonObject(MapsKt.plus(mapPlus, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                    }
                    return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen});
                } catch (ScriptAbort e5) {
                    e = e5;
                    ctx2 = ctx;
                    calls2 = calls;
                    String error2 = e.getError();
                    message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    ScriptRun.Failed failed3 = new ScriptRun.Failed(error2, message, null, 4, null);
                    calls = calls2;
                    failed = failed3;
                    ScriptRun run2 = failed;
                    content = calls.content(run2);
                    obj = content.get("result");
                    observationWebRead$default = null;
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        it = null;
                    } else {
                        it = null;
                    }
                    if (it != null) {
                        String it4 = it;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot != null) {
                            url = "当前网页";
                        } else {
                            url = "当前网页";
                        }
                        String str2 = "页面脚本的结果(" + url + ")\n" + it4;
                        lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot2 != null) {
                            url2 = null;
                        } else {
                            url2 = null;
                        }
                        observationWebRead$default = PageReadsKt.webRead$default(str2, url2, null, 4, null);
                    }
                    Observation seen2 = observationWebRead$default;
                    if (it == null) {
                        shown = content;
                    } else {
                        Map mapPlus2 = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                        if (Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            z = true;
                        } else {
                            z = true;
                        }
                        shown = new JsonObject(MapsKt.plus(mapPlus2, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                    }
                    return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen2});
                } catch (WebDialogOpen e6) {
                    ctx2 = ctx;
                    calls2 = calls;
                    calls = calls2;
                    failed = new ScriptRun.Failed(WebPortKt.DIALOG_OPEN, (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), WebPortKt.DIALOG_OPEN), null, 4, null);
                    ScriptRun run3 = failed;
                    content = calls.content(run3);
                    obj = content.get("result");
                    observationWebRead$default = null;
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        it = null;
                    } else {
                        it = null;
                    }
                    if (it != null) {
                        String it5 = it;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot != null) {
                            url = "当前网页";
                        } else {
                            url = "当前网页";
                        }
                        String str3 = "页面脚本的结果(" + url + ")\n" + it5;
                        lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot2 != null) {
                            url2 = null;
                        } else {
                            url2 = null;
                        }
                        observationWebRead$default = PageReadsKt.webRead$default(str3, url2, null, 4, null);
                    }
                    Observation seen3 = observationWebRead$default;
                    if (it == null) {
                        shown = content;
                    } else {
                        Map mapPlus3 = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                        if (Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            z = true;
                        } else {
                            z = true;
                        }
                        shown = new JsonObject(MapsKt.plus(mapPlus3, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                    }
                    return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen3});
                } catch (WebTabCrashed e7) {
                    ctx2 = ctx;
                    calls2 = calls;
                    calls = calls2;
                    failed = new ScriptRun.Failed("tab_crashed", (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), "tab_crashed"), null, 4, null);
                    ScriptRun run4 = failed;
                    content = calls.content(run4);
                    obj = content.get("result");
                    observationWebRead$default = null;
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        it = null;
                    } else {
                        it = null;
                    }
                    if (it != null) {
                        String it6 = it;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot != null) {
                            url = "当前网页";
                        } else {
                            url = "当前网页";
                        }
                        String str4 = "页面脚本的结果(" + url + ")\n" + it6;
                        lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot2 != null) {
                            url2 = null;
                        } else {
                            url2 = null;
                        }
                        observationWebRead$default = PageReadsKt.webRead$default(str4, url2, null, 4, null);
                    }
                    Observation seen4 = observationWebRead$default;
                    if (it == null) {
                        shown = content;
                    } else {
                        Map mapPlus4 = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                        if (Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            z = true;
                        } else {
                            z = true;
                        }
                        shown = new JsonObject(MapsKt.plus(mapPlus4, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                    }
                    return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen4});
                } catch (WebTabHandedOver e8) {
                    ctx2 = ctx;
                    calls2 = calls;
                    calls = calls2;
                    failed = new ScriptRun.Failed("handed_over", (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), "handed_over"), null, 4, null);
                    ScriptRun run5 = failed;
                    content = calls.content(run5);
                    obj = content.get("result");
                    observationWebRead$default = null;
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        it = null;
                    } else {
                        it = null;
                    }
                    if (it != null) {
                        String it7 = it;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot != null) {
                            url = "当前网页";
                        } else {
                            url = "当前网页";
                        }
                        String str5 = "页面脚本的结果(" + url + ")\n" + it7;
                        lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot2 != null) {
                            url2 = null;
                        } else {
                            url2 = null;
                        }
                        observationWebRead$default = PageReadsKt.webRead$default(str5, url2, null, 4, null);
                    }
                    Observation seen5 = observationWebRead$default;
                    if (it == null) {
                        shown = content;
                    } else {
                        Map mapPlus5 = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                        if (Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            z = true;
                        } else {
                            z = true;
                        }
                        shown = new JsonObject(MapsKt.plus(mapPlus5, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                    }
                    return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen5});
                }
            case 1:
                calls2 = (ScriptCalls) anonymousClass2.L$1;
                ctx2 = (ToolContext) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    calls = calls2;
                    objRunScript = $result;
                    failed = (ScriptRun) objRunScript;
                    break;
                } catch (ScriptAbort e9) {
                    e = e9;
                    String error3 = e.getError();
                    message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    ScriptRun.Failed failed4 = new ScriptRun.Failed(error3, message, null, 4, null);
                    calls = calls2;
                    failed = failed4;
                    ScriptRun run6 = failed;
                    content = calls.content(run6);
                    obj = content.get("result");
                    observationWebRead$default = null;
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        it = null;
                    } else {
                        it = null;
                    }
                    if (it != null) {
                        String it8 = it;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot != null) {
                            url = "当前网页";
                        } else {
                            url = "当前网页";
                        }
                        String str6 = "页面脚本的结果(" + url + ")\n" + it8;
                        lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot2 != null) {
                            url2 = null;
                        } else {
                            url2 = null;
                        }
                        observationWebRead$default = PageReadsKt.webRead$default(str6, url2, null, 4, null);
                    }
                    Observation seen6 = observationWebRead$default;
                    if (it == null) {
                        shown = content;
                    } else {
                        Map mapPlus6 = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                        if (Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            z = true;
                        } else {
                            z = true;
                        }
                        shown = new JsonObject(MapsKt.plus(mapPlus6, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                    }
                    return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen6});
                } catch (WebDialogOpen e10) {
                    calls = calls2;
                    failed = new ScriptRun.Failed(WebPortKt.DIALOG_OPEN, (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), WebPortKt.DIALOG_OPEN), null, 4, null);
                    ScriptRun run7 = failed;
                    content = calls.content(run7);
                    obj = content.get("result");
                    observationWebRead$default = null;
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        it = null;
                    } else {
                        it = null;
                    }
                    if (it != null) {
                        String it9 = it;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot != null) {
                            url = "当前网页";
                        } else {
                            url = "当前网页";
                        }
                        String str7 = "页面脚本的结果(" + url + ")\n" + it9;
                        lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot2 != null) {
                            url2 = null;
                        } else {
                            url2 = null;
                        }
                        observationWebRead$default = PageReadsKt.webRead$default(str7, url2, null, 4, null);
                    }
                    Observation seen7 = observationWebRead$default;
                    if (it == null) {
                        shown = content;
                    } else {
                        Map mapPlus7 = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                        if (Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            z = true;
                        } else {
                            z = true;
                        }
                        shown = new JsonObject(MapsKt.plus(mapPlus7, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                    }
                    return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen7});
                } catch (WebTabCrashed e11) {
                    calls = calls2;
                    failed = new ScriptRun.Failed("tab_crashed", (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), "tab_crashed"), null, 4, null);
                    ScriptRun run8 = failed;
                    content = calls.content(run8);
                    obj = content.get("result");
                    observationWebRead$default = null;
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        it = null;
                    } else {
                        it = null;
                    }
                    if (it != null) {
                        String it10 = it;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot != null) {
                            url = "当前网页";
                        } else {
                            url = "当前网页";
                        }
                        String str8 = "页面脚本的结果(" + url + ")\n" + it10;
                        lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot2 != null) {
                            url2 = null;
                        } else {
                            url2 = null;
                        }
                        observationWebRead$default = PageReadsKt.webRead$default(str8, url2, null, 4, null);
                    }
                    Observation seen8 = observationWebRead$default;
                    if (it == null) {
                        shown = content;
                    } else {
                        Map mapPlus8 = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                        if (Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            z = true;
                        } else {
                            z = true;
                        }
                        shown = new JsonObject(MapsKt.plus(mapPlus8, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                    }
                    return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen8});
                } catch (WebTabHandedOver e12) {
                    calls = calls2;
                    failed = new ScriptRun.Failed("handed_over", (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), "handed_over"), null, 4, null);
                    ScriptRun run9 = failed;
                    content = calls.content(run9);
                    obj = content.get("result");
                    observationWebRead$default = null;
                    if (obj instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        it = null;
                    } else {
                        it = null;
                    }
                    if (it != null) {
                        String it11 = it;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot != null) {
                            url = "当前网页";
                        } else {
                            url = "当前网页";
                        }
                        String str9 = "页面脚本的结果(" + url + ")\n" + it11;
                        lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                        if (lastSnapshot2 != null) {
                            url2 = null;
                        } else {
                            url2 = null;
                        }
                        observationWebRead$default = PageReadsKt.webRead$default(str9, url2, null, 4, null);
                    }
                    Observation seen9 = observationWebRead$default;
                    if (it == null) {
                        shown = content;
                    } else {
                        Map mapPlus9 = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                        if (Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            z = true;
                        } else {
                            z = true;
                        }
                        shown = new JsonObject(MapsKt.plus(mapPlus9, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                    }
                    return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen9});
                }
                ScriptRun run10 = failed;
                content = calls.content(run10);
                obj = content.get("result");
                observationWebRead$default = null;
                if (obj instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    it = null;
                } else {
                    it = null;
                }
                if (it != null) {
                    String it12 = it;
                    lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
                    if (lastSnapshot != null) {
                        url = "当前网页";
                    } else {
                        url = "当前网页";
                    }
                    String str10 = "页面脚本的结果(" + url + ")\n" + it12;
                    lastSnapshot2 = ScreenContextKt.getLastSnapshot(ctx2);
                    if (lastSnapshot2 != null) {
                        url2 = null;
                    } else {
                        url2 = null;
                    }
                    observationWebRead$default = PageReadsKt.webRead$default(str10, url2, null, 4, null);
                }
                Observation seen10 = observationWebRead$default;
                if (it == null) {
                    shown = content;
                } else {
                    Map mapPlus10 = MapsKt.plus((Map) content, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(it, 20000))));
                    if (Intrinsics.areEqual(content.get("truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                        z = true;
                    } else {
                        z = true;
                    }
                    shown = new JsonObject(MapsKt.plus(mapPlus10, TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))));
                }
                return new ToolExecution(shown, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null).observing(new Observation[]{seen10});
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
