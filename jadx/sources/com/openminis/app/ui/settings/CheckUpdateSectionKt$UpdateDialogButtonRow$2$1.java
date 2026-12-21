package com.openminis.app.ui.settings;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CheckUpdateSection.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CheckUpdateSectionKt$UpdateDialogButtonRow$2$1 implements MeasurePolicy {
    public static final CheckUpdateSectionKt$UpdateDialogButtonRow$2$1 INSTANCE = new CheckUpdateSectionKt$UpdateDialogButtonRow$2$1();

    CheckUpdateSectionKt$UpdateDialogButtonRow$2$1() {
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo45measure3p2s80s(MeasureScope Layout, List<? extends Measurable> measurables, long constraints) {
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        final int width = Constraints.m7899getMaxWidthimpl(constraints);
        final int gap = Layout.mo416roundToPx0680j_4(Dp.m7946constructorimpl(8));
        final int lineGap = Layout.mo416roundToPx0680j_4(Dp.m7946constructorimpl(4));
        List<? extends Measurable> $this$map$iv = measurables;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Measurable it = (Measurable) item$iv$iv;
            destination$iv$iv.add(Integer.valueOf(it.maxIntrinsicWidth(Constraints.m7898getMaxHeightimpl(constraints))));
        }
        List natural = (List) destination$iv$iv;
        final UpdateDialogButtonPlan plan = UpdateDialogButtonPlan.INSTANCE.of(natural, width, gap);
        List<? extends Measurable> $this$mapIndexed$iv = measurables;
        int $i$f$mapIndexed = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv2 : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Measurable m = (Measurable) item$iv$iv2;
            destination$iv$iv2.add(m.mo6621measureBRTryo0(ConstraintsKt.Constraints$default(0, RangesKt.coerceAtLeast(Math.min(((Number) natural.get(index$iv$iv)).intValue(), width), 0), 0, 0, 12, null)));
            $i$f$mapIndexed = $i$f$mapIndexed;
            index$iv$iv = index$iv$iv2;
            $this$mapIndexed$iv = $this$mapIndexed$iv;
        }
        final List placeables = (List) destination$iv$iv2;
        final List<List<Integer>> lines = plan.getLines();
        List<List<Integer>> $this$map$iv2 = lines;
        int $i$f$map = 0;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv3 : $this$map$iv2) {
            List line = (List) item$iv$iv3;
            Iterator it2 = line.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Iterable $this$map$iv3 = $this$map$iv2;
            int it3 = ((Number) it2.next()).intValue();
            int it4 = ((Placeable) placeables.get(it3)).getHeight();
            while (it2.hasNext()) {
                int $i$f$map2 = $i$f$map;
                int it5 = ((Number) it2.next()).intValue();
                int it6 = ((Placeable) placeables.get(it5)).getHeight();
                if (it4 < it6) {
                    it4 = it6;
                }
                $i$f$map = $i$f$map2;
            }
            destination$iv$iv3.add(Integer.valueOf(it4));
            $this$map$iv2 = $this$map$iv3;
        }
        final List lineHeights = (List) destination$iv$iv3;
        int height = CollectionsKt.sumOfInt(lineHeights) + ((lines.size() - 1) * lineGap);
        return MeasureScope.layout$default(Layout, width, height, null, new Function1() { // from class: com.openminis.app.ui.settings.CheckUpdateSectionKt$UpdateDialogButtonRow$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CheckUpdateSectionKt$UpdateDialogButtonRow$2$1.measure_3p2s80s$lambda$6(lines, lineHeights, plan, placeables, gap, width, lineGap, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$6(List $lines, List $lineHeights, UpdateDialogButtonPlan $plan, List $placeables, int $gap, int $width, int $lineGap, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        int y = 0;
        List $this$forEachIndexed$iv = $lines;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List line = (List) item$iv;
            int li = index$iv;
            int h = ((Number) $lineHeights.get(li)).intValue();
            if ($plan.getSingleRow()) {
                Iterator it = CollectionsKt.dropLast(line, 1).iterator();
                int x = 0;
                while (it.hasNext()) {
                    int i = ((Number) it.next()).intValue();
                    Placeable p = (Placeable) $placeables.get(i);
                    Placeable.PlacementScope.placeRelative$default(layout, p, x, y + ((h - p.getHeight()) / 2), 0.0f, 4, null);
                    x += p.getWidth() + $gap;
                    li = li;
                }
                Placeable p2 = (Placeable) $placeables.get(((Number) CollectionsKt.last(line)).intValue());
                Placeable.PlacementScope.placeRelative$default(layout, p2, $width - p2.getWidth(), y + ((h - p2.getHeight()) / 2), 0.0f, 4, null);
            } else {
                Iterator it2 = line.iterator();
                int width = 0;
                while (it2.hasNext()) {
                    int it3 = ((Number) it2.next()).intValue();
                    width += ((Placeable) $placeables.get(it3)).getWidth();
                }
                int total = width + ((line.size() - 1) * $gap);
                int x2 = $width - total;
                Iterator it4 = line.iterator();
                int x3 = x2;
                while (it4.hasNext()) {
                    int i2 = ((Number) it4.next()).intValue();
                    Placeable p3 = (Placeable) $placeables.get(i2);
                    Placeable.PlacementScope.placeRelative$default(layout, p3, x3, y + ((h - p3.getHeight()) / 2), 0.0f, 4, null);
                    x3 += p3.getWidth() + $gap;
                }
            }
            y += h + $lineGap;
            index$iv = index$iv2;
        }
        return Unit.INSTANCE;
    }
}
