package com.openminis.app.ui.components;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FitOrWrapLine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FitOrWrapLineKt$FitOrWrapLine$1$1 implements MultiContentMeasurePolicy {
    final /* synthetic */ float $lineSpacing;
    final /* synthetic */ float $spacing;

    FitOrWrapLineKt$FitOrWrapLine$1$1(float f, float f2) {
        this.$spacing = f;
        this.$lineSpacing = f2;
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo773measure3p2s80s(MeasureScope Layout, List<? extends List<? extends Measurable>> list, long constraints) {
        int iMaxIntrinsicWidth;
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        List<? extends Measurable> list2 = list.get(0);
        List<? extends Measurable> list3 = list.get(1);
        List<? extends Measurable> list4 = list.get(2);
        Measurable lead = (Measurable) CollectionsKt.single((List) list2);
        Measurable sep = (Measurable) CollectionsKt.firstOrNull((List) list3);
        Measurable tagRow = (Measurable) CollectionsKt.single((List) list4);
        final int gap = Layout.mo416roundToPx0680j_4(this.$spacing);
        long loose = Constraints.m7888copyZbe2FdA(constraints, (11 & 1) != 0 ? Constraints.m7901getMinWidthimpl(constraints) : 0, (11 & 2) != 0 ? Constraints.m7899getMaxWidthimpl(constraints) : 0, (11 & 4) != 0 ? Constraints.m7900getMinHeightimpl(constraints) : 0, (11 & 8) != 0 ? Constraints.m7898getMaxHeightimpl(constraints) : 0);
        int tagsW = tagRow.maxIntrinsicWidth(Integer.MAX_VALUE);
        int leadW = lead.maxIntrinsicWidth(Integer.MAX_VALUE);
        if (tagsW <= 0 || sep == null) {
            iMaxIntrinsicWidth = 0;
        } else {
            iMaxIntrinsicWidth = sep.maxIntrinsicWidth(Integer.MAX_VALUE);
        }
        int sepW = iMaxIntrinsicWidth;
        Placeable placeableMo6621measureBRTryo0 = null;
        boolean oneLine = FitOrWrapRules.INSTANCE.fitsOnOneLine(Constraints.m7895getHasBoundedWidthimpl(constraints) ? Integer.valueOf(Constraints.m7899getMaxWidthimpl(constraints)) : null, leadW, (sep == null || tagsW <= 0) ? null : Integer.valueOf(sepW), tagsW, gap);
        if (tagsW == 0) {
            final Placeable lp = lead.mo6621measureBRTryo0(loose);
            return MeasureScope.layout$default(Layout, ConstraintsKt.m7916constrainWidthK40F9xA(constraints, lp.getWidth()), ConstraintsKt.m7915constrainHeightK40F9xA(constraints, lp.getHeight()), null, new Function1() { // from class: com.openminis.app.ui.components.FitOrWrapLineKt$FitOrWrapLine$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FitOrWrapLineKt$FitOrWrapLine$1$1.measure_3p2s80s$lambda$0(lp, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }
        if (!oneLine) {
            final Placeable lp2 = lead.mo6621measureBRTryo0(loose);
            final Placeable tp = tagRow.mo6621measureBRTryo0(loose);
            int h = lp2.getHeight() + Layout.mo416roundToPx0680j_4(this.$lineSpacing) + tp.getHeight();
            int iM7916constrainWidthK40F9xA = ConstraintsKt.m7916constrainWidthK40F9xA(constraints, Math.max(lp2.getWidth(), tp.getWidth()));
            int iM7915constrainHeightK40F9xA = ConstraintsKt.m7915constrainHeightK40F9xA(constraints, h);
            final float f = this.$lineSpacing;
            return MeasureScope.layout$default(Layout, iM7916constrainWidthK40F9xA, iM7915constrainHeightK40F9xA, null, new Function1() { // from class: com.openminis.app.ui.components.FitOrWrapLineKt$FitOrWrapLine$1$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FitOrWrapLineKt$FitOrWrapLine$1$1.measure_3p2s80s$lambda$2(lp2, tp, f, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }
        final Placeable lp3 = lead.mo6621measureBRTryo0(Constraints.m7888copyZbe2FdA(loose, (11 & 1) != 0 ? Constraints.m7901getMinWidthimpl(loose) : 0, (11 & 2) != 0 ? Constraints.m7899getMaxWidthimpl(loose) : leadW, (11 & 4) != 0 ? Constraints.m7900getMinHeightimpl(loose) : 0, (11 & 8) != 0 ? Constraints.m7898getMaxHeightimpl(loose) : 0));
        if (sepW > 0 && sep != null) {
            placeableMo6621measureBRTryo0 = sep.mo6621measureBRTryo0(ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null));
        }
        final Placeable sp = placeableMo6621measureBRTryo0;
        final Placeable tp2 = tagRow.mo6621measureBRTryo0(ConstraintsKt.Constraints$default(0, tagsW, 0, 0, 13, null));
        final int h2 = Math.max(lp3.getHeight(), Math.max(sp != null ? sp.getHeight() : 0, tp2.getHeight()));
        int w = lp3.getWidth() + gap + (sp != null ? sp.getWidth() + gap : 0) + tp2.getWidth();
        return MeasureScope.layout$default(Layout, ConstraintsKt.m7916constrainWidthK40F9xA(constraints, w), ConstraintsKt.m7915constrainHeightK40F9xA(constraints, h2), null, new Function1() { // from class: com.openminis.app.ui.components.FitOrWrapLineKt$FitOrWrapLine$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FitOrWrapLineKt$FitOrWrapLine$1$1.measure_3p2s80s$lambda$1(lp3, h2, gap, sp, tp2, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$0(Placeable $lp, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeRelative$default(layout, $lp, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$1(Placeable $lp, int $h, int $gap, Placeable $sp, Placeable $tp, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeRelative$default(layout, $lp, 0, ($h - $lp.getHeight()) / 2, 0.0f, 4, null);
        int x = 0 + $lp.getWidth() + $gap;
        if ($sp != null) {
            Placeable.PlacementScope.placeRelative$default(layout, $sp, x, ($h - $sp.getHeight()) / 2, 0.0f, 4, null);
            x += $sp.getWidth() + $gap;
        }
        Placeable.PlacementScope.placeRelative$default(layout, $tp, x, ($h - $tp.getHeight()) / 2, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$2(Placeable $lp, Placeable $tp, float $lineSpacing, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeRelative$default(layout, $lp, 0, 0, 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(layout, $tp, 0, $lp.getHeight() + layout.mo416roundToPx0680j_4($lineSpacing), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
