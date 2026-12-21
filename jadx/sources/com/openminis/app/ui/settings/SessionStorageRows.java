package com.openminis.app.ui.settings;

import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.data.session.SessionTree;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StorageUsageViewModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ0\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000bJ\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J8\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\u0013\u001a\u00020\u0014¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/settings/SessionStorageRows;", "", "<init>", "()V", "sorted", "", "Lcom/openminis/app/ui/settings/SessionStorageInfo;", "rows", "", "applyMeasurements", "measured", "", "", "total", "", "measureRoots", "rootIds", Routes.SESSION_LIST, "Lcom/openminis/app/data/db/ChatSessionEntity;", Routes.STORAGE, "Lcom/openminis/app/data/session/SessionStorage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionStorageRows {
    public static final int $stable = 0;
    public static final SessionStorageRows INSTANCE = new SessionStorageRows();

    private SessionStorageRows() {
    }

    public final List<SessionStorageInfo> sorted(Collection<SessionStorageInfo> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.ui.settings.SessionStorageRows$sorted$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SessionStorageInfo it = (SessionStorageInfo) t2;
                Long lValueOf = Long.valueOf(it.getTotalSize());
                SessionStorageInfo it2 = (SessionStorageInfo) t;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it2.getTotalSize()));
            }
        };
        return CollectionsKt.sortedWith(rows, new Comparator() { // from class: com.openminis.app.ui.settings.SessionStorageRows$sorted$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                SessionStorageInfo it = (SessionStorageInfo) t;
                String id = it.getId();
                SessionStorageInfo it2 = (SessionStorageInfo) t2;
                return ComparisonsKt.compareValues(id, it2.getId());
            }
        });
    }

    public final List<SessionStorageInfo> applyMeasurements(List<SessionStorageInfo> rows, Map<String, SessionStorageInfo> measured) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(measured, "measured");
        if (measured.isEmpty()) {
            return rows;
        }
        LinkedHashMap byId = new LinkedHashMap();
        List<SessionStorageInfo> $this$forEach$iv = rows;
        for (Object element$iv : $this$forEach$iv) {
            SessionStorageInfo it = (SessionStorageInfo) element$iv;
            byId.put(it.getId(), it);
        }
        for (Map.Entry<String, SessionStorageInfo> entry : measured.entrySet()) {
            String id = entry.getKey();
            SessionStorageInfo info = entry.getValue();
            if (info == null) {
                byId.remove(id);
            } else {
                byId.put(id, info);
            }
        }
        Collection<SessionStorageInfo> collectionValues = byId.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return sorted(collectionValues);
    }

    public final long total(List<SessionStorageInfo> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        long totalSize = 0;
        for (SessionStorageInfo it : rows) {
            totalSize += it.getTotalSize();
        }
        return totalSize;
    }

    public final Map<String, SessionStorageInfo> measureRoots(Collection<String> rootIds, List<ChatSessionEntity> sessions, SessionStorage storage) {
        Map membersByRoot;
        SessionStorageInfo sessionStorageInfo;
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(rootIds, "rootIds");
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        Intrinsics.checkNotNullParameter(storage, "storage");
        if (rootIds.isEmpty()) {
            return MapsKt.emptyMap();
        }
        List<ChatSessionEntity> $this$associateBy$iv = sessions;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            ChatSessionEntity it = (ChatSessionEntity) element$iv$iv;
            destination$iv$iv.put(it.getId(), element$iv$iv);
        }
        List<ChatSessionEntity> $this$associate$iv = sessions;
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
        for (ChatSessionEntity it2 : $this$associate$iv) {
            Pair pair = TuplesKt.to(it2.getId(), it2.getParentSessionId());
            destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
        }
        Collection<String> $this$map$iv = rootIds;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String id = (String) item$iv$iv;
            if (destination$iv$iv.containsKey(id)) {
                id = SessionTree.INSTANCE.rootOf(id, destination$iv$iv2);
            }
            destination$iv$iv3.add(id);
        }
        Iterable roots = CollectionsKt.toSet((List) destination$iv$iv3);
        Iterable $this$associateWith$iv = roots;
        Map result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        for (Object element$iv$iv2 : $this$associateWith$iv) {
            Map map = result$iv;
            String root = (String) element$iv$iv2;
            if (destination$iv$iv.containsKey(root)) {
                List<String> listMembersOf = SessionTree.INSTANCE.membersOf(root, destination$iv$iv2);
                if (listMembersOf.isEmpty()) {
                    listMembersOf = CollectionsKt.listOf(root);
                }
                listEmptyList = listMembersOf;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            map.put(element$iv$iv2, listEmptyList);
        }
        Map membersByRoot2 = result$iv;
        Map<String, Long> mapMediaSizesBySession = storage.mediaSizesBySession(CollectionsKt.toSet(CollectionsKt.flatten(membersByRoot2.values())));
        Iterable $this$associateWith$iv2 = roots;
        LinkedHashMap result$iv2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv2, 10)), 16));
        for (Object element$iv$iv3 : $this$associateWith$iv2) {
            LinkedHashMap linkedHashMap = result$iv2;
            String root2 = (String) element$iv$iv3;
            ChatSessionEntity session = (ChatSessionEntity) destination$iv$iv.get(root2);
            if (session == null) {
                membersByRoot = membersByRoot2;
                sessionStorageInfo = null;
            } else {
                List<String> members = (List) MapsKt.getValue(membersByRoot2, root2);
                String title = session.getTitle();
                long jMinisSize = 0;
                for (String it3 : members) {
                    jMinisSize += storage.minisSize(it3);
                    membersByRoot2 = membersByRoot2;
                }
                membersByRoot = membersByRoot2;
                Iterator it4 = members.iterator();
                long jLongValue = 0;
                while (it4.hasNext()) {
                    String it5 = (String) it4.next();
                    Iterator it6 = it4;
                    Long l = mapMediaSizesBySession.get(it5);
                    jLongValue += l != null ? l.longValue() : 0L;
                    it4 = it6;
                }
                sessionStorageInfo = new SessionStorageInfo(root2, title, jMinisSize, jLongValue, members.size() - 1);
            }
            linkedHashMap.put(element$iv$iv3, sessionStorageInfo);
            membersByRoot2 = membersByRoot;
        }
        return result$iv2;
    }
}
