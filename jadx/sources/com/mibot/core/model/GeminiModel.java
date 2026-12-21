package com.mibot.core.model;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.trace.TraceCall;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.usage.ModelHttpAttempts;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: GeminiModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J2\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001fH\u0096@¢\u0006\u0002\u0010#JF\u0010$\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001f2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020'0&H\u0096@¢\u0006\u0002\u0010(J:\u0010)\u001a\u00020*2\u0006\u0010\u001d\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001f2\u0006\u0010+\u001a\u00020,H\u0082@¢\u0006\u0002\u0010-J\"\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u00010\u00032\u0006\u00102\u001a\u00020\u0003H\u0002J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000206H\u0002J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\"H\u0002J\u0016\u0010;\u001a\u00020<2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J*\u0010=\u001a\b\u0012\u0004\u0012\u0002090\u001f2\u0006\u0010>\u001a\u00020 2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bH\u0002J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u0002090\u001f2\u0006\u0010>\u001a\u00020 H\u0002J\u001a\u0010A\u001a\u0004\u0018\u0001092\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020,H\u0002J\u0010\u0010E\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020\u0003H\u0002J\u0014\u0010G\u001a\u0004\u0018\u00010H2\b\u00107\u001a\u0004\u0018\u000106H\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u000304X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/mibot/core/model/GeminiModel;", "Lcom/mibot/core/model/StreamingChatModel;", "baseUrl", "", "apiKey", "model", "capabilities", "Lcom/mibot/core/model/Capabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "maxOutputTokens", "", "reasoningEffort", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/model/Capabilities;Lokhttp3/OkHttpClient;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;)V", "getCapabilities", "()Lcom/mibot/core/model/Capabilities;", "Ljava/lang/Integer;", HintConstants.AUTOFILL_HINT_NAME, "getName", "()Ljava/lang/String;", "endpoint", "streamEndpoint", "json", "Lkotlinx/serialization/json/Json;", "complete", "Lcom/mibot/core/model/ModelReply;", "system", "messages", "", "Lcom/mibot/core/model/Message;", "tools", "Lcom/mibot/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeStreaming", "onText", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "Lokhttp3/Request;", "stream", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapError", "Lcom/mibot/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "retryAfter", ChatSearchUnits.BODY, "rejectedKeys", "", "sanitize", "Lkotlinx/serialization/json/JsonElement;", "el", "toolJson", "Lkotlinx/serialization/json/JsonObject;", "t", "buildContents", "Lkotlinx/serialization/json/JsonArray;", "userParts", "m", "nameById", "modelParts", "modelPart", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/mibot/core/model/Part;", "first", "parse", "text", "parseUsage", "Lcom/mibot/core/model/Usage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeminiModel implements StreamingChatModel {
    private final String apiKey;
    private final Capabilities capabilities;
    private final String endpoint;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final Integer maxOutputTokens;
    private final String model;
    private final String reasoningEffort;
    private final Set<String> rejectedKeys;
    private final String streamEndpoint;

    /* JADX INFO: renamed from: com.mibot.core.model.GeminiModel$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.GeminiModel", f = "GeminiModel.kt", i = {0, 1}, l = {50, 50}, m = "complete", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiModel.this.complete(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.GeminiModel$completeStreaming$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeminiModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.GeminiModel", f = "GeminiModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {59, 59}, m = "completeStreaming", n = {"this", "onText", "stream", "this", "onText", "stream"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C12301 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C12301(Continuation<? super C12301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeminiModel.this.completeStreaming(null, null, null, null, this);
        }
    }

    public GeminiModel(String baseUrl, String apiKey, String model, Capabilities capabilities, OkHttpClient http, Map<String, String> headers, Integer maxOutputTokens, String reasoningEffort) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.apiKey = apiKey;
        this.model = model;
        this.capabilities = capabilities;
        this.http = http;
        this.headers = headers;
        this.maxOutputTokens = maxOutputTokens;
        this.reasoningEffort = reasoningEffort;
        this.endpoint = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/v1beta/models/" + this.model + ":generateContent";
        this.streamEndpoint = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/v1beta/models/" + this.model + ":streamGenerateContent?alt=sse";
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiModel.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.rejectedKeys = SetsKt.setOf((Object[]) new String[]{"additionalProperties", "$schema", "$id", "$defs"});
    }

    public /* synthetic */ GeminiModel(String str, String str2, String str3, Capabilities capabilities, OkHttpClient okHttpClient, Map map, Integer num, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "https://generativelanguage.googleapis.com" : str, str2, str3, capabilities, okHttpClient, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : str4);
    }

    @Override // com.mibot.core.model.ChatModel
    public Capabilities getCapabilities() {
        return this.capabilities;
    }

    @Override // com.mibot.core.model.ChatModel
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getModel() {
        return this.model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.model.ChatModel
    public Object complete(String system, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) throws ModelError {
        AnonymousClass1 anonymousClass1;
        HttpSupport httpSupport;
        OkHttpClient okHttpClient;
        Object obj;
        GeminiModel geminiModel;
        Object objExecute;
        int status;
        String retryAfter;
        String text;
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
                httpSupport = HttpSupport.INSTANCE;
                okHttpClient = this.http;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = httpSupport;
                anonymousClass1.L$2 = okHttpClient;
                anonymousClass1.label = 1;
                Object objRequest = request(system, list, list2, false, anonymousClass1);
                if (objRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRequest;
                geminiModel = this;
                anonymousClass1.L$0 = geminiModel;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objExecute = httpSupport.execute(okHttpClient, (Request) obj, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                RawResponse rawResponse = (RawResponse) objExecute;
                status = rawResponse.getStatus();
                retryAfter = rawResponse.getRetryAfter();
                text = rawResponse.getBody();
                if (!(200 > status && status < 300)) {
                    throw geminiModel.mapError(status, retryAfter, text);
                }
                return geminiModel.parse(text);
            case 1:
                okHttpClient = (OkHttpClient) anonymousClass1.L$2;
                httpSupport = (HttpSupport) anonymousClass1.L$1;
                geminiModel = (GeminiModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                anonymousClass1.L$0 = geminiModel;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objExecute = httpSupport.execute(okHttpClient, (Request) obj, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                RawResponse rawResponse2 = (RawResponse) objExecute;
                status = rawResponse2.getStatus();
                retryAfter = rawResponse2.getRetryAfter();
                text = rawResponse2.getBody();
                if (!(200 > status && status < 300)) {
                    throw geminiModel.mapError(status, retryAfter, text);
                }
                return geminiModel.parse(text);
            case 2:
                GeminiModel geminiModel2 = (GeminiModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                geminiModel = geminiModel2;
                objExecute = $result;
                RawResponse rawResponse3 = (RawResponse) objExecute;
                status = rawResponse3.getStatus();
                retryAfter = rawResponse3.getRetryAfter();
                text = rawResponse3.getBody();
                if (!(200 > status && status < 300)) {
                    throw geminiModel.mapError(status, retryAfter, text);
                }
                return geminiModel.parse(text);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:37:0x0114  */
    /* JADX WARN: Code duplicated, block: B:43:0x014d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0150  */
    /* JADX WARN: Code duplicated, block: B:47:0x0153  */
    /* JADX WARN: Code duplicated, block: B:50:0x0158  */
    /* JADX WARN: Code duplicated, block: B:52:0x015d  */
    /* JADX WARN: Code duplicated, block: B:55:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.model.StreamingChatModel
    public Object completeStreaming(String system, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) throws ModelError {
        C12301 c12301;
        GeminiModel geminiModel;
        Function1<? super String, Unit> function2;
        GeminiStream stream;
        Object objRequest;
        HttpSupport httpSupport;
        OkHttpClient okHttpClient;
        Object objStream;
        GeminiModel geminiModel2;
        Function1<? super String, Unit> function3;
        int status;
        String retryAfter;
        String text;
        boolean z;
        boolean z2;
        Collection destination$iv$iv;
        String str;
        if (continuation instanceof C12301) {
            c12301 = (C12301) continuation;
            if ((c12301.label & Integer.MIN_VALUE) != 0) {
                c12301.label -= Integer.MIN_VALUE;
            } else {
                c12301 = new C12301(continuation);
            }
        } else {
            c12301 = new C12301(continuation);
        }
        Object $result = c12301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12301.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                geminiModel = this;
                function2 = function1;
                stream = new GeminiStream(function2, new GeminiModel$completeStreaming$stream$1(geminiModel), new GeminiModel$completeStreaming$stream$2(geminiModel));
                HttpSupport httpSupport2 = HttpSupport.INSTANCE;
                OkHttpClient okHttpClient2 = geminiModel.http;
                c12301.L$0 = geminiModel;
                c12301.L$1 = function2;
                c12301.L$2 = stream;
                c12301.L$3 = httpSupport2;
                c12301.L$4 = okHttpClient2;
                c12301.label = 1;
                objRequest = geminiModel.request(system, list, list2, true, c12301);
                if (objRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                httpSupport = httpSupport2;
                okHttpClient = okHttpClient2;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(stream);
                c12301.L$0 = geminiModel;
                c12301.L$1 = function2;
                c12301.L$2 = stream;
                c12301.L$3 = null;
                c12301.L$4 = null;
                c12301.label = 2;
                objStream = httpSupport.stream(okHttpClient, (Request) objRequest, anonymousClass2, c12301);
                if (objStream == coroutine_suspended) {
                    return coroutine_suspended;
                }
                geminiModel2 = geminiModel;
                function3 = function2;
                RawResponse rawResponse = (RawResponse) objStream;
                status = rawResponse.getStatus();
                retryAfter = rawResponse.getRetryAfter();
                text = rawResponse.getBody();
                if (200 <= status || status >= 300) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    throw geminiModel2.mapError(status, retryAfter, text);
                }
                if (text.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ModelReply reply = geminiModel2.parse(text);
                    Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                        if (element$iv$iv instanceof Part.Text) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    String p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GeminiModel.completeStreaming$lambda$2$lambda$1((Part.Text) obj);
                        }
                    }, 30, null);
                    str = p0.length() > 0 ? p0 : null;
                    if (str != null) {
                        function3.invoke(str);
                    }
                    return reply;
                }
                return stream.finish();
            case 1:
                OkHttpClient okHttpClient3 = (OkHttpClient) c12301.L$4;
                HttpSupport httpSupport3 = (HttpSupport) c12301.L$3;
                GeminiStream stream2 = (GeminiStream) c12301.L$2;
                Function1<? super String, Unit> function4 = (Function1) c12301.L$1;
                GeminiModel geminiModel3 = (GeminiModel) c12301.L$0;
                ResultKt.throwOnFailure($result);
                stream = stream2;
                function2 = function4;
                geminiModel = geminiModel3;
                httpSupport = httpSupport3;
                okHttpClient = okHttpClient3;
                objRequest = $result;
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(stream);
                c12301.L$0 = geminiModel;
                c12301.L$1 = function2;
                c12301.L$2 = stream;
                c12301.L$3 = null;
                c12301.L$4 = null;
                c12301.label = 2;
                objStream = httpSupport.stream(okHttpClient, (Request) objRequest, anonymousClass3, c12301);
                if (objStream == coroutine_suspended) {
                    return coroutine_suspended;
                }
                geminiModel2 = geminiModel;
                function3 = function2;
                RawResponse rawResponse2 = (RawResponse) objStream;
                status = rawResponse2.getStatus();
                retryAfter = rawResponse2.getRetryAfter();
                text = rawResponse2.getBody();
                if (200 <= status) {
                    z = false;
                } else {
                    z = false;
                }
                if (!z) {
                    throw geminiModel2.mapError(status, retryAfter, text);
                }
                if (text.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ModelReply reply2 = geminiModel2.parse(text);
                    Iterable $this$filterIsInstanceTo$iv$iv2 = reply2.getParts();
                    destination$iv$iv = new ArrayList();
                    while (r14.hasNext()) {
                        if (element$iv$iv instanceof Part.Text) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    String p1 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GeminiModel.completeStreaming$lambda$2$lambda$1((Part.Text) obj);
                        }
                    }, 30, null);
                    if (p1.length() > 0) {
                    }
                    if (str != null) {
                        function3.invoke(str);
                    }
                    return reply2;
                }
                return stream.finish();
            case 2:
                GeminiStream stream3 = (GeminiStream) c12301.L$2;
                function3 = (Function1) c12301.L$1;
                geminiModel2 = (GeminiModel) c12301.L$0;
                ResultKt.throwOnFailure($result);
                stream = stream3;
                objStream = $result;
                RawResponse rawResponse3 = (RawResponse) objStream;
                status = rawResponse3.getStatus();
                retryAfter = rawResponse3.getRetryAfter();
                text = rawResponse3.getBody();
                if (200 <= status) {
                    z = false;
                } else {
                    z = false;
                }
                if (!z) {
                    throw geminiModel2.mapError(status, retryAfter, text);
                }
                if (text.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ModelReply reply3 = geminiModel2.parse(text);
                    Iterable $this$filterIsInstanceTo$iv$iv3 = reply3.getParts();
                    destination$iv$iv = new ArrayList();
                    while (r14.hasNext()) {
                        if (element$iv$iv instanceof Part.Text) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    String p2 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GeminiModel.completeStreaming$lambda$2$lambda$1((Part.Text) obj);
                        }
                    }, 30, null);
                    if (p2.length() > 0) {
                    }
                    if (str != null) {
                        function3.invoke(str);
                    }
                    return reply3;
                }
                return stream.finish();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.GeminiModel$completeStreaming$2, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        AnonymousClass2(Object obj) {
            super(1, obj, GeminiStream.class, "accept", "accept(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(((GeminiStream) this.receiver).accept(p0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$2$lambda$1(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object request(String system, List<Message> list, List<ToolSpec> list2, boolean stream, Continuation<? super Request> continuation) {
        List listListOf = CollectionsKt.listOf(system);
        List<Message> $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Message it = (Message) element$iv$iv;
            if (it.getRole() == Role.System) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        int $i$f$map = 0;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Message m = (Message) item$iv$iv;
            Iterable $this$filterIsInstance$iv = m.getParts();
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterIsInstance$iv) {
                Iterable $this$map$iv2 = $this$map$iv;
                int $i$f$map2 = $i$f$map;
                if (element$iv$iv2 instanceof Part.Text) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
            }
            destination$iv$iv2.add(CollectionsKt.joinToString$default((List) destination$iv$iv3, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiModel.request$lambda$5$lambda$4((Part.Text) obj);
                }
            }, 30, null));
            $this$map$iv = $this$map$iv;
        }
        Iterable $this$filter$iv2 = CollectionsKt.plus((Collection) listListOf, destination$iv$iv2);
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv2) {
            String it2 = (String) element$iv$iv3;
            if (!StringsKt.isBlank(it2)) {
                destination$iv$iv4.add(element$iv$iv3);
            }
        }
        final String systemText = CollectionsKt.joinToString$default((List) destination$iv$iv4, "\n\n", null, null, 0, null, null, 62, null);
        int $i$f$buildJsonObject = 0;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        if (!StringsKt.isBlank(systemText)) {
            JsonElementBuildersKt.putJsonObject(builder$iv, "systemInstruction", new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiModel.request$lambda$18$lambda$9(systemText, (JsonObjectBuilder) obj);
                }
            });
        }
        if (!list2.isEmpty()) {
            JsonArrayBuilder builder$iv2 = new JsonArrayBuilder();
            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
            JsonArrayBuilder builder$iv4 = new JsonArrayBuilder();
            List<ToolSpec> $this$forEach$iv = list2;
            for (Object element$iv : $this$forEach$iv) {
                String systemText2 = systemText;
                ToolSpec it3 = (ToolSpec) element$iv;
                builder$iv4.add(toolJson(it3));
                systemText = systemText2;
                $i$f$buildJsonObject = $i$f$buildJsonObject;
            }
            Unit unit = Unit.INSTANCE;
            builder$iv3.put("functionDeclarations", builder$iv4.build());
            builder$iv2.add(builder$iv3.build());
            Unit unit2 = Unit.INSTANCE;
            builder$iv.put("tools", builder$iv2.build());
        }
        builder$iv.put("contents", buildContents(list));
        if (this.maxOutputTokens != null || this.reasoningEffort != null) {
            JsonElementBuildersKt.putJsonObject(builder$iv, "generationConfig", new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiModel.request$lambda$18$lambda$17(this.f$0, (JsonObjectBuilder) obj);
                }
            });
        }
        JsonObject payload = builder$iv.build();
        Request.Builder $this$postInference_u24default$iv = ClientHeadersKt.withHeaders(new Request.Builder().url(stream ? this.streamEndpoint : this.endpoint), this.headers).header("x-goog-api-key", this.apiKey);
        InferenceProtocol protocol$iv = InferenceProtocol.Gemini;
        CoroutineContext context$iv = continuation.getContext();
        if (context$iv.get(TraceCall.INSTANCE) != null || context$iv.get(ModelHttpAttempts.INSTANCE) != null) {
            $this$postInference_u24default$iv.tag(InferenceRequest.class, new InferenceRequest(protocol$iv, payload, protocol$iv.getProvider()));
        }
        return $this$postInference_u24default$iv.post(RequestBody.INSTANCE.create(payload.toString(), MediaType.INSTANCE.get("application/json"))).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence request$lambda$5$lambda$4(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$18$lambda$9(final String $systemText, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonArray(putJsonObject, "parts", new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiModel.request$lambda$18$lambda$9$lambda$8($systemText, (JsonArrayBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$18$lambda$9$lambda$8(String $systemText, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "text", $systemText);
        putJsonArray.add(builder$iv.build());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$18$lambda$17(GeminiModel this$0, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        Integer num = this$0.maxOutputTokens;
        if (num != null) {
            int it = num.intValue();
            JsonElementBuildersKt.put(putJsonObject, "maxOutputTokens", Integer.valueOf(it));
        }
        final String effort = this$0.reasoningEffort;
        if (effort != null) {
            JsonElementBuildersKt.putJsonObject(putJsonObject, "thinkingConfig", new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiModel.request$lambda$18$lambda$17$lambda$16$lambda$15(effort, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$18$lambda$17$lambda$16$lambda$15(String $effort, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        if (Intrinsics.areEqual($effort, VoiceRole.NONE)) {
            JsonElementBuildersKt.put(putJsonObject, "thinkingBudget", (Number) 0);
        } else {
            JsonElementBuildersKt.put(putJsonObject, "includeThoughts", (Boolean) true);
            String upperCase = $effort.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            JsonElementBuildersKt.put(putJsonObject, "thinkingLevel", upperCase);
        }
        return Unit.INSTANCE;
    }

    private final ModelError mapError(int status, String retryAfter, String body) {
        return ModelHttp.INSTANCE.geminiError(status, retryAfter, body, this.model);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final JsonElement sanitize(JsonElement el) {
        Map $this$mapValuesTo$iv$iv;
        JsonElement jsonElementSanitize;
        if (!(el instanceof JsonObject)) {
            if (!(el instanceof JsonArray)) {
                return el;
            }
            Iterable $this$map$iv = (Iterable) el;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JsonElement it = (JsonElement) item$iv$iv;
                destination$iv$iv.add(sanitize(it));
            }
            return new JsonArray((List) destination$iv$iv);
        }
        Map $this$filterKeys$iv = (Map) el;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : $this$filterKeys$iv.entrySet()) {
            String it2 = (String) entry$iv.getKey();
            if (!this.rejectedKeys.contains(it2)) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        LinkedHashMap $this$mapValues$iv = result$iv;
        int $i$f$mapValues = 0;
        Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
        Map $this$mapValuesTo$iv$iv2 = $this$mapValues$iv;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv2.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Map.Entry entry = (Map.Entry) element$iv$iv$iv;
            String k = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (Intrinsics.areEqual(k, "properties") && (jsonElement instanceof JsonObject)) {
                Map $this$mapValues$iv2 = (Map) jsonElement;
                int $i$f$mapValues2 = MapsKt.mapCapacity($this$mapValues$iv2.size());
                Map destination$iv$iv3 = new LinkedHashMap($i$f$mapValues2);
                Map $this$mapValuesTo$iv$iv3 = $this$mapValues$iv2;
                Iterable $this$associateByTo$iv$iv$iv2 = $this$mapValuesTo$iv$iv3.entrySet();
                for (Object element$iv$iv$iv2 : $this$associateByTo$iv$iv$iv2) {
                    Map.Entry it$iv$iv2 = (Map.Entry) element$iv$iv$iv2;
                    Map $this$mapValuesTo$iv$iv4 = $this$mapValuesTo$iv$iv3;
                    Object key2 = it$iv$iv2.getKey();
                    Map.Entry it3 = (Map.Entry) element$iv$iv$iv2;
                    destination$iv$iv3.put(key2, sanitize((JsonElement) it3.getValue()));
                    $this$mapValuesTo$iv$iv3 = $this$mapValuesTo$iv$iv4;
                    $this$mapValuesTo$iv$iv2 = $this$mapValuesTo$iv$iv2;
                }
                $this$mapValuesTo$iv$iv = $this$mapValuesTo$iv$iv2;
                jsonElementSanitize = new JsonObject(destination$iv$iv3);
            } else {
                $this$mapValuesTo$iv$iv = $this$mapValuesTo$iv$iv2;
                jsonElementSanitize = sanitize(jsonElement);
            }
            destination$iv$iv2.put(key, jsonElementSanitize);
            $this$mapValues$iv = $this$mapValues$iv;
            $i$f$mapValues = $i$f$mapValues;
            $this$mapValuesTo$iv$iv2 = $this$mapValuesTo$iv$iv;
        }
        return new JsonObject(destination$iv$iv2);
    }

    private final JsonObject toolJson(ToolSpec t) {
        Object obj;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, t.getName());
        JsonElementBuildersKt.put(builder$iv, "description", t.getDescription());
        try {
            JsonElement schema = this.json.parseToJsonElement(t.getParametersJsonSchema());
            JsonElement clean = sanitize(schema);
            JsonObject jsonObject = clean instanceof JsonObject ? (JsonObject) clean : null;
            boolean z = false;
            if (jsonObject != null && (obj = (JsonElement) jsonObject.get((Object) "properties")) != null) {
                if ((obj instanceof JsonObject) && !((Map) obj).isEmpty()) {
                    z = true;
                }
            }
            boolean hasProps = z;
            if (hasProps) {
                builder$iv.put("parameters", clean);
            }
            return builder$iv.build();
        } catch (Exception e) {
            throw new IllegalArgumentException("工具 " + t.getName() + " 的参数 schema 不是合法 JSON", e);
        }
    }

    private final JsonArray buildContents(List<Message> messages) {
        HashMap nameById = new HashMap();
        List<Message> $this$forEach$iv = messages;
        for (Object element$iv : $this$forEach$iv) {
            Iterable $this$filterIsInstance$iv = ((Message) element$iv).getParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                if (element$iv$iv instanceof Part.ToolCall) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            for (Object element$iv2 : (List) destination$iv$iv) {
                Part.ToolCall it = (Part.ToolCall) element$iv2;
                nameById.put(it.getId(), it.getName());
                $this$forEach$iv = $this$forEach$iv;
            }
        }
        List merged = new ArrayList();
        for (Message m : messages) {
            if (m.getRole() != Role.System) {
                String role = m.getRole() == Role.Assistant ? "model" : "user";
                List<JsonObject> listModelParts = Intrinsics.areEqual(role, "model") ? modelParts(m) : userParts(m, nameById);
                if (!listModelParts.isEmpty()) {
                    Pair pair = (Pair) CollectionsKt.lastOrNull(merged);
                    if (Intrinsics.areEqual(pair != null ? (String) pair.getFirst() : null, role)) {
                        CollectionsKt.addAll((Collection) ((Pair) CollectionsKt.last(merged)).getSecond(), listModelParts);
                    } else {
                        merged.add(TuplesKt.to(role, CollectionsKt.toMutableList((Collection) listModelParts)));
                    }
                }
            }
        }
        JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        for (Object element$iv3 : merged) {
            Pair pair2 = (Pair) element$iv3;
            String role2 = (String) pair2.component1();
            List parts = (List) pair2.component2();
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, InterfacesKt.DESCRIBED_ROLE, role2);
            builder$iv2.put("parts", new JsonArray(parts));
            builder$iv.add(builder$iv2.build());
            merged = merged;
            nameById = nameById;
        }
        return builder$iv.build();
    }

    private final List<JsonObject> userParts(Message m, final Map<String, String> nameById) {
        int $i$f$mapNotNull;
        Iterable $this$mapNotNullTo$iv$iv;
        int $i$f$mapNotNullTo;
        Iterable $this$filterIsInstance$iv = m.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.ToolResult) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            final Part.ToolResult r = (Part.ToolResult) item$iv$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonObject(builder$iv, "functionResponse", new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeminiModel.userParts$lambda$33$lambda$32$lambda$31(nameById, r, (JsonObjectBuilder) obj);
                }
            });
            destination$iv$iv2.add(builder$iv.build());
        }
        List results = (List) destination$iv$iv2;
        Iterable $this$mapNotNull$iv = m.getParts();
        int $i$f$mapNotNull2 = 0;
        Collection destination$iv$iv3 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo2 = 0;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv2) {
            final Part p = (Part) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            JsonObject jsonObjectBuild = null;
            if (!(p instanceof Part.Text)) {
                $i$f$mapNotNull = $i$f$mapNotNull2;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                if ((p instanceof Part.Image) && getCapabilities().getVision()) {
                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                    $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                    JsonElementBuildersKt.putJsonObject(builder$iv2, "inlineData", new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GeminiModel.userParts$lambda$38$lambda$36$lambda$35(p, (JsonObjectBuilder) obj);
                        }
                    });
                    jsonObjectBuild = builder$iv2.build();
                } else {
                    $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                    if (p instanceof Part.Image) {
                        JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv3, "text", ResponsesModel.IMAGE_OMITTED);
                        jsonObjectBuild = builder$iv3.build();
                    }
                }
            } else if (((Part.Text) p).getText().length() == 0) {
                $i$f$mapNotNull = $i$f$mapNotNull2;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
            } else {
                JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
                $i$f$mapNotNull = $i$f$mapNotNull2;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                JsonElementBuildersKt.put(builder$iv4, "text", ((Part.Text) p).getText());
                jsonObjectBuild = builder$iv4.build();
                $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
            }
            if (jsonObjectBuild != null) {
                destination$iv$iv3.add(jsonObjectBuild);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            $i$f$mapNotNull2 = $i$f$mapNotNull;
        }
        List rest = (List) destination$iv$iv3;
        return CollectionsKt.plus((Collection) results, (Iterable) rest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userParts$lambda$33$lambda$32$lambda$31(Map $nameById, final Part.ToolResult $r, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        String callId = (String) $nameById.get($r.getCallId());
        if (callId == null) {
            callId = $r.getCallId();
        }
        JsonElementBuildersKt.put(putJsonObject, HintConstants.AUTOFILL_HINT_NAME, callId);
        JsonElementBuildersKt.putJsonObject(putJsonObject, "response", new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiModel.userParts$lambda$33$lambda$32$lambda$31$lambda$30($r, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userParts$lambda$33$lambda$32$lambda$31$lambda$30(Part.ToolResult $r, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "content", $r.getContent());
        if ($r.isError()) {
            JsonElementBuildersKt.put(putJsonObject, "is_error", (Boolean) true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userParts$lambda$38$lambda$36$lambda$35(Part $p, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "mimeType", ((Part.Image) $p).getMime());
        JsonElementBuildersKt.put(putJsonObject, "data", ((Part.Image) $p).getPngBase64());
        return Unit.INSTANCE;
    }

    private final List<JsonObject> modelParts(Message m) {
        Object element$iv;
        Part it;
        Iterable $this$firstOrNull$iv = m.getParts();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Part) element$iv;
        } while (!(it instanceof Part.ToolCall));
        Part firstCall = (Part) element$iv;
        Iterable $this$mapNotNull$iv = m.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Part p = (Part) element$iv$iv$iv;
            JsonObject jsonObjectModelPart = modelPart(p, p == firstCall);
            if (jsonObjectModelPart != null) {
                destination$iv$iv.add(jsonObjectModelPart);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0051 A[PHI: r5
      0x0051: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v6 java.lang.String) binds: [B:14:0x0048, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    private final JsonObject modelPart(final Part p, boolean first) {
        String it;
        if (p instanceof Part.Text) {
            if (((Part.Text) p).getText().length() == 0) {
                return null;
            }
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "text", ((Part.Text) p).getText());
            return builder$iv.build();
        }
        if (!(p instanceof Part.ToolCall)) {
            return null;
        }
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        String opaque = ((Part.ToolCall) p).getOpaque();
        if (opaque == null) {
            opaque = GeminiModelKt.SKIP_SIGNATURE;
            it = first ? opaque : null;
        }
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv2, "thoughtSignature", it);
        }
        JsonElementBuildersKt.putJsonObject(builder$iv2, "functionCall", new Function1() { // from class: com.mibot.core.model.GeminiModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeminiModel.modelPart$lambda$45$lambda$44(p, this, (JsonObjectBuilder) obj);
            }
        });
        return builder$iv2.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit modelPart$lambda$45$lambda$44(Part $p, GeminiModel this$0, JsonObjectBuilder putJsonObject) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, HintConstants.AUTOFILL_HINT_NAME, ((Part.ToolCall) $p).getName());
        try {
            jsonObject = JsonElementKt.getJsonObject(this$0.json.parseToJsonElement(((Part.ToolCall) $p).getArgsJson()));
        } catch (Exception e) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        putJsonObject.put("args", jsonObject);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:147:0x0273 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0275 A[Catch: Exception -> 0x02c2, ModelError -> 0x02da, TryCatch #2 {ModelError -> 0x02da, Exception -> 0x02c2, blocks: (B:3:0x0002, B:5:0x0018, B:8:0x001e, B:10:0x0028, B:12:0x002c, B:15:0x0032, B:18:0x003a, B:20:0x0044, B:22:0x004a, B:24:0x0054, B:26:0x005a, B:28:0x006c, B:31:0x0072, B:33:0x007c, B:35:0x0082, B:36:0x0089, B:38:0x008f, B:40:0x00aa, B:42:0x00af, B:44:0x00b9, B:47:0x00c0, B:51:0x00c9, B:53:0x00d3, B:56:0x00da, B:58:0x00e0, B:60:0x00ec, B:63:0x00f3, B:66:0x0116, B:68:0x0122, B:71:0x0129, B:73:0x012f, B:75:0x0142, B:77:0x0152, B:65:0x00f9, B:78:0x0161, B:79:0x0172, B:80:0x0173, B:82:0x0182, B:88:0x018e, B:90:0x0198, B:93:0x019e, B:96:0x01b0, B:97:0x01be, B:102:0x01e3, B:104:0x01eb, B:114:0x020f, B:116:0x021a, B:119:0x0221, B:122:0x0229, B:123:0x022d, B:152:0x0280, B:157:0x028e, B:162:0x029b, B:158:0x0291, B:125:0x0231, B:148:0x0275, B:149:0x0278, B:150:0x027d, B:128:0x023a, B:131:0x0243, B:134:0x024c, B:135:0x024f, B:138:0x0258, B:141:0x0261, B:144:0x026a, B:160:0x0296, B:161:0x0299, B:107:0x01f6, B:108:0x01fa, B:110:0x0200, B:164:0x02ae, B:165:0x02b9, B:166:0x02ba, B:167:0x02c1), top: B:176:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0278 A[Catch: Exception -> 0x02c2, ModelError -> 0x02da, TryCatch #2 {ModelError -> 0x02da, Exception -> 0x02c2, blocks: (B:3:0x0002, B:5:0x0018, B:8:0x001e, B:10:0x0028, B:12:0x002c, B:15:0x0032, B:18:0x003a, B:20:0x0044, B:22:0x004a, B:24:0x0054, B:26:0x005a, B:28:0x006c, B:31:0x0072, B:33:0x007c, B:35:0x0082, B:36:0x0089, B:38:0x008f, B:40:0x00aa, B:42:0x00af, B:44:0x00b9, B:47:0x00c0, B:51:0x00c9, B:53:0x00d3, B:56:0x00da, B:58:0x00e0, B:60:0x00ec, B:63:0x00f3, B:66:0x0116, B:68:0x0122, B:71:0x0129, B:73:0x012f, B:75:0x0142, B:77:0x0152, B:65:0x00f9, B:78:0x0161, B:79:0x0172, B:80:0x0173, B:82:0x0182, B:88:0x018e, B:90:0x0198, B:93:0x019e, B:96:0x01b0, B:97:0x01be, B:102:0x01e3, B:104:0x01eb, B:114:0x020f, B:116:0x021a, B:119:0x0221, B:122:0x0229, B:123:0x022d, B:152:0x0280, B:157:0x028e, B:162:0x029b, B:158:0x0291, B:125:0x0231, B:148:0x0275, B:149:0x0278, B:150:0x027d, B:128:0x023a, B:131:0x0243, B:134:0x024c, B:135:0x024f, B:138:0x0258, B:141:0x0261, B:144:0x026a, B:160:0x0296, B:161:0x0299, B:107:0x01f6, B:108:0x01fa, B:110:0x0200, B:164:0x02ae, B:165:0x02b9, B:166:0x02ba, B:167:0x02c1), top: B:176:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0280 A[Catch: Exception -> 0x02c2, ModelError -> 0x02da, TryCatch #2 {ModelError -> 0x02da, Exception -> 0x02c2, blocks: (B:3:0x0002, B:5:0x0018, B:8:0x001e, B:10:0x0028, B:12:0x002c, B:15:0x0032, B:18:0x003a, B:20:0x0044, B:22:0x004a, B:24:0x0054, B:26:0x005a, B:28:0x006c, B:31:0x0072, B:33:0x007c, B:35:0x0082, B:36:0x0089, B:38:0x008f, B:40:0x00aa, B:42:0x00af, B:44:0x00b9, B:47:0x00c0, B:51:0x00c9, B:53:0x00d3, B:56:0x00da, B:58:0x00e0, B:60:0x00ec, B:63:0x00f3, B:66:0x0116, B:68:0x0122, B:71:0x0129, B:73:0x012f, B:75:0x0142, B:77:0x0152, B:65:0x00f9, B:78:0x0161, B:79:0x0172, B:80:0x0173, B:82:0x0182, B:88:0x018e, B:90:0x0198, B:93:0x019e, B:96:0x01b0, B:97:0x01be, B:102:0x01e3, B:104:0x01eb, B:114:0x020f, B:116:0x021a, B:119:0x0221, B:122:0x0229, B:123:0x022d, B:152:0x0280, B:157:0x028e, B:162:0x029b, B:158:0x0291, B:125:0x0231, B:148:0x0275, B:149:0x0278, B:150:0x027d, B:128:0x023a, B:131:0x0243, B:134:0x024c, B:135:0x024f, B:138:0x0258, B:141:0x0261, B:144:0x026a, B:160:0x0296, B:161:0x0299, B:107:0x01f6, B:108:0x01fa, B:110:0x0200, B:164:0x02ae, B:165:0x02b9, B:166:0x02ba, B:167:0x02c1), top: B:176:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0289  */
    /* JADX WARN: Code duplicated, block: B:155:0x028b  */
    /* JADX WARN: Code duplicated, block: B:157:0x028e A[Catch: Exception -> 0x02c2, ModelError -> 0x02da, TryCatch #2 {ModelError -> 0x02da, Exception -> 0x02c2, blocks: (B:3:0x0002, B:5:0x0018, B:8:0x001e, B:10:0x0028, B:12:0x002c, B:15:0x0032, B:18:0x003a, B:20:0x0044, B:22:0x004a, B:24:0x0054, B:26:0x005a, B:28:0x006c, B:31:0x0072, B:33:0x007c, B:35:0x0082, B:36:0x0089, B:38:0x008f, B:40:0x00aa, B:42:0x00af, B:44:0x00b9, B:47:0x00c0, B:51:0x00c9, B:53:0x00d3, B:56:0x00da, B:58:0x00e0, B:60:0x00ec, B:63:0x00f3, B:66:0x0116, B:68:0x0122, B:71:0x0129, B:73:0x012f, B:75:0x0142, B:77:0x0152, B:65:0x00f9, B:78:0x0161, B:79:0x0172, B:80:0x0173, B:82:0x0182, B:88:0x018e, B:90:0x0198, B:93:0x019e, B:96:0x01b0, B:97:0x01be, B:102:0x01e3, B:104:0x01eb, B:114:0x020f, B:116:0x021a, B:119:0x0221, B:122:0x0229, B:123:0x022d, B:152:0x0280, B:157:0x028e, B:162:0x029b, B:158:0x0291, B:125:0x0231, B:148:0x0275, B:149:0x0278, B:150:0x027d, B:128:0x023a, B:131:0x0243, B:134:0x024c, B:135:0x024f, B:138:0x0258, B:141:0x0261, B:144:0x026a, B:160:0x0296, B:161:0x0299, B:107:0x01f6, B:108:0x01fa, B:110:0x0200, B:164:0x02ae, B:165:0x02b9, B:166:0x02ba, B:167:0x02c1), top: B:176:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0291 A[Catch: Exception -> 0x02c2, ModelError -> 0x02da, TryCatch #2 {ModelError -> 0x02da, Exception -> 0x02c2, blocks: (B:3:0x0002, B:5:0x0018, B:8:0x001e, B:10:0x0028, B:12:0x002c, B:15:0x0032, B:18:0x003a, B:20:0x0044, B:22:0x004a, B:24:0x0054, B:26:0x005a, B:28:0x006c, B:31:0x0072, B:33:0x007c, B:35:0x0082, B:36:0x0089, B:38:0x008f, B:40:0x00aa, B:42:0x00af, B:44:0x00b9, B:47:0x00c0, B:51:0x00c9, B:53:0x00d3, B:56:0x00da, B:58:0x00e0, B:60:0x00ec, B:63:0x00f3, B:66:0x0116, B:68:0x0122, B:71:0x0129, B:73:0x012f, B:75:0x0142, B:77:0x0152, B:65:0x00f9, B:78:0x0161, B:79:0x0172, B:80:0x0173, B:82:0x0182, B:88:0x018e, B:90:0x0198, B:93:0x019e, B:96:0x01b0, B:97:0x01be, B:102:0x01e3, B:104:0x01eb, B:114:0x020f, B:116:0x021a, B:119:0x0221, B:122:0x0229, B:123:0x022d, B:152:0x0280, B:157:0x028e, B:162:0x029b, B:158:0x0291, B:125:0x0231, B:148:0x0275, B:149:0x0278, B:150:0x027d, B:128:0x023a, B:131:0x0243, B:134:0x024c, B:135:0x024f, B:138:0x0258, B:141:0x0261, B:144:0x026a, B:160:0x0296, B:161:0x0299, B:107:0x01f6, B:108:0x01fa, B:110:0x0200, B:164:0x02ae, B:165:0x02b9, B:166:0x02ba, B:167:0x02c1), top: B:176:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0294 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x0296 A[Catch: Exception -> 0x02c2, ModelError -> 0x02da, TryCatch #2 {ModelError -> 0x02da, Exception -> 0x02c2, blocks: (B:3:0x0002, B:5:0x0018, B:8:0x001e, B:10:0x0028, B:12:0x002c, B:15:0x0032, B:18:0x003a, B:20:0x0044, B:22:0x004a, B:24:0x0054, B:26:0x005a, B:28:0x006c, B:31:0x0072, B:33:0x007c, B:35:0x0082, B:36:0x0089, B:38:0x008f, B:40:0x00aa, B:42:0x00af, B:44:0x00b9, B:47:0x00c0, B:51:0x00c9, B:53:0x00d3, B:56:0x00da, B:58:0x00e0, B:60:0x00ec, B:63:0x00f3, B:66:0x0116, B:68:0x0122, B:71:0x0129, B:73:0x012f, B:75:0x0142, B:77:0x0152, B:65:0x00f9, B:78:0x0161, B:79:0x0172, B:80:0x0173, B:82:0x0182, B:88:0x018e, B:90:0x0198, B:93:0x019e, B:96:0x01b0, B:97:0x01be, B:102:0x01e3, B:104:0x01eb, B:114:0x020f, B:116:0x021a, B:119:0x0221, B:122:0x0229, B:123:0x022d, B:152:0x0280, B:157:0x028e, B:162:0x029b, B:158:0x0291, B:125:0x0231, B:148:0x0275, B:149:0x0278, B:150:0x027d, B:128:0x023a, B:131:0x0243, B:134:0x024c, B:135:0x024f, B:138:0x0258, B:141:0x0261, B:144:0x026a, B:160:0x0296, B:161:0x0299, B:107:0x01f6, B:108:0x01fa, B:110:0x0200, B:164:0x02ae, B:165:0x02b9, B:166:0x02ba, B:167:0x02c1), top: B:176:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0299 A[Catch: Exception -> 0x02c2, ModelError -> 0x02da, TryCatch #2 {ModelError -> 0x02da, Exception -> 0x02c2, blocks: (B:3:0x0002, B:5:0x0018, B:8:0x001e, B:10:0x0028, B:12:0x002c, B:15:0x0032, B:18:0x003a, B:20:0x0044, B:22:0x004a, B:24:0x0054, B:26:0x005a, B:28:0x006c, B:31:0x0072, B:33:0x007c, B:35:0x0082, B:36:0x0089, B:38:0x008f, B:40:0x00aa, B:42:0x00af, B:44:0x00b9, B:47:0x00c0, B:51:0x00c9, B:53:0x00d3, B:56:0x00da, B:58:0x00e0, B:60:0x00ec, B:63:0x00f3, B:66:0x0116, B:68:0x0122, B:71:0x0129, B:73:0x012f, B:75:0x0142, B:77:0x0152, B:65:0x00f9, B:78:0x0161, B:79:0x0172, B:80:0x0173, B:82:0x0182, B:88:0x018e, B:90:0x0198, B:93:0x019e, B:96:0x01b0, B:97:0x01be, B:102:0x01e3, B:104:0x01eb, B:114:0x020f, B:116:0x021a, B:119:0x0221, B:122:0x0229, B:123:0x022d, B:152:0x0280, B:157:0x028e, B:162:0x029b, B:158:0x0291, B:125:0x0231, B:148:0x0275, B:149:0x0278, B:150:0x027d, B:128:0x023a, B:131:0x0243, B:134:0x024c, B:135:0x024f, B:138:0x0258, B:141:0x0261, B:144:0x026a, B:160:0x0296, B:161:0x0299, B:107:0x01f6, B:108:0x01fa, B:110:0x0200, B:164:0x02ae, B:165:0x02b9, B:166:0x02ba, B:167:0x02c1), top: B:176:0x0002 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ModelReply parse(String text) throws ModelError {
        JsonArray jsonArray;
        JsonElement jsonElement;
        JsonObject cand;
        boolean z;
        boolean usable;
        StopReason stop;
        boolean z2;
        JsonElement jsonElement2;
        Iterable jsonArray2;
        String blockReason;
        Iterable $this$forEach$iv;
        int $i$f$forEach;
        Iterator<JsonElement> it;
        String name;
        String id;
        try {
            JsonObject root = JsonElementKt.getJsonObject(this.json.parseToJsonElement(text));
            Object obj = root.get((Object) "promptFeedback");
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            JsonElement jsonElement3 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "blockReason") : null;
            JsonPrimitive jsonPrimitive = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
            String blockReason2 = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
            if (blockReason2 != null) {
                throw new ModelError.ContentRefused();
            }
            JsonElement jsonElement4 = (JsonElement) root.get((Object) "candidates");
            if (jsonElement4 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement4)) == null || (jsonElement = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray)) == null || (cand = JsonElementKt.getJsonObject(jsonElement)) == null) {
                throw new ModelError.BadResponse("缺少 candidates", null, 2, null);
            }
            List parts = new ArrayList();
            int calls = 0;
            Object obj2 = cand.get((Object) "content");
            JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
            if (jsonObject2 == null || (jsonElement2 = (JsonElement) jsonObject2.get((Object) "parts")) == null || (jsonArray2 = JsonElementKt.getJsonArray(jsonElement2)) == null) {
                z = true;
            } else {
                Iterable $this$forEach$iv2 = jsonArray2;
                int $i$f$forEach2 = 0;
                Iterator<JsonElement> it2 = $this$forEach$iv2.iterator();
                while (it2.hasNext()) {
                    Object element$iv = it2.next();
                    JsonElement el = (JsonElement) element$iv;
                    JsonObject p = JsonElementKt.getJsonObject(el);
                    Object obj3 = p.get((Object) "functionCall");
                    JsonObject fc = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                    Object obj4 = p.get((Object) "text");
                    JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    String t = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                    if (fc != null) {
                        Object obj5 = fc.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                        JsonPrimitive jsonPrimitive3 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                        if (jsonPrimitive3 == null || (name = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                            throw new ModelError.BadResponse("functionCall 缺少 name", null, 2, null);
                        }
                        Object obj6 = fc.get((Object) "id");
                        blockReason = blockReason2;
                        JsonPrimitive jsonPrimitive4 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                        if (jsonPrimitive4 == null || (id = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null) {
                            id = "gemini-" + calls + "-" + name;
                        }
                        Object obj7 = p.get((Object) "thoughtSignature");
                        $this$forEach$iv = $this$forEach$iv2;
                        JsonPrimitive jsonPrimitive5 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
                        String sig = jsonPrimitive5 != null ? JsonElementKt.getContentOrNull(jsonPrimitive5) : null;
                        List list = parts;
                        $i$f$forEach = $i$f$forEach2;
                        it = it2;
                        JsonObject jsonObject3 = (JsonElement) fc.get((Object) "args");
                        if (jsonObject3 == null) {
                            jsonObject3 = new JsonObject(MapsKt.emptyMap());
                        }
                        list.add(new Part.ToolCall(id, name, jsonObject3.toString(), sig));
                        calls++;
                    } else {
                        blockReason = blockReason2;
                        $this$forEach$iv = $this$forEach$iv2;
                        $i$f$forEach = $i$f$forEach2;
                        it = it2;
                        String str = t;
                        if (!(str == null || str.length() == 0)) {
                            Object obj8 = p.get((Object) "thought");
                            JsonPrimitive jsonPrimitive6 = obj8 instanceof JsonPrimitive ? (JsonPrimitive) obj8 : null;
                            if (jsonPrimitive6 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive6), (Object) true) : false) {
                                parts.add(new Part.Thinking(t, (String) null, 2, (DefaultConstructorMarker) null));
                            } else {
                                parts.add(new Part.Text(t));
                            }
                        }
                    }
                    blockReason2 = blockReason;
                    $this$forEach$iv2 = $this$forEach$iv;
                    $i$f$forEach2 = $i$f$forEach;
                    it2 = it;
                }
                z = true;
            }
            List $this$any$iv = parts;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv2 = it3.next();
                        Part it4 = (Part) element$iv2;
                        if (!(it4 instanceof Part.Thinking)) {
                            usable = z;
                            break;
                        }
                    } else {
                        usable = false;
                        break;
                    }
                }
            } else {
                usable = false;
            }
            Object obj9 = cand.get((Object) "finishReason");
            JsonPrimitive jsonPrimitive7 = obj9 instanceof JsonPrimitive ? (JsonPrimitive) obj9 : null;
            String fr = jsonPrimitive7 != null ? JsonElementKt.getContentOrNull(jsonPrimitive7) : null;
            if (fr != null) {
                switch (fr.hashCode()) {
                    case -1856564526:
                        if (fr.equals("SAFETY")) {
                            if (!usable) {
                                throw new ModelError.ContentRefused();
                            }
                            stop = StopReason.Other;
                        } else if (calls <= 0) {
                            if (fr.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                stop = StopReason.Other;
                            } else {
                                stop = StopReason.ToolUse;
                            }
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    case -635210101:
                        if (fr.equals("BLOCKLIST")) {
                            if (!usable) {
                                throw new ModelError.ContentRefused();
                            }
                            stop = StopReason.Other;
                        } else if (calls <= 0) {
                            if (fr.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                stop = StopReason.Other;
                            } else {
                                stop = StopReason.ToolUse;
                            }
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    case 2551869:
                        if (fr.equals("SPII")) {
                            if (!usable) {
                                throw new ModelError.ContentRefused();
                            }
                            stop = StopReason.Other;
                        } else if (calls <= 0) {
                            if (fr.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                stop = StopReason.Other;
                            } else {
                                stop = StopReason.ToolUse;
                            }
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    case 2555906:
                        if (fr.equals("STOP")) {
                            if (calls <= 0) {
                                stop = StopReason.EndTurn;
                            } else {
                                stop = StopReason.ToolUse;
                            }
                        } else if (calls <= 0) {
                            if (fr.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                stop = StopReason.Other;
                            } else {
                                stop = StopReason.ToolUse;
                            }
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    case 170006773:
                        if (fr.equals("MAX_TOKENS")) {
                            stop = StopReason.MaxTokens;
                        } else if (calls <= 0) {
                            if (fr.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                stop = StopReason.Other;
                            } else {
                                stop = StopReason.ToolUse;
                            }
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    case 245375514:
                        if (fr.equals("RECITATION")) {
                            if (!usable) {
                                throw new ModelError.ContentRefused();
                            }
                            stop = StopReason.Other;
                        } else if (calls <= 0) {
                            if (fr.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                stop = StopReason.Other;
                            } else {
                                stop = StopReason.ToolUse;
                            }
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    case 1115519960:
                        if (fr.equals("PROHIBITED_CONTENT")) {
                            if (!usable) {
                                throw new ModelError.ContentRefused();
                            }
                            stop = StopReason.Other;
                        } else if (calls <= 0) {
                            if (fr.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                stop = StopReason.Other;
                            } else {
                                stop = StopReason.ToolUse;
                            }
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    default:
                        if (calls <= 0) {
                            if (fr.length() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                stop = StopReason.Other;
                            } else {
                                stop = StopReason.ToolUse;
                            }
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                }
            } else if (calls <= 0) {
                stop = StopReason.ToolUse;
            } else {
                stop = StopReason.EndTurn;
            }
            return new ModelReply(parts, stop, parseUsage((JsonElement) root.get((Object) "usageMetadata")));
        } catch (ModelError e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            throw new ModelError.BadResponse(StringsKt.take(message, 200), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Usage parseUsage(JsonElement el) {
        Integer usage$n;
        JsonObject u = el instanceof JsonObject ? (JsonObject) el : null;
        if (u == null || (usage$n = parseUsage$n(u, "promptTokenCount")) == null) {
            return null;
        }
        int inT = usage$n.intValue();
        Integer usage$n2 = parseUsage$n(u, "thoughtsTokenCount");
        int thoughts = usage$n2 != null ? usage$n2.intValue() : 0;
        Integer usage$n3 = parseUsage$n(u, "candidatesTokenCount");
        int iIntValue = (usage$n3 != null ? usage$n3.intValue() : 0) + thoughts;
        Integer usage$n4 = parseUsage$n(u, "cachedContentTokenCount");
        return new Usage(inT, iIntValue, usage$n4 != null ? usage$n4.intValue() : 0, thoughts);
    }

    private static final Integer parseUsage$n(JsonObject u, String k) {
        Object obj = u.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }
}
