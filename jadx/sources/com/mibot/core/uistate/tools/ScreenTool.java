package com.mibot.core.uistate.tools;

import androidx.autofill.HintConstants;
import com.mibot.core.action.Risk;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.PressKeys;
import com.mibot.core.uistate.ScreenContextKt;
import com.mibot.core.uistate.ScreenFamily;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ScreenTool.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b \u0018\u0000 !2\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J=\u0010\u001a\u001a\u00020\u00052.\u0010\u001b\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d0\u001c\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dH\u0004¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000b¨\u0006\""}, d2 = {"Lcom/mibot/core/uistate/tools/ScreenTool;", "Lcom/mibot/core/tool/AgentTool;", "family", "Lcom/mibot/core/uistate/ScreenFamily;", "base", "", "<init>", "(Lcom/mibot/core/uistate/ScreenFamily;Ljava/lang/String;)V", "getFamily", "()Lcom/mibot/core/uistate/ScreenFamily;", "getBase", "()Ljava/lang/String;", HintConstants.AUTOFILL_HINT_NAME, "getName", "capability", "getCapability", "sandboxCallable", "", "getSandboxCallable", "()Z", "promptFile", "getPromptFile", "available", "ctx", "Lcom/mibot/core/tool/ToolContext;", "usable", "describe", "vars", "", "Lkotlin/Pair;", "", "([Lkotlin/Pair;)Ljava/lang/String;", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ScreenTool implements AgentTool {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<Verb> IMAGE_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Screenshot, Verb.Describe, Verb.FindVisually});
    private static final List<String> MIRRORED = CollectionsKt.listOf((Object[]) new String[]{"observe", "list_elements", "screenshot", "describe", "find_visually", "tap", "scroll", "swipe", "type_text", "clear_text", "back", "press_key", "diagnose"});
    private final String base;
    private final ScreenFamily family;
    private final String name;

    public ScreenTool(ScreenFamily family, String base) {
        Intrinsics.checkNotNullParameter(family, "family");
        Intrinsics.checkNotNullParameter(base, "base");
        this.family = family;
        this.base = base;
        this.name = this.family.tool(this.base);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String aimAt(JsonObject o) {
        return AgentTool.DefaultImpls.aimAt(this, o);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Risk approvalRisk(JsonObject args) {
        return AgentTool.DefaultImpls.approvalRisk(this, args);
    }

    @Override // com.mibot.core.tool.AgentTool
    public ToolDef def(ToolContext ctx) {
        return AgentTool.DefaultImpls.def(this, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Risk getApprovalRisk() {
        return AgentTool.DefaultImpls.getApprovalRisk(this);
    }

    public final String getBase() {
        return this.base;
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public boolean getBatchable() {
        return AgentTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getComposite() {
        return AgentTool.DefaultImpls.getComposite(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return AgentTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getDescription() {
        return AgentTool.DefaultImpls.getDescription(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public Entry getEntry() {
        return AgentTool.DefaultImpls.getEntry(this);
    }

    public final ScreenFamily getFamily() {
        return this.family;
    }

    @Override // com.mibot.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getLabel() {
        return AgentTool.DefaultImpls.getLabel(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getLogged() {
        return AgentTool.DefaultImpls.getLogged(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getOffScreen() {
        return AgentTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getParams() {
        return AgentTool.DefaultImpls.getParams(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getReportsEffect() {
        return AgentTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public boolean getRoutable() {
        return AgentTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return AgentTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getWideTarget() {
        return AgentTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        return AgentTool.DefaultImpls.logTarget(this, o, r, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool
    public String logTyped(JsonObject o, ToolExecution r) {
        return AgentTool.DefaultImpls.logTyped(this, o, r);
    }

    @Override // com.mibot.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return AgentTool.DefaultImpls.observations(this, o, r, log);
    }

    @Override // com.mibot.core.tool.AgentTool
    public boolean offered(ToolContext ctx) {
        return AgentTool.DefaultImpls.offered(this, ctx);
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public final String getName() {
        return this.name;
    }

    @Override // com.mibot.core.tool.AgentTool, com.mibot.core.tool.ToolInfo
    public String getCapability() {
        return this.family.getId();
    }

    @Override // com.mibot.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return this.family.getSandboxCallable() && !IMAGE_VERBS.contains(getVerb());
    }

    @Override // com.mibot.core.tool.AgentTool
    public String getPromptFile() {
        return this.family.getOwnPrompts().contains(this.base) ? this.name : this.base;
    }

    @Override // com.mibot.core.tool.AgentTool
    public final boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ScreenContextKt.getSessions(ctx).containsKey(this.family.getId()) && usable(ctx);
    }

    protected boolean usable(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return true;
    }

    protected final String describe(Pair<String, ? extends Object>... vars) {
        Intrinsics.checkNotNullParameter(vars, "vars");
        Prompts prompts = Prompts.INSTANCE;
        String promptFile = getPromptFile();
        Iterable $this$map$iv = MIRRORED;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(it, this.family.tool(it)));
        }
        Collection $this$toTypedArray$iv = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection<? extends Pair>) destination$iv$iv, TuplesKt.to("keys", INSTANCE.keyNames(this.family))), (Object[]) vars);
        Pair[] pairArr = (Pair[]) $this$toTypedArray$iv.toArray(new Pair[0]);
        return prompts.tool(promptFile, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    public String toString() {
        return this.name;
    }

    /* JADX INFO: compiled from: ScreenTool.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\r\u001a\u00020\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/uistate/tools/ScreenTool$Companion;", "", "<init>", "()V", "IMAGE_VERBS", "", "Lcom/mibot/core/tool/Verb;", "MIRRORED", "", "", "getMIRRORED", "()Ljava/util/List;", "keyNames", "f", "Lcom/mibot/core/uistate/ScreenFamily;", "of", "Lcom/mibot/core/tool/AgentTool;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getMIRRORED() {
            return ScreenTool.MIRRORED;
        }

        public final String keyNames(ScreenFamily f) {
            Intrinsics.checkNotNullParameter(f, "f");
            Map<String, Integer> by_name = PressKeys.INSTANCE.getBY_NAME();
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Map.Entry<String, Integer> entry : by_name.entrySet()) {
                int it = entry.getValue().intValue();
                if (f.getKeys() == null || f.getKeys().contains(Integer.valueOf(it))) {
                    result$iv.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap $this$filterValues$iv = result$iv;
            return CollectionsKt.joinToString$default($this$filterValues$iv.keySet(), null, null, null, 0, null, null, 63, null);
        }

        public final List<AgentTool> of(ScreenFamily f) {
            Intrinsics.checkNotNullParameter(f, "f");
            List<AgentTool> listListOf = CollectionsKt.listOf((Object[]) new ScreenTool[]{new Observe(f), new ListElements(f), new Screenshot(f), new Describe(f), new FindVisually(f), new Tap(f), new Scroll(f), new Swipe(f), new TypeText(f), new ClearText(f), new Back(f), new PressKey(f), new Diagnose(f)});
            List<AgentTool> $this$map$iv = listListOf;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ScreenTool it = (ScreenTool) item$iv$iv;
                destination$iv$iv.add(it.getBase());
            }
            if (Intrinsics.areEqual((List) destination$iv$iv, ScreenTool.INSTANCE.getMIRRORED())) {
                return listListOf;
            }
            throw new IllegalStateException("Check failed.");
        }
    }
}
