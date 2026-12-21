package com.openminis.app.ui.chat.share;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: ChatSharePreviewControls.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatSharePreviewControlsKt$ChatShareFormatSwitch$1$1 implements PointerInputEventHandler {
    final /* synthetic */ ChatExportOptions.Format $format;
    final /* synthetic */ boolean $imageUnavailable;
    final /* synthetic */ Function0<Unit> $onBlockedImage;
    final /* synthetic */ Function1<ChatExportOptions.Format, Unit> $onSelect;

    /* JADX WARN: Multi-variable type inference failed */
    ChatSharePreviewControlsKt$ChatShareFormatSwitch$1$1(boolean z, Function0<Unit> function0, ChatExportOptions.Format format, Function1<? super ChatExportOptions.Format, Unit> function1) {
        this.$imageUnavailable = z;
        this.$onBlockedImage = function0;
        this.$format = format;
        this.$onSelect = function1;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final Ref.FloatRef total = new Ref.FloatRef();
        Function1 function1 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$ChatShareFormatSwitch$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatSharePreviewControlsKt$ChatShareFormatSwitch$1$1.invoke$lambda$0(total, (Offset) obj);
            }
        };
        final boolean z = this.$imageUnavailable;
        final Function0<Unit> function0 = this.$onBlockedImage;
        final ChatExportOptions.Format format = this.$format;
        final Function1<ChatExportOptions.Format, Unit> function2 = this.$onSelect;
        Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$pointerInput, (4 & 1) != 0 ? new Function1() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DragGestureDetectorKt.detectHorizontalDragGestures$lambda$25((Offset) obj);
            }
        } : function1, (4 & 2) != 0 ? new Function0() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$ChatShareFormatSwitch$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatSharePreviewControlsKt$ChatShareFormatSwitch$1$1.invoke$lambda$1($this$pointerInput, total, z, function0, format, function2);
            }
        }, (4 & 4) != 0 ? new Function0() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : null, new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$ChatShareFormatSwitch$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChatSharePreviewControlsKt$ChatShareFormatSwitch$1$1.invoke$lambda$2(total, (PointerInputChange) obj, ((Float) obj2).floatValue());
            }
        }, continuation);
        return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Ref.FloatRef $total, Offset it) {
        $total.element = 0.0f;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(PointerInputScope $this_pointerInput, Ref.FloatRef $total, boolean $imageUnavailable, Function0 $onBlockedImage, ChatExportOptions.Format $format, Function1 $onSelect) {
        float threshold = $this_pointerInput.mo422toPx0680j_4(Dp.m7946constructorimpl(20));
        if ($total.element < (-threshold)) {
            ChatSharePreviewControlsKt.ChatShareFormatSwitch$select($imageUnavailable, $onBlockedImage, $format, $onSelect, ChatExportOptions.Format.PDF);
        }
        if ($total.element > threshold) {
            ChatSharePreviewControlsKt.ChatShareFormatSwitch$select($imageUnavailable, $onBlockedImage, $format, $onSelect, ChatExportOptions.Format.IMAGE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(Ref.FloatRef $total, PointerInputChange change, float amount) {
        Intrinsics.checkNotNullParameter(change, "change");
        $total.element += amount;
        change.consume();
        return Unit.INSTANCE;
    }
}
