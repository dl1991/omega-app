package com.mibot.core.cap.phone;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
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
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.SystemActionResult;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.Ref;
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
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J\"\u0010%\u001a\u0004\u0018\u00010\t2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0016J&\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-H\u0016J\u0012\u0010.\u001a\u0004\u0018\u00010\t2\u0006\u0010/\u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lcom/mibot/core/cap/phone/BulkAddCalendarEvents;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "entry", "Lcom/mibot/core/tool/Entry;", "getEntry", "()Lcom/mibot/core/tool/Entry;", "offScreen", "", "getOffScreen", "()Z", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "observations", "", "Lcom/mibot/core/observation/Observation;", "log", "Lcom/mibot/core/tool/EvidenceLog;", "eventId", "uri", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class BulkAddCalendarEvents implements PhoneTool {
    private static final ToolDef def;
    public static final BulkAddCalendarEvents INSTANCE = new BulkAddCalendarEvents();
    private static final Verb verb = Verb.BulkAddCalendarEvents;
    private static final String label = "批量添加日程";
    private static final Risk risk = Risk.Write;
    private static final Entry entry = Entry.Alone;
    private static final boolean offScreen = true;
    private static final boolean logged = true;

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.BulkAddCalendarEvents$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemActionTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.BulkAddCalendarEvents", f = "SystemActionTools.kt", i = {0, 0, 0}, l = {238}, m = "execute", n = {"ctx", "events", "res"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BulkAddCalendarEvents.this.execute(null, null, (Continuation) this);
        }
    }

    private BulkAddCalendarEvents() {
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

    static {
        String olVar = Prompts.INSTANCE.tool("phone_calendar_bulk_insert", new Pair[0]);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "array");
        JsonElementBuildersKt.put(builder$iv, "description", "Events to insert, 1-100 items. All items are validated before anything is written.");
        JsonElementBuildersKt.put(builder$iv, "minItems", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxItems", (Number) 100);
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "type", "object");
        builder$iv2.put("properties", new JsonObject(AddCalendarEvent.INSTANCE.getDef().getProps()));
        Iterable $this$map$iv = AddCalendarEvent.INSTANCE.getDef().getRequired();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
        }
        builder$iv2.put("required", new JsonArray((List) destination$iv$iv));
        JsonElementBuildersKt.put(builder$iv2, "additionalProperties", false);
        Unit unit = Unit.INSTANCE;
        builder$iv.put("items", builder$iv2.build());
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("phone_calendar_bulk_insert", olVar, MapsKt.mapOf(TuplesKt.to("events", builder$iv.build())), CollectionsKt.listOf("events"));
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

    public boolean getOffScreen() {
        return offScreen;
    }

    public boolean getLogged() {
        return logged;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:71:0x019e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        ToolContext ctx;
        final List events;
        final Ref.ObjectRef res;
        boolean z;
        Object objBulkCalendarInsert;
        Ref.ObjectRef objectRef;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ctx = toolContext;
                Object obj = a.getO().get("events");
                JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (jsonArray == null) {
                    throw new ArgError("events", "must be an array");
                }
                JsonArray raw = jsonArray;
                int size = raw.size();
                if (!(1 <= size && size < 101)) {
                    throw new ArgError("events", "must have 1-100 items");
                }
                ZoneId zone = ZoneId.systemDefault();
                Iterable $this$mapIndexed$iv = (Iterable) raw;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                int index$iv$iv = 0;
                for (Object item$iv$iv : $this$mapIndexed$iv) {
                    int index$iv$iv2 = index$iv$iv + 1;
                    if (index$iv$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    JsonObject jsonObject = (JsonElement) item$iv$iv;
                    int i = index$iv$iv;
                    JsonObject o = jsonObject instanceof JsonObject ? jsonObject : null;
                    if (o == null) {
                        throw new ArgError("events[" + i + "]", "must be an object");
                    }
                    try {
                        Args args = new Args(AddCalendarEvent.INSTANCE.getDef(), o);
                        Intrinsics.checkNotNull(zone);
                        destination$iv$iv.add(SystemActionToolsKt.calendarEvent(args, zone, true));
                        index$iv$iv = index$iv$iv2;
                    } catch (ArgError e) {
                        String str = "events[" + i + "]";
                        String message = e.getMessage();
                        if (message == null) {
                            message = "invalid event";
                        }
                        throw new ArgError(str, message);
                    }
                }
                events = (List) destination$iv$iv;
                ctx.setRefusedPay((ConfirmationRequest) null);
                res = new Ref.ObjectRef();
                ScreenPort screen = PhoneCapabilityKt.getPhone(ctx).getScreen();
                anonymousClass2.L$0 = ctx;
                anonymousClass2.L$1 = events;
                anonymousClass2.L$2 = res;
                anonymousClass2.L$3 = res;
                z = true;
                anonymousClass2.label = 1;
                objBulkCalendarInsert = screen.bulkCalendarInsert(events, anonymousClass2);
                if (objBulkCalendarInsert == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = res;
                break;
                break;
            case RunRecordExport.FORMAT /* 1 */:
                objectRef = (Ref.ObjectRef) anonymousClass2.L$3;
                Ref.ObjectRef res2 = (Ref.ObjectRef) anonymousClass2.L$2;
                events = (List) anonymousClass2.L$1;
                ctx = (ToolContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                objBulkCalendarInsert = $result;
                res = res2;
                z = true;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef.element = objBulkCalendarInsert;
        if (((SystemActionResult) res.element).getResult() instanceof ActionResult.Ok) {
            if (((SystemActionResult) res.element).getEventUris().size() != events.size()) {
                res.element = new SystemActionResult(new ActionResult.Failed("calendar_write_unconfirmed", (String) null, 2, (DefaultConstructorMarker) null), (String) null, (Long) null, (Long) null, false, false, (List) null, 126, (DefaultConstructorMarker) null);
            } else {
                Iterable $this$any$iv = ((SystemActionResult) res.element).getEventUris();
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            String it2 = (String) element$iv;
                            if (INSTANCE.eventId(it2) == null ? z : false) {
                                z2 = z;
                            }
                        } else {
                            z2 = false;
                        }
                    }
                }
                if (z2) {
                    res.element = new SystemActionResult(new ActionResult.Failed("calendar_write_unconfirmed", (String) null, 2, (DefaultConstructorMarker) null), (String) null, (Long) null, (Long) null, false, false, (List) null, 126, (DefaultConstructorMarker) null);
                }
            }
        }
        return SystemActionToolsKt.systemResult(ctx, (SystemActionResult) res.element, new Function1() { // from class: com.mibot.core.cap.phone.BulkAddCalendarEvents$$ExternalSyntheticLambda0
            public final Object invoke(Object obj2) {
                return BulkAddCalendarEvents.execute$lambda$6(events, res, (JsonObjectBuilder) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$6(List $events, Ref.ObjectRef $res, JsonObjectBuilder $this$systemResult) {
        Intrinsics.checkNotNullParameter($this$systemResult, "$this$systemResult");
        JsonElementBuildersKt.put($this$systemResult, "inserted", Integer.valueOf($events.size()));
        Iterable $this$mapNotNull$iv = ((SystemActionResult) $res.element).getEventUris();
        BulkAddCalendarEvents bulkAddCalendarEvents = INSTANCE;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String p0 = (String) element$iv$iv$iv;
            String p1 = bulkAddCalendarEvents.eventId(p0);
            if (p1 != null) {
                destination$iv$iv.add(p1);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p2 = (String) item$iv$iv;
            destination$iv$iv2.add(JsonElementKt.JsonPrimitive(p2));
        }
        $this$systemResult.put("eventIds", new JsonArray((List) destination$iv$iv2));
        return Unit.INSTANCE;
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Object obj = o.get("events");
        String contentOrNull = null;
        JsonArray events = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (events == null) {
            return null;
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull((List) events);
        JsonObject jsonObject = objFirstOrNull instanceof JsonObject ? (JsonObject) objFirstOrNull : null;
        if (jsonObject != null && (jsonPrimitive = (JsonElement) jsonObject.get("title")) != null) {
            JsonPrimitive jsonPrimitive2 = jsonPrimitive instanceof JsonPrimitive ? jsonPrimitive : null;
            if (jsonPrimitive2 != null) {
                contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
            }
        }
        String first = contentOrNull;
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{events.size() + " 条", first}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        String count;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(true))) {
            return CollectionsKt.emptyList();
        }
        Object obj = r.getContent().get("inserted");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (count = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.listOf(new Observation(ObsKind.Fact, "日历提供方已确认保存 " + count + " 条日程", PhoneGroupKt.PHONE, (Place) null, (String) null, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4088, (DefaultConstructorMarker) null));
    }

    private final String eventId(String uri) {
        String it;
        boolean z = false;
        String str = StringsKt.startsWith$default(uri, "content://", false, 2, (Object) null) ? uri : null;
        if (str == null || (it = StringsKt.substringAfterLast$default(str, '/', (String) null, 2, (Object) null)) == null) {
            return null;
        }
        Long longOrNull = StringsKt.toLongOrNull(it);
        if (longOrNull != null) {
            long id = longOrNull.longValue();
            if ((id > 0 ? 1 : 0) == 1) {
                z = true;
            }
        }
        if (z) {
            return it;
        }
        return null;
    }
}
