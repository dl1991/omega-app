package com.mibot.core.uistate.tools;

import com.mibot.core.tool.Args;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.Located;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.vision.LocateResult;
import com.mibot.core.vision.Locator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: VisionTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/mibot/core/uistate/tools/FindVisually;", "Lcom/mibot/core/uistate/tools/ScreenTool;", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "yieldsToSteer", "", "getYieldsToSteer", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "usable", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FindVisually extends ScreenTool {

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final Risk risk;
    private final Verb verb;
    private final boolean yieldsToSteer;

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.FindVisually$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: VisionTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.FindVisually", f = "VisionTools.kt", i = {0, 0, 0}, l = {86}, m = "execute", n = {"ctx", "target", "text"}, s = {"L$0", "L$1", "L$2"})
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
            return FindVisually.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindVisually(ScreenFamily f) {
        super(f, "find_visually");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.FindVisually;
        this.risk = Risk.Read;
        this.yieldsToSteer = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.tools.FindVisually$$ExternalSyntheticLambda0
            public final Object invoke() {
                return FindVisually.def_delegate$lambda$0(this.f$0);
            }
        });
    }

    public Verb getVerb() {
        return this.verb;
    }

    public Risk getRisk() {
        return this.risk;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public boolean getYieldsToSteer() {
        return this.yieldsToSteer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolDef def_delegate$lambda$0(FindVisually this$0) {
        return new ToolDef(this$0.getName(), this$0.describe(new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("target", ToolDefKt.str$default("What the element is, e.g. the search icon at the top right. 1-120 characters.", (List) null, 2, (Object) null)), TuplesKt.to("text", ToolDefKt.str$default("The element's exact on-screen label, if it has one. 1-60 characters.", (List) null, 2, (Object) null))}), CollectionsKt.listOf("target"));
    }

    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    protected boolean usable(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getConfig().getVision() != null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args a, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        ToolContext ctx;
        String target;
        Object objLocate;
        String text;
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
                target = Args.str$default(a, "target", 0, 120, 2, (Object) null);
                Intrinsics.checkNotNull(target);
                String text2 = Args.str$default(a, "text", 0, 60, 2, (Object) null);
                Locator locator = ScreenContextKt.getLocator(ctx);
                Intrinsics.checkNotNull(locator);
                String string = text2 != null ? StringsKt.trim(text2).toString() : null;
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = target;
                anonymousClass1.L$2 = text2;
                anonymousClass1.label = 1;
                objLocate = locator.locate(target, string, anonymousClass1);
                if (objLocate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                text = text2;
                break;
                break;
            case 1:
                text = (String) anonymousClass1.L$2;
                target = (String) anonymousClass1.L$1;
                ctx = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objLocate = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        final LocateResult.Found found = (LocateResult) objLocate;
        if (found instanceof LocateResult.NotFound) {
            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.uistate.tools.FindVisually$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return FindVisually.execute$lambda$1(found, (JsonObjectBuilder) obj);
                }
            });
        }
        if (!(found instanceof LocateResult.Found)) {
            throw new NoWhenBranchMatchedException();
        }
        ScreenContextKt.getLocatedInfo(ctx).put(found.getRef(), new Located(target, text != null ? StringsKt.trim(text).toString() : null, found.getSeen(), found.getUnverified()));
        return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.uistate.tools.FindVisually$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return FindVisually.execute$lambda$5(found, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$1(LocateResult $r, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "found", false);
        JsonElementBuildersKt.put($this$ok, "reason", ((LocateResult.NotFound) $r).getReason());
        JsonElementBuildersKt.put($this$ok, "message", ((LocateResult.NotFound) $r).getMessage());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$5(LocateResult $r, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "found", true);
        JsonElementBuildersKt.put($this$ok, "ref", ((LocateResult.Found) $r).getRef());
        JsonElementBuildersKt.put($this$ok, "snapshotId", ((LocateResult.Found) $r).getSnapshotId());
        JsonElementBuildersKt.put($this$ok, "x", Integer.valueOf(((LocateResult.Found) $r).getX()));
        JsonElementBuildersKt.put($this$ok, "y", Integer.valueOf(((LocateResult.Found) $r).getY()));
        int[] b = ((LocateResult.Found) $r).getBox();
        if (b != null) {
            Collection destination$iv$iv = new ArrayList(b.length);
            for (int item$iv$iv : b) {
                Number p0 = Integer.valueOf(item$iv$iv);
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
            }
            $this$ok.put("box", new JsonArray((List) destination$iv$iv));
        }
        String it = ((LocateResult.Found) $r).getSeen();
        if (it != null) {
            JsonElementBuildersKt.put($this$ok, "seen", it);
        }
        JsonElementBuildersKt.put($this$ok, "source", ((LocateResult.Found) $r).getSource());
        if (((LocateResult.Found) $r).getUnverified()) {
            JsonElementBuildersKt.put($this$ok, "unverified", true);
        }
        String it2 = ((LocateResult.Found) $r).getNote();
        if (it2 != null) {
            JsonElementBuildersKt.put($this$ok, "note", it2);
        }
        return Unit.INSTANCE;
    }
}
