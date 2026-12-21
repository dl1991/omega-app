package com.mibot.core.search;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.net.AwaitBodyKt;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: SearchHttp.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJJ\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100\u0016H\u0086@¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J\u0016\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\nJ \u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/mibot/core/search/SearchHttp;", "", "<init>", "()V", "MAX_RESPONSE_CHARS", "", "MAX_SNIPPET_CHARS", "JSON_TYPE", "Lokhttp3/MediaType;", "USER_AGENT", "", "json", "Lokhttp3/RequestBody;", ChatSearchUnits.BODY, "Lkotlinx/serialization/json/JsonObject;", NotificationCompat.CATEGORY_CALL, "Lcom/mibot/core/search/WebSearchResult;", "client", "Lokhttp3/OkHttpClient;", "request", "Lokhttp3/Request;", "special", "Lkotlin/Function1;", "Lokhttp3/Response;", "parse", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failure", "Lcom/mibot/core/search/WebSearchResult$Failure;", "response", "text", "o", HintConstants.AUTOFILL_HINT_NAME, "hit", "Lcom/mibot/core/search/WebSearchHit;", ChatSearchUnits.TITLE, ImagesContract.URL, "snippet", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchHttp {
    public static final SearchHttp INSTANCE = new SearchHttp();
    private static final MediaType JSON_TYPE = MediaType.INSTANCE.get("application/json");
    private static final int MAX_RESPONSE_CHARS = 1000000;
    private static final int MAX_SNIPPET_CHARS = 600;
    private static final String USER_AGENT = "Mika (+https://github.com/wangzan101/Mika)";

    /* JADX INFO: renamed from: com.mibot.core.search.SearchHttp$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: SearchHttp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.search.SearchHttp", f = "SearchHttp.kt", i = {}, l = {37}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SearchHttp.this.call(null, null, null, null, this);
        }
    }

    private SearchHttp() {
    }

    public final RequestBody json(JsonObject body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return RequestBody.INSTANCE.create(body.toString(), JSON_TYPE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object call$default(SearchHttp searchHttp, OkHttpClient okHttpClient, Request request, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        Function1 function3;
        if ((i & 4) == 0) {
            function3 = function1;
        } else {
            function3 = new Function1() { // from class: com.mibot.core.search.SearchHttp.call.2
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(Response it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            };
        }
        return searchHttp.call(okHttpClient, request, function3, function2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object call(OkHttpClient client, Request request, final Function1<? super Response, ? extends WebSearchResult> function1, final Function1<? super JsonObject, ? extends WebSearchResult> function2, Continuation<? super WebSearchResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objAwaitBody$default;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Request r = request.newBuilder().header(HttpHeaders.ACCEPT, "application/json").header(HttpHeaders.USER_AGENT, USER_AGENT).build();
                    Call callNewCall = client.newCall(r);
                    Function1 function3 = new Function1() { // from class: com.mibot.core.search.SearchHttp$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SearchHttp.call$lambda$2(function1, function2, (Response) obj);
                        }
                    };
                    anonymousClass1.label = 1;
                    objAwaitBody$default = AwaitBodyKt.awaitBody$default(callNewCall, null, function3, anonymousClass1, 1, null);
                    if (objAwaitBody$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objAwaitBody$default = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (WebSearchResult) objAwaitBody$default;
        } catch (IOException e) {
            return new WebSearchResult.Failure("offline", "The search service could not be reached; check the network and proxy.", null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchResult call$lambda$2(Function1 $special, Function1 $parse, Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        WebSearchResult it = (WebSearchResult) $special.invoke(response);
        if (it != null) {
            return it;
        }
        WebSearchResult.Failure it2 = INSTANCE.failure(response);
        if (it2 != null) {
            return it2;
        }
        ResponseBody responseBodyBody = response.body();
        JsonObject root = null;
        String body = responseBodyBody != null ? responseBodyBody.string() : null;
        if (body == null) {
            body = "";
        }
        if (body.length() > 1000000) {
            return new WebSearchResult.Failure("invalid_response", "The search service response is too large.", null, 4, null);
        }
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(body);
            if (toJsonElement instanceof JsonObject) {
                root = (JsonObject) toJsonElement;
            }
        } catch (IllegalArgumentException e) {
        }
        if (root == null) {
            return new WebSearchResult.Failure("invalid_response", "The search service did not return a JSON object.", null, 4, null);
        }
        return (WebSearchResult) $parse.invoke(root);
    }

    private final WebSearchResult.Failure failure(Response response) {
        Long longOrNull;
        int iCode = response.code();
        boolean z = false;
        if (200 <= iCode && iCode < 300) {
            z = true;
        }
        Long lValueOf = null;
        if (z) {
            return null;
        }
        if (iCode == 401 || iCode == 403) {
            return new WebSearchResult.Failure("authentication_failed", "The search service rejected the configured API key.", null, 4, null);
        }
        if (iCode == 402) {
            return new WebSearchResult.Failure("quota_exhausted", "The search service reports that its quota or credits are exhausted.", null, 4, null);
        }
        if (iCode != 429) {
            return new WebSearchResult.Failure("service_unavailable", "The search service returned HTTP " + response.code() + ".", null, 4, null);
        }
        String strHeader$default = Response.header$default(response, HttpHeaders.RETRY_AFTER, null, 2, null);
        if (strHeader$default != null && (longOrNull = StringsKt.toLongOrNull(strHeader$default)) != null) {
            lValueOf = Long.valueOf(RangesKt.coerceAtLeast(longOrNull.longValue(), 0L));
        }
        return new WebSearchResult.Failure("rate_limited", "The search service is rate limiting requests; retry later or use the browser.", lValueOf);
    }

    public final String text(JsonObject o, String name) {
        String contentOrNull;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(name, "name");
        Object obj = o.get((Object) name);
        String string = null;
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            string = StringsKt.trim((CharSequence) contentOrNull).toString();
        }
        return string == null ? "" : string;
    }

    public final WebSearchHit hit(String title, String url, String snippet) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(snippet, "snippet");
        if (StringsKt.isBlank(url)) {
            return null;
        }
        String it = StringsKt.trim((CharSequence) snippet).toString();
        if (it.length() > 600) {
            it = StringsKt.take(it, 600) + ToolTextTail.ELLIPSIS;
        }
        return new WebSearchHit(title, url, it);
    }
}
