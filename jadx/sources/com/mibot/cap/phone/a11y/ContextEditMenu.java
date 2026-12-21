package com.mibot.cap.phone.a11y;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.uistate.InterfacesKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextEditMenu.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003JC\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/cap/phone/a11y/ContextEditMenu;", "", "pasteLabel", "", "<init>", "(Ljava/lang/String;)V", "isPaste", "", "resourceId", InterfacesKt.DESCRIBED_ROLE, "label", "freshPaste", ExifInterface.GPS_DIRECTION_TRUE, "before", "", "nearby", "", "Lkotlin/Function1;", "(Ljava/util/Set;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextEditMenu {
    public static final int $stable = 0;
    private final String pasteLabel;

    public ContextEditMenu(String pasteLabel) {
        Intrinsics.checkNotNullParameter(pasteLabel, "pasteLabel");
        this.pasteLabel = pasteLabel;
    }

    public final boolean isPaste(String resourceId, String role, String label) {
        return Intrinsics.areEqual(resourceId, "android:id/paste") || (Intrinsics.areEqual(role, "Button") && Intrinsics.areEqual(label, this.pasteLabel));
    }

    public final <T> T freshPaste(Set<? extends T> before, List<? extends T> nearby, Function1<? super T, Boolean> isPaste) {
        int i;
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(nearby, "nearby");
        Intrinsics.checkNotNullParameter(isPaste, "isPaste");
        ArrayList arrayList = new ArrayList();
        for (T t : nearby) {
            if (!before.contains(t)) {
                arrayList.add(t);
            }
        }
        Object objSingleOrNull = CollectionsKt.singleOrNull((List<? extends Object>) arrayList);
        if (objSingleOrNull == null) {
            return null;
        }
        Object obj = isPaste.invoke(objSingleOrNull).booleanValue() ? objSingleOrNull : null;
        if (obj == null) {
            return null;
        }
        List<? extends T> list = nearby;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (isPaste.invoke(it.next()).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i == 1) {
            return (T) obj;
        }
        return null;
    }
}
