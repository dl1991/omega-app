package com.mibot.core.cap.sandbox;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.web.WebLimitsKt;
import com.mibot.core.capability.Capability;
import com.mibot.core.capability.CapabilityKey;
import com.mibot.core.capability.CapabilityStatus;
import com.mibot.core.capability.Paced;
import com.mibot.core.capability.PromptEnv;
import com.mibot.core.guard.OffScreenGuard;
import com.mibot.core.knowledge.BundledScripts;
import com.mibot.core.observation.Look;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.Surface;
import com.openminis.app.ui.navigation.Routes;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxCapability.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 /2\u00020\u0001:\u0001/Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0018\u001a\u00020\bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u001f2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020.H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010&\u001a\u00020'X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u00060"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxCapability;", "Lcom/mibot/core/capability/Capability;", "port", "Lcom/mibot/core/cap/sandbox/SandboxPort;", "workspace", "Lkotlin/Function0;", "", "visionEnabled", "", "onCommand", "Lkotlin/Function1;", "", "onProgress", "onPreparing", "onScript", "<init>", "(Lcom/mibot/core/cap/sandbox/SandboxPort;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "id", "getId", "()Ljava/lang/String;", "runner", "Lcom/mibot/core/cap/sandbox/SandboxTools;", "getRunner", "()Lcom/mibot/core/cap/sandbox/SandboxTools;", "available", "folds", "getFolds", "()Z", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/capability/CapabilityStatus;", "tools", "", "Lcom/mibot/core/tool/AgentTool;", "preload", MainScreenWatch.KEY_TASK, "sections", "env", "Lcom/mibot/core/capability/PromptEnv;", "scripts", "Lcom/mibot/core/knowledge/BundledScripts;", "getScripts", "()Lcom/mibot/core/knowledge/BundledScripts;", "onTaskStart", "ctx", "Lcom/mibot/core/tool/ToolContext;", "guard", "Lcom/mibot/core/guard/OffScreenGuard;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxCapability implements Capability {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapabilityKey<SandboxCapability> KEY = new CapabilityKey<>("sandbox");
    public static final String NETWORK_OFF = "off. Commands cannot reach the internet (no pip/npm/apk installs, no downloads). If the task really needs the network, tell the user they can turn on \"Allow scripts to go online\" (允许脚本联网) in Omega's settings.";
    public static final String NETWORK_ON = "on. The user allowed the sandbox to use the network; anything you send out leaves the phone, so only fetch what the task needs.";
    public static final String PREPARING = "The environment is still being set up in the background. The first tool call waits for it (up to about two minutes); if it is still not ready, the tool says so.";
    private final boolean folds;
    private final String id;
    private final SandboxPort port;
    private final SandboxTools runner;
    private final BundledScripts scripts;

    public SandboxCapability(SandboxPort port, Function0<String> workspace, boolean visionEnabled, Function1<? super String, Unit> onCommand, Function1<? super String, Unit> onProgress, Function0<Unit> onPreparing, Function1<? super String, Unit> function1) {
        SandboxTools sandboxTools;
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(onCommand, "onCommand");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onPreparing, "onPreparing");
        this.port = port;
        this.id = "sandbox";
        SandboxPort it = this.port;
        if (it != null) {
            sandboxTools = new SandboxTools(it, workspace, visionEnabled, null, onCommand, onProgress, onPreparing, function1, 0L, 264, null);
        } else {
            sandboxTools = null;
        }
        this.runner = sandboxTools;
        this.folds = true;
        this.scripts = new SandboxCapability$scripts$1(this);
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
    public Object freshLook(ToolContext ctx, boolean withImage, Continuation<? super Look> continuation) {
        return Capability.DefaultImpls.freshLook(this, ctx, withImage, continuation);
    }

    @Override // com.mibot.core.capability.Capability
    public ScreenFamily getFamily() {
        return Capability.DefaultImpls.getFamily(this);
    }

    @Override // com.mibot.core.capability.Capability
    public Surface getSurface() {
        return Capability.DefaultImpls.getSurface(this);
    }

    @Override // com.mibot.core.capability.Capability
    public void onOutwardEnd(ToolContext ctx, String site, boolean done) {
        Capability.DefaultImpls.onOutwardEnd(this, ctx, site, done);
    }

    @Override // com.mibot.core.capability.Capability
    public void onOutwardStart(ToolContext ctx, String site) {
        Capability.DefaultImpls.onOutwardStart(this, ctx, site);
    }

    @Override // com.mibot.core.capability.Capability
    public void onUserAnswered(ToolContext ctx) {
        Capability.DefaultImpls.onUserAnswered(this, ctx);
    }

    @Override // com.mibot.core.capability.Capability
    public String userWords(String text) {
        return Capability.DefaultImpls.userWords(this, text);
    }

    @Override // com.mibot.core.capability.Capability
    public String getId() {
        return this.id;
    }

    public final SandboxTools getRunner() {
        return this.runner;
    }

    public final boolean available() {
        SandboxTools sandboxTools = this.runner;
        return sandboxTools != null && sandboxTools.available();
    }

    @Override // com.mibot.core.capability.Capability
    public boolean getFolds() {
        return this.folds;
    }

    @Override // com.mibot.core.capability.Capability
    public CapabilityStatus status() {
        SandboxPort sandboxPort = this.port;
        SandboxStatus s = sandboxPort != null ? sandboxPort.status() : null;
        if (s == null) {
            return new CapabilityStatus.Unavailable("no sandbox");
        }
        if (s instanceof SandboxStatus.Ready) {
            return CapabilityStatus.Available.INSTANCE;
        }
        if (s instanceof SandboxStatus.NotInstalled) {
            return new CapabilityStatus.Degraded("not installed");
        }
        if (s instanceof SandboxStatus.Installing) {
            return new CapabilityStatus.Degraded(((SandboxStatus.Installing) s).getStep());
        }
        if (s instanceof SandboxStatus.Unsupported) {
            return new CapabilityStatus.Unavailable(((SandboxStatus.Unsupported) s).getReason());
        }
        if (s instanceof SandboxStatus.Broken) {
            return new CapabilityStatus.Unavailable(((SandboxStatus.Broken) s).getReason());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.mibot.core.capability.Capability
    public List<AgentTool> tools() {
        return SandboxGroup.INSTANCE.getTools();
    }

    @Override // com.mibot.core.capability.Capability
    public boolean preload(String task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return available() && StringsKt.contains$default((CharSequence) task, (CharSequence) WebLimitsKt.WORKSPACE_PREFIX, false, 2, (Object) null);
    }

    @Override // com.mibot.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        boolean z;
        SandboxStatus.NotInstalled notInstalledStatus;
        Intrinsics.checkNotNullParameter(env, "env");
        if (env.isOpen(getId())) {
            Iterable $this$none$iv = SandboxGroup.INSTANCE.getTools();
            boolean z2 = false;
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it = $this$none$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    Object element$iv = it.next();
                    AgentTool it2 = (AgentTool) element$iv;
                    if (env.getOffered().contains(it2.getName())) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (!z) {
                SandboxPort p = this.port;
                if (p == null || !available()) {
                    p = null;
                }
                Companion companion = INSTANCE;
                if (p == null || (notInstalledStatus = p.status()) == null) {
                    notInstalledStatus = SandboxStatus.NotInstalled.INSTANCE;
                }
                if (p != null && p.networkAllowed()) {
                    z2 = true;
                }
                return CollectionsKt.listOf(env.gate(companion.section(notInstalledStatus, z2)));
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.mibot.core.capability.Capability
    public BundledScripts getScripts() {
        return this.scripts;
    }

    @Override // com.mibot.core.capability.Capability
    public void onTaskStart(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.set(KEY, this);
    }

    @Override // com.mibot.core.capability.Capability
    public OffScreenGuard guard() {
        return new SandboxGuard(0L, 1, null);
    }

    /* JADX INFO: compiled from: SandboxCapability.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxCapability$Companion;", "", "<init>", "()V", "KEY", "Lcom/mibot/core/capability/CapabilityKey;", "Lcom/mibot/core/cap/sandbox/SandboxCapability;", "getKEY", "()Lcom/mibot/core/capability/CapabilityKey;", "section", "", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/cap/sandbox/SandboxStatus;", Routes.NETWORK, "", "PREPARING", "NETWORK_ON", "NETWORK_OFF", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapabilityKey<SandboxCapability> getKEY() {
            return SandboxCapability.KEY;
        }

        public final String section(SandboxStatus status, boolean network) {
            Intrinsics.checkNotNullParameter(status, "status");
            String s = StringsKt.replace$default(Prompts.INSTANCE.capability("sandbox"), "{{network}}", network ? SandboxCapability.NETWORK_ON : SandboxCapability.NETWORK_OFF, false, 4, (Object) null);
            return status instanceof SandboxStatus.Ready ? s : s + "\n- The environment is still being set up in the background. The first tool call waits for it (up to about two minutes); if it is still not ready, the tool says so.";
        }
    }
}
