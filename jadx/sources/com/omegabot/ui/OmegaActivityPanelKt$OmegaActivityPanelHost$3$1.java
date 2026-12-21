package com.omegabot.ui;

import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.omegabot.core.OmegaActivityFeed;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OmegaActivityPanel.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaActivityPanelKt$OmegaActivityPanelHost$3$1", f = "OmegaActivityPanel.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
final class OmegaActivityPanelKt$OmegaActivityPanelHost$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $active;
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ MutableLongState $now$delegate;
    final /* synthetic */ MutableLongState $startedAt$delegate;
    final /* synthetic */ State<List<OmegaActivityFeed.Step>> $steps$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OmegaActivityPanelKt$OmegaActivityPanelHost$3$1(boolean z, State<? extends List<OmegaActivityFeed.Step>> state, MutableLongState mutableLongState, MutableLongState mutableLongState2, MutableState<Boolean> mutableState, Continuation<? super OmegaActivityPanelKt$OmegaActivityPanelHost$3$1> continuation) {
        super(2, continuation);
        this.$active = z;
        this.$steps$delegate = state;
        this.$startedAt$delegate = mutableLongState;
        this.$now$delegate = mutableLongState2;
        this.$expanded$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaActivityPanelKt$OmegaActivityPanelHost$3$1(this.$active, this.$steps$delegate, this.$startedAt$delegate, this.$now$delegate, this.$expanded$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaActivityPanelKt$OmegaActivityPanelHost$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object element$iv;
        OmegaActivityFeed.Step step;
        long jCurrentTimeMillis;
        OmegaActivityFeed.Step it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$active) {
                    OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$17(this.$expanded$delegate, false);
                    return Unit.INSTANCE;
                }
                MutableLongState mutableLongState = this.$startedAt$delegate;
                List $this$lastOrNull$iv = OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$10(this.$steps$delegate);
                ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
                do {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                        it = (OmegaActivityFeed.Step) element$iv;
                    } else {
                        element$iv = null;
                    }
                    step = (OmegaActivityFeed.Step) element$iv;
                    if (step != null) {
                        jCurrentTimeMillis = step.getStartedAt();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    mutableLongState.setLongValue(jCurrentTimeMillis);
                    break;
                } while (!(it.getState() == OmegaActivityFeed.State.RUNNING));
                step = (OmegaActivityFeed.Step) element$iv;
                if (step != null) {
                    jCurrentTimeMillis = step.getStartedAt();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                mutableLongState.setLongValue(jCurrentTimeMillis);
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        do {
            this.$now$delegate.setLongValue(System.currentTimeMillis());
            this.label = 1;
        } while (DelayKt.delay(1000L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
