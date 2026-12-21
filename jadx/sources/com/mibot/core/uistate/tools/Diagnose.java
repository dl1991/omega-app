package com.mibot.core.uistate.tools;

import com.mibot.core.prompt.Feedback;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenCheck;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.ScreenState;
import com.mibot.core.uistate.UiElement;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: Diagnose.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/uistate/tools/Diagnose;", "Lcom/mibot/core/uistate/tools/ScreenTool;", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;)V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Diagnose extends ScreenTool {

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final String label;
    private final Risk risk;
    private final Verb verb;

    /* JADX INFO: compiled from: Diagnose.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenState.values().length];
            try {
                iArr[ScreenState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScreenState.BLANK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScreenState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ScreenState.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ScreenState.CAPTURE_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ScreenState.NEEDS_HUMAN.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.uistate.tools.Diagnose$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Diagnose.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.uistate.tools.Diagnose", f = "Diagnose.kt", i = {0, 0, 0, 1}, l = {30, 55}, m = "execute", n = {"this", "ctx", "place", "place"}, s = {"L$0", "L$1", "L$2", "L$0"})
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
            return Diagnose.this.execute(null, null, (Continuation) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Diagnose(ScreenFamily f) {
        super(f, "diagnose");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Diagnose;
        this.label = "检查屏幕";
        this.risk = Risk.Write;
        this.def = LazyKt.lazy(new Function0() { // from class: com.mibot.core.uistate.tools.Diagnose$$ExternalSyntheticLambda2
            public final Object invoke() {
                return Diagnose.def_delegate$lambda$0(this.f$0);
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
    public static final ToolDef def_delegate$lambda$0(Diagnose this$0) {
        return new ToolDef(this$0.getName(), this$0.describe(new Pair[0]), (Map) null, (List) null, 12, (DefaultConstructorMarker) null);
    }

    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[LOOP:0: B:30:0x00aa->B:43:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        final Diagnose diagnose;
        ToolContext ctx;
        final String place;
        Object objCheckScreen;
        final ScreenCheck c;
        Object objSnapshot$default;
        Iterable $this$any$iv;
        Iterator it;
        boolean usable;
        UiElement it2;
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
                diagnose = this;
                ctx = toolContext;
                place = diagnose.getFamily().getPlaceKey();
                ScreenPort screen = ScreenContextKt.getScreen(ctx);
                anonymousClass1.L$0 = diagnose;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.L$2 = place;
                anonymousClass1.label = 1;
                objCheckScreen = screen.checkScreen(anonymousClass1);
                if (objCheckScreen == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c = (ScreenCheck) objCheckScreen;
                if (c != null) {
                    return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.uistate.tools.Diagnose$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return Diagnose.execute$lambda$4$lambda$3(place, c, diagnose, (JsonObjectBuilder) obj);
                        }
                    });
                }
                ScreenSession session = ScreenContextKt.getSession(ctx);
                anonymousClass1.L$0 = place;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objSnapshot$default = ScreenSession.snapshot$default(session, false, anonymousClass1, 1, (Object) null);
                if (objSnapshot$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                final ScreenSnapshot s = (ScreenSnapshot) objSnapshot$default;
                $this$any$iv = s.getElements();
                if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            it2 = (UiElement) element$iv;
                            if (it2.getMeaningful()) {
                                usable = true;
                            }
                        } else {
                            usable = false;
                        }
                    }
                } else {
                    usable = false;
                }
                final boolean z = usable;
                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.uistate.tools.Diagnose$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return Diagnose.execute$lambda$7(place, s, z, (JsonObjectBuilder) obj);
                    }
                });
            case 1:
                place = (String) anonymousClass1.L$2;
                ctx = (ToolContext) anonymousClass1.L$1;
                diagnose = (Diagnose) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objCheckScreen = $result;
                c = (ScreenCheck) objCheckScreen;
                if (c != null) {
                    return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.uistate.tools.Diagnose$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return Diagnose.execute$lambda$4$lambda$3(place, c, diagnose, (JsonObjectBuilder) obj);
                        }
                    });
                }
                ScreenSession session2 = ScreenContextKt.getSession(ctx);
                anonymousClass1.L$0 = place;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objSnapshot$default = ScreenSession.snapshot$default(session2, false, anonymousClass1, 1, (Object) null);
                if (objSnapshot$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                final ScreenSnapshot s2 = (ScreenSnapshot) objSnapshot$default;
                $this$any$iv = s2.getElements();
                if ($this$any$iv instanceof Collection) {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv2 = it.next();
                            it2 = (UiElement) element$iv2;
                            if (it2.getMeaningful()) {
                                usable = true;
                            }
                        } else {
                            usable = false;
                        }
                    }
                } else {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv3 = it.next();
                            it2 = (UiElement) element$iv3;
                            if (it2.getMeaningful()) {
                                usable = true;
                            }
                        } else {
                            usable = false;
                        }
                    }
                }
                if (usable) {
                }
                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.uistate.tools.Diagnose$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return Diagnose.execute$lambda$7(place, s2, z, (JsonObjectBuilder) obj);
                    }
                });
            case 2:
                place = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objSnapshot$default = $result;
                final ScreenSnapshot s3 = (ScreenSnapshot) objSnapshot$default;
                $this$any$iv = s3.getElements();
                if ($this$any$iv instanceof Collection) {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv4 = it.next();
                            it2 = (UiElement) element$iv4;
                            if (it2.getMeaningful()) {
                                usable = true;
                            }
                        } else {
                            usable = false;
                        }
                    }
                } else {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv5 = it.next();
                            it2 = (UiElement) element$iv5;
                            if (it2.getMeaningful()) {
                                usable = true;
                            }
                        } else {
                            usable = false;
                        }
                    }
                }
                if (usable) {
                }
                return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.uistate.tools.Diagnose$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return Diagnose.execute$lambda$7(place, s3, z, (JsonObjectBuilder) obj);
                    }
                });
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit execute$lambda$4$lambda$3(String $place, ScreenCheck $c, Diagnose this$0, JsonObjectBuilder $this$ok) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, $place, $c.getCurrentApp());
        JsonElementBuildersKt.put($this$ok, "state", $c.getState().getWire());
        JsonElementBuildersKt.put($this$ok, "usable", Boolean.valueOf($c.getState() == ScreenState.NORMAL));
        JsonElementBuildersKt.put($this$ok, "needsHuman", Boolean.valueOf($c.getNeedsHuman()));
        String it = $c.getTakeoverReason();
        if (it != null) {
            JsonElementBuildersKt.put($this$ok, "takeoverReason", it);
        }
        String it2 = $c.getCause();
        if (it2 != null) {
            JsonElementBuildersKt.put($this$ok, "cause", it2);
        }
        switch (WhenMappings.$EnumSwitchMapping$0[$c.getState().ordinal()]) {
            case 1:
                if (Intrinsics.areEqual($c.getTakeoverReason(), "unsupported_browser")) {
                    JsonElementBuildersKt.put($this$ok, "hint", ToolResultsKt.getHINT_UNSUPPORTED_BROWSER());
                }
                Unit unit = Unit.INSTANCE;
                break;
            case 2:
                if ($c.getCurrentApp() == null && Intrinsics.areEqual($c.getCause(), "no window")) {
                    str = Feedback.INSTANCE.get(this$0.getFamily().getEmptyHint());
                } else {
                    str = ($c.getCurrentApp() == null || !Intrinsics.areEqual($c.getCause(), "unreadable window")) ? Feedback.INSTANCE.get("screen.blank") : Feedback.INSTANCE.format("unreadable_window", new Pair[]{TuplesKt.to("app", $c.getCurrentApp())});
                }
                JsonElementBuildersKt.put($this$ok, "hint", str);
                break;
            case 3:
                JsonElementBuildersKt.put($this$ok, "hint", Feedback.INSTANCE.get("screen.loading"));
                break;
            case 4:
                JsonElementBuildersKt.put($this$ok, "hint", ToolResultsKt.getHINT_PROTECTED());
                break;
            case 5:
                JsonElementBuildersKt.put($this$ok, "hint", ToolResultsKt.getHINT_DISPLAY_CAPTURE());
                break;
            case 6:
                JsonElementBuildersKt.put($this$ok, "hint", Intrinsics.areEqual($c.getTakeoverReason(), "access_blocked") ? Feedback.INSTANCE.get("barrier.access_blocked") : Feedback.INSTANCE.format("screen.needs_human", new Pair[]{TuplesKt.to("reason", $c.getTakeoverReason())}));
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$7(String $place, ScreenSnapshot $s, boolean $usable, JsonObjectBuilder $this$ok) {
        String it;
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        String packageName = $s.getPackageName();
        if (packageName == null) {
            packageName = $s.getUnreadableApp();
        }
        JsonElementBuildersKt.put($this$ok, $place, packageName);
        JsonElementBuildersKt.put($this$ok, "usable", Boolean.valueOf($usable));
        JsonElementBuildersKt.put($this$ok, "needsHuman", false);
        if (!$usable) {
            String it2 = $s.getUnreadableApp();
            if (it2 == null || (it = Feedback.INSTANCE.format("unreadable_window", new Pair[]{TuplesKt.to("app", it2)})) == null) {
                it = Feedback.INSTANCE.get("screen.no_elements");
            }
            JsonElementBuildersKt.put($this$ok, "hint", it);
        }
        return Unit.INSTANCE;
    }
}
