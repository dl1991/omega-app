package com.mibot.core.cap.web;

import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.knowledge.SiteCommand;
import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import io.opentelemetry.proto.trace.v1.SpanFlags;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ReadScriptTool.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/cap/web/RunSiteCommand;", "Lcom/mibot/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "available", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentUrl", "(Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
public final class RunSiteCommand implements WebTool {
    private static final ToolDef def;
    public static final RunSiteCommand INSTANCE = new RunSiteCommand();
    private static final Verb verb = Verb.SiteCommand;
    private static final String label = "运行站点命令";
    private static final Risk risk = Risk.Read;

    /* JADX INFO: renamed from: com.mibot.core.cap.web.RunSiteCommand$currentUrl$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptTool.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.RunSiteCommand", f = "ReadScriptTool.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, l = {112}, m = "currentUrl", n = {"ctx"}, s = {"L$0"})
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
            return RunSiteCommand.this.currentUrl(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.RunSiteCommand$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadScriptTool.kt */
    @Metadata(k = 3, mv = {2, 1, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, xi = PageDigest.MIN_PICTURE_PX)
    @DebugMetadata(c = "com.mibot.core.cap.web.RunSiteCommand", f = "ReadScriptTool.kt", i = {SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE, SpanFlags.SPAN_FLAGS_DO_NOT_USE_VALUE}, l = {99, 107}, m = "execute", n = {"ctx", "name", "args", "timeout"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C00161 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00161(Continuation<? super C00161> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunSiteCommand.this.execute(null, null, (Continuation) this);
        }
    }

    private RunSiteCommand() {
    }

    public String aimAt(JsonObject o) {
        return WebTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return WebTool.DefaultImpls.approvalRisk(this, args);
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
        String olVar = Prompts.INSTANCE.tool("web_run_site_command", new Pair[]{TuplesKt.to("result_max", 20000)});
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "object");
        JsonElementBuildersKt.put(builder$iv, "description", "Arguments the command declares, name to value (omit when it takes none).");
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("web_run_site_command", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("name", ToolDefKt.str$default("Command name, as listed for the current site.", (List) null, 2, (Object) null)), TuplesKt.to("args", builder$iv.build()), TuplesKt.to("timeoutMs", ReadScriptToolKt.timeoutProp())}), CollectionsKt.listOf("name"));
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

    @Override // com.mibot.core.cap.web.WebTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (WebCapabilityKt.getWeb(ctx) == null) {
            return false;
        }
        GuideCatalog skills = ctx.getConfig().getSkills();
        return skills != null && skills.hasSiteCommands();
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x014c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0160  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r16v9 'element$iv'  java.lang.Object, still in use, count: 2, list:
          (r16v9 'element$iv' java.lang.Object) from 0x0141: PHI (r16 I:??) = (r16v4 'element$iv' java.lang.Object), (r16v9 'element$iv' java.lang.Object) binds: [B:54:0x013f, B:72:0x0141] A[DONT_GENERATE, DONT_INLINE]
          (r16v9 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x012a: CHECK_CAST (com.mibot.core.knowledge.SiteCommand) (r16v9 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public java.lang.Object execute(com.mibot.core.tool.Args r26, com.mibot.core.tool.ToolContext r27, kotlin.coroutines.Continuation<? super com.mibot.core.tool.ToolExecution> r28) {
        /*
            Method dump skipped, instruction units count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.RunSiteCommand.execute(com.mibot.core.tool.Args, com.mibot.core.tool.ToolContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$2(SiteCommand it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDecl().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v11 'element$iv'  java.lang.Object, still in use, count: 2, list:
          (r2v11 'element$iv' java.lang.Object) from 0x0072: PHI (r2 I:??) = (r2v5 'element$iv' java.lang.Object), (r2v11 'element$iv' java.lang.Object) binds: [B:29:0x0071, B:55:0x0072] A[DONT_GENERATE, DONT_INLINE]
          (r2v11 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x0067: CHECK_CAST (com.mibot.core.cap.web.TabInfo) (r2v11 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.Object currentUrl(com.mibot.core.tool.ToolContext r10, kotlin.coroutines.Continuation<? super java.lang.String> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.mibot.core.cap.web.RunSiteCommand.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r11
            com.mibot.core.cap.web.RunSiteCommand$currentUrl$1 r0 = (com.mibot.core.cap.web.RunSiteCommand.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r1 = r0.label
            int r1 = r1 - r2
            r0.label = r1
            goto L19
        L14:
            com.mibot.core.cap.web.RunSiteCommand$currentUrl$1 r0 = new com.mibot.core.cap.web.RunSiteCommand$currentUrl$1
            r0.<init>(r11)
        L19:
            java.lang.Object r1 = r0.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.label
            r4 = 1
            switch(r3) {
                case 0: goto L36;
                case 1: goto L2d;
                default: goto L25;
            }
        L25:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L2d:
            java.lang.Object r10 = r0.L$0
            com.mibot.core.tool.ToolContext r10 = (com.mibot.core.tool.ToolContext) r10
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> La3
            r3 = r1
            goto L4b
        L36:
            kotlin.ResultKt.throwOnFailure(r1)
            com.mibot.core.cap.web.WebPort r3 = com.mibot.core.cap.web.WebCapabilityKt.getWeb(r10)     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> La3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> La3
            r0.L$0 = r10     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> La3
            r0.label = r4     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> La3
            java.lang.Object r3 = r3.tabs(r0)     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> La3
            if (r3 != r2) goto L4b
            return r2
        L4b:
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Exception -> L4e java.util.concurrent.CancellationException -> La3
            goto L53
        L4e:
            r2 = move-exception
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L53:
            r2 = r3
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r3 = 0
            java.util.Iterator r5 = r2.iterator()
        L5b:
            boolean r2 = r5.hasNext()
            r6 = 0
            if (r2 == 0) goto L71
            java.lang.Object r2 = r5.next()
            r7 = r2
            com.mibot.core.cap.web.TabInfo r7 = (com.mibot.core.cap.web.TabInfo) r7
            r8 = 0
            boolean r7 = r7.getCurrent()
            if (r7 == 0) goto L5b
            goto L72
        L71:
            r2 = r6
        L72:
            com.mibot.core.cap.web.TabInfo r2 = (com.mibot.core.cap.web.TabInfo) r2
            if (r2 == 0) goto L92
            java.lang.String r2 = r2.getUrl()
            if (r2 == 0) goto L92
            r3 = r2
            r5 = 0
            r7 = r3
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r7 = kotlin.text.StringsKt.isBlank(r7)
            if (r7 != 0) goto L88
            goto L89
        L88:
            r4 = 0
        L89:
            if (r4 == 0) goto L8c
            goto L8d
        L8c:
            r2 = r6
        L8d:
            if (r2 != 0) goto L90
            goto L92
        L90:
            r6 = r2
            goto La2
        L92:
            com.mibot.core.uistate.ScreenSnapshot r10 = com.mibot.core.uistate.ScreenContextKt.getLastSnapshot(r10)
            if (r10 == 0) goto La2
            com.mibot.core.uistate.WebInfo r10 = r10.getWeb()
            if (r10 == 0) goto La2
            java.lang.String r6 = r10.getUrl()
        La2:
            return r6
        La3:
            r10 = move-exception
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.RunSiteCommand.currentUrl(com.mibot.core.tool.ToolContext, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
