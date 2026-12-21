package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.SystemAction;
import com.mibot.core.uistate.SystemActionResult;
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
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SystemActionTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\"\u0010#\u001a\u0004\u0018\u00010\t2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0016J\u0012\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010$\u001a\u00020%H\u0002J&\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lcom/mibot/core/cap/phone/SetTimer;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "entry", "Lcom/mibot/core/tool/Entry;", "getEntry", "()Lcom/mibot/core/tool/Entry;", "logged", "", "getLogged", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "seconds", "observations", "", "Lcom/mibot/core/observation/Observation;", "log", "Lcom/mibot/core/tool/EvidenceLog;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class SetTimer implements PhoneTool {
    public static final SetTimer INSTANCE = new SetTimer();
    private static final Verb verb = Verb.SetTimer;
    private static final String label = "设计时器";
    private static final Risk risk = Risk.Write;
    private static final Entry entry = Entry.Alone;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("phone_set_timer", Prompts.INSTANCE.tool("phone_set_timer", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("seconds", ToolDefKt.int("Length of the timer in seconds, 1-86400.", 1, 86400)), TuplesKt.to("label", ToolDefKt.str$default("Optional label shown with the timer.", (List) null, 2, (Object) null))}), CollectionsKt.listOf("seconds"));

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.SetTimer$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemActionTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.SetTimer", f = "SystemActionTools.kt", i = {0, 0, 0}, l = {121}, m = "execute", n = {"ctx", "label", "seconds"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return SetTimer.this.execute(null, null, (Continuation) this);
        }
    }

    private SetTimer() {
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

    public boolean getShowsScreenAfter() {
        return PhoneTool.DefaultImpls.getShowsScreenAfter(this);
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

    public Verb getVerb() {
        return verb;
    }

    public String getLabel() {
        return label;
    }

    public Risk getRisk() {
        return risk;
    }

    public Entry getEntry() {
        return entry;
    }

    public boolean getLogged() {
        return logged;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objSystemAction;
        ToolContext ctx2;
        final String label2;
        final int seconds;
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
                Integer numInt = a.int("seconds", 1, 86400);
                Intrinsics.checkNotNull(numInt);
                int seconds2 = numInt.intValue();
                String label3 = Args.str$default(a, "label", 0, 100, 2, (Object) null);
                ScreenPort screen = PhoneCapabilityKt.getPhone(ctx).getScreen();
                SystemAction setTimer = new SystemAction.SetTimer(seconds2, label3);
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = label3;
                anonymousClass1.I$0 = seconds2;
                anonymousClass1.label = 1;
                objSystemAction = screen.systemAction(setTimer, anonymousClass1);
                if (objSystemAction == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                label2 = label3;
                seconds = seconds2;
                break;
                break;
            case RunRecordExport.FORMAT /* 1 */:
                seconds = anonymousClass1.I$0;
                label2 = (String) anonymousClass1.L$1;
                ctx2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objSystemAction = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final SystemActionResult res = (SystemActionResult) objSystemAction;
        return SystemActionToolsKt.systemResult(ctx2, res, new Function1() { // from class: com.mibot.core.cap.phone.SetTimer$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return SetTimer.execute$lambda$2(res, seconds, label2, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$2(SystemActionResult $res, int $seconds, String $label, JsonObjectBuilder $this$systemResult) {
        Intrinsics.checkNotNullParameter($this$systemResult, "$this$systemResult");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "seconds", Integer.valueOf($seconds));
        if ($label != null) {
            JsonElementBuildersKt.put(builder$iv, "label", $label);
        }
        Unit unit = Unit.INSTANCE;
        $this$systemResult.put("requested", builder$iv.build());
        SystemActionToolsKt.hint($this$systemResult, null, $res, true);
        return Unit.INSTANCE;
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return seconds(o);
    }

    private final String seconds(JsonObject o) {
        String it;
        Object obj = o.get("seconds");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (it = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return null;
        }
        return it + " s";
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(true))) {
            return CollectionsKt.emptyList();
        }
        Object obj = r.getContent().get("handledBy");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String by = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        return CollectionsKt.listOf(new Observation(ObsKind.Fact, getName() + " 把 " + seconds(o) + " 的计时器交给了 " + (by == null ? "时钟 App" : by), PhoneGroupKt.PHONE, (Place) null, (String) null, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4088, (DefaultConstructorMarker) null));
    }
}
