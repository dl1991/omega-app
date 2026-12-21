package com.openminis.app.ui.chat;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class StreamingMarkdownTextKt$RenderTable$3$2$2$1 implements MeasurePolicy {
    final /* synthetic */ List<List<String>> $allRows;
    final /* synthetic */ int $colCount;
    final /* synthetic */ float[] $mathMinDp;
    final /* synthetic */ Function1<Float, Unit> $naturalWidthSink;
    final /* synthetic */ float[] $unbreakableDp;
    final /* synthetic */ int $viewportWidthPx;
    final /* synthetic */ TableWidthFloor $widthFloor;

    /* JADX WARN: Multi-variable type inference failed */
    StreamingMarkdownTextKt$RenderTable$3$2$2$1(List<? extends List<String>> list, int i, int i2, Function1<? super Float, Unit> function1, TableWidthFloor tableWidthFloor, float[] fArr, float[] fArr2) {
        this.$allRows = list;
        this.$viewportWidthPx = i;
        this.$colCount = i2;
        this.$naturalWidthSink = function1;
        this.$widthFloor = tableWidthFloor;
        this.$unbreakableDp = fArr;
        this.$mathMinDp = fArr2;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo45measure3p2s80s(MeasureScope Layout, List<? extends Measurable> measurables, long j) {
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        final int rowCount = this.$allRows.size();
        int maxCellWidth = RangesKt.coerceAtLeast(this.$viewportWidthPx * 5, 1);
        int[] naturalPx = new int[this.$colCount];
        for (int rowIdx = 0; rowIdx < rowCount; rowIdx++) {
            for (int colIdx = 0; colIdx < this.$colCount; colIdx++) {
                int idx = (this.$colCount * rowIdx) + colIdx;
                if (idx < measurables.size()) {
                    int intrinsic = RangesKt.coerceIn(measurables.get(idx).maxIntrinsicWidth(0), 0, maxCellWidth);
                    naturalPx[colIdx] = Math.max(naturalPx[colIdx], intrinsic);
                }
            }
        }
        float dpPerPx = 1.0f / Layout.getDensity();
        float viewportDp = this.$viewportWidthPx * dpPerPx;
        Function1<Float, Unit> function1 = this.$naturalWidthSink;
        if (function1 != null) {
            Iterator<Integer> it = RangesKt.until(0, this.$colCount).iterator();
            double dMax = 0.0d;
            while (it.hasNext()) {
                int i = ((IntIterator) it).nextInt();
                dMax += (double) Math.max(80.0f, (float) Math.ceil((naturalPx[i] * dpPerPx) + 12.0f));
            }
            function1.invoke(Float.valueOf((float) dMax));
        }
        TableColumnPlanner tableColumnPlanner = TableColumnPlanner.INSTANCE;
        int i2 = this.$colCount;
        float[] fArr = this.$unbreakableDp;
        float[] fArr2 = this.$mathMinDp;
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        while (i3 < i2) {
            int it2 = i3;
            arrayList.add(new TableColumnPlanner.Column((naturalPx[it2] * dpPerPx) + 12.0f, fArr[it2], fArr2[it2]));
            i3++;
            i2 = i2;
            naturalPx = naturalPx;
            fArr = fArr;
        }
        TableColumnPlanner.Plan plan = tableColumnPlanner.plan(arrayList, viewportDp);
        TableColumnPlanner tableColumnPlanner2 = TableColumnPlanner.INSTANCE;
        float[] widths = this.$widthFloor.getWidths();
        if (!(this.$widthFloor.getViewportPx() == this.$viewportWidthPx)) {
            widths = null;
        }
        TableColumnPlanner.Plan plan2 = tableColumnPlanner2.applyingStreamingFloor(plan, widths, viewportDp);
        this.$widthFloor.setViewportPx(this.$viewportWidthPx);
        this.$widthFloor.setWidths(plan2.getWidths());
        int i4 = this.$colCount;
        final int[] colWidths = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            colWidths[i5] = (int) Math.rint(plan2.getWidths()[i5] * Layout.getDensity());
        }
        int roundedWidth = ArraysKt.sum(colWidths);
        if (roundedWidth < this.$viewportWidthPx && this.$colCount > 0) {
            int i6 = this.$colCount - 1;
            colWidths[i6] = colWidths[i6] + (this.$viewportWidthPx - roundedWidth);
        }
        int i7 = this.$colCount;
        int[] colW = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            colW[i8] = RangesKt.coerceIn(colWidths[i8], 0, maxCellWidth);
        }
        final int[] rowHeights = new int[rowCount];
        for (int i9 = 0; i9 < rowCount; i9++) {
            int h = 0;
            for (int colIdx2 = 0; colIdx2 < this.$colCount; colIdx2++) {
                h = Math.max(h, measurables.get((this.$colCount * i9) + colIdx2).maxIntrinsicHeight(colW[colIdx2]));
            }
            rowHeights[i9] = h;
        }
        final Placeable[][] placeables = new Placeable[rowCount][];
        for (int i10 = 0; i10 < rowCount; i10++) {
            int i11 = this.$colCount;
            Placeable[] placeableArr = new Placeable[i11];
            int i12 = 0;
            while (i12 < i11) {
                float viewportDp2 = viewportDp;
                Placeable p = measurables.get((this.$colCount * i10) + i12).mo6621measureBRTryo0(ConstraintsKt.Constraints$default(colW[i12], colW[i12], rowHeights[i10], 0, 8, null));
                rowHeights[i10] = Math.max(rowHeights[i10], p.getHeight());
                placeableArr[i12] = p;
                i12++;
                viewportDp = viewportDp2;
                roundedWidth = roundedWidth;
            }
            placeables[i10] = placeableArr;
        }
        int totalWidth = ArraysKt.sum(colWidths);
        int totalHeight = ArraysKt.sum(rowHeights);
        final int i13 = this.$colCount;
        return MeasureScope.layout$default(Layout, totalWidth, totalHeight, null, new Function1() { // from class: com.openminis.app.ui.chat.StreamingMarkdownTextKt$RenderTable$3$2$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StreamingMarkdownTextKt$RenderTable$3$2$2$1.measure_3p2s80s$lambda$3(rowCount, i13, placeables, colWidths, rowHeights, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$3(int $rowCount, int $colCount, Placeable[][] $placeables, int[] $colWidths, int[] $rowHeights, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        int y = 0;
        for (int rowIdx = 0; rowIdx < $rowCount; rowIdx++) {
            int x = 0;
            for (int colIdx = 0; colIdx < $colCount; colIdx++) {
                Placeable p = $placeables[rowIdx][colIdx];
                Placeable.PlacementScope.place$default(layout, p, x, y, 0.0f, 4, null);
                x += $colWidths[colIdx];
            }
            y += $rowHeights[rowIdx];
        }
        return Unit.INSTANCE;
    }
}
