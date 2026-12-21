package com.openminis.app.ui.components;

import androidx.autofill.HintConstants;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.SpeedKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.data.SpeedTier;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeedTierIcons.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/components/SpeedTierIcons;", "", "<init>", "()V", "bolt", "Landroidx/compose/ui/graphics/vector/ImageVector;", HintConstants.AUTOFILL_HINT_NAME, "", "filled", "", "BOLT_INK_FRACTION", "", "boltBoxForInk", "inkHeightPx", "BoltOutline", "getBoltOutline", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "BoltOutline$delegate", "Lkotlin/Lazy;", "BoltFill", "getBoltFill", "BoltFill$delegate", "Speedometer", "getSpeedometer", "forTier", "tier", "Lcom/openminis/app/data/SpeedTier;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeedTierIcons {
    public static final float BOLT_INK_FRACTION = 0.8666666f;
    public static final SpeedTierIcons INSTANCE = new SpeedTierIcons();

    /* JADX INFO: renamed from: BoltOutline$delegate, reason: from kotlin metadata */
    private static final Lazy BoltOutline = LazyKt.lazy(new Function0() { // from class: com.openminis.app.ui.components.SpeedTierIcons$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SpeedTierIcons.BoltOutline_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: BoltFill$delegate, reason: from kotlin metadata */
    private static final Lazy BoltFill = LazyKt.lazy(new Function0() { // from class: com.openminis.app.ui.components.SpeedTierIcons$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SpeedTierIcons.BoltFill_delegate$lambda$3();
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SpeedTierIcons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SpeedTier.values().length];
            try {
                iArr[SpeedTier.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SpeedTier.FAST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SpeedTier.ULTRAFAST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SpeedTierIcons() {
    }

    private final ImageVector bolt(String name, boolean filled) {
        ImageVector.Builder $this$bolt_u24lambda_u241 = new ImageVector.Builder(name, Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(24), 24.0f, 24.0f, 0L, 0, false, 224, null);
        Brush fill$iv = filled ? new SolidColor(Color.INSTANCE.m5229getBlack0d7_KjU(), null) : null;
        Brush stroke$iv = new SolidColor(Color.INSTANCE.m5229getBlack0d7_KjU(), null);
        float strokeLineWidth$iv = filled ? 0.8f : 1.8f;
        int strokeLineJoin$iv = StrokeJoin.INSTANCE.m5585getRoundLxFBmk8();
        int strokeLineCap$iv = VectorKt.getDefaultStrokeLineCap();
        int pathFillType$iv = VectorKt.getDefaultFillType();
        PathBuilder $this$PathData_u24lambda_u240$iv$iv = new PathBuilder();
        $this$PathData_u24lambda_u240$iv$iv.moveTo(13.5f, 2.5f);
        $this$PathData_u24lambda_u240$iv$iv.lineTo(4.5f, 13.5f);
        $this$PathData_u24lambda_u240$iv$iv.lineTo(11.0f, 13.5f);
        $this$PathData_u24lambda_u240$iv$iv.lineTo(10.5f, 21.5f);
        $this$PathData_u24lambda_u240$iv$iv.lineTo(19.5f, 10.5f);
        $this$PathData_u24lambda_u240$iv$iv.lineTo(13.0f, 10.5f);
        $this$PathData_u24lambda_u240$iv$iv.close();
        ImageVector.Builder.m5939addPathoIyEayM$default($this$bolt_u24lambda_u241, $this$PathData_u24lambda_u240$iv$iv.getNodes(), pathFillType$iv, "", fill$iv, 1.0f, stroke$iv, 1.0f, strokeLineWidth$iv, strokeLineCap$iv, strokeLineJoin$iv, 4.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        return $this$bolt_u24lambda_u241.build();
    }

    public final float boltBoxForInk(float inkHeightPx) {
        return inkHeightPx / 0.8666666f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageVector BoltOutline_delegate$lambda$2() {
        return INSTANCE.bolt("SpeedBoltOutline", false);
    }

    public final ImageVector getBoltOutline() {
        return (ImageVector) BoltOutline.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageVector BoltFill_delegate$lambda$3() {
        return INSTANCE.bolt("SpeedBoltFill", true);
    }

    public final ImageVector getBoltFill() {
        return (ImageVector) BoltFill.getValue();
    }

    public final ImageVector getSpeedometer() {
        return SpeedKt.getSpeed(Icons.Outlined.INSTANCE);
    }

    public final ImageVector forTier(SpeedTier tier) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        switch (WhenMappings.$EnumSwitchMapping$0[tier.ordinal()]) {
            case 1:
                return getSpeedometer();
            case 2:
                return getBoltOutline();
            case 3:
                return getBoltFill();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
