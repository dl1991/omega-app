package com.openminis.app.provider.openrouter;

import android.content.Context;
import android.util.Log;
import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMModelKt;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.provider.ModelsDevApi;
import com.openminis.app.provider.ProviderModelsCache;
import com.openminis.app.provider.UserAgentOverrideKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OpenRouterModelsApi.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u0013J\"\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0002J=\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0002\b\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b*\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "cache", "Lcom/openminis/app/provider/ProviderModelsCache;", "MODELS_URL", "", "fetchModels", "", "Lcom/openminis/app/data/model/LLMModel;", "apiKey", "context", "Landroid/content/Context;", "forceRefresh", "", "netTag", "(Ljava/lang/String;Landroid/content/Context;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchList", "Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult;", ImagesContract.URL, "mergeVoiceCatalogs", "defaultModels", "speech", "transcription", "mergeVoiceCatalogs$app_githubDebug", "parseModels", "data", "Lorg/json/JSONArray;", "toStringList", "ListResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenRouterModelsApi {
    private static final String MODELS_URL = "https://openrouter.ai/api/v1/models";
    public static final OpenRouterModelsApi INSTANCE = new OpenRouterModelsApi();
    private static final OkHttpClient client = new OkHttpClient();
    private static final ProviderModelsCache cache = new ProviderModelsCache("openrouter-v2", 0, 2, null);
    public static final int $stable = 8;

    private OpenRouterModelsApi() {
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.openrouter.OpenRouterModelsApi$fetchModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenRouterModelsApi.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/data/model/LLMModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.openrouter.OpenRouterModelsApi$fetchModels$2", f = "OpenRouterModelsApi.kt", i = {0}, l = {57}, m = "invokeSuspend", n = {"cacheKey"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LLMModel>>, Object> {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ String $netTag;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Context context, boolean z, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$apiKey = str;
            this.$context = context;
            this.$forceRefresh = z;
            this.$netTag = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$apiKey, this.$context, this.$forceRefresh, this.$netTag, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends LLMModel>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<LLMModel>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<LLMModel>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            String cacheKey;
            List<LLMModel> listLoad;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    cacheKey = this.$apiKey;
                    if (this.$context != null && !this.$forceRefresh && (listLoad = OpenRouterModelsApi.cache.load(this.$context, cacheKey)) != null) {
                        return listLoad;
                    }
                    this.L$0 = cacheKey;
                    this.label = 1;
                    Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C02152(this.$apiKey, this.$netTag, null), this);
                    if (objCoroutineScope == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objCoroutineScope;
                    break;
                    break;
                case 1:
                    String cacheKey2 = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    cacheKey = cacheKey2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Triple triple = (Triple) $result;
            ListResult defaultResult = (ListResult) triple.component1();
            ListResult speech = (ListResult) triple.component2();
            ListResult transcription = (ListResult) triple.component3();
            if (!(defaultResult instanceof ListResult.Ok)) {
                if (!(defaultResult instanceof ListResult.Failed)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (this.$context != null && (((ListResult.Failed) defaultResult).getCode() == 401 || ((ListResult.Failed) defaultResult).getCode() == 403)) {
                    OpenRouterModelsApi.cache.invalidate(this.$context, cacheKey);
                }
                return CollectionsKt.emptyList();
            }
            List<LLMModel> models = ((ListResult.Ok) defaultResult).getModels();
            ListResult.Ok ok = speech instanceof ListResult.Ok ? (ListResult.Ok) speech : null;
            List<LLMModel> models2 = ok != null ? ok.getModels() : null;
            if (models2 == null) {
                models2 = CollectionsKt.emptyList();
            }
            ListResult.Ok ok2 = transcription instanceof ListResult.Ok ? (ListResult.Ok) transcription : null;
            List<LLMModel> models3 = ok2 != null ? ok2.getModels() : null;
            if (models3 == null) {
                models3 = CollectionsKt.emptyList();
            }
            if ((speech instanceof ListResult.Failed) || (transcription instanceof ListResult.Failed)) {
                Log.w("OpenRouterModelsApi", "voice catalog partial: speech=" + speech.describe() + " transcription=" + transcription.describe());
            }
            List<LLMModel> listMergeVoiceCatalogs$app_githubDebug = OpenRouterModelsApi.INSTANCE.mergeVoiceCatalogs$app_githubDebug(ModelsDevApi.INSTANCE.enrichModels(models), models2, models3);
            if (this.$context != null) {
                OpenRouterModelsApi.cache.save(this.$context, cacheKey, listMergeVoiceCatalogs$app_githubDebug);
            }
            return listMergeVoiceCatalogs$app_githubDebug;
        }

        /* JADX INFO: renamed from: com.openminis.app.provider.openrouter.OpenRouterModelsApi$fetchModels$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: OpenRouterModelsApi.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.provider.openrouter.OpenRouterModelsApi$fetchModels$2$2", f = "OpenRouterModelsApi.kt", i = {0, 0, 1}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT, LockFreeTaskQueueCore.CLOSED_SHIFT, LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "invokeSuspend", n = {VoiceRole.TTS, VoiceRole.STT, VoiceRole.STT}, s = {"L$0", "L$1", "L$0"})
        static final class C02152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends ListResult, ? extends ListResult, ? extends ListResult>>, Object> {
            final /* synthetic */ String $apiKey;
            final /* synthetic */ String $netTag;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02152(String str, String str2, Continuation<? super C02152> continuation) {
                super(2, continuation);
                this.$apiKey = str;
                this.$netTag = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02152 c02152 = new C02152(this.$apiKey, this.$netTag, continuation);
                c02152.L$0 = obj;
                return c02152;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends ListResult, ? extends ListResult, ? extends ListResult>> continuation) {
                return ((C02152) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x009f A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:16:0x00a0  */
            /* JADX WARN: Code duplicated, block: B:19:0x00b3 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:20:0x00b4  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Deferred stt;
                Deferred tts;
                Object objAwait;
                Object $result2;
                Object objAwait2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                        Deferred d = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new OpenRouterModelsApi$fetchModels$2$2$d$1(this.$apiKey, this.$netTag, null), 3, null);
                        Deferred tts2 = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new OpenRouterModelsApi$fetchModels$2$2$tts$1(this.$apiKey, this.$netTag, null), 3, null);
                        Deferred stt2 = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new OpenRouterModelsApi$fetchModels$2$2$stt$1(this.$apiKey, this.$netTag, null), 3, null);
                        this.L$0 = tts2;
                        this.L$1 = stt2;
                        this.label = 1;
                        Object objAwait3 = d.await(this);
                        if (objAwait3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stt = stt2;
                        $result = objAwait3;
                        tts = tts2;
                        this.L$0 = stt;
                        this.L$1 = $result;
                        this.label = 2;
                        objAwait = tts.await(this);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        $result = $result;
                        this.L$0 = $result2;
                        this.L$1 = objAwait;
                        this.label = 3;
                        objAwait2 = stt.await(this);
                        if (objAwait2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objAwait2;
                        return new Triple($result2, objAwait, $result);
                    case 1:
                        Deferred stt3 = (Deferred) this.L$1;
                        tts = (Deferred) this.L$0;
                        ResultKt.throwOnFailure($result);
                        stt = stt3;
                        this.L$0 = stt;
                        this.L$1 = $result;
                        this.label = 2;
                        objAwait = tts.await(this);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        $result = $result;
                        this.L$0 = $result2;
                        this.L$1 = objAwait;
                        this.label = 3;
                        objAwait2 = stt.await(this);
                        if (objAwait2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objAwait2;
                        return new Triple($result2, objAwait, $result);
                    case 2:
                        $result2 = this.L$1;
                        Deferred stt4 = (Deferred) this.L$0;
                        ResultKt.throwOnFailure($result);
                        stt = stt4;
                        objAwait = $result;
                        this.L$0 = $result2;
                        this.L$1 = objAwait;
                        this.label = 3;
                        objAwait2 = stt.await(this);
                        if (objAwait2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objAwait2;
                        return new Triple($result2, objAwait, $result);
                    case 3:
                        Object obj = this.L$1;
                        $result2 = this.L$0;
                        ResultKt.throwOnFailure($result);
                        objAwait = obj;
                        return new Triple($result2, objAwait, $result);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final Object fetchModels(String apiKey, Context context, boolean forceRefresh, String netTag, Continuation<? super List<LLMModel>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(apiKey, context, forceRefresh, netTag, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: OpenRouterModelsApi.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult;", "", "<init>", "()V", "describe", "", "Ok", "Failed", "Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult$Failed;", "Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult$Ok;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static abstract class ListResult {
        public /* synthetic */ ListResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: OpenRouterModelsApi.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult$Ok;", "Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult;", "models", "", "Lcom/openminis/app/data/model/LLMModel;", "<init>", "(Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok extends ListResult {
            public static final int $stable = 8;
            private final List<LLMModel> models;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ok(List<LLMModel> models) {
                super(null);
                Intrinsics.checkNotNullParameter(models, "models");
                this.models = models;
            }

            public final List<LLMModel> getModels() {
                return this.models;
            }
        }

        private ListResult() {
        }

        /* JADX INFO: compiled from: OpenRouterModelsApi.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult$Failed;", "Lcom/openminis/app/provider/openrouter/OpenRouterModelsApi$ListResult;", "code", "", "<init>", "(I)V", "getCode", "()I", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failed extends ListResult {
            public static final int $stable = 0;
            private final int code;

            public Failed(int code) {
                super(null);
                this.code = code;
            }

            public final int getCode() {
                return this.code;
            }
        }

        public final String describe() {
            if (this instanceof Ok) {
                return String.valueOf(((Ok) this).getModels().size());
            }
            if (!(this instanceof Failed)) {
                throw new NoWhenBranchMatchedException();
            }
            return "failed(HTTP " + ((Failed) this).getCode() + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ListResult fetchList(String url, String apiKey, String netTag) {
        ListResult.Failed failed;
        try {
            Request request = UserAgentOverrideKt.applyUserAgentOverride$default(new Request.Builder().url(url).header(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey).header("HTTP-Referer", "https://github.com/OpenMinis/OpenMinis").header("X-Title", "OmegaBot"), null, null, 2, null).build();
            Response responseExecute = NetworkHttp.INSTANCE.client(netTag, client).newCall(request).execute();
            try {
                Response response = responseExecute;
                ResponseBody responseBodyBody = response.body();
                String body = responseBodyBody != null ? responseBodyBody.string() : null;
                if (!response.isSuccessful() || body == null) {
                    failed = new ListResult.Failed(response.code());
                } else {
                    JSONArray data = new JSONObject(body).optJSONArray("data");
                    failed = data == null ? new ListResult.Failed(response.code()) : new ListResult.Ok(INSTANCE.parseModels(data));
                }
                CloseableKt.closeFinally(responseExecute, null);
                return failed;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return new ListResult.Failed(-1);
        }
    }

    public final List<LLMModel> mergeVoiceCatalogs$app_githubDebug(List<LLMModel> defaultModels, List<LLMModel> speech, List<LLMModel> transcription) {
        Intrinsics.checkNotNullParameter(defaultModels, "defaultModels");
        Intrinsics.checkNotNullParameter(speech, "speech");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        LinkedHashMap byId = new LinkedHashMap();
        for (LLMModel m : defaultModels) {
            byId.put(m.getId(), m.copy((13221 & 1) != 0 ? m.id : null, (13221 & 2) != 0 ? m.displayName : null, (13221 & 4) != 0 ? m.provider : null, (13221 & 8) != 0 ? m.contextWindow : null, (13221 & 16) != 0 ? m.maxOutputTokens : null, (13221 & 32) != 0 ? m.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? m.supportsReasoning : null, (13221 & 128) != 0 ? m.interleavedReasoningField : null, (13221 & 256) != 0 ? m.reasoningEffortValues : null, (13221 & 512) != 0 ? m.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? m.inputModalities : null, (13221 & 2048) != 0 ? m.outputModalities : null, (13221 & 4096) != 0 ? m.voiceRole : VoiceRole.NONE, (13221 & 8192) != 0 ? m.serviceTiers : null));
        }
        for (LLMModel m2 : speech) {
            byId.put(m2.getId(), m2.copy((13221 & 1) != 0 ? m2.id : null, (13221 & 2) != 0 ? m2.displayName : null, (13221 & 4) != 0 ? m2.provider : null, (13221 & 8) != 0 ? m2.contextWindow : null, (13221 & 16) != 0 ? m2.maxOutputTokens : null, (13221 & 32) != 0 ? m2.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? m2.supportsReasoning : null, (13221 & 128) != 0 ? m2.interleavedReasoningField : null, (13221 & 256) != 0 ? m2.reasoningEffortValues : null, (13221 & 512) != 0 ? m2.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? m2.inputModalities : CollectionsKt.listOf("text"), (13221 & 2048) != 0 ? m2.outputModalities : CollectionsKt.listOf("audio"), (13221 & 4096) != 0 ? m2.voiceRole : VoiceRole.TTS, (13221 & 8192) != 0 ? m2.serviceTiers : null));
        }
        for (LLMModel m3 : transcription) {
            byId.put(m3.getId(), m3.copy((13221 & 1) != 0 ? m3.id : null, (13221 & 2) != 0 ? m3.displayName : null, (13221 & 4) != 0 ? m3.provider : null, (13221 & 8) != 0 ? m3.contextWindow : null, (13221 & 16) != 0 ? m3.maxOutputTokens : null, (13221 & 32) != 0 ? m3.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? m3.supportsReasoning : null, (13221 & 128) != 0 ? m3.interleavedReasoningField : null, (13221 & 256) != 0 ? m3.reasoningEffortValues : null, (13221 & 512) != 0 ? m3.declaresNoEffortTiers : null, (13221 & 1024) != 0 ? m3.inputModalities : CollectionsKt.listOf("audio"), (13221 & 2048) != 0 ? m3.outputModalities : CollectionsKt.listOf("text"), (13221 & 4096) != 0 ? m3.voiceRole : VoiceRole.STT, (13221 & 8192) != 0 ? m3.serviceTiers : null));
        }
        Collection collectionValues = byId.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    private final List<LLMModel> parseModels(JSONArray data) throws JSONException {
        Integer maxOutputTokens;
        List<String> listEmptyList;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        List models = new ArrayList();
        int length = data.length();
        for (int i = 0; i < length; i++) {
            JSONObject obj = data.getJSONObject(i);
            String id = obj.optString("id");
            Intrinsics.checkNotNull(id);
            if (!(id.length() == 0)) {
                String strOptString = obj.optString(HintConstants.AUTOFILL_HINT_NAME, "");
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = LLMModel.INSTANCE.modelDisplayName(id);
                }
                String name = strOptString;
                JSONObject arch = obj.optJSONObject("architecture");
                List<String> listNormalizeModalities = LLMModelKt.normalizeModalities((arch == null || (jSONArrayOptJSONArray2 = arch.optJSONArray("input_modalities")) == null) ? null : toStringList(jSONArrayOptJSONArray2));
                List<String> listNormalizeModalities2 = LLMModelKt.normalizeModalities((arch == null || (jSONArrayOptJSONArray = arch.optJSONArray("output_modalities")) == null) ? null : toStringList(jSONArrayOptJSONArray));
                Integer numValueOf = Integer.valueOf(obj.optInt("context_length"));
                int it = numValueOf.intValue();
                int it2 = it > 0 ? 1 : 0;
                Integer contextWindow = it2 != 0 ? numValueOf : null;
                JSONObject jSONObjectOptJSONObject = obj.optJSONObject("top_provider");
                if (jSONObjectOptJSONObject != null) {
                    Integer numValueOf2 = Integer.valueOf(jSONObjectOptJSONObject.optInt("max_completion_tokens"));
                    int it3 = numValueOf2.intValue();
                    if (it3 > 0) {
                        maxOutputTokens = numValueOf2;
                    } else {
                        maxOutputTokens = null;
                    }
                } else {
                    maxOutputTokens = null;
                }
                JSONArray jSONArrayOptJSONArray3 = obj.optJSONArray("supported_parameters");
                if (jSONArrayOptJSONArray3 == null || (listEmptyList = toStringList(jSONArrayOptJSONArray3)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                boolean supportsReasoning = listEmptyList.contains("reasoning");
                Intrinsics.checkNotNull(name);
                models.add(new LLMModel(id, name, "OpenRouter", contextWindow, maxOutputTokens, (Boolean) null, supportsReasoning ? true : null, (String) null, (List) null, (Boolean) null, listNormalizeModalities, listNormalizeModalities2, (String) null, (List) null, 13216, (DefaultConstructorMarker) null));
            }
        }
        return models;
    }

    private final List<String> toStringList(JSONArray $this$toStringList) {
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
}
