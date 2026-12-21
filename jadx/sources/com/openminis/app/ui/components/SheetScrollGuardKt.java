package com.openminis.app.ui.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;

/* JADX INFO: compiled from: SheetScrollGuard.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"rememberSheetScrollGuard", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SheetScrollGuardKt {
    public static final NestedScrollConnection rememberSheetScrollGuard(Composer $composer, int $changed) {
        $composer.startReplaceGroup(-2071015173);
        ComposerKt.sourceInformation($composer, "C(rememberSheetScrollGuard)37@1833L461:SheetScrollGuard.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2071015173, $changed, -1, "com.openminis.app.ui.components.rememberSheetScrollGuard (SheetScrollGuard.kt:37)");
        }
        $composer.startReplaceGroup(-736938297);
        ComposerKt.sourceInformation($composer, "CC(remember):SheetScrollGuard.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new NestedScrollConnection() { // from class: com.openminis.app.ui.components.SheetScrollGuardKt$rememberSheetScrollGuard$1$1
                @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
                public long mo570onPostScrollDzOQY0M(long consumed, long available, int source) {
                    boolean isFlingMomentum = NestedScrollSource.m6374equalsimpl0(source, NestedScrollSource.INSTANCE.m6385getSideEffectWNlRxjI());
                    int bits$iv$iv$iv = (int) (available & 4294967295L);
                    if (Float.intBitsToFloat(bits$iv$iv$iv) <= 0.0f || !isFlingMomentum) {
                        return Offset.INSTANCE.m4975getZeroF1C5BW0();
                    }
                    int bits$iv$iv$iv2 = (int) (available & 4294967295L);
                    float y$iv = Float.intBitsToFloat(bits$iv$iv$iv2);
                    long v1$iv$iv = Float.floatToRawIntBits(0.0f);
                    long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                    return Offset.m4951constructorimpl((v1$iv$iv << 32) | (4294967295L & v2$iv$iv));
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        SheetScrollGuardKt$rememberSheetScrollGuard$1$1 sheetScrollGuardKt$rememberSheetScrollGuard$1$1 = (SheetScrollGuardKt$rememberSheetScrollGuard$1$1) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return sheetScrollGuardKt$rememberSheetScrollGuard$1$1;
    }
}
