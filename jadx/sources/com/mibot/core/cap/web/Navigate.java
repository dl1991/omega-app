package com.mibot.core.cap.web;

import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.DwellStop;
import com.mibot.core.uistate.DwellStopKt;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSessionKt;
import com.mibot.core.uistate.ScreenSnapshot;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\tH\u0002J\"\u0010(\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0016J&\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010/\u001a\u000200H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00061"}, d2 = {"Lcom/mibot/core/cap/web/Navigate;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "entry", "Lcom/mibot/core/tool/Entry;", "getEntry", "()Lcom/mibot/core/tool/Entry;", "logged", "", "getLogged", "()Z", "wideTarget", "getWideTarget", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "externalLink", "url", "pkg", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "observations", "", "Lcom/mibot/core/observation/Observation;", "log", "Lcom/mibot/core/tool/EvidenceLog;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class Navigate implements WebTool {
    private static final ToolDef def;
    public static final Navigate INSTANCE = new Navigate();
    private static final Verb verb = Verb.Navigate;
    private static final String label = "打开网页";
    private static final Risk risk = Risk.Write;
    private static final Entry entry = Entry.Opens;
    private static final boolean logged = true;
    private static final boolean wideTarget = true;

    /* JADX INFO: renamed from: com.mibot.core.cap.web.Navigate$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.Navigate", f = "Navigation.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, 1, 1}, l = {54, 55}, m = "execute", n = {"ctx", "url", "newTab", "ctx", "url"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Navigate.this.execute(null, null, (Continuation) this);
        }
    }

    private Navigate() {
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

    static {
        String olVar = Prompts.INSTANCE.tool("web_navigate", new Pair[0]);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "boolean");
        JsonElementBuildersKt.put(builder$iv, "description", "Open in a new tab instead of the current one (default false).");
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("web_navigate", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("url", ToolDefKt.str$default("Full http:// or https:// address.", (List) null, 2, (Object) null)), TuplesKt.to("newTab", builder$iv.build())}), CollectionsKt.listOf("url"));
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

    public Entry getEntry() {
        return entry;
    }

    public boolean getLogged() {
        return logged;
    }

    public boolean getWideTarget() {
        return wideTarget;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0106  */
    /* JADX WARN: Code duplicated, block: B:54:0x0117  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x013c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0148  */
    /* JADX WARN: Code duplicated, block: B:65:0x014e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0173  */
    /* JADX WARN: Code duplicated, block: B:71:0x017e  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v4 */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        String str;
        boolean newTab;
        ToolContext ctx2;
        String url;
        boolean newTab2;
        Object objBefore$default;
        ToolContext ctx3;
        boolean z;
        Object objNavigate;
        String url2;
        final NavResult r;
        ExternalLink it;
        final DownloadInfo d;
        String e;
        JsonObjectBuilder builder$iv;
        String upgradedFrom;
        int i;
        PageDwell dwell;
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
            try {
                switch (anonymousClass2.label) {
                    case SPAN_FLAGS_DO_NOT_USE_VALUE:
                        ResultKt.throwOnFailure($result);
                        String strStr$default = Args.str$default(a, "url", 0, 4000, 2, (Object) null);
                        Intrinsics.checkNotNull(strStr$default);
                        String url3 = StringsKt.trim(strStr$default).toString();
                        newTab = a.bool("newTab", false);
                        ExternalLink it2 = WebUrlPolicy.INSTANCE.external(url3);
                        if (it2 != null) {
                            return INSTANCE.externalLink(it2.getUrl(), it2.getPackageName());
                        }
                        String it3 = WebUrlPolicy.INSTANCE.checkNavigable(url3);
                        if (it3 != null) {
                            throw new ArgError("url", it3);
                        }
                        PageDwell dwell2 = WebCapabilityKt.getDwell(ctx);
                        if (dwell2 != null) {
                            WebPort web = WebCapabilityKt.getWeb(ctx);
                            anonymousClass2.L$0 = ctx;
                            anonymousClass2.L$1 = url3;
                            anonymousClass2.Z$0 = newTab;
                            anonymousClass2.label = 1;
                            newTab2 = newTab;
                            objBefore$default = PageDwell.before$default(dwell2, url3, web, false, anonymousClass2, 4, null);
                            if (objBefore$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ctx3 = ctx;
                            url = url3;
                            ctx2 = ctx3;
                            newTab = newTab2;
                        } else {
                            ctx2 = ctx;
                            url = url3;
                        }
                        WebPort web2 = WebCapabilityKt.getWeb(ctx2);
                        Intrinsics.checkNotNull(web2);
                        if (newTab) {
                            z = true;
                        } else {
                            z = false;
                        }
                        anonymousClass2.L$0 = ctx2;
                        anonymousClass2.L$1 = url;
                        anonymousClass2.label = 2;
                        objNavigate = web2.navigate(url, z, anonymousClass2);
                        if (objNavigate == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        url2 = url;
                        r = (NavResult) objNavigate;
                        it = r.getExternalLink();
                        if (it != null) {
                            return INSTANCE.externalLink(it.getUrl(), it.getPackageName());
                        }
                        ScreenContextKt.getSession(ctx2).setLastSnapshot((ScreenSnapshot) null);
                        if (r.getLoaded() && (dwell = WebCapabilityKt.getDwell(ctx2)) != null) {
                            dwell.seen(r.getTab().getUrl());
                        }
                        d = r.getDownload();
                        if (d != null) {
                            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Navigate$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return Navigate.execute$lambda$8$lambda$7(r, d, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        e = r.getNetError();
                        if (e == null) {
                            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Navigate$$ExternalSyntheticLambda1
                                public final Object invoke(Object obj) {
                                    return Navigate.execute$lambda$15(r, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(builder$iv, "error", "navigation_failed");
                        JsonElementBuildersKt.put(builder$iv, "netError", e);
                        upgradedFrom = r.getUpgradedFrom();
                        if (upgradedFrom != null) {
                            url2 = upgradedFrom;
                        }
                        JsonElementBuildersKt.put(builder$iv, "url", url2);
                        if (r.getUpgradedFrom() != null) {
                            i = 1;
                            JsonElementBuildersKt.put(builder$iv, "triedHttps", Boxing.boxBoolean(true));
                        } else {
                            i = 1;
                        }
                        Feedback feedback = Feedback.INSTANCE;
                        Pair[] pairArr = new Pair[i];
                        pairArr[0] = TuplesKt.to("code", e);
                        JsonElementBuildersKt.put(builder$iv, "message", feedback.format("navigation_failed", pairArr));
                        JsonElementBuildersKt.put(builder$iv, "recoverable", Boxing.boxBoolean(i));
                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    case 1:
                        boolean newTab3 = anonymousClass2.Z$0;
                        url = (String) anonymousClass2.L$1;
                        ctx3 = (ToolContext) anonymousClass2.L$0;
                        ResultKt.throwOnFailure($result);
                        newTab2 = newTab3;
                        objBefore$default = $result;
                        ctx2 = ctx3;
                        newTab = newTab2;
                        WebPort web3 = WebCapabilityKt.getWeb(ctx2);
                        Intrinsics.checkNotNull(web3);
                        if (newTab) {
                            z = true;
                        } else {
                            z = false;
                        }
                        anonymousClass2.L$0 = ctx2;
                        anonymousClass2.L$1 = url;
                        anonymousClass2.label = 2;
                        objNavigate = web3.navigate(url, z, anonymousClass2);
                        if (objNavigate == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        url2 = url;
                        r = (NavResult) objNavigate;
                        it = r.getExternalLink();
                        if (it != null) {
                            return INSTANCE.externalLink(it.getUrl(), it.getPackageName());
                        }
                        ScreenContextKt.getSession(ctx2).setLastSnapshot((ScreenSnapshot) null);
                        if (r.getLoaded()) {
                            dwell.seen(r.getTab().getUrl());
                        }
                        d = r.getDownload();
                        if (d != null) {
                            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Navigate$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return Navigate.execute$lambda$8$lambda$7(r, d, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        e = r.getNetError();
                        if (e == null) {
                            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Navigate$$ExternalSyntheticLambda1
                                public final Object invoke(Object obj) {
                                    return Navigate.execute$lambda$15(r, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(builder$iv, "error", "navigation_failed");
                        JsonElementBuildersKt.put(builder$iv, "netError", e);
                        upgradedFrom = r.getUpgradedFrom();
                        if (upgradedFrom != null) {
                            url2 = upgradedFrom;
                        }
                        JsonElementBuildersKt.put(builder$iv, "url", url2);
                        if (r.getUpgradedFrom() != null) {
                            i = 1;
                            JsonElementBuildersKt.put(builder$iv, "triedHttps", Boxing.boxBoolean(true));
                        } else {
                            i = 1;
                        }
                        Feedback feedback2 = Feedback.INSTANCE;
                        Pair[] pairArr2 = new Pair[i];
                        pairArr2[0] = TuplesKt.to("code", e);
                        JsonElementBuildersKt.put(builder$iv, "message", feedback2.format("navigation_failed", pairArr2));
                        JsonElementBuildersKt.put(builder$iv, "recoverable", Boxing.boxBoolean(i));
                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    case 2:
                        url2 = (String) anonymousClass2.L$1;
                        ctx2 = (ToolContext) anonymousClass2.L$0;
                        ResultKt.throwOnFailure($result);
                        objNavigate = $result;
                        r = (NavResult) objNavigate;
                        it = r.getExternalLink();
                        if (it != null) {
                            return INSTANCE.externalLink(it.getUrl(), it.getPackageName());
                        }
                        ScreenContextKt.getSession(ctx2).setLastSnapshot((ScreenSnapshot) null);
                        if (r.getLoaded()) {
                            dwell.seen(r.getTab().getUrl());
                        }
                        d = r.getDownload();
                        if (d != null) {
                            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Navigate$$ExternalSyntheticLambda0
                                public final Object invoke(Object obj) {
                                    return Navigate.execute$lambda$8$lambda$7(r, d, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        e = r.getNetError();
                        if (e == null) {
                            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.Navigate$$ExternalSyntheticLambda1
                                public final Object invoke(Object obj) {
                                    return Navigate.execute$lambda$15(r, (JsonObjectBuilder) obj);
                                }
                            });
                        }
                        builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(builder$iv, "error", "navigation_failed");
                        JsonElementBuildersKt.put(builder$iv, "netError", e);
                        upgradedFrom = r.getUpgradedFrom();
                        if (upgradedFrom != null) {
                            url2 = upgradedFrom;
                        }
                        JsonElementBuildersKt.put(builder$iv, "url", url2);
                        if (r.getUpgradedFrom() != null) {
                            i = 1;
                            JsonElementBuildersKt.put(builder$iv, "triedHttps", Boxing.boxBoolean(true));
                        } else {
                            i = 1;
                        }
                        Feedback feedback3 = Feedback.INSTANCE;
                        Pair[] pairArr3 = new Pair[i];
                        pairArr3[0] = TuplesKt.to("code", e);
                        JsonElementBuildersKt.put(builder$iv, "message", feedback3.format("navigation_failed", pairArr3));
                        JsonElementBuildersKt.put(builder$iv, "recoverable", Boxing.boxBoolean(i));
                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (DwellStop e2) {
                return DwellStopKt.dwellStopped(e2);
            }
        } catch (WebDialogOpen e3) {
            str = WebPortKt.DIALOG_OPEN;
            return ToolResultsKt.failCode(str);
        } catch (WebTabCrashed e4) {
            str = "tab_crashed";
            return ToolResultsKt.failCode(str);
        } catch (WebTabHandedOver e5) {
            str = "handed_over";
            return ToolResultsKt.failCode(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$8$lambda$7(NavResult $r, DownloadInfo $d, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "loaded", false);
        JsonElementBuildersKt.put($this$ok, "tabId", $r.getTab().getTabId());
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "file", $d.getFile());
        JsonElementBuildersKt.put(builder$iv, "status", $d.getStatus());
        JsonElementBuildersKt.put(builder$iv, "bytes", Long.valueOf($d.getBytes()));
        String it = $d.getMime();
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "mime", it);
        }
        String it2 = $d.getError();
        if (it2 != null) {
            JsonElementBuildersKt.put(builder$iv, "error", it2);
        }
        Unit unit = Unit.INSTANCE;
        $this$ok.put("download", builder$iv.build());
        JsonElementBuildersKt.put($this$ok, "hint", Feedback.INSTANCE.format("navigate_became_download", new Pair[]{TuplesKt.to("file", JsonElementKt.JsonPrimitive($d.getFile()).toString()), TuplesKt.to("status", $d.getStatus())}));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$15(NavResult $r, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        PageDialog it = $r.getDialog();
        if (it != null) {
            $this$ok.put("dialog", ScreenSessionKt.dialogJson(it));
        }
        String it2 = $r.getUpgradedFrom();
        if (it2 != null) {
            JsonElementBuildersKt.put($this$ok, "upgradedToHttps", true);
            JsonElementBuildersKt.put($this$ok, "requestedUrl", it2);
        }
        JsonElementBuildersKt.put($this$ok, "tabId", $r.getTab().getTabId());
        JsonElementBuildersKt.put($this$ok, "url", $r.getTab().getUrl());
        JsonElementBuildersKt.put($this$ok, "title", $r.getTab().getTitle());
        Integer httpStatus = $r.getHttpStatus();
        if (httpStatus != null) {
            JsonElementBuildersKt.put($this$ok, "httpStatus", Integer.valueOf(httpStatus.intValue()));
        }
        JsonElementBuildersKt.put($this$ok, "loaded", Boolean.valueOf($r.getLoaded()));
        JsonElementBuildersKt.put($this$ok, "newTab", Boolean.valueOf($r.getNewTab()));
        if (Intrinsics.areEqual($r.getSettled(), false)) {
            JsonElementBuildersKt.put($this$ok, "settled", false);
        }
        if ($r.getDialog() != null) {
            JsonElementBuildersKt.put($this$ok, "hint", Feedback.INSTANCE.get("page_dialog"));
        } else if (!$r.getLoaded()) {
            JsonElementBuildersKt.put($this$ok, "hint", Feedback.INSTANCE.get("page_loading"));
        } else if (Intrinsics.areEqual($r.getSettled(), false)) {
            JsonElementBuildersKt.put($this$ok, "hint", ToolResultsKt.getHINT_NOT_SETTLED());
        }
        return Unit.INSTANCE;
    }

    private final ToolExecution externalLink(String url, String pkg) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", false);
        JsonElementBuildersKt.put(builder$iv, "error", "external_app_link");
        JsonElementBuildersKt.put(builder$iv, "url", url);
        if (pkg != null) {
            JsonElementBuildersKt.put(builder$iv, "package", pkg);
        }
        JsonElementBuildersKt.put(builder$iv, "message", Feedback.INSTANCE.get("external_app_link"));
        JsonElementBuildersKt.put(builder$iv, "recoverable", true);
        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, "url");
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        return CollectionsKt.listOfNotNull(NavigationKt.pageFact(getName(), r));
    }
}
