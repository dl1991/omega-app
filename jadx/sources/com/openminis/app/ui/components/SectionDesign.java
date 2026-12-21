package com.openminis.app.ui.components;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.ui.theme.ThemeKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: SectionDesign.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010%\u001a\u00020&H\u0007¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020&H\u0007¢\u0006\u0004\b*\u0010(J\u000f\u0010+\u001a\u00020&H\u0007¢\u0006\u0004\b,\u0010(J\u000f\u0010-\u001a\u00020&H\u0007¢\u0006\u0004\b.\u0010(R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001c\u0010\u0007R\u0013\u0010\u001d\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001e\u0010\u0007R\u0013\u0010\u001f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b \u0010\u0007R\u0013\u0010!\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\"\u0010\u0007R\u0013\u0010#\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b$\u0010\u0007¨\u0006/"}, d2 = {"Lcom/openminis/app/ui/components/SectionDesign;", "", "<init>", "()V", "ScreenHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "getScreenHorizontalPadding-D9Ej5fM", "()F", "F", "CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getCardShape", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "FirstSectionTopGap", "getFirstSectionTopGap-D9Ej5fM", "SectionTopGap", "getSectionTopGap-D9Ej5fM", "HeaderToCardGap", "getHeaderToCardGap-D9Ej5fM", "CardToFooterGap", "getCardToFooterGap-D9Ej5fM", "InterRowGap", "getInterRowGap-D9Ej5fM", "RowMinHeight", "getRowMinHeight-D9Ej5fM", "TextFieldMinHeight", "getTextFieldMinHeight-D9Ej5fM", "RowHorizontalPadding", "getRowHorizontalPadding-D9Ej5fM", "RowVerticalPadding", "getRowVerticalPadding-D9Ej5fM", "CardInnerVerticalPadding", "getCardInnerVerticalPadding-D9Ej5fM", "DividerThickness", "getDividerThickness-D9Ej5fM", "DividerStartInset", "getDividerStartInset-D9Ej5fM", "cardColor", "Landroidx/compose/ui/graphics/Color;", "cardColor-WaAFU9c", "(Landroidx/compose/runtime/Composer;I)J", "screenBackgroundColor", "screenBackgroundColor-WaAFU9c", "dividerColor", "dividerColor-WaAFU9c", "footerColor", "footerColor-WaAFU9c", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SectionDesign {
    public static final int $stable = 0;
    public static final SectionDesign INSTANCE = new SectionDesign();
    private static final float ScreenHorizontalPadding = Dp.m7946constructorimpl(16);
    private static final RoundedCornerShape CardShape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
    private static final float FirstSectionTopGap = Dp.m7946constructorimpl(16);
    private static final float SectionTopGap = Dp.m7946constructorimpl(24);
    private static final float HeaderToCardGap = Dp.m7946constructorimpl(8);
    private static final float CardToFooterGap = Dp.m7946constructorimpl(8);
    private static final float InterRowGap = Dp.m7946constructorimpl(8);
    private static final float RowMinHeight = Dp.m7946constructorimpl(44);
    private static final float TextFieldMinHeight = Dp.m7946constructorimpl(56);
    private static final float RowHorizontalPadding = Dp.m7946constructorimpl(16);
    private static final float RowVerticalPadding = Dp.m7946constructorimpl(10);
    private static final float CardInnerVerticalPadding = Dp.m7946constructorimpl(6);
    private static final float DividerThickness = Dp.m7946constructorimpl((float) 0.5d);
    private static final float DividerStartInset = Dp.m7946constructorimpl(16);

    private SectionDesign() {
    }

    /* JADX INFO: renamed from: getScreenHorizontalPadding-D9Ej5fM, reason: not valid java name */
    public final float m11144getScreenHorizontalPaddingD9Ej5fM() {
        return ScreenHorizontalPadding;
    }

    public final RoundedCornerShape getCardShape() {
        return CardShape;
    }

    /* JADX INFO: renamed from: getFirstSectionTopGap-D9Ej5fM, reason: not valid java name */
    public final float m11138getFirstSectionTopGapD9Ej5fM() {
        return FirstSectionTopGap;
    }

    /* JADX INFO: renamed from: getSectionTopGap-D9Ej5fM, reason: not valid java name */
    public final float m11145getSectionTopGapD9Ej5fM() {
        return SectionTopGap;
    }

    /* JADX INFO: renamed from: getHeaderToCardGap-D9Ej5fM, reason: not valid java name */
    public final float m11139getHeaderToCardGapD9Ej5fM() {
        return HeaderToCardGap;
    }

    /* JADX INFO: renamed from: getCardToFooterGap-D9Ej5fM, reason: not valid java name */
    public final float m11135getCardToFooterGapD9Ej5fM() {
        return CardToFooterGap;
    }

    /* JADX INFO: renamed from: getInterRowGap-D9Ej5fM, reason: not valid java name */
    public final float m11140getInterRowGapD9Ej5fM() {
        return InterRowGap;
    }

    /* JADX INFO: renamed from: getRowMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m11142getRowMinHeightD9Ej5fM() {
        return RowMinHeight;
    }

    /* JADX INFO: renamed from: getTextFieldMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m11146getTextFieldMinHeightD9Ej5fM() {
        return TextFieldMinHeight;
    }

    /* JADX INFO: renamed from: getRowHorizontalPadding-D9Ej5fM, reason: not valid java name */
    public final float m11141getRowHorizontalPaddingD9Ej5fM() {
        return RowHorizontalPadding;
    }

    /* JADX INFO: renamed from: getRowVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m11143getRowVerticalPaddingD9Ej5fM() {
        return RowVerticalPadding;
    }

    /* JADX INFO: renamed from: getCardInnerVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m11134getCardInnerVerticalPaddingD9Ej5fM() {
        return CardInnerVerticalPadding;
    }

    /* JADX INFO: renamed from: getDividerThickness-D9Ej5fM, reason: not valid java name */
    public final float m11137getDividerThicknessD9Ej5fM() {
        return DividerThickness;
    }

    /* JADX INFO: renamed from: getDividerStartInset-D9Ej5fM, reason: not valid java name */
    public final float m11136getDividerStartInsetD9Ej5fM() {
        return DividerStartInset;
    }

    /* JADX INFO: renamed from: cardColor-WaAFU9c, reason: not valid java name */
    public final long m11131cardColorWaAFU9c(Composer $composer, int $changed) {
        long surfaceContainerLow;
        ComposerKt.sourceInformationMarkerStart($composer, 1401351036, "C(cardColor)89@3959L7:SectionDesign.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1401351036, $changed, -1, "com.openminis.app.ui.components.SectionDesign.cardColor (SectionDesign.kt:89)");
        }
        ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localMibotActive);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (((Boolean) objConsume).booleanValue()) {
            $composer.startReplaceGroup(1592675354);
            ComposerKt.sourceInformation($composer, "89@4011L6");
            surfaceContainerLow = MibotTokens.INSTANCE.m9796cardWaAFU9c($composer, 6);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(1592676839);
            ComposerKt.sourceInformation($composer, "90@4045L11");
            surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceContainerLow();
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return surfaceContainerLow;
    }

    /* JADX INFO: renamed from: screenBackgroundColor-WaAFU9c, reason: not valid java name */
    public final long m11147screenBackgroundColorWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 776156582, "C(screenBackgroundColor)98@4466L11:SectionDesign.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(776156582, $changed, -1, "com.openminis.app.ui.components.SectionDesign.screenBackgroundColor (SectionDesign.kt:98)");
        }
        long background = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getBackground();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return background;
    }

    /* JADX INFO: renamed from: dividerColor-WaAFU9c, reason: not valid java name */
    public final long m11132dividerColorWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, 1611490153, "C(dividerColor)103@4642L11:SectionDesign.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1611490153, $changed, -1, "com.openminis.app.ui.components.SectionDesign.dividerColor (SectionDesign.kt:103)");
        }
        long outlineVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant();
        long jM5201copywmQWz5c = Color.m5201copywmQWz5c(outlineVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(outlineVariant) : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(outlineVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(outlineVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(outlineVariant) : 0.0f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return jM5201copywmQWz5c;
    }

    /* JADX INFO: renamed from: footerColor-WaAFU9c, reason: not valid java name */
    public final long m11133footerColorWaAFU9c(Composer $composer, int $changed) {
        ComposerKt.sourceInformationMarkerStart($composer, -1127114041, "C(footerColor)108@4831L11:SectionDesign.kt#dpus3e");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1127114041, $changed, -1, "com.openminis.app.ui.components.SectionDesign.footerColor (SectionDesign.kt:108)");
        }
        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return onSurfaceVariant;
    }
}
