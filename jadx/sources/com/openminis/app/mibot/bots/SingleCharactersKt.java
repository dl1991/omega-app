package com.openminis.app.mibot.bots;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleCharacters.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\u001a\u000e\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007\u001a+\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0011\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010\u001c\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a+\u0010!\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\"\u0010#\u001a+\u0010$\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010#\u001a+\u0010&\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¢\u0006\u0004\b'\u0010#\u001a+\u0010(\u001a\u00020\t*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010#\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006*"}, d2 = {"SingleCharacters", "", "Lcom/openminis/app/mibot/bots/SingleCharacter;", "getSingleCharacters", "()Ljava/util/List;", "singleCharacterAt", "index", "", "SingleCharacterGlyph", "", "c", "modifier", "Landroidx/compose/ui/Modifier;", "size", "Landroidx/compose/ui/unit/Dp;", "SingleCharacterGlyph-6a0pyJM", "(Lcom/openminis/app/mibot/bots/SingleCharacter;Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "drawBlob", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "shape", "Lcom/openminis/app/mibot/bots/SingleShape;", "color", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/ui/geometry/Offset;", "r", "", "drawBlob-VaHalaU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/openminis/app/mibot/bots/SingleShape;JJF)V", "drawStar", "points", "inner", "drawStar-Bofmyp4", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJFIF)V", "drawHeart", "drawHeart-8wid-Y0", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJF)V", "drawTriangle", "drawTriangle-8wid-Y0", "drawDrop", "drawDrop-8wid-Y0", "drawGhost", "drawGhost-8wid-Y0", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SingleCharactersKt {
    private static final List<SingleCharacter> SingleCharacters = CollectionsKt.listOf((Object[]) new SingleCharacter[]{new SingleCharacter("Lagoon", SingleShape.CIRCLE, ColorKt.Color(4285513630L), null), new SingleCharacter("Sky Ghost", SingleShape.GHOST, ColorKt.Color(4288594920L), null), new SingleCharacter("Citrus Sun", SingleShape.STAR, ColorKt.Color(4294288931L), null), new SingleCharacter("Dusk Bloom", SingleShape.BLOB, ColorKt.Color(4292388552L), null), new SingleCharacter("Candy Heart", SingleShape.HEART, ColorKt.Color(4294092472L), null), new SingleCharacter("Mint Clover", SingleShape.LEAF, ColorKt.Color(4288337584L), null), new SingleCharacter("Golden Tri", SingleShape.TRIANGLE, ColorKt.Color(4293445706L), null), new SingleCharacter("Twilight Drop", SingleShape.DROP, ColorKt.Color(4287270104L), null), new SingleCharacter("Coral Pebble", SingleShape.BLOB, ColorKt.Color(4293954170L), null), new SingleCharacter("Violet Quad", SingleShape.SQUARE, ColorKt.Color(4288318680L), null), new SingleCharacter("Rose Pear", SingleShape.CIRCLE, ColorKt.Color(4294092480L), null), new SingleCharacter("Cloud Nine", SingleShape.CLOUD, ColorKt.Color(4287615188L), null), new SingleCharacter("Ink Ghost", SingleShape.GHOST, ColorKt.Color(4282006084L), null), new SingleCharacter("Chalk Heart", SingleShape.HEART, ColorKt.Color(4293453536L), null), new SingleCharacter("Silver Bloom", SingleShape.BLOB, ColorKt.Color(4290297544L), null), new SingleCharacter("Ember Dot", SingleShape.SQUARE, ColorKt.Color(4292905578L), null)});

    /* JADX INFO: compiled from: SingleCharacters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SingleShape.values().length];
            try {
                iArr[SingleShape.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SingleShape.SQUARE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SingleShape.STAR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[SingleShape.HEART.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[SingleShape.LEAF.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[SingleShape.TRIANGLE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[SingleShape.DROP.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[SingleShape.CLOUD.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[SingleShape.GHOST.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[SingleShape.BLOB.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SingleCharacterGlyph_6a0pyJM$lambda$2(SingleCharacter singleCharacter, Modifier modifier, float f, int i, int i2, Composer composer, int i3) {
        m9715SingleCharacterGlyph6a0pyJM(singleCharacter, modifier, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final List<SingleCharacter> getSingleCharacters() {
        return SingleCharacters;
    }

    public static final SingleCharacter singleCharacterAt(int index) {
        return SingleCharacters.get(((index % SingleCharacters.size()) + SingleCharacters.size()) % SingleCharacters.size());
    }

    /* JADX INFO: renamed from: SingleCharacterGlyph-6a0pyJM, reason: not valid java name */
    public static final void m9715SingleCharacterGlyph6a0pyJM(final SingleCharacter c, Modifier modifier, float size, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(c, "c");
        Composer $composer2 = $composer.startRestartGroup(-571184012);
        ComposerKt.sourceInformation($composer2, "C(SingleCharacterGlyph)P(!,2:c#ui.unit.Dp)53@2602L483,53@2585L500:SingleCharacters.kt#7b8u1x");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(c) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if ((i & 4) != 0) {
                size = Dp.m7946constructorimpl(36);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-571184012, $dirty, -1, "com.openminis.app.mibot.bots.SingleCharacterGlyph (SingleCharacters.kt:52)");
            }
            $composer2.startReplaceGroup(924187991);
            ComposerKt.sourceInformation($composer2, "CC(remember):SingleCharacters.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.mibot.bots.SingleCharactersKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SingleCharactersKt.SingleCharacterGlyph_6a0pyJM$lambda$1$lambda$0(c, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifier, (Function1) it$iv, $composer2, ($dirty >> 3) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier2 = modifier;
            final float f = size;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.bots.SingleCharactersKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SingleCharactersKt.SingleCharacterGlyph_6a0pyJM$lambda$2(c, modifier2, f, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SingleCharacterGlyph_6a0pyJM$lambda$1$lambda$0(SingleCharacter $c, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float w = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float h = Float.intBitsToFloat(bits$iv$iv$iv2);
        float cx = w / 2.0f;
        float cy = h / 2.0f;
        float r = Math.min(w, h) * 0.42f;
        SingleShape shape = $c.getShape();
        long jM9713getColor0d7_KjU = $c.m9713getColor0d7_KjU();
        long v1$iv$iv = Float.floatToRawIntBits(cx);
        long v2$iv$iv = Float.floatToRawIntBits(cy);
        m9716drawBlobVaHalaU(Canvas, shape, jM9713getColor0d7_KjU, Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), r);
        float eyeR = r * 0.13f;
        float eyeY = cy - (0.3f * r);
        float eyeDX = r * 0.38f;
        long jColor = ColorKt.Color(4279900706L);
        float x$iv = cx - eyeDX;
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv2 = Float.floatToRawIntBits(eyeY);
        DrawScope.m5763drawCircleVaOC9Bg$default(Canvas, jColor, eyeR, Offset.m4951constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, null, null, 0, 120, null);
        long jColor2 = ColorKt.Color(4279900706L);
        float x$iv2 = cx + eyeDX;
        long v1$iv$iv3 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv3 = Float.floatToRawIntBits(eyeY);
        DrawScope.m5763drawCircleVaOC9Bg$default(Canvas, jColor2, eyeR, Offset.m4951constructorimpl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: drawBlob-VaHalaU, reason: not valid java name */
    private static final void m9716drawBlobVaHalaU(DrawScope $this$drawBlob_u2dVaHalaU, SingleShape shape, long color, long c, float r) {
        switch (WhenMappings.$EnumSwitchMapping$0[shape.ordinal()]) {
            case 1:
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, r, c, 0.0f, null, null, 0, 120, null);
                return;
            case 2:
                int bits$iv$iv$iv = (int) (c >> 32);
                float x$iv = Float.intBitsToFloat(bits$iv$iv$iv) - r;
                int bits$iv$iv$iv2 = (int) (c & 4294967295L);
                float y$iv = Float.intBitsToFloat(bits$iv$iv$iv2) - r;
                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                float f = 2;
                float width$iv = r * f;
                long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
                long v2$iv$iv2 = Float.floatToRawIntBits(f * r);
                long jM5019constructorimpl = Size.m5019constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
                float height$iv = r * 0.45f;
                long v1$iv$iv3 = Float.floatToRawIntBits(height$iv);
                long v2$iv$iv3 = Float.floatToRawIntBits(height$iv);
                DrawScope.m5778drawRoundRectuAw5IA$default($this$drawBlob_u2dVaHalaU, color, jM4951constructorimpl, jM5019constructorimpl, CornerRadius.m4913constructorimpl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), null, 0.0f, null, 0, 240, null);
                return;
            case 3:
                m9720drawStarBofmyp4($this$drawBlob_u2dVaHalaU, color, c, r, 8, 0.78f);
                return;
            case 4:
                m9719drawHeart8widY0($this$drawBlob_u2dVaHalaU, color, c, r);
                return;
            case 5:
                float d = 0.62f * r;
                int bits$iv$iv$iv3 = (int) (c >> 32);
                float x$iv2 = Float.intBitsToFloat(bits$iv$iv$iv3);
                int bits$iv$iv$iv4 = (int) (c & 4294967295L);
                float y$iv2 = Float.intBitsToFloat(bits$iv$iv$iv4) - (0.45f * r);
                long v1$iv$iv4 = Float.floatToRawIntBits(x$iv2);
                long v2$iv$iv4 = Float.floatToRawIntBits(y$iv2);
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, d, Offset.m4951constructorimpl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), 0.0f, null, null, 0, 120, null);
                int bits$iv$iv$iv5 = (int) (c >> 32);
                float x$iv3 = Float.intBitsToFloat(bits$iv$iv$iv5) - (r * 0.55f);
                int bits$iv$iv$iv6 = (int) (c & 4294967295L);
                float y$iv3 = Float.intBitsToFloat(bits$iv$iv$iv6) + (r * 0.35f);
                long v1$iv$iv5 = Float.floatToRawIntBits(x$iv3);
                long v2$iv$iv5 = Float.floatToRawIntBits(y$iv3);
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, d, Offset.m4951constructorimpl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)), 0.0f, null, null, 0, 120, null);
                int bits$iv$iv$iv7 = (int) (c >> 32);
                float x$iv4 = Float.intBitsToFloat(bits$iv$iv$iv7) + (0.55f * r);
                int bits$iv$iv$iv8 = (int) (c & 4294967295L);
                float y$iv4 = Float.intBitsToFloat(bits$iv$iv$iv8) + (r * 0.35f);
                long v1$iv$iv6 = Float.floatToRawIntBits(x$iv4);
                long v2$iv$iv6 = Float.floatToRawIntBits(y$iv4);
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, d, Offset.m4951constructorimpl((v1$iv$iv6 << 32) | (v2$iv$iv6 & 4294967295L)), 0.0f, null, null, 0, 120, null);
                return;
            case 6:
                m9721drawTriangle8widY0($this$drawBlob_u2dVaHalaU, color, c, r);
                return;
            case 7:
                m9717drawDrop8widY0($this$drawBlob_u2dVaHalaU, color, c, r);
                return;
            case 8:
                float d2 = 0.6f * r;
                int bits$iv$iv$iv9 = (int) (c >> 32);
                float x$iv5 = Float.intBitsToFloat(bits$iv$iv$iv9) - (r * 0.5f);
                int bits$iv$iv$iv10 = (int) (c & 4294967295L);
                float y$iv5 = Float.intBitsToFloat(bits$iv$iv$iv10);
                long v1$iv$iv7 = Float.floatToRawIntBits(x$iv5);
                long v2$iv$iv7 = Float.floatToRawIntBits(y$iv5);
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, d2, Offset.m4951constructorimpl((v1$iv$iv7 << 32) | (v2$iv$iv7 & 4294967295L)), 0.0f, null, null, 0, 120, null);
                int bits$iv$iv$iv11 = (int) (c >> 32);
                float x$iv6 = Float.intBitsToFloat(bits$iv$iv$iv11);
                int bits$iv$iv$iv12 = (int) (c & 4294967295L);
                float y$iv6 = Float.intBitsToFloat(bits$iv$iv$iv12) - (0.35f * r);
                long v1$iv$iv8 = Float.floatToRawIntBits(x$iv6);
                long v2$iv$iv8 = Float.floatToRawIntBits(y$iv6);
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, d2, Offset.m4951constructorimpl((v1$iv$iv8 << 32) | (v2$iv$iv8 & 4294967295L)), 0.0f, null, null, 0, 120, null);
                int bits$iv$iv$iv13 = (int) (c >> 32);
                float x$iv7 = Float.intBitsToFloat(bits$iv$iv$iv13) + (0.5f * r);
                int bits$iv$iv$iv14 = (int) (c & 4294967295L);
                float y$iv7 = Float.intBitsToFloat(bits$iv$iv$iv14);
                long v1$iv$iv9 = Float.floatToRawIntBits(x$iv7);
                long v2$iv$iv9 = Float.floatToRawIntBits(y$iv7);
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, d2, Offset.m4951constructorimpl((v1$iv$iv9 << 32) | (v2$iv$iv9 & 4294967295L)), 0.0f, null, null, 0, 120, null);
                int bits$iv$iv$iv15 = (int) (c >> 32);
                float x$iv8 = Float.intBitsToFloat(bits$iv$iv$iv15) - (r * 0.9f);
                int bits$iv$iv$iv16 = (int) (c & 4294967295L);
                float y$iv8 = Float.intBitsToFloat(bits$iv$iv$iv16) - (r * 0.1f);
                long v1$iv$iv10 = Float.floatToRawIntBits(x$iv8);
                long v2$iv$iv10 = Float.floatToRawIntBits(y$iv8);
                long jM4951constructorimpl2 = Offset.m4951constructorimpl((v1$iv$iv10 << 32) | (v2$iv$iv10 & 4294967295L));
                float width$iv2 = 1.8f * r;
                long v1$iv$iv11 = Float.floatToRawIntBits(width$iv2);
                long v2$iv$iv11 = Float.floatToRawIntBits(r * 0.9f);
                long jM5019constructorimpl2 = Size.m5019constructorimpl((v1$iv$iv11 << 32) | (v2$iv$iv11 & 4294967295L));
                float x$iv9 = 0.3f * r;
                long v1$iv$iv12 = Float.floatToRawIntBits(x$iv9);
                long v2$iv$iv12 = Float.floatToRawIntBits(x$iv9);
                DrawScope.m5778drawRoundRectuAw5IA$default($this$drawBlob_u2dVaHalaU, color, jM4951constructorimpl2, jM5019constructorimpl2, CornerRadius.m4913constructorimpl((v1$iv$iv12 << 32) | (v2$iv$iv12 & 4294967295L)), null, 0.0f, null, 0, 240, null);
                return;
            case 9:
                m9718drawGhost8widY0($this$drawBlob_u2dVaHalaU, color, c, r);
                return;
            case 10:
                int bits$iv$iv$iv17 = (int) (c >> 32);
                float x$iv10 = Float.intBitsToFloat(bits$iv$iv$iv17) - (r * 0.18f);
                int bits$iv$iv$iv18 = (int) (c & 4294967295L);
                float y$iv9 = Float.intBitsToFloat(bits$iv$iv$iv18);
                long v1$iv$iv13 = Float.floatToRawIntBits(x$iv10);
                long v2$iv$iv13 = Float.floatToRawIntBits(y$iv9);
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, r, Offset.m4951constructorimpl((v1$iv$iv13 << 32) | (v2$iv$iv13 & 4294967295L)), 0.0f, null, null, 0, 120, null);
                int bits$iv$iv$iv19 = (int) (c >> 32);
                float x$iv11 = Float.intBitsToFloat(bits$iv$iv$iv19) + (0.22f * r);
                int bits$iv$iv$iv20 = (int) (c & 4294967295L);
                float y$iv10 = Float.intBitsToFloat(bits$iv$iv$iv20) - (r * 0.1f);
                long v1$iv$iv14 = Float.floatToRawIntBits(x$iv11);
                long v2$iv$iv14 = Float.floatToRawIntBits(y$iv10);
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, r * 0.94f, Offset.m4951constructorimpl((v1$iv$iv14 << 32) | (v2$iv$iv14 & 4294967295L)), 0.0f, null, null, 0, 120, null);
                int bits$iv$iv$iv21 = (int) (c >> 32);
                float x$iv12 = Float.intBitsToFloat(bits$iv$iv$iv21);
                int bits$iv$iv$iv22 = (int) (c & 4294967295L);
                float y$iv11 = Float.intBitsToFloat(bits$iv$iv$iv22) + (r * 0.18f);
                long v1$iv$iv15 = Float.floatToRawIntBits(x$iv12);
                long v2$iv$iv15 = Float.floatToRawIntBits(y$iv11);
                DrawScope.m5763drawCircleVaOC9Bg$default($this$drawBlob_u2dVaHalaU, color, r * 0.9f, Offset.m4951constructorimpl((v1$iv$iv15 << 32) | (v2$iv$iv15 & 4294967295L)), 0.0f, null, null, 0, 120, null);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: drawStar-Bofmyp4, reason: not valid java name */
    private static final void m9720drawStarBofmyp4(DrawScope $this$drawStar_u2dBofmyp4, long color, long c, float r, int points, float inner) {
        Path path = AndroidPath_androidKt.Path();
        int i = points * 2;
        for (int i2 = 0; i2 < i; i2++) {
            double ang = ((((double) i2) * 3.141592653589793d) / ((double) points)) - 1.5707963267948966d;
            float rad = i2 % 2 == 0 ? r : r * inner;
            int bits$iv$iv$iv = (int) (c >> 32);
            float x = Float.intBitsToFloat(bits$iv$iv$iv) + ((float) (Math.cos(ang) * ((double) rad)));
            int bits$iv$iv$iv2 = (int) (4294967295L & c);
            float y = Float.intBitsToFloat(bits$iv$iv$iv2) + ((float) (Math.sin(ang) * ((double) rad)));
            if (i2 == 0) {
                path.moveTo(x, y);
            } else {
                path.lineTo(x, y);
            }
        }
        path.close();
        DrawScope.m5772drawPathLG529CI$default($this$drawStar_u2dBofmyp4, path, color, 0.0f, null, null, 0, 60, null);
    }

    /* JADX INFO: renamed from: drawHeart-8wid-Y0, reason: not valid java name */
    private static final void m9719drawHeart8widY0(DrawScope $this$drawHeart_u2d8wid_u2dY0, long color, long c, float r) {
        Path path = AndroidPath_androidKt.Path();
        int bits$iv$iv$iv = (int) (c >> 32);
        int bits$iv$iv$iv2 = (int) (c & 4294967295L);
        path.moveTo(Float.intBitsToFloat(bits$iv$iv$iv), Float.intBitsToFloat(bits$iv$iv$iv2) + (r * 0.9f));
        int bits$iv$iv$iv3 = (int) (c >> 32);
        int bits$iv$iv$iv4 = (int) (c & 4294967295L);
        int bits$iv$iv$iv5 = (int) (c >> 32);
        int bits$iv$iv$iv6 = (int) (c & 4294967295L);
        int bits$iv$iv$iv7 = (int) (c >> 32);
        int bits$iv$iv$iv8 = (int) (c & 4294967295L);
        path.cubicTo(Float.intBitsToFloat(bits$iv$iv$iv3) - (r * 1.2f), Float.intBitsToFloat(bits$iv$iv$iv4) + (r * 0.1f), Float.intBitsToFloat(bits$iv$iv$iv5) - (r * 0.9f), Float.intBitsToFloat(bits$iv$iv$iv6) - (r * 0.9f), Float.intBitsToFloat(bits$iv$iv$iv7), Float.intBitsToFloat(bits$iv$iv$iv8) - (0.3f * r));
        int bits$iv$iv$iv9 = (int) (c >> 32);
        int bits$iv$iv$iv10 = (int) (c & 4294967295L);
        int bits$iv$iv$iv11 = (int) (c >> 32);
        int bits$iv$iv$iv12 = (int) (c & 4294967295L);
        int bits$iv$iv$iv13 = (int) (c >> 32);
        int bits$iv$iv$iv14 = (int) (4294967295L & c);
        path.cubicTo((r * 0.9f) + Float.intBitsToFloat(bits$iv$iv$iv9), Float.intBitsToFloat(bits$iv$iv$iv10) - (r * 0.9f), Float.intBitsToFloat(bits$iv$iv$iv11) + (1.2f * r), Float.intBitsToFloat(bits$iv$iv$iv12) + (0.1f * r), Float.intBitsToFloat(bits$iv$iv$iv13), Float.intBitsToFloat(bits$iv$iv$iv14) + (0.9f * r));
        DrawScope.m5772drawPathLG529CI$default($this$drawHeart_u2d8wid_u2dY0, path, color, 0.0f, null, null, 0, 60, null);
    }

    /* JADX INFO: renamed from: drawTriangle-8wid-Y0, reason: not valid java name */
    private static final void m9721drawTriangle8widY0(DrawScope $this$drawTriangle_u2d8wid_u2dY0, long color, long c, float r) {
        Path path = AndroidPath_androidKt.Path();
        int bits$iv$iv$iv = (int) (c >> 32);
        int bits$iv$iv$iv2 = (int) (c & 4294967295L);
        path.moveTo(Float.intBitsToFloat(bits$iv$iv$iv), Float.intBitsToFloat(bits$iv$iv$iv2) - r);
        int bits$iv$iv$iv3 = (int) (c >> 32);
        int bits$iv$iv$iv4 = (int) (c & 4294967295L);
        path.lineTo(Float.intBitsToFloat(bits$iv$iv$iv3) + r, Float.intBitsToFloat(bits$iv$iv$iv4) + (r * 0.8f));
        int bits$iv$iv$iv5 = (int) (c >> 32);
        int bits$iv$iv$iv6 = (int) (4294967295L & c);
        path.lineTo(Float.intBitsToFloat(bits$iv$iv$iv5) - r, Float.intBitsToFloat(bits$iv$iv$iv6) + (0.8f * r));
        path.close();
        DrawScope.m5772drawPathLG529CI$default($this$drawTriangle_u2d8wid_u2dY0, path, color, 0.0f, null, null, 0, 60, null);
    }

    /* JADX INFO: renamed from: drawDrop-8wid-Y0, reason: not valid java name */
    private static final void m9717drawDrop8widY0(DrawScope $this$drawDrop_u2d8wid_u2dY0, long color, long c, float r) {
        Path path = AndroidPath_androidKt.Path();
        int bits$iv$iv$iv = (int) (c >> 32);
        int bits$iv$iv$iv2 = (int) (c & 4294967295L);
        path.moveTo(Float.intBitsToFloat(bits$iv$iv$iv), Float.intBitsToFloat(bits$iv$iv$iv2) - r);
        int bits$iv$iv$iv3 = (int) (c >> 32);
        int bits$iv$iv$iv4 = (int) (c & 4294967295L);
        int bits$iv$iv$iv5 = (int) (c >> 32);
        int bits$iv$iv$iv6 = (int) (c & 4294967295L);
        int bits$iv$iv$iv7 = (int) (c >> 32);
        int bits$iv$iv$iv8 = (int) (c & 4294967295L);
        path.cubicTo(Float.intBitsToFloat(bits$iv$iv$iv3) + (r * 0.9f), Float.intBitsToFloat(bits$iv$iv$iv4) + (r * 0.2f), Float.intBitsToFloat(bits$iv$iv$iv5) + (r * 0.6f), Float.intBitsToFloat(bits$iv$iv$iv6) + r, Float.intBitsToFloat(bits$iv$iv$iv7), Float.intBitsToFloat(bits$iv$iv$iv8) + (0.85f * r));
        int bits$iv$iv$iv9 = (int) (c >> 32);
        int bits$iv$iv$iv10 = (int) (c & 4294967295L);
        int bits$iv$iv$iv11 = (int) (c >> 32);
        int bits$iv$iv$iv12 = (int) (c & 4294967295L);
        int bits$iv$iv$iv13 = (int) (c >> 32);
        int bits$iv$iv$iv14 = (int) (4294967295L & c);
        path.cubicTo(Float.intBitsToFloat(bits$iv$iv$iv9) - (0.6f * r), Float.intBitsToFloat(bits$iv$iv$iv10) + r, Float.intBitsToFloat(bits$iv$iv$iv11) - (0.9f * r), Float.intBitsToFloat(bits$iv$iv$iv12) + (0.2f * r), Float.intBitsToFloat(bits$iv$iv$iv13), Float.intBitsToFloat(bits$iv$iv$iv14) - r);
        DrawScope.m5772drawPathLG529CI$default($this$drawDrop_u2d8wid_u2dY0, path, color, 0.0f, null, null, 0, 60, null);
    }

    /* JADX INFO: renamed from: drawGhost-8wid-Y0, reason: not valid java name */
    private static final void m9718drawGhost8widY0(DrawScope $this$drawGhost_u2d8wid_u2dY0, long color, long c, float r) {
        Path path = AndroidPath_androidKt.Path();
        char c2 = ' ';
        int bits$iv$iv$iv = (int) (c >> 32);
        int bits$iv$iv$iv2 = (int) (c & 4294967295L);
        path.moveTo(Float.intBitsToFloat(bits$iv$iv$iv) - (r * 0.8f), Float.intBitsToFloat(bits$iv$iv$iv2) + (r * 0.9f));
        int bits$iv$iv$iv3 = (int) (c >> 32);
        int bits$iv$iv$iv4 = (int) (c & 4294967295L);
        path.lineTo(Float.intBitsToFloat(bits$iv$iv$iv3) - (r * 0.8f), Float.intBitsToFloat(bits$iv$iv$iv4) - (0.2f * r));
        int bits$iv$iv$iv5 = (int) (c >> 32);
        int bits$iv$iv$iv6 = (int) (c & 4294967295L);
        int bits$iv$iv$iv7 = (int) (c >> 32);
        int bits$iv$iv$iv8 = (int) (c & 4294967295L);
        path.arcTo(new Rect(Float.intBitsToFloat(bits$iv$iv$iv5) - (r * 0.8f), Float.intBitsToFloat(bits$iv$iv$iv6) - (r * 0.9f), Float.intBitsToFloat(bits$iv$iv$iv7) + (r * 0.8f), Float.intBitsToFloat(bits$iv$iv$iv8) + (0.5f * r)), 180.0f, 180.0f, false);
        int bits$iv$iv$iv9 = (int) (c >> 32);
        int bits$iv$iv$iv10 = (int) (c & 4294967295L);
        path.lineTo(Float.intBitsToFloat(bits$iv$iv$iv9) + (r * 0.8f), Float.intBitsToFloat(bits$iv$iv$iv10) + (r * 0.9f));
        int i = 1;
        while (i < 4) {
            int bits$iv$iv$iv11 = (int) (c >> c2);
            float x0 = (Float.intBitsToFloat(bits$iv$iv$iv11) + (r * 0.8f)) - (((r * 1.6f) / 3.0f) * i);
            float x1 = x0 - ((1.6f * r) / 6.0f);
            int bits$iv$iv$iv12 = (int) (c & 4294967295L);
            path.lineTo(x0, Float.intBitsToFloat(bits$iv$iv$iv12) + (0.6f * r));
            int bits$iv$iv$iv13 = (int) (c & 4294967295L);
            path.lineTo(x1, Float.intBitsToFloat(bits$iv$iv$iv13) + (r * 0.9f));
            i++;
            c2 = ' ';
        }
        path.close();
        DrawScope.m5772drawPathLG529CI$default($this$drawGhost_u2d8wid_u2dY0, path, color, 0.0f, null, null, 0, 60, null);
    }
}
