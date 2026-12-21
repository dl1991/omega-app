package com.openminis.app.ui.glass;

import com.google.android.gms.actions.SearchIntents;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RecentItems.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J0\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/glass/RecentItems;", "", "<init>", "()V", "fromSessions", "", "Lcom/openminis/app/ui/glass/RecentItem;", Routes.SESSION_LIST, "Lcom/openminis/app/data/db/ChatSessionEntity;", "merge", "chats", "groups", SearchIntents.EXTRA_QUERY, "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentItems {
    public static final int $stable = 0;
    public static final RecentItems INSTANCE = new RecentItems();

    private RecentItems() {
    }

    public final List<RecentItem> fromSessions(List<ChatSessionEntity> sessions) {
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(sessions), new Function1() { // from class: com.openminis.app.ui.glass.RecentItems$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RecentItems.fromSessions$lambda$0((ChatSessionEntity) obj));
            }
        }), new Function1() { // from class: com.openminis.app.ui.glass.RecentItems$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecentItems.fromSessions$lambda$2((ChatSessionEntity) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fromSessions$lambda$0(ChatSessionEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isChild();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecentItem.Chat fromSessions$lambda$2(ChatSessionEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String id = it.getId();
        String t = it.getTitle();
        return new RecentItem.Chat(id, (t == null || StringsKt.isBlank(t)) ? null : t, it.getUpdatedAt(), it.getPinnedAt() != null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    public final List<RecentItem> merge(List<? extends RecentItem> chats, List<? extends RecentItem> groups, String query) {
        boolean z;
        Intrinsics.checkNotNullParameter(chats, "chats");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(query, "query");
        String q = StringsKt.trim((CharSequence) query).toString();
        Iterable $this$filter$iv = CollectionsKt.plus((Collection) chats, (Iterable) groups);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            RecentItem it = (RecentItem) element$iv$iv;
            if (q.length() == 0) {
                z = true;
            } else {
                String title = it.getTitle();
                if (title == null) {
                    title = "";
                }
                if (StringsKt.contains((CharSequence) title, (CharSequence) q, true)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.ui.glass.RecentItems$merge$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                RecentItem it2 = (RecentItem) t2;
                RecentItem.Chat chat = it2 instanceof RecentItem.Chat ? (RecentItem.Chat) it2 : null;
                Boolean boolValueOf = Boolean.valueOf(chat != null && chat.getPinned());
                RecentItem it3 = (RecentItem) t;
                RecentItem.Chat chat2 = it3 instanceof RecentItem.Chat ? (RecentItem.Chat) it3 : null;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(chat2 != null && chat2.getPinned()));
            }
        };
        return CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.openminis.app.ui.glass.RecentItems$merge$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                RecentItem it2 = (RecentItem) t2;
                Long lValueOf = Long.valueOf(it2.getUpdatedAt());
                RecentItem it3 = (RecentItem) t;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it3.getUpdatedAt()));
            }
        });
    }
}
