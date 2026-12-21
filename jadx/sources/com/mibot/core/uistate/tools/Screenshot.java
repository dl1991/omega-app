package com.mibot.core.uistate.tools;

import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSessionKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.visual.Recall;
import com.mibot.core.visual.Shots;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ReadTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010 R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/mibot/core/uistate/tools/Screenshot;", "Lcom/mibot/core/uistate/tools/ScreenTool;", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "usable", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Screenshot extends ScreenTool {

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final String label;
    private final Risk risk;
    private final Verb verb;

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.Screenshot$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.Screenshot", f = "ReadTools.kt", i = {0, 0, 1, 1}, l = {58, 62, 64}, m = "execute", n = {"ctx", "screen", "ctx", "screen"}, s = {"L$0", "L$1", "L$0", "L$1"})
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
            return Screenshot.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Screenshot(ScreenFamily f) {
        super(f, "screenshot");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Screenshot;
        this.label = "截图";
        this.risk = Risk.Read;
        this.def = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.tools.Screenshot$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Screenshot.def_delegate$lambda$0(this.f$0);
            }
        });
    }

    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    public String getLabel() {
        return this.label;
    }

    public Risk getRisk() {
        return this.risk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolDef def_delegate$lambda$0(Screenshot this$0) {
        return new ToolDef(this$0.getName(), this$0.describe(new Pair[0]), (Map) null, (List) null, 12, (DefaultConstructorMarker) null);
    }

    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    protected boolean usable(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getConfig().getVisionEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:23:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0100  */
    /* JADX WARN: Code duplicated, block: B:35:0x0109  */
    /* JADX WARN: Code duplicated, block: B:37:0x0117  */
    /* JADX WARN: Code duplicated, block: B:39:0x0129  */
    /* JADX WARN: Code duplicated, block: B:40:0x012f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0132  */
    /* JADX WARN: Code duplicated, block: B:44:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object execute(Args args, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objIsProtected;
        ToolContext ctx2;
        ScreenPort screen;
        Object objScreenshotPng;
        byte[] png;
        final ScreenSnapshot s;
        String packageName;
        String strScreenText;
        Object objPeek;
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
                ScreenPort screen2 = ScreenContextKt.getScreen(ctx);
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = screen2;
                anonymousClass1.label = 1;
                objIsProtected = screen2.isProtected(anonymousClass1);
                if (objIsProtected == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ctx2 = ctx;
                screen = screen2;
                if (((Boolean) objIsProtected).booleanValue()) {
                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(builder$iv, "error", "protected_content");
                    JsonElementBuildersKt.put(builder$iv, "protected", Boxing.boxBoolean(true));
                    JsonElementBuildersKt.put(builder$iv, "message", ToolResultsKt.getHINT_PROTECTED());
                    JsonElementBuildersKt.put(builder$iv, "recoverable", Boxing.boxBoolean(true));
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                }
                anonymousClass1.L$0 = ctx2;
                anonymousClass1.L$1 = screen;
                anonymousClass1.label = 2;
                objScreenshotPng = screen.screenshotPng(anonymousClass1);
                if (objScreenshotPng == coroutine_suspended) {
                    return coroutine_suspended;
                }
                png = (byte[]) objScreenshotPng;
                if (png == null) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    objPeek = screen.peek(anonymousClass1);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String captureError = ((ScreenSnapshot) objPeek).getCaptureError();
                    return Intrinsics.areEqual(captureError, "display_capture_unavailable") ? ToolResultsKt.fail(captureError, ToolResultsKt.getHINT_DISPLAY_CAPTURE(), false) : ToolResultsKt.fail$default("screenshot_unavailable", Feedback.INSTANCE.get("screenshot_unavailable"), false, 4, (Object) null);
                }
                s = ScreenContextKt.getLastSnapshot(ctx2);
                Shots shots = ctx2.getShots();
                final int shotId = shots.next();
                int currentStep = ctx2.getCurrentStep();
                if (s != null) {
                    packageName = s.getPackageName();
                } else {
                    packageName = null;
                }
                strScreenText = s != null ? ScreenSessionKt.screenText(s) : null;
                if (strScreenText == null) {
                    strScreenText = "";
                }
                shots.remember(new Recall(shotId, currentStep, packageName, png, strScreenText));
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.tools.Screenshot$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return Screenshot.execute$lambda$3(s, shotId, (JsonObjectBuilder) obj);
                    }
                }), png, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, CollectionsKt.listOf(Boxing.boxInt(shotId)), (List) null, (Place) null, 0L, 3836, (DefaultConstructorMarker) null);
            case 1:
                screen = (ScreenPort) anonymousClass1.L$1;
                ctx2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objIsProtected = $result;
                if (((Boolean) objIsProtected).booleanValue()) {
                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv2, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(builder$iv2, "error", "protected_content");
                    JsonElementBuildersKt.put(builder$iv2, "protected", Boxing.boxBoolean(true));
                    JsonElementBuildersKt.put(builder$iv2, "message", ToolResultsKt.getHINT_PROTECTED());
                    JsonElementBuildersKt.put(builder$iv2, "recoverable", Boxing.boxBoolean(true));
                    return new ToolExecution(builder$iv2.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                }
                anonymousClass1.L$0 = ctx2;
                anonymousClass1.L$1 = screen;
                anonymousClass1.label = 2;
                objScreenshotPng = screen.screenshotPng(anonymousClass1);
                if (objScreenshotPng == coroutine_suspended) {
                    return coroutine_suspended;
                }
                png = (byte[]) objScreenshotPng;
                if (png == null) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    objPeek = screen.peek(anonymousClass1);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String captureError2 = ((ScreenSnapshot) objPeek).getCaptureError();
                    if (Intrinsics.areEqual(captureError2, "display_capture_unavailable")) {
                    }
                }
                s = ScreenContextKt.getLastSnapshot(ctx2);
                Shots shots2 = ctx2.getShots();
                final int shotId2 = shots2.next();
                int currentStep2 = ctx2.getCurrentStep();
                if (s != null) {
                    packageName = s.getPackageName();
                } else {
                    packageName = null;
                }
                if (s != null) {
                }
                if (strScreenText == null) {
                    strScreenText = "";
                }
                shots2.remember(new Recall(shotId2, currentStep2, packageName, png, strScreenText));
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.tools.Screenshot$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return Screenshot.execute$lambda$3(s, shotId2, (JsonObjectBuilder) obj);
                    }
                }), png, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, CollectionsKt.listOf(Boxing.boxInt(shotId2)), (List) null, (Place) null, 0L, 3836, (DefaultConstructorMarker) null);
            case 2:
                screen = (ScreenPort) anonymousClass1.L$1;
                ToolContext ctx3 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                ctx2 = ctx3;
                objScreenshotPng = $result;
                png = (byte[]) objScreenshotPng;
                if (png == null) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    objPeek = screen.peek(anonymousClass1);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String captureError3 = ((ScreenSnapshot) objPeek).getCaptureError();
                    if (Intrinsics.areEqual(captureError3, "display_capture_unavailable")) {
                    }
                }
                s = ScreenContextKt.getLastSnapshot(ctx2);
                Shots shots3 = ctx2.getShots();
                final int shotId3 = shots3.next();
                int currentStep3 = ctx2.getCurrentStep();
                if (s != null) {
                    packageName = s.getPackageName();
                } else {
                    packageName = null;
                }
                if (s != null) {
                }
                if (strScreenText == null) {
                    strScreenText = "";
                }
                shots3.remember(new Recall(shotId3, currentStep3, packageName, png, strScreenText));
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.uistate.tools.Screenshot$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return Screenshot.execute$lambda$3(s, shotId3, (JsonObjectBuilder) obj);
                    }
                }), png, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, CollectionsKt.listOf(Boxing.boxInt(shotId3)), (List) null, (Place) null, 0L, 3836, (DefaultConstructorMarker) null);
            case 3:
                ResultKt.throwOnFailure($result);
                objPeek = $result;
                String captureError4 = ((ScreenSnapshot) objPeek).getCaptureError();
                if (Intrinsics.areEqual(captureError4, "display_capture_unavailable")) {
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(ScreenSnapshot $s, int $shotId, JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        if ($s != null) {
            JsonElementBuildersKt.put($this$okObj, "width", Integer.valueOf($s.getWidth()));
            JsonElementBuildersKt.put($this$okObj, "height", Integer.valueOf($s.getHeight()));
        }
        JsonElementBuildersKt.put($this$okObj, "screenshotId", Integer.valueOf($shotId));
        return Unit.INSTANCE;
    }
}
