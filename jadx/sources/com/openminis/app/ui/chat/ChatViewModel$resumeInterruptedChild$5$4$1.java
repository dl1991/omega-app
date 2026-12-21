package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.jobs.AgentJobState;
import com.openminis.app.agent.jobs.HelperModelOrigin;
import com.openminis.app.agent.jobs.HelperModelTier;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.agent.jobs.SubAgentTermination;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.model.SubAgentDefinition;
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
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$resumeInterruptedChild$5$4$1", f = "ChatViewModel.kt", i = {2}, l = {2816, 2829, 2838, 2839}, m = "invokeSuspend", n = {"json"}, s = {"L$0"})
final class ChatViewModel$resumeInterruptedChild$5$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $childId;
    final /* synthetic */ ChatViewModel $childVm;
    final /* synthetic */ AgentJob $finished;
    final /* synthetic */ HelperRunner $hr;
    final /* synthetic */ AgentJobRegistry $registry;
    final /* synthetic */ SubAgentDefinition $subAgent;
    final /* synthetic */ SubAgentTermination $termination;
    final /* synthetic */ Ref.ObjectRef<String> $toolId;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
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
    ChatViewModel$resumeInterruptedChild$5$4$1(HelperRunner helperRunner, ChatViewModel chatViewModel, String str, AgentJobRegistry agentJobRegistry, AgentJob agentJob, SubAgentTermination subAgentTermination, ChatViewModel chatViewModel2, SubAgentDefinition subAgentDefinition, Ref.ObjectRef<String> objectRef, Continuation<? super ChatViewModel$resumeInterruptedChild$5$4$1> continuation) {
        super(2, continuation);
        this.$hr = helperRunner;
        this.this$0 = chatViewModel;
        this.$childId = str;
        this.$registry = agentJobRegistry;
        this.$finished = agentJob;
        this.$termination = subAgentTermination;
        this.$childVm = chatViewModel2;
        this.$subAgent = subAgentDefinition;
        this.$toolId = objectRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatViewModel$resumeInterruptedChild$5$4$1(this.$hr, this.this$0, this.$childId, this.$registry, this.$finished, this.$termination, this.$childVm, this.$subAgent, this.$toolId, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:19:0x0125  */
    /* JADX WARN: Code duplicated, block: B:20:0x012a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0148  */
    /* JADX WARN: Code duplicated, block: B:28:0x0169  */
    /* JADX WARN: Code duplicated, block: B:31:0x0186 A[LOOP:0: B:26:0x0163->B:31:0x0186, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0190  */
    /* JADX WARN: Code duplicated, block: B:36:0x0195  */
    /* JADX WARN: Code duplicated, block: B:39:0x01df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x0202  */
    /* JADX WARN: Code duplicated, block: B:49:0x0208  */
    /* JADX WARN: Code duplicated, block: B:50:0x020f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0246  */
    /* JADX WARN: Code duplicated, block: B:54:0x024b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0250  */
    /* JADX WARN: Code duplicated, block: B:56:0x0255  */
    /* JADX WARN: Code duplicated, block: B:59:0x0299 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x02bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x02be  */
    /* JADX WARN: Code duplicated, block: B:70:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0183 A[SYNTHETIC] */
    public final Object invokeSuspend(Object $result) {
        Object $result2;
        Object $result3;
        HelperRunner helperRunner;
        String summary;
        String result;
        String strReportedStatus;
        HelperRunner helperRunner2;
        String str;
        HelperModelTier helperModelTier;
        int turns;
        Long elapsedMs;
        long jLongValue;
        String str2;
        String id;
        String name;
        Object $result4;
        ListIterator iterator$iv;
        Object obj;
        ChatMessage chatMessage;
        String error;
        String str3;
        Object $result5;
        Object $result6;
        String str4;
        HelperRunner helperRunner3;
        String str5;
        HelperModelTier helperModelTier2;
        String str6;
        String str7;
        String str8;
        String str9;
        int i;
        String str10;
        String str11;
        String str12;
        String str13;
        int i2;
        Object element$iv;
        ChatMessage it;
        ListIterator iterator$iv2;
        boolean z;
        boolean z2;
        ChatSessionEntity chatSessionEntity;
        String thinkingOverride;
        Object $result7;
        String json;
        ToolBlockStatus blockStatus;
        ChatViewModel chatViewModel;
        String str14;
        boolean z3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HelperRunner helperRunner4 = this.$hr;
                this.L$0 = helperRunner4;
                this.label = 1;
                Object objLoadMessages = this.this$0.chatRepository.getDao$app_githubDebug().loadMessages(this.$childId, (Continuation) this);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result2 = $result;
                $result3 = objLoadMessages;
                helperRunner = helperRunner4;
                HelperRunner.ChildRunFacts facts = helperRunner.childRunFacts((List) $result3);
                summary = this.$hr.runSummaryLine(facts.getToolNames(), facts.getTurns(), facts.getInput(), facts.getOutput(), facts.getCacheRead());
                this.$registry.setSummaryLine(this.$finished.getId(), summary);
                result = this.$finished.getResultText();
                if (result == null) {
                    result = "";
                }
                strReportedStatus = this.$hr.reportedStatus(this.$hr.statusWord(this.$finished.getState()), result, this.$termination);
                helperRunner2 = this.$hr;
                str = (String) this.$childVm.getModelName().getValue();
                helperModelTier = HelperModelTier.PRIMARY;
                turns = facts.getTurns();
                elapsedMs = this.$finished.getElapsedMs();
                if (elapsedMs != null) {
                    jLongValue = elapsedMs.longValue();
                } else {
                    jLongValue = 0;
                }
                str2 = this.$childId;
                id = this.$finished.getId();
                name = this.$subAgent.getName();
                $result4 = $result2;
                if (this.$subAgent.isBuiltIn()) {
                    name = null;
                }
                List $this$lastOrNull$iv = (List) this.$childVm.getMessages().getValue();
                iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
                while (true) {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                        it = (ChatMessage) element$iv;
                        iterator$iv2 = iterator$iv;
                        if (Intrinsics.areEqual(it.getRole(), "assistant")) {
                            obj = element$iv;
                        } else {
                            iterator$iv = iterator$iv2;
                        }
                    } else {
                        obj = null;
                    }
                }
                chatMessage = (ChatMessage) obj;
                if (chatMessage != null) {
                    error = chatMessage.getError();
                } else {
                    error = null;
                }
                this.L$0 = helperRunner2;
                this.L$1 = strReportedStatus;
                this.L$2 = result;
                this.L$3 = str;
                this.L$4 = helperModelTier;
                this.L$5 = "";
                this.L$6 = str2;
                this.L$7 = id;
                this.L$8 = summary;
                this.L$9 = "new turn in this conversation";
                this.L$10 = name;
                this.L$11 = error;
                this.I$0 = turns;
                this.J$0 = jLongValue;
                str3 = error;
                this.I$1 = 0;
                this.I$2 = 1;
                this.label = 2;
                $result5 = this.this$0.chatRepository.getSession(this.$childId, (Continuation) this);
                coroutine_suspended = coroutine_suspended;
                if ($result5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result6 = $result4;
                str4 = result;
                helperRunner3 = helperRunner2;
                str5 = str;
                helperModelTier2 = helperModelTier;
                str6 = str3;
                str7 = "";
                str8 = strReportedStatus;
                str9 = name;
                i = 0;
                str10 = id;
                str11 = str2;
                str12 = "new turn in this conversation";
                str13 = summary;
                i2 = 1;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i2 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                chatSessionEntity = (ChatSessionEntity) $result5;
                if (chatSessionEntity != null) {
                    thinkingOverride = chatSessionEntity.getThinkingOverride();
                } else {
                    thinkingOverride = null;
                }
                $result7 = null;
                json = HelperRunner.resultJson$default(helperRunner3, str8, str4, str5, helperModelTier2, str7, turns, jLongValue, str11, str10, str13, str12, str9, (HelperModelOrigin) null, (String) null, z, z2, str6, (String) null, (String) null, (String) null, (String) null, (String) null, thinkingOverride, this.$termination, 4091904, (Object) null);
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
                this.label = 3;
                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.this$0, this.$toolId, json, blockStatus, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatViewModel = this.this$0;
                str14 = (String) this.$toolId.element;
                if (this.$finished.getState() == AgentJobState.DONE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.L$0 = $result7;
                this.label = 4;
                if (chatViewModel.persistFinalDelegateResult(str14, json, z3, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[subagent_task] RESUME END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            case SendReturnMode.PREF_SEND /* 1 */:
                $result3 = $result;
                HelperRunner helperRunner5 = (HelperRunner) this.L$0;
                ResultKt.throwOnFailure($result3);
                helperRunner = helperRunner5;
                $result2 = $result3;
                HelperRunner.ChildRunFacts facts2 = helperRunner.childRunFacts((List) $result3);
                summary = this.$hr.runSummaryLine(facts2.getToolNames(), facts2.getTurns(), facts2.getInput(), facts2.getOutput(), facts2.getCacheRead());
                this.$registry.setSummaryLine(this.$finished.getId(), summary);
                result = this.$finished.getResultText();
                if (result == null) {
                    result = "";
                }
                strReportedStatus = this.$hr.reportedStatus(this.$hr.statusWord(this.$finished.getState()), result, this.$termination);
                helperRunner2 = this.$hr;
                str = (String) this.$childVm.getModelName().getValue();
                helperModelTier = HelperModelTier.PRIMARY;
                turns = facts2.getTurns();
                elapsedMs = this.$finished.getElapsedMs();
                if (elapsedMs != null) {
                    jLongValue = elapsedMs.longValue();
                } else {
                    jLongValue = 0;
                }
                str2 = this.$childId;
                id = this.$finished.getId();
                name = this.$subAgent.getName();
                $result4 = $result2;
                if (this.$subAgent.isBuiltIn()) {
                    name = null;
                }
                List $this$lastOrNull$iv2 = (List) this.$childVm.getMessages().getValue();
                iterator$iv = $this$lastOrNull$iv2.listIterator($this$lastOrNull$iv2.size());
                while (true) {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                        it = (ChatMessage) element$iv;
                        iterator$iv2 = iterator$iv;
                        if (Intrinsics.areEqual(it.getRole(), "assistant")) {
                            obj = element$iv;
                        } else {
                            iterator$iv = iterator$iv2;
                        }
                    } else {
                        obj = null;
                    }
                }
                chatMessage = (ChatMessage) obj;
                if (chatMessage != null) {
                    error = chatMessage.getError();
                } else {
                    error = null;
                }
                this.L$0 = helperRunner2;
                this.L$1 = strReportedStatus;
                this.L$2 = result;
                this.L$3 = str;
                this.L$4 = helperModelTier;
                this.L$5 = "";
                this.L$6 = str2;
                this.L$7 = id;
                this.L$8 = summary;
                this.L$9 = "new turn in this conversation";
                this.L$10 = name;
                this.L$11 = error;
                this.I$0 = turns;
                this.J$0 = jLongValue;
                str3 = error;
                this.I$1 = 0;
                this.I$2 = 1;
                this.label = 2;
                $result5 = this.this$0.chatRepository.getSession(this.$childId, (Continuation) this);
                coroutine_suspended = coroutine_suspended;
                if ($result5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result6 = $result4;
                str4 = result;
                helperRunner3 = helperRunner2;
                str5 = str;
                helperModelTier2 = helperModelTier;
                str6 = str3;
                str7 = "";
                str8 = strReportedStatus;
                str9 = name;
                i = 0;
                str10 = id;
                str11 = str2;
                str12 = "new turn in this conversation";
                str13 = summary;
                i2 = 1;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i2 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                chatSessionEntity = (ChatSessionEntity) $result5;
                if (chatSessionEntity != null) {
                    thinkingOverride = chatSessionEntity.getThinkingOverride();
                } else {
                    thinkingOverride = null;
                }
                $result7 = null;
                json = HelperRunner.resultJson$default(helperRunner3, str8, str4, str5, helperModelTier2, str7, turns, jLongValue, str11, str10, str13, str12, str9, (HelperModelOrigin) null, (String) null, z, z2, str6, (String) null, (String) null, (String) null, (String) null, (String) null, thinkingOverride, this.$termination, 4091904, (Object) null);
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
                this.label = 3;
                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.this$0, this.$toolId, json, blockStatus, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatViewModel = this.this$0;
                str14 = (String) this.$toolId.element;
                if (this.$finished.getState() == AgentJobState.DONE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.L$0 = $result7;
                this.label = 4;
                if (chatViewModel.persistFinalDelegateResult(str14, json, z3, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[subagent_task] RESUME END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            case 2:
                $result5 = $result;
                int i3 = this.I$2;
                int i4 = this.I$1;
                long j = this.J$0;
                int i5 = this.I$0;
                String str15 = (String) this.L$11;
                String str16 = (String) this.L$10;
                String str17 = (String) this.L$9;
                String str18 = (String) this.L$8;
                String str19 = (String) this.L$7;
                String str20 = (String) this.L$6;
                String str21 = (String) this.L$5;
                HelperModelTier helperModelTier3 = (HelperModelTier) this.L$4;
                String str22 = (String) this.L$3;
                str4 = (String) this.L$2;
                String str23 = (String) this.L$1;
                HelperRunner helperRunner6 = (HelperRunner) this.L$0;
                ResultKt.throwOnFailure($result5);
                str6 = str15;
                str9 = str16;
                str7 = str21;
                turns = i5;
                helperModelTier2 = helperModelTier3;
                i2 = i3;
                helperRunner3 = helperRunner6;
                $result6 = $result5;
                i = i4;
                str5 = str22;
                str8 = str23;
                str12 = str17;
                str13 = str18;
                jLongValue = j;
                str10 = str19;
                str11 = str20;
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i2 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                chatSessionEntity = (ChatSessionEntity) $result5;
                if (chatSessionEntity != null) {
                    thinkingOverride = chatSessionEntity.getThinkingOverride();
                } else {
                    thinkingOverride = null;
                }
                $result7 = null;
                json = HelperRunner.resultJson$default(helperRunner3, str8, str4, str5, helperModelTier2, str7, turns, jLongValue, str11, str10, str13, str12, str9, (HelperModelOrigin) null, (String) null, z, z2, str6, (String) null, (String) null, (String) null, (String) null, (String) null, thinkingOverride, this.$termination, 4091904, (Object) null);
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
                this.label = 3;
                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.this$0, this.$toolId, json, blockStatus, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatViewModel = this.this$0;
                str14 = (String) this.$toolId.element;
                if (this.$finished.getState() == AgentJobState.DONE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.L$0 = $result7;
                this.label = 4;
                if (chatViewModel.persistFinalDelegateResult(str14, json, z3, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[subagent_task] RESUME END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            case 3:
                json = (String) this.L$0;
                ResultKt.throwOnFailure($result);
                $result6 = $result;
                $result7 = null;
                chatViewModel = this.this$0;
                str14 = (String) this.$toolId.element;
                if (this.$finished.getState() == AgentJobState.DONE) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.L$0 = $result7;
                this.label = 4;
                if (chatViewModel.persistFinalDelegateResult(str14, json, z3, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[subagent_task] RESUME END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure($result);
                AppLogger.INSTANCE.info(ChatViewModel.TAG, "[subagent_task] RESUME END job=" + StringsKt.take(this.$finished.getId(), 8) + " state=" + this.$finished.getState().getWire());
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatViewModel$resumeInterruptedChild$5$4$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$resumeInterruptedChild$5$4$1$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ToolBlockStatus $blockStatus;
        final /* synthetic */ String $json;
        final /* synthetic */ Ref.ObjectRef<String> $toolId;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChatViewModel chatViewModel, Ref.ObjectRef<String> objectRef, String str, ToolBlockStatus toolBlockStatus, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chatViewModel;
            this.$toolId = objectRef;
            this.$json = str;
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
                    this.this$0.writeDelegateBlock$app_githubDebug((String) this.$toolId.element, this.$json, this.$blockStatus);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
