package com.mibot.core.model;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import androidx.webkit.ProxyConfig;
import com.google.common.net.HttpHeaders;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.UiStates;
import com.mibot.core.verify.Verifier;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 72\u00020\u0001:\u000267B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ4\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ4\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0002J\u0012\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018*\u00020\u0015H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\f\u0010\u001d\u001a\u00020\u001e*\u00020\u001fH\u0002J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150!2\u0006\u0010\"\u001a\u00020#H\u0082@¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000bH\u0002J\b\u0010*\u001a\u00020\u001eH\u0002J\u001a\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0016\u0010.\u001a\u0004\u0018\u00010\u000b*\u00020\u00152\u0006\u0010/\u001a\u00020\u000bH\u0002J\u0016\u00100\u001a\u0004\u0018\u00010\u0015*\u00020\u00152\u0006\u0010/\u001a\u00020\u000bH\u0002J\u001b\u00101\u001a\u0004\u0018\u000102*\u00020\u00152\u0006\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0002\u00103J\u001b\u00104\u001a\u0004\u0018\u00010(*\u00020\u00152\u0006\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0002\u00105R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/mibot/core/model/ModelCatalog;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "json", "Lkotlinx/serialization/json/Json;", "openAiCompat", "Lcom/mibot/core/model/ModelListResult;", "baseUrl", "", "apiKey", "headers", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anthropic", "gemini", "openAiModel", "Lcom/mibot/core/model/ListedModel;", "o", "Lkotlinx/serialization/json/JsonObject;", "anthropicModel", "anthropicEfforts", "", "effort", "types", "supportedKeys", "geminiModel", "asFailure", "Lcom/mibot/core/model/ModelListResult$Failed;", "", "fetch", "Lkotlin/Result;", "req", "Lokhttp3/Request;", "fetch-gIAlu-s", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failureFor", NotificationCompat.CATEGORY_STATUS, "", ChatSearchUnits.BODY, "badUrl", "endpoint", "Lokhttp3/HttpUrl;", "path", "str", "k", "obj", "bool", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Boolean;", "int", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "Failure", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelCatalog {

    @Deprecated
    public static final int MAX_PAGES = 10;
    private final OkHttpClient http;
    private final Json json;
    private static final Companion Companion = new Companion(null);
    private static final List<String> EFFORT_ORDER = CollectionsKt.listOf((Object[]) new String[]{"low", "medium", "high", "xhigh", "max"});
    private static final Set<String> CHAT_TYPES = SetsKt.setOf((Object[]) new String[]{"chat", "llm", "language", "text", "vlm", "code"});
    private static final Set<String> NON_CHAT_TYPES = SetsKt.setOf((Object[]) new String[]{"embedding", "embeddings", "rerank", "reranker", Verifier.IMAGE, "images", "video", "audio", VoiceRole.TTS, VoiceRole.STT, "asr", "speech", "transcription", "moderation"});

    /* JADX INFO: renamed from: com.mibot.core.model.ModelCatalog$anthropic$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.ModelCatalog", f = "ModelCatalog.kt", i = {0, 0, 0, 0, 0, 0}, l = {173}, m = "anthropic", n = {"apiKey", "headers", "$this$anthropic_u24lambda_u2413", "all", "base", "after"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCatalog.this.anthropic(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.ModelCatalog$gemini$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.ModelCatalog", f = "ModelCatalog.kt", i = {0, 0, 0, 0, 0, 0}, l = {190}, m = "gemini", n = {"apiKey", "headers", "$this$gemini_u24lambda_u2422", "all", "base", HelperHandoff.KEY_TOKEN}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C12341 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C12341(Continuation<? super C12341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCatalog.this.gemini(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.ModelCatalog$openAiCompat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.ModelCatalog", f = "ModelCatalog.kt", i = {0}, l = {159}, m = "openAiCompat", n = {"$this$openAiCompat_u24lambda_u245"}, s = {"L$0"})
    static final class C12351 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12351(Continuation<? super C12351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCatalog.this.openAiCompat(null, null, null, this);
        }
    }

    public ModelCatalog(OkHttpClient http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.http = http;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.model.ModelCatalog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelCatalog.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object openAiCompat$default(ModelCatalog modelCatalog, String str, String str2, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return modelCatalog.openAiCompat(str, str2, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object openAiCompat(String baseUrl, String apiKey, Map<String, String> map, Continuation<? super ModelListResult> continuation) {
        C12351 c12351;
        Object objM8780fetchgIAlus;
        ModelCatalog $this$openAiCompat_u24lambda_u245;
        ListedModel listedModelOpenAiModel;
        if (continuation instanceof C12351) {
            c12351 = (C12351) continuation;
            if ((c12351.label & Integer.MIN_VALUE) != 0) {
                c12351.label -= Integer.MIN_VALUE;
            } else {
                c12351 = new C12351(continuation);
            }
        } else {
            c12351 = new C12351(continuation);
        }
        Object $result = c12351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12351.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ModelCatalog $this$openAiCompat_u24lambda_u246 = this;
                HttpUrl url = $this$openAiCompat_u24lambda_u246.endpoint(baseUrl, "/models");
                if (url == null) {
                    return $this$openAiCompat_u24lambda_u246.badUrl();
                }
                Request.Builder $this$openAiCompat_u24lambda_u245_u24lambda_u241 = ClientHeadersKt.withHeaders(new Request.Builder().url(url).get(), map);
                String str = apiKey;
                if (!(str == null || str.length() == 0)) {
                    $this$openAiCompat_u24lambda_u245_u24lambda_u241.header(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey);
                }
                Request req = $this$openAiCompat_u24lambda_u245_u24lambda_u241.build();
                c12351.L$0 = $this$openAiCompat_u24lambda_u246;
                c12351.label = 1;
                objM8780fetchgIAlus = $this$openAiCompat_u24lambda_u246.m8780fetchgIAlus(req, c12351);
                if (objM8780fetchgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$openAiCompat_u24lambda_u245 = $this$openAiCompat_u24lambda_u246;
                break;
                break;
            case 1:
                $this$openAiCompat_u24lambda_u245 = (ModelCatalog) c12351.L$0;
                ResultKt.throwOnFailure($result);
                objM8780fetchgIAlus = ((Result) $result).getValue();
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM8780fetchgIAlus);
        if (it != null) {
            return $this$openAiCompat_u24lambda_u245.asFailure(it);
        }
        JsonObject root = (JsonObject) objM8780fetchgIAlus;
        JsonElement jsonElement = (JsonElement) root.get((Object) "data");
        if (jsonElement == null) {
            jsonElement = (JsonElement) root.get((Object) "models");
        }
        Iterable iterable = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (iterable == null) {
            return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
        }
        Iterable data = iterable;
        Iterable $this$forEach$iv$iv$iv = data;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
            JsonElement it2 = (JsonElement) element$iv$iv;
            JsonObject jsonObject = it2 instanceof JsonObject ? (JsonObject) it2 : null;
            if (jsonObject != null) {
                JsonObject p0 = jsonObject;
                listedModelOpenAiModel = $this$openAiCompat_u24lambda_u245.openAiModel(p0);
            } else {
                listedModelOpenAiModel = null;
            }
            if (listedModelOpenAiModel != null) {
                destination$iv$iv.add(listedModelOpenAiModel);
            }
        }
        Iterable $this$distinctBy$iv = (List) destination$iv$iv;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            if (set$iv.add(((ListedModel) e$iv).getId())) {
                list$iv.add(e$iv);
            }
        }
        return new ModelListResult.Ok(list$iv);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object anthropic$default(ModelCatalog modelCatalog, String str, String str2, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return modelCatalog.anthropic(str, str2, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009a  */
    /* JADX WARN: Code duplicated, block: B:20:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:21:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:24:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0102  */
    /* JADX WARN: Code duplicated, block: B:28:0x010f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0120  */
    /* JADX WARN: Code duplicated, block: B:31:0x0123  */
    /* JADX WARN: Code duplicated, block: B:33:0x0126  */
    /* JADX WARN: Code duplicated, block: B:34:0x0137  */
    /* JADX WARN: Code duplicated, block: B:37:0x0157  */
    /* JADX WARN: Code duplicated, block: B:39:0x0167  */
    /* JADX WARN: Code duplicated, block: B:40:0x016b  */
    /* JADX WARN: Code duplicated, block: B:42:0x016e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0175  */
    /* JADX WARN: Code duplicated, block: B:45:0x0178  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:61:0x020b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0229  */
    /* JADX WARN: Code duplicated, block: B:72:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x023c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0102 -> B:26:0x0109). Please report as a decompilation issue!!! */
    public final Object anthropic(String baseUrl, String apiKey, Map<String, String> map, Continuation<? super ModelListResult> continuation) {
        AnonymousClass1 anonymousClass1;
        String apiKey2;
        ModelCatalog $this$anthropic_u24lambda_u2413;
        ModelCatalog $this$anthropic_u24lambda_u2414;
        Ref.ObjectRef after;
        List all;
        HttpUrl base;
        int i;
        Map<String, String> map2;
        int i2;
        HashSet set$iv;
        ArrayList list$iv;
        Object value;
        Throwable it;
        JsonObject root;
        Object obj;
        Iterable iterable;
        Collection destination$iv$iv;
        HashSet set$iv2;
        ArrayList list$iv2;
        JsonElement it2;
        JsonObject jsonObject;
        ListedModel listedModelAnthropicModel;
        Continuation<? super ModelListResult> continuation2 = continuation;
        if (continuation2 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation2;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation2);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation2);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ModelCatalog $this$anthropic_u24lambda_u2415 = this;
                HttpUrl base2 = $this$anthropic_u24lambda_u2415.endpoint(baseUrl, "/v1/models");
                if (base2 == null) {
                    return $this$anthropic_u24lambda_u2415.badUrl();
                }
                List all2 = new ArrayList();
                Ref.ObjectRef after2 = new Ref.ObjectRef();
                apiKey2 = apiKey;
                $this$anthropic_u24lambda_u2413 = $this$anthropic_u24lambda_u2415;
                $this$anthropic_u24lambda_u2414 = null;
                after = after2;
                all = all2;
                base = base2;
                i = 0;
                map2 = map;
                i2 = 10;
                if (i < i2) {
                    List $this$distinctBy$iv = all;
                    set$iv = new HashSet();
                    list$iv = new ArrayList();
                    for (Object e$iv : $this$distinctBy$iv) {
                        if (set$iv.add(((ListedModel) e$iv).getId())) {
                            list$iv.add(e$iv);
                        }
                    }
                    return new ModelListResult.Ok(list$iv);
                }
                Continuation<? super ModelListResult> continuation3 = continuation2;
                HttpUrl.Builder $this$anthropic_u24lambda_u2413_u24lambda_u2411_u24lambda_u246 = base.newBuilder().addQueryParameter("limit", "1000");
                Object $result2 = $result;
                if (after.element != null) {
                    $this$anthropic_u24lambda_u2413_u24lambda_u2411_u24lambda_u246.addQueryParameter("after_id", (String) after.element);
                }
                HttpUrl url = $this$anthropic_u24lambda_u2413_u24lambda_u2411_u24lambda_u246.build();
                Request req = ClientHeadersKt.withHeaders(new Request.Builder().url(url).get(), map2).header("x-api-key", apiKey2).header("anthropic-version", "2023-06-01").build();
                anonymousClass1.L$0 = apiKey2;
                anonymousClass1.L$1 = map2;
                anonymousClass1.L$2 = $this$anthropic_u24lambda_u2413;
                anonymousClass1.L$3 = all;
                anonymousClass1.L$4 = base;
                anonymousClass1.L$5 = after;
                anonymousClass1.I$0 = i2;
                anonymousClass1.I$1 = i;
                anonymousClass1.label = 1;
                Object objM8780fetchgIAlus = $this$anthropic_u24lambda_u2413.m8780fetchgIAlus(req, anonymousClass1);
                if (objM8780fetchgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = $result2;
                $this$anthropic_u24lambda_u2414 = $this$anthropic_u24lambda_u2414;
                value = objM8780fetchgIAlus;
                continuation2 = continuation3;
                it = Result.m13178exceptionOrNullimpl(value);
                if (it != null) {
                    return $this$anthropic_u24lambda_u2413.asFailure(it);
                }
                root = (JsonObject) value;
                obj = root.get((Object) "data");
                Continuation<? super ModelListResult> continuation4 = continuation2;
                AnonymousClass1 anonymousClass2 = anonymousClass1;
                if (obj instanceof JsonArray) {
                    iterable = (JsonArray) obj;
                } else {
                    iterable = null;
                }
                if (iterable == null) {
                    return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
                }
                Iterable data = iterable;
                List list = all;
                Iterable $this$forEach$iv$iv$iv = data;
                destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                    it2 = (JsonElement) element$iv$iv;
                    Object $result3 = $result;
                    if (it2 instanceof JsonObject) {
                        jsonObject = (JsonObject) it2;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        JsonObject p0 = jsonObject;
                        listedModelAnthropicModel = $this$anthropic_u24lambda_u2413.anthropicModel(p0);
                    } else {
                        listedModelAnthropicModel = null;
                    }
                    if (listedModelAnthropicModel != null) {
                        destination$iv$iv.add(listedModelAnthropicModel);
                    }
                    $result = $result3;
                }
                Object $result4 = $result;
                CollectionsKt.addAll(list, (List) destination$iv$iv);
                after.element = $this$anthropic_u24lambda_u2413.str(root, "last_id");
                if (Intrinsics.areEqual($this$anthropic_u24lambda_u2413.bool(root, "has_more"), Boxing.boxBoolean(true)) || after.element == 0) {
                    List $this$distinctBy$iv2 = all;
                    set$iv2 = new HashSet();
                    list$iv2 = new ArrayList();
                    for (Object e$iv2 : $this$distinctBy$iv2) {
                        if (set$iv2.add(((ListedModel) e$iv2).getId())) {
                            list$iv2.add(e$iv2);
                        }
                    }
                    return new ModelListResult.Ok(list$iv2);
                }
                i++;
                continuation2 = continuation4;
                anonymousClass1 = anonymousClass2;
                $result = $result4;
                if (i < i2) {
                    List $this$distinctBy$iv3 = all;
                    set$iv = new HashSet();
                    list$iv = new ArrayList();
                    while (r5.hasNext()) {
                        if (set$iv.add(((ListedModel) e$iv).getId())) {
                            list$iv.add(e$iv);
                        }
                    }
                    return new ModelListResult.Ok(list$iv);
                }
                Continuation<? super ModelListResult> continuation5 = continuation2;
                HttpUrl.Builder $this$anthropic_u24lambda_u2413_u24lambda_u2411_u24lambda_u247 = base.newBuilder().addQueryParameter("limit", "1000");
                Object $result5 = $result;
                if (after.element != null) {
                    $this$anthropic_u24lambda_u2413_u24lambda_u2411_u24lambda_u247.addQueryParameter("after_id", (String) after.element);
                }
                HttpUrl url2 = $this$anthropic_u24lambda_u2413_u24lambda_u2411_u24lambda_u247.build();
                Request req2 = ClientHeadersKt.withHeaders(new Request.Builder().url(url2).get(), map2).header("x-api-key", apiKey2).header("anthropic-version", "2023-06-01").build();
                anonymousClass1.L$0 = apiKey2;
                anonymousClass1.L$1 = map2;
                anonymousClass1.L$2 = $this$anthropic_u24lambda_u2413;
                anonymousClass1.L$3 = all;
                anonymousClass1.L$4 = base;
                anonymousClass1.L$5 = after;
                anonymousClass1.I$0 = i2;
                anonymousClass1.I$1 = i;
                anonymousClass1.label = 1;
                Object objM8780fetchgIAlus2 = $this$anthropic_u24lambda_u2413.m8780fetchgIAlus(req2, anonymousClass1);
                if (objM8780fetchgIAlus2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = $result5;
                $this$anthropic_u24lambda_u2414 = $this$anthropic_u24lambda_u2414;
                value = objM8780fetchgIAlus2;
                continuation2 = continuation5;
                it = Result.m13178exceptionOrNullimpl(value);
                if (it != null) {
                    return $this$anthropic_u24lambda_u2413.asFailure(it);
                }
                root = (JsonObject) value;
                obj = root.get((Object) "data");
                Continuation<? super ModelListResult> continuation6 = continuation2;
                AnonymousClass1 anonymousClass3 = anonymousClass1;
                if (obj instanceof JsonArray) {
                    iterable = (JsonArray) obj;
                } else {
                    iterable = null;
                }
                if (iterable == null) {
                    return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
                }
                Iterable data2 = iterable;
                List list2 = all;
                Iterable $this$forEach$iv$iv$iv2 = data2;
                destination$iv$iv = new ArrayList();
                while (r20.hasNext()) {
                    it2 = (JsonElement) element$iv$iv;
                    Object $result6 = $result;
                    if (it2 instanceof JsonObject) {
                        jsonObject = (JsonObject) it2;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        JsonObject p1 = jsonObject;
                        listedModelAnthropicModel = $this$anthropic_u24lambda_u2413.anthropicModel(p1);
                    } else {
                        listedModelAnthropicModel = null;
                    }
                    if (listedModelAnthropicModel != null) {
                        destination$iv$iv.add(listedModelAnthropicModel);
                    }
                    $result = $result6;
                }
                Object $result7 = $result;
                CollectionsKt.addAll(list2, (List) destination$iv$iv);
                after.element = $this$anthropic_u24lambda_u2413.str(root, "last_id");
                if (Intrinsics.areEqual($this$anthropic_u24lambda_u2413.bool(root, "has_more"), Boxing.boxBoolean(true))) {
                }
                List $this$distinctBy$iv4 = all;
                set$iv2 = new HashSet();
                list$iv2 = new ArrayList();
                while (r4.hasNext()) {
                    if (set$iv2.add(((ListedModel) e$iv2).getId())) {
                        list$iv2.add(e$iv2);
                    }
                }
                return new ModelListResult.Ok(list$iv2);
            case 1:
                $this$anthropic_u24lambda_u2414 = null;
                i = anonymousClass1.I$1;
                i2 = anonymousClass1.I$0;
                after = (Ref.ObjectRef) anonymousClass1.L$5;
                base = (HttpUrl) anonymousClass1.L$4;
                all = (List) anonymousClass1.L$3;
                $this$anthropic_u24lambda_u2413 = (ModelCatalog) anonymousClass1.L$2;
                map2 = (Map) anonymousClass1.L$1;
                apiKey2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                value = ((Result) $result).getValue();
                it = Result.m13178exceptionOrNullimpl(value);
                if (it != null) {
                    return $this$anthropic_u24lambda_u2413.asFailure(it);
                }
                root = (JsonObject) value;
                obj = root.get((Object) "data");
                Continuation<? super ModelListResult> continuation7 = continuation2;
                AnonymousClass1 anonymousClass4 = anonymousClass1;
                if (obj instanceof JsonArray) {
                    iterable = (JsonArray) obj;
                } else {
                    iterable = null;
                }
                if (iterable == null) {
                    return new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null);
                }
                Iterable data3 = iterable;
                List list3 = all;
                Iterable $this$forEach$iv$iv$iv3 = data3;
                destination$iv$iv = new ArrayList();
                while (r20.hasNext()) {
                    it2 = (JsonElement) element$iv$iv;
                    Object $result8 = $result;
                    if (it2 instanceof JsonObject) {
                        jsonObject = (JsonObject) it2;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        JsonObject p2 = jsonObject;
                        listedModelAnthropicModel = $this$anthropic_u24lambda_u2413.anthropicModel(p2);
                    } else {
                        listedModelAnthropicModel = null;
                    }
                    if (listedModelAnthropicModel != null) {
                        destination$iv$iv.add(listedModelAnthropicModel);
                    }
                    $result = $result8;
                }
                Object $result9 = $result;
                CollectionsKt.addAll(list3, (List) destination$iv$iv);
                after.element = $this$anthropic_u24lambda_u2413.str(root, "last_id");
                if (Intrinsics.areEqual($this$anthropic_u24lambda_u2413.bool(root, "has_more"), Boxing.boxBoolean(true))) {
                    break;
                }
                List $this$distinctBy$iv5 = all;
                set$iv2 = new HashSet();
                list$iv2 = new ArrayList();
                while (r4.hasNext()) {
                    if (set$iv2.add(((ListedModel) e$iv2).getId())) {
                        list$iv2.add(e$iv2);
                    }
                }
                return new ModelListResult.Ok(list$iv2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object gemini$default(ModelCatalog modelCatalog, String str, String str2, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return modelCatalog.gemini(str, str2, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0095  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:28:0x0101  */
    /* JADX WARN: Code duplicated, block: B:30:0x0111  */
    /* JADX WARN: Code duplicated, block: B:31:0x0114  */
    /* JADX WARN: Code duplicated, block: B:33:0x0118  */
    /* JADX WARN: Code duplicated, block: B:37:0x0143  */
    /* JADX WARN: Code duplicated, block: B:39:0x0153  */
    /* JADX WARN: Code duplicated, block: B:40:0x0157  */
    /* JADX WARN: Code duplicated, block: B:42:0x015b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0162  */
    /* JADX WARN: Code duplicated, block: B:45:0x0166  */
    /* JADX WARN: Code duplicated, block: B:49:0x0181  */
    /* JADX WARN: Code duplicated, block: B:51:0x018c  */
    /* JADX WARN: Code duplicated, block: B:52:0x018e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0192  */
    /* JADX WARN: Code duplicated, block: B:58:0x019a  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01db  */
    /* JADX WARN: Code duplicated, block: B:78:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00f4 -> B:26:0x00fb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object gemini(java.lang.String r25, java.lang.String r26, java.util.Map<java.lang.String, java.lang.String> r27, kotlin.coroutines.Continuation<? super com.mibot.core.model.ModelListResult> r28) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.model.ModelCatalog.gemini(java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:186:0x030b  */
    /* JADX WARN: Code duplicated, block: B:292:0x050c A[LOOP:7: B:280:0x04d1->B:292:0x050c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:341:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:345:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:348:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:349:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:352:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:353:0x0600  */
    /* JADX WARN: Code duplicated, block: B:356:0x060b  */
    /* JADX WARN: Code duplicated, block: B:357:0x0613  */
    /* JADX WARN: Code duplicated, block: B:359:0x061d  */
    /* JADX WARN: Code duplicated, block: B:360:0x0625  */
    /* JADX WARN: Code duplicated, block: B:361:0x0627  */
    /* JADX WARN: Code duplicated, block: B:363:0x0631  */
    /* JADX WARN: Code duplicated, block: B:364:0x0633  */
    /* JADX WARN: Code duplicated, block: B:366:0x0636  */
    /* JADX WARN: Code duplicated, block: B:367:0x0640  */
    /* JADX WARN: Code duplicated, block: B:392:0x050a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0172  */
    private final ListedModel openAiModel(JsonObject o) {
        List inputs;
        JsonElement jsonElement;
        List outputs;
        String it;
        String strSubstringAfter$default;
        List params;
        JsonElement jsonElement2;
        List modalIn;
        List efforts;
        List protocols;
        ModelEndpoint modelEndpoint;
        Boolean bool;
        JsonObject jsonObjectObj;
        Boolean boolValueOf;
        boolean z;
        List modalIn2;
        List m;
        int i;
        Iterable $this$any$iv;
        boolean z2;
        Integer numM8781int;
        Boolean boolValueOf2;
        Boolean bool2;
        JsonObject jsonObjectObj2;
        List listEmptyList;
        String str;
        String lowerCase;
        Boolean bool3;
        List list;
        List list2;
        Set<String> setKeySet;
        String p0;
        JsonElement jsonElement3;
        String it2;
        String contentOrNull;
        JsonObject jsonObjectObj3;
        String str2;
        String it3 = str(o, "visibility");
        if (it3 != null) {
            if (!Intrinsics.areEqual(it3, "list")) {
                return null;
            }
            Unit unit = Unit.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
        }
        String it4 = str(o, "id");
        if (it4 == null) {
            it4 = str(o, "slug");
        }
        if (it4 == null) {
            return null;
        }
        String id = !StringsKt.isBlank(it4) ? it4 : null;
        if (id == null) {
            return null;
        }
        Object obj = o.get("architecture");
        JsonObject arch = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement4 = arch != null ? (JsonElement) arch.get("input_modalities") : null;
        Iterable iterable = jsonElement4 instanceof JsonArray ? (JsonArray) jsonElement4 : null;
        if (iterable != null) {
            Iterable $this$mapNotNull$iv = iterable;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                JsonElement it5 = (JsonElement) element$iv$iv$iv;
                Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                JsonPrimitive jsonPrimitive = it5 instanceof JsonPrimitive ? (JsonPrimitive) it5 : null;
                String contentOrNull2 = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                if (contentOrNull2 != null) {
                    destination$iv$iv.add(contentOrNull2);
                }
                $this$mapNotNull$iv = $this$mapNotNull$iv2;
            }
            inputs = (List) destination$iv$iv;
        } else {
            inputs = null;
        }
        String modality = (arch == null || (str2 = str(arch, "modality")) == null) ? null : StringsKt.substringBefore$default(str2, "->", (String) null, 2, (Object) null);
        if (arch == null || (jsonElement = (JsonElement) arch.get("output_modalities")) == null) {
            JsonObject jsonObjectObj4 = obj(o, "modalities");
            jsonElement = jsonObjectObj4 != null ? (JsonElement) jsonObjectObj4.get("output") : null;
        }
        Iterable iterable2 = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (iterable2 != null) {
            Iterable $this$mapNotNull$iv3 = iterable2;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv2 : $this$mapNotNull$iv3) {
                JsonElement it6 = (JsonElement) element$iv$iv$iv2;
                JsonPrimitive jsonPrimitive2 = it6 instanceof JsonPrimitive ? (JsonPrimitive) it6 : null;
                String contentOrNull3 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                if (contentOrNull3 != null) {
                    destination$iv$iv2.add(contentOrNull3);
                }
            }
            outputs = (List) destination$iv$iv2;
        } else if (arch == null || (it = str(arch, "modality")) == null) {
            outputs = null;
        } else {
            if (!StringsKt.contains$default((CharSequence) it, (CharSequence) "->", false, 2, (Object) null)) {
                it = null;
            }
            if (it == null || (strSubstringAfter$default = StringsKt.substringAfter$default(it, "->", (String) null, 2, (Object) null)) == null) {
                outputs = null;
            } else {
                outputs = StringsKt.split$default((CharSequence) strSubstringAfter$default, new char[]{'+'}, false, 0, 6, (Object) null);
            }
        }
        Object obj2 = o.get("supported_parameters");
        Iterable $this$mapNotNull$iv4 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if ($this$mapNotNull$iv4 != null) {
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv$iv3 : $this$mapNotNull$iv4) {
                JsonElement it7 = (JsonElement) element$iv$iv$iv3;
                JsonObject arch2 = arch;
                JsonPrimitive jsonPrimitive3 = it7 instanceof JsonPrimitive ? (JsonPrimitive) it7 : null;
                String contentOrNull4 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                if (contentOrNull4 != null) {
                    destination$iv$iv3.add(contentOrNull4);
                }
                arch = arch2;
            }
            params = (List) destination$iv$iv3;
        } else {
            params = null;
        }
        Object obj3 = o.get("capabilities");
        JsonObject caps = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        JsonObject jsonObjectObj5 = obj(o, "modalities");
        if (jsonObjectObj5 == null || (jsonElement2 = (JsonElement) jsonObjectObj5.get("input")) == null) {
            jsonElement2 = (JsonElement) o.get("input_modalities");
        }
        Iterable iterable3 = jsonElement2 instanceof JsonArray ? (JsonArray) jsonElement2 : null;
        if (iterable3 != null) {
            Iterable $this$mapNotNull$iv5 = iterable3;
            int $i$f$mapNotNull = 0;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv$iv4 : $this$mapNotNull$iv5) {
                Iterable $this$mapNotNull$iv6 = $this$mapNotNull$iv5;
                JsonElement it8 = (JsonElement) element$iv$iv$iv4;
                int $i$f$mapNotNull2 = $i$f$mapNotNull;
                JsonPrimitive jsonPrimitive4 = it8 instanceof JsonPrimitive ? (JsonPrimitive) it8 : null;
                String contentOrNull5 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                if (contentOrNull5 != null) {
                    destination$iv$iv4.add(contentOrNull5);
                }
                $this$mapNotNull$iv5 = $this$mapNotNull$iv6;
                $i$f$mapNotNull = $i$f$mapNotNull2;
            }
            modalIn = (List) destination$iv$iv4;
        } else {
            modalIn = null;
        }
        JsonElement jsonElement5 = (JsonElement) o.get("supported_reasoning_levels");
        if (jsonElement5 == null) {
            jsonElement5 = (caps == null || (jsonObjectObj3 = obj(caps, "reasoning")) == null) ? null : (JsonElement) jsonObjectObj3.get("effort");
        }
        Iterable reasoningLevels = jsonElement5 instanceof JsonArray ? (JsonArray) jsonElement5 : null;
        if (reasoningLevels != null) {
            Iterable $this$mapNotNull$iv7 = reasoningLevels;
            int $i$f$mapNotNull3 = 0;
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv$iv5 : $this$mapNotNull$iv7) {
                Iterable $this$mapNotNull$iv8 = $this$mapNotNull$iv7;
                JsonElement level = (JsonElement) element$iv$iv$iv5;
                int $i$f$mapNotNull4 = $i$f$mapNotNull3;
                JsonObject jsonObject = level instanceof JsonObject ? (JsonObject) level : null;
                if (jsonObject == null || (jsonElement3 = (JsonElement) jsonObject.get((Object) "effort")) == null) {
                    jsonElement3 = level;
                }
                JsonPrimitive it9 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                if (it9 == null) {
                    it2 = null;
                } else {
                    if (!it9.getIsString()) {
                        it9 = null;
                    }
                    if (it9 == null || (contentOrNull = JsonElementKt.getContentOrNull(it9)) == null || (it2 = StringsKt.trim((CharSequence) contentOrNull).toString()) == null) {
                        it2 = null;
                    } else if (!(it2.length() > 0)) {
                        it2 = null;
                    }
                }
                if (it2 != null) {
                    destination$iv$iv5.add(it2);
                }
                $this$mapNotNull$iv7 = $this$mapNotNull$iv8;
                $i$f$mapNotNull3 = $i$f$mapNotNull4;
            }
            efforts = CollectionsKt.distinct((List) destination$iv$iv5);
        } else {
            efforts = null;
        }
        JsonObject api = obj(o, "api");
        Object obj4 = o.get("supported_endpoints");
        Iterable iterable4 = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
        if (iterable4 != null) {
            Iterable $this$mapNotNull$iv9 = iterable4;
            int $i$f$mapNotNull5 = 0;
            Collection destination$iv$iv6 = new ArrayList();
            for (Object element$iv$iv$iv6 : $this$mapNotNull$iv9) {
                Iterable $this$mapNotNull$iv10 = $this$mapNotNull$iv9;
                JsonElement it10 = (JsonElement) element$iv$iv$iv6;
                int $i$f$mapNotNull6 = $i$f$mapNotNull5;
                JsonPrimitive jsonPrimitive5 = it10 instanceof JsonPrimitive ? (JsonPrimitive) it10 : null;
                ModelProtocol modelProtocolOfPath = (jsonPrimitive5 == null || (p0 = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null) ? null : ModelProtocol.INSTANCE.ofPath(p0);
                if (modelProtocolOfPath != null) {
                    destination$iv$iv6.add(modelProtocolOfPath);
                }
                $this$mapNotNull$iv9 = $this$mapNotNull$iv10;
                $i$f$mapNotNull5 = $i$f$mapNotNull6;
            }
            List it11 = CollectionsKt.distinct((List) destination$iv$iv6);
            protocols = (it11 == null || it11.isEmpty()) ? null : it11;
        } else {
            protocols = null;
        }
        if (api != null) {
            JsonObject a = api;
            int i2 = 0;
            Iterator<ModelProtocol> it12 = ModelProtocol.getEntries().iterator();
            while (true) {
                if (!it12.hasNext()) {
                    modelEndpoint = null;
                    break;
                }
                ModelProtocol p = it12.next();
                JsonObject e = obj(a, p.getWire());
                if (e == null) {
                    a = a;
                    i2 = i2;
                    it12 = it12;
                    modelEndpoint = null;
                } else {
                    String url = str(e, "base_url");
                    if (url != null) {
                        if (StringsKt.isBlank(url)) {
                            url = null;
                        }
                        if (url != null) {
                            a = a;
                            i2 = i2;
                            JsonObject jsonObjectObj6 = obj(e, "compatibility");
                            modelEndpoint = new ModelEndpoint(p, url, jsonObjectObj6 != null ? str(jsonObjectObj6, "reasoning_field") : null);
                        }
                    }
                    modelEndpoint = null;
                }
                if (modelEndpoint != null) {
                    break;
                }
                a = a;
                i2 = i2;
                it12 = it12;
            }
        } else {
            modelEndpoint = null;
        }
        ModelEndpoint endpoint = modelEndpoint;
        String str3 = str(o, HintConstants.AUTOFILL_HINT_NAME);
        if (str3 == null) {
            str3 = str(o, "display_name");
        }
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str3;
        if (params != null) {
            bool = Boolean.valueOf(params.contains("tools"));
        } else {
            bool = (caps == null || (jsonObjectObj = obj(caps, "tools")) == null) ? null : bool(jsonObjectObj, "supported");
            if (bool == null) {
                bool = caps != null ? bool(caps, "function_calling") : null;
                if (bool == null) {
                    bool = caps != null ? bool(caps, "tool_calls") : null;
                }
            }
        }
        if (inputs != null) {
            boolValueOf = Boolean.valueOf(inputs.contains(Verifier.IMAGE));
        } else if (modalIn != null) {
            List m2 = modalIn;
            int i3 = 0;
            List $this$any$iv2 = m2;
            if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                z = false;
            } else {
                Iterator it13 = $this$any$iv2.iterator();
                while (true) {
                    if (!it13.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it13.next();
                    Iterator it14 = it13;
                    String it15 = (String) element$iv;
                    if (Intrinsics.areEqual(it15, Verifier.IMAGE)) {
                        modalIn2 = modalIn;
                        m = m2;
                        i = i3;
                        $this$any$iv = $this$any$iv2;
                    } else {
                        modalIn2 = modalIn;
                        m = m2;
                        i = i3;
                        $this$any$iv = $this$any$iv2;
                        if (!StringsKt.startsWith$default(it15, "image/", false, 2, (Object) null)) {
                            z2 = false;
                        }
                        if (z2) {
                            z = true;
                            break;
                        }
                        it13 = it14;
                        modalIn = modalIn2;
                        m2 = m;
                        i3 = i;
                        $this$any$iv2 = $this$any$iv;
                    }
                    z2 = true;
                    if (z2) {
                        z = true;
                        break;
                    }
                    it13 = it14;
                    modalIn = modalIn2;
                    m2 = m;
                    i3 = i;
                    $this$any$iv2 = $this$any$iv;
                }
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = modality != null ? Boolean.valueOf(StringsKt.contains$default((CharSequence) modality, (CharSequence) Verifier.IMAGE, false, 2, (Object) null)) : null;
            if (boolValueOf == null && (boolValueOf = bool(o, "supports_image_in")) == null) {
                boolValueOf = caps != null ? bool(caps, "vision") : null;
            }
        }
        Integer numM8781int2 = m8781int(o, "context_length");
        if (numM8781int2 == null && (numM8781int2 = m8781int(o, "context_window")) == null && (numM8781int2 = m8781int(o, "max_context_length")) == null) {
            JsonObject jsonObjectObj7 = obj(o, "limit");
            numM8781int = jsonObjectObj7 != null ? m8781int(jsonObjectObj7, "context") : null;
        } else {
            numM8781int = numM8781int2;
        }
        if (params == null) {
            Boolean bool4 = (caps == null || (jsonObjectObj2 = obj(caps, "reasoning")) == null) ? null : bool(jsonObjectObj2, "supported");
            if (bool4 == null) {
                bool2 = bool(o, "supports_reasoning");
                if (bool2 == null) {
                    boolValueOf2 = reasoningLevels != null ? Boolean.valueOf(!((Collection) reasoningLevels).isEmpty()) : null;
                }
            } else {
                boolValueOf2 = bool4;
            }
            if (endpoint != null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                if (api != null || (setKeySet = api.keySet()) == null) {
                    list2 = null;
                } else {
                    list2 = CollectionsKt.toList(setKeySet);
                }
                if (list2 == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
            }
            str = str(o, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
            if (str != null) {
                lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (CollectionsKt.contains(CHAT_TYPES, lowerCase)) {
                bool3 = true;
            } else if (CollectionsKt.contains(NON_CHAT_TYPES, lowerCase)) {
                bool3 = false;
            } else if (outputs == null) {
                bool3 = null;
            } else {
                if (outputs.contains("text")) {
                    list = null;
                } else {
                    list = outputs;
                }
                if (list != null) {
                    bool3 = false;
                } else {
                    bool3 = null;
                }
            }
            return new ListedModel(id, str4, bool, boolValueOf, numM8781int, boolValueOf2, endpoint, listEmptyList, bool3, efforts, null, protocols, 1024, null);
        }
        List it16 = params;
        bool2 = Boolean.valueOf(it16.contains("reasoning") || it16.contains("include_reasoning"));
        boolValueOf2 = bool2;
        if (endpoint != null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            if (api != null) {
                list2 = null;
            } else {
                list2 = null;
            }
            if (list2 == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
        }
        str = str(o, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (CollectionsKt.contains(CHAT_TYPES, lowerCase)) {
            bool3 = true;
        } else if (CollectionsKt.contains(NON_CHAT_TYPES, lowerCase)) {
            bool3 = false;
        } else if (outputs == null) {
            bool3 = null;
        } else {
            if (outputs.contains("text")) {
                list = outputs;
            } else {
                list = null;
            }
            if (list != null) {
                bool3 = false;
            } else {
                bool3 = null;
            }
        }
        return new ListedModel(id, str4, bool, boolValueOf, numM8781int, boolValueOf2, endpoint, listEmptyList, bool3, efforts, null, protocols, 1024, null);
    }

    private final ListedModel anthropicModel(JsonObject o) {
        List<String> listAnthropicEfforts;
        JsonObject jsonObjectObj;
        String it = str(o, "id");
        if (it != null) {
            String id = !StringsKt.isBlank(it) ? it : null;
            if (id != null) {
                Object obj = o.get("capabilities");
                JsonObject caps = obj instanceof JsonObject ? (JsonObject) obj : null;
                JsonObject thinking = caps != null ? obj(caps, "thinking") : null;
                List<String> listSupportedKeys = (thinking == null || (jsonObjectObj = obj(thinking, "types")) == null) ? null : supportedKeys(jsonObjectObj);
                String str = str(o, "display_name");
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                JsonElement jsonElement = caps != null ? (JsonElement) caps.get("image_input") : null;
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                Boolean bool = jsonObject != null ? bool(jsonObject, "supported") : null;
                Integer numM8781int = m8781int(o, "max_input_tokens");
                Boolean bool2 = thinking != null ? bool(thinking, "supported") : null;
                if (listSupportedKeys != null) {
                    listAnthropicEfforts = anthropicEfforts(caps != null ? obj(caps, "effort") : null, listSupportedKeys);
                } else {
                    listAnthropicEfforts = null;
                }
                return new ListedModel(id, str2, null, bool, numM8781int, bool2, null, null, null, listAnthropicEfforts, listSupportedKeys, null, KnowledgeIndex.BODY_LIMIT, null);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    private final List<String> anthropicEfforts(JsonObject effort, List<String> types) {
        Iterable iterableEmptyList;
        Object obj = null;
        if (effort == null) {
            iterableEmptyList = null;
        } else {
            JsonObject jsonObject = Intrinsics.areEqual((Object) bool(effort, "supported"), (Object) true) ? effort : null;
            if (jsonObject != null) {
                iterableEmptyList = supportedKeys(jsonObject);
            } else {
                iterableEmptyList = null;
            }
        }
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$sortedBy$iv = iterableEmptyList;
        List levels = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.mibot.core.model.ModelCatalog$anthropicEfforts$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String it = (String) t;
                Integer numValueOf = Integer.valueOf(ModelCatalog.EFFORT_ORDER.indexOf(it));
                int i = numValueOf.intValue();
                int i2 = i >= 0 ? 1 : 0;
                if (i2 == 0) {
                    numValueOf = null;
                }
                Integer numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : ModelCatalog.EFFORT_ORDER.size());
                String it2 = (String) t2;
                Integer numValueOf3 = Integer.valueOf(ModelCatalog.EFFORT_ORDER.indexOf(it2));
                int i3 = numValueOf3.intValue();
                Integer num = i3 >= 0 ? numValueOf3 : null;
                return ComparisonsKt.compareValues(numValueOf2, Integer.valueOf(num != null ? num.intValue() : ModelCatalog.EFFORT_ORDER.size()));
            }
        });
        if (!types.contains("adaptive") || levels.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (types.contains(UiStates.DISABLED)) {
            obj = VoiceRole.NONE;
        }
        return CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(obj), (Iterable) levels);
    }

    private final List<String> supportedKeys(JsonObject $this$supportedKeys) {
        Iterable $this$filter$iv = $this$supportedKeys.keySet();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            Object obj = $this$supportedKeys.get((Object) it);
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject != null ? Intrinsics.areEqual((Object) bool(jsonObject, "supported"), (Object) true) : false) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    private final ListedModel geminiModel(JsonObject o) {
        String it;
        List list;
        String str = str(o, HintConstants.AUTOFILL_HINT_NAME);
        if (str == null || (it = StringsKt.removePrefix(str, (CharSequence) "models/")) == null) {
            return null;
        }
        String id = !StringsKt.isBlank(it) ? it : null;
        if (id == null) {
            return null;
        }
        Object obj = o.get("supportedGenerationMethods");
        Iterable iterable = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (iterable != null) {
            Iterable $this$mapNotNull$iv = iterable;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                JsonElement it2 = (JsonElement) element$iv$iv$iv;
                JsonPrimitive jsonPrimitive = it2 instanceof JsonPrimitive ? (JsonPrimitive) it2 : null;
                String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                if (contentOrNull != null) {
                    destination$iv$iv.add(contentOrNull);
                }
            }
            list = (List) destination$iv$iv;
        } else {
            list = null;
        }
        List methods = list;
        if (methods != null && !methods.contains("generateContent")) {
            return null;
        }
        String str2 = str(o, "displayName");
        if (str2 == null) {
            str2 = "";
        }
        return new ListedModel(id, str2, null, null, m8781int(o, "inputTokenLimit"), bool(o, "thinking"), null, null, null, null, null, null, 4044, null);
    }

    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/model/ModelCatalog$Failure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "result", "Lcom/mibot/core/model/ModelListResult$Failed;", "<init>", "(Lcom/mibot/core/model/ModelListResult$Failed;)V", "getResult", "()Lcom/mibot/core/model/ModelListResult$Failed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Failure extends Exception {
        private final ModelListResult.Failed result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(ModelListResult.Failed result) {
            super(result.getMessage());
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public final ModelListResult.Failed getResult() {
            return this.result;
        }
    }

    private final ModelListResult.Failed asFailure(Throwable $this$asFailure) {
        ModelListResult.Failed result;
        Failure failure = $this$asFailure instanceof Failure ? (Failure) $this$asFailure : null;
        return (failure == null || (result = failure.getResult()) == null) ? new ModelListResult.Failed(ListFailure.Network, null, 2, null) : result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: fetch-gIAlu-s, reason: not valid java name */
    public final Object m8780fetchgIAlus(Request req, Continuation<? super Result<JsonObject>> continuation) {
        ModelCatalog$fetch$1 modelCatalog$fetch$1;
        Object objExecute;
        ModelCatalog modelCatalog;
        JsonObject jsonObject;
        if (continuation instanceof ModelCatalog$fetch$1) {
            modelCatalog$fetch$1 = (ModelCatalog$fetch$1) continuation;
            if ((modelCatalog$fetch$1.label & Integer.MIN_VALUE) != 0) {
                modelCatalog$fetch$1.label -= Integer.MIN_VALUE;
            } else {
                modelCatalog$fetch$1 = new ModelCatalog$fetch$1(this, continuation);
            }
        } else {
            modelCatalog$fetch$1 = new ModelCatalog$fetch$1(this, continuation);
        }
        Object $result = modelCatalog$fetch$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (modelCatalog$fetch$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    HttpSupport httpSupport = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient = this.http;
                    modelCatalog$fetch$1.L$0 = this;
                    modelCatalog$fetch$1.label = 1;
                    objExecute = httpSupport.execute(okHttpClient, req, modelCatalog$fetch$1);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    modelCatalog = this;
                    break;
                    break;
                case 1:
                    modelCatalog = (ModelCatalog) modelCatalog$fetch$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RawResponse raw = (RawResponse) objExecute;
            int status = raw.getStatus();
            if (!(200 <= status && status < 300)) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m13175constructorimpl(ResultKt.createFailure(new Failure(modelCatalog.failureFor(raw.getStatus(), raw.getBody()))));
            }
            try {
                jsonObject = JsonElementKt.getJsonObject(modelCatalog.json.parseToJsonElement(raw.getBody()));
            } catch (Exception e) {
                jsonObject = null;
            }
            if (jsonObject != null) {
                JsonObject root = jsonObject;
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m13175constructorimpl(root);
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m13175constructorimpl(ResultKt.createFailure(new Failure(new ModelListResult.Failed(ListFailure.BadResponse, null, 2, null))));
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m13175constructorimpl(ResultKt.createFailure(new Failure(new ModelListResult.Failed(ListFailure.INSTANCE.of(e3), null, 2, null))));
        }
    }

    private final ModelListResult.Failed failureFor(int status, String body) {
        if (status == 401 || status == 403) {
            return new ModelListResult.Failed(ListFailure.Auth, null, 2, null);
        }
        boolean z = false;
        if (status == 400 && (StringsKt.contains$default((CharSequence) body, (CharSequence) "API_KEY_INVALID", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) body, (CharSequence) "API key not valid", false, 2, (Object) null))) {
            return new ModelListResult.Failed(ListFailure.Auth, null, 2, null);
        }
        if (status == 402 || StringsKt.contains$default((CharSequence) body, (CharSequence) "insufficient_quota", false, 2, (Object) null)) {
            return new ModelListResult.Failed(ListFailure.Quota, null, 2, null);
        }
        if (status == 429) {
            return new ModelListResult.Failed(ListFailure.RateLimited, null, 2, null);
        }
        if (status == 404 || status == 405 || status == 501) {
            return new ModelListResult.Failed(ListFailure.NotSupported, null, 2, null);
        }
        if (500 <= status && status < 600) {
            z = true;
        }
        return z ? new ModelListResult.Failed(ListFailure.Server, "HTTP " + status) : new ModelListResult.Failed(ListFailure.BadResponse, "HTTP " + status);
    }

    private final ModelListResult.Failed badUrl() {
        return new ModelListResult.Failed(ListFailure.BadUrl, null, 2, null);
    }

    private final HttpUrl endpoint(String baseUrl, String path) {
        return HttpUrl.INSTANCE.parse(StringsKt.trimEnd(StringsKt.trim((CharSequence) baseUrl).toString(), IOUtils.DIR_SEPARATOR_UNIX) + path);
    }

    private final String str(JsonObject $this$str, String k) {
        Object obj = $this$str.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final JsonObject obj(JsonObject $this$obj, String k) {
        Object obj = $this$obj.get((Object) k);
        if (obj instanceof JsonObject) {
            return (JsonObject) obj;
        }
        return null;
    }

    private final Boolean bool(JsonObject $this$bool, String k) {
        Object obj = $this$bool.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getBooleanOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private final Integer m8781int(JsonObject $this$int, String k) {
        Integer intOrNull;
        Object obj = $this$int.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) {
            return null;
        }
        int it = intOrNull.intValue();
        if (it > 0) {
            return intOrNull;
        }
        return null;
    }

    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/model/ModelCatalog$Companion;", "", "<init>", "()V", "MAX_PAGES", "", "EFFORT_ORDER", "", "", "getEFFORT_ORDER", "()Ljava/util/List;", "CHAT_TYPES", "", "getCHAT_TYPES", "()Ljava/util/Set;", "NON_CHAT_TYPES", "getNON_CHAT_TYPES", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getEFFORT_ORDER() {
            return ModelCatalog.EFFORT_ORDER;
        }

        public final Set<String> getCHAT_TYPES() {
            return ModelCatalog.CHAT_TYPES;
        }

        public final Set<String> getNON_CHAT_TYPES() {
            return ModelCatalog.NON_CHAT_TYPES;
        }
    }
}
