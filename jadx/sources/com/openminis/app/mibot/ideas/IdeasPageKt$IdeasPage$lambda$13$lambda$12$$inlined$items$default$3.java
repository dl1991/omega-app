package com.openminis.app.mibot.ideas;

import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LazyStaggeredGridDsl.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class IdeasPageKt$IdeasPage$lambda$13$lambda$12$$inlined$items$default$3 implements Function1<Integer, StaggeredGridItemSpan> {
    final /* synthetic */ List $items;
    final /* synthetic */ Function1 $span;

    public IdeasPageKt$IdeasPage$lambda$13$lambda$12$$inlined$items$default$3(Function1 function1, List list) {
        this.$span = function1;
        this.$items = list;
    }

    public final StaggeredGridItemSpan invoke(int index) {
        return (StaggeredGridItemSpan) this.$span.invoke(this.$items.get(index));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ StaggeredGridItemSpan invoke(Integer num) {
        return invoke(num.intValue());
    }
}
