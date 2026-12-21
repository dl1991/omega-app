package com.openminis.app.ui.sessions;

import com.google.android.gms.actions.SearchIntents;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.data.repository.SessionSearch;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchFolders.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0006J6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/ui/sessions/SearchFolders;", "", "<init>", "()V", "matchedFolderIds", "", "", "folders", "", "Lcom/openminis/app/data/db/FolderEntity;", SearchIntents.EXTRA_QUERY, "withFolderMembers", "Lcom/openminis/app/data/db/ChatSessionEntity;", "results", "all", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchFolders {
    public static final int $stable = 0;
    public static final SearchFolders INSTANCE = new SearchFolders();

    private SearchFolders() {
    }

    public final Set<String> matchedFolderIds(List<FolderEntity> folders, String query) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        Intrinsics.checkNotNullParameter(query, "query");
        List<String> listSearchTerms = SessionSearch.INSTANCE.searchTerms(query);
        if (listSearchTerms.isEmpty()) {
            return SetsKt.emptySet();
        }
        List<FolderEntity> $this$filter$iv = folders;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            FolderEntity it = (FolderEntity) element$iv$iv;
            if (SessionSearch.INSTANCE.firstHit(it.getName(), listSearchTerms) != null) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            FolderEntity it2 = (FolderEntity) item$iv$iv;
            destination$iv$iv2.add(it2.getId());
        }
        return CollectionsKt.toSet((List) destination$iv$iv2);
    }

    public final List<ChatSessionEntity> withFolderMembers(List<ChatSessionEntity> results, List<ChatSessionEntity> all, Set<String> matchedFolderIds) {
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(matchedFolderIds, "matchedFolderIds");
        if (matchedFolderIds.isEmpty()) {
            return results;
        }
        List<ChatSessionEntity> $this$mapTo$iv = results;
        Collection destination$iv = new HashSet();
        for (Object item$iv : $this$mapTo$iv) {
            ChatSessionEntity it = (ChatSessionEntity) item$iv;
            destination$iv.add(it.getId());
        }
        HashSet ids = (HashSet) destination$iv;
        List<ChatSessionEntity> $this$filter$iv = all;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ChatSessionEntity s = (ChatSessionEntity) element$iv$iv;
            if ((s.getFolderId() == null || !matchedFolderIds.contains(s.getFolderId()) || ids.contains(s.getId())) ? false : true) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List extra = (List) destination$iv$iv;
        if (extra.isEmpty()) {
            return results;
        }
        Iterable $this$sortedByDescending$iv = CollectionsKt.plus((Collection) results, (Iterable) extra);
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.ui.sessions.SearchFolders$withFolderMembers$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ChatSessionEntity it2 = (ChatSessionEntity) t2;
                ChatSessionEntity it3 = (ChatSessionEntity) t;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getUpdatedAt()), Long.valueOf(it3.getUpdatedAt()));
            }
        });
    }
}
