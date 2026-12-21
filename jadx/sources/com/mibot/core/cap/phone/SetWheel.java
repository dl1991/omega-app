package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.EvidenceLogKt;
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
import com.mibot.core.uistate.WheelOutcome;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: SetWheel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\rH\u0002J\"\u0010)\u001a\u0004\u0018\u00010\r2\u0006\u0010&\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/mibot/core/cap/phone/SetWheel;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "o", "Lcom/mibot/core/uistate/WheelOutcome;", "value", "logTarget", "Lkotlinx/serialization/json/JsonObject;", "r", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class SetWheel implements PhoneTool {
    public static final SetWheel INSTANCE = new SetWheel();
    private static final Verb verb = Verb.SetWheel;
    private static final boolean batchable = true;
    private static final String label = "拨滚轮";
    private static final Risk risk = Risk.Write;
    private static final boolean showsScreenAfter = true;
    private static final boolean reportsEffect = true;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("phone_set_wheel", Prompts.INSTANCE.tool("phone_set_wheel", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("ref", ToolDefKt.str$default("Element ref such as @e3 from the latest read of this screen; must be paired with its snapshotId. The wheel itself, or the item it currently shows.", (List) null, 2, (Object) null)), TuplesKt.to("snapshotId", ToolDefKt.str$default("snapshotId of the screen read that produced the ref. A mismatch returns ref_expired.", (List) null, 2, (Object) null)), TuplesKt.to("value", ToolDefKt.str$default("The value the wheel should show, as written on it, e.g. 9, 40, 2026, PM, Beijing.", (List) null, 2, (Object) null))}), CollectionsKt.listOf(new String[]{"ref", "snapshotId", "value"}));

    private SetWheel() {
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

    public String getLabel() {
        return label;
    }

    public Risk getRisk() {
        return risk;
    }

    public boolean getShowsScreenAfter() {
        return showsScreenAfter;
    }

    public boolean getReportsEffect() {
        return reportsEffect;
    }

    public boolean getLogged() {
        return logged;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        Pair ref = Args.ref$default(a, false, 1, (Object) null);
        if (ref == null) {
            throw new ArgError("ref", "required");
        }
        String strStr$default = Args.str$default(a, "value", 0, 60, 2, (Object) null);
        Intrinsics.checkNotNull(strStr$default);
        String value = StringsKt.trim(strStr$default).toString();
        return ScreenContextKt.withPortRef(ctx, ref, new AnonymousClass2(ctx, value, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.SetWheel$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: SetWheel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "r", "Lkotlin/Pair;", ""}, k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.SetWheel$execute$2", f = "SetWheel.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ String $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ToolContext toolContext, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
            this.$value = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$ctx, this.$value, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(Pair<String, String> pair, Continuation<? super ToolExecution> continuation) {
            return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Pair r = (Pair) this.L$0;
                    ScreenPort screen = ScreenContextKt.getScreen(this.$ctx);
                    Intrinsics.checkNotNull(r);
                    this.label = 1;
                    Object wheel = screen.setWheel((String) r.getFirst(), (String) r.getSecond(), this.$value, (Continuation) this);
                    if (wheel == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = wheel;
                    break;
                case RunRecordExport.FORMAT /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            WheelOutcome o = (WheelOutcome) $result;
            if (!Intrinsics.areEqual(o.getError(), "ref_expired") && !Intrinsics.areEqual(o.getError(), "no_app_open")) {
                return SetWheel.INSTANCE.result(o, this.$value);
            }
            return ScreenContextKt.action(this.$ctx, new ActionResult.Failed(o.getError(), (String) null, 2, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ToolExecution result(WheelOutcome o, String value) {
        String it;
        String code;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", Boolean.valueOf(o.getReached()));
        if (!o.getReached()) {
            String error = o.getError();
            if (error != null) {
                switch (error) {
                    case "at_end":
                        code = "wheel_at_end";
                        break;
                    case "not_moving":
                        code = "wheel_not_moving";
                        break;
                    case "not_a_wheel":
                        code = "not_a_wheel";
                        break;
                    case "unknown_value":
                        code = "wheel_unreadable";
                        break;
                    default:
                        code = "wheel_not_reached";
                        break;
                }
            } else {
                code = "wheel_not_reached";
            }
            JsonElementBuildersKt.put(builder$iv, "error", code);
            JsonElementBuildersKt.put(builder$iv, "message", CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), code), o.getHint()}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        JsonElementBuildersKt.put(builder$iv, "target", value);
        String it2 = o.getValue();
        if (it2 != null) {
            JsonElementBuildersKt.put(builder$iv, "value", it2);
        }
        String it3 = o.getFrom();
        if (it3 != null) {
            JsonElementBuildersKt.put(builder$iv, "from", it3);
        }
        JsonElementBuildersKt.put(builder$iv, "attempts", Integer.valueOf(o.getAttempts()));
        JsonElementBuildersKt.put(builder$iv, "method", o.getMethod());
        if (o.getReached() && (it = o.getHint()) != null) {
            JsonElementBuildersKt.put(builder$iv, "hint", it);
        }
        JsonObject body = builder$iv.build();
        return new ToolExecution(body, (byte[]) null, Boolean.valueOf(o.getAttempts() > 0 && !Intrinsics.areEqual(o.getValue(), o.getFrom())), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, "value");
    }
}
