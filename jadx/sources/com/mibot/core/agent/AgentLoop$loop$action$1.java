package com.mibot.core.agent;

import com.mibot.core.action.FollowUp;
import com.mibot.core.action.Presented;
import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.guard.OperationGuards;
import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.record.Redactor;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"com/mibot/core/agent/AgentLoop$loop$action$1", "Lcom/mibot/core/action/FollowUp;", "resolve", "Lcom/mibot/core/tool/ToolExecution;", "exec", "(Lcom/mibot/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "present", "Lcom/mibot/core/action/Presented;", "verdicts", "", "Lcom/mibot/core/guard/GuardVerdict;", "(Lcom/mibot/core/tool/ToolExecution;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refused", "", "content", "Lkotlinx/serialization/json/JsonObject;", "approve", "request", "Lcom/mibot/core/gate/ConfirmationRequest;", "(Lcom/mibot/core/gate/ConfirmationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentLoop$loop$action$1 implements FollowUp {
    final /* synthetic */ Ref.ObjectRef<String> $advice;
    final /* synthetic */ Ref.ObjectRef<String> $answered;
    final /* synthetic */ JsonObject $args;
    final /* synthetic */ Part.ToolCall $first;
    final /* synthetic */ OperationGuards $guards;
    final /* synthetic */ List<Message> $history;
    final /* synthetic */ Ref.LongRef $lastProgressVersion;
    final /* synthetic */ long $latencyMs;
    final /* synthetic */ Ref.ObjectRef<Place> $place;
    final /* synthetic */ long $repliedAtMs;
    final /* synthetic */ Ref.ObjectRef<ModelReply> $reply;
    final /* synthetic */ long $retryWaitMs;
    final /* synthetic */ TaskState.Running $running;
    final /* synthetic */ List<Part.ToolResult> $skipped;
    final /* synthetic */ int $step;
    final /* synthetic */ Ref.ObjectRef<StuckState> $stuck;
    final /* synthetic */ String $text;
    final /* synthetic */ String $tool;
    final /* synthetic */ Ref.ObjectRef<ChatModel> $used;
    final /* synthetic */ Verb $verb;
    final /* synthetic */ Ref.BooleanRef $waitsForUser;
    final /* synthetic */ AgentLoop this$0;

    AgentLoop$loop$action$1(Ref.BooleanRef $waitsForUser, AgentLoop $receiver, Part.ToolCall $first, int $step, TaskState.Running $running, String $text, String $tool, Ref.ObjectRef<ModelReply> objectRef, long $latencyMs, Ref.ObjectRef<ChatModel> objectRef2, long $retryWaitMs, long $repliedAtMs, Ref.ObjectRef<String> objectRef3, Verb $verb, JsonObject $args, Ref.ObjectRef<String> objectRef4, List<Message> list, List<Part.ToolResult> list2, OperationGuards $guards, Ref.ObjectRef<StuckState> objectRef5, Ref.ObjectRef<Place> objectRef6, Ref.LongRef $lastProgressVersion) {
        this.$waitsForUser = $waitsForUser;
        this.this$0 = $receiver;
        this.$first = $first;
        this.$step = $step;
        this.$running = $running;
        this.$text = $text;
        this.$tool = $tool;
        this.$reply = objectRef;
        this.$latencyMs = $latencyMs;
        this.$used = objectRef2;
        this.$retryWaitMs = $retryWaitMs;
        this.$repliedAtMs = $repliedAtMs;
        this.$answered = objectRef3;
        this.$verb = $verb;
        this.$args = $args;
        this.$advice = objectRef4;
        this.$history = list;
        this.$skipped = list2;
        this.$guards = $guards;
        this.$stuck = objectRef5;
        this.$place = objectRef6;
        this.$lastProgressVersion = $lastProgressVersion;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de  */
    /* JADX WARN: Code duplicated, block: B:36:0x0125  */
    /* JADX WARN: Code duplicated, block: B:39:0x0139  */
    /* JADX WARN: Code duplicated, block: B:40:0x013c  */
    /* JADX WARN: Code duplicated, block: B:42:0x013f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0166 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0167  */
    /* JADX WARN: Code duplicated, block: B:48:0x0189  */
    /* JADX WARN: Code duplicated, block: B:50:0x0192  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x01cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, com.mibot.core.tool.ToolExecution] */
    @Override // com.mibot.core.action.FollowUp
    public Object resolve(ToolExecution toolExecution, Continuation<? super ToolExecution> continuation) throws Throwable {
        AgentLoop$loop$action$1$resolve$1 agentLoop$loop$action$1$resolve$1;
        AgentLoop$loop$action$1 agentLoop$loop$action$1;
        Ref.ObjectRef objectRef;
        AgentLoop$loop$action$1 agentLoop$loop$action$2;
        Ref.ObjectRef objectRef2;
        boolean z;
        Outcome outcome;
        Outcome.Input input;
        Object obj;
        Ref.ObjectRef objectRef3;
        AgentLoop$loop$action$1 agentLoop$loop$action$3;
        AgentLoop$loop$action$1 agentLoop$loop$action$4;
        Ref.ObjectRef<String> objectRef4;
        Outcome.Input input2;
        Object objInput;
        Ref.ObjectRef objectRef5;
        Ref.ObjectRef<String> objectRef6;
        T t;
        Outcome outcome2;
        Outcome.Takeover takeover;
        Object objTakeover;
        Ref.ObjectRef objectRef7;
        T t2;
        ?? r0;
        if (continuation instanceof AgentLoop$loop$action$1$resolve$1) {
            agentLoop$loop$action$1$resolve$1 = (AgentLoop$loop$action$1$resolve$1) continuation;
            if ((agentLoop$loop$action$1$resolve$1.label & Integer.MIN_VALUE) != 0) {
                agentLoop$loop$action$1$resolve$1.label -= Integer.MIN_VALUE;
            } else {
                agentLoop$loop$action$1$resolve$1 = new AgentLoop$loop$action$1$resolve$1(this, continuation);
            }
        } else {
            agentLoop$loop$action$1$resolve$1 = new AgentLoop$loop$action$1$resolve$1(this, continuation);
        }
        Object obj2 = agentLoop$loop$action$1$resolve$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (agentLoop$loop$action$1$resolve$1.label) {
            case 0:
                ResultKt.throwOnFailure(obj2);
                agentLoop$loop$action$1 = this;
                objectRef = new Ref.ObjectRef();
                objectRef.element = toolExecution;
                Outcome outcome3 = ((ToolExecution) objectRef.element).getOutcome();
                Outcome.Confirm confirm = outcome3 instanceof Outcome.Confirm ? (Outcome.Confirm) outcome3 : null;
                if (confirm != null) {
                    AgentLoop agentLoop = agentLoop$loop$action$1.this$0;
                    int i = agentLoop$loop$action$1.$step;
                    TaskState.Running running = agentLoop$loop$action$1.$running;
                    agentLoop$loop$action$1$resolve$1.L$0 = agentLoop$loop$action$1;
                    agentLoop$loop$action$1$resolve$1.L$1 = objectRef;
                    agentLoop$loop$action$1$resolve$1.L$2 = objectRef;
                    agentLoop$loop$action$1$resolve$1.label = 1;
                    Object objConfirm = agentLoop.user.confirm(confirm, i, running, agentLoop$loop$action$1$resolve$1);
                    if (objConfirm == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                    t = objConfirm;
                    objectRef.element = t;
                    objectRef = objectRef2;
                    agentLoop$loop$action$2 = agentLoop$loop$action$1;
                } else {
                    agentLoop$loop$action$2 = agentLoop$loop$action$1;
                }
                Ref.BooleanRef booleanRef = agentLoop$loop$action$2.$waitsForUser;
                if (!(((ToolExecution) objectRef.element).getOutcome() instanceof Outcome.Input) || (((ToolExecution) objectRef.element).getOutcome() instanceof Outcome.Takeover)) {
                    z = true;
                } else {
                    z = false;
                }
                booleanRef.element = z;
                if (agentLoop$loop$action$2.$waitsForUser.element) {
                    AgentLoop.loop$recordReply(agentLoop$loop$action$2.this$0, agentLoop$loop$action$2.$step, agentLoop$loop$action$2.$text, agentLoop$loop$action$2.$tool, agentLoop$loop$action$2.$reply, agentLoop$loop$action$2.$latencyMs, agentLoop$loop$action$2.$used, agentLoop$loop$action$2.$retryWaitMs, agentLoop$loop$action$2.$repliedAtMs, Redactor.INSTANCE.args(agentLoop$loop$action$2.this$0.tools.verb(agentLoop$loop$action$2.$first.getName()), agentLoop$loop$action$2.$first.getArgsJson(), true));
                }
                outcome = ((ToolExecution) objectRef.element).getOutcome();
                if (outcome instanceof Outcome.Input) {
                    input = (Outcome.Input) outcome;
                } else {
                    input = null;
                }
                if (input != null) {
                    agentLoop$loop$action$4 = agentLoop$loop$action$2;
                    AgentLoop agentLoop2 = agentLoop$loop$action$4.this$0;
                    TaskState.Running running2 = agentLoop$loop$action$4.$running;
                    objectRef4 = agentLoop$loop$action$4.$answered;
                    input2 = input;
                    agentLoop$loop$action$1$resolve$1.L$0 = agentLoop$loop$action$4;
                    agentLoop$loop$action$1$resolve$1.L$1 = objectRef;
                    agentLoop$loop$action$1$resolve$1.L$2 = objectRef4;
                    agentLoop$loop$action$1$resolve$1.L$3 = input2;
                    agentLoop$loop$action$1$resolve$1.L$4 = objectRef;
                    agentLoop$loop$action$1$resolve$1.label = 2;
                    objInput = agentLoop2.user.input(input2, running2, agentLoop$loop$action$1$resolve$1);
                    obj = coroutine_suspended;
                    if (objInput == obj) {
                        agentLoop$loop$action$1$resolve$1 = agentLoop$loop$action$1$resolve$1;
                        return obj;
                    }
                    agentLoop$loop$action$1$resolve$1 = agentLoop$loop$action$1$resolve$1;
                    objectRef5 = objectRef;
                    agentLoop$loop$action$3 = agentLoop$loop$action$4;
                    objectRef6 = objectRef4;
                    t2 = objInput;
                    objectRef.element = t2;
                    if (Intrinsics.areEqual(((ToolExecution) objectRef5.element).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                        objectRef6.element = input2.getPrompt();
                    }
                    objectRef3 = objectRef5;
                } else {
                    obj = coroutine_suspended;
                    agentLoop$loop$action$1$resolve$1 = agentLoop$loop$action$1$resolve$1;
                    objectRef3 = objectRef;
                    agentLoop$loop$action$3 = agentLoop$loop$action$2;
                }
                outcome2 = ((ToolExecution) objectRef3.element).getOutcome();
                if (outcome2 instanceof Outcome.Takeover) {
                    takeover = (Outcome.Takeover) outcome2;
                } else {
                    takeover = null;
                }
                if (takeover != null) {
                    AgentLoop agentLoop3 = agentLoop$loop$action$3.this$0;
                    TaskState.Running running3 = agentLoop$loop$action$3.$running;
                    agentLoop$loop$action$1$resolve$1.L$0 = objectRef3;
                    agentLoop$loop$action$1$resolve$1.L$1 = objectRef3;
                    agentLoop$loop$action$1$resolve$1.L$2 = null;
                    agentLoop$loop$action$1$resolve$1.L$3 = null;
                    agentLoop$loop$action$1$resolve$1.L$4 = null;
                    agentLoop$loop$action$1$resolve$1.label = 3;
                    objTakeover = agentLoop3.user.takeover(takeover, running3, agentLoop$loop$action$1$resolve$1);
                    if (objTakeover == obj) {
                        return obj;
                    }
                    objectRef7 = objectRef3;
                    r0 = (ToolExecution) objTakeover;
                    if (r0 == 0) {
                        return null;
                    }
                    objectRef3.element = r0;
                    objectRef3 = objectRef7;
                }
                return objectRef3.element;
            case 1:
                objectRef = (Ref.ObjectRef) agentLoop$loop$action$1$resolve$1.L$2;
                objectRef2 = (Ref.ObjectRef) agentLoop$loop$action$1$resolve$1.L$1;
                agentLoop$loop$action$1 = (AgentLoop$loop$action$1) agentLoop$loop$action$1$resolve$1.L$0;
                ResultKt.throwOnFailure(obj2);
                t = obj2;
                objectRef.element = t;
                objectRef = objectRef2;
                agentLoop$loop$action$2 = agentLoop$loop$action$1;
                Ref.BooleanRef booleanRef2 = agentLoop$loop$action$2.$waitsForUser;
                if (((ToolExecution) objectRef.element).getOutcome() instanceof Outcome.Input) {
                    z = true;
                } else {
                    z = true;
                }
                booleanRef2.element = z;
                if (agentLoop$loop$action$2.$waitsForUser.element) {
                    AgentLoop.loop$recordReply(agentLoop$loop$action$2.this$0, agentLoop$loop$action$2.$step, agentLoop$loop$action$2.$text, agentLoop$loop$action$2.$tool, agentLoop$loop$action$2.$reply, agentLoop$loop$action$2.$latencyMs, agentLoop$loop$action$2.$used, agentLoop$loop$action$2.$retryWaitMs, agentLoop$loop$action$2.$repliedAtMs, Redactor.INSTANCE.args(agentLoop$loop$action$2.this$0.tools.verb(agentLoop$loop$action$2.$first.getName()), agentLoop$loop$action$2.$first.getArgsJson(), true));
                }
                outcome = ((ToolExecution) objectRef.element).getOutcome();
                if (outcome instanceof Outcome.Input) {
                    input = (Outcome.Input) outcome;
                } else {
                    input = null;
                }
                if (input != null) {
                    agentLoop$loop$action$4 = agentLoop$loop$action$2;
                    AgentLoop agentLoop4 = agentLoop$loop$action$4.this$0;
                    TaskState.Running running4 = agentLoop$loop$action$4.$running;
                    objectRef4 = agentLoop$loop$action$4.$answered;
                    input2 = input;
                    agentLoop$loop$action$1$resolve$1.L$0 = agentLoop$loop$action$4;
                    agentLoop$loop$action$1$resolve$1.L$1 = objectRef;
                    agentLoop$loop$action$1$resolve$1.L$2 = objectRef4;
                    agentLoop$loop$action$1$resolve$1.L$3 = input2;
                    agentLoop$loop$action$1$resolve$1.L$4 = objectRef;
                    agentLoop$loop$action$1$resolve$1.label = 2;
                    objInput = agentLoop4.user.input(input2, running4, agentLoop$loop$action$1$resolve$1);
                    obj = coroutine_suspended;
                    if (objInput == obj) {
                        agentLoop$loop$action$1$resolve$1 = agentLoop$loop$action$1$resolve$1;
                        return obj;
                    }
                    agentLoop$loop$action$1$resolve$1 = agentLoop$loop$action$1$resolve$1;
                    objectRef5 = objectRef;
                    agentLoop$loop$action$3 = agentLoop$loop$action$4;
                    objectRef6 = objectRef4;
                    t2 = objInput;
                    objectRef.element = t2;
                    if (Intrinsics.areEqual(((ToolExecution) objectRef5.element).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                        objectRef6.element = input2.getPrompt();
                    }
                    objectRef3 = objectRef5;
                } else {
                    obj = coroutine_suspended;
                    agentLoop$loop$action$1$resolve$1 = agentLoop$loop$action$1$resolve$1;
                    objectRef3 = objectRef;
                    agentLoop$loop$action$3 = agentLoop$loop$action$2;
                }
                outcome2 = ((ToolExecution) objectRef3.element).getOutcome();
                if (outcome2 instanceof Outcome.Takeover) {
                    takeover = (Outcome.Takeover) outcome2;
                } else {
                    takeover = null;
                }
                if (takeover != null) {
                    AgentLoop agentLoop5 = agentLoop$loop$action$3.this$0;
                    TaskState.Running running5 = agentLoop$loop$action$3.$running;
                    agentLoop$loop$action$1$resolve$1.L$0 = objectRef3;
                    agentLoop$loop$action$1$resolve$1.L$1 = objectRef3;
                    agentLoop$loop$action$1$resolve$1.L$2 = null;
                    agentLoop$loop$action$1$resolve$1.L$3 = null;
                    agentLoop$loop$action$1$resolve$1.L$4 = null;
                    agentLoop$loop$action$1$resolve$1.label = 3;
                    objTakeover = agentLoop5.user.takeover(takeover, running5, agentLoop$loop$action$1$resolve$1);
                    if (objTakeover == obj) {
                        return obj;
                    }
                    objectRef7 = objectRef3;
                    r0 = (ToolExecution) objTakeover;
                    if (r0 == 0) {
                        return null;
                    }
                    objectRef3.element = r0;
                    objectRef3 = objectRef7;
                }
                return objectRef3.element;
            case 2:
                objectRef = (Ref.ObjectRef) agentLoop$loop$action$1$resolve$1.L$4;
                input2 = (Outcome.Input) agentLoop$loop$action$1$resolve$1.L$3;
                objectRef6 = (Ref.ObjectRef) agentLoop$loop$action$1$resolve$1.L$2;
                objectRef5 = (Ref.ObjectRef) agentLoop$loop$action$1$resolve$1.L$1;
                agentLoop$loop$action$3 = (AgentLoop$loop$action$1) agentLoop$loop$action$1$resolve$1.L$0;
                ResultKt.throwOnFailure(obj2);
                t2 = obj2;
                obj = coroutine_suspended;
                objectRef.element = t2;
                if (Intrinsics.areEqual(((ToolExecution) objectRef5.element).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    objectRef6.element = input2.getPrompt();
                }
                objectRef3 = objectRef5;
                outcome2 = ((ToolExecution) objectRef3.element).getOutcome();
                if (outcome2 instanceof Outcome.Takeover) {
                    takeover = (Outcome.Takeover) outcome2;
                } else {
                    takeover = null;
                }
                if (takeover != null) {
                    AgentLoop agentLoop6 = agentLoop$loop$action$3.this$0;
                    TaskState.Running running6 = agentLoop$loop$action$3.$running;
                    agentLoop$loop$action$1$resolve$1.L$0 = objectRef3;
                    agentLoop$loop$action$1$resolve$1.L$1 = objectRef3;
                    agentLoop$loop$action$1$resolve$1.L$2 = null;
                    agentLoop$loop$action$1$resolve$1.L$3 = null;
                    agentLoop$loop$action$1$resolve$1.L$4 = null;
                    agentLoop$loop$action$1$resolve$1.label = 3;
                    objTakeover = agentLoop6.user.takeover(takeover, running6, agentLoop$loop$action$1$resolve$1);
                    if (objTakeover == obj) {
                        return obj;
                    }
                    objectRef7 = objectRef3;
                    r0 = (ToolExecution) objTakeover;
                    if (r0 == 0) {
                        return null;
                    }
                    objectRef3.element = r0;
                    objectRef3 = objectRef7;
                }
                return objectRef3.element;
            case 3:
                objectRef3 = (Ref.ObjectRef) agentLoop$loop$action$1$resolve$1.L$1;
                objectRef7 = (Ref.ObjectRef) agentLoop$loop$action$1$resolve$1.L$0;
                ResultKt.throwOnFailure(obj2);
                objTakeover = obj2;
                r0 = (ToolExecution) objTakeover;
                if (r0 == 0) {
                    return null;
                }
                objectRef3.element = r0;
                objectRef3 = objectRef7;
                return objectRef3.element;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    @Override // com.mibot.core.action.FollowUp
    public Object present(ToolExecution exec, List<GuardVerdict> list, Continuation<? super Presented> continuation) {
        Map mapMapOf;
        Map mapEmptyMap;
        JsonObject content;
        this.$advice.element = AgentLoop.loop$stuckAdvice(this.$guards, this.$stuck, this.$place, this.$lastProgressVersion, list, StuckAdvice.INSTANCE.typedText(this.$verb, this.$args, exec.getContent()));
        if (list.isEmpty() && this.$advice.element == null) {
            content = exec.getContent();
        } else {
            JsonObject content2 = exec.getContent();
            if (list.isEmpty()) {
                mapMapOf = MapsKt.emptyMap();
            } else {
                List<GuardVerdict> $this$map$iv = list;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    destination$iv$iv.add(((GuardVerdict) item$iv$iv).toJson());
                }
                mapMapOf = MapsKt.mapOf(TuplesKt.to("guard", new JsonArray((List) destination$iv$iv)));
            }
            Map mapPlus = MapsKt.plus(content2, mapMapOf);
            String it = this.$advice.element;
            if (it == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to("advice", JsonElementKt.JsonPrimitive(it)))) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            content = new JsonObject(MapsKt.plus(mapPlus, mapEmptyMap));
        }
        Object obj = exec.getContent().get("ok");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        boolean isError = jsonPrimitive != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(false)) : false;
        List<Message> list2 = this.$history;
        Role role = Role.Tool;
        String id = this.$first.getId();
        String string = content.toString();
        Iterable $this$map$iv2 = exec.getObservations();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            destination$iv$iv2.add(ObservationKt.getTag((Observation) item$iv$iv2));
        }
        list2.add(new Message(role, CollectionsKt.plus((Collection) CollectionsKt.listOf(new Part.ToolResult(id, string, isError, (List) destination$iv$iv2)), (Iterable) this.$skipped), Author.Mika));
        Object obj2 = exec.getContent().get("secret");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        boolean secret = !(jsonPrimitive2 != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive2), Boxing.boxBoolean(false)) : false);
        if (!this.$waitsForUser.element) {
            AgentLoop.loop$recordReply(this.this$0, this.$step, this.$text, this.$tool, this.$reply, this.$latencyMs, this.$used, this.$retryWaitMs, this.$repliedAtMs, Redactor.INSTANCE.args(this.this$0.tools.verb(this.$first.getName()), this.$first.getArgsJson(), secret));
        }
        return new Presented(exec, content);
    }

    @Override // com.mibot.core.action.FollowUp
    public void refused(JsonObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.$history.add(new Message(Role.Tool, CollectionsKt.plus((Collection) CollectionsKt.listOf(new Part.ToolResult(this.$first.getId(), content.toString(), true, (List) null, 8, (DefaultConstructorMarker) null)), (Iterable) this.$skipped), Author.Mika));
        AgentLoop.loop$recordReply(this.this$0, this.$step, this.$text, this.$tool, this.$reply, this.$latencyMs, this.$used, this.$retryWaitMs, this.$repliedAtMs, Redactor.INSTANCE.args(this.this$0.tools.verb(this.$first.getName()), this.$first.getArgsJson(), true));
    }

    @Override // com.mibot.core.action.FollowUp
    public Object approve(ConfirmationRequest request, Continuation<? super ToolExecution> continuation) {
        return this.this$0.user.confirm(new Outcome.Confirm(request, request.getApp()), this.$step, this.$running, continuation);
    }
}
