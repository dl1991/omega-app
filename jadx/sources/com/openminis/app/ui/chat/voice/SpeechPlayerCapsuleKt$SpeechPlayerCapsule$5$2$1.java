package com.openminis.app.ui.chat.voice;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SpeechPlayerCapsule.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$2$1", f = "SpeechPlayerCapsule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $capsuleH$delegate;
    final /* synthetic */ Density $density;
    final /* synthetic */ MutableState<Float> $dragY$delegate;
    final /* synthetic */ float $edgeMarginPx;
    final /* synthetic */ MutableState<Boolean> $isDragging$delegate;
    final /* synthetic */ float $maxHPx;
    final /* synthetic */ float $restBottomPx;
    final /* synthetic */ State<Pair<Float, Float>> $savedOffset$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$2$1(MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, State<Pair<Float, Float>> state, Density density, float f, float f2, float f3, MutableState<Float> mutableState3, Continuation<? super SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$2$1> continuation) {
        super(2, continuation);
        this.$isDragging$delegate = mutableState;
        this.$capsuleH$delegate = mutableState2;
        this.$savedOffset$delegate = state;
        this.$density = density;
        this.$maxHPx = f;
        this.$restBottomPx = f2;
        this.$edgeMarginPx = f3;
        this.$dragY$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$2$1(this.$isDragging$delegate, this.$capsuleH$delegate, this.$savedOffset$delegate, this.$density, this.$maxHPx, this.$restBottomPx, this.$edgeMarginPx, this.$dragY$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float fMo422toPx0680j_4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5.invoke$lambda$7(this.$isDragging$delegate) || SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5.invoke$lambda$10(this.$capsuleH$delegate) <= 0) {
                    return Unit.INSTANCE;
                }
                Pair pairInvoke$lambda$15 = SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5.invoke$lambda$15(this.$savedOffset$delegate);
                if (pairInvoke$lambda$15 != null) {
                    Density $this$invokeSuspend_u24lambda_u241_u24lambda_u240 = this.$density;
                    float yDp = ((Number) pairInvoke$lambda$15.component2()).floatValue();
                    float $this$dp$iv = Dp.m7946constructorimpl(yDp);
                    fMo422toPx0680j_4 = $this$invokeSuspend_u24lambda_u241_u24lambda_u240.mo422toPx0680j_4($this$dp$iv);
                } else {
                    fMo422toPx0680j_4 = 0.0f;
                }
                float targetY = fMo422toPx0680j_4;
                SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5.invoke$lambda$5(this.$dragY$delegate, SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5.invoke$clampY(this.$maxHPx, this.$restBottomPx, this.$edgeMarginPx, this.$capsuleH$delegate, targetY));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
