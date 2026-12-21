package com.openminis.app.provider.anthropic;

import android.content.Context;
import android.util.Log;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.provider.ModelsDevApi;
import com.openminis.app.provider.UserAgentOverrideKt;
import com.openminis.app.provider.openai.OpenAIModelsApi;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnthropicModelsApi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J`\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\u0013J6\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u001a\u001a\u00020\rH\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001c\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/provider/anthropic/AnthropicModelsApi;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "fetchModels", "", "Lcom/openminis/app/data/model/LLMModel;", "apiKey", "", "baseURL", "isOAuth", "", "context", "Landroid/content/Context;", "forceRefresh", "customUserAgent", "netTag", "(Ljava/lang/String;Ljava/lang/String;ZLandroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseAndCache", "body", "isCustomEndpoint", "cacheKey", "(Ljava/lang/String;ZLandroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildURL", "forceV1Discovery", "parentPath", "base", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnthropicModelsApi {
    public static final AnthropicModelsApi INSTANCE = new AnthropicModelsApi();
    private static final OkHttpClient client = new OkHttpClient();
    public static final int $stable = 8;

    private AnthropicModelsApi() {
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.anthropic.AnthropicModelsApi$fetchModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnthropicModelsApi.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/data/model/LLMModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.anthropic.AnthropicModelsApi$fetchModels$2", f = "AnthropicModelsApi.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LLMModel>>, Object> {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $baseURL;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $customUserAgent;
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ boolean $isOAuth;
        final /* synthetic */ String $netTag;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, boolean z, Context context, boolean z2, String str3, String str4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$baseURL = str;
            this.$apiKey = str2;
            this.$isOAuth = z;
            this.$context = context;
            this.$forceRefresh = z2;
            this.$customUserAgent = str3;
            this.$netTag = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$baseURL, this.$apiKey, this.$isOAuth, this.$context, this.$forceRefresh, this.$customUserAgent, this.$netTag, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<LLMModel>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws NoSuchAlgorithmException {
            String strString;
            String parent;
            List<LLMModel> listLoad;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Object $result2 = $result;
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    String str = this.$baseURL;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String cacheKey = str + "|" + this.$apiKey + "|" + this.$isOAuth;
                    if (this.$context != null && !this.$forceRefresh && (listLoad = AnthropicModelsCache.INSTANCE.load(this.$context, cacheKey)) != null) {
                        return listLoad;
                    }
                    boolean z = true;
                    boolean isCustomEndpoint = this.$baseURL != null;
                    List candidateBases = CollectionsKt.mutableListOf(new String[]{this.$baseURL});
                    if (this.$baseURL != null) {
                        String current = this.$baseURL;
                        for (int i = 0; i < 3 && (parent = AnthropicModelsApi.INSTANCE.parentPath(current)) != null && !Intrinsics.areEqual(parent, current); i++) {
                            candidateBases.add(parent);
                            current = parent;
                        }
                    }
                    Iterator it = candidateBases.iterator();
                    int lastFailureCode = -1;
                    int lastFailureCode2 = 0;
                    while (it.hasNext()) {
                        int idx = lastFailureCode2;
                        lastFailureCode2++;
                        String candidate = (String) it.next();
                        AnthropicModelsApi anthropicModelsApi = AnthropicModelsApi.INSTANCE;
                        if (idx <= 0) {
                            z = false;
                        }
                        String url = anthropicModelsApi.buildURL(candidate, z);
                        $result2 = $result2;
                        $this$withContext = $this$withContext;
                        Request.Builder requestBuilder = UserAgentOverrideKt.applyUserAgentOverride$default(new Request.Builder().url(url).header("anthropic-version", "2023-06-01"), this.$customUserAgent, (String) null, 2, (Object) null);
                        if (this.$isOAuth) {
                            str2 = str2;
                            requestBuilder.header("Authorization", "Bearer " + this.$apiKey);
                            requestBuilder.header("anthropic-beta", "oauth-2025-04-20");
                        } else {
                            str2 = str2;
                            if (candidate != null) {
                                requestBuilder.header("Authorization", "Bearer " + this.$apiKey);
                            } else {
                                requestBuilder.header("x-api-key", this.$apiKey);
                            }
                        }
                        Request request = requestBuilder.build();
                        it = it;
                        Log.d("AnthropicModels", "Fetching models (level=" + idx + "): " + request.url() + " isOAuth=" + this.$isOAuth + " headers=" + request.headers());
                        try {
                            Response response = NetworkHttp.INSTANCE.client(this.$netTag, AnthropicModelsApi.client).newCall(request).execute();
                            ResponseBody responseBodyBody = response.body();
                            if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                                Log.w("AnthropicModels", "Empty response body (level=" + idx + ")");
                                strString = str2;
                            }
                            String body = strString;
                            if (!response.isSuccessful()) {
                                Log.e("AnthropicModels", "Fetch failed (level=" + idx + "): " + response.code() + " " + StringsKt.take(body, 200));
                                if (this.$context != null && (response.code() == 401 || response.code() == 403)) {
                                    AnthropicModelsCache.INSTANCE.invalidate(this.$context, cacheKey);
                                }
                                lastFailureCode = response.code();
                                z = true;
                            } else {
                                if (idx > 0) {
                                    Log.i("AnthropicModels", "Parent-path fallback succeeded at level=" + idx + " base=" + candidate);
                                }
                                Log.d("AnthropicModels", "Response " + response.code() + ", body length: " + body.length());
                                AnthropicModelsApi anthropicModelsApi2 = AnthropicModelsApi.INSTANCE;
                                boolean isCustomEndpoint2 = isCustomEndpoint;
                                this.label = 1;
                                Object $result3 = anthropicModelsApi2.parseAndCache(body, isCustomEndpoint2, this.$context, cacheKey, (Continuation) this);
                                if ($result3 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return $result3;
                            }
                        } catch (Exception e) {
                            Log.e("AnthropicModels", "Fetch error (level=" + idx + "): " + e.getMessage());
                            z = true;
                        }
                    }
                    Log.e("AnthropicModels", "All " + candidateBases.size() + " fallback levels failed; lastCode=" + lastFailureCode);
                    return isCustomEndpoint ? CollectionsKt.emptyList() : LLMModel.Companion.getAllAnthropic();
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object fetchModels(String apiKey, String baseURL, boolean isOAuth, Context context, boolean forceRefresh, String customUserAgent, String netTag, Continuation<? super List<LLMModel>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(baseURL, apiKey, isOAuth, context, forceRefresh, customUserAgent, netTag, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object parseAndCache(String body, boolean isCustomEndpoint, Context context, String cacheKey, Continuation<? super List<LLMModel>> continuation) throws NoSuchAlgorithmException {
        List fallback = isCustomEndpoint ? CollectionsKt.emptyList() : LLMModel.Companion.getAllAnthropic();
        try {
            JSONObject json = new JSONObject(body);
            JSONArray data = json.optJSONArray("data");
            if (data == null) {
                return fallback;
            }
            List parsed = new ArrayList();
            int i = 0;
            int length = data.length();
            while (i < length) {
                JSONObject obj = data.getJSONObject(i);
                String id = obj.getString("id");
                String strOptString = obj.optString("display_name", "");
                if (StringsKt.isBlank(strOptString)) {
                    LLMModel.Companion companion = LLMModel.Companion;
                    Intrinsics.checkNotNull(id);
                    strOptString = companion.modelDisplayName(id);
                }
                String displayName = strOptString;
                AnthropicProvider.Companion companion2 = AnthropicProvider.INSTANCE;
                Intrinsics.checkNotNull(id);
                Boolean reasoning = companion2.supportsThinking(id) ? Boxing.boxBoolean(true) : null;
                OpenAIModelsApi openAIModelsApi = OpenAIModelsApi.INSTANCE;
                Intrinsics.checkNotNull(obj);
                Pair pairReportedLimits$app_githubDebug = openAIModelsApi.reportedLimits$app_githubDebug(obj);
                Integer reportedContext = (Integer) pairReportedLimits$app_githubDebug.component1();
                Integer reportedOutput = (Integer) pairReportedLimits$app_githubDebug.component2();
                Intrinsics.checkNotNull(displayName);
                parsed.add(new LLMModel(id, displayName, "Anthropic", reportedContext, reportedOutput, (reportedContext == null && reportedOutput == null) ? null : Boxing.boxBoolean(true), reasoning, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16256, (DefaultConstructorMarker) null));
                i++;
                json = json;
            }
            int size = parsed.size();
            List $this$map$iv = parsed;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                LLMModel it = (LLMModel) item$iv$iv;
                destination$iv$iv.add(it.getId());
            }
            Log.i("AnthropicModels", "Parsed " + size + " models: " + CollectionsKt.joinToString$default((List) destination$iv$iv, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
            if (parsed.isEmpty()) {
                return fallback;
            }
            List<LLMModel> listEnrichModels = ModelsDevApi.INSTANCE.enrichModels(parsed);
            if (context != null) {
                AnthropicModelsCache.INSTANCE.save(context, cacheKey, listEnrichModels);
            }
            return listEnrichModels;
        } catch (Exception e) {
            return fallback;
        }
    }

    static /* synthetic */ String buildURL$default(AnthropicModelsApi anthropicModelsApi, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return anthropicModelsApi.buildURL(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildURL(String baseURL, boolean forceV1Discovery) {
        if (baseURL == null) {
            return "https://api.anthropic.com/v1/models?limit=512";
        }
        String base = StringsKt.trimEnd(baseURL, new char[]{'/'});
        String endpoint = (!StringsKt.endsWith$default(base, "/v1", false, 2, (Object) null) && forceV1Discovery) ? base + "/v1/models" : base + "/models";
        return endpoint + "?limit=512";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String parentPath(String base) {
        HttpUrl httpUrl = HttpUrl.Companion.parse(base);
        if (httpUrl == null) {
            return null;
        }
        List segments = CollectionsKt.toMutableList(httpUrl.pathSegments());
        while (!segments.isEmpty()) {
            if (!(((CharSequence) CollectionsKt.last(segments)).length() == 0)) {
                break;
            }
            segments.remove(segments.size() - 1);
        }
        if (segments.isEmpty()) {
            return null;
        }
        segments.remove(segments.size() - 1);
        HttpUrl.Builder builder = httpUrl.newBuilder();
        int size = httpUrl.pathSegments().size() - 1;
        if (size >= 0) {
            do {
                int i = size;
                size--;
                builder.removePathSegment(i);
            } while (size >= 0);
        }
        for (Object obj : segments) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String seg = (String) obj;
            builder.addPathSegment(seg);
        }
        return StringsKt.trimEnd(builder.build().toString(), new char[]{'/'});
    }
}
