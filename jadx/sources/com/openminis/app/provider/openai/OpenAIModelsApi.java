package com.openminis.app.provider.openai;

import android.content.Context;
import com.omegabot.core.OmegaControl;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMModelKt;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.provider.ModelsDevApi;
import com.openminis.app.provider.ProviderModelsCache;
import com.openminis.app.provider.UserAgentOverrideKt;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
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

/* JADX INFO: compiled from: OpenAIModelsApi.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJV\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0019JP\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0019J%\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0000¢\u0006\u0002\b!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010$J\u0017\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\u0005H\u0000¢\u0006\u0002\b(J\u0015\u0010)\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0000¢\u0006\u0002\b*J\u0012\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b*\u00020&H\u0002J\u0010\u0010,\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u0012\u0010-\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/openminis/app/provider/openai/OpenAIModelsApi;", "", "<init>", "()V", "TAG", "", "client", "Lokhttp3/OkHttpClient;", "cache", "Lcom/openminis/app/provider/ProviderModelsCache;", "fetchModelsOAuth", "", "Lcom/openminis/app/data/model/LLMModel;", "codexImageModels", "chatPrefixes", "excludeSuffixes", "fetchModels", "apiKey", "baseURL", "context", "Landroid/content/Context;", "forceRefresh", "", "customUserAgent", "netTag", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchModelsDetailed", "Lcom/openminis/app/provider/openai/OpenAIModelsApi$FetchResult;", "reportedLimits", "Lkotlin/Pair;", "", "obj", "Lorg/json/JSONObject;", "reportedLimits$app_githubDebug", "positiveInt", "raw", "(Ljava/lang/Object;)Ljava/lang/Integer;", "modelArray", "Lorg/json/JSONArray;", "body", "modelArray$app_githubDebug", "errorSnippet", "errorSnippet$app_githubDebug", "toStringList", "isOfficialOpenAI", "buildURL", "FetchResult", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class OpenAIModelsApi {
    private static final String TAG = "OpenAIModelsApi";
    public static final OpenAIModelsApi INSTANCE = new OpenAIModelsApi();
    private static final OkHttpClient client = new OkHttpClient();
    private static final ProviderModelsCache cache = new ProviderModelsCache("openai", 0, 2, (DefaultConstructorMarker) null);
    private static final List<String> chatPrefixes = CollectionsKt.listOf(new String[]{"gpt-", "o1", "o3", "o4-", "codex-", "chatgpt-"});
    private static final List<String> excludeSuffixes = CollectionsKt.listOf(new String[]{"-instruct", "-realtime", "-audio", "-transcribe", "-tts", "-embedding"});
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.provider.openai.OpenAIModelsApi$fetchModels$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAIModelsApi.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.openai.OpenAIModelsApi", f = "OpenAIModelsApi.kt", i = {}, l = {168}, m = "fetchModels", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenAIModelsApi.this.fetchModels(null, null, null, false, null, null, (Continuation) this);
        }
    }

    private OpenAIModelsApi() {
    }

    public final List<LLMModel> fetchModelsOAuth() {
        List it = CollectionsKt.listOf(new LLMModel[]{new LLMModel("gpt-6-sol", "GPT-6 Sol", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null), new LLMModel("gpt-6-luna", "GPT-6 Luna", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null), new LLMModel("gpt-6-astra", "GPT-6 Astra", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null), new LLMModel("gpt-6.1-sol", "GPT-6.1 Sol", "OpenAI", 272000, 128000, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16288, (DefaultConstructorMarker) null), new LLMModel("gpt-5.6-sol", "GPT-5.6 Sol", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null), new LLMModel("gpt-5.6-terra", "GPT-5.6 Terra", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null), new LLMModel("gpt-5.6-luna", "GPT-5.6 Luna", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null), new LLMModel("gpt-5.5", "GPT-5.5", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null), new LLMModel("gpt-5.4", "GPT-5.4", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null), new LLMModel("gpt-5.4-mini", "GPT-5.4 Mini", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, true, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16312, (DefaultConstructorMarker) null)});
        AppLogger.INSTANCE.info(TAG, "Codex OAuth model list (" + it.size() + " models): " + CollectionsKt.joinToString$default(it, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.provider.openai.OpenAIModelsApi$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return OpenAIModelsApi.fetchModelsOAuth$lambda$1$lambda$0((LLMModel) obj);
            }
        }, 31, (Object) null));
        return CollectionsKt.plus(ModelsDevApi.INSTANCE.enrichModels(it), codexImageModels());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence fetchModelsOAuth$lambda$1$lambda$0(LLMModel m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return m.getId();
    }

    public final List<LLMModel> codexImageModels() {
        return CollectionsKt.listOf(new LLMModel[]{new LLMModel("gpt-image-2", "GPT Image 2", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, CollectionsKt.listOf(new String[]{"text", "image"}), CollectionsKt.listOf("image"), (String) null, (List) null, 13304, (DefaultConstructorMarker) null), new LLMModel("gpt-image-2.5-sunburst", "GPT Image 2.5 Sunburst", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, CollectionsKt.listOf(new String[]{"text", "image"}), CollectionsKt.listOf("image"), (String) null, (List) null, 13304, (DefaultConstructorMarker) null), new LLMModel("gpt-image-2.5-flare", "GPT Image 2.5 Flare", "OpenAI", (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, CollectionsKt.listOf(new String[]{"text", "image"}), CollectionsKt.listOf("image"), (String) null, (List) null, 13304, (DefaultConstructorMarker) null)});
    }

    /* JADX INFO: compiled from: OpenAIModelsApi.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/provider/openai/OpenAIModelsApi$FetchResult;", "", "models", "", "Lcom/openminis/app/data/model/LLMModel;", "error", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getModels", "()Ljava/util/List;", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final /* data */ class FetchResult {
        public static final int $stable = 8;
        private final String error;
        private final List<LLMModel> models;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FetchResult copy$default(FetchResult fetchResult, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = fetchResult.models;
            }
            if ((i & 2) != 0) {
                str = fetchResult.error;
            }
            return fetchResult.copy(list, str);
        }

        public final List<LLMModel> component1() {
            return this.models;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final FetchResult copy(List<LLMModel> models, String error) {
            Intrinsics.checkNotNullParameter(models, "models");
            return new FetchResult(models, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FetchResult)) {
                return false;
            }
            FetchResult fetchResult = (FetchResult) other;
            return Intrinsics.areEqual(this.models, fetchResult.models) && Intrinsics.areEqual(this.error, fetchResult.error);
        }

        public int hashCode() {
            return (this.models.hashCode() * 31) + (this.error == null ? 0 : this.error.hashCode());
        }

        public String toString() {
            return "FetchResult(models=" + this.models + ", error=" + this.error + ")";
        }

        public FetchResult(List<LLMModel> list, String error) {
            Intrinsics.checkNotNullParameter(list, "models");
            this.models = list;
            this.error = error;
        }

        public final String getError() {
            return this.error;
        }

        public final List<LLMModel> getModels() {
            return this.models;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object fetchModels(String str, String str2, Context context, boolean forceRefresh, String customUserAgent, String netTag, Continuation<? super List<LLMModel>> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objFetchModelsDetailed;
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
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                boolean forceRefresh2 = forceRefresh;
                anonymousClass1.label = 1;
                objFetchModelsDetailed = fetchModelsDetailed(str, str2, context, forceRefresh2, customUserAgent, netTag, anonymousClass1);
                if (objFetchModelsDetailed == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                ResultKt.throwOnFailure($result);
                objFetchModelsDetailed = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((FetchResult) objFetchModelsDetailed).getModels();
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.openai.OpenAIModelsApi$fetchModelsDetailed$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAIModelsApi.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/provider/openai/OpenAIModelsApi$FetchResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.openai.OpenAIModelsApi$fetchModelsDetailed$2", f = "OpenAIModelsApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FetchResult>, Object> {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $baseURL;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $customUserAgent;
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ String $netTag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Context context, boolean z, String str3, String str4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$baseURL = str;
            this.$apiKey = str2;
            this.$context = context;
            this.$forceRefresh = z;
            this.$customUserAgent = str3;
            this.$netTag = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$baseURL, this.$apiKey, this.$context, this.$forceRefresh, this.$customUserAgent, this.$netTag, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FetchResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0231 A[Catch: Exception -> 0x0429, TRY_LEAVE, TryCatch #2 {Exception -> 0x0429, blocks: (B:57:0x016d, B:59:0x017b, B:77:0x01a8, B:78:0x01c3, B:94:0x020d, B:99:0x0227, B:100:0x022b, B:102:0x0231), top: B:214:0x016d }] */
        /* JADX WARN: Code duplicated, block: B:107:0x0252 A[LOOP:3: B:100:0x022b->B:107:0x0252, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:110:0x0262 A[Catch: Exception -> 0x0427, TryCatch #3 {Exception -> 0x0427, blocks: (B:184:0x03ed, B:110:0x0262, B:112:0x026d, B:124:0x02b5, B:131:0x02dd, B:135:0x02ed, B:137:0x02f5, B:138:0x02fd, B:140:0x0309, B:142:0x0311, B:144:0x0319, B:146:0x031f, B:148:0x0327, B:150:0x032f, B:152:0x0349, B:154:0x0351, B:156:0x0359, B:158:0x0361, B:160:0x0369, B:170:0x0387, B:181:0x03bc, B:183:0x03c5, B:179:0x03b3, B:134:0x02e9, B:115:0x027a, B:116:0x027e, B:118:0x0284, B:104:0x024a, B:185:0x03fb, B:187:0x0405, B:189:0x040c), top: B:216:0x03ed }] */
        /* JADX WARN: Code duplicated, block: B:115:0x027a A[Catch: Exception -> 0x0427, TryCatch #3 {Exception -> 0x0427, blocks: (B:184:0x03ed, B:110:0x0262, B:112:0x026d, B:124:0x02b5, B:131:0x02dd, B:135:0x02ed, B:137:0x02f5, B:138:0x02fd, B:140:0x0309, B:142:0x0311, B:144:0x0319, B:146:0x031f, B:148:0x0327, B:150:0x032f, B:152:0x0349, B:154:0x0351, B:156:0x0359, B:158:0x0361, B:160:0x0369, B:170:0x0387, B:181:0x03bc, B:183:0x03c5, B:179:0x03b3, B:134:0x02e9, B:115:0x027a, B:116:0x027e, B:118:0x0284, B:104:0x024a, B:185:0x03fb, B:187:0x0405, B:189:0x040c), top: B:216:0x03ed }] */
        /* JADX WARN: Code duplicated, block: B:118:0x0284 A[Catch: Exception -> 0x0427, TryCatch #3 {Exception -> 0x0427, blocks: (B:184:0x03ed, B:110:0x0262, B:112:0x026d, B:124:0x02b5, B:131:0x02dd, B:135:0x02ed, B:137:0x02f5, B:138:0x02fd, B:140:0x0309, B:142:0x0311, B:144:0x0319, B:146:0x031f, B:148:0x0327, B:150:0x032f, B:152:0x0349, B:154:0x0351, B:156:0x0359, B:158:0x0361, B:160:0x0369, B:170:0x0387, B:181:0x03bc, B:183:0x03c5, B:179:0x03b3, B:134:0x02e9, B:115:0x027a, B:116:0x027e, B:118:0x0284, B:104:0x024a, B:185:0x03fb, B:187:0x0405, B:189:0x040c), top: B:216:0x03ed }] */
        /* JADX WARN: Code duplicated, block: B:121:0x02a7 A[LOOP:2: B:116:0x027e->B:121:0x02a7, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:129:0x02d0  */
        /* JADX WARN: Code duplicated, block: B:130:0x02d7  */
        /* JADX WARN: Code duplicated, block: B:133:0x02e7  */
        /* JADX WARN: Code duplicated, block: B:134:0x02e9 A[Catch: Exception -> 0x0427, TryCatch #3 {Exception -> 0x0427, blocks: (B:184:0x03ed, B:110:0x0262, B:112:0x026d, B:124:0x02b5, B:131:0x02dd, B:135:0x02ed, B:137:0x02f5, B:138:0x02fd, B:140:0x0309, B:142:0x0311, B:144:0x0319, B:146:0x031f, B:148:0x0327, B:150:0x032f, B:152:0x0349, B:154:0x0351, B:156:0x0359, B:158:0x0361, B:160:0x0369, B:170:0x0387, B:181:0x03bc, B:183:0x03c5, B:179:0x03b3, B:134:0x02e9, B:115:0x027a, B:116:0x027e, B:118:0x0284, B:104:0x024a, B:185:0x03fb, B:187:0x0405, B:189:0x040c), top: B:216:0x03ed }] */
        /* JADX WARN: Code duplicated, block: B:137:0x02f5 A[Catch: Exception -> 0x0427, TryCatch #3 {Exception -> 0x0427, blocks: (B:184:0x03ed, B:110:0x0262, B:112:0x026d, B:124:0x02b5, B:131:0x02dd, B:135:0x02ed, B:137:0x02f5, B:138:0x02fd, B:140:0x0309, B:142:0x0311, B:144:0x0319, B:146:0x031f, B:148:0x0327, B:150:0x032f, B:152:0x0349, B:154:0x0351, B:156:0x0359, B:158:0x0361, B:160:0x0369, B:170:0x0387, B:181:0x03bc, B:183:0x03c5, B:179:0x03b3, B:134:0x02e9, B:115:0x027a, B:116:0x027e, B:118:0x0284, B:104:0x024a, B:185:0x03fb, B:187:0x0405, B:189:0x040c), top: B:216:0x03ed }] */
        /* JADX WARN: Code duplicated, block: B:143:0x0318  */
        /* JADX WARN: Code duplicated, block: B:149:0x032e  */
        /* JADX WARN: Code duplicated, block: B:172:0x03a3  */
        /* JADX WARN: Code duplicated, block: B:173:0x03a6  */
        /* JADX WARN: Code duplicated, block: B:176:0x03ac A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:179:0x03b3 A[Catch: Exception -> 0x0427, TryCatch #3 {Exception -> 0x0427, blocks: (B:184:0x03ed, B:110:0x0262, B:112:0x026d, B:124:0x02b5, B:131:0x02dd, B:135:0x02ed, B:137:0x02f5, B:138:0x02fd, B:140:0x0309, B:142:0x0311, B:144:0x0319, B:146:0x031f, B:148:0x0327, B:150:0x032f, B:152:0x0349, B:154:0x0351, B:156:0x0359, B:158:0x0361, B:160:0x0369, B:170:0x0387, B:181:0x03bc, B:183:0x03c5, B:179:0x03b3, B:134:0x02e9, B:115:0x027a, B:116:0x027e, B:118:0x0284, B:104:0x024a, B:185:0x03fb, B:187:0x0405, B:189:0x040c), top: B:216:0x03ed }] */
        /* JADX WARN: Code duplicated, block: B:181:0x03bc A[Catch: Exception -> 0x0427, TryCatch #3 {Exception -> 0x0427, blocks: (B:184:0x03ed, B:110:0x0262, B:112:0x026d, B:124:0x02b5, B:131:0x02dd, B:135:0x02ed, B:137:0x02f5, B:138:0x02fd, B:140:0x0309, B:142:0x0311, B:144:0x0319, B:146:0x031f, B:148:0x0327, B:150:0x032f, B:152:0x0349, B:154:0x0351, B:156:0x0359, B:158:0x0361, B:160:0x0369, B:170:0x0387, B:181:0x03bc, B:183:0x03c5, B:179:0x03b3, B:134:0x02e9, B:115:0x027a, B:116:0x027e, B:118:0x0284, B:104:0x024a, B:185:0x03fb, B:187:0x0405, B:189:0x040c), top: B:216:0x03ed }] */
        /* JADX WARN: Code duplicated, block: B:182:0x03c3  */
        /* JADX WARN: Code duplicated, block: B:201:0x0432  */
        /* JADX WARN: Code duplicated, block: B:224:0x02ae A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:225:0x02a5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:226:0x0259 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:227:0x0250 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:34:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:92:0x0200  */
        /* JADX WARN: Code duplicated, block: B:93:0x020b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:94:0x020d A[Catch: Exception -> 0x0429, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0429, blocks: (B:57:0x016d, B:59:0x017b, B:77:0x01a8, B:78:0x01c3, B:94:0x020d, B:99:0x0227, B:100:0x022b, B:102:0x0231), top: B:214:0x016d }] */
        /* JADX WARN: Code duplicated, block: B:99:0x0227 A[Catch: Exception -> 0x0429, TRY_ENTER, TryCatch #2 {Exception -> 0x0429, blocks: (B:57:0x016d, B:59:0x017b, B:77:0x01a8, B:78:0x01c3, B:94:0x020d, B:99:0x0227, B:100:0x022b, B:102:0x0231), top: B:214:0x016d }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v4 */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            String strString;
            String message;
            JSONObject obj2;
            String it;
            Object $result;
            JSONArray data;
            int i;
            String strOptString;
            String strModelDisplayName;
            JSONObject arch;
            List stringList;
            List stringList2;
            String idLower;
            char c;
            char c2;
            boolean z;
            boolean knownReasoning;
            Integer reportedContext;
            String str;
            boolean z2;
            Boolean boolBoxBoolean;
            Boolean boolBoxBoolean2;
            JSONArray jSONArrayOptJSONArray;
            JSONArray jSONArrayOptJSONArray2;
            Iterable $this$any$iv;
            int $i$f$any;
            Iterator it2;
            boolean z3;
            Object element$iv;
            int $i$f$any2;
            Iterable $this$any$iv2;
            int $i$f$any3;
            Iterator it3;
            boolean z4;
            String it4;
            Object element$iv2;
            int $i$f$any4;
            Iterator it5;
            String string;
            List it6;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Object $result2 = obj;
                    ?? r4 = 1;
                    char c3 = 0;
                    boolean isCustomBase = (this.$baseURL == null || OpenAIModelsApi.INSTANCE.isOfficialOpenAI(this.$baseURL)) ? false : true;
                    List fallback = isCustomBase ? CollectionsKt.emptyList() : LLMModel.Companion.getAllOpenAI();
                    String str2 = this.$baseURL;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String cacheKey = str2 + "|" + this.$apiKey;
                    if (this.$context != null && !this.$forceRefresh && (it6 = OpenAIModelsApi.cache.load(this.$context, cacheKey)) != null) {
                        return new FetchResult(it6, null);
                    }
                    String url = OpenAIModelsApi.INSTANCE.buildURL(this.$baseURL);
                    Request request = UserAgentOverrideKt.applyUserAgentOverride$default(new Request.Builder().url(url).header("Authorization", "Bearer " + this.$apiKey), this.$customUserAgent, (String) null, 2, (Object) null).build();
                    Response response = (Closeable) NetworkHttp.INSTANCE.client(this.$netTag, OpenAIModelsApi.client).newCall(request).execute();
                    try {
                        Response it7 = response;
                        Integer numBoxInt = Boxing.boxInt(it7.code());
                        ResponseBody responseBodyBody = it7.body();
                        if (responseBodyBody != null) {
                            try {
                                strString = responseBodyBody.string();
                                if (strString == null) {
                                    strString = "";
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(response, th);
                                    throw th3;
                                }
                            }
                        } else {
                            strString = "";
                        }
                        Pair pair = TuplesKt.to(numBoxInt, strString);
                        CloseableKt.closeFinally(response, (Throwable) null);
                        int code = ((Number) pair.component1()).intValue();
                        String body = (String) pair.component2();
                        if (!(200 <= code && code < 300)) {
                            if (this.$context != null && (code == 401 || code == 403)) {
                                OpenAIModelsApi.cache.invalidate(this.$context, cacheKey);
                            }
                            return invokeSuspend$fail(fallback, "HTTP " + code + ": " + OpenAIModelsApi.INSTANCE.errorSnippet$app_githubDebug(body));
                        }
                        JSONArray jSONArrayModelArray$app_githubDebug = OpenAIModelsApi.INSTANCE.modelArray$app_githubDebug(body);
                        if (jSONArrayModelArray$app_githubDebug == null) {
                            return invokeSuspend$fail(fallback, "the response is not a model list: " + OpenAIModelsApi.INSTANCE.errorSnippet$app_githubDebug(body));
                        }
                        JSONArray data2 = jSONArrayModelArray$app_githubDebug;
                        try {
                            List parsed = new ArrayList();
                            int i2 = 0;
                            int length = data2.length();
                            while (i2 < length) {
                                Object raw = data2.opt(i2);
                                if (raw instanceof JSONObject) {
                                    try {
                                        obj2 = (JSONObject) raw;
                                    } catch (Exception e) {
                                        e = e;
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = e.getClass().getSimpleName();
                                        }
                                        return invokeSuspend$fail(fallback, "could not read the model list: " + message);
                                    }
                                } else {
                                    obj2 = null;
                                }
                                if (obj2 == null) {
                                    obj2 = new JSONObject().put("id", (raw == null || (string = raw.toString()) == null) ? "" : string);
                                }
                                String[] strArr = new String[4];
                                strArr[c3] = "id";
                                strArr[r4] = "model";
                                strArr[2] = "model_id";
                                strArr[3] = "name";
                                Iterator it8 = CollectionsKt.listOf(strArr).iterator();
                                try {
                                    do {
                                        if (it8.hasNext()) {
                                            String k = (String) it8.next();
                                            String strOptString2 = obj2.optString(k, "");
                                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                            it = StringsKt.trim(strOptString2).toString();
                                            if (!(it.length() > 0)) {
                                                it = null;
                                            }
                                        } else {
                                            it = null;
                                        }
                                        if (it == null) {
                                            $result = $result2;
                                            data = data2;
                                            i = length;
                                            z2 = true;
                                            c = 0;
                                            c2 = 2;
                                        } else {
                                            if (isCustomBase) {
                                                $result = $result2;
                                                data = data2;
                                                i = length;
                                            } else {
                                                $this$any$iv = OpenAIModelsApi.chatPrefixes;
                                                $i$f$any = 0;
                                                if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                                    it2 = $this$any$iv.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            element$iv = it2.next();
                                                            $result = $result2;
                                                            data = data2;
                                                            $i$f$any2 = $i$f$any;
                                                            if (StringsKt.startsWith$default(it, (String) element$iv, false, 2, (Object) null)) {
                                                                z3 = true;
                                                            } else {
                                                                $i$f$any = $i$f$any2;
                                                                $result2 = $result;
                                                                data2 = data;
                                                            }
                                                        } else {
                                                            $result = $result2;
                                                            data = data2;
                                                            z3 = false;
                                                        }
                                                    }
                                                } else {
                                                    $result = $result2;
                                                    data = data2;
                                                    z3 = false;
                                                }
                                                if (z3) {
                                                    $this$any$iv2 = OpenAIModelsApi.excludeSuffixes;
                                                    $i$f$any3 = 0;
                                                    if (($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                                                        it3 = $this$any$iv2.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                Object element$iv3 = it3.next();
                                                                it4 = (String) element$iv3;
                                                                element$iv2 = it;
                                                                $i$f$any4 = $i$f$any3;
                                                                it5 = it3;
                                                                i = length;
                                                                if (StringsKt.contains$default((CharSequence) element$iv2, it4, false, 2, (Object) null)) {
                                                                    z4 = true;
                                                                } else {
                                                                    $i$f$any3 = $i$f$any4;
                                                                    it3 = it5;
                                                                    length = i;
                                                                }
                                                            } else {
                                                                i = length;
                                                                z4 = false;
                                                            }
                                                        }
                                                    } else {
                                                        i = length;
                                                        z4 = false;
                                                    }
                                                    if (z4 || StringsKt.contains$default(it, ":ft-", false, 2, (Object) null)) {
                                                        z2 = true;
                                                        c = 0;
                                                        c2 = 2;
                                                    }
                                                } else {
                                                    i = length;
                                                    z2 = true;
                                                    c = 0;
                                                    c2 = 2;
                                                }
                                            }
                                            if (Intrinsics.areEqual(obj2.optString("name", ""), it)) {
                                                strOptString = "";
                                            } else {
                                                strOptString = obj2.optString("name", "");
                                            }
                                            strModelDisplayName = strOptString;
                                            if (StringsKt.isBlank(strModelDisplayName)) {
                                                strModelDisplayName = LLMModel.Companion.modelDisplayName(it);
                                            }
                                            String displayName = strModelDisplayName;
                                            arch = obj2.optJSONObject("architecture");
                                            if (arch != null || (jSONArrayOptJSONArray2 = arch.optJSONArray("input_modalities")) == null) {
                                                stringList = null;
                                            } else {
                                                stringList = OpenAIModelsApi.INSTANCE.toStringList(jSONArrayOptJSONArray2);
                                            }
                                            List inputModalities = LLMModelKt.normalizeModalities(stringList);
                                            if (arch != null || (jSONArrayOptJSONArray = arch.optJSONArray("output_modalities")) == null) {
                                                stringList2 = null;
                                            } else {
                                                stringList2 = OpenAIModelsApi.INSTANCE.toStringList(jSONArrayOptJSONArray);
                                            }
                                            List outputModalities = LLMModelKt.normalizeModalities(stringList2);
                                            idLower = it.toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(idLower, "toLowerCase(...)");
                                            c = 0;
                                            if (!StringsKt.startsWith$default(idLower, "gpt-5", false, 2, (Object) null) || StringsKt.startsWith$default(idLower, "gpt-6", false, 2, (Object) null) || StringsKt.startsWith$default(idLower, "o1", false, 2, (Object) null) || StringsKt.startsWith$default(idLower, "o3", false, 2, (Object) null)) {
                                                c2 = 2;
                                            } else if (StringsKt.startsWith$default(idLower, "o4", false, 2, (Object) null)) {
                                                c = 0;
                                                c2 = 2;
                                            } else {
                                                c = 0;
                                                c2 = 2;
                                                if (!StringsKt.contains$default(idLower, "codex", false, 2, (Object) null)) {
                                                    z = false;
                                                }
                                                knownReasoning = z;
                                                OpenAIModelsApi openAIModelsApi = OpenAIModelsApi.INSTANCE;
                                                Intrinsics.checkNotNull(obj2);
                                                Pair<Integer, Integer> pairReportedLimits$app_githubDebug = openAIModelsApi.reportedLimits$app_githubDebug(obj2);
                                                reportedContext = (Integer) pairReportedLimits$app_githubDebug.component1();
                                                Integer reportedOutput = (Integer) pairReportedLimits$app_githubDebug.component2();
                                                Intrinsics.checkNotNull(displayName);
                                                if (isCustomBase) {
                                                    str = "Custom";
                                                } else {
                                                    str = "OpenAI";
                                                }
                                                String str3 = str;
                                                if (reportedContext == null || reportedOutput != null) {
                                                    z2 = true;
                                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                                } else {
                                                    z2 = true;
                                                    boolBoxBoolean = null;
                                                }
                                                if (knownReasoning) {
                                                    boolBoxBoolean2 = Boxing.boxBoolean(z2);
                                                } else {
                                                    boolBoxBoolean2 = null;
                                                }
                                                parsed.add(new LLMModel(it, displayName, str3, reportedContext, reportedOutput, boolBoxBoolean, boolBoxBoolean2, (String) null, (List) null, (Boolean) null, inputModalities, outputModalities, (String) null, (List) null, 13184, (DefaultConstructorMarker) null));
                                            }
                                            z = true;
                                            knownReasoning = z;
                                            OpenAIModelsApi openAIModelsApi2 = OpenAIModelsApi.INSTANCE;
                                            Intrinsics.checkNotNull(obj2);
                                            Pair<Integer, Integer> pairReportedLimits$app_githubDebug2 = openAIModelsApi2.reportedLimits$app_githubDebug(obj2);
                                            reportedContext = (Integer) pairReportedLimits$app_githubDebug2.component1();
                                            Integer reportedOutput2 = (Integer) pairReportedLimits$app_githubDebug2.component2();
                                            Intrinsics.checkNotNull(displayName);
                                            if (isCustomBase) {
                                                str = "Custom";
                                            } else {
                                                str = "OpenAI";
                                            }
                                            String str4 = str;
                                            if (reportedContext == null) {
                                                z2 = true;
                                                boolBoxBoolean = Boxing.boxBoolean(true);
                                            } else {
                                                z2 = true;
                                                boolBoxBoolean = Boxing.boxBoolean(true);
                                            }
                                            if (knownReasoning) {
                                                boolBoxBoolean2 = Boxing.boxBoolean(z2);
                                            } else {
                                                boolBoxBoolean2 = null;
                                            }
                                            parsed.add(new LLMModel(it, displayName, str4, reportedContext, reportedOutput2, boolBoxBoolean, boolBoxBoolean2, (String) null, (List) null, (Boolean) null, inputModalities, outputModalities, (String) null, (List) null, 13184, (DefaultConstructorMarker) null));
                                        }
                                        i2++;
                                        r4 = z2;
                                        c3 = c;
                                        $result2 = $result;
                                        data2 = data;
                                        length = i;
                                    } while (it == null);
                                    i2++;
                                    r4 = z2;
                                    c3 = c;
                                    $result2 = $result;
                                    data2 = data;
                                    length = i;
                                } catch (Exception e2) {
                                    e = e2;
                                    message = e.getMessage();
                                    if (message == null) {
                                        message = e.getClass().getSimpleName();
                                    }
                                    return invokeSuspend$fail(fallback, "could not read the model list: " + message);
                                }
                                if (it == null) {
                                    $result = $result2;
                                    data = data2;
                                    i = length;
                                    z2 = true;
                                    c = 0;
                                    c2 = 2;
                                } else {
                                    if (isCustomBase) {
                                        $this$any$iv = OpenAIModelsApi.chatPrefixes;
                                        $i$f$any = 0;
                                        if ($this$any$iv instanceof Collection) {
                                            it2 = $this$any$iv.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    element$iv = it2.next();
                                                    $result = $result2;
                                                    data = data2;
                                                    $i$f$any2 = $i$f$any;
                                                    if (StringsKt.startsWith$default(it, (String) element$iv, false, 2, (Object) null)) {
                                                        z3 = true;
                                                    } else {
                                                        $i$f$any = $i$f$any2;
                                                        $result2 = $result;
                                                        data2 = data;
                                                    }
                                                } else {
                                                    $result = $result2;
                                                    data = data2;
                                                    z3 = false;
                                                }
                                            }
                                        } else {
                                            it2 = $this$any$iv.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    element$iv = it2.next();
                                                    $result = $result2;
                                                    data = data2;
                                                    $i$f$any2 = $i$f$any;
                                                    if (StringsKt.startsWith$default(it, (String) element$iv, false, 2, (Object) null)) {
                                                        z3 = true;
                                                    } else {
                                                        $i$f$any = $i$f$any2;
                                                        $result2 = $result;
                                                        data2 = data;
                                                    }
                                                } else {
                                                    $result = $result2;
                                                    data = data2;
                                                    z3 = false;
                                                }
                                            }
                                        }
                                        if (z3) {
                                            $this$any$iv2 = OpenAIModelsApi.excludeSuffixes;
                                            $i$f$any3 = 0;
                                            if ($this$any$iv2 instanceof Collection) {
                                                it3 = $this$any$iv2.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        Object element$iv4 = it3.next();
                                                        it4 = (String) element$iv4;
                                                        element$iv2 = it;
                                                        $i$f$any4 = $i$f$any3;
                                                        it5 = it3;
                                                        i = length;
                                                        if (StringsKt.contains$default((CharSequence) element$iv2, it4, false, 2, (Object) null)) {
                                                            z4 = true;
                                                        } else {
                                                            $i$f$any3 = $i$f$any4;
                                                            it3 = it5;
                                                            length = i;
                                                        }
                                                    } else {
                                                        i = length;
                                                        z4 = false;
                                                    }
                                                }
                                            } else {
                                                it3 = $this$any$iv2.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        Object element$iv5 = it3.next();
                                                        it4 = (String) element$iv5;
                                                        element$iv2 = it;
                                                        $i$f$any4 = $i$f$any3;
                                                        it5 = it3;
                                                        i = length;
                                                        if (StringsKt.contains$default((CharSequence) element$iv2, it4, false, 2, (Object) null)) {
                                                            z4 = true;
                                                        } else {
                                                            $i$f$any3 = $i$f$any4;
                                                            it3 = it5;
                                                            length = i;
                                                        }
                                                    } else {
                                                        i = length;
                                                        z4 = false;
                                                    }
                                                }
                                            }
                                            if (z4) {
                                                z2 = true;
                                                c = 0;
                                                c2 = 2;
                                            } else {
                                                z2 = true;
                                                c = 0;
                                                c2 = 2;
                                            }
                                        } else {
                                            i = length;
                                            z2 = true;
                                            c = 0;
                                            c2 = 2;
                                        }
                                    } else {
                                        $result = $result2;
                                        data = data2;
                                        i = length;
                                    }
                                    if (Intrinsics.areEqual(obj2.optString("name", ""), it)) {
                                        strOptString = "";
                                    } else {
                                        strOptString = obj2.optString("name", "");
                                    }
                                    strModelDisplayName = strOptString;
                                    if (StringsKt.isBlank(strModelDisplayName)) {
                                        strModelDisplayName = LLMModel.Companion.modelDisplayName(it);
                                    }
                                    String displayName2 = strModelDisplayName;
                                    arch = obj2.optJSONObject("architecture");
                                    if (arch != null) {
                                        stringList = null;
                                    } else {
                                        stringList = null;
                                    }
                                    List inputModalities2 = LLMModelKt.normalizeModalities(stringList);
                                    if (arch != null) {
                                        stringList2 = null;
                                    } else {
                                        stringList2 = null;
                                    }
                                    List outputModalities2 = LLMModelKt.normalizeModalities(stringList2);
                                    idLower = it.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(idLower, "toLowerCase(...)");
                                    c = 0;
                                    c2 = StringsKt.startsWith$default(idLower, "gpt-5", false, 2, (Object) null) ? (char) 2 : (char) 2;
                                    z = true;
                                    knownReasoning = z;
                                    OpenAIModelsApi openAIModelsApi3 = OpenAIModelsApi.INSTANCE;
                                    Intrinsics.checkNotNull(obj2);
                                    Pair<Integer, Integer> pairReportedLimits$app_githubDebug3 = openAIModelsApi3.reportedLimits$app_githubDebug(obj2);
                                    reportedContext = (Integer) pairReportedLimits$app_githubDebug3.component1();
                                    Integer reportedOutput3 = (Integer) pairReportedLimits$app_githubDebug3.component2();
                                    Intrinsics.checkNotNull(displayName2);
                                    if (isCustomBase) {
                                        str = "Custom";
                                    } else {
                                        str = "OpenAI";
                                    }
                                    String str5 = str;
                                    if (reportedContext == null) {
                                        z2 = true;
                                        boolBoxBoolean = Boxing.boxBoolean(true);
                                    } else {
                                        z2 = true;
                                        boolBoxBoolean = Boxing.boxBoolean(true);
                                    }
                                    if (knownReasoning) {
                                        boolBoxBoolean2 = Boxing.boxBoolean(z2);
                                    } else {
                                        boolBoxBoolean2 = null;
                                    }
                                    parsed.add(new LLMModel(it, displayName2, str5, reportedContext, reportedOutput3, boolBoxBoolean, boolBoxBoolean2, (String) null, (List) null, (Boolean) null, inputModalities2, outputModalities2, (String) null, (List) null, 13184, (DefaultConstructorMarker) null));
                                }
                                break;
                            }
                            if (parsed.isEmpty()) {
                                return invokeSuspend$fail(fallback, "the provider listed no models");
                            }
                            List models = ModelsDevApi.INSTANCE.enrichModels(parsed);
                            if (this.$context != null) {
                                OpenAIModelsApi.cache.save(this.$context, cacheKey, models);
                            }
                            return new FetchResult(models, null);
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        private static final FetchResult invokeSuspend$fail(List<LLMModel> list, String why) {
            return new FetchResult(list, why);
        }
    }

    public final Object fetchModelsDetailed(String apiKey, String baseURL, Context context, boolean forceRefresh, String customUserAgent, String netTag, Continuation<? super FetchResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(baseURL, apiKey, context, forceRefresh, customUserAgent, netTag, null), continuation);
    }

    public final Pair<Integer, Integer> reportedLimits$app_githubDebug(JSONObject obj) {
        Integer numPositiveInt;
        Integer numPositiveInt2;
        Intrinsics.checkNotNullParameter(obj, "obj");
        JSONObject limit = obj.optJSONObject("limit");
        JSONObject top = obj.optJSONObject("top_provider");
        Iterator it = CollectionsKt.listOf(new String[]{"context_length", "context_window", "contextWindow", "max_context_length"}).iterator();
        do {
            if (!it.hasNext()) {
                numPositiveInt = null;
                break;
            }
            String it2 = (String) it.next();
            numPositiveInt = INSTANCE.positiveInt(obj.opt(it2));
        } while (numPositiveInt == null);
        if (numPositiveInt == null) {
            numPositiveInt = positiveInt(limit != null ? limit.opt("context") : null);
            if (numPositiveInt == null) {
                numPositiveInt = positiveInt(top != null ? top.opt("context_length") : null);
            }
        }
        Integer context = numPositiveInt;
        Iterator it3 = CollectionsKt.listOf(new String[]{"max_output_tokens", "maxOutputTokens", "max_completion_tokens"}).iterator();
        do {
            if (!it3.hasNext()) {
                numPositiveInt2 = null;
                break;
            }
            String it4 = (String) it3.next();
            numPositiveInt2 = INSTANCE.positiveInt(obj.opt(it4));
        } while (numPositiveInt2 == null);
        if (numPositiveInt2 == null) {
            numPositiveInt2 = positiveInt(limit != null ? limit.opt("output") : null);
            if (numPositiveInt2 == null) {
                numPositiveInt2 = positiveInt(top != null ? top.opt("max_completion_tokens") : null);
            }
        }
        Integer output = numPositiveInt2;
        return TuplesKt.to(context, output);
    }

    private final Integer positiveInt(Object raw) {
        Long value;
        if (raw instanceof Boolean) {
            value = null;
        } else if (raw instanceof Number) {
            Double dValueOf = Double.valueOf(((Number) raw).doubleValue());
            double it = dValueOf.doubleValue();
            if (!(((Math.abs(it) > Double.MAX_VALUE ? 1 : (Math.abs(it) == Double.MAX_VALUE ? 0 : -1)) <= 0) && it >= 1.0d && it < 2.147483647E9d)) {
                dValueOf = null;
            }
            value = dValueOf != null ? Long.valueOf((long) dValueOf.doubleValue()) : null;
        } else {
            value = raw instanceof String ? StringsKt.toLongOrNull(StringsKt.trim((String) raw).toString()) : null;
        }
        if (value == null) {
            return null;
        }
        long it2 = value.longValue();
        Long l = 1 <= it2 && it2 < 2147483648L ? value : null;
        if (l != null) {
            return Integer.valueOf((int) l.longValue());
        }
        return null;
    }

    public final JSONArray modelArray$app_githubDebug(String body) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(body, "body");
        String text = StringsKt.trim(body).toString();
        if (StringsKt.startsWith$default(text, "[", false, 2, (Object) null)) {
            try {
                Result.Companion companion = Result.Companion;
                OpenAIModelsApi openAIModelsApi = this;
                obj = Result.constructor-impl(new JSONArray(text));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            return (JSONArray) (Result.isFailure-impl(obj) ? null : obj);
        }
        try {
            Result.Companion companion3 = Result.Companion;
            OpenAIModelsApi openAIModelsApi2 = this;
            obj2 = Result.constructor-impl(new JSONObject(text));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        JSONObject json = (JSONObject) obj2;
        if (json == null) {
            return null;
        }
        List<String> keys = CollectionsKt.listOf(new String[]{"data", "models", "items", "results", "result"});
        for (String k : keys) {
            JSONArray it = json.optJSONArray(k);
            if (it != null) {
                return it;
            }
        }
        for (String k2 : keys) {
            JSONObject inner = json.optJSONObject(k2);
            if (inner != null) {
                for (String k3 : keys) {
                    JSONArray it2 = inner.optJSONArray(k3);
                    if (it2 != null) {
                        return it2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:43:0x0099  */
    public final String errorSnippet$app_githubDebug(String body) {
        Object obj;
        String it;
        String it2;
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        String it3;
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            Result.Companion companion = Result.Companion;
            OpenAIModelsApi openAIModelsApi = this;
            obj = Result.constructor-impl(new JSONObject(StringsKt.trim(body).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        String message = null;
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject json = (JSONObject) obj;
        if (json == null || (jSONObjectOptJSONObject = json.optJSONObject("error")) == null || (it3 = jSONObjectOptJSONObject.optString("message", "")) == null) {
            if (json != null || (it = json.optString("message", "")) == null || StringsKt.isBlank(it)) {
                it = null;
            }
            if (it == null) {
                message = it;
            } else if (json != null && (it2 = json.optString("error", "")) != null) {
                if (!StringsKt.isBlank(it2) || StringsKt.startsWith$default(it2, "{", false, 2, (Object) null)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    message = it2;
                }
            }
        } else {
            if (StringsKt.isBlank(it3)) {
                it3 = null;
            }
            if (it3 == null) {
                it = json != null ? null : null;
                if (it == null) {
                    message = it;
                } else if (json != null) {
                    if (StringsKt.isBlank(it2)) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        message = it2;
                    }
                }
            } else {
                message = it3;
            }
        }
        String strTake = StringsKt.take(StringsKt.trim(new Regex("\\s+").replace(message == null ? body : message, " ")).toString(), 200);
        if (strTake.length() == 0) {
            strTake = "(empty body)";
        }
        return strTake;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> toStringList(JSONArray $this$toStringList) {
        ArrayList out = new ArrayList($this$toStringList.length());
        int length = $this$toStringList.length();
        for (int i = 0; i < length; i++) {
            String s = $this$toStringList.optString(i, "");
            Intrinsics.checkNotNull(s);
            if (s.length() > 0) {
                out.add(s);
            }
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isOfficialOpenAI(String baseURL) {
        String lower = baseURL.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        return StringsKt.contains$default(lower, "api.openai.com", false, 2, (Object) null) || StringsKt.contains$default(lower, "chatgpt.com", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildURL(String baseURL) {
        if (baseURL == null) {
            return "https://api.openai.com/v1/models";
        }
        String base = StringsKt.trimEnd(baseURL, new char[]{'/'});
        return base + "/models";
    }
}
