package com.omegabot.ui;

import android.content.Context;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.omegabot.core.OmegaPlanner;
import com.omegabot.core.Plan;
import com.omegabot.core.PlanStep;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaScreensKt$OmegaPlanScreen$2$1$7$1$2$1$1", f = "OmegaScreens.kt", i = {}, l = {473}, m = "invokeSuspend", n = {}, s = {})
final class OmegaScreensKt$OmegaPlanScreen$2$1$7$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ SnapshotStateList<PlanStep> $edit;
    final /* synthetic */ Plan $plan;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaScreensKt$OmegaPlanScreen$2$1$7$1$2$1$1(Context context, Plan plan, SnapshotStateList<PlanStep> snapshotStateList, Continuation<? super OmegaScreensKt$OmegaPlanScreen$2$1$7$1$2$1$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$plan = plan;
        this.$edit = snapshotStateList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaScreensKt$OmegaPlanScreen$2$1$7$1$2$1$1(this.$ctx, this.$plan, this.$edit, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaScreensKt$OmegaPlanScreen$2$1$7$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                OmegaPlanner.INSTANCE.editSteps(this.$ctx, this.$plan.getId(), this.$edit.toList());
                this.label = 1;
                if (OmegaPlanner.INSTANCE.replan(this.$ctx, this.$plan.getId(), "用户要求修改", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
