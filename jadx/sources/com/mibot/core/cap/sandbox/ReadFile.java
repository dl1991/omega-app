package com.mibot.core.cap.sandbox;

import androidx.appcompat.app.AppCompatDelegate;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Prompts;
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
import com.mibot.core.tool.Verb;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxGroup.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/mibot/core/cap/sandbox/ReadFile;", "Lcom/mibot/core/cap/sandbox/SandboxTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "concurrency", "Lcom/mibot/core/tool/Concurrency;", "getConcurrency", "()Lcom/mibot/core/tool/Concurrency;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observations", "", "Lcom/mibot/core/observation/Observation;", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "log", "Lcom/mibot/core/tool/EvidenceLog;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadFile implements SandboxTool {
    public static final ReadFile INSTANCE = new ReadFile();
    private static final Verb verb = Verb.ReadFile;
    private static final String label = "读文件";
    private static final Risk risk = Risk.Read;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;
    private static final ToolDef def = new ToolDef("read_file", Prompts.INSTANCE.tool("read_file", new Pair[0]), MapsKt.mapOf(TuplesKt.to("path", ToolDefKt.str$default("Sandbox path, absolute or relative to /workspace.", null, 2, null)), TuplesKt.to("offset", ToolDefKt.int$default("Byte offset to start at (default 0).", 0, null, 4, null)), TuplesKt.to("limit", ToolDefKt.m8855int("Bytes to read, 1-262144 (default 65536).", 1, 262144))), CollectionsKt.listOf("path"));

    private ReadFile() {
    }

    @Override // com.mibot.core.tool.AgentTool
    public String aimAt(JsonObject o) {
        return SandboxTool.DefaultImpls.aimAt(this, o);
    }

    @Override // com.mibot.core.tool.AgentTool
    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return SandboxTool.DefaultImpls.approvalRisk(this, args);
    }

    @Override // com.mibot.core.cap.sandbox.SandboxTool, com.mibot.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        return SandboxTool.DefaultImpls.available(this, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool
    public ToolDef def(ToolContext ctx) {
        return SandboxTool.DefaultImpls.def(this, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool
    public com.mibot.core.action.Risk getApprovalRisk() {
        return SandboxTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public boolean getBatchable() {
        return SandboxTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.mibot.core.cap.sandbox.SandboxTool, com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getCapability() {
        return SandboxTool.DefaultImpls.getCapability(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getComposite() {
        return SandboxTool.DefaultImpls.getComposite(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getDescription() {
        return SandboxTool.DefaultImpls.getDescription(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Entry getEntry() {
        return SandboxTool.DefaultImpls.getEntry(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return SandboxTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getLogged() {
        return SandboxTool.DefaultImpls.getLogged(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getName() {
        return SandboxTool.DefaultImpls.getName(this);
    }

    @Override // com.mibot.core.cap.sandbox.SandboxTool, com.mibot.core.tool.AgentTool
    public boolean getOffScreen() {
        return SandboxTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getParams() {
        return SandboxTool.DefaultImpls.getParams(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getPromptFile() {
        return SandboxTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getReportsEffect() {
        return SandboxTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public boolean getRoutable() {
        return SandboxTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.mibot.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return SandboxTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return SandboxTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getWideTarget() {
        return SandboxTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getWithScreens() {
        return SandboxTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return SandboxTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return SandboxTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String logTyped(JsonObject o, ToolExecution r) {
        return SandboxTool.DefaultImpls.logTyped(this, o, r);
    }

    @Override // com.mibot.core.cap.sandbox.SandboxTool, com.mibot.core.tool.AgentTool
    public boolean offered(ToolContext ctx) {
        return SandboxTool.DefaultImpls.offered(this, ctx);
    }

    @Override // com.mibot.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getLabel() {
        return label;
    }

    @Override // com.mibot.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.mibot.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return concurrency;
    }

    @Override // com.mibot.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.sandbox.ReadFile$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxGroup.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "Lcom/mibot/core/cap/sandbox/SandboxTools;", "ws", "", "<unused var>", "Lcom/mibot/core/cap/sandbox/SandboxStatus$Ready;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.sandbox.ReadFile$execute$2", f = "SandboxGroup.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function4<SandboxTools, String, SandboxStatus.Ready, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Args args, Continuation<? super AnonymousClass2> continuation) {
            super(4, continuation);
            this.$a = args;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(SandboxTools sandboxTools, String str, SandboxStatus.Ready ready, Continuation<? super ToolExecution> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$a, continuation);
            anonymousClass2.L$0 = sandboxTools;
            anonymousClass2.L$1 = str;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.core.cap.sandbox.ReadFile$execute$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: SandboxGroup.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.core.cap.sandbox.ReadFile$execute$2$1", f = "SandboxGroup.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ToolExecution>, Object> {
            final /* synthetic */ SandboxTools $$this$run;
            final /* synthetic */ Args $a;
            final /* synthetic */ String $ws;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(SandboxTools sandboxTools, Args args, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$run = sandboxTools;
                this.$a = args;
                this.$ws = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$$this$run, this.$a, this.$ws, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ToolExecution> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return this.$$this$run.readFile$core(this.$a, this.$ws);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    SandboxTools $this$run = (SandboxTools) this.L$0;
                    String ws = (String) this.L$1;
                    this.L$0 = null;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1($this$run, this.$a, ws, null), this);
                    return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.tool.AgentTool
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        SandboxTools sandboxRunner = SandboxCapabilityKt.getSandboxRunner(ctx);
        Intrinsics.checkNotNull(sandboxRunner);
        return sandboxRunner.run(new AnonymousClass2(a, null), continuation);
    }

    @Override // com.mibot.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        String it;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        Observation observationOutput$default = null;
        if (SandboxGroupKt.ok(r) && !CollectionsKt.contains(log.getWrittenPaths(), SandboxGroupKt.res(r, "path")) && (it = SandboxGroupKt.res(r, "content")) != null) {
            observationOutput$default = SandboxGroupKt.output$default(it, Place.INSTANCE.file("read_file " + SandboxGroupKt.res(r, "path")), null, 4, null);
        }
        return CollectionsKt.listOfNotNull(observationOutput$default);
    }
}
