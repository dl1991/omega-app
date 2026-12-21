package com.omegabot.ui;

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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OmegaComposer107.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaComposer107Kt$OmegaInlineComposer$1$1 implements MeasurePolicy {
    final /* synthetic */ boolean $inline;

    OmegaComposer107Kt$OmegaInlineComposer$1$1(boolean z) {
        this.$inline = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$0(Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo45measure3p2s80s(MeasureScope Layout, List<? extends Measurable> ms, long c) {
        int i;
        int iIntValue;
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(ms, "ms");
        if (ms.isEmpty()) {
            return MeasureScope.layout$default(Layout, Constraints.m7901getMinWidthimpl(c), Constraints.m7900getMinHeightimpl(c), null, new Function1() { // from class: com.omegabot.ui.OmegaComposer107Kt$OmegaInlineComposer$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaComposer107Kt$OmegaInlineComposer$1$1.measure_3p2s80s$lambda$0((Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }
        final int w = Constraints.m7899getMaxWidthimpl(c);
        int fieldsH = 0;
        if (this.$inline && ms.size() >= 2 && w != Integer.MAX_VALUE) {
            int $this$dp$iv = Layout.mo416roundToPx0680j_4(Dp.m7946constructorimpl(92));
            final int btnW = RangesKt.coerceAtMost($this$dp$iv, w / 2);
            final Placeable btn = ((Measurable) CollectionsKt.last((List) ms)).mo6621measureBRTryo0(ConstraintsKt.Constraints$default(btnW, btnW, 0, 0, 12, null));
            long fieldC = ConstraintsKt.Constraints$default(0, RangesKt.coerceAtLeast(w - btnW, 0), 0, 0, 12, null);
            Iterable $this$map$iv = CollectionsKt.dropLast(ms, 1);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Measurable it = (Measurable) item$iv$iv;
                destination$iv$iv.add(it.mo6621measureBRTryo0(fieldC));
            }
            final List<Placeable> fields = (List) destination$iv$iv;
            for (Placeable it2 : fields) {
                fieldsH += it2.getHeight();
            }
            final int h = Math.max(fieldsH, btn.getHeight());
            final int i2 = fieldsH;
            return MeasureScope.layout$default(Layout, w, h, null, new Function1() { // from class: com.omegabot.ui.OmegaComposer107Kt$OmegaInlineComposer$1$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaComposer107Kt$OmegaInlineComposer$1$1.measure_3p2s80s$lambda$10(h, i2, fields, btn, w, btnW, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }
        List<? extends Measurable> $this$map$iv2 = ms;
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Measurable it3 = (Measurable) item$iv$iv2;
            destination$iv$iv2.add(it3.mo6621measureBRTryo0(Constraints.m7888copyZbe2FdA(c, (11 & 1) != 0 ? Constraints.m7901getMinWidthimpl(c) : 0, (11 & 2) != 0 ? Constraints.m7899getMaxWidthimpl(c) : 0, (11 & 4) != 0 ? Constraints.m7900getMinHeightimpl(c) : 0, (11 & 8) != 0 ? Constraints.m7898getMaxHeightimpl(c) : 0)));
            $i$f$map = $i$f$map;
        }
        final List<Placeable> ps = (List) destination$iv$iv2;
        int h2 = 0;
        for (Placeable it4 : ps) {
            h2 += it4.getHeight();
        }
        Integer numValueOf = Integer.valueOf(w);
        int it5 = numValueOf.intValue();
        Integer num = null;
        if (!Boolean.valueOf(it5 != Integer.MAX_VALUE).booleanValue()) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            Iterator it6 = ps.iterator();
            if (it6.hasNext()) {
                Placeable it7 = (Placeable) it6.next();
                Integer numValueOf2 = Integer.valueOf(it7.getWidth());
                loop2: while (true) {
                    num = numValueOf2;
                    do {
                        if (!it6.hasNext()) {
                            break loop2;
                        }
                        Placeable it8 = (Placeable) it6.next();
                        numValueOf2 = Integer.valueOf(it8.getWidth());
                    } while (num.compareTo(numValueOf2) >= 0);
                }
            }
            Integer num2 = num;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                i = 0;
            }
            return MeasureScope.layout$default(Layout, i, h2, null, new Function1() { // from class: com.omegabot.ui.OmegaComposer107Kt$OmegaInlineComposer$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaComposer107Kt$OmegaInlineComposer$1$1.measure_3p2s80s$lambda$6(ps, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }
        iIntValue = numValueOf.intValue();
        i = iIntValue;
        return MeasureScope.layout$default(Layout, i, h2, null, new Function1() { // from class: com.omegabot.ui.OmegaComposer107Kt$OmegaInlineComposer$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaComposer107Kt$OmegaInlineComposer$1$1.measure_3p2s80s$lambda$6(ps, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$6(List $ps, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        int y = 0;
        List $this$forEach$iv = $ps;
        for (Object element$iv : $this$forEach$iv) {
            Placeable it = (Placeable) element$iv;
            Placeable.PlacementScope.placeRelative$default(layout, it, 0, y, 0.0f, 4, null);
            y += it.getHeight();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$10(int $h, int $fieldsH, List $fields, Placeable $btn, int $w, int $btnW, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        int y = ($h - $fieldsH) / 2;
        List $this$forEach$iv = $fields;
        int y2 = y;
        for (Object element$iv : $this$forEach$iv) {
            Placeable it = (Placeable) element$iv;
            Placeable.PlacementScope.placeRelative$default(layout, it, 0, y2, 0.0f, 4, null);
            y2 += it.getHeight();
        }
        Placeable.PlacementScope.placeRelative$default(layout, $btn, $w - $btnW, $h - $btn.getHeight(), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
