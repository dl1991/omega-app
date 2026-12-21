package com.mibot.core.cap.sandbox;

import com.mibot.core.action.Risk;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxGroup.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxTool;", "Lcom/mibot/core/tool/AgentTool;", "capability", "", "getCapability", "()Ljava/lang/String;", "offScreen", "", "getOffScreen", "()Z", "available", "ctx", "Lcom/mibot/core/tool/ToolContext;", "offered", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SandboxTool extends AgentTool {
    @Override // com.mibot.core.tool.AgentTool
    boolean available(ToolContext ctx);

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    String getCapability();

    @Override // com.mibot.core.tool.AgentTool
    boolean getOffScreen();

    @Override // com.mibot.core.tool.AgentTool
    boolean offered(ToolContext ctx);

    /* JADX INFO: compiled from: SandboxGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String aimAt(SandboxTool $this, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return AgentTool.DefaultImpls.aimAt($this, o);
        }

        public static Risk approvalRisk(SandboxTool $this, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.approvalRisk($this, args);
        }

        public static ToolDef def(SandboxTool $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.def($this, ctx);
        }

        public static Risk getApprovalRisk(SandboxTool $this) {
            return AgentTool.DefaultImpls.getApprovalRisk($this);
        }

        public static boolean getBatchable(SandboxTool $this) {
            return AgentTool.DefaultImpls.getBatchable($this);
        }

        public static boolean getComposite(SandboxTool $this) {
            return AgentTool.DefaultImpls.getComposite($this);
        }

        public static Concurrency getConcurrency(SandboxTool $this) {
            return AgentTool.DefaultImpls.getConcurrency($this);
        }

        public static String getDescription(SandboxTool $this) {
            return AgentTool.DefaultImpls.getDescription($this);
        }

        public static Entry getEntry(SandboxTool $this) {
            return AgentTool.DefaultImpls.getEntry($this);
        }

        public static GateTarget getGateTarget(SandboxTool $this) {
            return AgentTool.DefaultImpls.getGateTarget($this);
        }

        public static String getLabel(SandboxTool $this) {
            return AgentTool.DefaultImpls.getLabel($this);
        }

        public static boolean getLogged(SandboxTool $this) {
            return AgentTool.DefaultImpls.getLogged($this);
        }

        public static String getName(SandboxTool $this) {
            return AgentTool.DefaultImpls.getName($this);
        }

        public static String getParams(SandboxTool $this) {
            return AgentTool.DefaultImpls.getParams($this);
        }

        public static String getPromptFile(SandboxTool $this) {
            return AgentTool.DefaultImpls.getPromptFile($this);
        }

        public static boolean getReportsEffect(SandboxTool $this) {
            return AgentTool.DefaultImpls.getReportsEffect($this);
        }

        public static boolean getRoutable(SandboxTool $this) {
            return AgentTool.DefaultImpls.getRoutable($this);
        }

        public static boolean getSandboxCallable(SandboxTool $this) {
            return AgentTool.DefaultImpls.getSandboxCallable($this);
        }

        public static boolean getShowsScreenAfter(SandboxTool $this) {
            return AgentTool.DefaultImpls.getShowsScreenAfter($this);
        }

        public static boolean getWideTarget(SandboxTool $this) {
            return AgentTool.DefaultImpls.getWideTarget($this);
        }

        public static boolean getWithScreens(SandboxTool $this) {
            return AgentTool.DefaultImpls.getWithScreens($this);
        }

        public static boolean getYieldsToSteer(SandboxTool $this) {
            return AgentTool.DefaultImpls.getYieldsToSteer($this);
        }

        public static String logTarget(SandboxTool $this, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.logTarget($this, o, r, ctx);
        }

        public static String logTyped(SandboxTool $this, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return AgentTool.DefaultImpls.logTyped($this, o, r);
        }

        public static List<Observation> observations(SandboxTool $this, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return AgentTool.DefaultImpls.observations($this, o, r, log);
        }

        public static String getCapability(SandboxTool $this) {
            return "sandbox";
        }

        public static boolean getOffScreen(SandboxTool $this) {
            return true;
        }

        public static boolean available(SandboxTool $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return SandboxCapabilityKt.getSandboxRunner(ctx) != null;
        }

        public static boolean offered(SandboxTool $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return SandboxCapabilityKt.sandboxAvailable(ctx);
        }
    }
}
