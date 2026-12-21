package com.mibot.core.cap.phone;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.Observation;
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
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSessionKt;
import com.mibot.core.uistate.ScreenSnapshot;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneGesture;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "label", "", "getLabel", "()Ljava/lang/String;", "showsScreenAfter", "", "getShowsScreenAfter", "()Z", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class PhoneGesture implements PhoneTool {
    private static final ToolDef def;
    public static final PhoneGesture INSTANCE = new PhoneGesture();
    private static final Verb verb = Verb.PhoneGesture;
    private static final Risk risk = Risk.Write;
    private static final String label = "多点手势";
    private static final boolean showsScreenAfter = true;
    private static final boolean reportsEffect = true;
    private static final boolean logged = true;

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneGesture$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneGesture", f = "PhoneAdvancedTools.kt", i = {0, 0, 0}, l = {294, 306}, m = "execute", n = {"a", "ctx", "paths"}, s = {"L$0", "L$1", "L$2"})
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
            return PhoneGesture.this.execute(null, null, (Continuation) this);
        }
    }

    private PhoneGesture() {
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

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return PhoneTool.DefaultImpls.logTarget(this, o, r, ctx);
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

    static {
        String olVar = Prompts.INSTANCE.tool("phone_gesture", new Pair[0]);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "array");
        JsonElementBuildersKt.put(builder$iv, "minItems", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxItems", (Number) 2);
        JsonElementBuildersKt.put(builder$iv, "description", "One or two simultaneous finger paths. Each path is 2-32 [x,y] points in normalized 0-999 coordinates.");
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, "type", "array");
        JsonElementBuildersKt.put(builder$iv2, "minItems", (Number) 2);
        JsonElementBuildersKt.put(builder$iv2, "maxItems", (Number) 32);
        JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv3, "type", "array");
        JsonElementBuildersKt.put(builder$iv3, "minItems", (Number) 2);
        JsonElementBuildersKt.put(builder$iv3, "maxItems", (Number) 2);
        JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv4, "type", "integer");
        JsonElementBuildersKt.put(builder$iv4, "minimum", (Number) 0);
        JsonElementBuildersKt.put(builder$iv4, "maximum", (Number) 999);
        Unit unit = Unit.INSTANCE;
        builder$iv3.put("items", builder$iv4.build());
        Unit unit2 = Unit.INSTANCE;
        builder$iv2.put("items", builder$iv3.build());
        Unit unit3 = Unit.INSTANCE;
        builder$iv.put("items", builder$iv2.build());
        Unit unit4 = Unit.INSTANCE;
        def = new ToolDef("phone_gesture", olVar, MapsKt.mapOf(new Pair[]{TuplesKt.to("paths", builder$iv.build()), TuplesKt.to("durationMs", ToolDefKt.int("Gesture duration, 50-5000 ms (default 500).", 50, 5000))}), CollectionsKt.listOf("paths"));
    }

    public Verb getVerb() {
        return verb;
    }

    public Risk getRisk() {
        return risk;
    }

    public String getLabel() {
        return label;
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
    /* JADX WARN: Code duplicated, block: B:102:0x0293  */
    /* JADX WARN: Code duplicated, block: B:103:0x0298  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:115:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106  */
    /* JADX WARN: Code duplicated, block: B:56:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x011a  */
    /* JADX WARN: Code duplicated, block: B:60:0x011f  */
    /* JADX WARN: Code duplicated, block: B:62:0x012f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x0135  */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:70:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x014f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0154  */
    /* JADX WARN: Code duplicated, block: B:76:0x015e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0176  */
    /* JADX WARN: Code duplicated, block: B:83:0x0179  */
    /* JADX WARN: Code duplicated, block: B:88:0x018d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0190 A[LOOP:1: B:49:0x00f8->B:90:0x0190, LOOP_END] */
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        ToolContext ctx;
        Args a;
        JsonArray paths;
        Object objLastOrSnapshot;
        ScreenSnapshot screen;
        int $i$f$mapIndexed;
        Collection destination$iv$iv;
        int $i$f$mapIndexedTo;
        int index$iv$iv;
        Object obj;
        Integer numInt;
        int iIntValue;
        Object objGesture;
        ToolContext toolContext2;
        int index$iv$iv2;
        JsonArray jsonArray;
        int p;
        JsonArray points;
        int size;
        boolean z;
        JsonArray points2;
        Collection destination$iv$iv2;
        int $i$f$mapIndexedTo2;
        int index$iv$iv3;
        int index$iv$iv4;
        JsonArray jsonArray2;
        int i;
        JsonArray jsonArray3;
        JsonArray pair;
        int $i$f$mapIndexedTo3;
        int $i$f$mapIndexed2;
        Object orNull;
        JsonPrimitive jsonPrimitive;
        Integer x;
        int $i$f$mapIndexedTo4;
        Object orNull2;
        JsonPrimitive jsonPrimitive2;
        Integer y;
        Object obj2;
        boolean z2;
        boolean z3;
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
                a = args;
                Object obj3 = a.getO().get("paths");
                paths = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
                if (paths == null) {
                    throw new ArgError("paths", "required");
                }
                int size2 = paths.size();
                if (!(1 <= size2 && size2 < 3)) {
                    throw new ArgError("paths", "must contain 1 or 2 paths");
                }
                anonymousClass1.L$0 = a;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.L$2 = paths;
                anonymousClass1.label = 1;
                objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(ctx, anonymousClass1);
                if (objLastOrSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screen = (ScreenSnapshot) objLastOrSnapshot;
                Iterable $this$mapIndexed$iv = (Iterable) paths;
                $i$f$mapIndexed = 0;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                $i$f$mapIndexedTo = 0;
                index$iv$iv = 0;
                for (Object item$iv$iv : $this$mapIndexed$iv) {
                    index$iv$iv2 = index$iv$iv + 1;
                    if (index$iv$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    jsonArray = (JsonElement) item$iv$iv;
                    p = index$iv$iv;
                    if (jsonArray instanceof JsonArray) {
                        points = jsonArray;
                    } else {
                        points = null;
                    }
                    if (points != null) {
                        throw new ArgError("paths[" + p + "]", "must be an array");
                    }
                    size = points.size();
                    if (2 <= size || size >= 33) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        throw new ArgError("paths[" + p + "]", "must contain 2-32 points");
                    }
                    Iterable $this$mapIndexed$iv2 = (Iterable) points;
                    points2 = null;
                    Object $result2 = $result;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv2, 10));
                    $i$f$mapIndexedTo2 = 0;
                    index$iv$iv3 = 0;
                    for (Object item$iv$iv2 : $this$mapIndexed$iv2) {
                        index$iv$iv4 = index$iv$iv3 + 1;
                        if (index$iv$iv3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        jsonArray2 = (JsonElement) item$iv$iv2;
                        i = index$iv$iv3;
                        jsonArray3 = points2;
                        if (jsonArray2 instanceof JsonArray) {
                            pair = jsonArray2;
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            throw new ArgError("paths[" + p + "][" + i + "]", "must be [x,y]");
                        }
                        $i$f$mapIndexedTo3 = $i$f$mapIndexedTo2;
                        $i$f$mapIndexed2 = $i$f$mapIndexed;
                        orNull = CollectionsKt.getOrNull((List) pair, 0);
                        if (orNull instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) orNull;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            x = JsonElementKt.getIntOrNull(jsonPrimitive);
                        } else {
                            x = null;
                        }
                        $i$f$mapIndexedTo4 = $i$f$mapIndexedTo;
                        orNull2 = CollectionsKt.getOrNull((List) pair, 1);
                        if (orNull2 instanceof JsonPrimitive) {
                            jsonPrimitive2 = (JsonPrimitive) orNull2;
                        } else {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 != null) {
                            y = JsonElementKt.getIntOrNull(jsonPrimitive2);
                        } else {
                            y = null;
                        }
                        if (pair.size() == 2) {
                            obj2 = coroutine_suspended;
                            IntRange intRange = new IntRange(0, 999);
                            if (x == null && intRange.contains(x.intValue())) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                IntRange intRange2 = new IntRange(0, 999);
                                if (y == null && intRange2.contains(y.intValue())) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    Intrinsics.checkNotNull(x);
                                    Integer numBoxInt = Boxing.boxInt(ScreenSessionKt.toPx(x.intValue(), screen.getWidth()));
                                    Intrinsics.checkNotNull(y);
                                    destination$iv$iv2.add(TuplesKt.to(numBoxInt, Boxing.boxInt(ScreenSessionKt.toPx(y.intValue(), screen.getHeight()))));
                                    index$iv$iv3 = index$iv$iv4;
                                    points2 = jsonArray3;
                                    $i$f$mapIndexedTo2 = $i$f$mapIndexedTo3;
                                    $i$f$mapIndexed = $i$f$mapIndexed2;
                                    $i$f$mapIndexedTo = $i$f$mapIndexedTo4;
                                    coroutine_suspended = obj2;
                                }
                            }
                        }
                        throw new ArgError("paths[" + p + "][" + i + "]", "coordinates must be 0-999");
                    }
                    destination$iv$iv.add((List) destination$iv$iv2);
                    index$iv$iv = index$iv$iv2;
                    $result = $result2;
                }
                obj = coroutine_suspended;
                ArrayList arrayList = (List) destination$iv$iv;
                ScreenPort screen2 = ScreenContextKt.getScreen(ctx);
                numInt = a.int("durationMs", 50, 5000);
                if (numInt != null) {
                    iIntValue = numInt.intValue();
                } else {
                    iIntValue = 500;
                }
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objGesture = screen2.gesture(arrayList, iIntValue, anonymousClass1);
                if (objGesture == obj) {
                    return obj;
                }
                toolContext2 = ctx;
                return ScreenContextKt.action(toolContext2, (ActionResult) objGesture);
            case RunRecordExport.FORMAT /* 1 */:
                JsonArray paths2 = (JsonArray) anonymousClass1.L$2;
                ToolContext ctx2 = (ToolContext) anonymousClass1.L$1;
                a = (Args) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objLastOrSnapshot = $result;
                paths = paths2;
                ctx = ctx2;
                screen = (ScreenSnapshot) objLastOrSnapshot;
                Iterable $this$mapIndexed$iv3 = (Iterable) paths;
                $i$f$mapIndexed = 0;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv3, 10));
                $i$f$mapIndexedTo = 0;
                index$iv$iv = 0;
                while (r17.hasNext()) {
                    index$iv$iv2 = index$iv$iv + 1;
                    if (index$iv$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    jsonArray = (JsonElement) item$iv$iv;
                    p = index$iv$iv;
                    if (jsonArray instanceof JsonArray) {
                        points = jsonArray;
                    } else {
                        points = null;
                    }
                    if (points != null) {
                        throw new ArgError("paths[" + p + "]", "must be an array");
                    }
                    size = points.size();
                    if (2 <= size) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        throw new ArgError("paths[" + p + "]", "must contain 2-32 points");
                    }
                    Iterable $this$mapIndexed$iv4 = (Iterable) points;
                    points2 = null;
                    Object $result3 = $result;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv4, 10));
                    $i$f$mapIndexedTo2 = 0;
                    index$iv$iv3 = 0;
                    while (r21.hasNext()) {
                        index$iv$iv4 = index$iv$iv3 + 1;
                        if (index$iv$iv3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        jsonArray2 = (JsonElement) item$iv$iv2;
                        i = index$iv$iv3;
                        jsonArray3 = points2;
                        if (jsonArray2 instanceof JsonArray) {
                            pair = jsonArray2;
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            throw new ArgError("paths[" + p + "][" + i + "]", "must be [x,y]");
                        }
                        $i$f$mapIndexedTo3 = $i$f$mapIndexedTo2;
                        $i$f$mapIndexed2 = $i$f$mapIndexed;
                        orNull = CollectionsKt.getOrNull((List) pair, 0);
                        if (orNull instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) orNull;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            x = JsonElementKt.getIntOrNull(jsonPrimitive);
                        } else {
                            x = null;
                        }
                        $i$f$mapIndexedTo4 = $i$f$mapIndexedTo;
                        orNull2 = CollectionsKt.getOrNull((List) pair, 1);
                        if (orNull2 instanceof JsonPrimitive) {
                            jsonPrimitive2 = (JsonPrimitive) orNull2;
                        } else {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 != null) {
                            y = JsonElementKt.getIntOrNull(jsonPrimitive2);
                        } else {
                            y = null;
                        }
                        if (pair.size() == 2) {
                            obj2 = coroutine_suspended;
                            IntRange intRange3 = new IntRange(0, 999);
                            if (x == null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                IntRange intRange4 = new IntRange(0, 999);
                                if (y == null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    Intrinsics.checkNotNull(x);
                                    Integer numBoxInt2 = Boxing.boxInt(ScreenSessionKt.toPx(x.intValue(), screen.getWidth()));
                                    Intrinsics.checkNotNull(y);
                                    destination$iv$iv2.add(TuplesKt.to(numBoxInt2, Boxing.boxInt(ScreenSessionKt.toPx(y.intValue(), screen.getHeight()))));
                                    index$iv$iv3 = index$iv$iv4;
                                    points2 = jsonArray3;
                                    $i$f$mapIndexedTo2 = $i$f$mapIndexedTo3;
                                    $i$f$mapIndexed = $i$f$mapIndexed2;
                                    $i$f$mapIndexedTo = $i$f$mapIndexedTo4;
                                    coroutine_suspended = obj2;
                                }
                            }
                        }
                        throw new ArgError("paths[" + p + "][" + i + "]", "coordinates must be 0-999");
                    }
                    destination$iv$iv.add((List) destination$iv$iv2);
                    index$iv$iv = index$iv$iv2;
                    $result = $result3;
                }
                obj = coroutine_suspended;
                ArrayList arrayList2 = (List) destination$iv$iv;
                ScreenPort screen3 = ScreenContextKt.getScreen(ctx);
                numInt = a.int("durationMs", 50, 5000);
                if (numInt != null) {
                    iIntValue = numInt.intValue();
                } else {
                    iIntValue = 500;
                }
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objGesture = screen3.gesture(arrayList2, iIntValue, anonymousClass1);
                if (objGesture == obj) {
                    return obj;
                }
                toolContext2 = ctx;
                return ScreenContextKt.action(toolContext2, (ActionResult) objGesture);
            case 2:
                toolContext2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objGesture = $result;
                return ScreenContextKt.action(toolContext2, (ActionResult) objGesture);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
