package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TweenSpec;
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
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OmegaInteractions.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaInteractionsKt$OmegaSwipeRow$1$1", f = "OmegaInteractions.kt", i = {}, l = {79, 82, 83, 84}, m = "invokeSuspend", n = {}, s = {})
final class OmegaInteractionsKt$OmegaSwipeRow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $actW;
    final /* synthetic */ boolean $hint;
    final /* synthetic */ Context $hintCtx;
    final /* synthetic */ float $maxLeft;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $off;
    final /* synthetic */ boolean $reduce;
    final /* synthetic */ SpringSpec<Float> $springSpec;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaInteractionsKt$OmegaSwipeRow$1$1(boolean z, boolean z2, float f, Context context, Animatable<Float, AnimationVector1D> animatable, float f2, SpringSpec<Float> springSpec, Continuation<? super OmegaInteractionsKt$OmegaSwipeRow$1$1> continuation) {
        super(2, continuation);
        this.$hint = z;
        this.$reduce = z2;
        this.$maxLeft = f;
        this.$hintCtx = context;
        this.$off = animatable;
        this.$actW = f2;
        this.$springSpec = springSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaInteractionsKt$OmegaSwipeRow$1$1(this.$hint, this.$reduce, this.$maxLeft, this.$hintCtx, this.$off, this.$actW, this.$springSpec, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaInteractionsKt$OmegaSwipeRow$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Animatable<Float, AnimationVector1D> animatable;
        Float fBoxFloat;
        TweenSpec tweenSpecTween$default;
        Animatable<Float, AnimationVector1D> animatable2;
        Float fBoxFloat2;
        SpringSpec<Float> springSpec;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$hint && !this.$reduce) {
                    if (!(this.$maxLeft == 0.0f) && OmegaUxHints.INSTANCE.shouldShow(this.$hintCtx, OmegaUxHints.SWIPE_ROW)) {
                        this.label = 1;
                        if (DelayKt.delay(1100L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!(this.$off.getValue().floatValue() == 0.0f)) {
                            return Unit.INSTANCE;
                        }
                        OmegaUxHints.INSTANCE.markShown(this.$hintCtx, OmegaUxHints.SWIPE_ROW);
                        animatable = this.$off;
                        fBoxFloat = Boxing.boxFloat((-this.$actW) * 0.6f);
                        tweenSpecTween$default = AnimationSpecKt.tween$default(320, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
                        this.label = 2;
                        if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : tweenSpecTween$default, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.label = 3;
                        if (DelayKt.delay(420L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        animatable2 = this.$off;
                        fBoxFloat2 = Boxing.boxFloat(0.0f);
                        springSpec = this.$springSpec;
                        this.label = 4;
                        if (animatable2.animateTo(fBoxFloat2, (4 & 2) != 0 ? animatable2.defaultSpringSpec : springSpec, (4 & 4) != 0 ? animatable2.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                if (!(this.$off.getValue().floatValue() == 0.0f)) {
                    return Unit.INSTANCE;
                }
                OmegaUxHints.INSTANCE.markShown(this.$hintCtx, OmegaUxHints.SWIPE_ROW);
                animatable = this.$off;
                fBoxFloat = Boxing.boxFloat((-this.$actW) * 0.6f);
                tweenSpecTween$default = AnimationSpecKt.tween$default(320, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
                this.label = 2;
                if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : tweenSpecTween$default, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 3;
                if (DelayKt.delay(420L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                animatable2 = this.$off;
                fBoxFloat2 = Boxing.boxFloat(0.0f);
                springSpec = this.$springSpec;
                this.label = 4;
                if (animatable2.animateTo(fBoxFloat2, (4 & 2) != 0 ? animatable2.defaultSpringSpec : springSpec, (4 & 4) != 0 ? animatable2.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                this.label = 3;
                if (DelayKt.delay(420L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                animatable2 = this.$off;
                fBoxFloat2 = Boxing.boxFloat(0.0f);
                springSpec = this.$springSpec;
                this.label = 4;
                if (animatable2.animateTo(fBoxFloat2, (4 & 2) != 0 ? animatable2.defaultSpringSpec : springSpec, (4 & 4) != 0 ? animatable2.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure($result);
                animatable2 = this.$off;
                fBoxFloat2 = Boxing.boxFloat(0.0f);
                springSpec = this.$springSpec;
                this.label = 4;
                if (animatable2.animateTo(fBoxFloat2, (4 & 2) != 0 ? animatable2.defaultSpringSpec : springSpec, (4 & 4) != 0 ? animatable2.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
