package com.mibot.core.cap.phone;

import com.mibot.core.observation.Observation;
import com.mibot.core.prompt.Feedback;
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
import com.mibot.core.uistate.AfterTaskMarks;
import com.mibot.core.userscreen.UserScreenText;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: AppTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0096@¢\u0006\u0002\u0010!J\"\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010$\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mibot/core/cap/phone/AppAfterTask;", "Lcom/mibot/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "logged", "", "getLogged", "()Z", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "aimAt", "o", "Lkotlinx/serialization/json/JsonObject;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "ctx", "Lcom/mibot/core/tool/ToolContext;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "r", "KEEP", "CLOSE", "AFTER_TASK_UNAVAILABLE", "MAX_USER", "", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class AppAfterTask implements PhoneTool {
    public static final String AFTER_TASK_UNAVAILABLE = "after_task_unavailable";
    public static final AppAfterTask INSTANCE = new AppAfterTask();
    private static final Verb verb = Verb.AppAfterTask;
    private static final String label = "定下 App 做完后留着还是关掉";
    private static final Risk risk = Risk.Write;
    private static final boolean logged = true;
    public static final String KEEP = "keep";
    public static final String CLOSE = "close";
    private static final int MAX_USER = 99999;
    private static final ToolDef def = new ToolDef("phone_app_after_task", Prompts.INSTANCE.tool("phone_app_after_task", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("package", ToolDefKt.str$default("Exact package name of the app, e.g. com.example.app.", (List) null, 2, (Object) null)), TuplesKt.to("action", ToolDefKt.str("keep: leave it running in the background after the task (even if it is playing sound). close: close it when the task ends.", CollectionsKt.listOf(new String[]{KEEP, CLOSE}))), TuplesKt.to("reason", ToolDefKt.str$default("Why, in a few words (e.g. the user wants the music to keep playing; a one-time sign-in).", (List) null, 2, (Object) null)), TuplesKt.to("user", ToolDefKt.int("Only for another copy of the app (a clone or work-profile copy): the user value of that copy's phone_list_apps entry. Leave out for the main app.", 0, Integer.valueOf(MAX_USER)))}), CollectionsKt.listOf(new String[]{"package", "action", "reason"}));

    private AppAfterTask() {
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

    public boolean getBatchable() {
        return PhoneTool.DefaultImpls.getBatchable(this);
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

    public Entry getEntry() {
        return PhoneTool.DefaultImpls.getEntry(this);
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

    public boolean getRoutable() {
        return PhoneTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.mibot.core.cap.phone.PhoneTool
    public boolean getSandboxCallable() {
        return PhoneTool.DefaultImpls.getSandboxCallable(this);
    }

    public boolean getShowsScreenAfter() {
        return PhoneTool.DefaultImpls.getShowsScreenAfter(this);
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

    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        return PhoneTool.DefaultImpls.observations(this, o, r, log);
    }

    public boolean offered(ToolContext ctx) {
        return PhoneTool.DefaultImpls.offered(this, ctx);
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

    public boolean getLogged() {
        return logged;
    }

    public ToolDef getDef() {
        return def;
    }

    public String aimAt(JsonObject o) {
        Intrinsics.checkNotNullParameter(o, "o");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.mibot.core.tool.ArgError */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) throws ArgError {
        final String p = Args.str$default(a, "package", 0, 0, 6, (Object) null);
        Intrinsics.checkNotNull(p);
        if (!LinkPolicy.INSTANCE.getPACKAGE().matches(p)) {
            throw new ArgError("package", "must be an Android package name");
        }
        final String action = Args.str$default(a, "action", 0, 0, 6, (Object) null);
        Intrinsics.checkNotNull(action);
        if (!Intrinsics.areEqual(action, KEEP) && !Intrinsics.areEqual(action, CLOSE)) {
            throw new ArgError("action", "must be keep or close");
        }
        String strStr$default = Args.str$default(a, "reason", 0, UserScreenText.MAX_CHARS, 2, (Object) null);
        Intrinsics.checkNotNull(strStr$default);
        String reason = StringsKt.trim(strStr$default).toString();
        final Integer user = a.int("user", 0, MAX_USER);
        AfterTaskMarks marks = PhoneCapabilityKt.getPhone(ctx).getScreen().getAfterTask();
        if (marks == null) {
            return ToolResultsKt.failCode(AFTER_TASK_UNAVAILABLE);
        }
        final AfterTaskMarks.Mark previous = marks.mark(p, user, Intrinsics.areEqual(action, KEEP), reason);
        return ToolResultsKt.ok(new Function1() { // from class: com.mibot.core.cap.phone.AppAfterTask$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return AppAfterTask.execute$lambda$3(p, user, action, previous, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(String $p, Integer $user, String $action, AfterTaskMarks.Mark $previous, JsonObjectBuilder $this$ok) {
        Intrinsics.checkNotNullParameter($this$ok, "$this$ok");
        JsonElementBuildersKt.put($this$ok, "package", $p);
        if ($user != null) {
            JsonElementBuildersKt.put($this$ok, "user", Integer.valueOf($user.intValue()));
        }
        JsonElementBuildersKt.put($this$ok, "action", $action);
        if ($previous != null) {
            AfterTaskMarks.Mark it = $previous.getKeep() != Intrinsics.areEqual($action, KEEP) ? $previous : null;
            if (it != null) {
                JsonElementBuildersKt.put($this$ok, "replaces", it.getKeep() ? KEEP : CLOSE);
            }
        }
        JsonElementBuildersKt.put($this$ok, "hint", Feedback.INSTANCE.get(Intrinsics.areEqual($action, KEEP) ? "after_task.keep" : "after_task.close"));
        return Unit.INSTANCE;
    }

    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{EvidenceLogKt.argStr(o, "package"), EvidenceLogKt.argStr(o, "action")}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = null;
        }
        return strJoinToString$default;
    }
}
