package com.omegabot.core;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.MinisApp;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.mibot.queue.TaskKind;
import com.openminis.app.mibot.queue.TaskRun;
import com.openminis.app.mibot.queue.TaskRunQueue;
import com.openminis.app.scheduled.ScheduledAgentRunner;
import com.openminis.app.scheduled.ScheduledRepeatMode;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OmegaPlanner.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u001d\u0010\u0019\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u0010J\u0016\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\tJ,\u0010!\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00102\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0#H\u0002J4\u0010$\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00102\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0#H\u0002J\u0016\u0010(\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0010J\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\bJ\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020'0\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\bH\u0002J\u0010\u0010,\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J(\u0010-\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00102\b\b\u0002\u0010/\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u00100J\u0018\u00101\u001a\b\u0012\u0004\u0012\u00020'0\b2\b\u00102\u001a\u0004\u0018\u000103H\u0002J$\u00104\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00102\f\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\bJ\u001e\u00105\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0010J\u001e\u00106\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0010J\u0016\u00107\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0010J\u0006\u00108\u001a\u00020\u0016J\u0018\u00109\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010:\u001a\u00020'H\u0002J\u0016\u0010;\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0010J&\u0010<\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00102\u0006\u0010:\u001a\u00020'H\u0082@¢\u0006\u0002\u0010=J&\u0010>\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u00100J\u0018\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020'0A0\bJ\u0016\u0010B\u001a\u00020\u00102\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0018\u0010D\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010:\u001a\u0004\u0018\u00010\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/omegabot/core/OmegaPlanner;", "", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "_plans", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/omegabot/core/Plan;", "plans", "Lkotlinx/coroutines/flow/StateFlow;", "getPlans", "()Lkotlinx/coroutines/flow/StateFlow;", "jobs", "Ljava/util/HashMap;", "", "Lkotlinx/coroutines/Job;", "Lkotlin/collections/HashMap;", "loaded", "", "init", "", "ctx", "Landroid/content/Context;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "get", "id", "upsert", "plan", "update", "f", "Lkotlin/Function1;", "updateStep", "planId", "stepId", "Lcom/omegabot/core/PlanStep;", "delete", "topoOrder", "steps", "assignDisplays", "systemPrompt", "draft", "goal", "source", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseSteps", "j", "Lorg/json/JSONObject;", "editSteps", "approve", "retry", "cancel", "cancelAll", "needsGate", "s", RootControl.KEY_START, "runStep", "(Landroid/content/Context;Ljava/lang/String;Lcom/omegabot/core/PlanStep;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replan", HelperHandoff.KEY_REASON, "queuedSteps", "Lkotlin/Pair;", "encodeAll", "list", "decodeAll", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaPlanner {
    private static boolean loaded;
    public static final OmegaPlanner INSTANCE = new OmegaPlanner();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private static final MutableStateFlow<List<Plan>> _plans = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final StateFlow<List<Plan>> plans = FlowKt.asStateFlow(_plans);
    private static final HashMap<String, Job> jobs = new HashMap<>();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPlanner$draft$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaPlanner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPlanner", f = "OmegaPlanner.kt", i = {0, 0, 0, 0, 0}, l = {133}, m = "draft", n = {"this", "ctx", "goal", "source", "$this$draft_u24lambda_u2424"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPlanner.this.draft(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPlanner$replan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaPlanner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPlanner", f = "OmegaPlanner.kt", i = {0, 0, 0, 0, 0}, l = {247}, m = "replan", n = {"this", "ctx", "planId", HelperHandoff.KEY_REASON, "plan"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C13581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C13581(Continuation<? super C13581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPlanner.this.replan(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPlanner$runStep$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaPlanner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPlanner", f = "OmegaPlanner.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {230, 236, 237}, m = "runStep", n = {"this", "ctx", "planId", "s", "q", "run", KnowledgeIndex.APP, "this", "ctx", "planId", "s", "q", "run", KnowledgeIndex.APP, "sid", "this", "ctx", "planId", "s", "q", "run", "sid"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class C13591 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C13591(Continuation<? super C13591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPlanner.this.runStep(null, null, null, this);
        }
    }

    private OmegaPlanner() {
    }

    public final StateFlow<List<Plan>> getPlans() {
        return plans;
    }

    public final void init(Context ctx) {
        Object objM13175constructorimpl;
        Iterable $this$map$iv;
        Plan planCopy;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (loaded) {
            return;
        }
        loaded = true;
        MutableStateFlow<List<Plan>> mutableStateFlow = _plans;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaPlanner $this$init_u24lambda_u240 = this;
            objM13175constructorimpl = Result.m13175constructorimpl($this$init_u24lambda_u240.decodeAll($this$init_u24lambda_u240.prefs(ctx).getString("plans", null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        Iterable $this$map$iv2 = (Iterable) objM13175constructorimpl;
        int i = 10;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv : $this$map$iv2) {
            Plan p = (Plan) item$iv$iv;
            if (p.getState() == PlanState.RUNNING) {
                PlanState planState = PlanState.FAILED;
                Iterable $this$map$iv3 = p.getSteps();
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, i));
                for (Object item$iv$iv2 : $this$map$iv3) {
                    PlanStep it = (PlanStep) item$iv$iv2;
                    Iterable $this$map$iv4 = $this$map$iv2;
                    destination$iv$iv2.add(it.getStatus() == StepStatus.RUNNING ? it.copy((7679 & 1) != 0 ? it.id : null, (7679 & 2) != 0 ? it.title : null, (7679 & 4) != 0 ? it.detail : null, (7679 & 8) != 0 ? it.deps : null, (7679 & 16) != 0 ? it.estimateMin : 0, (7679 & 32) != 0 ? it.display : 0, (7679 & 64) != 0 ? it.needsApproval : false, (7679 & 128) != 0 ? it.priority : 0, (7679 & 256) != 0 ? it.deadline : null, (7679 & 512) != 0 ? it.status : StepStatus.FAILED, (7679 & 1024) != 0 ? it.approved : false, (7679 & 2048) != 0 ? it.result : "中断", (7679 & 4096) != 0 ? it.sessionId : null) : it);
                    $this$map$iv2 = $this$map$iv4;
                }
                $this$map$iv = $this$map$iv2;
                planCopy = p.copy((247 & 1) != 0 ? p.id : null, (247 & 2) != 0 ? p.goal : null, (247 & 4) != 0 ? p.steps : (List) destination$iv$iv2, (247 & 8) != 0 ? p.state : planState, (247 & 16) != 0 ? p.createdAt : 0L, (247 & 32) != 0 ? p.diff : null, (247 & 64) != 0 ? p.source : null, (247 & 128) != 0 ? p.note : "应用重启中断，可重试");
            } else {
                $this$map$iv = $this$map$iv2;
                planCopy = p;
            }
            destination$iv$iv.add(planCopy);
            $this$map$iv2 = $this$map$iv;
            i = 10;
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
    }

    private final SharedPreferences prefs(Context ctx) {
        return ctx.getApplicationContext().getSharedPreferences("omega_plans", 0);
    }

    public final Plan get(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = _plans.getValue();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            Plan it2 = (Plan) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (Plan) element$iv;
            }
        }
        element$iv = null;
        return (Plan) element$iv;
    }

    public final void upsert(Context ctx, Plan plan) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(plan, "plan");
        Iterable $this$filterNot$iv = _plans.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Plan it = (Plan) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), plan.getId())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List list = (List) destination$iv$iv;
        _plans.setValue(CollectionsKt.take(CollectionsKt.plus((Collection) CollectionsKt.listOf(plan), (Iterable) list), 40));
        prefs(ctx).edit().putString("plans", encodeAll(_plans.getValue())).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void update(Context ctx, String id, Function1<? super Plan, Plan> f) {
        Plan it = get(id);
        if (it != null) {
            INSTANCE.upsert(ctx, f.invoke(it));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStep(Context ctx, String planId, final String stepId, final Function1<? super PlanStep, PlanStep> f) {
        update(ctx, planId, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaPlanner.updateStep$lambda$7(stepId, f, (Plan) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Plan updateStep$lambda$7(String $stepId, Function1 $f, Plan p) {
        Intrinsics.checkNotNullParameter(p, "p");
        Iterable $this$map$iv = p.getSteps();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            PlanStep it = (PlanStep) item$iv$iv;
            if (Intrinsics.areEqual(it.getId(), $stepId)) {
                it = (PlanStep) $f.invoke(it);
            }
            destination$iv$iv.add(it);
        }
        return p.copy((247 & 1) != 0 ? p.id : null, (247 & 2) != 0 ? p.goal : null, (247 & 4) != 0 ? p.steps : (List) destination$iv$iv, (247 & 8) != 0 ? p.state : null, (247 & 16) != 0 ? p.createdAt : 0L, (247 & 32) != 0 ? p.diff : null, (247 & 64) != 0 ? p.source : null, (247 & 128) != 0 ? p.note : null);
    }

    public final void delete(Context ctx, String id) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(id, "id");
        Job jobRemove = jobs.remove(id);
        if (jobRemove != null) {
            Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
        }
        MutableStateFlow<List<Plan>> mutableStateFlow = _plans;
        Iterable $this$filterNot$iv = _plans.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Plan it = (Plan) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        mutableStateFlow.setValue((List) destination$iv$iv);
        prefs(ctx).edit().putString("plans", encodeAll(_plans.getValue())).apply();
    }

    public final List<PlanStep> topoOrder(List<PlanStep> steps) {
        int i;
        Intrinsics.checkNotNullParameter(steps, "steps");
        List<PlanStep> $this$map$iv = steps;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            PlanStep it = (PlanStep) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        Set ids = CollectionsKt.toSet((List) destination$iv$iv);
        List<PlanStep> $this$associate$iv = steps;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        for (PlanStep s : $this$associate$iv) {
            String id = s.getId();
            Iterable $this$count$iv = s.getDeps();
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                i = 0;
            } else {
                int count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    String it2 = (String) element$iv;
                    if (ids.contains(it2)) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i = count$iv;
            }
            Pair pair = TuplesKt.to(id, Integer.valueOf(i));
            destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
        }
        Map indeg = MapsKt.toMutableMap(destination$iv$iv2);
        Iterable<IndexedValue> $this$associate$iv2 = CollectionsKt.withIndex(steps);
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv2, 10)), 16);
        final Map destination$iv$iv3 = new LinkedHashMap(capacity$iv2);
        for (IndexedValue it3 : $this$associate$iv2) {
            Pair pair2 = TuplesKt.to(((PlanStep) it3.getValue()).getId(), Integer.valueOf(it3.getIndex()));
            destination$iv$iv3.put(pair2.getFirst(), pair2.getSecond());
        }
        final Comparator comparator = new Comparator() { // from class: com.omegabot.core.OmegaPlanner$topoOrder$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                PlanStep it4 = (PlanStep) t2;
                Integer numValueOf = Integer.valueOf(it4.getPriority());
                PlanStep it5 = (PlanStep) t;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(it5.getPriority()));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.omegabot.core.OmegaPlanner$topoOrder$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                PlanStep it4 = (PlanStep) t;
                long deadline = it4.getDeadline();
                if (deadline == null) {
                    deadline = Long.MAX_VALUE;
                }
                Long l = deadline;
                PlanStep it5 = (PlanStep) t2;
                Long deadline2 = it5.getDeadline();
                return ComparisonsKt.compareValues(l, deadline2 != null ? deadline2 : (Comparable) Long.MAX_VALUE);
            }
        };
        Comparator cmp = new Comparator() { // from class: com.omegabot.core.OmegaPlanner$topoOrder$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                PlanStep it4 = (PlanStep) t;
                int i2 = (Integer) destination$iv$iv3.get(it4.getId());
                if (i2 == null) {
                    i2 = 0;
                }
                Integer num = i2;
                PlanStep it5 = (PlanStep) t2;
                Integer num2 = (Integer) destination$iv$iv3.get(it5.getId());
                return ComparisonsKt.compareValues(num, num2 != null ? num2 : (Comparable) 0);
            }
        };
        List<PlanStep> $this$filter$iv = steps;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            PlanStep it4 = (PlanStep) element$iv$iv;
            Integer num = (Integer) indeg.get(it4.getId());
            if (num != null && num.intValue() == 0) {
                destination$iv$iv4.add(element$iv$iv);
            }
        }
        List ready = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith((List) destination$iv$iv4, cmp));
        List out = new ArrayList();
        while (!ready.isEmpty()) {
            PlanStep s2 = (PlanStep) ready.remove(0);
            out.add(s2);
            List<PlanStep> $this$filter$iv2 = steps;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                PlanStep it5 = (PlanStep) element$iv$iv2;
                Set ids2 = ids;
                if (it5.getDeps().contains(s2.getId())) {
                    destination$iv$iv5.add(element$iv$iv2);
                }
                ids = ids2;
            }
            Set ids3 = ids;
            Iterable $this$forEach$iv = (List) destination$iv$iv5;
            for (Object element$iv2 : $this$forEach$iv) {
                PlanStep n = (PlanStep) element$iv2;
                String id2 = n.getId();
                Integer num2 = (Integer) indeg.get(n.getId());
                indeg.put(id2, Integer.valueOf((num2 != null ? num2.intValue() : 1) - 1));
                Integer num3 = (Integer) indeg.get(n.getId());
                if (num3 != null && num3.intValue() == 0) {
                    ready.add(n);
                    CollectionsKt.sortWith(ready, cmp);
                }
            }
            ids = ids3;
        }
        List list = out;
        List<PlanStep> $this$filter$iv3 = steps;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv3) {
            PlanStep it6 = (PlanStep) element$iv$iv3;
            if (!out.contains(it6)) {
                destination$iv$iv6.add(element$iv$iv3);
            }
        }
        return CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt.sortedWith((List) destination$iv$iv6, cmp));
    }

    private final List<PlanStep> assignDisplays(List<PlanStep> steps) {
        HashMap level = new HashMap();
        Iterable iterable = topoOrder(steps);
        Iterable $this$forEach$iv = iterable;
        for (Object element$iv : $this$forEach$iv) {
            PlanStep s = (PlanStep) element$iv;
            HashMap map = level;
            String id = s.getId();
            Iterable $this$mapNotNull$iv = s.getDeps();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                Integer num = (Integer) level.get((String) element$iv$iv$iv);
                if (num != null) {
                    destination$iv$iv.add(num);
                }
            }
            Integer num2 = (Integer) CollectionsKt.maxOrNull(destination$iv$iv);
            map.put(id, Integer.valueOf((num2 != null ? num2.intValue() : -1) + 1));
        }
        HashMap counters = new HashMap();
        Iterable $this$associate$iv = iterable;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            PlanStep s2 = (PlanStep) element$iv$iv;
            Integer num3 = (Integer) level.get(s2.getId());
            int l = num3 != null ? num3.intValue() : 0;
            Object orDefault = counters.getOrDefault(Integer.valueOf(l), 0);
            Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
            int n = ((Number) orDefault).intValue();
            HashMap level2 = level;
            counters.put(Integer.valueOf(l), Integer.valueOf(n + 1));
            Pair pair = TuplesKt.to(s2.getId(), Integer.valueOf(n + 1));
            destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
            level = level2;
            counters = counters;
        }
        Iterable $this$map$iv = iterable;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            PlanStep it = (PlanStep) item$iv$iv;
            if (it.getDisplay() <= 0) {
                Integer num4 = (Integer) destination$iv$iv2.get(it.getId());
                it = it.copy((7679 & 1) != 0 ? it.id : null, (7679 & 2) != 0 ? it.title : null, (7679 & 4) != 0 ? it.detail : null, (7679 & 8) != 0 ? it.deps : null, (7679 & 16) != 0 ? it.estimateMin : 0, (7679 & 32) != 0 ? it.display : num4 != null ? num4.intValue() : 1, (7679 & 64) != 0 ? it.needsApproval : false, (7679 & 128) != 0 ? it.priority : 0, (7679 & 256) != 0 ? it.deadline : null, (7679 & 512) != 0 ? it.status : null, (7679 & 1024) != 0 ? it.approved : false, (7679 & 2048) != 0 ? it.result : null, (7679 & 4096) != 0 ? it.sessionId : null);
            }
            destination$iv$iv3.add(it);
        }
        return (List) destination$iv$iv3;
    }

    private final String systemPrompt(Context ctx) {
        return StringsKt.trimIndent("\n你是 Omega 的规划器。把用户目标拆成可执行步骤，只输出 JSON，不要任何解释：\n{\"steps\":[{\"id\":\"s1\",\"title\":\"动词开头的短句\",\"detail\":\"怎么做/在哪个 App\",\"deps\":[\"前置步骤id\"],\"estimate_min\":5,\"display\":1,\"needs_approval\":false,\"priority\":0,\"deadline\":null}]}\n规则：步骤 2-8 个；能并行的不要互相依赖，并分配不同 display（1,2,3…）；涉及付款、对外发消息、删除数据的步骤 needs_approval=true；priority 越大越先做；deadline 用毫秒时间戳或 null。\n" + StringsKt.take(OmegaTaste.INSTANCE.voiceAndProactive(ctx), 1500) + StringUtils.LF);
    }

    public static /* synthetic */ Object draft$default(OmegaPlanner omegaPlanner, Context context, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "chat";
        }
        return omegaPlanner.draft(context, str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0105  */
    /* JADX WARN: Code duplicated, block: B:39:0x0113  */
    /* JADX WARN: Code duplicated, block: B:40:0x0140  */
    /* JADX WARN: Code duplicated, block: B:43:0x014d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0152  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object draft(Context ctx, String goal, String source, Continuation<? super Plan> continuation) {
        AnonymousClass1 anonymousClass1;
        OmegaPlanner omegaPlanner;
        String goal2;
        Context ctx2;
        String source2;
        String source3;
        Object objComplete$default;
        OmegaPlanner $this$draft_u24lambda_u2424;
        Object objM13175constructorimpl;
        List<PlanStep> list;
        List<PlanStep> listListOf;
        String str;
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
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    OmegaPlanner $this$draft_u24lambda_u2425 = this;
                    OmegaLlm omegaLlm = OmegaLlm.INSTANCE;
                    String strSystemPrompt = $this$draft_u24lambda_u2425.systemPrompt(ctx);
                    String str2 = "目标：" + goal + "\n当前时间：" + new SimpleDateFormat("yyyy-MM-dd HH:mm EEE", Locale.CHINA).format(new Date());
                    anonymousClass2.L$0 = this;
                    anonymousClass2.L$1 = ctx;
                    anonymousClass2.L$2 = goal;
                    anonymousClass2.L$3 = source;
                    anonymousClass2.L$4 = $this$draft_u24lambda_u2425;
                    anonymousClass2.label = 1;
                    source3 = source;
                    try {
                        objComplete$default = OmegaLlm.complete$default(omegaLlm, ctx, strSystemPrompt, str2, false, 0, anonymousClass2, 24, null);
                        if (objComplete$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        omegaPlanner = this;
                        goal2 = goal;
                        ctx2 = ctx;
                        $this$draft_u24lambda_u2424 = $this$draft_u24lambda_u2425;
                        try {
                            String reply = (String) objComplete$default;
                            objM13175constructorimpl = Result.m13175constructorimpl($this$draft_u24lambda_u2424.parseSteps(OmegaLlm.INSTANCE.parseJson(reply)));
                            source2 = source3;
                        } catch (Throwable th) {
                            th = th;
                            source2 = source3;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                            objM13175constructorimpl = CollectionsKt.emptyList();
                        }
                        list = (List) objM13175constructorimpl;
                        if (list.isEmpty()) {
                            listListOf = CollectionsKt.listOf(new PlanStep("s1", StringsKt.take(goal2, 60), goal2, null, 0, 1, false, 0, null, null, false, null, null, 8152, null));
                        } else {
                            listListOf = list;
                        }
                        List<PlanStep> listAssignDisplays = omegaPlanner.assignDisplays(listListOf);
                        if (list.isEmpty()) {
                            str = "模型不可用，已生成单步计划";
                        } else {
                            str = null;
                        }
                        Plan plan = new Plan(null, goal2, listAssignDisplays, null, 0L, null, source2, str, 57, null);
                        omegaPlanner.upsert(ctx2, plan);
                        return plan;
                    } catch (Throwable th2) {
                        th = th2;
                        omegaPlanner = this;
                        goal2 = goal;
                        ctx2 = ctx;
                        source2 = source3;
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                            objM13175constructorimpl = CollectionsKt.emptyList();
                        }
                        list = (List) objM13175constructorimpl;
                        if (list.isEmpty()) {
                            listListOf = CollectionsKt.listOf(new PlanStep("s1", StringsKt.take(goal2, 60), goal2, null, 0, 1, false, 0, null, null, false, null, null, 8152, null));
                        } else {
                            listListOf = list;
                        }
                        List<PlanStep> listAssignDisplays2 = omegaPlanner.assignDisplays(listListOf);
                        if (list.isEmpty()) {
                            str = "模型不可用，已生成单步计划";
                        } else {
                            str = null;
                        }
                        Plan plan2 = new Plan(null, goal2, listAssignDisplays2, null, 0L, null, source2, str, 57, null);
                        omegaPlanner.upsert(ctx2, plan2);
                        return plan2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    omegaPlanner = this;
                    goal2 = goal;
                    ctx2 = ctx;
                    source2 = source;
                }
                break;
            case 1:
                OmegaPlanner $this$draft_u24lambda_u2426 = (OmegaPlanner) anonymousClass2.L$4;
                source2 = (String) anonymousClass2.L$3;
                goal2 = (String) anonymousClass2.L$2;
                ctx2 = (Context) anonymousClass2.L$1;
                omegaPlanner = (OmegaPlanner) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    source3 = source2;
                    $this$draft_u24lambda_u2424 = $this$draft_u24lambda_u2426;
                    objComplete$default = $result;
                    String reply2 = (String) objComplete$default;
                    objM13175constructorimpl = Result.m13175constructorimpl($this$draft_u24lambda_u2424.parseSteps(OmegaLlm.INSTANCE.parseJson(reply2)));
                    source2 = source3;
                } catch (Throwable th4) {
                    th = th4;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                        objM13175constructorimpl = CollectionsKt.emptyList();
                    }
                    list = (List) objM13175constructorimpl;
                    if (list.isEmpty()) {
                        listListOf = CollectionsKt.listOf(new PlanStep("s1", StringsKt.take(goal2, 60), goal2, null, 0, 1, false, 0, null, null, false, null, null, 8152, null));
                    } else {
                        listListOf = list;
                    }
                    List<PlanStep> listAssignDisplays3 = omegaPlanner.assignDisplays(listListOf);
                    if (list.isEmpty()) {
                        str = "模型不可用，已生成单步计划";
                    } else {
                        str = null;
                    }
                    Plan plan3 = new Plan(null, goal2, listAssignDisplays3, null, 0L, null, source2, str, 57, null);
                    omegaPlanner.upsert(ctx2, plan3);
                    return plan3;
                }
                if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                    objM13175constructorimpl = CollectionsKt.emptyList();
                }
                list = (List) objM13175constructorimpl;
                if (list.isEmpty()) {
                    listListOf = CollectionsKt.listOf(new PlanStep("s1", StringsKt.take(goal2, 60), goal2, null, 0, 1, false, 0, null, null, false, null, null, 8152, null));
                } else {
                    listListOf = list;
                }
                List<PlanStep> listAssignDisplays4 = omegaPlanner.assignDisplays(listListOf);
                if (list.isEmpty()) {
                    str = "模型不可用，已生成单步计划";
                } else {
                    str = null;
                }
                Plan plan4 = new Plan(null, goal2, listAssignDisplays4, null, 0L, null, source2, str, 57, null);
                omegaPlanner.upsert(ctx2, plan4);
                return plan4;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final List<PlanStep> parseSteps(JSONObject j) {
        JSONArray arr;
        JSONArray arr2;
        List listEmptyList;
        Iterable $this$mapNotNullTo$iv$iv;
        if (j == null || (arr = j.optJSONArray("steps")) == null) {
            return CollectionsKt.emptyList();
        }
        Iterable iterable = null;
        Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo = 0;
        Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv2;
        Iterator<Integer> it = $this$forEach$iv$iv$iv.iterator();
        while (it.hasNext()) {
            int element$iv$iv$iv = ((IntIterator) it).nextInt();
            JSONObject o = arr.optJSONObject(element$iv$iv$iv);
            PlanStep planStep = null;
            if (o == null) {
                arr2 = arr;
                $i$f$mapNotNull = $i$f$mapNotNull;
                $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv2;
                $i$f$mapNotNullTo = $i$f$mapNotNullTo;
                $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv;
                $this$mapNotNullTo$iv$iv = iterable;
            } else {
                String strOptString = o.optString(ChatSearchUnits.TITLE);
                arr2 = arr;
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string = StringsKt.trim((CharSequence) strOptString).toString();
                if (string.length() == 0) {
                    $i$f$mapNotNull = $i$f$mapNotNull;
                    $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv2;
                    $i$f$mapNotNullTo = $i$f$mapNotNullTo;
                    $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv;
                    $this$mapNotNullTo$iv$iv = null;
                } else {
                    String title = string;
                    String strOptString2 = o.optString("id");
                    if (strOptString2.length() == 0) {
                        strOptString2 = "s" + (element$iv$iv$iv + 1);
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "ifEmpty(...)");
                    String str = strOptString2;
                    String strOptString3 = o.optString("detail");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    JSONArray d = o.optJSONArray("deps");
                    if (d != null) {
                        Iterable $this$map$iv = RangesKt.until(0, d.length());
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        Iterator<Integer> it2 = $this$map$iv.iterator();
                        while (it2.hasNext()) {
                            int item$iv$iv = ((IntIterator) it2).nextInt();
                            destination$iv$iv2.add(d.optString(item$iv$iv));
                            $this$map$iv = $this$map$iv;
                        }
                        listEmptyList = (List) destination$iv$iv2;
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    int iOptInt = o.optInt("estimate_min", 5);
                    $this$mapNotNullTo$iv$iv = null;
                    int iOptInt2 = o.optInt("display", 0);
                    boolean zOptBoolean = o.optBoolean("needs_approval", false);
                    int iOptInt3 = o.optInt("priority", 0);
                    Long lValueOf = Long.valueOf(o.optLong("deadline", 0L));
                    long it3 = lValueOf.longValue();
                    planStep = new PlanStep(str, title, strOptString3, listEmptyList, iOptInt, iOptInt2, zOptBoolean, iOptInt3, it3 > 0 ? lValueOf : null, null, false, null, null, 7680, null);
                }
            }
            if (planStep != null) {
                destination$iv$iv.add(planStep);
            }
            iterable = $this$mapNotNullTo$iv$iv;
            arr = arr2;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv2;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo;
            $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Plan editSteps$lambda$32(List $steps, Plan it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((247 & 1) != 0 ? it.id : null, (247 & 2) != 0 ? it.goal : null, (247 & 4) != 0 ? it.steps : $steps, (247 & 8) != 0 ? it.state : null, (247 & 16) != 0 ? it.createdAt : 0L, (247 & 32) != 0 ? it.diff : null, (247 & 64) != 0 ? it.source : null, (247 & 128) != 0 ? it.note : null);
    }

    public final void editSteps(Context ctx, String planId, final List<PlanStep> steps) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(steps, "steps");
        update(ctx, planId, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaPlanner.editSteps$lambda$32(steps, (Plan) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanStep approve$lambda$33(PlanStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((7679 & 1) != 0 ? it.id : null, (7679 & 2) != 0 ? it.title : null, (7679 & 4) != 0 ? it.detail : null, (7679 & 8) != 0 ? it.deps : null, (7679 & 16) != 0 ? it.estimateMin : 0, (7679 & 32) != 0 ? it.display : 0, (7679 & 64) != 0 ? it.needsApproval : false, (7679 & 128) != 0 ? it.priority : 0, (7679 & 256) != 0 ? it.deadline : null, (7679 & 512) != 0 ? it.status : it.getStatus() == StepStatus.WAITING ? StepStatus.PENDING : it.getStatus(), (7679 & 1024) != 0 ? it.approved : true, (7679 & 2048) != 0 ? it.result : null, (7679 & 4096) != 0 ? it.sessionId : null);
    }

    public final void approve(Context ctx, String planId, String stepId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(stepId, "stepId");
        updateStep(ctx, planId, stepId, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaPlanner.approve$lambda$33((PlanStep) obj);
            }
        });
        start(ctx, planId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanStep retry$lambda$34(PlanStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((7679 & 1) != 0 ? it.id : null, (7679 & 2) != 0 ? it.title : null, (7679 & 4) != 0 ? it.detail : null, (7679 & 8) != 0 ? it.deps : null, (7679 & 16) != 0 ? it.estimateMin : 0, (7679 & 32) != 0 ? it.display : 0, (7679 & 64) != 0 ? it.needsApproval : false, (7679 & 128) != 0 ? it.priority : 0, (7679 & 256) != 0 ? it.deadline : null, (7679 & 512) != 0 ? it.status : StepStatus.PENDING, (7679 & 1024) != 0 ? it.approved : false, (7679 & 2048) != 0 ? it.result : null, (7679 & 4096) != 0 ? it.sessionId : null);
    }

    public final void retry(Context ctx, String planId, String stepId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(stepId, "stepId");
        updateStep(ctx, planId, stepId, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaPlanner.retry$lambda$34((PlanStep) obj);
            }
        });
        start(ctx, planId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Plan cancel$lambda$35(Plan it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((247 & 1) != 0 ? it.id : null, (247 & 2) != 0 ? it.goal : null, (247 & 4) != 0 ? it.steps : null, (247 & 8) != 0 ? it.state : PlanState.CANCELLED, (247 & 16) != 0 ? it.createdAt : 0L, (247 & 32) != 0 ? it.diff : null, (247 & 64) != 0 ? it.source : null, (247 & 128) != 0 ? it.note : null);
    }

    public final void cancel(Context ctx, String planId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(planId, "planId");
        Job jobRemove = jobs.remove(planId);
        if (jobRemove != null) {
            Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
        }
        update(ctx, planId, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaPlanner.cancel$lambda$35((Plan) obj);
            }
        });
    }

    public final void cancelAll() {
        Iterable iterableValues = jobs.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            Job it = (Job) element$iv;
            Job.DefaultImpls.cancel$default(it, (CancellationException) null, 1, (Object) null);
        }
        jobs.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean needsGate(Context ctx, PlanStep s) {
        if (s.getApproved() || !s.getNeedsApproval()) {
            return false;
        }
        String t = s.getTitle() + StringUtils.SPACE + s.getDetail();
        boolean pay = new Regex("付款|支付|购买|下单|转账|充值|pay|checkout|purchase", RegexOption.IGNORE_CASE).containsMatchIn(t);
        boolean msg = new Regex("发送|回复|发消息|邮件|发帖|send|reply|post", RegexOption.IGNORE_CASE).containsMatchIn(t);
        return (pay && OmegaControl.INSTANCE.confirmPayments(ctx)) || (msg && OmegaControl.INSTANCE.confirmMessages(ctx)) || !(pay || msg || !OmegaControl.INSTANCE.confirmOther(ctx));
    }

    public final void start(Context ctx, String planId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(planId, "planId");
        Context app = ctx.getApplicationContext();
        Job job = jobs.get(planId);
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z || OmegaControl.INSTANCE.getStopped().getValue().booleanValue()) {
            return;
        }
        Intrinsics.checkNotNull(app);
        update(app, planId, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaPlanner.start$lambda$37((Plan) obj);
            }
        });
        jobs.put(planId, BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(planId, app, null), 3, null));
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPlanner$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaPlanner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPlanner$start$2", f = "OmegaPlanner.kt", i = {0, 0, 1, 1}, l = {197, 209}, m = "invokeSuspend", n = {"$this$launch", "replans", "$this$launch", "replans"}, s = {"L$0", "I$0", "L$0", "I$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ String $planId;
        int I$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$planId = str;
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$planId, this.$app, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x020d  */
        /* JADX WARN: Code duplicated, block: B:104:0x0210  */
        /* JADX WARN: Code duplicated, block: B:106:0x021f  */
        /* JADX WARN: Code duplicated, block: B:108:0x0234  */
        /* JADX WARN: Code duplicated, block: B:112:0x026a  */
        /* JADX WARN: Code duplicated, block: B:118:0x027e  */
        /* JADX WARN: Code duplicated, block: B:121:0x0289  */
        /* JADX WARN: Code duplicated, block: B:124:0x0293  */
        /* JADX WARN: Code duplicated, block: B:126:0x02a2  */
        /* JADX WARN: Code duplicated, block: B:12:0x004d  */
        /* JADX WARN: Code duplicated, block: B:130:0x02ad  */
        /* JADX WARN: Code duplicated, block: B:136:0x02bf  */
        /* JADX WARN: Code duplicated, block: B:137:0x02c1  */
        /* JADX WARN: Code duplicated, block: B:139:0x02c4  */
        /* JADX WARN: Code duplicated, block: B:140:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:145:0x02ea  */
        /* JADX WARN: Code duplicated, block: B:151:0x0319 A[LOOP:7: B:149:0x0313->B:151:0x0319, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:156:0x0366  */
        /* JADX WARN: Code duplicated, block: B:157:0x0368  */
        /* JADX WARN: Code duplicated, block: B:160:0x036c  */
        /* JADX WARN: Code duplicated, block: B:162:0x036f  */
        /* JADX WARN: Code duplicated, block: B:163:0x0374  */
        /* JADX WARN: Code duplicated, block: B:167:0x039e A[LOOP:8: B:165:0x0398->B:167:0x039e, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:170:0x03de A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:171:0x03df  */
        /* JADX WARN: Code duplicated, block: B:178:0x0049 A[ADDED_TO_REGION, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:17:0x006e  */
        /* JADX WARN: Code duplicated, block: B:180:0x02d1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:181:0x0272 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:182:0x0270 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:183:0x0272 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:184:0x0269 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:185:0x034b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:186:0x01a7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:192:0x008c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:194:0x0068 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:199:0x018d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:19:0x007e  */
        /* JADX WARN: Code duplicated, block: B:200:0x017a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:201:0x0173 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:202:0x0166 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:203:0x0164 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:204:? A[LOOP:5: B:51:0x0148->B:204:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:206:0x02fd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:208:0x02e4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:212:0x01cd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:213:0x01cf A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:216:? A[LOOP:9: B:76:0x01b2->B:216:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:217:0x02b0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:218:0x02b2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:221:? A[LOOP:10: B:122:0x028d->B:221:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:222:0x0207 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:223:0x0209 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:226:? A[LOOP:11: B:91:0x01ed->B:226:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:23:0x0089  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b0 A[LOOP:2: B:27:0x00aa->B:29:0x00b0, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:37:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:40:0x010f  */
        /* JADX WARN: Code duplicated, block: B:43:0x0119  */
        /* JADX WARN: Code duplicated, block: B:45:0x0127  */
        /* JADX WARN: Code duplicated, block: B:47:0x0139  */
        /* JADX WARN: Code duplicated, block: B:50:0x0144  */
        /* JADX WARN: Code duplicated, block: B:53:0x014e  */
        /* JADX WARN: Code duplicated, block: B:59:0x016a  */
        /* JADX WARN: Code duplicated, block: B:60:0x016c  */
        /* JADX WARN: Code duplicated, block: B:64:0x0175 A[LOOP:4: B:41:0x0113->B:64:0x0175, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:67:0x0181  */
        /* JADX WARN: Code duplicated, block: B:68:0x0183  */
        /* JADX WARN: Code duplicated, block: B:71:0x018a  */
        /* JADX WARN: Code duplicated, block: B:78:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:80:0x01c8  */
        /* JADX WARN: Code duplicated, block: B:81:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:87:0x01de  */
        /* JADX WARN: Code duplicated, block: B:90:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:93:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:95:0x0202  */
        /* JADX WARN: Code duplicated, block: B:96:0x0204  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x03df -> B:172:0x03e1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 1028
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.omegabot.core.OmegaPlanner.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Plan invokeSuspend$lambda$8(boolean $allDone, boolean $waiting, Plan it) {
            PlanState planState;
            if ($allDone) {
                planState = PlanState.DONE;
            } else {
                planState = $waiting ? PlanState.RUNNING : PlanState.FAILED;
            }
            return it.copy((247 & 1) != 0 ? it.id : null, (247 & 2) != 0 ? it.goal : null, (247 & 4) != 0 ? it.steps : null, (247 & 8) != 0 ? it.state : planState, (247 & 16) != 0 ? it.createdAt : 0L, (247 & 32) != 0 ? it.diff : null, (247 & 64) != 0 ? it.source : null, (247 & 128) != 0 ? it.note : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PlanStep invokeSuspend$lambda$11$lambda$10(PlanStep it) {
            return it.copy((7679 & 1) != 0 ? it.id : null, (7679 & 2) != 0 ? it.title : null, (7679 & 4) != 0 ? it.detail : null, (7679 & 8) != 0 ? it.deps : null, (7679 & 16) != 0 ? it.estimateMin : 0, (7679 & 32) != 0 ? it.display : 0, (7679 & 64) != 0 ? it.needsApproval : false, (7679 & 128) != 0 ? it.priority : 0, (7679 & 256) != 0 ? it.deadline : null, (7679 & 512) != 0 ? it.status : StepStatus.WAITING, (7679 & 1024) != 0 ? it.approved : false, (7679 & 2048) != 0 ? it.result : null, (7679 & 4096) != 0 ? it.sessionId : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Plan start$lambda$37(Plan it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((247 & 1) != 0 ? it.id : null, (247 & 2) != 0 ? it.goal : null, (247 & 4) != 0 ? it.steps : INSTANCE.topoOrder(it.getSteps()), (247 & 8) != 0 ? it.state : PlanState.RUNNING, (247 & 16) != 0 ? it.createdAt : 0L, (247 & 32) != 0 ? it.diff : null, (247 & 64) != 0 ? it.source : null, (247 & 128) != 0 ? it.note : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x03af A[Catch: all -> 0x03b6, TryCatch #3 {all -> 0x03b6, blocks: (B:107:0x03ab, B:109:0x03af, B:118:0x03bf), top: B:150:0x03ab }] */
    /* JADX WARN: Code duplicated, block: B:110:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:116:0x03bc A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:127:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:129:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:132:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:133:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:136:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:137:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:141:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:160:0x033b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0335  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0343 A[Catch: all -> 0x036e, TryCatch #8 {all -> 0x036e, blocks: (B:87:0x036b, B:91:0x0371, B:78:0x033b, B:80:0x0343, B:82:0x0349, B:84:0x034f), top: B:160:0x033b }] */
    /* JADX WARN: Code duplicated, block: B:94:0x037e A[PHI: r1 r3 r4 r5 r6 r7 r8 r9 r10 r14
      0x037e: PHI (r1v25 'sid' java.lang.String) = (r1v18 'sid' java.lang.String), (r1v23 'sid' java.lang.String), (r1v27 'sid' java.lang.String) binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]
      0x037e: PHI (r3v27 java.lang.Object) = (r3v18 java.lang.Object), (r3v25 java.lang.Object), (r3v30 java.lang.Object) binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]
      0x037e: PHI (r4v17 'app' com.openminis.app.MinisApp) = 
      (r4v10 'app' com.openminis.app.MinisApp)
      (r4v15 'app' com.openminis.app.MinisApp)
      (r4v19 'app' com.openminis.app.MinisApp)
     binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]
      0x037e: PHI (r5v19 'run' com.openminis.app.mibot.queue.TaskRun) = 
      (r5v12 'run' com.openminis.app.mibot.queue.TaskRun)
      (r5v17 'run' com.openminis.app.mibot.queue.TaskRun)
      (r5v20 'run' com.openminis.app.mibot.queue.TaskRun)
     binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]
      0x037e: PHI (r6v16 'q' com.openminis.app.mibot.queue.TaskRunQueue) = 
      (r6v9 'q' com.openminis.app.mibot.queue.TaskRunQueue)
      (r6v14 'q' com.openminis.app.mibot.queue.TaskRunQueue)
      (r6v17 'q' com.openminis.app.mibot.queue.TaskRunQueue)
     binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]
      0x037e: PHI (r7v16 's' com.omegabot.core.PlanStep) = (r7v9 's' com.omegabot.core.PlanStep), (r7v14 's' com.omegabot.core.PlanStep), (r7v17 's' com.omegabot.core.PlanStep) binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]
      0x037e: PHI (r8v14 'planId' java.lang.String) = (r8v7 'planId' java.lang.String), (r8v12 'planId' java.lang.String), (r8v15 'planId' java.lang.String) binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]
      0x037e: PHI (r9v16 'ctx' android.content.Context) = (r9v9 'ctx' android.content.Context), (r9v14 'ctx' android.content.Context), (r9v17 'ctx' android.content.Context) binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]
      0x037e: PHI (r10v5 com.omegabot.core.OmegaPlanner) = (r10v2 com.omegabot.core.OmegaPlanner), (r10v3 com.omegabot.core.OmegaPlanner), (r10v6 com.omegabot.core.OmegaPlanner) binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]
      0x037e: PHI (r14v17 boolean) = (r14v10 boolean), (r14v15 boolean), (r14v18 boolean) binds: [B:77:0x0339, B:93:0x0375, B:91:0x0371] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0382  */
    /* JADX WARN: Code duplicated, block: B:99:0x0389 A[Catch: all -> 0x03c4, TryCatch #2 {all -> 0x03c4, blocks: (B:97:0x0384, B:99:0x0389, B:101:0x038f), top: B:148:0x0384 }] */
    public final Object runStep(Context context, String planId, PlanStep s, Continuation<? super Unit> continuation) {
        C13591 c13591;
        Context ctx;
        TaskRun run;
        Object obj;
        MinisApp app;
        final boolean z;
        TaskRunQueue q;
        PlanStep s2;
        OmegaPlanner omegaPlanner;
        String planId2;
        Object objRun$default;
        String prompt;
        Object objM13175constructorimpl;
        OmegaPlanner omegaPlanner2;
        Context ctx2;
        String planId3;
        PlanStep s3;
        TaskRunQueue q2;
        TaskRun run2;
        MinisApp app2;
        String sid;
        Unit unit;
        ChatRepository chatRepository;
        ChatDao dao;
        Throwable th;
        MinisApp app3;
        final String sid2;
        String str;
        int i;
        Object obj2;
        ChatRepository chatRepository2;
        Object session;
        int i2;
        Object objM13175constructorimpl2;
        Object lastMessage;
        boolean ok;
        boolean z2;
        ChatSessionEntity chatSessionEntity;
        if (continuation instanceof C13591) {
            c13591 = (C13591) continuation;
            if ((c13591.label & Integer.MIN_VALUE) != 0) {
                c13591.label -= Integer.MIN_VALUE;
            } else {
                c13591 = new C13591(continuation);
            }
        } else {
            c13591 = new C13591(continuation);
        }
        C13591 c13592 = c13591;
        Object $result = c13592.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13592.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ctx = context;
                Plan plan = get(planId);
                if (plan == null) {
                    return Unit.INSTANCE;
                }
                updateStep(ctx, planId, s.getId(), new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return OmegaPlanner.runStep$lambda$38((PlanStep) obj3);
                    }
                });
                TaskRunQueue q3 = TaskRunQueue.INSTANCE.get(ctx);
                run = TaskRunQueue.enqueue$default(q3, "计划·" + s.getTitle(), TaskKind.TOOL, s.getPriority(), null, 8, null);
                Iterable $this$filterTo$iv$iv = plan.getSteps();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    PlanStep it = (PlanStep) element$iv$iv;
                    if (s.getDeps().contains(it.getId())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                String prior = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return OmegaPlanner.runStep$lambda$40((PlanStep) obj3);
                    }
                }, 30, null);
                StringBuilder $this$runStep_u24lambda_u2441 = new StringBuilder();
                obj = coroutine_suspended;
                $this$runStep_u24lambda_u2441.append("你在执行计划「" + plan.getGoal() + "」中的一步：" + s.getTitle() + StringUtils.LF);
                if (!StringsKt.isBlank(s.getDetail())) {
                    $this$runStep_u24lambda_u2441.append("细节：" + s.getDetail() + StringUtils.LF);
                }
                if (!StringsKt.isBlank(prior)) {
                    $this$runStep_u24lambda_u2441.append("前置步骤结果：\n" + prior + StringUtils.LF);
                }
                $this$runStep_u24lambda_u2441.append("需要操作手机时，在后台虚拟屏 #" + s.getDisplay() + " 上进行（不要占用用户的主屏）。遇到图片/滑块验证码，交给用户处理。");
                $this$runStep_u24lambda_u2441.append("完成后用一句话汇报结果；失败就说明原因。");
                String prompt2 = $this$runStep_u24lambda_u2441.toString();
                Context applicationContext = ctx.getApplicationContext();
                app = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    OmegaPlanner omegaPlanner3 = this;
                    if (app == null) {
                        q = q3;
                        s2 = s;
                        planId2 = planId;
                        omegaPlanner = this;
                        obj = obj;
                        prompt = null;
                        z = true;
                    } else {
                        ScheduledAgentRunner scheduledAgentRunner = ScheduledAgentRunner.INSTANCE;
                        MinisApp minisApp = app;
                        ScheduledTask scheduledTask = new ScheduledTask(null, StringsKt.take("计划·" + s.getTitle(), 40), 0, 0, ScheduledRepeatMode.ONCE, null, prompt2, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073741729, null);
                        c13592.L$0 = this;
                        c13592.L$1 = ctx;
                        c13592.L$2 = planId;
                        c13592.L$3 = s;
                        c13592.L$4 = q3;
                        c13592.L$5 = run;
                        c13592.L$6 = app;
                        z = true;
                        try {
                            c13592.label = 1;
                            try {
                                objRun$default = ScheduledAgentRunner.run$default(scheduledAgentRunner, minisApp, scheduledTask, true, false, c13592, 8, null);
                                obj = obj;
                                if (objRun$default == obj) {
                                    return obj;
                                }
                                q = q3;
                                s2 = s;
                                ctx = ctx;
                                omegaPlanner = this;
                                run = run;
                                planId2 = planId;
                                try {
                                    prompt = (String) objRun$default;
                                } catch (Throwable th2) {
                                    th = th2;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                obj = obj;
                                q = q3;
                                s2 = s;
                                ctx = ctx;
                                omegaPlanner = this;
                                run = run;
                                planId2 = planId;
                                Result.Companion companion3 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            q = q3;
                            s2 = s;
                            omegaPlanner = this;
                            planId2 = planId;
                            Result.Companion companion4 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            omegaPlanner2 = omegaPlanner;
                            ctx2 = ctx;
                            planId3 = planId2;
                            s3 = s2;
                            q2 = q;
                            run2 = run;
                            app2 = app;
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = null;
                            }
                            sid = (String) objM13175constructorimpl;
                            if (sid != null) {
                                try {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    if (app2 != null) {
                                    }
                                    unit = null;
                                    Result.m13175constructorimpl(unit);
                                } catch (Throwable th5) {
                                    th = th5;
                                    Result.Companion companion6 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                app3 = app2;
                                sid2 = sid;
                                if (sid2 != null) {
                                    i = 0;
                                    try {
                                        Result.Companion companion7 = Result.INSTANCE;
                                        if (app3 != null) {
                                            obj2 = null;
                                        } else {
                                            obj2 = null;
                                        }
                                        lastMessage = obj2;
                                        objM13175constructorimpl2 = Result.m13175constructorimpl(lastMessage);
                                    } catch (Throwable th6) {
                                        th = th6;
                                        obj2 = null;
                                    }
                                    if (!Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                        obj2 = objM13175constructorimpl2;
                                    }
                                    str = (String) obj2;
                                } else {
                                    str = null;
                                }
                                break;
                            } else {
                                app3 = app2;
                                sid2 = sid;
                                if (sid2 != null) {
                                    i = 0;
                                    Result.Companion companion8 = Result.INSTANCE;
                                    if (app3 != null) {
                                        obj2 = null;
                                    } else {
                                        obj2 = null;
                                    }
                                    lastMessage = obj2;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(lastMessage);
                                    if (!Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                        obj2 = objM13175constructorimpl2;
                                    }
                                    str = (String) obj2;
                                } else {
                                    str = null;
                                }
                            }
                            final String result = str;
                            if (sid2 != null) {
                                ok = z;
                            } else {
                                ok = false;
                            }
                            String id = run2.getId();
                            if (ok) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            q2.complete(id, z2);
                            String id2 = s3.getId();
                            if (!ok) {
                                z = false;
                            }
                            omegaPlanner2.updateStep(ctx2, planId3, id2, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return OmegaPlanner.runStep$lambda$46(z, result, sid2, (PlanStep) obj3);
                                }
                            });
                            return Unit.INSTANCE;
                        }
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl(prompt);
                    break;
                } catch (Throwable th7) {
                    th = th7;
                    z = true;
                }
                omegaPlanner2 = omegaPlanner;
                ctx2 = ctx;
                planId3 = planId2;
                s3 = s2;
                q2 = q;
                run2 = run;
                app2 = app;
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                sid = (String) objM13175constructorimpl;
                if (sid != null) {
                    Result.Companion companion9 = Result.INSTANCE;
                    if (app2 != null || (chatRepository = app2.getChatRepository()) == null || (dao = chatRepository.getDao()) == null) {
                        unit = null;
                    } else {
                        c13592.L$0 = omegaPlanner2;
                        c13592.L$1 = ctx2;
                        c13592.L$2 = planId3;
                        c13592.L$3 = s3;
                        c13592.L$4 = q2;
                        c13592.L$5 = run2;
                        c13592.L$6 = app2;
                        c13592.L$7 = sid;
                        c13592.label = 2;
                        if (dao.updateSource(sid, "omega_auto", c13592) == obj) {
                            return obj;
                        }
                        unit = Unit.INSTANCE;
                    }
                    Result.m13175constructorimpl(unit);
                    app3 = app2;
                    sid2 = sid;
                    if (sid2 != null) {
                        i = 0;
                        Result.Companion companion10 = Result.INSTANCE;
                        if (app3 != null || (chatRepository2 = app3.getChatRepository()) == null) {
                            obj2 = null;
                        } else {
                            c13592.L$0 = omegaPlanner2;
                            c13592.L$1 = ctx2;
                            c13592.L$2 = planId3;
                            c13592.L$3 = s3;
                            c13592.L$4 = q2;
                            c13592.L$5 = run2;
                            c13592.L$6 = sid2;
                            obj2 = null;
                            try {
                                c13592.L$7 = null;
                                c13592.label = 3;
                                session = chatRepository2.getSession(sid2, c13592);
                                if (session == obj) {
                                    return obj;
                                }
                                i2 = 0;
                                try {
                                    chatSessionEntity = (ChatSessionEntity) session;
                                    if (chatSessionEntity != null) {
                                        lastMessage = chatSessionEntity.getLastMessage();
                                    } else {
                                        i = i2;
                                    }
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(lastMessage);
                                } catch (Throwable th8) {
                                    th = th8;
                                    Result.Companion companion11 = Result.INSTANCE;
                                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                if (!Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                    obj2 = objM13175constructorimpl2;
                                }
                                str = (String) obj2;
                            } catch (Throwable th9) {
                                th = th9;
                                Result.Companion companion12 = Result.INSTANCE;
                                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        lastMessage = obj2;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(lastMessage);
                        if (!Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                            obj2 = objM13175constructorimpl2;
                        }
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                    break;
                } else {
                    app3 = app2;
                    sid2 = sid;
                    if (sid2 != null) {
                        i = 0;
                        Result.Companion companion13 = Result.INSTANCE;
                        if (app3 != null) {
                            obj2 = null;
                        } else {
                            obj2 = null;
                        }
                        lastMessage = obj2;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(lastMessage);
                        if (!Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                            obj2 = objM13175constructorimpl2;
                        }
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                }
                final String result2 = str;
                if (sid2 != null) {
                    ok = z;
                } else {
                    ok = false;
                }
                String id3 = run2.getId();
                if (ok) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                q2.complete(id3, z2);
                String id4 = s3.getId();
                if (!ok) {
                    z = false;
                }
                omegaPlanner2.updateStep(ctx2, planId3, id4, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return OmegaPlanner.runStep$lambda$46(z, result2, sid2, (PlanStep) obj3);
                    }
                });
                return Unit.INSTANCE;
            case 1:
                MinisApp app4 = (MinisApp) c13592.L$6;
                run = (TaskRun) c13592.L$5;
                q = (TaskRunQueue) c13592.L$4;
                s2 = (PlanStep) c13592.L$3;
                planId2 = (String) c13592.L$2;
                ctx = (Context) c13592.L$1;
                omegaPlanner = (OmegaPlanner) c13592.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    app = app4;
                    objRun$default = $result;
                    obj = coroutine_suspended;
                    z = true;
                    prompt = (String) objRun$default;
                    objM13175constructorimpl = Result.m13175constructorimpl(prompt);
                    break;
                } catch (Throwable th10) {
                    th = th10;
                    app = app4;
                    obj = coroutine_suspended;
                    z = true;
                    Result.Companion companion14 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                omegaPlanner2 = omegaPlanner;
                ctx2 = ctx;
                planId3 = planId2;
                s3 = s2;
                q2 = q;
                run2 = run;
                app2 = app;
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                sid = (String) objM13175constructorimpl;
                if (sid != null) {
                    Result.Companion companion15 = Result.INSTANCE;
                    if (app2 != null) {
                    }
                    unit = null;
                    Result.m13175constructorimpl(unit);
                    app3 = app2;
                    sid2 = sid;
                    if (sid2 != null) {
                        i = 0;
                        Result.Companion companion16 = Result.INSTANCE;
                        if (app3 != null) {
                            obj2 = null;
                        } else {
                            obj2 = null;
                        }
                        lastMessage = obj2;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(lastMessage);
                        if (!Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                            obj2 = objM13175constructorimpl2;
                        }
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                    break;
                } else {
                    app3 = app2;
                    sid2 = sid;
                    if (sid2 != null) {
                        i = 0;
                        Result.Companion companion17 = Result.INSTANCE;
                        if (app3 != null) {
                            obj2 = null;
                        } else {
                            obj2 = null;
                        }
                        lastMessage = obj2;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(lastMessage);
                        if (!Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                            obj2 = objM13175constructorimpl2;
                        }
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                }
                final String result3 = str;
                if (sid2 != null) {
                    ok = z;
                } else {
                    ok = false;
                }
                String id5 = run2.getId();
                if (ok) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                q2.complete(id5, z2);
                String id6 = s3.getId();
                if (!ok) {
                    z = false;
                }
                omegaPlanner2.updateStep(ctx2, planId3, id6, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return OmegaPlanner.runStep$lambda$46(z, result3, sid2, (PlanStep) obj3);
                    }
                });
                return Unit.INSTANCE;
            case 2:
                String sid3 = (String) c13592.L$7;
                app2 = (MinisApp) c13592.L$6;
                run2 = (TaskRun) c13592.L$5;
                q2 = (TaskRunQueue) c13592.L$4;
                s3 = (PlanStep) c13592.L$3;
                planId3 = (String) c13592.L$2;
                ctx2 = (Context) c13592.L$1;
                omegaPlanner2 = (OmegaPlanner) c13592.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    sid = sid3;
                    obj = coroutine_suspended;
                    z = true;
                    unit = Unit.INSTANCE;
                    Result.m13175constructorimpl(unit);
                    break;
                } catch (Throwable th11) {
                    th = th11;
                    sid = sid3;
                    obj = coroutine_suspended;
                    z = true;
                    Result.Companion companion18 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                app3 = app2;
                sid2 = sid;
                if (sid2 != null) {
                    i = 0;
                    Result.Companion companion19 = Result.INSTANCE;
                    if (app3 != null) {
                        obj2 = null;
                    } else {
                        obj2 = null;
                    }
                    lastMessage = obj2;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(lastMessage);
                    if (!Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        obj2 = objM13175constructorimpl2;
                    }
                    str = (String) obj2;
                } else {
                    str = null;
                }
                final String result4 = str;
                if (sid2 != null) {
                    ok = z;
                } else {
                    ok = false;
                }
                String id7 = run2.getId();
                if (ok) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                q2.complete(id7, z2);
                String id8 = s3.getId();
                if (!ok) {
                    z = false;
                }
                omegaPlanner2.updateStep(ctx2, planId3, id8, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return OmegaPlanner.runStep$lambda$46(z, result4, sid2, (PlanStep) obj3);
                    }
                });
                return Unit.INSTANCE;
            case 3:
                i2 = 0;
                sid2 = (String) c13592.L$6;
                run2 = (TaskRun) c13592.L$5;
                q2 = (TaskRunQueue) c13592.L$4;
                s3 = (PlanStep) c13592.L$3;
                planId3 = (String) c13592.L$2;
                ctx2 = (Context) c13592.L$1;
                omegaPlanner2 = (OmegaPlanner) c13592.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    z = true;
                    obj2 = null;
                    session = $result;
                    chatSessionEntity = (ChatSessionEntity) session;
                    if (chatSessionEntity != null) {
                        lastMessage = chatSessionEntity.getLastMessage();
                    } else {
                        i = i2;
                        lastMessage = obj2;
                    }
                    objM13175constructorimpl2 = Result.m13175constructorimpl(lastMessage);
                    break;
                } catch (Throwable th12) {
                    th = th12;
                    z = true;
                    obj2 = null;
                    Result.Companion companion110 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (!Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    obj2 = objM13175constructorimpl2;
                }
                str = (String) obj2;
                final String result5 = str;
                if (sid2 != null) {
                    ok = z;
                } else {
                    ok = false;
                }
                String id9 = run2.getId();
                if (ok) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                q2.complete(id9, z2);
                String id10 = s3.getId();
                if (!ok) {
                    z = false;
                }
                omegaPlanner2.updateStep(ctx2, planId3, id10, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return OmegaPlanner.runStep$lambda$46(z, result5, sid2, (PlanStep) obj3);
                    }
                });
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanStep runStep$lambda$38(PlanStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((7679 & 1) != 0 ? it.id : null, (7679 & 2) != 0 ? it.title : null, (7679 & 4) != 0 ? it.detail : null, (7679 & 8) != 0 ? it.deps : null, (7679 & 16) != 0 ? it.estimateMin : 0, (7679 & 32) != 0 ? it.display : 0, (7679 & 64) != 0 ? it.needsApproval : false, (7679 & 128) != 0 ? it.priority : 0, (7679 & 256) != 0 ? it.deadline : null, (7679 & 512) != 0 ? it.status : StepStatus.RUNNING, (7679 & 1024) != 0 ? it.approved : false, (7679 & 2048) != 0 ? it.result : null, (7679 & 4096) != 0 ? it.sessionId : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence runStep$lambda$40(PlanStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String title = it.getTitle();
        String result = it.getResult();
        if (result == null) {
            result = "";
        }
        return "- " + title + "：" + StringsKt.take(result, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlanStep runStep$lambda$46(boolean $ok, String $result, String $sid, PlanStep it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        StepStatus stepStatus = $ok ? StepStatus.DONE : StepStatus.FAILED;
        if ($result == null) {
            str = $ok ? "完成" : "未能启动（检查模型配置）";
        } else {
            str = $result;
        }
        return it.copy((7679 & 1) != 0 ? it.id : null, (7679 & 2) != 0 ? it.title : null, (7679 & 4) != 0 ? it.detail : null, (7679 & 8) != 0 ? it.deps : null, (7679 & 16) != 0 ? it.estimateMin : 0, (7679 & 32) != 0 ? it.display : 0, (7679 & 64) != 0 ? it.needsApproval : false, (7679 & 128) != 0 ? it.priority : 0, (7679 & 256) != 0 ? it.deadline : null, (7679 & 512) != 0 ? it.status : stepStatus, (7679 & 1024) != 0 ? it.approved : false, (7679 & 2048) != 0 ? it.result : str, (7679 & 4096) != 0 ? it.sessionId : $sid);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x033d A[LOOP:6: B:99:0x0337->B:101:0x033d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x037a  */
    /* JADX WARN: Code duplicated, block: B:105:0x037d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0380  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0261 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0197  */
    /* JADX WARN: Code duplicated, block: B:54:0x019c  */
    /* JADX WARN: Code duplicated, block: B:56:0x019f  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01da  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x021f A[LOOP:1: B:75:0x0219->B:77:0x021f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x024b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0260  */
    /* JADX WARN: Code duplicated, block: B:89:0x0288 A[LOOP:3: B:87:0x0282->B:89:0x0288, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x02be A[LOOP:4: B:91:0x02b8->B:93:0x02be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x02f6 A[LOOP:5: B:95:0x02ee->B:97:0x02f6, LOOP_END] */
    public final Object replan(Context ctx, String planId, String reason, Continuation<? super Unit> continuation) throws JSONException {
        C13581 c13581;
        boolean z;
        OmegaPlanner omegaPlanner;
        Plan plan;
        final String reason2;
        String planId2;
        Context ctx2;
        Plan plan2;
        Object objComplete$default;
        Object objM13175constructorimpl;
        String reply;
        Iterable steps;
        boolean z2;
        Iterable iterable;
        Collection destination$iv$iv;
        Map destination$iv$iv2;
        Collection destination$iv$iv3;
        Collection destination$iv$iv4;
        Collection destination$iv$iv5;
        StringBuilder $this$replan_u24lambda_u2458;
        int i;
        int $i$f$forEach;
        String string;
        boolean z3;
        PlanStep n;
        PlanStep planStep;
        boolean z4;
        if (continuation instanceof C13581) {
            c13581 = (C13581) continuation;
            if ((c13581.label & Integer.MIN_VALUE) != 0) {
                c13581.label -= Integer.MIN_VALUE;
            } else {
                c13581 = new C13581(continuation);
            }
        } else {
            c13581 = new C13581(continuation);
        }
        C13581 c13582 = c13581;
        Object $result = c13582.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13582.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Plan plan3 = get(planId);
                if (plan3 == null) {
                    return Unit.INSTANCE;
                }
                JSONArray $this$replan_u24lambda_u2448 = new JSONArray();
                Iterable $this$forEach$iv = plan3.getSteps();
                for (Object element$iv : $this$forEach$iv) {
                    PlanStep it = (PlanStep) element$iv;
                    JSONObject jSONObjectPut = new JSONObject().put("id", it.getId()).put(ChatSearchUnits.TITLE, it.getTitle()).put(NotificationCompat.CATEGORY_STATUS, it.getStatus().name());
                    String result = it.getResult();
                    if (result == null) {
                        result = "";
                    }
                    $this$replan_u24lambda_u2448.put(jSONObjectPut.put("result", result));
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    OmegaPlanner $this$replan_u24lambda_u2449 = this;
                    OmegaLlm omegaLlm = OmegaLlm.INSTANCE;
                    String str = $this$replan_u24lambda_u2449.systemPrompt(ctx) + "\n这是重新规划：保留已完成步骤(原样输出其 id/title)，只调整未完成部分。";
                    String str2 = "目标：" + plan3.getGoal() + "\n原因：" + reason + "\n当前步骤：" + $this$replan_u24lambda_u2448;
                    c13582.L$0 = this;
                    c13582.L$1 = ctx;
                    c13582.L$2 = planId;
                    c13582.L$3 = reason;
                    c13582.L$4 = plan3;
                    try {
                        c13582.label = 1;
                        z = true;
                        plan2 = plan3;
                        try {
                            objComplete$default = OmegaLlm.complete$default(omegaLlm, ctx, str, str2, false, 0, c13582, 24, null);
                            if (objComplete$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            omegaPlanner = this;
                            reason2 = reason;
                            planId2 = planId;
                            ctx2 = ctx;
                            try {
                                objM13175constructorimpl = Result.m13175constructorimpl((String) objComplete$default);
                                break;
                            } catch (Throwable th) {
                                th = th;
                                plan = plan2;
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                plan2 = plan;
                            }
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = null;
                            }
                            reply = (String) objM13175constructorimpl;
                            if (reply == null) {
                                return Unit.INSTANCE;
                            }
                            steps = omegaPlanner.parseSteps(OmegaLlm.INSTANCE.parseJson(reply));
                            if (((Collection) steps).isEmpty()) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            iterable = z2 ? steps : null;
                            if (iterable == null) {
                                return Unit.INSTANCE;
                            }
                            Iterable iterable2 = iterable;
                            Iterable $this$filterTo$iv$iv = plan2.getSteps();
                            destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                if (((PlanStep) element$iv$iv).getStatus() == StepStatus.DONE) {
                                    z4 = z;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            Iterable $this$associateBy$iv = (List) destination$iv$iv;
                            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                            destination$iv$iv2 = new LinkedHashMap(capacity$iv);
                            for (Object element$iv$iv2 : $this$associateBy$iv) {
                                destination$iv$iv2.put(((PlanStep) element$iv$iv2).getId(), element$iv$iv2);
                            }
                            Iterable $this$map$iv = iterable2;
                            destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                n = (PlanStep) item$iv$iv;
                                planStep = (PlanStep) destination$iv$iv2.get(n.getId());
                                if (planStep != null) {
                                    n = planStep;
                                }
                                destination$iv$iv3.add(n);
                            }
                            final List merged = (List) destination$iv$iv3;
                            Iterable $this$map$iv2 = plan2.getSteps();
                            destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                            for (Object item$iv$iv2 : $this$map$iv2) {
                                destination$iv$iv4.add(((PlanStep) item$iv$iv2).getTitle());
                            }
                            Set oldTitles = CollectionsKt.toSet((List) destination$iv$iv4);
                            List $this$map$iv3 = merged;
                            destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                            for (Object item$iv$iv3 : $this$map$iv3) {
                                destination$iv$iv5.add(((PlanStep) item$iv$iv3).getTitle());
                            }
                            Set newTitles = CollectionsKt.toSet((List) destination$iv$iv5);
                            $this$replan_u24lambda_u2458 = new StringBuilder();
                            i = 0;
                            Iterable $this$forEach$iv2 = SetsKt.minus(newTitles, (Iterable) oldTitles);
                            $i$f$forEach = 0;
                            for (Object element$iv2 : $this$forEach$iv2) {
                                $this$replan_u24lambda_u2458.append("+ " + ((String) element$iv2) + StringUtils.LF);
                                i = i;
                                $i$f$forEach = $i$f$forEach;
                            }
                            Iterable $this$forEach$iv3 = SetsKt.minus(oldTitles, (Iterable) newTitles);
                            for (Object element$iv3 : $this$forEach$iv3) {
                                $this$replan_u24lambda_u2458.append("− " + ((String) element$iv3) + StringUtils.LF);
                            }
                            string = StringsKt.trim((CharSequence) $this$replan_u24lambda_u2458.toString()).toString();
                            if (string.length() == 0) {
                                z3 = z;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                string = "顺序已调整";
                            }
                            final String diff = string;
                            omegaPlanner.update(ctx2, planId2, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OmegaPlanner.replan$lambda$60(merged, reason2, diff, (Plan) obj);
                                }
                            });
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            omegaPlanner = this;
                            plan = plan2;
                            reason2 = reason;
                            planId2 = planId;
                            ctx2 = ctx;
                            Result.Companion companion3 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            plan2 = plan;
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = null;
                            }
                            reply = (String) objM13175constructorimpl;
                            if (reply == null) {
                                return Unit.INSTANCE;
                            }
                            steps = omegaPlanner.parseSteps(OmegaLlm.INSTANCE.parseJson(reply));
                            if (((Collection) steps).isEmpty()) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                            }
                            if (iterable == null) {
                                return Unit.INSTANCE;
                            }
                            Iterable iterable3 = iterable;
                            Iterable $this$filterTo$iv$iv2 = plan2.getSteps();
                            destination$iv$iv = new ArrayList();
                            while (r10.hasNext()) {
                                if (((PlanStep) element$iv$iv).getStatus() == StepStatus.DONE) {
                                    z4 = z;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            Iterable $this$associateBy$iv2 = (List) destination$iv$iv;
                            int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
                            destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
                            while (r10.hasNext()) {
                                destination$iv$iv2.put(((PlanStep) element$iv$iv2).getId(), element$iv$iv2);
                            }
                            Iterable $this$map$iv4 = iterable3;
                            destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                            while (r10.hasNext()) {
                                n = (PlanStep) item$iv$iv;
                                planStep = (PlanStep) destination$iv$iv2.get(n.getId());
                                if (planStep != null) {
                                    n = planStep;
                                }
                                destination$iv$iv3.add(n);
                            }
                            final List merged2 = (List) destination$iv$iv3;
                            Iterable $this$map$iv5 = plan2.getSteps();
                            destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                            while (r10.hasNext()) {
                                destination$iv$iv4.add(((PlanStep) item$iv$iv2).getTitle());
                            }
                            Set oldTitles2 = CollectionsKt.toSet((List) destination$iv$iv4);
                            List $this$map$iv6 = merged2;
                            destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                            while (r10.hasNext()) {
                                destination$iv$iv5.add(((PlanStep) item$iv$iv3).getTitle());
                            }
                            Set newTitles2 = CollectionsKt.toSet((List) destination$iv$iv5);
                            $this$replan_u24lambda_u2458 = new StringBuilder();
                            i = 0;
                            Iterable $this$forEach$iv4 = SetsKt.minus(newTitles2, (Iterable) oldTitles2);
                            $i$f$forEach = 0;
                            while (r14.hasNext()) {
                                $this$replan_u24lambda_u2458.append("+ " + ((String) element$iv2) + StringUtils.LF);
                                i = i;
                                $i$f$forEach = $i$f$forEach;
                            }
                            Iterable $this$forEach$iv5 = SetsKt.minus(oldTitles2, (Iterable) newTitles2);
                            while (r9.hasNext()) {
                                $this$replan_u24lambda_u2458.append("− " + ((String) element$iv3) + StringUtils.LF);
                            }
                            string = StringsKt.trim((CharSequence) $this$replan_u24lambda_u2458.toString()).toString();
                            if (string.length() == 0) {
                                z3 = z;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                string = "顺序已调整";
                            }
                            final String diff2 = string;
                            omegaPlanner.update(ctx2, planId2, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OmegaPlanner.replan$lambda$60(merged2, reason2, diff2, (Plan) obj);
                                }
                            });
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z = true;
                        omegaPlanner = this;
                        plan = plan3;
                        reason2 = reason;
                        planId2 = planId;
                        ctx2 = ctx;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        plan2 = plan;
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        reply = (String) objM13175constructorimpl;
                        if (reply == null) {
                            return Unit.INSTANCE;
                        }
                        steps = omegaPlanner.parseSteps(OmegaLlm.INSTANCE.parseJson(reply));
                        if (((Collection) steps).isEmpty()) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                        }
                        if (iterable == null) {
                            return Unit.INSTANCE;
                        }
                        Iterable iterable4 = iterable;
                        Iterable $this$filterTo$iv$iv3 = plan2.getSteps();
                        destination$iv$iv = new ArrayList();
                        while (r10.hasNext()) {
                            if (((PlanStep) element$iv$iv).getStatus() == StepStatus.DONE) {
                                z4 = z;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Iterable $this$associateBy$iv3 = (List) destination$iv$iv;
                        int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv3, 10)), 16);
                        destination$iv$iv2 = new LinkedHashMap(capacity$iv3);
                        while (r10.hasNext()) {
                            destination$iv$iv2.put(((PlanStep) element$iv$iv2).getId(), element$iv$iv2);
                        }
                        Iterable $this$map$iv7 = iterable4;
                        destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                        while (r10.hasNext()) {
                            n = (PlanStep) item$iv$iv;
                            planStep = (PlanStep) destination$iv$iv2.get(n.getId());
                            if (planStep != null) {
                                n = planStep;
                            }
                            destination$iv$iv3.add(n);
                        }
                        final List merged3 = (List) destination$iv$iv3;
                        Iterable $this$map$iv8 = plan2.getSteps();
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
                        while (r10.hasNext()) {
                            destination$iv$iv4.add(((PlanStep) item$iv$iv2).getTitle());
                        }
                        Set oldTitles3 = CollectionsKt.toSet((List) destination$iv$iv4);
                        List $this$map$iv9 = merged3;
                        destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
                        while (r10.hasNext()) {
                            destination$iv$iv5.add(((PlanStep) item$iv$iv3).getTitle());
                        }
                        Set newTitles3 = CollectionsKt.toSet((List) destination$iv$iv5);
                        $this$replan_u24lambda_u2458 = new StringBuilder();
                        i = 0;
                        Iterable $this$forEach$iv6 = SetsKt.minus(newTitles3, (Iterable) oldTitles3);
                        $i$f$forEach = 0;
                        while (r14.hasNext()) {
                            $this$replan_u24lambda_u2458.append("+ " + ((String) element$iv2) + StringUtils.LF);
                            i = i;
                            $i$f$forEach = $i$f$forEach;
                        }
                        Iterable $this$forEach$iv7 = SetsKt.minus(oldTitles3, (Iterable) newTitles3);
                        while (r9.hasNext()) {
                            $this$replan_u24lambda_u2458.append("− " + ((String) element$iv3) + StringUtils.LF);
                        }
                        string = StringsKt.trim((CharSequence) $this$replan_u24lambda_u2458.toString()).toString();
                        if (string.length() == 0) {
                            z3 = z;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            string = "顺序已调整";
                        }
                        final String diff3 = string;
                        omegaPlanner.update(ctx2, planId2, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OmegaPlanner.replan$lambda$60(merged3, reason2, diff3, (Plan) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z = true;
                }
                break;
            case 1:
                plan = (Plan) c13582.L$4;
                reason2 = (String) c13582.L$3;
                planId2 = (String) c13582.L$2;
                ctx2 = (Context) c13582.L$1;
                omegaPlanner = (OmegaPlanner) c13582.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    plan2 = plan;
                    objComplete$default = $result;
                    z = true;
                    objM13175constructorimpl = Result.m13175constructorimpl((String) objComplete$default);
                    break;
                } catch (Throwable th5) {
                    th = th5;
                    z = true;
                    Result.Companion companion5 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    plan2 = plan;
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    reply = (String) objM13175constructorimpl;
                    if (reply == null) {
                        return Unit.INSTANCE;
                    }
                    steps = omegaPlanner.parseSteps(OmegaLlm.INSTANCE.parseJson(reply));
                    if (((Collection) steps).isEmpty()) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                    }
                    if (iterable == null) {
                        return Unit.INSTANCE;
                    }
                    Iterable iterable5 = iterable;
                    Iterable $this$filterTo$iv$iv4 = plan2.getSteps();
                    destination$iv$iv = new ArrayList();
                    while (r10.hasNext()) {
                        if (((PlanStep) element$iv$iv).getStatus() == StepStatus.DONE) {
                            z4 = z;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Iterable $this$associateBy$iv4 = (List) destination$iv$iv;
                    int capacity$iv4 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv4, 10)), 16);
                    destination$iv$iv2 = new LinkedHashMap(capacity$iv4);
                    while (r10.hasNext()) {
                        destination$iv$iv2.put(((PlanStep) element$iv$iv2).getId(), element$iv$iv2);
                    }
                    Iterable $this$map$iv10 = iterable5;
                    destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv10, 10));
                    while (r10.hasNext()) {
                        n = (PlanStep) item$iv$iv;
                        planStep = (PlanStep) destination$iv$iv2.get(n.getId());
                        if (planStep != null) {
                            n = planStep;
                        }
                        destination$iv$iv3.add(n);
                    }
                    final List merged4 = (List) destination$iv$iv3;
                    Iterable $this$map$iv11 = plan2.getSteps();
                    destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv11, 10));
                    while (r10.hasNext()) {
                        destination$iv$iv4.add(((PlanStep) item$iv$iv2).getTitle());
                    }
                    Set oldTitles4 = CollectionsKt.toSet((List) destination$iv$iv4);
                    List $this$map$iv12 = merged4;
                    destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv12, 10));
                    while (r10.hasNext()) {
                        destination$iv$iv5.add(((PlanStep) item$iv$iv3).getTitle());
                    }
                    Set newTitles4 = CollectionsKt.toSet((List) destination$iv$iv5);
                    $this$replan_u24lambda_u2458 = new StringBuilder();
                    i = 0;
                    Iterable $this$forEach$iv8 = SetsKt.minus(newTitles4, (Iterable) oldTitles4);
                    $i$f$forEach = 0;
                    while (r14.hasNext()) {
                        $this$replan_u24lambda_u2458.append("+ " + ((String) element$iv2) + StringUtils.LF);
                        i = i;
                        $i$f$forEach = $i$f$forEach;
                    }
                    Iterable $this$forEach$iv9 = SetsKt.minus(oldTitles4, (Iterable) newTitles4);
                    while (r9.hasNext()) {
                        $this$replan_u24lambda_u2458.append("− " + ((String) element$iv3) + StringUtils.LF);
                    }
                    string = StringsKt.trim((CharSequence) $this$replan_u24lambda_u2458.toString()).toString();
                    if (string.length() == 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        string = "顺序已调整";
                    }
                    final String diff4 = string;
                    omegaPlanner.update(ctx2, planId2, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaPlanner.replan$lambda$60(merged4, reason2, diff4, (Plan) obj);
                        }
                    });
                    return Unit.INSTANCE;
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                reply = (String) objM13175constructorimpl;
                if (reply == null) {
                    return Unit.INSTANCE;
                }
                steps = omegaPlanner.parseSteps(OmegaLlm.INSTANCE.parseJson(reply));
                if (((Collection) steps).isEmpty()) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                if (z2) {
                }
                if (iterable == null) {
                    return Unit.INSTANCE;
                }
                Iterable iterable6 = iterable;
                Iterable $this$filterTo$iv$iv5 = plan2.getSteps();
                destination$iv$iv = new ArrayList();
                while (r10.hasNext()) {
                    if (((PlanStep) element$iv$iv).getStatus() == StepStatus.DONE) {
                        z4 = z;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$associateBy$iv5 = (List) destination$iv$iv;
                int capacity$iv5 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv5, 10)), 16);
                destination$iv$iv2 = new LinkedHashMap(capacity$iv5);
                while (r10.hasNext()) {
                    destination$iv$iv2.put(((PlanStep) element$iv$iv2).getId(), element$iv$iv2);
                }
                Iterable $this$map$iv13 = iterable6;
                destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv13, 10));
                while (r10.hasNext()) {
                    n = (PlanStep) item$iv$iv;
                    planStep = (PlanStep) destination$iv$iv2.get(n.getId());
                    if (planStep != null) {
                        n = planStep;
                    }
                    destination$iv$iv3.add(n);
                }
                final List merged5 = (List) destination$iv$iv3;
                Iterable $this$map$iv14 = plan2.getSteps();
                destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv14, 10));
                while (r10.hasNext()) {
                    destination$iv$iv4.add(((PlanStep) item$iv$iv2).getTitle());
                }
                Set oldTitles5 = CollectionsKt.toSet((List) destination$iv$iv4);
                List $this$map$iv15 = merged5;
                destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv15, 10));
                while (r10.hasNext()) {
                    destination$iv$iv5.add(((PlanStep) item$iv$iv3).getTitle());
                }
                Set newTitles5 = CollectionsKt.toSet((List) destination$iv$iv5);
                $this$replan_u24lambda_u2458 = new StringBuilder();
                i = 0;
                Iterable $this$forEach$iv10 = SetsKt.minus(newTitles5, (Iterable) oldTitles5);
                $i$f$forEach = 0;
                while (r14.hasNext()) {
                    $this$replan_u24lambda_u2458.append("+ " + ((String) element$iv2) + StringUtils.LF);
                    i = i;
                    $i$f$forEach = $i$f$forEach;
                }
                Iterable $this$forEach$iv11 = SetsKt.minus(oldTitles5, (Iterable) newTitles5);
                while (r9.hasNext()) {
                    $this$replan_u24lambda_u2458.append("− " + ((String) element$iv3) + StringUtils.LF);
                }
                string = StringsKt.trim((CharSequence) $this$replan_u24lambda_u2458.toString()).toString();
                if (string.length() == 0) {
                    z3 = z;
                } else {
                    z3 = false;
                }
                if (z3) {
                    string = "顺序已调整";
                }
                final String diff5 = string;
                omegaPlanner.update(ctx2, planId2, new Function1() { // from class: com.omegabot.core.OmegaPlanner$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaPlanner.replan$lambda$60(merged5, reason2, diff5, (Plan) obj);
                    }
                });
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Plan replan$lambda$60(List $merged, String $reason, String $diff, Plan it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((247 & 1) != 0 ? it.id : null, (247 & 2) != 0 ? it.goal : null, (247 & 4) != 0 ? it.steps : INSTANCE.assignDisplays($merged), (247 & 8) != 0 ? it.state : null, (247 & 16) != 0 ? it.createdAt : 0L, (247 & 32) != 0 ? it.diff : "重新规划（" + $reason + "）\n" + $diff, (247 & 64) != 0 ? it.source : null, (247 & 128) != 0 ? it.note : null);
    }

    public final List<Pair<Plan, PlanStep>> queuedSteps() {
        Iterable $this$filter$iv = _plans.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Plan it = (Plan) element$iv$iv;
            if (it.getState() == PlanState.RUNNING || it.getState() == PlanState.DRAFT) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable<Plan> $this$flatMap$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Plan p : $this$flatMap$iv) {
            Iterable $this$map$iv = CollectionsKt.withIndex(INSTANCE.topoOrder(p.getSteps()));
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                IndexedValue indexedValue = (IndexedValue) item$iv$iv;
                int i = indexedValue.getIndex();
                PlanStep s = (PlanStep) indexedValue.component2();
                destination$iv$iv3.add(new Triple(p, s, Integer.valueOf(i)));
                $this$flatMap$iv = $this$flatMap$iv;
            }
            Iterable $this$flatMap$iv2 = $this$flatMap$iv;
            Iterable list$iv$iv = (List) destination$iv$iv3;
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
            $this$flatMap$iv = $this$flatMap$iv2;
        }
        Iterable $this$filter$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            Triple it2 = (Triple) element$iv$iv2;
            if ((((PlanStep) it2.getSecond()).getStatus() == StepStatus.DONE || ((PlanStep) it2.getSecond()).getStatus() == StepStatus.SKIPPED) ? false : true) {
                destination$iv$iv4.add(element$iv$iv2);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.omegabot.core.OmegaPlanner$queuedSteps$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Integer num;
                Integer num2;
                Triple it3 = (Triple) t;
                if (((PlanStep) it3.getSecond()).getStatus() == StepStatus.RUNNING) {
                    num = (Comparable) 0;
                } else {
                    num = ((PlanStep) it3.getSecond()).getStatus() == StepStatus.WAITING ? (Comparable) 1 : (Comparable) 2;
                }
                Triple it4 = (Triple) t2;
                if (((PlanStep) it4.getSecond()).getStatus() == StepStatus.RUNNING) {
                    num2 = (Comparable) 0;
                } else {
                    num2 = ((PlanStep) it4.getSecond()).getStatus() == StepStatus.WAITING ? (Comparable) 1 : (Comparable) 2;
                }
                return ComparisonsKt.compareValues(num, num2);
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.omegabot.core.OmegaPlanner$queuedSteps$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it3 = (Triple) t2;
                Integer numValueOf = Integer.valueOf(((PlanStep) it3.getSecond()).getPriority());
                Triple it4 = (Triple) t;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((PlanStep) it4.getSecond()).getPriority()));
            }
        };
        final Comparator comparator3 = new Comparator() { // from class: com.omegabot.core.OmegaPlanner$queuedSteps$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it3 = (Triple) t;
                long deadline = ((PlanStep) it3.getSecond()).getDeadline();
                if (deadline == null) {
                    deadline = Long.MAX_VALUE;
                }
                Long l = deadline;
                Triple it4 = (Triple) t2;
                Long deadline2 = ((PlanStep) it4.getSecond()).getDeadline();
                return ComparisonsKt.compareValues(l, deadline2 != null ? deadline2 : (Comparable) Long.MAX_VALUE);
            }
        };
        Iterable $this$map$iv2 = CollectionsKt.sortedWith((List) destination$iv$iv4, new Comparator() { // from class: com.omegabot.core.OmegaPlanner$queuedSteps$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator3.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Triple it3 = (Triple) t;
                Comparable comparable = (Comparable) it3.getThird();
                Triple it4 = (Triple) t2;
                return ComparisonsKt.compareValues(comparable, (Comparable) it4.getThird());
            }
        });
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Triple it3 = (Triple) item$iv$iv2;
            destination$iv$iv5.add(TuplesKt.to(it3.getFirst(), it3.getSecond()));
        }
        return (List) destination$iv$iv5;
    }

    private final String encodeAll(List<Plan> list) throws JSONException {
        JSONArray $this$encodeAll_u24lambda_u2473 = new JSONArray();
        int i = 0;
        List<Plan> $this$forEach$iv = list;
        int $i$f$forEach = 0;
        Iterator it = $this$forEach$iv.iterator();
        while (it.hasNext()) {
            Object element$iv = it.next();
            Plan p = (Plan) element$iv;
            JSONObject jSONObjectPut = new JSONObject().put("id", p.getId()).put("goal", p.getGoal()).put("state", p.getState().name()).put("createdAt", p.getCreatedAt());
            String diff = p.getDiff();
            if (diff == null) {
                diff = "";
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("diff", diff).put("source", p.getSource());
            String note = p.getNote();
            if (note == null) {
                note = "";
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put(AppsAfterTask.KEY_NOTE, note);
            JSONArray $this$encodeAll_u24lambda_u2473_u24lambda_u2472_u24lambda_u2471 = new JSONArray();
            for (Object element$iv2 : p.getSteps()) {
                PlanStep s = (PlanStep) element$iv2;
                int i2 = i;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                int $i$f$forEach2 = $i$f$forEach;
                JSONObject jSONObjectPut4 = new JSONObject().put("id", s.getId()).put(ChatSearchUnits.TITLE, s.getTitle()).put("detail", s.getDetail()).put("deps", new JSONArray((Collection) s.getDeps())).put("est", s.getEstimateMin()).put("display", s.getDisplay()).put("appr", s.getNeedsApproval()).put("prio", s.getPriority());
                Long deadline = s.getDeadline();
                Iterator it2 = it;
                JSONObject jSONObjectPut5 = jSONObjectPut4.put("deadline", deadline != null ? deadline.longValue() : 0L).put(NotificationCompat.CATEGORY_STATUS, s.getStatus().name()).put("approved", s.getApproved());
                String result = s.getResult();
                if (result == null) {
                    result = "";
                }
                JSONObject jSONObjectPut6 = jSONObjectPut5.put("result", result);
                String sessionId = s.getSessionId();
                if (sessionId == null) {
                    sessionId = "";
                }
                $this$encodeAll_u24lambda_u2473_u24lambda_u2472_u24lambda_u2471.put(jSONObjectPut6.put("sid", sessionId));
                i = i2;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                it = it2;
            }
            int i3 = i;
            Unit unit = Unit.INSTANCE;
            $this$encodeAll_u24lambda_u2473.put(jSONObjectPut3.put("steps", $this$encodeAll_u24lambda_u2473_u24lambda_u2472_u24lambda_u2471));
            i = i3;
        }
        String string = $this$encodeAll_u24lambda_u2473.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final List<Plan> decodeAll(String s) throws JSONException {
        List listEmptyList;
        String str = s;
        if (str == null || StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        JSONArray arr = new JSONArray(s);
        Iterable $this$map$iv = RangesKt.until(0, arr.length());
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        int $i$f$mapTo = 0;
        Iterator<Integer> it = $this$mapTo$iv$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            int i = item$iv$iv;
            int i2 = 0;
            JSONObject o = arr.getJSONObject(i);
            JSONArray st = o.getJSONArray("steps");
            String str2 = "id";
            String string = o.getString("id");
            String str3 = "getString(...)";
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = o.getString("goal");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            JSONArray arr2 = arr;
            Iterable $this$map$iv2 = $this$map$iv;
            String strOptString = o.optString("state", "DRAFT");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            PlanState planStateValueOf = PlanState.valueOf(strOptString);
            long jOptLong = o.optLong("createdAt");
            String strOptString2 = o.optString("diff");
            if (strOptString2.length() == 0) {
                strOptString2 = null;
            }
            String str4 = strOptString2;
            int $i$f$map2 = $i$f$map;
            String strOptString3 = o.optString("source", "chat");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = o.optString(AppsAfterTask.KEY_NOTE);
            if (strOptString4.length() == 0) {
                strOptString4 = null;
            }
            String str5 = strOptString4;
            Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
            Iterable $this$map$iv3 = RangesKt.until(0, st.length());
            int $i$f$mapTo2 = $i$f$mapTo;
            Iterator<Integer> it2 = it;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            Iterable $this$mapTo$iv$iv3 = $this$map$iv3;
            int $i$f$mapTo3 = 0;
            Iterator<Integer> it3 = $this$mapTo$iv$iv3.iterator();
            while (it3.hasNext()) {
                Iterable $this$map$iv4 = $this$map$iv3;
                Iterable $this$mapTo$iv$iv4 = $this$mapTo$iv$iv3;
                JSONObject x = st.getJSONObject(((IntIterator) it3).nextInt());
                String string3 = x.getString(str2);
                Intrinsics.checkNotNullExpressionValue(string3, str3);
                String str6 = str2;
                String string4 = x.getString(ChatSearchUnits.TITLE);
                Intrinsics.checkNotNullExpressionValue(string4, str3);
                String str7 = str3;
                String strOptString5 = x.optString("detail");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                int $i$f$mapTo4 = $i$f$mapTo3;
                JSONArray d = x.optJSONArray("deps");
                if (d != null) {
                    Iterable $this$map$iv5 = RangesKt.until(0, d.length());
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                    Iterator<Integer> it4 = $this$map$iv5.iterator();
                    while (it4.hasNext()) {
                        destination$iv$iv3.add(d.getString(((IntIterator) it4).nextInt()));
                    }
                    listEmptyList = (List) destination$iv$iv3;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                int iOptInt = x.optInt("est", 5);
                int iOptInt2 = x.optInt("display");
                boolean zOptBoolean = x.optBoolean("appr");
                int iOptInt3 = x.optInt("prio");
                Long lValueOf = Long.valueOf(x.optLong("deadline"));
                long it5 = lValueOf.longValue();
                Long l = Boolean.valueOf((it5 > 0L ? 1 : (it5 == 0L ? 0 : -1)) > 0).booleanValue() ? lValueOf : null;
                String strOptString6 = x.optString(NotificationCompat.CATEGORY_STATUS, "PENDING");
                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                StepStatus stepStatusValueOf = StepStatus.valueOf(strOptString6);
                boolean zOptBoolean2 = x.optBoolean("approved");
                String strOptString7 = x.optString("result");
                if (strOptString7.length() == 0) {
                    strOptString7 = null;
                }
                String str8 = strOptString7;
                String strOptString8 = x.optString("sid");
                if (strOptString8.length() == 0) {
                    strOptString8 = null;
                }
                destination$iv$iv2.add(new PlanStep(string3, string4, strOptString5, listEmptyList, iOptInt, iOptInt2, zOptBoolean, iOptInt3, l, stepStatusValueOf, zOptBoolean2, str8, strOptString8));
                $this$mapTo$iv$iv3 = $this$mapTo$iv$iv4;
                o = o;
                $this$map$iv3 = $this$map$iv4;
                str2 = str6;
                str3 = str7;
                $i$f$mapTo3 = $i$f$mapTo4;
                item$iv$iv = item$iv$iv;
                i = i;
                i2 = i2;
            }
            destination$iv$iv.add(new Plan(string, string2, (List) destination$iv$iv2, planStateValueOf, jOptLong, str4, strOptString3, str5));
            arr = arr2;
            $this$map$iv = $this$map$iv2;
            $i$f$map = $i$f$map2;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
            $i$f$mapTo = $i$f$mapTo2;
            it = it2;
        }
        return (List) destination$iv$iv;
    }
}
