package com.mibot.core.knowledge;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SiteMatch.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\nJB\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\f0\t\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\t2\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u0002H\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u000e¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/knowledge/SiteMatch;", "", "<init>", "()V", "score", "", "host", "", "domains", "", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Integer;", "best", ExifInterface.GPS_DIRECTION_TRUE, "items", "Lkotlin/Function1;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteMatch {
    public static final SiteMatch INSTANCE = new SiteMatch();

    private SiteMatch() {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0099  */
    public final Integer score(String host, List<String> domains) {
        Integer num;
        boolean z;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(domains, "domains");
        String lowerCase = host.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String h = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
        List<String> $this$map$iv = domains;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            String lowerCase2 = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase2);
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            num = null;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv = it2.next();
            String it3 = (String) element$iv$iv;
            if (!Intrinsics.areEqual(h, it3)) {
                z = StringsKt.endsWith$default(h, new StringBuilder().append(".").append(it3).toString(), false, 2, (Object) null);
            }
            if (z) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterator it4 = ((List) destination$iv$iv2).iterator();
        if (it4.hasNext()) {
            String it5 = (String) it4.next();
            Integer numValueOf = Integer.valueOf(it5.length());
            loop2: while (true) {
                num = numValueOf;
                do {
                    if (!it4.hasNext()) {
                        break loop2;
                    }
                    String it6 = (String) it4.next();
                    numValueOf = Integer.valueOf(it6.length());
                } while (num.compareTo(numValueOf) >= 0);
            }
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> List<T> best(String host, List<? extends T> items, Function1<? super T, ? extends List<String>> domains) {
        Integer num;
        String host2 = host;
        Intrinsics.checkNotNullParameter(host2, "host");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(domains, "domains");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            Integer numScore = INSTANCE.score(host2, domains.invoke(obj));
            Pair pair = numScore != null ? TuplesKt.to(obj, Integer.valueOf(numScore.intValue())) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
            host2 = host;
        }
        ArrayList arrayList2 = arrayList;
        Iterator<T> it = arrayList2.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((Number) ((Pair) it.next()).getSecond()).intValue());
            loop3: while (true) {
                num = numValueOf;
                do {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    numValueOf = Integer.valueOf(((Number) ((Pair) it.next()).getSecond()).intValue());
                } while (num.compareTo(numValueOf) >= 0);
            }
        } else {
            num = null;
        }
        Integer num2 = num;
        if (num2 == null) {
            return CollectionsKt.emptyList();
        }
        int iIntValue = num2.intValue();
        ArrayList arrayList3 = new ArrayList();
        for (T t : arrayList2) {
            if (((Number) ((Pair) t).getSecond()).intValue() == iIntValue) {
                arrayList3.add(t);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator<T> it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((Pair) it2.next()).getFirst());
        }
        return arrayList5;
    }
}
