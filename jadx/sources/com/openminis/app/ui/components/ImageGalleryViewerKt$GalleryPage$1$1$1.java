package com.openminis.app.ui.components;

import androidx.compose.foundation.gestures.TransformGestureDetectorKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ImageGalleryViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ImageGalleryViewerKt$GalleryPage$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableFloatState $offsetX$delegate;
    final /* synthetic */ MutableFloatState $offsetY$delegate;
    final /* synthetic */ MutableFloatState $scale$delegate;

    ImageGalleryViewerKt$GalleryPage$1$1$1(MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableFloatState mutableFloatState3) {
        this.$scale$delegate = mutableFloatState;
        this.$offsetX$delegate = mutableFloatState2;
        this.$offsetY$delegate = mutableFloatState3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final MutableFloatState mutableFloatState = this.$scale$delegate;
        final MutableFloatState mutableFloatState2 = this.$offsetX$delegate;
        final MutableFloatState mutableFloatState3 = this.$offsetY$delegate;
        Object objDetectTransformGestures$default = TransformGestureDetectorKt.detectTransformGestures$default($this$pointerInput, false, new Function4() { // from class: com.openminis.app.ui.components.ImageGalleryViewerKt$GalleryPage$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return ImageGalleryViewerKt$GalleryPage$1$1$1.invoke$lambda$0(mutableFloatState, mutableFloatState2, mutableFloatState3, (Offset) obj, (Offset) obj2, ((Float) obj3).floatValue(), ((Float) obj4).floatValue());
            }
        }, continuation, 1, null);
        return objDetectTransformGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTransformGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(MutableFloatState $scale$delegate, MutableFloatState $offsetX$delegate, MutableFloatState $offsetY$delegate, Offset offset, Offset pan, float zoom, float f) {
        $scale$delegate.setFloatValue(RangesKt.coerceIn(ImageGalleryViewerKt.GalleryPage$lambda$14($scale$delegate) * zoom, 1.0f, 8.0f));
        if (ImageGalleryViewerKt.GalleryPage$lambda$14($scale$delegate) > 1.0f) {
            float fGalleryPage$lambda$17 = ImageGalleryViewerKt.GalleryPage$lambda$17($offsetX$delegate);
            long arg0$iv = pan.m4969unboximpl();
            int bits$iv$iv$iv = (int) (arg0$iv >> 32);
            $offsetX$delegate.setFloatValue(fGalleryPage$lambda$17 + Float.intBitsToFloat(bits$iv$iv$iv));
            float fGalleryPage$lambda$20 = ImageGalleryViewerKt.GalleryPage$lambda$20($offsetY$delegate);
            long arg0$iv2 = pan.m4969unboximpl();
            int bits$iv$iv$iv2 = (int) (4294967295L & arg0$iv2);
            $offsetY$delegate.setFloatValue(fGalleryPage$lambda$20 + Float.intBitsToFloat(bits$iv$iv$iv2));
        } else {
            $offsetX$delegate.setFloatValue(0.0f);
            $offsetY$delegate.setFloatValue(0.0f);
        }
        return Unit.INSTANCE;
    }
}
