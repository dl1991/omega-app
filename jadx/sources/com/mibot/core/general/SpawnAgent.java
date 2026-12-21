package com.mibot.core.general;

import com.mibot.core.child.ChildPhase;
import com.mibot.core.child.ChildResult;
import com.mibot.core.child.ChildRunHost;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.run.Attendance;
import com.mibot.core.run.RunId;
import com.mibot.core.run.RunOrigin;
import com.mibot.core.run.RunProvenance;
import com.mibot.core.run.RunSpec;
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
import com.mibot.core.uistate.EffectTuning;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: SpawnAgent.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lcom/mibot/core/general/SpawnAgent;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "DEFAULT_STEPS", "", "MAX_STEPS", "DEFAULT_RESULT_CHARS", "MAX_RESULT_CHARS", "MIN_RESULT_CHARS", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "offScreen", "", "getOffScreen", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpawnAgent implements AgentTool {
    public static final int DEFAULT_STEPS = 15;
    public static final int MAX_RESULT_CHARS = 8000;
    public static final int MAX_STEPS = 40;
    public static final int MIN_RESULT_CHARS = 500;
    public static final SpawnAgent INSTANCE = new SpawnAgent();
    private static final Verb verb = Verb.SpawnAgent;
    private static final Risk risk = Risk.Write;
    private static final boolean offScreen = true;
    public static final int DEFAULT_RESULT_CHARS = 4000;
    private static final ToolDef def = new ToolDef("spawn_agent", Prompts.INSTANCE.tool("spawn_agent", new Pair[]{TuplesKt.to("steps", 15), TuplesKt.to("maxSteps", 40), TuplesKt.to("chars", Integer.valueOf(DEFAULT_RESULT_CHARS)), TuplesKt.to("maxChars", 8000)}), MapsKt.mapOf(new Pair[]{TuplesKt.to("goal", ToolDefKt.str$default("A bounded research question for the child agent, using web and sandbox reads only.", (List) null, 2, (Object) null)), TuplesKt.to("format", ToolDefKt.str("Optional output format.", CollectionsKt.listOf(new String[]{"text", "json"}))), TuplesKt.to("maxSteps", ToolDefKt.int$default("Optional step budget for the child, 1-40 (default 15); larger values are lowered to 40.", 1, (Integer) null, 4, (Object) null)), TuplesKt.to("maxResultChars", ToolDefKt.int$default("Optional length limit of the returned result in characters, 500-8000 (default 4000); values outside are moved into range.", 1, (Integer) null, 4, (Object) null))}), CollectionsKt.listOf("goal"));

    /* JADX INFO: renamed from: com.mibot.core.general.SpawnAgent$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpawnAgent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.general.SpawnAgent", f = "SpawnAgent.kt", i = {0, 0}, l = {EffectTuning.POINT_REGION}, m = "execute", n = {"steps", "limit"}, s = {"I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SpawnAgent.this.execute(null, null, (Continuation) this);
        }
    }

    private SpawnAgent() {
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

    public Risk getRisk() {
        return risk;
    }

    public boolean getOffScreen() {
        return offScreen;
    }

    public ToolDef getDef() {
        return def;
    }

    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (ctx.getConfig().getChildHost() == null || ctx.getConfig().getRunSpec() == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        int limit;
        Object objSpawn;
        int steps;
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
                RunSpec parent = ctx.getConfig().getRunSpec();
                if (parent == null) {
                    throw new IllegalStateException("no parent RunSpec".toString());
                }
                ChildRunHost host = ctx.getConfig().getChildHost();
                if (host == null) {
                    throw new IllegalStateException("no child host".toString());
                }
                String strStr$default = Args.str$default(a, "goal", 0, DEFAULT_RESULT_CHARS, 2, (Object) null);
                Intrinsics.checkNotNull(strStr$default);
                String format = Args.str$default(a, "format", 0, 0, 6, (Object) null);
                Integer numInt = a.int("maxSteps", Integer.MIN_VALUE, Integer.MAX_VALUE);
                int steps2 = RangesKt.coerceIn(numInt != null ? numInt.intValue() : 15, 1, 40);
                Integer numInt2 = a.int("maxResultChars", Integer.MIN_VALUE, Integer.MAX_VALUE);
                limit = RangesKt.coerceIn(numInt2 != null ? numInt2.intValue() : DEFAULT_RESULT_CHARS, 500, 8000);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                RunSpec child = new RunSpec(RunId.constructor-impl(string), strStr$default, parent.getThreadId(), (List) null, new RunProvenance(RunOrigin.Child, Attendance.Unattended), SetsKt.setOf(new String[]{"web", "sandbox"}), true, parent.getId-EeC5-jE(), Boxing.boxInt(steps2), 8, (DefaultConstructorMarker) null);
                anonymousClass1.I$0 = steps2;
                anonymousClass1.I$1 = limit;
                anonymousClass1.label = 1;
                objSpawn = host.spawn(child, format, anonymousClass1);
                if (objSpawn == coroutine_suspended) {
                    return coroutine_suspended;
                }
                steps = steps2;
                break;
                break;
            case 1:
                limit = anonymousClass1.I$1;
                steps = anonymousClass1.I$0;
                ResultKt.throwOnFailure($result);
                objSpawn = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ChildResult result = (ChildResult) objSpawn;
        String text = StringsKt.take(result.getText(), limit);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(result.getPhase() == ChildPhase.Completed));
        JsonElementBuildersKt.put(builder$iv, "childRunId", result.getId-EeC5-jE());
        String lowerCase = result.getPhase().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        JsonElementBuildersKt.put(builder$iv, "status", lowerCase);
        JsonElementBuildersKt.put(builder$iv, "maxSteps", Boxing.boxInt(steps));
        JsonElementBuildersKt.put(builder$iv, "result", Untrusted.INSTANCE.wrap(text));
        if (result.getText().length() > limit) {
            JsonElementBuildersKt.put(builder$iv, "truncated", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(builder$iv, "fullLength", Boxing.boxInt(result.getText().length()));
        }
        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, CollectionsKt.listOf(new Observation(ObsKind.Reply, text, "child", (Place) null, (String) null, (List) null, Trust.Untrusted, (String) null, (InputHints) null, 0, 0L, 0, 4024, (DefaultConstructorMarker) null)), (Place) null, 0L, 3582, (DefaultConstructorMarker) null);
    }
}
