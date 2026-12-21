package com.mibot.core.cap.web;

import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PageReads.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/mibot/core/cap/web/ReadPage;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "entry", "Lcom/mibot/core/tool/Entry;", "getEntry", "()Lcom/mibot/core/tool/Entry;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observations", "", "Lcom/mibot/core/observation/Observation;", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "log", "Lcom/mibot/core/tool/EvidenceLog;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class ReadPage implements WebTool {
    public static final ReadPage INSTANCE = new ReadPage();
    private static final Verb verb = Verb.ReadPage;
    private static final String label = "读网页";
    private static final Risk risk = Risk.Read;
    private static final Entry entry = Entry.Alone;
    private static final ToolDef def = new ToolDef("web_read_page", Prompts.INSTANCE.tool("web_read_page", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("url", ToolDefKt.str$default("Read this http(s) address in a temporary background tab instead of the current tab; the current tab is not touched.", (List) null, 2, (Object) null)), TuplesKt.to("maxChars", ToolDefKt.int("Characters to return, 1-30000 (default 12000).", 1, 30000)), TuplesKt.to("offset", ToolDefKt.int("Where to start, from nextOffset of the previous call (default 0).", 0, Integer.MAX_VALUE)), TuplesKt.to("unfold", ToolDefKt.bool("Give collapsed blocks (navigation, footer, link lists) in full (default false). offset/nextOffset count in the same mode, so keep it the same while paging."))}), (List) null, 8, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: com.mibot.core.cap.web.ReadPage$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageReads.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.ReadPage", f = "PageReads.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, l = {69}, m = "execute", n = {"url", "max", "offset", "unfold"}, s = {"L$0", "I$0", "I$1", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadPage.this.execute(null, null, (Continuation) this);
        }
    }

    private ReadPage() {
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

    public Entry getEntry() {
        return entry;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        String str;
        Object obj;
        boolean unfold;
        int max;
        int max2;
        final String url;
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
                    Integer numInt = a.int("maxChars", 1, 30000);
                    int max3 = numInt != null ? numInt.intValue() : WebLimitsKt.READ_PAGE_DEFAULT_CHARS;
                    Integer numInt2 = a.int("offset", 0, Integer.MAX_VALUE);
                    int offset = numInt2 != null ? numInt2.intValue() : 0;
                    boolean unfold2 = a.bool("unfold", false);
                    String strStr$default = Args.str$default(a, "url", 0, 4000, 2, (Object) null);
                    String url2 = strStr$default != null ? StringsKt.trim(strStr$default).toString() : null;
                    if (url2 != null) {
                        if (WebUrlPolicy.INSTANCE.external(url2) != null) {
                            throw new ArgError("url", "is an app link, not a web page");
                        }
                        String it = WebUrlPolicy.INSTANCE.checkNavigable(url2);
                        if (it != null) {
                            throw new ArgError("url", it);
                        }
                    }
                    WebPort web = WebCapabilityKt.getWeb(ctx);
                    Intrinsics.checkNotNull(web);
                    PageRead pageRead = new PageRead(max3, offset, unfold2, url2, false, 16, null);
                    anonymousClass2.L$0 = url2;
                    anonymousClass2.I$0 = max3;
                    anonymousClass2.I$1 = offset;
                    anonymousClass2.Z$0 = unfold2;
                    anonymousClass2.label = 1;
                    obj = web.read(pageRead, anonymousClass2);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    unfold = unfold2;
                    max = max3;
                    max2 = offset;
                    url = url2;
                    break;
                    break;
                case 1:
                    unfold = anonymousClass2.Z$0;
                    max2 = anonymousClass2.I$1;
                    int max4 = anonymousClass2.I$0;
                    String url3 = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    max = max4;
                    url = url3;
                    obj = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            final PageText p = (PageText) obj;
            String it2 = p.getNetError();
            if (it2 != null) {
                Feedback feedback = Feedback.INSTANCE;
                Pair[] pairArr = new Pair[2];
                if (url == null) {
                    url = "";
                }
                pairArr[0] = TuplesKt.to("url", url);
                pairArr[1] = TuplesKt.to("error", it2);
                return ToolResultsKt.fail$default("page_not_loaded", feedback.format("read_url_not_loaded", pairArr), false, 4, (Object) null);
            }
            String links = CollectionsKt.joinToString$default(CollectionsKt.take(p.getLinks(), 50), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.cap.web.ReadPage$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2) {
                    return ReadPage.execute$lambda$3((Pair) obj2);
                }
            }, 30, (Object) null);
            Iterable $this$filterTo$iv$iv = CollectionsKt.take(p.getImages(), 20);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                if (!StringsKt.isBlank((CharSequence) ((Pair) element$iv$iv).getFirst())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            String images = CollectionsKt.joinToString$default((List) destination$iv$iv, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.cap.web.ReadPage$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2) {
                    return ReadPage.execute$lambda$5((Pair) obj2);
                }
            }, 30, (Object) null);
            Iterable $this$filterTo$iv$iv2 = CollectionsKt.listOf(new String[]{StringsKt.take(p.getText(), max), links, images});
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                if (!StringsKt.isBlank((String) element$iv$iv2)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            String read = CollectionsKt.joinToString$default((List) destination$iv$iv2, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            Observation seen = !StringsKt.isBlank(read) ? PageReadsKt.webRead("网页正文(" + p.getUrl() + ",从第 " + max2 + " 字起)\n" + read, p.getUrl(), p.getTitle()) : null;
            final ReadQuality q = p.getQuality();
            final boolean z = unfold;
            final int i = max;
            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.web.ReadPage$$ExternalSyntheticLambda2
                public final Object invoke(Object obj2) {
                    return ReadPage.execute$lambda$15(p, url, z, q, i, (JsonObjectBuilder) obj2);
                }
            }).observing(new Observation[]{seen});
        } catch (WebDialogOpen e) {
            str = WebPortKt.DIALOG_OPEN;
            return ToolResultsKt.failCode(str);
        } catch (WebTabCrashed e2) {
            str = "tab_crashed";
            return ToolResultsKt.failCode(str);
        } catch (WebTabHandedOver e3) {
            str = "handed_over";
            return ToolResultsKt.failCode(str);
        } catch (UnsupportedOperationException e4) {
            return ToolResultsKt.fail$default("background_read_unavailable", Feedback.INSTANCE.get("background_read_unavailable"), false, 4, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$3(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String t = (String) pair.component1();
        String u = (String) pair.component2();
        return "链接「" + t + "」" + u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$5(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String alt = (String) pair.component1();
        String u = (String) pair.component2();
        return "图片「" + alt + "」" + u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$15(PageText $p, String $url, boolean $unfold, ReadQuality $q, int $max, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "url", $p.getUrl());
        JsonElementBuildersKt.put($this$ok, "title", $p.getTitle());
        if ($url != null) {
            JsonElementBuildersKt.put($this$ok, "background", true);
        }
        JsonElementBuildersKt.put($this$ok, "unfold", Boolean.valueOf($unfold));
        if ($q != null) {
            JsonElementBuildersKt.put($this$ok, "verdict", $q.getVerdict().getWire());
            String c = $q.getCause();
            if (c != null) {
                JsonElementBuildersKt.put($this$ok, "verdictCause", c);
            }
            JsonElementBuildersKt.put($this$ok, "chars", Integer.valueOf($q.getChars()));
            JsonElementBuildersKt.put($this$ok, "textDensity", Double.valueOf($q.getTextDensity()));
            String v = $q.getPublished();
            if (v != null) {
                JsonElementBuildersKt.put($this$ok, "published", v);
            }
            String v2 = $q.getUpdated();
            if (v2 != null) {
                JsonElementBuildersKt.put($this$ok, "updated", v2);
            }
            if ($q.getDialogs() > 0) {
                JsonElementBuildersKt.put($this$ok, "openDialogs", Integer.valueOf($q.getDialogs()));
            }
            if ($q.getFolded() > 0) {
                JsonElementBuildersKt.put($this$ok, "folded", Integer.valueOf($q.getFolded()));
            }
            if ($url != null && ($q.getVerdict() == ReadVerdict.THIN || $q.getVerdict() == ReadVerdict.IMAGE_TEXT)) {
                JsonElementBuildersKt.put($this$ok, "hint", Feedback.INSTANCE.get("read_url_thin"));
            }
        }
        JsonElementBuildersKt.put($this$ok, "text", Untrusted.INSTANCE.wrap(StringsKt.take($p.getText(), $max)));
        Iterable $this$map$iv = CollectionsKt.take($p.getLinks(), 50);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            String t = (String) pair.component1();
            String u = (String) pair.component2();
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "text", t);
            JsonElementBuildersKt.put(builder$iv, "url", u);
            destination$iv$iv.add(builder$iv.build());
        }
        $this$ok.put("links", new JsonArray((List) destination$iv$iv));
        Iterable $this$map$iv2 = CollectionsKt.take($p.getImages(), 20);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Pair pair2 = (Pair) item$iv$iv2;
            String alt = (String) pair2.component1();
            String u2 = (String) pair2.component2();
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, "alt", alt);
            JsonElementBuildersKt.put(builder$iv2, "url", u2);
            destination$iv$iv2.add(builder$iv2.build());
            $this$map$iv2 = $this$map$iv2;
        }
        $this$ok.put("images", new JsonArray((List) destination$iv$iv2));
        JsonElementBuildersKt.put($this$ok, "truncated", Boolean.valueOf($p.getTruncated() || $p.getText().length() > $max));
        JsonElementBuildersKt.put($this$ok, "nextOffset", $p.getNextOffset());
        return Unit.INSTANCE;
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        return CollectionsKt.listOfNotNull(NavigationKt.pageFact(getName(), r));
    }
}
