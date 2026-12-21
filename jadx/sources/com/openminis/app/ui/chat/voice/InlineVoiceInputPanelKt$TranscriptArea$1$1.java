package com.openminis.app.ui.chat.voice;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: InlineVoiceInputPanel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class InlineVoiceInputPanelKt$TranscriptArea$1$1 implements PointerInputEventHandler {
    final /* synthetic */ Function0<Unit> $onBeginEdit;
    final /* synthetic */ Function0<Unit> $onClearAll;

    InlineVoiceInputPanelKt$TranscriptArea$1$1(Function0<Unit> function0, Function0<Unit> function1) {
        this.$onBeginEdit = function0;
        this.$onClearAll = function1;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final Function0<Unit> function0 = this.$onBeginEdit;
        Function1 function1 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$TranscriptArea$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InlineVoiceInputPanelKt$TranscriptArea$1$1.invoke$lambda$0(function0, (Offset) obj);
            }
        };
        final Function0<Unit> function2 = this.$onClearAll;
        Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures($this$pointerInput, (13 & 1) != 0 ? null : function1, (13 & 2) != 0 ? null : new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$TranscriptArea$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InlineVoiceInputPanelKt$TranscriptArea$1$1.invoke$lambda$1(function2, (Offset) obj);
            }
        }, (13 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : null, (13 & 8) != 0 ? null : null, continuation);
        return objDetectTapGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Function0 $onBeginEdit, Offset it) {
        $onBeginEdit.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(Function0 $onClearAll, Offset it) {
        $onClearAll.invoke();
        return Unit.INSTANCE;
    }
}
