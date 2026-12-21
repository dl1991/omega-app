package com.mibot.core.general;

import com.mibot.core.action.ActionRisk;
import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.Place;
import com.mibot.core.observation.Untrusted;
import com.mibot.core.prompt.Prompts;
import com.mibot.core.risk.GateTarget;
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
import com.mibot.core.trigger.ConditionNotify;
import com.mibot.core.trigger.ScheduleAdmin;
import com.mibot.core.trigger.Scheduled;
import com.mibot.core.trigger.TriggerDefinition;
import com.mibot.core.trigger.TriggersKt;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ScheduleTask.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010!R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lcom/mibot/core/general/ScheduleTask;", "Lcom/mibot/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/mibot/core/tool/Verb;", "getVerb", "()Lcom/mibot/core/tool/Verb;", "risk", "Lcom/mibot/core/tool/Risk;", "getRisk", "()Lcom/mibot/core/tool/Risk;", "approvalRisk", "Lcom/mibot/core/action/Risk;", "getApprovalRisk", "()Lcom/mibot/core/action/Risk;", "offScreen", "", "getOffScreen", "()Z", "logged", "getLogged", "def", "Lcom/mibot/core/tool/ToolDef;", "getDef", "()Lcom/mibot/core/tool/ToolDef;", "available", "ctx", "Lcom/mibot/core/tool/ToolContext;", "execute", "Lcom/mibot/core/tool/ToolExecution;", "a", "Lcom/mibot/core/tool/Args;", "(Lcom/mibot/core/tool/Args;Lcom/mibot/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduleTask implements AgentTool {
    public static final ScheduleTask INSTANCE = new ScheduleTask();
    private static final Verb verb = Verb.ScheduleTask;
    private static final Risk risk = Risk.External;
    private static final com.mibot.core.action.Risk approvalRisk = new com.mibot.core.action.Risk(ActionRisk.External, false, (ConfirmationRequest) null, 6, (DefaultConstructorMarker) null);
    private static final boolean offScreen = true;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("schedule_task", Prompts.INSTANCE.tool("schedule_task", new Pair[0]), MapsKt.mapOf(new Pair[]{TuplesKt.to("op", ToolDefKt.str("create (default), list, pause, resume, delete, run_now, or reschedule.", CollectionsKt.listOf(new String[]{"create", "list", "pause", "resume", "delete", "run_now", "reschedule"}))), TuplesKt.to("triggerId", ToolDefKt.str$default("Plan ID returned by list or create; required for pause/resume/delete/run_now/reschedule.", (List) null, 2, (Object) null)), TuplesKt.to("goal", ToolDefKt.str$default("What to do when the time arrives.", (List) null, 2, (Object) null)), TuplesKt.to("at", ToolDefKt.str$default("Optional first time as ISO 8601 with timezone. Required unless repeatAt is given.", (List) null, 2, (Object) null)), TuplesKt.to("intervalMinutes", ToolDefKt.int("Optional repeat interval in minutes; omit for one time.", 1, 525600)), TuplesKt.to("repeatAt", ToolDefKt.str$default("Optional daily local clock time HH:mm, e.g. 09:00. Use for 'every day at 9' rather than a 1440-minute interval.", (List) null, 2, (Object) null)), TuplesKt.to("repeatZone", ToolDefKt.str$default("IANA time zone for repeatAt, e.g. Asia/Shanghai; defaults to this device's zone.", (List) null, 2, (Object) null)), TuplesKt.to("weekdays", ToolDefKt.strArray("Optional days for repeatAt: MON,TUE,WED,THU,FRI,SAT,SUN. Omit for every day.", 7)), TuplesKt.to("condition", ToolDefKt.str$default("Optional read only condition to check using web or sandbox before running the goal.", (List) null, 2, (Object) null)), TuplesKt.to("notifyWhen", ToolDefKt.str("With condition: becomes_met (default) runs the goal only when the condition changes from not met to met; each_time_met runs it on every check that finds it met.", CollectionsKt.listOf(new String[]{"becomes_met", "each_time_met"}))), TuplesKt.to("cooldownMinutes", ToolDefKt.int("With condition: minimum minutes between two runs of the goal; a met check inside the cooldown is skipped, and the next check after it ends can run the goal.", 1, 525600)), TuplesKt.to("reminder", ToolDefKt.str$default("Optional fixed reminder text. If provided, deliver it directly at the scheduled time without running the model.", (List) null, 2, (Object) null)), TuplesKt.to("whenIdle", ToolDefKt.bool("If true, run only while no foreground task is active; the watchdog retries while busy."))}), CollectionsKt.emptyList());

    private ScheduleTask() {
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

    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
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

    public com.mibot.core.action.Risk getApprovalRisk() {
        return approvalRisk;
    }

    public boolean getOffScreen() {
        return offScreen;
    }

    public boolean getLogged() {
        return logged;
    }

    public ToolDef getDef() {
        return def;
    }

    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (ctx.getConfig().getScheduleTrigger() == null && ctx.getConfig().getScheduleAdmin() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$0(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "no_thread");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:145:0x0457  */
    /* JADX WARN: Code duplicated, block: B:152:0x04be  */
    /* JADX WARN: Code duplicated, block: B:153:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:160:0x0501  */
    /* JADX WARN: Code duplicated, block: B:161:0x0504  */
    /* JADX WARN: Code duplicated, block: B:163:0x050c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0553  */
    /* JADX WARN: Code duplicated, block: B:168:0x0556  */
    /* JADX WARN: Code duplicated, block: B:171:0x058b  */
    /* JADX WARN: Code duplicated, block: B:173:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:175:0x05ed  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Object execute(Args a, ToolContext ctx, Continuation<? super ToolExecution> continuation) {
        List listEmptyList;
        boolean z;
        String zone;
        Object obj;
        final long at;
        String condition;
        String reminder;
        String notifyRaw;
        Integer numInt;
        Long cooldown;
        ConditionNotify conditionNotifyOfWire;
        final TriggerDefinition trigger;
        String str;
        Function1 create;
        Long firstMs;
        long jNextCalendarAt;
        final boolean changed;
        Object obj2;
        final String thread = ctx.getConfig().getConversationId();
        if (thread == null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda0
                public final Object invoke(Object obj3) {
                    return ScheduleTask.execute$lambda$0((JsonObjectBuilder) obj3);
                }
            }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
        }
        String strStr$default = Args.str$default(a, "op", 0, 0, 6, (Object) null);
        if (strStr$default == null) {
            strStr$default = "create";
        }
        final String op = strStr$default;
        char c = 0;
        if (!Intrinsics.areEqual(op, "create")) {
            final ScheduleAdmin admin = ctx.getConfig().getScheduleAdmin();
            if (admin == null) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda15
                    public final Object invoke(Object obj3) {
                        return ScheduleTask.execute$lambda$1((JsonObjectBuilder) obj3);
                    }
                }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
            }
            if (Intrinsics.areEqual(op, "list")) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda16
                    public final Object invoke(Object obj3) {
                        return ScheduleTask.execute$lambda$13(admin, thread, (JsonObjectBuilder) obj3);
                    }
                }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
            }
            final String id = Args.str$default(a, "triggerId", 0, 0, 6, (Object) null);
            if (id == null) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj3) {
                        return ScheduleTask.execute$lambda$14((JsonObjectBuilder) obj3);
                    }
                }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
            }
            switch (op.hashCode()) {
                case -1335458389:
                    if (op.equals("delete")) {
                        changed = admin.remove(thread, id);
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj3) {
                                return ScheduleTask.execute$lambda$20(changed, op, admin, thread, id, (JsonObjectBuilder) obj3);
                            }
                        }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$18((JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                case -934426579:
                    if (op.equals("resume")) {
                        changed = admin.setEnabled(thread, id, true);
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj3) {
                                return ScheduleTask.execute$lambda$20(changed, op, admin, thread, id, (JsonObjectBuilder) obj3);
                            }
                        }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$18((JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                case 106440182:
                    if (op.equals("pause")) {
                        changed = admin.setEnabled(thread, id, false);
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj3) {
                                return ScheduleTask.execute$lambda$20(changed, op, admin, thread, id, (JsonObjectBuilder) obj3);
                            }
                        }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$18((JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                case 505069002:
                    if (op.equals("reschedule")) {
                        try {
                            Result.Companion companion = Result.Companion;
                            ScheduleTask scheduleTask = this;
                            String strStr$default2 = Args.str$default(a, "at", 0, 0, 6, (Object) null);
                            if (strStr$default2 == null) {
                                throw new IllegalStateException("missing time".toString());
                            }
                            obj2 = Result.constructor-impl(Boxing.boxLong(Instant.parse(strStr$default2).toEpochMilli()));
                            Long l = (Long) (Result.isFailure-impl(obj2) ? null : obj2);
                            if (l == null) {
                                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda2
                                    public final Object invoke(Object obj3) {
                                        return ScheduleTask.execute$lambda$16((JsonObjectBuilder) obj3);
                                    }
                                }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                            }
                            long at2 = l.longValue();
                            if (at2 <= System.currentTimeMillis()) {
                                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda3
                                    public final Object invoke(Object obj3) {
                                        return ScheduleTask.execute$lambda$17((JsonObjectBuilder) obj3);
                                    }
                                }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                            }
                            changed = admin.reschedule(thread, id, at2);
                            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda5
                                public final Object invoke(Object obj3) {
                                    return ScheduleTask.execute$lambda$20(changed, op, admin, thread, id, (JsonObjectBuilder) obj3);
                                }
                            }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$18((JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                case 1550341922:
                    if (op.equals("run_now")) {
                        changed = admin.runNow(thread, id);
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj3) {
                                return ScheduleTask.execute$lambda$20(changed, op, admin, thread, id, (JsonObjectBuilder) obj3);
                            }
                        }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$18((JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                default:
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$18((JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
            }
        }
        String goal = Args.str$default(a, "goal", 0, SpawnAgent.DEFAULT_RESULT_CHARS, 2, (Object) null);
        if (goal == null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda6
                public final Object invoke(Object obj3) {
                    return ScheduleTask.execute$lambda$21((JsonObjectBuilder) obj3);
                }
            }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
        }
        String first = Args.str$default(a, "at", 0, 0, 6, (Object) null);
        String repeatAt = Args.str$default(a, "repeatAt", 0, 0, 6, (Object) null);
        Integer numInt2 = a.int("intervalMinutes", 1, 525600);
        Long interval = numInt2 != null ? Boxing.boxLong(((long) numInt2.intValue()) * ((long) 60000)) : null;
        if (repeatAt != null && interval != null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda7
                public final Object invoke(Object obj3) {
                    return ScheduleTask.execute$lambda$22((JsonObjectBuilder) obj3);
                }
            }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
        }
        String strStr$default3 = Args.str$default(a, "repeatZone", 0, 0, 6, (Object) null);
        if (strStr$default3 == null) {
            strStr$default3 = ZoneId.systemDefault().getId();
        }
        String zone2 = strStr$default3;
        Iterable iterableStrList$default = Args.strList$default(a, "weekdays", 1, 7, 0, 8, (Object) null);
        if (iterableStrList$default != null) {
            Iterable $this$map$iv = iterableStrList$default;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String day = (String) item$iv$iv;
                String[] strArr = new String[7];
                strArr[c] = "MON";
                strArr[1] = "TUE";
                strArr[2] = "WED";
                strArr[3] = "THU";
                strArr[4] = "FRI";
                strArr[5] = "SAT";
                strArr[6] = "SUN";
                List listListOf = CollectionsKt.listOf(strArr);
                String upperCase = day.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                destination$iv$iv.add(Boxing.boxInt(listListOf.indexOf(upperCase) + 1));
                $this$map$iv = $this$map$iv;
                c = 0;
            }
            listEmptyList = (List) destination$iv$iv;
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List days = listEmptyList;
        List $this$any$iv = days;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                int it2 = ((Number) element$iv).intValue();
                int it3 = it2 == 0 ? 1 : 0;
                if (it3 != 0) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z || (repeatAt == null && !days.isEmpty())) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda8
                public final Object invoke(Object obj3) {
                    return ScheduleTask.execute$lambda$25((JsonObjectBuilder) obj3);
                }
            }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
        }
        try {
            Result.Companion companion3 = Result.Companion;
            ScheduleTask scheduleTask2 = this;
            if (first != null) {
                try {
                    firstMs = Boxing.boxLong(Instant.parse(first).toEpochMilli());
                } catch (Throwable th2) {
                    th = th2;
                    zone = zone2;
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    if (Result.exceptionOrNull-impl(obj) == null) {
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda9
                            public final Object invoke(Object obj3) {
                                return ScheduleTask.execute$lambda$29$lambda$28((JsonObjectBuilder) obj3);
                            }
                        }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    at = ((Number) obj).longValue();
                    condition = Args.str$default(a, "condition", 0, HistoryRead.ITEM_CHARS, 2, (Object) null);
                    reminder = Args.str$default(a, "reminder", 0, HistoryRead.ITEM_CHARS, 2, (Object) null);
                    if (reminder == null) {
                    }
                    notifyRaw = Args.str$default(a, "notifyWhen", 0, 0, 6, (Object) null);
                    numInt = a.int("cooldownMinutes", 1, 525600);
                    if (numInt != null) {
                        cooldown = Boxing.boxLong(((long) numInt.intValue()) * ((long) 60000));
                    } else {
                        cooldown = null;
                    }
                    return notifyRaw != null ? new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda11
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$31((JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null) : new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda11
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$31((JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    if (notifyRaw == null) {
                        conditionNotifyOfWire = ConditionNotify.BecomesMet;
                    } else {
                        conditionNotifyOfWire = ConditionNotify.Companion.ofWire(notifyRaw);
                        if (conditionNotifyOfWire == null) {
                            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda12
                                public final Object invoke(Object obj3) {
                                    return ScheduleTask.execute$lambda$32((JsonObjectBuilder) obj3);
                                }
                            }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                        }
                    }
                    ConditionNotify notifyWhen = conditionNotifyOfWire;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    boolean zBool = a.bool("whenIdle", false);
                    if (repeatAt != null) {
                        str = zone;
                    } else {
                        str = null;
                    }
                    trigger = new TriggerDefinition(string, thread, goal, at, interval, condition, false, zBool, (Boolean) null, reminder, repeatAt, str, days, notifyWhen, cooldown, (String) null, (String) null, (Long) null, (Long) null, 491840, (DefaultConstructorMarker) null);
                    create = ctx.getConfig().getScheduleTrigger();
                    if (create == null) {
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda13
                            public final Object invoke(Object obj3) {
                                return ScheduleTask.execute$lambda$33((JsonObjectBuilder) obj3);
                            }
                        }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    }
                    final Scheduled saved = (Scheduled) create.invoke(trigger);
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda14
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$34(trigger, at, saved, (JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                }
            } else {
                firstMs = null;
            }
            if (repeatAt != null) {
                LocalTime.parse(repeatAt);
                ZoneId.of(zone2);
                Intrinsics.checkNotNull(zone2);
                zone = zone2;
                try {
                    jNextCalendarAt = TriggersKt.nextCalendarAt(repeatAt, zone, days, Math.max(System.currentTimeMillis(), (firstMs != null ? firstMs.longValue() : 0L) - 1));
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion5 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } else {
                if (firstMs == null) {
                    throw new IllegalStateException("missing time".toString());
                }
                jNextCalendarAt = firstMs.longValue();
                zone = zone2;
            }
            obj = Result.constructor-impl(Boxing.boxLong(jNextCalendarAt));
        } catch (Throwable th4) {
            th = th4;
            zone = zone2;
        }
        if (Result.exceptionOrNull-impl(obj) == null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda9
                public final Object invoke(Object obj3) {
                    return ScheduleTask.execute$lambda$29$lambda$28((JsonObjectBuilder) obj3);
                }
            }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
        }
        at = ((Number) obj).longValue();
        condition = Args.str$default(a, "condition", 0, HistoryRead.ITEM_CHARS, 2, (Object) null);
        reminder = Args.str$default(a, "reminder", 0, HistoryRead.ITEM_CHARS, 2, (Object) null);
        if (reminder == null && condition != null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda10
                public final Object invoke(Object obj3) {
                    return ScheduleTask.execute$lambda$30((JsonObjectBuilder) obj3);
                }
            }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
        }
        notifyRaw = Args.str$default(a, "notifyWhen", 0, 0, 6, (Object) null);
        numInt = a.int("cooldownMinutes", 1, 525600);
        if (numInt != null) {
            cooldown = Boxing.boxLong(((long) numInt.intValue()) * ((long) 60000));
        } else {
            cooldown = null;
        }
        if ((notifyRaw != null && cooldown == null) || condition != null) {
            if (notifyRaw == null) {
                conditionNotifyOfWire = ConditionNotify.BecomesMet;
            } else {
                conditionNotifyOfWire = ConditionNotify.Companion.ofWire(notifyRaw);
                if (conditionNotifyOfWire == null) {
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda12
                        public final Object invoke(Object obj3) {
                            return ScheduleTask.execute$lambda$32((JsonObjectBuilder) obj3);
                        }
                    }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                }
            }
            ConditionNotify notifyWhen2 = conditionNotifyOfWire;
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            boolean zBool2 = a.bool("whenIdle", false);
            if (repeatAt != null) {
                str = zone;
            } else {
                str = null;
            }
            trigger = new TriggerDefinition(string2, thread, goal, at, interval, condition, false, zBool2, (Boolean) null, reminder, repeatAt, str, days, notifyWhen2, cooldown, (String) null, (String) null, (Long) null, (Long) null, 491840, (DefaultConstructorMarker) null);
            create = ctx.getConfig().getScheduleTrigger();
            if (create == null) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj3) {
                        return ScheduleTask.execute$lambda$33((JsonObjectBuilder) obj3);
                    }
                }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
            }
            final Scheduled saved2 = (Scheduled) create.invoke(trigger);
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.mibot.core.general.ScheduleTask$$ExternalSyntheticLambda14
                public final Object invoke(Object obj3) {
                    return ScheduleTask.execute$lambda$34(trigger, at, saved2, (JsonObjectBuilder) obj3);
                }
            }), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$1(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "ok", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "unavailable");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$13(ScheduleAdmin $admin, String $thread, JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        int $i$f$buildJsonArray = 0;
        JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        int i = 0;
        Iterable $this$forEach$iv = $admin.list($thread);
        int $i$f$forEach = 0;
        Iterator it = $this$forEach$iv.iterator();
        while (it.hasNext()) {
            Object element$iv = it.next();
            TriggerDefinition plan = (TriggerDefinition) element$iv;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            int $i$f$buildJsonArray2 = $i$f$buildJsonArray;
            JsonElementBuildersKt.put(builder$iv2, "id", plan.getId());
            JsonElementBuildersKt.put(builder$iv2, "threadId", plan.getThreadId());
            JsonElementBuildersKt.put(builder$iv2, "goal", plan.getGoal());
            JsonElementBuildersKt.put(builder$iv2, "enabled", Boolean.valueOf(plan.getEnabled()));
            JsonElementBuildersKt.put(builder$iv2, "nextAtMs", Long.valueOf(plan.getNextAtMs()));
            JsonElementBuildersKt.put(builder$iv2, "nextAt", Instant.ofEpochMilli(plan.getNextAtMs()).toString());
            String it2 = plan.getReminderText();
            if (it2 != null) {
                JsonElementBuildersKt.put(builder$iv2, "reminder", it2);
            }
            Long intervalMs = plan.getIntervalMs();
            if (intervalMs != null) {
                JsonElementBuildersKt.put(builder$iv2, "intervalMinutes", Long.valueOf(intervalMs.longValue() / ((long) 60000)));
            }
            String it3 = plan.getCalendarTime();
            if (it3 != null) {
                JsonElementBuildersKt.put(builder$iv2, "repeatAt", it3);
            }
            String it4 = plan.getCalendarZone();
            if (it4 != null) {
                JsonElementBuildersKt.put(builder$iv2, "repeatZone", it4);
            }
            String it5 = plan.getConditionGoal();
            if (it5 != null) {
                JsonElementBuildersKt.put(builder$iv2, "condition", it5);
                JsonElementBuildersKt.put(builder$iv2, "notifyWhen", plan.getNotifyWhen().getWire());
            }
            Long cooldownMs = plan.getCooldownMs();
            if (cooldownMs != null) {
                JsonElementBuildersKt.put(builder$iv2, "cooldownMinutes", Long.valueOf(cooldownMs.longValue() / ((long) 60000)));
            }
            String it6 = plan.getLastValue();
            if (it6 != null) {
                JsonElementBuildersKt.put(builder$iv2, "lastValue", Untrusted.INSTANCE.wrap(it6));
            }
            String it7 = plan.getBaselineValue();
            if (it7 != null) {
                JsonElementBuildersKt.put(builder$iv2, "baselineValue", Untrusted.INSTANCE.wrap(it7));
            }
            builder$iv.add(builder$iv2.build());
            $this$forEach$iv = $this$forEach$iv;
            $i$f$buildJsonArray = $i$f$buildJsonArray2;
            i = i;
            it = it;
            $i$f$forEach = $i$f$forEach;
        }
        Unit unit = Unit.INSTANCE;
        $this$okObj.put("plans", builder$iv.build());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$14(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "changed", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "missing_trigger_id");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$16(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "changed", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "invalid_time");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$17(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "changed", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "time_not_future");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$18(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "changed", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "invalid_op");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    public static final Unit execute$lambda$20(boolean $changed, String $op, ScheduleAdmin $admin, String $thread, String $id, JsonObjectBuilder $this$okObj) {
        String str;
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "changed", Boolean.valueOf($changed));
        if (!$changed) {
            if (Intrinsics.areEqual($op, "resume")) {
                Iterable $this$any$iv = $admin.list($thread);
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        TriggerDefinition it = (TriggerDefinition) element$iv;
                        if (Intrinsics.areEqual(it.getId(), $id)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    str = "already_ran";
                } else {
                    str = "plan_not_found";
                }
            } else {
                str = "plan_not_found";
            }
            JsonElementBuildersKt.put($this$okObj, "reason", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$21(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "missing_goal");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$22(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "repeat_and_interval_conflict");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$25(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "invalid_weekdays");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$29$lambda$28(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "invalid_time");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$30(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "reminder_and_condition_conflict");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$31(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "condition_option_without_condition");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$32(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "invalid_notify_when");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$33(JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", false);
        JsonElementBuildersKt.put($this$okObj, "reason", "unavailable");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$34(TriggerDefinition $trigger, long $at, Scheduled $saved, JsonObjectBuilder $this$okObj) {
        Intrinsics.checkNotNullParameter($this$okObj, "$this$okObj");
        JsonElementBuildersKt.put($this$okObj, "scheduled", true);
        JsonElementBuildersKt.put($this$okObj, "triggerId", $trigger.getId());
        JsonElementBuildersKt.put($this$okObj, "atMs", Long.valueOf($at));
        if (!$saved.getOnTime()) {
            JsonElementBuildersKt.put($this$okObj, "exactAlarm", false);
            JsonElementBuildersKt.put($this$okObj, "userNotified", Boolean.valueOf($saved.getUserNotified()));
            JsonElementBuildersKt.put($this$okObj, "message", "Saved, but the phone has not granted Omega the alarms & reminders permission, so this task may run late or not start at all. " + ($saved.getUserNotified() ? "Omega has just shown the user a notification that opens the setting. " : "The user has not been shown a prompt for it this time. ") + "Tell the user plainly that scheduled tasks need this permission and that it can be turned on from Omega's scheduled tasks page.");
        }
        return Unit.INSTANCE;
    }
}
