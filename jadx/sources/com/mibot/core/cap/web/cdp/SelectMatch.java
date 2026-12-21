package com.mibot.core.cap.web.cdp;

import com.mibot.core.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/cap/web/cdp/SelectMatch;", "", "<init>", "()V", "indexOf", "", "options", "", "Lcom/mibot/core/cap/web/cdp/SelectOption;", "wanted", "", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/Integer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectMatch {
    public static final SelectMatch INSTANCE = new SelectMatch();

    private SelectMatch() {
    }

    public final Integer indexOf(List<SelectOption> options, String wanted) {
        int i;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(wanted, "wanted");
        String w = StringsKt.trim((CharSequence) wanted).toString();
        int index$iv = 0;
        Iterator<SelectOption> it = options.iterator();
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it.next();
            SelectOption it2 = (SelectOption) item$iv;
            if (Intrinsics.areEqual(it2.getValue(), wanted)) {
                break;
            }
            index$iv++;
        }
        Integer numValueOf = Integer.valueOf(index$iv);
        int it3 = numValueOf.intValue();
        int it4 = it3 >= 0 ? 1 : 0;
        if (it4 == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int it5 = numValueOf.intValue();
            return Integer.valueOf(it5);
        }
        int index$iv2 = 0;
        Iterator<SelectOption> it6 = options.iterator();
        while (true) {
            if (!it6.hasNext()) {
                index$iv2 = -1;
                break;
            }
            Object item$iv2 = it6.next();
            SelectOption it7 = (SelectOption) item$iv2;
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) it7.getText()).toString(), w)) {
                break;
            }
            index$iv2++;
        }
        Integer numValueOf2 = Integer.valueOf(index$iv2);
        int it8 = numValueOf2.intValue();
        int it9 = it8 >= 0 ? 1 : 0;
        if (it9 == 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            int it10 = numValueOf2.intValue();
            return Integer.valueOf(it10);
        }
        int index$iv3 = 0;
        for (Object item$iv3 : options) {
            SelectOption it11 = (SelectOption) item$iv3;
            if (StringsKt.equals(StringsKt.trim((CharSequence) it11.getText()).toString(), w, true) || StringsKt.equals(it11.getValue(), w, true)) {
                i = index$iv3;
                break;
            }
            index$iv3++;
        }
        Integer numValueOf3 = Integer.valueOf(i);
        int it12 = numValueOf3.intValue();
        if (it12 >= 0) {
            return numValueOf3;
        }
        return null;
    }
}
