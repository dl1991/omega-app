package com.mibot.core.search;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.net.NetProxy;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: SearxngSearch.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/search/SearxngSearch;", "Lcom/mibot/core/search/WebSearch;", "base", "Lokhttp3/HttpUrl;", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/HttpUrl;Lokhttp3/OkHttpClient;)V", "search", "Lcom/mibot/core/search/WebSearchResult;", SearchIntents.EXTRA_QUERY, "", "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "root", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearxngSearch implements WebSearch {
    private final HttpUrl base;
    private final OkHttpClient client;

    public SearxngSearch(HttpUrl base, OkHttpClient client) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(client, "client");
        this.base = base;
        this.client = client;
    }

    public /* synthetic */ SearxngSearch(HttpUrl httpUrl, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpUrl, (i & 2) != 0 ? NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null) : okHttpClient);
    }

    @Override // com.mibot.core.search.WebSearch
    public Object search(String query, int count, Continuation<? super WebSearchResult> continuation) {
        final int n = RangesKt.coerceIn(count, 1, 10);
        HttpUrl.Builder path = Intrinsics.areEqual(CollectionsKt.lastOrNull((List) this.base.pathSegments()), "search") ? this.base.newBuilder() : this.base.newBuilder().addPathSegment("search");
        HttpUrl url = path.addQueryParameter("q", query).addQueryParameter("format", "json").build();
        return SearchHttp.INSTANCE.call(this.client, new Request.Builder().url(url).get().build(), new Function1() { // from class: com.mibot.core.search.SearxngSearch$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearxngSearch.search$lambda$0((Response) obj);
            }
        }, new Function1() { // from class: com.mibot.core.search.SearxngSearch$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearxngSearch.search$lambda$1(this.f$0, n, (JsonObject) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$0(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.code() == 403) {
            return new WebSearchResult.Failure("json_disabled", "The SearXNG instance refused JSON output (HTTP 403); its owner must add json to search.formats in settings.yml. Use the browser meanwhile.", null, 4, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$1(SearxngSearch this$0, int $n, JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return this$0.parse(root, $n);
    }

    private final WebSearchResult parse(JsonObject root, int count) {
        Object obj = root.get("results");
        JsonArray results = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (results == null) {
            return new WebSearchResult.Failure("invalid_response", "The SearXNG response has no results array.", null, 4, null);
        }
        JsonArray $this$mapNotNull$iv = results;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            JsonElement item = (JsonElement) element$iv$iv$iv;
            JsonObject o = item instanceof JsonObject ? (JsonObject) item : null;
            WebSearchHit webSearchHitHit = o == null ? null : SearchHttp.INSTANCE.hit(SearchHttp.INSTANCE.text(o, ChatSearchUnits.TITLE), SearchHttp.INSTANCE.text(o, ImagesContract.URL), SearchHttp.INSTANCE.text(o, "content"));
            if (webSearchHitHit != null) {
                destination$iv$iv.add(webSearchHitHit);
            }
            results = results;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
        }
        return new WebSearchResult.Success(CollectionsKt.take((List) destination$iv$iv, count));
    }
}
