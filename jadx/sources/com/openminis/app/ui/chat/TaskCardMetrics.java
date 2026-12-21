package com.openminis.app.ui.chat;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: TaskCardFrame.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0014\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u00020\u001c¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010 \u001a\u00020\u001c¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001eR\u0013\u0010\"\u001a\u00020\u001c¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b#\u0010\u001eR\u0013\u0010$\u001a\u00020\u001c¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b%\u0010\u001eR\u0013\u0010&\u001a\u00020\u001c¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b'\u0010\u001eR\u0013\u0010(\u001a\u00020\u001c¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b)\u0010\u001eR\u0013\u0010*\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b+\u0010\u0007R\u0013\u0010,\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b-\u0010\u0007R\u0013\u0010.\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b/\u0010\u0007¨\u00060"}, d2 = {"Lcom/openminis/app/ui/chat/TaskCardMetrics;", "", "<init>", "()V", "corner", "Landroidx/compose/ui/unit/Dp;", "getCorner-D9Ej5fM", "()F", "F", "outerVertical", "getOuterVertical-D9Ej5fM", "paddingHorizontal", "getPaddingHorizontal-D9Ej5fM", "paddingVertical", "getPaddingVertical-D9Ej5fM", "iconDisc", "getIconDisc-D9Ej5fM", "iconGlyph", "getIconGlyph-D9Ej5fM", "iconGap", "getIconGap-D9Ej5fM", "belowGap", "getBelowGap-D9Ej5fM", "rowSpacing", "getRowSpacing-D9Ej5fM", "chipGap", "getChipGap-D9Ej5fM", "titleSize", "Landroidx/compose/ui/unit/TextUnit;", "getTitleSize-XSAIIZE", "()J", "J", "titleLineHeight", "getTitleLineHeight-XSAIIZE", "subtitleSize", "getSubtitleSize-XSAIIZE", "subtitleLineHeight", "getSubtitleLineHeight-XSAIIZE", "chipSize", "getChipSize-XSAIIZE", "chipLineHeight", "getChipLineHeight-XSAIIZE", "actionDisc", "getActionDisc-D9Ej5fM", "actionGlyph", "getActionGlyph-D9Ej5fM", "chevron", "getChevron-D9Ej5fM", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskCardMetrics {
    public static final int $stable = 0;
    public static final TaskCardMetrics INSTANCE = new TaskCardMetrics();
    private static final float corner = Dp.m7946constructorimpl(12);
    private static final float outerVertical = Dp.m7946constructorimpl(4);
    private static final float paddingHorizontal = Dp.m7946constructorimpl(14);
    private static final float paddingVertical = Dp.m7946constructorimpl(12);
    private static final float iconDisc = Dp.m7946constructorimpl(34);
    private static final float iconGlyph = Dp.m7946constructorimpl(13);
    private static final float iconGap = Dp.m7946constructorimpl(12);
    private static final float belowGap = Dp.m7946constructorimpl(10);
    private static final float rowSpacing = Dp.m7946constructorimpl(5);
    private static final float chipGap = Dp.m7946constructorimpl(6);
    private static final long titleSize = TextUnitKt.getSp(13);
    private static final long titleLineHeight = TextUnitKt.getSp(14);
    private static final long subtitleSize = TextUnitKt.getSp(11);
    private static final long subtitleLineHeight = TextUnitKt.getSp(12);
    private static final long chipSize = TextUnitKt.getSp(10);
    private static final long chipLineHeight = TextUnitKt.getSp(11);
    private static final float actionDisc = Dp.m7946constructorimpl(24);
    private static final float actionGlyph = Dp.m7946constructorimpl(14);
    private static final float chevron = Dp.m7946constructorimpl(16);

    private TaskCardMetrics() {
    }

    /* JADX INFO: renamed from: getCorner-D9Ej5fM, reason: not valid java name */
    public final float m10904getCornerD9Ej5fM() {
        return corner;
    }

    /* JADX INFO: renamed from: getOuterVertical-D9Ej5fM, reason: not valid java name */
    public final float m10908getOuterVerticalD9Ej5fM() {
        return outerVertical;
    }

    /* JADX INFO: renamed from: getPaddingHorizontal-D9Ej5fM, reason: not valid java name */
    public final float m10909getPaddingHorizontalD9Ej5fM() {
        return paddingHorizontal;
    }

    /* JADX INFO: renamed from: getPaddingVertical-D9Ej5fM, reason: not valid java name */
    public final float m10910getPaddingVerticalD9Ej5fM() {
        return paddingVertical;
    }

    /* JADX INFO: renamed from: getIconDisc-D9Ej5fM, reason: not valid java name */
    public final float m10905getIconDiscD9Ej5fM() {
        return iconDisc;
    }

    /* JADX INFO: renamed from: getIconGlyph-D9Ej5fM, reason: not valid java name */
    public final float m10907getIconGlyphD9Ej5fM() {
        return iconGlyph;
    }

    /* JADX INFO: renamed from: getIconGap-D9Ej5fM, reason: not valid java name */
    public final float m10906getIconGapD9Ej5fM() {
        return iconGap;
    }

    /* JADX INFO: renamed from: getBelowGap-D9Ej5fM, reason: not valid java name */
    public final float m10899getBelowGapD9Ej5fM() {
        return belowGap;
    }

    /* JADX INFO: renamed from: getRowSpacing-D9Ej5fM, reason: not valid java name */
    public final float m10911getRowSpacingD9Ej5fM() {
        return rowSpacing;
    }

    /* JADX INFO: renamed from: getChipGap-D9Ej5fM, reason: not valid java name */
    public final float m10901getChipGapD9Ej5fM() {
        return chipGap;
    }

    /* JADX INFO: renamed from: getTitleSize-XSAIIZE, reason: not valid java name */
    public final long m10915getTitleSizeXSAIIZE() {
        return titleSize;
    }

    /* JADX INFO: renamed from: getTitleLineHeight-XSAIIZE, reason: not valid java name */
    public final long m10914getTitleLineHeightXSAIIZE() {
        return titleLineHeight;
    }

    /* JADX INFO: renamed from: getSubtitleSize-XSAIIZE, reason: not valid java name */
    public final long m10913getSubtitleSizeXSAIIZE() {
        return subtitleSize;
    }

    /* JADX INFO: renamed from: getSubtitleLineHeight-XSAIIZE, reason: not valid java name */
    public final long m10912getSubtitleLineHeightXSAIIZE() {
        return subtitleLineHeight;
    }

    /* JADX INFO: renamed from: getChipSize-XSAIIZE, reason: not valid java name */
    public final long m10903getChipSizeXSAIIZE() {
        return chipSize;
    }

    /* JADX INFO: renamed from: getChipLineHeight-XSAIIZE, reason: not valid java name */
    public final long m10902getChipLineHeightXSAIIZE() {
        return chipLineHeight;
    }

    /* JADX INFO: renamed from: getActionDisc-D9Ej5fM, reason: not valid java name */
    public final float m10897getActionDiscD9Ej5fM() {
        return actionDisc;
    }

    /* JADX INFO: renamed from: getActionGlyph-D9Ej5fM, reason: not valid java name */
    public final float m10898getActionGlyphD9Ej5fM() {
        return actionGlyph;
    }

    /* JADX INFO: renamed from: getChevron-D9Ej5fM, reason: not valid java name */
    public final float m10900getChevronD9Ej5fM() {
        return chevron;
    }
}
