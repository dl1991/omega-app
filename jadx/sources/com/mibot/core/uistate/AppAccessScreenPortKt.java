package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppAccessScreenPort.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"accessPackages", "", "", "Lcom/mibot/core/uistate/ScreenSnapshot;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppAccessScreenPortKt {
    public static final List<String> accessPackages(ScreenSnapshot $this$accessPackages) {
        Intrinsics.checkNotNullParameter($this$accessPackages, "<this>");
        Iterable $this$filter$iv = $this$accessPackages.getWindows();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UiWindowTree it = (UiWindowTree) element$iv$iv;
            if (Intrinsics.areEqual(it.getType(), "application")) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable apps = (List) destination$iv$iv;
        if (!((Collection) apps).isEmpty()) {
            Iterable $this$map$iv = apps;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                UiWindowTree it2 = (UiWindowTree) item$iv$iv;
                destination$iv$iv2.add(it2.getPackageName());
            }
            return (List) destination$iv$iv2;
        }
        if ($this$accessPackages.getHasWindow()) {
            return null;
        }
        return CollectionsKt.listOfNotNull($this$accessPackages.getUnreadableApp());
    }
}
