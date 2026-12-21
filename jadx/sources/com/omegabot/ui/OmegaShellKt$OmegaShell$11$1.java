package com.omegabot.ui;

import androidx.compose.runtime.State;
import com.omegabot.core.Plan;
import com.omegabot.core.PlanStep;
import com.omegabot.core.StepStatus;
import com.openminis.app.mibot.queue.TaskRun;
import com.openminis.app.mibot.queue.TaskRunState;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaShellKt$OmegaShell$11$1", f = "OmegaShell.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OmegaShellKt$OmegaShell$11$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<List<Plan>> $plansForBadge$delegate;
    final /* synthetic */ State<List<TaskRun>> $runsForBadge$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OmegaShellKt$OmegaShell$11$1(State<? extends List<Plan>> state, State<? extends List<TaskRun>> state2, Continuation<? super OmegaShellKt$OmegaShell$11$1> continuation) {
        super(2, continuation);
        this.$plansForBadge$delegate = state;
        this.$runsForBadge$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaShellKt$OmegaShell$11$1(this.$plansForBadge$delegate, this.$runsForBadge$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaShellKt$OmegaShell$11$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int count$iv;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                int runs = 0;
                int i = 0;
                for (Plan p : OmegaShellKt.OmegaShell$lambda$38(this.$plansForBadge$delegate)) {
                    Iterable $this$count$iv = p.getSteps();
                    if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                        count$iv = 0;
                    } else {
                        count$iv = 0;
                        for (Object element$iv : $this$count$iv) {
                            PlanStep it = (PlanStep) element$iv;
                            if ((it.getStatus() == StepStatus.WAITING || it.getStatus() == StepStatus.FAILED) && (count$iv = count$iv + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i += count$iv;
                }
                int waiting = i;
                Iterable $this$count$iv2 = OmegaShellKt.OmegaShell$lambda$40(this.$runsForBadge$delegate);
                if (!($this$count$iv2 instanceof Collection) || !((Collection) $this$count$iv2).isEmpty()) {
                    int count$iv2 = 0;
                    for (Object element$iv2 : $this$count$iv2) {
                        TaskRun it2 = (TaskRun) element$iv2;
                        if ((it2.getState() == TaskRunState.HELD || it2.getState() == TaskRunState.FAILED) && (count$iv2 = count$iv2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    runs = count$iv2;
                }
                OmegaNavBadges.INSTANCE.set(1, waiting + runs);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
