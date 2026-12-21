package com.openminis.app.ui.chat.voice;

import androidx.compose.runtime.MutableState;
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

/* JADX INFO: compiled from: SpeechPlayerCapsule.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$SpeechPlayerCapsule$4$1", f = "SpeechPlayerCapsule.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
final class SpeechPlayerCapsuleKt$SpeechPlayerCapsule$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ MutableState<Boolean> $showVolume$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeechPlayerCapsuleKt$SpeechPlayerCapsule$4$1(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super SpeechPlayerCapsuleKt$SpeechPlayerCapsule$4$1> continuation) {
        super(2, continuation);
        this.$expanded$delegate = mutableState;
        this.$showVolume$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$4$1(this.$expanded$delegate, this.$showVolume$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SpeechPlayerCapsuleKt$SpeechPlayerCapsule$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$10(this.$expanded$delegate)) {
                    SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$20(this.$showVolume$delegate, false);
                    return Unit.INSTANCE;
                }
                this.label = 1;
                if (DelayKt.delay(10000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$11(this.$expanded$delegate, false);
        return Unit.INSTANCE;
    }
}
