package com.mibot.core.cap.web;

import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.record.Redactor;
import com.mibot.core.risk.GateTarget;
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
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PageReads.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/cap/web/Capture;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class Capture implements WebTool {
    private static final ToolDef def;
    public static final Capture INSTANCE = new Capture();
    private static final Verb verb = Verb.Capture;
    private static final String label = "查看网页收到的数据";
    private static final Risk risk = Risk.Read;

    /* JADX INFO: renamed from: com.mibot.core.cap.web.Capture$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageReads.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.Capture", f = "PageReads.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, l = {172, 190}, m = "execute", n = {"id", "max"}, s = {"L$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Capture.this.execute(null, null, (Continuation) this);
        }
    }

    private Capture() {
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
        String olVar = Prompts.INSTANCE.tool("web_capture", new Pair[]{TuplesKt.to("list_max", 50)});
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "boolean");
        JsonElementBuildersKt.put(builder$iv, "description", "Only requests sent since the last tap/type/navigate on the page (default false).");
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("web_capture", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("id", ToolDefKt.str$default("id from a previous list, to get that response with its body.", (List) null, 2, (Object) null)), TuplesKt.to("urlContains", ToolDefKt.str$default("Only responses whose url contains this text.", (List) null, 2, (Object) null)), TuplesKt.to("method", ToolDefKt.str$default("Only this HTTP method, e.g. GET or POST.", (List) null, 2, (Object) null)), TuplesKt.to("sinceLastAction", builder$iv.build()), TuplesKt.to("maxChars", ToolDefKt.int("Body characters to return, 1-60000 (default 20000).", 1, 60000))}), (List) null, 8, (DefaultConstructorMarker) null);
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

    /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: WebDialogOpen -> 0x003c, WebTabHandedOver -> 0x003f, WebTabCrashed -> 0x0042, DevtoolsUnavailable -> 0x0045, TryCatch #2 {DevtoolsUnavailable -> 0x0045, WebDialogOpen -> 0x003c, WebTabCrashed -> 0x0042, WebTabHandedOver -> 0x003f, blocks: (B:12:0x0036, B:51:0x014e, B:23:0x004e, B:35:0x00b2, B:37:0x00b8, B:39:0x00cd, B:41:0x00e7, B:42:0x0126, B:31:0x00a4, B:48:0x0142), top: B:61:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd A[Catch: WebDialogOpen -> 0x003c, WebTabHandedOver -> 0x003f, WebTabCrashed -> 0x0042, DevtoolsUnavailable -> 0x0045, TryCatch #2 {DevtoolsUnavailable -> 0x0045, WebDialogOpen -> 0x003c, WebTabCrashed -> 0x0042, WebTabHandedOver -> 0x003f, blocks: (B:12:0x0036, B:51:0x014e, B:23:0x004e, B:35:0x00b2, B:37:0x00b8, B:39:0x00cd, B:41:0x00e7, B:42:0x0126, B:31:0x00a4, B:48:0x0142), top: B:61:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7 A[Catch: WebDialogOpen -> 0x003c, WebTabHandedOver -> 0x003f, WebTabCrashed -> 0x0042, DevtoolsUnavailable -> 0x0045, TryCatch #2 {DevtoolsUnavailable -> 0x0045, WebDialogOpen -> 0x003c, WebTabCrashed -> 0x0042, WebTabHandedOver -> 0x003f, blocks: (B:12:0x0036, B:51:0x014e, B:23:0x004e, B:35:0x00b2, B:37:0x00b8, B:39:0x00cd, B:41:0x00e7, B:42:0x0126, B:31:0x00a4, B:48:0x0142), top: B:61:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        String id;
        Object objCaptures;
        Object objCapture;
        final int max;
        final CapturedResponse c;
        Observation observationWebRead$default;
        Redactor.Network red;
        final String body;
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
        try {
            switch (anonymousClass1.label) {
                case SPAN_FLAGS_DO_NOT_USE_VALUE:
                    ResultKt.throwOnFailure($result);
                    String id2 = Args.str$default(a, "id", 0, 200, 2, (Object) null);
                    String urlContains = Args.str$default(a, "urlContains", 0, 500, 2, (Object) null);
                    String strStr$default = Args.str$default(a, "method", 0, 20, 2, (Object) null);
                    boolean since = a.bool("sinceLastAction", false);
                    Integer numInt = a.int("maxChars", 1, 60000);
                    int max2 = numInt != null ? numInt.intValue() : 20000;
                    WebPort w = WebCapabilityKt.getWeb(ctx);
                    Intrinsics.checkNotNull(w);
                    id = id2;
                    if (id == null) {
                        boolean z = since;
                        anonymousClass1.label = 2;
                        objCaptures = w.captures(urlContains, strStr$default, z, anonymousClass1);
                        if (objCaptures == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        final List all = (List) objCaptures;
                        final List shown = CollectionsKt.takeLast(all, 50);
                        return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Capture$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return Capture.execute$lambda$10(shown, all, (JsonObjectBuilder) obj);
                            }
                        });
                    }
                    anonymousClass1.L$0 = id;
                    anonymousClass1.I$0 = max2;
                    anonymousClass1.label = 1;
                    objCapture = w.capture(id, anonymousClass1);
                    if (objCapture == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    max = max2;
                    c = (CapturedResponse) objCapture;
                    observationWebRead$default = null;
                    if (c == null) {
                        return ToolResultsKt.fail$default("capture_not_found", Feedback.INSTANCE.format("capture_not_found", new Pair[]{TuplesKt.to("id", id)}), false, 4, (Object) null);
                    }
                    red = Redactor.network$default(Redactor.INSTANCE, c.getUrl(), c.getBody(), (Map) null, 4, (Object) null);
                    body = red.getBody();
                    if (body != null) {
                        observationWebRead$default = PageReadsKt.webRead$default("网络响应(" + red.getUrl() + ",HTTP " + c.getStatus() + ")\n" + StringsKt.take(body, max), red.getUrl(), null, 4, null);
                    }
                    Observation seen = observationWebRead$default;
                    return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Capture$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return Capture.execute$lambda$7(c, body, max, (JsonObjectBuilder) obj);
                        }
                    }).observing(new Observation[]{seen});
                case 1:
                    max = anonymousClass1.I$0;
                    id = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objCapture = $result;
                    c = (CapturedResponse) objCapture;
                    observationWebRead$default = null;
                    if (c == null) {
                        return ToolResultsKt.fail$default("capture_not_found", Feedback.INSTANCE.format("capture_not_found", new Pair[]{TuplesKt.to("id", id)}), false, 4, (Object) null);
                    }
                    red = Redactor.network$default(Redactor.INSTANCE, c.getUrl(), c.getBody(), (Map) null, 4, (Object) null);
                    body = red.getBody();
                    if (body != null) {
                        observationWebRead$default = PageReadsKt.webRead$default("网络响应(" + red.getUrl() + ",HTTP " + c.getStatus() + ")\n" + StringsKt.take(body, max), red.getUrl(), null, 4, null);
                    }
                    Observation seen2 = observationWebRead$default;
                    return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Capture$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return Capture.execute$lambda$7(c, body, max, (JsonObjectBuilder) obj);
                        }
                    }).observing(new Observation[]{seen2});
                case 2:
                    ResultKt.throwOnFailure($result);
                    objCaptures = $result;
                    final List all2 = (List) objCaptures;
                    final List shown2 = CollectionsKt.takeLast(all2, 50);
                    return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Capture$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return Capture.execute$lambda$10(shown2, all2, (JsonObjectBuilder) obj);
                        }
                    });
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (DevtoolsUnavailable e) {
            return ToolResultsKt.failCode(WebPortKt.DEVTOOLS_UNAVAILABLE);
        } catch (WebDialogOpen e2) {
            return ToolResultsKt.failCode(WebPortKt.DIALOG_OPEN);
        } catch (WebTabCrashed e3) {
            return ToolResultsKt.failCode("tab_crashed");
        } catch (WebTabHandedOver e4) {
            return ToolResultsKt.failCode("handed_over");
        }
    }

    private static final void execute$fields(JsonObjectBuilder $this$execute_u24fields, CapturedResponse c) {
        JsonElementBuildersKt.put($this$execute_u24fields, "id", c.getId());
        JsonElementBuildersKt.put($this$execute_u24fields, "url", Redactor.network$default(Redactor.INSTANCE, c.getUrl(), (String) null, (Map) null, 6, (Object) null).getUrl());
        JsonElementBuildersKt.put($this$execute_u24fields, "method", c.getMethod());
        JsonElementBuildersKt.put($this$execute_u24fields, "type", c.getType());
        JsonElementBuildersKt.put($this$execute_u24fields, "state", c.getState().getWire());
        Integer status = c.getStatus();
        if (status != null) {
            JsonElementBuildersKt.put($this$execute_u24fields, "status", Integer.valueOf(status.intValue()));
        }
        String it = c.getMime();
        if (it != null) {
            JsonElementBuildersKt.put($this$execute_u24fields, "mime", it);
        }
        Long size = c.getSize();
        if (size != null) {
            JsonElementBuildersKt.put($this$execute_u24fields, "size", Long.valueOf(size.longValue()));
        }
        if (c.getFromCache()) {
            JsonElementBuildersKt.put($this$execute_u24fields, "fromCache", true);
        }
        String it2 = c.getError();
        if (it2 != null) {
            JsonElementBuildersKt.put($this$execute_u24fields, "error", it2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$7(CapturedResponse $c, String $body, int $max, JsonObjectBuilder $this$ok) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        execute$fields($this$ok, $c);
        if ($body != null) {
            boolean z = true;
            boolean cut = $body.length() > $max;
            Untrusted untrusted = Untrusted.INSTANCE;
            if (cut) {
                str = StringsKt.take($body, $max) + "\n…[truncated: " + ($body.length() - $max) + " more characters]";
            } else {
                str = $body;
            }
            JsonElementBuildersKt.put($this$ok, "body", untrusted.wrap(str));
            if (!cut && !$c.getBodyTruncated()) {
                z = false;
            }
            JsonElementBuildersKt.put($this$ok, "truncated", Boolean.valueOf(z));
            String it = WebBarrier.INSTANCE.apiRisk($body);
            if (it != null) {
                JsonElementBuildersKt.put($this$ok, "riskControl", it);
                JsonElementBuildersKt.put($this$ok, "hint", Feedback.INSTANCE.get("capture.risk_control"));
            }
        } else {
            String bodyNote = $c.getBodyNote();
            if (bodyNote == null) {
                bodyNote = "unavailable";
            }
            JsonElementBuildersKt.put($this$ok, "bodyNote", bodyNote);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$10(List $shown, List $all, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        List $this$map$iv = $shown;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CapturedResponse c = (CapturedResponse) item$iv$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            execute$fields(builder$iv, c);
            destination$iv$iv.add(builder$iv.build());
        }
        $this$ok.put("responses", new JsonArray((List) destination$iv$iv));
        JsonElementBuildersKt.put($this$ok, "total", Integer.valueOf($all.size()));
        if (!$shown.isEmpty()) {
            JsonElementBuildersKt.put($this$ok, "note", ToolResultsKt.getCAPTURE_UNTRUSTED());
        }
        return Unit.INSTANCE;
    }
}
