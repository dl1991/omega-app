package com.mibot.core.cap.root;

import androidx.core.app.NotificationCompat;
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
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: RootCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/root/RootCapability;", "Lcom/mibot/core/capability/Capability;", "port", "Lcom/mibot/core/cap/root/RootPort;", "<init>", "(Lcom/mibot/core/cap/root/RootPort;)V", "getPort", "()Lcom/mibot/core/cap/root/RootPort;", "id", "", "getId", "()Ljava/lang/String;", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/capability/CapabilityStatus;", "tools", "", "Lcom/mibot/core/tool/AgentTool;", "sections", "env", "Lcom/mibot/core/capability/PromptEnv;", "onTaskStart", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootCapability implements Capability {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapabilityKey<RootCapability> KEY = new CapabilityKey<>("root");
    private final String id;
    private final RootPort port;

    public RootCapability(RootPort port) {
        Intrinsics.checkNotNullParameter(port, "port");
        this.port = port;
        this.id = "root";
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
    public boolean getFolds() {
        return Capability.DefaultImpls.getFolds(this);
    }

    public final RootPort getPort() {
        return this.port;
    }

    @Override // com.mibot.core.capability.Capability
    public BundledScripts getScripts() {
        return Capability.DefaultImpls.getScripts(this);
    }

    @Override // com.mibot.core.capability.Capability
    public Surface getSurface() {
        return Capability.DefaultImpls.getSurface(this);
    }

    @Override // com.mibot.core.capability.Capability
    public OffScreenGuard guard() {
        return Capability.DefaultImpls.guard(this);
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
    public boolean preload(String task) {
        return Capability.DefaultImpls.preload(this, task);
    }

    @Override // com.mibot.core.capability.Capability
    public String userWords(String text) {
        return Capability.DefaultImpls.userWords(this, text);
    }

    @Override // com.mibot.core.capability.Capability
    public String getId() {
        return this.id;
    }

    @Override // com.mibot.core.capability.Capability
    public CapabilityStatus status() {
        return CapabilityStatus.Available.INSTANCE;
    }

    @Override // com.mibot.core.capability.Capability
    public List<AgentTool> tools() {
        return RootGroup.INSTANCE.getTools();
    }

    @Override // com.mibot.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        Iterable $this$any$iv = RootGroup.INSTANCE.getTools();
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
        return z ? CollectionsKt.listOf(env.gate(Prompts.INSTANCE.capability("root"))) : CollectionsKt.emptyList();
    }

    @Override // com.mibot.core.capability.Capability
    public void onTaskStart(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.set(KEY, this);
    }

    /* JADX INFO: compiled from: RootCapability.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/cap/root/RootCapability$Companion;", "", "<init>", "()V", "KEY", "Lcom/mibot/core/capability/CapabilityKey;", "Lcom/mibot/core/cap/root/RootCapability;", "getKEY", "()Lcom/mibot/core/capability/CapabilityKey;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapabilityKey<RootCapability> getKEY() {
            return RootCapability.KEY;
        }
    }
}
