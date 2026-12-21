package com.openminis.app.ui.chat;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AudioWaveformView.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001aC\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0004X\u008a\u0084\u0002"}, d2 = {"AudioWaveformView", "", "levels", "", "", "modifier", "Landroidx/compose/ui/Modifier;", "barColor", "Landroidx/compose/ui/graphics/Color;", "heightDp", "", "barSpacingDp", "AudioWaveformView-T042LqI", "(Ljava/util/List;Landroidx/compose/ui/Modifier;JIILandroidx/compose/runtime/Composer;II)V", "app_githubDebug", "animated"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class AudioWaveformViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AudioWaveformView_T042LqI$lambda$5(List list, Modifier modifier, long j, int i, int i2, int i3, int i4, Composer composer, int i5) {
        m89AudioWaveformViewT042LqI(list, modifier, j, i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AudioWaveformView-T042LqI, reason: not valid java name */
    public static final void m89AudioWaveformViewT042LqI(final List<Float> list, Modifier modifier, final long barColor, int heightDp, int barSpacingDp, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        int i2;
        int barSpacingDp2;
        Modifier modifier3;
        int heightDp2;
        int $dirty;
        final int barSpacingDp3;
        int barSpacingDp4;
        Intrinsics.checkNotNullParameter(list, "levels");
        Composer $composer2 = $composer.startRestartGroup(-377625290);
        ComposerKt.sourceInformation($composer2, "C(AudioWaveformView)P(3,4,0:c#ui.graphics.Color,2)45@1516L913,41@1412L1017:AudioWaveformView.kt#6dln9g");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(list) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty2 |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changed(barColor) ? 256 : 128;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty2 |= 3072;
            i2 = heightDp;
        } else if (($changed & 3072) == 0) {
            i2 = heightDp;
            $dirty2 |= $composer2.changed(i2) ? 2048 : 1024;
        } else {
            i2 = heightDp;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty2 |= 24576;
            barSpacingDp2 = barSpacingDp;
        } else if (($changed & 24576) == 0) {
            barSpacingDp2 = barSpacingDp;
            $dirty2 |= $composer2.changed(barSpacingDp2) ? 16384 : 8192;
        } else {
            barSpacingDp2 = barSpacingDp;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            heightDp2 = i2;
            barSpacingDp4 = barSpacingDp2;
            $dirty = $dirty3;
        } else {
            modifier3 = i3 != 0 ? (Modifier) Modifier.Companion : modifier2;
            heightDp2 = i4 != 0 ? 28 : i2;
            if (i5 != 0) {
                barSpacingDp2 = 2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-377625290, $dirty3, -1, "com.openminis.app.ui.chat.AudioWaveformView (AudioWaveformView.kt:31)");
            }
            $composer2.startReplaceGroup(1787756752);
            ComposerKt.sourceInformation($composer2, "*33@1211L172");
            List<Float> $this$map$iv = list;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                float level = ((Number) item$iv$iv).floatValue();
                Collection destination$iv$iv2 = destination$iv$iv;
                State animated$delegate = AnimateAsStateKt.animateFloatAsState(RangesKt.coerceIn(level, 0.0f, 1.0f), AnimationSpecKt.tween$default(100, 0, (Easing) null, 6, (Object) null), 0.0f, "waveformBar", (Function1) null, $composer2, 3120, 20);
                destination$iv$iv2.add(Float.valueOf(AudioWaveformView_T042LqI$lambda$1$lambda$0(animated$delegate)));
                $dirty3 = $dirty3;
                destination$iv$iv = destination$iv$iv2;
                barSpacingDp2 = barSpacingDp2;
            }
            int barSpacingDp5 = barSpacingDp2;
            $dirty = $dirty3;
            final List animatedLevels = (List) destination$iv$iv;
            $composer2.endReplaceGroup();
            int $this$dp$iv = heightDp2;
            Modifier modifier4 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null), Dp.constructor-impl($this$dp$iv));
            $composer2.startReplaceGroup(1787768439);
            ComposerKt.sourceInformation($composer2, "CC(remember):AudioWaveformView.kt#9igjgp");
            boolean invalid$iv = (($dirty & 896) == 256) | $composer2.changedInstance(animatedLevels) | ((57344 & $dirty) == 16384);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                barSpacingDp3 = barSpacingDp5;
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.AudioWaveformViewKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return AudioWaveformViewKt.AudioWaveformView_T042LqI$lambda$4$lambda$3(animatedLevels, barSpacingDp3, barColor, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            } else {
                barSpacingDp3 = barSpacingDp5;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifier4, (Function1) it$iv, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            barSpacingDp4 = barSpacingDp3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final int i6 = heightDp2;
            final int i7 = barSpacingDp4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.AudioWaveformViewKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return AudioWaveformViewKt.AudioWaveformView_T042LqI$lambda$5(list, modifier5, barColor, i6, i7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float AudioWaveformView_T042LqI$lambda$1$lambda$0(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AudioWaveformView_T042LqI$lambda$4$lambda$3(List $animatedLevels, int $barSpacingDp, long $barColor, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        int barCount = $animatedLevels.size();
        if (barCount == 0) {
            return Unit.INSTANCE;
        }
        float totalSpacing = $this$Canvas.toPx-0680j_4(Dp.constructor-impl($barSpacingDp));
        long arg0$iv = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float barWidth = RangesKt.coerceAtLeast((Float.intBitsToFloat(bits$iv$iv$iv) - ((barCount - 1) * totalSpacing)) / barCount, 1.0f);
        long arg0$iv2 = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float maxBarHeight = Float.intBitsToFloat(bits$iv$iv$iv2);
        float minBarHeight = $this$Canvas.toPx-0680j_4(Dp.constructor-impl(3));
        float cornerRadiusPx = barWidth / 2.0f;
        List $this$forEachIndexed$iv = $animatedLevels;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float level = ((Number) item$iv).floatValue();
            int index = index$iv;
            float barHeight = RangesKt.coerceIn(((maxBarHeight - minBarHeight) * level) + minBarHeight, minBarHeight, maxBarHeight);
            float x = index * (barWidth + totalSpacing);
            long arg0$iv3 = $this$Canvas.getSize-NH-jbRc();
            int bits$iv$iv$iv3 = (int) (arg0$iv3 & 4294967295L);
            float y = (Float.intBitsToFloat(bits$iv$iv$iv3) - barHeight) / 2.0f;
            long v1$iv$iv = Float.floatToRawIntBits(x);
            long v2$iv$iv = Float.floatToRawIntBits(y);
            long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            long v1$iv$iv2 = Float.floatToRawIntBits(barWidth);
            long v2$iv$iv2 = Float.floatToRawIntBits(barHeight);
            long v1$iv$iv3 = Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
            long v1$iv$iv4 = Float.floatToRawIntBits(cornerRadiusPx);
            long v2$iv$iv3 = Float.floatToRawIntBits(cornerRadiusPx);
            DrawScope.drawRoundRect-u-Aw5IA$default($this$Canvas, $barColor, j, v1$iv$iv3, CornerRadius.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv3 & 4294967295L)), (DrawStyle) null, 0.0f, (ColorFilter) null, 0, 240, (Object) null);
            index$iv = index$iv2;
            barCount = barCount;
            minBarHeight = minBarHeight;
            maxBarHeight = maxBarHeight;
        }
        return Unit.INSTANCE;
    }
}
