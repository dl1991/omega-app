package com.omegabot.core;

import android.content.Context;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.repository.ProviderRepository;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OmegaLlm.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014J:\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u000eR\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/omegabot/core/OmegaLlm;", "", "<init>", "()V", "http", "Lokhttp3/OkHttpClient;", "getHttp", "()Lokhttp3/OkHttpClient;", "http$delegate", "Lkotlin/Lazy;", "compatTypes", "", "Lcom/openminis/app/data/model/ProviderType;", "baseV1", "", "inst", "Lcom/openminis/app/data/model/ProviderInstance;", "endpoint", "Lcom/omegabot/core/OmegaLlm$Endpoint;", "ctx", "Landroid/content/Context;", "complete", "system", "user", "json", "", "maxTokens", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseJson", "Lorg/json/JSONObject;", "s", "Endpoint", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class OmegaLlm {
    public static final OmegaLlm INSTANCE = new OmegaLlm();

    /* JADX INFO: renamed from: http$delegate, reason: from kotlin metadata */
    private static final Lazy http = LazyKt.lazy(new Function0() { // from class: com.omegabot.core.OmegaLlm$$ExternalSyntheticLambda0
        public final Object invoke() {
            return OmegaLlm.http_delegate$lambda$0();
        }
    });
    private static final Set<ProviderType> compatTypes = SetsKt.setOf(new ProviderType[]{ProviderType.openAI, ProviderType.openRouter, ProviderType.xAI, ProviderType.kimiCode, ProviderType.openAIResponses});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OmegaLlm.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderType.values().length];
            try {
                iArr[ProviderType.openAI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ProviderType.openAIResponses.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ProviderType.kimiCode.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaLlm$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaLlm.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaLlm", f = "OmegaLlm.kt", i = {}, l = {61}, m = "complete", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaLlm.this.complete(null, null, null, false, 0, (Continuation) this);
        }
    }

    /* JADX INFO: compiled from: OmegaLlm.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/omegabot/core/OmegaLlm$Endpoint;", "", "baseV1", "", "key", "model", "label", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBaseV1", "()Ljava/lang/String;", "getKey", "getModel", "getLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final /* data */ class Endpoint {
        public static final int $stable = 0;
        private final String baseV1;
        private final String key;
        private final String label;
        private final String model;

        public static /* synthetic */ Endpoint copy$default(Endpoint endpoint, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = endpoint.baseV1;
            }
            if ((i & 2) != 0) {
                str2 = endpoint.key;
            }
            if ((i & 4) != 0) {
                str3 = endpoint.model;
            }
            if ((i & 8) != 0) {
                str4 = endpoint.label;
            }
            return endpoint.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBaseV1() {
            return this.baseV1;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final Endpoint copy(String baseV1, String key, String model, String label) {
            Intrinsics.checkNotNullParameter(baseV1, "baseV1");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(label, "label");
            return new Endpoint(baseV1, key, model, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Endpoint)) {
                return false;
            }
            Endpoint endpoint = (Endpoint) other;
            return Intrinsics.areEqual(this.baseV1, endpoint.baseV1) && Intrinsics.areEqual(this.key, endpoint.key) && Intrinsics.areEqual(this.model, endpoint.model) && Intrinsics.areEqual(this.label, endpoint.label);
        }

        public int hashCode() {
            return (((((this.baseV1.hashCode() * 31) + this.key.hashCode()) * 31) + this.model.hashCode()) * 31) + this.label.hashCode();
        }

        public String toString() {
            return "Endpoint(baseV1=" + this.baseV1 + ", key=" + this.key + ", model=" + this.model + ", label=" + this.label + ")";
        }

        public Endpoint(String baseV1, String key, String model, String label) {
            Intrinsics.checkNotNullParameter(baseV1, "baseV1");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(label, "label");
            this.baseV1 = baseV1;
            this.key = key;
            this.model = model;
            this.label = label;
        }

        public final String getBaseV1() {
            return this.baseV1;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getModel() {
            return this.model;
        }
    }

    private OmegaLlm() {
    }

    public final OkHttpClient getHttp() {
        return (OkHttpClient) http.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient http_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).readTimeout(120L, TimeUnit.SECONDS).build();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    public final String baseV1(ProviderInstance inst) {
        String it;
        String string;
        Intrinsics.checkNotNullParameter(inst, "inst");
        String customBaseURL = inst.getCustomBaseURL();
        if (customBaseURL == null || (string = StringsKt.trim(customBaseURL).toString()) == null) {
            it = null;
        } else {
            it = StringsKt.trimEnd(string, new char[]{'/'});
            if (it == null) {
                it = null;
            } else {
                if (!(it.length() > 0)) {
                    it = null;
                }
            }
        }
        if (it != null) {
            return (!inst.getAppendV1Suffix() || StringsKt.endsWith$default(it, "/v1", false, 2, (Object) null)) ? it : it + "/v1";
        }
        switch (WhenMappings.$EnumSwitchMapping$0[inst.getProviderType().ordinal()]) {
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
            case OmegaControl.AUTONOMY_FULL /* 2 */:
                return "https://api.openai.com/v1";
            case 3:
                return "https://openrouter.ai/api/v1";
            case 4:
                return "https://api.x.ai/v1";
            case 5:
                return "https://api.kimi.com/coding/v1";
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x012b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Code duplicated, block: B:91:0x013a A[SYNTHETIC] */
    public final Endpoint endpoint(Context ctx) {
        Object obj;
        boolean z;
        OmegaLlm omegaLlm = this;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        MinisApp applicationContext = ctx.getApplicationContext();
        Object obj2 = null;
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp == null) {
            return null;
        }
        MinisApp app = minisApp;
        ProviderRepository repo = app.getProviderRepositoryOrNull();
        if (repo == null) {
            return null;
        }
        Iterable $this$filter$iv = ((ProviderConfig) repo.getConfig().getValue()).getInstances();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ProviderInstance it = (ProviderInstance) element$iv$iv;
            if (it.isEnabled() && compatTypes.contains(it.getProviderType())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable insts = (List) destination$iv$iv;
        Iterable $this$sortedBy$iv = insts;
        for (ProviderInstance inst : CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.omegabot.core.OmegaLlm$endpoint$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(!Magpie.INSTANCE.isMagpie((ProviderInstance) t) ? 1 : 0), Integer.valueOf(!Magpie.INSTANCE.isMagpie((ProviderInstance) t2) ? 1 : 0));
            }
        })) {
            String base = omegaLlm.baseV1(inst);
            if (base != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(repo.loadApiKey(inst.getId()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = obj2;
                }
                String key = (String) obj;
                if (key == null) {
                    key = "";
                }
                if (!(key.length() == 0) || Magpie.INSTANCE.isMagpie(inst)) {
                    String m = OmegaControl.INSTANCE.proactiveModel(ctx);
                    if (m != null) {
                        Iterable $this$any$iv = repo.entriesFor(inst.getId());
                        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                            Iterator it2 = $this$any$iv.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z = false;
                                    break;
                                }
                                Object element$iv = it2.next();
                                if (Intrinsics.areEqual(((ModelEntry) element$iv).getBaseModel().getId(), m)) {
                                    z = true;
                                    break;
                                }
                            }
                        } else {
                            z = false;
                        }
                        if (!z) {
                            m = null;
                        }
                        if (m == null) {
                            m = repo.firstModelId(inst.getId());
                            if (m == null) {
                                omegaLlm = this;
                                obj2 = null;
                            }
                        }
                    } else {
                        m = repo.firstModelId(inst.getId());
                        if (m == null) {
                            omegaLlm = this;
                            obj2 = null;
                        }
                    }
                    String model = m;
                    String str = key;
                    if (str.length() == 0) {
                        str = Magpie.LABEL;
                    }
                    return new Endpoint(base, str, model, inst.getLabel());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaLlm$complete$2, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaLlm.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaLlm$complete$2", f = "OmegaLlm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ boolean $json;
        final /* synthetic */ int $maxTokens;
        final /* synthetic */ String $system;
        final /* synthetic */ String $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, int i, String str, String str2, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$maxTokens = i;
            this.$system = str;
            this.$user = str2;
            this.$json = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$ctx, this.$maxTokens, this.$system, this.$user, this.$json, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Endpoint ep = OmegaLlm.INSTANCE.endpoint(this.$ctx);
                    if (ep == null) {
                        throw new IllegalStateException("没有可用的模型：请在 AI 网关添加 magpie 或一个 OpenAI 兼容服务");
                    }
                    JSONObject body = new JSONObject().put("model", ep.getModel()).put("temperature", 0.3d).put("max_tokens", this.$maxTokens).put("messages", new JSONArray().put(new JSONObject().put("role", "system").put("content", this.$system)).put(new JSONObject().put("role", "user").put("content", this.$user)));
                    if (this.$json) {
                        body.put("response_format", new JSONObject().put("type", "json_object"));
                    }
                    Intrinsics.checkNotNull(body);
                    Response r = invokeSuspend$call(ep, body);
                    if (!r.isSuccessful() && this.$json && r.code() == 400) {
                        r.close();
                        body.remove("response_format");
                        r = invokeSuspend$call(ep, body);
                    }
                    Response response = (Closeable) r;
                    try {
                        Response it = response;
                        ResponseBody responseBodyBody = it.body();
                        String txt = responseBodyBody != null ? responseBodyBody.string() : null;
                        if (txt == null) {
                            txt = "";
                        }
                        if (!it.isSuccessful()) {
                            throw new IllegalStateException("HTTP " + it.code() + ": " + StringsKt.take(txt, 200));
                        }
                        String strOptString = new JSONObject(txt).getJSONArray("choices").getJSONObject(0).getJSONObject("message").optString("content");
                        CloseableKt.closeFinally(response, (Throwable) null);
                        return strOptString;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(response, th);
                            throw th2;
                        }
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        private static final Response invokeSuspend$call(Endpoint ep, JSONObject b) {
            OkHttpClient http = OmegaLlm.INSTANCE.getHttp();
            Request.Builder builderHeader = new Request.Builder().url(ep.getBaseV1() + "/chat/completions").header("Authorization", "Bearer " + ep.getKey());
            RequestBody.Companion companion = RequestBody.Companion;
            String string = b.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return http.newCall(builderHeader.post(companion.create(string, MediaType.Companion.get("application/json"))).build()).execute();
        }
    }

    public static /* synthetic */ Object complete$default(OmegaLlm omegaLlm, Context context, String str, String str2, boolean z, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            i = 1200;
        }
        return omegaLlm.complete(context, str, str2, z2, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object complete(Context context, String str, String str2, boolean json, int i, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithContext;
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
                CoroutineContext io = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(context, i, str, str2, json, null);
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io, anonymousClass2, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case OmegaControl.AUTONOMY_SEMI /* 1 */:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    public final JSONObject parseJson(String s) {
        Object obj;
        Intrinsics.checkNotNullParameter(s, "s");
        int start = StringsKt.indexOf$default(s, '{', 0, false, 6, (Object) null);
        int end = StringsKt.lastIndexOf$default(s, '}', 0, false, 6, (Object) null);
        if (start < 0 || end <= start) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            OmegaLlm omegaLlm = this;
            String strSubstring = s.substring(start, end + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            obj = Result.constructor-impl(new JSONObject(strSubstring));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }
}
