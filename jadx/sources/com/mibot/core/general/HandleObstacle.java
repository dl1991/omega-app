package com.mibot.core.general;

import com.mibot.core.observation.Observation;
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
import com.mibot.core.tool.ToolsKt;
import com.mibot.core.tool.Verb;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: HandleObstacle.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006!"}, d2 = {"Lcom/mibot/core/general/HandleObstacle;", "Lcom/mibot/core/general/SurfaceAware;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "withScreens", "", "getWithScreens", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hint", "kind", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HandleObstacle implements SurfaceAware {
    public static final HandleObstacle INSTANCE = new HandleObstacle();
    private static final Verb verb = Verb.HandleObstacle;
    private static final String label = "遇到障碍";
    private static final Risk risk = Risk.Read;
    private static final boolean withScreens = true;
    private static final ToolDef def = new ToolDef("handle_obstacle", Prompts.INSTANCE.tool("handle_obstacle", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("kind", ToolDefKt.str("What is in the way: popup = a promotion, guide or update dialog that can be closed; login = a sign-in wall; captcha = a human-verification puzzle; access_blocked = the app or site is limiting access (操作频繁, 环境异常, or a verification that keeps coming back); payment = paying, entering a password or an identity check.", ToolsKt.getBARRIER_KINDS())), TuplesKt.to("reason", ToolDefKt.str$default("What on the screen shows it.", (List) null, 2, (Object) null))}), CollectionsKt.listOf("kind"));

    private HandleObstacle() {
    }

    @Override // com.mibot.core.general.SurfaceAware
    public String aimAt(JsonObject o) {
        return SurfaceAware.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return SurfaceAware.DefaultImpls.approvalRisk(this, args);
    }

    public boolean available(ToolContext ctx) {
        return SurfaceAware.DefaultImpls.available(this, ctx);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    @Override // com.mibot.core.general.SurfaceAware
    public void checkSurface(Args a, ToolContext ctx) throws ArgError {
        SurfaceAware.DefaultImpls.checkSurface(this, a, ctx);
    }

    @Override // com.mibot.core.general.SurfaceAware
    public ToolDef def(ToolContext ctx) {
        return SurfaceAware.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return SurfaceAware.DefaultImpls.getApprovalRisk(this);
    }

    public boolean getBatchable() {
        return SurfaceAware.DefaultImpls.getBatchable(this);
    }

    public String getCapability() {
        return SurfaceAware.DefaultImpls.getCapability(this);
    }

    public boolean getComposite() {
        return SurfaceAware.DefaultImpls.getComposite(this);
    }

    public Concurrency getConcurrency() {
        return SurfaceAware.DefaultImpls.getConcurrency(this);
    }

    public String getDescription() {
        return SurfaceAware.DefaultImpls.getDescription(this);
    }

    public Entry getEntry() {
        return SurfaceAware.DefaultImpls.getEntry(this);
    }

    public GateTarget getGateTarget() {
        return SurfaceAware.DefaultImpls.getGateTarget(this);
    }

    public boolean getLogged() {
        return SurfaceAware.DefaultImpls.getLogged(this);
    }

    public String getName() {
        return SurfaceAware.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return SurfaceAware.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return SurfaceAware.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return SurfaceAware.DefaultImpls.getPromptFile(this);
    }

    public boolean getReportsEffect() {
        return SurfaceAware.DefaultImpls.getReportsEffect(this);
    }

    public boolean getRoutable() {
        return SurfaceAware.DefaultImpls.getRoutable(this);
    }

    public boolean getSandboxCallable() {
        return SurfaceAware.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getShowsScreenAfter() {
        return SurfaceAware.DefaultImpls.getShowsScreenAfter(this);
    }

    public boolean getWideTarget() {
        return SurfaceAware.DefaultImpls.getWideTarget(this);
    }

    public boolean getYieldsToSteer() {
        return SurfaceAware.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return SurfaceAware.DefaultImpls.logTarget(this, o, r, ctx);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return SurfaceAware.DefaultImpls.logTyped(this, o, r);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return SurfaceAware.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return SurfaceAware.DefaultImpls.offered(this, ctx);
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

    public boolean getWithScreens() {
        return withScreens;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        checkSurface(a, ctx);
        final String k = Args.str$default(a, "kind", 0, 0, 6, (Object) null);
        Intrinsics.checkNotNull(k);
        if (!ToolsKt.getBARRIER_KINDS().contains(k)) {
            throw new ArgError("kind", "must be one of " + CollectionsKt.joinToString$default(ToolsKt.getBARRIER_KINDS(), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        Args.str$default(a, "reason", 0, 300, 2, (Object) null);
        return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.HandleObstacle$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return HandleObstacle.execute$lambda$0(k, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$0(String $k, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "kind", $k);
        JsonElementBuildersKt.put($this$ok, "hint", INSTANCE.hint($k));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String hint(String kind) {
        switch (kind.hashCode()) {
            case 103149417:
                if (kind.equals("login")) {
                    return Feedback.INSTANCE.get("barrier.login");
                }
                break;
            case 106852524:
                if (kind.equals("popup")) {
                    return Feedback.INSTANCE.get("barrier.popup");
                }
                break;
            case 552567418:
                if (kind.equals("captcha")) {
                    return Feedback.INSTANCE.get("barrier.captcha");
                }
                break;
            case 1822857745:
                if (kind.equals("access_blocked")) {
                    return Feedback.INSTANCE.get("barrier.access_blocked");
                }
                break;
        }
        return Feedback.INSTANCE.get("barrier.payment");
    }
}
