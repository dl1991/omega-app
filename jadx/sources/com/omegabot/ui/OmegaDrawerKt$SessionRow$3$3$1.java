package com.omegabot.ui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TweenSpec;
import com.mibot.core.cap.phone.LaunchApp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "v", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaDrawerKt$SessionRow$3$3$1", f = "OmegaDrawer.kt", i = {0}, l = {711}, m = "invokeSuspend", n = {"openIt"}, s = {"I$0"})
final class OmegaDrawerKt$SessionRow$3$3$1 extends SuspendLambda implements Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $offset;
    final /* synthetic */ Function1<Boolean, Unit> $onOpenChange;
    final /* synthetic */ float $revealPx;
    /* synthetic */ float F$0;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OmegaDrawerKt$SessionRow$3$3$1(Animatable<Float, AnimationVector1D> animatable, float f, Function1<? super Boolean, Unit> function1, Continuation<? super OmegaDrawerKt$SessionRow$3$3$1> continuation) {
        super(3, continuation);
        this.$offset = animatable;
        this.$revealPx = f;
        this.$onOpenChange = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Float f, Continuation<? super Unit> continuation) {
        return invoke(coroutineScope, f.floatValue(), continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, float f, Continuation<? super Unit> continuation) {
        OmegaDrawerKt$SessionRow$3$3$1 omegaDrawerKt$SessionRow$3$3$1 = new OmegaDrawerKt$SessionRow$3$3$1(this.$offset, this.$revealPx, this.$onOpenChange, continuation);
        omegaDrawerKt$SessionRow$3$3$1.F$0 = f;
        return omegaDrawerKt$SessionRow$3$3$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                float v = this.F$0;
                int i2 = (this.$offset.getValue().floatValue() < (-this.$revealPx) * 0.4f || v < -1200.0f) ? 1 : 0;
                Animatable<Float, AnimationVector1D> animatable = this.$offset;
                Float fBoxFloat = Boxing.boxFloat(i2 != 0 ? -this.$revealPx : 0.0f);
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(LaunchApp.MAX_WAIT_S, 0, null, 6, null);
                this.I$0 = i2;
                this.label = 1;
                if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : tweenSpecTween$default, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i2;
                break;
                break;
            case 1:
                i = this.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$onOpenChange.invoke(Boxing.boxBoolean(i != 0));
        return Unit.INSTANCE;
    }
}
