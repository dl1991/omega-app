package com.openminis.app.provider.antigravity;

import android.content.Context;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.provider.ModelsDevApi;
import com.openminis.app.provider.ProviderModelsCache;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AntigravityModelsApi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/provider/antigravity/AntigravityModelsApi;", "", "<init>", "()V", "USER_AGENT", "", "client", "Lokhttp3/OkHttpClient;", "cache", "Lcom/openminis/app/provider/ProviderModelsCache;", "fetchModels", "", "Lcom/openminis/app/data/model/LLMModel;", "accessToken", "baseURL", "context", "Landroid/content/Context;", "forceRefresh", "", "netTag", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseModels", "json", "Lorg/json/JSONObject;", "app_githubDebug"}, k = VoiceCorrectionDb.SCHEMA_VERSION, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class AntigravityModelsApi {
    private static final String USER_AGENT = "antigravity/1.107.0 android/aarch64";
    public static final AntigravityModelsApi INSTANCE = new AntigravityModelsApi();
    private static final OkHttpClient client = new OkHttpClient();
    private static final ProviderModelsCache cache = new ProviderModelsCache("antigravity", 0, 2, (DefaultConstructorMarker) null);
    public static final int $stable = 8;

    private AntigravityModelsApi() {
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.antigravity.AntigravityModelsApi$fetchModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: AntigravityModelsApi.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/data/model/LLMModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.antigravity.AntigravityModelsApi$fetchModels$2", f = "AntigravityModelsApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LLMModel>>, Object> {
        final /* synthetic */ String $accessToken;
        final /* synthetic */ String $baseURL;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ String $netTag;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Context context, boolean z, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$baseURL = str;
            this.$accessToken = str2;
            this.$context = context;
            this.$forceRefresh = z;
            this.$netTag = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$baseURL, this.$accessToken, this.$context, this.$forceRefresh, this.$netTag, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<LLMModel>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            String body;
            List it;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String cacheKey = this.$baseURL + "|" + this.$accessToken;
                    if (this.$context != null && !this.$forceRefresh && (it = AntigravityModelsApi.cache.load(this.$context, cacheKey)) != null) {
                        return it;
                    }
                    Request request = new Request.Builder().url(StringsKt.trimEnd(this.$baseURL, new char[]{'/'}) + "/v1internal:fetchAvailableModels").post(RequestBody.Companion.create("{}", MediaType.Companion.get("application/json"))).header("Authorization", "Bearer " + this.$accessToken).header("User-Agent", AntigravityModelsApi.USER_AGENT).header("X-Client-Name", "antigravity").header("X-Client-Version", "1.107.0").header("Accept", "application/json").build();
                    try {
                        Response response = NetworkHttp.INSTANCE.client(this.$netTag, AntigravityModelsApi.client).newCall(request).execute();
                        ResponseBody responseBodyBody = response.body();
                        if (responseBodyBody == null || (body = responseBodyBody.string()) == null) {
                            response.close();
                            return CollectionsKt.emptyList();
                        }
                        if (!response.isSuccessful()) {
                            if (this.$context != null && (response.code() == 401 || response.code() == 403)) {
                                AntigravityModelsApi.cache.invalidate(this.$context, cacheKey);
                            }
                            response.close();
                            return CollectionsKt.emptyList();
                        }
                        response.close();
                        try {
                            List models = AntigravityModelsApi.INSTANCE.parseModels(new JSONObject(body));
                            if (models.isEmpty()) {
                                return CollectionsKt.emptyList();
                            }
                            List models2 = ModelsDevApi.INSTANCE.enrichModels(models);
                            if (this.$context != null) {
                                AntigravityModelsApi.cache.save(this.$context, cacheKey, models2);
                            }
                            return models2;
                        } catch (Exception e) {
                            return CollectionsKt.emptyList();
                        }
                    } catch (Exception e2) {
                        return CollectionsKt.emptyList();
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object fetchModels(String accessToken, String baseURL, Context context, boolean forceRefresh, String netTag, Continuation<? super List<LLMModel>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(baseURL, accessToken, context, forceRefresh, netTag, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<LLMModel> parseModels(JSONObject json) {
        String strOptString;
        Object modelsField = json.opt("models");
        if (modelsField == null) {
            return CollectionsKt.emptyList();
        }
        List out = new ArrayList();
        if (modelsField instanceof JSONObject) {
            Iterator<String> itKeys = ((JSONObject) modelsField).keys();
            while (itKeys.hasNext()) {
                String id = itKeys.next();
                JSONObject meta = ((JSONObject) modelsField).optJSONObject(id);
                String displayName = (meta == null || (strOptString = meta.optString("displayName", id)) == null) ? id : strOptString;
                Intrinsics.checkNotNull(id);
                Intrinsics.checkNotNull(displayName);
                out.add(new LLMModel(id, displayName, "Antigravity", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16376, (DefaultConstructorMarker) null));
            }
        } else if (modelsField instanceof JSONArray) {
            int length = ((JSONArray) modelsField).length();
            for (int i = 0; i < length; i++) {
                JSONObject obj = ((JSONArray) modelsField).optJSONObject(i);
                if (obj != null) {
                    String strOptString2 = obj.optString("name");
                    if (strOptString2.length() == 0) {
                        strOptString2 = obj.optString("id");
                    }
                    String id2 = strOptString2;
                    Intrinsics.checkNotNull(id2);
                    if (!(id2.length() == 0)) {
                        String displayName2 = obj.optString("displayName", id2);
                        Intrinsics.checkNotNull(displayName2);
                        out.add(new LLMModel(id2, displayName2, "Antigravity", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16376, (DefaultConstructorMarker) null));
                    }
                }
            }
        }
        return out;
    }
}
