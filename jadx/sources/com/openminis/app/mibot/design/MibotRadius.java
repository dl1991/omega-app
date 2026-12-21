package com.openminis.app.mibot.design;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import com.omegabot.ui.OmegaRadius;
import kotlin.Metadata;

/* JADX INFO: compiled from: MibotUi.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/mibot/design/MibotRadius;", "", "<init>", "()V", "Card", "Landroidx/compose/ui/unit/Dp;", "getCard-D9Ej5fM", "()F", "F", "Row", "getRow-D9Ej5fM", "Chip", "getChip-D9Ej5fM", "CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getCardShape", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "RowShape", "getRowShape", "Pill", "getPill", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MibotRadius {
    public static final int $stable = 0;
    public static final MibotRadius INSTANCE = new MibotRadius();
    private static final float Card = OmegaRadius.INSTANCE.m9278getCardD9Ej5fM();
    private static final float Row = OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM();
    private static final float Chip = OmegaRadius.INSTANCE.m9279getChipD9Ej5fM();
    private static final RoundedCornerShape CardShape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM());
    private static final RoundedCornerShape RowShape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
    private static final RoundedCornerShape Pill = RoundedCornerShapeKt.RoundedCornerShape(50);

    private MibotRadius() {
    }

    /* JADX INFO: renamed from: getCard-D9Ej5fM, reason: not valid java name */
    public final float m9783getCardD9Ej5fM() {
        return Card;
    }

    /* JADX INFO: renamed from: getRow-D9Ej5fM, reason: not valid java name */
    public final float m9785getRowD9Ej5fM() {
        return Row;
    }

    /* JADX INFO: renamed from: getChip-D9Ej5fM, reason: not valid java name */
    public final float m9784getChipD9Ej5fM() {
        return Chip;
    }

    public final RoundedCornerShape getCardShape() {
        return CardShape;
    }

    public final RoundedCornerShape getRowShape() {
        return RowShape;
    }

    public final RoundedCornerShape getPill() {
        return Pill;
    }
}
