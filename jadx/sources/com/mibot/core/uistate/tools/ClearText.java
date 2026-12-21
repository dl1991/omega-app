package com.mibot.core.uistate.tools;

import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: TextTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0096@¢\u0006\u0002\u0010*J\"\u0010+\u001a\u0004\u0018\u00010\u00112\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020%2\u0006\u0010(\u001a\u00020)H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u001b\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!¨\u0006/"}, d2 = {"Lcom/mibot/core/uistate/tools/ClearText;", "Lcom/mibot/core/uistate/tools/ScreenTool;", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClearText extends ScreenTool {
    private final boolean batchable;

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final String label;
    private final boolean logged;
    private final boolean reportsEffect;
    private final Risk risk;
    private final boolean routable;
    private final boolean showsScreenAfter;
    private final Verb verb;

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.ClearText$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.ClearText", f = "TextTools.kt", i = {0}, l = {171, 174, 175}, m = "execute", n = {"ctx"}, s = {"L$0"})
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
            return ClearText.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearText(ScreenFamily f) {
        super(f, "clear_text");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.ClearText;
        this.batchable = true;
        this.routable = f.getRoutable();
        this.label = "清空输入框";
        this.risk = Risk.Write;
        this.showsScreenAfter = true;
        this.reportsEffect = true;
        this.logged = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.tools.ClearText$$ExternalSyntheticLambda0
            public final Object invoke() {
                return ClearText.def_delegate$lambda$0(this.f$0);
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
    public static final ToolDef def_delegate$lambda$0(ClearText this$0) {
        return new ToolDef(this$0.getName(), this$0.describe(new Pair[0]), MapsKt.plus(MapsKt.mapOf(new Pair[]{TuplesKt.to("ref", ToolDefKt.str$default("Element ref such as @e3 from the latest read of this screen; must be paired with its snapshotId.", (List) null, 2, (Object) null)), TuplesKt.to("snapshotId", ToolDefKt.str$default("snapshotId of the screen read that produced the ref. A mismatch returns ref_expired.", (List) null, 2, (Object) null))}), TextToolsKt.POINT_ARGS), (List) null, 8, (DefaultConstructorMarker) null);
    }

    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        Object objAim;
        FieldAim target;
        ToolExecution failed;
        Object objWithPortRef;
        Object objClearAt;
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
                anonymousClass1.L$0 = ctx;
                anonymousClass1.label = 1;
                objAim = TextToolsKt.aim(a, ctx, anonymousClass1);
                if (objAim == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Pair pair = (Pair) objAim;
                target = (FieldAim) pair.component1();
                failed = (ToolExecution) pair.component2();
                if (failed != null) {
                    return failed;
                }
                if (target instanceof FieldAim.Point) {
                    Intrinsics.checkNotNull(target, "null cannot be cast to non-null type com.mibot.core.uistate.tools.FieldAim.Ref");
                    Pair<String, String> ref = ((FieldAim.Ref) target).getRef();
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(ctx, null);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 3;
                    objWithPortRef = ScreenContextKt.withPortRef(ctx, ref, anonymousClass3, anonymousClass1);
                    if (objWithPortRef == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithPortRef;
                }
                ScreenPort screen = ScreenContextKt.getScreen(ctx);
                int x = ((FieldAim.Point) target).getX();
                int y = ((FieldAim.Point) target).getY();
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = target;
                anonymousClass1.L$2 = ctx;
                anonymousClass1.label = 2;
                objClearAt = screen.clearAt(x, y, anonymousClass1);
                if (objClearAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext = ctx;
                return TextToolsKt.located(toolContext, target, ScreenContextKt.action(ctx, (ActionResult) objClearAt));
            case 1:
                ToolContext ctx2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ctx = ctx2;
                objAim = $result;
                Pair pair2 = (Pair) objAim;
                target = (FieldAim) pair2.component1();
                failed = (ToolExecution) pair2.component2();
                if (failed != null) {
                    return failed;
                }
                if (target instanceof FieldAim.Point) {
                    Intrinsics.checkNotNull(target, "null cannot be cast to non-null type com.mibot.core.uistate.tools.FieldAim.Ref");
                    Pair<String, String> ref2 = ((FieldAim.Ref) target).getRef();
                    AnonymousClass3 anonymousClass4 = new AnonymousClass3(ctx, null);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 3;
                    objWithPortRef = ScreenContextKt.withPortRef(ctx, ref2, anonymousClass4, anonymousClass1);
                    if (objWithPortRef == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithPortRef;
                }
                ScreenPort screen2 = ScreenContextKt.getScreen(ctx);
                int x2 = ((FieldAim.Point) target).getX();
                int y2 = ((FieldAim.Point) target).getY();
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = target;
                anonymousClass1.L$2 = ctx;
                anonymousClass1.label = 2;
                objClearAt = screen2.clearAt(x2, y2, anonymousClass1);
                if (objClearAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext = ctx;
                return TextToolsKt.located(toolContext, target, ScreenContextKt.action(ctx, (ActionResult) objClearAt));
            case 2:
                ToolContext toolContext2 = (ToolContext) anonymousClass1.L$2;
                FieldAim fieldAim = (FieldAim) anonymousClass1.L$1;
                toolContext = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                target = fieldAim;
                ctx = toolContext2;
                objClearAt = $result;
                return TextToolsKt.located(toolContext, target, ScreenContextKt.action(ctx, (ActionResult) objClearAt));
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.ClearText$execute$3, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/tool/ToolExecution;", "r", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.ClearText$execute$3", f = "TextTools.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ToolContext toolContext, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.$ctx, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invoke(Pair<String, String> pair, Continuation<? super ToolExecution> continuation) {
            return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            ToolContext toolContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Pair r = (Pair) this.L$0;
                    toolContext = this.$ctx;
                    ScreenPort screen = ScreenContextKt.getScreen(this.$ctx);
                    String str = r != null ? (String) r.getFirst() : null;
                    String str2 = r != null ? (String) r.getSecond() : null;
                    this.L$0 = toolContext;
                    this.label = 1;
                    Object objClearText = screen.clearText(str, str2, (Continuation) this);
                    if (objClearText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objClearText;
                    break;
                case 1:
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

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String strRefTarget = TapKt.refTarget(o, r, ScreenContextKt.getLastSnapshot(ctx));
        return strRefTarget == null ? TextToolsKt.pointTarget(o) : strRefTarget;
    }
}
