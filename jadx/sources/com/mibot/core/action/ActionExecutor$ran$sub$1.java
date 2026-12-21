package com.mibot.core.action;

import com.mibot.core.guard.GuardScope;
import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.model.Part;
import com.mibot.core.tool.SubActions;
import com.mibot.core.tool.ToolExecution;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: ActionExecutor.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ActionExecutor$ran$sub$1 implements SubActions {
    final /* synthetic */ Origin.Script $script;
    final /* synthetic */ List<GuardVerdict> $subVerdicts;
    final /* synthetic */ GuardScope $window;
    final /* synthetic */ ActionExecutor this$0;

    ActionExecutor$ran$sub$1(ActionExecutor actionExecutor, Origin.Script script, GuardScope guardScope, List<GuardVerdict> list) {
        this.this$0 = actionExecutor;
        this.$script = script;
        this.$window = guardScope;
        this.$subVerdicts = list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.tool.SubActions
    public final Object run(Part.ToolCall c, Continuation<? super ToolExecution> continuation) {
        ActionExecutor$ran$sub$1$run$1 actionExecutor$ran$sub$1$run$1;
        ActionExecutor$ran$sub$1 actionExecutor$ran$sub$1;
        Object objRun;
        if (continuation instanceof ActionExecutor$ran$sub$1$run$1) {
            actionExecutor$ran$sub$1$run$1 = (ActionExecutor$ran$sub$1$run$1) continuation;
            if ((actionExecutor$ran$sub$1$run$1.label & Integer.MIN_VALUE) != 0) {
                actionExecutor$ran$sub$1$run$1.label -= Integer.MIN_VALUE;
            } else {
                actionExecutor$ran$sub$1$run$1 = new ActionExecutor$ran$sub$1$run$1(this, continuation);
            }
        } else {
            actionExecutor$ran$sub$1$run$1 = new ActionExecutor$ran$sub$1$run$1(this, continuation);
        }
        Object $result = actionExecutor$ran$sub$1$run$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (actionExecutor$ran$sub$1$run$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                actionExecutor$ran$sub$1 = this;
                ActionExecutor actionExecutor = actionExecutor$ran$sub$1.this$0;
                Origin.Script script = actionExecutor$ran$sub$1.$script;
                FollowUp none = FollowUp.INSTANCE.getNONE();
                GuardScope guardScope = actionExecutor$ran$sub$1.$window;
                actionExecutor$ran$sub$1$run$1.L$0 = actionExecutor$ran$sub$1;
                actionExecutor$ran$sub$1$run$1.label = 1;
                objRun = actionExecutor.run(c, script, none, guardScope, actionExecutor$ran$sub$1$run$1);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ActionExecutor$ran$sub$1 actionExecutor$ran$sub$2 = (ActionExecutor$ran$sub$1) actionExecutor$ran$sub$1$run$1.L$0;
                ResultKt.throwOnFailure($result);
                actionExecutor$ran$sub$1 = actionExecutor$ran$sub$2;
                objRun = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ActionOutcome o = (ActionOutcome) objRun;
        CollectionsKt.addAll(actionExecutor$ran$sub$1.$subVerdicts, o.getBefore());
        if (o instanceof ActionOutcome.Ran) {
            CollectionsKt.addAll(actionExecutor$ran$sub$1.$subVerdicts, ((ActionOutcome.Ran) o).getAfter());
        }
        return ActionOutcomeKt.execution(o);
    }
}
