package com.mibot.core.cap.phone;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.gate.IrreversibleDetector;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RemoteTaskService;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.LinkPolicy;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSnapshot;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: OpenLink.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010!J\"\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/mibot/core/cap/phone/OpenLink;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "showsScreenAfter", "getShowsScreenAfter", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class OpenLink implements PhoneTool {
    public static final OpenLink INSTANCE = new OpenLink();
    private static final Verb verb = Verb.OpenLink;
    private static final boolean batchable = true;
    private static final boolean routable = true;
    private static final Risk risk = Risk.Write;
    private static final boolean showsScreenAfter = true;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("phone_open_link", Prompts.INSTANCE.tool("phone_open_link", new Pair[]{TuplesKt.to("settings_actions", CollectionsKt.joinToString$default(LinkPolicy.INSTANCE.getSETTINGS_ACTIONS(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)), TuplesKt.to("app_details", "android.settings.APPLICATION_DETAILS_SETTINGS")}), MapsKt.mapOf(new Pair[]{TuplesKt.to("uri", ToolDefKt.str$default("The link to open, e.g. a link from the reference notes, or package:<name> for app details.", (List) null, 2, (Object) null)), TuplesKt.to("action", ToolDefKt.str$default("An Android settings action from the list above.", (List) null, 2, (Object) null)), TuplesKt.to("package", ToolDefKt.str$default("Exact package name of the app that should open the link; required for http(s) links.", (List) null, 2, (Object) null))}), (List) null, 8, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.OpenLink$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenLink.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.OpenLink", f = "OpenLink.kt", i = {0, RunRecordExport.FORMAT}, l = {53, 56}, m = "execute", n = {"ctx", "r"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenLink.this.execute(null, null, (Continuation) this);
        }
    }

    private OpenLink() {
    }

    public String aimAt(JsonObject o) {
        return PhoneTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return PhoneTool.DefaultImpls.approvalRisk(this, args);
    }

    public ToolDef def(ToolContext ctx) {
        return PhoneTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return PhoneTool.DefaultImpls.getApprovalRisk(this);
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

    public String getLabel() {
        return PhoneTool.DefaultImpls.getLabel(this);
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

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return PhoneTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return PhoneTool.DefaultImpls.offered(this, ctx);
    }

    public Verb getVerb() {
        return verb;
    }

    public boolean getBatchable() {
        return batchable;
    }

    public boolean getRoutable() {
        return routable;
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

    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return PhoneCapabilityKt.getPhone(ctx).getDeepLinks();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:44:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x012f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0135  */
    /* JADX WARN: Code duplicated, block: B:49:0x013e  */
    /* JADX WARN: Code duplicated, block: B:52:0x014d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0150  */
    /* JADX WARN: Code duplicated, block: B:55:0x0153  */
    /* JADX WARN: Code duplicated, block: B:59:0x0175  */
    /* JADX WARN: Code duplicated, block: B:61:0x0188  */
    /* JADX WARN: Code duplicated, block: B:62:0x018a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x016f A[SYNTHETIC] */
    public Object execute(Args a, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        ToolContext ctx;
        boolean z;
        Object objOpenLink;
        ToolContext ctx2;
        ToolExecution r;
        Object objPeek;
        ToolExecution r2;
        ScreenSnapshot s;
        String pay;
        Object obj;
        JsonPrimitive jsonPrimitive;
        List hints;
        LinkedHashMap result$iv;
        Map $this$execute_u24lambda_u243;
        JsonPrimitive JsonPrimitive;
        String p0;
        boolean z2;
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
                String strStr$default = Args.str$default(a, "uri", 0, RemoteTaskService.MAX_ANSWER, 2, (Object) null);
                String uri = strStr$default != null ? StringsKt.trim(strStr$default).toString() : null;
                String strStr$default2 = Args.str$default(a, "action", 0, 0, 6, (Object) null);
                String action = strStr$default2 != null ? StringsKt.trim(strStr$default2).toString() : null;
                String strStr$default3 = Args.str$default(a, "package", 0, 0, 6, (Object) null);
                String pkg = strStr$default3 != null ? StringsKt.trim(strStr$default3).toString() : null;
                String it = LinkPolicy.INSTANCE.check(action, uri, pkg);
                if (it != null) {
                    return ToolResultsKt.fail$default("invalid_link", it, false, 4, (Object) null);
                }
                if (action == null && !CollectionsKt.contains(ctx.getAllowedLinks(), TuplesKt.to(uri, pkg))) {
                    return ToolResultsKt.fail$default("invalid_link", Feedback.INSTANCE.get("link_not_listed"), false, 4, (Object) null);
                }
                z = false;
                ctx.setRefusedPay((ConfirmationRequest) null);
                ScreenPort screen = PhoneCapabilityKt.getPhone(ctx).getScreen();
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.label = 1;
                objOpenLink = screen.openLink(action, uri, pkg, anonymousClass1);
                if (objOpenLink == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                r = ScreenContextKt.action(ctx, (ActionResult) objOpenLink);
                if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    return r;
                }
                ctx2.setAppOpened(true);
                ScreenSession session = ScreenContextKt.getSession(ctx2);
                anonymousClass1.L$0 = r;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                objPeek = session.peek(anonymousClass1);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r2 = r;
                s = (ScreenSnapshot) objPeek;
                if (s != null) {
                    pay = IrreversibleDetector.INSTANCE.paymentPage(s);
                } else {
                    pay = null;
                }
                obj = r2.getContent().get("hint");
                if (obj instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj;
                } else {
                    jsonPrimitive = null;
                }
                hints = CollectionsKt.listOfNotNull(jsonPrimitive != null ? jsonPrimitive.getContent() : null);
                Map $this$filterKeys$iv = r2.getContent();
                result$iv = new LinkedHashMap();
                for (Map.Entry entry$iv : $this$filterKeys$iv.entrySet()) {
                    if (Intrinsics.areEqual((String) entry$iv.getKey(), "hint")) {
                        z2 = z;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                    }
                }
                LinkedHashMap linkedHashMap = result$iv;
                $this$execute_u24lambda_u243 = MapsKt.createMapBuilder();
                if (s != null || (p0 = s.getPackageName()) == null || (JsonPrimitive = JsonElementKt.JsonPrimitive(p0)) == null) {
                    JsonPrimitive = JsonNull.INSTANCE;
                }
                $this$execute_u24lambda_u243.put("currentApp", JsonPrimitive);
                if (pay != null) {
                    $this$execute_u24lambda_u243.put("paymentPage", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
                }
                if (!hints.isEmpty()) {
                    $this$execute_u24lambda_u243.put("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(hints, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
                }
                return new ToolExecution(new JsonObject(MapsKt.plus(linkedHashMap, MapsKt.build($this$execute_u24lambda_u243))), (byte[]) null, r2.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            case RunRecordExport.FORMAT /* 1 */:
                ctx = (ToolContext) anonymousClass1.L$1;
                ctx2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objOpenLink = $result;
                z = false;
                r = ScreenContextKt.action(ctx, (ActionResult) objOpenLink);
                if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    return r;
                }
                ctx2.setAppOpened(true);
                ScreenSession session2 = ScreenContextKt.getSession(ctx2);
                anonymousClass1.L$0 = r;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                objPeek = session2.peek(anonymousClass1);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r2 = r;
                s = (ScreenSnapshot) objPeek;
                if (s != null) {
                    pay = IrreversibleDetector.INSTANCE.paymentPage(s);
                } else {
                    pay = null;
                }
                obj = r2.getContent().get("hint");
                if (obj instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj;
                } else {
                    jsonPrimitive = null;
                }
                hints = CollectionsKt.listOfNotNull(jsonPrimitive != null ? jsonPrimitive.getContent() : null);
                Map $this$filterKeys$iv2 = r2.getContent();
                result$iv = new LinkedHashMap();
                while (r8.hasNext()) {
                    if (Intrinsics.areEqual((String) entry$iv.getKey(), "hint")) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = result$iv;
                $this$execute_u24lambda_u243 = MapsKt.createMapBuilder();
                if (s != null) {
                    JsonPrimitive = JsonNull.INSTANCE;
                } else {
                    JsonPrimitive = JsonNull.INSTANCE;
                }
                $this$execute_u24lambda_u243.put("currentApp", JsonPrimitive);
                if (pay != null) {
                    $this$execute_u24lambda_u243.put("paymentPage", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
                }
                if (!hints.isEmpty()) {
                    $this$execute_u24lambda_u243.put("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(hints, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
                }
                return new ToolExecution(new JsonObject(MapsKt.plus(linkedHashMap2, MapsKt.build($this$execute_u24lambda_u243))), (byte[]) null, r2.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            case 2:
                r2 = (ToolExecution) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objPeek = $result;
                z = false;
                s = (ScreenSnapshot) objPeek;
                if (s != null) {
                    pay = IrreversibleDetector.INSTANCE.paymentPage(s);
                } else {
                    pay = null;
                }
                obj = r2.getContent().get("hint");
                if (obj instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj;
                } else {
                    jsonPrimitive = null;
                }
                hints = CollectionsKt.listOfNotNull(jsonPrimitive != null ? jsonPrimitive.getContent() : null);
                Map $this$filterKeys$iv3 = r2.getContent();
                result$iv = new LinkedHashMap();
                while (r8.hasNext()) {
                    if (Intrinsics.areEqual((String) entry$iv.getKey(), "hint")) {
                        z2 = true;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                    }
                }
                LinkedHashMap linkedHashMap3 = result$iv;
                $this$execute_u24lambda_u243 = MapsKt.createMapBuilder();
                if (s != null) {
                    JsonPrimitive = JsonNull.INSTANCE;
                } else {
                    JsonPrimitive = JsonNull.INSTANCE;
                }
                $this$execute_u24lambda_u243.put("currentApp", JsonPrimitive);
                if (pay != null) {
                    $this$execute_u24lambda_u243.put("paymentPage", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
                }
                if (!hints.isEmpty()) {
                    $this$execute_u24lambda_u243.put("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(hints, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
                }
                return new ToolExecution(new JsonObject(MapsKt.plus(linkedHashMap3, MapsKt.build($this$execute_u24lambda_u243))), (byte[]) null, r2.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String strArgStr = EvidenceLogKt.argStr(o, "action");
        return strArgStr == null ? EvidenceLogKt.argStr(o, "uri") : strArgStr;
    }
}
