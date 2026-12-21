package com.omegabot.ui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaDrawerKt$SessionRow$drag$1$1$1", f = "OmegaDrawer.kt", i = {}, l = {675}, m = "invokeSuspend", n = {}, s = {})
final class OmegaDrawerKt$SessionRow$drag$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $d;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $offset;
    final /* synthetic */ float $revealPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaDrawerKt$SessionRow$drag$1$1$1(Animatable<Float, AnimationVector1D> animatable, float f, float f2, Continuation<? super OmegaDrawerKt$SessionRow$drag$1$1$1> continuation) {
        super(2, continuation);
        this.$offset = animatable;
        this.$d = f;
        this.$revealPx = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaDrawerKt$SessionRow$drag$1$1$1(this.$offset, this.$d, this.$revealPx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaDrawerKt$SessionRow$drag$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$offset.snapTo(Boxing.boxFloat(RangesKt.coerceIn(this.$offset.getValue().floatValue() + this.$d, -this.$revealPx, 0.0f)), this) == coroutine_suspended) {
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
