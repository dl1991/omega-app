package com.mibot.core.general;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.risk.IrrevAction;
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
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.Surface;
import java.util.Iterator;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: RequestConfirmation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/general/RequestConfirmation;", "Lcom/mibot/core/general/SurfaceAware;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "APP_NOTE", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestConfirmation implements SurfaceAware {
    public static final RequestConfirmation INSTANCE = new RequestConfirmation();
    private static final Verb verb = Verb.RequestConfirmation;
    private static final String label = "请你同意";
    private static final Risk risk = Risk.Read;
    private static final String APP_NOTE = "Where the action happens, as on screen now";
    private static final ToolDef def = new ToolDef("request_confirmation", Prompts.INSTANCE.tool("request_confirmation", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("action", ToolDefKt.str("Kind of action that spends the money (order for placing an order or booking).", ToolsKt.getCONFIRM_ACTIONS())), TuplesKt.to("target", ToolDefKt.str$default("Who or where the money goes (shop, seller, service), as shown on screen. At most 200 characters.", (List) null, 2, (Object) null)), TuplesKt.to("content", ToolDefKt.str$default("What is bought: item, spec, quantity. At most 200 characters.", (List) null, 2, (Object) null)), TuplesKt.to("amount", ToolDefKt.str$default("Amount and currency the user will pay, as shown on screen.", (List) null, 2, (Object) null)), TuplesKt.to("app", ToolDefKt.str$default(APP_NOTE, (List) null, 2, (Object) null))}), CollectionsKt.listOf(new String[]{"action", "target", "content", "amount", "app"}));

    /* JADX INFO: renamed from: com.mibot.core.general.RequestConfirmation$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: RequestConfirmation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.general.RequestConfirmation", f = "RequestConfirmation.kt", i = {0, 0}, l = {74}, m = "execute", n = {"ctx", "req"}, s = {"L$0", "L$1"})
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
            return RequestConfirmation.this.execute(null, null, (Continuation) this);
        }
    }

    private RequestConfirmation() {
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

    public boolean getWithScreens() {
        return SurfaceAware.DefaultImpls.getWithScreens(this);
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

    public ToolDef getDef() {
        return def;
    }

    @Override // com.mibot.core.general.SurfaceAware
    public ToolDef def(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ToolDef base = SurfaceAware.DefaultImpls.def(this, ctx);
        List<Surface> surfaces = ScreenContextKt.getFocus(ctx).getSurfaces();
        String how = surfaces.size() == 1 ? ((Surface) CollectionsKt.single(surfaces)).getTargetNote() : CollectionsKt.joinToString$default(surfaces, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.general.RequestConfirmation$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return RequestConfirmation.def$lambda$0((Surface) obj);
            }
        }, 30, (Object) null);
        return new ToolDef(base.getName(), base.getDescription(), MapsKt.plus(base.getProps(), TuplesKt.to("app", ToolDefKt.str$default("Where the action happens, as on screen now: " + how + ".", (List) null, 2, (Object) null))), base.getRequired());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence def$lambda$0(Surface it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "on the " + it.getId() + " screen, " + it.getTargetNote();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0094  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:32:0x0108  */
    /* JADX WARN: Code duplicated, block: B:35:0x0113  */
    /* JADX WARN: Code duplicated, block: B:38:0x0122 A[LOOP:1: B:33:0x010d->B:38:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    /* JADX WARN: Code duplicated, block: B:43:0x012e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0170  */
    /* JADX WARN: Code duplicated, block: B:46:0x0178  */
    /* JADX WARN: Code duplicated, block: B:49:0x0194 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0195  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:68:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Object element$iv;
        IrrevAction kind;
        boolean z;
        CharSequence charSequenceStr$default;
        String p0;
        String strCapField;
        ConfirmationRequest req;
        Object objPeek;
        ConfirmationRequest req2;
        ToolContext ctx2;
        CharSequence $this$any$iv;
        int i;
        boolean z2;
        char element$iv2;
        String p1;
        String strCapField2;
        IrrevAction it;
        String packageName;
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
                checkSurface(a, ctx);
                String strStr$default = Args.str$default(a, "action", 0, 0, 6, (Object) null);
                Intrinsics.checkNotNull(strStr$default);
                String action = StringsKt.trim(strStr$default).toString();
                Iterable $this$firstOrNull$iv = IrrevAction.getEntries();
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (it2.hasNext()) {
                        element$iv = it2.next();
                        it = (IrrevAction) element$iv;
                    } else {
                        element$iv = null;
                    }
                    kind = (IrrevAction) element$iv;
                    if (kind != null) {
                        throw new ArgError("action", "must be one of " + CollectionsKt.joinToString$default(ToolsKt.getCONFIRM_ACTIONS(), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                    }
                    if (kind == IrrevAction.pay) {
                        String strStr$default2 = Args.str$default(a, "target", 0, 10000, 2, (Object) null);
                        Intrinsics.checkNotNull(strStr$default2);
                        String strCapField3 = ToolContextKt.capField(strStr$default2);
                        String strStr$default3 = Args.str$default(a, "content", 0, 10000, 2, (Object) null);
                        Intrinsics.checkNotNull(strStr$default3);
                        String strCapField4 = ToolContextKt.capField(strStr$default3);
                        p1 = Args.str$default(a, "amount", 0, 10000, 2, (Object) null);
                        if (p1 != null) {
                            strCapField2 = ToolContextKt.capField(p1);
                        } else {
                            strCapField2 = null;
                        }
                        String strStr$default4 = Args.str$default(a, "app", 0, 0, 6, (Object) null);
                        Intrinsics.checkNotNull(strStr$default4);
                        ctx.setRefusedPay(new ConfirmationRequest(kind, strCapField3, strCapField4, strCapField2, StringsKt.trim(strStr$default4).toString()));
                        return ToolResultsKt.fail$default("payment_requires_takeover", ToolResultsKt.getHINT_PAYMENT_TAKEOVER(), false, 4, (Object) null);
                    }
                    z = false;
                    charSequenceStr$default = Args.str$default(a, "amount", 0, 0, 6, (Object) null);
                    if (charSequenceStr$default != null) {
                        $this$any$iv = charSequenceStr$default;
                        i = 0;
                        while (true) {
                            if (i < $this$any$iv.length()) {
                                element$iv2 = $this$any$iv.charAt(i);
                                if (Character.isDigit(element$iv2)) {
                                    z2 = true;
                                } else {
                                    i++;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                        if (z2) {
                            z = true;
                        }
                    }
                    if (z) {
                        throw new ArgError("amount", "required: the total the user will pay, as shown on screen. An action that spends no money needs no approval: do it directly");
                    }
                    String strStr$default5 = Args.str$default(a, "app", 0, 0, 6, (Object) null);
                    Intrinsics.checkNotNull(strStr$default5);
                    String strConfirmTarget = ScreenContextKt.confirmTarget(ctx, StringsKt.trim(strStr$default5).toString());
                    String strStr$default6 = Args.str$default(a, "target", 0, 10000, 2, (Object) null);
                    Intrinsics.checkNotNull(strStr$default6);
                    String strCapField5 = ToolContextKt.capField(strStr$default6);
                    String strStr$default7 = Args.str$default(a, "content", 0, 10000, 2, (Object) null);
                    Intrinsics.checkNotNull(strStr$default7);
                    String strCapField6 = ToolContextKt.capField(strStr$default7);
                    p0 = Args.str$default(a, "amount", 0, 10000, 2, (Object) null);
                    if (p0 != null) {
                        strCapField = ToolContextKt.capField(p0);
                    } else {
                        strCapField = null;
                    }
                    req = new ConfirmationRequest(kind, strCapField5, strCapField6, strCapField, strConfirmTarget);
                    ScreenSession session = ScreenContextKt.getSession(ctx);
                    anonymousClass1.L$0 = ctx;
                    anonymousClass1.L$1 = req;
                    anonymousClass1.label = 1;
                    objPeek = session.peek(anonymousClass1);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    req2 = req;
                    ctx2 = ctx;
                    break;
                } while (!Intrinsics.areEqual(it.name(), action));
                kind = (IrrevAction) element$iv;
                if (kind != null) {
                    throw new ArgError("action", "must be one of " + CollectionsKt.joinToString$default(ToolsKt.getCONFIRM_ACTIONS(), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                }
                if (kind == IrrevAction.pay) {
                    String strStr$default8 = Args.str$default(a, "target", 0, 10000, 2, (Object) null);
                    Intrinsics.checkNotNull(strStr$default8);
                    String strCapField7 = ToolContextKt.capField(strStr$default8);
                    String strStr$default9 = Args.str$default(a, "content", 0, 10000, 2, (Object) null);
                    Intrinsics.checkNotNull(strStr$default9);
                    String strCapField8 = ToolContextKt.capField(strStr$default9);
                    p1 = Args.str$default(a, "amount", 0, 10000, 2, (Object) null);
                    if (p1 != null) {
                        strCapField2 = ToolContextKt.capField(p1);
                    } else {
                        strCapField2 = null;
                    }
                    String strStr$default10 = Args.str$default(a, "app", 0, 0, 6, (Object) null);
                    Intrinsics.checkNotNull(strStr$default10);
                    ctx.setRefusedPay(new ConfirmationRequest(kind, strCapField7, strCapField8, strCapField2, StringsKt.trim(strStr$default10).toString()));
                    return ToolResultsKt.fail$default("payment_requires_takeover", ToolResultsKt.getHINT_PAYMENT_TAKEOVER(), false, 4, (Object) null);
                }
                z = false;
                charSequenceStr$default = Args.str$default(a, "amount", 0, 0, 6, (Object) null);
                if (charSequenceStr$default != null) {
                    $this$any$iv = charSequenceStr$default;
                    i = 0;
                    while (true) {
                        if (i < $this$any$iv.length()) {
                            element$iv2 = $this$any$iv.charAt(i);
                            if (Character.isDigit(element$iv2)) {
                                z2 = true;
                            } else {
                                i++;
                            }
                        } else {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        z = true;
                    }
                }
                if (z) {
                    throw new ArgError("amount", "required: the total the user will pay, as shown on screen. An action that spends no money needs no approval: do it directly");
                }
                String strStr$default11 = Args.str$default(a, "app", 0, 0, 6, (Object) null);
                Intrinsics.checkNotNull(strStr$default11);
                String strConfirmTarget2 = ScreenContextKt.confirmTarget(ctx, StringsKt.trim(strStr$default11).toString());
                String strStr$default12 = Args.str$default(a, "target", 0, 10000, 2, (Object) null);
                Intrinsics.checkNotNull(strStr$default12);
                String strCapField9 = ToolContextKt.capField(strStr$default12);
                String strStr$default13 = Args.str$default(a, "content", 0, 10000, 2, (Object) null);
                Intrinsics.checkNotNull(strStr$default13);
                String strCapField10 = ToolContextKt.capField(strStr$default13);
                p0 = Args.str$default(a, "amount", 0, 10000, 2, (Object) null);
                if (p0 != null) {
                    strCapField = ToolContextKt.capField(p0);
                } else {
                    strCapField = null;
                }
                req = new ConfirmationRequest(kind, strCapField9, strCapField10, strCapField, strConfirmTarget2);
                ScreenSession session2 = ScreenContextKt.getSession(ctx);
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = req;
                anonymousClass1.label = 1;
                objPeek = session2.peek(anonymousClass1);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                req2 = req;
                ctx2 = ctx;
                break;
                break;
            case 1:
                req2 = (ConfirmationRequest) anonymousClass1.L$1;
                ctx2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objPeek = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        if (screenSnapshot == null || (packageName = screenSnapshot.getPackageName()) == null) {
            ScreenSnapshot lastSnapshot = ScreenContextKt.getLastSnapshot(ctx2);
            packageName = lastSnapshot != null ? lastSnapshot.getPackageName() : null;
        }
        String fg = packageName;
        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.RequestConfirmation$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return RequestConfirmation.execute$lambda$4((JsonObjectBuilder) obj);
            }
        }), (byte[]) null, (Boolean) null, new Outcome.Confirm(req2, fg), (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4086, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$4(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "asked", true);
        return Unit.INSTANCE;
    }
}
