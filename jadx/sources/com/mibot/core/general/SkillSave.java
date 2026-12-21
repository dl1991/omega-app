package com.mibot.core.general;

import com.mibot.core.knowledge.FrontMatter;
import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.knowledge.GuideInfo;
import com.mibot.core.memory.SensitiveFilter;
import com.mibot.core.memory.UserUtterances;
import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.skills.PersonalSkill;
import com.mibot.core.skills.PersonalSkills;
import com.mibot.core.skills.SkillDrafter;
import com.mibot.core.skills.SkillStatus;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.AppCopies;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: SkillSave.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/general/SkillSave;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "problemText", "problem", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillSave implements AgentTool {
    public static final SkillSave INSTANCE = new SkillSave();
    private static final Verb verb = Verb.SkillSave;
    private static final String label = "保存技能";
    private static final Risk risk = Risk.Read;
    private static final ToolDef def = new ToolDef("skill_save", Prompts.INSTANCE.tool("skill_save", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("markdown", ToolDefKt.str$default("The whole skill document: front matter (name, display, description, aliases) and the five sections, at most 4000 characters.", (List) null, 2, (Object) null)), TuplesKt.to("quote", ToolDefKt.str$default("The user's exact words from this task asking for this skill to be created or changed.", (List) null, 2, (Object) null)), TuplesKt.to("version", ToolDefKt.str$default("Only when changing an existing personal skill: the version skill_read returned for it.", (List) null, 2, (Object) null))}), CollectionsKt.listOf(new String[]{"markdown", "quote"}));

    private SkillSave() {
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

    public Concurrency getConcurrency() {
        return AgentTool.DefaultImpls.getConcurrency(this);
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

    public String getLabel() {
        return label;
    }

    public Risk getRisk() {
        return risk;
    }

    public ToolDef getDef() {
        return def;
    }

    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (ctx.getConfig().getPersonalSkills() == null || ctx.getConfig().getSkills() == null || ctx.getConfig().getUtterances() == null) ? false : true;
    }

    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        boolean z;
        boolean z2;
        String str;
        String raw = Args.str$default(a, "markdown", 0, 8000, 2, (Object) null);
        Intrinsics.checkNotNull(raw);
        String quote = Args.str$default(a, "quote", 0, 1000, 2, (Object) null);
        Intrinsics.checkNotNull(quote);
        String strStr$default = Args.str$default(a, "version", 0, 64, 2, (Object) null);
        String version = strStr$default != null ? StringsKt.trim(strStr$default).toString() : null;
        PersonalSkills store = ctx.getConfig().getPersonalSkills();
        Intrinsics.checkNotNull(store);
        GuideCatalog catalog = ctx.getConfig().getSkills();
        Intrinsics.checkNotNull(catalog);
        UserUtterances utterances = ctx.getConfig().getUtterances();
        Intrinsics.checkNotNull(utterances);
        if (!utterances.contains(quote)) {
            return ToolResultsKt.fail$default("quote_not_from_user", Feedback.INSTANCE.get("skill.quote_not_from_user"), false, 4, (Object) null);
        }
        if (SensitiveFilter.INSTANCE.hit(raw) != null) {
            return ToolResultsKt.fail("sensitive", Feedback.INSTANCE.get("skill.sensitive"), false);
        }
        PersonalSkills.Companion companion = PersonalSkills.Companion;
        Iterable $this$fold$iv = CollectionsKt.listOf(new String[]{"updates", "learned_from"});
        String strReplace$default = StringsKt.replace$default(SkillDrafter.Companion.stripFence(raw), "\r\n", "\n", false, 4, (Object) null);
        String strWithoutField = strReplace$default;
        for (Object element$iv : $this$fold$iv) {
            String k = (String) element$iv;
            String m = strWithoutField;
            strWithoutField = PersonalSkills.Companion.withoutField(m, k);
        }
        String md = companion.withField(strWithoutField, "source", "user");
        String scriptTool = ToolIndex.nameOf$default(ctx.getTools(), Verb.RunBundledScript, (String) null, 2, (Object) null);
        String problem = SkillDrafter.Companion.validate(md, SetsKt.plus(ctx.getTools().getNames(), "do_steps"), scriptTool, catalog.runnableScripts());
        if (problem != null) {
            return ToolResultsKt.fail$default(problem, INSTANCE.problemText(problem), false, 4, (Object) null);
        }
        Object obj = ((Map) FrontMatter.INSTANCE.parse(md).getFirst()).get("name");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        final String name = (String) obj;
        Iterable $this$any$iv = catalog.getItems();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv2 = it.next();
                GuideInfo it2 = (GuideInfo) element$iv2;
                Iterable $this$any$iv2 = $this$any$iv;
                if (!Intrinsics.areEqual(it2.getKind(), "personal") && Intrinsics.areEqual(it2.getName(), name)) {
                    z = true;
                    break;
                }
                $this$any$iv = $this$any$iv2;
            }
        }
        if (z) {
            return ToolResultsKt.fail$default("builtin_name", Feedback.INSTANCE.format("skill.builtin_name", new Pair[]{TuplesKt.to("name", name)}), false, 4, (Object) null);
        }
        Iterable $this$any$iv3 = store.pending();
        if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
            z2 = false;
        } else {
            Iterator it3 = $this$any$iv3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                Object element$iv3 = it3.next();
                Iterable $this$any$iv4 = $this$any$iv3;
                if (Intrinsics.areEqual(((PersonalSkill) element$iv3).getName(), name)) {
                    z2 = true;
                    break;
                }
                $this$any$iv3 = $this$any$iv4;
            }
        }
        if (z2) {
            return ToolResultsKt.fail$default("draft_pending", Feedback.INSTANCE.format("skill.draft_pending", new Pair[]{TuplesKt.to("name", name)}), false, 4, (Object) null);
        }
        final PersonalSkill existing = store.get(name);
        if (existing == null) {
            str = null;
        } else {
            String current = PersonalSkills.Companion.version(existing.getMarkdown());
            if (version == null) {
                return ToolResultsKt.fail$default("exists", Feedback.INSTANCE.format("skill.exists", new Pair[]{TuplesKt.to("name", name)}), false, 4, (Object) null);
            }
            if (!Intrinsics.areEqual(version, current)) {
                return ToolResultsKt.fail$default("changed_since_read", Feedback.INSTANCE.format("skill.changed_since_read", new Pair[]{TuplesKt.to("name", name)}), false, 4, (Object) null);
            }
            str = null;
        }
        PersonalSkill skill = new PersonalSkill(name, md, SkillStatus.trial, existing != null ? existing.getLearnedFrom() : str, (String) null, existing != null ? existing.getCreatedAt() : System.currentTimeMillis(), CollectionsKt.emptyList(), (String) null, "user", AppCopies.FLAG_QUIET_MODE, (DefaultConstructorMarker) null);
        try {
            store.put(skill);
            final PersonalSkill saved = store.get(name);
            if (!Intrinsics.areEqual(saved != null ? saved.getMarkdown() : str, md)) {
                return ToolResultsKt.fail("save_failed", Feedback.INSTANCE.get("skill.save_failed"), false);
            }
            return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.SkillSave$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2) {
                    return SkillSave.execute$lambda$4(name, existing, saved, (JsonObjectBuilder) obj2);
                }
            });
        } catch (Exception e) {
            return ToolResultsKt.fail("save_failed", Feedback.INSTANCE.get("skill.save_failed"), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$4(String $name, PersonalSkill $existing, PersonalSkill $saved, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "name", $name);
        JsonElementBuildersKt.put($this$ok, "action", $existing != null ? "updated" : "created");
        JsonElementBuildersKt.put($this$ok, "status", $saved.getStatus().name());
        JsonElementBuildersKt.put($this$ok, "version", PersonalSkills.Companion.version($saved.getMarkdown()));
        JsonElementBuildersKt.put($this$ok, "note", Feedback.INSTANCE.get("skill.saved"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String problemText(String problem) {
        switch (problem.hashCode()) {
            case -1319267219:
                if (problem.equals("unknown_tool")) {
                    return Feedback.INSTANCE.get("skill.unknown_tool");
                }
                break;
            case -1244365708:
                if (problem.equals("unrunnable_script")) {
                    return Feedback.INSTANCE.get("skill.unrunnable_script");
                }
                break;
            case -994872697:
                if (problem.equals("too_long")) {
                    return Feedback.INSTANCE.format("skill.too_long", new Pair[]{TuplesKt.to("max", Integer.valueOf(SpawnAgent.DEFAULT_RESULT_CHARS))});
                }
                break;
            case 358316707:
                if (problem.equals("missing_description")) {
                    return Feedback.INSTANCE.get("skill.missing_description");
                }
                break;
            case 527033299:
                if (problem.equals("invalid_name")) {
                    return Feedback.INSTANCE.get("skill.invalid_name");
                }
                break;
            case 854647052:
                if (problem.equals("missing_section")) {
                    return Feedback.INSTANCE.format("skill.missing_section", new Pair[]{TuplesKt.to("sections", CollectionsKt.joinToString$default(SkillDrafter.Companion.getSECTIONS(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.general.SkillSave$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return SkillSave.problemText$lambda$5((String) obj);
                        }
                    }, 30, (Object) null))});
                }
                break;
        }
        return Feedback.INSTANCE.get("skill.sensitive");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence problemText$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "## " + it;
    }
}
