package com.openminis.app.ui.chat;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.MutableState;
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

/* JADX INFO: compiled from: SendReturnModeMenu.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.SendReturnModeMenuKt$ComposerChoiceMenu$1$1", f = "SendReturnModeMenu.kt", i = {}, l = {343, 346}, m = "invokeSuspend", n = {}, s = {})
final class SendReturnModeMenuKt$ComposerChoiceMenu$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ MutableState<Boolean> $mounted$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $progress;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SendReturnModeMenuKt$ComposerChoiceMenu$1$1(boolean z, Animatable<Float, AnimationVector1D> animatable, MutableState<Boolean> mutableState, Continuation<? super SendReturnModeMenuKt$ComposerChoiceMenu$1$1> continuation) {
        super(2, continuation);
        this.$expanded = z;
        this.$progress = animatable;
        this.$mounted$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SendReturnModeMenuKt$ComposerChoiceMenu$1$1(this.$expanded, this.$progress, this.$mounted$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SendReturnModeMenuKt$ComposerChoiceMenu$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$expanded) {
                    SendReturnModeMenuKt.ComposerChoiceMenu$lambda$30(this.$mounted$delegate, true);
                    Animatable<Float, AnimationVector1D> animatable = this.$progress;
                    Float fBoxFloat = Boxing.boxFloat(1.0f);
                    SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.72f, 420.0f, null, 4, null);
                    this.label = 1;
                    if (animatable.animateTo(fBoxFloat, (4 & 2) != 0 ? animatable.defaultSpringSpec : springSpecSpring$default, (4 & 4) != 0 ? animatable.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (SendReturnModeMenuKt.ComposerChoiceMenu$lambda$29(this.$mounted$delegate)) {
                    Animatable<Float, AnimationVector1D> animatable2 = this.$progress;
                    Float fBoxFloat2 = Boxing.boxFloat(0.0f);
                    SpringSpec springSpecSpring$default2 = AnimationSpecKt.spring$default(1.0f, 900.0f, null, 4, null);
                    this.label = 2;
                    if (animatable2.animateTo(fBoxFloat2, (4 & 2) != 0 ? animatable2.defaultSpringSpec : springSpecSpring$default2, (4 & 4) != 0 ? animatable2.getVelocity() : null, (4 & 8) != 0 ? null : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    SendReturnModeMenuKt.ComposerChoiceMenu$lambda$30(this.$mounted$delegate, false);
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                SendReturnModeMenuKt.ComposerChoiceMenu$lambda$30(this.$mounted$delegate, false);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
