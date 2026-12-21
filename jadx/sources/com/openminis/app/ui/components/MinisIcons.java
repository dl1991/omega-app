package com.openminis.app.ui.components;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: MenuItemIcon.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/components/MinisIcons;", "", "<init>", "()V", "SquareAndPencil", "Landroidx/compose/ui/graphics/vector/ImageVector;", "getSquareAndPencil", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "SquareAndPencil$delegate", "Lkotlin/Lazy;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisIcons {
    public static final MinisIcons INSTANCE = new MinisIcons();

    /* JADX INFO: renamed from: SquareAndPencil$delegate, reason: from kotlin metadata */
    private static final Lazy SquareAndPencil = LazyKt.lazy(new Function0() { // from class: com.openminis.app.ui.components.MinisIcons$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MinisIcons.SquareAndPencil_delegate$lambda$3();
        }
    });
    public static final int $stable = 8;

    private MinisIcons() {
    }

    public final ImageVector getSquareAndPencil() {
        return (ImageVector) SquareAndPencil.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageVector SquareAndPencil_delegate$lambda$3() {
        ImageVector.Builder $this$SquareAndPencil_delegate_u24lambda_u243_u24lambda_u242 = new ImageVector.Builder("SquareAndPencil", Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(24), 24.0f, 24.0f, 0L, 0, false, 224, null);
        SolidColor stroke = new SolidColor(Color.INSTANCE.m5229getBlack0d7_KjU(), null);
        int strokeLineCap$iv = StrokeCap.INSTANCE.m5574getRoundKaPHkGw();
        int strokeLineJoin$iv = StrokeJoin.INSTANCE.m5585getRoundLxFBmk8();
        int pathFillType$iv = VectorKt.getDefaultFillType();
        PathBuilder $this$PathData_u24lambda_u240$iv$iv = new PathBuilder();
        $this$PathData_u24lambda_u240$iv$iv.moveTo(11.0f, 4.0f);
        $this$PathData_u24lambda_u240$iv$iv.horizontalLineTo(6.0f);
        $this$PathData_u24lambda_u240$iv$iv.arcTo(2.0f, 2.0f, 0.0f, false, false, 4.0f, 6.0f);
        $this$PathData_u24lambda_u240$iv$iv.verticalLineTo(18.0f);
        $this$PathData_u24lambda_u240$iv$iv.arcTo(2.0f, 2.0f, 0.0f, false, false, 6.0f, 20.0f);
        $this$PathData_u24lambda_u240$iv$iv.horizontalLineTo(18.0f);
        $this$PathData_u24lambda_u240$iv$iv.arcTo(2.0f, 2.0f, 0.0f, false, false, 20.0f, 18.0f);
        $this$PathData_u24lambda_u240$iv$iv.verticalLineTo(13.0f);
        ImageVector.Builder.m5939addPathoIyEayM$default($this$SquareAndPencil_delegate_u24lambda_u243_u24lambda_u242, $this$PathData_u24lambda_u240$iv$iv.getNodes(), pathFillType$iv, "", null, 1.0f, stroke, 1.0f, 2.0f, strokeLineCap$iv, strokeLineJoin$iv, 4.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int strokeLineCap$iv2 = StrokeCap.INSTANCE.m5574getRoundKaPHkGw();
        int strokeLineJoin$iv2 = StrokeJoin.INSTANCE.m5585getRoundLxFBmk8();
        int pathFillType$iv2 = VectorKt.getDefaultFillType();
        PathBuilder $this$PathData_u24lambda_u240$iv$iv2 = new PathBuilder();
        $this$PathData_u24lambda_u240$iv$iv2.moveTo(18.5f, 2.5f);
        $this$PathData_u24lambda_u240$iv$iv2.arcTo(2.12f, 2.12f, 0.0f, false, true, 21.5f, 5.5f);
        $this$PathData_u24lambda_u240$iv$iv2.lineTo(12.0f, 15.0f);
        $this$PathData_u24lambda_u240$iv$iv2.lineTo(8.0f, 16.0f);
        $this$PathData_u24lambda_u240$iv$iv2.lineTo(9.0f, 12.0f);
        $this$PathData_u24lambda_u240$iv$iv2.close();
        ImageVector.Builder.m5939addPathoIyEayM$default($this$SquareAndPencil_delegate_u24lambda_u243_u24lambda_u242, $this$PathData_u24lambda_u240$iv$iv2.getNodes(), pathFillType$iv2, "", null, 1.0f, stroke, 1.0f, 2.0f, strokeLineCap$iv2, strokeLineJoin$iv2, 4.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        return $this$SquareAndPencil_delegate_u24lambda_u243_u24lambda_u242.build();
    }
}
