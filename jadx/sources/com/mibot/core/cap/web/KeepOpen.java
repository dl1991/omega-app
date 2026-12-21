package com.mibot.core.cap.web;

import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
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
import io.opentelemetry.proto.trace.v1.SpanFlags;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: KeepOpen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\"\u0010\u001f\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/mibot/core/cap/web/KeepOpen;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "logged", "", "getLogged", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class KeepOpen implements WebTool {
    private static final ToolDef def;
    public static final KeepOpen INSTANCE = new KeepOpen();
    private static final Verb verb = Verb.KeepOpen;
    private static final String label = "保持网页开着";
    private static final Risk risk = Risk.Write;
    private static final boolean logged = true;

    /* JADX INFO: renamed from: com.mibot.core.cap.web.KeepOpen$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: KeepOpen.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.KeepOpen", f = "KeepOpen.kt", i = {}, l = {52}, m = "execute", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeepOpen.this.execute(null, null, (Continuation) this);
        }
    }

    private KeepOpen() {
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

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return WebTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return WebTool.DefaultImpls.offered(this, ctx);
    }

    static {
        String olVar = Prompts.INSTANCE.tool("web_keep_open", new Pair[]{TuplesKt.to("hours", 2)});
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "boolean");
        JsonElementBuildersKt.put(builder$iv, "description", "false takes back an earlier keep in this task (default true).");
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("web_keep_open", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("reason", ToolDefKt.str$default("Why this page must keep running after the task, in a few words (e.g. the user wants the video to keep playing).", (List) null, 2, (Object) null)), TuplesKt.to("keep", builder$iv.build())}), CollectionsKt.listOf("reason"));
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objKeepOpen;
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
                    String strStr$default = Args.str$default(a, "reason", 0, 200, 2, (Object) null);
                    Intrinsics.checkNotNull(strStr$default);
                    String reason = StringsKt.trim(strStr$default).toString();
                    boolean keep = a.bool("keep", true);
                    WebPort web = WebCapabilityKt.getWeb(ctx);
                    Intrinsics.checkNotNull(web);
                    boolean z = keep;
                    anonymousClass1.label = 1;
                    objKeepOpen = web.keepOpen(z, reason, anonymousClass1);
                    if (objKeepOpen == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objKeepOpen = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            final KeepOpenResult r = (KeepOpenResult) objKeepOpen;
            return r == null ? ToolResultsKt.failCode("no_tab_open") : ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.KeepOpen$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return KeepOpen.execute$lambda$5(r, (JsonObjectBuilder) obj);
                }
            });
        } catch (WebTabCrashed e) {
            return ToolResultsKt.failCode("tab_crashed");
        } catch (WebTabIsUsers e2) {
            return ToolResultsKt.failCode("users_page");
        } catch (UnsupportedOperationException e3) {
            return ToolResultsKt.failCode("keep_open_unavailable");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$5(KeepOpenResult $r, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "keep", Boolean.valueOf($r.getKeep()));
        String it = $r.getTabId();
        if (it != null) {
            JsonElementBuildersKt.put($this$ok, "tabId", it);
        }
        String it2 = $r.getHost();
        if (it2 != null) {
            JsonElementBuildersKt.put($this$ok, "site", it2);
        }
        String it3 = $r.getTitle();
        if (it3 != null) {
            JsonElementBuildersKt.put($this$ok, "title", it3);
        }
        if ($r.getKeep()) {
            JsonElementBuildersKt.put($this$ok, "hours", Integer.valueOf($r.getHours()));
            String it4 = $r.getReplaces();
            if (it4 != null) {
                JsonElementBuildersKt.put($this$ok, "replaces", it4);
            }
            JsonElementBuildersKt.put($this$ok, "hint", $r.getReplaces() != null ? Feedback.INSTANCE.format("keep_open.replaces", new Pair[]{TuplesKt.to("site", $r.getReplaces()), TuplesKt.to("hours", String.valueOf($r.getHours()))}) : Feedback.INSTANCE.format("keep_open.kept", new Pair[]{TuplesKt.to("hours", String.valueOf($r.getHours()))}));
        } else {
            JsonElementBuildersKt.put($this$ok, "hint", Feedback.INSTANCE.get("keep_open.taken_back"));
        }
        return Unit.INSTANCE;
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, "reason");
    }
}
