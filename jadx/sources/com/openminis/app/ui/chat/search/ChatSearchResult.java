package com.openminis.app.ui.chat.search;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSearchEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\nHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchResult;", "", "matches", "", "Lcom/openminis/app/ui/chat/search/ChatSearchMatch;", "countByUnit", "", "Lcom/openminis/app/ui/chat/search/ChatSearchUnitKey;", "", "truncated", "", "<init>", "(Ljava/util/List;Ljava/util/Map;Z)V", "getMatches", "()Ljava/util/List;", "getCountByUnit", "()Ljava/util/Map;", "getTruncated", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatSearchResult {
    private final Map<ChatSearchUnitKey, Integer> countByUnit;
    private final List<ChatSearchMatch> matches;
    private final boolean truncated;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final ChatSearchResult EMPTY = new ChatSearchResult(CollectionsKt.emptyList(), MapsKt.emptyMap(), false);

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatSearchResult copy$default(ChatSearchResult chatSearchResult, List list, Map map, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = chatSearchResult.matches;
        }
        if ((i & 2) != 0) {
            map = chatSearchResult.countByUnit;
        }
        if ((i & 4) != 0) {
            z = chatSearchResult.truncated;
        }
        return chatSearchResult.copy(list, map, z);
    }

    public final List<ChatSearchMatch> component1() {
        return this.matches;
    }

    public final Map<ChatSearchUnitKey, Integer> component2() {
        return this.countByUnit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    public final ChatSearchResult copy(List<ChatSearchMatch> matches, Map<ChatSearchUnitKey, Integer> countByUnit, boolean truncated) {
        Intrinsics.checkNotNullParameter(matches, "matches");
        Intrinsics.checkNotNullParameter(countByUnit, "countByUnit");
        return new ChatSearchResult(matches, countByUnit, truncated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatSearchResult)) {
            return false;
        }
        ChatSearchResult chatSearchResult = (ChatSearchResult) other;
        return Intrinsics.areEqual(this.matches, chatSearchResult.matches) && Intrinsics.areEqual(this.countByUnit, chatSearchResult.countByUnit) && this.truncated == chatSearchResult.truncated;
    }

    public int hashCode() {
        return (((this.matches.hashCode() * 31) + this.countByUnit.hashCode()) * 31) + Boolean.hashCode(this.truncated);
    }

    public String toString() {
        return "ChatSearchResult(matches=" + this.matches + ", countByUnit=" + this.countByUnit + ", truncated=" + this.truncated + ")";
    }

    public ChatSearchResult(List<ChatSearchMatch> matches, Map<ChatSearchUnitKey, Integer> countByUnit, boolean truncated) {
        Intrinsics.checkNotNullParameter(matches, "matches");
        Intrinsics.checkNotNullParameter(countByUnit, "countByUnit");
        this.matches = matches;
        this.countByUnit = countByUnit;
        this.truncated = truncated;
    }

    public final List<ChatSearchMatch> getMatches() {
        return this.matches;
    }

    public final Map<ChatSearchUnitKey, Integer> getCountByUnit() {
        return this.countByUnit;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }

    /* JADX INFO: compiled from: ChatSearchEngine.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchResult$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/openminis/app/ui/chat/search/ChatSearchResult;", "getEMPTY", "()Lcom/openminis/app/ui/chat/search/ChatSearchResult;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChatSearchResult getEMPTY() {
            return ChatSearchResult.EMPTY;
        }
    }
}
