package com.mibot.core.uistate.tools;

import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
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
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.Verification;
import java.util.List;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: TextTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.JD\u0010/\u001a\u00020)2\u0006\u0010,\u001a\u00020-2\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u000b2\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020504\u0012\u0006\u0012\u0004\u0018\u00010603H\u0082@¢\u0006\u0002\u00107J\"\u00108\u001a\u0004\u0018\u00010\u00112\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0016J\u001a\u0010<\u001a\u0004\u0018\u00010\u00112\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020)H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u001b\u0010\"\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u0006="}, d2 = {"Lcom/mibot/core/uistate/tools/TypeText;", "Lcom/mibot/core/uistate/tools/ScreenTool;", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "gateTarget", "Lcom/mibot/core/risk/GateTarget;", "getGateTarget", "()Lcom/mibot/core/risk/GateTarget;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeInto", "text", "enter", "type", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/mibot/core/uistate/ActionResult;", "", "(Lcom/mibot/core/tool/ToolContext;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "logTyped", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TypeText extends ScreenTool {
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

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.TypeText$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.TypeText", f = "TextTools.kt", i = {0, 0, 0, 0}, l = {108, 111, 112}, m = "execute", n = {"this", "ctx", "text", "enter"}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TypeText.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.TypeText$typeInto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.TypeText", f = "TextTools.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {118, 130}, m = "typeInto", n = {"ctx", "text", "screen", "enter", "ctx", "text", "typed", "v", "switched", "enter", "pressEnter"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0"})
    static final class C00181 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00181(Continuation<? super C00181> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TypeText.this.typeInto(null, null, false, null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeText(ScreenFamily f) {
        super(f, "type_text");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.TypeText;
        this.batchable = true;
        this.routable = f.getRoutable();
        this.label = "输入文字";
        this.risk = Risk.External;
        this.gateTarget = GateTarget.Enter;
        this.showsScreenAfter = true;
        this.reportsEffect = true;
        this.logged = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.tools.TypeText$$ExternalSyntheticLambda1
            public final Object invoke() {
                return TypeText.def_delegate$lambda$1(this.f$0);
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
    public static final ToolDef def_delegate$lambda$1(TypeText this$0) {
        String name = this$0.getName();
        String strDescribe = this$0.describe(new Pair[0]);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "type", "string");
        JsonElementBuildersKt.put(builder$iv, "description", "Text to enter, 1-10000 characters.");
        JsonElementBuildersKt.put(builder$iv, "minLength", (Number) 1);
        JsonElementBuildersKt.put(builder$iv, "maxLength", (Number) 10000);
        Unit unit = Unit.INSTANCE;
        return new ToolDef(name, strDescribe, MapsKt.plus(MapsKt.mapOf(new Pair[]{TuplesKt.to("text", builder$iv.build()), TuplesKt.to("pressEnter", ToolDefKt.bool("Press Enter after typing (default false).")), TuplesKt.to("ref", ToolDefKt.str$default("Element ref such as @e3 from the latest read of this screen; must be paired with its snapshotId.", (List) null, 2, (Object) null)), TuplesKt.to("snapshotId", ToolDefKt.str$default("snapshotId of the screen read that produced the ref. A mismatch returns ref_expired.", (List) null, 2, (Object) null)), TuplesKt.to("element", ToolDefKt.str$default("Instead of ref+snapshotId: the input field's label, accessible name or placeholder, as shown on the screen. It must match exactly one input field on the screen right now.", (List) null, 2, (Object) null)), TuplesKt.to("role", ToolDefKt.str$default(TapKt.DESCRIBE_ROLE, (List) null, 2, (Object) null))}), TextToolsKt.POINT_ARGS), CollectionsKt.listOf("text"));
    }

    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:23:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        Object objAim;
        TypeText typeText;
        String text;
        boolean enter;
        ToolContext ctx2;
        FieldAim target;
        ToolExecution failed;
        boolean z;
        Object objWithPortRef;
        boolean z2;
        Object objTypeInto;
        ToolContext toolContext;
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
                if (Args.str$default(a, "element", 0, 0, 6, (Object) null) != null) {
                    throw new ArgError("element", "could not be resolved to an input field here; use ref+snapshotId");
                }
                String text2 = Args.str$default(a, "text", 0, 10000, 2, (Object) null);
                Intrinsics.checkNotNull(text2);
                boolean enter2 = a.bool("pressEnter", false);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.L$2 = text2;
                anonymousClass1.Z$0 = enter2;
                anonymousClass1.label = 1;
                objAim = TextToolsKt.aim(a, ctx, anonymousClass1);
                if (objAim == coroutine_suspended) {
                    return coroutine_suspended;
                }
                typeText = this;
                text = text2;
                enter = enter2;
                ctx2 = ctx;
                Pair pair = (Pair) objAim;
                target = (FieldAim) pair.component1();
                failed = (ToolExecution) pair.component2();
                if (failed != null) {
                    return failed;
                }
                if (target instanceof FieldAim.Point) {
                    if (enter) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(ctx2, target, text, null);
                    anonymousClass1.L$0 = ctx2;
                    anonymousClass1.L$1 = target;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    objTypeInto = typeText.typeInto(ctx2, text, z2, anonymousClass3, anonymousClass1);
                    if (objTypeInto == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    toolContext = ctx2;
                    return TextToolsKt.located(toolContext, target, (ToolExecution) objTypeInto);
                }
                Intrinsics.checkNotNull(target, "null cannot be cast to non-null type com.mibot.core.uistate.tools.FieldAim.Ref");
                Pair<String, String> ref = ((FieldAim.Ref) target).getRef();
                if (enter) {
                    z = true;
                } else {
                    z = false;
                }
                AnonymousClass4 anonymousClass4 = typeText.new AnonymousClass4(ctx2, text, z, null);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                objWithPortRef = ScreenContextKt.withPortRef(ctx2, ref, anonymousClass4, anonymousClass1);
                if (objWithPortRef == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithPortRef;
            case 1:
                enter = anonymousClass1.Z$0;
                String text3 = (String) anonymousClass1.L$2;
                ToolContext ctx3 = (ToolContext) anonymousClass1.L$1;
                TypeText typeText2 = (TypeText) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                text = text3;
                ctx2 = ctx3;
                typeText = typeText2;
                objAim = $result;
                Pair pair2 = (Pair) objAim;
                target = (FieldAim) pair2.component1();
                failed = (ToolExecution) pair2.component2();
                if (failed != null) {
                    return failed;
                }
                if (target instanceof FieldAim.Point) {
                    if (enter) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    AnonymousClass3 anonymousClass5 = new AnonymousClass3(ctx2, target, text, null);
                    anonymousClass1.L$0 = ctx2;
                    anonymousClass1.L$1 = target;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    objTypeInto = typeText.typeInto(ctx2, text, z2, anonymousClass5, anonymousClass1);
                    if (objTypeInto == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    toolContext = ctx2;
                    return TextToolsKt.located(toolContext, target, (ToolExecution) objTypeInto);
                }
                Intrinsics.checkNotNull(target, "null cannot be cast to non-null type com.mibot.core.uistate.tools.FieldAim.Ref");
                Pair<String, String> ref2 = ((FieldAim.Ref) target).getRef();
                if (enter) {
                    z = true;
                } else {
                    z = false;
                }
                AnonymousClass4 anonymousClass6 = typeText.new AnonymousClass4(ctx2, text, z, null);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                objWithPortRef = ScreenContextKt.withPortRef(ctx2, ref2, anonymousClass6, anonymousClass1);
                if (objWithPortRef == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithPortRef;
            case 2:
                FieldAim fieldAim = (FieldAim) anonymousClass1.L$1;
                toolContext = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                target = fieldAim;
                objTypeInto = $result;
                return TextToolsKt.located(toolContext, target, (ToolExecution) objTypeInto);
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.TypeText$execute$3, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.TypeText$execute$3", f = "TextTools.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ FieldAim $target;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ToolContext toolContext, FieldAim fieldAim, String str, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$ctx = toolContext;
            this.$target = fieldAim;
            this.$text = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$ctx, this.$target, this.$text, continuation);
        }

        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objTypeAt = ScreenContextKt.getScreen(this.$ctx).typeAt(((FieldAim.Point) this.$target).getX(), ((FieldAim.Point) this.$target).getY(), this.$text, (Continuation) this);
                    return objTypeAt == coroutine_suspended ? coroutine_suspended : objTypeAt;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.TypeText$execute$4, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "ref", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.TypeText$execute$4", f = "TextTools.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ boolean $enter;
        final /* synthetic */ String $text;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(ToolContext toolContext, String str, boolean z, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
            this.$text = str;
            this.$enter = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass4 = TypeText.this.new AnonymousClass4(this.$ctx, this.$text, this.$enter, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        public final Object invoke(Pair<String, String> pair, Continuation<? super ToolExecution> continuation) {
            return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.core.uistate.tools.TypeText$execute$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: TextTools.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.core.uistate.tools.TypeText$execute$4$1", f = "TextTools.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
            final /* synthetic */ ToolContext $ctx;
            final /* synthetic */ Pair<String, String> $ref;
            final /* synthetic */ String $text;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ToolContext toolContext, Pair<String, String> pair, String str, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$ctx = toolContext;
                this.$ref = pair;
                this.$text = str;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$ctx, this.$ref, this.$text, continuation);
            }

            public final Object invoke(Continuation<? super ActionResult> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        ScreenPort screen = ScreenContextKt.getScreen(this.$ctx);
                        Pair<String, String> pair = this.$ref;
                        String str = pair != null ? (String) pair.getFirst() : null;
                        Pair<String, String> pair2 = this.$ref;
                        String str2 = pair2 != null ? (String) pair2.getSecond() : null;
                        this.label = 1;
                        Object objTypeText = screen.typeText(str, str2, this.$text, (Continuation) this);
                        return objTypeText == coroutine_suspended ? coroutine_suspended : objTypeText;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Pair ref = (Pair) this.L$0;
                    this.label = 1;
                    Object objTypeInto = TypeText.this.typeInto(this.$ctx, this.$text, this.$enter, new AnonymousClass1(this.$ctx, ref, this.$text, null), (Continuation) this);
                    return objTypeInto == coroutine_suspended ? coroutine_suspended : objTypeInto;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0093  */
    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:32:0x010f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0112  */
    /* JADX WARN: Code duplicated, block: B:36:0x012b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x012c  */
    /* JADX WARN: Code duplicated, block: B:40:0x013a  */
    /* JADX WARN: Code duplicated, block: B:42:0x013f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0148  */
    /* JADX WARN: Code duplicated, block: B:46:0x014f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0151  */
    /* JADX WARN: Code duplicated, block: B:49:0x0154  */
    /* JADX WARN: Code duplicated, block: B:50:0x0156  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object typeInto(ToolContext ctx, String text, boolean enter, Function1<? super Continuation<? super ActionResult>, ? extends Object> function1, Continuation<? super ToolExecution> continuation) {
        C00181 c00181;
        ScreenPort screen;
        Object objInvoke;
        ToolContext ctx2;
        final String text2;
        boolean enter2;
        ActionResult typed;
        Verification v;
        String switched;
        int i;
        final Verification verification;
        ActionResult typed2;
        String switched2;
        Object objPressKey;
        int i2;
        Verification v2;
        String switched3;
        ToolContext ctx3;
        String text3;
        final boolean z;
        final boolean z2;
        ActionResult k;
        if (continuation instanceof C00181) {
            c00181 = (C00181) continuation;
            if ((c00181.label & Integer.MIN_VALUE) != 0) {
                c00181.label -= Integer.MIN_VALUE;
            } else {
                c00181 = new C00181(continuation);
            }
        } else {
            c00181 = new C00181(continuation);
        }
        Object $result = c00181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00181.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                screen = ScreenContextKt.getScreen(ctx);
                c00181.L$0 = ctx;
                c00181.L$1 = text;
                c00181.L$2 = screen;
                c00181.Z$0 = enter;
                c00181.label = 1;
                objInvoke = function1.invoke(c00181);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                text2 = text;
                enter2 = enter;
                typed = (ActionResult) objInvoke;
                if (!(typed instanceof ActionResult.Ok)) {
                    return ScreenContextKt.action(ctx2, typed);
                }
                v = ((ActionResult.Ok) typed).getVerification();
                if (v == Verification.MISMATCH) {
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(builder$iv, "error", "action_not_applied");
                    JsonElementBuildersKt.put(builder$iv, "verification", v.getWire());
                    JsonElementBuildersKt.put(builder$iv, "message", Feedback.INSTANCE.get("type.not_applied"));
                    JsonElementBuildersKt.put(builder$iv, "recoverable", Boxing.boxBoolean(true));
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                }
                switched = ((ActionResult.Ok) typed).getAppSwitched();
                if (enter2 || v == Verification.UNKNOWN || switched != null) {
                    i = 0;
                } else {
                    i = 1;
                }
                if (i != 0) {
                    c00181.L$0 = ctx2;
                    c00181.L$1 = text2;
                    c00181.L$2 = typed;
                    c00181.L$3 = v;
                    c00181.L$4 = switched;
                    c00181.Z$0 = enter2;
                    c00181.I$0 = i;
                    c00181.label = 2;
                    objPressKey = screen.pressKey(66, c00181);
                    if (objPressKey == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    String str = text2;
                    v2 = v;
                    switched3 = switched;
                    ctx3 = ctx2;
                    text3 = str;
                    k = (ActionResult) objPressKey;
                    if (!(k instanceof ActionResult.Ok)) {
                        return ScreenContextKt.action(ctx3, k);
                    }
                    i = i2;
                    switched2 = switched3;
                    typed2 = typed;
                    String str2 = text3;
                    verification = v2;
                    text2 = str2;
                } else {
                    verification = v;
                    typed2 = typed;
                    switched2 = switched;
                }
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (enter2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                final ActionResult actionResult = typed2;
                final String str3 = switched2;
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.tools.TypeText$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return TypeText.typeInto$lambda$11(text2, z, actionResult, verification, z2, str3, (JsonObjectBuilder) obj);
                    }
                }), (byte[]) null, ((ActionResult.Ok) typed2).getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            case 1:
                enter2 = c00181.Z$0;
                ScreenPort screen2 = (ScreenPort) c00181.L$2;
                text2 = (String) c00181.L$1;
                ToolContext ctx4 = (ToolContext) c00181.L$0;
                ResultKt.throwOnFailure($result);
                screen = screen2;
                ctx2 = ctx4;
                objInvoke = $result;
                typed = (ActionResult) objInvoke;
                if (!(typed instanceof ActionResult.Ok)) {
                    return ScreenContextKt.action(ctx2, typed);
                }
                v = ((ActionResult.Ok) typed).getVerification();
                if (v == Verification.MISMATCH) {
                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv2, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(builder$iv2, "error", "action_not_applied");
                    JsonElementBuildersKt.put(builder$iv2, "verification", v.getWire());
                    JsonElementBuildersKt.put(builder$iv2, "message", Feedback.INSTANCE.get("type.not_applied"));
                    JsonElementBuildersKt.put(builder$iv2, "recoverable", Boxing.boxBoolean(true));
                    return new ToolExecution(builder$iv2.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                }
                switched = ((ActionResult.Ok) typed).getAppSwitched();
                if (enter2) {
                    i = 0;
                } else {
                    i = 0;
                }
                if (i != 0) {
                    c00181.L$0 = ctx2;
                    c00181.L$1 = text2;
                    c00181.L$2 = typed;
                    c00181.L$3 = v;
                    c00181.L$4 = switched;
                    c00181.Z$0 = enter2;
                    c00181.I$0 = i;
                    c00181.label = 2;
                    objPressKey = screen.pressKey(66, c00181);
                    if (objPressKey == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    String str4 = text2;
                    v2 = v;
                    switched3 = switched;
                    ctx3 = ctx2;
                    text3 = str4;
                    k = (ActionResult) objPressKey;
                    if (!(k instanceof ActionResult.Ok)) {
                        return ScreenContextKt.action(ctx3, k);
                    }
                    i = i2;
                    switched2 = switched3;
                    typed2 = typed;
                    String str5 = text3;
                    verification = v2;
                    text2 = str5;
                } else {
                    verification = v;
                    typed2 = typed;
                    switched2 = switched;
                }
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (enter2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                final ActionResult actionResult2 = typed2;
                final String str6 = switched2;
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.tools.TypeText$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return TypeText.typeInto$lambda$11(text2, z, actionResult2, verification, z2, str6, (JsonObjectBuilder) obj);
                    }
                }), (byte[]) null, ((ActionResult.Ok) typed2).getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            case 2:
                i2 = c00181.I$0;
                enter2 = c00181.Z$0;
                switched3 = (String) c00181.L$4;
                v2 = (Verification) c00181.L$3;
                typed = (ActionResult) c00181.L$2;
                String text4 = (String) c00181.L$1;
                ToolContext ctx5 = (ToolContext) c00181.L$0;
                ResultKt.throwOnFailure($result);
                ctx3 = ctx5;
                text3 = text4;
                objPressKey = $result;
                k = (ActionResult) objPressKey;
                if (!(k instanceof ActionResult.Ok)) {
                    return ScreenContextKt.action(ctx3, k);
                }
                i = i2;
                switched2 = switched3;
                typed2 = typed;
                String str7 = text3;
                verification = v2;
                text2 = str7;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (enter2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                final ActionResult actionResult3 = typed2;
                final String str8 = switched2;
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.tools.TypeText$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return TypeText.typeInto$lambda$11(text2, z, actionResult3, verification, z2, str8, (JsonObjectBuilder) obj);
                    }
                }), (byte[]) null, ((ActionResult.Ok) typed2).getChanged(), (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4090, (DefaultConstructorMarker) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit typeInto$lambda$11(String $text, boolean $pressEnter, ActionResult $typed, Verification $v, boolean $enter, String $switched, JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "typed", Integer.valueOf($text.length()));
        JsonElementBuildersKt.put($this$okObj, "pressedEnter", Boolean.valueOf($pressEnter));
        JsonElementBuildersKt.put($this$okObj, "secret", Boolean.valueOf(((ActionResult.Ok) $typed).getSecret()));
        if (((ActionResult.Ok) $typed).getRelocated()) {
            JsonElementBuildersKt.put($this$okObj, "relocated", true);
        }
        String it = ((ActionResult.Ok) $typed).getRelocatedTo();
        String str = null;
        if (it != null) {
            if (!((ActionResult.Ok) $typed).getRelocated()) {
                it = null;
            }
            if (it != null) {
                JsonElementBuildersKt.put($this$okObj, "relocatedTo", it);
            }
        }
        if ($v != null) {
            JsonElementBuildersKt.put($this$okObj, "verification", $v.getWire());
        }
        if ($enter && !$pressEnter) {
            JsonElementBuildersKt.put($this$okObj, "enterSkipped", true);
        }
        if ($switched != null) {
            JsonElementBuildersKt.put($this$okObj, "app_switched", $switched);
        }
        String[] strArr = new String[3];
        strArr[0] = ((ActionResult.Ok) $typed).getHint();
        Feedback feedback = Feedback.INSTANCE;
        String str2 = $enter ? feedback.format("type.unverified_enter", new Pair[]{TuplesKt.to("unverified", Feedback.INSTANCE.get("type.unverified"))}) : feedback.get("type.unverified");
        if (!($v == Verification.UNKNOWN)) {
            str2 = null;
        }
        strArr[1] = str2;
        if ($switched != null) {
            String h = ToolResultsKt.switchHint($switched, ((ActionResult.Ok) $typed).getSwitchedByTarget());
            str = $enter ? Feedback.INSTANCE.format("type.switched_enter", new Pair[]{TuplesKt.to("switch", h)}) : h;
        }
        strArr[2] = str;
        List hints = CollectionsKt.listOfNotNull(strArr);
        if (!hints.isEmpty()) {
            JsonElementBuildersKt.put($this$okObj, "hint", CollectionsKt.joinToString$default(hints, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        return Unit.INSTANCE;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String strRefTarget = TapKt.refTarget(o, r, ScreenContextKt.getLastSnapshot(ctx));
        return strRefTarget == null ? TextToolsKt.pointTarget(o) : strRefTarget;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public String logTyped(JsonObject o, ToolExecution r) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        String it = EvidenceLogKt.argStr(o, "text");
        if (it == null) {
            return null;
        }
        if (!Intrinsics.areEqual(r.getContent().get("secret"), JsonElementKt.JsonPrimitive(false))) {
            it = null;
        }
        if (it == null) {
            return null;
        }
        return "「" + StringsKt.take(it, 40) + "」";
    }
}
