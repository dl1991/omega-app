package com.openminis.app.provider.gemini;

import android.content.Context;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.provider.ModelsDevApi;
import com.openminis.app.provider.ProviderModelsCache;
import com.openminis.app.provider.UserAgentOverrideKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeminiModelsApi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/provider/gemini/GeminiModelsApi;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "cache", "Lcom/openminis/app/provider/ProviderModelsCache;", "fetchModels", "", "Lcom/openminis/app/data/model/LLMModel;", "apiKey", "", "isOAuth", "", "cloudCodeFallback", "context", "Landroid/content/Context;", "forceRefresh", "netTag", "(Ljava/lang/String;ZZLandroid/content/Context;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeminiModelsApi {
    public static final GeminiModelsApi INSTANCE = new GeminiModelsApi();
    private static final OkHttpClient client = new OkHttpClient();
    private static final ProviderModelsCache cache = new ProviderModelsCache("gemini", 0, 2, (DefaultConstructorMarker) null);
    public static final int $stable = 8;

    private GeminiModelsApi() {
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.gemini.GeminiModelsApi$fetchModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiModelsApi.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/data/model/LLMModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.gemini.GeminiModelsApi$fetchModels$2", f = "GeminiModelsApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LLMModel>>, Object> {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ boolean $cloudCodeFallback;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ boolean $isOAuth;
        final /* synthetic */ String $netTag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, boolean z2, String str, Context context, boolean z3, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$cloudCodeFallback = z;
            this.$isOAuth = z2;
            this.$apiKey = str;
            this.$context = context;
            this.$forceRefresh = z3;
            this.$netTag = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$cloudCodeFallback, this.$isOAuth, this.$apiKey, this.$context, this.$forceRefresh, this.$netTag, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<LLMModel>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            String body;
            String str;
            Object $result;
            JSONArray arr;
            JSONArray arr2;
            char c;
            boolean z;
            List it;
            String str2 = "getString(...)";
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Object $result2 = obj;
                    if (this.$cloudCodeFallback) {
                        return LLMModel.Companion.getAllGemini();
                    }
                    String cacheKey = (this.$isOAuth ? "oauth|" : "key|") + this.$apiKey;
                    if (this.$context != null && !this.$forceRefresh && (it = GeminiModelsApi.cache.load(this.$context, cacheKey)) != null) {
                        return it;
                    }
                    Request.Builder builder = new Request.Builder();
                    if (this.$isOAuth) {
                        builder.url("https://generativelanguage.googleapis.com/v1beta/models");
                        builder.header("Authorization", "Bearer " + this.$apiKey);
                    } else {
                        builder.url("https://generativelanguage.googleapis.com/v1beta/models?key=" + this.$apiKey);
                    }
                    JSONArray jSONArray = null;
                    char c2 = 2;
                    UserAgentOverrideKt.applyUserAgentOverride$default(builder, (String) null, (String) null, 2, (Object) null);
                    Response response = NetworkHttp.INSTANCE.client(this.$netTag, GeminiModelsApi.client).newCall(builder.build()).execute();
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody == null || (body = responseBodyBody.string()) == null) {
                        return LLMModel.Companion.getAllGemini();
                    }
                    if (!response.isSuccessful()) {
                        if (this.$isOAuth && response.code() == 403) {
                            return LLMModel.Companion.getAllGemini();
                        }
                        if (this.$context != null && (response.code() == 401 || response.code() == 403)) {
                            GeminiModelsApi.cache.invalidate(this.$context, cacheKey);
                        }
                        return LLMModel.Companion.getAllGemini();
                    }
                    try {
                        JSONObject json = new JSONObject(body);
                        JSONArray jSONArrayOptJSONArray = json.optJSONArray("models");
                        try {
                            if (jSONArrayOptJSONArray == null) {
                                return LLMModel.Companion.getAllGemini();
                            }
                            JSONArray arr3 = jSONArrayOptJSONArray;
                            List result = new ArrayList();
                            int i = 0;
                            int length = arr3.length();
                            while (i < length) {
                                JSONObject obj2 = arr3.getJSONObject(i);
                                String string = obj2.getString("name");
                                Intrinsics.checkNotNullExpressionValue(string, str2);
                                String name = StringsKt.removePrefix(string, "models/");
                                String strOptString = obj2.optString("displayName", "");
                                if (StringsKt.isBlank(strOptString)) {
                                    strOptString = LLMModel.Companion.modelDisplayName(name);
                                }
                                String displayName = strOptString;
                                JSONArray methods = obj2.optJSONArray("supportedGenerationMethods");
                                boolean z2 = false;
                                if (methods != null) {
                                    Iterable $this$any$iv = RangesKt.until(0, methods.length());
                                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                        str = str2;
                                        $result = $result2;
                                        arr = arr3;
                                        z = false;
                                        c = 2;
                                        arr2 = null;
                                    } else {
                                        Iterator it2 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                int element$iv = ((IntIterator) it2).nextInt();
                                                String string2 = methods.getString(element$iv);
                                                Intrinsics.checkNotNullExpressionValue(string2, str2);
                                                str = str2;
                                                $result = $result2;
                                                arr = arr3;
                                                Iterator it3 = it2;
                                                c = 2;
                                                arr2 = null;
                                                z = false;
                                                if (StringsKt.contains$default(string2, "generateContent", false, 2, (Object) null)) {
                                                    z2 = true;
                                                } else {
                                                    arr3 = arr;
                                                    z2 = false;
                                                    it2 = it3;
                                                    str2 = str;
                                                    $result2 = $result;
                                                }
                                            } else {
                                                str = str2;
                                                $result = $result2;
                                                arr = arr3;
                                                z = z2;
                                                c = 2;
                                                arr2 = null;
                                            }
                                        }
                                    }
                                    z2 = z2 ? true : z;
                                } else {
                                    str = str2;
                                    $result = $result2;
                                    arr = arr3;
                                    arr2 = jSONArray;
                                    c = c2;
                                }
                                boolean supportsGen = z2;
                                if (supportsGen) {
                                    try {
                                        Intrinsics.checkNotNull(displayName);
                                        result.add(new LLMModel(name, displayName, "Google", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16376, (DefaultConstructorMarker) null));
                                    } catch (Exception e) {
                                    }
                                }
                                i++;
                                c2 = c;
                                jSONArray = arr2;
                                str2 = str;
                                $result2 = $result;
                                arr3 = arr;
                            }
                            if (result.isEmpty()) {
                                return LLMModel.Companion.getAllGemini();
                            }
                            List models = ModelsDevApi.INSTANCE.enrichModels(result);
                            if (this.$context != null) {
                                GeminiModelsApi.cache.save(this.$context, cacheKey, models);
                            }
                            return models;
                        } catch (Exception e2) {
                        }
                    } catch (Exception e3) {
                    }
                    return LLMModel.Companion.getAllGemini();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object fetchModels(String apiKey, boolean isOAuth, boolean cloudCodeFallback, Context context, boolean forceRefresh, String netTag, Continuation<? super List<LLMModel>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(cloudCodeFallback, isOAuth, apiKey, context, forceRefresh, netTag, null), continuation);
    }
}
