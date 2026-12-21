package com.mibot.core.cap.phone;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.LinkPolicy;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenPort;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: AppTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\"\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J&\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lcom/mibot/core/cap/phone/ShareText;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "showsScreenAfter", "", "getShowsScreenAfter", "()Z", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "observations", "", "Lcom/mibot/core/observation/Observation;", "log", "Lcom/mibot/core/tool/EvidenceLog;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class ShareText implements PhoneTool {
    private static final ToolDef def;
    public static final ShareText INSTANCE = new ShareText();
    private static final Verb verb = Verb.ShareText;
    private static final String label = "分享文字到 App";
    private static final Risk risk = Risk.Write;
    private static final boolean showsScreenAfter = true;
    private static final boolean logged = true;

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.ShareText$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.ShareText", f = "AppTools.kt", i = {0, 0}, l = {213, 218}, m = "execute", n = {"ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareText.this.execute(null, null, (Continuation) this);
        }
    }

    private ShareText() {
    }

    public String aimAt(JsonObject o) {
        return PhoneTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return PhoneTool.DefaultImpls.approvalRisk(this, args);
    }

    public boolean available(ToolContext ctx) {
        return PhoneTool.DefaultImpls.available(this, ctx);
    }

    public ToolDef def(ToolContext ctx) {
        return PhoneTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return PhoneTool.DefaultImpls.getApprovalRisk(this);
    }

    public boolean getBatchable() {
        return PhoneTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.mibot.core.cap.phone.PhoneTool
    public String getCapability() {
        return PhoneTool.DefaultImpls.getCapability(this);
    }

    public boolean getComposite() {
        return PhoneTool.DefaultImpls.getComposite(this);
    }

    public Concurrency getConcurrency() {
        return PhoneTool.DefaultImpls.getConcurrency(this);
    }

    public String getDescription() {
        return PhoneTool.DefaultImpls.getDescription(this);
    }

    public Entry getEntry() {
        return PhoneTool.DefaultImpls.getEntry(this);
    }

    public GateTarget getGateTarget() {
        return PhoneTool.DefaultImpls.getGateTarget(this);
    }

    public String getName() {
        return PhoneTool.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return PhoneTool.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return PhoneTool.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return PhoneTool.DefaultImpls.getPromptFile(this);
    }

    public boolean getReportsEffect() {
        return PhoneTool.DefaultImpls.getReportsEffect(this);
    }

    public boolean getRoutable() {
        return PhoneTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.mibot.core.cap.phone.PhoneTool
    public boolean getSandboxCallable() {
        return PhoneTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getWideTarget() {
        return PhoneTool.DefaultImpls.getWideTarget(this);
    }

    public boolean getWithScreens() {
        return PhoneTool.DefaultImpls.getWithScreens(this);
    }

    public boolean getYieldsToSteer() {
        return PhoneTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return PhoneTool.DefaultImpls.logTyped(this, o, r);
    }

    public boolean offered(ToolContext ctx) {
        return PhoneTool.DefaultImpls.offered(this, ctx);
    }

    static {
        String olVar = Prompts.INSTANCE.tool("phone_share_text", new Pair[0]);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "string");
        JsonElementBuildersKt.put(builder$iv, "description", "The text to share, 1-10000 characters.");
        JsonElementBuildersKt.put(builder$iv, "minLength", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxLength", (Number) 10000);
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("phone_share_text", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("package", ToolDefKt.str$default("Exact package name of the app to share the text to, e.g. com.example.app.", (List) null, 2, (Object) null)), TuplesKt.to("text", builder$iv.build()), TuplesKt.to("reason", ToolDefKt.str$default("Optional: why you share it, e.g. the message the user asked to send to a contact.", (List) null, 2, (Object) null))}), CollectionsKt.listOf(new String[]{"package", "text"}));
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

    public boolean getShowsScreenAfter() {
        return showsScreenAfter;
    }

    public boolean getLogged() {
        return logged;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        ToolContext ctx;
        String p;
        Object objShareText;
        ToolContext ctx2;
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
                ctx = toolContext;
                String strStr$default = Args.str$default(a, "package", 0, 0, 6, (Object) null);
                Intrinsics.checkNotNull(strStr$default);
                p = strStr$default;
                if (!LinkPolicy.INSTANCE.getPACKAGE().matches(p)) {
                    throw new ArgError("package", "must be an Android package name");
                }
                String text = Args.str$default(a, "text", 0, 10000, 2, (Object) null);
                Intrinsics.checkNotNull(text);
                ctx.setRefusedPay((ConfirmationRequest) null);
                ScreenPort screen = PhoneCapabilityKt.getPhone(ctx).getScreen();
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = p;
                anonymousClass1.L$2 = ctx;
                anonymousClass1.label = 1;
                objShareText = screen.shareText(p, text, anonymousClass1);
                if (objShareText == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                break;
                break;
            case RunRecordExport.FORMAT /* 1 */:
                ctx = (ToolContext) anonymousClass1.L$2;
                String p2 = (String) anonymousClass1.L$1;
                ctx2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                p = p2;
                objShareText = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ToolExecution r = ScreenContextKt.action(ctx, (ActionResult) objShareText);
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
            return r;
        }
        ctx2.setAppOpened(true);
        if (r.getContent().get("chooser") == null) {
            r = AppToolsKt.withHint(r, Feedback.INSTANCE.get("share.opened"));
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
        Object objUnreadable = AppToolsKt.unreadable(ctx2, p, r, anonymousClass1);
        if (objUnreadable == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objUnreadable;
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, "package");
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        Observation observation;
        String it;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(true))) {
            return CollectionsKt.emptyList();
        }
        String p = EvidenceLogKt.argStr(o, "package");
        if (p != null) {
            ObsKind obsKind = ObsKind.Fact;
            String name = INSTANCE.getName();
            String it2 = (String) log.getAppLabels().get(p);
            if (it2 == null || (it = "(App 名字「" + it2 + "」)") == null) {
                it = "";
            }
            observation = new Observation(obsKind, name + " 打开了 " + p + " 的分享页(还没发出)" + it, PhoneGroupKt.PHONE, (Place) null, (String) null, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4088, (DefaultConstructorMarker) null);
        } else {
            observation = null;
        }
        return CollectionsKt.listOfNotNull(observation);
    }
}
