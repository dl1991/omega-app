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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaDrawerKt$SessionRow$2$1", f = "OmegaDrawer.kt", i = {}, l = {670, 671}, m = "invokeSuspend", n = {}, s = {})
final class OmegaDrawerKt$SessionRow$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $offset;
    final /* synthetic */ boolean $open;
    final /* synthetic */ float $revealPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaDrawerKt$SessionRow$2$1(boolean z, Animatable<Float, AnimationVector1D> animatable, float f, Continuation<? super OmegaDrawerKt$SessionRow$2$1> continuation) {
        super(2, continuation);
        this.$open = z;
        this.$offset = animatable;
        this.$revealPx = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaDrawerKt$SessionRow$2$1(this.$open, this.$offset, this.$revealPx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaDrawerKt$SessionRow$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object $result2;
        Object $result3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$open) {
                    if (!(this.$offset.getValue().floatValue() == 0.0f)) {
                        Animatable<Float, AnimationVector1D> animatable = this.$offset;
                        Float fBoxFloat = Boxing.boxFloat(0.0f);
                        TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(LaunchApp.MAX_WAIT_S, 0, null, 6, null);
                        this.label = 1;
                        if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : tweenSpecTween$default, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result3 = $result;
                    }
                    return Unit.INSTANCE;
                }
                if (this.$open) {
                    if (this.$offset.getValue().floatValue() == 0.0f) {
                        Animatable<Float, AnimationVector1D> animatable2 = this.$offset;
                        Float fBoxFloat2 = Boxing.boxFloat(-this.$revealPx);
                        TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(LaunchApp.MAX_WAIT_S, 0, null, 6, null);
                        this.label = 2;
                        if (animatable2.animateTo(fBoxFloat2, (4 & 2) != 0 ? animatable2.defaultSpringSpec : tweenSpecTween$default2, (4 & 4) != 0 ? animatable2.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                    }
                    return Unit.INSTANCE;
                }
                Object $result4 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 1:
                $result3 = $result;
                ResultKt.throwOnFailure($result3);
                return Unit.INSTANCE;
            case 2:
                $result2 = $result;
                ResultKt.throwOnFailure($result2);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
