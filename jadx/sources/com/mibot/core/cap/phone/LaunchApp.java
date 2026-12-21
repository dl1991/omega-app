package com.mibot.core.cap.phone;

import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.mibot.core.observation.InputHints;
import com.mibot.core.observation.ObsKind;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Trust;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.EvidenceLogKt;
import com.mibot.core.tool.LinkPolicy;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.AppCopy;
import com.mibot.core.uistate.AppWait;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenPort;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AppTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J\"\u0010)\u001a\u0004\u0018\u00010\u000f2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020#2\u0006\u0010&\u001a\u00020'H\u0016J&\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020#2\u0006\u00100\u001a\u000201H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u00102\u001a\u000203X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000203X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/mibot/core/cap/phone/LaunchApp;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "entry", "Lcom/mibot/core/tool/Entry;", "getEntry", "()Lcom/mibot/core/tool/Entry;", "showsScreenAfter", "getShowsScreenAfter", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "observations", "", "Lcom/mibot/core/observation/Observation;", "log", "Lcom/mibot/core/tool/EvidenceLog;", "MAX_USER", "", "MAX_WAIT_S", "COPY_NOT_FOUND", "WAIT_WOULD_DEADLOCK", "WAIT_TIMED_OUT", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class LaunchApp implements PhoneTool {
    public static final String COPY_NOT_FOUND = "copy_not_found";
    public static final String WAIT_TIMED_OUT = "app_wait_timed_out";
    public static final String WAIT_WOULD_DEADLOCK = "app_wait_would_deadlock";
    public static final LaunchApp INSTANCE = new LaunchApp();
    private static final Verb verb = Verb.LaunchApp;
    private static final boolean batchable = true;
    private static final boolean routable = true;
    private static final String label = "打开 App";
    private static final Risk risk = Risk.Write;
    private static final Entry entry = Entry.Opens;
    private static final boolean showsScreenAfter = true;
    private static final boolean logged = true;
    private static final int MAX_USER = 99999;
    public static final int MAX_WAIT_S = 180;
    private static final ToolDef def = new ToolDef("phone_launch_app", Prompts.INSTANCE.tool("phone_launch_app", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("package", ToolDefKt.str$default("Exact package name, e.g. com.example.app.", (List) null, 2, (Object) null)), TuplesKt.to("cold", ToolDefKt.bool("Restart the app first (default false).")), TuplesKt.to("user", ToolDefKt.int("Only to open another copy of the app (a clone or work-profile copy): the user value of that copy's phone_list_apps entry. Leave out for the main app.", 0, Integer.valueOf(MAX_USER))), TuplesKt.to("wait", ToolDefKt.int("Only when another task is using this app: seconds to wait for it to be free, then open it (at most 180). Leave out to get the in-use result at once.", 1, Integer.valueOf(MAX_WAIT_S)))}), CollectionsKt.listOf("package"));

    /* JADX INFO: compiled from: AppTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppWait.values().length];
            try {
                iArr[AppWait.Free.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AppWait.WouldDeadlock.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AppWait.TimedOut.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[AppWait.Unsupported.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.LaunchApp$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppTools.kt */
    @Metadata(k = AppKnowledgeDrafter.MIN_LESSON_ACTIONS, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.LaunchApp", f = "AppTools.kt", i = {0, 0, 0, 0, 0, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, RunRecordExport.FORMAT, 2, 2, 2, 2, 2, AppKnowledgeDrafter.MIN_LESSON_ACTIONS, AppKnowledgeDrafter.MIN_LESSON_ACTIONS}, l = {99, 105, 108, 109, 118}, m = "execute", n = {"ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "user", "wait", "cold", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "user", "wait", "cold", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "user", "opened", "cold", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LaunchApp.this.execute(null, null, (Continuation) this);
        }
    }

    private LaunchApp() {
    }

    public String aimAt(JsonObject o) {
        return PhoneTool.DefaultImpls.aimAt(this, o);
    }

    public com.mibot.core.action.Risk approvalRisk(JsonObject args) {
        return PhoneTool.DefaultImpls.approvalRisk(this, args);
    }

    public boolean available(ToolContext ctx) {
        return PhoneTool.DefaultImpls.available(this, ctx);
    }

    public ToolDef def(ToolContext ctx) {
        return PhoneTool.DefaultImpls.def(this, ctx);
    }

    public com.mibot.core.action.Risk getApprovalRisk() {
        return PhoneTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.mibot.core.cap.phone.PhoneTool
    public String getCapability() {
        return PhoneTool.DefaultImpls.getCapability(this);
    }

    public boolean getComposite() {
        return PhoneTool.DefaultImpls.getComposite(this);
    }

    public Concurrency getConcurrency() {
        return PhoneTool.DefaultImpls.getConcurrency(this);
    }

    public String getDescription() {
        return PhoneTool.DefaultImpls.getDescription(this);
    }

    public GateTarget getGateTarget() {
        return PhoneTool.DefaultImpls.getGateTarget(this);
    }

    public String getName() {
        return PhoneTool.DefaultImpls.getName(this);
    }

    public boolean getOffScreen() {
        return PhoneTool.DefaultImpls.getOffScreen(this);
    }

    public String getParams() {
        return PhoneTool.DefaultImpls.getParams(this);
    }

    public String getPromptFile() {
        return PhoneTool.DefaultImpls.getPromptFile(this);
    }

    public boolean getReportsEffect() {
        return PhoneTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.mibot.core.cap.phone.PhoneTool
    public boolean getSandboxCallable() {
        return PhoneTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getWideTarget() {
        return PhoneTool.DefaultImpls.getWideTarget(this);
    }

    public boolean getWithScreens() {
        return PhoneTool.DefaultImpls.getWithScreens(this);
    }

    public boolean getYieldsToSteer() {
        return PhoneTool.DefaultImpls.getYieldsToSteer(this);
    }

    public String logTyped(JsonObject o, ToolExecution r) {
        return PhoneTool.DefaultImpls.logTyped(this, o, r);
    }

    public boolean offered(ToolContext ctx) {
        return PhoneTool.DefaultImpls.offered(this, ctx);
    }

    public Verb getVerb() {
        return verb;
    }

    public boolean getBatchable() {
        return batchable;
    }

    public boolean getRoutable() {
        return routable;
    }

    public String getLabel() {
        return label;
    }

    public Risk getRisk() {
        return risk;
    }

    public Entry getEntry() {
        return entry;
    }

    public boolean getShowsScreenAfter() {
        return showsScreenAfter;
    }

    public boolean getLogged() {
        return logged;
    }

    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:30:0x010c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0116  */
    /* JADX WARN: Code duplicated, block: B:35:0x0128  */
    /* JADX WARN: Code duplicated, block: B:38:0x012f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0137  */
    /* JADX WARN: Code duplicated, block: B:44:0x013c A[LOOP:0: B:31:0x0110->B:44:0x013c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0141  */
    /* JADX WARN: Code duplicated, block: B:49:0x014f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x016a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0173  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x01df  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:84:0x021f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0220  */
    /* JADX WARN: Code duplicated, block: B:87:0x0234 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public Object execute(Args a, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError, NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        ToolContext ctx;
        String p;
        Integer user;
        boolean cold;
        Integer wait;
        Object objAppCopies;
        Integer wait2;
        boolean cold2;
        Object objExecute$open;
        Integer wait3;
        boolean cold3;
        Integer user2;
        String p2;
        Iterable $this$none$iv;
        Iterator it;
        AppCopy it2;
        boolean z;
        ActionResult opened;
        ActionResult opened2;
        ToolContext ctx2;
        Object objAwaitAppFree;
        Integer user3;
        ActionResult opened3;
        ToolContext ctx3;
        boolean cold4;
        Object objExecute$open2;
        ToolContext ctx4;
        ToolExecution r;
        Object objUnreadable;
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
        boolean z2 = true;
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ctx = toolContext;
                String strStr$default = Args.str$default(a, "package", 0, 0, 6, (Object) null);
                Intrinsics.checkNotNull(strStr$default);
                p = strStr$default;
                if (!LinkPolicy.INSTANCE.getPACKAGE().matches(p)) {
                    throw new ArgError("package", "must be an Android package name");
                }
                user = a.int("user", 0, MAX_USER);
                cold = a.bool("cold", false);
                wait = a.int("wait", 1, MAX_WAIT_S);
                if (user != null) {
                    ScreenPort screen = PhoneCapabilityKt.getPhone(ctx).getScreen();
                    anonymousClass1.L$0 = ctx;
                    anonymousClass1.L$1 = p;
                    anonymousClass1.L$2 = user;
                    anonymousClass1.L$3 = wait;
                    anonymousClass1.Z$0 = cold;
                    anonymousClass1.label = 1;
                    objAppCopies = screen.appCopies(anonymousClass1);
                    if (objAppCopies == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    wait2 = wait;
                    cold2 = cold;
                    $this$none$iv = (Iterable) objAppCopies;
                    if (($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                        it = $this$none$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                it2 = (AppCopy) element$iv;
                                if (Intrinsics.areEqual(it2.getPackageName(), p)) {
                                    int userId = it2.getUserId();
                                    if (user == null && userId == user.intValue()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    z2 = false;
                                }
                            } else {
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        return ScreenContextKt.action(ctx, new ActionResult.Failed(COPY_NOT_FOUND, (String) null, 2, (DefaultConstructorMarker) null));
                    }
                    Integer num = wait2;
                    cold = cold2;
                    wait = num;
                }
                ctx.setRefusedPay((ConfirmationRequest) null);
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = p;
                anonymousClass1.L$2 = user;
                anonymousClass1.L$3 = wait;
                anonymousClass1.Z$0 = cold;
                anonymousClass1.label = 2;
                objExecute$open = execute$open(user, ctx, p, cold, anonymousClass1);
                if (objExecute$open == coroutine_suspended) {
                    return coroutine_suspended;
                }
                wait3 = wait;
                cold3 = cold;
                user2 = user;
                p2 = p;
                opened = (ActionResult) objExecute$open;
                if (wait3 == null && (opened instanceof ActionResult.Failed) && Intrinsics.areEqual(((ActionResult.Failed) opened).getReason(), "app_in_use_by_other_task")) {
                    ScreenPort screen2 = PhoneCapabilityKt.getPhone(ctx).getScreen();
                    long jIntValue = 1000 * ((long) wait3.intValue());
                    anonymousClass1.L$0 = ctx;
                    anonymousClass1.L$1 = p2;
                    anonymousClass1.L$2 = user2;
                    anonymousClass1.L$3 = opened;
                    anonymousClass1.Z$0 = cold3;
                    anonymousClass1.label = 3;
                    ToolContext ctx5 = ctx;
                    objAwaitAppFree = screen2.awaitAppFree(p2, user2, jIntValue, anonymousClass1);
                    if (objAwaitAppFree == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    user3 = user2;
                    opened3 = opened;
                    ctx3 = ctx5;
                    switch (WhenMappings.$EnumSwitchMapping$0[((AppWait) objAwaitAppFree).ordinal()]) {
                        case RunRecordExport.FORMAT /* 1 */:
                            if (cold3) {
                                cold4 = true;
                            } else {
                                cold4 = false;
                            }
                            anonymousClass1.L$0 = ctx3;
                            anonymousClass1.L$1 = p2;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 4;
                            objExecute$open2 = execute$open(user3, ctx3, p2, cold4, anonymousClass1);
                            if (objExecute$open2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ctx4 = ctx3;
                            opened2 = (ActionResult) objExecute$open2;
                            ctx2 = ctx4;
                            break;
                        case 2:
                            return ToolResultsKt.failCode(WAIT_WOULD_DEADLOCK);
                        case AppKnowledgeDrafter.MIN_LESSON_ACTIONS /* 3 */:
                            return ToolResultsKt.failCode(WAIT_TIMED_OUT);
                        case 4:
                            opened2 = opened3;
                            ctx2 = ctx3;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    opened2 = opened;
                    ctx2 = ctx;
                }
                r = ScreenContextKt.action(ctx2, opened2);
                if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    return r;
                }
                ctx2.setAppOpened(true);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 5;
                objUnreadable = AppToolsKt.unreadable(ctx2, p2, r, anonymousClass1);
                if (objUnreadable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objUnreadable;
            case RunRecordExport.FORMAT /* 1 */:
                cold2 = anonymousClass1.Z$0;
                wait2 = (Integer) anonymousClass1.L$3;
                user = (Integer) anonymousClass1.L$2;
                p = (String) anonymousClass1.L$1;
                ctx = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objAppCopies = $result;
                $this$none$iv = (Iterable) objAppCopies;
                if ($this$none$iv instanceof Collection) {
                    it = $this$none$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv2 = it.next();
                            it2 = (AppCopy) element$iv2;
                            if (Intrinsics.areEqual(it2.getPackageName(), p)) {
                                int userId2 = it2.getUserId();
                                if (user == null) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = false;
                            }
                        } else {
                            z2 = true;
                        }
                    }
                } else {
                    it = $this$none$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv3 = it.next();
                            it2 = (AppCopy) element$iv3;
                            if (Intrinsics.areEqual(it2.getPackageName(), p)) {
                                int userId3 = it2.getUserId();
                                if (user == null) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                            if (z) {
                                z2 = false;
                            }
                        } else {
                            z2 = true;
                        }
                    }
                }
                if (z2) {
                    return ScreenContextKt.action(ctx, new ActionResult.Failed(COPY_NOT_FOUND, (String) null, 2, (DefaultConstructorMarker) null));
                }
                Integer num2 = wait2;
                cold = cold2;
                wait = num2;
                ctx.setRefusedPay((ConfirmationRequest) null);
                anonymousClass1.L$0 = ctx;
                anonymousClass1.L$1 = p;
                anonymousClass1.L$2 = user;
                anonymousClass1.L$3 = wait;
                anonymousClass1.Z$0 = cold;
                anonymousClass1.label = 2;
                objExecute$open = execute$open(user, ctx, p, cold, anonymousClass1);
                if (objExecute$open == coroutine_suspended) {
                    return coroutine_suspended;
                }
                wait3 = wait;
                cold3 = cold;
                user2 = user;
                p2 = p;
                opened = (ActionResult) objExecute$open;
                if (wait3 == null) {
                    break;
                }
                opened2 = opened;
                ctx2 = ctx;
                r = ScreenContextKt.action(ctx2, opened2);
                if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    return r;
                }
                ctx2.setAppOpened(true);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 5;
                objUnreadable = AppToolsKt.unreadable(ctx2, p2, r, anonymousClass1);
                if (objUnreadable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objUnreadable;
            case 2:
                boolean cold5 = anonymousClass1.Z$0;
                Integer wait4 = (Integer) anonymousClass1.L$3;
                Integer user4 = (Integer) anonymousClass1.L$2;
                String p3 = (String) anonymousClass1.L$1;
                ToolContext ctx6 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                cold3 = cold5;
                wait3 = wait4;
                user2 = user4;
                p2 = p3;
                ctx = ctx6;
                objExecute$open = $result;
                opened = (ActionResult) objExecute$open;
                if (wait3 == null) {
                    break;
                }
                opened2 = opened;
                ctx2 = ctx;
                r = ScreenContextKt.action(ctx2, opened2);
                if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    return r;
                }
                ctx2.setAppOpened(true);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 5;
                objUnreadable = AppToolsKt.unreadable(ctx2, p2, r, anonymousClass1);
                if (objUnreadable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objUnreadable;
            case AppKnowledgeDrafter.MIN_LESSON_ACTIONS /* 3 */:
                boolean cold6 = anonymousClass1.Z$0;
                opened3 = (ActionResult) anonymousClass1.L$3;
                user3 = (Integer) anonymousClass1.L$2;
                String p4 = (String) anonymousClass1.L$1;
                ctx3 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                cold3 = cold6;
                p2 = p4;
                objAwaitAppFree = $result;
                switch (WhenMappings.$EnumSwitchMapping$0[((AppWait) objAwaitAppFree).ordinal()]) {
                    case RunRecordExport.FORMAT /* 1 */:
                        if (cold3) {
                            cold4 = true;
                        } else {
                            cold4 = false;
                        }
                        anonymousClass1.L$0 = ctx3;
                        anonymousClass1.L$1 = p2;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 4;
                        objExecute$open2 = execute$open(user3, ctx3, p2, cold4, anonymousClass1);
                        if (objExecute$open2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ctx4 = ctx3;
                        opened2 = (ActionResult) objExecute$open2;
                        ctx2 = ctx4;
                        r = ScreenContextKt.action(ctx2, opened2);
                        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            return r;
                        }
                        ctx2.setAppOpened(true);
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 5;
                        objUnreadable = AppToolsKt.unreadable(ctx2, p2, r, anonymousClass1);
                        if (objUnreadable == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objUnreadable;
                    case 2:
                        return ToolResultsKt.failCode(WAIT_WOULD_DEADLOCK);
                    case AppKnowledgeDrafter.MIN_LESSON_ACTIONS /* 3 */:
                        return ToolResultsKt.failCode(WAIT_TIMED_OUT);
                    case 4:
                        opened2 = opened3;
                        ctx2 = ctx3;
                        r = ScreenContextKt.action(ctx2, opened2);
                        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            return r;
                        }
                        ctx2.setAppOpened(true);
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 5;
                        objUnreadable = AppToolsKt.unreadable(ctx2, p2, r, anonymousClass1);
                        if (objUnreadable == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objUnreadable;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 4:
                String p5 = (String) anonymousClass1.L$1;
                ctx4 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                p2 = p5;
                objExecute$open2 = $result;
                opened2 = (ActionResult) objExecute$open2;
                ctx2 = ctx4;
                r = ScreenContextKt.action(ctx2, opened2);
                if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    return r;
                }
                ctx2.setAppOpened(true);
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 5;
                objUnreadable = AppToolsKt.unreadable(ctx2, p2, r, anonymousClass1);
                if (objUnreadable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objUnreadable;
            case AppKnowledgeDrafter.MIN_DONE_ACTIONS /* 5 */:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object execute$open(Integer user, ToolContext $ctx, String p, boolean cold, Continuation<? super ActionResult> continuation) {
        ScreenPort screen = PhoneCapabilityKt.getPhone($ctx).getScreen();
        return user != null ? screen.openAppCopy(p, user.intValue(), cold, continuation) : screen.openApp(p, cold, continuation);
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        String it;
        String it2;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String p = EvidenceLogKt.argStr(o, "package");
        if (p == null) {
            return null;
        }
        Object obj = o.get("user");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        return (jsonPrimitive == null || (it = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (it2 = new StringBuilder().append(p).append(" (user ").append(it).append(")").toString()) == null) ? p : it2;
    }

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        String it;
        String it2;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive(true))) {
            return CollectionsKt.emptyList();
        }
        String p = EvidenceLogKt.argStr(o, "package");
        String it3 = null;
        if (p != null) {
            Object obj = o.get("user");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null && (it2 = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                it3 = "(另一份,用户 " + it2 + ")";
            }
            String str = "";
            if (it3 == null) {
                it3 = "";
            }
            ObsKind obsKind = ObsKind.Fact;
            String name = INSTANCE.getName();
            String it4 = (String) log.getAppLabels().get(p);
            if (it4 != null && (it = "(App 名字「" + it4 + "」)") != null) {
                str = it;
            }
            it3 = new Observation(obsKind, name + " 打开了 " + p + it3 + str, PhoneGroupKt.PHONE, (Place) null, (String) null, (List) null, (Trust) null, (String) null, (InputHints) null, 0, 0L, 0, 4088, (DefaultConstructorMarker) null);
        }
        return CollectionsKt.listOfNotNull(it3);
    }
}
