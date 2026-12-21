package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ElementContext.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/uistate/ElementContext;", "", "<init>", "()V", "row", "", "Lcom/mibot/core/uistate/UiElement;", "e", "s", "Lcom/mibot/core/uistate/ScreenSnapshot;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ElementContext {
    public static final ElementContext INSTANCE = new ElementContext();

    private ElementContext() {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5 A[SYNTHETIC] */
    public final List<UiElement> row(UiElement e, ScreenSnapshot s) {
        int i;
        int i2;
        UiElement e2 = e;
        Intrinsics.checkNotNullParameter(e2, "e");
        Intrinsics.checkNotNullParameter(s, "s");
        int i3 = 4;
        if (e.getBounds().size() != 4) {
            return CollectionsKt.emptyList();
        }
        int i4 = 1;
        int i5 = 3;
        int cy = (e.getBounds().get(1).intValue() + e.getBounds().get(3).intValue()) / 2;
        Iterable $this$filter$iv = s.getElements();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiElement o = (UiElement) element$iv$iv;
            if (o == e2 || o.getBounds().size() != i3) {
                i = i4;
            } else {
                int iIntValue = e.getBounds().get(i4).intValue();
                int iIntValue2 = e.getBounds().get(i5).intValue();
                int iIntValue3 = (o.getBounds().get(i4).intValue() + o.getBounds().get(3).intValue()) / 2;
                if (iIntValue <= iIntValue3 && iIntValue3 <= iIntValue2) {
                    i = 1;
                    i5 = 3;
                } else {
                    i = 1;
                    i5 = 3;
                    if (cy <= o.getBounds().get(3).intValue() && o.getBounds().get(1).intValue() <= cy) {
                    }
                    if (i2 != 0) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    e2 = e;
                    i4 = i;
                    i3 = 4;
                }
                i2 = i;
                if (i2 != 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
                e2 = e;
                i4 = i;
                i3 = 4;
            }
            i2 = 0;
            if (i2 != 0) {
                destination$iv$iv.add(element$iv$iv);
            }
            e2 = e;
            i4 = i;
            i3 = 4;
        }
        return (List) destination$iv$iv;
    }
}
