package com.mibot.core.uistate.tools;

import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.ArgsKt;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.uistate.Located;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenSessionKt;
import com.mibot.core.uistate.ScreenSnapshot;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: TextTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a.\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u000e\u001a\"\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\tH\u0002\u001a\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0005H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"KEYCODE_ENTER", "", "POINT_ARGS", "", "", "Lkotlinx/serialization/json/JsonObject;", "aim", "Lkotlin/Pair;", "Lcom/mibot/core/uistate/tools/FieldAim;", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "located", "r", "pointTarget", "o", "core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TextToolsKt {
    private static final int KEYCODE_ENTER = 66;
    private static final Map<String, JsonObject> POINT_ARGS = MapsKt.mapOf(new Pair[]{TuplesKt.to("x", ToolDefKt.int("Instead of a ref: the input box's point (e.g. a visibleText center), tapped before typing. Normalized 0-999 (0,0 is top-left, 999,999 is bottom-right) over the latest screen.", 0, 999)), TuplesKt.to("y", ToolDefKt.int("Normalized 0-999 (0,0 is top-left, 999,999 is bottom-right) over the latest screen.", 0, 999))});

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.TextToolsKt$aim$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.TextToolsKt", f = "TextTools.kt", i = {0, 1, 1}, l = {65, 69}, m = "aim", n = {"ref", "x", "y"}, s = {"L$0", "L$0", "L$1"})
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
            return TextToolsKt.aim(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:44:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object aim(Args a, ToolContext ctx, Continuation<? super Pair<? extends FieldAim, ToolExecution>> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        Pair ref;
        Integer x;
        Integer y;
        boolean z;
        Object objLastOrSnapshot;
        Object objLocatedPixel;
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
                ref = a.ref(true);
                String str = "x";
                x = a.coord("x");
                y = a.coord("y");
                if (ref != null && (x != null || y != null)) {
                    throw new ArgError("x", "give either ref+snapshotId or x+y, not both");
                }
                boolean z2 = false;
                if (x == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (y == null) {
                    z2 = true;
                }
                if (z != z2) {
                    if (x != null) {
                        str = "y";
                    }
                    throw new ArgError(str, "x and y go together");
                }
                if (ref != null && ArgsKt.getLOCATED_REF().matches((CharSequence) ref.getFirst())) {
                    String str2 = (String) ref.getFirst();
                    String str3 = (String) ref.getSecond();
                    anonymousClass1.L$0 = ref;
                    anonymousClass1.label = 1;
                    objLocatedPixel = TapKt.locatedPixel(ctx, str2, str3, anonymousClass1);
                    if (objLocatedPixel == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Pair p = (Pair) objLocatedPixel;
                    return p == null ? TuplesKt.to((Object) null, ToolResultsKt.refExpired(Feedback.INSTANCE.get("located_stale"), "located_stale")) : TuplesKt.to(new FieldAim.Point(((Number) p.getFirst()).intValue(), ((Number) p.getSecond()).intValue(), (String) ref.getFirst()), (Object) null);
                }
                if (x != null && y != null) {
                    anonymousClass1.L$0 = x;
                    anonymousClass1.L$1 = y;
                    anonymousClass1.label = 2;
                    objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(ctx, anonymousClass1);
                    if (objLastOrSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ScreenSnapshot s = (ScreenSnapshot) objLastOrSnapshot;
                    return TuplesKt.to(new FieldAim.Point(ScreenSessionKt.toPx(x.intValue(), s.getWidth()), ScreenSessionKt.toPx(y.intValue(), s.getHeight()), null), (Object) null);
                }
                return TuplesKt.to(new FieldAim.Ref(ref), (Object) null);
            case 1:
                Pair ref2 = (Pair) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ref = ref2;
                objLocatedPixel = $result;
                Pair p2 = (Pair) objLocatedPixel;
                if (p2 == null) {
                }
            case 2:
                y = (Integer) anonymousClass1.L$1;
                Integer x2 = (Integer) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                x = x2;
                objLastOrSnapshot = $result;
                ScreenSnapshot s2 = (ScreenSnapshot) objLastOrSnapshot;
                return TuplesKt.to(new FieldAim.Point(ScreenSessionKt.toPx(x.intValue(), s2.getWidth()), ScreenSessionKt.toPx(y.intValue(), s2.getHeight()), null), (Object) null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution located(ToolContext ctx, FieldAim aim, ToolExecution r) {
        String ref;
        Located info;
        FieldAim.Point point = aim instanceof FieldAim.Point ? (FieldAim.Point) aim : null;
        if (point == null || (ref = point.getLocated()) == null || (info = (Located) ScreenContextKt.getLocatedInfo(ctx).get(ref)) == null) {
            return r;
        }
        Pair[] pairArr = new Pair[2];
        String it = info.getTarget();
        pairArr[0] = it != null ? TuplesKt.to("located", JsonElementKt.JsonPrimitive(it)) : null;
        pairArr[1] = info.getUnverified() ? TuplesKt.to("unverifiedPoint", JsonElementKt.JsonPrimitive(true)) : null;
        List extra = CollectionsKt.listOfNotNull(pairArr);
        return extra.isEmpty() ? r : ToolExecution.with$default(r, new JsonObject(MapsKt.plus(r.getContent(), extra)), (Boolean) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 1022, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String pointTarget(JsonObject o) {
        JsonElement x = (JsonElement) o.get("x");
        if (x == null) {
            return null;
        }
        return x + "," + o.get("y");
    }
}
