package com.openminis.app.ui.chat.voice;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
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
@DebugMetadata(c = "com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$SpeechPlayerCapsule$3$1", f = "SpeechPlayerCapsule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SpeechPlayerCapsuleKt$SpeechPlayerCapsule$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ State<Boolean> $speaking$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeechPlayerCapsuleKt$SpeechPlayerCapsule$3$1(State<Boolean> state, MutableState<Boolean> mutableState, Continuation<? super SpeechPlayerCapsuleKt$SpeechPlayerCapsule$3$1> continuation) {
        super(2, continuation);
        this.$speaking$delegate = state;
        this.$expanded$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$3$1(this.$speaking$delegate, this.$expanded$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SpeechPlayerCapsuleKt$SpeechPlayerCapsule$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$4(this.$speaking$delegate) && SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$10(this.$expanded$delegate)) {
                    SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$11(this.$expanded$delegate, false);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
