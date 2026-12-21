package com.mibot.core.general;

import com.mibot.core.agent.Turn;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.run.RunSpec;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.userscreen.ScreenLine;
import com.mibot.core.userscreen.UserScreen;
import com.mibot.core.userscreen.UserScreenMessage;
import com.mibot.core.userscreen.UserScreenPrompt;
import com.mibot.core.userscreen.UserScreenSource;
import com.mibot.core.vision.VisionService;
import java.time.ZoneId;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ViewUserScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%J&\u0010&\u001a\u0004\u0018\u0001H'\"\u0004\b\u0000\u0010'2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H'0)H\u0082\b¢\u0006\u0002\u0010*R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/mibot/core/general/ViewUserScreen;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "concurrency", "Lcom/mibot/core/tool/Concurrency;", "getConcurrency", "()Lcom/mibot/core/tool/Concurrency;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "ROLE", "", "getROLE", "()Ljava/lang/String;", "ROLE$delegate", "Lkotlin/Lazy;", "available", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "textOf", "screen", "Lcom/mibot/core/userscreen/UserScreen;", "read", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewUserScreen implements AgentTool {
    public static final ViewUserScreen INSTANCE = new ViewUserScreen();
    private static final Verb verb = Verb.ViewUserScreen;
    private static final Risk risk = Risk.Read;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;
    private static final ToolDef def = new ToolDef(ViewUserScreenKt.VIEW_USER_SCREEN, Prompts.INSTANCE.tool(ViewUserScreenKt.VIEW_USER_SCREEN, new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("id", ToolDefKt.str$default("The screen's id, as given with the screen (Screen id) or in the earlier turns.", (List) null, 2, (Object) null)), TuplesKt.to("question", ToolDefKt.str$default("What you want to know about it, 1-300 characters. Needed when you cannot see images: the vision model answers it from the screenshot.", (List) null, 2, (Object) null))}), CollectionsKt.listOf("id"));

    /* JADX INFO: renamed from: ROLE$delegate, reason: from kotlin metadata */
    private static final Lazy ROLE = LazyKt.lazy(new Function0() { // from class: com.mibot.core.general.ViewUserScreen$$ExternalSyntheticLambda3
        public final Object invoke() {
            return ViewUserScreen.ROLE_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: com.mibot.core.general.ViewUserScreen$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: ViewUserScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.general.ViewUserScreen", f = "ViewUserScreen.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {59, 65, 68}, m = "execute", n = {"this", "ctx", "id", "question", "source", "this", "ctx", "id", "question", "screen", "zone", "this", "id", "question", "screen", "zone", "png", "vision", "sees"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ViewUserScreen.this.execute(null, null, (Continuation) this);
        }
    }

    private ViewUserScreen() {
    }

    public String aimAt(JsonObject o) {
        return AgentTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return AgentTool.DefaultImpls.approvalRisk(this, args);
    }

    public ToolDef def(ToolContext ctx) {
        return AgentTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return AgentTool.DefaultImpls.getApprovalRisk(this);
    }

    public boolean getBatchable() {
        return AgentTool.DefaultImpls.getBatchable(this);
    }

    public String getCapability() {
        return AgentTool.DefaultImpls.getCapability(this);
    }

    public boolean getComposite() {
        return AgentTool.DefaultImpls.getComposite(this);
    }

    public String getDescription() {
        return AgentTool.DefaultImpls.getDescription(this);
    }

    public Entry getEntry() {
        return AgentTool.DefaultImpls.getEntry(this);
    }

    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
    }

    public String getLabel() {
        return AgentTool.DefaultImpls.getLabel(this);
    }

    public boolean getLogged() {
        return AgentTool.DefaultImpls.getLogged(this);
    }

    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return AgentTool.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return AgentTool.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return AgentTool.DefaultImpls.getPromptFile(this);
    }

    public boolean getReportsEffect() {
        return AgentTool.DefaultImpls.getReportsEffect(this);
    }

    public boolean getRoutable() {
        return AgentTool.DefaultImpls.getRoutable(this);
    }

    public boolean getSandboxCallable() {
        return AgentTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getShowsScreenAfter() {
        return AgentTool.DefaultImpls.getShowsScreenAfter(this);
    }

    public boolean getWideTarget() {
        return AgentTool.DefaultImpls.getWideTarget(this);
    }

    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return AgentTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return AgentTool.DefaultImpls.logTyped(this, o, r);
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return AgentTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return AgentTool.DefaultImpls.offered(this, ctx);
    }

    public Verb getVerb() {
        return verb;
    }

    public Risk getRisk() {
        return risk;
    }

    public Concurrency getConcurrency() {
        return concurrency;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ROLE_delegate$lambda$0() {
        return Prompts.INSTANCE.role("user_screen");
    }

    private final String getROLE() {
        return (String) ROLE.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    public boolean available(ToolContext ctx) {
        RunSpec spec;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (ctx.getConfig().getUserScreens() == null || (spec = ctx.getConfig().getRunSpec()) == null) {
            return false;
        }
        if (!UserScreenMessage.INSTANCE.has(spec.getGoal())) {
            Iterable $this$any$iv = spec.getPriorTurns();
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it.next();
                    Turn t = (Turn) element$iv;
                    if (UserScreenMessage.INSTANCE.has(t.getUserText())) {
                        z2 = true;
                    } else {
                        Iterable $this$any$iv2 = t.getSteers();
                        UserScreenMessage userScreenMessage = UserScreenMessage.INSTANCE;
                        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                            Iterator it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z3 = false;
                                    break;
                                }
                                Object element$iv2 = it2.next();
                                String p0 = (String) element$iv2;
                                if (userScreenMessage.has(p0)) {
                                    z3 = true;
                                    break;
                                }
                            }
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0135  */
    /* JADX WARN: Code duplicated, block: B:52:0x0160  */
    /* JADX WARN: Code duplicated, block: B:55:0x0177 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0178  */
    /* JADX WARN: Code duplicated, block: B:64:0x0198 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x019c  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:89:0x0210  */
    /* JADX WARN: Code duplicated, block: B:90:0x0212  */
    /* JADX WARN: Code duplicated, block: B:93:0x0254  */
    /* JADX WARN: Code duplicated, block: B:94:0x025e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0282  */
    /* JADX WARN: Code duplicated, block: B:98:0x028c  */
    public Object execute(Args a, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        UserScreen userScreen;
        String question;
        ViewUserScreen viewUserScreen;
        ToolContext ctx;
        final String id;
        final UserScreen screen;
        final ZoneId zone;
        ZoneId zone2;
        ViewUserScreen viewUserScreen2;
        UserScreen screen2;
        Object objImage;
        String question2;
        byte[] bArr;
        ZoneId zone3;
        ViewUserScreen viewUserScreen3;
        UserScreen screen3;
        byte[] png;
        int i;
        int i2;
        VisionService vision;
        byte[] png2;
        VisionService vision2;
        final String str;
        String question3;
        String answer;
        int i3;
        ZoneId zone4;
        int i4;
        byte[] png3;
        String id2;
        Object objAsk;
        int i5;
        boolean z;
        String p0;
        Place placeApp;
        List listEmptyList;
        ViewUserScreen viewUserScreen4;
        ToolContext ctx2;
        String id3;
        String question4;
        UserScreenSource source;
        Object objScreen;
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
                    viewUserScreen4 = this;
                    ctx2 = toolContext;
                    String strStr$default = Args.str$default(a, "id", 0, 64, 2, (Object) null);
                    Intrinsics.checkNotNull(strStr$default);
                    id3 = StringsKt.trim(strStr$default).toString();
                    String strStr$default2 = Args.str$default(a, "question", 0, 300, 2, (Object) null);
                    question4 = strStr$default2 != null ? StringsKt.trim(strStr$default2).toString() : null;
                    UserScreenSource userScreens = ctx2.getConfig().getUserScreens();
                    Intrinsics.checkNotNull(userScreens);
                    source = userScreens;
                    anonymousClass2.L$0 = viewUserScreen4;
                    anonymousClass2.L$1 = ctx2;
                    anonymousClass2.L$2 = id3;
                    anonymousClass2.L$3 = question4;
                    anonymousClass2.L$4 = source;
                    anonymousClass2.label = 1;
                    objScreen = source.screen(id3, anonymousClass2);
                    if (objScreen == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userScreen = (UserScreen) objScreen;
                    String str2 = id3;
                    question = question4;
                    viewUserScreen = viewUserScreen4;
                    ctx = ctx2;
                    id = str2;
                    if (userScreen == null) {
                        return ToolResultsKt.fail$default("screen_not_found", Feedback.INSTANCE.get("user_screen_not_found"), false, 4, (Object) null);
                    }
                    screen = userScreen;
                    zone = ZoneId.systemDefault();
                    if (screen.getBlocked()) {
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ViewUserScreen$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return ViewUserScreen.execute$lambda$3(id, screen, zone, (JsonObjectBuilder) obj);
                            }
                        }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    try {
                        anonymousClass2.L$0 = viewUserScreen;
                        anonymousClass2.L$1 = ctx;
                        anonymousClass2.L$2 = id;
                        anonymousClass2.L$3 = question;
                        anonymousClass2.L$4 = screen;
                        anonymousClass2.L$5 = zone;
                        anonymousClass2.label = 2;
                        objImage = source.image(id, anonymousClass2);
                        if (objImage == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        zone2 = zone;
                        viewUserScreen2 = viewUserScreen;
                        screen2 = screen;
                        bArr = (byte[]) objImage;
                        question2 = question;
                        UserScreen userScreen2 = screen2;
                        zone3 = zone2;
                        viewUserScreen3 = viewUserScreen2;
                        screen3 = userScreen2;
                        png = bArr;
                        if (ctx.getConfig().getVisionEnabled() || png == null) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        i2 = i;
                        vision = ctx.getConfig().getVision();
                        if (i2 == 0 || question2 == null || png == null || vision == null) {
                            png2 = png;
                            vision2 = vision;
                            str = id;
                            question3 = question2;
                            answer = null;
                            i3 = i2;
                        } else {
                            try {
                                String role = INSTANCE.getROLE();
                                List listListOf = CollectionsKt.listOf(png);
                                anonymousClass2.L$0 = viewUserScreen3;
                                anonymousClass2.L$1 = id;
                                anonymousClass2.L$2 = question2;
                                anonymousClass2.L$3 = screen3;
                                anonymousClass2.L$4 = zone3;
                                anonymousClass2.L$5 = png;
                                anonymousClass2.L$6 = vision;
                                anonymousClass2.I$0 = i2;
                                anonymousClass2.label = 3;
                                objAsk = vision.ask(role, question2, listListOf, anonymousClass2);
                                if (objAsk == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                zone4 = zone3;
                                i4 = i2;
                                String str3 = id;
                                png3 = png;
                                id2 = str3;
                                answer = (String) objAsk;
                                i5 = i4;
                                zone3 = zone4;
                                png2 = png3;
                                vision2 = vision;
                                str = id2;
                                question3 = question2;
                                i3 = i5;
                            } catch (CancellationException e$iv) {
                                throw e$iv;
                            } catch (Exception e) {
                                zone4 = zone3;
                                i4 = i2;
                                String str4 = id;
                                png3 = png;
                                id2 = str4;
                                i5 = i4;
                                zone3 = zone4;
                                answer = null;
                            }
                        }
                        final String text = viewUserScreen3.textOf(screen3);
                        if (i3 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        final UserScreen userScreen3 = screen3;
                        final ZoneId zoneId = zone3;
                        final boolean z2 = z;
                        final String str5 = answer;
                        final byte[] bArr2 = png2;
                        final VisionService visionService = vision2;
                        UserScreen screen4 = screen3;
                        final String str6 = question3;
                        JsonObject jsonObjectOkObj = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ViewUserScreen$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return ViewUserScreen.execute$lambda$8(str, userScreen3, zoneId, text, z2, str5, bArr2, visionService, str6, (JsonObjectBuilder) obj);
                            }
                        });
                        ObsKind obsKind = ObsKind.Read;
                        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{text, answer}), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        p0 = screen4.getPackageName();
                        if (p0 != null) {
                            placeApp = Place.Companion.app(p0);
                        } else {
                            placeApp = null;
                        }
                        Observation seen = new Observation(obsKind, strJoinToString$default, (String) null, placeApp, (String) null, (List) null, Trust.Untrusted, (String) null, (InputHints) null, 0, 0L, 0, 4020, (DefaultConstructorMarker) null);
                        if (i3 != 0) {
                            Intrinsics.checkNotNull(png2);
                            listEmptyList = CollectionsKt.listOf(png2);
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        return new ToolExecution(jsonObjectOkObj, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, listEmptyList, (JsonObject) null, (JsonArray) null, (List) null, CollectionsKt.listOf(seen), (Place) null, 0L, 3550, (DefaultConstructorMarker) null);
                    } catch (CancellationException e$iv2) {
                        throw e$iv2;
                    } catch (Exception e2) {
                        zone2 = zone;
                        viewUserScreen2 = viewUserScreen;
                        screen2 = screen;
                        question2 = question;
                        bArr = null;
                    }
                    break;
                case 1:
                    source = (UserScreenSource) anonymousClass2.L$4;
                    question4 = (String) anonymousClass2.L$3;
                    id3 = (String) anonymousClass2.L$2;
                    ctx2 = (ToolContext) anonymousClass2.L$1;
                    viewUserScreen4 = (ViewUserScreen) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objScreen = $result;
                    userScreen = (UserScreen) objScreen;
                    String str7 = id3;
                    question = question4;
                    viewUserScreen = viewUserScreen4;
                    ctx = ctx2;
                    id = str7;
                    if (userScreen == null) {
                        return ToolResultsKt.fail$default("screen_not_found", Feedback.INSTANCE.get("user_screen_not_found"), false, 4, (Object) null);
                    }
                    screen = userScreen;
                    zone = ZoneId.systemDefault();
                    if (screen.getBlocked()) {
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ViewUserScreen$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return ViewUserScreen.execute$lambda$3(id, screen, zone, (JsonObjectBuilder) obj);
                            }
                        }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    anonymousClass2.L$0 = viewUserScreen;
                    anonymousClass2.L$1 = ctx;
                    anonymousClass2.L$2 = id;
                    anonymousClass2.L$3 = question;
                    anonymousClass2.L$4 = screen;
                    anonymousClass2.L$5 = zone;
                    anonymousClass2.label = 2;
                    objImage = source.image(id, anonymousClass2);
                    if (objImage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zone2 = zone;
                    viewUserScreen2 = viewUserScreen;
                    screen2 = screen;
                    bArr = (byte[]) objImage;
                    question2 = question;
                    UserScreen userScreen4 = screen2;
                    zone3 = zone2;
                    viewUserScreen3 = viewUserScreen2;
                    screen3 = userScreen4;
                    png = bArr;
                    if (ctx.getConfig().getVisionEnabled()) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    i2 = i;
                    vision = ctx.getConfig().getVision();
                    if (i2 == 0) {
                    }
                    png2 = png;
                    vision2 = vision;
                    str = id;
                    question3 = question2;
                    answer = null;
                    i3 = i2;
                    final String text2 = viewUserScreen3.textOf(screen3);
                    if (i3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    final UserScreen userScreen5 = screen3;
                    final ZoneId zoneId2 = zone3;
                    final boolean z3 = z;
                    final String str8 = answer;
                    final byte[] bArr3 = png2;
                    final VisionService visionService2 = vision2;
                    UserScreen screen5 = screen3;
                    final String str9 = question3;
                    JsonObject jsonObjectOkObj2 = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ViewUserScreen$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ViewUserScreen.execute$lambda$8(str, userScreen5, zoneId2, text2, z3, str8, bArr3, visionService2, str9, (JsonObjectBuilder) obj);
                        }
                    });
                    ObsKind obsKind2 = ObsKind.Read;
                    String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{text2, answer}), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    p0 = screen5.getPackageName();
                    if (p0 != null) {
                        placeApp = Place.Companion.app(p0);
                    } else {
                        placeApp = null;
                    }
                    Observation seen2 = new Observation(obsKind2, strJoinToString$default2, (String) null, placeApp, (String) null, (List) null, Trust.Untrusted, (String) null, (InputHints) null, 0, 0L, 0, 4020, (DefaultConstructorMarker) null);
                    if (i3 != 0) {
                        Intrinsics.checkNotNull(png2);
                        listEmptyList = CollectionsKt.listOf(png2);
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    return new ToolExecution(jsonObjectOkObj2, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, listEmptyList, (JsonObject) null, (JsonArray) null, (List) null, CollectionsKt.listOf(seen2), (Place) null, 0L, 3550, (DefaultConstructorMarker) null);
                case 2:
                    zone2 = (ZoneId) anonymousClass2.L$5;
                    screen2 = (UserScreen) anonymousClass2.L$4;
                    question = (String) anonymousClass2.L$3;
                    id = (String) anonymousClass2.L$2;
                    ctx = (ToolContext) anonymousClass2.L$1;
                    viewUserScreen2 = (ViewUserScreen) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objImage = $result;
                        bArr = (byte[]) objImage;
                        question2 = question;
                    } catch (CancellationException e$iv3) {
                        throw e$iv3;
                    } catch (Exception e3) {
                        question2 = question;
                        bArr = null;
                    }
                    UserScreen userScreen6 = screen2;
                    zone3 = zone2;
                    viewUserScreen3 = viewUserScreen2;
                    screen3 = userScreen6;
                    png = bArr;
                    if (ctx.getConfig().getVisionEnabled()) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    i2 = i;
                    vision = ctx.getConfig().getVision();
                    if (i2 == 0) {
                    }
                    png2 = png;
                    vision2 = vision;
                    str = id;
                    question3 = question2;
                    answer = null;
                    i3 = i2;
                    final String text3 = viewUserScreen3.textOf(screen3);
                    if (i3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    final UserScreen userScreen7 = screen3;
                    final ZoneId zoneId3 = zone3;
                    final boolean z4 = z;
                    final String str10 = answer;
                    final byte[] bArr4 = png2;
                    final VisionService visionService3 = vision2;
                    UserScreen screen6 = screen3;
                    final String str11 = question3;
                    JsonObject jsonObjectOkObj3 = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ViewUserScreen$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ViewUserScreen.execute$lambda$8(str, userScreen7, zoneId3, text3, z4, str10, bArr4, visionService3, str11, (JsonObjectBuilder) obj);
                        }
                    });
                    ObsKind obsKind3 = ObsKind.Read;
                    String strJoinToString$default3 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{text3, answer}), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    p0 = screen6.getPackageName();
                    if (p0 != null) {
                        placeApp = Place.Companion.app(p0);
                    } else {
                        placeApp = null;
                    }
                    Observation seen3 = new Observation(obsKind3, strJoinToString$default3, (String) null, placeApp, (String) null, (List) null, Trust.Untrusted, (String) null, (InputHints) null, 0, 0L, 0, 4020, (DefaultConstructorMarker) null);
                    if (i3 != 0) {
                        Intrinsics.checkNotNull(png2);
                        listEmptyList = CollectionsKt.listOf(png2);
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    return new ToolExecution(jsonObjectOkObj3, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, listEmptyList, (JsonObject) null, (JsonArray) null, (List) null, CollectionsKt.listOf(seen3), (Place) null, 0L, 3550, (DefaultConstructorMarker) null);
                case 3:
                    i4 = anonymousClass2.I$0;
                    vision = (VisionService) anonymousClass2.L$6;
                    png3 = (byte[]) anonymousClass2.L$5;
                    zone4 = (ZoneId) anonymousClass2.L$4;
                    screen3 = (UserScreen) anonymousClass2.L$3;
                    question2 = (String) anonymousClass2.L$2;
                    id2 = (String) anonymousClass2.L$1;
                    viewUserScreen3 = (ViewUserScreen) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objAsk = $result;
                        answer = (String) objAsk;
                        i5 = i4;
                        zone3 = zone4;
                    } catch (CancellationException e$iv4) {
                        throw e$iv4;
                    } catch (Exception e4) {
                        i5 = i4;
                        zone3 = zone4;
                        answer = null;
                    }
                    png2 = png3;
                    vision2 = vision;
                    str = id2;
                    question3 = question2;
                    i3 = i5;
                    final String text4 = viewUserScreen3.textOf(screen3);
                    if (i3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    final UserScreen userScreen8 = screen3;
                    final ZoneId zoneId4 = zone3;
                    final boolean z5 = z;
                    final String str12 = answer;
                    final byte[] bArr5 = png2;
                    final VisionService visionService4 = vision2;
                    UserScreen screen7 = screen3;
                    final String str13 = question3;
                    JsonObject jsonObjectOkObj4 = ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ViewUserScreen$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ViewUserScreen.execute$lambda$8(str, userScreen8, zoneId4, text4, z5, str12, bArr5, visionService4, str13, (JsonObjectBuilder) obj);
                        }
                    });
                    ObsKind obsKind4 = ObsKind.Read;
                    String strJoinToString$default4 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{text4, answer}), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                    p0 = screen7.getPackageName();
                    if (p0 != null) {
                        placeApp = Place.Companion.app(p0);
                    } else {
                        placeApp = null;
                    }
                    Observation seen4 = new Observation(obsKind4, strJoinToString$default4, (String) null, placeApp, (String) null, (List) null, Trust.Untrusted, (String) null, (InputHints) null, 0, 0L, 0, 4020, (DefaultConstructorMarker) null);
                    if (i3 != 0) {
                        Intrinsics.checkNotNull(png2);
                        listEmptyList = CollectionsKt.listOf(png2);
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    return new ToolExecution(jsonObjectOkObj4, (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, listEmptyList, (JsonObject) null, (JsonArray) null, (List) null, CollectionsKt.listOf(seen4), (Place) null, 0L, 3550, (DefaultConstructorMarker) null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e$iv5) {
            throw e$iv5;
        } catch (Exception e5) {
            userScreen = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(String $id, UserScreen $screen, ZoneId $zone, JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "id", $id);
        JsonElementBuildersKt.put($this$okObj, "app", $screen.getApp());
        UserScreenPrompt userScreenPrompt = UserScreenPrompt.INSTANCE;
        long takenAt = $screen.getTakenAt();
        Intrinsics.checkNotNull($zone);
        JsonElementBuildersKt.put($this$okObj, "time", userScreenPrompt.time(takenAt, $zone));
        JsonElementBuildersKt.put($this$okObj, "blocked", true);
        JsonElementBuildersKt.put($this$okObj, "message", Feedback.INSTANCE.get("user_screen.blocked_reply"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$8(String $id, UserScreen $screen, ZoneId $zone, String $text, boolean $sees, String $answer, byte[] $png, VisionService $vision, String $question, JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "id", $id);
        JsonElementBuildersKt.put($this$okObj, "app", $screen.getApp());
        String it = $screen.getPackageName();
        if (it != null) {
            JsonElementBuildersKt.put($this$okObj, "package", it);
        }
        UserScreenPrompt userScreenPrompt = UserScreenPrompt.INSTANCE;
        long takenAt = $screen.getTakenAt();
        Intrinsics.checkNotNull($zone);
        JsonElementBuildersKt.put($this$okObj, "time", userScreenPrompt.time(takenAt, $zone));
        JsonElementBuildersKt.put($this$okObj, "text", Untrusted.INSTANCE.wrap($text));
        if ($sees) {
            JsonElementBuildersKt.put($this$okObj, "imageAttached", true);
        }
        if ($answer != null) {
            JsonElementBuildersKt.put($this$okObj, "seen", Untrusted.INSTANCE.wrap($answer));
        }
        if ($sees || $answer != null) {
            Unit unit = Unit.INSTANCE;
        } else if ($png == null) {
            JsonElementBuildersKt.put($this$okObj, "note", Feedback.INSTANCE.get("user_screen_no_image"));
        } else if ($vision == null) {
            JsonElementBuildersKt.put($this$okObj, "note", Feedback.INSTANCE.get("user_screen_text_only"));
        } else if ($question == null) {
            JsonElementBuildersKt.put($this$okObj, "note", Feedback.INSTANCE.get("user_screen_ask"));
        } else {
            JsonElementBuildersKt.put($this$okObj, "note", Feedback.INSTANCE.get("user_screen_vision_failed"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence textOf$lambda$10(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "(" + it.getX() + "," + it.getY() + ") " + it.getText();
    }

    public final String textOf(UserScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return CollectionsKt.joinToString$default(screen.getLines(), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.general.ViewUserScreen$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return ViewUserScreen.textOf$lambda$10((ScreenLine) obj);
            }
        }, 30, (Object) null);
    }

    private final <T> T read(Function0<? extends T> block) {
        try {
            return (T) block.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }
}
