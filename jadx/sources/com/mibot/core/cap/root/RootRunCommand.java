package com.mibot.core.cap.root;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.action.ActionRisk;
import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.risk.IrrevAction;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.OutputClip;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RootGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020 H\u0096@¢\u0006\u0002\u0010,J\u0018\u0010-\u001a\u00020)2\u0006\u0010.\u001a\u00020/2\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0018\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H\u0002J\"\u00103\u001a\u0004\u0018\u00010\u00052\u0006\u00104\u001a\u00020$2\u0006\u0010.\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00065"}, d2 = {"Lcom/mibot/core/cap/root/RootRunCommand;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "capability", "", "getCapability", "()Ljava/lang/String;", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "getLabel", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "offScreen", "", "getOffScreen", "()Z", "logged", "getLogged", "wideTarget", "getWideTarget", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "ctx", "Lcom/mibot/core/tool/ToolContext;", "approvalRisk", "Lcom/mibot/core/action/Risk;", "args", "Lkotlinx/serialization/json/JsonObject;", "ask", "Lcom/mibot/core/gate/ConfirmationRequest;", DshToolRegistry.COMMAND_TOOL, "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "done", "r", "Lcom/mibot/core/cap/root/RootRun$Done;", "fail", "error", "message", "logTarget", "o", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootRunCommand implements AgentTool {
    private static final ToolDef def;
    public static final RootRunCommand INSTANCE = new RootRunCommand();
    private static final Verb verb = Verb.RootCommand;
    private static final String label = "root 命令";
    private static final Risk risk = Risk.Write;
    private static final boolean offScreen = true;
    private static final boolean logged = true;
    private static final boolean wideTarget = true;

    /* JADX INFO: renamed from: com.mibot.core.cap.root.RootRunCommand$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: RootGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.root.RootRunCommand", f = "RootGroup.kt", i = {0, 0}, l = {74}, m = "execute", n = {"this", DshToolRegistry.COMMAND_TOOL}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RootRunCommand.this.execute(null, null, this);
        }
    }

    private RootRunCommand() {
    }

    @Override // com.mibot.core.tool.AgentTool
    public String aimAt(JsonObject o) {
        return AgentTool.DefaultImpls.aimAt(this, o);
    }

    @Override // com.mibot.core.tool.AgentTool
    public ToolDef def(ToolContext ctx) {
        return AgentTool.DefaultImpls.def(this, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool
    public com.mibot.core.action.Risk getApprovalRisk() {
        return AgentTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public boolean getBatchable() {
        return AgentTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getComposite() {
        return AgentTool.DefaultImpls.getComposite(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return AgentTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getDescription() {
        return AgentTool.DefaultImpls.getDescription(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Entry getEntry() {
        return AgentTool.DefaultImpls.getEntry(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getParams() {
        return AgentTool.DefaultImpls.getParams(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getPromptFile() {
        return AgentTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getReportsEffect() {
        return AgentTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public boolean getRoutable() {
        return AgentTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.mibot.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return AgentTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return AgentTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String logTyped(JsonObject o, ToolExecution r) {
        return AgentTool.DefaultImpls.logTyped(this, o, r);
    }

    @Override // com.mibot.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return AgentTool.DefaultImpls.observations(this, o, r, log);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean offered(ToolContext ctx) {
        return AgentTool.DefaultImpls.offered(this, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getCapability() {
        return "root";
    }

    static {
        String olVar = Prompts.INSTANCE.tool("root_run_command", new Pair[0]);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "string");
        JsonElementBuildersKt.put(builder$iv, "description", "The Android shell command to run as root, 1-4000 characters.");
        JsonElementBuildersKt.put(builder$iv, "minLength", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxLength", (Number) 4000);
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("root_run_command", olVar, MapsKt.mapOf(TuplesKt.to(DshToolRegistry.COMMAND_TOOL, builder$iv.build()), TuplesKt.to("timeoutSec", ToolDefKt.m8855int("Time limit in seconds, 1-300 (default 30). The command is stopped when it runs out.", 1, 300))), CollectionsKt.listOf(DshToolRegistry.COMMAND_TOOL));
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
    public boolean getOffScreen() {
        return offScreen;
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getLogged() {
        return logged;
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getWideTarget() {
        return wideTarget;
    }

    @Override // com.mibot.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return RootCapabilityKt.getRootPort(ctx) != null;
    }

    @Override // com.mibot.core.tool.AgentTool
    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        String contentOrNull;
        Intrinsics.checkNotNullParameter(args, "args");
        Object obj = args.get(DshToolRegistry.COMMAND_TOOL);
        String string = null;
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            string = StringsKt.trim((CharSequence) contentOrNull).toString();
        }
        if (string == null) {
            string = "";
        }
        String command = string;
        return ((command.length() > 0) && RootCommandClass.INSTANCE.classify(command) == RootCommandClass.Kind.ReadOnly) ? new com.mibot.core.action.Risk(ActionRisk.Read, false, null, 6, null) : new com.mibot.core.action.Risk(ActionRisk.Irreversible, false, ask(command), 2, null);
    }

    public final ConfirmationRequest ask(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return new ConfirmationRequest(IrrevAction.other, "", command, null, "root");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.tool.AgentTool
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        String command;
        Object objRun;
        RootRunCommand rootRunCommand;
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
                command = Args.str$default(a, DshToolRegistry.COMMAND_TOOL, 0, 4000, 2, null);
                Intrinsics.checkNotNull(command);
                Integer numM8853int = a.m8853int("timeoutSec", 1, 300);
                int timeoutSec = numM8853int != null ? numM8853int.intValue() : 30;
                RootPort rootPort = RootCapabilityKt.getRootPort(ctx);
                Intrinsics.checkNotNull(rootPort);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = command;
                anonymousClass1.label = 1;
                objRun = rootPort.run(command, ((long) timeoutSec) * 1000, anonymousClass1);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rootRunCommand = this;
                break;
                break;
            case 1:
                String command2 = (String) anonymousClass1.L$1;
                rootRunCommand = (RootRunCommand) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                command = command2;
                objRun = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RootRun r = (RootRun) objRun;
        if (r instanceof RootRun.Done) {
            return rootRunCommand.done((RootRun.Done) r, command);
        }
        if (Intrinsics.areEqual(r, RootRun.Denied.INSTANCE)) {
            return rootRunCommand.fail("root_denied", Feedback.INSTANCE.get("root.denied"));
        }
        if (Intrinsics.areEqual(r, RootRun.NoAnswer.INSTANCE)) {
            return rootRunCommand.fail("root_no_answer", Feedback.INSTANCE.get("root.no_answer"));
        }
        if (Intrinsics.areEqual(r, RootRun.Unavailable.INSTANCE)) {
            return rootRunCommand.fail("root_unavailable", Feedback.INSTANCE.get("root.unavailable"));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ToolExecution done(RootRun.Done r, String command) {
        Pair pairClip$default = OutputClip.clip$default(OutputClip.INSTANCE, r.getStdout(), 0, 0, 6, null);
        String out = (String) pairClip$default.component1();
        boolean outClipped = ((Boolean) pairClip$default.component2()).booleanValue();
        Pair<String, Boolean> pairClip = OutputClip.INSTANCE.clip(r.getStderr(), 1000, 3000);
        String err = pairClip.component1();
        boolean errClipped = pairClip.component2().booleanValue();
        String[] strArr = new String[2];
        String str = Feedback.INSTANCE.get("root.timed_out");
        if (!r.getTimedOut()) {
            str = null;
        }
        boolean z = false;
        strArr[0] = str;
        strArr[1] = outClipped || errClipped || (r.getDroppedBytes() > 0L ? 1 : (r.getDroppedBytes() == 0L ? 0 : -1)) > 0 ? Feedback.INSTANCE.get("root.truncated") : null;
        List hints = CollectionsKt.listOfNotNull((Object[]) strArr);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        if (r.getExitCode() == 0 && !r.getTimedOut()) {
            z = true;
        }
        JsonElementBuildersKt.put(builder$iv, "ok", Boolean.valueOf(z));
        JsonElementBuildersKt.put(builder$iv, "exitCode", Integer.valueOf(r.getExitCode()));
        JsonElementBuildersKt.put(builder$iv, "timedOut", Boolean.valueOf(r.getTimedOut()));
        JsonElementBuildersKt.put(builder$iv, "durationMs", Long.valueOf(r.getDurationMs()));
        JsonElementBuildersKt.put(builder$iv, "stdout", Untrusted.INSTANCE.wrap(out));
        JsonElementBuildersKt.put(builder$iv, "stderr", Untrusted.INSTANCE.wrap(err));
        if (r.getDroppedBytes() > 0) {
            JsonElementBuildersKt.put(builder$iv, "droppedBytes", Long.valueOf(r.getDroppedBytes()));
        }
        if (!hints.isEmpty()) {
            JsonElementBuildersKt.put(builder$iv, "hint", CollectionsKt.joinToString$default(hints, StringUtils.SPACE, null, null, 0, null, null, 62, null));
        }
        return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, CollectionsKt.listOf(new Observation(ObsKind.Output, "退出码 " + r.getExitCode() + ":\n" + out, "root", Place.INSTANCE.command("root_run_command「" + StringsKt.take(command, 200) + "」"), null, null, Trust.Untrusted, command, null, 0, 0L, 0, 3888, null)), null, 0L, 3582, null);
    }

    private final ToolExecution fail(String error, String message) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", error);
        JsonElementBuildersKt.put(builder$iv, "message", message);
        JsonElementBuildersKt.put(builder$iv, "recoverable", (Boolean) false);
        return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, DshToolRegistry.COMMAND_TOOL);
    }
}
