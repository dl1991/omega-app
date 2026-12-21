package com.mibot.core.uistate.tools;

import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.ArgsKt;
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
import com.mibot.core.uistate.Located;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSessionKt;
import com.mibot.core.uistate.ScreenSnapshot;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Tap.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J.\u0010/\u001a\u0002002\u0006\u0010,\u001a\u00020-2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u00105J.\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020-H\u0082@¢\u0006\u0002\u00109J \u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u001b\u0010\"\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u0006>"}, d2 = {"Lcom/mibot/core/uistate/tools/Tap;", "Lcom/mibot/core/uistate/tools/ScreenTool;", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "gateTarget", "Lcom/mibot/core/risk/GateTarget;", "getGateTarget", "()Lcom/mibot/core/risk/GateTarget;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapAt", "Lcom/mibot/core/uistate/ActionResult;", "x", "", "y", "twice", "(Lcom/mibot/core/tool/ToolContext;IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapLocated", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;ZLcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tap extends ScreenTool {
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

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.Tap$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Tap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.Tap", f = "Tap.kt", i = {2, 2, 2, 2, 2}, l = {77, 78, 82, 83}, m = "execute", n = {"this", "ctx", "x", "y", "twice"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return Tap.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.Tap$tapLocated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Tap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.Tap", f = "Tap.kt", i = {0, 0, 0, 0, 1, 1}, l = {91, 94}, m = "tapLocated", n = {"this", "ref", "ctx", "twice", "info", "target"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1"})
    static final class C00171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00171(Continuation<? super C00171> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Tap.this.tapLocated(null, null, false, null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tap(ScreenFamily f) {
        super(f, "tap");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Tap;
        this.batchable = true;
        this.routable = f.getRoutable();
        this.label = "点击";
        this.risk = Risk.External;
        this.gateTarget = GateTarget.Tap;
        this.showsScreenAfter = true;
        this.reportsEffect = true;
        this.logged = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.tools.Tap$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Tap.def_delegate$lambda$0(this.f$0);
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
    public static final ToolDef def_delegate$lambda$0(Tap this$0) {
        return new ToolDef(this$0.getName(), this$0.describe(new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("ref", ToolDefKt.str$default("Element ref such as @e3 from the latest read of this screen; must be paired with its snapshotId.", (List) null, 2, (Object) null)), TuplesKt.to("snapshotId", ToolDefKt.str$default("snapshotId of the screen read that produced the ref. A mismatch returns ref_expired.", (List) null, 2, (Object) null)), TuplesKt.to("x", ToolDefKt.int("Normalized 0-999 (0,0 is top-left, 999,999 is bottom-right) over the latest screen.", 0, 999)), TuplesKt.to("y", ToolDefKt.int("Normalized 0-999 (0,0 is top-left, 999,999 is bottom-right) over the latest screen.", 0, 999)), TuplesKt.to("target", ToolDefKt.str$default("Short label of what is being tapped (coordinate taps).", (List) null, 2, (Object) null)), TuplesKt.to("element", ToolDefKt.str$default(TapKt.DESCRIBE_TAP, (List) null, 2, (Object) null)), TuplesKt.to("role", ToolDefKt.str$default(TapKt.DESCRIBE_ROLE, (List) null, 2, (Object) null)), TuplesKt.to("clicks", ToolDefKt.int("1 taps once (default), 2 double-taps.", 1, 2))}), (List) null, 8, (DefaultConstructorMarker) null);
    }

    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:67:0x0191  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        Tap tap;
        ToolContext ctx;
        Integer y;
        Integer x;
        int clicks;
        boolean z;
        Object objLastOrSnapshot;
        Object objTapAt;
        Object obj;
        ToolContext toolContext2;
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
                tap = this;
                ctx = toolContext;
                Pair ref = a.ref(true);
                Integer x2 = a.coord("x");
                Integer y2 = a.coord("y");
                Integer numInt = a.int("clicks", 1, 2);
                int clicks2 = numInt != null ? numInt.intValue() : 1;
                y = y2;
                x = x2;
                String target = Args.str$default(a, "target", 0, 80, 2, (Object) null);
                if (Args.str$default(a, "element", 0, 0, 6, (Object) null) != null) {
                    throw new ArgError("element", "could not be resolved to an element here; use ref+snapshotId");
                }
                if (ref == null && ScreenContextKt.getDescribed(ctx) && target == null) {
                    throw new ArgError("target", "required for a coordinate tap after " + tap.getFamily().tool("describe") + ": say what you are tapping");
                }
                if (ref != null) {
                    if (x != null || y != null) {
                        throw new ArgError("x", "give either ref+snapshotId or x+y, not both");
                    }
                } else {
                    if (x == null) {
                        throw new ArgError("x", "required with y when no ref is given");
                    }
                    if (y == null) {
                        throw new ArgError("y", "required with x when no ref is given");
                    }
                }
                clicks = clicks2 == 2 ? 1 : 0;
                if (ref != null) {
                    if (!ArgsKt.getLOCATED_REF().matches((CharSequence) ref.getFirst())) {
                        boolean twice = clicks != 0;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(ctx, twice, null);
                        anonymousClass1.label = 2;
                        Object objWithPortRef = ScreenContextKt.withPortRef(ctx, ref, anonymousClass2, anonymousClass1);
                        return objWithPortRef == coroutine_suspended ? coroutine_suspended : objWithPortRef;
                    }
                    String str = (String) ref.getFirst();
                    String str2 = (String) ref.getSecond();
                    boolean z2 = clicks != 0;
                    anonymousClass1.label = 1;
                    Object objTapLocated = tap.tapLocated(str, str2, z2, ctx, anonymousClass1);
                    return objTapLocated == coroutine_suspended ? coroutine_suspended : objTapLocated;
                }
                z = true;
                anonymousClass1.L$0 = tap;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.L$2 = x;
                anonymousClass1.L$3 = y;
                anonymousClass1.I$0 = clicks;
                anonymousClass1.label = 3;
                objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(ctx, anonymousClass1);
                if (objLastOrSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ScreenSnapshot s = (ScreenSnapshot) objLastOrSnapshot;
                Intrinsics.checkNotNull(x);
                int px = ScreenSessionKt.toPx(x.intValue(), s.getWidth());
                Intrinsics.checkNotNull(y);
                int px2 = ScreenSessionKt.toPx(y.intValue(), s.getHeight());
                if (clicks == 0) {
                    z = false;
                }
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 4;
                objTapAt = tap.tapAt(ctx, px, px2, z, anonymousClass1);
                if (objTapAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objTapAt;
                toolContext2 = ctx;
                return ScreenContextKt.action(toolContext2, (ActionResult) obj);
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            case 3:
                int i = anonymousClass1.I$0;
                Integer y3 = (Integer) anonymousClass1.L$3;
                Integer x3 = (Integer) anonymousClass1.L$2;
                ctx = (ToolContext) anonymousClass1.L$1;
                Tap tap2 = (Tap) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                clicks = i;
                x = x3;
                objLastOrSnapshot = $result;
                tap = tap2;
                z = true;
                y = y3;
                ScreenSnapshot s2 = (ScreenSnapshot) objLastOrSnapshot;
                Intrinsics.checkNotNull(x);
                int px3 = ScreenSessionKt.toPx(x.intValue(), s2.getWidth());
                Intrinsics.checkNotNull(y);
                int px4 = ScreenSessionKt.toPx(y.intValue(), s2.getHeight());
                if (clicks == 0) {
                    z = false;
                }
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 4;
                objTapAt = tap.tapAt(ctx, px3, px4, z, anonymousClass1);
                if (objTapAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objTapAt;
                toolContext2 = ctx;
                return ScreenContextKt.action(toolContext2, (ActionResult) obj);
            case 4:
                toolContext2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                return ScreenContextKt.action(toolContext2, (ActionResult) obj);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.Tap$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: Tap.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "r", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.Tap$execute$2", f = "Tap.kt", i = {}, l = {79, 79}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ boolean $twice;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ToolContext toolContext, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
            this.$twice = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$ctx, this.$twice, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(Pair<String, String> pair, Continuation<? super ToolExecution> continuation) {
            return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            ToolContext toolContext;
            Object objTapRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Pair r = (Pair) this.L$0;
                    toolContext = this.$ctx;
                    if (this.$twice) {
                        ScreenPort screen = ScreenContextKt.getScreen(this.$ctx);
                        Intrinsics.checkNotNull(r);
                        this.L$0 = toolContext;
                        this.label = 1;
                        objTapRef = screen.doubleTapRef((String) r.getFirst(), (String) r.getSecond(), (Continuation) this);
                        if (objTapRef == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        ScreenPort screen2 = ScreenContextKt.getScreen(this.$ctx);
                        Intrinsics.checkNotNull(r);
                        this.L$0 = toolContext;
                        this.label = 2;
                        objTapRef = screen2.tapRef((String) r.getFirst(), (String) r.getSecond(), (Continuation) this);
                        if (objTapRef == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    $result = objTapRef;
                case 1:
                case 2:
                    ToolContext toolContext2 = (ToolContext) this.L$0;
                    ResultKt.throwOnFailure($result);
                    toolContext = toolContext2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return ScreenContextKt.action(toolContext, (ActionResult) $result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object tapAt(ToolContext ctx, int x, int y, boolean twice, Continuation<? super ActionResult> continuation) {
        ScreenPort screen = ScreenContextKt.getScreen(ctx);
        return twice ? screen.doubleTapXY(x, y, continuation) : screen.tapXY(x, y, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object tapLocated(String ref, String snapshotId, boolean z, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        C00171 c00171;
        Tap tap;
        boolean twice;
        Object objLocatedPixel;
        ToolContext ctx2;
        String ref2;
        Pair pair;
        Located info;
        String target;
        boolean twice2;
        String target2;
        Object objTapAt;
        Object obj;
        ToolContext toolContext;
        Located info2;
        ToolExecution r;
        if (continuation instanceof C00171) {
            c00171 = (C00171) continuation;
            if ((c00171.label & Integer.MIN_VALUE) != 0) {
                c00171.label -= Integer.MIN_VALUE;
            } else {
                c00171 = new C00171(continuation);
            }
        } else {
            c00171 = new C00171(continuation);
        }
        Object $result = c00171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00171.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                tap = this;
                twice = z;
                c00171.L$0 = tap;
                c00171.L$1 = ref;
                c00171.L$2 = ctx;
                c00171.Z$0 = twice;
                c00171.label = 1;
                objLocatedPixel = TapKt.locatedPixel(ctx, ref, snapshotId, c00171);
                if (objLocatedPixel == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                ref2 = ref;
                pair = (Pair) objLocatedPixel;
                if (pair == null) {
                    return ToolResultsKt.refExpired(Feedback.INSTANCE.get("located_stale"), "located_stale");
                }
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                info = (Located) ScreenContextKt.getLocatedInfo(ctx2).get(ref2);
                if (info != null) {
                    target = info.getTarget();
                } else {
                    target = null;
                }
                if (twice) {
                    twice2 = true;
                } else {
                    twice2 = false;
                }
                c00171.L$0 = info;
                c00171.L$1 = target;
                c00171.L$2 = ctx2;
                c00171.label = 2;
                target2 = target;
                objTapAt = tap.tapAt(ctx2, iIntValue, iIntValue2, twice2, c00171);
                if (objTapAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objTapAt;
                toolContext = ctx2;
                info2 = info;
                r = ScreenContextKt.action(toolContext, (ActionResult) obj);
                if (target2 != null || !Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    return r;
                }
                String[] strArr = new String[2];
                String str = Feedback.INSTANCE.get("located.unverified");
                if (!info2.getUnverified()) {
                    str = null;
                }
                strArr[0] = str;
                Object obj2 = r.getContent().get("hint");
                JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                strArr[1] = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                List hint = CollectionsKt.listOfNotNull(strArr);
                Map extra = MapsKt.plus(MapsKt.plus(MapsKt.mapOf(TuplesKt.to("located", JsonElementKt.JsonPrimitive(target2))), info2.getUnverified() ? MapsKt.mapOf(TuplesKt.to("unverifiedPoint", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) : MapsKt.emptyMap()), !hint.isEmpty() ? MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(hint, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)))) : MapsKt.emptyMap());
                return new ToolExecution(new JsonObject(MapsKt.plus(r.getContent(), extra)), (byte[]) null, r.getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            case 1:
                boolean twice3 = c00171.Z$0;
                ToolContext ctx3 = (ToolContext) c00171.L$2;
                ref2 = (String) c00171.L$1;
                Tap tap2 = (Tap) c00171.L$0;
                ResultKt.throwOnFailure($result);
                twice = twice3;
                ctx2 = ctx3;
                tap = tap2;
                objLocatedPixel = $result;
                pair = (Pair) objLocatedPixel;
                if (pair == null) {
                    return ToolResultsKt.refExpired(Feedback.INSTANCE.get("located_stale"), "located_stale");
                }
                int iIntValue3 = ((Number) pair.component1()).intValue();
                int iIntValue4 = ((Number) pair.component2()).intValue();
                info = (Located) ScreenContextKt.getLocatedInfo(ctx2).get(ref2);
                if (info != null) {
                    target = info.getTarget();
                } else {
                    target = null;
                }
                if (twice) {
                    twice2 = true;
                } else {
                    twice2 = false;
                }
                c00171.L$0 = info;
                c00171.L$1 = target;
                c00171.L$2 = ctx2;
                c00171.label = 2;
                target2 = target;
                objTapAt = tap.tapAt(ctx2, iIntValue3, iIntValue4, twice2, c00171);
                if (objTapAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objTapAt;
                toolContext = ctx2;
                info2 = info;
                r = ScreenContextKt.action(toolContext, (ActionResult) obj);
                if (target2 != null) {
                    break;
                }
                return r;
            case 2:
                toolContext = (ToolContext) c00171.L$2;
                String target3 = (String) c00171.L$1;
                info2 = (Located) c00171.L$0;
                ResultKt.throwOnFailure($result);
                target2 = target3;
                obj = $result;
                r = ScreenContextKt.action(toolContext, (ActionResult) obj);
                if (target2 != null) {
                    break;
                }
                return r;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String strRefTarget = TapKt.refTarget(o, r, ScreenContextKt.getLastSnapshot(ctx));
        if (strRefTarget != null) {
            return strRefTarget;
        }
        String strArgStr = EvidenceLogKt.argStr(o, "target");
        if (strArgStr != null) {
            return strArgStr;
        }
        return o.get("x") + "," + o.get("y");
    }
}
