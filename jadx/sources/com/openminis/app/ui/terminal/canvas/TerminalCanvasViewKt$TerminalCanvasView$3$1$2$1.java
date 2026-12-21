package com.openminis.app.ui.terminal.canvas;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TerminalCanvasView.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$TerminalCanvasView$3$1$2$1", f = "TerminalCanvasView.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
final class TerminalCanvasViewKt$TerminalCanvasView$3$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Float, Boolean> $applyScroll;
    final /* synthetic */ float $velocity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TerminalCanvasViewKt$TerminalCanvasView$3$1$2$1(float f, Function1<? super Float, Boolean> function1, Continuation<? super TerminalCanvasViewKt$TerminalCanvasView$3$1$2$1> continuation) {
        super(2, continuation);
        this.$velocity = f;
        this.$applyScroll = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TerminalCanvasViewKt$TerminalCanvasView$3$1$2$1(this.$velocity, this.$applyScroll, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TerminalCanvasViewKt$TerminalCanvasView$3$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final Ref.FloatRef lastValue = new Ref.FloatRef();
                AnimationState animationStateAnimationState$default = AnimationStateKt.AnimationState$default(0.0f, this.$velocity, 0L, 0L, false, 28, null);
                DecayAnimationSpec decayAnimationSpecExponentialDecay$default = DecayAnimationSpecKt.exponentialDecay$default(0.15f, 0.0f, 2, null);
                final Function1<Float, Boolean> function1 = this.$applyScroll;
                this.label = 1;
                if (SuspendAnimationKt.animateDecay$default(animationStateAnimationState$default, decayAnimationSpecExponentialDecay$default, false, new Function1() { // from class: com.openminis.app.ui.terminal.canvas.TerminalCanvasViewKt$TerminalCanvasView$3$1$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TerminalCanvasViewKt$TerminalCanvasView$3$1$2$1.invokeSuspend$lambda$0(lastValue, function1, (AnimationScope) obj);
                    }
                }, this, 2, null) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Ref.FloatRef $lastValue, Function1 $applyScroll, AnimationScope $this$animateDecay) {
        float frameDelta = ((Number) $this$animateDecay.getValue()).floatValue() - $lastValue.element;
        $lastValue.element = ((Number) $this$animateDecay.getValue()).floatValue();
        if (!((Boolean) $applyScroll.invoke(Float.valueOf(frameDelta))).booleanValue()) {
            $this$animateDecay.cancelAnimation();
        }
        return Unit.INSTANCE;
    }
}
