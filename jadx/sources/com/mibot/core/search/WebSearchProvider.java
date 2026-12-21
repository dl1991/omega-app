package com.mibot.core.search;

import com.mibot.core.observation.ObservationKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebSearchProvider.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0018\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fj\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/search/WebSearchProvider;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "You", "Jina", "Exa", "SearXNG", "needsEndpoint", "", "getNeedsEndpoint", "()Z", "takesKey", "getTakesKey", "keyRequired", "getKeyRequired", "problem", "Lcom/mibot/core/search/WebSearchProvider$Problem;", "endpoint", "apiKey", "Problem", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum WebSearchProvider {
    You("you"),
    Jina("jina"),
    Exa("exa"),
    SearXNG("searxng");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    WebSearchProvider(String wire) {
        this.wire = wire;
    }

    public final String getWire() {
        return this.wire;
    }

    public final boolean getNeedsEndpoint() {
        return this == SearXNG;
    }

    public final boolean getTakesKey() {
        return this != SearXNG;
    }

    public final boolean getKeyRequired() {
        return this == Jina || this == Exa;
    }

    public final Problem problem(String endpoint, String apiKey) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (getNeedsEndpoint() && WebSearch.INSTANCE.parseEndpoint(endpoint) == null) {
            return Problem.Endpoint;
        }
        if (getKeyRequired() && StringsKt.isBlank(apiKey)) {
            return Problem.Key;
        }
        return null;
    }

    /* JADX INFO: compiled from: WebSearchProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/search/WebSearchProvider$Problem;", "", "<init>", "(Ljava/lang/String;I)V", "Endpoint", "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Problem {
        Endpoint,
        Key;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Problem> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: WebSearchProvider.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/search/WebSearchProvider$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/search/WebSearchProvider;", "wire", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WebSearchProvider of(String wire) {
            Object element$iv;
            Iterable $this$firstOrNull$iv = WebSearchProvider.getEntries();
            Iterator<WebSearchProvider> it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                WebSearchProvider it2 = (WebSearchProvider) element$iv;
                if (Intrinsics.areEqual(it2.getWire(), wire)) {
                    return (WebSearchProvider) element$iv;
                }
            }
            element$iv = null;
            return (WebSearchProvider) element$iv;
        }
    }

    public static EnumEntries<WebSearchProvider> getEntries() {
        return $ENTRIES;
    }
}
