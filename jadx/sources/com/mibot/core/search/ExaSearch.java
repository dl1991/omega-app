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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: ExaSearch.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/search/ExaSearch;", "Lcom/mibot/core/search/WebSearch;", "apiKey", "", "client", "Lokhttp3/OkHttpClient;", "url", "Lokhttp3/HttpUrl;", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/HttpUrl;)V", "key", "search", "Lcom/mibot/core/search/WebSearchResult;", "query", "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "root", "Lkotlinx/serialization/json/JsonObject;", "Companion", "core"}, k = 1, mv = {ExportTracePartialSuccess.ERROR_MESSAGE_FIELD_NUMBER, 1, 0}, xi = FrameTuning.GRID_ROWS)
public final class ExaSearch implements WebSearch {
    public static final String URL = "https://api.exa.ai/search";
    private final OkHttpClient client;
    private final String key;
    private final HttpUrl url;

    public ExaSearch(String apiKey, OkHttpClient client, HttpUrl url) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(url, "url");
        this.client = client;
        this.url = url;
        this.key = StringsKt.trim(apiKey).toString();
    }

    public /* synthetic */ ExaSearch(String str, OkHttpClient okHttpClient, HttpUrl httpUrl, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? NetProxy.client$default(NetProxy.Companion.getShared(), (OkHttpClient.Builder) null, 1, (Object) null) : okHttpClient, (i & 4) != 0 ? HttpUrl.Companion.get(URL) : httpUrl);
    }

    @Override // com.mibot.core.search.WebSearch
    public Object search(String query, int count, Continuation<? super WebSearchResult> continuation) {
        final int n = RangesKt.coerceIn(count, 1, 10);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "query", query);
        JsonElementBuildersKt.put(builder$iv, "numResults", Boxing.boxInt(n));
        JsonElementBuildersKt.putJsonObject(builder$iv, "contents", new Function1() { // from class: com.mibot.core.search.ExaSearch$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ExaSearch.search$lambda$1$lambda$0((JsonObjectBuilder) obj);
            }
        });
        JsonObject body = builder$iv.build();
        Request request = new Request.Builder().url(this.url).header("Authorization", "Bearer " + this.key).post(SearchHttp.INSTANCE.json(body)).build();
        return SearchHttp.call$default(SearchHttp.INSTANCE, this.client, request, null, new Function1() { // from class: com.mibot.core.search.ExaSearch$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ExaSearch.search$lambda$2(this.f$0, n, (JsonObject) obj);
            }
        }, continuation, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit search$lambda$1$lambda$0(JsonObjectBuilder $this$putJsonObject) {
        Intrinsics.checkNotNullParameter($this$putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put($this$putJsonObject, "highlights", true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$2(ExaSearch this$0, int $n, JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return this$0.parse(root, $n);
    }

    private final WebSearchResult parse(JsonObject root, int count) {
        Iterable $this$mapNotNull$iv;
        List highlights;
        WebSearchHit webSearchHitHit;
        String contentOrNull;
        Object obj = root.get("results");
        JsonArray results = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (results == null) {
            return new WebSearchResult.Failure("invalid_response", "The Exa response has no results array.", null, 4, null);
        }
        Iterable $this$mapNotNull$iv2 = (Iterable) results;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv2;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            JsonObject jsonObject = (JsonElement) element$iv$iv$iv;
            JsonObject o = jsonObject instanceof JsonObject ? jsonObject : null;
            if (o == null) {
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                webSearchHitHit = null;
            } else {
                Object obj2 = o.get("highlights");
                JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                if (jsonArray != null) {
                    Iterable $this$mapNotNull$iv3 = (Iterable) jsonArray;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv$iv2 : $this$mapNotNull$iv3) {
                        Iterable $this$mapNotNull$iv4 = $this$mapNotNull$iv3;
                        JsonPrimitive jsonPrimitive = (JsonElement) element$iv$iv$iv2;
                        Iterable $this$mapNotNull$iv5 = $this$mapNotNull$iv2;
                        JsonPrimitive jsonPrimitive2 = jsonPrimitive instanceof JsonPrimitive ? jsonPrimitive : null;
                        String string = (jsonPrimitive2 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) ? null : StringsKt.trim(contentOrNull).toString();
                        if (string != null) {
                            destination$iv$iv2.add(string);
                        }
                        $this$mapNotNull$iv3 = $this$mapNotNull$iv4;
                        $this$mapNotNull$iv2 = $this$mapNotNull$iv5;
                    }
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    Iterable $this$filter$iv = (List) destination$iv$iv2;
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        String p0 = (String) element$iv$iv;
                        if (p0.length() > 0) {
                            destination$iv$iv3.add(element$iv$iv);
                        }
                        $this$filter$iv = $this$filter$iv2;
                    }
                    highlights = (List) destination$iv$iv3;
                } else {
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    highlights = null;
                }
                if (highlights == null) {
                    highlights = CollectionsKt.emptyList();
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(highlights, " … ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                if (StringsKt.isBlank(strJoinToString$default)) {
                    String strText = SearchHttp.INSTANCE.text(o, "summary");
                    if (StringsKt.isBlank(strText)) {
                        strText = SearchHttp.INSTANCE.text(o, "text");
                    }
                    strJoinToString$default = strText;
                }
                String snippet = strJoinToString$default;
                webSearchHitHit = SearchHttp.INSTANCE.hit(SearchHttp.INSTANCE.text(o, "title"), SearchHttp.INSTANCE.text(o, "url"), snippet);
            }
            if (webSearchHitHit != null) {
                destination$iv$iv.add(webSearchHitHit);
            }
            results = results;
            $i$f$mapNotNull = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
            $this$mapNotNull$iv2 = $this$mapNotNull$iv;
        }
        return new WebSearchResult.Success(CollectionsKt.take((List) destination$iv$iv, count));
    }
}
