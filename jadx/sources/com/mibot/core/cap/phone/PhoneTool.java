package com.mibot.core.cap.phone;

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

/* JADX INFO: compiled from: PhoneGroup.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneTool;", "Lcom/mibot/core/tool/AgentTool;", "capability", "", "getCapability", "()Ljava/lang/String;", "sandboxCallable", "", "getSandboxCallable", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoneTool extends AgentTool {
    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    String getCapability();

    @Override // com.mibot.core.tool.ToolInfo
    boolean getSandboxCallable();

    /* JADX INFO: compiled from: PhoneGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String aimAt(PhoneTool $this, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return AgentTool.DefaultImpls.aimAt($this, o);
        }

        public static Risk approvalRisk(PhoneTool $this, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.approvalRisk($this, args);
        }

        public static boolean available(PhoneTool $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.available($this, ctx);
        }

        public static ToolDef def(PhoneTool $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.def($this, ctx);
        }

        public static Risk getApprovalRisk(PhoneTool $this) {
            return AgentTool.DefaultImpls.getApprovalRisk($this);
        }

        public static boolean getBatchable(PhoneTool $this) {
            return AgentTool.DefaultImpls.getBatchable($this);
        }

        public static boolean getComposite(PhoneTool $this) {
            return AgentTool.DefaultImpls.getComposite($this);
        }

        public static Concurrency getConcurrency(PhoneTool $this) {
            return AgentTool.DefaultImpls.getConcurrency($this);
        }

        public static String getDescription(PhoneTool $this) {
            return AgentTool.DefaultImpls.getDescription($this);
        }

        public static Entry getEntry(PhoneTool $this) {
            return AgentTool.DefaultImpls.getEntry($this);
        }

        public static GateTarget getGateTarget(PhoneTool $this) {
            return AgentTool.DefaultImpls.getGateTarget($this);
        }

        public static String getLabel(PhoneTool $this) {
            return AgentTool.DefaultImpls.getLabel($this);
        }

        public static boolean getLogged(PhoneTool $this) {
            return AgentTool.DefaultImpls.getLogged($this);
        }

        public static String getName(PhoneTool $this) {
            return AgentTool.DefaultImpls.getName($this);
        }

        public static boolean getOffScreen(PhoneTool $this) {
            return AgentTool.DefaultImpls.getOffScreen($this);
        }

        public static String getParams(PhoneTool $this) {
            return AgentTool.DefaultImpls.getParams($this);
        }

        public static String getPromptFile(PhoneTool $this) {
            return AgentTool.DefaultImpls.getPromptFile($this);
        }

        public static boolean getReportsEffect(PhoneTool $this) {
            return AgentTool.DefaultImpls.getReportsEffect($this);
        }

        public static boolean getRoutable(PhoneTool $this) {
            return AgentTool.DefaultImpls.getRoutable($this);
        }

        public static boolean getShowsScreenAfter(PhoneTool $this) {
            return AgentTool.DefaultImpls.getShowsScreenAfter($this);
        }

        public static boolean getWideTarget(PhoneTool $this) {
            return AgentTool.DefaultImpls.getWideTarget($this);
        }

        public static boolean getWithScreens(PhoneTool $this) {
            return AgentTool.DefaultImpls.getWithScreens($this);
        }

        public static boolean getYieldsToSteer(PhoneTool $this) {
            return AgentTool.DefaultImpls.getYieldsToSteer($this);
        }

        public static String logTarget(PhoneTool $this, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.logTarget($this, o, r, ctx);
        }

        public static String logTyped(PhoneTool $this, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return AgentTool.DefaultImpls.logTyped($this, o, r);
        }

        public static List<Observation> observations(PhoneTool $this, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return AgentTool.DefaultImpls.observations($this, o, r, log);
        }

        public static boolean offered(PhoneTool $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.offered($this, ctx);
        }

        public static String getCapability(PhoneTool $this) {
            return "phone";
        }

        public static boolean getSandboxCallable(PhoneTool $this) {
            return true;
        }
    }
}
