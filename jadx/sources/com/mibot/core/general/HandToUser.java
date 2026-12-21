package com.mibot.core.general;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolContextKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: OutcomeTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/general/HandToUser;", "Lcom/mibot/core/general/SurfaceAware;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "withScreens", "", "getWithScreens", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HandToUser implements SurfaceAware {
    public static final HandToUser INSTANCE = new HandToUser();
    private static final Verb verb = Verb.HandToUser;
    private static final String label = "请你接手";
    private static final Risk risk = Risk.Write;
    private static final boolean withScreens = true;
    private static final ToolDef def = new ToolDef("hand_to_user", Prompts.INSTANCE.tool("hand_to_user", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("reason", ToolDefKt.str("Why the user is needed.", ToolsKt.getTAKEOVER_REASONS())), TuplesKt.to("message", ToolDefKt.str$default("Tell the user what to do and where the task stopped. For payment: the item, spec, quantity, the amount shown on screen and the address.", (List) null, 2, (Object) null)), TuplesKt.to("item", ToolDefKt.str$default("For payment: the item, spec and quantity, as shown on screen.", (List) null, 2, (Object) null)), TuplesKt.to("amount", ToolDefKt.str$default("For payment: the amount the user will pay, with currency, as shown on screen.", (List) null, 2, (Object) null)), TuplesKt.to("address", ToolDefKt.str$default("For payment: the delivery address shown on screen, if any.", (List) null, 2, (Object) null))}), CollectionsKt.listOf(new String[]{"reason", "message"}));

    private HandToUser() {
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
        String item;
        String amount;
        checkSurface(a, ctx);
        String raw = Args.str$default(a, "reason", 0, 0, 6, (Object) null);
        Intrinsics.checkNotNull(raw);
        String r = (String) ToolsKt.getTAKEOVER_REASON_ALIASES().get(raw);
        if (r == null) {
            r = raw;
        }
        if (!ToolsKt.getTAKEOVER_REASONS().contains(r)) {
            throw new ArgError("reason", "must be one of " + CollectionsKt.joinToString$default(ToolsKt.getTAKEOVER_REASONS(), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        String m = Args.str$default(a, "message", 0, 1000, 2, (Object) null);
        Intrinsics.checkNotNull(m);
        ConfirmationRequest refusedPay = ctx.getRefusedPay();
        if (!Intrinsics.areEqual(r, "payment")) {
            refusedPay = null;
        }
        ConfirmationRequest declared = refusedPay;
        if (declared != null) {
            ctx.setRefusedPay((ConfirmationRequest) null);
        }
        String p0 = Args.str$default(a, "item", 0, 10000, 2, (Object) null);
        if (p0 != null && (p0 = ToolContextKt.capField(p0)) != null) {
            item = p0;
        } else if (declared != null) {
            String p1 = declared.getContent();
            item = p1;
        } else {
            item = null;
        }
        String p2 = Args.str$default(a, "amount", 0, 10000, 2, (Object) null);
        if (p2 != null && (p0 = ToolContextKt.capField(p2)) != null) {
            amount = p0;
        } else if (declared != null) {
            String p3 = declared.getAmount();
            amount = p3;
        } else {
            amount = null;
        }
        String p4 = Args.str$default(a, "address", 0, 10000, 2, (Object) null);
        String address = p4 != null ? ToolContextKt.capField(p4) : null;
        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.HandToUser$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return HandToUser.execute$lambda$3((JsonObjectBuilder) obj);
            }
        }), (byte[]) null, (Boolean) null, new Outcome.Takeover(r, m, item, amount, address), (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4086, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "handedOver", true);
        return Unit.INSTANCE;
    }
}
