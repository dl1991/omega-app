package com.mibot.cap.phone.a11y;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003¨\u0006\u0007"}, d2 = {"launchableApps", "", "Lkotlin/Pair;", "", "pm", "Landroid/content/pm/PackageManager;", "ownPackage", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidScreenKt {
    public static final List<Pair<String, String>> launchableApps(PackageManager pm, String ownPackage) {
        Intrinsics.checkNotNullParameter(pm, "pm");
        Intrinsics.checkNotNullParameter(ownPackage, "ownPackage");
        Intent launcher = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        Intrinsics.checkNotNullExpressionValue(launcher, "addCategory(...)");
        Iterable iterableQueryIntentActivities = pm.queryIntentActivities(launcher, 0);
        Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
        Iterable $this$map$iv = iterableQueryIntentActivities;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ResolveInfo it = (ResolveInfo) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(it.activityInfo.packageName, it.loadLabel(pm).toString()));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Pair it2 = (Pair) element$iv$iv;
            if (!Intrinsics.areEqual(it2.getFirst(), ownPackage)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$distinctBy$iv = (List) destination$iv$iv2;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            Pair it3 = (Pair) e$iv;
            if (set$iv.add((String) it3.getFirst())) {
                list$iv.add(e$iv);
            }
        }
        ArrayList $this$distinctBy$iv2 = list$iv;
        ArrayList $this$sortedBy$iv = $this$distinctBy$iv2;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.cap.phone.a11y.AndroidScreenKt$launchableApps$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it4 = (Pair) t;
                String str = (String) it4.getSecond();
                Pair it5 = (Pair) t2;
                return ComparisonsKt.compareValues(str, (String) it5.getSecond());
            }
        });
    }
}
