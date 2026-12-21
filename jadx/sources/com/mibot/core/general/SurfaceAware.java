package com.mibot.core.general;

import com.mibot.core.action.Risk;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SurfaceParam.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/general/SurfaceAware;", "Lcom/mibot/core/tool/AgentTool;", "def", "Lcom/mibot/core/tool/ToolDef;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "aimAt", "", "o", "Lkotlinx/serialization/json/JsonObject;", "checkSurface", "", "a", "Lcom/mibot/core/tool/Args;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SurfaceAware extends AgentTool {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String SURFACE_NOTE = "Which screen this is about. Default: the screen your latest screen tool acted on.";

    @Override // com.mibot.core.tool.AgentTool
    String aimAt(JsonObject o);

    void checkSurface(Args a, ToolContext ctx);

    @Override // com.mibot.core.tool.AgentTool
    ToolDef def(ToolContext ctx);

    /* JADX INFO: compiled from: SurfaceParam.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Risk approvalRisk(SurfaceAware $this, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.approvalRisk($this, args);
        }

        public static boolean available(SurfaceAware $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.available($this, ctx);
        }

        public static Risk getApprovalRisk(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getApprovalRisk($this);
        }

        public static boolean getBatchable(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getBatchable($this);
        }

        public static String getCapability(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getCapability($this);
        }

        public static boolean getComposite(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getComposite($this);
        }

        public static Concurrency getConcurrency(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getConcurrency($this);
        }

        public static String getDescription(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getDescription($this);
        }

        public static Entry getEntry(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getEntry($this);
        }

        public static GateTarget getGateTarget(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getGateTarget($this);
        }

        public static String getLabel(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getLabel($this);
        }

        public static boolean getLogged(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getLogged($this);
        }

        public static String getName(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getName($this);
        }

        public static boolean getOffScreen(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getOffScreen($this);
        }

        public static String getParams(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getParams($this);
        }

        public static String getPromptFile(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getPromptFile($this);
        }

        public static boolean getReportsEffect(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getReportsEffect($this);
        }

        public static boolean getRoutable(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getRoutable($this);
        }

        public static boolean getSandboxCallable(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getSandboxCallable($this);
        }

        public static boolean getShowsScreenAfter(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getShowsScreenAfter($this);
        }

        public static boolean getWideTarget(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getWideTarget($this);
        }

        public static boolean getWithScreens(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getWithScreens($this);
        }

        public static boolean getYieldsToSteer(SurfaceAware $this) {
            return AgentTool.DefaultImpls.getYieldsToSteer($this);
        }

        public static String logTarget(SurfaceAware $this, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.logTarget($this, o, r, ctx);
        }

        public static String logTyped(SurfaceAware $this, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return AgentTool.DefaultImpls.logTyped($this, o, r);
        }

        public static List<Observation> observations(SurfaceAware $this, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return AgentTool.DefaultImpls.observations($this, o, r, log);
        }

        public static boolean offered(SurfaceAware $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.offered($this, ctx);
        }

        public static ToolDef def(SurfaceAware $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Iterable $this$map$iv = ScreenContextKt.getFocus(ctx).getSurfaces();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Surface it = (Surface) item$iv$iv;
                destination$iv$iv.add(it.getId());
            }
            List ids = (List) destination$iv$iv;
            return ids.size() < 2 ? $this.getDef() : new ToolDef($this.getDef().getName(), $this.getDef().getDescription(), MapsKt.plus($this.getDef().getProps(), TuplesKt.to("surface", ToolDefKt.str("Which screen this is about. Default: the screen your latest screen tool acted on.", ids))), $this.getDef().getRequired());
        }

        public static String aimAt(SurfaceAware $this, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return EvidenceLogKt.argStr(o, "surface");
        }

        public static void checkSurface(SurfaceAware $this, Args a, ToolContext ctx) throws ArgError {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            String id = Args.str$default(a, "surface", 0, 0, 6, null);
            if (id != null && ScreenContextKt.getFocus(ctx).get(id) == null) {
                throw new ArgError("surface", "must be one of " + CollectionsKt.joinToString$default(ScreenContextKt.getFocus(ctx).getSurfaces(), "|", null, null, 0, null, new Function1() { // from class: com.mibot.core.general.SurfaceAware$DefaultImpls$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SurfaceAware.DefaultImpls.checkSurface$lambda$1((Surface) obj);
                    }
                }, 30, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static CharSequence checkSurface$lambda$1(Surface it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }
    }

    /* JADX INFO: compiled from: SurfaceParam.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/general/SurfaceAware$Companion;", "", "<init>", "()V", "SURFACE_NOTE", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String SURFACE_NOTE = "Which screen this is about. Default: the screen your latest screen tool acted on.";

        private Companion() {
        }
    }
}
