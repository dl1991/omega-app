package com.openminis.app.ui.chat.voice;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SpeechPlayerCapsule.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$1$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;

    SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$1$1(MutableState<Boolean> mutableState) {
        this.$expanded$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(MutableState $expanded$delegate, Offset it) {
        SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$11($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final MutableState<Boolean> mutableState = this.$expanded$delegate;
        Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures($this$pointerInput, (13 & 1) != 0 ? null : null, (13 & 2) != 0 ? null : null, (13 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : null, (13 & 8) != 0 ? null : new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5$1$1.invoke$lambda$0(mutableState, (Offset) obj);
            }
        }, continuation);
        return objDetectTapGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : Unit.INSTANCE;
    }
}
