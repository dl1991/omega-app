package com.openminis.app.ui.sessions;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: FolderPages.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005J'\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005J0\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J@\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0005J@\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005J6\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/sessions/FolderPages;", "", "<init>", "()V", "PAGE_SIZE", "", "page", "Lkotlin/Pair;", "total", "pages", "pageSize", "revealing", "index", "stored", "(Ljava/lang/Integer;II)I", "nextPageCount", "hidden", "afterOpenChanged", "", "", AbstractCircuitBreaker.PROPERTY_NAME, "afterShowMore", "folderId", "pagesShown", "afterReveal", "revealed", "afterSearchShowMore", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FolderPages {
    public static final int $stable = 0;
    public static final FolderPages INSTANCE = new FolderPages();
    public static final int PAGE_SIZE = 20;

    private FolderPages() {
    }

    public static /* synthetic */ Pair page$default(FolderPages folderPages, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 20;
        }
        return folderPages.page(i, i2, i3);
    }

    public final Pair<Integer, Integer> page(int total, int pages, int pageSize) {
        int all = Math.max(0, total);
        int shown = (int) Math.min(all, ((long) Math.max(1, pages)) * ((long) Math.max(1, pageSize)));
        return TuplesKt.to(Integer.valueOf(shown), Integer.valueOf(all - shown));
    }

    public static /* synthetic */ int revealing$default(FolderPages folderPages, Integer num, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 20;
        }
        return folderPages.revealing(num, i, i2);
    }

    public final int revealing(Integer index, int stored, int pageSize) {
        int floor = Math.max(1, stored);
        if (index != null && index.intValue() >= 0) {
            return Math.max(floor, (index.intValue() / Math.max(1, pageSize)) + 1);
        }
        return floor;
    }

    public static /* synthetic */ int nextPageCount$default(FolderPages folderPages, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 20;
        }
        return folderPages.nextPageCount(i, i2);
    }

    public final int nextPageCount(int hidden, int pageSize) {
        return Math.min(Math.max(0, hidden), Math.max(1, pageSize));
    }

    public final Map<String, Integer> afterOpenChanged(Map<String, Integer> pages, String open) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, Integer> entry : pages.entrySet()) {
            String it = entry.getKey();
            if (Intrinsics.areEqual(it, open)) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$filterKeys$iv = result$iv;
        return $this$filterKeys$iv;
    }

    public final Map<String, Integer> afterShowMore(Map<String, Integer> pages, String open, String folderId, int pagesShown) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        return !Intrinsics.areEqual(folderId, open) ? pages : MapsKt.plus(pages, TuplesKt.to(folderId, Integer.valueOf(Math.max(1, pagesShown) + 1)));
    }

    public final Map<String, Integer> afterReveal(Map<String, Integer> pages, String open, String folderId, int revealed) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        if (Intrinsics.areEqual(folderId, open)) {
            Integer num = pages.get(folderId);
            if ((num != null ? num.intValue() : 1) < revealed) {
                return MapsKt.plus(pages, TuplesKt.to(folderId, Integer.valueOf(revealed)));
            }
        }
        return pages;
    }

    public final Map<String, Integer> afterSearchShowMore(Map<String, Integer> pages, String folderId, int pagesShown) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        return MapsKt.plus(pages, TuplesKt.to(folderId, Integer.valueOf(Math.max(1, pagesShown) + 1)));
    }
}
