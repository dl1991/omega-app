package com.mibot.core.uistate.tools;

import com.mibot.core.cap.web.cdp.WebSocketConnection;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.vision.Locator;
import com.mibot.core.vision.ScreenUnavailable;
import java.util.List;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: VisionTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/mibot/core/uistate/tools/Describe;", "Lcom/mibot/core/uistate/tools/ScreenTool;", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "yieldsToSteer", "", "getYieldsToSteer", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "usable", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Describe extends ScreenTool {

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final Risk risk;
    private final Verb verb;
    private final boolean yieldsToSteer;

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.Describe$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: VisionTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.Describe", f = "VisionTools.kt", i = {0}, l = {48}, m = "execute", n = {"ctx"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Describe.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Describe(ScreenFamily f) {
        super(f, "describe");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Describe;
        this.risk = Risk.Read;
        this.yieldsToSteer = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.tools.Describe$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Describe.def_delegate$lambda$0(this.f$0);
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
    public static final ToolDef def_delegate$lambda$0(Describe this$0) {
        return new ToolDef(this$0.getName(), this$0.describe(new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("task", ToolDefKt.str$default("What you want to do on this screen right now, 1-1000 characters.", (List) null, 2, (Object) null)), TuplesKt.to("reason", ToolDefKt.str$default("Why the element list is not enough, 1-300 characters.", (List) null, 2, (Object) null))}), CollectionsKt.listOf(new String[]{"task", "reason"}));
    }

    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    @Override // com.mibot.core.uistate.tools.ScreenTool
    protected boolean usable(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getConfig().getVision() != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objDescribe;
        ToolContext ctx2;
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
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String task = Args.str$default(a, "task", 0, WebSocketConnection.CLOSE_NORMAL, 2, (Object) null);
                    Intrinsics.checkNotNull(task);
                    Args.str$default(a, "reason", 0, 300, 2, (Object) null);
                    Locator locator = ScreenContextKt.getLocator(ctx);
                    Intrinsics.checkNotNull(locator);
                    anonymousClass2.L$0 = ctx;
                    anonymousClass2.label = 1;
                    objDescribe = locator.describe(task, anonymousClass2);
                    if (objDescribe == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ctx2 = ctx;
                    break;
                case 1:
                    ctx2 = (ToolContext) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objDescribe = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            final String text = (String) objDescribe;
            ScreenContextKt.setDescribed(ctx2, true);
            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.uistate.tools.Describe$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return Describe.execute$lambda$2(text, (JsonObjectBuilder) obj);
                }
            });
        } catch (Exception e) {
            Feedback feedback = Feedback.INSTANCE;
            Pair[] pairArr = new Pair[1];
            String message = e.getMessage();
            if (message == null) {
                message = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
            }
            pairArr[0] = TuplesKt.to("error", message);
            return ToolResultsKt.fail$default("vision_unavailable", feedback.format("vision_unavailable", pairArr), false, 4, (Object) null);
        } catch (ScreenUnavailable e2) {
            String reason = e2.getReason();
            switch (reason.hashCode()) {
                case -1477855000:
                    if (reason.equals("protected_content")) {
                        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(builder$iv, "error", "protected_content");
                        JsonElementBuildersKt.put(builder$iv, "protected", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(builder$iv, "message", ToolResultsKt.getHINT_PROTECTED());
                        JsonElementBuildersKt.put(builder$iv, "recoverable", Boxing.boxBoolean(true));
                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    break;
                case -290130470:
                    if (reason.equals("display_capture_unavailable")) {
                        String reason2 = e2.getReason();
                        String message2 = e2.getMessage();
                        if (message2 == null) {
                            message2 = Feedback.INSTANCE.get("display_capture_unavailable");
                        }
                        return ToolResultsKt.fail(reason2, message2, false);
                    }
                    break;
                case 823893606:
                    if (reason.equals("no_app_open")) {
                        return ToolResultsKt.failCode("no_app_open");
                    }
                    break;
            }
            String reason3 = e2.getReason();
            String message3 = e2.getMessage();
            if (message3 == null) {
                message3 = Feedback.INSTANCE.get("screen_unavailable");
            }
            return ToolResultsKt.fail$default(reason3, message3, false, 4, (Object) null);
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$2(String $text, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "description", $text);
        return Unit.INSTANCE;
    }
}
