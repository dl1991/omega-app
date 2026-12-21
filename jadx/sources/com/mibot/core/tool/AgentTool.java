package com.mibot.core.tool;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.risk.GateTarget;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: AgentTool.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00102\u001a\u000203H\u0016J\u0012\u0010:\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020\u001dH\u0016J\u0010\u0010<\u001a\u00020\u000b2\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010=\u001a\u00020\u000b2\u0006\u00102\u001a\u000203H\u0016J\u001e\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u00102\u001a\u000203H¦@¢\u0006\u0002\u0010BJ\"\u0010K\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020?2\u0006\u00102\u001a\u000203H\u0016J\u001a\u0010M\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020?H\u0016J&\u0010N\u001a\b\u0012\u0004\u0012\u00020P0O2\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020?2\u0006\u0010Q\u001a\u00020RH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0016\u0010\"\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\rR\u0016\u0010(\u001a\u0004\u0018\u00010)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\rR\u0014\u0010.\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\rR\u0014\u00100\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\tR\u0014\u00104\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\tR\u0014\u00106\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\tR\u0014\u00108\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\tR\u0014\u0010C\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\rR\u0014\u0010E\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\rR\u0014\u0010G\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\rR\u0014\u0010I\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\r¨\u0006S"}, d2 = {"Lcom/mibot/core/tool/AgentTool;", "Lcom/mibot/core/tool/ToolInfo;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "capability", "", "getCapability", "()Ljava/lang/String;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "getLabel", "offScreen", "getOffScreen", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "approvalRisk", "Lcom/mibot/core/action/Risk;", "getApprovalRisk", "()Lcom/mibot/core/action/Risk;", "args", "Lkotlinx/serialization/json/JsonObject;", "concurrency", "Lcom/mibot/core/tool/Concurrency;", "getConcurrency", "()Lcom/mibot/core/tool/Concurrency;", "gateTarget", "Lcom/mibot/core/risk/GateTarget;", "getGateTarget", "()Lcom/mibot/core/risk/GateTarget;", "composite", "getComposite", "entry", "Lcom/mibot/core/tool/Entry;", "getEntry", "()Lcom/mibot/core/tool/Entry;", "withScreens", "getWithScreens", "yieldsToSteer", "getYieldsToSteer", HintConstants.AUTOFILL_HINT_NAME, "getName", "ctx", "Lcom/mibot/core/tool/ToolContext;", "promptFile", "getPromptFile", "description", "getDescription", "params", "getParams", "aimAt", "o", "available", "offered", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "wideTarget", "getWideTarget", "logTarget", "r", "logTyped", "observations", "", "Lcom/mibot/core/observation/Observation;", "log", "Lcom/mibot/core/tool/EvidenceLog;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AgentTool extends ToolInfo {
    String aimAt(JsonObject o);

    com.mibot.core.action.Risk approvalRisk(JsonObject args);

    boolean available(ToolContext ctx);

    ToolDef def(ToolContext ctx);

    Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation);

    com.mibot.core.action.Risk getApprovalRisk();

    @Override // com.mibot.core.tool.ToolInfo
    boolean getBatchable();

    @Override // com.mibot.core.tool.ToolInfo
    String getCapability();

    boolean getComposite();

    Concurrency getConcurrency();

    ToolDef getDef();

    String getDescription();

    Entry getEntry();

    GateTarget getGateTarget();

    @Override // com.mibot.core.tool.ToolInfo
    String getLabel();

    boolean getLogged();

    @Override // com.mibot.core.tool.ToolInfo
    String getName();

    boolean getOffScreen();

    String getParams();

    String getPromptFile();

    boolean getReportsEffect();

    Risk getRisk();

    @Override // com.mibot.core.tool.ToolInfo
    boolean getRoutable();

    boolean getShowsScreenAfter();

    boolean getWideTarget();

    boolean getWithScreens();

    boolean getYieldsToSteer();

    String logTarget(JsonObject o, ToolExecution r, ToolContext ctx);

    String logTyped(JsonObject o, ToolExecution r);

    List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log);

    boolean offered(ToolContext ctx);

    /* JADX INFO: compiled from: AgentTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getSandboxCallable(AgentTool $this) {
            return ToolInfo.DefaultImpls.getSandboxCallable($this);
        }

        public static String getCapability(AgentTool $this) {
            return null;
        }

        public static boolean getBatchable(AgentTool $this) {
            return false;
        }

        public static boolean getRoutable(AgentTool $this) {
            return false;
        }

        public static String getLabel(AgentTool $this) {
            return null;
        }

        public static boolean getOffScreen(AgentTool $this) {
            return false;
        }

        public static com.mibot.core.action.Risk getApprovalRisk(AgentTool $this) {
            return null;
        }

        public static com.mibot.core.action.Risk approvalRisk(AgentTool $this, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return $this.getApprovalRisk();
        }

        public static Concurrency getConcurrency(AgentTool $this) {
            return Concurrency.Serial;
        }

        public static GateTarget getGateTarget(AgentTool $this) {
            return null;
        }

        public static boolean getComposite(AgentTool $this) {
            return false;
        }

        public static Entry getEntry(AgentTool $this) {
            return null;
        }

        public static boolean getWithScreens(AgentTool $this) {
            return false;
        }

        public static boolean getYieldsToSteer(AgentTool $this) {
            return false;
        }

        public static String getName(AgentTool $this) {
            return $this.getDef().getName();
        }

        public static ToolDef def(AgentTool $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return $this.getDef();
        }

        public static String getPromptFile(AgentTool $this) {
            return $this.getName();
        }

        public static String getDescription(AgentTool $this) {
            return $this.getDef().getDescription();
        }

        public static String getParams(AgentTool $this) {
            return $this.getDef().spec().getParametersJsonSchema();
        }

        public static String aimAt(AgentTool $this, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return $this.getCapability();
        }

        public static boolean available(AgentTool $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return true;
        }

        public static boolean offered(AgentTool $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return $this.available(ctx);
        }

        public static boolean getShowsScreenAfter(AgentTool $this) {
            return false;
        }

        public static boolean getReportsEffect(AgentTool $this) {
            return false;
        }

        public static boolean getLogged(AgentTool $this) {
            return false;
        }

        public static boolean getWideTarget(AgentTool $this) {
            return false;
        }

        public static String logTarget(AgentTool $this, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return null;
        }

        public static String logTyped(AgentTool $this, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return null;
        }

        public static List<Observation> observations(AgentTool $this, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return CollectionsKt.emptyList();
        }
    }
}
