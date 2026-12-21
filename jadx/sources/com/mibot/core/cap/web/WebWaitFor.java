package com.mibot.core.cap.web;

import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.record.Redactor;
import com.mibot.core.risk.GateTarget;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PageReads.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/cap/web/WebWaitFor;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "yieldsToSteer", "", "getYieldsToSteer", "()Z", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class WebWaitFor implements WebTool {
    private static final ToolDef def;
    public static final WebWaitFor INSTANCE = new WebWaitFor();
    private static final Verb verb = Verb.WaitFor;
    private static final String label = "等网页变化";
    private static final boolean yieldsToSteer = true;
    private static final Risk risk = Risk.Read;

    /* JADX INFO: renamed from: com.mibot.core.cap.web.WebWaitFor$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageReads.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.WebWaitFor", f = "PageReads.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, l = {230}, m = "execute", n = {"cond", "seconds"}, s = {"L$0", "D$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebWaitFor.this.execute(null, null, (Continuation) this);
        }
    }

    private WebWaitFor() {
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
        String olVar = Prompts.INSTANCE.tool("web_wait_for", new Pair[]{TuplesKt.to("max_seconds", 15)});
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "number");
        JsonElementBuildersKt.put(builder$iv, "description", "0.5-15 seconds (default 5).");
        JsonElementBuildersKt.put(builder$iv, "minimum", Double.valueOf(0.5d));
        JsonElementBuildersKt.put(builder$iv, "maximum", (Number) 15);
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("web_wait_for", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("condition", ToolDefKt.str("What to wait for.", CollectionsKt.listOf(new String[]{"text_present", "text_absent", "url_contains", "network_idle"}))), TuplesKt.to("value", ToolDefKt.str$default("The text or url fragment; required except for network_idle.", (List) null, 2, (Object) null)), TuplesKt.to("seconds", builder$iv.build())}), CollectionsKt.listOf("condition"));
    }

    public Verb getVerb() {
        return verb;
    }

    public String getLabel() {
        return label;
    }

    public boolean getYieldsToSteer() {
        return yieldsToSteer;
    }

    public Risk getRisk() {
        return risk;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        Object objWaitFor;
        final String cond;
        final double seconds;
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
                    String cond2 = Args.str$default(a, "condition", 0, 0, 6, (Object) null);
                    Intrinsics.checkNotNull(cond2);
                    WaitKind kind = WaitKind.INSTANCE.of(cond2);
                    if (kind == null) {
                        throw new ArgError("condition", "must be one of " + CollectionsKt.joinToString$default(WaitKind.getEntries(), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.cap.web.WebWaitFor$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return WebWaitFor.execute$lambda$1((WaitKind) obj);
                            }
                        }, 30, (Object) null));
                    }
                    String value = Args.str$default(a, "value", 0, 500, 2, (Object) null);
                    if (kind != WaitKind.NETWORK_IDLE && value == null) {
                        throw new ArgError("value", "required for " + cond2);
                    }
                    Double dNumber = a.number("seconds");
                    double seconds2 = dNumber != null ? dNumber.doubleValue() : 5.0d;
                    if (seconds2 < 0.5d || seconds2 > 15.0d) {
                        throw new ArgError("seconds", "must be between 0.5 and 15");
                    }
                    WebPort web = WebCapabilityKt.getWeb(ctx);
                    Intrinsics.checkNotNull(web);
                    long j = (long) (((double) AttachedPage.MAX_URL) * seconds2);
                    anonymousClass2.L$0 = cond2;
                    anonymousClass2.D$0 = seconds2;
                    anonymousClass2.label = 1;
                    objWaitFor = web.waitFor(kind, value, j, anonymousClass2);
                    if (objWaitFor == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cond = cond2;
                    seconds = seconds2;
                    break;
                    break;
                case 1:
                    double seconds3 = anonymousClass2.D$0;
                    cond = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    seconds = seconds3;
                    objWaitFor = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            final WaitOutcome r = (WaitOutcome) objWaitFor;
            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.WebWaitFor$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return WebWaitFor.execute$lambda$3(cond, r, seconds, (JsonObjectBuilder) obj);
                }
            });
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$1(WaitKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(String $cond, WaitOutcome $r, double $seconds, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "condition", $cond);
        JsonElementBuildersKt.put($this$ok, "met", Boolean.valueOf($r.getMet()));
        JsonElementBuildersKt.put($this$ok, "waitedMs", Long.valueOf($r.getWaitedMs()));
        String it = $r.getUrl();
        if (it != null) {
            JsonElementBuildersKt.put($this$ok, "url", Redactor.network$default(Redactor.INSTANCE, it, (String) null, (Map) null, 6, (Object) null).getUrl());
        }
        if (!$r.getMet()) {
            JsonElementBuildersKt.put($this$ok, "hint", Feedback.INSTANCE.format("wait_not_met", new Pair[]{TuplesKt.to("seconds", Double.valueOf($seconds))}));
        }
        return Unit.INSTANCE;
    }
}
