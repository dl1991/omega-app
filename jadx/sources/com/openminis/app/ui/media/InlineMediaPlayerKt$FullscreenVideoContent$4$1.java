package com.openminis.app.ui.media;

import android.widget.VideoView;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InlineMediaPlayer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class InlineMediaPlayerKt$FullscreenVideoContent$4$1 implements PointerInputEventHandler {
    final /* synthetic */ float $dismissThresholdPx;
    final /* synthetic */ MutableFloatState $dragOffsetPx$delegate;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ MutableState<VideoView> $videoView$delegate;

    InlineMediaPlayerKt$FullscreenVideoContent$4$1(float f, Function0<Unit> function0, MutableFloatState mutableFloatState, MutableState<VideoView> mutableState) {
        this.$dismissThresholdPx = f;
        this.$onDismiss = function0;
        this.$dragOffsetPx$delegate = mutableFloatState;
        this.$videoView$delegate = mutableState;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final float f = this.$dismissThresholdPx;
        final Function0<Unit> function0 = this.$onDismiss;
        final MutableFloatState mutableFloatState = this.$dragOffsetPx$delegate;
        final MutableState<VideoView> mutableState = this.$videoView$delegate;
        Function0 function1 = new Function0() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$FullscreenVideoContent$4$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InlineMediaPlayerKt$FullscreenVideoContent$4$1.invoke$lambda$0(f, function0, mutableFloatState, mutableState);
            }
        };
        final MutableFloatState mutableFloatState2 = this.$dragOffsetPx$delegate;
        Function0 function2 = new Function0() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$FullscreenVideoContent$4$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InlineMediaPlayerKt$FullscreenVideoContent$4$1.invoke$lambda$1(mutableFloatState2);
            }
        };
        final MutableFloatState mutableFloatState3 = this.$dragOffsetPx$delegate;
        Object objDetectVerticalDragGestures = DragGestureDetectorKt.detectVerticalDragGestures($this$pointerInput, (1 & 1) != 0 ? new Function1() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DragGestureDetectorKt.detectVerticalDragGestures$lambda$18((Offset) obj);
            }
        } : null, (1 & 2) != 0 ? new Function0() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function1, (1 & 4) != 0 ? new Function0() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function2, new Function2() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$FullscreenVideoContent$4$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InlineMediaPlayerKt$FullscreenVideoContent$4$1.invoke$lambda$2(mutableFloatState3, (PointerInputChange) obj, ((Float) obj2).floatValue());
            }
        }, continuation);
        return objDetectVerticalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectVerticalDragGestures : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(MutableFloatState $dragOffsetPx$delegate, PointerInputChange pointerInputChange, float dy) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<unused var>");
        $dragOffsetPx$delegate.setFloatValue(InlineMediaPlayerKt.FullscreenVideoContent$lambda$51($dragOffsetPx$delegate) + dy > 0.0f ? InlineMediaPlayerKt.FullscreenVideoContent$lambda$51($dragOffsetPx$delegate) + dy : InlineMediaPlayerKt.FullscreenVideoContent$lambda$51($dragOffsetPx$delegate) + (0.3f * dy));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(float $dismissThresholdPx, Function0 $onDismiss, MutableFloatState $dragOffsetPx$delegate, MutableState $videoView$delegate) {
        if (InlineMediaPlayerKt.FullscreenVideoContent$lambda$51($dragOffsetPx$delegate) > 0.5f * $dismissThresholdPx) {
            try {
                VideoView videoViewFullscreenVideoContent$lambda$30 = InlineMediaPlayerKt.FullscreenVideoContent$lambda$30($videoView$delegate);
                if (videoViewFullscreenVideoContent$lambda$30 != null) {
                    videoViewFullscreenVideoContent$lambda$30.pause();
                }
            } catch (Throwable th) {
            }
            $onDismiss.invoke();
        } else {
            $dragOffsetPx$delegate.setFloatValue(0.0f);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(MutableFloatState $dragOffsetPx$delegate) {
        $dragOffsetPx$delegate.setFloatValue(0.0f);
        return Unit.INSTANCE;
    }
}
