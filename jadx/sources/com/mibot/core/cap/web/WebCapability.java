package com.mibot.core.cap.web;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.cdp.DesktopProfile;
import com.mibot.core.access.AppAccessPolicy;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.capability.Capability;
import com.mibot.core.capability.CapabilityKey;
import com.mibot.core.capability.CapabilityStatus;
import com.mibot.core.capability.Paced;
import com.mibot.core.capability.PromptEnv;
import com.mibot.core.guard.OffScreenGuard;
import com.mibot.core.knowledge.BundledScripts;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.net.UrlHost;
import com.mibot.core.observation.Look;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.AfterTaskMarks;
import com.mibot.core.uistate.AppCopy;
import com.mibot.core.uistate.AppWait;
import com.mibot.core.uistate.DwellStop;
import com.mibot.core.uistate.IdleScroll;
import com.mibot.core.uistate.PlacePace;
import com.mibot.core.uistate.ScreenCheck;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenEvent;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.Surface;
import com.mibot.core.uistate.SystemAction;
import com.mibot.core.uistate.SystemActionResult;
import com.mibot.core.uistate.SystemCommandResult;
import com.mibot.core.uistate.VisibleTextLine;
import com.mibot.core.uistate.WebInfo;
import com.mibot.core.uistate.WheelOutcome;
import com.mibot.core.visual.FrameGrid;
import com.mibot.core.workspace.WorkspacePathCheck;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: WebCapability.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 G2\u00020\u0001:\u0002FGBS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001f\u001a\u00020 H\u0016J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u0006H\u0016J\u0010\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0016J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\"2\u0006\u00101\u001a\u000202H\u0016J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u0002042\u0006\u00105\u001a\u000206H\u0016J\u0018\u00108\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00109\u001a\u00020\u0006H\u0016J \u0010:\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00109\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u001cH\u0016J \u0010<\u001a\u0004\u0018\u00010=2\u0006\u00105\u001a\u0002062\u0006\u0010>\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010?J\u0010\u0010@\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u0006H\u0002J\u0018\u0010B\u001a\u0004\u0018\u00010\u00062\u0006\u0010C\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010DJ\u0018\u0010E\u001a\u0004\u0018\u00010\u00062\u0006\u0010C\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010DR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001cX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010(\u001a\u00020)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010,\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006H"}, d2 = {"Lcom/mibot/core/cap/web/WebCapability;", "Lcom/mibot/core/capability/Capability;", "port", "Lcom/mibot/core/cap/web/WebPort;", "workspacePath", "Lkotlin/Function1;", "", "Lcom/mibot/core/workspace/WorkspacePathCheck;", "pacing", "Lcom/mibot/core/cap/web/PagePacing;", "sitePace", "Lcom/mibot/core/uistate/PlacePace;", "idle", "Lcom/mibot/core/uistate/IdleScroll;", "<init>", "(Lcom/mibot/core/cap/web/WebPort;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/cap/web/PagePacing;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/uistate/IdleScroll;)V", "getPort", "()Lcom/mibot/core/cap/web/WebPort;", "getWorkspacePath", "()Lkotlin/jvm/functions/Function1;", "id", "getId", "()Ljava/lang/String;", "dwell", "Lcom/mibot/core/cap/web/PageDwell;", "getDwell", "()Lcom/mibot/core/cap/web/PageDwell;", "folds", "", "getFolds", "()Z", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/capability/CapabilityStatus;", "tools", "", "Lcom/mibot/core/tool/AgentTool;", "preload", MainScreenWatch.KEY_TASK, "userWords", "text", "family", "Lcom/mibot/core/uistate/ScreenFamily;", "getFamily", "()Lcom/mibot/core/uistate/ScreenFamily;", "surface", "Lcom/mibot/core/uistate/Surface;", "getSurface", "()Lcom/mibot/core/uistate/Surface;", "sections", "env", "Lcom/mibot/core/capability/PromptEnv;", "onTaskStart", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "onUserAnswered", "onOutwardStart", KnowledgeIndex.SITE, "onOutwardEnd", "done", "freshLook", "Lcom/mibot/core/observation/Look;", "withImage", "(Lcom/mibot/core/tool/ToolContext;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "declaredHost", KnowledgeIndex.APP, "pageStart", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Lcom/mibot/core/cap/web/WebPort;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "siteMode", "WebScreen", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebCapability implements Capability {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapabilityKey<WebCapability> KEY = new CapabilityKey<>(WebToolKt.WEB);
    private final PageDwell dwell;
    private final ScreenFamily family;
    private final boolean folds;
    private final String id;
    private final WebPort port;
    private final Surface surface;
    private final Function1<String, WorkspacePathCheck> workspacePath;

    /* JADX INFO: renamed from: com.mibot.core.cap.web.WebCapability$pageStart$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.WebCapability", f = "WebCapability.kt", i = {}, l = {98}, m = "pageStart", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebCapability.this.pageStart(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.WebCapability$siteMode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.WebCapability", f = "WebCapability.kt", i = {}, l = {103}, m = "siteMode", n = {}, s = {})
    static final class C11931 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11931(Continuation<? super C11931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebCapability.this.siteMode(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebCapability(WebPort port, Function1<? super String, ? extends WorkspacePathCheck> function1, PagePacing pacing, Function1<? super String, ? extends PlacePace> sitePace, IdleScroll idle) {
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(sitePace, "sitePace");
        this.port = port;
        this.workspacePath = function1;
        this.id = WebToolKt.WEB;
        this.dwell = new PageDwell(pacing, sitePace, idle, null, null, 24, null);
        this.folds = true;
        this.family = WebToolKt.getWEB_FAMILY();
        WebPort p = this.port;
        this.surface = p != null ? new Surface(WebToolKt.getWEB_FAMILY(), new WebScreen(p, this.dwell), new WebCapability$surface$1$1(this), "the site host shown as currentSite (e.g. shop.example.com)", new WebCapability$surface$1$2(this, p, null)) : null;
    }

    public /* synthetic */ WebCapability(WebPort webPort, Function1 function1, PagePacing pagePacing, Function1 function2, IdleScroll idleScroll, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webPort, function1, (i & 4) != 0 ? PagePacing.INSTANCE.getOff() : pagePacing, (i & 8) != 0 ? new Function1() { // from class: com.mibot.core.cap.web.WebCapability$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebCapability._init_$lambda$0((String) obj);
            }
        } : function2, (i & 16) != 0 ? null : idleScroll);
    }

    @Override // com.mibot.core.capability.Capability
    public void afterWrite(ToolContext ctx, Verb verb, JsonObject result) {
        Capability.DefaultImpls.afterWrite(this, ctx, verb, result);
    }

    @Override // com.mibot.core.capability.Capability
    public Object beforeWrite(ToolContext ctx, Verb verb, boolean outward, Continuation<? super Paced> continuation) {
        return Capability.DefaultImpls.beforeWrite(this, ctx, verb, outward, continuation);
    }

    @Override // com.mibot.core.capability.Capability
    public BundledScripts getScripts() {
        return Capability.DefaultImpls.getScripts(this);
    }

    @Override // com.mibot.core.capability.Capability
    public OffScreenGuard guard() {
        return Capability.DefaultImpls.guard(this);
    }

    public final WebPort getPort() {
        return this.port;
    }

    public final Function1<String, WorkspacePathCheck> getWorkspacePath() {
        return this.workspacePath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PlacePace.NORMAL;
    }

    @Override // com.mibot.core.capability.Capability
    public String getId() {
        return this.id;
    }

    public final PageDwell getDwell() {
        return this.dwell;
    }

    @Override // com.mibot.core.capability.Capability
    public boolean getFolds() {
        return this.folds;
    }

    @Override // com.mibot.core.capability.Capability
    public CapabilityStatus status() {
        return this.port != null ? CapabilityStatus.Available.INSTANCE : new CapabilityStatus.Unavailable("no browser");
    }

    @Override // com.mibot.core.capability.Capability
    public List<AgentTool> tools() {
        return WebGroup.INSTANCE.getTools();
    }

    @Override // com.mibot.core.capability.Capability
    public boolean preload(String task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return this.port != null && AttachedPage.INSTANCE.has(task);
    }

    @Override // com.mibot.core.capability.Capability
    public String userWords(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return AttachedPage.INSTANCE.words(text);
    }

    @Override // com.mibot.core.capability.Capability
    public ScreenFamily getFamily() {
        return this.family;
    }

    @Override // com.mibot.core.capability.Capability
    public Surface getSurface() {
        return this.surface;
    }

    @Override // com.mibot.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        if (env.isOpen(getId())) {
            Iterable $this$any$iv = WebGroup.INSTANCE.getTools();
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    AgentTool it = (AgentTool) element$iv;
                    if (env.getOffered().contains(it.getName())) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return CollectionsKt.listOf(env.gate(Prompts.INSTANCE.capability(WebToolKt.WEB)));
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.mibot.core.capability.Capability
    public void onTaskStart(final ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.set(KEY, this);
        this.dwell.setOnWait(new Function1() { // from class: com.mibot.core.cap.web.WebCapability$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebCapability.onTaskStart$lambda$3(ctx, ((Long) obj).longValue());
            }
        });
        this.dwell.setOnIdleScroll(new Function1() { // from class: com.mibot.core.cap.web.WebCapability$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebCapability.onTaskStart$lambda$4(ctx, ((Integer) obj).intValue());
            }
        });
        this.dwell.setAfterIdle(new AnonymousClass3(ctx, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTaskStart$lambda$3(ToolContext $ctx, long it) {
        $ctx.setPacedWaitMs($ctx.getPacedWaitMs() + it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.WebCapability$onTaskStart$3, reason: invalid class name */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.WebCapability$onTaskStart$3", f = "WebCapability.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ToolContext $ctx;
        int label;
        final /* synthetic */ WebCapability this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ToolContext toolContext, WebCapability webCapability, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$ctx = toolContext;
            this.this$0 = webCapability;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$ctx, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ScreenSession screenSession = ScreenContextKt.getSessions(this.$ctx).get(this.this$0.getId());
                    if (screenSession != null) {
                        this.label = 1;
                        if (screenSession.reprobe(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTaskStart$lambda$4(ToolContext $ctx, int it) {
        $ctx.setIdleScrolls($ctx.getIdleScrolls() + it);
        return Unit.INSTANCE;
    }

    @Override // com.mibot.core.capability.Capability
    public void onUserAnswered(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.dwell.userAnswered();
    }

    @Override // com.mibot.core.capability.Capability
    public void onOutwardStart(ToolContext ctx, String site) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(site, "site");
        this.dwell.outwardStart(site);
    }

    @Override // com.mibot.core.capability.Capability
    public void onOutwardEnd(ToolContext ctx, String site, boolean done) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(site, "site");
        this.dwell.outwardEnd(site, done);
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.web.WebCapability$freshLook$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/observation/Observation;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.web.WebCapability$freshLook$2", f = "WebCapability.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Observation>, Object> {
        final /* synthetic */ WebPort $p;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WebPort webPort, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$p = webPort;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebCapability.this.new AnonymousClass2(this.$p, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Observation> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objPageStart = WebCapability.this.pageStart(this.$p, this);
                    if (objPageStart == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objPageStart;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String it = (String) $result;
            if (it != null) {
                return PageReadsKt.webRead$default(it, null, null, 4, null);
            }
            return null;
        }
    }

    @Override // com.mibot.core.capability.Capability
    public Object freshLook(ToolContext ctx, boolean withImage, Continuation<? super Look> continuation) throws Exception {
        ScreenSession screenSession;
        WebPort p = this.port;
        if (p == null || (screenSession = ScreenContextKt.getSessions(ctx).get(getId())) == null) {
            return null;
        }
        Object objFreshLook = screenSession.freshLook(withImage, new AnonymousClass2(p, null), continuation);
        return objFreshLook == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFreshLook : (Look) objFreshLook;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    public final String declaredHost(String app) throws ArgError {
        boolean z;
        boolean z2;
        if (app.length() > 0) {
            String $this$none$iv = app;
            int i = 0;
            while (true) {
                if (i >= $this$none$iv.length()) {
                    z2 = true;
                    break;
                }
                char element$iv = $this$none$iv.charAt(i);
                if (StringsKt.contains$default((CharSequence) "/:?#@\\ ", element$iv, false, 2, (Object) null)) {
                    z2 = false;
                    break;
                }
                i++;
            }
            z = z2;
        }
        String it = z ? app : null;
        String it2 = it != null ? UrlHost.INSTANCE.of("https://" + it) : null;
        if (it2 == null || !WebCapabilityKt.HOST_RE.matches(it2)) {
            throw new ArgError(KnowledgeIndex.APP, "on the web surface, must be the site host shown as currentSite, e.g. shop.example.com");
        }
        return it2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object pageStart(WebPort p, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        String text;
        Object page;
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
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    anonymousClass1.label = 1;
                    page = p.readPage(3000, 0, false, anonymousClass1);
                    if (page == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    page = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            text = ((PageText) page).getText();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            text = null;
        }
        if (text == null) {
            return null;
        }
        String it = text;
        if (!(StringsKt.isBlank(it) ? false : true)) {
            text = null;
        }
        if (text != null) {
            return "网页正文(开头):\n" + text;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object siteMode(WebPort p, Continuation<? super String> continuation) {
        C11931 c11931;
        Object objSiteMode;
        if (continuation instanceof C11931) {
            c11931 = (C11931) continuation;
            if ((c11931.label & Integer.MIN_VALUE) != 0) {
                c11931.label -= Integer.MIN_VALUE;
            } else {
                c11931 = new C11931(continuation);
            }
        } else {
            c11931 = new C11931(continuation);
        }
        Object $result = c11931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11931.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c11931.label = 1;
                    objSiteMode = p.siteMode(c11931);
                    if (objSiteMode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objSiteMode = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (String) objSiteMode;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\nJ\u000e\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u001cJ6\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J*\u0010%\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J4\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020'2\u001c\u0010+\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0-\u0012\u0006\u0012\u0004\u0018\u00010.0,H\u0082@¢\u0006\u0002\u0010/J\f\u00100\u001a\u00020\f*\u00020\fH\u0002J\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020302H\u0096A¢\u0006\u0002\u0010\nJ(\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u00010\u00152\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u00109J\u0016\u0010:\u001a\u00020'2\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u0010;J\u001c\u0010<\u001a\u00020=2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?02H\u0096A¢\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020BH\u0096A¢\u0006\u0002\u0010\nJ\u0010\u0010C\u001a\u0004\u0018\u00010DH\u0096A¢\u0006\u0002\u0010\nJ\u001e\u0010E\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0096A¢\u0006\u0002\u0010\u0017J\"\u0010F\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096A¢\u0006\u0002\u0010\u0012J\u0010\u0010G\u001a\u0004\u0018\u00010HH\u0096A¢\u0006\u0002\u0010\nJ6\u0010I\u001a\u00020\t2\u001e\u0010J\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150K02022\u0006\u0010\"\u001a\u00020#H\u0096A¢\u0006\u0002\u0010LJ\u0016\u0010M\u001a\u00020'2\u0006\u0010N\u001a\u00020OH\u0096A¢\u0006\u0002\u0010PJ\u000e\u0010Q\u001a\u00020'H\u0096A¢\u0006\u0002\u0010\nJ \u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100K02H\u0096A¢\u0006\u0002\u0010\nJ*\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u00102\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u0010VJ\u001e\u0010W\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00102\u0006\u0010X\u001a\u00020'H\u0096A¢\u0006\u0002\u0010YJ&\u0010Z\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u00152\u0006\u0010X\u001a\u00020'H\u0096A¢\u0006\u0002\u0010[J,\u0010\\\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u00102\b\u0010]\u001a\u0004\u0018\u00010\u00102\b\u00106\u001a\u0004\u0018\u00010\u0010H\u0096A¢\u0006\u0002\u0010^J \u0010_\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0010020`H\u0096A¢\u0006\u0002\u0010\nJ\u0016\u0010a\u001a\n\u0012\u0004\u0012\u00020b\u0018\u000102H\u0096A¢\u0006\u0002\u0010\nJ\u0010\u0010c\u001a\u0004\u0018\u00010dH\u0096A¢\u0006\u0002\u0010\nJ&\u0010e\u001a\u00020f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010g\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010^J\u001e\u0010h\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00102\u0006\u0010i\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010\u0012J\u0016\u0010j\u001a\u00020=2\u0006\u0010+\u001a\u00020kH\u0096A¢\u0006\u0002\u0010lJ\u0018\u0010m\u001a\u0004\u0018\u00010n2\u0006\u0010o\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010pJ&\u0010q\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010i\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010rJ*\u0010s\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010i\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010^J(\u0010t\u001a\u00020'2\u0006\u0010u\u001a\u00020\u00102\b\u0010g\u001a\u0004\u0018\u00010\u00102\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u0010VJ\u0016\u0010v\u001a\u00020'2\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u0010;J6\u0010w\u001a\b\u0012\u0004\u0012\u00020T022\u0006\u0010U\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u00102\u0006\u0010\"\u001a\u00020#2\u0006\u0010x\u001a\u00020\u0015H\u0096A¢\u0006\u0002\u0010yR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010z\u001a\u0004\u0018\u00010{8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020\u007f8VX\u0096\u0005¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0082\u0001"}, d2 = {"Lcom/mibot/core/cap/web/WebCapability$WebScreen;", "Lcom/mibot/core/uistate/ScreenPort;", "port", "Lcom/mibot/core/cap/web/WebPort;", "dwell", "Lcom/mibot/core/cap/web/PageDwell;", "<init>", "(Lcom/mibot/core/cap/web/WebPort;Lcom/mibot/core/cap/web/PageDwell;)V", "back", "Lcom/mibot/core/uistate/ActionResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapshot", "Lcom/mibot/core/uistate/ScreenSnapshot;", "peek", "tapRef", "ref", "", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scroll", "down", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paced", "idle", "action", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withSite", "appCopies", "", "Lcom/mibot/core/uistate/AppCopy;", "awaitAppFree", "Lcom/mibot/core/uistate/AppWait;", "packageName", "userId", "timeoutMs", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "Lcom/mibot/core/uistate/SystemActionResult;", "events", "Lcom/mibot/core/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkAppAccess", "", "checkScreen", "Lcom/mibot/core/uistate/ScreenCheck;", "clearAt", "clearText", "frameGrid", "Lcom/mibot/core/visual/FrameGrid;", "gesture", "paths", "Lkotlin/Pair;", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isProtected", "listApps", "nextEvent", "Lcom/mibot/core/uistate/ScreenEvent;", "kind", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openApp", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openLink", "uri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "otherProfiles", "", "readVisibleText", "Lcom/mibot/core/uistate/VisibleTextLine;", "screenshotPng", "", "setWheel", "Lcom/mibot/core/uistate/WheelOutcome;", "value", "shareText", "text", "systemAction", "Lcom/mibot/core/uistate/SystemAction;", "(Lcom/mibot/core/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/mibot/core/uistate/SystemCommandResult;", DshToolRegistry.COMMAND_TOOL, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeText", "waitFor", "condition", "waitStable", "watchEvents", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterTask", "Lcom/mibot/core/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/mibot/core/uistate/AfterTaskMarks;", "appAccess", "Lcom/mibot/core/access/AppAccessPolicy;", "getAppAccess", "()Lcom/mibot/core/access/AppAccessPolicy;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class WebScreen implements ScreenPort {
        private final PageDwell dwell;
        private final WebPort port;

        @Override // com.mibot.core.uistate.ScreenPort
        public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
            return this.port.appCopies(continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation) {
            return this.port.awaitAppFree(str, num, j, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object awaitChange(long j, Continuation<? super Boolean> continuation) {
            return this.port.awaitChange(j, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
            return this.port.bulkCalendarInsert(list, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object checkAppAccess(Continuation<? super Unit> continuation) {
            return this.port.checkAppAccess(continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
            return this.port.checkScreen(continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation) {
            return this.port.clearAt(i, i2, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object clearText(String str, String str2, Continuation<? super ActionResult> continuation) {
            return this.port.clearText(str, str2, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object frameGrid(Continuation<? super FrameGrid> continuation) {
            return this.port.frameGrid(continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation) {
            return this.port.gesture(list, j, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public AfterTaskMarks getAfterTask() {
            return this.port.getAfterTask();
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public AppAccessPolicy getAppAccess() {
            return this.port.getAppAccess();
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object idleScroll(double d, Continuation<? super Boolean> continuation) {
            return this.port.idleScroll(d, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object isProtected(Continuation<? super Boolean> continuation) {
            return this.port.isProtected(continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
            return this.port.listApps(continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation) {
            return this.port.nextEvent(str, str2, j, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation) {
            return this.port.openApp(str, z, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation) {
            return this.port.openAppCopy(str, i, z, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
            return this.port.openLink(str, str2, str3, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
            return this.port.otherProfiles(continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
            return this.port.readVisibleText(continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object screenshotPng(Continuation<? super byte[]> continuation) {
            return this.port.screenshotPng(continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation) {
            return this.port.setWheel(str, str2, str3, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object shareText(String str, String str2, Continuation<? super ActionResult> continuation) {
            return this.port.shareText(str, str2, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation) {
            return this.port.systemAction(systemAction, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation) {
            return this.port.systemCommand(str, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation) {
            return this.port.typeAt(i, i2, str, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
            return this.port.typeText(str, str2, str3, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation) {
            return this.port.waitFor(str, str2, j, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object waitStable(long j, Continuation<? super Boolean> continuation) {
            return this.port.waitStable(j, continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) {
            return this.port.watchEvents(str, str2, j, i, continuation);
        }

        public WebScreen(WebPort port, PageDwell dwell) {
            Intrinsics.checkNotNullParameter(port, "port");
            Intrinsics.checkNotNullParameter(dwell, "dwell");
            this.port = port;
            this.dwell = dwell;
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object back(Continuation<? super ActionResult> continuation) {
            return paced(true, new WebCapability$WebScreen$back$2(this, null), continuation);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.mibot.core.uistate.ScreenPort
        public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
            WebCapability$WebScreen$snapshot$1 webCapability$WebScreen$snapshot$1;
            Object objSnapshot;
            WebScreen webScreen;
            if (continuation instanceof WebCapability$WebScreen$snapshot$1) {
                webCapability$WebScreen$snapshot$1 = (WebCapability$WebScreen$snapshot$1) continuation;
                if ((webCapability$WebScreen$snapshot$1.label & Integer.MIN_VALUE) != 0) {
                    webCapability$WebScreen$snapshot$1.label -= Integer.MIN_VALUE;
                } else {
                    webCapability$WebScreen$snapshot$1 = new WebCapability$WebScreen$snapshot$1(this, continuation);
                }
            } else {
                webCapability$WebScreen$snapshot$1 = new WebCapability$WebScreen$snapshot$1(this, continuation);
            }
            Object $result = webCapability$WebScreen$snapshot$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (webCapability$WebScreen$snapshot$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    WebPort webPort = this.port;
                    webCapability$WebScreen$snapshot$1.L$0 = this;
                    webCapability$WebScreen$snapshot$1.label = 1;
                    objSnapshot = webPort.snapshot(webCapability$WebScreen$snapshot$1);
                    if (objSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    webScreen = this;
                    break;
                case 1:
                    webScreen = (WebScreen) webCapability$WebScreen$snapshot$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objSnapshot = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return webScreen.withSite((ScreenSnapshot) objSnapshot);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.mibot.core.uistate.ScreenPort
        public Object peek(Continuation<? super ScreenSnapshot> continuation) {
            WebCapability$WebScreen$peek$1 webCapability$WebScreen$peek$1;
            Object objPeek;
            WebScreen webScreen;
            if (continuation instanceof WebCapability$WebScreen$peek$1) {
                webCapability$WebScreen$peek$1 = (WebCapability$WebScreen$peek$1) continuation;
                if ((webCapability$WebScreen$peek$1.label & Integer.MIN_VALUE) != 0) {
                    webCapability$WebScreen$peek$1.label -= Integer.MIN_VALUE;
                } else {
                    webCapability$WebScreen$peek$1 = new WebCapability$WebScreen$peek$1(this, continuation);
                }
            } else {
                webCapability$WebScreen$peek$1 = new WebCapability$WebScreen$peek$1(this, continuation);
            }
            Object $result = webCapability$WebScreen$peek$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (webCapability$WebScreen$peek$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    WebPort webPort = this.port;
                    webCapability$WebScreen$peek$1.L$0 = this;
                    webCapability$WebScreen$peek$1.label = 1;
                    objPeek = webPort.peek(webCapability$WebScreen$peek$1);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    webScreen = this;
                    break;
                case 1:
                    webScreen = (WebScreen) webCapability$WebScreen$peek$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objPeek = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return webScreen.withSite((ScreenSnapshot) objPeek);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object tapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
            return paced(true, new WebCapability$WebScreen$tapRef$2(this, ref, snapshotId, null), continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object tapXY(int x, int y, Continuation<? super ActionResult> continuation) {
            return paced(false, new WebCapability$WebScreen$tapXY$2(this, x, y, null), continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object doubleTapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
            return paced(true, new WebCapability$WebScreen$doubleTapRef$2(this, ref, snapshotId, null), continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object doubleTapXY(int x, int y, Continuation<? super ActionResult> continuation) {
            return paced(false, new WebCapability$WebScreen$doubleTapXY$2(this, x, y, null), continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object pressKey(int keyCode, Continuation<? super ActionResult> continuation) {
            return paced(true, new WebCapability$WebScreen$pressKey$2(this, keyCode, null), continuation);
        }

        @Override // com.mibot.core.uistate.ScreenPort
        public Object swipe(int x1, int y1, int x2, int y2, long durationMs, Continuation<? super ActionResult> continuation) {
            return paced(false, new WebCapability$WebScreen$swipe$2(this, x1, y1, x2, y2, durationMs, null), continuation);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00cf A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:36:0x00e8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:40:0x0104 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x0105  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        @Override // com.mibot.core.uistate.ScreenPort
        public Object scroll(String ref, String str, boolean down, Continuation<? super ActionResult> continuation) {
            WebCapability$WebScreen$scroll$1 webCapability$WebScreen$scroll$1;
            String snapshotId;
            Object objBefore$default;
            WebScreen webScreen;
            String ref2;
            Object objScrollMark;
            String ref3;
            WebScreen webScreen2;
            Set<String> set;
            Object objScroll;
            Set<String> set2;
            Object obj;
            WebScreen webScreen3;
            PageDwell pageDwell;
            WebPort webPort;
            if (continuation instanceof WebCapability$WebScreen$scroll$1) {
                webCapability$WebScreen$scroll$1 = (WebCapability$WebScreen$scroll$1) continuation;
                if ((webCapability$WebScreen$scroll$1.label & Integer.MIN_VALUE) != 0) {
                    webCapability$WebScreen$scroll$1.label -= Integer.MIN_VALUE;
                } else {
                    webCapability$WebScreen$scroll$1 = new WebCapability$WebScreen$scroll$1(this, continuation);
                }
            } else {
                webCapability$WebScreen$scroll$1 = new WebCapability$WebScreen$scroll$1(this, continuation);
            }
            WebCapability$WebScreen$scroll$1 webCapability$WebScreen$scroll$2 = webCapability$WebScreen$scroll$1;
            Object $result = webCapability$WebScreen$scroll$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (webCapability$WebScreen$scroll$2.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        snapshotId = str;
                        if (!down) {
                            WebPort webPort2 = this.port;
                            webCapability$WebScreen$scroll$2.label = 1;
                            Object objScroll2 = webPort2.scroll(ref, snapshotId, false, webCapability$WebScreen$scroll$2);
                            return objScroll2 == coroutine_suspended ? coroutine_suspended : objScroll2;
                        }
                        PageDwell pageDwell2 = this.dwell;
                        WebPort webPort3 = this.port;
                        webCapability$WebScreen$scroll$2.L$0 = this;
                        webCapability$WebScreen$scroll$2.L$1 = ref;
                        webCapability$WebScreen$scroll$2.L$2 = snapshotId;
                        webCapability$WebScreen$scroll$2.label = 2;
                        objBefore$default = PageDwell.before$default(pageDwell2, null, webPort3, false, webCapability$WebScreen$scroll$2, 1, null);
                        if (objBefore$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        webScreen = this;
                        ref2 = ref;
                        ((Number) objBefore$default).longValue();
                        PageDwell pageDwell3 = webScreen.dwell;
                        WebPort webPort4 = webScreen.port;
                        webCapability$WebScreen$scroll$2.L$0 = webScreen;
                        webCapability$WebScreen$scroll$2.L$1 = ref2;
                        webCapability$WebScreen$scroll$2.L$2 = snapshotId;
                        webCapability$WebScreen$scroll$2.label = 3;
                        objScrollMark = pageDwell3.scrollMark(webPort4, webCapability$WebScreen$scroll$2);
                        if (objScrollMark == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        WebScreen webScreen4 = webScreen;
                        ref3 = ref2;
                        webScreen2 = webScreen4;
                        set = (Set) objScrollMark;
                        WebPort webPort5 = webScreen2.port;
                        webCapability$WebScreen$scroll$2.L$0 = webScreen2;
                        webCapability$WebScreen$scroll$2.L$1 = set;
                        webCapability$WebScreen$scroll$2.L$2 = null;
                        webCapability$WebScreen$scroll$2.label = 4;
                        objScroll = webPort5.scroll(ref3, snapshotId, true, webCapability$WebScreen$scroll$2);
                        if (objScroll == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        WebScreen webScreen5 = webScreen2;
                        set2 = set;
                        obj = objScroll;
                        webScreen3 = webScreen5;
                        pageDwell = webScreen3.dwell;
                        webPort = webScreen3.port;
                        webCapability$WebScreen$scroll$2.L$0 = obj;
                        webCapability$WebScreen$scroll$2.L$1 = null;
                        webCapability$WebScreen$scroll$2.label = 5;
                        if (pageDwell.afterScroll(webPort, set2, webCapability$WebScreen$scroll$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return obj;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    case 2:
                        String snapshotId2 = (String) webCapability$WebScreen$scroll$2.L$2;
                        ref2 = (String) webCapability$WebScreen$scroll$2.L$1;
                        webScreen = (WebScreen) webCapability$WebScreen$scroll$2.L$0;
                        ResultKt.throwOnFailure($result);
                        snapshotId = snapshotId2;
                        objBefore$default = $result;
                        ((Number) objBefore$default).longValue();
                        PageDwell pageDwell4 = webScreen.dwell;
                        WebPort webPort6 = webScreen.port;
                        webCapability$WebScreen$scroll$2.L$0 = webScreen;
                        webCapability$WebScreen$scroll$2.L$1 = ref2;
                        webCapability$WebScreen$scroll$2.L$2 = snapshotId;
                        webCapability$WebScreen$scroll$2.label = 3;
                        objScrollMark = pageDwell4.scrollMark(webPort6, webCapability$WebScreen$scroll$2);
                        if (objScrollMark == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        WebScreen webScreen6 = webScreen;
                        ref3 = ref2;
                        webScreen2 = webScreen6;
                        set = (Set) objScrollMark;
                        WebPort webPort7 = webScreen2.port;
                        webCapability$WebScreen$scroll$2.L$0 = webScreen2;
                        webCapability$WebScreen$scroll$2.L$1 = set;
                        webCapability$WebScreen$scroll$2.L$2 = null;
                        webCapability$WebScreen$scroll$2.label = 4;
                        objScroll = webPort7.scroll(ref3, snapshotId, true, webCapability$WebScreen$scroll$2);
                        if (objScroll == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        WebScreen webScreen7 = webScreen2;
                        set2 = set;
                        obj = objScroll;
                        webScreen3 = webScreen7;
                        pageDwell = webScreen3.dwell;
                        webPort = webScreen3.port;
                        webCapability$WebScreen$scroll$2.L$0 = obj;
                        webCapability$WebScreen$scroll$2.L$1 = null;
                        webCapability$WebScreen$scroll$2.label = 5;
                        if (pageDwell.afterScroll(webPort, set2, webCapability$WebScreen$scroll$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return obj;
                    case 3:
                        String snapshotId3 = (String) webCapability$WebScreen$scroll$2.L$2;
                        String ref4 = (String) webCapability$WebScreen$scroll$2.L$1;
                        WebScreen webScreen8 = (WebScreen) webCapability$WebScreen$scroll$2.L$0;
                        ResultKt.throwOnFailure($result);
                        snapshotId = snapshotId3;
                        objScrollMark = $result;
                        ref3 = ref4;
                        webScreen2 = webScreen8;
                        set = (Set) objScrollMark;
                        WebPort webPort8 = webScreen2.port;
                        webCapability$WebScreen$scroll$2.L$0 = webScreen2;
                        webCapability$WebScreen$scroll$2.L$1 = set;
                        webCapability$WebScreen$scroll$2.L$2 = null;
                        webCapability$WebScreen$scroll$2.label = 4;
                        objScroll = webPort8.scroll(ref3, snapshotId, true, webCapability$WebScreen$scroll$2);
                        if (objScroll == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        WebScreen webScreen9 = webScreen2;
                        set2 = set;
                        obj = objScroll;
                        webScreen3 = webScreen9;
                        pageDwell = webScreen3.dwell;
                        webPort = webScreen3.port;
                        webCapability$WebScreen$scroll$2.L$0 = obj;
                        webCapability$WebScreen$scroll$2.L$1 = null;
                        webCapability$WebScreen$scroll$2.label = 5;
                        if (pageDwell.afterScroll(webPort, set2, webCapability$WebScreen$scroll$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return obj;
                    case 4:
                        Set<String> set3 = (Set) webCapability$WebScreen$scroll$2.L$1;
                        WebScreen webScreen10 = (WebScreen) webCapability$WebScreen$scroll$2.L$0;
                        ResultKt.throwOnFailure($result);
                        webScreen3 = webScreen10;
                        set2 = set3;
                        obj = $result;
                        pageDwell = webScreen3.dwell;
                        webPort = webScreen3.port;
                        webCapability$WebScreen$scroll$2.L$0 = obj;
                        webCapability$WebScreen$scroll$2.L$1 = null;
                        webCapability$WebScreen$scroll$2.label = 5;
                        if (pageDwell.afterScroll(webPort, set2, webCapability$WebScreen$scroll$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return obj;
                    case 5:
                        Object obj2 = webCapability$WebScreen$scroll$2.L$0;
                        ResultKt.throwOnFailure($result);
                        return obj2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (DwellStop e) {
                return new ActionResult.Failed(e.getCode(), e.getDetail());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object paced(boolean idle, Function1<? super Continuation<? super ActionResult>, ? extends Object> function1, Continuation<? super ActionResult> continuation) {
            WebCapability$WebScreen$paced$1 webCapability$WebScreen$paced$1;
            Object objBefore$default;
            if (continuation instanceof WebCapability$WebScreen$paced$1) {
                webCapability$WebScreen$paced$1 = (WebCapability$WebScreen$paced$1) continuation;
                if ((webCapability$WebScreen$paced$1.label & Integer.MIN_VALUE) != 0) {
                    webCapability$WebScreen$paced$1.label -= Integer.MIN_VALUE;
                } else {
                    webCapability$WebScreen$paced$1 = new WebCapability$WebScreen$paced$1(this, continuation);
                }
            } else {
                webCapability$WebScreen$paced$1 = new WebCapability$WebScreen$paced$1(this, continuation);
            }
            Object $result = webCapability$WebScreen$paced$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (webCapability$WebScreen$paced$1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        PageDwell pageDwell = this.dwell;
                        WebPort webPort = this.port;
                        boolean idle2 = idle;
                        if (!idle2) {
                            webPort = null;
                        }
                        webCapability$WebScreen$paced$1.L$0 = function1;
                        webCapability$WebScreen$paced$1.label = 1;
                        objBefore$default = PageDwell.before$default(pageDwell, null, webPort, false, webCapability$WebScreen$paced$1, 5, null);
                        if (objBefore$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        Function1<? super Continuation<? super ActionResult>, ? extends Object> function2 = (Function1) webCapability$WebScreen$paced$1.L$0;
                        ResultKt.throwOnFailure($result);
                        function1 = function2;
                        objBefore$default = $result;
                        break;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ((Number) objBefore$default).longValue();
                webCapability$WebScreen$paced$1.L$0 = null;
                webCapability$WebScreen$paced$1.label = 2;
                Object objInvoke = function1.invoke(webCapability$WebScreen$paced$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke;
            } catch (DwellStop e) {
                return new ActionResult.Failed(e.getCode(), e.getDetail());
            }
        }

        private final ScreenSnapshot withSite(ScreenSnapshot $this$withSite) {
            WebInfo w = $this$withSite.getWeb();
            if (w != null) {
                this.dwell.seen(w.getUrl());
                String strOf = UrlHost.INSTANCE.of(w.getUrl());
                if (strOf == null) {
                    strOf = $this$withSite.getPackageName();
                }
                ScreenSnapshot screenSnapshotCopy = $this$withSite.copy((8189 & 1) != 0 ? $this$withSite.snapshotId : null, (8189 & 2) != 0 ? $this$withSite.packageName : strOf, (8189 & 4) != 0 ? $this$withSite.elements : null, (8189 & 8) != 0 ? $this$withSite.width : 0, (8189 & 16) != 0 ? $this$withSite.height : 0, (8189 & 32) != 0 ? $this$withSite.changedDuringRead : false, (8189 & 64) != 0 ? $this$withSite.protected : false, (8189 & 128) != 0 ? $this$withSite.hasWindow : false, (8189 & 256) != 0 ? $this$withSite.web : null, (8189 & 512) != 0 ? $this$withSite.unreadableApp : null, (8189 & 1024) != 0 ? $this$withSite.windows : null, (8189 & 2048) != 0 ? $this$withSite.opened : null, (8189 & 4096) != 0 ? $this$withSite.captureError : null);
                if (screenSnapshotCopy != null) {
                    return screenSnapshotCopy;
                }
            }
            return $this$withSite;
        }
    }

    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/cap/web/WebCapability$Companion;", "", "<init>", "()V", "KEY", "Lcom/mibot/core/capability/CapabilityKey;", "Lcom/mibot/core/cap/web/WebCapability;", "getKEY", "()Lcom/mibot/core/capability/CapabilityKey;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapabilityKey<WebCapability> getKEY() {
            return WebCapability.KEY;
        }
    }
}
