package com.mibot.core.general;

import com.mibot.core.memory.ProfileChange;
import com.mibot.core.memory.ProfileEntry;
import com.mibot.core.memory.ProfileStore;
import com.mibot.core.memory.UserUtterances;
import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.Concurrency;
import com.mibot.core.tool.Entry;
import com.mibot.core.tool.EvidenceLog;
import com.mibot.core.tool.Risk;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.ToolDef;
import com.mibot.core.tool.ToolDefKt;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import com.mibot.core.tool.Verb;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ProfileEdit.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/general/ProfileEdit;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileEdit implements AgentTool {
    public static final ProfileEdit INSTANCE = new ProfileEdit();
    private static final Verb verb = Verb.ProfileEdit;
    private static final Risk risk = Risk.Read;
    private static final ToolDef def = new ToolDef("profile_edit", Prompts.INSTANCE.tool("profile_edit", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("op", ToolDefKt.str("add, replace, or delete", CollectionsKt.listOf(new String[]{"add", "replace", "delete"}))), TuplesKt.to("text", ToolDefKt.str$default("For add: one sentence. For replace: new text for the matched segment.", (List) null, 2, (Object) null)), TuplesKt.to("match", ToolDefKt.str$default("For replace or delete: unique exact segment of an existing profile sentence.", (List) null, 2, (Object) null)), TuplesKt.to("quote", ToolDefKt.str$default("User's exact words in this run supporting this change.", (List) null, 2, (Object) null))}), CollectionsKt.listOf(new String[]{"op", "quote"}));

    private ProfileEdit() {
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

    public ToolDef getDef() {
        return def;
    }

    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (ctx.getConfig().getProfile() == null || ctx.getConfig().getUtterances() == null) ? false : true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:42:0x013a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError, NoWhenBranchMatchedException {
        final ProfileChange change;
        String op = Args.str$default(a, "op", 0, 0, 6, (Object) null);
        Intrinsics.checkNotNull(op);
        String quote = Args.str$default(a, "quote", 0, 1000, 2, (Object) null);
        Intrinsics.checkNotNull(quote);
        UserUtterances utterances = ctx.getConfig().getUtterances();
        Intrinsics.checkNotNull(utterances);
        if (!utterances.contains(quote)) {
            return ToolResultsKt.fail$default("quote_not_from_user", "The quote must be exact user words from this run.", false, 4, (Object) null);
        }
        String text = Args.str$default(a, "text", 0, 160, 2, (Object) null);
        String match = Args.str$default(a, "match", 0, 160, 2, (Object) null);
        if (SetsKt.setOf(new String[]{"add", "replace"}).contains(op) && text == null) {
            throw new ArgError("text", "required");
        }
        if (SetsKt.setOf(new String[]{"replace", "delete"}).contains(op) && match == null) {
            throw new ArgError("match", "required");
        }
        if (text != null && !utterances.unsupportedSpecifics(text, quote).isEmpty()) {
            return ToolResultsKt.fail$default("content_not_from_user", "The new profile text must be supported by the user's words.", false, 4, (Object) null);
        }
        ProfileStore profile = ctx.getConfig().getProfile();
        Intrinsics.checkNotNull(profile);
        switch (op.hashCode()) {
            case -1335458389:
                if (op.equals("delete")) {
                    Intrinsics.checkNotNull(match);
                    change = profile.delete(match);
                    if (change instanceof ProfileChange.Applied) {
                        return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.ProfileEdit$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return ProfileEdit.execute$lambda$1(change, (JsonObjectBuilder) obj);
                            }
                        });
                    }
                    if (change instanceof ProfileChange.Rejected) {
                        return ToolResultsKt.fail$default(((ProfileChange.Rejected) change).getCode(), "Profile change rejected. Existing entries: " + CollectionsKt.joinToString$default(((ProfileChange.Rejected) change).getExisting(), " | ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.general.ProfileEdit$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return ProfileEdit.execute$lambda$2((ProfileEntry) obj);
                            }
                        }, 30, (Object) null), false, 4, (Object) null);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                throw new ArgError("op", "must be add, replace or delete");
            case 96417:
                if (op.equals("add")) {
                    Intrinsics.checkNotNull(text);
                    change = profile.add(text);
                    if (change instanceof ProfileChange.Applied) {
                        return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.ProfileEdit$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return ProfileEdit.execute$lambda$1(change, (JsonObjectBuilder) obj);
                            }
                        });
                    }
                    if (change instanceof ProfileChange.Rejected) {
                        return ToolResultsKt.fail$default(((ProfileChange.Rejected) change).getCode(), "Profile change rejected. Existing entries: " + CollectionsKt.joinToString$default(((ProfileChange.Rejected) change).getExisting(), " | ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.general.ProfileEdit$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return ProfileEdit.execute$lambda$2((ProfileEntry) obj);
                            }
                        }, 30, (Object) null), false, 4, (Object) null);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                throw new ArgError("op", "must be add, replace or delete");
            case 1094496948:
                if (op.equals("replace")) {
                    Intrinsics.checkNotNull(match);
                    Intrinsics.checkNotNull(text);
                    change = profile.replace(match, text);
                    if (change instanceof ProfileChange.Applied) {
                        return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.general.ProfileEdit$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return ProfileEdit.execute$lambda$1(change, (JsonObjectBuilder) obj);
                            }
                        });
                    }
                    if (change instanceof ProfileChange.Rejected) {
                        return ToolResultsKt.fail$default(((ProfileChange.Rejected) change).getCode(), "Profile change rejected. Existing entries: " + CollectionsKt.joinToString$default(((ProfileChange.Rejected) change).getExisting(), " | ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.core.general.ProfileEdit$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return ProfileEdit.execute$lambda$2((ProfileEntry) obj);
                            }
                        }, 30, (Object) null), false, 4, (Object) null);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                throw new ArgError("op", "must be add, replace or delete");
            default:
                throw new ArgError("op", "must be add, replace or delete");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$1(ProfileChange $change, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "applied", true);
        ProfileEntry it = ((ProfileChange.Applied) $change).getEntry();
        if (it != null) {
            JsonElementBuildersKt.put($this$ok, "id", it.getId());
        }
        JsonElementBuildersKt.put($this$ok, "effective", "next_run");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$2(ProfileEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
