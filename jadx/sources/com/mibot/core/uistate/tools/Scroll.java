package com.mibot.core.uistate.tools;

import com.mibot.core.observation.Place;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenPort;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ScrollTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J\"\u0010/\u001a\u0004\u0018\u00010\u00112\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u001b\u0010\"\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u00063"}, d2 = {"Lcom/mibot/core/uistate/tools/Scroll;", "Lcom/mibot/core/uistate/tools/ScreenTool;", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "gateTarget", "Lcom/mibot/core/risk/GateTarget;", "getGateTarget", "()Lcom/mibot/core/risk/GateTarget;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Scroll extends ScreenTool {
    private final boolean batchable;

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final GateTarget gateTarget;
    private final String label;
    private final boolean logged;
    private final boolean reportsEffect;
    private final Risk risk;
    private final boolean routable;
    private final boolean showsScreenAfter;
    private final Verb verb;

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.Scroll$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScrollTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.Scroll", f = "ScrollTools.kt", i = {0, 1}, l = {60, 61}, m = "execute", n = {"dir", "dir"}, s = {"L$0", "L$0"})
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
            return Scroll.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Scroll(ScreenFamily f) {
        super(f, "scroll");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Scroll;
        this.batchable = true;
        this.routable = f.getRoutable();
        this.label = "滚动";
        this.risk = Risk.External;
        this.gateTarget = GateTarget.Swipe;
        this.showsScreenAfter = true;
        this.reportsEffect = true;
        this.logged = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.tools.Scroll$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Scroll.def_delegate$lambda$0(this.f$0);
            }
        });
    }

    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public boolean getBatchable() {
        return this.batchable;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public boolean getRoutable() {
        return this.routable;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public String getLabel() {
        return this.label;
    }

    public Risk getRisk() {
        return this.risk;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public GateTarget getGateTarget() {
        return this.gateTarget;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public boolean getShowsScreenAfter() {
        return this.showsScreenAfter;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public boolean getReportsEffect() {
        return this.reportsEffect;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public boolean getLogged() {
        return this.logged;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolDef def_delegate$lambda$0(Scroll this$0) {
        return new ToolDef(this$0.getName(), this$0.describe(new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("direction", ToolDefKt.str("Where the content you want to see is: down = further down the page, up = further up.", CollectionsKt.listOf(new String[]{"up", "down", "left", "right"}))), TuplesKt.to("amount", ToolDefKt.int("How far, 1-20 (default 3).", 1, 20)), TuplesKt.to("x", ToolDefKt.int("Normalized 0-999 (0,0 is top-left, 999,999 is bottom-right) over the latest screen.", 0, 999)), TuplesKt.to("y", ToolDefKt.int("Normalized 0-999 (0,0 is top-left, 999,999 is bottom-right) over the latest screen.", 0, 999))}), CollectionsKt.listOf("direction"));
    }

    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:71:0x01e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0203  */
    /* JADX WARN: Code duplicated, block: B:83:0x0206  */
    /* JADX WARN: Code duplicated, block: B:86:0x0211  */
    /* JADX WARN: Code duplicated, block: B:87:0x0213  */
    /* JADX WARN: Code duplicated, block: B:94:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v6 */
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        String strStr$default;
        boolean z;
        String str;
        String str2;
        Object objSwipeNormalized;
        String str3;
        boolean z2;
        Object objScroll;
        ToolContext toolContext2;
        ToolExecution toolExecutionAction;
        ?? r18;
        String str4;
        String str5;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str6 = "direction";
        String str7 = "right";
        String str8 = "left";
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                strStr$default = Args.str$default(args, "direction", 0, 0, 6, (Object) null);
                Intrinsics.checkNotNull(strStr$default);
                if (!CollectionsKt.listOf(new String[]{"up", "down", "left", "right"}).contains(strStr$default)) {
                    throw new ArgError("direction", "must be up, down, left or right");
                }
                Integer numInt = args.int("amount", 1, 20);
                int iIntValue = numInt != null ? numInt.intValue() : 3;
                Integer numCoord = args.coord("x");
                Integer numCoord2 = args.coord("y");
                if ((numCoord == null) != (numCoord2 == null)) {
                    throw new ArgError("x", "give both x and y or neither");
                }
                int iIntValue2 = numCoord != null ? numCoord.intValue() : 500;
                int iIntValue3 = numCoord2 != null ? numCoord2.intValue() : 500;
                int iMin = Math.min(650, iIntValue * 100);
                int i = Intrinsics.areEqual(strStr$default, "left") ? iMin : Intrinsics.areEqual(strStr$default, "right") ? -iMin : 0;
                if (!Intrinsics.areEqual(strStr$default, "up")) {
                    iMin = Intrinsics.areEqual(strStr$default, "down") ? -iMin : 0;
                }
                int i2 = iMin;
                if (!Intrinsics.areEqual(getFamily().getId(), "phone") || !SetsKt.setOf(new String[]{"up", "down"}).contains(strStr$default) || numCoord != null || iIntValue != 3) {
                    int iExecute$bound = execute$bound(((double) iIntValue2) - (((double) i) / 2.0d));
                    int iExecute$bound2 = execute$bound(((double) iIntValue3) - (((double) i2) / 2.0d));
                    int iExecute$bound3 = execute$bound(((double) iIntValue2) + (((double) i) / 2.0d));
                    int iExecute$bound4 = execute$bound(((double) iIntValue3) + (((double) i2) / 2.0d));
                    anonymousClass1.L$0 = strStr$default;
                    anonymousClass1.label = 2;
                    z = true;
                    str = "up";
                    str2 = "down";
                    objSwipeNormalized = ScrollToolsKt.swipeNormalized(toolContext, iExecute$bound, iExecute$bound2, iExecute$bound3, iExecute$bound4, (32 & 32) != 0 ? 400L : 0L, anonymousClass1);
                    if (objSwipeNormalized == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str3 = strStr$default;
                    toolExecutionAction = (ToolExecution) objSwipeNormalized;
                    strStr$default = str3;
                    r18 = z;
                    if (!Intrinsics.areEqual(toolExecutionAction.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean((boolean) r18)))) {
                        return toolExecutionAction;
                    }
                    switch (strStr$default.hashCode()) {
                        case 3739:
                            str5 = str2;
                            if (strStr$default.equals(str)) {
                                str4 = str8;
                            } else {
                                str4 = str5;
                            }
                            break;
                        case 3089570:
                            if (strStr$default.equals(str2)) {
                                str4 = str8;
                            } else {
                                str4 = str;
                            }
                            break;
                        case 3317767:
                            if (strStr$default.equals(str8)) {
                                str4 = str8;
                            } else {
                                str4 = str7;
                            }
                            break;
                        default:
                            str4 = str8;
                            break;
                    }
                    Map content = toolExecutionAction.getContent();
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to(str6, JsonElementKt.JsonPrimitive(strStr$default));
                    pairArr[r18] = TuplesKt.to("fingerMoved", JsonElementKt.JsonPrimitive(str4));
                    return new ToolExecution(new JsonObject(MapsKt.plus(content, MapsKt.mapOf(pairArr))), (byte[]) null, toolExecutionAction.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
                }
                ScreenPort screen = ScreenContextKt.getScreen(toolContext);
                boolean zAreEqual = Intrinsics.areEqual(strStr$default, "down");
                anonymousClass1.L$0 = strStr$default;
                anonymousClass1.L$1 = toolContext;
                z2 = true;
                anonymousClass1.label = 1;
                objScroll = screen.scroll((String) null, (String) null, zAreEqual, anonymousClass1);
                if (objScroll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext2 = toolContext;
                toolExecutionAction = ScreenContextKt.action(toolContext2, (ActionResult) objScroll);
                r18 = z2;
                str = "up";
                str2 = "down";
                str7 = "right";
                str6 = "direction";
                str8 = str8;
                if (!Intrinsics.areEqual(toolExecutionAction.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean((boolean) r18)))) {
                    return toolExecutionAction;
                }
                switch (strStr$default.hashCode()) {
                    case 3739:
                        str5 = str2;
                        if (strStr$default.equals(str)) {
                            str4 = str5;
                        } else {
                            str4 = str8;
                        }
                        break;
                    case 3089570:
                        if (strStr$default.equals(str2)) {
                            str4 = str;
                        } else {
                            str4 = str8;
                        }
                        break;
                    case 3317767:
                        if (strStr$default.equals(str8)) {
                            str4 = str7;
                        } else {
                            str4 = str8;
                        }
                        break;
                    default:
                        str4 = str8;
                        break;
                }
                Map content2 = toolExecutionAction.getContent();
                Pair[] pairArr2 = new Pair[2];
                pairArr2[0] = TuplesKt.to(str6, JsonElementKt.JsonPrimitive(strStr$default));
                pairArr2[r18] = TuplesKt.to("fingerMoved", JsonElementKt.JsonPrimitive(str4));
                return new ToolExecution(new JsonObject(MapsKt.plus(content2, MapsKt.mapOf(pairArr2))), (byte[]) null, toolExecutionAction.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            case 1:
                toolContext2 = (ToolContext) anonymousClass1.L$1;
                String str9 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                strStr$default = str9;
                z2 = true;
                str8 = "left";
                objScroll = obj;
                toolExecutionAction = ScreenContextKt.action(toolContext2, (ActionResult) objScroll);
                r18 = z2;
                str = "up";
                str2 = "down";
                str7 = "right";
                str6 = "direction";
                str8 = str8;
                if (!Intrinsics.areEqual(toolExecutionAction.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean((boolean) r18)))) {
                    return toolExecutionAction;
                }
                switch (strStr$default.hashCode()) {
                    case 3739:
                        str5 = str2;
                        if (strStr$default.equals(str)) {
                            str4 = str5;
                        } else {
                            str4 = str8;
                        }
                        break;
                    case 3089570:
                        if (strStr$default.equals(str2)) {
                            str4 = str;
                        } else {
                            str4 = str8;
                        }
                        break;
                    case 3317767:
                        if (strStr$default.equals(str8)) {
                            str4 = str7;
                        } else {
                            str4 = str8;
                        }
                        break;
                    default:
                        str4 = str8;
                        break;
                }
                Map content3 = toolExecutionAction.getContent();
                Pair[] pairArr3 = new Pair[2];
                pairArr3[0] = TuplesKt.to(str6, JsonElementKt.JsonPrimitive(strStr$default));
                pairArr3[r18] = TuplesKt.to("fingerMoved", JsonElementKt.JsonPrimitive(str4));
                return new ToolExecution(new JsonObject(MapsKt.plus(content3, MapsKt.mapOf(pairArr3))), (byte[]) null, toolExecutionAction.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            case 2:
                str3 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                z = true;
                str = "up";
                str2 = "down";
                objSwipeNormalized = obj;
                toolExecutionAction = (ToolExecution) objSwipeNormalized;
                strStr$default = str3;
                r18 = z;
                if (!Intrinsics.areEqual(toolExecutionAction.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean((boolean) r18)))) {
                    return toolExecutionAction;
                }
                switch (strStr$default.hashCode()) {
                    case 3739:
                        str5 = str2;
                        if (strStr$default.equals(str)) {
                            str4 = str5;
                        } else {
                            str4 = str8;
                        }
                        break;
                    case 3089570:
                        if (strStr$default.equals(str2)) {
                            str4 = str;
                        } else {
                            str4 = str8;
                        }
                        break;
                    case 3317767:
                        if (strStr$default.equals(str8)) {
                            str4 = str7;
                        } else {
                            str4 = str8;
                        }
                        break;
                    default:
                        str4 = str8;
                        break;
                }
                Map content4 = toolExecutionAction.getContent();
                Pair[] pairArr4 = new Pair[2];
                pairArr4[0] = TuplesKt.to(str6, JsonElementKt.JsonPrimitive(strStr$default));
                pairArr4[r18] = TuplesKt.to("fingerMoved", JsonElementKt.JsonPrimitive(str4));
                return new ToolExecution(new JsonObject(MapsKt.plus(content4, MapsKt.mapOf(pairArr4))), (byte[]) null, toolExecutionAction.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final int execute$bound(double v) {
        return Math.max(50, Math.min(949, MathKt.roundToInt(v)));
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, "direction");
    }
}
