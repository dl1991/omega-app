package com.openminis.app.ui.chat;

import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContextUsageHintUi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001aC\u0010\u0005\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"contextUsageAnnotatedText", "Landroidx/compose/ui/text/AnnotatedString;", "hint", "Lcom/openminis/app/ui/chat/ContextUsageHint;", "(Lcom/openminis/app/ui/chat/ContextUsageHint;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/AnnotatedString;", "contextUsageGlow", "Landroidx/compose/ui/Modifier;", "tier", "Lcom/openminis/app/ui/chat/ContextUsage$Tier;", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "thickness", "blurRadius", "animate", "", "contextUsageGlow-Cxxc4bg", "(Landroidx/compose/ui/Modifier;Lcom/openminis/app/ui/chat/ContextUsage$Tier;FFFZLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "app_githubDebug"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ContextUsageHintUiKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final AnnotatedString contextUsageAnnotatedText(ContextUsageHint hint, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        String it;
        int start;
        Intrinsics.checkNotNullParameter(hint, "hint");
        $composer.startReplaceGroup(-123279392);
        ComposerKt.sourceInformation($composer, "C(contextUsageAnnotatedText)106@5056L63,109@5304L24,110@5373L29:ContextUsageHintUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-123279392, $changed, -1, "com.openminis.app.ui.chat.contextUsageAnnotatedText (ContextUsageHintUi.kt:103)");
        }
        int start2 = 0;
        String percent = (String) CollectionsKt.getOrNull(hint.getHighlights(), 0);
        if (percent == null) {
            percent = "";
        }
        int i = 1;
        String str = (String) CollectionsKt.getOrNull(hint.getHighlights(), 1);
        String size = str != null ? str : "";
        String context = StringResources_androidKt.stringResource(R.string.chat_context_usage_hint, new Object[]{percent, size}, $composer, 0);
        String it2 = hint.getQuotaText();
        if (it2 == null || (it = context + " · " + it2) == null) {
            it = context;
        }
        long highlight = ContextUsageColors.INSTANCE.m494textHighlightXeAY9LY(hint.getTier(), $composer, 48);
        long quotaHighlight = ContextUsageColors.INSTANCE.m494textHighlightXeAY9LY(hint.getQuotaTier(), $composer, 48);
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker) null);
        AnnotatedString.Builder $this$contextUsageAnnotatedText_u24lambda_u241 = builder;
        $this$contextUsageAnnotatedText_u24lambda_u241.append(it);
        for (String segment : hint.getHighlights()) {
            if ((segment.length() == 0 ? i : start2) == 0) {
                int start3 = StringsKt.indexOf$default(context, segment, 0, false, 6, (Object) null);
                if (start3 >= 0) {
                    AnnotatedString.Builder $this$contextUsageAnnotatedText_u24lambda_u242 = $this$contextUsageAnnotatedText_u24lambda_u241;
                    $this$contextUsageAnnotatedText_u24lambda_u242.addStyle(new SpanStyle(highlight, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null), start3, start3 + segment.length());
                    $this$contextUsageAnnotatedText_u24lambda_u241 = $this$contextUsageAnnotatedText_u24lambda_u242;
                    builder = builder;
                    start2 = 0;
                    i = 1;
                } else {
                    start2 = 0;
                    i = 1;
                }
            } else {
                start2 = 0;
                i = 1;
            }
        }
        AnnotatedString.Builder builder2 = builder;
        AnnotatedString.Builder $this$contextUsageAnnotatedText_u24lambda_u243 = $this$contextUsageAnnotatedText_u24lambda_u241;
        String q = hint.getQuotaHighlight();
        String str2 = q;
        if (!(str2 == null || str2.length() == 0) && hint.getQuotaTier() != ContextUsage.Tier.NORMAL && (start = StringsKt.indexOf$default(it, q, context.length(), false, 4, (Object) null)) >= 0) {
            $this$contextUsageAnnotatedText_u24lambda_u243.addStyle(new SpanStyle(quotaHighlight, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null), start, q.length() + start);
        }
        AnnotatedString annotatedString = builder2.toAnnotatedString();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return annotatedString;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: contextUsageGlow-Cxxc4bg, reason: not valid java name */
    public static final Modifier m496contextUsageGlowCxxc4bg(Modifier $this$contextUsageGlow_u2dCxxc4bg, ContextUsage.Tier tier, float cornerRadius, float thickness, float blurRadius, boolean animate, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        State state;
        Intrinsics.checkNotNullParameter($this$contextUsageGlow_u2dCxxc4bg, "$this$contextUsageGlow");
        Intrinsics.checkNotNullParameter(tier, "tier");
        $composer.startReplaceGroup(-441317042);
        ComposerKt.sourceInformation($composer, "C(contextUsageGlow)P(4,2:c#ui.unit.Dp,3:c#ui.unit.Dp,1:c#ui.unit.Dp)197@9073L3180:ContextUsageHintUi.kt#6dln9g");
        float cornerRadius2 = (i & 2) != 0 ? Dp.constructor-impl(22) : cornerRadius;
        float thickness2 = (i & 4) != 0 ? Dp.constructor-impl(22) : thickness;
        float blurRadius2 = (i & 8) != 0 ? Dp.constructor-impl(16) : blurRadius;
        boolean animate2 = (i & 16) != 0 ? true : animate;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-441317042, $changed, -1, "com.openminis.app.ui.chat.contextUsageGlow (ContextUsageHintUi.kt:169)");
        }
        Color colorM493glowijrfgN4 = ContextUsageColors.INSTANCE.m493glowijrfgN4(tier);
        if (colorM493glowijrfgN4 == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return $this$contextUsageGlow_u2dCxxc4bg;
        }
        final long color = colorM493glowijrfgN4.unbox-impl();
        final float base = ContextUsageColors.INSTANCE.glowAlpha(tier);
        $composer.startReplaceGroup(698825794);
        ComposerKt.sourceInformation($composer, "187@8806L24,188@8839L168");
        if (tier == ContextUsage.Tier.CRITICAL && animate2) {
            final State tick = DecorativeAnimationKt.rememberDecorativeTick($composer, 0);
            $composer.startReplaceGroup(698829017);
            ComposerKt.sourceInformation($composer, "CC(remember):ContextUsageHintUi.kt#9igjgp");
            boolean invalid$iv = $composer.changed(tick) | $composer.changed(base);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.chat.ContextUsageHintUiKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return Float.valueOf(ContextUsageHintUiKt.contextUsageGlow_Cxxc4bg$lambda$3$lambda$2(base, tick));
                    }
                });
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            state = (State) it$iv;
            $composer.endReplaceGroup();
        } else {
            state = null;
        }
        $composer.endReplaceGroup();
        final State alphaState = state;
        $composer.startReplaceGroup(698839517);
        ComposerKt.sourceInformation($composer, "CC(remember):ContextUsageHintUi.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(alphaState) | $composer.changed(base) | (((($changed & 7168) ^ 3072) > 2048 && $composer.changed(thickness2)) || ($changed & 3072) == 2048) | (((($changed & 896) ^ 384) > 256 && $composer.changed(cornerRadius2)) || ($changed & 384) == 256) | ((((57344 & $changed) ^ 24576) > 16384 && $composer.changed(blurRadius2)) || ($changed & 24576) == 16384) | $composer.changed(color);
        Object value$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || value$iv2 == Composer.Companion.getEmpty()) {
            final float f = thickness2;
            final float f2 = cornerRadius2;
            final float f3 = blurRadius2;
            value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ContextUsageHintUiKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return ContextUsageHintUiKt.contextUsageGlow_Cxxc4bg$lambda$8$lambda$7(alphaState, base, f, f2, f3, color, (ContentDrawScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv2);
        }
        $composer.endReplaceGroup();
        Modifier modifierDrawWithContent = DrawModifierKt.drawWithContent($this$contextUsageGlow_u2dCxxc4bg, (Function1) value$iv2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return modifierDrawWithContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float contextUsageGlow_Cxxc4bg$lambda$3$lambda$2(float $base, State $tick) {
        return ((DecorativeAnimationKt.decorativePingPong(DecorativeAnimationKt.decorativePhase$default(((Number) $tick.getValue()).longValue(), 5200, 0, 4, (Object) null)) * 0.6f) + 0.7f) * $base;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit contextUsageGlow_Cxxc4bg$lambda$8$lambda$7(State $alphaState, float $base, float $thickness, float $cornerRadius, float $blurRadius, long $color, ContentDrawScope $this$drawWithContent) {
        Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
        $this$drawWithContent.drawContent();
        float alpha = $alphaState != null ? ((Number) $alphaState.getValue()).floatValue() : $base;
        float strokePx = $this$drawWithContent.toPx-0680j_4($thickness);
        float radiusPx = $this$drawWithContent.toPx-0680j_4($cornerRadius);
        float blurPx = $this$drawWithContent.toPx-0680j_4($blurRadius);
        if (alpha <= 0.001f || strokePx <= 0.0f) {
            return Unit.INSTANCE;
        }
        DrawScope $this$drawIntoCanvas$iv = (DrawScope) $this$drawWithContent;
        Canvas canvas = $this$drawIntoCanvas$iv.getDrawContext().getCanvas();
        android.graphics.Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        int save = nativeCanvas.save();
        Path $this$contextUsageGlow_Cxxc4bg_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u244 = new Path();
        long arg0$iv = $this$drawWithContent.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = $this$drawWithContent.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        $this$contextUsageGlow_Cxxc4bg_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u244.addRoundRect(0.0f, 0.0f, fIntBitsToFloat, Float.intBitsToFloat(bits$iv$iv$iv2), radiusPx, radiusPx, Path.Direction.CW);
        nativeCanvas.clipPath($this$contextUsageGlow_Cxxc4bg_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u244);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(strokePx);
        paint.setColor(android.graphics.Color.argb(RangesKt.coerceIn((int) (alpha * 255.0f), 0, 255), (int) (Color.getRed-impl($color) * 255.0f), (int) (Color.getGreen-impl($color) * 255.0f), (int) (255.0f * Color.getBlue-impl($color))));
        paint.setMaskFilter(new BlurMaskFilter(blurPx, BlurMaskFilter.Blur.NORMAL));
        nativeCanvas.drawPath($this$contextUsageGlow_Cxxc4bg_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u244, paint);
        nativeCanvas.restoreToCount(save);
        return Unit.INSTANCE;
    }
}
