package com.mibot.core.search;

import com.mibot.core.net.NetProxy;
import com.mibot.core.visual.FrameTuning;
import io.opentelemetry.proto.collector.trace.v1.ExportTracePartialSuccess;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: YouSearch.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/search/YouSearch;", "Lcom/mibot/core/search/WebSearch;", "apiKey", "", "client", "Lokhttp3/OkHttpClient;", "keylessUrl", "Lokhttp3/HttpUrl;", "keyedUrl", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)V", "key", "search", "Lcom/mibot/core/search/WebSearchResult;", "query", "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "root", "Lkotlinx/serialization/json/JsonObject;", "Companion", "core"}, k = 1, mv = {ExportTracePartialSuccess.ERROR_MESSAGE_FIELD_NUMBER, 1, 0}, xi = FrameTuning.GRID_ROWS)
public final class YouSearch implements WebSearch {
    public static final String KEYED_URL = "https://ydc-index.io/v1/search";
    public static final String KEYLESS_URL = "https://api.you.com/v1/agents/search";
    private final OkHttpClient client;
    private final String key;
    private final HttpUrl keyedUrl;
    private final HttpUrl keylessUrl;

    public YouSearch() {
        this(null, null, null, null, 15, null);
    }

    public YouSearch(String apiKey, OkHttpClient client, HttpUrl keylessUrl, HttpUrl keyedUrl) {
        String p0;
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(keylessUrl, "keylessUrl");
        Intrinsics.checkNotNullParameter(keyedUrl, "keyedUrl");
        this.client = client;
        this.keylessUrl = keylessUrl;
        this.keyedUrl = keyedUrl;
        String str = null;
        if (apiKey != null && (p0 = StringsKt.trim(apiKey).toString()) != null) {
            if (p0.length() > 0) {
                str = p0;
            }
        }
        this.key = str;
    }

    public /* synthetic */ YouSearch(String str, OkHttpClient okHttpClient, HttpUrl httpUrl, HttpUrl httpUrl2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? NetProxy.client$default(NetProxy.Companion.getShared(), (OkHttpClient.Builder) null, 1, (Object) null) : okHttpClient, (i & 4) != 0 ? HttpUrl.Companion.get(KEYLESS_URL) : httpUrl, (i & 8) != 0 ? HttpUrl.Companion.get(KEYED_URL) : httpUrl2);
    }

    @Override // com.mibot.core.search.WebSearch
    public Object search(String query, int count, Continuation<? super WebSearchResult> continuation) {
        Request.Builder builderPost;
        final int n = RangesKt.coerceIn(count, 1, 10);
        if (this.key == null) {
            builderPost = new Request.Builder().url(this.keylessUrl.newBuilder().addQueryParameter("query", query).addQueryParameter("count", String.valueOf(n)).build()).get();
        } else {
            Request.Builder builderHeader = new Request.Builder().url(this.keyedUrl).header("X-API-Key", this.key);
            SearchHttp searchHttp = SearchHttp.INSTANCE;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "query", query);
            JsonElementBuildersKt.put(builder$iv, "count", Boxing.boxInt(n));
            Unit unit = Unit.INSTANCE;
            builderPost = builderHeader.post(searchHttp.json(builder$iv.build()));
        }
        Request request = builderPost.build();
        return SearchHttp.call$default(SearchHttp.INSTANCE, this.client, request, null, new Function1() { // from class: com.mibot.core.search.YouSearch$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return YouSearch.search$lambda$1(this.f$0, n, (JsonObject) obj);
            }
        }, continuation, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$1(YouSearch this$0, int $n, JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return this$0.parse(root, $n);
    }

    private final WebSearchResult parse(JsonObject root, int count) {
        List snippets;
        WebSearchHit webSearchHitHit;
        Object obj = root.get("results");
        JsonObject results = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (results == null) {
            return new WebSearchResult.Failure("invalid_response", "The search service response has no results object.", null, 4, null);
        }
        Iterable iterable = (JsonElement) results.get("web");
        if (iterable == null || Intrinsics.areEqual(iterable, JsonNull.INSTANCE)) {
            return new WebSearchResult.Success(CollectionsKt.emptyList());
        }
        if (!(iterable instanceof JsonArray)) {
            return new WebSearchResult.Failure("invalid_response", "The search service response has a results.web that is not an array.", null, 4, null);
        }
        Iterable iterable2 = (JsonArray) iterable;
        Iterable $this$mapNotNull$iv = CollectionsKt.take(iterable2, count);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            JsonElement item = (JsonElement) element$iv$iv$iv;
            JsonObject results2 = results;
            JsonObject o = item instanceof JsonObject ? (JsonObject) item : null;
            if (o == null) {
                webSearchHitHit = null;
            } else {
                Object obj2 = o.get("snippets");
                JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                if (jsonArray != null) {
                    Iterable $this$mapNotNull$iv2 = (Iterable) jsonArray;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
                        Iterable $this$mapNotNull$iv3 = $this$mapNotNull$iv2;
                        JsonPrimitive jsonPrimitive = (JsonElement) element$iv$iv$iv2;
                        JsonElement item2 = item;
                        JsonPrimitive jsonPrimitive2 = jsonPrimitive instanceof JsonPrimitive ? jsonPrimitive : null;
                        String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                        if (contentOrNull != null) {
                            destination$iv$iv2.add(contentOrNull);
                        }
                        $this$mapNotNull$iv2 = $this$mapNotNull$iv3;
                        item = item2;
                    }
                    snippets = (List) destination$iv$iv2;
                } else {
                    snippets = null;
                }
                if (snippets == null) {
                    snippets = CollectionsKt.emptyList();
                }
                String strText = SearchHttp.INSTANCE.text(o, "description");
                if (StringsKt.isBlank(strText)) {
                    String str = (String) CollectionsKt.firstOrNull(snippets);
                    if (str == null) {
                        str = "";
                    }
                    strText = str;
                }
                String snippet = strText;
                webSearchHitHit = SearchHttp.INSTANCE.hit(SearchHttp.INSTANCE.text(o, "title"), SearchHttp.INSTANCE.text(o, "url"), snippet);
            }
            if (webSearchHitHit != null) {
                destination$iv$iv.add(webSearchHitHit);
            }
            results = results2;
            iterable2 = iterable2;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        return new WebSearchResult.Success((List) destination$iv$iv);
    }
}
