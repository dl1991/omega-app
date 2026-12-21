package com.openminis.app.scheduled;

import android.content.Context;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.MinisApp;
import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobOrigin;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.jobs.AgentJobState;
import com.openminis.app.agent.jobs.AgentJobTarget;
import com.openminis.app.agent.jobs.AgentJobThen;
import com.openminis.app.agent.jobs.AgentJobTrigger;
import com.openminis.app.agent.jobs.HelperConfig;
import com.openminis.app.agent.jobs.HelperModelResolution;
import com.openminis.app.agent.jobs.HelperModelTier;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.agent.jobs.ModelTierResolver;
import com.openminis.app.data.MemoryGlobalPrefs;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.debug.HeadlessChatRunner;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.service.AgentForegroundService;
import com.openminis.app.tools.AgentToolSwitch;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.chat.InputAttachment;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledAgentRunner.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ4\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0015J>\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u001dJ \u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u001fJ(\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\"J&\u0010#\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledAgentRunner;", "", "<init>", "()V", "TAG", "", "RUN_TIMEOUT_MS", "", "CHILD_SLOT_WAIT_MS", "needsChildSlot", MainScreenWatch.KEY_TASK, "Lcom/openminis/app/scheduled/ScheduledTask;", "needsChildSlot$app_githubDebug", "bgScope", "Lkotlinx/coroutines/CoroutineScope;", "run", "context", "Landroid/content/Context;", "waitForCompletion", "", "scheduledFire", "(Landroid/content/Context;Lcom/openminis/app/scheduled/ScheduledTask;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "Lcom/openminis/app/debug/HeadlessChatRunner$PromptResult;", KnowledgeIndex.APP, "Lcom/openminis/app/MinisApp;", "sessionId", "wait", "firedAt", "(Lcom/openminis/app/MinisApp;Lcom/openminis/app/scheduled/ScheduledTask;Ljava/lang/String;ZJZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveSessionId", "(Lcom/openminis/app/MinisApp;Lcom/openminis/app/scheduled/ScheduledTask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveChildOfCurrent", "parentSid", "(Lcom/openminis/app/MinisApp;Lcom/openminis/app/scheduled/ScheduledTask;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeChildJob", "", "childId", "result", "(Lcom/openminis/app/MinisApp;Ljava/lang/String;Lcom/openminis/app/debug/HeadlessChatRunner$PromptResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseGroupIdFromBinding", "json", "parseEntryIdFromBinding", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledAgentRunner {
    public static final long CHILD_SLOT_WAIT_MS = 1800000;
    private static final long RUN_TIMEOUT_MS = 600000;
    private static final String TAG = "ScheduledAgentRunner";
    public static final ScheduledAgentRunner INSTANCE = new ScheduledAgentRunner();
    private static final CoroutineScope bgScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledAgentRunner$closeChildJob$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledAgentRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledAgentRunner", f = "ScheduledAgentRunner.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {506, 507}, m = "closeChildJob", n = {KnowledgeIndex.APP, "childId", "result", "registry", "job", "hr", "result", "registry", "job", "hr"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScheduledAgentRunner.this.closeChildJob(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledAgentRunner$dispatch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledAgentRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledAgentRunner", f = "ScheduledAgentRunner.kt", i = {0, 0, 0, 0, 1, 1, 2, 3}, l = {272, 285, 288, 296}, m = "dispatch", n = {KnowledgeIndex.APP, MainScreenWatch.KEY_TASK, "sessionId", "$this$dispatch_u24lambda_u246", MainScreenWatch.KEY_TASK, "r", MainScreenWatch.KEY_TASK, MainScreenWatch.KEY_TASK}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$0"})
    static final class C17101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C17101(Continuation<? super C17101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScheduledAgentRunner.this.dispatch(null, null, null, false, 0L, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledAgentRunner$resolveChildOfCurrent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledAgentRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledAgentRunner", f = "ScheduledAgentRunner.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {448, 461, 468, 469, 479}, m = "resolveChildOfCurrent", n = {"this", KnowledgeIndex.APP, MainScreenWatch.KEY_TASK, "parentSid", KnowledgeIndex.APP, MainScreenWatch.KEY_TASK, "parentSid", "resolution", ChatSearchUnits.TITLE, KnowledgeIndex.APP, MainScreenWatch.KEY_TASK, "parentSid", "resolution", ChatSearchUnits.TITLE, "child", KnowledgeIndex.APP, MainScreenWatch.KEY_TASK, "parentSid", "resolution", ChatSearchUnits.TITLE, "child", MainScreenWatch.KEY_TASK, "parentSid", "resolution", "child", "job"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C17111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C17111(Continuation<? super C17111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScheduledAgentRunner.this.resolveChildOfCurrent(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledAgentRunner$resolveSessionId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledAgentRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledAgentRunner", f = "ScheduledAgentRunner.kt", i = {0, 0, 1, 1, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5}, l = {324, 332, 339, 405, 410, 419}, m = "resolveSessionId", n = {MainScreenWatch.KEY_TASK, "mode", MainScreenWatch.KEY_TASK, "mode", KnowledgeIndex.APP, "explicitBinding", "defaultGroupId", "seedModelId", KnowledgeIndex.APP, "explicitBinding", "defaultGroupId", "seedModelId", "session", "session"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
    static final class C17121 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C17121(Continuation<? super C17121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScheduledAgentRunner.this.resolveSessionId(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledAgentRunner$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledAgentRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledAgentRunner", f = "ScheduledAgentRunner.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3}, l = {161, 170, 186, 198}, m = "run", n = {"this", MainScreenWatch.KEY_TASK, KnowledgeIndex.APP, "parentSid", "waitForCompletion", "scheduledFire", "this", MainScreenWatch.KEY_TASK, KnowledgeIndex.APP, "waitForCompletion", "scheduledFire", "firedAt", MainScreenWatch.KEY_TASK, KnowledgeIndex.APP, "sessionId", "scheduledFire", "firedAt", "sessionId"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "Z$1", "J$0", "L$0", "L$1", "L$2", "Z$0", "J$0", "L$0"})
    static final class C17131 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C17131(Continuation<? super C17131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScheduledAgentRunner.this.run(null, null, false, false, this);
        }
    }

    private ScheduledAgentRunner() {
    }

    public final String needsChildSlot$app_githubDebug(ScheduledTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ScheduledTargetMode targetMode = task.getTargetMode();
        ScheduledTargetMode.ChildOfCurrent mode = targetMode instanceof ScheduledTargetMode.ChildOfCurrent ? (ScheduledTargetMode.ChildOfCurrent) targetMode : null;
        if (mode == null) {
            return null;
        }
        String it = mode.getSessionId();
        if (AgentJobRegistry.INSTANCE.canStartChildJob(it)) {
            return null;
        }
        return it;
    }

    public static /* synthetic */ Object run$default(ScheduledAgentRunner scheduledAgentRunner, Context context, ScheduledTask scheduledTask, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        boolean z3;
        boolean z4;
        if ((i & 4) == 0) {
            z3 = z;
        } else {
            z3 = true;
        }
        if ((i & 8) == 0) {
            z4 = z2;
        } else {
            z4 = false;
        }
        return scheduledAgentRunner.run(context, scheduledTask, z3, z4, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x036e  */
    /* JADX WARN: Code duplicated, block: B:104:0x038b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x038d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x039e  */
    /* JADX WARN: Code duplicated, block: B:115:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:116:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:56:0x022c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0261 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0262  */
    /* JADX WARN: Code duplicated, block: B:64:0x026a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x026d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0285  */
    /* JADX WARN: Code duplicated, block: B:72:0x02d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x02fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0315  */
    /* JADX WARN: Code duplicated, block: B:87:0x0326  */
    /* JADX WARN: Code duplicated, block: B:90:0x0337  */
    /* JADX WARN: Code duplicated, block: B:95:0x0351  */
    /* JADX WARN: Code duplicated, block: B:98:0x0362  */
    /* JADX WARN: Code duplicated, block: B:99:0x0364  */
    public final Object run(Context context, ScheduledTask scheduledTask, boolean z, boolean z2, Continuation<? super String> continuation) throws Throwable {
        C17131 c17131;
        ScheduledAgentRunner scheduledAgentRunner;
        ScheduledTask task;
        boolean scheduledFire;
        boolean waitForCompletion;
        MinisApp app;
        boolean z3;
        Object $result;
        boolean scheduledFire2;
        boolean waitForCompletion2;
        String parentSid;
        Object objAwaitChildSlot;
        ScheduledTask task2;
        long firedAt;
        Object objWithContext;
        long firedAt2;
        MinisApp app2;
        ScheduledTask task3;
        ScheduledAgentRunner scheduledAgentRunner2;
        String sessionId;
        Object obj;
        ScheduledAgentRunner scheduledAgentRunner3;
        boolean z4;
        boolean z5;
        ScheduledTask task4;
        ScheduledTask task5;
        String str;
        MinisApp app3;
        Object objDispatch;
        Object obj2;
        boolean scheduledFire3;
        String sessionId2;
        HeadlessChatRunner.PromptResult result;
        String responseText;
        String strTake;
        boolean z6;
        boolean ok;
        boolean z7;
        String id;
        String responseText2;
        if (continuation instanceof C17131) {
            c17131 = (C17131) continuation;
            if ((c17131.label & Integer.MIN_VALUE) != 0) {
                c17131.label -= Integer.MIN_VALUE;
            } else {
                c17131 = new C17131(continuation);
            }
        } else {
            c17131 = new C17131(continuation);
        }
        C17131 c17132 = c17131;
        Object $result2 = c17132.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17132.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                scheduledAgentRunner = this;
                task = scheduledTask;
                scheduledFire = z2;
                waitForCompletion = z;
                Context applicationContext = context.getApplicationContext();
                MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
                if (minisApp == null) {
                    AppLogger.INSTANCE.error(TAG, "Application is not MinisApp — skipping task " + task.getId());
                    return null;
                }
                app = minisApp;
                if (!app.subsystemsReady()) {
                    AppLogger.INSTANCE.error(TAG, "MinisApp subsystems not initialized (safe-mode or failed init) — skipping task " + task.getId());
                    return null;
                }
                AgentForegroundService.Companion companion = AgentForegroundService.INSTANCE;
                MinisApp minisApp2 = app;
                String label = task.getLabel();
                if (StringsKt.isBlank(label)) {
                    label = MainScreenWatch.KEY_TASK;
                }
                companion.startService(minisApp2, 1, "Scheduled: " + ((Object) label));
                String strNeedsChildSlot$app_githubDebug = scheduledAgentRunner.needsChildSlot$app_githubDebug(task);
                if (strNeedsChildSlot$app_githubDebug != null) {
                    parentSid = strNeedsChildSlot$app_githubDebug;
                    AgentJobRegistry registry = AgentJobRegistry.INSTANCE;
                    AppLogger.INSTANCE.info(TAG, "task " + task.getId() + ": parent " + StringsKt.take(parentSid, 8) + " runs " + registry.runningChildJobCount(parentSid) + "/" + registry.getMaxConcurrentChildJobsPerParent() + " sub agents — deferring this fire until a slot frees (wait=" + (waitForCompletion) + ")");
                    if (!waitForCompletion) {
                        BuildersKt__Builders_commonKt.launch$default(bgScope, null, null, new ScheduledAgentRunner$run$3$1(registry, parentSid, context, task, scheduledFire, null), 3, null);
                        return parentSid;
                    }
                    c17132.L$0 = scheduledAgentRunner;
                    c17132.L$1 = task;
                    c17132.L$2 = app;
                    c17132.L$3 = parentSid;
                    c17132.Z$0 = waitForCompletion;
                    c17132.Z$1 = scheduledFire;
                    z3 = true;
                    c17132.label = 1;
                    objAwaitChildSlot = registry.awaitChildSlot(parentSid, 1800000L, c17132);
                    $result = coroutine_suspended;
                    if (objAwaitChildSlot == $result) {
                        return $result;
                    }
                    app = app;
                    task2 = task;
                    if (!((Boolean) objAwaitChildSlot).booleanValue()) {
                        AppLogger.INSTANCE.warning(TAG, "task " + task2.getId() + ": no sub agent slot freed in 30 min for parent " + StringsKt.take(parentSid, 8) + " — fire skipped, cap not exceeded");
                        return null;
                    }
                    scheduledFire2 = scheduledFire;
                    waitForCompletion2 = waitForCompletion;
                    task = task2;
                } else {
                    z3 = true;
                    $result = coroutine_suspended;
                    scheduledFire2 = scheduledFire;
                    waitForCompletion2 = waitForCompletion;
                }
                firedAt = System.currentTimeMillis();
                CoroutineDispatcher io2 = Dispatchers.getIO();
                ScheduledAgentRunner$run$sessionId$1 scheduledAgentRunner$run$sessionId$1 = new ScheduledAgentRunner$run$sessionId$1(app, task, null);
                c17132.L$0 = scheduledAgentRunner;
                c17132.L$1 = task;
                c17132.L$2 = app;
                c17132.L$3 = null;
                c17132.Z$0 = waitForCompletion2;
                c17132.Z$1 = scheduledFire2;
                c17132.J$0 = firedAt;
                c17132.label = 2;
                objWithContext = BuildersKt.withContext(io2, scheduledAgentRunner$run$sessionId$1, c17132);
                if (objWithContext == $result) {
                    return $result;
                }
                firedAt2 = firedAt;
                app2 = app;
                task3 = task;
                scheduledAgentRunner2 = scheduledAgentRunner;
                sessionId = (String) objWithContext;
                if (sessionId == null) {
                    return null;
                }
                AppLogger appLogger = AppLogger.INSTANCE;
                String id2 = task3.getId();
                String label2 = task3.getLabel();
                String strEncode = task3.getTargetMode().encode();
                if (!waitForCompletion2) {
                    z3 = false;
                }
                obj = $result;
                scheduledAgentRunner3 = scheduledAgentRunner2;
                appLogger.info(TAG, "running task=" + id2 + " label=\"" + label2 + "\" mode=" + strEncode + " session=" + sessionId + " wait=" + z3);
                ScheduledSessionHold.INSTANCE.beginRun(task3.getId());
                if (!waitForCompletion2) {
                    ScheduledTask scheduledTask2 = task3;
                    MinisApp minisApp3 = app2;
                    CoroutineScope coroutineScope = bgScope;
                    if (scheduledFire2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass4(minisApp3, scheduledTask2, sessionId, firedAt2, z4, null), 3, null);
                    return sessionId;
                }
                if (scheduledFire2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                try {
                    c17132.L$0 = task3;
                    c17132.L$1 = app2;
                    c17132.L$2 = sessionId;
                    c17132.Z$0 = scheduledFire2;
                    c17132.J$0 = firedAt2;
                    c17132.label = 3;
                    ScheduledTask scheduledTask3 = task3;
                    task5 = task3;
                    boolean z8 = z5;
                    str = null;
                    app3 = app2;
                    try {
                        objDispatch = scheduledAgentRunner3.dispatch(app2, scheduledTask3, sessionId, true, firedAt2, z8, c17132);
                        obj2 = obj;
                        if (objDispatch == obj2) {
                            return obj2;
                        }
                        scheduledFire3 = scheduledFire2;
                        sessionId2 = sessionId;
                        result = (HeadlessChatRunner.PromptResult) objDispatch;
                        ScheduledSessionHold.INSTANCE.endRun(task5.getId());
                        responseText = result.getResponseText();
                        if (responseText == null) {
                            responseText = "";
                        }
                        strTake = StringsKt.take(responseText, 200);
                        if (StringsKt.isBlank(strTake)) {
                            strTake = str;
                        }
                        String str2 = strTake;
                        if (!Intrinsics.areEqual(result.getStatus(), "Error") || Intrinsics.areEqual(result.getStatus(), "Timeout") || Intrinsics.areEqual(result.getStatus(), "Rejected")) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        ok = z6;
                        ScheduledTaskManager scheduledTaskManager = new ScheduledTaskManager(app3);
                        String id3 = task5.getId();
                        if (ok) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        scheduledTaskManager.markFired(id3, sessionId2, str2, z7, firedAt2);
                        if (scheduledFire3) {
                            return sessionId2;
                        }
                        id = task5.getId();
                        responseText2 = result.getResponseText();
                        c17132.L$0 = sessionId2;
                        c17132.L$1 = str;
                        c17132.L$2 = str;
                        c17132.label = 4;
                        if (ScheduledCompletionTriggers.INSTANCE.onScheduledRunFinished(app3, id, responseText2, c17132) == obj2) {
                            return obj2;
                        }
                        return sessionId2;
                    } catch (Throwable th) {
                        th = th;
                        task4 = task5;
                        ScheduledSessionHold.INSTANCE.endRun(task4.getId());
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    task4 = task3;
                    ScheduledSessionHold.INSTANCE.endRun(task4.getId());
                    throw th;
                }
            case 1:
                scheduledFire = c17132.Z$1;
                waitForCompletion = c17132.Z$0;
                parentSid = (String) c17132.L$3;
                app = (MinisApp) c17132.L$2;
                task2 = (ScheduledTask) c17132.L$1;
                scheduledAgentRunner = (ScheduledAgentRunner) c17132.L$0;
                ResultKt.throwOnFailure($result2);
                objAwaitChildSlot = $result2;
                z3 = true;
                $result = coroutine_suspended;
                if (!((Boolean) objAwaitChildSlot).booleanValue()) {
                    AppLogger.INSTANCE.warning(TAG, "task " + task2.getId() + ": no sub agent slot freed in 30 min for parent " + StringsKt.take(parentSid, 8) + " — fire skipped, cap not exceeded");
                    return null;
                }
                scheduledFire2 = scheduledFire;
                waitForCompletion2 = waitForCompletion;
                task = task2;
                firedAt = System.currentTimeMillis();
                CoroutineDispatcher io3 = Dispatchers.getIO();
                ScheduledAgentRunner$run$sessionId$1 scheduledAgentRunner$run$sessionId$2 = new ScheduledAgentRunner$run$sessionId$1(app, task, null);
                c17132.L$0 = scheduledAgentRunner;
                c17132.L$1 = task;
                c17132.L$2 = app;
                c17132.L$3 = null;
                c17132.Z$0 = waitForCompletion2;
                c17132.Z$1 = scheduledFire2;
                c17132.J$0 = firedAt;
                c17132.label = 2;
                objWithContext = BuildersKt.withContext(io3, scheduledAgentRunner$run$sessionId$2, c17132);
                if (objWithContext == $result) {
                    return $result;
                }
                firedAt2 = firedAt;
                app2 = app;
                task3 = task;
                scheduledAgentRunner2 = scheduledAgentRunner;
                sessionId = (String) objWithContext;
                if (sessionId == null) {
                    return null;
                }
                AppLogger appLogger2 = AppLogger.INSTANCE;
                String id4 = task3.getId();
                String label3 = task3.getLabel();
                String strEncode2 = task3.getTargetMode().encode();
                if (!waitForCompletion2) {
                    z3 = false;
                }
                obj = $result;
                scheduledAgentRunner3 = scheduledAgentRunner2;
                appLogger2.info(TAG, "running task=" + id4 + " label=\"" + label3 + "\" mode=" + strEncode2 + " session=" + sessionId + " wait=" + z3);
                ScheduledSessionHold.INSTANCE.beginRun(task3.getId());
                if (!waitForCompletion2) {
                    ScheduledTask scheduledTask4 = task3;
                    MinisApp minisApp4 = app2;
                    CoroutineScope coroutineScope2 = bgScope;
                    if (scheduledFire2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new AnonymousClass4(minisApp4, scheduledTask4, sessionId, firedAt2, z4, null), 3, null);
                    return sessionId;
                }
                if (scheduledFire2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                c17132.L$0 = task3;
                c17132.L$1 = app2;
                c17132.L$2 = sessionId;
                c17132.Z$0 = scheduledFire2;
                c17132.J$0 = firedAt2;
                c17132.label = 3;
                ScheduledTask scheduledTask5 = task3;
                task5 = task3;
                boolean z9 = z5;
                str = null;
                app3 = app2;
                objDispatch = scheduledAgentRunner3.dispatch(app2, scheduledTask5, sessionId, true, firedAt2, z9, c17132);
                obj2 = obj;
                if (objDispatch == obj2) {
                    return obj2;
                }
                scheduledFire3 = scheduledFire2;
                sessionId2 = sessionId;
                result = (HeadlessChatRunner.PromptResult) objDispatch;
                ScheduledSessionHold.INSTANCE.endRun(task5.getId());
                responseText = result.getResponseText();
                if (responseText == null) {
                    responseText = "";
                }
                strTake = StringsKt.take(responseText, 200);
                if (StringsKt.isBlank(strTake)) {
                    strTake = str;
                }
                String str3 = strTake;
                if (Intrinsics.areEqual(result.getStatus(), "Error")) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                ok = z6;
                ScheduledTaskManager scheduledTaskManager2 = new ScheduledTaskManager(app3);
                String id5 = task5.getId();
                if (ok) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                scheduledTaskManager2.markFired(id5, sessionId2, str3, z7, firedAt2);
                if (scheduledFire3) {
                    return sessionId2;
                }
                id = task5.getId();
                responseText2 = result.getResponseText();
                c17132.L$0 = sessionId2;
                c17132.L$1 = str;
                c17132.L$2 = str;
                c17132.label = 4;
                if (ScheduledCompletionTriggers.INSTANCE.onScheduledRunFinished(app3, id, responseText2, c17132) == obj2) {
                    return obj2;
                }
                return sessionId2;
            case 2:
                long firedAt3 = c17132.J$0;
                boolean scheduledFire4 = c17132.Z$1;
                waitForCompletion2 = c17132.Z$0;
                MinisApp app4 = (MinisApp) c17132.L$2;
                ScheduledTask task6 = (ScheduledTask) c17132.L$1;
                ScheduledAgentRunner scheduledAgentRunner4 = (ScheduledAgentRunner) c17132.L$0;
                ResultKt.throwOnFailure($result2);
                firedAt2 = firedAt3;
                app2 = app4;
                scheduledAgentRunner2 = scheduledAgentRunner4;
                objWithContext = $result2;
                z3 = true;
                $result = coroutine_suspended;
                scheduledFire2 = scheduledFire4;
                task3 = task6;
                sessionId = (String) objWithContext;
                if (sessionId == null) {
                    return null;
                }
                AppLogger appLogger3 = AppLogger.INSTANCE;
                String id6 = task3.getId();
                String label4 = task3.getLabel();
                String strEncode3 = task3.getTargetMode().encode();
                if (!waitForCompletion2) {
                    z3 = false;
                }
                obj = $result;
                scheduledAgentRunner3 = scheduledAgentRunner2;
                appLogger3.info(TAG, "running task=" + id6 + " label=\"" + label4 + "\" mode=" + strEncode3 + " session=" + sessionId + " wait=" + z3);
                ScheduledSessionHold.INSTANCE.beginRun(task3.getId());
                if (!waitForCompletion2) {
                    ScheduledTask scheduledTask6 = task3;
                    MinisApp minisApp5 = app2;
                    CoroutineScope coroutineScope3 = bgScope;
                    if (scheduledFire2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope3, null, null, new AnonymousClass4(minisApp5, scheduledTask6, sessionId, firedAt2, z4, null), 3, null);
                    return sessionId;
                }
                if (scheduledFire2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                c17132.L$0 = task3;
                c17132.L$1 = app2;
                c17132.L$2 = sessionId;
                c17132.Z$0 = scheduledFire2;
                c17132.J$0 = firedAt2;
                c17132.label = 3;
                ScheduledTask scheduledTask7 = task3;
                task5 = task3;
                boolean z10 = z5;
                str = null;
                app3 = app2;
                objDispatch = scheduledAgentRunner3.dispatch(app2, scheduledTask7, sessionId, true, firedAt2, z10, c17132);
                obj2 = obj;
                if (objDispatch == obj2) {
                    return obj2;
                }
                scheduledFire3 = scheduledFire2;
                sessionId2 = sessionId;
                result = (HeadlessChatRunner.PromptResult) objDispatch;
                ScheduledSessionHold.INSTANCE.endRun(task5.getId());
                responseText = result.getResponseText();
                if (responseText == null) {
                    responseText = "";
                }
                strTake = StringsKt.take(responseText, 200);
                if (StringsKt.isBlank(strTake)) {
                    strTake = str;
                }
                String str4 = strTake;
                if (Intrinsics.areEqual(result.getStatus(), "Error")) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                ok = z6;
                ScheduledTaskManager scheduledTaskManager3 = new ScheduledTaskManager(app3);
                String id7 = task5.getId();
                if (ok) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                scheduledTaskManager3.markFired(id7, sessionId2, str4, z7, firedAt2);
                if (scheduledFire3) {
                    return sessionId2;
                }
                id = task5.getId();
                responseText2 = result.getResponseText();
                c17132.L$0 = sessionId2;
                c17132.L$1 = str;
                c17132.L$2 = str;
                c17132.label = 4;
                if (ScheduledCompletionTriggers.INSTANCE.onScheduledRunFinished(app3, id, responseText2, c17132) == obj2) {
                    return obj2;
                }
                return sessionId2;
            case 3:
                long firedAt4 = c17132.J$0;
                boolean scheduledFire5 = c17132.Z$0;
                String sessionId3 = (String) c17132.L$2;
                MinisApp app5 = (MinisApp) c17132.L$1;
                task4 = (ScheduledTask) c17132.L$0;
                try {
                    ResultKt.throwOnFailure($result2);
                    firedAt2 = firedAt4;
                    scheduledFire3 = scheduledFire5;
                    app3 = app5;
                    str = null;
                    objDispatch = $result2;
                    obj2 = coroutine_suspended;
                    sessionId2 = sessionId3;
                    task5 = task4;
                    result = (HeadlessChatRunner.PromptResult) objDispatch;
                    ScheduledSessionHold.INSTANCE.endRun(task5.getId());
                    responseText = result.getResponseText();
                    if (responseText == null) {
                        responseText = "";
                    }
                    strTake = StringsKt.take(responseText, 200);
                    if (StringsKt.isBlank(strTake)) {
                        strTake = str;
                    }
                    String str5 = strTake;
                    if (Intrinsics.areEqual(result.getStatus(), "Error")) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    ok = z6;
                    ScheduledTaskManager scheduledTaskManager4 = new ScheduledTaskManager(app3);
                    String id8 = task5.getId();
                    if (ok) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    scheduledTaskManager4.markFired(id8, sessionId2, str5, z7, firedAt2);
                    if (scheduledFire3) {
                        return sessionId2;
                    }
                    id = task5.getId();
                    responseText2 = result.getResponseText();
                    c17132.L$0 = sessionId2;
                    c17132.L$1 = str;
                    c17132.L$2 = str;
                    c17132.label = 4;
                    if (ScheduledCompletionTriggers.INSTANCE.onScheduledRunFinished(app3, id, responseText2, c17132) == obj2) {
                        return obj2;
                    }
                    return sessionId2;
                } catch (Throwable th3) {
                    th = th3;
                    ScheduledSessionHold.INSTANCE.endRun(task4.getId());
                    throw th;
                }
            case 4:
                String sessionId4 = (String) c17132.L$0;
                ResultKt.throwOnFailure($result2);
                return sessionId4;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledAgentRunner$run$4, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledAgentRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledAgentRunner$run$4", f = "ScheduledAgentRunner.kt", i = {}, l = {210, 222}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MinisApp $app;
        final /* synthetic */ long $firedAt;
        final /* synthetic */ boolean $scheduledFire;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ ScheduledTask $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(MinisApp minisApp, ScheduledTask scheduledTask, String str, long j, boolean z, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$app = minisApp;
            this.$task = scheduledTask;
            this.$sessionId = str;
            this.$firedAt = j;
            this.$scheduledFire = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$app, this.$task, this.$sessionId, this.$firedAt, this.$scheduledFire, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0054  */
        /* JADX WARN: Code duplicated, block: B:22:0x0064  */
        /* JADX WARN: Code duplicated, block: B:30:0x0091  */
        /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            HeadlessChatRunner.PromptResult result;
            String responseText;
            String strTake;
            boolean ok;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objDispatch = ScheduledAgentRunner.INSTANCE.dispatch(this.$app, this.$task, this.$sessionId, true, this.$firedAt, this.$scheduledFire, this);
                        if (objDispatch == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objDispatch;
                        try {
                            result = (HeadlessChatRunner.PromptResult) $result;
                            ScheduledSessionHold.INSTANCE.endRun(this.$task.getId());
                            responseText = result.getResponseText();
                            if (responseText == null) {
                                responseText = "";
                            }
                            strTake = StringsKt.take(responseText, 200);
                            if (StringsKt.isBlank(strTake)) {
                                strTake = null;
                            }
                            String str = strTake;
                            if (!Intrinsics.areEqual(result.getStatus(), "Error") || Intrinsics.areEqual(result.getStatus(), "Timeout") || Intrinsics.areEqual(result.getStatus(), "Rejected")) {
                                ok = false;
                            } else {
                                ok = true;
                            }
                            new ScheduledTaskManager(this.$app).markFired(this.$task.getId(), this.$sessionId, str, ok, this.$firedAt);
                            if (this.$scheduledFire) {
                                this.label = 2;
                                if (ScheduledCompletionTriggers.INSTANCE.onScheduledRunFinished(this.$app, this.$task.getId(), result.getResponseText(), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result = $result;
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            ScheduledSessionHold.INSTANCE.endRun(this.$task.getId());
                            throw th;
                        }
                    case 1:
                        ResultKt.throwOnFailure($result);
                        result = (HeadlessChatRunner.PromptResult) $result;
                        ScheduledSessionHold.INSTANCE.endRun(this.$task.getId());
                        responseText = result.getResponseText();
                        if (responseText == null) {
                            responseText = "";
                        }
                        strTake = StringsKt.take(responseText, 200);
                        if (StringsKt.isBlank(strTake)) {
                            strTake = null;
                        }
                        String str2 = strTake;
                        if (Intrinsics.areEqual(result.getStatus(), "Error")) {
                            ok = false;
                        } else {
                            ok = false;
                        }
                        new ScheduledTaskManager(this.$app).markFired(this.$task.getId(), this.$sessionId, str2, ok, this.$firedAt);
                        if (this.$scheduledFire) {
                            this.label = 2;
                            if (ScheduledCompletionTriggers.INSTANCE.onScheduledRunFinished(this.$app, this.$task.getId(), result.getResponseText(), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = $result;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:115:0x020e  */
    /* JADX WARN: Code duplicated, block: B:126:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d2 A[Catch: all -> 0x00b4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00b4, blocks: (B:35:0x00a8, B:50:0x00d2), top: B:121:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x0109  */
    /* JADX WARN: Code duplicated, block: B:64:0x0133 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0134  */
    /* JADX WARN: Code duplicated, block: B:68:0x014d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x014e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0163  */
    /* JADX WARN: Code duplicated, block: B:78:0x016e A[Catch: all -> 0x0156, TRY_ENTER, TryCatch #3 {all -> 0x0156, blocks: (B:66:0x013a, B:62:0x012d, B:78:0x016e, B:82:0x0181), top: B:123:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x017e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0180  */
    /* JADX WARN: Code duplicated, block: B:84:0x0198 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0199  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a7 A[Catch: all -> 0x01f2, TRY_ENTER, TryCatch #1 {all -> 0x01f2, blocks: (B:76:0x016a, B:88:0x01a7, B:92:0x01be), top: B:119:0x016a }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x01dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.openminis.app.scheduled.ScheduledTask] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.openminis.app.scheduled.ScheduledTask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public final Object dispatch(MinisApp minisApp, ScheduledTask scheduledTask, String str, boolean z, long j, boolean z2, Continuation<? super HeadlessChatRunner.PromptResult> continuation) {
        C17101 c17101;
        Object objM13175constructorimpl;
        ?? r1;
        Throwable thM13178exceptionOrNullimpl;
        int i;
        List<PrefilledToolCall> listListOfNotNull;
        boolean z3;
        PrefilledToolCall prefilledToolCall;
        String toolName;
        String xml;
        ScheduledTargetMode targetMode;
        boolean z4;
        ScheduledTask scheduledTask2;
        Object objPrompt;
        ScheduledAgentRunner scheduledAgentRunner;
        String str2;
        MinisApp minisApp2;
        ?? r2;
        boolean z5;
        boolean z6;
        Object objRetry;
        ?? r3;
        HeadlessChatRunner.PromptResult promptResult;
        ScheduledTask scheduledTask3;
        if (continuation instanceof C17101) {
            c17101 = (C17101) continuation;
            if ((c17101.label & Integer.MIN_VALUE) != 0) {
                c17101.label -= Integer.MIN_VALUE;
            } else {
                c17101 = new C17101(continuation);
            }
        } else {
            c17101 = new C17101(continuation);
        }
        C17101 c17102 = c17101;
        Object objPrompt2 = c17102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = c17102.label;
        try {
            try {
                switch (r4) {
                    case 0:
                        ResultKt.throwOnFailure(objPrompt2);
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            ScheduledAgentRunner scheduledAgentRunner2 = this;
                            i = 0;
                            PrefilledToolCall prefillToolCall = scheduledTask.getPrefillToolCall();
                            if (prefillToolCall != null) {
                                try {
                                    if (!(prefillToolCall.validationError() == null)) {
                                        prefillToolCall = null;
                                    }
                                    listListOfNotNull = CollectionsKt.listOfNotNull(prefillToolCall);
                                    ScheduledTaskMarker.Companion companion2 = ScheduledTaskMarker.INSTANCE;
                                    if (z2) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    prefilledToolCall = (PrefilledToolCall) CollectionsKt.firstOrNull((List) listListOfNotNull);
                                    if (prefilledToolCall != null) {
                                        toolName = prefilledToolCall.getToolName();
                                    } else {
                                        toolName = null;
                                    }
                                    xml = ScheduledTaskMarker.Companion.forFire$default(companion2, scheduledTask, j, z3, toolName, null, 16, null).getXml();
                                    targetMode = scheduledTask.getTargetMode();
                                    if (!(targetMode instanceof ScheduledTargetMode.ChildOfCurrent)) {
                                        r2 = scheduledTask;
                                        try {
                                            if (!(targetMode instanceof ScheduledTargetMode.RerunMessage)) {
                                                HeadlessChatRunner headlessChatRunner = HeadlessChatRunner.INSTANCE;
                                                MinisApp minisApp3 = minisApp;
                                                String messageId = ((ScheduledTargetMode.RerunMessage) targetMode).getMessageId();
                                                if (z) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                c17102.L$0 = r2;
                                                c17102.label = 3;
                                                objRetry = headlessChatRunner.retry(minisApp3, str, messageId, z6, 600000L, c17102);
                                                if (objRetry == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                r3 = r2;
                                                ?? r26 = r3;
                                                promptResult = (HeadlessChatRunner.PromptResult) objRetry;
                                                r2 = r26;
                                                objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                                                r1 = r2;
                                            } else {
                                                HeadlessChatRunner headlessChatRunner2 = HeadlessChatRunner.INSTANCE;
                                                MinisApp minisApp4 = minisApp;
                                                List<InputAttachment> listEmptyList = CollectionsKt.emptyList();
                                                ThinkingLevel thinkingLevel = r2.getThinkingLevel();
                                                if (z) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                c17102.L$0 = r2;
                                                c17102.label = 4;
                                                try {
                                                    objPrompt2 = headlessChatRunner2.prompt(minisApp4, str, xml, listEmptyList, thinkingLevel, z5, 600000L, listListOfNotNull, c17102);
                                                    if (objPrompt2 == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    r4 = r2;
                                                    try {
                                                        ?? r27 = r4;
                                                        promptResult = (HeadlessChatRunner.PromptResult) objPrompt2;
                                                        r2 = r27;
                                                        objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                                                        r1 = r2;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        Result.Companion companion3 = Result.INSTANCE;
                                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                        r1 = r4;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    r4 = r2;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r4 = r2;
                                        }
                                        th = th2;
                                        r4 = r2;
                                        break;
                                    } else {
                                        try {
                                            HeadlessChatRunner headlessChatRunner3 = HeadlessChatRunner.INSTANCE;
                                            MinisApp minisApp5 = minisApp;
                                            List<InputAttachment> listEmptyList2 = CollectionsKt.emptyList();
                                            ThinkingLevel thinkingLevel2 = scheduledTask.getThinkingLevel();
                                            if (z) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            c17102.L$0 = minisApp;
                                            c17102.L$1 = scheduledTask;
                                            c17102.L$2 = str;
                                            c17102.L$3 = scheduledAgentRunner2;
                                            c17102.label = 1;
                                            scheduledTask2 = scheduledTask;
                                            objPrompt = headlessChatRunner3.prompt(minisApp5, str, xml, listEmptyList2, thinkingLevel2, z4, 3600000L, listListOfNotNull, c17102);
                                            if (objPrompt == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            scheduledAgentRunner = scheduledAgentRunner2;
                                            str2 = str;
                                            minisApp2 = minisApp;
                                            promptResult = (HeadlessChatRunner.PromptResult) objPrompt;
                                            c17102.L$0 = scheduledTask2;
                                            c17102.L$1 = promptResult;
                                            c17102.L$2 = r13;
                                            c17102.L$3 = 0;
                                            c17102.label = 2;
                                            if (scheduledAgentRunner.closeChildJob(minisApp2, str2, promptResult, c17102) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            scheduledTask3 = scheduledTask2;
                                            r2 = scheduledTask3;
                                            objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                                            r1 = r2;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            r4 = scheduledTask;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                            r1 = r4;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    r4 = scheduledTask;
                                }
                                Result.Companion companion5 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                r1 = r4;
                            } else {
                                prefillToolCall = null;
                                listListOfNotNull = CollectionsKt.listOfNotNull(prefillToolCall);
                                ScheduledTaskMarker.Companion companion6 = ScheduledTaskMarker.INSTANCE;
                                if (z2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                prefilledToolCall = (PrefilledToolCall) CollectionsKt.firstOrNull((List) listListOfNotNull);
                                if (prefilledToolCall != null) {
                                    toolName = prefilledToolCall.getToolName();
                                } else {
                                    toolName = null;
                                }
                                xml = ScheduledTaskMarker.Companion.forFire$default(companion6, scheduledTask, j, z3, toolName, null, 16, null).getXml();
                                targetMode = scheduledTask.getTargetMode();
                                if (!(targetMode instanceof ScheduledTargetMode.ChildOfCurrent)) {
                                    HeadlessChatRunner headlessChatRunner4 = HeadlessChatRunner.INSTANCE;
                                    MinisApp minisApp6 = minisApp;
                                    List<InputAttachment> listEmptyList3 = CollectionsKt.emptyList();
                                    ThinkingLevel thinkingLevel3 = scheduledTask.getThinkingLevel();
                                    if (z) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    c17102.L$0 = minisApp;
                                    c17102.L$1 = scheduledTask;
                                    c17102.L$2 = str;
                                    c17102.L$3 = scheduledAgentRunner2;
                                    c17102.label = 1;
                                    scheduledTask2 = scheduledTask;
                                    objPrompt = headlessChatRunner4.prompt(minisApp6, str, xml, listEmptyList3, thinkingLevel3, z4, 3600000L, listListOfNotNull, c17102);
                                    if (objPrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    scheduledAgentRunner = scheduledAgentRunner2;
                                    str2 = str;
                                    minisApp2 = minisApp;
                                    promptResult = (HeadlessChatRunner.PromptResult) objPrompt;
                                    c17102.L$0 = scheduledTask2;
                                    c17102.L$1 = promptResult;
                                    c17102.L$2 = r13;
                                    c17102.L$3 = 0;
                                    c17102.label = 2;
                                    if (scheduledAgentRunner.closeChildJob(minisApp2, str2, promptResult, c17102) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    scheduledTask3 = scheduledTask2;
                                    r2 = scheduledTask3;
                                    objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                                    r1 = r2;
                                } else {
                                    r2 = scheduledTask;
                                    if (!(targetMode instanceof ScheduledTargetMode.RerunMessage)) {
                                        HeadlessChatRunner headlessChatRunner5 = HeadlessChatRunner.INSTANCE;
                                        MinisApp minisApp7 = minisApp;
                                        List<InputAttachment> listEmptyList4 = CollectionsKt.emptyList();
                                        ThinkingLevel thinkingLevel4 = r2.getThinkingLevel();
                                        if (z) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        c17102.L$0 = r2;
                                        c17102.label = 4;
                                        objPrompt2 = headlessChatRunner5.prompt(minisApp7, str, xml, listEmptyList4, thinkingLevel4, z5, 600000L, listListOfNotNull, c17102);
                                        if (objPrompt2 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r4 = r2;
                                        ?? r28 = r4;
                                        promptResult = (HeadlessChatRunner.PromptResult) objPrompt2;
                                        r2 = r28;
                                        objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                                        r1 = r2;
                                    } else {
                                        HeadlessChatRunner headlessChatRunner6 = HeadlessChatRunner.INSTANCE;
                                        MinisApp minisApp8 = minisApp;
                                        String messageId2 = ((ScheduledTargetMode.RerunMessage) targetMode).getMessageId();
                                        if (z) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        c17102.L$0 = r2;
                                        c17102.label = 3;
                                        objRetry = headlessChatRunner6.retry(minisApp8, str, messageId2, z6, 600000L, c17102);
                                        if (objRetry == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r3 = r2;
                                        ?? r29 = r3;
                                        promptResult = (HeadlessChatRunner.PromptResult) objRetry;
                                        r2 = r29;
                                        objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                                        r1 = r2;
                                    }
                                    th = th2;
                                    r4 = r2;
                                }
                                Result.Companion companion7 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                r1 = r4;
                            }
                            break;
                        } catch (Throwable th6) {
                            th = th6;
                            r4 = scheduledTask;
                        }
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (thM13178exceptionOrNullimpl == null) {
                            return objM13175constructorimpl;
                        }
                        AppLogger.INSTANCE.error(TAG, "task " + r1.getId() + " dispatch failed: " + thM13178exceptionOrNullimpl.getMessage());
                        return new HeadlessChatRunner.PromptResult("Error", "Error: " + thM13178exceptionOrNullimpl.getMessage(), false, 0, null, 24, null);
                    case 1:
                        scheduledAgentRunner = (ScheduledAgentRunner) c17102.L$3;
                        str2 = (String) c17102.L$2;
                        ScheduledTask scheduledTask4 = (ScheduledTask) c17102.L$1;
                        minisApp2 = (MinisApp) c17102.L$0;
                        try {
                            ResultKt.throwOnFailure(objPrompt2);
                            i = 0;
                            scheduledTask2 = scheduledTask4;
                            objPrompt = objPrompt2;
                            promptResult = (HeadlessChatRunner.PromptResult) objPrompt;
                            c17102.L$0 = scheduledTask2;
                            c17102.L$1 = promptResult;
                            c17102.L$2 = r13;
                            c17102.L$3 = 0;
                            c17102.label = 2;
                            if (scheduledAgentRunner.closeChildJob(minisApp2, str2, promptResult, c17102) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            scheduledTask3 = scheduledTask2;
                            r2 = scheduledTask3;
                            objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                            r1 = r2;
                            thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (thM13178exceptionOrNullimpl == null) {
                                return objM13175constructorimpl;
                            }
                            AppLogger.INSTANCE.error(TAG, "task " + r1.getId() + " dispatch failed: " + thM13178exceptionOrNullimpl.getMessage());
                            return new HeadlessChatRunner.PromptResult("Error", "Error: " + thM13178exceptionOrNullimpl.getMessage(), false, 0, null, 24, null);
                        } catch (Throwable th7) {
                            th = th7;
                            r4 = scheduledTask4;
                            Result.Companion companion8 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            r1 = r4;
                        }
                        break;
                    case 2:
                        promptResult = (HeadlessChatRunner.PromptResult) c17102.L$1;
                        scheduledTask3 = (ScheduledTask) c17102.L$0;
                        try {
                            ResultKt.throwOnFailure(objPrompt2);
                            r2 = scheduledTask3;
                            objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                            r1 = r2;
                            break;
                        } catch (Throwable th8) {
                            th = th8;
                            r4 = scheduledTask3;
                            Result.Companion companion9 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            r1 = r4;
                        }
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (thM13178exceptionOrNullimpl == null) {
                            return objM13175constructorimpl;
                        }
                        AppLogger.INSTANCE.error(TAG, "task " + r1.getId() + " dispatch failed: " + thM13178exceptionOrNullimpl.getMessage());
                        return new HeadlessChatRunner.PromptResult("Error", "Error: " + thM13178exceptionOrNullimpl.getMessage(), false, 0, null, 24, null);
                    case 3:
                        ScheduledTask scheduledTask5 = (ScheduledTask) c17102.L$0;
                        ResultKt.throwOnFailure(objPrompt2);
                        objRetry = objPrompt2;
                        r3 = scheduledTask5;
                        ?? r210 = r3;
                        promptResult = (HeadlessChatRunner.PromptResult) objRetry;
                        r2 = r210;
                        objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                        r1 = r2;
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (thM13178exceptionOrNullimpl == null) {
                            return objM13175constructorimpl;
                        }
                        AppLogger.INSTANCE.error(TAG, "task " + r1.getId() + " dispatch failed: " + thM13178exceptionOrNullimpl.getMessage());
                        return new HeadlessChatRunner.PromptResult("Error", "Error: " + thM13178exceptionOrNullimpl.getMessage(), false, 0, null, 24, null);
                    case 4:
                        ScheduledTask scheduledTask6 = (ScheduledTask) c17102.L$0;
                        ResultKt.throwOnFailure(objPrompt2);
                        r4 = scheduledTask6;
                        ?? r211 = r4;
                        promptResult = (HeadlessChatRunner.PromptResult) objPrompt2;
                        r2 = r211;
                        objM13175constructorimpl = Result.m13175constructorimpl(promptResult);
                        r1 = r2;
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (thM13178exceptionOrNullimpl == null) {
                            return objM13175constructorimpl;
                        }
                        AppLogger.INSTANCE.error(TAG, "task " + r1.getId() + " dispatch failed: " + thM13178exceptionOrNullimpl.getMessage());
                        return new HeadlessChatRunner.PromptResult("Error", "Error: " + thM13178exceptionOrNullimpl.getMessage(), false, 0, null, 24, null);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th9) {
                th = th9;
                r4 = continuation;
            }
        } catch (Throwable th10) {
            th = th10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:104:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:131:0x0377 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x0378  */
    /* JADX WARN: Code duplicated, block: B:134:0x037b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x037d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0399  */
    /* JADX WARN: Code duplicated, block: B:137:0x039b  */
    /* JADX WARN: Code duplicated, block: B:140:0x039f  */
    /* JADX WARN: Code duplicated, block: B:142:0x03bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:32:0x011d  */
    /* JADX WARN: Code duplicated, block: B:33:0x014f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x028a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0290 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0293  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a1  */
    public final Object resolveSessionId(MinisApp app, ScheduledTask scheduledTask, Continuation<? super String> continuation) {
        C17121 c17121;
        ScheduledTask task;
        ScheduledTargetMode mode;
        ScheduledModelSource.Resolved healed;
        String modelBinding;
        Object objCreateSession;
        String seedModelId;
        String explicitBinding;
        MinisApp app2;
        String defaultGroupId;
        String it;
        ModelGroup g;
        ModelEntry modelEntry;
        String id;
        LLMModel model;
        LLMModel baseModel;
        Object element$iv;
        ModelEntry modelEntry2;
        LLMModel model2;
        ModelEntry it2;
        String raw;
        Object session;
        Object session2;
        ChatSessionEntity session3;
        ChatDao dao;
        String id2;
        ChatSessionEntity session4;
        String str;
        String bindingToWrite;
        ChatRepository chatRepository;
        String id3;
        if (continuation instanceof C17121) {
            c17121 = (C17121) continuation;
            if ((c17121.label & Integer.MIN_VALUE) != 0) {
                c17121.label -= Integer.MIN_VALUE;
            } else {
                c17121 = new C17121(continuation);
            }
        } else {
            c17121 = new C17121(continuation);
        }
        Object $result = c17121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17121.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                task = scheduledTask;
                mode = task.getTargetMode();
                if (mode instanceof ScheduledTargetMode.AppendToSession) {
                    ChatRepository chatRepository2 = app.getChatRepository();
                    String sessionId = ((ScheduledTargetMode.AppendToSession) mode).getSessionId();
                    c17121.L$0 = task;
                    c17121.L$1 = mode;
                    c17121.label = 1;
                    session2 = chatRepository2.getSession(sessionId, c17121);
                    if (session2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (session2 == null) {
                        return ((ScheduledTargetMode.AppendToSession) mode).getSessionId();
                    }
                    AppLogger.INSTANCE.warning(TAG, "task " + task.getId() + ": follow-up session " + ((ScheduledTargetMode.AppendToSession) mode).getSessionId() + " gone — abort");
                    return null;
                }
                if (mode instanceof ScheduledTargetMode.RerunMessage) {
                    ChatRepository chatRepository3 = app.getChatRepository();
                    String sessionId2 = ((ScheduledTargetMode.RerunMessage) mode).getSessionId();
                    c17121.L$0 = task;
                    c17121.L$1 = mode;
                    c17121.label = 2;
                    session = chatRepository3.getSession(sessionId2, c17121);
                    if (session == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (session == null) {
                        return ((ScheduledTargetMode.RerunMessage) mode).getSessionId();
                    }
                    AppLogger.INSTANCE.warning(TAG, "task " + task.getId() + ": re-run session " + ((ScheduledTargetMode.RerunMessage) mode).getSessionId() + " gone — abort");
                    return null;
                }
                if (mode instanceof ScheduledTargetMode.ChildOfCurrent) {
                    String sessionId3 = ((ScheduledTargetMode.ChildOfCurrent) mode).getSessionId();
                    c17121.label = 3;
                    Object objResolveChildOfCurrent = resolveChildOfCurrent(app, task, sessionId3, c17121);
                    return objResolveChildOfCurrent == coroutine_suspended ? coroutine_suspended : objResolveChildOfCurrent;
                }
                if (!Intrinsics.areEqual(mode, ScheduledTargetMode.NewSession.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (task.getModelBinding() != null || (raw = task.getModelId()) == null) {
                    healed = null;
                } else {
                    ProviderConfig cfg = app.getProviderRepository().getConfig().getValue();
                    healed = ScheduledModelSource.INSTANCE.healLegacy(raw, ScheduledModelSource.INSTANCE.entryRefs(cfg.getModelEntries(), app.getProviderRepository().allVisibleEntries()), ScheduledModelSource.INSTANCE.groupRefs(cfg.getModelGroups()));
                }
                if (healed != null) {
                    AppLogger.INSTANCE.info(TAG, "task " + task.getId() + ": legacy --model '" + task.getModelId() + "' read as " + healed.getDisplay());
                }
                if (healed == null || (modelBinding = healed.getBindingJson()) == null) {
                    modelBinding = task.getModelBinding();
                }
                String explicitBinding2 = modelBinding;
                String seedModelId2 = healed != null ? healed.getModelId() : task.getModelId();
                String defaultGroupId2 = (explicitBinding2 == null && seedModelId2 == null) ? app.getProviderRepository().getDefaultPrimaryGroupId() : null;
                if (seedModelId2 == null) {
                    ScheduledAgentRunner $this$resolveSessionId_u24lambda_u2415 = this;
                    if (explicitBinding2 == null || (it = $this$resolveSessionId_u24lambda_u2415.parseGroupIdFromBinding(explicitBinding2)) == null) {
                        it = defaultGroupId2;
                    }
                    String entryIdForSeed = explicitBinding2 != null ? $this$resolveSessionId_u24lambda_u2415.parseEntryIdFromBinding(explicitBinding2) : null;
                    if (entryIdForSeed != null) {
                        Iterable $this$firstOrNull$iv = app.getProviderRepository().getConfig().getValue().getModelEntries();
                        Iterator it3 = $this$firstOrNull$iv.iterator();
                        do {
                            if (it3.hasNext()) {
                                element$iv = it3.next();
                                it2 = (ModelEntry) element$iv;
                            } else {
                                element$iv = null;
                            }
                            modelEntry2 = (ModelEntry) element$iv;
                            if (modelEntry2 != null || (model2 = modelEntry2.getModel()) == null) {
                                seedModelId2 = null;
                            } else {
                                seedModelId2 = model2.getId();
                            }
                            if (seedModelId2 == null) {
                                if (it != null) {
                                    String gid = it;
                                    g = app.getProviderRepository().group(gid);
                                    if (g != null) {
                                        modelEntry = (ModelEntry) CollectionsKt.firstOrNull((List) app.getProviderRepository().availableMemberEntries(g));
                                        if (modelEntry != null || (model = modelEntry.getModel()) == null) {
                                            id = null;
                                        } else {
                                            id = model.getId();
                                        }
                                        seedModelId2 = id;
                                    } else {
                                        seedModelId2 = null;
                                    }
                                } else {
                                    seedModelId2 = null;
                                }
                            }
                        } while (!Intrinsics.areEqual(it2.getId(), entryIdForSeed));
                        modelEntry2 = (ModelEntry) element$iv;
                        if (modelEntry2 != null) {
                            seedModelId2 = null;
                        } else {
                            seedModelId2 = null;
                        }
                        if (seedModelId2 == null) {
                            if (it != null) {
                                String gid2 = it;
                                g = app.getProviderRepository().group(gid2);
                                if (g != null) {
                                    modelEntry = (ModelEntry) CollectionsKt.firstOrNull((List) app.getProviderRepository().availableMemberEntries(g));
                                    if (modelEntry != null) {
                                        id = null;
                                    } else {
                                        id = null;
                                    }
                                    seedModelId2 = id;
                                } else {
                                    seedModelId2 = null;
                                }
                            } else {
                                seedModelId2 = null;
                            }
                        }
                    } else if (it != null) {
                        String gid3 = it;
                        g = app.getProviderRepository().group(gid3);
                        if (g != null) {
                            modelEntry = (ModelEntry) CollectionsKt.firstOrNull((List) app.getProviderRepository().availableMemberEntries(g));
                            if (modelEntry != null) {
                                id = null;
                            } else {
                                id = null;
                            }
                            seedModelId2 = id;
                        } else {
                            seedModelId2 = null;
                        }
                    } else {
                        seedModelId2 = null;
                    }
                    if (seedModelId2 == null) {
                        ModelEntry modelEntry3 = (ModelEntry) CollectionsKt.firstOrNull((List) app.getProviderRepository().allVisibleEntries());
                        seedModelId2 = (modelEntry3 == null || (baseModel = modelEntry3.getBaseModel()) == null) ? null : baseModel.getId();
                        if (seedModelId2 == null) {
                            AppLogger.INSTANCE.warning(TAG, "task " + task.getId() + ": no provider — abort");
                            return null;
                        }
                    }
                }
                String label = task.getLabel();
                if (StringsKt.isBlank(label)) {
                    label = "Scheduled task";
                }
                String str2 = label;
                boolean memoryOn = MemoryGlobalPrefs.INSTANCE.isGlobalEnabled(app);
                ChatRepository chatRepository4 = app.getChatRepository();
                boolean z = memoryOn;
                c17121.L$0 = app;
                c17121.L$1 = explicitBinding2;
                c17121.L$2 = defaultGroupId2;
                c17121.L$3 = seedModelId2;
                c17121.label = 4;
                objCreateSession = chatRepository4.createSession(seedModelId2, (26 & 2) != 0 ? null : str2, (26 & 4) != 0 ? true : z, (26 & 8) != 0 ? null : null, (26 & 16) != 0 ? null : null, c17121);
                if (objCreateSession == coroutine_suspended) {
                    return coroutine_suspended;
                }
                seedModelId = seedModelId2;
                explicitBinding = explicitBinding2;
                app2 = app;
                defaultGroupId = defaultGroupId2;
                session3 = (ChatSessionEntity) objCreateSession;
                dao = app2.getChatRepository().getDao();
                id2 = session3.getId();
                c17121.L$0 = app2;
                c17121.L$1 = explicitBinding;
                c17121.L$2 = defaultGroupId;
                c17121.L$3 = seedModelId;
                c17121.L$4 = session3;
                c17121.label = 5;
                if (dao.updateSource(id2, "scheduled", c17121) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                session4 = session3;
                if (explicitBinding != null) {
                    str = explicitBinding;
                } else if (defaultGroupId != null) {
                    String it4 = defaultGroupId;
                    str = "{\"type\":\"group\",\"groupId\":\"" + it4 + "\"}";
                } else {
                    str = null;
                }
                bindingToWrite = str;
                if (bindingToWrite != null) {
                    chatRepository = app2.getChatRepository();
                    id3 = session4.getId();
                    c17121.L$0 = session4;
                    c17121.L$1 = null;
                    c17121.L$2 = null;
                    c17121.L$3 = null;
                    c17121.L$4 = null;
                    c17121.label = 6;
                    if (chatRepository.updateSessionBinding(id3, bindingToWrite, seedModelId, c17121) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return session4.getId();
            case 1:
                ScheduledTargetMode mode2 = (ScheduledTargetMode) c17121.L$1;
                task = (ScheduledTask) c17121.L$0;
                ResultKt.throwOnFailure($result);
                mode = mode2;
                session2 = $result;
                if (session2 == null) {
                    return ((ScheduledTargetMode.AppendToSession) mode).getSessionId();
                }
                AppLogger.INSTANCE.warning(TAG, "task " + task.getId() + ": follow-up session " + ((ScheduledTargetMode.AppendToSession) mode).getSessionId() + " gone — abort");
                return null;
            case 2:
                ScheduledTargetMode mode3 = (ScheduledTargetMode) c17121.L$1;
                task = (ScheduledTask) c17121.L$0;
                ResultKt.throwOnFailure($result);
                mode = mode3;
                session = $result;
                if (session == null) {
                    return ((ScheduledTargetMode.RerunMessage) mode).getSessionId();
                }
                AppLogger.INSTANCE.warning(TAG, "task " + task.getId() + ": re-run session " + ((ScheduledTargetMode.RerunMessage) mode).getSessionId() + " gone — abort");
                return null;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            case 4:
                String seedModelId3 = (String) c17121.L$3;
                String defaultGroupId3 = (String) c17121.L$2;
                String explicitBinding3 = (String) c17121.L$1;
                MinisApp app3 = (MinisApp) c17121.L$0;
                ResultKt.throwOnFailure($result);
                app2 = app3;
                objCreateSession = $result;
                explicitBinding = explicitBinding3;
                defaultGroupId = defaultGroupId3;
                seedModelId = seedModelId3;
                session3 = (ChatSessionEntity) objCreateSession;
                dao = app2.getChatRepository().getDao();
                id2 = session3.getId();
                c17121.L$0 = app2;
                c17121.L$1 = explicitBinding;
                c17121.L$2 = defaultGroupId;
                c17121.L$3 = seedModelId;
                c17121.L$4 = session3;
                c17121.label = 5;
                if (dao.updateSource(id2, "scheduled", c17121) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                session4 = session3;
                if (explicitBinding != null) {
                    str = explicitBinding;
                } else if (defaultGroupId != null) {
                    String it5 = defaultGroupId;
                    str = "{\"type\":\"group\",\"groupId\":\"" + it5 + "\"}";
                } else {
                    str = null;
                }
                bindingToWrite = str;
                if (bindingToWrite != null) {
                    chatRepository = app2.getChatRepository();
                    id3 = session4.getId();
                    c17121.L$0 = session4;
                    c17121.L$1 = null;
                    c17121.L$2 = null;
                    c17121.L$3 = null;
                    c17121.L$4 = null;
                    c17121.label = 6;
                    if (chatRepository.updateSessionBinding(id3, bindingToWrite, seedModelId, c17121) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return session4.getId();
            case 5:
                session4 = (ChatSessionEntity) c17121.L$4;
                seedModelId = (String) c17121.L$3;
                defaultGroupId = (String) c17121.L$2;
                explicitBinding = (String) c17121.L$1;
                app2 = (MinisApp) c17121.L$0;
                ResultKt.throwOnFailure($result);
                if (explicitBinding != null) {
                    str = explicitBinding;
                } else if (defaultGroupId != null) {
                    String it6 = defaultGroupId;
                    str = "{\"type\":\"group\",\"groupId\":\"" + it6 + "\"}";
                } else {
                    str = null;
                }
                bindingToWrite = str;
                if (bindingToWrite != null) {
                    chatRepository = app2.getChatRepository();
                    id3 = session4.getId();
                    c17121.L$0 = session4;
                    c17121.L$1 = null;
                    c17121.L$2 = null;
                    c17121.L$3 = null;
                    c17121.L$4 = null;
                    c17121.label = 6;
                    if (chatRepository.updateSessionBinding(id3, bindingToWrite, seedModelId, c17121) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return session4.getId();
            case 6:
                session4 = (ChatSessionEntity) c17121.L$0;
                ResultKt.throwOnFailure($result);
                return session4.getId();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x011a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0145  */
    /* JADX WARN: Code duplicated, block: B:31:0x015e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0183  */
    /* JADX WARN: Code duplicated, block: B:35:0x0190  */
    /* JADX WARN: Code duplicated, block: B:38:0x01db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0208 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0209  */
    /* JADX WARN: Code duplicated, block: B:46:0x0215  */
    /* JADX WARN: Code duplicated, block: B:48:0x0239 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x023a  */
    /* JADX WARN: Code duplicated, block: B:51:0x023f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0250  */
    /* JADX WARN: Code duplicated, block: B:57:0x02c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object resolveChildOfCurrent(MinisApp app, ScheduledTask task, String parentSid, Continuation<? super String> continuation) {
        C17111 c17111;
        ScheduledAgentRunner scheduledAgentRunner;
        Object session;
        ScheduledTask task2;
        MinisApp app2;
        String parentSid2;
        ChatSessionEntity parentRow;
        HelperModelResolution helperModelResolutionResolve;
        String label;
        String title;
        HelperModelResolution resolution;
        MinisApp app3;
        ScheduledTask task3;
        Object objCreateSession;
        String parentSid3;
        ScheduledTask task4;
        String title2;
        MinisApp app4;
        ChatSessionEntity child;
        ChatDao dao;
        String id;
        ScheduledTask task5;
        MinisApp app5;
        HelperModelResolution resolution2;
        String parentSid4;
        String title3;
        ChatSessionEntity child2;
        String it;
        ChatRepository chatRepository;
        String id2;
        String seedModelId;
        ChatSessionEntity child3;
        String label2;
        AgentJob job;
        MainCoroutineDispatcher main;
        AnonymousClass3 anonymousClass3;
        HelperModelResolution resolution3;
        String parentSid5;
        ScheduledTask task6;
        if (continuation instanceof C17111) {
            c17111 = (C17111) continuation;
            if ((c17111.label & Integer.MIN_VALUE) != 0) {
                c17111.label -= Integer.MIN_VALUE;
            } else {
                c17111 = new C17111(continuation);
            }
        } else {
            c17111 = new C17111(continuation);
        }
        Object $result = c17111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17111.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                scheduledAgentRunner = this;
                if (!AgentToolSwitch.AGENTS.isEnabled(app)) {
                    AppLogger.INSTANCE.warning(TAG, "task " + task.getId() + ": agents are turned off in settings — abort child-of-current");
                    return null;
                }
                ChatRepository chatRepository2 = app.getChatRepository();
                c17111.L$0 = scheduledAgentRunner;
                c17111.L$1 = app;
                c17111.L$2 = task;
                c17111.L$3 = parentSid;
                c17111.label = 1;
                session = chatRepository2.getSession(parentSid, c17111);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                task2 = task;
                app2 = app;
                parentSid2 = parentSid;
                parentRow = (ChatSessionEntity) session;
                if (parentRow == null) {
                    AppLogger.INSTANCE.warning(TAG, "task " + task2.getId() + ": parent session " + parentSid2 + " gone — abort");
                    return null;
                }
                helperModelResolutionResolve = ModelTierResolver.INSTANCE.resolve(HelperModelTier.PRIMARY, app2.getProviderRepository(), parentRow.getModelBinding(), parentRow.getModelId(), null);
                if (helperModelResolutionResolve == null) {
                    AppLogger.INSTANCE.warning(TAG, "task " + task2.getId() + ": parent has no model — abort");
                    return null;
                }
                label = task2.getLabel();
                if (StringsKt.isBlank(label)) {
                    label = StringsKt.take(task2.getPrompt(), 40);
                }
                title = label;
                ChatRepository chatRepository3 = app2.getChatRepository();
                String seedModelId2 = helperModelResolutionResolve.getSeedModelId();
                String strChildSessionTitle$default = HelperRunner.childSessionTitle$default(HelperRunner.INSTANCE, app2, title, null, 4, null);
                c17111.L$0 = app2;
                c17111.L$1 = task2;
                c17111.L$2 = parentSid2;
                c17111.L$3 = helperModelResolutionResolve;
                c17111.L$4 = title;
                c17111.label = 2;
                resolution = helperModelResolutionResolve;
                app3 = app2;
                task3 = task2;
                objCreateSession = chatRepository3.createSession(seedModelId2, strChildSessionTitle$default, false, parentSid2, null, c17111);
                if (objCreateSession == coroutine_suspended) {
                    return coroutine_suspended;
                }
                parentSid3 = parentSid2;
                task4 = task3;
                title2 = title;
                app4 = app3;
                child = (ChatSessionEntity) objCreateSession;
                dao = app4.getChatRepository().getDao();
                id = child.getId();
                c17111.L$0 = app4;
                c17111.L$1 = task4;
                c17111.L$2 = parentSid3;
                c17111.L$3 = resolution;
                c17111.L$4 = title2;
                c17111.L$5 = child;
                c17111.label = 3;
                if (dao.updateSource(id, "scheduled", c17111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                task5 = task4;
                app5 = app4;
                resolution2 = resolution;
                parentSid4 = parentSid3;
                title3 = title2;
                child2 = child;
                it = resolution2.getBindingJson();
                if (it != null) {
                    chatRepository = app5.getChatRepository();
                    id2 = child2.getId();
                    seedModelId = resolution2.getSeedModelId();
                    c17111.L$0 = app5;
                    c17111.L$1 = task5;
                    c17111.L$2 = parentSid4;
                    c17111.L$3 = resolution2;
                    c17111.L$4 = title3;
                    c17111.L$5 = child2;
                    child3 = child2;
                    c17111.label = 4;
                    if (chatRepository.updateSessionBinding(id2, it, seedModelId, c17111) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    child2 = child3;
                }
                AgentJobRegistry registry = AgentJobRegistry.INSTANCE;
                label2 = task5.getLabel();
                if (StringsKt.isBlank(label2)) {
                    label2 = null;
                }
                job = registry.register(title3, (770 & 2) != 0 ? null : label2, AgentJobOrigin.SCHEDULED, AgentJobTrigger.Immediate.INSTANCE, new AgentJobTarget.ChildOfCurrent(parentSid4, null), task5.getPrompt(), (770 & 64) != 0 ? null : new AgentJobThen.FollowUpParent(null), (770 & 128) != 0 ? null : null, (770 & 256) != 0 ? null : null, (770 & 512) != 0 ? false : false);
                registry.setTierUsed(job.getId(), resolution2.getTierUsed().getWire());
                main = Dispatchers.getMain();
                anonymousClass3 = new AnonymousClass3(app5, parentSid4, child2, job, title3, resolution2, registry, null);
                c17111.L$0 = task5;
                c17111.L$1 = parentSid4;
                c17111.L$2 = resolution2;
                c17111.L$3 = child2;
                c17111.L$4 = job;
                c17111.L$5 = null;
                c17111.label = 5;
                if (BuildersKt.withContext(main, anonymousClass3, c17111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                resolution3 = resolution2;
                parentSid5 = parentSid4;
                task6 = task5;
                AppLogger.INSTANCE.info(TAG, "task " + task6.getId() + ": child " + StringsKt.take(child2.getId(), 8) + " of " + StringsKt.take(parentSid5, 8) + " job=" + StringsKt.take(job.getId(), 8) + " tier=" + resolution3.getTierUsed().getWire());
                return child2.getId();
            case 1:
                String parentSid6 = (String) c17111.L$3;
                ScheduledTask task7 = (ScheduledTask) c17111.L$2;
                MinisApp app6 = (MinisApp) c17111.L$1;
                scheduledAgentRunner = (ScheduledAgentRunner) c17111.L$0;
                ResultKt.throwOnFailure($result);
                parentSid2 = parentSid6;
                task2 = task7;
                app2 = app6;
                session = $result;
                parentRow = (ChatSessionEntity) session;
                if (parentRow == null) {
                    AppLogger.INSTANCE.warning(TAG, "task " + task2.getId() + ": parent session " + parentSid2 + " gone — abort");
                    return null;
                }
                helperModelResolutionResolve = ModelTierResolver.INSTANCE.resolve(HelperModelTier.PRIMARY, app2.getProviderRepository(), parentRow.getModelBinding(), parentRow.getModelId(), null);
                if (helperModelResolutionResolve == null) {
                    AppLogger.INSTANCE.warning(TAG, "task " + task2.getId() + ": parent has no model — abort");
                    return null;
                }
                label = task2.getLabel();
                if (StringsKt.isBlank(label)) {
                    label = StringsKt.take(task2.getPrompt(), 40);
                }
                title = label;
                ChatRepository chatRepository4 = app2.getChatRepository();
                String seedModelId3 = helperModelResolutionResolve.getSeedModelId();
                String strChildSessionTitle$default2 = HelperRunner.childSessionTitle$default(HelperRunner.INSTANCE, app2, title, null, 4, null);
                c17111.L$0 = app2;
                c17111.L$1 = task2;
                c17111.L$2 = parentSid2;
                c17111.L$3 = helperModelResolutionResolve;
                c17111.L$4 = title;
                c17111.label = 2;
                resolution = helperModelResolutionResolve;
                app3 = app2;
                task3 = task2;
                objCreateSession = chatRepository4.createSession(seedModelId3, strChildSessionTitle$default2, false, parentSid2, null, c17111);
                if (objCreateSession == coroutine_suspended) {
                    return coroutine_suspended;
                }
                parentSid3 = parentSid2;
                task4 = task3;
                title2 = title;
                app4 = app3;
                child = (ChatSessionEntity) objCreateSession;
                dao = app4.getChatRepository().getDao();
                id = child.getId();
                c17111.L$0 = app4;
                c17111.L$1 = task4;
                c17111.L$2 = parentSid3;
                c17111.L$3 = resolution;
                c17111.L$4 = title2;
                c17111.L$5 = child;
                c17111.label = 3;
                if (dao.updateSource(id, "scheduled", c17111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                task5 = task4;
                app5 = app4;
                resolution2 = resolution;
                parentSid4 = parentSid3;
                title3 = title2;
                child2 = child;
                it = resolution2.getBindingJson();
                if (it != null) {
                    chatRepository = app5.getChatRepository();
                    id2 = child2.getId();
                    seedModelId = resolution2.getSeedModelId();
                    c17111.L$0 = app5;
                    c17111.L$1 = task5;
                    c17111.L$2 = parentSid4;
                    c17111.L$3 = resolution2;
                    c17111.L$4 = title3;
                    c17111.L$5 = child2;
                    child3 = child2;
                    c17111.label = 4;
                    if (chatRepository.updateSessionBinding(id2, it, seedModelId, c17111) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    child2 = child3;
                }
                AgentJobRegistry registry2 = AgentJobRegistry.INSTANCE;
                label2 = task5.getLabel();
                if (StringsKt.isBlank(label2)) {
                    label2 = null;
                }
                job = registry2.register(title3, (770 & 2) != 0 ? null : label2, AgentJobOrigin.SCHEDULED, AgentJobTrigger.Immediate.INSTANCE, new AgentJobTarget.ChildOfCurrent(parentSid4, null), task5.getPrompt(), (770 & 64) != 0 ? null : new AgentJobThen.FollowUpParent(null), (770 & 128) != 0 ? null : null, (770 & 256) != 0 ? null : null, (770 & 512) != 0 ? false : false);
                registry2.setTierUsed(job.getId(), resolution2.getTierUsed().getWire());
                main = Dispatchers.getMain();
                anonymousClass3 = new AnonymousClass3(app5, parentSid4, child2, job, title3, resolution2, registry2, null);
                c17111.L$0 = task5;
                c17111.L$1 = parentSid4;
                c17111.L$2 = resolution2;
                c17111.L$3 = child2;
                c17111.L$4 = job;
                c17111.L$5 = null;
                c17111.label = 5;
                if (BuildersKt.withContext(main, anonymousClass3, c17111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                resolution3 = resolution2;
                parentSid5 = parentSid4;
                task6 = task5;
                AppLogger.INSTANCE.info(TAG, "task " + task6.getId() + ": child " + StringsKt.take(child2.getId(), 8) + " of " + StringsKt.take(parentSid5, 8) + " job=" + StringsKt.take(job.getId(), 8) + " tier=" + resolution3.getTierUsed().getWire());
                return child2.getId();
            case 2:
                String title4 = (String) c17111.L$4;
                HelperModelResolution resolution4 = (HelperModelResolution) c17111.L$3;
                parentSid3 = (String) c17111.L$2;
                task4 = (ScheduledTask) c17111.L$1;
                app4 = (MinisApp) c17111.L$0;
                ResultKt.throwOnFailure($result);
                resolution = resolution4;
                title2 = title4;
                objCreateSession = $result;
                child = (ChatSessionEntity) objCreateSession;
                dao = app4.getChatRepository().getDao();
                id = child.getId();
                c17111.L$0 = app4;
                c17111.L$1 = task4;
                c17111.L$2 = parentSid3;
                c17111.L$3 = resolution;
                c17111.L$4 = title2;
                c17111.L$5 = child;
                c17111.label = 3;
                if (dao.updateSource(id, "scheduled", c17111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                task5 = task4;
                app5 = app4;
                resolution2 = resolution;
                parentSid4 = parentSid3;
                title3 = title2;
                child2 = child;
                it = resolution2.getBindingJson();
                if (it != null) {
                    chatRepository = app5.getChatRepository();
                    id2 = child2.getId();
                    seedModelId = resolution2.getSeedModelId();
                    c17111.L$0 = app5;
                    c17111.L$1 = task5;
                    c17111.L$2 = parentSid4;
                    c17111.L$3 = resolution2;
                    c17111.L$4 = title3;
                    c17111.L$5 = child2;
                    child3 = child2;
                    c17111.label = 4;
                    if (chatRepository.updateSessionBinding(id2, it, seedModelId, c17111) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    child2 = child3;
                }
                AgentJobRegistry registry3 = AgentJobRegistry.INSTANCE;
                label2 = task5.getLabel();
                if (StringsKt.isBlank(label2)) {
                    label2 = null;
                }
                job = registry3.register(title3, (770 & 2) != 0 ? null : label2, AgentJobOrigin.SCHEDULED, AgentJobTrigger.Immediate.INSTANCE, new AgentJobTarget.ChildOfCurrent(parentSid4, null), task5.getPrompt(), (770 & 64) != 0 ? null : new AgentJobThen.FollowUpParent(null), (770 & 128) != 0 ? null : null, (770 & 256) != 0 ? null : null, (770 & 512) != 0 ? false : false);
                registry3.setTierUsed(job.getId(), resolution2.getTierUsed().getWire());
                main = Dispatchers.getMain();
                anonymousClass3 = new AnonymousClass3(app5, parentSid4, child2, job, title3, resolution2, registry3, null);
                c17111.L$0 = task5;
                c17111.L$1 = parentSid4;
                c17111.L$2 = resolution2;
                c17111.L$3 = child2;
                c17111.L$4 = job;
                c17111.L$5 = null;
                c17111.label = 5;
                if (BuildersKt.withContext(main, anonymousClass3, c17111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                resolution3 = resolution2;
                parentSid5 = parentSid4;
                task6 = task5;
                AppLogger.INSTANCE.info(TAG, "task " + task6.getId() + ": child " + StringsKt.take(child2.getId(), 8) + " of " + StringsKt.take(parentSid5, 8) + " job=" + StringsKt.take(job.getId(), 8) + " tier=" + resolution3.getTierUsed().getWire());
                return child2.getId();
            case 3:
                ChatSessionEntity child4 = (ChatSessionEntity) c17111.L$5;
                String title5 = (String) c17111.L$4;
                HelperModelResolution resolution5 = (HelperModelResolution) c17111.L$3;
                String parentSid7 = (String) c17111.L$2;
                ScheduledTask task8 = (ScheduledTask) c17111.L$1;
                MinisApp app7 = (MinisApp) c17111.L$0;
                ResultKt.throwOnFailure($result);
                app5 = app7;
                task5 = task8;
                parentSid4 = parentSid7;
                resolution2 = resolution5;
                title3 = title5;
                child2 = child4;
                it = resolution2.getBindingJson();
                if (it != null) {
                    chatRepository = app5.getChatRepository();
                    id2 = child2.getId();
                    seedModelId = resolution2.getSeedModelId();
                    c17111.L$0 = app5;
                    c17111.L$1 = task5;
                    c17111.L$2 = parentSid4;
                    c17111.L$3 = resolution2;
                    c17111.L$4 = title3;
                    c17111.L$5 = child2;
                    child3 = child2;
                    c17111.label = 4;
                    if (chatRepository.updateSessionBinding(id2, it, seedModelId, c17111) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    child2 = child3;
                }
                AgentJobRegistry registry4 = AgentJobRegistry.INSTANCE;
                label2 = task5.getLabel();
                if (StringsKt.isBlank(label2)) {
                    label2 = null;
                }
                job = registry4.register(title3, (770 & 2) != 0 ? null : label2, AgentJobOrigin.SCHEDULED, AgentJobTrigger.Immediate.INSTANCE, new AgentJobTarget.ChildOfCurrent(parentSid4, null), task5.getPrompt(), (770 & 64) != 0 ? null : new AgentJobThen.FollowUpParent(null), (770 & 128) != 0 ? null : null, (770 & 256) != 0 ? null : null, (770 & 512) != 0 ? false : false);
                registry4.setTierUsed(job.getId(), resolution2.getTierUsed().getWire());
                main = Dispatchers.getMain();
                anonymousClass3 = new AnonymousClass3(app5, parentSid4, child2, job, title3, resolution2, registry4, null);
                c17111.L$0 = task5;
                c17111.L$1 = parentSid4;
                c17111.L$2 = resolution2;
                c17111.L$3 = child2;
                c17111.L$4 = job;
                c17111.L$5 = null;
                c17111.label = 5;
                if (BuildersKt.withContext(main, anonymousClass3, c17111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                resolution3 = resolution2;
                parentSid5 = parentSid4;
                task6 = task5;
                AppLogger.INSTANCE.info(TAG, "task " + task6.getId() + ": child " + StringsKt.take(child2.getId(), 8) + " of " + StringsKt.take(parentSid5, 8) + " job=" + StringsKt.take(job.getId(), 8) + " tier=" + resolution3.getTierUsed().getWire());
                return child2.getId();
            case 4:
                child2 = (ChatSessionEntity) c17111.L$5;
                title3 = (String) c17111.L$4;
                resolution2 = (HelperModelResolution) c17111.L$3;
                parentSid4 = (String) c17111.L$2;
                task5 = (ScheduledTask) c17111.L$1;
                app5 = (MinisApp) c17111.L$0;
                ResultKt.throwOnFailure($result);
                AgentJobRegistry registry5 = AgentJobRegistry.INSTANCE;
                label2 = task5.getLabel();
                if (StringsKt.isBlank(label2)) {
                    label2 = null;
                }
                job = registry5.register(title3, (770 & 2) != 0 ? null : label2, AgentJobOrigin.SCHEDULED, AgentJobTrigger.Immediate.INSTANCE, new AgentJobTarget.ChildOfCurrent(parentSid4, null), task5.getPrompt(), (770 & 64) != 0 ? null : new AgentJobThen.FollowUpParent(null), (770 & 128) != 0 ? null : null, (770 & 256) != 0 ? null : null, (770 & 512) != 0 ? false : false);
                registry5.setTierUsed(job.getId(), resolution2.getTierUsed().getWire());
                main = Dispatchers.getMain();
                anonymousClass3 = new AnonymousClass3(app5, parentSid4, child2, job, title3, resolution2, registry5, null);
                c17111.L$0 = task5;
                c17111.L$1 = parentSid4;
                c17111.L$2 = resolution2;
                c17111.L$3 = child2;
                c17111.L$4 = job;
                c17111.L$5 = null;
                c17111.label = 5;
                if (BuildersKt.withContext(main, anonymousClass3, c17111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                resolution3 = resolution2;
                parentSid5 = parentSid4;
                task6 = task5;
                AppLogger.INSTANCE.info(TAG, "task " + task6.getId() + ": child " + StringsKt.take(child2.getId(), 8) + " of " + StringsKt.take(parentSid5, 8) + " job=" + StringsKt.take(job.getId(), 8) + " tier=" + resolution3.getTierUsed().getWire());
                return child2.getId();
            case 5:
                job = (AgentJob) c17111.L$4;
                child2 = (ChatSessionEntity) c17111.L$3;
                resolution3 = (HelperModelResolution) c17111.L$2;
                parentSid5 = (String) c17111.L$1;
                task6 = (ScheduledTask) c17111.L$0;
                ResultKt.throwOnFailure($result);
                AppLogger.INSTANCE.info(TAG, "task " + task6.getId() + ": child " + StringsKt.take(child2.getId(), 8) + " of " + StringsKt.take(parentSid5, 8) + " job=" + StringsKt.take(job.getId(), 8) + " tier=" + resolution3.getTierUsed().getWire());
                return child2.getId();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledAgentRunner$resolveChildOfCurrent$3, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledAgentRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/chat/ChatViewModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledAgentRunner$resolveChildOfCurrent$3", f = "ScheduledAgentRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChatViewModel>, Object> {
        final /* synthetic */ MinisApp $app;
        final /* synthetic */ ChatSessionEntity $child;
        final /* synthetic */ AgentJob $job;
        final /* synthetic */ String $parentSid;
        final /* synthetic */ AgentJobRegistry $registry;
        final /* synthetic */ HelperModelResolution $resolution;
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(MinisApp minisApp, String str, ChatSessionEntity chatSessionEntity, AgentJob agentJob, String str2, HelperModelResolution helperModelResolution, AgentJobRegistry agentJobRegistry, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$app = minisApp;
            this.$parentSid = str;
            this.$child = chatSessionEntity;
            this.$job = agentJob;
            this.$title = str2;
            this.$resolution = helperModelResolution;
            this.$registry = agentJobRegistry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$app, this.$parentSid, this.$child, this.$job, this.$title, this.$resolution, this.$registry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChatViewModel> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ChatViewModel parentVm = HeadlessChatRunner.viewModelFor$default(HeadlessChatRunner.INSTANCE, this.$app, this.$parentSid, null, 4, null);
                    final ChatViewModel it = HeadlessChatRunner.INSTANCE.viewModelFor(this.$app, this.$child.getId(), ChatViewModelStore.PoolKind.CHILD);
                    String str = this.$parentSid;
                    AgentJob agentJob = this.$job;
                    String str2 = this.$title;
                    HelperModelResolution helperModelResolution = this.$resolution;
                    AgentJobRegistry agentJobRegistry = this.$registry;
                    ChatSessionEntity chatSessionEntity = this.$child;
                    it.setHelperConfig$app_githubDebug(new HelperConfig(str, "", agentJob.getId(), 500, str2, helperModelResolution.getTierUsed(), null, null, 192, null));
                    it.adoptBrowserTabPool$app_githubDebug(parentVm.getBrowserTabPool());
                    agentJobRegistry.markRunning(agentJob.getId(), chatSessionEntity.getId(), new Function0() { // from class: com.openminis.app.scheduled.ScheduledAgentRunner$resolveChildOfCurrent$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledAgentRunner.AnonymousClass3.invokeSuspend$lambda$1$lambda$0(it);
                        }
                    });
                    return it;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(ChatViewModel $it) {
            if ($it.isStreaming().getValue().booleanValue()) {
                ChatViewModel.cancelStream$default($it, false, 1, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:41:0x012f  */
    /* JADX WARN: Code duplicated, block: B:51:0x015b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object closeChildJob(MinisApp minisApp, String str, HeadlessChatRunner.PromptResult promptResult, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        HelperRunner hr;
        AgentJobRegistry registry;
        MinisApp app;
        String childId;
        HeadlessChatRunner.PromptResult result;
        AgentJob job;
        Object objLoadMessages;
        HelperRunner hr2;
        AgentJobRegistry registry2;
        AgentJob job2;
        HeadlessChatRunner.PromptResult result2;
        AgentJobState state;
        AgentJobRegistry registry3;
        HelperRunner hr3;
        Object objCancel;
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
                    childId = str;
                    app = minisApp;
                    result = promptResult;
                    registry3 = AgentJobRegistry.INSTANCE;
                    AgentJob it = registry3.jobForSession(childId);
                    if (it != null) {
                        if (!it.isActive()) {
                            it = null;
                        }
                        if (it != null) {
                            job = it;
                            hr3 = HelperRunner.INSTANCE;
                            if (result.getTimedOut()) {
                                Result.Companion companion = Result.INSTANCE;
                                ScheduledAgentRunner scheduledAgentRunner = this;
                                anonymousClass2.L$0 = app;
                                anonymousClass2.L$1 = childId;
                                anonymousClass2.L$2 = result;
                                anonymousClass2.L$3 = registry3;
                                anonymousClass2.L$4 = job;
                                anonymousClass2.L$5 = hr3;
                                anonymousClass2.label = 1;
                                objCancel = HeadlessChatRunner.INSTANCE.cancel(app, childId, anonymousClass2);
                                if (objCancel == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Result.m13175constructorimpl(Boxing.boxBoolean(((Boolean) objCancel).booleanValue()));
                                hr = hr3;
                                registry = registry3;
                            } else {
                                hr = hr3;
                                registry = registry3;
                            }
                            ChatDao dao = app.getChatRepository().getDao();
                            anonymousClass2.L$0 = result;
                            anonymousClass2.L$1 = registry;
                            anonymousClass2.L$2 = job;
                            anonymousClass2.L$3 = hr;
                            anonymousClass2.L$4 = hr;
                            anonymousClass2.L$5 = null;
                            anonymousClass2.label = 2;
                            objLoadMessages = dao.loadMessages(childId, anonymousClass2);
                            if (objLoadMessages == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            hr2 = hr;
                            registry2 = registry;
                            job2 = job;
                            result2 = result;
                            HelperRunner.ChildRunFacts facts = hr.childRunFacts((List) objLoadMessages);
                            AgentJobRegistry registry4 = registry2;
                            registry4.setSummaryLine(job2.getId(), hr2.runSummaryLine(facts.getToolNames(), facts.getTurns(), facts.getInput(), facts.getOutput(), facts.getCacheRead()));
                            if (!result2.getTimedOut() || Intrinsics.areEqual(result2.getStatus(), "Timeout")) {
                                state = AgentJobState.TIMEOUT;
                            } else {
                                state = (Intrinsics.areEqual(result2.getStatus(), "Error") || Intrinsics.areEqual(result2.getStatus(), "Rejected")) ? AgentJobState.FAILED : AgentJobState.DONE;
                            }
                            registry4.finish(job2.getId(), state, facts.getLastText());
                            return Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    hr3 = (HelperRunner) anonymousClass2.L$5;
                    job = (AgentJob) anonymousClass2.L$4;
                    registry3 = (AgentJobRegistry) anonymousClass2.L$3;
                    result = (HeadlessChatRunner.PromptResult) anonymousClass2.L$2;
                    childId = (String) anonymousClass2.L$1;
                    app = (MinisApp) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objCancel = $result;
                    Result.m13175constructorimpl(Boxing.boxBoolean(((Boolean) objCancel).booleanValue()));
                    hr = hr3;
                    registry = registry3;
                    ChatDao dao2 = app.getChatRepository().getDao();
                    anonymousClass2.L$0 = result;
                    anonymousClass2.L$1 = registry;
                    anonymousClass2.L$2 = job;
                    anonymousClass2.L$3 = hr;
                    anonymousClass2.L$4 = hr;
                    anonymousClass2.L$5 = null;
                    anonymousClass2.label = 2;
                    objLoadMessages = dao2.loadMessages(childId, anonymousClass2);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    hr2 = hr;
                    registry2 = registry;
                    job2 = job;
                    result2 = result;
                    HelperRunner.ChildRunFacts facts2 = hr.childRunFacts((List) objLoadMessages);
                    AgentJobRegistry registry5 = registry2;
                    registry5.setSummaryLine(job2.getId(), hr2.runSummaryLine(facts2.getToolNames(), facts2.getTurns(), facts2.getInput(), facts2.getOutput(), facts2.getCacheRead()));
                    if (result2.getTimedOut()) {
                        state = AgentJobState.TIMEOUT;
                    } else {
                        state = AgentJobState.TIMEOUT;
                    }
                    registry5.finish(job2.getId(), state, facts2.getLastText());
                    return Unit.INSTANCE;
                case 2:
                    hr = (HelperRunner) anonymousClass2.L$4;
                    HelperRunner hr4 = (HelperRunner) anonymousClass2.L$3;
                    AgentJob job3 = (AgentJob) anonymousClass2.L$2;
                    AgentJobRegistry registry6 = (AgentJobRegistry) anonymousClass2.L$1;
                    HeadlessChatRunner.PromptResult result3 = (HeadlessChatRunner.PromptResult) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    hr2 = hr4;
                    job2 = job3;
                    registry2 = registry6;
                    result2 = result3;
                    objLoadMessages = $result;
                    HelperRunner.ChildRunFacts facts3 = hr.childRunFacts((List) objLoadMessages);
                    AgentJobRegistry registry7 = registry2;
                    registry7.setSummaryLine(job2.getId(), hr2.runSummaryLine(facts3.getToolNames(), facts3.getTurns(), facts3.getInput(), facts3.getOutput(), facts3.getCacheRead()));
                    if (result2.getTimedOut()) {
                        state = AgentJobState.TIMEOUT;
                    } else {
                        state = AgentJobState.TIMEOUT;
                    }
                    registry7.finish(job2.getId(), state, facts3.getLastText());
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
            hr = hr3;
            registry = registry3;
        }
    }

    private final String parseGroupIdFromBinding(String json) {
        Object objM13175constructorimpl;
        String it;
        try {
            Result.Companion companion = Result.INSTANCE;
            ScheduledAgentRunner scheduledAgentRunner = this;
            JSONObject o = new JSONObject(json);
            if (Intrinsics.areEqual(o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "group")) {
                it = o.optString("groupId");
                Intrinsics.checkNotNull(it);
                if (!(it.length() > 0)) {
                    it = null;
                }
            } else {
                it = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(it);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final String parseEntryIdFromBinding(String json) {
        Object objM13175constructorimpl;
        String it;
        try {
            Result.Companion companion = Result.INSTANCE;
            ScheduledAgentRunner scheduledAgentRunner = this;
            JSONObject o = new JSONObject(json);
            if (Intrinsics.areEqual(o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "entry")) {
                it = o.optString("entryId");
                Intrinsics.checkNotNull(it);
                if (!(it.length() > 0)) {
                    it = null;
                }
            } else {
                it = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(it);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }
}
