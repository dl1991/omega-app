package com.mibot.core.search;

import com.mibot.core.net.NetProxy;
import com.mibot.core.visual.FrameTuning;
import io.opentelemetry.proto.collector.trace.v1.ExportTracePartialSuccess;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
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
import okhttp3.Response;

/* JADX INFO: compiled from: JinaSearch.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/search/JinaSearch;", "Lcom/mibot/core/search/WebSearch;", "apiKey", "", "client", "Lokhttp3/OkHttpClient;", "url", "Lokhttp3/HttpUrl;", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/HttpUrl;)V", "key", "search", "Lcom/mibot/core/search/WebSearchResult;", "query", "count", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "noResults", "response", "Lokhttp3/Response;", "parse", "root", "Lkotlinx/serialization/json/JsonObject;", "Companion", "core"}, k = 1, mv = {ExportTracePartialSuccess.ERROR_MESSAGE_FIELD_NUMBER, 1, 0}, xi = FrameTuning.GRID_ROWS)
public final class JinaSearch implements WebSearch {
    private static final long MAX_ERROR_BODY = 16384;
    private static final int NO_RESULTS_STATUS = 42206;
    public static final String URL = "https://s.jina.ai/";
    private final OkHttpClient client;
    private final String key;
    private final HttpUrl url;

    public JinaSearch(String apiKey, OkHttpClient client, HttpUrl url) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(url, "url");
        this.client = client;
        this.url = url;
        this.key = StringsKt.trim(apiKey).toString();
    }

    public /* synthetic */ JinaSearch(String str, OkHttpClient okHttpClient, HttpUrl httpUrl, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? NetProxy.client$default(NetProxy.Companion.getShared(), (OkHttpClient.Builder) null, 1, (Object) null) : okHttpClient, (i & 4) != 0 ? HttpUrl.Companion.get(URL) : httpUrl);
    }

    @Override // com.mibot.core.search.WebSearch
    public Object search(String query, int count, Continuation<? super WebSearchResult> continuation) {
        final int n = RangesKt.coerceIn(count, 1, 10);
        Request.Builder builderHeader = new Request.Builder().url(this.url).header("Authorization", "Bearer " + this.key).header("X-Respond-With", "no-content");
        SearchHttp searchHttp = SearchHttp.INSTANCE;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "q", query);
        JsonElementBuildersKt.put(builder$iv, "num", Boxing.boxInt(n));
        Unit unit = Unit.INSTANCE;
        Request request = builderHeader.post(searchHttp.json(builder$iv.build())).build();
        return SearchHttp.INSTANCE.call(this.client, request, new AnonymousClass2(this), new Function1() { // from class: com.mibot.core.search.JinaSearch$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return JinaSearch.search$lambda$1(this.f$0, n, (JsonObject) obj);
            }
        }, continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.search.JinaSearch$search$2, reason: invalid class name */
    /* JADX INFO: compiled from: JinaSearch.kt */
    @Metadata(k = 3, mv = {ExportTracePartialSuccess.ERROR_MESSAGE_FIELD_NUMBER, 1, 0}, xi = FrameTuning.GRID_ROWS)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Response, WebSearchResult> {
        AnonymousClass2(Object obj) {
            super(1, obj, JinaSearch.class, "noResults", "noResults(Lokhttp3/Response;)Lcom/mibot/core/search/WebSearchResult;", 0);
        }

        public final WebSearchResult invoke(Response p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((JinaSearch) this.receiver).noResults(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult search$lambda$1(JinaSearch this$0, int $n, JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return this$0.parse(root, $n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebSearchResult noResults(Response response) {
        Object obj;
        if (response.code() != 422) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            JinaSearch jinaSearch = this;
            JsonObject toJsonElement = Json.Default.parseToJsonElement(response.peekBody(MAX_ERROR_BODY).string());
            obj = Result.constructor-impl(toJsonElement instanceof JsonObject ? toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JsonObject body = (JsonObject) obj;
        if (body == null) {
            return null;
        }
        Object obj2 = body.get("status");
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        Integer status = jsonPrimitive != null ? JsonElementKt.getIntOrNull(jsonPrimitive) : null;
        Object obj3 = body.get("message");
        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        String message = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        if (message == null) {
            message = "";
        }
        if ((status != null && status.intValue() == NO_RESULTS_STATUS) || StringsKt.startsWith(message, "No search results", true)) {
            return new WebSearchResult.Success(CollectionsKt.emptyList());
        }
        return null;
    }

    private final WebSearchResult parse(JsonObject root, int count) {
        WebSearchHit webSearchHitHit;
        Object obj = root.get("data");
        JsonArray data = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (data == null) {
            return new WebSearchResult.Failure("invalid_response", "The Jina search response has no data array.", null, 4, null);
        }
        Iterable $this$mapNotNull$iv = (Iterable) data;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            JsonObject jsonObject = (JsonElement) element$iv$iv$iv;
            JsonObject o = jsonObject instanceof JsonObject ? jsonObject : null;
            if (o == null) {
                webSearchHitHit = null;
            } else {
                SearchHttp searchHttp = SearchHttp.INSTANCE;
                String strText = SearchHttp.INSTANCE.text(o, "title");
                String strText2 = SearchHttp.INSTANCE.text(o, "url");
                String strText3 = SearchHttp.INSTANCE.text(o, "description");
                if (StringsKt.isBlank(strText3)) {
                    strText3 = SearchHttp.INSTANCE.text(o, "content");
                }
                webSearchHitHit = searchHttp.hit(strText, strText2, strText3);
            }
            if (webSearchHitHit != null) {
                destination$iv$iv.add(webSearchHitHit);
            }
            data = data;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
        }
        return new WebSearchResult.Success(CollectionsKt.take((List) destination$iv$iv, count));
    }
}
