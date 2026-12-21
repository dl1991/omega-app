package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.jobs.AgentJobState;
import com.openminis.app.agent.jobs.DelegateTaskArgs;
import com.openminis.app.agent.jobs.HelperModelOrigin;
import com.openminis.app.agent.jobs.HelperModelResolution;
import com.openminis.app.agent.jobs.HelperModelTier;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.agent.jobs.SubAgentTermination;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.logging.AppLogger;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$startBackgroundHelper$1$1", f = "ChatViewModel.kt", i = {SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, SendReturnMode.PREF_SEND, 2}, l = {14957, 14988, 14997, 14998}, m = "invokeSuspend", n = {"summary", "result", "status", "bgError", "json"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
final class ChatViewModel$startBackgroundHelper$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DelegateTaskArgs $args;
    final /* synthetic */ String $childId;
    final /* synthetic */ ChatViewModel $childVm;
    final /* synthetic */ AgentJob $finished;
    final /* synthetic */ HelperRunner $hr;
    final /* synthetic */ AgentJobRegistry $registry;
    final /* synthetic */ HelperModelResolution $resolution;
    final /* synthetic */ long $startedAt;
    final /* synthetic */ String $subAgentWireName;
    final /* synthetic */ SubAgentTermination $termination;
    final /* synthetic */ String $toolId;
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AgentJobState.values().length];
            try {
                iArr[AgentJobState.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AgentJobState.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AgentJobState.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$startBackgroundHelper$1$1(HelperRunner helperRunner, ChatViewModel chatViewModel, String str, AgentJobRegistry agentJobRegistry, AgentJob agentJob, SubAgentTermination subAgentTermination, ChatViewModel chatViewModel2, HelperModelResolution helperModelResolution, DelegateTaskArgs delegateTaskArgs, long j, String str2, String str3, Continuation<? super ChatViewModel$startBackgroundHelper$1$1> continuation) {
        super(2, continuation);
        this.$hr = helperRunner;
        this.this$0 = chatViewModel;
        this.$childId = str;
        this.$registry = agentJobRegistry;
        this.$finished = agentJob;
        this.$termination = subAgentTermination;
        this.$childVm = chatViewModel2;
        this.$resolution = helperModelResolution;
        this.$args = delegateTaskArgs;
        this.$startedAt = j;
        this.$subAgentWireName = str2;
        this.$toolId = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$startBackgroundHelper$1$1(this.$hr, this.this$0, this.$childId, this.$registry, this.$finished, this.$termination, this.$childVm, this.$resolution, this.$args, this.$startedAt, this.$subAgentWireName, this.$toolId, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0112  */
    /* JADX WARN: Code duplicated, block: B:20:0x0143  */
    /* JADX WARN: Code duplicated, block: B:26:0x015d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0162  */
    /* JADX WARN: Code duplicated, block: B:30:0x0181  */
    /* JADX WARN: Code duplicated, block: B:31:0x0189  */
    /* JADX WARN: Code duplicated, block: B:34:0x0231 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0232  */
    /* JADX WARN: Code duplicated, block: B:38:0x025c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0263  */
    /* JADX WARN: Code duplicated, block: B:42:0x0299  */
    /* JADX WARN: Code duplicated, block: B:43:0x029d  */
    /* JADX WARN: Code duplicated, block: B:44:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:48:0x02e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:53:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:56:0x030c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x030d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0158 A[SYNTHETIC] */
    public final Object invokeSuspend(Object $result) {
        Object $result2;
        Object $result3;
        HelperRunner helperRunner;
        String summary;
        String result;
        String status;
        ListIterator iterator$iv;
        Object element$iv;
        ChatMessage chatMessage;
        String bgError;
        String modelLabel;
        HelperModelTier tierUsed;
        String tierRequested;
        int turns;
        Long elapsedMs;
        long jCurrentTimeMillis;
        String id;
        HelperModelOrigin origin;
        boolean modelGroupUnavailable;
        String modelGroupName;
        Object $result4;
        boolean wasResumed;
        String resolvedEntryId;
        String resolvedProviderLabel;
        String resolvedProviderType;
        long j;
        String resolvedModelId;
        String resolvedModelName;
        String summary2;
        Object $result5;
        String str;
        String str2;
        String bgError2;
        String str3;
        String str4;
        HelperModelOrigin helperModelOrigin;
        String str5;
        String str6;
        boolean z;
        boolean z2;
        String str7;
        String summary3;
        int i;
        String bgError3;
        String status2;
        String str8;
        long j2;
        String status3;
        HelperModelTier helperModelTier;
        ChatMessage it;
        ChatSessionEntity chatSessionEntity;
        String thinkingOverride;
        String json;
        ToolBlockStatus blockStatus;
        String json2;
        Object $result6;
        ChatViewModel chatViewModel;
        String str9;
        boolean z3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HelperRunner helperRunner2 = this.$hr;
                this.L$0 = helperRunner2;
                this.label = 1;
                Object objLoadMessages = this.this$0.chatRepository.getDao$app_githubDebug().loadMessages(this.$childId, (Continuation) this);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result2 = $result;
                $result3 = objLoadMessages;
                helperRunner = helperRunner2;
                HelperRunner.ChildRunFacts facts = helperRunner.childRunFacts((List) $result3);
                summary = this.$hr.runSummaryLine(facts.getToolNames(), facts.getTurns(), facts.getInput(), facts.getOutput(), facts.getCacheRead());
                this.$registry.setSummaryLine(this.$finished.getId(), summary);
                result = this.$finished.getResultText();
                if (result == null) {
                    result = "";
                }
                status = this.$hr.reportedStatus(this.$hr.statusWord(this.$finished.getState()), result, this.$termination);
                List $this$lastOrNull$iv = (List) this.$childVm.getMessages().getValue();
                iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
                do {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                        it = (ChatMessage) element$iv;
                    } else {
                        element$iv = null;
                    }
                    chatMessage = (ChatMessage) element$iv;
                    if (chatMessage != null) {
                        bgError = chatMessage.getError();
                    } else {
                        bgError = null;
                    }
                    modelLabel = this.$resolution.getModelLabel();
                    tierUsed = this.$resolution.getTierUsed();
                    tierRequested = this.$args.getTierRequested();
                    turns = facts.getTurns();
                    elapsedMs = this.$finished.getElapsedMs();
                    if (elapsedMs != null) {
                        jCurrentTimeMillis = elapsedMs.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis() - this.$startedAt;
                    }
                    id = this.$finished.getId();
                    origin = this.$resolution.getOrigin();
                    modelGroupUnavailable = this.$resolution.getModelGroupUnavailable();
                    modelGroupName = this.$resolution.getModelGroupName();
                    $result4 = $result2;
                    wasResumed = this.$finished.getWasResumed();
                    resolvedEntryId = this.$resolution.getResolvedEntryId();
                    resolvedProviderLabel = this.$resolution.getResolvedProviderLabel();
                    resolvedProviderType = this.$resolution.getResolvedProviderType();
                    j = jCurrentTimeMillis;
                    resolvedModelId = this.$resolution.getResolvedModelId();
                    resolvedModelName = this.$resolution.getResolvedModelName();
                    this.L$0 = summary;
                    this.L$1 = result;
                    this.L$2 = status;
                    summary2 = bgError;
                    this.L$3 = summary2;
                    this.L$4 = modelLabel;
                    this.L$5 = tierUsed;
                    this.L$6 = tierRequested;
                    this.L$7 = id;
                    this.L$8 = origin;
                    this.L$9 = modelGroupName;
                    this.L$10 = resolvedEntryId;
                    this.L$11 = resolvedProviderLabel;
                    this.L$12 = resolvedProviderType;
                    this.L$13 = resolvedModelId;
                    this.L$14 = resolvedModelName;
                    this.I$0 = turns;
                    this.J$0 = j;
                    this.Z$0 = modelGroupUnavailable;
                    this.Z$1 = wasResumed;
                    this.label = 2;
                    $result5 = this.this$0.chatRepository.getSession(this.$childId, (Continuation) this);
                    coroutine_suspended = coroutine_suspended;
                    if ($result5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = resolvedEntryId;
                    str2 = resolvedProviderLabel;
                    bgError2 = summary2;
                    str3 = resolvedModelId;
                    str4 = resolvedModelName;
                    helperModelOrigin = origin;
                    str5 = resolvedProviderType;
                    str6 = modelGroupName;
                    z = wasResumed;
                    z2 = modelGroupUnavailable;
                    str7 = id;
                    summary3 = summary;
                    i = turns;
                    bgError3 = result;
                    status2 = status;
                    str8 = tierRequested;
                    j2 = j;
                    status3 = modelLabel;
                    helperModelTier = tierUsed;
                    chatSessionEntity = (ChatSessionEntity) $result5;
                    if (chatSessionEntity != null) {
                        thinkingOverride = chatSessionEntity.getThinkingOverride();
                    } else {
                        thinkingOverride = null;
                    }
                    json = this.$hr.resultJson(status2, bgError3, status3, helperModelTier, str8, i, j2, this.$childId, str7, summary3, "new turn in this conversation", this.$subAgentWireName, helperModelOrigin, str6, z2, z, bgError2, str, str2, str5, str3, str4, thinkingOverride, this.$termination);
                    switch (WhenMappings.$EnumSwitchMapping$0[this.$finished.getState().ordinal()]) {
                        case SendReturnMode.PREF_SEND /* 1 */:
                            blockStatus = ToolBlockStatus.SUCCESS;
                            break;
                        case 2:
                            blockStatus = ToolBlockStatus.CANCELLED;
                            break;
                        case 3:
                            blockStatus = ToolBlockStatus.TIMEOUT;
                            break;
                        default:
                            blockStatus = ToolBlockStatus.FAILED;
                            break;
                    }
                    this.L$0 = json;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.L$7 = null;
                    this.L$8 = null;
                    this.L$9 = null;
                    this.L$10 = null;
                    this.L$11 = null;
                    this.L$12 = null;
                    this.L$13 = null;
                    this.L$14 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.this$0, this.$toolId, json, blockStatus, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    json2 = json;
                    $result6 = $result4;
                    chatViewModel = this.this$0;
                    str9 = this.$toolId;
                    if (this.$finished.getState() == AgentJobState.DONE) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.L$0 = null;
                    this.label = 4;
                    if (chatViewModel.persistFinalDelegateResult(str9, json2, z3, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AppLogger.INSTANCE.info(ChatViewModel.TAG, "[delegate_task] BACKGROUND END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                    return Unit.INSTANCE;
                } while (!Intrinsics.areEqual(it.getRole(), "assistant"));
                chatMessage = (ChatMessage) element$iv;
                if (chatMessage != null) {
                    bgError = chatMessage.getError();
                } else {
                    bgError = null;
                }
                modelLabel = this.$resolution.getModelLabel();
                tierUsed = this.$resolution.getTierUsed();
                tierRequested = this.$args.getTierRequested();
                turns = facts.getTurns();
                elapsedMs = this.$finished.getElapsedMs();
                if (elapsedMs != null) {
                    jCurrentTimeMillis = elapsedMs.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.$startedAt;
                }
                id = this.$finished.getId();
                origin = this.$resolution.getOrigin();
                modelGroupUnavailable = this.$resolution.getModelGroupUnavailable();
                modelGroupName = this.$resolution.getModelGroupName();
                $result4 = $result2;
                wasResumed = this.$finished.getWasResumed();
                resolvedEntryId = this.$resolution.getResolvedEntryId();
                resolvedProviderLabel = this.$resolution.getResolvedProviderLabel();
                resolvedProviderType = this.$resolution.getResolvedProviderType();
                j = jCurrentTimeMillis;
                resolvedModelId = this.$resolution.getResolvedModelId();
                resolvedModelName = this.$resolution.getResolvedModelName();
                this.L$0 = summary;
                this.L$1 = result;
                this.L$2 = status;
                summary2 = bgError;
                this.L$3 = summary2;
                this.L$4 = modelLabel;
                this.L$5 = tierUsed;
                this.L$6 = tierRequested;
                this.L$7 = id;
                this.L$8 = origin;
                this.L$9 = modelGroupName;
                this.L$10 = resolvedEntryId;
                this.L$11 = resolvedProviderLabel;
                this.L$12 = resolvedProviderType;
                this.L$13 = resolvedModelId;
                this.L$14 = resolvedModelName;
                this.I$0 = turns;
                this.J$0 = j;
                this.Z$0 = modelGroupUnavailable;
                this.Z$1 = wasResumed;
                this.label = 2;
                $result5 = this.this$0.chatRepository.getSession(this.$childId, (Continuation) this);
                coroutine_suspended = coroutine_suspended;
                if ($result5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = resolvedEntryId;
                str2 = resolvedProviderLabel;
                bgError2 = summary2;
                str3 = resolvedModelId;
                str4 = resolvedModelName;
                helperModelOrigin = origin;
                str5 = resolvedProviderType;
                str6 = modelGroupName;
                z = wasResumed;
                z2 = modelGroupUnavailable;
                str7 = id;
                summary3 = summary;
                i = turns;
                bgError3 = result;
                status2 = status;
                str8 = tierRequested;
                j2 = j;
                status3 = modelLabel;
                helperModelTier = tierUsed;
                chatSessionEntity = (ChatSessionEntity) $result5;
                if (chatSessionEntity != null) {
                    thinkingOverride = chatSessionEntity.getThinkingOverride();
                } else {
                    thinkingOverride = null;
                }
                json = this.$hr.resultJson(status2, bgError3, status3, helperModelTier, str8, i, j2, this.$childId, str7, summary3, "new turn in this conversation", this.$subAgentWireName, helperModelOrigin, str6, z2, z, bgError2, str, str2, str5, str3, str4, thinkingOverride, this.$termination);
                switch (WhenMappings.$EnumSwitchMapping$0[this.$finished.getState().ordinal()]) {
                    case SendReturnMode.PREF_SEND /* 1 */:
                        blockStatus = ToolBlockStatus.SUCCESS;
                        break;
                    case 2:
                        blockStatus = ToolBlockStatus.CANCELLED;
                        break;
                    case 3:
                        blockStatus = ToolBlockStatus.TIMEOUT;
                        break;
                    default:
                        blockStatus = ToolBlockStatus.FAILED;
                        break;
                }
                this.L$0 = json;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = null;
                this.L$8 = null;
                this.L$9 = null;
                this.L$10 = null;
                this.L$11 = null;
                this.L$12 = null;
                this.L$13 = null;
                this.L$14 = null;
                this.label = 3;
                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.this$0, this.$toolId, json, blockStatus, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                json2 = json;
                $result6 = $result4;
                chatViewModel = this.this$0;
                str9 = this.$toolId;
                if (this.$finished.getState() == AgentJobState.DONE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.L$0 = null;
                this.label = 4;
                if (chatViewModel.persistFinalDelegateResult(str9, json2, z3, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[delegate_task] BACKGROUND END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            case SendReturnMode.PREF_SEND /* 1 */:
                $result3 = $result;
                HelperRunner helperRunner3 = (HelperRunner) this.L$0;
                ResultKt.throwOnFailure($result3);
                helperRunner = helperRunner3;
                $result2 = $result3;
                HelperRunner.ChildRunFacts facts2 = helperRunner.childRunFacts((List) $result3);
                summary = this.$hr.runSummaryLine(facts2.getToolNames(), facts2.getTurns(), facts2.getInput(), facts2.getOutput(), facts2.getCacheRead());
                this.$registry.setSummaryLine(this.$finished.getId(), summary);
                result = this.$finished.getResultText();
                if (result == null) {
                    result = "";
                }
                status = this.$hr.reportedStatus(this.$hr.statusWord(this.$finished.getState()), result, this.$termination);
                List $this$lastOrNull$iv2 = (List) this.$childVm.getMessages().getValue();
                iterator$iv = $this$lastOrNull$iv2.listIterator($this$lastOrNull$iv2.size());
                do {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                        it = (ChatMessage) element$iv;
                    } else {
                        element$iv = null;
                    }
                    chatMessage = (ChatMessage) element$iv;
                    if (chatMessage != null) {
                        bgError = chatMessage.getError();
                    } else {
                        bgError = null;
                    }
                    modelLabel = this.$resolution.getModelLabel();
                    tierUsed = this.$resolution.getTierUsed();
                    tierRequested = this.$args.getTierRequested();
                    turns = facts2.getTurns();
                    elapsedMs = this.$finished.getElapsedMs();
                    if (elapsedMs != null) {
                        jCurrentTimeMillis = elapsedMs.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis() - this.$startedAt;
                    }
                    id = this.$finished.getId();
                    origin = this.$resolution.getOrigin();
                    modelGroupUnavailable = this.$resolution.getModelGroupUnavailable();
                    modelGroupName = this.$resolution.getModelGroupName();
                    $result4 = $result2;
                    wasResumed = this.$finished.getWasResumed();
                    resolvedEntryId = this.$resolution.getResolvedEntryId();
                    resolvedProviderLabel = this.$resolution.getResolvedProviderLabel();
                    resolvedProviderType = this.$resolution.getResolvedProviderType();
                    j = jCurrentTimeMillis;
                    resolvedModelId = this.$resolution.getResolvedModelId();
                    resolvedModelName = this.$resolution.getResolvedModelName();
                    this.L$0 = summary;
                    this.L$1 = result;
                    this.L$2 = status;
                    summary2 = bgError;
                    this.L$3 = summary2;
                    this.L$4 = modelLabel;
                    this.L$5 = tierUsed;
                    this.L$6 = tierRequested;
                    this.L$7 = id;
                    this.L$8 = origin;
                    this.L$9 = modelGroupName;
                    this.L$10 = resolvedEntryId;
                    this.L$11 = resolvedProviderLabel;
                    this.L$12 = resolvedProviderType;
                    this.L$13 = resolvedModelId;
                    this.L$14 = resolvedModelName;
                    this.I$0 = turns;
                    this.J$0 = j;
                    this.Z$0 = modelGroupUnavailable;
                    this.Z$1 = wasResumed;
                    this.label = 2;
                    $result5 = this.this$0.chatRepository.getSession(this.$childId, (Continuation) this);
                    coroutine_suspended = coroutine_suspended;
                    if ($result5 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = resolvedEntryId;
                    str2 = resolvedProviderLabel;
                    bgError2 = summary2;
                    str3 = resolvedModelId;
                    str4 = resolvedModelName;
                    helperModelOrigin = origin;
                    str5 = resolvedProviderType;
                    str6 = modelGroupName;
                    z = wasResumed;
                    z2 = modelGroupUnavailable;
                    str7 = id;
                    summary3 = summary;
                    i = turns;
                    bgError3 = result;
                    status2 = status;
                    str8 = tierRequested;
                    j2 = j;
                    status3 = modelLabel;
                    helperModelTier = tierUsed;
                    chatSessionEntity = (ChatSessionEntity) $result5;
                    if (chatSessionEntity != null) {
                        thinkingOverride = chatSessionEntity.getThinkingOverride();
                    } else {
                        thinkingOverride = null;
                    }
                    json = this.$hr.resultJson(status2, bgError3, status3, helperModelTier, str8, i, j2, this.$childId, str7, summary3, "new turn in this conversation", this.$subAgentWireName, helperModelOrigin, str6, z2, z, bgError2, str, str2, str5, str3, str4, thinkingOverride, this.$termination);
                    switch (WhenMappings.$EnumSwitchMapping$0[this.$finished.getState().ordinal()]) {
                        case SendReturnMode.PREF_SEND /* 1 */:
                            blockStatus = ToolBlockStatus.SUCCESS;
                            break;
                        case 2:
                            blockStatus = ToolBlockStatus.CANCELLED;
                            break;
                        case 3:
                            blockStatus = ToolBlockStatus.TIMEOUT;
                            break;
                        default:
                            blockStatus = ToolBlockStatus.FAILED;
                            break;
                    }
                    this.L$0 = json;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.L$7 = null;
                    this.L$8 = null;
                    this.L$9 = null;
                    this.L$10 = null;
                    this.L$11 = null;
                    this.L$12 = null;
                    this.L$13 = null;
                    this.L$14 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.this$0, this.$toolId, json, blockStatus, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    json2 = json;
                    $result6 = $result4;
                    chatViewModel = this.this$0;
                    str9 = this.$toolId;
                    if (this.$finished.getState() == AgentJobState.DONE) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.L$0 = null;
                    this.label = 4;
                    if (chatViewModel.persistFinalDelegateResult(str9, json2, z3, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AppLogger.INSTANCE.info(ChatViewModel.TAG, "[delegate_task] BACKGROUND END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                    return Unit.INSTANCE;
                } while (!Intrinsics.areEqual(it.getRole(), "assistant"));
                chatMessage = (ChatMessage) element$iv;
                if (chatMessage != null) {
                    bgError = chatMessage.getError();
                } else {
                    bgError = null;
                }
                modelLabel = this.$resolution.getModelLabel();
                tierUsed = this.$resolution.getTierUsed();
                tierRequested = this.$args.getTierRequested();
                turns = facts2.getTurns();
                elapsedMs = this.$finished.getElapsedMs();
                if (elapsedMs != null) {
                    jCurrentTimeMillis = elapsedMs.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.$startedAt;
                }
                id = this.$finished.getId();
                origin = this.$resolution.getOrigin();
                modelGroupUnavailable = this.$resolution.getModelGroupUnavailable();
                modelGroupName = this.$resolution.getModelGroupName();
                $result4 = $result2;
                wasResumed = this.$finished.getWasResumed();
                resolvedEntryId = this.$resolution.getResolvedEntryId();
                resolvedProviderLabel = this.$resolution.getResolvedProviderLabel();
                resolvedProviderType = this.$resolution.getResolvedProviderType();
                j = jCurrentTimeMillis;
                resolvedModelId = this.$resolution.getResolvedModelId();
                resolvedModelName = this.$resolution.getResolvedModelName();
                this.L$0 = summary;
                this.L$1 = result;
                this.L$2 = status;
                summary2 = bgError;
                this.L$3 = summary2;
                this.L$4 = modelLabel;
                this.L$5 = tierUsed;
                this.L$6 = tierRequested;
                this.L$7 = id;
                this.L$8 = origin;
                this.L$9 = modelGroupName;
                this.L$10 = resolvedEntryId;
                this.L$11 = resolvedProviderLabel;
                this.L$12 = resolvedProviderType;
                this.L$13 = resolvedModelId;
                this.L$14 = resolvedModelName;
                this.I$0 = turns;
                this.J$0 = j;
                this.Z$0 = modelGroupUnavailable;
                this.Z$1 = wasResumed;
                this.label = 2;
                $result5 = this.this$0.chatRepository.getSession(this.$childId, (Continuation) this);
                coroutine_suspended = coroutine_suspended;
                if ($result5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = resolvedEntryId;
                str2 = resolvedProviderLabel;
                bgError2 = summary2;
                str3 = resolvedModelId;
                str4 = resolvedModelName;
                helperModelOrigin = origin;
                str5 = resolvedProviderType;
                str6 = modelGroupName;
                z = wasResumed;
                z2 = modelGroupUnavailable;
                str7 = id;
                summary3 = summary;
                i = turns;
                bgError3 = result;
                status2 = status;
                str8 = tierRequested;
                j2 = j;
                status3 = modelLabel;
                helperModelTier = tierUsed;
                chatSessionEntity = (ChatSessionEntity) $result5;
                if (chatSessionEntity != null) {
                    thinkingOverride = chatSessionEntity.getThinkingOverride();
                } else {
                    thinkingOverride = null;
                }
                json = this.$hr.resultJson(status2, bgError3, status3, helperModelTier, str8, i, j2, this.$childId, str7, summary3, "new turn in this conversation", this.$subAgentWireName, helperModelOrigin, str6, z2, z, bgError2, str, str2, str5, str3, str4, thinkingOverride, this.$termination);
                switch (WhenMappings.$EnumSwitchMapping$0[this.$finished.getState().ordinal()]) {
                    case SendReturnMode.PREF_SEND /* 1 */:
                        blockStatus = ToolBlockStatus.SUCCESS;
                        break;
                    case 2:
                        blockStatus = ToolBlockStatus.CANCELLED;
                        break;
                    case 3:
                        blockStatus = ToolBlockStatus.TIMEOUT;
                        break;
                    default:
                        blockStatus = ToolBlockStatus.FAILED;
                        break;
                }
                this.L$0 = json;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = null;
                this.L$8 = null;
                this.L$9 = null;
                this.L$10 = null;
                this.L$11 = null;
                this.L$12 = null;
                this.L$13 = null;
                this.L$14 = null;
                this.label = 3;
                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.this$0, this.$toolId, json, blockStatus, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                json2 = json;
                $result6 = $result4;
                chatViewModel = this.this$0;
                str9 = this.$toolId;
                if (this.$finished.getState() == AgentJobState.DONE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.L$0 = null;
                this.label = 4;
                if (chatViewModel.persistFinalDelegateResult(str9, json2, z3, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[delegate_task] BACKGROUND END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            case 2:
                $result5 = $result;
                boolean z4 = this.Z$1;
                boolean z5 = this.Z$0;
                long j3 = this.J$0;
                int i2 = this.I$0;
                String str10 = (String) this.L$14;
                String str11 = (String) this.L$13;
                String str12 = (String) this.L$12;
                String str13 = (String) this.L$11;
                String str14 = (String) this.L$10;
                String str15 = (String) this.L$9;
                HelperModelOrigin helperModelOrigin2 = (HelperModelOrigin) this.L$8;
                String summary4 = (String) this.L$7;
                String summary5 = (String) this.L$6;
                HelperModelTier helperModelTier2 = (HelperModelTier) this.L$5;
                String summary6 = (String) this.L$4;
                String bgError4 = (String) this.L$3;
                String status4 = (String) this.L$2;
                String result2 = (String) this.L$1;
                String summary7 = (String) this.L$0;
                ResultKt.throwOnFailure($result5);
                str7 = summary4;
                summary3 = summary7;
                helperModelOrigin = helperModelOrigin2;
                z = z4;
                z2 = z5;
                j2 = j3;
                i = i2;
                str4 = str10;
                str3 = str11;
                str5 = str12;
                str2 = str13;
                str = str14;
                str6 = str15;
                str8 = summary5;
                bgError2 = bgError4;
                bgError3 = result2;
                $result4 = $result5;
                helperModelTier = helperModelTier2;
                status3 = summary6;
                status2 = status4;
                chatSessionEntity = (ChatSessionEntity) $result5;
                if (chatSessionEntity != null) {
                    thinkingOverride = chatSessionEntity.getThinkingOverride();
                } else {
                    thinkingOverride = null;
                }
                json = this.$hr.resultJson(status2, bgError3, status3, helperModelTier, str8, i, j2, this.$childId, str7, summary3, "new turn in this conversation", this.$subAgentWireName, helperModelOrigin, str6, z2, z, bgError2, str, str2, str5, str3, str4, thinkingOverride, this.$termination);
                switch (WhenMappings.$EnumSwitchMapping$0[this.$finished.getState().ordinal()]) {
                    case SendReturnMode.PREF_SEND /* 1 */:
                        blockStatus = ToolBlockStatus.SUCCESS;
                        break;
                    case 2:
                        blockStatus = ToolBlockStatus.CANCELLED;
                        break;
                    case 3:
                        blockStatus = ToolBlockStatus.TIMEOUT;
                        break;
                    default:
                        blockStatus = ToolBlockStatus.FAILED;
                        break;
                }
                this.L$0 = json;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = null;
                this.L$8 = null;
                this.L$9 = null;
                this.L$10 = null;
                this.L$11 = null;
                this.L$12 = null;
                this.L$13 = null;
                this.L$14 = null;
                this.label = 3;
                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.this$0, this.$toolId, json, blockStatus, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                json2 = json;
                $result6 = $result4;
                chatViewModel = this.this$0;
                str9 = this.$toolId;
                if (this.$finished.getState() == AgentJobState.DONE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.L$0 = null;
                this.label = 4;
                if (chatViewModel.persistFinalDelegateResult(str9, json2, z3, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[delegate_task] BACKGROUND END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            case 3:
                $result6 = $result;
                json2 = (String) this.L$0;
                ResultKt.throwOnFailure($result6);
                chatViewModel = this.this$0;
                str9 = this.$toolId;
                if (this.$finished.getState() == AgentJobState.DONE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.L$0 = null;
                this.label = 4;
                if (chatViewModel.persistFinalDelegateResult(str9, json2, z3, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[delegate_task] BACKGROUND END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure($result);
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[delegate_task] BACKGROUND END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatViewModel$startBackgroundHelper$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$startBackgroundHelper$1$1$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ToolBlockStatus $blockStatus;
        final /* synthetic */ String $json;
        final /* synthetic */ String $toolId;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChatViewModel chatViewModel, String str, String str2, ToolBlockStatus toolBlockStatus, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chatViewModel;
            this.$toolId = str;
            this.$json = str2;
            this.$blockStatus = toolBlockStatus;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$toolId, this.$json, this.$blockStatus, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.this$0.writeDelegateBlock$app_githubDebug(this.$toolId, this.$json, this.$blockStatus);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
