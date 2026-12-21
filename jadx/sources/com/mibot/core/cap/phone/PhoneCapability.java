package com.mibot.core.cap.phone;

import androidx.core.app.NotificationCompat;
import com.mibot.core.access.AppAccessState;
import com.mibot.core.capability.Capability;
import com.mibot.core.capability.CapabilityKey;
import com.mibot.core.capability.CapabilityStatus;
import com.mibot.core.capability.Paced;
import com.mibot.core.capability.PromptEnv;
import com.mibot.core.guard.OffScreenGuard;
import com.mibot.core.knowledge.BundledScripts;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.Look;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.DwellStop;
import com.mibot.core.uistate.DwellStopKt;
import com.mibot.core.uistate.EffectKind;
import com.mibot.core.uistate.IdleScroll;
import com.mibot.core.uistate.PlacePace;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenSession;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.Surface;
import com.mibot.core.uistate.UiElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneCapability.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u0000 L2\u00020\u0001:\u0001LBC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010 \u001a\u00020!H\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u001c2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0016J \u00102\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0005H\u0016J(\u00105\u001a\u0002062\u0006\u0010/\u001a\u0002002\b\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010:J\"\u0010;\u001a\u00020.2\u0006\u0010/\u001a\u0002002\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010<\u001a\u00020=H\u0016J \u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010/\u001a\u0002002\u0006\u0010@\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010AR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0014\u0010\"\u001a\u00020#X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010B\u001a\u00020CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001a\u0010H\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0013\"\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneCapability;", "Lcom/mibot/core/capability/Capability;", "screen", "Lcom/mibot/core/uistate/ScreenPort;", "deepLinks", "", "pacing", "Lcom/mibot/core/cap/phone/AppPacing;", "appPace", "Lkotlin/Function1;", "", "Lcom/mibot/core/uistate/PlacePace;", "idle", "Lcom/mibot/core/uistate/IdleScroll;", "<init>", "(Lcom/mibot/core/uistate/ScreenPort;ZLcom/mibot/core/cap/phone/AppPacing;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/uistate/IdleScroll;)V", "getScreen", "()Lcom/mibot/core/uistate/ScreenPort;", "getDeepLinks", "()Z", "dwell", "Lcom/mibot/core/cap/phone/AppDwell;", "getDwell", "()Lcom/mibot/core/cap/phone/AppDwell;", "id", "getId", "()Ljava/lang/String;", "tools", "", "Lcom/mibot/core/tool/AgentTool;", "folds", "getFolds", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/capability/CapabilityStatus;", "family", "Lcom/mibot/core/uistate/ScreenFamily;", "getFamily", "()Lcom/mibot/core/uistate/ScreenFamily;", "surface", "Lcom/mibot/core/uistate/Surface;", "getSurface", "()Lcom/mibot/core/uistate/Surface;", "sections", "env", "Lcom/mibot/core/capability/PromptEnv;", "onTaskStart", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "onUserAnswered", "onOutwardEnd", KnowledgeIndex.SITE, "done", "beforeWrite", "Lcom/mibot/core/capability/Paced;", "verb", "Lcom/mibot/core/tool/Verb;", "outward", "(Lcom/mibot/core/tool/ToolContext;Lcom/mibot/core/tool/Verb;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterWrite", "result", "Lkotlinx/serialization/json/JsonObject;", "freshLook", "Lcom/mibot/core/observation/Look;", "withImage", "(Lcom/mibot/core/tool/ToolContext;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commandFailures", "", "getCommandFailures", "()I", "setCommandFailures", "(I)V", "commandSteered", "getCommandSteered", "setCommandSteered", "(Z)V", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneCapability implements Capability {
    private static final String APP_ACCESS = "app-access";
    private int commandFailures;
    private boolean commandSteered;
    private final boolean deepLinks;
    private final AppDwell dwell;
    private final ScreenFamily family;
    private final boolean folds;
    private final String id;
    private final ScreenPort screen;
    private final Surface surface;
    private final List<AgentTool> tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapabilityKey<PhoneCapability> KEY = new CapabilityKey<>("phone");
    private static final Set<Verb> SECTION_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.LaunchApp, Verb.ListApps});
    private static final Set<Verb> BROWSES = SetsKt.setOf((Object[]) new Verb[]{Verb.Tap, Verb.Swipe, Verb.Back, Verb.PressKey, Verb.PhoneGesture});
    private static final Set<Verb> IDLE_BEFORE = SetsKt.setOf((Object[]) new Verb[]{Verb.Back, Verb.PressKey, Verb.Scroll});

    /* JADX INFO: renamed from: com.mibot.core.cap.phone.PhoneCapability$beforeWrite$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneCapability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.phone.PhoneCapability", f = "PhoneCapability.kt", i = {}, l = {92}, m = "beforeWrite", n = {}, s = {})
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
            return PhoneCapability.this.beforeWrite(null, null, false, this);
        }
    }

    public PhoneCapability(ScreenPort screen, boolean deepLinks, AppPacing pacing, Function1<? super String, ? extends PlacePace> appPace, IdleScroll idle) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(appPace, "appPace");
        this.screen = screen;
        this.deepLinks = deepLinks;
        this.dwell = new AppDwell(pacing, appPace, idle, null, null, 24, null);
        this.id = "phone";
        this.tools = PhoneGroup.INSTANCE.getTools();
        this.folds = true;
        this.family = PhoneGroupKt.getPHONE_FAMILY();
        this.surface = new Surface(PhoneGroupKt.getPHONE_FAMILY(), this.screen, new Function1() { // from class: com.mibot.core.cap.phone.PhoneCapability$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneCapability.surface$lambda$1((String) obj);
            }
        }, "the exact package name of the app", null, 16, null);
    }

    public /* synthetic */ PhoneCapability(ScreenPort screenPort, boolean z, AppPacing appPacing, Function1 function1, IdleScroll idleScroll, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenPort, z, (i & 4) != 0 ? AppPacing.INSTANCE.getOff() : appPacing, (i & 8) != 0 ? new Function1() { // from class: com.mibot.core.cap.phone.PhoneCapability$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneCapability._init_$lambda$0((String) obj);
            }
        } : function1, (i & 16) != 0 ? null : idleScroll);
    }

    @Override // com.mibot.core.capability.Capability
    public BundledScripts getScripts() {
        return Capability.DefaultImpls.getScripts(this);
    }

    @Override // com.mibot.core.capability.Capability
    public OffScreenGuard guard() {
        return Capability.DefaultImpls.guard(this);
    }

    @Override // com.mibot.core.capability.Capability
    public void onOutwardStart(ToolContext ctx, String site) {
        Capability.DefaultImpls.onOutwardStart(this, ctx, site);
    }

    @Override // com.mibot.core.capability.Capability
    public boolean preload(String task) {
        return Capability.DefaultImpls.preload(this, task);
    }

    @Override // com.mibot.core.capability.Capability
    public String userWords(String text) {
        return Capability.DefaultImpls.userWords(this, text);
    }

    public final ScreenPort getScreen() {
        return this.screen;
    }

    public final boolean getDeepLinks() {
        return this.deepLinks;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PlacePace.NORMAL;
    }

    public final AppDwell getDwell() {
        return this.dwell;
    }

    @Override // com.mibot.core.capability.Capability
    public String getId() {
        return this.id;
    }

    @Override // com.mibot.core.capability.Capability
    public boolean getFolds() {
        return this.folds;
    }

    @Override // com.mibot.core.capability.Capability
    public CapabilityStatus status() {
        return CapabilityStatus.Available.INSTANCE;
    }

    @Override // com.mibot.core.capability.Capability
    public List<AgentTool> tools() {
        return this.tools;
    }

    @Override // com.mibot.core.capability.Capability
    public ScreenFamily getFamily() {
        return this.family;
    }

    @Override // com.mibot.core.capability.Capability
    public Surface getSurface() {
        return this.surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String surface$lambda$1(String app) throws ArgError {
        Intrinsics.checkNotNullParameter(app, "app");
        if (!ToolsKt.getPACKAGE_NAME_RE().matches(app)) {
            throw new ArgError(KnowledgeIndex.APP, "must be an Android package name");
        }
        return app;
    }

    @Override // com.mibot.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        boolean z;
        Intrinsics.checkNotNullParameter(env, "env");
        if (env.isOpen(getId())) {
            Iterable $this$none$iv = this.tools;
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it = $this$none$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv = it.next();
                    AgentTool it2 = (AgentTool) element$iv;
                    if (SECTION_VERBS.contains(it2.getVerb()) && env.getOffered().contains(it2.getName())) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (!z) {
                AppAccessState access = this.screen.getAppAccess().current();
                String[] strArr = new String[2];
                strArr[0] = env.gate(Prompts.INSTANCE.capability("phone"));
                String strCapability = Prompts.INSTANCE.capability(APP_ACCESS);
                if (!((access.getAvailable() && access.getBlocked().isEmpty()) ? false : true)) {
                    strCapability = null;
                }
                strArr[1] = strCapability;
                return CollectionsKt.listOfNotNull((Object[]) strArr);
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.mibot.core.capability.Capability
    public void onTaskStart(final ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.set(KEY, this);
        this.dwell.setOnIdleScroll(new Function0() { // from class: com.mibot.core.cap.phone.PhoneCapability$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneCapability.onTaskStart$lambda$4(ctx, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTaskStart$lambda$4(ToolContext $ctx, PhoneCapability this$0) {
        ScreenSession screenSession = ScreenContextKt.getSessions($ctx).get(this$0.getId());
        if (screenSession != null) {
            screenSession.movedByMika();
        }
        return Unit.INSTANCE;
    }

    @Override // com.mibot.core.capability.Capability
    public void onUserAnswered(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.dwell.userAnswered();
    }

    @Override // com.mibot.core.capability.Capability
    public void onOutwardEnd(ToolContext ctx, String site, boolean done) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(site, "site");
        this.dwell.outwardEnd(site, done);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.capability.Capability
    public Object beforeWrite(ToolContext ctx, Verb verb, boolean outward, Continuation<? super Paced> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objBefore;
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
                    if (!this.dwell.getPaced()) {
                        return Paced.INSTANCE.getNONE();
                    }
                    ScreenSession screenSession = ScreenContextKt.getSessions(ctx).get(getId());
                    ScreenSnapshot shown = screenSession != null ? screenSession.getLastSnapshot() : null;
                    AppDwell appDwell = this.dwell;
                    String packageName = shown != null ? shown.getPackageName() : null;
                    int iTextChars$core = shown != null ? INSTANCE.textChars$core(shown) : 0;
                    boolean outward2 = !outward && CollectionsKt.contains(BROWSES, verb);
                    ScreenPort screenPort = this.screen;
                    if (!CollectionsKt.contains(IDLE_BEFORE, verb)) {
                        screenPort = null;
                    }
                    anonymousClass2.label = 1;
                    objBefore = appDwell.before(packageName, iTextChars$core, outward2, screenPort, anonymousClass2);
                    if (objBefore == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objBefore = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AppDwell.Dwelt d = (AppDwell.Dwelt) objBefore;
            return new Paced(d.getWaitMs(), d.getIdleScrolls(), null, 4, null);
        } catch (DwellStop e) {
            return new Paced(0L, 0, DwellStopKt.dwellStopped(e), 3, null);
        }
    }

    @Override // com.mibot.core.capability.Capability
    public void afterWrite(ToolContext ctx, Verb verb, JsonObject result) {
        ScreenSnapshot lastSnapshot;
        String contentOrNull;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.dwell.getPaced()) {
            Object obj = result.get("effect");
            String app = null;
            JsonObject effect = obj instanceof JsonObject ? (JsonObject) obj : null;
            EffectKind.Companion companion = EffectKind.INSTANCE;
            JsonElement jsonElement = effect != null ? (JsonElement) effect.get((Object) "kind") : null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            EffectKind kind = companion.of(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null);
            boolean newScreen = kind == EffectKind.Done || kind == EffectKind.PlaceChanged;
            JsonElement jsonElement2 = effect != null ? (JsonElement) effect.get((Object) "to") : null;
            JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            if (jsonPrimitive2 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                ScreenSession screenSession = ScreenContextKt.getSessions(ctx).get(getId());
                if (screenSession != null && (lastSnapshot = screenSession.getLastSnapshot()) != null) {
                    app = lastSnapshot.getPackageName();
                }
            } else {
                app = contentOrNull;
            }
            this.dwell.after(app, newScreen, verb != Verb.Scroll);
        }
    }

    @Override // com.mibot.core.capability.Capability
    public Object freshLook(ToolContext ctx, boolean withImage, Continuation<? super Look> continuation) {
        ScreenSession screenSession = ScreenContextKt.getSessions(ctx).get(getId());
        if (screenSession == null) {
            return null;
        }
        Object objFreshLook$default = ScreenSession.freshLook$default(screenSession, withImage, null, continuation, 2, null);
        return objFreshLook$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFreshLook$default : (Look) objFreshLook$default;
    }

    public final int getCommandFailures() {
        return this.commandFailures;
    }

    public final void setCommandFailures(int i) {
        this.commandFailures = i;
    }

    public final boolean getCommandSteered() {
        return this.commandSteered;
    }

    public final void setCommandSteered(boolean z) {
        this.commandSteered = z;
    }

    /* JADX INFO: compiled from: PhoneCapability.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneCapability$Companion;", "", "<init>", "()V", "KEY", "Lcom/mibot/core/capability/CapabilityKey;", "Lcom/mibot/core/cap/phone/PhoneCapability;", "getKEY", "()Lcom/mibot/core/capability/CapabilityKey;", "SECTION_VERBS", "", "Lcom/mibot/core/tool/Verb;", "APP_ACCESS", "", "BROWSES", "IDLE_BEFORE", "textChars", "", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", "textChars$core", "tools", "", "Lcom/mibot/core/tool/AgentTool;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapabilityKey<PhoneCapability> getKEY() {
            return PhoneCapability.KEY;
        }

        public final int textChars$core(ScreenSnapshot s) {
            Intrinsics.checkNotNullParameter(s, "s");
            Iterable $this$filter$iv = s.getElements();
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$filter$iv.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv = it.next();
                UiElement it2 = (UiElement) element$iv$iv;
                if (!it2.getEditable() && !it2.getHint()) {
                    z = true;
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            int iCodePointCount = 0;
            for (UiElement it3 : (List) destination$iv$iv) {
                iCodePointCount += it3.getName().codePointCount(0, it3.getName().length());
            }
            return iCodePointCount;
        }

        public final List<AgentTool> tools() {
            return PhoneGroup.INSTANCE.getTools();
        }
    }
}
