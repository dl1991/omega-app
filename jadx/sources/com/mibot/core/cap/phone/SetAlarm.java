package com.mibot.core.cap.phone;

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
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.SystemAction;
import com.mibot.core.uistate.SystemActionResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SystemActionTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\"\u0010#\u001a\u0004\u0018\u00010\t2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0016J\u0012\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010&\u001a\u00020\u001dH\u0002J&\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lcom/mibot/core/cap/phone/SetAlarm;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "entry", "Lcom/mibot/core/tool/Entry;", "getEntry", "()Lcom/mibot/core/tool/Entry;", "logged", "", "getLogged", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "time", "observations", "", "Lcom/mibot/core/observation/Observation;", "log", "Lcom/mibot/core/tool/EvidenceLog;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class SetAlarm implements PhoneTool {
    public static final SetAlarm INSTANCE = new SetAlarm();
    private static final Verb verb = Verb.SetAlarm;
    private static final String label = "设闹钟";
    private static final Risk risk = Risk.Write;
    private static final Entry entry = Entry.Alone;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("phone_set_alarm", Prompts.INSTANCE.tool("phone_set_alarm", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("hour", ToolDefKt.int("Hour of day, 0-23 (24-hour clock).", 0, 23)), TuplesKt.to("minute", ToolDefKt.int("Minute, 0-59.", 0, 59)), TuplesKt.to("label", ToolDefKt.str$default("Optional label shown with the alarm.", (List) null, 2, (Object) null)), TuplesKt.to("days", ToolDefKt.strArray("Optional repeat days: MON, TUE, WED, THU, FRI, SAT, SUN. Omit for a one-time alarm.", 7)), TuplesKt.to("vibrate", ToolDefKt.bool("Optional: vibrate when it rings."))}), CollectionsKt.listOf(new String[]{"hour", "minute"}));

    /* JADX INFO: compiled from: SystemActionTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AlarmCheck.Status.values().length];
            try {
                iArr[AlarmCheck.Status.VERIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AlarmCheck.Status.EARLIER_FIRST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AlarmCheck.Status.NOT_SEEN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[AlarmCheck.Status.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.SetAlarm$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemActionTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.SetAlarm", f = "SystemActionTools.kt", i = {0, 0, 0, 0, 0}, l = {74}, m = "execute", n = {"ctx", "days", "label", "hour", "minute"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return SetAlarm.this.execute(null, null, (Continuation) this);
        }
    }

    private SetAlarm() {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:32:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        ToolContext ctx;
        int hour;
        List days;
        String label2;
        Object objSystemAction;
        int minute;
        List days2;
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
                Integer numInt = a.int("hour", 0, 23);
                Intrinsics.checkNotNull(numInt);
                hour = numInt.intValue();
                Integer numInt2 = a.int("minute", 0, 59);
                Intrinsics.checkNotNull(numInt2);
                int minute2 = numInt2.intValue();
                Iterable iterableStrList$default = Args.strList$default(a, "days", 1, 7, 0, 8, (Object) null);
                if (iterableStrList$default != null) {
                    Iterable $this$map$iv = iterableStrList$default;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        String d = (String) item$iv$iv;
                        List list = SystemActionToolsKt.WEEKDAYS;
                        String upperCase = StringsKt.trim(d).toString().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        Integer numBoxInt = Boxing.boxInt(list.indexOf(StringsKt.take(upperCase, 3)));
                        int it = numBoxInt.intValue();
                        if ((it >= 0 ? 1 : 0) == 0) {
                            numBoxInt = null;
                        }
                        if (numBoxInt == null) {
                            throw new ArgError("days", "items must be MON, TUE, WED, THU, FRI, SAT or SUN");
                        }
                        destination$iv$iv.add(Boxing.boxInt(numBoxInt.intValue() + 1));
                    }
                    List listDistinct = CollectionsKt.distinct((List) destination$iv$iv);
                    if (listDistinct != null) {
                        days = CollectionsKt.sorted(listDistinct);
                    } else {
                        days = null;
                    }
                } else {
                    days = null;
                }
                if (days == null) {
                    days = CollectionsKt.emptyList();
                }
                label2 = Args.str$default(a, "label", 0, 100, 2, (Object) null);
                Boolean vibrate = ((JsonElement) a.getO().get("vibrate")) != null ? Boxing.boxBoolean(a.bool("vibrate", false)) : null;
                ScreenPort screen = PhoneCapabilityKt.getPhone(ctx).getScreen();
                SystemAction setAlarm = new SystemAction.SetAlarm(hour, minute2, label2, days, vibrate);
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = days;
                anonymousClass1.L$2 = label2;
                anonymousClass1.I$0 = hour;
                anonymousClass1.I$1 = minute2;
                anonymousClass1.label = 1;
                objSystemAction = screen.systemAction(setAlarm, anonymousClass1);
                if (objSystemAction == coroutine_suspended) {
                    return coroutine_suspended;
                }
                minute = minute2;
                days2 = days;
                break;
                break;
            case RunRecordExport.FORMAT /* 1 */:
                minute = anonymousClass1.I$1;
                int hour2 = anonymousClass1.I$0;
                String label3 = (String) anonymousClass1.L$2;
                days2 = (List) anonymousClass1.L$1;
                ctx = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                label2 = label3;
                hour = hour2;
                objSystemAction = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final SystemActionResult res = (SystemActionResult) objSystemAction;
        final int i = hour;
        final int i2 = minute;
        final String str = label2;
        final List list2 = days2;
        return SystemActionToolsKt.systemResult(ctx, res, new Function1() { // from class: com.mibot.core.cap.phone.SetAlarm$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return SetAlarm.execute$lambda$7(i, i2, res, str, list2, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit execute$lambda$7(int $hour, int $minute, SystemActionResult $res, String $label, List $days, JsonObjectBuilder $this$systemResult) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter($this$systemResult, "$this$systemResult");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        String str2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf($hour), Integer.valueOf($minute)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        JsonElementBuildersKt.put(builder$iv, "time", str2);
        if ($label != null) {
            JsonElementBuildersKt.put(builder$iv, "label", $label);
        }
        if (!$days.isEmpty()) {
            List $this$map$iv = $days;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                int it = ((Number) item$iv$iv).intValue();
                destination$iv$iv.add(JsonElementKt.JsonPrimitive((String) SystemActionToolsKt.WEEKDAYS.get(it - 1)));
            }
            builder$iv.put("days", new JsonArray((List) destination$iv$iv));
        }
        Unit unit = Unit.INSTANCE;
        $this$systemResult.put("requested", builder$iv.build());
        AlarmCheck.Status check = AlarmCheck.of$default(AlarmCheck.INSTANCE, $hour, $minute, $res, null, 0L, 24, null);
        JsonElementBuildersKt.put($this$systemResult, "check", check.getWire());
        Long nextAlarmAfter = $res.getNextAlarmAfter();
        if (nextAlarmAfter != null) {
            long it2 = nextAlarmAfter.longValue();
            JsonElementBuildersKt.put($this$systemResult, "nextAlarm", SystemActionToolsKt.local(it2));
        }
        switch (WhenMappings.$EnumSwitchMapping$0[check.ordinal()]) {
            case RunRecordExport.FORMAT /* 1 */:
                str = null;
                break;
            case 2:
                Feedback feedback = Feedback.INSTANCE;
                Long nextAlarmAfter2 = $res.getNextAlarmAfter();
                Intrinsics.checkNotNull(nextAlarmAfter2);
                str = feedback.format("alarm.earlier_first", new Pair[]{TuplesKt.to("next", SystemActionToolsKt.local(nextAlarmAfter2.longValue()))});
                break;
            case AppKnowledgeDrafter.MIN_LESSON_ACTIONS /* 3 */:
            case 4:
                str = Feedback.INSTANCE.get("alarm.unconfirmed");
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        SystemActionToolsKt.hint($this$systemResult, str, $res, true);
        return Unit.INSTANCE;
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return time(r);
    }

    private final String time(ToolExecution r) {
        Object obj = r.getContent().get("requested");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("time") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        String time;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(true)) && (time = time(r)) != null) {
            Object obj = r.getContent().get("check");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            String check = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
            Object obj2 = r.getContent().get("handledBy");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            String by = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
            String tail = Intrinsics.areEqual(check, AlarmCheck.Status.VERIFIED.getWire()) ? ",系统报的下一个闹钟就是它" : ",系统没报出它(未核实)";
            return CollectionsKt.listOf(new Observation(ObsKind.Fact, getName() + " 把 " + time + " 的闹钟交给了 " + (by == null ? "时钟 App" : by) + tail, PhoneGroupKt.PHONE, (Place) null, (String) null, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4088, (DefaultConstructorMarker) null));
        }
        return CollectionsKt.emptyList();
    }
}
