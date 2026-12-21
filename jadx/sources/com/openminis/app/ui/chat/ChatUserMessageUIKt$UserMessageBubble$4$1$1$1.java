package com.openminis.app.ui.chat;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ChatUserMessageUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatUserMessageUIKt$UserMessageBubble$4$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ HapticFeedback $haptics;
    final /* synthetic */ MutableState<Boolean> $showMenu$delegate;

    ChatUserMessageUIKt$UserMessageBubble$4$1$1$1(HapticFeedback hapticFeedback, MutableState<Boolean> mutableState) {
        this.$haptics = hapticFeedback;
        this.$showMenu$delegate = mutableState;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final HapticFeedback hapticFeedback = this.$haptics;
        final MutableState<Boolean> mutableState = this.$showMenu$delegate;
        Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures($this$pointerInput, (13 & 1) != 0 ? null : null, (13 & 2) != 0 ? null : new Function1() { // from class: com.openminis.app.ui.chat.ChatUserMessageUIKt$UserMessageBubble$4$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatUserMessageUIKt$UserMessageBubble$4$1$1$1.invoke$lambda$0(hapticFeedback, mutableState, (Offset) obj);
            }
        }, (13 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : null, (13 & 8) != 0 ? null : null, continuation);
        return objDetectTapGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(HapticFeedback $haptics, MutableState $showMenu$delegate, Offset it) {
        $haptics.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5990getLongPress5zf0vsI());
        ChatUserMessageUIKt.UserMessageBubble$lambda$8($showMenu$delegate, true);
        return Unit.INSTANCE;
    }
}
