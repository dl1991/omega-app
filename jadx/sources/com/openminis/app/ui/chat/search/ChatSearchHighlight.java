package com.openminis.app.ui.chat.search;

import com.google.android.gms.actions.SearchIntents;
import com.mibot.core.knowledge.AppKnowledgeDrafter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSearchController.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u0000  2\u00020\u0001:\u0001 B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchHighlight;", "", SearchIntents.EXTRA_QUERY, "", "countByUnit", "", "Lcom/openminis/app/ui/chat/search/ChatSearchUnitKey;", "", "current", "Lcom/openminis/app/ui/chat/search/ChatSearchMatch;", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lcom/openminis/app/ui/chat/search/ChatSearchMatch;)V", "getQuery", "()Ljava/lang/String;", "getCountByUnit", "()Ljava/util/Map;", "getCurrent", "()Lcom/openminis/app/ui/chat/search/ChatSearchMatch;", "count", "key", "currentOrdinal", "rowIsCurrent", "", "rowKey", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatSearchHighlight {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ChatSearchHighlight NONE = new ChatSearchHighlight("", MapsKt.emptyMap(), null);
    private final Map<ChatSearchUnitKey, Integer> countByUnit;
    private final ChatSearchMatch current;
    private final String query;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatSearchHighlight copy$default(ChatSearchHighlight chatSearchHighlight, String str, Map map, ChatSearchMatch chatSearchMatch, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatSearchHighlight.query;
        }
        if ((i & 2) != 0) {
            map = chatSearchHighlight.countByUnit;
        }
        if ((i & 4) != 0) {
            chatSearchMatch = chatSearchHighlight.current;
        }
        return chatSearchHighlight.copy(str, map, chatSearchMatch);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    public final Map<ChatSearchUnitKey, Integer> component2() {
        return this.countByUnit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChatSearchMatch getCurrent() {
        return this.current;
    }

    public final ChatSearchHighlight copy(String query, Map<ChatSearchUnitKey, Integer> countByUnit, ChatSearchMatch current) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(countByUnit, "countByUnit");
        return new ChatSearchHighlight(query, countByUnit, current);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatSearchHighlight)) {
            return false;
        }
        ChatSearchHighlight chatSearchHighlight = (ChatSearchHighlight) other;
        return Intrinsics.areEqual(this.query, chatSearchHighlight.query) && Intrinsics.areEqual(this.countByUnit, chatSearchHighlight.countByUnit) && Intrinsics.areEqual(this.current, chatSearchHighlight.current);
    }

    public int hashCode() {
        return (((this.query.hashCode() * 31) + this.countByUnit.hashCode()) * 31) + (this.current == null ? 0 : this.current.hashCode());
    }

    public String toString() {
        return "ChatSearchHighlight(query=" + this.query + ", countByUnit=" + this.countByUnit + ", current=" + this.current + ")";
    }

    public ChatSearchHighlight(String query, Map<ChatSearchUnitKey, Integer> countByUnit, ChatSearchMatch current) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(countByUnit, "countByUnit");
        this.query = query;
        this.countByUnit = countByUnit;
        this.current = current;
    }

    public final String getQuery() {
        return this.query;
    }

    public final Map<ChatSearchUnitKey, Integer> getCountByUnit() {
        return this.countByUnit;
    }

    public final ChatSearchMatch getCurrent() {
        return this.current;
    }

    public final int count(ChatSearchUnitKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Integer num = this.countByUnit.get(key);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int currentOrdinal(ChatSearchUnitKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ChatSearchMatch chatSearchMatch = this.current;
        if (Intrinsics.areEqual(chatSearchMatch != null ? chatSearchMatch.getKey() : null, key)) {
            return this.current.getOrdinal();
        }
        return -1;
    }

    public final boolean rowIsCurrent(String rowKey) {
        ChatSearchUnitKey key;
        Intrinsics.checkNotNullParameter(rowKey, "rowKey");
        ChatSearchMatch chatSearchMatch = this.current;
        return Intrinsics.areEqual((chatSearchMatch == null || (key = chatSearchMatch.getKey()) == null) ? null : key.getRowKey(), rowKey);
    }

    /* JADX INFO: compiled from: ChatSearchController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchHighlight$Companion;", "", "<init>", "()V", AppKnowledgeDrafter.NOTHING, "Lcom/openminis/app/ui/chat/search/ChatSearchHighlight;", "getNONE", "()Lcom/openminis/app/ui/chat/search/ChatSearchHighlight;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChatSearchHighlight getNONE() {
            return ChatSearchHighlight.NONE;
        }
    }
}
