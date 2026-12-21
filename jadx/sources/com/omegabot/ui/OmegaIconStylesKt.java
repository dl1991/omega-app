package com.omegabot.ui;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIconStyles.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0015"}, d2 = {"OmegaNavGradient", "", "Landroidx/compose/ui/graphics/Color;", "getOmegaNavGradient", "()Ljava/util/List;", "OmegaStyledGlyph", "", "pair", "Lcom/omegabot/ui/OPair;", "style", "Lcom/omegabot/ui/OmegaIconStyle;", "selected", "", "tint", "size", "Landroidx/compose/ui/unit/Dp;", "modifier", "Landroidx/compose/ui/Modifier;", "cutColor", "OmegaStyledGlyph-hyJjnnM", "(Lcom/omegabot/ui/OPair;Lcom/omegabot/ui/OmegaIconStyle;ZJFLandroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaIconStylesKt {
    private static final List<Color> OmegaNavGradient = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4287276287L)), Color.box-impl(ColorKt.Color(4290088191L)), Color.box-impl(ColorKt.Color(4293959792L))});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaStyledGlyph_hyJjnnM$lambda$6(OPair oPair, OmegaIconStyle omegaIconStyle, boolean z, long j, float f, Modifier modifier, long j2, int i, int i2, Composer composer, int i3) {
        m168OmegaStyledGlyphhyJjnnM(oPair, omegaIconStyle, z, j, f, modifier, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final List<Color> getOmegaNavGradient() {
        return OmegaNavGradient;
    }

    /* JADX INFO: renamed from: OmegaStyledGlyph-hyJjnnM, reason: not valid java name */
    public static final void m168OmegaStyledGlyphhyJjnnM(final OPair pair, final OmegaIconStyle style, final boolean selected, final long tint, final float size, final Modifier modifier, long cutColor, Composer $composer, final int $changed, final int i) {
        long cutColor2;
        OGlyph g;
        long cutColor3;
        Intrinsics.checkNotNullParameter(pair, "pair");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer $composer2 = $composer.startRestartGroup(-693647112);
        ComposerKt.sourceInformation($composer2, "C(OmegaStyledGlyph)P(2,5,3,6:c#ui.graphics.Color,4:c#ui.unit.Dp,1,0:c#ui.graphics.Color)91@3977L7,94@4208L1838,94@4180L1866:OmegaIconStyles.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(pair) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(style) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(selected) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(tint) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(size) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(modifier) ? 131072 : 65536;
        }
        int i2 = i & 64;
        if (i2 != 0) {
            $dirty |= 1572864;
            cutColor2 = cutColor;
        } else if ((1572864 & $changed) == 0) {
            cutColor2 = cutColor;
            $dirty |= $composer2.changed(cutColor2) ? 1048576 : 524288;
        } else {
            cutColor2 = cutColor;
        }
        int $dirty2 = $dirty;
        if ((599187 & $dirty2) != 599186 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                cutColor2 = Color.Companion.getTransparent-0d7_KjU();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-693647112, $dirty2, -1, "com.omegabot.ui.OmegaStyledGlyph (OmegaIconStyles.kt:87)");
            }
            if (!selected || (g = pair.getSelected()) == null) {
                g = pair.getNormal();
            }
            boolean gradient = selected && style == OmegaIconStyle.OMEGA;
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final long acc = ((OmegaSkin) objConsume).m382getAccent0d7_KjU();
            float mx = Math.max(Color.getRed-impl(acc), Math.max(Color.getGreen-impl(acc), Color.getBlue-impl(acc)));
            float mn = Math.min(Color.getRed-impl(acc), Math.min(Color.getGreen-impl(acc), Color.getBlue-impl(acc)));
            boolean accGrey = mx - mn < 0.18f;
            float duoAlpha = selected ? 0.55f : 0.38f;
            Modifier modifier2 = SizeKt.size-3ABfNKs(modifier, size);
            $composer2.startReplaceGroup(1968472005);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaIconStyles.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 7168) == 2048) | $composer2.changed(g) | $composer2.changed(gradient) | $composer2.changed(accGrey) | $composer2.changed(duoAlpha) | $composer2.changed(acc) | ((3670016 & $dirty2) == 1048576);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                final OGlyph oGlyph = g;
                final boolean z = gradient;
                final boolean z2 = accGrey;
                final float f = duoAlpha;
                final long j = cutColor2;
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaIconStylesKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return OmegaIconStylesKt.OmegaStyledGlyph_hyJjnnM$lambda$5$lambda$4(oGlyph, z, tint, z2, f, acc, j, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifier2, (Function1) it$iv, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            cutColor3 = cutColor2;
        } else {
            $composer2.skipToGroupEnd();
            cutColor3 = cutColor2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final long j2 = cutColor3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaIconStylesKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaIconStylesKt.OmegaStyledGlyph_hyJjnnM$lambda$6(pair, style, selected, tint, size, modifier, j2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaStyledGlyph_hyJjnnM$lambda$5$lambda$4(OGlyph $g, boolean $gradient, long $tint, boolean $accGrey, float $duoAlpha, long $acc, long $cutColor, DrawScope $this$Canvas) throws Throwable {
        Brush brush;
        List<Path> list;
        Iterable $this$forEachIndexed$iv;
        int $i$f$forEachIndexed;
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        float k = Size.getMinDimension-impl($this$Canvas.getSize-NH-jbRc()) / $g.getBox();
        List<Path> paths$app_githubDebug = $g.getPaths$app_githubDebug();
        long pivot$iv = Offset.Companion.getZero-F1C5BW0();
        DrawContext $this$withTransform_u24lambda_u246$iv$iv = $this$Canvas.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u246$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u246$iv$iv.getCanvas().save();
        try {
            DrawTransform $this$scale_Fgt4K4Q_u24lambda_u242$iv = $this$withTransform_u24lambda_u246$iv$iv.getTransform();
            $this$scale_Fgt4K4Q_u24lambda_u242$iv.scale-0AR0LA0(k, k, pivot$iv);
            float left$iv = -$g.getMinX();
            float top$iv = -$g.getMinY();
            try {
                $this$Canvas.getDrawContext().getTransform().translate(left$iv, top$iv);
                try {
                    if ($gradient) {
                        try {
                            Brush.Companion companion = Brush.Companion;
                            List<Color> list2 = OmegaNavGradient;
                            float x$iv = $g.getMinX() + 2.0f;
                            float y$iv = $g.getMinY() + 2.0f;
                            long pivot$iv2 = Float.floatToRawIntBits(x$iv);
                            try {
                                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                                long v1$iv$iv = (pivot$iv2 << 32) | (v2$iv$iv & 4294967295L);
                                try {
                                    long j = Offset.constructor-impl(v1$iv$iv);
                                    float x$iv2 = ($g.getMinX() + $g.getBox()) - 2.0f;
                                    float y$iv2 = ($g.getMinY() + $g.getBox()) - 2.0f;
                                    long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
                                    long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
                                    try {
                                        brush = Brush.Companion.linearGradient-mHitzGk$default(companion, list2, j, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0, 8, (Object) null);
                                    } catch (Throwable th) {
                                        th = th;
                                        $this$Canvas.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    $this$Canvas.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } else {
                        brush = null;
                    }
                    try {
                        Iterable $this$forEachIndexed$iv2 = $g.getLayers();
                        int $i$f$forEachIndexed2 = 0;
                        int index$iv = 0;
                        for (Object item$iv : $this$forEachIndexed$iv2) {
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            OLayer l = (OLayer) item$iv;
                            Path p = paths$app_githubDebug.get(index$iv);
                            DrawStyle stroke = new Stroke(l.getWidth(), 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null);
                            switch (l.getKind()) {
                                case 0:
                                    list = paths$app_githubDebug;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                    if (brush != null) {
                                        DrawScope.drawPath-GBMwjPU$default($this$Canvas, p, brush, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                                    } else {
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, p, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                                    }
                                    index$iv = index$iv2;
                                    paths$app_githubDebug = list;
                                    $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                    break;
                                case 1:
                                case 3:
                                    list = paths$app_githubDebug;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                    if (brush != null) {
                                        DrawScope.drawPath-GBMwjPU$default($this$Canvas, p, brush, 0.0f, Fill.INSTANCE, (ColorFilter) null, 0, 52, (Object) null);
                                    } else {
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, p, $tint, 0.0f, Fill.INSTANCE, (ColorFilter) null, 0, 52, (Object) null);
                                    }
                                    index$iv = index$iv2;
                                    paths$app_githubDebug = list;
                                    $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                    break;
                                case 2:
                                    list = paths$app_githubDebug;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                    if (brush != null) {
                                        DrawScope.drawPath-GBMwjPU$default($this$Canvas, p, brush, 0.0f, Fill.INSTANCE, (ColorFilter) null, 0, 52, (Object) null);
                                        DrawScope.drawPath-GBMwjPU$default($this$Canvas, p, brush, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                                    } else {
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, p, Color.copy-wmQWz5c$default($tint, Color.getAlpha-impl($tint) * 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, Fill.INSTANCE, (ColorFilter) null, 0, 52, (Object) null);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, p, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                                    }
                                    index$iv = index$iv2;
                                    paths$app_githubDebug = list;
                                    $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                    break;
                                case OLayer.INNER /* 4 */:
                                    list = paths$app_githubDebug;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                    if (brush != null) {
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, p, Color.getAlpha-impl($cutColor) > 0.0f ? $cutColor : Color.Companion.getWhite-0d7_KjU(), 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                                    } else {
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, p, $tint, 0.0f, stroke, (ColorFilter) null, 0, 52, (Object) null);
                                    }
                                    index$iv = index$iv2;
                                    paths$app_githubDebug = list;
                                    $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                    break;
                                case OLayer.ACCENT /* 5 */:
                                    if ($accGrey) {
                                        Brush.Companion companion2 = Brush.Companion;
                                        List<Color> list3 = OmegaNavGradient;
                                        float x$iv3 = $g.getMinX();
                                        float y$iv3 = $g.getMinY();
                                        list = paths$app_githubDebug;
                                        try {
                                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                            long v1$iv$iv3 = Float.floatToRawIntBits(x$iv3);
                                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                            int $i$f$forEachIndexed3 = Float.floatToRawIntBits(y$iv3);
                                            long v2$iv$iv3 = $i$f$forEachIndexed3;
                                            long j2 = Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
                                            float x$iv4 = $g.getMinX() + $g.getBox();
                                            float y$iv4 = $g.getMinY() + $g.getBox();
                                            int $i$f$Offset = Float.floatToRawIntBits(x$iv4);
                                            long v1$iv$iv4 = $i$f$Offset;
                                            long v2$iv$iv4 = Float.floatToRawIntBits(y$iv4);
                                            DrawScope.drawPath-GBMwjPU$default($this$Canvas, p, Brush.Companion.linearGradient-mHitzGk$default(companion2, list3, j2, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), 0, 8, (Object) null), $duoAlpha, Fill.INSTANCE, (ColorFilter) null, 0, 48, (Object) null);
                                        } catch (Throwable th5) {
                                            th = th5;
                                            $this$Canvas.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                                            throw th;
                                        }
                                    } else {
                                        list = paths$app_githubDebug;
                                        $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                        $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, p, Color.copy-wmQWz5c$default($acc, $duoAlpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, Fill.INSTANCE, (ColorFilter) null, 0, 52, (Object) null);
                                    }
                                    index$iv = index$iv2;
                                    paths$app_githubDebug = list;
                                    $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                    break;
                                default:
                                    list = paths$app_githubDebug;
                                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                    index$iv = index$iv2;
                                    paths$app_githubDebug = list;
                                    $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                                    $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                                    break;
                            }
                        }
                        $this$Canvas.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                        $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                        return Unit.INSTANCE;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }
}
