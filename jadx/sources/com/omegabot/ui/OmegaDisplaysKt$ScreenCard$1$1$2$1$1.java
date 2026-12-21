package com.omegabot.ui;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.openminis.app.mikova.vd.VdScreen;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: OmegaDisplays.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaDisplaysKt$ScreenCard$1$1$2$1$1 implements PointerInputEventHandler {
    final /* synthetic */ Function2<Float, Float, Unit> $onTap;
    final /* synthetic */ VdScreen $sc;

    /* JADX WARN: Multi-variable type inference failed */
    OmegaDisplaysKt$ScreenCard$1$1$2$1$1(Function2<? super Float, ? super Float, Unit> function2, VdScreen vdScreen) {
        this.$onTap = function2;
        this.$sc = vdScreen;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final PointerInputScope $this$pointerInput, Continuation<? super Unit> continuation) {
        final Function2<Float, Float, Unit> function2 = this.$onTap;
        final VdScreen vdScreen = this.$sc;
        Object objDetectTapGestures = TapGestureDetectorKt.detectTapGestures($this$pointerInput, (13 & 1) != 0 ? null : null, (13 & 2) != 0 ? null : null, (13 & 4) != 0 ? TapGestureDetectorKt.NoPressGesture : null, (13 & 8) != 0 ? null : new Function1() { // from class: com.omegabot.ui.OmegaDisplaysKt$ScreenCard$1$1$2$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaDisplaysKt$ScreenCard$1$1$2$1$1.invoke$lambda$0(function2, $this$pointerInput, vdScreen, (Offset) obj);
            }
        }, continuation);
        return objDetectTapGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(Function2 $onTap, PointerInputScope $this_pointerInput, VdScreen $sc, Offset o) {
        long arg0$iv = o.m4969unboximpl();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = $this_pointerInput.getBoundsSize();
        Float fValueOf = Float.valueOf((fIntBitsToFloat / ((int) (arg0$iv2 >> 32))) * $sc.getWidth());
        long arg0$iv3 = o.m4969unboximpl();
        int bits$iv$iv$iv2 = (int) (arg0$iv3 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(bits$iv$iv$iv2);
        long arg0$iv4 = $this_pointerInput.getBoundsSize();
        $onTap.invoke(fValueOf, Float.valueOf((fIntBitsToFloat2 / ((int) (4294967295L & arg0$iv4))) * $sc.getHeight()));
        return Unit.INSTANCE;
    }
}
